package com.sixtyseven.render.shader.sky;

import com.sixtyseven.module.impl.SkyModule;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

final class SkyHelper8 {
   private static final float k = -0.3F;
   private static final float X = -0.16F;

   private SkyHelper8() {
   }

   static void render(Immediate var0, float var1, float var2) {
      float var3 = (1.0F - var2) * (0.35F + 0.65F * SkyModule.m$2l());
      if (!(var3 <= 0.01F)) {
         int var4 = SkyHelper.m$4();
         VertexConsumer var5 = var0.getBuffer(Rings2.m$7());
         k(var5, var1, -0.3F, 0.46F, 0.2F * var3, var4);
         k(var5, var1, -0.16F, 0.19F, 0.34F * var3, var4);
         var0.draw();
      }
   }

   private static void k(VertexConsumer var0, float var1, float var2, float var3, float var4, int var5) {
      float var6 = (float)Math.sin(var2);
      float var7 = (float)Math.cos(var2);
      float var8 = var7 * (float)Math.cos(var1);
      float var9 = var7 * (float)Math.sin(var1);
      SkyHelper12.m$0(var0, var8, var6, var9, 100.0F * var3, var5, var4);
   }
}
