package com.sixtyseven.hud;

import com.sixtyseven.animation.AnimationHelper;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.config.Pink;
import com.sixtyseven.hud.widgets.ShowIconWidget;
import com.sixtyseven.module.setting.SettingHelper;
import com.sixtyseven.module.setting.SettingHelper2;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper3;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsHelper9;
import com.sixtyseven.ui.components.ComponentsInterface;
import com.sixtyseven.ui.components.ComponentsInterface2;
import com.sixtyseven.ui.settings.NoWidgetFor;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.InputUtil.Type;
import org.jspecify.annotations.Nullable;

public final class Split implements ComponentsInterface2 {
   private static final float o = 6.0F;
   private static final float r = 8.0F;
   private static final float q = 10.0F;
   private final ComponentsHelper4 t = new ComponentsHelper4();
   private final ComponentsHelper3 f = new ComponentsHelper3();
   private boolean h;
   private boolean C;
   private final AnimationHelper v = new AnimationHelper(
      0.25F, 0.15F, AnimationInterface.OUT_CUBIC, AnimationInterface.IN_CUBIC
   );
   private @Nullable Background y;
   private @Nullable Background A;
   private @Nullable Background s;
   private @Nullable Background i;
   private boolean E;
   private boolean b;
   private float Q;
   private float O;
   private float K;
   private float x;
   private float B = Float.NaN;
   private float u = Float.NaN;
   private final ComponentsHelper2 L = new ComponentsHelper2(30.0F, 10.0F);
   private final ComponentsHelper2 a = new ComponentsHelper2(30.0F, 10.0F);
   private float n = Float.NaN;
   private float m = Float.NaN;
   private final Map<Background, ComponentsHelper2> R = new IdentityHashMap<>();
   private final Map<Background, ComponentsHelper2> F = new IdentityHashMap<>();
   private Split.@Nullable TargetData w;
   private final ComponentsHelper2 V = new ComponentsHelper2(22.0F, 12.0F);
   private @Nullable Merged Z;
   private int z = -1;
   private Split.@Nullable NestedLA D;
   private @Nullable ComponentsHelper9 I;
   private ComponentsInterface2.@Nullable CallbackLA k;
   private float X = Float.NaN;
   private float l = Float.NaN;

   public boolean active() {
      return this.h;
   }

   public boolean m$f(@Nullable Background var1) {
      return this.C;
   }

   public void open(boolean var1) {
      this.h = true;
      this.C = var1;
      this.v.m$4(true);
   }

   public void close() {
      this.h = false;
      this.v.m$3(false);
      this.A = null;
      this.i = null;
      this.w = null;
      this.Z = null;
      this.D = null;
      this.y = null;
      this.k = null;
      this.t.focus = null;
      this.t.dragging = null;
      Pink.m$1();
   }

   public @Nullable Background m$3() {
      return this.b ? this.A : null;
   }

   public @Nullable Background m$6() {
      return this.w == null ? null : this.w.target;
   }

   public int m$5() {
      return this.w == null ? 0 : this.w.index;
   }

   public List<ShowIconWidget> m$4() {
      return this.w == null ? List.of() : this.w.incoming;
   }

   public @Nullable Merged m$e() {
      return this.Z;
   }

   public int m$d() {
      return this.z;
   }

   public static float @Nullable [] m$9(Background var0) {
      Split var1 = Fps.m$0();
      return var1 == null
         ? null
         : new float[]{
            (var1.t.mouseX - var0.m$3h(var1.t.width)) / var0.scale,
            (var1.t.mouseY - var0.m$6k(var1.t.height)) / var0.scale
         };
   }

   private float[] k(Background var1) {
      return new float[]{
         (this.t.mouseX - var1.m$3h(this.t.width)) / var1.scale,
         (this.t.mouseY - var1.m$6k(this.t.height)) / var1.scale
      };
   }

   private void k() {
      Window var1 = MinecraftClient.getInstance().getWindow();
      this.t.uiScale = Fps.uiScale();
      this.t.base = this.t.uiScale / var1.getScaleFactor();
      this.t.width = Fps.m$f();
      this.t.height = Fps.m$e();
   }

   private boolean k_bool(Background var1) {
      return (var1.isEnabled() || this.C) && var1.m$5n() > 0.0F;
   }

   private boolean k(Background var1, float var2, float var3) {
      float var4 = var1.m$3h(this.t.width);
      float var5 = var1.m$6k(this.t.height);
      return var2 >= var4 - 4.0F
         && var2 <= var4 + var1.m$5o() + 4.0F
         && var3 >= var5 - 4.0F
         && var3 <= var5 + var1.m$5n() + 4.0F;
   }

   private @Nullable Background k(float var1, float var2) {
      Background var4 = null;

      for (Background var6 : Fps.m$6()) {
         if (this.k_bool(var6) && this.k(var6, var1, var2)) {
            var4 = var6;
         }
      }

      return var4;
   }

