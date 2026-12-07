package com.sixtyseven.ui.components;

import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.render.font.InvalidFont;
import com.sixtyseven.ui.UiHelper2;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntConsumer;

public final class ComponentsHelper7 {
   public static final int BUTTON_DEFAULT = 0;
   public static final int BUTTON_PRIMARY = 1;
   public static final int BUTTON_DANGER = 2;
   public static final int BUTTON_GHOST = 3;

   private ComponentsHelper7() {
   }

   public static void m$7(
      RenderHelper2 var0, float var1, float var2, float var3, float var4, float var5, int var6, float var7
   ) {
      if (var7 > 0.0F) {
         var0.m$y(
            var1,
            var2 + 12.0F * var7,
            var3,
            var4,
            var5,
            22.0F * var7,
            RenderHelper.m$e(-16777216, 0.45F * Math.min(1.0F, var7))
         );
         var0.m$y(var1, var2 + 2.0F, var3, var4, var5, 4.0F, RenderHelper.m$e(-16777216, 0.25F));
      }

      var0.m$p(var1, var2, var3, var4, var5, var6);
      var0.m$13(var1, var2, var3, var4, var5, 1.0F, 654311423, 184549375);
   }

   public static void m$b(RenderHelper2 var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      var0.m$y(var1, var2 + 26.0F, var3, var4, var5, 42.0F, -1728053248);
      var0.m$y(var1, var2 + 6.0F, var3, var4, var5, 10.0F, 1493172224);
      if (var6 > 0.0F) {
         var0.m$s(var1 + 1.0F, var2 + var6, var3 - 1.0F, var4, var5, UiHelper2.m$b(0.55F), UiHelper2.m$b(0.25F));
      }

      var0.m$s(var1, var2, var3, var4, var5, UiHelper2.m$6(-15331043, 1.02F), UiHelper2.m$6(-15922670, 1.02F));
      var0.m$13(var1 + 0.5F, var2 + 0.5F, var3 - 1.0F, var4 - 1.0F, var5 - 0.5F, 1.0F, 1090519039, 301989887);
   }

   public static void m$6(
      RenderHelper2 var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      int var9,
      int var10
   ) {
      float var11 = var2 - var7;
      var0.m$y(
         var1 + 1.0F,
         var2 + var6 + 2.0F + var7 * 0.4F,
         var3 - 2.0F,
         var4,
         var5,
         5.0F + var7 * 1.4F,
         RenderHelper.m$e(-16777216, 0.32F + 0.1F * Math.min(1.0F, var7 / 6.0F))
      );
      if (var6 > 0.0F) {
         var0.m$s(var1, var11 + var6, var3, var4, var5, -12569527, -14673881);
      }

      var0.m$s(var1, var11, var3, var4, var5, var8, var9);
      var0.m$13(
         var1 + 0.5F,
         var11 + 0.5F,
         var3 - 1.0F,
         var4 - 1.0F,
         var5 - 0.5F,
         1.0F,
         var10,
         RenderHelper.m$e(var10, Math.min(0.06F, RenderHelper.m$0(var10) / 255.0F))
      );
   }

   public static void m$5(RenderHelper2 var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = var4 / 2.0F;
      var0.m$y(var1, var2, var3, var4, var6, 4.0F + 3.0F * var5, UiHelper2.accent(0.1F + 0.12F * var5));
      var0.m$s(var1, var2, var3, var4, var6, UiHelper2.m$6(-14870745, 1.03F), UiHelper2.m$6(-15462628, 1.03F));
      if (var5 > 0.01F) {
         var0.m$p(var1, var2, var3, var4, var6, UiHelper2.accent(0.045F * var5));
      }

      var0.m$12(var1, var2, var3, var4, var6, 1.2F, UiHelper2.accent(0.4F + 0.45F * var5));
   }

