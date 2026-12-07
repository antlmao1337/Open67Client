package com.sixtyseven.render.shader;

import com.sixtyseven.hud.Fps;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class ShaderHelper {
   private static final Matrix4f k = new Matrix4f();
   private static final Matrix4f r = new Matrix4f();
   private static final Matrix4f b = new Matrix4f();
   private static final Vector4f X = new Vector4f();
   private static Vec3d B = Vec3d.ZERO;
   private static int l;
   private static int O;
   private static float q;
   private static boolean a;

   private ShaderHelper() {
   }

   public static void m$1(Matrix4f var0, Matrix4f var1, float var2) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      Camera var5 = var4.gameRenderer.getCamera();
      if (var5 != null && var0 != null && var1 != null) {
         k.set(var1).mul(var0);
         r.set(var0);
         b.set(var1);
         B = var5.getCameraPos();
         Framebuffer var6 = var4.getFramebuffer();
         l = var6.textureWidth;
         O = var6.textureHeight;
         q = var2;
         a = true;
      } else {
         a = false;
      }
   }

   public static boolean valid() {
      return a && MinecraftClient.getInstance().world != null;
   }

   public static Matrix4f m$6() {
      return r;
   }

   public static Matrix4f m$5() {
      return b;
   }

   public static float m$2() {
      return q;
   }

   public static Vec3d m$0() {
      return B;
   }

   public static float[] m$4(double var0, double var2, double var4) {
      if (!a) {
         return null;
      } else {
         X.set((float)(var0 - B.x), (float)(var2 - B.y), (float)(var4 - B.z), 1.0F);
         k.transform(X);
         if (X.w <= 1.0E-4F) {
            return null;
         } else {
            float var6 = X.x / X.w;
            float var7 = X.y / X.w;
            return new float[]{(var6 * 0.5F + 0.5F) * l, (0.5F - var7 * 0.5F) * O};
         }
      }
   }

   public static float[] m$3(double var0, double var2, double var4) {
      float[] var6 = m$4(var0, var2, var4);
      if (var6 == null) {
         return null;
      } else {
         float var7 = Fps.uiScale();
         return new float[]{var6[0] / var7, var6[1] / var7};
      }
   }
}
