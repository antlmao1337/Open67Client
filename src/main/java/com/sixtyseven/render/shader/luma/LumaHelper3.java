package com.sixtyseven.render.shader.luma;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.loader.contracts.JumpCirclesContract;
import com.sixtyseven.module.impl.JumpCirclesModule;
import com.sixtyseven.render.RenderHelper;
import java.util.Deque;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

public final class LumaHelper3 {
   private static final Identifier O = SixtysevenHelper.id("textures/misc/67.png");
   private static final Identifier l = SixtysevenHelper.id("textures/misc/ring.png");
   private static final float X = 0.25F;
   private static final float B = 0.4F;
   private static final float k = 0.45F;
   private static final float a = 10.0F;
   private static final float b = 0.6F;

   private LumaHelper3() {
   }

   public static void render(Immediate var0, MatrixStack var1, Vec3d var2, JumpCirclesModule var3) {
      var var5 = var3.m$11();
      if (!var5.isEmpty()) {
         long var6 = System.nanoTime();
         float var8 = Math.max(0.1F, var3.lifetime.m$7());

         while (!var5.isEmpty() && ((JumpCirclesModule.NestedLA)var5.peekFirst()).m$0(var6) > var8) {
            var5.removeFirst();
         }

         if (!var5.isEmpty()) {
            float var9 = var3.size.m$7();
            int var10 = k(var3);
            int var11 = RenderHelper.m$b(var10, 0.6F);
            VertexConsumer var12 = var0.getBuffer(RenderLayers.entityTranslucentEmissive(O));

            for (JumpCirclesModule.NestedLA var14 : var5) {
               k(var1, var12, var14, var2, var6, var8, var9, var10, var11);
            }

            if (var3.shockwave.on()) {
               VertexConsumer var16 = var0.getBuffer(RenderLayers.entityTranslucentEmissive(l));

               for (JumpCirclesModule.NestedLA var15 : var5) {
                  k(var1, var16, var15, var2, var6, var9, var10);
                  if (false) {
                     break;
                  }
               }
            }
         }
      }
   }

   private static void k(
      MatrixStack var0,
      VertexConsumer var1,
      JumpCirclesModule.NestedLA var2,
      Vec3d var3,
      long var4,
      float var6,
      float var7,
      int var8,
      int var9
   ) {
      float var11;
      float var12;
      float var13;
      label19: {
         var11 = var2.m$0(var4);
         if (var11 < 0.25F) {
            float var14 = var11 / 0.25F;
            var12 = l(var14);
            var13 = b(Math.min(1.0F, var14 * 2.0F));
            if (true) {
               break label19;
            }
         }

         if (var11 > var6 - 0.4F) {
            float var18 = (var11 - (var6 - 0.4F)) / 0.4F;
            var12 = k(b(var18), 1.0F, 1.3F);
            var13 = 1.0F - k(var18);
            if (true) {
               break label19;
            }
         }

         var12 = 1.0F;
         var13 = 1.0F;
      }

      float var19 = 0.5F + 0.5F * MathHelper.sin(var11 * 10.0F);
      var13 *= 0.82F + 0.18F * var19;
      int var15 = RenderHelper.m$6(var8, var9, var19 * 0.35F);
      int var16 = RenderHelper.m$e(var15, var13);
      var0.push();
      var0.translate(var2.x - var3.x, var2.y + var2.yLift - var3.y, var2.z - var3.z);
      var0.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - var2.yawDegrees));
      k(var0.peek(), var1, 0.5F * var7 * var12, var16);
      var0.pop();
   }

   private static void k(
      MatrixStack var0,
      VertexConsumer var1,
      JumpCirclesModule.NestedLA var2,
      Vec3d var3,
      long var4,
      float var6,
      int var7
   ) {
      float var8 = var2.m$0(var4);
      if (!(var8 >= 0.45F)) {
         float var9 = var8 / 0.45F;
         float var10 = k(b(var9), 0.35F, 2.2F) * var6;
         float var11 = 0.85F * (1.0F - k(var9));
         int var12 = RenderHelper.m$e(var7, var11);
         var0.push();
         var0.translate(var2.x - var3.x, var2.y + var2.yLift * 0.5F + 0.004F - var3.y, var2.z - var3.z);
         k(var0.peek(), var1, var10, var12);
         var0.pop();
      }
   }

   private static int k(JumpCirclesModule var0) {
      if (var0.rainbow.on()) {
         float var1 = (float)(System.currentTimeMillis() % 4000L) / 4000.0F;
         return MathHelper.hsvToRgb(var1, 0.75F, 1.0F) & 16777215;
      } else {
         return var0.m$h();
      }
   }

   private static void k(Entry var0, VertexConsumer var1, float var2, int var3) {
      k(var0, var1, -var2, -var2, 0.0F, 0.0F, var3);
      k(var0, var1, -var2, var2, 0.0F, 1.0F, var3);
      k(var0, var1, var2, var2, 1.0F, 1.0F, var3);
      k(var0, var1, var2, -var2, 1.0F, 0.0F, var3);
   }

   private static void k(Entry var0, VertexConsumer var1, float var2, float var3, float var4, float var5, int var6) {
      var1.vertex(var0, var2, 0.0F, var3)
         .color(var6)
         .texture(var4, var5)
         .overlay(OverlayTexture.DEFAULT_UV)
         .light(15728880)
         .normal(var0, 0.0F, 1.0F, 0.0F);
   }

   private static float X(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   private static float k(float var0, float var1, float var2) {
      return var1 + (var2 - var1) * var0;
   }

   private static float b(float var0) {
      var0 = X(var0);
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private static float k(float var0) {
      var0 = X(var0);
      return var0 * var0;
   }

   private static float l(float var0) {
      JumpCirclesContract var1 = JumpCirclesModule.m$25().m$1s();
      return var1 == null ? 0.0F : var1.easeOutBack(var0);
   }
}
