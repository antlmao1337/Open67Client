package com.sixtyseven.ui;

import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.render.RenderHelper;

public final class UiHelper2 {
   public static final int TEXT_1 = -790792;
   public static final int TEXT_2 = -5791816;
   public static final int TEXT_3 = -9344641;
   public static final int TEXT_4 = -11646887;
   public static final int ON_ACCENT = -1;
   public static final int SURFACE_RGB = 1446173;
   public static final int SURFACE_RAISE = -182642905;
   public static final int INSET = 1543963914;
   public static final int LINE = 318767103;
   public static final int LINE_2 = 486539263;
   public static final int HOVER = 201326591;
   public static final int PRESS = 335544319;
   public static final int OK = -11870592;
   public static final int WARN = -2055622;
   public static final int BAD = -495247;
   public static final int BAD_TEXT = -219739;
   public static final int SHADOW = -16777216;
   public static final int BACKDROP = -16317174;
   public static final int WINDOW_TOP = -15331043;
   public static final int WINDOW_BOTTOM = -15922670;
   public static final int CHROME_TOP = -14870745;
   public static final int CHROME_BOTTOM = -15462628;
   public static final int RAIL = -1945039592;
   public static final int CARD = -14936538;
   public static final int CARD_HOVER = -14213069;
   public static final int CARD_FACE_BOTTOM = -15002333;
   public static final int SIDE_TOP = -12569527;
   public static final int SIDE_BOTTOM = -14673881;
   public static final int TRACK = -232119500;
   public static final int KNOB_OFF = -7633766;
   private static UiHelper2.EnumLA X = UiHelper2.EnumLA.PINK;
   private static int O = UiHelper2.EnumLA.PINK.base;
   private static boolean B;
   private static int l = UiHelper2.EnumLA.PINK.base;
   private static int r = UiHelper2.EnumLA.PINK.hi;
   private static int h = UiHelper2.EnumLA.PINK.lo;
   private static float a = 1.0F;
   private static int K;
   private static int n;
   private static int q;
   private static float b = 0.95F;

   private UiHelper2() {
   }

   public static void m$8(UiHelper2.EnumLA var0) {
      if (var0 != X || B) {
         k();
         X = var0;
         B = false;
      }
   }

   public static void m$9(int var0) {
      k();
      B = true;
      O = var0 | 0xFF000000;
   }

   public static UiHelper2.EnumLA m$2() {
      return X;
   }

   public static boolean m$5() {
      return B;
   }

   public static int m$4() {
      return O;
   }

   public static void m$a(float var0) {
      b = var0;
   }

   public static float m$d() {
      return b;
   }

   private static void k() {
      K = l;
      n = r;
      q = h;
      a = 0.0F;
   }

   public static void m$f(float var0) {
      int var3 = B ? O : X.base;
      int var4 = B ? RenderHelper.m$b(O, 0.3F) : X.hi;
      int var5 = B ? RenderHelper.m$b(O, -0.12F) : X.lo;
      if (a < 1.0F) {
         a = AnimationHelper3.m$2() ? 1.0F : Math.min(1.0F, a + var0 / 0.32F);
         float var6 = 1.0F - (1.0F - a) * (1.0F - a) * (1.0F - a);
         l = RenderHelper.m$6(K, var3, var6);
         r = RenderHelper.m$6(n, var4, var6);
         h = RenderHelper.m$6(q, var5, var6);
         if (true) {
            return;
         }

         int var2 = 0;
         Keybind.r = ++var2;
      }

      l = var3;
      r = var4;
      h = var5;
   }

   public static int accent() {
      return l;
   }

   public static int m$0() {
      return r;
   }

   public static int m$1() {
      return h;
   }

   public static int accent(float var0) {
      return RenderHelper.m$e(l, var0);
   }

   public static int m$0(float var0) {
      return RenderHelper.m$e(r, var0);
   }

   public static int m$c() {
      return RenderHelper.m$e(-15331043, b);
   }

   public static int m$c(float var0) {
      return RenderHelper.m$e(-15331043, Math.min(1.0F, b * var0));
   }

   public static int m$6(int var0, float var1) {
      return RenderHelper.m$e(var0, Math.min(1.0F, b * var1));
   }

   public static int m$e() {
      return RenderHelper.m$e(RenderHelper.m$6(-14936538, l, 0.17F), 0.95F);
   }

   public static int m$3(float var0, float var1) {
      return RenderHelper.m$6(-14870745, l | 0xFF000000, var0 * 0.105F + var1 * 0.045F);
   }

   public static int m$b(float var0) {
      return RenderHelper.m$6(-14870745, -8291703, var0 * 0.52F);
   }

   public static int m$7() {
      return RenderHelper.m$7(l) > 0.45F ? -15462628 : -1;
   }

   public static enum EnumLA {
      PINK("Pink", -40008, -27955, -2074718),
      LAVENDER("Purple", -5743361, -4026881, -7056928),
      OCEAN("Blue", -11689985, -8209153, -12284704),
      MINT("Emerald", -12654960, -8852047, -13120897),
      SUNSET("Sunset", -24755, -17278, -2061244),
      CRIMSON("Red", -45715, -32103, -2079648),
      MONO("Mono", -1448722, -1, -3291181);

      public final String label;
      public final int base;
      public final int hi;
      public final int lo;

      private EnumLA(String var3, int var4, int var5, int var6) {
         this.label = var3;
         this.base = var4;
         this.hi = var5;
         this.lo = var6;
      }
   }
}
