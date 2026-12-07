package com.sixtyseven.render.shader.sky;

import com.sixtyseven.render.RenderHelper;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

final class SkyHelper13 {
   private static final int k = 3;
   private static final float[] r = new float[]{0.62F, 2.94F, 4.78F};
   private static final float[] b = new float[]{0.26F, -0.95F, 0.09F};
   private static final float[] X = new float[]{0.15F, 0.22F, 0.115F};
   private static final float[] B = new float[]{0.1F, 0.62F, 0.35F};
   private static final float[] l = new float[]{0.0F, 2.1F, 4.3F};
   private static final float[] O = new float[]{0.26F, 0.2F, 0.3F};
   private static final int q = -8762400;
   private static final float[] a = new float[3];

   private SkyHelper13() {
   }

   static void render(Immediate var0, float var1, float var2, float var3) {
      float var5 = 1.0F - var3;
      if (!(var5 <= 0.01F)) {
         float var6 = (float)Math.cos(var1);
         float var7 = (float)Math.sin(var1);
         int var8 = SkyHelper.m$4();
         VertexConsumer var9 = var0.getBuffer(Rings2.sky("nebula", true));
         int var10 = 0;

         while (true) {
            if (var10 < 3) {
               SkyHelper6.m$0(r[var10], b[var10], a);
               SkyHelper12.m$3(a, var6, var7);
               float var11 = 1.0F + 0.11F * (float)Math.sin(var2 * 0.105F + l[var10]);
               float var12 = 0.66F + 0.34F * (float)Math.sin(var2 * 0.071F + l[var10] * 1.7F);
               float var13 = X[var10] * var11 * 100.0F;
               int var14 = RenderHelper.m$6(var8, -8762400, B[var10]);
               if (false) {
                  break;
               }

               SkyHelper12.m$4(
                  var9, a[0], a[1], a[2], var13, var13, var2 * 0.012F + l[var10], var14, O[var10] * var12 * var5
               );
               var10++;
               if (true) {
                  continue;
               }
            }

            var0.draw();
            break;
         }
      }
   }
}
