package com.sixtyseven.audio.effects;

import com.sixtyseven.legacy.render.RenderHelper10;
import net.minecraft.util.math.Vec3d;

public final class EffectsHelper3 {
   public static void m$0(Vec3d var0, int var1, float var2) {
      RenderHelper10.add(var0.x, var0.y, var0.z, var1, 1.0F, var2);
   }

   public static void m$1(Vec3d var0, int var1) {
      RenderHelper10.m$0(var0.x, var0.y, var0.z, var1, 1.0F, 0.0F);
   }
}