   public void render(DrawContext var1, boolean var2) {
      if (this.h) {
         MinecraftClient var4 = MinecraftClient.getInstance();
         Window var5 = var4.getWindow();
         this.k();
         this.t.m$a(var4.mouse.getScaledX(var5), var4.mouse.getScaledY(var5));
         RenderHelper2 var6 = this.t.ui;
         var6.m$2(var1, this.t.base);
         this.t.m$9();
         this.v.m$7(var6.dt);
         float var7 = this.v.m$8();
         boolean var8 = this.D != null && this.D.m$2(this.t);
         this.y = this.A != null ? this.A : (var8 ? null : this.k(this.t.mouseX, this.t.mouseY));
         this.Z = null;
         this.z = -1;
         if (this.D == null && this.A == null && this.i == null && this.y instanceof Merged var9) {
            int var25 = this.k(var9);
            if (var25 > 0) {
               this.Z = var9;
               this.z = var25;
            }
         }

         var6.m$n(var7);
         float var24 = this.L.m$0(!Float.isNaN(this.B), var6.dt);
         float var26 = this.a.m$0(!Float.isNaN(this.u), var6.dt);
         if (!Float.isNaN(this.B)) {
            this.n = this.B;
         }

         if (!Float.isNaN(this.u)) {
            this.m = this.u;
         }

         if (var24 > 0.01F && !Float.isNaN(this.n)) {
            var6.m$p(this.n - 0.5F, 0.0F, 1.0F, this.t.height, 0.0F, UiHelper2.accent(0.7F * var24));
         }

         if (var26 > 0.01F && !Float.isNaN(this.m)) {
            var6.m$p(0.0F, this.m - 0.5F, this.t.width, 1.0F, 0.0F, UiHelper2.accent(0.7F * var26));
         }

         Background var11 = this.m$6();
         float var12 = this.V.m$0(var11 != null, var6.dt);

         for (Background var14 : Fps.m$6()) {
            if (this.k_bool(var14)) {
               float var15 = var14.m$3h(this.t.width);
               float var16 = var14.m$6k(this.t.height);
               float var17 = var14.m$5o();
               float var18 = var14.m$5n();
               boolean var19 = var14 != var11 && (var14 == this.y || var14 == this.s && this.D != null);
               float var20 = this.R
                  .computeIfAbsent(var14, var0 -> new ComponentsHelper2(22.0F, 10.0F))
                  .m$0(var19, var6.dt);
               float var21 = 5.0F;
               if (var14 != var11) {
                  var6.m$12(
                     var15 - var21,
                     var16 - var21,
                     var17 + var21 * 2.0F,
                     var18 + var21 * 2.0F,
                     10.0F,
                     1.0F,
                     RenderHelper.m$e(-1, 0.14F * (1.0F - var20))
                  );
               }

               if (var20 > 0.01F) {
                  float var22 = var14 == this.A ? 1.0F - var12 : 1.0F;
                  var6.m$n(var22);
                  var6.m$p(
                     var15 - var21,
                     var16 - var21,
                     var17 + var21 * 2.0F,
                     var18 + var21 * 2.0F,
                     10.0F,
                     UiHelper2.accent(0.07F * var20)
                  );
                  this.k(
                     var6,
                     var15 - var21,
                     var16 - var21,
                     var17 + var21 * 2.0F,
                     var18 + var21 * 2.0F,
                     UiHelper2.accent(var20)
                  );
                  var6.m$k();
                  this.k(var6, var14, var15, var16, var17, var18, var21, var20, var12);
               }

               if (!var14.isEnabled()) {
                  float var27 = var15 + var17 + var21 - 9.0F;
                  float var23 = var16 - var21 - 9.0F;
                  var6.m$5(var27, var23, 9.0F, -232974553);
                  var6.m$t(var27, var23, 9.0F, 1.0F, 654311423);
                  var6.icon(57531, var27, var23, 10.0F, -5791816);
               }
            }
         }

         var6.m$k();
         if (this.D != null) {
            this.D.render(this.t);
            if (this.D.m$4()) {
               this.D = null;
            }
         }

         if (this.I != null) {
            this.I.render(this.t);
            if (this.I.m$1()) {
               this.I = null;
            }
         }

         if (this.Z != null) {
            this.f.m$1(this.Z.strip, "Split", null);
         }

         this.f.render(this.t);
         if (this.A != null) {
            this.t.m$2(StandardCursors.RESIZE_ALL);
         } else if (this.y != null) {
            this.t.m$2(StandardCursors.POINTING_HAND);
         }

         var6.m$8();
         var1.setCursor(this.t.m$c());
      }
   }

