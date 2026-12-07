package com.sixtyseven.legacy.render;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.Vec3d;

public final class RenderHelper3 {
   private RenderHelper3() {
   }

   public static void m$4(
      Immediate var0,
      MatrixStack var1,
      Vec3d var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      int var15,
      float var16
   ) {
      int var17 = var15 >>> 24;
      if (var17 != 0) {
         VertexConsumer var18 = var0.getBuffer(RenderHelper2.LINES);
         Entry var19 = var1.peek();
         float var20 = (float)(var3 - var2.x);
         float var21 = (float)(var5 - var2.y);
         float var22 = (float)(var7 - var2.z);
         float var23 = (float)(var9 - var2.x);
         float var24 = (float)(var11 - var2.y);
         float var25 = (float)(var13 - var2.z);
         X(var18, var19, var20, var21, var22, var23, var24, var25, var15, var16);
      }
   }

   private static void X(
      VertexConsumer var0,
      Entry var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      float var9
   ) {
      k(var0, var1, var2, var3, var4, var5, var3, var4, var8, var9);
      k(var0, var1, var5, var3, var4, var5, var3, var7, var8, var9);
      k(var0, var1, var5, var3, var7, var2, var3, var7, var8, var9);
      k(var0, var1, var2, var3, var7, var2, var3, var4, var8, var9);
      k(var0, var1, var2, var6, var4, var5, var6, var4, var8, var9);
      k(var0, var1, var5, var6, var4, var5, var6, var7, var8, var9);
      k(var0, var1, var5, var6, var7, var2, var6, var7, var8, var9);
      k(var0, var1, var2, var6, var7, var2, var6, var4, var8, var9);
      k(var0, var1, var2, var3, var4, var2, var6, var4, var8, var9);
      k(var0, var1, var5, var3, var4, var5, var6, var4, var8, var9);
      k(var0, var1, var5, var3, var7, var5, var6, var7, var8, var9);
      k(var0, var1, var2, var3, var7, var2, var6, var7, var8, var9);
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
      double var13,
      int var15
   ) {
      if (var15 >>> 24 != 0) {
         VertexConsumer var16 = var0.getBuffer(RenderHelper2.FILL);
         Entry var17 = var1.peek();
         float var18 = (float)(var3 - var2.x);
         float var19 = (float)(var5 - var2.y);
         float var20 = (float)(var7 - var2.z);
         float var21 = (float)(var9 - var2.x);
         float var22 = (float)(var11 - var2.y);
         float var23 = (float)(var13 - var2.z);
         k(var16, var17, var15, var18, var19, var20, var21, var19, var20, var21, var19, var23, var18, var19, var23);
         k(var16, var17, var15, var18, var22, var20, var18, var22, var23, var21, var22, var23, var21, var22, var20);
         k(var16, var17, var15, var18, var19, var20, var18, var22, var20, var21, var22, var20, var21, var19, var20);
         k(var16, var17, var15, var18, var19, var23, var21, var19, var23, var21, var22, var23, var18, var22, var23);
         k(var16, var17, var15, var18, var19, var20, var18, var19, var23, var18, var22, var23, var18, var22, var20);
         k(var16, var17, var15, var21, var19, var20, var21, var22, var20, var21, var22, var23, var21, var19, var23);
      }
   }

   public static void m$2(
      Immediate var0,
      MatrixStack var1,
      Vec3d var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      int var15,
      int var16,
      int var17,
      boolean var18,
      float var19
   ) {
      var16 = Math.clamp((long)var16, 0, 255);
      var17 = Math.clamp((long)var17, 0, 255);
      if (var16 != 0 || var17 != 0) {
         Entry var20 = var1.peek();
         float var21 = (float)(var3 - var2.x);
         float var22 = (float)(var5 - var2.y);
         float var23 = (float)(var7 - var2.z);
         float var24 = (float)(var9 - var2.x);
         float var25 = (float)(var11 - var2.y);
         float var26 = (float)(var13 - var2.z);
         int var27 = var16 << 24 | var15 & 16777215;
         int var28 = var17 << 24 | var15 & 16777215;
         if (var18) {
            VertexConsumer var32 = var0.getBuffer(RenderHelper2.FILL);
            k(var32, var20, var27, var21, var22, var23, var24, var22, var23, var24, var22, var26, var21, var22, var26);
            k(var32, var20, var28, var21, var25, var23, var21, var25, var26, var24, var25, var26, var24, var25, var23);
            k(
               var32,
               var20,
               var21,
               var22,
               var23,
               var24,
               var22,
               var23,
               var24,
               var25,
               var23,
               var21,
               var25,
               var23,
               var27,
               var28
            );
            k(
               var32,
               var20,
               var24,
               var22,
               var23,
               var24,
               var22,
               var26,
               var24,
               var25,
               var26,
               var24,
               var25,
               var23,
               var27,
               var28
            );
            k(
               var32,
               var20,
               var24,
               var22,
               var26,
               var21,
               var22,
               var26,
               var21,
               var25,
               var26,
               var24,
               var25,
               var26,
               var27,
               var28
            );
            k(
               var32,
               var20,
               var21,
               var22,
               var26,
               var21,
               var22,
               var23,
               var21,
               var25,
               var23,
               var21,
               var25,
               var26,
               var27,
               var28
            );
         } else {
            VertexConsumer var29 = var0.getBuffer(RenderHelper2.LINES);
            k(var29, var20, var21, var22, var23, var24, var22, var23, var27, var19);
            k(var29, var20, var24, var22, var23, var24, var22, var26, var27, var19);
            k(var29, var20, var24, var22, var26, var21, var22, var26, var27, var19);
            k(var29, var20, var21, var22, var26, var21, var22, var23, var27, var19);
            k(var29, var20, var21, var25, var23, var24, var25, var23, var28, var19);
            k(var29, var20, var24, var25, var23, var24, var25, var26, var28, var19);
            k(var29, var20, var24, var25, var26, var21, var25, var26, var28, var19);
            k(var29, var20, var21, var25, var26, var21, var25, var23, var28, var19);
            k(var29, var20, var21, var22, var23, var21, var25, var23, var27, var28, var19);
            k(var29, var20, var24, var22, var23, var24, var25, var23, var27, var28, var19);
            k(var29, var20, var24, var22, var26, var24, var25, var26, var27, var28, var19);
            k(var29, var20, var21, var22, var26, var21, var25, var26, var27, var28, var19);
         }
      }
   }