   public static void m$1(
      ComponentsHelper4 var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      int var6,
      String var7,
      int var8,
      float var9,
      float var10
   ) {
      RenderHelper2 var12 = var0.ui;
      var12.m$m();
      if (var10 > 0.0F) {
         var12.m$3();
         var12.scale(1.0F - 0.03F * var10, var1 + var3 / 2.0F, var2 + var4 / 2.0F);
      }

      int var13;
      int var14;
      switch (var8) {
         case 1:
            var12.m$y(var1, var2 + 2.0F, var3, var4, var5, 4.0F, 1291845632);
            var12.m$p(var1, var2, var3, var4, var5, RenderHelper.m$b(UiHelper2.accent(), 0.1F * var9));
            var12.m$13(var1 + 0.5F, var2 + 0.5F, var3 - 1.0F, var4 - 1.0F, var5 - 0.5F, 1.0F, 872415231, 16777215);
            var13 = UiHelper2.m$7();
            var14 = var13;
            break;
         case 2:
            var12.m$p(var1, var2, var3, var4, var5, RenderHelper.m$e(-495247, 0.1F + 0.06F * var9));
            var12.m$12(var1, var2, var3, var4, var5, 1.0F, RenderHelper.m$e(-495247, 0.3F));
            var13 = -219739;
            var14 = -219739;
            break;
         case 3:
            var12.m$p(var1, var2, var3, var4, var5, RenderHelper.m$e(-1, 0.045F * var9));
            var13 = RenderHelper.m$6(-5791816, -790792, var9);
            var14 = RenderHelper.m$6(-9344641, -790792, var9);
            break;
         default:
            var12.m$y(var1, var2 + 2.0F, var3, var4, var5, 3.0F, 1073741824);
            var12.m$s(var1, var2, var3, var4, var5, RenderHelper.m$6(-14870745, -14213069, var9), -15462628);
            var12.m$13(
               var1 + 0.5F,
               var2 + 0.5F,
               var3 - 1.0F,
               var4 - 1.0F,
               var5 - 0.5F,
               1.0F,
               RenderHelper.m$e(-1, 0.14F + 0.12F * var9),
               184549375
            );
            var13 = -790792;
            var14 = RenderHelper.m$6(-5791816, UiHelper2.m$0(), var9);
      }

      float var15 = var4 <= 26.0F ? 11.5F : 12.0F;
      float var16 = var7 != null && !var7.isEmpty() ? var12.width(InterRegular.SEMIBOLD, var7, var15) : 0.0F;
      float var17 = var6 != 0 ? (var4 <= 26.0F ? 13.0F : 13.5F) : 0.0F;
      float var18 = var6 != 0 && var16 > 0.0F ? 7.0F : 0.0F;
      float var19 = var1 + (var3 - var16 - var17 - var18) / 2.0F;
      if (var6 != 0) {
         var12.icon(var6, var19 + var17 / 2.0F, var2 + var4 / 2.0F, var17, var14);
      }

      if (var16 > 0.0F) {
         var12.m$15(InterRegular.SEMIBOLD, var7, var19 + var17 + var18, var2 + var4 / 2.0F, var15, var13);
      }

      if (var10 > 0.0F) {
         var12.m$9();
      }

      var12.m$j();
   }

   public static float m$2(RenderHelper2 var0, int var1, String var2, float var3) {
      float var4 = var3 <= 26.0F ? 11.5F : 12.0F;
      float var5 = var2 != null && !var2.isEmpty() ? var0.width(InterRegular.SEMIBOLD, var2, var4) : 0.0F;
      float var6 = var1 != 0 ? 13.5F : 0.0F;
      float var7 = var1 != 0 && var5 > 0.0F ? 7.0F : 0.0F;
      float var8 = var3 <= 26.0F ? 10.0F : 12.0F;
      return var5 == 0.0F ? var3 : var5 + var6 + var7 + var8 * 2.0F;
   }

   public static float m$4(RenderHelper2 var0, String var1, float var2, float var3, float var4) {
      float var5 = 10.0F;
      float var6 = Math.max(18.0F, var0.width(InterRegular.SEMIBOLD, var1, var5) + 10.0F);
      float var7 = 18.0F;
      var0.m$n(var4);
      var0.m$p(var2, var3 - var7 / 2.0F, var6, var7, 5.0F, 234881023);
      var0.m$12(var2, var3 - var7 / 2.0F, var6, var7, 5.0F, 1.0F, 452984831);
      var0.m$14(InterRegular.SEMIBOLD, var1, var2 + var6 / 2.0F, var3, var5, -5791816);
      var0.m$k();
      return var6;
   }

