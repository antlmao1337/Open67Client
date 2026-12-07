package com.sixtyseven.cave;

import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.Blocks;
import net.minecraft.registry.BuiltinRegistries;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.biome.GenerationSettings;
import net.minecraft.world.biome.source.BiomeAccess;
import net.minecraft.world.biome.source.BiomeCoords;
import net.minecraft.world.biome.source.MultiNoiseBiomeSource;
import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterLists;
import net.minecraft.world.chunk.PalettesFactory;
import net.minecraft.world.chunk.ProtoChunk;
import net.minecraft.world.chunk.UpgradeData;
import net.minecraft.world.gen.StructureWeightSampler;
import net.minecraft.world.gen.carver.CarverContext;
import net.minecraft.world.gen.carver.CarvingMask;
import net.minecraft.world.gen.carver.ConfiguredCarver;
import net.minecraft.world.gen.chunk.AquiferSampler;
import net.minecraft.world.gen.chunk.Blender;
import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
import net.minecraft.world.gen.chunk.ChunkNoiseSampler;
import net.minecraft.world.gen.chunk.NoiseChunkGenerator;
import net.minecraft.world.gen.chunk.AquiferSampler.FluidLevel;
import net.minecraft.world.gen.chunk.AquiferSampler.FluidLevelSampler;
import net.minecraft.world.gen.noise.NoiseConfig;

public final class CaveHelper9 {
   private static volatile WrapperLookup q;
   private static final int b = 50000;
   public final long seed;
   private final RegistryEntry<ChunkGeneratorSettings> n;
   private final NoiseChunkGenerator h;
   private final MultiNoiseBiomeSource l;
   private final NoiseConfig O;
   private final BiomeAccess a;
   private final FluidLevelSampler B;
   private final DynamicRegistryManager X;
   private final PalettesFactory r;
   private final HeightLimitView k;
   private final ConcurrentHashMap<Long, GenerationSettings> K = new ConcurrentHashMap<>();

   CaveHelper9(long var1, DynamicRegistryManager var3, int var4, int var5) {
      WrapperLookup var6 = k();
      this.seed = var1;
      this.X = var3;
      this.n = var6.getOrThrow(RegistryKeys.CHUNK_GENERATOR_SETTINGS).getOrThrow(ChunkGeneratorSettings.OVERWORLD);
      this.l = MultiNoiseBiomeSource.create(
         var6.getOrThrow(RegistryKeys.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST)
            .getOrThrow(MultiNoiseBiomeSourceParameterLists.OVERWORLD)
      );
      this.h = new NoiseChunkGenerator(this.l, this.n);
      this.O = NoiseConfig.create(this.n.value(), var6.getOrThrow(RegistryKeys.NOISE_PARAMETERS), var1);
      this.a = new BiomeAccess(
         (var1x, var2, var3x) -> this.l.getBiome(var1x, var2, var3x, this.O.getMultiNoiseSampler()),
         BiomeAccess.hashSeed(var1)
      );
      this.B = k(this.n.value());
      this.r = PalettesFactory.fromRegistryManager(var3);
      this.k = HeightLimitView.create(var4, var5);
   }

   private static WrapperLookup k() {
      WrapperLookup var0 = q;
      if (var0 == null) {
         synchronized (CaveHelper9.class) {
            var0 = q;
            if (var0 == null) {
               var0 = BuiltinRegistries.createWrapperLookup();
               q = var0;
            }
         }
      }

      return var0;
   }

   private static FluidLevelSampler k(ChunkGeneratorSettings var0) {
      FluidLevel var1 = new FluidLevel(-54, Blocks.LAVA.getDefaultState());
      int var2 = var0.seaLevel();
      FluidLevel var3 = new FluidLevel(var2, var0.defaultFluid());
      return (var3x, var4, var5) -> var4 < Math.min(-54, var2) ? var1 : var3;
   }

   public ProtoChunk m$0(int var1, int var2) {
      ChunkPos var3 = new ChunkPos(var1, var2);
      ProtoChunk var4 = new ProtoChunk(var3, UpgradeData.NO_UPGRADE_DATA, this.k, this.r, null);
      ChunkNoiseSampler var5 = var4.getOrCreateChunkNoiseSampler(
         var1x -> ChunkNoiseSampler.create(
            var1x, this.O, StructureWeightSampler.field_61464, this.n.value(), this.B, Blender.getNoBlending()
         )
      );
      this.h.populateNoise(Blender.getNoBlending(), this.O, null, var4).join();
      this.k(var4, var5, var3);
      return var4;
   }

   private void k(ProtoChunk var1, ChunkNoiseSampler var2, ChunkPos var3) {
      ChunkRandom var5 = new ChunkRandom(new CheckedRandom(0L));
      AquiferSampler var6 = var2.getAquiferSampler();
      CarverContext var7 = new CarverContext(
         this.h, this.X, var1.getHeightLimitView(), var2, this.O, this.n.value().surfaceRule()
      );
      CarvingMask var8 = var1.getOrCreateCarvingMask();
      int var9 = -8;

      label37:
      while (var9 <= 8) {
         for (int var10 = -8; var10 <= 8; var10++) {
            ChunkPos var11 = new ChunkPos(var3.x + var9, var3.z + var10);
            int var12 = 0;
            if (false) {
               continue label37;
            }

            for (RegistryEntry<ConfiguredCarver<?>> var14 : this.k(var11).getCarversForStep()) {
               ConfiguredCarver<?> var15 = var14.value();
               var5.setCarverSeed(this.seed + var12, var11.x, var11.z);
               if (var15.shouldCarve(var5)) {
                  var15.carve(var7, var1, this.a::getBiome, var5, var6, var11, var8);
               }

               var12++;
            }
         }

         var9++;
      }
   }

   private GenerationSettings k(ChunkPos var1) {
      long var2 = var1.toLong();
      GenerationSettings var4 = this.K.get(var2);
      if (var4 != null) {
         return var4;
      } else {
         GenerationSettings var5 = this.h
            .getGenerationSettings(
               this.l
                  .getBiome(
                     BiomeCoords.fromBlock(var1.getStartX()),
                     0,
                     BiomeCoords.fromBlock(var1.getStartZ()),
                     this.O.getMultiNoiseSampler()
                  )
            );
         if (this.K.size() > 50000) {
            this.K.clear();
         }

         this.K.put(var2, var5);
         return var5;
      }
   }
}
