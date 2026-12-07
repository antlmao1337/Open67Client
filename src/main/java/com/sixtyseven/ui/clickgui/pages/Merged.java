package com.sixtyseven.ui.clickgui.pages;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.Fps;
import com.sixtyseven.hud.widgets.ShowIconWidget;
import com.sixtyseven.module.setting.SettingHelper;
import com.sixtyseven.module.setting.SettingHelper2;
import com.sixtyseven.module.setting.SettingHelper3;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.settings.NoWidgetFor;
import com.sixtyseven.ui.settings.PressAKey;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.cursor.StandardCursors;
import org.jspecify.annotations.Nullable;

final class Merged {
   static final float W = 290.0F;
   private static final float O = 64.0F;
   private static final float x = 14.0F;
   private static final float l = 16.0F;
   private final ResetLayout.CallbackLA h;
   private final AnimationHelper2 r = new AnimationHelper2(0.0F, 230.0F, 28.0F);
   private final AnimationHelper2 E = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private final ComponentsHelper2 k = new ComponentsHelper2();
   private final ComponentsHelper2 K = new ComponentsHelper2(12.0F, 26.0F);
   private final ComponentsHelper2 b = new ComponentsHelper2(14.0F, 14.0F);
   private @Nullable Background u;
   private @Nullable Background n;
   private com.sixtyseven.hud.@Nullable Merged A;
   private @Nullable NoWidgetFor F;
   private @Nullable Background X;
   private float a;
   private float m = 1.0F;
   private float D;
   private float B;
   private float q;

   Merged(ResetLayout.CallbackLA var1) {
      this.h = var1;
   }

   @Nullable Background m$a() {
      return this.u;
   }

   boolean m$8() {
      return !this.r.m$1();
   }

   float m$b(float var1) {
      float var2 = this.r.m$2(var1);
      if (this.u == null && var2 < 0.002F) {
         this.n = null;
         this.F = null;
      }

      return 304.0F * Math.max(0.0F, var2);
   }

   void open(Background var1) {
      if (this.u == var1) {
         this.close();
      } else {
         boolean var2 = this.u != null;
         this.m$1();
         this.u = var1;
         this.X(var1);
         this.m = var2 ? 0.0F : 1.0F;
         this.r.m$0(1.0F);
         UiHelper.m$0(UiHelper.EnumLA.EXPAND);
      }
   }

   void close() {
      if (this.u != null) {
         this.m$1();
         this.u = null;
         this.r.m$0(0.0F);
         UiHelper.m$0(UiHelper.EnumLA.COLLAPSE);
      }
   }

   private void X(Background var1) {
      this.n = var1;
      this.E.snap(0.0F);
      this.X();
   }

   private static Background k(Background var0) {
      com.sixtyseven.hud.Merged var1 = Fps.m$5(var0);
      return (Background)(var1 != null ? var1 : var0);
   }

   private void X() {
      Background var2 = this.n;
      if (var2 != null) {
         NoWidgetFor var4;
         label30: {
            com.sixtyseven.hud.Merged var3 = Fps.m$5(var2);
            this.A = var3;
            var4 = new NoWidgetFor();
            if (var3 == null) {
               this.X(var4, var2);
               this.k(var4, var2);
               var4.m$0(var2.settings, this.h);
               if (true) {
                  break label30;
               }
            }

            this.k(var4, var2);

            for (SettingHelper3 var6 : var2.settings) {
               if (var6 != var2.background) {
                  var4.add(NoWidgetFor.m$4(var6, this.h), var6);
               }
            }

            SettingHelper var7 = new SettingHelper("Merged");
            var4.add(NoWidgetFor.m$4(var7, this.h), var7);
            var4.add(new Merged.NestedLA(var3), null);
            SettingHelper2 var9 = new SettingHelper2("Split all", "Split all", false, () -> {
               Fps.m$h(this.h.gui().ui, var3);
               UiHelper.m$0(UiHelper.EnumLA.SPLIT);
            });
            var9.m$r(() -> var3.parts.size() > 2);
            var4.add(NoWidgetFor.m$4(var9, this.h), var9);
            this.X(var4, var3);
            var4.m$0(var3.settings, this.h);
         }

         SettingHelper2 var8 = new SettingHelper2("Reset", "Reset to default", false, this::k_void2);
         var8.m$r(this::k);
         var4.add(NoWidgetFor.m$4(var8, this.h), var8);
         this.F = var4;
      }
   }

