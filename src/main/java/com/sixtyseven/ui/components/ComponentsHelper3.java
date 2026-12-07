package com.sixtyseven.ui.components;

import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.config.Pink;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper2;
import java.util.List;

public final class ComponentsHelper3 {
   private static final float B = 0.45F;
   private static final float b = 236.0F;
   private Object F;
   private String a;
   private String l;
   private String k;
   private Object h;
   private float x;
   private float q;
   private String r;
   private String K;
   private String n;
   private float O;
   private float X;
   private boolean D;

   public void m$1(Object var1, String var2, String var3, String var4) {
      this.F = var1;
      this.a = var2;
      this.l = var3;
      this.k = var4;
   }

   public void m$1(Object var1, String var2, String var3) {
      this.m$1(var1, var2, var3, null);
   }

   public void m$0() {
      this.x = -0.6F;
   }

   public void render(ComponentsHelper4 var1) {
      RenderHelper2 var3 = var1.ui;
      float var4 = var3.dt;
      if (this.F != null && this.F == this.h) {
         this.x += var4;
      } else {
         this.h = this.F;
         this.x = this.q > 0.5F ? 0.27F : 0.0F;
      }

      boolean var5 = this.h != null && this.x >= 0.45F && Pink.m$0().tooltips;
      if (var5) {
         this.r = this.a;
         this.K = this.l;
         this.n = this.k;
      }

      this.F = null;
      this.q = AnimationHelper3.m$0(this.q, var5 ? 1.0F : 0.0F, var5 ? 16.0F : 24.0F, var4);
      if (!(this.q < 0.01F) && this.r != null) {
         float var6 = 10.0F;
         List<String> var7 = this.K != null && !this.K.isEmpty()
            ? ComponentsHelper7.m$c(var3, InterRegular.REGULAR, this.K, 11.2F, 236.0F - var6 * 2.0F)
            : List.of();
         float var8 = var3.width(InterRegular.SEMIBOLD, this.r, 12.0F)
            + (this.n != null ? var3.width(InterRegular.BOLD, this.n, 9.5F) + 18.0F : 0.0F);
         float var9 = var8;

         for (String var11 : var7) {
            var9 = Math.max(var9, var3.width(InterRegular.REGULAR, var11, 11.2F));
         }

         var9 = Math.min(236.0F, var9 + var6 * 2.0F);
         float var21 = 30.0F + var7.size() * 16.2F - (var7.isEmpty() ? 4 : 0);
         float var22 = var1.mouseX + 14.0F;
         float var12 = var1.mouseY + 20.0F;
         if (var22 + var9 > var1.width - 8.0F) {
            var22 = var1.mouseX - var9 - 10.0F;
         }

         if (var12 + var21 > var1.height - 8.0F) {
            var12 = var1.mouseY - var21 - 12.0F;
         }

         if (!this.D) {
            this.O = var22;
            this.X = var12;
            this.D = true;
         }

         this.O = AnimationHelper3.m$0(this.O, var22, 22.0F, var4);
         this.X = AnimationHelper3.m$0(this.X, var12, 22.0F, var4);
         float var13 = (1.0F - this.q) * 5.0F;
         var3.m$n(this.q);
         var3.m$3();
         float var14 = this.O;
         float var15 = this.X + var13;
         var3.m$y(var14, var15 + 8.0F, var9, var21, 10.0F, 14.0F, Integer.MIN_VALUE);
         var3.m$s(
            var14, var15, var9, var21, 10.0F, RenderHelper.m$e(-14870745, 0.98F), RenderHelper.m$e(-15462628, 0.98F)
         );
         var3.m$12(var14, var15, var9, var21, 10.0F, 1.0F, 452984831);
         float var16 = var3.m$15(InterRegular.SEMIBOLD, this.r, var14 + var6, var15 + 15.0F, 12.0F, -790792);
         if (this.n != null) {
            float var17 = var3.width(InterRegular.BOLD, this.n, 9.5F) + 10.0F;
            float var18 = var14 + var6 + var16 + 7.0F;
            var3.m$p(var18, var15 + 8.0F, var17, 14.0F, 4.0F, UiHelper2.accent(0.14F));
            var3.m$14(InterRegular.BOLD, this.n, var18 + var17 / 2.0F, var15 + 15.0F, 9.5F, UiHelper2.m$0());
         }

         float var23 = var15 + 33.0F;

         for (String var19 : var7) {
            var3.m$15(InterRegular.REGULAR, var19, var14 + var6, var23, 11.2F, RenderHelper.m$3(-5791816, 1.0F));
            var23 += 16.2F;
            if (false) {
               break;
            }
         }

         var3.m$9();
         var3.m$k();
      } else {
         this.D = false;
      }
   }
}
