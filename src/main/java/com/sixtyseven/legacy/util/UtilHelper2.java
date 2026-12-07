package com.sixtyseven.legacy.util;

import java.util.Random;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class UtilHelper2 {
   private double X;
   private double b;
   private final Random k = new Random();

   public void m$3() {
      this.X = this.b = 0.0;
   }

   public static double[] m$2(MinecraftClient var0, Vec3d var1, boolean var2) {
      Vec3d var3 = var1.subtract(var0.player.getEyePos());
      float var4 = (float)Math.toDegrees(Math.atan2(var3.z, var3.x)) - 90.0F;
      float var5 = (float)(-Math.toDegrees(Math.atan2(var3.y, var3.horizontalLength())));
      return new double[]{
         MathHelper.wrapDegrees(var4 - var0.player.getYaw()), var2 ? var5 - var0.player.getPitch() : 0.0
      };
   }

   public static boolean m$0(MinecraftClient var0, Vec3d var1) {
      double[] var2 = m$2(var0, var1, true);
      return Math.abs(var2[0]) < 0.35 && Math.abs(var2[1]) < 0.35;
   }

   public double[] m$1(
      MinecraftClient var1, Vec3d var2, double var3, double var5, boolean var7, double var8, double var10, double var12
   ) {
      if (Double.isFinite(var8) && !(var8 <= 0.0) && Double.isFinite(var10) && Double.isFinite(var12)) {
         double[] var14 = m$2(var1, var2, var7);
         double var15 = var14[0];
         double var17 = var14[1];
         if (Math.abs(var15) < 0.35 && Math.abs(var17) < 0.35) {
            return null;
         } else {
            double var19 = 1.0 - Math.exp(-(11.0 - var5) * 3.0 * var8);
            double var21 = (40.0 + var3 * 80.0) * var8;
            double var23 = MathHelper.clamp(var15 * var19 * this.k(), -var21, var21);
            double var25 = MathHelper.clamp(var17 * var19 * 0.85 * this.k(), -var21, var21);
            double var27 = 1.0 / (1.0 + (Math.abs(var10) + Math.abs(var12)) * 0.02);
            var23 *= var27;
            var25 *= var27;
            double var29 = var1.options.getMouseSensitivity().getValue() * 0.6 + 0.2;
            double var31 = var29 * var29 * var29 * 1.2;
            if (var31 <= 1.0E-6) {
               return null;
            } else {
               double var33 = var23 / var31;
               double var35 = var25 / var31;
               if (var1.options.getInvertMouseX().getValue()) {
                  var33 = -var33;
               }

               if (var1.options.getInvertMouseY().getValue()) {
                  var35 = -var35;
               }

               this.X += var33;
               this.b += var35;
               long var37 = (long)this.X;
               long var39 = (long)this.b;
               this.X -= var37;
               this.b -= var39;
               return var37 == 0L && var39 == 0L ? null : new double[]{var37, var39};
            }
         }
      } else {
         this.m$3();
         return null;
      }
   }

   private double k() {
      return 0.9 + this.k.nextDouble() * 0.2;
   }
}