   private void k(NoWidgetFor var1, Background var2) {
      var1.add(new PressAKey(var2.keybind, this.h, "Keybind"), var2.keybind);
   }

   private void X(NoWidgetFor var1, Background var2) {
      SettingHelper4 var3 = new SettingHelper4("Scale", 100.0, 50.0, 250.0, 5.0, "%");
      var3.m$0(
         () -> (double)Math.round(var2.scale * 100.0F),
         var1x -> var2.scale = (float)(var1x / 100.0),
         () -> var2.scale = 1.0F
      );
      var1.add(NoWidgetFor.m$4(var3, this.h), var3);
   }

   private boolean k() {
      Background var1 = this.n;
      if (var1 == null) {
         return false;
      } else {
         com.sixtyseven.hud.Merged var2 = Fps.m$5(var1);
         if (var1.keybind.m$e() && !k(var1, var2 != null ? var1.background : null)) {
            return var2 != null ? k(var2, null) || !var2.m$e() : !var1.m$e();
         } else {
            return true;
         }
      }
   }

   private static boolean k(Background var0, @Nullable SettingHelper3<?> var1) {
      for (SettingHelper3 var4 : var0.settings) {
         if (var4 != var1 && var4.m$h() && !var4.m$e()) {
            return true;
         }
      }

      return false;
   }

   private void k_void2() {
      Background var2 = this.n;
      if (var2 != null) {
         label14: {
            com.sixtyseven.hud.Merged var3 = Fps.m$5(var2);
            var2.keybind.m$j();
            k_void(var2);
            if (var3 != null) {
               k_void(var3);
               var3.m$5e();
               if (true) {
                  break label14;
               }
            }

            var2.m$5e();
         }

         this.X();
      }
   }

   private static void k_void(Background var0) {
      for (SettingHelper3 var3 : var0.settings) {
         if (var3.m$h()) {
            var3.m$j();
         }
      }
   }

