package com.sixtyseven.render.shader.sky;

import com.sixtyseven.loader.contracts.SkyContract;
import com.sixtyseven.module.impl.SkyModule;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.ui.UiHelper2;

public final class SkyHelper {
   private static final int k = -16382966;
   private static final int X = -15265750;

   private SkyHelper() {
   }

   public static int m$4() {
      return SkyModule.m$6x() ? UiHelper2.accent() : SkyModule.m$18();
   }

   public static int m$1() {
      return RenderHelper.m$6(-16382966, m$4(), 0.06F);
   }

   public static int dusk() {
      return RenderHelper.m$6(-15265750, m$4(), 0.28F);
   }

   public static int m$0() {
      return RenderHelper.m$6(m$4(), -1, 0.1F + 0.16F * SkyModule.m$2l());
   }

   public static int m$5() {
      return RenderHelper.m$6(-16382966, m$4(), 0.08F);
   }

   public static int m$3() {
      return RenderHelper.m$6(UiHelper2.m$0(), -1, 0.45F);
   }

   public static int at(float var0) {
      int var1 = m$0();
      if (var0 < 0.0F) {
         float var6 = m$2(0.0F, 0.35F, -var0);
         return RenderHelper.m$6(var1, m$5(), var6);
      } else {
         float var2 = SkyModule.m$1i();
         float var3 = SkyModule.m$2l();
         SkyContract var4 = SkyModule.m$25().m$1s();
         if (var4 == null) {
            return var1;
         } else {
            int var5 = RenderHelper.m$6(m$1(), dusk(), var4.toDusk(var0, var2));
            return RenderHelper.m$6(var5, var1, var4.toHorizon(var0, var2, var3));
         }
      }
   }

   static float m$2(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }
}
