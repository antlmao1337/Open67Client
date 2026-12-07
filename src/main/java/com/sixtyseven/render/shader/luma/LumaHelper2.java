package com.sixtyseven.render.shader.luma;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.loader.contracts.HitParticlesContract;
import com.sixtyseven.module.impl.HitParticlesModule;
import com.sixtyseven.render.RenderHelper;
import java.util.Deque;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

public final class LumaHelper2 {
   private static final Identifier k = SixtysevenHelper.id("textures/misc/67.png");
   private static final RenderPipeline r = RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
      .withLocation(SixtysevenHelper.id("pipeline/hit_particles_fill"))
      .withCull(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .build();
   private static final RenderLayer b = RenderLayer.of(
      "sixtyseven:hit_particles_fill", RenderSetup.builder(r).translucent().build()
   );
   private static final RenderPipeline X = RenderPipeline.builder(RenderPipelines.RENDERTYPE_LINES_SNIPPET)
      .withLocation(SixtysevenHelper.id("pipeline/hit_particles_lines"))
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .build();
   private static final RenderLayer B = RenderLayer.of("sixtyseven:hit_particles_lines", RenderSetup.builder(X).build());
   private static final float l = 0.5F;
   private static final int O = 20;
   private static final float[] q = new float[21];
   private static final float[] a = new float[21];

   private LumaHelper2() {
   }

   public static void render(Immediate var0, MatrixStack var1, Vec3d var2, HitParticlesModule var3) {
      var var5 = var3.m$4r();
      var var6 = var3.m$5z();
      if (!var5.isEmpty() || !var6.isEmpty()) {
         long var7 = System.nanoTime();

         while (
            !var5.isEmpty()
               && ((HitParticlesModule.NestedLA)var5.peekFirst()).m$0(var7)
                  > ((HitParticlesModule.NestedLA)var5.peekFirst()).lifetime
         ) {
            var5.removeFirst();
         }

         while (!var6.isEmpty() && ((HitParticlesModule.NestedLB)var6.peekFirst()).m$0(var7) > 0.5F) {
            var6.removeFirst();
         }

         if (!var5.isEmpty() || !var6.isEmpty()) {
            Camera var9 = MinecraftClient.getInstance().gameRenderer.getCamera();
            Vector3f var10 = new Vector3f(var9.getHorizontalPlane());
            Vector3f var11 = new Vector3f();
            var10.cross(new Vector3f(0.0F, 1.0F, 0.0F), var11);
            if (var11.lengthSquared() < 1.0E-6F) {
               var11.set(1.0F, 0.0F, 0.0F);
            }

            var11.normalize();
            Vector3f var12 = new Vector3f();
            var11.cross(var10, var12);
            var12.normalize();
            float var13 = var3.m$2m();
            Entry var14 = var1.peek();
            VertexConsumer var15 = var0.getBuffer(B);

            for (HitParticlesModule.NestedLB var17 : var6) {
               k(var15, var14, var2, var11, var12, var17, var7);
               if (false) {
                  break;
               }
            }

            boolean var22 = false;

            for (HitParticlesModule.NestedLA var18 : var5) {
               float var19 = var18.m$0(var7);
               if (!(var19 < 0.0F) && !(var19 > var18.lifetime)) {
                  if (var18.styleId == 2) {
                     k(var15, var14, var2, var11, var12, var18, var19);
                  } else if (var18.styleId == 3) {
                     var22 = true;
                  }
               }
            }

            VertexConsumer var24 = var0.getBuffer(b);

            for (HitParticlesModule.NestedLA var27 : var5) {
               float var20 = var27.m$0(var7);
               if (!(var20 < 0.0F) && !(var20 > var27.lifetime)) {
                  if (var27.styleId == 1) {
                     k(var24, var14, var2, var11, var12, var27, var20, var13);
                  } else if (var27.styleId == 0) {
                     X(var24, var14, var2, var11, var12, var27, var20, var13);
                  }
               }
            }

            var0.draw(b);
            var0.draw(B);
            if (var22) {
               VertexConsumer var26 = var0.getBuffer(RenderLayers.entityTranslucentEmissive(k));

               for (HitParticlesModule.NestedLA var29 : var5) {
                  if (var29.styleId == 3) {
                     float var21 = var29.m$0(var7);
                     if (!(var21 < 0.0F) && !(var21 > var29.lifetime)) {
                        k(var26, var14, var2, var11, var12, var10, var29, var21);
                     }
                  }
               }
            }
         }
      }
   }

   private static void X(
      VertexConsumer var0,
      Entry var1,
      Vec3d var2,
      Vector3f var3,
      Vector3f var4,
      HitParticlesModule.NestedLA var5,
      float var6,
      float var7
   ) {
      float var9 = var6 / var5.lifetime;
      float var10 = l(var9);
      if (!(var10 <= 0.01F)) {
         float var11;
         float var12;
         float var13;
         float var18;
         float var19;
         label18: {
            var11 = (float)(var5.x(var6) - var2.x);
            var12 = (float)(var5.y(var6) - var2.y);
            var13 = (float)(var5.z(var6) - var2.z);
            float var14 = var5.vy - var5.gravity * var6;
            float var15 = var5.vx * var3.x + var14 * var3.y + var5.vz * var3.z;
            float var16 = var5.vx * var4.x + var14 * var4.y + var5.vz * var4.z;
            float var17 = MathHelper.sqrt(var15 * var15 + var16 * var16);
            if (var17 > 1.0E-4F) {
               var18 = var15 / var17;
               var19 = var16 / var17;
               if (true) {
                  break label18;
               }
            }

            var18 = 0.0F;
            var19 = 1.0F;
         }

         float var20 = 0.35F + 0.65F * (1.0F - var9);
         float var21 = 0.28F * var5.size * var20;
         float var22 = 0.055F * var5.size * var20;
         Vector3f var23 = k(var3, var4, var18 * var21, var19 * var21);
         Vector3f var24 = k(var3, var4, -var19 * var22, var18 * var22);
         int var25 = RenderHelper.m$e(RenderHelper.m$b(var5.rgb, 0.55F), var10);
         k(var0, var1, var11, var12, var13, var23, var24, var25);
         if (var7 > 0.01F) {
            float var26 = 0.06F * var5.size * var20 * (1.0F + 0.6F * var7);
            Vector3f var27 = k(var3, var4, var26, var26);
            Vector3f var28 = k(var3, var4, -var26, var26);
            int var29 = RenderHelper.m$e(var5.rgb, var10 * 0.22F * var7);
            k(var0, var1, var11, var12, var13, var27, var28, var29);
         }
      }
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      Vec3d var2,
      Vector3f var3,
      Vector3f var4,
      HitParticlesModule.NestedLA var5,
      float var6,
      float var7
   ) {
      float var8 = var6 / var5.lifetime;
      float var9 = l(var8);
      if (!(var9 <= 0.01F)) {
         float var10 = var8 < 0.2F ? X(var8 / 0.2F) : 1.0F;
         float var11 = 0.16F * var5.size * var10;
         float var12 = (float)(var5.x(var6) - var2.x);
         float var13 = (float)(var5.y(var6) - var2.y);
         float var14 = (float)(var5.z(var6) - var2.z);
         float var15 = 0.18F * MathHelper.sin(var6 * 6.0F + var5.rot);
         int var16 = RenderHelper.m$e(RenderHelper.m$b(var5.rgb, 0.25F), var9);
         k(var0, var1, var3, var4, var12, var13, var14, var11, var15, var16);
         if (var7 > 0.01F) {
            int var17 = RenderHelper.m$e(var5.rgb, var9 * 0.3F * var7);
            k(var0, var1, var3, var4, var12, var13, var14, var11 * (1.35F + 0.35F * var7), var15, var17);
         }
      }
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      Vector3f var2,
      Vector3f var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9
   ) {
      int var11 = 0;

      while (var11 < 20) {
         float var12 = (q[var11] + var8 * a[var11]) * var7;
         float var13 = a[var11] * var7;
         float var14 = (q[var11 + 1] + var8 * a[var11 + 1]) * var7;
         float var15 = a[var11 + 1] * var7;
         k(var0, var1, var4, var5, var6, var9);
         k(
            var0,
            var1,
            var4 + var2.x * var12 + var3.x * var13,
            var5 + var2.y * var12 + var3.y * var13,
            var6 + var2.z * var12 + var3.z * var13,
            var9
         );
         k(
            var0,
            var1,
            var4 + var2.x * var14 + var3.x * var15,
            var5 + var2.y * var14 + var3.y * var15,
            var6 + var2.z * var14 + var3.z * var15,
            var9
         );
         k(var0, var1, var4, var5, var6, var9);
         var11++;
         if (false) {
            break;
         }
      }
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      Vec3d var2,
      Vector3f var3,
      Vector3f var4,
      HitParticlesModule.NestedLA var5,
      float var6
   ) {
      float var8 = var6 / var5.lifetime;
      float var9 = l(var8);
      if (!(var9 <= 0.01F)) {
         float var11;
         float var12;
         float var13;
         float var17;
         float var18;
         float var19;
         float var23;
         float var24;
         label29: {
            float var10 = 0.45F + 0.55F * MathHelper.abs(MathHelper.sin(var6 * 42.0F + var5.rot));
            var9 *= var10;
            var11 = (float)(var5.ox - var2.x);
            var12 = (float)(var5.oy - var2.y);
            var13 = (float)(var5.oz - var2.z);
            float var14 = (float)(var5.x(var6) - var2.x);
            float var15 = (float)(var5.y(var6) - var2.y);
            float var16 = (float)(var5.z(var6) - var2.z);
            var17 = var14 - var11;
            var18 = var15 - var12;
            var19 = var16 - var13;
            float var20 = var17 * var3.x + var18 * var3.y + var19 * var3.z;
            float var21 = var17 * var4.x + var18 * var4.y + var19 * var4.z;
            float var22 = MathHelper.sqrt(var20 * var20 + var21 * var21);
            if (var22 > 1.0E-4F) {
               var23 = -var21 / var22;
               var24 = var20 / var22;
               if (true) {
                  break label29;
               }
            }

            var23 = 1.0F;
            var24 = 0.0F;
         }

         float var25 = 0.16F * var5.size;
         int var26 = RenderHelper.m$e(RenderHelper.m$b(var5.rgb, 0.6F), var9);
         float var27 = 2.4F * var5.size;
         byte var28 = 4;
         float var29 = var11;
         float var30 = var12;
         float var31 = var13;
         int var32 = 1;

         while (var32 <= var28) {
            float var33 = (float)var32 / var28;
            float var34 = MathHelper.sin(var33 * (float) Math.PI);
            float var35 = var32 == var28 ? 0.0F : (k(var5, var32) * 2.0F - 1.0F) * var25 * var34;
            float var36 = var11 + var17 * var33 + (var3.x * var23 + var4.x * var24) * var35;
            float var37 = var12 + var18 * var33 + (var3.y * var23 + var4.y * var24) * var35;
            float var38 = var13 + var19 * var33 + (var3.z * var23 + var4.z * var24) * var35;
            k(var0, var1, var29, var30, var31, var36, var37, var38, var26, var27);
            var29 = var36;
            var30 = var37;
            var31 = var38;
            var32++;
            if (false) {
               break;
            }
         }
      }
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      Vec3d var2,
      Vector3f var3,
      Vector3f var4,
      Vector3f var5,
      HitParticlesModule.NestedLA var6,
      float var7
   ) {
      float var8 = var7 / var6.lifetime;
      float var9 = l(var8);
      if (!(var9 <= 0.01F)) {
         float var10 = var8 < 0.22F ? X(var8 / 0.22F) : 1.0F;
         float var11 = 0.16F * var6.size * var10;
         float var12 = var6.rot + var6.rotSpeed * var7 * 0.5F;
         float var13 = MathHelper.cos(var12);
         float var14 = MathHelper.sin(var12);
         Vector3f var15 = k(var3, var4, var13 * var11, var14 * var11);
         Vector3f var16 = k(var3, var4, -var14 * var11, var13 * var11);
         float var17 = (float)(var6.x(var7) - var2.x);
         float var18 = (float)(var6.y(var7) - var2.y);
         float var19 = (float)(var6.z(var7) - var2.z);
         int var20 = RenderHelper.m$e(var6.rgb, var9);
         float var21 = -var5.x;
         float var22 = -var5.y;
         float var23 = -var5.z;
         k(
            var0,
            var1,
            var17 - var15.x - var16.x,
            var18 - var15.y - var16.y,
            var19 - var15.z - var16.z,
            0.0F,
            0.0F,
            var20,
            var21,
            var22,
            var23
         );
         k(
            var0,
            var1,
            var17 - var15.x + var16.x,
            var18 - var15.y + var16.y,
            var19 - var15.z + var16.z,
            0.0F,
            1.0F,
            var20,
            var21,
            var22,
            var23
         );
         k(
            var0,
            var1,
            var17 + var15.x + var16.x,
            var18 + var15.y + var16.y,
            var19 + var15.z + var16.z,
            1.0F,
            1.0F,
            var20,
            var21,
            var22,
            var23
         );
         k(
            var0,
            var1,
            var17 + var15.x - var16.x,
            var18 + var15.y - var16.y,
            var19 + var15.z - var16.z,
            1.0F,
            0.0F,
            var20,
            var21,
            var22,
            var23
         );
      }
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      Vec3d var2,
      Vector3f var3,
      Vector3f var4,
      HitParticlesModule.NestedLB var5,
      long var6
   ) {
      float var9 = var5.m$0(var6);
      if (!(var9 < 0.0F) && !(var9 >= 0.5F)) {
         float var10 = var9 / 0.5F;
         float var11 = 0.15F + a(var10) * 1.15F;
         float var12 = 0.8F * (1.0F - k(var10));
         int var13 = RenderHelper.m$e(RenderHelper.m$b(var5.rgb, 0.2F), var12);
         float var14 = (float)(var5.x - var2.x);
         float var15 = (float)(var5.y - var2.y);
         float var16 = (float)(var5.z - var2.z);
         byte var17 = 28;
         float var18 = 0.0F;
         float var19 = 0.0F;
         float var20 = 0.0F;
         int var21 = 0;

         while (var21 <= var17) {
            float var22 = (float)var21 / var17 * (float) (Math.PI * 2);
            float var23 = MathHelper.cos(var22) * var11;
            float var24 = MathHelper.sin(var22) * var11;
            float var25 = var14 + var3.x * var23 + var4.x * var24;
            float var26 = var15 + var3.y * var23 + var4.y * var24;
            float var27 = var16 + var3.z * var23 + var4.z * var24;
            if (var21 > 0) {
               k(var0, var1, var18, var19, var20, var25, var26, var27, var13, 2.2F);
            }

            var18 = var25;
            var19 = var26;
            var20 = var27;
            var21++;
            if (false) {
               break;
            }
         }
      }
   }

   private static Vector3f k(Vector3f var0, Vector3f var1, float var2, float var3) {
      return new Vector3f(var0.x * var2 + var1.x * var3, var0.y * var2 + var1.y * var3, var0.z * var2 + var1.z * var3);
   }

   private static void k(
      VertexConsumer var0, Entry var1, float var2, float var3, float var4, Vector3f var5, Vector3f var6, int var7
   ) {
      k(var0, var1, var2 - var5.x - var6.x, var3 - var5.y - var6.y, var4 - var5.z - var6.z, var7);
      k(var0, var1, var2 + var5.x - var6.x, var3 + var5.y - var6.y, var4 + var5.z - var6.z, var7);
      k(var0, var1, var2 + var5.x + var6.x, var3 + var5.y + var6.y, var4 + var5.z + var6.z, var7);
      k(var0, var1, var2 - var5.x + var6.x, var3 - var5.y + var6.y, var4 - var5.z + var6.z, var7);
   }

   private static void k(VertexConsumer var0, Entry var1, float var2, float var3, float var4, int var5) {
      var0.vertex(var1, var2, var3, var4).color(var5);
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
      Vector3f var11 = new Vector3f(var5 - var2, var6 - var3, var7 - var4);
      if (var11.lengthSquared() > 1.0E-9F) {
         var11.normalize();
      } else {
         var11.set(0.0F, 1.0F, 0.0F);
      }

      var0.vertex(var1, var2, var3, var4).color(var8).normal(var1, var11).lineWidth(var9);
      var0.vertex(var1, var5, var6, var7).color(var8).normal(var1, var11).lineWidth(var9);
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      float var8,
      float var9,
      float var10
   ) {
      var0.vertex(var1, var2, var3, var4)
         .color(var7)
         .texture(var5, var6)
         .overlay(OverlayTexture.DEFAULT_UV)
         .light(15728880)
         .normal(var1, var8, var9, var10);
   }

   private static float k(HitParticlesModule.NestedLA var0, int var1) {
      float var2 = MathHelper.sin((float)(var0.ox * 12.9898 + var0.oz * 78.233 + var0.rot * 3.17 + var1 * 43.123))
         * 43758.547F;
      return var2 - MathHelper.floor(var2);
   }

   private static float l(float var0) {
      HitParticlesContract var1 = HitParticlesModule.m$25().m$1s();
      return var1 == null ? 0.0F : var1.fadeAlpha(var0);
   }

   private static float b(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   private static float k(float var0) {
      var0 = b(var0);
      return var0 * var0;
   }

   private static float a(float var0) {
      var0 = b(var0);
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private static float X(float var0) {
      var0 = b(var0);
      float var1 = 2.4F;
      float var2 = var1 + 1.0F;
      float var3 = var0 - 1.0F;
      return 1.0F + var2 * var3 * var3 * var3 + var1 * var3 * var3;
   }

   static {
      for (int var6 = 0; var6 <= 20; var6++) {
         double var7 = var6 / 20.0 * Math.PI * 2.0;
         double var9 = 16.0 * Math.pow(Math.sin(var7), 3.0);
         double var11 = 13.0 * Math.cos(var7)
            - 5.0 * Math.cos(2.0 * var7)
            - 2.0 * Math.cos(3.0 * var7)
            - Math.cos(4.0 * var7);
         q[var6] = (float)(var9 / 17.0);
         a[var6] = (float)(var11 / 17.0);
      }
   }
}
