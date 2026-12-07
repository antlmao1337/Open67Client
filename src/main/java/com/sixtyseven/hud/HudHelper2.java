package com.sixtyseven.hud;

import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper2;
import java.util.Locale;

public final class HudHelper2 {
   private static final float k = 9.0F;
   private static final float X = 5.0F;

   private HudHelper2() {
   }

   public static float width(RenderHelper2 var0, String var1, String var2, boolean var3) {
      float var4 = 18.0F + var0.width(InterRegular.SEMIBOLD, var1, 14.0F, true);
      if (var3) {
         var4 += 20.0F;
      }

      if (!var2.isEmpty()) {
         var4 += 5.0F
            + (k(var2) ? var0.width(InterRegular.SEMIBOLD, var2, 14.0F) : var0.width(InterRegular.MEDIUM, var2, 11.5F));
      }

      return var4;
   }

   private static boolean k(String var0) {
      return var0.equals(var0.toUpperCase(Locale.ROOT));
   }

   public static void m$0(
      RenderHelper2 var0,
      float var1,
      float var2,
      float var3,
      boolean var4,
      int var5,
      String var6,
      String var7,
      int var8
   ) {
      float var9 = var2 + var3 / 2.0F;
      float var10 = var1 + 9.0F;
      if (var4) {
         var0.icon(var5, var10 + 7.0F, var9, 13.0F, UiHelper2.m$0());
         var10 += 20.0F;
      }

      boolean var12 = !var7.isEmpty();
      if (var12 && k(var7)) {
         var10 += HudHelper3.m$6(var0, InterRegular.SEMIBOLD, var7, var10, var9, 14.0F) + 5.0F;
      }

      var10 += var0.m$15(InterRegular.SEMIBOLD, var6, var10, var9, 14.0F, var8, true);
      if (var12 && !k(var7)) {
         var0.m$15(InterRegular.MEDIUM, var7, var10 + 5.0F, var9, 11.5F, -6515539);
      }
   }
}
