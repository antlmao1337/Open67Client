package com.sixtyseven.legacy.module.impl;

import com.sixtyseven.legacy.module.Keybind;
import com.sixtyseven.legacy.module.LegacyCategory;
import com.sixtyseven.legacy.render.RenderHelper6;
import com.sixtyseven.legacy.setting.SettingHelper;
import com.sixtyseven.legacy.setting.SettingHelper3;
import com.sixtyseven.legacy.setting.SettingHelper7;
import com.sixtyseven.legacy.setting.SettingHelper8;
import java.util.List;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class SpawnerBeamModule extends Keybind {
   private static final int x = 512;
   private static final RenderHelper6.CallbackLA<BlockPos> D = SpawnerBeamModule::k;
   public final SettingHelper7 style = this.m$5(
      new SettingHelper7("Style", "Shape of the layered light column", "Aurora", "Aurora", "Prism", "Beacon")
   );
   public final SettingHelper7 colorMode = this.m$5(
      new SettingHelper7(
         "Color Mode", "Single, two-color gradient or animated rainbow", "Gradient", "Gradient", "Single", "Rainbow"
      )
   );
   public final SettingHelper primaryColor = this.m$5(
      new SettingHelper("Primary Color", "Color at the spawner; follows the theme until edited", -49508).m$1e()
   );
   public final SettingHelper accentColor = this.m$5(
      new SettingHelper("Accent Color", "Glow color; follows the theme until edited", -9508865).m$1e(true)
   );
   public final SettingHelper3 height = this.m$5(
      new SettingHelper3("Height", "How far the beam reaches above the spawner", 384.0, 64.0, 1024.0, 32.0, " blocks")
   );
   public final SettingHelper3 beamWidth = this.m$5(
      new SettingHelper3("Beam Width", "Diameter of the bright beam core", 3.0, 0.5, 12.0, 0.25, " blocks")
   );
   public final SettingHelper3 opacity = this.m$5(
      new SettingHelper3("Opacity", "Overall visibility of the light column", 78.0, 10.0, 100.0, 1.0, "%")
   );
   public final SettingHelper3 glow = this.m$5(
      new SettingHelper3("Glow", "Size and strength of the soft outer halo", 70.0, 0.0, 100.0, 5.0, "%")
   );
   public final SettingHelper8 pulse = this.m$5(
      new SettingHelper8("Pulse", "Gently breathe the beam width and brightness", true)
   );
   public final SettingHelper3 animationSpeed = this.m$5(
      new SettingHelper3("Animation Speed", "Speed of rotation, pulse and rising energy", 0.8, 0.0, 3.0, 0.1, "x")
   );
   public final SettingHelper8 energySpiral;
   public final SettingHelper8 groundGlow;
   public final SettingHelper3 groundRadius;
   public final SettingHelper8 spawnerBox;
   public final SettingHelper8 tracers;
   public final RenderHelper6<BlockPos> scan;

   public SpawnerBeamModule() {
      super("SpawnerBeam", "Marks every loaded spawner with a massive animated sky beam", LegacyCategory.RENDER);
      boolean var1 = false;
      this.energySpiral = this.m$5(
         new SettingHelper8("Energy Spiral", "Wrap two animated energy trails around the beam", true)
      );
      this.groundGlow = this.m$5(new SettingHelper8("Ground Glow", "Draw a soft target glow around the spawner", true));
      this.groundRadius = this.m$5(
         new SettingHelper3("Glow Radius", "Radius of the animated ground marker", 7.0, 2.0, 24.0, 0.5, " blocks")
      );
      this.spawnerBox = this.m$5(new SettingHelper8("Spawner Box", "Outline the exact spawner block", true));
      this.tracers = this.m$5(
         new SettingHelper8("Tracers", "Draw a thin screen-space line to every found spawner", false)
      );
      this.scan = new RenderHelper6<>(24, 65536, 20, 512);
      this.accentColor.m$1i(() -> this.colorMode.is("Gradient"));
      this.animationSpeed.m$1i(() -> this.pulse.get() || this.energySpiral.get() || this.colorMode.is("Rainbow"));
      this.groundRadius.m$1i(this.groundGlow::get);
   }

   @Override
   public void m$4f() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.world != null && var1.player != null) {
         int var2 = Math.max(2, var1.options.getViewDistance().getValue());
         this.scan.m$2(var2, D);
      }
   }

   @Override
   protected void m$41() {
      this.clear();
   }

   public void clear() {
      this.scan.clear();
   }

   private static int k(WorldChunk var0, List<BlockPos> var1, int var2) {
      if (var1.size() >= var2) {
         return 0;
      } else {
         ChunkSection[] var4 = var0.getSectionArray();
         int var5 = var0.getBottomSectionCoord();
         int var6 = var0.getPos().getStartX();
         int var7 = var0.getPos().getStartZ();
         short var8 = 0;

         for (int var9 = 0; var9 < var4.length; var9++) {
            ChunkSection var10 = var4[var9];
            if (!var10.isEmpty() && var10.hasAny(var0x -> var0x.isOf(Blocks.SPAWNER))) {
               int var11 = var5 + var9 << 4;
               var8 += 4096;

               for (int var12 = 0; var12 < 16; var12++) {
                  for (int var13 = 0; var13 < 16; var13++) {
                     for (int var14 = 0; var14 < 16; var14++) {
                        if (var10.getBlockState(var14, var12, var13).isOf(Blocks.SPAWNER)) {
                           var1.add(new BlockPos(var6 + var14, var11 + var12, var7 + var13));
                           if (var1.size() >= var2) {
                              return var8;
                           }
                        }
                     }
                  }
               }
            }
         }

         return var8;
      }
   }
}
