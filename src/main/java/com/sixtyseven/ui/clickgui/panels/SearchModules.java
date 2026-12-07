package com.sixtyseven.ui.clickgui.panels;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiInterface;
import com.sixtyseven.ui.components.ComponentsHelper;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsHelper8;
import com.sixtyseven.ui.settings.NoWidgetFor;
import com.sixtyseven.ui.settings.PressAKey;
import com.sixtyseven.ui.settings.SettingsHelper;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.cursor.StandardCursors;
import org.jspecify.annotations.Nullable;

public final class SearchModules {
   public static final float RAIL_W = 196.0F;
   private static final float f = 12.0F;
   private static final float D = 16.0F;
   private static final float kY = 40.0F;
   private static final float R = 10.0F;
   private static final float P = 46.0F;
   private static final float ku = 10.0F;
   private static final float c = 16.0F;
   private static final float E = 28.0F;
   private static final float K = 290.0F;
   private static final float C = 64.0F;
   private static final float k7 = 30.0F;
   private static final float s = 17.0F;
   private static final float Z = 17.0F;
   private static final float km = 24.0F;
   private final ClickguiInterface A;
   private final List<ModuleCategory> k_ = new ArrayList<>();
   private final ComponentsHelper2[] N;
   private final ComponentsHelper2[] I;
   private final AnimationHelper2 j = new AnimationHelper2(0.0F, 240.0F, 22.0F);
   private int Q;
   private final Map<Keybind, SearchModules.NestedLB> kv = new IdentityHashMap<>();
   private final ComponentsHelper8 a = new ComponentsHelper8();
   private boolean h;
   private final ComponentsHelper2 v = new ComponentsHelper2(14.0F, 12.0F);
   private final ComponentsHelper2 k6 = new ComponentsHelper2();
   private final ComponentsHelper2 g = new ComponentsHelper2();
   private final AnimationHelper2 B = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private float kx;
   private final ComponentsHelper2 L = new ComponentsHelper2(20.0F, 6.0F);
   private float m;
   private @Nullable Keybind x;
   private @Nullable Keybind G;
   private final AnimationHelper2 kc = new AnimationHelper2(0.0F, 230.0F, 28.0F);
   private final Map<Keybind, NoWidgetFor> r = new IdentityHashMap<>();
   private final Map<Keybind, PressAKey> u = new IdentityHashMap<>();
   private final AnimationHelper2 e = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private float S;
   private final ComponentsHelper2 n = new ComponentsHelper2();
   private float d = 1.0F;
   private float w;
   private float k5;
   private SearchModules.@Nullable NestedLB kP;
   private List<Keybind> Y;
   private float V;
   private float M;
   private float kK;
   private float l;
   private float F;
   private float kM;
   private float p;
   private float U;
   private float o;
   private float kW;
   private float X;
   private float z;
   private float i;
   private float kO;
   private int y;
   private int J;
   private static final float W = 32.0F;
   private static final float k = 96.0F;
   private static final float O = 152.0F;
   private float b;
   private float T;
   private float H;
   private final ComponentsHelper2 kA;
   private final ComponentsHelper2 kE;
   private int t;
   private static final String[] ab = new String[]{
      "Search modules",
      "1 result",
      " results",
      "1 module",
      " modules",
      "Are you sure you want to enter this section?",
      "Every module in here is highly detectable.",
      "Only use them on a server with protection switched off.",
      "Cancel",
      "Enter section",
      "No matching modules",
      "Nothing here yet",
      "Try a shorter search",
      "This category has no modules",
      "Press...",
      "Press...",
      "Change keybind",
      "Set a keybind",
      "Click, then press a key or mouse button. Esc cancels, Backspace removes the bind.",
      "ON",
      "Close settings",
      "Esc"
   };

   public SearchModules(ClickguiInterface var1) {
      boolean var2 = false;
      this.Y = List.of();
      this.y = -1;
      this.J = -1;
      this.kA = new ComponentsHelper2();
      this.kE = new ComponentsHelper2();
      this.A = var1;
      this.k_.addAll(var1.categories());
      this.N = new ComponentsHelper2[this.k_.size()];
      this.I = new ComponentsHelper2[this.k_.size()];
      int var4 = 0;

      SearchModules var10000;
      while (true) {
         if (var4 < this.N.length) {
            this.N[var4] = new ComponentsHelper2(20.0F, 10.0F);
            var10000 = this;
            if (var2) {
               break;
            }

            this.I[var4] = new ComponentsHelper2(30.0F, 12.0F);
            var4++;
            if (!var2) {
               continue;
            }

            int var3 = 0;
            Keybind.r = ++var3;
         }

         this.a.placeholder = "Search modules";
         this.a.maxLength = 40;
         this.a.onChange = var1x -> {
            this.B.snap(0.0F);
            this.k5 = 0.12F;
         };
         var10000 = this;
         break;
      }

      var10000.a.onEnter = this::b;
   }

   public void m$d() {
      this.w = 0.0F;
      this.k5 = 0.0F;
   }

   public boolean m$5() {
      NoWidgetFor var1 = this.G == null ? null : this.r.get(this.G);
      return this.h || var1 != null && var1.m$8();
   }

   public boolean m$4() {
      return this.x != null;
   }

   public @Nullable Keybind m$g() {
      return this.x;
   }

   public ModuleCategory m$1() {
      return this.k_.get(this.Q);
   }

   public float[] m$0(Keybind var1, int var2) {
      SearchModules.NestedLB var3 = this.k(var1);
      float var4 = var3.y + 23.0F;

      return switch (var2) {
         case 1 -> new float[]{var3.x + var3.w - 15.0F - 10.0F, var4};
         case 2 -> new float[]{var3.badgeX + var3.badgeW / 2.0F, var4};
         default -> new float[]{var3.x + 40.0F, var4};
      };
   }

   public List<Keybind> m$k() {
      return this.Y;
   }

   public void m$f(ModuleCategory var1) {
      this.m$j(var1);
   }