   private void k(
      RenderHelper2 var1,
      Background var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9
   ) {
      boolean var11;
      float var12;
      String var13;
      String var14;
      label49: {
         var11 = var2 == this.A && this.w != null;
         var12 = this.F.computeIfAbsent(var2, var0 -> new ComponentsHelper2(30.0F, 2.0F)).m$0(false, var1.dt);
         if (var11) {
            var13 = "Merge into";
            var14 = this.w.target.label();
            if (true) {
               break label49;
            }
         }

         var13 = var2.label();
         var14 = Math.round(var2.scale * 100.0F) + "%";
      }

      var13 = var1.m$7(InterRegular.SEMIBOLD, var13, 10.5F, 220.0F);
      var14 = var1.m$7(InterRegular.MEDIUM, var14, 10.5F, 180.0F);
      float var15 = var11 ? 15.0F : 0.0F;
      float var16 = var15
         + var1.width(InterRegular.SEMIBOLD, var13, 10.5F)
         + 6.0F
         + var1.width(InterRegular.MEDIUM, var14, 10.5F, true)
         + 16.0F;
      float var17 = Math.max(4.0F, Math.min(this.t.width - var16 - 4.0F, var3 + var5 / 2.0F - var16 / 2.0F));
      float var18 = var4 - var7 - 26.0F < 4.0F ? var4 + var6 + var7 + 6.0F : var4 - var7 - 26.0F;
      var1.m$n(var8);
      var1.m$y(var17, var18 + 3.0F, var16, 20.0F, 7.0F, 6.0F, 1711276032);
      var1.m$p(var17, var18, var16, 20.0F, 7.0F, -182642905);
      var1.m$12(var17, var18, var16, 20.0F, 7.0F, 1.0F, UiHelper2.accent(0.45F + 0.35F * (var11 ? var9 : 0.0F)));
      float var19 = var17 + 8.0F;
      if (var11) {
         var1.icon(57602, var19 + 5.0F, var18 + 10.0F, 11.0F, UiHelper2.m$0());
         var19 += var15;
      }

      float var20 = var1.m$15(
         InterRegular.SEMIBOLD, var13, var19, var18 + 10.0F, 10.5F, var11 ? UiHelper2.m$0() : -790792
      );
      var1.m$15(
         InterRegular.MEDIUM,
         var14,
         var19 + var20 + 6.0F,
         var18 + 10.0F,
         10.5F,
         var11 ? -790792 : RenderHelper.m$6(-9344641, UiHelper2.m$0(), var12),
         !var11
      );
      var1.m$k();
   }

   private void k(RenderHelper2 var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = Math.min(12.0F, Math.min(var4, var5) / 3.0F);
      float var8 = 2.0F;
      var1.m$p(var2, var3, var7, var8, 1.0F, var6);
      var1.m$p(var2, var3, var8, var7, 1.0F, var6);
      var1.m$p(var2 + var4 - var7, var3, var7, var8, 1.0F, var6);
      var1.m$p(var2 + var4 - var8, var3, var8, var7, 1.0F, var6);
      var1.m$p(var2, var3 + var5 - var8, var7, var8, 1.0F, var6);
      var1.m$p(var2, var3 + var5 - var7, var8, var7, 1.0F, var6);
      var1.m$p(var2 + var4 - var7, var3 + var5 - var8, var7, var8, 1.0F, var6);
      var1.m$p(var2 + var4 - var8, var3 + var5 - var7, var8, var7, 1.0F, var6);
   }

   private int k(Merged var1) {
      float var3 = var1.m$3h(this.t.width);
      float var4 = var1.m$6k(this.t.height);
      float var5 = var1.scale;
      int var6 = -1;
      float var7 = Math.max(10.0F, 9.5F * var5);
      ShowIconWidget var8 = null;

      for (int var9 = 0; var9 < var1.parts.size(); var9++) {
         ShowIconWidget var10 = var1.parts.get(var9);
         if (var10.isEnabled() || this.C) {
            if (var8 != null) {
               float[] var11 = var1.strip.m$5(var1.parts, var9, var1.column());
               if (var11 != null) {
                  float var12 = (float)Math.hypot(
                     this.t.mouseX - (var3 + var11[0] * var5), this.t.mouseY - (var4 + var11[1] * var5)
                  );
                  if (var12 < var7) {
                     var7 = var12;
                     var6 = var9;
                  }
               }
            }

            var8 = var10;
         }
      }

      return var6;
   }

   private void k(double var1, double var3) {
      this.k();
      this.t.m$a(var1, var3);
   }

