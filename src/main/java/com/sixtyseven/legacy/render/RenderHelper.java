package com.sixtyseven.legacy.render;

import com.sixtyseven.legacy.module.impl.SpawnerNametagsModule;
import com.sixtyseven.legacy.util.UtilHelper;
import java.util.List;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class RenderHelper {
   private static final int k = -24576;
   private static final double X = 16.0;

   private RenderHelper() {
   }

   public static void m$0(Immediate var0, MatrixStack var1, Vec3d var2, SpawnerNametagsModule var3) {
      var var5 = var3.scan.m$0();
      if (!var5.isEmpty()) {
         boolean var6 = var3.rangeRing.get();
         boolean var7 = var3.box.get();
         boolean var8 = var3.tracers.get();
         if (var6 || var7 || var8) {
            ClientWorld var9 = MinecraftClient.getInstance().world;
            if (var9 != null) {
               for (BlockPos var11 : var5) {
                  if (var9.getBlockState(var11).isOf(Blocks.SPAWNER)) {
                     if (var7) {
                        RenderHelper3.m$4(
                           var0,
                           var1,
                           var2,
                           var11.getX(),
                           var11.getY(),
                           var11.getZ(),
                           var11.getX() + 1,
                           var11.getY() + 1,
                           var11.getZ() + 1,
                           -24576,
                           1.0F
                        );
                     }

                     if (var6) {
                        RenderHelper3.m$5(
                           var0,
                           var1,
                           var2,
                           var11.getX() + 0.5,
                           var11.getY() + 0.5,
                           var11.getZ() + 0.5,
                           16.0,
                           48,
                           UtilHelper.m$d(-24576, 0.6F),
                           2.0F
                        );
                     }

                     if (var8) {
                        RenderHelper10.m$0(
                           var11.getX() + 0.5, var11.getY() + 0.5, var11.getZ() + 0.5, -1258315776, 1.0F, 0.0F
                        );
                     }
                  }
               }

               RenderHelper3.m$1(var0);
            }
         }
      }
   }
}