   public static void m$3(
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
      if (var13 >>> 24 != 0) {
         VertexConsumer var15 = var0.getBuffer(RenderHelper2.LINES);
         Entry var16 = var1.peek();
         float var17 = (float)(var3 - var2.x);
         float var18 = (float)(var5 - var2.y);
         float var19 = (float)(var7 - var2.z);
         float var20 = (float)(var9 - var2.x);
         float var21 = (float)(var11 - var2.z);
         k(var15, var16, var17, var18, var19, var20, var18, var19, var13, var14);
         k(var15, var16, var20, var18, var19, var20, var18, var21, var13, var14);
         k(var15, var16, var20, var18, var21, var17, var18, var21, var13, var14);
         k(var15, var16, var17, var18, var21, var17, var18, var19, var13, var14);
      }
   }

   public static void m$5(
      Immediate var0,
      MatrixStack var1,
      Vec3d var2,
      double var3,
      double var5,
      double var7,
      double var9,
      int var11,
      int var12,
      float var13
   ) {
      VertexConsumer var15 = var0.getBuffer(RenderHelper2.LINES);
      Entry var16 = var1.peek();
      float var17 = (float)(var5 - var2.y);
      double var18 = var3 + var9;
      double var20 = var7;
      int var22 = 1;

      while (var22 <= var11) {
         double var23 = (Math.PI * 2) * var22 / var11;
         double var25 = var3 + Math.cos(var23) * var9;
         double var27 = var7 + Math.sin(var23) * var9;
         k(
            var15,
            var16,
            (float)(var18 - var2.x),
            var17,
            (float)(var20 - var2.z),
            (float)(var25 - var2.x),
            var17,
            (float)(var27 - var2.z),
            var12,
            var13
         );
         var18 = var25;
         var20 = var27;
         var22++;
         if (false) {
            break;
         }
      }
   }

   public static void m$1(Immediate var0) {
      RenderHelper2.m$2(var0);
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
      float var9
   ) {
      k(var0, var1, var2, var3, var4, var5, var6, var7, var8, var8, var9);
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
      float var10
   ) {
      float var17;
      float var18;
      float var19;
      label11: {
         var17 = var5 - var2;
         var18 = var6 - var3;
         var19 = var7 - var4;
         float var15 = var17 * var17 + var18 * var18 + var19 * var19;
         if (var15 > 1.0E-9F) {
            float var16 = 1.0F / (float)Math.sqrt(var15);
            var17 *= var16;
            var18 *= var16;
            var19 *= var16;
            if (true) {
               break label11;
            }
         }

         var17 = 0.0F;
         var18 = 1.0F;
         var19 = 0.0F;
      }

      var0.vertex(var1, var2, var3, var4).color(var8).normal(var1, var17, var18, var19).lineWidth(var10);
      var0.vertex(var1, var5, var6, var7).color(var9).normal(var1, var17, var18, var19).lineWidth(var10);
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      int var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14
   ) {
      var0.vertex(var1, var3, var4, var5).color(var2);
      var0.vertex(var1, var6, var7, var8).color(var2);
      var0.vertex(var1, var9, var10, var11).color(var2);
      var0.vertex(var1, var12, var13, var14).color(var2);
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
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      int var14,
      int var15
   ) {
      var0.vertex(var1, var2, var3, var4).color(var14);
      var0.vertex(var1, var5, var6, var7).color(var14);
      var0.vertex(var1, var8, var9, var10).color(var15);
      var0.vertex(var1, var11, var12, var13).color(var15);
      var0.vertex(var1, var2, var3, var4).color(var14);
      var0.vertex(var1, var11, var12, var13).color(var15);
      var0.vertex(var1, var8, var9, var10).color(var15);
      var0.vertex(var1, var5, var6, var7).color(var14);
   }
}
