package com.sixtyseven.ui.clickgui.pages;

import com.sixtyseven.radio.RadioListenerFailed;
import com.sixtyseven.radio.RadioRecord;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiHelper3;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsInterface2;
import com.sixtyseven.ui.settings.StopRadio;
import com.sixtyseven.web.CookieFlushFailed;
import com.sixtyseven.web.Windows;
import java.awt.Rectangle;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;

public final class Back extends ClickguiHelper2<ComponentsInterface2> {
   public static final String HOME = "https://donutglint.com/?from=67client";
   private static final float E = 56.0F;
   private static final float m = 32.0F;
   private static final float F = 20.0F;
   private final ClickguiHelper3 Q = new ClickguiHelper3(57416, null, 3, () -> this.k(Windows::m$0)).m$3("Back");
   private final ClickguiHelper3 u = new ClickguiHelper3(57417, null, 3, () -> this.k(Windows::m$7)).m$3("Forward");
   private final ClickguiHelper3 z = new ClickguiHelper3(57669, null, 3, () -> this.k(var0 -> {
      if (var0.m$b()) {
         var0.m$m();
      } else {
         var0.m$j();
      }
   })).m$3("Reload");
   private final ClickguiHelper3 h = new ClickguiHelper3(
         57589, null, 3, () -> this.k(var0 -> var0.m$a("https://donutglint.com/?from=67client"))
      )
      .m$3("donutglint.com");
   private final ClickguiHelper3 X = new ClickguiHelper3(57529, null, 3, this::b).m$3("Open in your own browser");
   private final ClickguiHelper3 retry = new ClickguiHelper3(57669, "Try again", 1, CookieFlushFailed::start);
   private final ClickguiHelper3 R = new ClickguiHelper3(57669, "Reload page", 1, () -> this.k(Windows::m$j));
   private final ClickguiHelper3 A = new ClickguiHelper3(57475, null, 3, Back::k).m$3("Stop the radio");
   private final List<ClickguiHelper3> i = List.of(this.Q, this.u, this.z, this.h, this.X, this.retry, this.R, this.A);
   private final List<ClickguiHelper3> L = new ArrayList<>();
   private final Object t = new Object();
   private final Object n = new Object();
   private final Object v = new Object();
   private final ComponentsHelper2 D = new ComponentsHelper2(20.0F, 12.0F);
   private final ComponentsHelper2 Z = new ComponentsHelper2(20.0F, 12.0F);
   private final ComponentsHelper2 w = new ComponentsHelper2(10.0F, 4.0F);
   private final ComponentsHelper2 a = new ComponentsHelper2(8.0F, 8.0F);
   private @Nullable Windows b;
   private float o;
   private float C;
   private float l;
   private float O;
   private float q;
   private float B;
   private float x;
   private float y = Float.NaN;
   private float K;
   private boolean V;
   private float r = 0.6F;
   private boolean s;
   private int I = Integer.MIN_VALUE;
   private int f = Integer.MIN_VALUE;

   public Back(ComponentsInterface2 var1) {
      super(var1);
   }

   @Override
   public String title() {
      return "Gamble";
   }

   @Override
   public String m$13() {
      return "donutglint.com";
   }

   @Override
   public boolean m$4() {
      return true;
   }

   @Override
   public boolean m$17() {
      return true;
   }

   @Override
   public void m$j() {
      CookieFlushFailed.start();
   }

   @Override
   public void m$s() {
      this.V = false;
      if (this.b != null) {
         this.b.m$5(false);
      }

      CookieFlushFailed.m$0();
   }

   @Override
   public boolean m$8() {
      return this.b != null && this.b.m$6();
   }

   public @Nullable Windows m$15() {
      return this.b;
   }

   public float[] m$16() {
      return new float[]{this.o, this.C, this.l, this.O};
   }

   public float[] m$q() {
      return new float[]{this.q, this.B, this.x, 32.0F};
   }