   public boolean m$7(double var1, double var3, int var5) {
      if (!this.h) {
         return false;
      } else {
         this.k(var1, var3);
         if (this.k != null && var5 >= 2) {
            this.k.accept(Type.MOUSE.createFromCode(var5));
            return true;
         } else if (this.I != null && !this.I.m$1()) {
            this.I.m$3(this.t);
            return true;
         } else {
            if (this.D != null && !this.D.m$1()) {
               if (this.D.m$2(this.t)) {
                  this.D.m$6(this.t, var5);
                  return true;
               }

               this.D.close();
            }

            Background var6 = this.k(this.t.mouseX, this.t.mouseY);
            if (var6 == null) {
               return false;
            } else {
               float[] var7 = this.k(var6);
               if (var6.m$1o(var7[0], var7[1], var5)) {
                  if (var5 == 0) {
                     this.i = var6;
                  }

                  return true;
               } else {
                  if (var5 == 0 && var6 instanceof Merged var8) {
                     int var9 = this.k(var8);
                     if (var9 > 0) {
                        Fps.split(this.t.ui, var8, var9);
                        this.s = null;
                        this.f.m$0();
                        UiHelper.m$0(UiHelper.EnumLA.SPLIT);
                        return true;
                     }
                  }

                  if (var5 == 1) {
                     this.s = var6;
                     this.D = new Split.NestedLA(var6, this);
                     return true;
                  } else if (var5 == 0) {
                     this.E = true;
                     this.b = false;
                     this.A = var6;
                     this.s = var6;
                     this.K = this.t.mouseX;
                     this.x = this.t.mouseY;
                     this.Q = this.t.mouseX - var6.m$3h(this.t.width);
                     this.O = this.t.mouseY - var6.m$6k(this.t.height);
                     return true;
                  } else {
                     return true;
                  }
               }
            }
         }
      }
   }

   public boolean m$8(double var1, double var3) {
      if (!this.h) {
         return false;
      } else {
         this.k(var1, var3);
         if (this.D != null && this.D.m$3(this.t)) {
            return true;
         } else if (this.i != null) {
            float[] var14 = this.k(this.i);
            this.i.m$1p(var14[0], var14[1]);
            return true;
         } else {
            Background var6 = this.A;
            if (var6 == null) {
               return false;
            } else {
               if (!this.b && Math.hypot(this.t.mouseX - this.K, this.t.mouseY - this.x) > 2.0) {
                  this.b = true;
                  this.f.m$0();
                  UiHelper.m$0(UiHelper.EnumLA.PICKUP);
               }

               if (!this.b) {
                  return true;
               } else {
                  float var7 = var6.m$5o();
                  float var8 = var6.m$5n();
                  float var9 = this.t.mouseX - this.Q;
                  float var10 = this.t.mouseY - this.O;
                  this.B = Float.NaN;
                  this.u = Float.NaN;
                  Split.TargetData var11 = this.w;
                  this.w = this.k(var6, var9, var10, var7, var8);
                  if (this.w == null && !ComponentsHelper4.m$b()) {
                     float[] var12 = this.k(var6, var9, var7, true);
                     float[] var13 = this.k(var6, var10, var8, false);
                     var9 = var12[0];
                     var10 = var13[0];
                     this.B = var12[1];
                     this.u = var13[1];
                  }

                  var9 = Math.max(0.0F, Math.min(this.t.width - var7, var9));
                  var10 = Math.max(0.0F, Math.min(this.t.height - var8, var10));
                  if (this.w == null || var11 != null && var11.target == this.w.target) {
                     if (this.w != null && var11.index != this.w.index) {
                        UiHelper.m$0(UiHelper.EnumLA.LINK, 1.12F, 0.6F);
                     } else if (this.w == null && var11 != null) {
                        UiHelper.m$0(UiHelper.EnumLA.LINK, 0.78F, 0.55F);
                     } else if (!Float.isNaN(this.B) && this.B != this.X || !Float.isNaN(this.u) && this.u != this.l) {
                        UiHelper.m$0(UiHelper.EnumLA.SNAP);
                     }
                  } else {
                     UiHelper.m$0(UiHelper.EnumLA.LINK);
                  }

                  this.X = this.B;
                  this.l = this.u;
                  var6.m$4y(var9, var10, this.t.width, this.t.height);
                  return true;
               }
            }
         }
      }
   }

   private Split.@Nullable TargetData k(Background var1, float var2, float var3, float var4, float var5) {
      if (Fps.m$8(var1) && !ComponentsHelper4.m$b()) {
         Split.TargetData var7 = null;
         float var8 = Float.MAX_VALUE;
         float var9 = var2 + var4 / 2.0F;
         float var10 = var3 + var5 / 2.0F;

         for (Background var12 : Fps.m$6()) {
            if (var12 != var1 && Fps.m$8(var12) && this.k_bool(var12)) {
               float var13 = var12.m$3h(this.t.width);
               float var14 = var12.m$6k(this.t.height);
               float var15 = var12.m$5o();
               float var16 = var12.m$5n();
               float var17 = Math.max(0.0F, Math.max(var13 - (var2 + var4), var2 - (var13 + var15)));
               float var18 = Math.max(0.0F, Math.max(var14 - (var3 + var5), var3 - (var14 + var16)));
               float var19 = Math.min(var2 + var4, var13 + var15) - Math.max(var2, var13);
               float var20 = Math.min(var3 + var5, var14 + var16) - Math.max(var3, var14);
               boolean var21 = var17 <= 10.0F && var20 >= 0.5F * Math.min(var5, var16);
               boolean var22 = var18 <= 10.0F && var19 >= 0.4F * Math.min(var4, var15);
               if (var21 || var22) {
                  float var23 = Math.abs(var9 - (var13 + var15 / 2.0F)) / ((var4 + var15) / 2.0F);
                  float var24 = Math.abs(var10 - (var14 + var16 / 2.0F)) / ((var5 + var16) / 2.0F);
                  boolean var25;
                  if (var12 instanceof Merged var26) {
                     var25 = var26.column();
                     if (var25 ? !var22 : !var21) {
                        continue;
                     }
                  } else {
                     var25 = var22 && (!var21 || var24 > var23);
                  }

                  float var27 = var17 + var18 + (var23 + var24) * 4.0F;
                  if (var27 < var8) {
                     var8 = var27;
                     var7 = new Split.TargetData(var12, this.k(var12, var25, var9, var10), var25, Fps.m$9(var1));
                  }
               }
            }
         }

         return var7;
      } else {
         return null;
      }
   }

