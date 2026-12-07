package com.sixtyseven.audio.internal;

import com.sixtyseven.legacy.render.RenderHelper3;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class InternalHelper {
   private static Immediate l;
   private static MatrixStack k;
   private static Vec3d a;
   private static final InternalHelper.NestedLB b = new InternalHelper.NestedLB();

   public static void m$0(Immediate var0, MatrixStack var1, Vec3d var2) {
      l = var0;
      k = var1;
      a = var2;
   }

   public static void m$2() {
      l = null;
      k = null;
      a = null;
   }

   public static InternalHelper.NestedLB m$1(BlockPos var0, DrawStyle var1) {
      return m$1(new Box(var0), var1);
   }

   public static InternalHelper.NestedLB m$1(Box var0, DrawStyle var1) {
      if (l != null) {
         if (var1.hasFill()) {
            RenderHelper3.m$0(l, k, a, var0.minX, var0.minY, var0.minZ, var0.maxX, var0.maxY, var0.maxZ, var1.fill());
         }

         if (var1.hasStroke()) {
            RenderHelper3.m$4(
               l,
               k,
               a,
               var0.minX,
               var0.minY,
               var0.minZ,
               var0.maxX,
               var0.maxY,
               var0.maxZ,
               var1.stroke(),
               var1.strokeWidth()
            );
         }
      }

      return b;
   }

   public static final class NestedLB {
      public InternalHelper.NestedLB m$0() {
         return this;
      }
   }
}
