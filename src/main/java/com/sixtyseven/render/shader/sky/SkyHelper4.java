package com.sixtyseven.render.shader.sky;

import com.sixtyseven.render.RenderHelper;
import java.util.Random;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

final class SkyHelper4 {
   private static final float O = 8.0F;
   private static final float q = 0.19F;
   private static final float a = 0.72F;
   private static final float k = 0.075F;
   private static final float K = 0.34F;
   private static final Random B = new Random();
   private static float b;
   private static float l = 1.0F;
   private static float h;
   private static float r = -1.0F;
   private static float n = 24.0F;
   private static final float[] X = new float[3];

   private SkyHelper4() {
   }

   static void m$0() {
      n = 0.0F;
      r = -1.0F;
   }

   static boolean direction(float[] var0) {
      if (r < 0.0F) {
         return false;
      } else {
         var0[0] = b;
         var0[1] = l;
         var0[2] = h;
         return true;
      }
   }

   static void render(Immediate var0, float var1, float var2, float var3) {
      if (r < 0.0F) {
         n -= var1;
         if (n > 0.0F) {
            return;
         }

         k();
      }

      r += var1;
      if (r >= 8.0F) {
         r = -1.0F;
         n = 30.0F + 42.0F * B.nextFloat();
      } else {
         float var5 = 1.0F - var3;
         if (!(var5 <= 0.01F)) {
            float var6 = r / 8.0F;
            X[0] = b;
            X[1] = l;
            X[2] = h;
            SkyHelper12.m$3(X, (float)Math.cos(var2), (float)Math.sin(var2));
            int var7 = SkyHelper.m$4();
            int var8 = RenderHelper.m$6(var7, -1, 0.72F);
            if (var6 > 0.19F) {
               float var9 = (var6 - 0.19F) / 0.81F;
               float var10 = 0.34F * (1.0F - var9) * (1.0F - var9) * var5;
               if (var10 > 0.004F) {
                  float var11 = 0.075F * (1.6F + 2.6F * var9) * 100.0F;
                  VertexConsumer var12 = var0.getBuffer(Rings2.sky("nebula", true));
                  SkyHelper12.m$4(var12, X[0], X[1], X[2], var11, var11, var9 * 0.7F, var7, var10);
                  var0.draw();
               }
            }

            if (var6 > 0.19F && var6 < 0.72F) {
               float var14 = (var6 - 0.19F) / 0.53000003F;
               float var16 = 1.0F - (1.0F - var14) * (1.0F - var14);
               float var19 = 0.58F * (1.0F - var14) * (1.0F - var14) * SkyHelper.m$2(0.0F, 0.08F, var14) * var5;
               if (var19 > 0.004F) {
                  float var23 = 0.34F * (0.1F + 0.9F * var16) * 100.0F;
                  VertexConsumer var13 = var0.getBuffer(Rings2.sky("shockwave", true));
                  SkyHelper12.m$4(
                     var13, X[0], X[1], X[2], var23, var23, 0.0F, RenderHelper.m$6(var7, SkyHelper.m$3(), 0.45F), var19
                  );
                  var0.draw();
               }
            }

            float var15;
            float var17;
            label38: {
               if (var6 < 0.19F) {
                  float var20 = var6 / 0.19F;
                  var15 = 0.22F + 1.9F * var20 * var20 * var20;
                  var17 = 0.3F + 0.7F * var20 * var20;
                  if (true) {
                     break label38;
                  }
               }

               float var21 = (var6 - 0.19F) / 0.81F;
               var15 = 0.15F + 2.12F * (float)Math.exp(-var21 * 5.5F);
               var17 = (float)Math.exp(-var21 * 4.0F);
            }

            var17 *= var5;
            if (var17 > 0.004F) {
               float var22 = 0.075F * var15 * 100.0F;
               VertexConsumer var24 = var0.getBuffer(Rings2.sky("nova", true));
               SkyHelper12.m$4(var24, X[0], X[1], X[2], var22, var22, r * 0.1F, var8, var17);
               var0.draw();
            }
         }
      }
   }

   private static void k() {
      float var0 = 0.45F + 0.5F * B.nextFloat();
      float var1 = (float)Math.sqrt(Math.max(0.0F, 1.0F - var0 * var0));
      float var2 = B.nextFloat() * (float) (Math.PI * 2);
      b = var1 * (float)Math.cos(var2);
      l = var0;
      h = var1 * (float)Math.sin(var2);
      r = 0.0F;
   }
}