   @Override
   public void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      this.L.clear();
      this.k(var1, var2, var3 + 56.0F, var4, var5 - 56.0F, var6);
      this.X(var1, var2, var3, var4, var6);
   }

   private void X(ComponentsHelper4 var1, float var2, float var3, float var4, boolean var5) {
      RenderHelper2 var6 = var1.ui;
      Windows var7 = this.b;
      float var8 = var3 + 28.0F;
      float var9 = var2 + 14.0F;
      this.k(var1, this.Q, var9, var8, var7 != null && var7.m$1(), var5);
      var9 += 34.0F;
      this.k(var1, this.u, var9, var8, var7 != null && var7.m$2(), var5);
      var9 += 34.0F;
      boolean var10 = var7 != null && var7.m$b();
      this.z.icon = var10 ? '\ue1b2' : '\ue145';
      this.z.tooltip = var10 ? "Stop" : "Reload";
      this.k(var1, this.z, var9, var8, var7 != null, var5);
      var9 += 34.0F;
      this.k(var1, this.h, var9, var8, var7 != null, var5);
      var9 += 44.0F;
      float var11 = this.k(var1, var2 + var4 - 14.0F, var8, var5);
      this.k(var1, var9, var8, var11 - 16.0F - var9, var5);
      var6.m$p(var2, var3 + 56.0F - 1.0F, var4, 1.0F, 0.0F, 318767103);
      float var12 = this.w.m$0(var10, var6.dt);
      if (var12 > 0.01F) {
         float var13 = Math.max(140.0F, var4 * 0.2F);
         float var14 = var6.time * 0.7F % 1.0F;
         var14 = var14 * var14 * (3.0F - 2.0F * var14);
         var1.m$8(var2, var3 + 56.0F - 2.0F, var4, 2.0F);
         var6.m$n(var12);
         var6.m$p(var2 - var13 + (var4 + var13) * var14, var3 + 56.0F - 2.0F, var13, 2.0F, 1.0F, UiHelper2.accent());
         var6.m$k();
         var1.m$7();
      }
   }

   private void k(ComponentsHelper4 var1, ClickguiHelper3 var2, float var3, float var4, boolean var5, boolean var6) {
      var1.ui.m$n(var5 ? 1.0F : 0.35F);
      var2.render(var1, this.screen, var3, var4 - 16.0F, 32.0F, 32.0F, var6 && var5);
      var1.ui.m$k();
      if (var5) {
         this.L.add(var2);
      }
   }

   private void k(ComponentsHelper4 var1, float var2, float var3, float var4, boolean var5) {
      if (!(var4 < 90.0F)) {
         RenderHelper2 var6 = var1.ui;
         float var7 = 32.0F;
         float var8 = var3 - var7 / 2.0F;
         Windows var9 = this.b;
         String var10 = var9 != null ? var9.m$r() : "https://donutglint.com/?from=67client";
         var6.m$p(var2, var8, var4, var7, 10.0F, 234881023);
         var6.m$12(var2, var8, var4, var7, 10.0F, 1.0F, 184549375);
         float var11 = var2 + 12.0F;
         var6.icon(var10.startsWith("https://") ? '\ue10b' : '\ue0e8', var11 + 6.0F, var3, 12.5F, -9344641);
         var11 += 21.0F;
         float var12 = var2 + var4 - 3.0F;
         if (var9 != null) {
            this.X.render(var1, this.screen, var12 - 26.0F, var3 - 13.0F, 26.0F, 26.0F, var5);
            this.L.add(this.X);
            var12 -= 30.0F;
            if (var9.m$s() != 100) {
               String var13 = var9.m$s() + "%";
               float var14 = var6.width(InterRegular.SEMIBOLD, var13, 11.0F) + 14.0F;
               var6.m$p(var12 - var14, var3 - 10.0F, var14, 20.0F, 6.0F, 285212671);
               var6.m$14(InterRegular.SEMIBOLD, var13, var12 - var14 / 2.0F, var3, 11.0F, -5791816);
               var12 -= var14 + 6.0F;
            }
         }

         float var19 = var12 - 6.0F - var11;
         String var20 = var6.m$7(InterRegular.SEMIBOLD, Windows.host(var10), 12.5F, var19);
         float var15 = var6.m$15(InterRegular.SEMIBOLD, var20, var11, var3, 12.5F, -790792);
         String var16 = k(var10);
         if (!var16.isEmpty() && var19 - var15 > 30.0F) {
            var6.m$15(
               InterRegular.REGULAR,
               var6.m$7(InterRegular.REGULAR, var16, 12.5F, var19 - var15),
               var11 + var15,
               var3,
               12.5F,
               -9344641
            );
         }

         if (var5 && var9 != null && var1.m$6(var2, var8, var12 - var2, var7)) {
            String var17 = var9.title().isBlank() ? Windows.host(var10) : var9.title();
            this.screen.tooltip().m$1(this.t, var17, var10);
         }
      }
   }

   private float k(ComponentsHelper4 var1, float var2, float var3, boolean var4) {
      RenderHelper2 var6 = var1.ui;
      RadioListenerFailed.EnumLC var7 = RadioListenerFailed.state();
      boolean var8 = RadioListenerFailed.on();
      RadioRecord var9 = RadioListenerFailed.m$6();
      float var10 = var2;
      if (var8) {
         var10 = var2 - 32.0F;
         this.A.render(var1, this.screen, var10, var3 - 16.0F, 32.0F, 32.0F, var4);
         this.L.add(this.A);
         var10 -= 4.0F;
      }

      String var11 = var9 != null ? var9.name() : "Radio";
      String var12 = k_str();
      String var13 = var7 == RadioListenerFailed.EnumLC.CONNECTING
         ? "Connecting…"
         : (!var12.isEmpty() ? var12 : (var9 != null ? var9.country() : ""));
      float var14 = var8
         ? Math.max(
            var6.width(InterRegular.SEMIBOLD, var11, 12.0F),
            Math.min(190.0F, var6.width(InterRegular.REGULAR, var13, 10.5F))
         )
         : var6.width(InterRegular.SEMIBOLD, var11, 12.5F);
      float var15 = 35.0F + var14 + 10.0F + 12.0F + 10.0F;
      var10 -= var15;
      float var16 = var3 - 16.0F;
      this.q = var10;
      this.B = var16;
      this.x = var15;
      boolean var17 = var4 && var1.m$6(var10, var16, var15, 32.0F);
      float var18 = this.D.m$0(var17, var6.dt);
      if (var8) {
         var6.m$p(var10, var16, var15, 32.0F, 10.0F, UiHelper2.accent(0.13F + 0.05F * var18));
      } else {
         var6.m$p(var10, var16, var15, 32.0F, 10.0F, RenderHelper.m$e(-1, 0.06F + 0.035F * var18));
         var6.m$12(var10, var16, var15, 32.0F, 10.0F, 1.0F, 318767103);
      }

      float var19 = var10 + 10.0F + 8.0F;
      if (var7 == RadioListenerFailed.EnumLC.PLAYING) {
         m$1(var6, var19, var3, 14.0F, UiHelper2.m$0());
      } else if (var7 == RadioListenerFailed.EnumLC.CONNECTING) {
         var6.m$1(var19, var3, 6.5F, 2.0F, var6.time * 6.0F, 4.2F, -5791816);
      } else {
         var6.icon(
            57666,
            var19,
            var3,
            14.5F,
            var7 == RadioListenerFailed.EnumLC.FAILED ? -2055622 : RenderHelper.m$6(-5791816, -790792, var18)
         );
      }

      label134: {
         float var20 = var10 + 10.0F + 16.0F + 9.0F;
         if (var8) {
            var6.m$15(
               InterRegular.SEMIBOLD,
               var6.m$7(InterRegular.SEMIBOLD, var11, 12.0F, var14),
               var20,
               var3 - 6.5F,
               12.0F,
               -790792
            );
            var6.m$15(
               InterRegular.REGULAR,
               var6.m$7(InterRegular.REGULAR, var13, 10.5F, var14),
               var20,
               var3 + 7.0F,
               10.5F,
               -9344641
            );
            if (true) {
               break label134;
            }
         }

         var6.m$15(
            InterRegular.SEMIBOLD, var6.m$7(InterRegular.SEMIBOLD, var11, 12.5F, var14), var20, var3, 12.5F, -790792
         );
      }

      var6.icon(57453, var10 + var15 - 10.0F - 6.0F, var3, 12.0F, var8 ? -5791816 : -9344641);
      if (var17) {
         var1.m$2(StandardCursors.POINTING_HAND);
         RadioRecord var21 = RadioListenerFailed.m$0();
         if (var7 == RadioListenerFailed.EnumLC.FAILED) {
            this.screen.tooltip().m$1(this.n, RadioListenerFailed.m$4(), "Click to try again");
         } else if (var8) {
            this.screen.tooltip().m$1(this.n, var11, var12.isEmpty() ? "Pick another station" : var12);
         } else {
            this.screen
               .tooltip()
               .m$1(
                  this.n,
                  "Radio",
                  var21 != null
                     ? "Play " + var21.name() + " while you browse"
                     : "Pick a station to listen to while you browse"
               );
         }
      }

      this.y = Float.NaN;
      if (var8) {
         float var29 = 62.0F;
         var10 -= 12.0F + var29;
         this.y = var10;
         this.K = var29;
         float var22 = RadioListenerFailed.volume();
         boolean var23 = var4 && var1.m$6(var10 - 26.0F, var16, var29 + 30.0F, 32.0F);
         float var24 = this.Z.m$0(var23 || this.V, var6.dt);
         var6.m$p(var10, var3 - 1.5F, var29, 3.0F, 1.5F, 536870911);
         var6.m$p(var10, var3 - 1.5F, Math.max(3.0F, var29 * var22), 3.0F, 1.5F, UiHelper2.accent());
         var6.m$5(var10 + var29 * var22, var3, 3.5F + 1.5F * var24, -790792);
         boolean var25 = var4 && var1.m$6(var10 - 26.0F, var16, 24.0F, 32.0F);
         var6.icon(var22 <= 0.001F ? '\ue1ac' : '\ue1ab', var10 - 14.0F, var3, 14.0F, var25 ? -790792 : -9344641);
         if (var23) {
            var1.m$2(StandardCursors.POINTING_HAND);
            this.screen
               .tooltip()
               .m$1(
                  this.v,
                  "Volume " + Math.round(var22 * 100.0F) + "%",
                  "Scroll or drag; the game's master volume applies too"
               );
         }

         var10 -= 26.0F;
      }

      return var10;
   }

   public static void m$1(RenderHelper2 var0, float var1, float var2, float var3, int var4) {
      float var6 = RadioListenerFailed.m$1();
      float var7 = var3 * 0.17F;
      float var8 = var3 * 0.1F;
      float var9 = var1 - (4.0F * var7 + 3.0F * var8) / 2.0F;
      int var10 = 0;

      while (var10 < 4) {
         float var11 = 0.5F + 0.5F * (float)Math.sin(var0.time * (5.3F + var10 * 1.9F) + var10 * 2.1F);
         float var12 = Math.min(1.0F, 0.2F + var6 * (0.5F + 0.8F * var11));
         float var13 = Math.max(var7, var3 * var12);
         var0.m$p(var9 + var10 * (var7 + var8), var2 - var13 / 2.0F, var7, var13, var7 / 2.0F, var4);
         var10++;
         if (false) {
            break;
         }
      }
   }

   private void k(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      this.o = var2;
      this.C = var3;
      this.l = var4;
      this.O = var5;
      int var9 = Math.max(1, Math.round(var4));
      int var10 = Math.max(1, Math.round(var5));
      if (this.b == null) {
         if (CookieFlushFailed.m$2() == CookieFlushFailed.EnumLC.IDLE) {
            CookieFlushFailed.start();
         }

         this.b = CookieFlushFailed.m$3("https://donutglint.com/?from=67client", var9, var10, var1.uiScale);
      }

      Windows var11 = this.b;
      if (var11 == null) {
         this.X(var1, var2, var3, var4, var5, var6);
      } else {
         var11.m$k(var9, var10, var1.uiScale);
         var11.m$q();
         TextureSetup var12 = var11.m$n();
         float var13 = var8.m$z(var2);
         float var14 = var8.m$10(var3);
         if (var12 != null) {
            var8.image(var12, var13, var14, var9, var10, 0.0F, 20.0F, -1);
            Rectangle var15 = var11.m$h();
            TextureSetup var16 = var11.m$i();
            if (var15 != null && var16 != null) {
               var8.image(
                  var16, var13 + var15.x, var14 + var15.y, var15.width, var15.height, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, -1
               );
            }
         } else {
            float var19 = var2 + var4 / 2.0F;
            float var22 = var3 + var5 / 2.0F;
            var8.m$1(var19, var22 - 12.0F, 11.0F, 2.5F, var8.time * 6.0F, 4.4F, UiHelper2.accent());
            var8.m$14(InterRegular.MEDIUM, "Opening donutglint.com", var19, var22 + 18.0F, 12.5F, -9344641);
         }

         if (var11.m$4()) {
            var8.m$p(var2, var3, var4, var5, 0.0F, 0.0F, 20.0F, 20.0F, -938603757);
            float var21 = var2 + var4 / 2.0F;
            float var24 = var3 + var5 / 2.0F;
            var8.m$14(InterRegular.BOLD, "This page stopped working", var21, var24 - 26.0F, 17.0F, -790792);
            var8.m$14(
               InterRegular.REGULAR,
               "Chromium closed it, often because it ran out of memory.",
               var21,
               var24 - 3.0F,
               12.5F,
               -9344641
            );
            float var25 = this.R.width(var8, 34.0F);
            this.R.render(var1, this.screen, var21 - var25 / 2.0F, var24 + 18.0F, var25, 34.0F, var6);
            this.L.add(this.R);
         } else {
            String var20 = var11.status();
            if (!var20.isEmpty()) {
               String var23 = var8.m$7(InterRegular.MEDIUM, var20, 11.5F, Math.min(520.0F, var4 * 0.6F));
               float var17 = var8.width(InterRegular.MEDIUM, var23, 11.5F) + 18.0F;
               float var18 = var3 + var5 - 14.0F - 24.0F;
               var8.m$p(var2 + 14.0F, var18, var17, 24.0F, 8.0F, -232974553);
               var8.m$12(var2 + 14.0F, var18, var17, 24.0F, 8.0F, 1.0F, 486539263);
               var8.m$15(InterRegular.MEDIUM, var23, var2 + 14.0F + 9.0F, var18 + 12.0F, 11.5F, -5791816);
            }

            this.k(var1, var11, var2, var3, var4, var5, var6);
         }
      }
   }

   private void k(ComponentsHelper4 var1, Windows var2, float var3, float var4, float var5, float var6, boolean var7) {
      boolean var9 = var7 && var1.m$6(var3, var4, var5, var6);
      if (var9 || var7 && var2.m$8()) {
         int var10 = (int)Math.floor(var1.mouseX - var3);
         int var11 = (int)Math.floor(var1.mouseY - var4);
         if (var10 != this.I || var11 != this.f || !this.s) {
            var2.m$e(var10, var11, k_int());
            this.I = var10;
            this.f = var11;
         }

         if (var9) {
            var1.m$2(var2.cursor());
         }
      } else if (this.s) {
         var2.m$d();
      }

      this.s = var9;
   }

   private void X(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      CookieFlushFailed.EnumLC var9 = CookieFlushFailed.m$2();
      boolean var10 = var9 == CookieFlushFailed.EnumLC.FAILED;
      float var11 = var2 + var4 / 2.0F;
      float var12 = var3 + var5 / 2.0F - 104.0F;
      ComponentsHelper7.m$3(var8, var11 - 26.0F, var12, 52.0F, 15.0F, var10 ? '\ue1af' : '\ue2c5', 24.0F, 1.0F);
      String var13 = var10 ? "Couldn't open the browser" : "Setting up the browser";
      var8.m$14(InterRegular.BOLD, var13, var11, var12 + 52.0F + 28.0F, 18.0F, -790792);
      String var14 = var10
         ? CookieFlushFailed.error()
         : "67client downloads Chromium once (about 170 MB). After that donutglint.com opens right away and keeps you logged in, like your normal browser.";
      float var15 = var12 + 52.0F + 54.0F;

      for (String var17 : ComponentsHelper7.m$c(
         var8, InterRegular.REGULAR, var14, 12.5F, Math.min(420.0F, var4 - 80.0F)
      )) {
         var8.m$14(InterRegular.REGULAR, var17, var11, var15, 12.5F, -9344641);
         var15 += 18.0F;
      }

      var15 += 12.0F;
      if (var10) {
         float var23 = this.retry.width(var8, 34.0F);
         this.retry.render(var1, this.screen, var11 - var23 / 2.0F, var15, var23, 34.0F, var6);
         this.L.add(this.retry);
      } else {
         float var18;
         label48: {
            float var22 = 280.0F;
            float var24 = var11 - var22 / 2.0F;
            var8.m$p(var24, var15, var22, 6.0F, 3.0F, 352321535);
            var18 = CookieFlushFailed.progress();
            if (var18 >= 0.0F) {
               float var19 = this.a.to(var18, var8.dt);
               var8.m$p(var24, var15, Math.max(6.0F, var22 * var19), 6.0F, 3.0F, UiHelper2.accent());
               if (true) {
                  break label48;
               }
            }

            float var25 = 80.0F;
            float var20 = var8.time * 0.75F % 1.0F;
            var1.m$8(var24, var15, var22, 6.0F);
            var8.m$p(var24 - var25 + (var22 + var25) * var20, var15, var25, 6.0F, 3.0F, UiHelper2.accent());
            var1.m$7();
         }
         String var26 = switch (var9) {
            case DOWNLOADING -> var18 >= 0.0F
               ? String.format(Locale.ROOT, "Downloading Chromium · %d%%", Math.round(var18 * 100.0F))
               : "Downloading Chromium";
            case UNPACKING -> "Unpacking";
            case STARTING, READY -> "Starting Chromium";
            default -> "Checking";
         };
         var8.m$14(InterRegular.MEDIUM, var26, var11, var15 + 26.0F, 11.5F, -9344641);
      }
   }

   private void k(Consumer<Windows> var1) {
      if (this.b != null) {
         var1.accept(this.b);
         UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.1F);
      }
   }

   private void b() {
      if (this.b != null) {
         try {
            Util.getOperatingSystem().open(URI.create(this.b.m$r()));
            UiHelper.m$0(UiHelper.EnumLA.LINK);
         } catch (IllegalArgumentException var2) {
            UiHelper.m$0(UiHelper.EnumLA.ERROR, 1.2F, 0.5F);
         }
      }
   }

   private static void k() {
      StopRadio.m$1();
   }

   private static void k(RadioRecord var0) {
      StopRadio.m$0(var0);
   }

   private static String k_str() {
      return StopRadio.song();
   }

   private void X() {
      StopRadio.open(this.screen, this.q + this.x, this.B + 32.0F + 6.0F, true);
   }

   private boolean k(ComponentsHelper4 var1) {
      boolean var3 = RadioListenerFailed.on();
      if (var3 && !Float.isNaN(this.y)) {
         if (var1.m$6(this.y - 26.0F, this.B, 24.0F, 32.0F)) {
            label39: {
               float var7 = RadioListenerFailed.volume();
               if (var7 > 0.001F) {
                  this.r = var7;
                  RadioListenerFailed.m$5(0.0F);
                  if (true) {
                     break label39;
                  }
               }

               RadioListenerFailed.m$5(Math.max(0.1F, this.r));
            }

            UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.2F);
            return true;
         }

         if (var1.m$6(this.y - 4.0F, this.B, this.K + 8.0F, 32.0F)) {
            this.V = true;
            this.k_void(var1);
            return true;
         }
      }

      if (!var1.m$6(this.q, this.B, this.x, 32.0F)) {
         return false;
      } else {
         boolean var4 = var1.mouseX >= this.q + this.x - 30.0F;
         RadioListenerFailed.EnumLC var5 = RadioListenerFailed.state();
         RadioRecord var6 = var5 == RadioListenerFailed.EnumLC.FAILED
            ? RadioListenerFailed.m$6()
            : RadioListenerFailed.m$0();
         if (!var3 && !var4 && var6 != null) {
            k(var6);
         } else {
            this.X();
         }

         return true;
      }
   }

   private void k_void(ComponentsHelper4 var1) {
      RadioListenerFailed.m$5((var1.mouseX - this.y) / this.K);
   }

   private int X(ComponentsHelper4 var1) {
      return (int)Math.floor(var1.mouseX - this.o);
   }

   private int k_int2(ComponentsHelper4 var1) {
      return (int)Math.floor(var1.mouseY - this.C);
   }

   private static int k_int() {
      int var0 = ComponentsHelper4.m$4(0);
      Window var1 = MinecraftClient.getInstance().getWindow();
      if (InputUtil.isKeyPressed(var1, 342) || InputUtil.isKeyPressed(var1, 346)) {
         var0 |= 4;
      }

      return var0;
   }

   @Override
   public boolean m$e(ComponentsHelper4 var1, int var2) {
      if (var2 == 0) {
         for (ClickguiHelper3 var5 : this.L) {
            if (var5.m$0(var1)) {
               return true;
            }
         }

         if (this.k(var1)) {
            return true;
         }
      }

      Windows var6 = this.b;
      if (var6 == null) {
         return false;
      } else if (var1.m$6(this.o, this.C, this.l, this.O)) {
         var6.m$5(true);
         var6.m$c(this.X(var1), this.k_int2(var1), var2, true, k_int());
         return true;
      } else {
         var6.m$5(false);
         return false;
      }
   }

   @Override
   public void m$g(ComponentsHelper4 var1, int var2) {
      this.V = false;

      for (ClickguiHelper3 var5 : this.i) {
         var5.m$1(var1);
         if (false) {
            break;
         }
      }

      Windows var6 = this.b;
      if (var6 != null && var6.m$8()) {
         var6.m$c(this.X(var1), this.k_int2(var1), var2, false, k_int());
      }
   }

   @Override
   public void m$f(ComponentsHelper4 var1) {
      if (this.V) {
         this.k_void(var1);
      }
   }

   @Override
   public boolean m$h(ComponentsHelper4 var1, double var2) {
      Windows var5 = this.b;
      if (var5 != null && var1.m$6(this.o, this.C, this.l, this.O)) {
         if (ComponentsHelper4.m$1()) {
            var5.zoom(var2 > 0.0 ? 1 : -1);
         } else {
            var5.m$f(this.X(var1), this.k_int2(var1), var2, k_int());
         }

         return true;
      } else if (!RadioListenerFailed.on()
         || !var1.m$6(this.q, this.B, this.x, 32.0F)
            && (Float.isNaN(this.y) || !var1.m$6(this.y - 26.0F, this.B, this.K + 30.0F, 32.0F))) {
         return false;
      } else {
         RadioListenerFailed.m$5(RadioListenerFailed.volume() + (float)Math.signum(var2) * 0.05F);
         return true;
      }
   }

   @Override
   public boolean m$r(ComponentsHelper4 var1, KeyInput var2, boolean var3) {
      Windows var5 = this.b;
      if (var5 != null && var5.m$6()) {
         int var6 = var2.key();
         if (var6 == 256) {
            if (var3) {
               var5.m$5(false);
            }

            return false;
         } else {
            int var7 = ComponentsHelper4.m$4(var2.modifiers()) | k_int();
            boolean var8 = (var7 & 2) != 0;
            boolean var9 = (var7 & 4) != 0;
            if (var3) {
               if (var6 == 294 || var8 && var6 == 82) {
                  var5.m$j();
                  return true;
               }

               if (var9 && (var6 == 263 || var6 == 262)) {
                  if (var6 == 263) {
                     var5.m$0();
                  } else {
                     var5.m$7();
                  }

                  return true;
               }

               if (var8 && (var6 == 61 || var6 == 334)) {
                  var5.zoom(1);
                  return true;
               }

               if (var8 && (var6 == 45 || var6 == 333)) {
                  var5.zoom(-1);
                  return true;
               }

               if (var8 && (var6 == 48 || var6 == 320)) {
                  var5.zoom(0);
                  return true;
               }
            }

            var5.key(var6, var2.scancode(), var7, var3);
            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   public boolean m$d(ComponentsHelper4 var1, int var2, int var3) {
      if (var2 == 294 && this.b != null) {
         this.b.m$j();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean m$3(ComponentsHelper4 var1, int var2) {
      Windows var3 = this.b;
      if (var3 != null && var3.m$6()) {
         var3.m$p(var2, 0);
         return true;
      } else {
         return false;
      }
   }

   private static String k(String var0) {
      try {
         URI var1 = URI.create(var0);
         String var2 = var1.getPath() == null ? "" : var1.getPath();
         if (var1.getQuery() != null) {
            var2 = var2 + "?" + var1.getQuery();
         }

         return var2.equals("/") ? "" : var2;
      } catch (IllegalArgumentException var3) {
         return "";
      }
   }
}