   void render(ComponentsHelper4 var1, float var2, float var3, float var4, boolean var5) {
      Background var6 = this.n;
      float var7 = this.r.value;
      if (var6 != null && !(var7 <= 0.002F)) {
         if (Fps.m$5(var6) != this.A || this.F == null) {
            this.X();
         }

         NoWidgetFor var8 = this.F;
         RenderHelper2 var9 = var1.ui;
         float var10 = var9.dt;
         this.B = var3;
         this.q = var4;
         this.D = var2 - 290.0F + (1.0F - var7) * 320.0F;
         float var11 = this.D;
         this.m = Math.min(1.0F, this.m + var10 * 4.5F);
         var9.m$n(Math.min(1.0F, var7 * 1.4F));
         var9.m$y(var11, var3 + 8.0F, 290.0F, var4, 12.0F, 16.0F, 1711276032);
         var9.m$s(var11, var3, 290.0F, var4, 12.0F, UiHelper2.m$6(-14870745, 1.03F), UiHelper2.m$6(-15922670, 1.03F));
         var9.m$13(var11 + 0.5F, var3 + 0.5F, 289.0F, var4 - 1.0F, 11.5F, 1.0F, 788529151, 184549375);
         boolean var12 = var5 && var7 > 0.95F;
         float var13 = 1.0F - (1.0F - this.m) * (1.0F - this.m) * (1.0F - this.m);
         var9.m$m();
         var9.m$3();
         var9.m$1a(20.0F * (1.0F - var13), 0.0F);
         var9.m$n(var13);
         this.k(var1, var6, var11, var3, var12);
         float var14 = var3 + 64.0F + 6.0F;
         float var15 = var4 - 64.0F - 12.0F;
         float var16 = 258.0F;
         float var17 = var8.height(var16) + 8.0F;
         this.a = Math.max(0.0F, var17 - var15);
         this.E.target = Math.max(0.0F, Math.min(this.a, this.E.target));
         float var18 = Math.max(0.0F, Math.min(this.a, this.E.m$2(var10)));
         var1.m$8(var11 + 2.0F, var14, 286.0F, var15);
         var8.render(
            var1,
            var11 + 16.0F,
            var14 + 4.0F - var18,
            var16,
            var12 && var13 > 0.95F && var1.m$6(var11, var14, 290.0F, var15)
         );
         var1.m$7();
         float var19 = Math.min(1.0F, var18 / 16.0F);
         float var20 = Math.min(1.0F, (this.a - var18) / 16.0F);
         if (var19 > 0.01F) {
            int var21 = UiHelper2.m$6(RenderHelper.m$6(-14870745, -15922670, (var14 - var3) / var4), 1.03F);
            var9.m$s(
               var11 + 2.0F, var14, 286.0F, 16.0F, 0.0F, RenderHelper.m$3(var21, var19), RenderHelper.m$e(var21, 0.0F)
            );
         }

         if (var20 > 0.01F) {
            int var24 = UiHelper2.m$6(RenderHelper.m$6(-14870745, -15922670, (var14 + var15 - var3) / var4), 1.03F);
            var9.m$s(
               var11 + 2.0F,
               var14 + var15 - 16.0F,
               286.0F,
               16.0F,
               0.0F,
               RenderHelper.m$e(var24, 0.0F),
               RenderHelper.m$3(var24, var20)
            );
         }

         if (this.a > 0.5F) {
            float var25 = var15 - 8.0F;
            float var22 = Math.max(24.0F, var25 * var15 / var17);
            float var23 = var14 + 4.0F + (var25 - var22) * (var18 / this.a);
            var9.m$p(var11 + 290.0F - 6.0F, var23, 3.0F, var22, 1.5F, 704643071);
         }

         var9.m$k();
         var9.m$9();
         var9.m$j();
         var9.m$k();
      }
   }

   private void k(ComponentsHelper4 var1, Background var2, float var3, float var4, boolean var5) {
      RenderHelper2 var6 = var1.ui;
      float var7 = var3 + 16.0F;
      String var8 = var6.m$7(InterRegular.BOLD, var2.name, 18.0F, 232.0F);
      var6.m$15(InterRegular.BOLD, var8, var7, var4 + 24.0F, 18.0F, -790792);
      String var9 = var6.m$7(InterRegular.REGULAR, var2.description, 10.5F, 258.0F);
      var6.m$15(InterRegular.REGULAR, var9, var7, var4 + 45.0F, 10.5F, -9344641);
      if (var5 && !var9.equals(var2.description) && var1.m$6(var7, var4 + 37.0F, 258.0F, 16.0F)) {
         this.h.tooltip().m$1(var2, var2.name, var2.description);
      }

      float var10 = var3 + 290.0F - 22.0F;
      float var11 = var4 + 22.0F;
      boolean var12 = var5 && var1.m$6(var10 - 12.0F, var11 - 12.0F, 24.0F, 24.0F);
      float var13 = this.k.m$0(var12, var6.dt);
      if (var13 > 0.01F) {
         var6.m$5(var10, var11, 11.0F, RenderHelper.m$e(-1, 0.07F * var13));
      }

      var6.icon(57455, var10, var11, 14.0F, RenderHelper.m$6(-9344641, UiHelper2.m$0(), var13), -0.25F * var13);
      if (var12) {
         var1.m$2(StandardCursors.POINTING_HAND);
         this.h.tooltip().m$1(this.k, "Close settings", null, "Esc");
      }

      var6.m$p(var3 + 14.0F, var4 + 64.0F - 1.0F, 262.0F, 1.0F, 0.0F, 318767103);
   }