   public void m$j(ModuleCategory var1) {
      int var2 = this.k_.indexOf(var1);
      if (var2 >= 0) {
         this.k(var2);
      }
   }

   public List<ComponentsHelper> m$i(Keybind var1) {
      return this.k_c0887673247371(var1).m$y();
   }

   public void open(Keybind var1) {
      int var2 = this.k_.indexOf(var1.category);
      if (var2 >= 0 && this.a.text().isEmpty()) {
         this.Q = var2;
         this.j.m$0(var2);
      }

      this.k_void(var1);
   }

   private SearchModules.NestedLB k(Keybind var1) {
      return this.kv.computeIfAbsent(var1, SearchModules.NestedLB::new);
   }

   private PressAKey k_c0232470650454(Keybind var1) {
      return this.u.computeIfAbsent(var1, var1x -> new PressAKey(var1x.keybind, this.A, var1x::m$3c));
   }

   private NoWidgetFor k_c0887673247371(Keybind var1) {
      return this.r.computeIfAbsent(var1, var1x -> {
         NoWidgetFor var2 = new NoWidgetFor();
         var2.add(this.k_c0232470650454(var1x), var1x.keybind);
         var2.add(new SettingsHelper(var1x.showInList, this.A), var1x.showInList);
         var2.m$0(var1x.settings, this.A);
         return var2;
      });
   }

   private List<Keybind> k() {
      String var2 = this.a.text().trim().toLowerCase(Locale.ROOT);
      if (var2.isEmpty()) {
         return this.k_bool() ? List.of() : this.A.modules(this.m$1());
      } else {
         ArrayList var3 = new ArrayList();

         for (Keybind var5 : this.A.modules()) {
            if (this.k_.contains(var5.category)
               && k(var5, var2)
               && (var5.category != ModuleCategory.ANTI_CHEAT_OFF || this.A.antiCheatOpen())) {
               var3.add(var5);
            }
         }

         return var3;
      }
   }

   private boolean k_bool() {
      return this.m$1() == ModuleCategory.ANTI_CHEAT_OFF && !this.A.antiCheatOpen() && this.a.text().isEmpty();
   }

   private static boolean k(Keybind var0, String var1) {
      return ClickguiInterface.matches(var0, var1);
   }

   private static float k(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return 1.0F - (1.0F - var0) * (1.0F - var0) * (1.0F - var0);
   }

   public void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var7 = var1.ui;
      float var8 = var7.dt;
      this.V = var2;
      this.M = var3;
      this.kK = var4;
      this.l = var5;
      this.w = this.w + var8 * AnimationHelper3.speed();
      this.k5 = this.k5 + var8 * AnimationHelper3.speed();
      this.k(var1, var6);
      float var9 = this.kc.m$2(var8);
      if (this.x == null && var9 < 0.002F) {
         this.G = null;
      }