   public static void m$8(RenderHelper2 var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = 30.0F;
      float var8 = 17.0F;
      float var9 = var8 / 2.0F;
      var4 = Math.max(0.0F, Math.min(1.0F, var4));
      var0.m$p(var1, var2, var7, var8, var9, -232119500);
      if (var4 > 0.01F) {
         var0.m$p(var1, var2, var7, var8, var9, UiHelper2.m$0(var4));
      }

      var0.m$12(
         var1,
         var2,
         var7,
         var8,
         var9,
         1.0F,
         RenderHelper.m$6(RenderHelper.m$e(-1, 0.1F + 0.06F * var5), UiHelper2.m$0(0.7F), var4)
      );
      float var10 = 11.0F;
      float var11 = 3.5F * var6;
      float var12 = var7 - var10 - 6.0F;
      float var13 = var1 + 3.0F + var3 * var12 - var11 * Math.max(0.0F, Math.min(1.0F, var3));
      var0.m$y(var13, var2 + 3.5F, var10 + var11, var10, var10 / 2.0F, 2.0F, 1493172224);
      var0.m$p(
         var13,
         var2 + 3.0F,
         var10 + var11,
         var10,
         var10 / 2.0F,
         RenderHelper.m$6(-7633766, -1, var4 * 0.85F + var5 * 0.15F)
      );
   }

   public static float m$0(RenderHelper2 var0, String var1, float var2, float var3, int var4) {
      float var5 = 9.5F;
      float var6 = var0.width(InterRegular.BOLD, var1, var5) + 12.0F;
      var0.m$p(var2, var3 - 9.0F, var6, 18.0F, 6.0F, RenderHelper.m$e(var4, 0.14F));
      var0.m$12(var2, var3 - 9.0F, var6, 18.0F, 6.0F, 1.0F, RenderHelper.m$e(var4, 0.34F));
      var0.m$14(InterRegular.BOLD, var1, var2 + var6 / 2.0F, var3, var5, var4);
      return var6;
   }

   public static void m$3(
      RenderHelper2 var0, float var1, float var2, float var3, float var4, int var5, float var6, float var7
   ) {
      m$3(
         var0,
         var1,
         var2,
         var3,
         var4,
         var7,
         var6x -> var0.icon(var5, var1 + var3 / 2.0F, var2 + var3 / 2.0F, var6, var6x)
      );
   }

   public static void m$3(
      RenderHelper2 var0, float var1, float var2, float var3, float var4, float var5, IntConsumer var6
   ) {
      var0.m$p(var1, var2, var3, var3, var4, UiHelper2.accent(0.12F * var5));
      var0.m$12(var1, var2, var3, var3, var4, 1.0F, UiHelper2.accent(0.16F * var5));
      var6.accept(RenderHelper.m$6(-5791816, UiHelper2.m$0(), var5));
   }

   public static List<String> m$c(RenderHelper2 var0, InvalidFont var1, String var2, float var3, float var4) {
      ArrayList var6 = new ArrayList();

      for (String var10 : var2.split("\n")) {
         StringBuilder var11 = new StringBuilder();

         for (String var15 : var10.split(" ")) {
            String var16 = var11.isEmpty() ? var15 : var11 + " " + var15;
            if (var0.width(var1, var16, var3) <= var4 || var11.isEmpty()) {
               var11.setLength(0);
               var11.append(var16);
               if (true) {
                  continue;
               }
            }

            var6.add(var11.toString());
            var11.setLength(0);
            var11.append(var15);
         }

         var6.add(var11.toString());
      }

      return var6;
   }

   public static float m$9(
      RenderHelper2 var0, InvalidFont var1, String var2, float var3, float var4, float var5, float var6, int var7
   ) {
      float var9 = var3;
      int var10 = 0;

      while (var10 < var2.length()) {
         int var11 = var2.codePointAt(var10);
         var10 += Character.charCount(var11);
         String var12 = new String(Character.toChars(var11));
         var0.m$15(var1, var12, var9, var4, var5, var7);
         var9 += var0.width(var1, var12, var5) + var6 * var5;
      }

      return var9 - var3;
   }

   public static float m$a(RenderHelper2 var0, InvalidFont var1, String var2, float var3, float var4) {
      return var0.width(var1, var2, var3) + var4 * var3 * Math.max(0, var2.codePointCount(0, var2.length()) - 1);
   }
}