   void m$9(ComponentsHelper4 var1, boolean var2, float var3) {
      RenderHelper2 var4 = var1.ui;
      Background var5 = var2 && this.u != null ? k(this.u) : null;
      boolean var6 = var5 == this.X;
      float var7 = this.K.m$0(var5 != null && var6, var4.dt);
      if (!var6 && var7 < 0.02F) {
         this.X = var5;
         this.K.snap(0.0F);
      }

      Background var8 = this.X;
      if (var8 != null && !(var7 <= 0.01F)) {
         float var9 = this.b.m$0(var8.isEnabled(), var4.dt);
         float var10 = Fps.m$f();
         float var11 = Fps.m$e();
         float var12 = var8.m$3h(var10);
         float var13 = var8.m$6k(var11);
         var4.m$m();
         var4.scale(Fps.uiScale() / var1.uiScale);
         var4.m$n(var7 * var3);
         var4.m$m();
         var4.m$1a(var12, var13);
         var4.scale(var8.scale);
         var4.m$n(0.35F + 0.65F * var9);
         var8.render(var4, true);
         var4.m$k();
         var4.m$j();
         float var14 = var8.m$5o();
         float var15 = var8.m$5n();
         if (var14 > 0.0F && var15 > 0.0F) {
            k(
               var4,
               var8.m$3h(var10) - 5.0F,
               var8.m$6k(var11) - 5.0F,
               var14 + 10.0F,
               var15 + 10.0F,
               3.0F * (1.0F - var7),
               UiHelper2.accent()
            );
         }

         var4.m$k();
         var4.m$j();
      }
   }

   private static void k(RenderHelper2 var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      var1 -= var5;
      var2 -= var5;
      var3 += var5 * 2.0F;
      var4 += var5 * 2.0F;
      float var7 = Math.min(12.0F, Math.min(var3, var4) / 3.0F);
      float var8 = 2.0F;
      var0.m$3();
      var0.m$p(var1, var2, var7, var8, 1.0F, var6);
      var0.m$p(var1, var2, var8, var7, 1.0F, var6);
      var0.m$p(var1 + var3 - var7, var2, var7, var8, 1.0F, var6);
      var0.m$p(var1 + var3 - var8, var2, var8, var7, 1.0F, var6);
      var0.m$p(var1, var2 + var4 - var8, var7, var8, 1.0F, var6);
      var0.m$p(var1, var2 + var4 - var7, var8, var7, 1.0F, var6);
      var0.m$p(var1 + var3 - var7, var2 + var4 - var8, var7, var8, 1.0F, var6);
      var0.m$p(var1 + var3 - var8, var2 + var4 - var7, var8, var7, 1.0F, var6);
      var0.m$9();
   }

   boolean m$0(ComponentsHelper4 var1) {
      return this.n != null && this.r.value > 0.6F && var1.m$6(this.D, this.B, 290.0F, this.q);
   }

   void m$1() {
      if (this.F != null) {
         boolean var1 = this.F.m$8();
         this.F.m$5();
         if (var1 && this.h.gui().focus instanceof ComponentsHelper) {
            this.h.gui().focus = null;
         }
      }
   }

   boolean m$4(ComponentsHelper4 var1, int var2) {
      if (var2 == 0 && var1.m$6(this.D + 290.0F - 34.0F, this.B + 10.0F, 24.0F, 24.0F)) {
         this.close();
         return true;
      } else {
         if (this.F != null && var1.mouseY >= this.B + 64.0F) {
            this.F.m$j(var1, var2);
         }

         return true;
      }
   }

   void m$6(ComponentsHelper4 var1, int var2) {
      if (this.F != null) {
         this.F.m$l(var1, var2);
      }
   }

   void m$5(ComponentsHelper4 var1) {
      if (this.F != null && this.u != null) {
         this.F.m$k(var1);
      }
   }

   boolean m$7(ComponentsHelper4 var1, double var2) {
      if (!this.m$0(var1)) {
         return false;
      } else if (this.F != null && (this.a <= 0.0F || ComponentsHelper4.m$1()) && this.F.m$m(var1, var2)) {
         return true;
      } else {
         this.E.m$0(Math.max(0.0F, Math.min(this.a, this.E.target - (float)var2 * 46.0F)));
         return true;
      }
   }

   boolean m$3() {
      if (this.u == null) {
         return false;
      } else if (this.F != null && this.F.m$r()) {
         this.F.m$5();
         return true;
      } else {
         this.close();
         return true;
      }
   }