   private int k(Background var1, boolean var2, float var3, float var4) {
      List var6 = Fps.m$9(var1);
      HudHelper4 var7 = Fps.m$i(var1);
      float var8 = var1.m$3h(this.t.width);
      float var9 = var1.m$6k(this.t.height);
      float var10 = var1.scale;
      boolean var11 = !(var1 instanceof Merged var12 && !var12.icons.on());
      boolean var18 = !(var1 instanceof Merged var13 && !var13.labels.on());
      int var19 = 0;

      for (int var14 = 0; var14 < var6.size(); var14++) {
         ShowIconWidget var15 = (ShowIconWidget)var6.get(var14);
         float[] var16 = var7.m$3(var15);
         if (var16 != null && (var15.isEnabled() || this.C)) {
            float var17 = var2
               ? var9 + (var16[1] + 11.0F) * var10
               : var8 + (var16[0] + var15.m$4q(this.t.ui, var11, var18) / 2.0F) * var10;
            if ((var2 ? var4 : var3) > var17) {
               var19 = var14 + 1;
            }
         }
      }

      return var19;
   }

   private float[] k(Background var1, float var2, float var3, boolean var4) {
      float var6 = var4 ? this.t.width : this.t.height;
      float var7 = Float.NaN;
      float var8 = Float.NaN;
      float var9 = 6.0F;
      float[][] var10 = new float[][]{
         {8.0F, 8.0F}, {var6 - 8.0F - var3, var6 - 8.0F}, {var6 / 2.0F - var3 / 2.0F, var6 / 2.0F}
      };

      for (float[] var14 : var10) {
         float var15 = Math.abs(var14[0] - var2);
         if (var15 < var9) {
            var9 = var15;
            var7 = var14[0];
            var8 = var14[1];
         }
      }

      for (Background var22 : Fps.m$6()) {
         if (var22 != var1 && var22.isEnabled() && !(var22.m$5n() <= 0.0F)) {
            float var23 = var4 ? var22.m$3h(this.t.width) : var22.m$6k(this.t.height);
            float var24 = var4 ? var22.m$5o() : var22.m$5n();
            float[][] var25 = new float[][]{
               {var23, var23},
               {var23 + var24 - var3, var23 + var24},
               {var23 + var24 + 6.0F, var23 + var24 + 3.0F},
               {var23 - var3 - 6.0F, var23 - 3.0F},
               {var23 + var24 / 2.0F - var3 / 2.0F, var23 + var24 / 2.0F}
            };

            for (float[] var19 : var25) {
               float var20 = Math.abs(var19[0] - var2);
               if (var20 < var9) {
                  var9 = var20;
                  var7 = var19[0];
                  var8 = var19[1];
               }
            }
         }
      }

      return Float.isNaN(var7) ? new float[]{var2, Float.NaN} : new float[]{var7, var8};
   }

   public boolean m$a(double var1, double var3, int var5) {
      if (!this.h) {
         return false;
      } else {
         this.k(var1, var3);
         if (this.D != null) {
            this.D.m$7(this.t, var5);
         }

         if (this.i != null) {
            this.i.m$1q();
            this.i = null;
            return true;
         } else {
            boolean var7 = this.A != null;
            if (this.A != null && this.b) {
               label25: {
                  Split.TargetData var8 = this.w;
                  if (var8 != null) {
                     Merged var9 = Fps.merge(this.t.ui, this.A, var8.target, var8.index, var8.column);
                     this.s = var9;
                     this.y = var9;
                     UiHelper.m$0(UiHelper.EnumLA.MERGE);
                     if (true) {
                        break label25;
                     }
                  }

                  UiHelper.m$0(UiHelper.EnumLA.DROP);
               }

               Pink.m$1();
            }

            this.A = null;
            this.w = null;
            this.E = false;
            this.b = false;
            this.B = Float.NaN;
            this.u = Float.NaN;
            this.X = Float.NaN;
            this.l = Float.NaN;
            return var7;
         }
      }
   }

