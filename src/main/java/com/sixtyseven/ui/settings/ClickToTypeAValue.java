package com.sixtyseven.ui.settings;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper8;
import com.sixtyseven.ui.components.ComponentsInterface2;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class ClickToTypeAValue extends ResetToDefault<SettingHelper4> {
   private final AnimationHelper2 t;
   private final ComponentsHelper2 u = new ComponentsHelper2(20.0F, 12.0F);
   private final ComponentsHelper2 I = new ComponentsHelper2(22.0F, 12.0F);
   private final ComponentsHelper2 E = new ComponentsHelper2(20.0F, 12.0F);
   private boolean n;
   private long m;
   private ComponentsHelper8 K;
   private float A;
   private float F;
   private final Object D = new Object();

   public ClickToTypeAValue(SettingHelper4 var1, ComponentsInterface2 var2) {
      super(var1, var2);
      this.t = new AnimationHelper2(var1.m$a(), 520.0F, 42.0F);
   }

   @Override
   public float height(float var1) {
      return 44.0F;
   }

   private float k() {
      return this.y + 32.0F;
   }

   @Override
   protected void m$7(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var5 = var1.ui;
      boolean var6 = var2 && this.m$d(var1);
      float var7 = this.y + 13.0F;
      if (this.K != null && var1.focus != this) {
         this.k_void();
      }

      String var9;
      label126: {
         String var8 = this.setting.m$9();
         var9 = this.setting.unit;
         float var10 = var9.isEmpty() ? 0.0F : var5.width(InterRegular.MEDIUM, var9, 11.0F) + 1.0F;
         float var11 = var5.width(InterRegular.MEDIUM, var8, 11.6F, true);
         this.F = var11 + var10;
         this.A = this.x + this.w - this.F;
         float var12 = this.A - 8.0F;
         this.m$g(var1, this.setting.name, var7, var12, var6);
         boolean var13 = var6 && var1.m$6(this.A - 4.0F, var7 - 9.0F, this.F + 8.0F, 18.0F);
         float var14 = this.E.m$0(var13 && this.K == null, var5.dt);
         if (this.K != null) {
            float var15 = 64.0F;
            float var16 = this.x + this.w - var15;
            var5.m$p(var16, var7 - 10.0F, var15, 20.0F, 6.0F, 1291845632);
            var5.m$12(var16, var7 - 10.0F, var15, 20.0F, 6.0F, 1.0F, UiHelper2.accent(0.6F));
            this.K.render(var1, InterRegular.MEDIUM, 11.6F, var16 + 7.0F, var7, var15 - 14.0F, 20.0F, true, -790792);
            if (true) {
               break label126;
            }

            int var4 = 0;
            Keybind.r = ++var4;
         }

         if (var14 > 0.01F) {
            var5.m$p(this.A - 4.0F, var7 - 9.0F, this.F + 8.0F, 18.0F, 5.0F, RenderHelper.m$e(-1, 0.06F * var14));
         }

         var5.m$15(InterRegular.MEDIUM, var8, this.A, var7, 11.6F, -790792, true);
         if (!var9.isEmpty()) {
            var5.m$15(InterRegular.MEDIUM, var9, this.A + var11 + 1.0F, var7, 11.0F, -9344641);
         }

         if (var13) {
            var1.m$2(StandardCursors.IBEAM);
            this.host
               .tooltip()
               .m$1(
                  this.D,
                  "Click to type a value",
                  "Scroll to step · Shift for fine control · double-click the track to reset"
               );
         }
      }

      float var33 = this.k();
      float var34 = this.x;
      float var17 = this.w;
      if (!this.n) {
         this.t.m$0(this.setting.m$a());
      }

      float var18 = Math.max(0.0F, Math.min(1.0F, this.t.m$2(var5.dt)));
      boolean var19 = var6 && var1.m$6(var34 - 4.0F, var33 - 9.0F, var17 + 8.0F, 18.0F);
      float var20 = this.u.m$0(var19 || this.n, var5.dt);
      float var21 = this.I.m$0(this.n, var5.dt);
      var5.m$p(var34, var33 - 2.0F, var17, 4.0F, 2.0F, RenderHelper.m$e(-1, 0.08F + 0.03F * var20));
      float var22 = var34 + var17 * this.setting.m$a(this.setting.m$4());
      var5.m$p(var22 - 1.0F, var33 - 3.0F, 2.0F, 6.0F, 1.0F, RenderHelper.m$e(-1, 0.18F + 0.1F * var20));
      float var23 = var34 + var17 * var18;
      if (var23 - var34 > 0.5F) {
         var5.m$p(var34, var33 - 2.0F, var23 - var34, 4.0F, 2.0F, UiHelper2.accent());
      }

      float var24 = 1.0F + 0.15F * var20 + 0.15F * var21;
      float var25 = 6.0F * var24;
      if (var20 > 0.01F) {
         var5.m$5(var23, var33, var25 + 3.5F * var20, RenderHelper.m$e(-1, 0.08F * var20 + 0.04F * var21));
      }

      var5.m$y(var23 - var25, var33 - var25 + 1.0F, var25 * 2.0F, var25 * 2.0F, var25, 2.0F, 1929379840);
      var5.m$5(var23, var33, var25, -1);
      if (var21 > 0.01F) {
         String var26 = this.setting.m$9() + var9;
         float var27 = var5.width(InterRegular.SEMIBOLD, var26, 10.5F, true) + 14.0F;
         float var28 = 20.0F;
         float var29 = Math.max(this.x - 6.0F, Math.min(var23 - var27 / 2.0F, this.x + this.w + 6.0F - var27));
         float var30 = var33 - 14.0F - var28 + (1.0F - var21) * 4.0F;
         boolean var31 = var21 < 0.999F;
         var5.m$m();
         if (var31) {
            var5.m$3();
            var5.scale(0.9F + 0.1F * var21, var23, var30 + var28);
         }

         var5.m$n(var21);
         var5.m$y(var29, var30 + 3.0F, var27, var28, 7.0F, 5.0F, 1493172224);
         var5.m$m();
         var5.m$w((float) (Math.PI / 4), var23, var30 + var28 - 1.0F);
         var5.m$p(var23 - 3.5F, var30 + var28 - 4.5F, 7.0F, 7.0F, 1.5F, UiHelper2.accent());
         var5.m$j();
         var5.m$p(var29, var30, var27, var28, 7.0F, UiHelper2.accent());
         var5.m$14(InterRegular.SEMIBOLD, var26, var29 + var27 / 2.0F, var30 + var28 / 2.0F, 10.5F, UiHelper2.m$7());
         var5.m$k();
         if (var31) {
            var5.m$9();
         }

         var5.m$j();
      }

      if (var19 || this.n) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }
   }

   private void k(ComponentsHelper4 var1, boolean var2) {
      double var3 = (var1.mouseX - this.x) / Math.max(1.0F, this.w);
      double var5 = this.setting.m$b(var3);
      double var7 = var2 ? this.setting.step / 10.0 : this.setting.step;
      double var9 = Math.round((var5 - this.setting.min) / var7) * var7 + this.setting.min;
      double var11 = this.setting.m$p();
      this.setting.set(var9);
      if (this.setting.m$p() != var11) {
         UiHelper.m$0(UiHelper.EnumLA.SLIDER, 0.9F + 0.35F * this.setting.m$a());
      }

      this.t.snap(this.setting.m$a());
   }

   @Override
   public boolean m$j(ComponentsHelper4 var1, int var2) {
      if (!this.m$d(var1)) {
         if (this.K != null) {
            this.k_void();
         }

         return false;
      } else if (var2 != 0) {
         return false;
      } else if (this.m$3(var1)) {
         return true;
      } else {
         float var3 = this.y + 13.0F;
         if (this.K == null && var1.m$6(this.A - 4.0F, var3 - 9.0F, this.F + 8.0F, 18.0F)) {
            this.k(var1);
            return true;
         } else {
            float var4 = this.k();
            if (var1.m$6(this.x - 6.0F, var4 - 12.0F, this.w + 12.0F, 24.0F)) {
               long var5 = System.currentTimeMillis();
               if (var5 - this.m < 300L) {
                  this.setting.m$j();
                  this.t.m$0(this.setting.m$a());
                  UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.3F, 0.8F);
                  this.m = 0L;
                  return true;
               } else {
                  this.m = var5;
                  this.n = true;
                  var1.dragging = this;
                  this.host.tooltip().m$0();
                  this.k(var1, ComponentsHelper4.m$b());
                  return true;
               }
            } else {
               return true;
            }
         }
      }
   }

   @Override
   public void m$k(ComponentsHelper4 var1) {
      if (this.n) {
         this.k(var1, ComponentsHelper4.m$b());
      } else if (this.K != null) {
         this.K.m$5(var1.mouseX);
      }
   }

   @Override
   public void m$l(ComponentsHelper4 var1, int var2) {
      this.n = false;
      if (var1.dragging == this) {
         var1.dragging = null;
      }
   }

   @Override
   public boolean m$m(ComponentsHelper4 var1, double var2) {
      if (this.m$d(var1) && var2 != 0.0) {
         double var4 = this.setting.step * (ComponentsHelper4.m$b() ? 10 : 1);
         double var6 = this.setting.m$p();
         this.setting.set(var6 + Math.signum(var2) * var4);
         if (this.setting.m$p() != var6) {
            UiHelper.m$0(UiHelper.EnumLA.SLIDER, 1.0F + (float)Math.signum(var2) * 0.1F);
         }

         return true;
      } else {
         return false;
      }
   }

   private void k(ComponentsHelper4 var1) {
      this.K = new ComponentsHelper8();
      this.K.maxLength = 12;
      this.K.filter = var0 -> Character.isDigit(var0) || var0 == 46 || var0 == 45 || var0 == 44;
      this.K.m$9(this.setting.m$9());
      this.K.m$8();
      this.K.onEnter = this::k_void;
      this.K.onEscape = () -> {
         this.K = null;
         var1.focus = null;
      };
      var1.focus = this;
      UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.2F, 0.7F);
   }

   private void k_void() {
      if (this.K != null) {
         try {
            double var1 = Double.parseDouble(this.K.text().replace(',', '.'));
            this.setting.set(var1);
            UiHelper.m$0(UiHelper.EnumLA.SUCCESS, 1.4F, 0.5F);
         } catch (NumberFormatException var3) {
            UiHelper.m$0(UiHelper.EnumLA.ERROR, 1.2F, 0.5F);
         }

         this.K = null;
      }
   }

   @Override
   public boolean m$f(ComponentsHelper4 var1, int var2, int var3) {
      if (this.K != null) {
         this.K.m$3(var2, var3);
         if (this.K == null && var1.focus == this) {
            var1.focus = null;
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean m$2(ComponentsHelper4 var1, int var2) {
      return this.K != null && this.K.m$0(var2);
   }

   public boolean m$8() {
      return this.K != null;
   }

   @Override
   public void m$5() {
      this.k_void();
   }

   public void m$x() {
      this.k_void();
   }
}
