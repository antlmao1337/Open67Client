package com.sixtyseven.ui.clickgui.cards;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper2;
import java.util.Locale;
import net.minecraft.client.texture.TextureSetup;

public final class You {
   public static final int STAR = -2055622;

   private You() {
   }

   public static void m$4(RenderHelper2 var0, boolean var1, float var2, float var3, float var4, int var5) {
      TextureSetup var6 = var0.m$18(
         SixtysevenHelper.id(var1 ? "textures/gui/star_sdf.png" : "textures/gui/heart_sdf.png"), true
      );
      float var7 = var4 * 0.125F;
      var0.m$x(
         var6,
         var2 - var4 / 2.0F - var7,
         var3 - var4 / 2.0F - var7,
         var4 + 2.0F * var7,
         var4 + 2.0F * var7,
         var5,
         var5,
         0.0F
      );
   }

   public static void m$5(
      RenderHelper2 var0, boolean var1, boolean var2, float var3, float var4, float var5, int var6, float var7
   ) {
      float var9 = var5 * (1.0F + 0.3F * var7);
      if (var2) {
         m$4(var0, var1, var3, var4, var9, var6);
      } else {
         var0.icon(var1 ? '\ue176' : '\ue0f2', var3, var4, var9, var6);
      }
   }

   public static float m$8(long var0) {
      if (var0 != 0L && !AnimationHelper3.m$2()) {
         float var2 = (float)(System.currentTimeMillis() - var0) / (420.0F / AnimationHelper3.speed());
         if (!(var2 <= 0.0F) && !(var2 >= 1.0F)) {
            return var2 < 0.3F
               ? AnimationInterface.OUT_CUBIC.apply(var2 / 0.3F)
               : 1.0F - AnimationInterface.IN_OUT_CUBIC.apply((var2 - 0.3F) / 0.7F);
         } else {
            return 0.0F;
         }
      } else {
         return 0.0F;
      }
   }

   public static float m$7(RenderHelper2 var0, String var1, float var2) {
      boolean var3 = var2 > 30.0F;
      return (var3 ? 12 : 9) + (var3 ? 15 : 14) + 6
         + var0.width(InterRegular.SEMIBOLD, var1, var3 ? 12.0F : 11.5F, true)
         + (var3 ? 13 : 10);
   }

   public static void m$6(
      RenderHelper2 var0, float var1, float var2, float var3, String var4, boolean var5, float var6, float var7
   ) {
      boolean var9 = var3 > 30.0F;
      float var10 = m$7(var0, var4, var3);
      float var11 = var9 ? 10.0F : 9.0F;
      if (var5) {
         var0.m$p(var1, var2, var10, var3, var11, UiHelper2.accent(0.1F + 0.04F * var6));
      } else {
         var0.m$p(var1, var2, var10, var3, var11, RenderHelper.m$e(-1, 0.045F * var6));
         if (var9) {
            var0.m$12(var1, var2, var10, var3, var11, 1.0F, 318767103);
         }
      }

      float var12 = var9 ? 15.0F : 14.0F;
      float var13 = var1 + (var9 ? 12 : 9) + var12 / 2.0F;
      m$5(
         var0,
         false,
         var5,
         var13,
         var2 + var3 / 2.0F,
         var12,
         var5 ? UiHelper2.accent() : RenderHelper.m$6(-9344641, -790792, var6),
         var7
      );
      var0.m$15(
         InterRegular.SEMIBOLD,
         var4,
         var13 + var12 / 2.0F + 6.0F,
         var2 + var3 / 2.0F,
         var9 ? 12.0F : 11.5F,
         var5 ? UiHelper2.m$0() : RenderHelper.m$6(-5791816, -790792, var6),
         true
      );
   }

   public static void m$3(RenderHelper2 var0, float var1, float var2, float var3, boolean var4, float var5, float var6) {
      boolean var7 = var3 > 30.0F;
      float var8 = var7 ? 10.0F : 9.0F;
      var0.m$p(var1, var2, var3, var3, var8, RenderHelper.m$e(-1, 0.045F * var5));
      if (var7) {
         var0.m$12(var1, var2, var3, var3, var8, 1.0F, 318767103);
      }

      m$5(
         var0,
         true,
         var4,
         var1 + var3 / 2.0F,
         var2 + var3 / 2.0F,
         var7 ? 15.0F : 14.0F,
         var4 ? -2055622 : RenderHelper.m$6(-9344641, -790792, var5),
         var6
      );
   }

   public static void m$2(
      RenderHelper2 var0, float var1, float var2, float var3, float var4, boolean var5, boolean var6
   ) {
      int var7 = UiHelper2.m$c(1.04F);
      int var8 = RenderHelper.m$e(var7, 0.0F);
      if (var5) {
         var0.m$s(var1, var2, var3, 16.0F, 0.0F, var7, var8);
      }

      if (var6) {
         var0.m$s(var1, var2 + var4 - 26.0F, var3, 26.0F, 0.0F, var8, var7);
      }
   }

   public static float you(RenderHelper2 var0, float var1, float var2) {
      String var3 = "YOU";
      float var4 = var0.width(InterRegular.BOLD, var3, 9.0F) + 10.0F;
      var0.m$p(var1, var2 - 8.0F, var4, 16.0F, 5.0F, UiHelper2.accent(0.12F));
      var0.m$14(InterRegular.BOLD, var3, var1 + var4 / 2.0F, var2, 9.0F, UiHelper2.m$0());
      return var4;
   }

   public static float m$9(RenderHelper2 var0, float var1, float var2, int var3, int var4, String var5) {
      int var7 = 0;

      while (var7 < var4) {
         var0.m$5(var1 + 3.0F + var7 * 10, var2, 3.0F, var7 < var3 ? UiHelper2.accent() : 536870911);
         var7++;
         if (false) {
            break;
         }
      }

      float var8 = var4 * 10 - 4;
      return var8 + 8.0F + var0.m$15(InterRegular.REGULAR, var5, var1 + var8 + 8.0F, var2, 11.5F, -9344641);
   }

   public static float m$a(RenderHelper2 var0, int var1, String var2) {
      return var1 * 10 - 4 + 8 + var0.width(InterRegular.REGULAR, var2, 11.5F);
   }

   public static String m$1(int var0) {
      return var0 >= 100000 ? Math.round(var0 / 1000.0F) + "k" : String.format(Locale.ROOT, "%,d", var0);
   }

   public static String uses(int var0) {
      if (var0 >= 10000) {
         return Math.round(var0 / 1000.0F) + "k";
      } else if (var0 >= 1000) {
         String var1 = String.format(Locale.ROOT, "%.1f", var0 / 1000.0F);
         return (var1.endsWith(".0") ? var1.substring(0, var1.length() - 2) : var1) + "k";
      } else {
         return String.valueOf(var0);
      }
   }

   public static String m$0(long var0) {
      long var2 = Math.max(0L, (System.currentTimeMillis() - var0) / 1000L);
      if (var2 < 60L) {
         return "just now";
      } else if (var2 < 3600L) {
         return var2 / 60L + " min ago";
      } else if (var2 < 86400L) {
         return var2 / 3600L + " h ago";
      } else {
         long var4 = var2 / 86400L;
         if (var4 == 1L) {
            return "yesterday";
         } else if (var4 < 30L) {
            return var4 + " days ago";
         } else {
            long var6 = var4 / 30L;
            return var6 == 1L ? "a month ago" : var6 + " months ago";
         }
      }
   }
}
