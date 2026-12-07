package com.sixtyseven.ui.clickgui;

import com.sixtyseven.animation.AnimationHelper;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsInterface2;
import com.sixtyseven.ui.settings.NoWidgetFor;
import com.sixtyseven.ui.settings.PressAKey;
import com.sixtyseven.ui.settings.SettingsHelper;
import com.sixtyseven.ui.settings.SettingsHelper5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class ClickguiHelper extends ComponentsHelper {
   public static final float ROW = 32.0F;
   private static final float r = 10.0F;
   public final Keybind module;
   private final ComponentsInterface2 n;
   private NoWidgetFor q;
   private PressAKey B;
   private final AnimationHelper u = new AnimationHelper(
      0.36F, 0.26F, AnimationInterface.OUT_QUART, AnimationInterface.OUT_CUBIC
   );
   private final ComponentsHelper2 t = new ComponentsHelper2(22.0F, 12.0F);
   private final ComponentsHelper2 D = new ComponentsHelper2(30.0F, 10.0F);
   private final ComponentsHelper2 F;
   private final ComponentsHelper2 m = new ComponentsHelper2();
   private final List<float[]> E = new ArrayList<>();
   private boolean K;
   private String O = "";
   private float A;

   public ClickguiHelper(Keybind var1, ComponentsInterface2 var2) {
      this.module = var1;
      this.n = var2;
      this.F = new ComponentsHelper2(var1.isEnabled() ? 1.0F : 0.0F, 12.0F, 10.0F);
   }

   private NoWidgetFor k() {
      if (this.q == null) {
         this.q = new NoWidgetFor();
         if (!this.module.description.isEmpty()) {
            this.q.add(new SettingsHelper5(this.module.description), null);
         }

         this.B = new PressAKey(this.module.keybind, this.n, this.module::m$3c);
         this.q.add(this.B, this.module.keybind);
         this.q.add(new SettingsHelper(this.module.showInList, this.n), this.module.showInList);
         this.q.m$0(this.module.settings, this.n);
      }

      return this.q;
   }

   public List<ComponentsHelper> m$v() {
      return this.k().m$y();
   }

   public boolean m$9() {
      return this.u.m$1();
   }

   public void m$t(String var1) {
      if (!var1.equals(this.O) && !var1.isEmpty()) {
         this.A = 1.0F;
      }

      this.O = var1;
   }

   public boolean m$i(String var1) {
      return ClickguiInterface.matches(this.module, var1);
   }

   public void m$s(boolean var1, boolean var2) {
      if (this.u.m$1() != var1) {
         this.k();
         this.u.m$4(var1);
         if (var2) {
            UiHelper.m$0(var1 ? UiHelper.EnumLA.EXPAND : UiHelper.EnumLA.COLLAPSE);
         }
      }
   }

   private float k(float var1) {
      return this.q == null ? 0.0F : this.q.height(var1 - 22.0F) + 14.0F + 9.0F;
   }

   @Override
   public float height(float var1) {
      float var2 = this.u.m$8();
      return 32.0F + (var2 > 0.001F ? this.k(var1) * var2 : 0.0F);
   }

   public boolean m$1() {
      return !this.u.m$0();
   }

   @Override
   protected void m$7(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      this.u.m$7(var4.dt);
      boolean var5 = var2 && this.m$d(var1, this.x, this.y, this.w, 32.0F);
      float var6 = this.t.m$0(var5, var4.dt);
      float var7 = this.D.m$0(this.K && var5, var4.dt);
      float var8 = this.F.m$0(this.module.isEnabled(), var4.dt);
      float var9 = this.u.m$8();
      var4.m$m();
      boolean var10 = var7 > 0.01F;
      if (var10) {
         var4.m$3();
         var4.scale(1.0F - 0.015F * var7, this.x + this.w / 2.0F, this.y + 16.0F);
      }

      if (var8 > 0.01F) {
         var4.m$p(this.x, this.y, this.w, 32.0F, 8.0F, UiHelper2.accent(0.14F * var8));
      }

      if (var6 > 0.01F) {
         var4.m$p(this.x, this.y, this.w, 32.0F, 8.0F, UiHelper2.accent(0.1F * var6));
      }

      if (var9 > 0.01F) {
         var4.m$12(this.x + 1.0F, this.y + 1.0F, this.w - 2.0F, 30.0F, 7.0F, 1.0F, UiHelper2.accent(0.45F * var9));
      }

      if (var8 > 0.01F) {
         var4.m$p(
            this.x + 3.0F,
            this.y + 16.0F - 5.0F * var8,
            2.0F,
            Math.max(0.01F, 10.0F * var8),
            1.0F,
            UiHelper2.accent(0.8F * var8)
         );
      }

      if (this.A > 0.01F && !this.O.isEmpty()) {
         var4.m$12(this.x, this.y, this.w, 32.0F, 8.0F, 1.0F, UiHelper2.accent(0.35F * this.A));
      }

      this.A = Math.max(0.0F, this.A - var4.dt * 1.6F);
      if (!this.E.isEmpty()) {
         var1.m$8(this.x, this.y, this.w, 32.0F);
         Iterator var11 = this.E.iterator();

         while (true) {
            if (!var11.hasNext()) {
               var1.m$7();
               break;
            }

            float[] var12 = (float[])var11.next();
            var12[2] += var4.dt;
            if (false) {
               break;
            }

            float var13 = Math.min(1.0F, var12[2] / 0.55F);
            float var14 = 1.0F - (1.0F - var13) * (1.0F - var13) * (1.0F - var13);
            float var15 = 14.0F + var14 * this.w * 0.9F;
            int var16 = var12[3] > 0.0F
               ? UiHelper2.accent(0.18F * (1.0F - var13))
               : RenderHelper.m$e(-1, 0.1F * (1.0F - var13));
            var4.m$y(var12[0] - var15, var12[1] - var15, var15 * 2.0F, var15 * 2.0F, var15, var15 * 0.35F, var16);
            if (var13 >= 1.0F) {
               var11.remove();
            }
         }
      }

      float var22;
      label102: {
         var22 = this.y + 16.0F;
         int var23 = RenderHelper.m$6(-790792, UiHelper2.m$0(), var8);
         float var24 = this.x + 10.0F + 2.0F * var6;
         float var25 = 30.0F;
         String var26 = var4.m$7(InterRegular.MEDIUM, this.module.name, 13.2F, this.w - 10.0F - var25);
         int var27 = this.O.isEmpty() ? -1 : var26.toLowerCase(Locale.ROOT).indexOf(this.O.toLowerCase(Locale.ROOT));
         if (var27 >= 0) {
            String var17 = var26.substring(0, var27);
            String var18 = var26.substring(var27, var27 + this.O.length());
            String var19 = var26.substring(var27 + this.O.length());
            float var20 = var24 + var4.m$15(InterRegular.MEDIUM, var17, var24, var22, 13.2F, var23);
            float var21 = var4.m$15(InterRegular.SEMIBOLD, var18, var20, var22, 13.2F, UiHelper2.m$0());
            var4.m$p(var20, var22 + 8.0F, var21, 1.2F, 0.6F, UiHelper2.accent(0.55F));
            var20 += var21;
            var4.m$15(InterRegular.MEDIUM, var19, var20, var22, 13.2F, var23);
            if (true) {
               break label102;
            }
         }

         var4.m$15(InterRegular.MEDIUM, var26, var24, var22, 13.2F, var23);
      }

      float var28 = this.x + this.w - 6.0F;
      float var29 = this.m.m$0(var5, var4.dt);
      boolean var30 = var5 && var1.m$6(var28 - 20.0F, var22 - 10.0F, 20.0F, 20.0F);
      if (var30) {
         var4.m$p(var28 - 19.0F, var22 - 9.0F, 18.0F, 18.0F, 6.0F, UiHelper2.accent(0.12F));
      }

      var4.icon(
         57455,
         var28 - 10.0F,
         var22,
         12.0F,
         RenderHelper.m$6(-9344641, UiHelper2.m$0(), Math.max(var29, var9 * 0.6F)),
         (float)((Math.PI / 2) * var9)
      );
      if (var10) {
         var4.m$9();
      }

      var4.m$j();
      if (var5) {
         var1.m$2(StandardCursors.POINTING_HAND);
         String var32 = this.module.isEnabled() ? "ON" : null;
         this.n.tooltip().m$1(this, this.module.name, this.module.description, var32);
      }

      if (var9 > 0.001F && this.q != null) {
         float var33 = this.y + 32.0F + 3.0F;
         float var34 = this.k(this.w) - 9.0F;
         var1.m$8(this.x - 2.0F, this.y + 32.0F, this.w + 4.0F, this.h - 32.0F);
         var4.m$n(Math.min(1.0F, var9 * 1.25F));
         var4.m$p(this.x, var33, this.w, var34, 8.0F, UiHelper2.m$6(-15922670, 1.0F));
         var4.m$12(this.x, var33, this.w, var34, 8.0F, 1.0F, 452984831);
         this.q.render(var1, this.x + 12.0F, var33 + 7.0F, this.w - 22.0F, var2 && this.u.m$1() && var9 > 0.95F);
         var4.m$k();
         var1.m$7();
      }
   }

   @Override
   public boolean m$j(ComponentsHelper4 var1, int var2) {
      if (this.m$d(var1, this.x, this.y, this.w, 32.0F)) {
         float var3 = this.y + 16.0F;
         float var4 = this.x + this.w - 6.0F;
         if (var2 == 0 && var1.m$6(var4 - 20.0F, var3 - 10.0F, 20.0F, 20.0F) && this.m.value > 0.5F) {
            this.m$s(!this.m$9(), true);
            return true;
         } else if (var2 == 0) {
            this.K = true;
            this.module.m$6j();
            this.E.add(new float[]{var1.mouseX, var1.mouseY, 0.0F, this.module.isEnabled() ? 1.0F : 0.0F});
            this.module.m$50();
            this.n.tooltip().m$0();
            return true;
         } else if (var2 == 1) {
            this.m$s(!this.m$9(), true);
            return true;
         } else if (var2 == 2) {
            this.m$s(true, true);
            this.B.m$h();
            return true;
         } else {
            return true;
         }
      } else {
         return this.q != null && this.u.m$1() ? this.q.m$j(var1, var2) : false;
      }
   }

   @Override
   public void m$l(ComponentsHelper4 var1, int var2) {
      this.K = false;
      if (this.q != null) {
         this.q.m$l(var1, var2);
      }
   }

   @Override
   public void m$k(ComponentsHelper4 var1) {
      if (this.q != null && this.u.m$1()) {
         this.q.m$k(var1);
      }
   }

   @Override
   public boolean m$m(ComponentsHelper4 var1, double var2) {
      return this.q != null && this.u.m$1() && this.q.m$m(var1, var2);
   }

   public void m$6() {
      if (this.q != null) {
         this.q.m$5();
      }
   }

   public boolean m$8() {
      return this.q != null && this.q.m$8();
   }
}
