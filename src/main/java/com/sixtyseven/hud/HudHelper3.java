package com.sixtyseven.hud;

import com.sixtyseven.config.Pink;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InvalidFont;
import com.sixtyseven.ui.UiHelper2;

public final class HudHelper3 {
   public static final float RADIUS = 10.0F;
   public static final float RADIUS_INNER = 6.0F;
   public static final float LINE = 22.0F;
   public static final float SIZE_VALUE = 14.0F;
   public static final float SIZE_BODY = 13.5F;
   public static final float SIZE_SMALL = 11.5F;
   public static final float SIZE_MICRO = 10.0F;
   public static final int FACE_TOP = RenderHelper.m$e(-15331043, 0.9F);
   public static final int FACE_BOTTOM = RenderHelper.m$e(-15922670, 0.9F);
   public static final int TEXT = -790792;
   public static final int MUTED = -6515539;
   public static final int QUIET = -9344641;
   public static final int WELL = -788068852;
   private static final float[] k = new float[]{0.0F, 0.2F, 0.45F, 0.7F, 1.0F};
   private static final int[] X = new int[]{-495247, -682653, -278748, -6039177, -11870592};

   private HudHelper3() {
   }

   public static int m$4() {
      return UiHelper2.m$0();
   }

   public static float m$6(RenderHelper2 var0, InvalidFont var1, String var2, float var3, float var4, float var5) {
      return var0.m$16(var1, var2, var3, var4, var5, UiHelper2.m$0(), UiHelper2.accent(), false);
   }

   public static float m$5(RenderHelper2 var0, InvalidFont var1, String var2, float var3, float var4, float var5) {
      return var0.m$16(var1, var2, var3, var4, var5, UiHelper2.m$0(), UiHelper2.accent(), true);
   }

   public static boolean m$0(HudHelper3.CallbackLA var0) {
      return var0.backgroundEnabled() && Pink.m$0().hudBackgrounds;
   }

   public static void m$1(
      RenderHelper2 var0, HudHelper3.CallbackLA var1, float var2, float var3, float var4, float var5, float var6
   ) {
      if (m$0(var1)) {
         m$7(var0, var2, var3, var4, var5, var6);
      }
   }

   public static void m$7(RenderHelper2 var0, float var1, float var2, float var3, float var4, float var5) {
      var0.m$y(var1, var2 + 1.0F, var3, var4, var5, 4.0F, 939524096);
      m$3(var0, var1, var2, var3, var4, var5);
   }

   public static void m$3(RenderHelper2 var0, float var1, float var2, float var3, float var4, float var5) {
      var0.m$s(var1, var2, var3, var4, var5, FACE_TOP, FACE_BOTTOM);
   }

   public static void m$3(
      RenderHelper2 var0, float var1, float var2, float var3, float var4, float var5, int var6, float var7
   ) {
      var0.m$s(
         var1,
         var2,
         var3,
         var4,
         var5,
         RenderHelper.m$6(FACE_TOP, var6, var7),
         RenderHelper.m$6(FACE_BOTTOM, var6, var7)
      );
   }

   public static void m$9(RenderHelper2 var0, float var1, float var2, float var3, float var4, float var5) {
      var0.m$p(var1, var2, var3, var4, var5, -788068852);
      var0.m$12(var1, var2, var3, var4, var5, 1.0F, 1929379840);
   }

   public static int m$2(float var0) {
      float var2 = Math.max(0.0F, Math.min(1.0F, var0));

      for (int var3 = 1; var3 < k.length; var3++) {
         if (var2 <= k[var3]) {
            float var4 = (var2 - k[var3 - 1]) / (k[var3] - k[var3 - 1]);
            return RenderHelper.m$6(X[var3 - 1], X[var3], var4);
         }
      }

      return X[X.length - 1];
   }

   public static void m$8(
      RenderHelper2 var0, InvalidFont var1, String var2, float var3, float var4, float var5, int var6
   ) {
      float var7 = var0.width(var1, var2, var5, true);
      var0.m$15(
         var1,
         var2,
         var3 - var7 + 1.0F,
         var4 + 1.0F,
         var5,
         RenderHelper.m$e(-16777216, 0.85F * RenderHelper.m$0(var6) / 255.0F),
         true
      );
      var0.m$15(var1, var2, var3 - var7, var4, var5, var6, true);
   }

   public interface CallbackLA {
      boolean backgroundEnabled();
   }
}
