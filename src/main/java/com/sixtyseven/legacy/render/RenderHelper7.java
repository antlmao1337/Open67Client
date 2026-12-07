package com.sixtyseven.legacy.render;

import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.legacy.module.impl.SpawnerNametagsModule;
import com.sixtyseven.loader.contracts.SpawnerNametagsContract;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.render.shader.ShaderHelper;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;

public final class RenderHelper7 {
   private RenderHelper7() {
   }

   public static void m$0(
      com.sixtyseven.render.RenderHelper2 var0,
      float var1,
      float var2,
      SpawnerNametagsModule var3,
      SpawnerNametagsContract var4
   ) {
      MinecraftClient var6 = MinecraftClient.getInstance();
      if (var6.world != null
         && var6.player != null
         && (var6.currentScreen == null || var6.currentScreen instanceof ChatScreen)) {
         if (var3.isEnabled() && var3.nametag.get()) {
            for (BlockPos var8 : var3.scan.m$0()) {
               if (var6.world.getBlockState(var8).isOf(Blocks.SPAWNER)) {
                  float[] var9 = ShaderHelper.m$3(var8.getX() + 0.5, var8.getY() + 1.5, var8.getZ() + 0.5);
                  if (var9 != null && !(var9[0] < 0.0F) && !(var9[0] > var1) && !(var9[1] < 0.0F) && !(var9[1] > var2)) {
                     String var10 = null;
                     if (var6.world.getBlockEntity(var8) instanceof MobSpawnerBlockEntity var11) {
                        Entity var14 = var11.getLogic().getRenderedEntity(var6.world, var8);
                        if (var14 != null) {
                           var10 = var14.getType().getName().getString();
                        }
                     }

                     String var13 = var4.caption(
                        var10, var3.distance.get(), var8.getSquaredDistance(var6.player.getEntityPos())
                     );
                     float var15 = var0.width(InterRegular.REGULAR, var13, 12.0F) + 16.0F;
                     var0.m$n(var3.opacity.m$f() / 100.0F);
                     HudHelper3.m$3(var0, var9[0] - var15 / 2.0F, var9[1] - 9.0F, var15, 22.0F, 6.0F);
                     var0.text(
                        InterRegular.REGULAR, var13, var9[0] - var15 / 2.0F + 8.0F, var9[1] - 5.0F, 12.0F, -790792
                     );
                     var0.m$k();
                     if (false) {
                        break;
                     }
                  }
               }
            }
         }
      }
   }
}
