package com.sixtyseven.ui.settings;

import com.sixtyseven.animation.AnimationHelper;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsInterface2;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class SettingsHelper2 extends ResetToDefault<SettingHelper8> {
   private static final float m = 25.0F;
   private final AnimationHelper D = new AnimationHelper(
      0.3F, 0.22F, AnimationInterface.OUT_QUART, AnimationInterface.OUT_CUBIC
   );
   private final ComponentsHelper2 K = new ComponentsHelper2();
   private final ComponentsHelper2[] E;
   private final ComponentsHelper2 n = new ComponentsHelper2(26.0F, 26.0F);
   private float u;
   private float F;

   public SettingsHelper2(SettingHelper8 var1, ComponentsInterface2 var2) {
      super(var1, var2);
      this.E = new ComponentsHelper2[var1.options.size()];
      int var4 = 0;

      while (var4 < this.E.length) {
         this.E[var4] = new ComponentsHelper2(22.0F, 14.0F);
         var4++;
         if (false) {
            break;
         }
      }

      this.n.snap(var1.index() * 25.0F);
   }

   private float k() {
      return this.setting.options.size() * 25.0F + 6.0F + 8.0F;
   }

   @Override
   public float height(float var1) {
      return 28.0F + this.k() * this.D.m$8();
   }

   @Override
   protected void m$7(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      this.D.m$7(var4.dt);
      boolean var5 = var2 && this.m$d(var1);
      float var6 = this.y + 14.0F;
      String var7 = this.setting.get();
      float var8 = var4.width(InterRegular.MEDIUM, var7, 11.4F);
      this.F = var8 + 30.0F;
      this.u = this.x + this.w - this.F;
      this.m$g(var1, this.setting.name, var6, this.u - 6.0F, var5);
      boolean var9 = var5 && var1.m$6(this.u, var6 - 11.0F, this.F, 22.0F);
      float var10 = this.K.m$0(var9, var4.dt);
      float var11 = this.D.m$8();
      var4.m$p(this.u, var6 - 11.0F, this.F, 22.0F, 7.0F, RenderHelper.m$e(-1, 0.05F + 0.035F * var10));
      var4.m$12(
         this.u, var6 - 11.0F, this.F, 22.0F, 7.0F, 1.0F, RenderHelper.m$6(285212671, UiHelper2.accent(0.5F), var11)
      );
      var4.m$15(InterRegular.MEDIUM, var7, this.u + 9.0F, var6, 11.4F, -790792);
      var4.icon(
         57453,
         this.u + this.F - 12.0F,
         var6,
         11.0F,
         RenderHelper.m$6(-9344641, UiHelper2.m$0(), var11),
         (float) Math.PI * var11
      );
      if (var9) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      if (var11 > 0.002F) {
         float var12 = this.y + 30.0F;
         float var13 = this.k() - 8.0F;
         var1.m$8(this.x - 2.0F, this.y + 28.0F, this.w + 4.0F, this.k() * var11);
         var4.m$n(Math.min(1.0F, var11 * 1.4F));
         var4.m$p(this.x, var12, this.w, var13, 9.0F, 150994943);
         var4.m$12(this.x, var12, this.w, var13, 9.0F, 1.0F, 234881023);
         float var14 = this.n.to(this.setting.index() * 25.0F, var4.dt);
         var4.m$p(this.x + 3.0F, var12 + 3.0F + var14, this.w - 6.0F, 25.0F, 7.0F, UiHelper2.accent(0.11F));

         for (int var15 = 0; var15 < this.setting.options.size(); var15++) {
            String var16 = this.setting.options.get(var15);
            float var17 = var12 + 3.0F + var15 * 25.0F;
            boolean var18 = var2 && this.D.m$1() && var1.m$6(this.x + 3.0F, var17, this.w - 6.0F, 25.0F) && var1.m$5();
            float var19 = this.E[var15].m$0(var18, var4.dt);
            boolean var20 = var16.equals(var7);
            if (var19 > 0.01F && !var20) {
               var4.m$p(this.x + 3.0F, var17, this.w - 6.0F, 25.0F, 7.0F, RenderHelper.m$e(-1, 0.045F * var19));
            }

            int var21 = var20 ? UiHelper2.m$0() : RenderHelper.m$6(-5791816, -790792, var19);
            var4.m$15(
               var20 ? InterRegular.MEDIUM : InterRegular.REGULAR,
               var16,
               this.x + 11.0F + 2.0F * var19,
               var17 + 12.5F,
               11.6F,
               var21
            );
            if (var20) {
               var4.icon(57452, this.x + this.w - 15.0F, var17 + 12.5F, 12.0F, UiHelper2.m$0());
            }

            if (var18) {
               var1.m$2(StandardCursors.POINTING_HAND);
            }
         }

         var4.m$k();
         var1.m$7();
      }
   }

   private void k(boolean var1) {
      if (this.D.m$1() != var1) {
         this.D.m$4(var1);
         UiHelper.m$0(var1 ? UiHelper.EnumLA.EXPAND : UiHelper.EnumLA.COLLAPSE, 1.2F, 0.8F);
      }
   }

   @Override
   public boolean m$j(ComponentsHelper4 var1, int var2) {
      if (!this.m$d(var1)) {
         if (this.D.m$1()) {
            this.k(false);
         }

         return false;
      } else {
         float var4 = this.y + 14.0F;
         if (var2 == 0 && this.m$3(var1)) {
            return true;
         } else if (var1.m$6(this.u, var4 - 11.0F, this.F, 22.0F)) {
            if (var2 == 1) {
               this.setting.m$2(-1);
               UiHelper.m$0(UiHelper.EnumLA.CLICK, 0.95F);
               if (true) {
                  return true;
               }
            }

            this.k(!this.D.m$1());
            return true;
         } else {
            if (this.D.m$1() && var2 == 0) {
               float var5 = this.y + 30.0F;

               for (int var6 = 0; var6 < this.setting.options.size(); var6++) {
                  float var7 = var5 + 3.0F + var6 * 25.0F;
                  if (var1.m$6(this.x + 3.0F, var7, this.w - 6.0F, 25.0F)) {
                     this.setting.set(this.setting.options.get(var6));
                     UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.1F);
                     this.k(false);
                     return true;
                  }
               }
            }

            return true;
         }
      }
   }

   public boolean m$e() {
      return this.D.m$1();
   }

   @Override
   public void m$5() {
      this.k(false);
   }

   @Override
   public boolean m$m(ComponentsHelper4 var1, double var2) {
      float var4 = this.y + 14.0F;
      if (this.m$d(var1) && var1.m$6(this.u, var4 - 11.0F, this.F, 22.0F)) {
         this.setting.m$2(var2 > 0.0 ? -1 : 1);
         UiHelper.m$0(UiHelper.EnumLA.SLIDER, var2 > 0.0 ? 1.1F : 0.95F);
         return true;
      } else {
         return false;
      }
   }
}