      float var10 = 302.0F * Math.max(0.0F, var9);
      this.F = var2 + 196.0F;
      this.p = Math.max(160.0F, var4 - 196.0F - var10);
      this.b(var1, var6);
      this.l(var1, var6);
      if (this.G != null && var9 > 0.002F) {
         this.k(var1, var6, var9);
      }
   }

   private void k(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      float var5 = var4.dt;
      var4.m$p(this.V, this.M, 196.0F, this.l, 0.0F, 0.0F, 0.0F, 14.0F, -1945039592);
      var4.m$p(this.V + 196.0F - 1.0F, this.M, 1.0F, this.l, 0.0F, 318767103);
      float var6 = this.V + 12.0F;
      float var7 = 172.0F;
      boolean var8 = !this.a.text().isEmpty();
      float var9 = this.j.m$2(var5);
      float var10 = this.M + 16.0F + var9 * 50.0F;
      float var11 = Math.min(7.0F, Math.abs(this.j.velocity) * 1.6F);
      float var12 = k(this.w / 0.38F);
      if (!var8 && var12 > 0.01F) {
         var4.m$n(var12);
         var4.m$y(var6, var10 - var11 / 2.0F + 2.0F, var7, 40.0F + var11, 9.0F, 7.0F, 1191182336);
         var4.m$p(var6, var10 - var11 / 2.0F, var7, 40.0F + var11, 9.0F, UiHelper2.m$e());
         var4.m$12(var6, var10 - var11 / 2.0F, var7, 40.0F + var11, 9.0F, 1.0F, UiHelper2.m$0(0.34F));
         var4.m$k();
      }

      for (int var13 = 0; var13 < this.k_.size(); var13++) {
         ModuleCategory var14 = this.k_.get(var13);
         float var15 = k((this.w - var13 * 0.03F) / 0.38F);
         if (!(var15 <= 0.01F)) {
            float var16 = this.M + 16.0F + var13 * 50.0F;
            boolean var17 = var2 && var15 > 0.98F && var1.m$6(var6, var16, var7, 40.0F);
            float var18 = this.N[var13].m$0(var17, var5);
            float var19 = this.I[var13].m$0(var17 && this.y == var13, var5);
            boolean var20 = !var8 && var13 == this.Q;
            float var21 = Math.max(var18 * 0.55F, var20 ? 1.0F : 0.0F);
            var4.m$m();
            var4.m$3();
            var4.m$1a((1.0F - var15) * -26.0F, 0.0F);
            var4.m$n(var15);
            float var22 = 1.5F * var18 - var19;
            int var23 = var20
               ? UiHelper2.m$e()
               : RenderHelper.m$6(RenderHelper.m$e(-14936538, 0.55F), -14213069, var18 * 0.65F);
            int var24 = var20 ? UiHelper2.accent(0.5F) : RenderHelper.m$e(-1, 0.09F + var18 * 0.17F);
            ComponentsHelper7.m$6(
               var4, var6, var16, var7, 40.0F, 9.0F, 3.0F, var22, var23, UiHelper2.m$6(-15462628, 1.03F), var24
            );
            float var25 = var16 - var22;
            if (var20) {
               var4.m$p(var6 + 1.5F, var25 + 10.0F, 2.5F, 20.0F, 1.25F, UiHelper2.m$0());
            }

            float var26 = var6 + 16.0F + 8.5F;
            float var27 = var25 + 20.0F;
            var4.m$m();
            if (var21 > 0.01F) {
               var4.scale(1.0F + var21 * 0.1F, var26, var27);
            }

            var4.icon(var14.icon, var26, var27, 16.0F, RenderHelper.m$6(-9344641, UiHelper2.m$0(), var21));
            var4.m$j();
            float var28 = var6 + 42.0F;
            String var29 = var4.m$7(InterRegular.SEMIBOLD, var14.label, 13.5F, var6 + var7 - 12.0F - var28);
            var4.m$15(
               InterRegular.SEMIBOLD, var29, var28, var27 + 0.5F, 13.5F, RenderHelper.m$6(-5791816, -790792, var21)
            );
            if (var14 == ModuleCategory.ANTI_CHEAT_OFF) {
               var4.icon(
                  57611,
                  var6 + var7 - 15.0F,
                  var27,
                  11.0F,
                  this.A.antiCheatOpen() ? -2055622 : RenderHelper.m$6(-9344641, UiHelper2.m$0(), var21)
               );
            }

            var4.m$k();
            var4.m$9();
            var4.m$j();
            if (var17) {
               var1.m$2(StandardCursors.POINTING_HAND);
               if (this.J == var13) {
                  continue;
               }

               this.J = var13;
               UiHelper.m$0(UiHelper.EnumLA.HOVER, 1.0F + var13 * 0.04F);
               if (true) {
                  continue;
               }
            }

            if (this.J == var13) {
               this.J = -1;
            }
         }
      }
   }

   private void b(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var3 = var1.ui;
      float var4 = var3.dt;
      this.o = this.F + 16.0F;
      this.kW = this.M + 14.0F;
      this.X = Math.min(260.0F, this.p - 32.0F - 90.0F);
      float var5 = this.kW + 14.0F;
      boolean var6 = var2 && var1.m$6(this.o, this.kW, this.X, 28.0F);
      float var7 = this.k6.m$0(var6, var4);
      float var8 = this.v.m$0(this.h, var4);
      float var9 = 14.0F;
      var3.m$p(this.o, this.kW, this.X, 28.0F, var9, RenderHelper.m$e(-16317174, 0.45F + 0.15F * var8));
      var3.m$12(
         this.o,
         this.kW,
         this.X,
         28.0F,
         var9,
         1.0F,
         RenderHelper.m$6(RenderHelper.m$e(-1, 0.08F + 0.06F * var7), UiHelper2.m$0(0.6F), var8)
      );
      var3.icon(57681, this.o + 15.0F, var5, 12.5F, RenderHelper.m$6(-9344641, UiHelper2.m$0(), var8));
      boolean var10 = !this.a.text().isEmpty();
      float var11 = this.X - 30.0F - (var10 ? 26 : 10);
      if (var10) {
         float var12 = this.o + this.X - 22.0F;
         boolean var13 = var2 && var1.m$6(var12 - 2.0F, var5 - 9.0F, 18.0F, 18.0F);
         float var14 = this.g.m$0(var13, var4);
         var3.m$p(var12 - 2.0F, var5 - 9.0F, 18.0F, 18.0F, 9.0F, RenderHelper.m$e(-1, 0.08F * var14));
         var3.icon(57778, var12 + 7.0F, var5, 11.0F, RenderHelper.m$6(-9344641, -790792, var14));
         if (var13) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }
      }

      this.a.render(var1, InterRegular.MEDIUM, 11.5F, this.o + 30.0F, var5, var11, 28.0F, this.h, -790792);
      if (var6 && !var10) {
         var1.m$2(StandardCursors.IBEAM);
      }

      if (!this.k_bool()) {
         int var15 = this.Y.size();
         String var16 = var10
            ? (var15 == 1 ? "1 result" : var15 + " results")
            : (var15 == 1 ? "1 module" : var15 + " modules");
         var3.m$17(
            InterRegular.MEDIUM,
            var16,
            this.F + this.p - 16.0F,
            var5,
            10.5F,
            var10 && var15 == 0 ? -219739 : -9344641,
            false
         );
      }
   }

   private void X(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      float var5 = var4.dt;
      float var6 = this.F + this.p / 2.0F;
      float var7 = this.M + this.l / 2.0F - 100.0F;
      float[] var8 = new float[4];
      int var9 = 0;

      while (var9 < 4) {
         var8[var9] = k((this.k5 - var9 * 0.046F) / 0.42F);
         var9++;
         if (false) {
            break;
         }
      }

      var9 = RenderHelper.m$b(-2055622, 0.3F);
      var4.m$n(var8[0]);
      var4.icon(57611, var6, var7 + 15.0F + (1.0F - var8[0]) * 12.0F, 30.0F, var9);
      var4.m$k();
      var4.m$n(var8[1]);
      var4.m$14(
         InterRegular.BOLD,
         ModuleCategory.ANTI_CHEAT_OFF.label,
         var6,
         var7 + 56.0F + (1.0F - var8[1]) * 10.0F,
         18.0F,
         -790792
      );
      var4.m$k();
      float var10 = Math.min(this.p - 48.0F, 420.0F);
      var4.m$n(var8[2]);
      float var11 = (1.0F - var8[2]) * 8.0F;
      var4.m$14(
         InterRegular.MEDIUM,
         var4.m$7(InterRegular.MEDIUM, "Are you sure you want to enter this section?", 13.0F, var10),
         var6,
         var7 + 82.0F + var11,
         13.0F,
         -5791816
      );
      var4.m$14(
         InterRegular.REGULAR,
         var4.m$7(InterRegular.REGULAR, "Every module in here is highly detectable.", 11.0F, var10),
         var6,
         var7 + 102.0F + var11,
         11.0F,
         -9344641
      );
      var4.m$14(
         InterRegular.REGULAR,
         var4.m$7(InterRegular.REGULAR, "Only use them on a server with protection switched off.", 11.0F, var10),
         var6,
         var7 + 118.0F + var11,
         11.0F,
         -9344641
      );
      var4.m$k();
      float var12 = 258.0F;
      this.b = var7 + 150.0F;
      this.T = var6 - var12 / 2.0F;
      this.H = this.T + 96.0F + 10.0F;
      boolean var13 = var2 && var8[3] > 0.98F;
      boolean var14 = var13 && var1.m$6(this.T, this.b, 96.0F, 32.0F);
      boolean var15 = var13 && var1.m$6(this.H, this.b, 152.0F, 32.0F);
      float var16 = this.kA.m$0(var14, var5);
      float var17 = this.kE.m$0(var15, var5);
      var4.m$n(var8[3]);
      float var18 = (1.0F - var8[3]) * 8.0F;
      var4.m$p(this.T, this.b + var18, 96.0F, 32.0F, 8.0F, RenderHelper.m$e(-1, 0.05F + var16 * 0.05F));
      var4.m$12(this.T, this.b + var18, 96.0F, 32.0F, 8.0F, 1.0F, RenderHelper.m$e(-1, 0.11F + var16 * 0.14F));
      var4.m$14(
         InterRegular.SEMIBOLD,
         "Cancel",
         this.T + 48.0F,
         this.b + var18 + 16.0F,
         11.0F,
         RenderHelper.m$6(-5791816, -790792, var16)
      );
      var4.m$p(this.H, this.b + var18, 152.0F, 32.0F, 8.0F, RenderHelper.m$e(-2055622, 0.16F + var17 * 0.14F));
      var4.m$12(this.H, this.b + var18, 152.0F, 32.0F, 8.0F, 1.0F, RenderHelper.m$e(var9, 0.5F + var17 * 0.35F));
      var4.m$14(
         InterRegular.SEMIBOLD,
         "Enter section",
         this.H + 76.0F,
         this.b + var18 + 16.0F,
         11.0F,
         RenderHelper.m$6(var9, -1, var17 * 0.4F)
      );
      var4.m$k();
      if (var14 || var15) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }
   }

   private void X() {
      this.A.openAntiCheat();
      this.k5 = 0.04F;
      this.B.snap(0.0F);
   }

   private void k_void2() {
      this.Q = this.t;
      this.j.m$0(this.Q);
      this.k5 = 0.08F;
      UiHelper.m$0(UiHelper.EnumLA.COLLAPSE);
   }

   private void l(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      float var5 = var4.dt;
      this.Y = this.k();
      this.kM = this.M + 14.0F + 28.0F + 12.0F;
      this.U = this.M + this.l - 4.0F;
      if (this.k_bool()) {
         this.X(var1, var2);
      } else {
         float var6 = this.U - this.kM;
         int var7 = this.p - 32.0F < 380.0F ? 1 : 2;
         float var8 = (this.p - 32.0F - 10.0F * (var7 - 1)) / var7;
         int var9 = (this.Y.size() + var7 - 1) / var7;
         float var10 = var9 * 56.0F + 8.0F;
         this.kx = Math.max(0.0F, var10 - var6);
         this.B.target = Math.max(0.0F, Math.min(this.kx, this.B.target));
         float var11 = Math.max(0.0F, Math.min(this.kx, this.B.m$2(var5)));

         for (SearchModules.NestedLB var13 : this.kv.values()) {
            var13.drawn = false;
         }

         var1.m$8(this.F, this.kM - 4.0F, this.p, var6 + 4.0F);
         boolean var21 = !this.a.text().isEmpty();

         for (int var22 = 0; var22 < this.Y.size(); var22++) {
            Keybind var14 = this.Y.get(var22);
            int var15 = var22 % var7;
            int var16 = var22 / var7;
            float var17 = this.F + 16.0F + var15 * (var8 + 10.0F);
            float var18 = this.kM + 4.0F + var16 * 56.0F - var11;
            if (var18 > this.U + 8.0F || var18 + 46.0F < this.kM - 8.0F) {
               SearchModules.NestedLB var19 = this.k(var14);
               var19.hover.snap(0.0F);
               if (true) {
                  continue;
               }
            }

            float var30 = k((this.k5 - 0.06F - Math.min(var22, 14) * 0.028F) / 0.38F);
            float var20 = Math.min(1.0F, Math.min((var18 + 46.0F - this.kM) / 16.0F, (this.U - var18) / 16.0F));
            this.k(
               var1,
               this.k(var14),
               var17,
               var18,
               var8,
               var30,
               Math.max(0.0F, var20),
               var2,
               var21 ? var14.category.label : null
            );
         }

         if (this.Y.isEmpty()) {
            float var23 = this.F + this.p / 2.0F;
            float var25 = this.kM + Math.min(120.0F, var6 / 2.0F);
            var4.m$p(var23 - 14.0F, var25 - 14.0F, 28.0F, 1.0F, 0.5F, 536870911);
            var4.m$14(
               InterRegular.SEMIBOLD,
               var21 ? "No matching modules" : "Nothing here yet",
               var23,
               var25 + 6.0F,
               13.0F,
               -5791816
            );
            var4.m$14(
               InterRegular.REGULAR,
               var21 ? "Try a shorter search" : "This category has no modules",
               var23,
               var25 + 24.0F,
               11.0F,
               -9344641
            );
         }

         var1.m$7();
         if (this.kx > 0.5F) {
            boolean var24 = var2 && var1.m$6(this.F, this.kM, this.p, var6);
            this.m = Math.max(0.0F, this.m - var5);
            float var26 = this.L.m$0(this.m > 0.0F || var24 && var1.mouseX > this.F + this.p - 14.0F, var5);
            if (var26 > 0.01F) {
               float var27 = var6 - 8.0F;
               float var28 = Math.max(24.0F, var27 * var6 / var10);
               float var29 = this.kM + 4.0F + (var27 - var28) * (var11 / this.kx);
               var4.m$p(this.F + this.p - 6.0F, var29, 3.0F, var28, 1.5F, RenderHelper.m$e(-1, 0.22F * var26));
            }
         }
      }
   }

   private float k(RenderHelper2 var1, SearchModules.NestedLB var2, boolean var3) {
      if (var3) {
         return Math.max(24.0F, var1.width(InterRegular.SEMIBOLD, "Press...", 9.5F) + 12.0F);
      } else {
         return !var2.module.keybind.m$1()
            ? 24.0F
            : Math.max(24.0F, var1.width(InterRegular.SEMIBOLD, var2.module.keybind.m$6(), 9.5F) + 12.0F);
      }
   }

   private void k(
      ComponentsHelper4 var1,
      SearchModules.NestedLB var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      boolean var8,
      @Nullable String var9
   ) {
      RenderHelper2 var11 = var1.ui;
      float var12 = var11.dt;
      var2.x = var3;
      var2.y = var4;
      var2.w = var5;
      var2.drawn = var6 * var7 > 0.004F;
      if (var2.drawn) {
         boolean var13 = var8 && var6 > 0.98F && var7 > 0.15F && var1.mouseY >= this.kM && var1.mouseY <= this.U;
         boolean var14 = var13 && var1.m$6(var3, var4, var5, 46.0F);
         boolean var15 = this.A.listening() == this.u.get(var2.module) && this.u.get(var2.module) != null;
         float var16 = this.k(var11, var2, var15);
         float var17 = var3 + var5 - 30.0F - 10.0F;
         float var18 = var17 - 8.0F - var16;
         var2.badgeX = var18;
         var2.badgeW = var16;
         boolean var19 = var14 && var1.m$6(var17 - 6.0F, var4 + 23.0F - 8.5F - 8.0F, 42.0F, 33.0F);
         boolean var20 = var14 && !var19 && var1.m$6(var18 - 3.0F, var4 + 23.0F - 8.5F - 6.0F, var16 + 6.0F, 29.0F);
         float var21 = var2.hover.m$0(var14, var12);
         float var22 = var2.press.m$0(this.kP == var2 && var14, var12);
         float var23 = var2.on.m$0(var2.module.isEnabled(), var12);
         float var24 = var2.sel.m$0(this.x == var2.module, var12);
         float var25 = var2.badgeHover.m$0(var20, var12);
         float var26 = var2.switchHover.m$0(var19, var12);
         var2.knob.m$0(var2.module.isEnabled() ? 1.0F : 0.0F);
         float var27 = var2.knob.m$2(var12);
         int var28 = var2.module.category == ModuleCategory.ANTI_CHEAT_OFF ? -2055622 : UiHelper2.m$0();
         var11.m$m();
         var11.m$3();
         var11.m$1a((1.0F - var6) * 16.0F, (1.0F - var6) * 10.0F);
         if (var22 > 0.01F) {
            var11.scale(1.0F - 0.012F * var22, var3 + var5 / 2.0F, var4 + 23.0F);
         }

         var11.m$n(var6 * var7);
         float var29 = 2.5F * var21 - 1.5F * var22 + var24;
         int var30 = RenderHelper.m$6(
            RenderHelper.m$e(-1, 0.08F + 0.06F * var21), RenderHelper.m$e(var28, 0.75F), var24
         );
         ComponentsHelper7.m$6(
            var11,
            var3,
            var4,
            var5,
            46.0F,
            9.0F,
            4.0F,
            var29,
            UiHelper2.m$3(var24, var21),
            -15002333,
            RenderHelper.m$6(var30, 1711276031, 0.25F * (1.0F - var24) * var21)
         );
         float var31 = var4 - var29;
         float var32 = var31 + 23.0F;
         if (var2.rippleAge >= 0.0F) {
            var2.rippleAge += var12;
            float var33 = Math.min(1.0F, var2.rippleAge / 0.5F);
            float var34 = 10.0F + k(var33) * var5 * 0.9F;
            var1.m$8(var3, var31, var5, 46.0F);
            var11.m$y(
               var2.rippleX - var34,
               var2.rippleY - var29 - var34,
               var34 * 2.0F,
               var34 * 2.0F,
               var34,
               var34 * 0.35F,
               RenderHelper.m$e(var28, 0.13F * (1.0F - var33))
            );
            var1.m$7();
            if (var33 >= 1.0F) {
               var2.rippleAge = -1.0F;
            }
         }

         if (var23 > 0.01F) {
            float var45 = 28.0F * var23;
            var11.m$p(var3 + 1.5F, var32 - var45 / 2.0F, 2.5F, var45, 1.25F, RenderHelper.m$e(var28, var23));
         }

         float var46 = var15 ? (float)(0.55 + 0.45 * Math.sin(var11.time * 4.5)) : 1.0F;
         int var47 = var15
            ? RenderHelper.m$e(UiHelper2.m$0(), 0.2F * var46)
            : RenderHelper.m$e(-1, 0.05F + 0.06F * var25);
         int var35 = var15
            ? RenderHelper.m$e(UiHelper2.m$0(), 0.5F + 0.4F * var46)
            : RenderHelper.m$e(-1, 0.1F + 0.18F * var25);
         var11.m$p(var18, var32 - 8.5F, var16, 17.0F, 5.0F, var47);
         var11.m$12(var18, var32 - 8.5F, var16, 17.0F, 5.0F, 1.0F, var35);
         if (var15) {
            var11.m$14(InterRegular.SEMIBOLD, "Press...", var18 + var16 / 2.0F, var32, 9.5F, UiHelper2.m$0());
         } else if (var2.module.keybind.m$1()) {
            var11.m$14(
               InterRegular.SEMIBOLD,
               var2.module.keybind.m$6(),
               var18 + var16 / 2.0F,
               var32,
               9.5F,
               RenderHelper.m$6(-9344641, -790792, var25)
            );
         } else {
            int var36 = RenderHelper.m$6(-11646887, -5791816, var25);
            var11.m$12(var18 + var16 / 2.0F - 4.5F, var32 - 4.0F, 9.0F, 8.0F, 2.0F, 1.0F, var36);
            var11.m$p(var18 + var16 / 2.0F - 2.0F, var32 - 0.5F, 4.0F, 1.0F, 0.5F, var36);
         }

         float var48 = var3 + 12.0F;
         float var37 = var18 - 6.0F;
         int var38 = RenderHelper.m$6(RenderHelper.m$6(-5791816, -790792, Math.max(var21, var24)), var28, var23 * 0.8F);
         String var39 = var11.m$7(InterRegular.SEMIBOLD, var2.module.name, 13.5F, var37 - var48);
         float var40 = var11.m$15(InterRegular.SEMIBOLD, var39, var48, var32 + 0.5F, 13.5F, var38);
         float var41 = var48 + var40 + 18.0F;
         float var42 = var37 - var41;
         var2.meta = Math.max(0.0F, Math.min(1.0F, (var42 - 60.0F) / 50.0F));
         String var43 = var9 != null ? var9 : var2.module.description;
         if (var2.meta > 0.01F && !var43.isEmpty()) {
            var11.m$n(var2.meta);
            String var44 = var11.m$7(InterRegular.REGULAR, var43, 10.5F, var42);
            var11.m$17(InterRegular.REGULAR, var44, var37, var32 + 0.5F, 10.5F, -11646887, false);
            var11.m$k();
         }

         this.k(var11, var17, var32 - 8.5F, var27, var23, Math.max(var21 * 0.5F, var26), var28);
         var11.m$k();
         var11.m$9();
         var11.m$j();
         if (var14) {
            var1.m$2(StandardCursors.POINTING_HAND);
            if (var20) {
               this.A
                  .tooltip()
                  .m$1(
                     var2.badgeHover,
                     var2.module.keybind.m$1() ? "Change keybind" : "Set a keybind",
                     "Click, then press a key or mouse button. Esc cancels, Backspace removes the bind."
                  );
            } else if (var2.meta < 0.5F && !var2.module.description.isEmpty()) {
               this.A
                  .tooltip()
                  .m$1(var2, var2.module.name, var2.module.description, var2.module.isEnabled() ? "ON" : null);
            }
         }
      }
   }

   private void k(RenderHelper2 var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      float var8 = 8.5F;
      var5 = Math.max(0.0F, Math.min(1.0F, var5));
      var1.m$p(var2, var3, 30.0F, 17.0F, var8, -232119500);
      if (var5 > 0.01F) {
         var1.m$p(var2, var3, 30.0F, 17.0F, var8, RenderHelper.m$e(var7, var5));
      }

      var1.m$12(
         var2,
         var3,
         30.0F,
         17.0F,
         var8,
         1.0F,
         RenderHelper.m$6(RenderHelper.m$e(-1, 0.1F + 0.06F * var6), RenderHelper.m$e(var7, 0.7F), var5)
      );
      float var9 = var8 - 3.0F;
      float var10 = var2 + var8 + 13.0F * var4;
      var1.m$y(var10 - var9, var3 + var8 - var9 + 1.0F, var9 * 2.0F, var9 * 2.0F, var9, 2.0F, 1493172224);
      var1.m$5(var10, var3 + var8, var9, RenderHelper.m$6(-7633766, -1, var5 * 0.85F + var6 * 0.15F));
   }

   private void k(ComponentsHelper4 var1, boolean var2, float var3) {
      RenderHelper2 var4 = var1.ui;
      float var5 = var4.dt;
      Keybind var6 = this.G;
      if (var6 != null) {
         this.i = this.M + 12.0F;
         this.kO = this.l - 24.0F;
         this.z = this.V + this.kK - 12.0F - 290.0F + (1.0F - var3) * 320.0F;
         float var7 = this.z;
         float var8 = this.i;
         this.d = Math.min(1.0F, this.d + var5 * 4.5F);
         var4.m$n(Math.min(1.0F, var3 * 1.4F));
         var4.m$y(var7, var8 + 8.0F, 290.0F, this.kO, 12.0F, 16.0F, 1711276032);
         var4.m$s(var7, var8, 290.0F, this.kO, 12.0F, UiHelper2.m$6(-14870745, 1.03F), UiHelper2.m$6(-15922670, 1.03F));
         var4.m$13(var7 + 0.5F, var8 + 0.5F, 289.0F, this.kO - 1.0F, 11.5F, 1.0F, 788529151, 184549375);
         boolean var9 = var2 && var3 > 0.95F;
         float var10 = k(this.d);
         var4.m$m();
         var4.m$3();
         var4.m$1a(20.0F * (1.0F - var10), 0.0F);
         var4.m$n(var10);
         float var11 = var7 + 16.0F;
         String var12 = var4.m$7(InterRegular.BOLD, var6.name, 18.0F, 232.0F);
         var4.m$15(InterRegular.BOLD, var12, var11, var8 + 24.0F, 18.0F, -790792);
         String var13 = var6.description.isEmpty() ? var6.category.label : var6.description;
         var4.m$15(
            InterRegular.REGULAR,
            var4.m$7(InterRegular.REGULAR, var13, 10.5F, 258.0F),
            var11,
            var8 + 45.0F,
            10.5F,
            -9344641
         );
         float var14 = var7 + 290.0F - 22.0F;
         float var15 = var8 + 22.0F;
         boolean var16 = var9 && var1.m$6(var14 - 12.0F, var15 - 12.0F, 24.0F, 24.0F);
         float var17 = this.n.m$0(var16, var5);
         if (var17 > 0.01F) {
            var4.m$5(var14, var15, 11.0F, RenderHelper.m$e(-1, 0.07F * var17));
         }

         var4.icon(57455, var14, var15, 14.0F, RenderHelper.m$6(-9344641, UiHelper2.m$0(), var17), -0.25F * var17);
         if (var16) {
            var1.m$2(StandardCursors.POINTING_HAND);
            this.A.tooltip().m$1(this.n, "Close settings", null, "Esc");
         }

         var4.m$p(var7 + 14.0F, var8 + 64.0F - 1.0F, 262.0F, 1.0F, 0.0F, 318767103);
         NoWidgetFor var18 = this.k_c0887673247371(var6);
         float var19 = var8 + 64.0F + 6.0F;
         float var20 = this.kO - 64.0F - 12.0F;
         float var21 = 258.0F;
         float var22 = var18.height(var21) + 8.0F;
         this.S = Math.max(0.0F, var22 - var20);
         this.e.target = Math.max(0.0F, Math.min(this.S, this.e.target));
         float var23 = Math.max(0.0F, Math.min(this.S, this.e.m$2(var5)));
         var1.m$8(var7 + 2.0F, var19, 286.0F, var20);
         var18.render(
            var1, var11, var19 + 4.0F - var23, var21, var9 && var10 > 0.95F && var1.m$6(var7, var19, 290.0F, var20)
         );
         var1.m$7();
         if (this.S > 0.5F) {
            float var24 = var20 - 8.0F;
            float var25 = Math.max(24.0F, var24 * var20 / var22);
            float var26 = var19 + 4.0F + (var24 - var25) * (var23 / this.S);
            var4.m$p(var7 + 290.0F - 6.0F, var26, 3.0F, var25, 1.5F, 704643071);
         }

         var4.m$k();
         var4.m$9();
         var4.m$j();
         var4.m$k();
      }
   }

   private void k_void(Keybind var1) {
      if (this.x == var1) {
         this.m$3();
      } else {
         if (this.G != null && this.r.get(this.G) != null) {
            this.r.get(this.G).m$5();
         }

         boolean var2 = this.x != null;
         this.x = var1;
         this.G = var1;
         this.kc.m$0(1.0F);
         this.e.snap(0.0F);
         this.d = var2 ? 0.0F : 1.0F;
         UiHelper.m$0(UiHelper.EnumLA.EXPAND);
      }
   }

   public void m$3() {
      if (this.x != null) {
         NoWidgetFor var1 = this.r.get(this.x);
         if (var1 != null) {
            var1.m$5();
         }

         this.x = null;
         this.kc.m$0(0.0F);
         UiHelper.m$0(UiHelper.EnumLA.COLLAPSE);
      }
   }

   private void k(SearchModules.NestedLB var1, float var2, float var3) {
      var1.module.m$6j();
      var1.rippleAge = 0.0F;
      var1.rippleX = var2;
      var1.rippleY = var3;
      var1.module.m$50();
      this.A.tooltip().m$0();
   }

   private void b() {
      if (this.Y.isEmpty()) {
         UiHelper.m$0(UiHelper.EnumLA.ERROR, 1.2F, 0.5F);
      } else {
         SearchModules.NestedLB var1 = this.k(this.Y.get(0));
         this.k(var1, var1.x + 20.0F, var1.y + 23.0F);
      }
   }

   private void k(int var1) {
      if (var1 >= 0 && var1 < this.k_.size()) {
         ModuleCategory var3 = this.k_.get(var1);
         if (var3 != ModuleCategory.ANTI_CHEAT_OFF || !this.A.modules(var3).isEmpty()) {
            if (!this.a.text().isEmpty()) {
               this.a.m$9("");
            }

            if (var1 != this.Q) {
               this.t = this.Q;
               this.Q = var1;
               this.j.m$0(var1);
               this.B.snap(0.0F);
               this.k5 = 0.08F;
               if (this.k_bool()) {
                  this.m$3();
               }

               UiHelper.m$0(UiHelper.EnumLA.TAB, 1.0F + var1 * 0.03F);
            } else {
               UiHelper.m$0(UiHelper.EnumLA.CLICK, 0.9F);
            }
         }
      }
   }

   public boolean m$9(ComponentsHelper4 var1, int var2) {
      boolean var4 = this.G != null && this.kc.value > 0.6F && var1.m$6(this.z, this.i, 290.0F, this.kO);
      if (!var4 && this.G != null && this.r.get(this.G) != null) {
         this.r.get(this.G).m$5();
         if (var1.focus instanceof ComponentsHelper) {
            var1.focus = null;
         }
      }

      if (var1.m$6(this.o, this.kW, this.X, 28.0F)) {
         float var12 = this.kW + 14.0F;
         if (!this.a.text().isEmpty() && var1.m$6(this.o + this.X - 24.0F, var12 - 9.0F, 18.0F, 18.0F)) {
            this.a.m$9("");
            UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.3F, 0.7F);
            return true;
         } else {
            this.m$h(true);
            this.a.m$4(var1.mouseX, ComponentsHelper4.m$b());
            return true;
         }
      } else {
         if (this.h && this.a.text().isEmpty()) {
            this.m$h(false);
         } else {
            this.h = false;
         }

         float var5 = this.V + 12.0F;

         for (int var6 = 0; var6 < this.k_.size(); var6++) {
            float var7 = this.M + 16.0F + var6 * 50.0F;
            if (var1.m$6(var5, var7, 172.0F, 40.0F)) {
               this.y = var6;
               this.k(var6);
               return true;
            }
         }

         if (var4) {
            if (var1.m$6(this.z + 290.0F - 34.0F, this.i + 10.0F, 24.0F, 24.0F)) {
               this.m$3();
               return true;
            } else {
               if (var1.mouseY >= this.i + 64.0F) {
                  this.k_c0887673247371(this.G).m$j(var1, var2);
               }

               return true;
            }
         } else if (this.k_bool()) {
            if (var2 == 0 && var1.m$6(this.H, this.b, 152.0F, 32.0F)) {
               this.X();
            } else if (var2 == 0 && var1.m$6(this.T, this.b, 96.0F, 32.0F)) {
               this.k_void2();
            }

            return true;
         } else {
            if (var1.mouseY >= this.kM && var1.mouseY <= this.U) {
               for (Keybind var14 : this.Y) {
                  SearchModules.NestedLB var8 = this.kv.get(var14);
                  if (var8 != null && var8.drawn && var1.m$6(var8.x, var8.y, var8.w, 46.0F)) {
                     float var9 = var8.y + 23.0F;
                     boolean var10 = var1.m$6(var8.badgeX - 3.0F, var9 - 8.5F - 6.0F, var8.badgeW + 6.0F, 29.0F);
                     this.kP = var8;
                     if (var2 == 2 || var2 == 0 && var10) {
                        PressAKey var11 = this.k_c0232470650454(var14);
                        if (this.A.listening() == var11) {
                           var11.cancel();
                        } else {
                           var11.m$h();
                           UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.25F);
                        }
                     } else if (var2 == 0) {
                        this.k(var8, var1.mouseX, var1.mouseY);
                     } else if (var2 == 1) {
                        var8.rippleAge = 0.0F;
                        var8.rippleX = var1.mouseX;
                        var8.rippleY = var1.mouseY;
                        this.k_void(var14);
                     }

                     return true;
                  }
               }
            }

            return false;
         }
      }
   }

   public void m$b(ComponentsHelper4 var1, int var2) {
      this.kP = null;
      this.y = -1;
      this.a.m$6();
      if (this.G != null && this.r.get(this.G) != null) {
         this.r.get(this.G).m$l(var1, var2);
      }
   }

   public void m$a(ComponentsHelper4 var1) {
      if (this.h) {
         this.a.m$5(var1.mouseX);
      }

      if (this.G != null && this.x != null && this.r.get(this.G) != null) {
         this.r.get(this.G).m$k(var1);
      }
   }

   public boolean m$c(ComponentsHelper4 var1, double var2) {
      if (this.G != null && this.kc.value > 0.6F && var1.m$6(this.z, this.i, 290.0F, this.kO)) {
         NoWidgetFor var5 = this.k_c0887673247371(this.G);
         if ((this.S <= 0.0F || ComponentsHelper4.m$1()) && var5.m$m(var1, var2)) {
            return true;
         } else {
            this.e.m$0(Math.max(0.0F, Math.min(this.S, this.e.target - (float)var2 * 46.0F)));
            return true;
         }
      } else if (var1.m$6(this.F, this.kM, this.p, this.U - this.kM) && this.kx > 0.0F) {
         this.B.m$0(Math.max(0.0F, Math.min(this.kx, this.B.target - (float)var2 * 46.0F)));
         this.m = 0.8F;
         this.A.tooltip().m$0();
         return true;
      } else if (var1.m$6(this.V, this.M, 196.0F, this.l) && var2 != 0.0) {
         int var4 = Math.max(0, Math.min(this.k_.size() - 1, this.Q - (int)Math.signum(var2)));
         if (var4 != this.Q) {
            this.k(var4);
         }

         return true;
      } else {
         return false;
      }
   }

   public void m$h(boolean var1) {
      if (this.h != var1) {
         this.h = var1;
         this.a.m$7();
         if (var1) {
            UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.3F, 0.6F);
         }
      }
   }

   public boolean m$e() {
      return this.h;
   }

   public boolean m$6() {
      NoWidgetFor var1 = this.x == null ? null : this.r.get(this.x);
      if (var1 != null && var1.m$r()) {
         var1.m$5();
         return true;
      } else if (this.k_bool()) {
         this.k_void2();
         return true;
      } else if (!this.a.text().isEmpty()) {
         this.a.m$9("");
         UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.3F, 0.7F);
         return true;
      } else if (this.h) {
         this.m$h(false);
         return true;
      } else if (this.x != null) {
         this.m$3();
         return true;
      } else {
         return false;
      }
   }

   public boolean m$8(ComponentsHelper4 var1, int var2, int var3) {
      if (this.h) {
         if (var2 != 256) {
            this.a.m$3(var2, var3);
            return true;
         } else {
            if (!this.a.text().isEmpty()) {
               this.a.m$9("");
               UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.3F, 0.7F);
               if (true) {
                  return true;
               }
            }

            this.m$h(false);
            return true;
         }
      } else {
         if (this.G != null && this.x != null) {
            NoWidgetFor var5 = this.r.get(this.G);
            if (var5 != null && var5.m$8()) {
               return false;
            }
         }

         if (!this.k_bool() || var2 != 257 && var2 != 335) {
            if (var2 != 265 && var2 != 264) {
               return false;
            } else {
               int var6 = Math.floorMod(this.Q + (var2 == 264 ? 1 : -1), this.k_.size());
               this.k(var6);
               return true;
            }
         } else {
            this.X();
            return true;
         }
      }
   }

   public boolean m$2(ComponentsHelper4 var1, int var2) {
      if (this.h) {
         this.a.m$0(var2);
         return true;
      } else if (Character.isLetter(var2) && !this.m$5()) {
         this.m$h(true);
         this.a.m$0(var2);
         return true;
      } else {
         return false;
      }
   }

   public void m$7() {
      this.m$h(true);
      this.a.m$8();
   }

   private static final class NestedLB {
      final Keybind module;
      final ComponentsHelper2 hover = new ComponentsHelper2(16.0F, 10.0F);
      final ComponentsHelper2 press = new ComponentsHelper2(30.0F, 12.0F);
      final ComponentsHelper2 on;
      final ComponentsHelper2 sel = new ComponentsHelper2(14.0F, 10.0F);
      final ComponentsHelper2 badgeHover = new ComponentsHelper2();
      final ComponentsHelper2 switchHover = new ComponentsHelper2();
      final AnimationHelper2 knob;
      float x;
      float y;
      float w;
      boolean drawn;
      float meta;
      float rippleAge = -1.0F;
      float rippleX;
      float rippleY;
      float badgeX;
      float badgeW;

      NestedLB(Keybind var1) {
         this.module = var1;
         this.on = new ComponentsHelper2(var1.isEnabled() ? 1.0F : 0.0F, 12.0F, 10.0F);
         this.knob = new AnimationHelper2(var1.isEnabled() ? 1.0F : 0.0F, 520.0F, 26.0F);
      }
   }
}
