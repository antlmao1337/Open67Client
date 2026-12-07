package com.sixtyseven.loader.runtime;

import com.sixtyseven.legacy.render.RenderHelper3;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.StorageEspBypassContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.render.shader.ShaderHelper2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.Registries;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;

final class RangeFeature extends Keybind {
   private final ModuleKey K;
   private final SettingHelper4 n = this.number("Range", 64.0, 4.0, 128.0, 4.0, " blocks");
   private final LinkedHashMap<BlockPos, RangeFeature.StateData> F = new LinkedHashMap<>();
   private ClientWorld h;

   RangeFeature(ModuleKey var1) {
      super(
         var1.label,
         ModuleCategory.WORLD,
         var1 == ModuleKey.STORAGE_ESP_BYPASS
            ? "Mark containers and spawners you have looked directly at."
            : "Mark full amethyst clusters you have seen while exploring."
      );
      this.K = var1;
      ShaderHelper2.m$0(this::k);
      ShaderHelper2.m$1(
         (var2, var3, var4, var5) -> {
            MinecraftClient var7 = MinecraftClient.getInstance();
            if (var7.world != null
               && this.h == var7.world
               && var7.player != null
               && SixtySevenClientMod.active(var1)
               && !this.F.isEmpty()) {
               Iterator var8 = this.F.entrySet().iterator();

               while (var8.hasNext()) {
                  Entry var9 = (Entry)var8.next();
                  BlockPos var10 = (BlockPos)var9.getKey();
                  if (this.h.isChunkLoaded(var10)
                     && !(var10.getSquaredDistance(var7.player.getEntityPos()) > this.n.m$p() * this.n.m$p())
                     && this.h.getBlockState(var10) == ((RangeFeature.StateData)var9.getValue()).state()) {
                     RenderHelper3.m$4(
                        var2,
                        var3,
                        var4,
                        var10.getX(),
                        var10.getY(),
                        var10.getZ(),
                        var10.getX() + 1,
                        var10.getY() + 1,
                        var10.getZ() + 1,
                        ((RangeFeature.StateData)var9.getValue()).tint(),
                        1.5F
                     );
                  } else {
                     var8.remove();
                  }
               }

               RenderHelper3.m$1(var2);
            }
         }
      );
   }

   private void k() {
      this.F.clear();
      this.h = null;
   }

   @Override
   protected void m$41() {
      this.k();
   }

   @Override
   public void m$4f() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.world != this.h) {
         this.k();
         this.h = var1.world;
      }

      if (this.h != null
         && var1.player != null
         && var1.currentScreen == null
         && SixtySevenClientMod.effect(this.K) instanceof StorageEspBypassContract var2
         && var1.crosshairTarget instanceof BlockHitResult var3
         && var3.getType() == Type.BLOCK) {
         BlockPos var8 = var3.getBlockPos();
         BlockState var5 = this.h.getBlockState(var8);
         int var6 = var2.color(Registries.BLOCK.getId(var5.getBlock()).toString());
         if (var6 != 0) {
            this.F.put(var8.toImmutable(), new RangeFeature.StateData(var5, var6));
            if (this.F.size() > 256) {
               this.F.pollFirstEntry();
            }
         }
      }
   }

   @Override
   public String m$31() {
      return this.F.size() + " observed";
   }

   private record StateData(BlockState state, int tint) {
   }
}