   boolean m$2() {
      return this.u != null && this.F != null && this.F.m$8();
   }

   List<ComponentsHelper> m$c() {
      return this.F == null ? List.of() : this.F.m$y();
   }

   private final class NestedLA extends ComponentsHelper {
      private static final float r = 32.0F;
      private final com.sixtyseven.hud.Merged B;
      private final Map<ShowIconWidget, ComponentsHelper2> q = new IdentityHashMap<>();
      private final Map<ShowIconWidget, ComponentsHelper2> O = new IdentityHashMap<>();

      NestedLA(com.sixtyseven.hud.Merged var2) {
         this.B = var2;
      }

      @Override
      public float height(float var1) {
         return this.B.parts.size() * 32.0F + 6.0F;
      }

      private float k() {
         return this.x + this.w - 30.0F;
      }

      @Override
      protected void m$7(ComponentsHelper4 var1, boolean var2) {
         RenderHelper2 var4 = var1.ui;
         float var5 = this.y + 4.0F;

         for (ShowIconWidget var7 : this.B.parts) {
            boolean var8 = var2 && this.m$d(var1, this.x, var5 + 2.0F, this.w, 28.0F);
            boolean var9 = var8 && var1.m$6(this.k(), var5 + 4.0F, 26.0F, 24.0F);
            boolean var10 = var7 == Merged.this.n;
            boolean var11 = var8 && !var9 && !var10;
            float var12 = this.q.computeIfAbsent(var7, var0 -> new ComponentsHelper2()).m$0(var11, var4.dt);
            float var13 = this.O.computeIfAbsent(var7, var0 -> new ComponentsHelper2()).m$0(var9, var4.dt);
            var4.m$p(this.x, var5 + 2.0F, this.w, 28.0F, 8.0F, RenderHelper.m$e(-1, 0.03F + 0.04F * var12));
            int var14 = var10 ? UiHelper2.m$0() : (var7.isEnabled() ? -5791816 : -11646887);
            var4.icon(var7.icon, this.x + 15.0F, var5 + 16.0F, 12.5F, var14);
            float var15 = this.k() - 6.0F - (this.x + 30.0F);
            String var16 = var4.m$7(InterRegular.MEDIUM, var7.name, 11.5F, var15);
            var4.m$15(
               InterRegular.MEDIUM,
               var16,
               this.x + 30.0F,
               var5 + 16.0F,
               11.5F,
               var10 ? -790792 : RenderHelper.m$6(var7.isEnabled() ? -5791816 : -9344641, -790792, var12)
            );
            var4.m$p(this.k(), var5 + 4.0F, 26.0F, 24.0F, 7.0F, RenderHelper.m$e(-1, 0.07F * var13));
            var4.icon(57756, this.k() + 13.0F, var5 + 16.0F, 12.5F, RenderHelper.m$6(-9344641, UiHelper2.m$0(), var13));
            if (var11 || var9) {
               var1.m$2(StandardCursors.POINTING_HAND);
            }

            if (var9) {
               Merged.this.h.tooltip().m$1(var7, "Take out", null);
            }

            var5 += 32.0F;
         }
      }

      @Override
      public boolean m$j(ComponentsHelper4 var1, int var2) {
         if (var2 != 0) {
            return this.m$d(var1);
         } else {
            float var4 = this.y + 4.0F;

            for (ShowIconWidget var6 : this.B.parts) {
               if (this.m$d(var1, this.x, var4 + 2.0F, this.w, 28.0F)) {
                  if (var1.m$6(this.k(), var4 + 4.0F, 26.0F, 24.0F)) {
                     Fps.m$2(var1.ui, this.B, var6);
                     UiHelper.m$0(UiHelper.EnumLA.SPLIT, 1.08F);
                     if (true) {
                        return true;
                     }
                  }

                  if (var6 != Merged.this.n) {
                     Merged.this.open(var6);
                  }

                  return true;
               }

               var4 += 32.0F;
            }

            return this.m$d(var1);
         }
      }
   }
}