   public boolean m$b(double var1, double var3, double var5) {
      if (!this.h) {
         return false;
      } else {
         this.k(var1, var3);
         if (this.D != null && this.D.m$2(this.t)) {
            this.D.m$8(this.t, var5);
            return true;
         } else {
            Background var7 = this.k(this.t.mouseX, this.t.mouseY);
            if (var7 != null && var5 != 0.0) {
               float[] var8 = this.k(var7);
               if (var7.m$1r(var8[0], var8[1], var5)) {
                  return true;
               } else {
                  float var9 = var7.scale;
                  float var10 = var7.m$3h(this.t.width) + var7.m$5o() / 2.0F;
                  float var11 = var7.m$6k(this.t.height) + var7.m$5n() / 2.0F;
                  var7.scale = Math.max(
                     0.5F, Math.min(2.5F, Math.round((var7.scale + (var5 > 0.0 ? 0.05F : -0.05F)) * 100.0F) / 100.0F)
                  );
                  if (var7.scale != var9) {
                     var7.m$4y(var10 - var7.m$5o() / 2.0F, var11 - var7.m$5n() / 2.0F, this.t.width, this.t.height);
                     this.F.computeIfAbsent(var7, var0 -> new ComponentsHelper2(30.0F, 2.0F)).snap(1.0F);
                     UiHelper.m$0(UiHelper.EnumLA.SLIDER, 0.8F + var7.scale * 0.3F);
                  }

                  return true;
               }
            } else {
               return false;
            }
         }
      }
   }

   public boolean m$2(int var1, int var2) {
      if (!this.h) {
         return false;
      } else if (this.k != null) {
         if (var1 == 256) {
            this.k.cancel();
         } else if (var1 != 259 && var1 != 261) {
            this.k.accept(Type.KEYSYM.createFromCode(var1));
         } else {
            this.k.clear();
         }

         return true;
      } else if (this.I != null && !this.I.m$1() && this.I.m$2(var1)) {
         return true;
      } else if (this.D != null && !this.D.m$1()) {
         if (this.D.m$5(this.t, var1, var2)) {
            return true;
         } else {
            if (var1 == 256 || var1 == 257 || var1 == 335) {
               this.D.close();
            }

            return true;
         }
      } else {
         Background var4 = this.y != null ? this.y : this.s;
         if (var4 != null && (var1 == 263 || var1 == 262 || var1 == 265 || var1 == 264)) {
            float var5 = (var2 & 1) != 0 ? 10.0F : 1.0F;
            float var6 = var4.m$3h(this.t.width) + (var1 == 263 ? -var5 : (var1 == 262 ? var5 : 0.0F));
            float var7 = var4.m$6k(this.t.height) + (var1 == 265 ? -var5 : (var1 == 264 ? var5 : 0.0F));
            var4.m$4y(
               Math.max(0.0F, Math.min(this.t.width - var4.m$5o(), var6)),
               Math.max(0.0F, Math.min(this.t.height - var4.m$5n(), var7)),
               this.t.width,
               this.t.height
            );
            UiHelper.m$0(UiHelper.EnumLA.SLIDER, 1.2F, 0.6F);
            return true;
         } else {
            return false;
         }
      }
   }

   public boolean m$0(int var1) {
      return this.h && this.D != null && this.D.m$0(this.t, var1);
   }

   public boolean m$c() {
      return this.D != null && !this.D.m$1();
   }

   @Override
   public ComponentsHelper3 tooltip() {
      return this.f;
   }

   @Override
   public void openMenu(ComponentsHelper9 var1) {
      this.I = var1;
   }

   @Override
   public void openModal(ComponentsInterface var1) {
   }

   @Override
   public ComponentsInterface2.CallbackLA listening() {
      return this.k;
   }

   @Override
   public void setListening(ComponentsInterface2.CallbackLA var1) {
      this.k = var1;
   }

   public static String m$1(Background var0) {
      return var0.name.toLowerCase(Locale.ROOT);
   }

   private static final class NestedLA {
      private static final float O = 252.0F;
      private final Background q;
      private final Split a;
      private final NoWidgetFor k = new NoWidgetFor();
      private final SettingHelper4 K;
      private final AnimationHelper B = new AnimationHelper(
            0.24F, 0.14F, AnimationInterface.OUT_BACK, AnimationInterface.IN_CUBIC
         )
         .m$4(true);
      private final ComponentsHelper2 b = new ComponentsHelper2();
      private final ComponentsHelper2 l = new ComponentsHelper2();
      private boolean h;
      private float r;
      private float n;
      private float X;

