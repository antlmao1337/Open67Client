package com.sixtyseven.render.shader.luma;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.module.impl.TargetEspModule;
import com.sixtyseven.render.RenderHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

public final class Helix {
   private static final int X = 80;
   private static final RenderLayer b = k("target_esp", DepthTestFunction.LEQUAL_DEPTH_TEST);
   private static final RenderLayer k = k("target_esp_through", DepthTestFunction.NO_DEPTH_TEST);

   private Helix() {
   }

   private static RenderLayer k(String var0, DepthTestFunction var1) {
      RenderPipeline var2 = RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
         .withLocation(SixtysevenHelper.id("pipeline/" + var0))
         .withCull(false)
         .withDepthWrite(false)
         .withDepthTestFunction(var1)
         .build();
      return RenderLayer.of("sixtyseven:" + var0, RenderSetup.builder(var2).translucent().build());
   }

   public static void render(Immediate var0, MatrixStack var1, Vec3d var2, TargetEspModule var3) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      float var5 = var4.getRenderTickCounter().getTickProgress(false);
      var3.m$6w(var4, var5, System.nanoTime());
      if (!var4.options.hudHidden && (var3.m$1f() != null || var3.m$4j() != null)) {
         RenderLayer var6 = var3.throughWalls.on() ? k : b;
         VertexConsumer var7 = var0.getBuffer(var6);
         k(var7, var1, var2, var3, var3.m$4j(), var5);
         k(var7, var1, var2, var3, var3.m$1f(), var5);
         var0.draw(var6);
      }
   }

   private static void k(
      VertexConsumer var0,
      MatrixStack var1,
      Vec3d var2,
      TargetEspModule var3,
      TargetEspModule.NestedLA var4,
      float var5
   ) {
      if (var4 != null && !(var4.m$0() < 0.003F)) {
         PlayerEntity var7 = var4.player;
         float var8 = var3.m$c();
         float var9 = var3.pulse.on() ? MathHelper.sin(var8 * 2.4F) : 0.0F;
         float var10 = var4.m$0() * var3.opacity.m$7() / 100.0F * (0.94F + var9 * 0.06F);
         float var11 = var3.scale.m$7() * (0.86F + var4.m$0() * 0.14F) * (1.0F + var9 * 0.018F);
         float var12 = Math.max(var7.getWidth() * 0.5F, 0.3F) + 0.3F;
         float var13 = Math.max(0.5F, var7.getHeight());
         Vec3d var14 = var7.getLerpedPos(var5);
         var1.push();

         try {
            var1.translate(var14.x - var2.x, var14.y - var2.y + var13 * 0.5, var14.z - var2.z);
            var1.scale(var11, var11, var11);
            var1.translate(0.0, -var13 * 0.5, 0.0);
            if (var3.style.is("Helix")) {
               k(var0, var1.peek(), var3, var7, var12, var13, var8, var10);
            } else if (var3.style.is("Scan")) {
               X(var0, var1.peek(), var3, var7, var12, var13, var8, var10);
            } else {
               k(var0, var1, var3, var7, var12, var13, var8, var10);
            }
         } finally {
            var1.pop();
         }
      }
   }

   private static void k(
      VertexConsumer var0,
      MatrixStack var1,
      TargetEspModule var2,
      PlayerEntity var3,
      float var4,
      float var5,
      float var6,
      float var7
   ) {
      int var9 = 0;

      while (var9 < 2) {
         float var10 = var9 == 0 ? 1.0F : -1.0F;
         var1.push();
         var1.translate(0.0F, var5 * (var9 == 0 ? 0.43F : 0.63F), 0.0F);
         var1.multiply(RotationAxis.POSITIVE_Y.rotation(var6 * 0.35F * var10 + var9 * 1.5F));
         var1.multiply(RotationAxis.POSITIVE_X.rotation(var10 * Math.min(0.58F, var5 * 0.3F)));
         float var11 = var6 * var10 * 1.15F + var9 * (float) Math.PI;
         k(var0, var1.peek(), var2, var3, var4 + var9 * 0.055F, 0.0F, var11, 5.152212F, 0.018F, var7, var9 * 0.5F);
         if (var2.crystals.on()) {
            float var12 = var4 + var9 * 0.055F;
            var1.push();
            var1.translate(MathHelper.cos(var11) * var12, 0.0F, MathHelper.sin(var11) * var12);
            var1.multiply(RotationAxis.POSITIVE_Y.rotation(var6 * 1.8F * var10));
            k(var0, var1.peek(), var2.m$4o(var3, var9 * 0.5F), 0.075F, var7);
            var1.pop();
         }

         var1.pop();
         var9++;
         if (false) {
            break;
         }
      }

      var9 = 0;

      while (var9 < 4) {
         k(
            var0,
            var1.peek(),
            var2,
            var3,
            var4 * 0.92F,
            0.04F,
            var9 * (float) (Math.PI / 2) - var6 * 0.25F,
            0.8F,
            0.008F,
            var7 * 0.36F,
            var9 * 0.25F
         );
         var9++;
         if (false) {
            break;
         }
      }
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      TargetEspModule var2,
      PlayerEntity var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10
   ) {
      int var12 = Math.max(12, Math.round(80.0F * var7 / (float) (Math.PI * 2)));
      float var13 = var2.glow.m$7() / 100.0F;

      for (int var14 = 0; var14 < var12; var14++) {
         float var15 = (float)var14 / var12;
         float var16 = (var14 + 1.0F) / var12;
         float var17 = var6 + var7 * var15;
         float var18 = var6 + var7 * var16;
         float var19 = var7 >= 6.2821856F ? 1.0F : Math.min(1.0F, Math.min(var15, 1.0F - var15) * 14.0F);
         float var20 = var7 >= 6.2821856F ? 1.0F : Math.min(1.0F, Math.min(var16, 1.0F - var16) * 14.0F);
         int var21 = k(var2.m$4o(var3, var10 + var15), var9 * var19);
         int var22 = k(var2.m$4o(var3, var10 + var16), var9 * var20);
         float var23 = var4 - var8;
         float var24 = var4 + var8;
         float var25 = var8 * 0.5F;
         k(
            var0,
            var1,
            var17,
            var18,
            var23,
            var4,
            var5,
            var5 + var25,
            RenderHelper.m$b(var21, 0.45F),
            RenderHelper.m$b(var22, 0.45F),
            var21,
            var22
         );
         k(
            var0,
            var1,
            var17,
            var18,
            var4,
            var24,
            var5 + var25,
            var5,
            var21,
            var22,
            RenderHelper.m$b(var21, 0.35F),
            RenderHelper.m$b(var22, 0.35F)
         );
         k(var0, var1, var17, var18, var23, var4, var5, var5 - var25, var21, var22, var21, var22);
         k(var0, var1, var17, var18, var4, var24, var5 - var25, var5, var21, var22, var21, var22);
         if (var13 > 0.0F) {
            int var26 = k(var21, var13 * 0.27F);
            int var27 = k(var22, var13 * 0.27F);
            float var28 = 0.035F + var13 * 0.065F;
            k(
               var0,
               var1,
               var17,
               var18,
               var24,
               var24 + var28,
               var5,
               var5,
               var26,
               var27,
               var26 & 16777215,
               var27 & 16777215
            );
            k(
               var0,
               var1,
               var17,
               var18,
               var23 - var28,
               var23,
               var5,
               var5,
               var26 & 16777215,
               var27 & 16777215,
               var26,
               var27
            );
         }
      }
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      TargetEspModule var2,
      PlayerEntity var3,
      float var4,
      float var5,
      float var6,
      float var7
   ) {
      float var9 = var2.glow.m$7() / 100.0F;
      int var10 = 0;

      label28:
      while (var10 < 2) {
         for (int var11 = 0; var11 < 80; var11++) {
            float var12 = var11 / 80.0F;
            float var13 = (var11 + 1.0F) / 80.0F;
            float var14 = var6 * 1.4F + var12 * (float) (Math.PI * 2) * 1.25F + var10 * (float) Math.PI;
            float var15 = var6 * 1.4F + var13 * (float) (Math.PI * 2) * 1.25F + var10 * (float) Math.PI;
            float var16 = 0.07F + var12 * var5;
            float var17 = 0.07F + var13 * var5;
            int var18 = k(var2.m$4o(var3, var12 + var10 * 0.5F), var7 * MathHelper.sin(var12 * (float) Math.PI));
            int var19 = k(var2.m$4o(var3, var13 + var10 * 0.5F), var7 * MathHelper.sin(var13 * (float) Math.PI));
            k(
               var0,
               var1,
               var4,
               var14,
               var15,
               var16 - 0.018F,
               var17 - 0.018F,
               var16 + 0.018F,
               var17 + 0.018F,
               var18,
               var19,
               RenderHelper.m$b(var18, 0.4F),
               RenderHelper.m$b(var19, 0.4F)
            );
            if (false) {
               continue label28;
            }

            if (var9 > 0.0F) {
               int var20 = k(var18, var9 * 0.3F);
               int var21 = k(var19, var9 * 0.3F);
               k(
                  var0,
                  var1,
                  var4,
                  var14,
                  var15,
                  var16 - 0.1F,
                  var17 - 0.1F,
                  var16 - 0.018F,
                  var17 - 0.018F,
                  var20 & 16777215,
                  var21 & 16777215,
                  var20,
                  var21
               );
               k(
                  var0,
                  var1,
                  var4,
                  var14,
                  var15,
                  var16 + 0.018F,
                  var17 + 0.018F,
                  var16 + 0.1F,
                  var17 + 0.1F,
                  var20,
                  var21,
                  var20 & 16777215,
                  var21 & 16777215
               );
            }
         }

         var10++;
      }
   }

   private static void X(
      VertexConsumer var0,
      Entry var1,
      TargetEspModule var2,
      PlayerEntity var3,
      float var4,
      float var5,
      float var6,
      float var7
   ) {
      float var9 = var6 * 1.7F;
      float var10 = 0.06F + (0.5F - MathHelper.cos(var9) * 0.5F) * var5;
      float var11 = -MathHelper.sin(var9) * Math.min(0.48F, var5 * 0.3F);
      int var12 = 0;

      while (true) {
         if (var12 < 80) {
            float var13 = var12 / 80.0F;
            float var14 = (var12 + 1.0F) / 80.0F;
            int var15 = k(var2.m$4o(var3, var13), var7 * 0.2F);
            int var16 = k(var2.m$4o(var3, var14), var7 * 0.2F);
            if (false) {
               break;
            }

            k(
               var0,
               var1,
               var4,
               var13 * (float) (Math.PI * 2),
               var14 * (float) (Math.PI * 2),
               var10,
               var10,
               var10 + var11,
               var10 + var11,
               var15,
               var16,
               var15 & 16777215,
               var16 & 16777215
            );
            var12++;
            if (true) {
               continue;
            }
         }

         k(var0, var1, var2, var3, var4, var10, 0.0F, (float) (Math.PI * 2), 0.021F, var7, 0.0F);
         k(
            var0,
            var1,
            var2,
            var3,
            var4 * 1.06F,
            0.045F,
            var6 * 0.5F,
            (float) (Math.PI * 8.0 / 5.0),
            0.009F,
            var7 * 0.3F,
            0.5F
         );
         break;
      }
   }

   private static void k(VertexConsumer var0, Entry var1, int var2, float var3, float var4) {
      int var6 = 0;

      while (var6 < 4) {
         float var7 = var6 * (float) (Math.PI / 2);
         float var8 = (var6 + 1) * (float) (Math.PI / 2);
         float var9 = MathHelper.cos(var7) * var3;
         float var10 = MathHelper.sin(var7) * var3;
         float var11 = MathHelper.cos(var8) * var3;
         float var12 = MathHelper.sin(var8) * var3;
         int var13 = k(RenderHelper.m$b(var2, var6 * 0.12F), var4);
         int var14 = k(RenderHelper.m$b(var2, 0.7F), var4);
         k(var0, var1, 0.0F, var3 * 1.8F, 0.0F, var14);
         k(var0, var1, var9, 0.0F, var10, var13);
         k(var0, var1, var11, 0.0F, var12, var13);
         k(var0, var1, 0.0F, var3 * 1.8F, 0.0F, var14);
         k(var0, var1, 0.0F, -var3 * 1.8F, 0.0F, var13);
         k(var0, var1, var11, 0.0F, var12, var13);
         k(var0, var1, var9, 0.0F, var10, var14);
         k(var0, var1, 0.0F, -var3 * 1.8F, 0.0F, var13);
         var6++;
         if (false) {
            break;
         }
      }
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      int var9,
      int var10,
      int var11
   ) {
      k(var0, var1, MathHelper.cos(var2) * var4, var6, MathHelper.sin(var2) * var4, var8);
      k(var0, var1, MathHelper.cos(var3) * var4, var6, MathHelper.sin(var3) * var4, var9);
      k(var0, var1, MathHelper.cos(var3) * var5, var7, MathHelper.sin(var3) * var5, var11);
      k(var0, var1, MathHelper.cos(var2) * var5, var7, MathHelper.sin(var2) * var5, var10);
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10,
      int var11,
      int var12
   ) {
      k(var0, var1, MathHelper.cos(var3) * var2, var5, MathHelper.sin(var3) * var2, var9);
      k(var0, var1, MathHelper.cos(var4) * var2, var6, MathHelper.sin(var4) * var2, var10);
      k(var0, var1, MathHelper.cos(var4) * var2, var8, MathHelper.sin(var4) * var2, var12);
      k(var0, var1, MathHelper.cos(var3) * var2, var7, MathHelper.sin(var3) * var2, var11);
   }

   private static void k(VertexConsumer var0, Entry var1, float var2, float var3, float var4, int var5) {
      var0.vertex(var1, var2, var3, var4).color(var5);
   }

   private static int k(int var0, float var1) {
      return RenderHelper.m$e(var0, (var0 >>> 24) / 255.0F * var1);
   }
}
