package com.sixtyseven.legacy.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.sixtyseven.legacy.util.UtilHelper;
import com.sixtyseven.module.Keybind;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

public final class RenderHelper2 {
   private static final RenderPipeline k = RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
      .withLocation("sixsevenclient/pipeline/flat_fill")
      .withCull(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .build();
   public static final RenderLayer FILL = RenderLayer.of(
      "sixsevenclient:flat_fill", RenderSetup.builder(k).translucent().build()
   );
   private static final RenderPipeline X = RenderPipeline.builder(RenderPipelines.RENDERTYPE_LINES_SNIPPET)
      .withLocation("sixsevenclient/pipeline/flat_lines")
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .build();
   public static final RenderLayer LINES = RenderLayer.of("sixsevenclient:flat_lines", RenderSetup.builder(X).build());

   private RenderHelper2() {
   }

   public static void m$1(
      Immediate var0,
      MatrixStack var1,
      Vec3d var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      int var13
   ) {
      VertexConsumer var16 = var0.getBuffer(FILL);
      Entry var17 = var1.peek();
      float var18 = (float)(var3 - var2.x);
      boolean var14 = false;
      float var19 = (float)(var5 - var2.z);
      float var20 = (float)(var7 - var2.x);
      float var21 = (float)(var9 - var2.z);
      float var22 = (float)(var11 - var2.y);
      var16.vertex(var17, var18, var22, var19).color(var13);
      var16.vertex(var17, var18, var22, var21).color(var13);
      var16.vertex(var17, var20, var22, var21).color(var13);
      var16.vertex(var17, var20, var22, var19).color(var13);
      if (var14) {
         int var15 = 0;
         Keybind.r = ++var15;
      }
   }

   public static void m$0(
      Immediate var0,
      MatrixStack var1,
      Vec3d var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      int var13,
      float var14
   ) {
      VertexConsumer var15 = var0.getBuffer(LINES);
      Entry var16 = var1.peek();
      Vector3f var17 = new Vector3f((float)(var7 - var3), 0.0F, (float)(var9 - var5)).normalize();
      var15.vertex(var16, (float)(var3 - var2.x), (float)(var11 - var2.y), (float)(var5 - var2.z))
         .color(var13)
         .normal(var16, var17)
         .lineWidth(var14);
      var15.vertex(var16, (float)(var7 - var2.x), (float)(var11 - var2.y), (float)(var9 - var2.z))
         .color(var13)
         .normal(var16, var17)
         .lineWidth(var14);
   }

   public static void m$3(
      Immediate var0, MatrixStack var1, Vec3d var2, double var3, double var5, double var7, double var9, int var11
   ) {
      k(var0, var1, var2, var3, var5, var7, var9, var11);
      int var12 = UtilHelper.m$d(var11, 1.0F);
      m$0(var0, var1, var2, var3 - var9, var5, var3, var5 - var9, var7, var12, 2.0F);
      m$0(var0, var1, var2, var3, var5 - var9, var3 + var9, var5, var7, var12, 2.0F);
      m$0(var0, var1, var2, var3 + var9, var5, var3, var5 + var9, var7, var12, 2.0F);
      m$0(var0, var1, var2, var3, var5 + var9, var3 - var9, var5, var7, var12, 2.0F);
   }

   private static void k(
      Immediate var0, MatrixStack var1, Vec3d var2, double var3, double var5, double var7, double var9, int var11
   ) {
      VertexConsumer var12 = var0.getBuffer(FILL);
      Entry var13 = var1.peek();
      float var14 = (float)(var7 - var2.y);
      var12.vertex(var13, (float)(var3 - var9 - var2.x), var14, (float)(var5 - var2.z)).color(var11);
      var12.vertex(var13, (float)(var3 - var2.x), var14, (float)(var5 - var9 - var2.z)).color(var11);
      var12.vertex(var13, (float)(var3 + var9 - var2.x), var14, (float)(var5 - var2.z)).color(var11);
      var12.vertex(var13, (float)(var3 - var2.x), var14, (float)(var5 + var9 - var2.z)).color(var11);
   }

   public static void m$2(Immediate var0) {
      var0.draw(FILL);
      var0.draw(LINES);
   }
}
