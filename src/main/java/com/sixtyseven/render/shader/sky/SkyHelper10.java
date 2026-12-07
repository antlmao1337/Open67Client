package com.sixtyseven.render.shader.sky;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.module.impl.SkyModule;
import com.sixtyseven.render.RenderHelper;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.dimension.DimensionType.Skybox;
import org.joml.Vector4f;

public final class SkyHelper10 {
   private static final float k = (float) (Math.PI * 2);
   private static final float r = 0.0052359877F;
   private static boolean b;
   private static float X;
   private static float B;
   private static double l;
   private static long O;
   private static final float[] q = new float[3];
   private static final float[] a = new float[3];

   private SkyHelper10() {
   }

   private static void k(float var0) {
      float var1 = 0.14F;
      float var2 = (float)Math.cos(var1);
      a[0] = var2 * (float)Math.cos(var0);
      a[1] = (float)Math.sin(var1);
      a[2] = var2 * (float)Math.sin(var0);
   }

   public static float[] m$c() {
      return SkyHelper2.direction(q) ? k(q) : null;
   }

   public static float[] m$f() {
      if (!SkyHelper4.direction(q)) {
         return null;
      } else {
         SkyHelper12.m$3(q, (float)Math.cos(B), (float)Math.sin(B));
         return k(q);
      }
   }

   public static void m$h() {
      SkyHelper4.m$0();
   }

   public static float[] m$7() {
      Gas.m$0(q);
      return k(q);
   }

   public static float[] m$4() {
      Rock.m$0(q);
      return k(q);
   }

   public static float[] m$1() {
      Ice.m$0(q);
      return k(q);
   }

   public static float[] m$5() {
      Ocean.m$0(q);
      return k(q);
   }

   public static float[] m$i() {
      Volcanic.m$0(q);
      return k(q);
   }

   public static float[] m$3() {
      return SkyHelper7.m$0(q) ? k(q) : null;
   }

   private static float[] k(float[] var0) {
      float var1 = (float)Math.toDegrees(-Math.asin(Math.clamp(var0[1], -1.0F, 1.0F)));
      float var2 = (float)Math.toDegrees(Math.atan2(-var0[0], var0[2]));
      return new float[]{var2, var1};
   }

   public static void m$2() {
      SkyHelper2.m$2();
   }

   public static void m$6() {
      SkyHelper2.m$3();
   }

   public static void m$0() {
      SkyHelper2.m$0();
   }

   public static void m$8() {
      SkyHelper2.m$4();
   }

   public static float[] m$b() {
      return SkyHelper2.m$1();
   }

   public static void m$e() {
      SkyHelper7.m$1();
   }

   public static boolean m$d() {
      if (!b && Rings2.m$4() && SkyModule.m$63()) {
         ClientWorld var0 = MinecraftClient.getInstance().world;
         return var0 != null && var0.getDimension().skybox() == Skybox.OVERWORLD;
      } else {
         return false;
      }
   }

   public static void m$a() {
      try {
         MinecraftClient var0 = MinecraftClient.getInstance();
         ClientWorld var1 = var0.world;
         if (var1 == null) {
            return;
         }

         float var2 = k();
         float var3 = var0.getRenderTickCounter().getTickProgress(false);
         float var4 = var1.getRainGradient(var3) * 0.85F;
         Immediate var5 = Rings2.source();
         SkyHelper16.render(var5);
         if (SkyModule.m$3o()) {
            SkyHelper6.render(var5, B, var4);
         }

         if (SkyModule.m$3x()) {
            SkyHelper13.render(var5, B, X, var4);
         }

         if (SkyModule.m$2y()) {
            SkyHelper8.render(var5, B, var4);
         }

         if (SkyModule.m$66()) {
            SkyHelper3.render(var5, B, X, var4);
         }

         k(B);
         if (SkyModule.m$4z()) {
            Gas.render(var5, l, a, var4);
         }

         if (SkyModule.m$3q()) {
            Rock.render(var5, l, a, var4);
         }

         if (SkyModule.m$2z()) {
            Ice.render(var5, l, a, var4);
         }

         if (SkyModule.m$3y()) {
            Ocean.render(var5, l, a, var4);
         }

         if (SkyModule.m$70()) {
            Volcanic.render(var5, l, a, var4);
         }

         if (SkyModule.m$6a()) {
            SkyHelper4.render(var5, var2, B, var4);
         }

         if (SkyModule.m$60()) {
            SkyHelper7.render(var5, var2, SkyModule.m$3m(), var4);
         }

         if (SkyModule.m$5j()) {
            SkyHelper2.render(var5, var2 * SkyModule.m$3u(), var4);
         }
      } catch (Throwable var6) {
         k("sky", var6);
      }
   }

   private static float k() {
      long var0 = System.nanoTime();
      float var2 = O == 0L ? 0.0F : (float)Math.min((var0 - O) / 1.0E9, 0.1);
      O = var0;
      if (MinecraftClient.getInstance().isPaused()) {
         var2 = 0.0F;
      }

      l = l + var2 * SkyModule.m$3u();
      X += var2;
      if (X > 3600.0F) {
         X -= 3600.0F;
      }

      B = B + 0.0052359877F * SkyModule.m$3u() * var2;
      if (B > (float) (Math.PI * 2)) {
         B -= (float) (Math.PI * 2);
      }

      return var2;
   }

   public static void m$9(Immediate var0, MatrixStack var1, Vec3d var2, WorldRenderState var3) {
      if (!b && Rings2.m$4() && SkyModule.m$4s()) {
         MinecraftClient var4 = MinecraftClient.getInstance();
         ClientWorld var5 = var4.world;
         if (var5 != null) {
            try {
               Camera var6 = var4.gameRenderer.getCamera();
               if (!var6.isReady()) {
                  return;
               }

               SkyHelper11.render(Rings2.m$2(), var6, var5);
            } catch (Throwable var7) {
               k("motes", var7);
            }
         }
      }
   }

   public static void m$g(Vector4f var0, Camera var1) {
      if (m$d() && var1.getSubmersionType() == CameraSubmersionType.NONE) {
         float var2 = SkyModule.m$1y();
         if (!(var2 <= 0.001F)) {
            int var3 = SkyHelper.at(0.045F);
            var0.x = var0.x + (RenderHelper.m$9(var3) / 255.0F - var0.x) * var2;
            var0.y = var0.y + (RenderHelper.m$5(var3) / 255.0F - var0.y) * var2;
            var0.z = var0.z + (RenderHelper.m$2(var3) / 255.0F - var0.z) * var2;
         }
      }
   }

   private static void k(String var0, Throwable var1) {
      b = true;
      SixtysevenHelper.LOG.error("Sky ({}) crashed; disabling it for this session", var0, var1);
   }
}
