package com.sixtyseven.legacy.render;

import com.sixtyseven.render.shader.ShaderHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class RenderHelper5 {
   public static boolean m$1() {
      return ShaderHelper.valid();
   }

   public static Vec3d m$0() {
      return ShaderHelper.m$0();
   }

   public static float m$2() {
      return ShaderHelper.m$2();
   }

   public static Matrix4f m$6() {
      return ShaderHelper.m$6();
   }

   public static Matrix4f m$5() {
      return ShaderHelper.m$5();
   }

   public static float m$3() {
      return m$5().m00();
   }

   public static float m$4() {
      return m$5().m11();
   }
}
