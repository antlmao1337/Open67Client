package com.sixtyseven.loader.runtime;

import com.sixtyseven.legacy.render.RenderHelper3;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.TunnelBaseFinderContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.render.shader.ShaderHelper2;
import java.util.LinkedHashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;

final class TunnelBaseFinderFeature extends Keybind {
   private final SettingHelper7 K = this.m$o("Show Visited Chunks", true);
   private final SettingHelper4 n = this.number("Remember chunks", 64.0, 1.0, 256.0, 1.0, "");
   private final LinkedHashMap<ChunkPos, BlockPos> F = new LinkedHashMap<>();
   private ClientWorld h;

   TunnelBaseFinderFeature() {
      super(
         "Tunnel Base Finder",
         ModuleCategory.WORLD,
         "Track visited chunks as you dig. Each marker is a place you entered."
      );
      ShaderHelper2.m$0(this::k);
      ShaderHelper2.m$1(
         (var1, var2, var3, var4) -> {
            if (SixtySevenClientMod.active(ModuleKey.TUNNEL_BASE_FINDER)
               && this.K.on()
               && this.h != null
               && MinecraftClient.getInstance().world == this.h) {
               for (BlockPos var7 : this.F.values()) {
                  if (this.h.isChunkLoaded(var7) && !(var7.getSquaredDistance(var3) > 16384.0)) {
                     RenderHelper3.m$4(
                        var1,
                        var2,
                        var3,
                        var7.getX(),
                        var7.getY(),
                        var7.getZ(),
                        var7.getX() + 1,
                        var7.getY() + 0.1,
                        var7.getZ() + 1,
                        -1069485,
                        1.5F
                     );
                  }
               }

               RenderHelper3.m$1(var1);
            }
         }
      );
   }

   private void k() {
      this.h = null;
      this.F.clear();
   }

   @Override
   protected void m$41() {
      this.k();
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.h != var2.world) {
         this.k();
         this.h = var2.world;
      }

      if (var2.player != null
         && this.h != null
         && SixtySevenClientMod.effect(ModuleKey.TUNNEL_BASE_FINDER) instanceof TunnelBaseFinderContract var3) {
         this.F.putIfAbsent(var2.player.getChunkPos(), var2.player.getBlockPos().toImmutable());

         while (this.F.size() > var3.capacity(this.n.m$d())) {
            this.F.pollFirstEntry();
         }
      }
   }

   @Override
   public String m$31() {
      return this.F.size() + " visited";
   }
}