      NestedLA(Background var1, Split var2) {
         this.q = var1;
         this.a = var2;
         this.K = new SettingHelper4("Scale", 100.0, 50.0, 250.0, 5.0, "%");
         this.K.set((double)Math.round(var1.scale * 100.0F));
         this.K.m$g(var1x -> var1.scale = (float)(var1x / 100.0));
         this.k.add(NoWidgetFor.m$4(this.K, var2), this.K);
         this.k.m$0(var1.settings, var2);
         if (var1 instanceof Merged var3) {
            SettingHelper var4 = new SettingHelper("Merged");
            this.k.add(NoWidgetFor.m$4(var4, var2), var4);
            this.k.add(new Split.NestedLB(var3, this), null);
            SettingHelper2 var5 = new SettingHelper2("Split all", "Split all", false, () -> {
               Fps.m$h(var2.t.ui, var3);
               UiHelper.m$0(UiHelper.EnumLA.SPLIT);
               this.close();
            });
            this.k.add(NoWidgetFor.m$4(var5, var2), var5);
         }

         float var6 = var2.t.mouseX;
         float var7 = var2.t.mouseY;
         this.r = var6 + 10.0F;
         this.n = var7 + 6.0F;
         UiHelper.m$0(UiHelper.EnumLA.EXPAND, 1.15F);
      }

      boolean m$2(ComponentsHelper4 var1) {
         return var1.m$6(this.r, this.n, 252.0F, this.X);
      }

      boolean m$1() {
         return this.h;
      }

      boolean m$4() {
         return this.h && this.B.m$2();
      }

      void close() {
         if (!this.h) {
            this.h = true;
            this.B.m$4(false);
            UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.15F, 0.8F);
         }
      }

      boolean m$3(ComponentsHelper4 var1) {
         if (var1.dragging instanceof ComponentsHelper var2) {
            var2.m$k(var1);
            return true;
         } else {
            this.k.m$k(var1);
            return false;
         }
      }

      void render(ComponentsHelper4 var1) {
         RenderHelper2 var4 = var1.ui;
         this.B.m$7(var4.dt);
         float var5 = this.B.m$8();
         float var6 = this.k.height(224.0F);
         this.X = 52.0F + var6 + 12.0F;
         this.r = Math.max(8.0F, Math.min(var1.width - 252.0F - 8.0F, this.r));
         this.n = Math.max(8.0F, Math.min(var1.height - this.X - 8.0F, this.n));
         var4.m$m();
         var4.m$3();
         var4.scale(0.94F + 0.06F * var5, this.r, this.n);
         var4.m$n(Math.min(1.0F, this.B.m$5() * 1.5F));
         var4.m$y(this.r, this.n + 14.0F, 252.0F, this.X, 14.0F, 22.0F, -1946157056);
         var4.m$p(this.r, this.n, 252.0F, this.X, 14.0F, -98756825);
         var4.m$12(this.r, this.n, 252.0F, this.X, 14.0F, 1.0F, 486539263);
         ComponentsHelper7.m$3(var4, this.r + 12.0F, this.n + 12.0F, 28.0F, 9.0F, this.q.icon, 14.0F, 1.0F);
         float var7 = 128.0F;
         var4.m$15(
            InterRegular.SEMIBOLD,
            var4.m$7(InterRegular.SEMIBOLD, this.q.label(), 12.5F, var7),
            this.r + 50.0F,
            this.n + 20.0F,
            12.5F,
            -790792
         );
         String var8 = this.q.isEnabled() ? "Visible" : "Hidden";
         if (this.q instanceof Merged var9) {
            var8 = var9.parts.size() + " merged · " + var8;
         }

         var4.m$15(InterRegular.REGULAR, var8, this.r + 50.0F, this.n + 34.0F, 10.5F, -9344641);
         boolean var15 = !this.h && var5 > 0.9F;
         float var16 = this.r + 252.0F - 12.0F - 26.0F;
         boolean var11 = var15 && var1.m$6(var16, this.n + 13.0F, 26.0F, 26.0F);
         boolean var12 = var15 && var1.m$6(var16 - 30.0F, this.n + 13.0F, 26.0F, 26.0F);
         float var13 = this.b.m$0(var11, var4.dt);
         float var14 = this.l.m$0(var12, var4.dt);
         var4.m$p(var16, this.n + 13.0F, 26.0F, 26.0F, 8.0F, RenderHelper.m$e(-1, 0.04F + 0.06F * var13));
         var4.icon(
            this.q.m$35() ? '\ue0bb' : '\ue0ba',
            var16 + 13.0F,
            this.n + 26.0F,
            13.0F,
            RenderHelper.m$6(-9344641, -790792, var13)
         );
         var4.m$p(var16 - 30.0F, this.n + 13.0F, 26.0F, 26.0F, 8.0F, RenderHelper.m$e(-1, 0.04F + 0.06F * var14));
         var4.icon(
            57672, var16 - 17.0F, this.n + 26.0F, 13.0F, RenderHelper.m$6(-9344641, -790792, var14), -0.8F * var14
         );
         if (var11) {
            var1.m$2(StandardCursors.POINTING_HAND);
            this.a.f.m$1(this.b, this.q.m$35() ? "Hide element" : "Show element", null);
         }

         if (var12) {
            var1.m$2(StandardCursors.POINTING_HAND);
            this.a.f.m$1(this.l, "Reset position and size", null);
         }

         var4.m$p(this.r + 12.0F, this.n + 50.0F, 228.0F, 1.0F, 0.0F, 318767103);
         this.k.render(var1, this.r + 14.0F, this.n + 58.0F, 224.0F, var15);
         var4.m$k();
         var4.m$9();
         var4.m$j();
      }

      void m$6(ComponentsHelper4 var1, int var2) {
         float var3 = this.r + 252.0F - 12.0F - 26.0F;
         if (var1.m$6(var3, this.n + 13.0F, 26.0F, 26.0F)) {
            this.q.m$6j();
            this.q.m$50();
         } else if (var1.m$6(var3 - 30.0F, this.n + 13.0F, 26.0F, 26.0F)) {
            this.q.m$5e();
            this.K.set(100.0);
            UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.2F);
         } else {
            this.k.m$j(var1, var2);
         }
      }

      void m$7(ComponentsHelper4 var1, int var2) {
         if (var1.dragging instanceof ComponentsHelper var3) {
            var3.m$l(var1, var2);
            var1.dragging = null;
         }

         this.k.m$l(var1, var2);
      }

      void m$8(ComponentsHelper4 var1, double var2) {
         this.k.m$m(var1, var2);
      }

      boolean m$5(ComponentsHelper4 var1, int var2, int var3) {
         return var1.focus instanceof ComponentsHelper var4 && var4.m$f(var1, var2, var3);
      }

      boolean m$0(ComponentsHelper4 var1, int var2) {
         return var1.focus instanceof ComponentsHelper var3 && var3.m$2(var1, var2);
      }
   }

   private static final class NestedLB extends ComponentsHelper {
      private static final float q = 32.0F;
      private final Merged B;
      private final Split.NestedLA n;
      private final List<ShowIconWidget> r;
      private final Map<ShowIconWidget, ComponentsHelper2> O = new IdentityHashMap<>();

      NestedLB(Merged var1, Split.NestedLA var2) {
         this.B = var1;
         this.n = var2;
         this.r = new ArrayList<>(var1.parts);
      }

      @Override
      public float height(float var1) {
         return this.r.size() * 32.0F + 2.0F;
      }

      private float k() {
         return this.x + this.w - 30.0F;
      }

      @Override
      protected void m$7(ComponentsHelper4 var1, boolean var2) {
         RenderHelper2 var4 = var1.ui;
         float var5 = this.y;

         for (ShowIconWidget var7 : this.r) {
            boolean var8 = var2 && this.m$d(var1, this.k(), var5 + 4.0F, 26.0F, 24.0F);
            float var9 = this.O.computeIfAbsent(var7, var0 -> new ComponentsHelper2()).m$0(var8, var4.dt);
            var4.m$p(this.x, var5 + 2.0F, this.w, 28.0F, 8.0F, 150994943);
            var4.icon(var7.icon, this.x + 15.0F, var5 + 16.0F, 12.5F, var7.isEnabled() ? UiHelper2.m$0() : -11646887);
            float var10 = var4.m$15(
               InterRegular.MEDIUM,
               var7.name,
               this.x + 30.0F,
               var5 + 16.0F,
               11.5F,
               var7.isEnabled() ? -790792 : -9344641
            );
            if (!var7.isEnabled()) {
               var4.m$15(InterRegular.REGULAR, "Hidden", this.x + 30.0F + var10 + 6.0F, var5 + 16.0F, 10.5F, -11646887);
            }

            var4.m$p(this.k(), var5 + 4.0F, 26.0F, 24.0F, 7.0F, RenderHelper.m$e(-1, 0.03F + 0.07F * var9));
            var4.icon(57756, this.k() + 13.0F, var5 + 16.0F, 12.5F, RenderHelper.m$6(-9344641, UiHelper2.m$0(), var9));
            if (var8) {
               var1.m$2(StandardCursors.POINTING_HAND);
               this.n.a.f.m$1(var7, "Take out", null);
            }

            var5 += 32.0F;
         }
      }

      @Override
      public boolean m$j(ComponentsHelper4 var1, int var2) {
         if (var2 != 0) {
            return this.m$d(var1);
         } else {
            float var4 = this.y;

            for (ShowIconWidget var6 : this.r) {
               if (this.m$d(var1, this.k(), var4 + 4.0F, 26.0F, 24.0F)) {
                  Fps.m$2(this.n.a.t.ui, this.B, var6);
                  UiHelper.m$0(UiHelper.EnumLA.SPLIT, 1.08F);
                  this.n.close();
                  return true;
               }

               var4 += 32.0F;
            }

            return this.m$d(var1);
         }
      }
   }

   private record TargetData(Background target, int index, boolean column, List<ShowIconWidget> incoming) {
   }
}
