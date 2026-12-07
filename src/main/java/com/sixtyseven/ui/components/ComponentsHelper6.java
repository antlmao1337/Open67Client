package com.sixtyseven.ui.components;

import com.sixtyseven.animation.AnimationHelper;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class ComponentsHelper6 implements ComponentsInterface {
   private final String O;
   private final String k;
   private final String b;
   private final boolean B;
   private final int u;
   private final ComponentsHelper8 r;
   private final Consumer<String> K;
   private final AnimationHelper I;
   private final ComponentsHelper2 x;
   private final ComponentsHelper2 F;
   private boolean m;
   private boolean l;
   private float q;
   private float a;
   private float E;
   private float t;
   private float D;
   private float h;
   private float X;
   private float n;
   private float A;

   private ComponentsHelper6(
      String var1, String var2, String var3, boolean var4, int var5, String var6, Consumer<String> var7
   ) {
      super();
      label21: {
         this.I = new AnimationHelper(0.32F, 0.16F, AnimationInterface.OUT_BACK, AnimationInterface.IN_CUBIC).m$4(true);
         this.x = new ComponentsHelper2();
         this.F = new ComponentsHelper2();
         this.O = var1;
         this.k = var2;
         this.b = var3;
         this.B = var4;
         this.u = var5;
         this.K = var7;
         if (var6 != null) {
            this.r = new ComponentsHelper8();
            this.r.maxLength = 32;
            this.r.m$9(var6);
            this.r.m$8();
            this.r.onEnter = this::confirm;
            this.r.onEscape = this::cancel;
            if (true) {
               break label21;
            }
         }

         this.r = null;
      }

      UiHelper.m$0(var4 ? UiHelper.EnumLA.ERROR : UiHelper.EnumLA.EXPAND, 1.0F, var4 ? 0.6F : 1.0F);
   }

   public static ComponentsHelper6 confirm(String var0, String var1, String var2, int var3, Runnable var4) {
      return new ComponentsHelper6(var0, var1, var2, true, var3, null, var1x -> var4.run());
   }

   public static ComponentsHelper6 m$1(
      String var0, String var1, String var2, int var3, String var4, Consumer<String> var5
   ) {
      return new ComponentsHelper6(var0, var1, var2, false, var3, var4, var5);
   }

   @Override
   public boolean finished() {
      return this.m && this.I.m$2();
   }

   @Override
   public boolean closing() {
      return this.m;
   }

   public void confirm() {
      if (!this.m) {
         this.l = true;
         this.m = true;
         this.I.m$4(false);
         UiHelper.m$0(this.B ? UiHelper.EnumLA.CLICK : UiHelper.EnumLA.SUCCESS, 1.0F, 0.8F);
         this.K.accept(this.r != null ? this.r.text().trim() : "");
      }
   }

   public void cancel() {
      if (!this.m) {
         this.m = true;
         this.I.m$4(false);
         UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.0F, 0.8F);
      }
   }

   @Override
   public void render(ComponentsHelper4 var1) {
      RenderHelper2 var4 = var1.ui;
      this.I.m$7(var4.dt);
      float var5 = this.I.m$8();
      float var6 = Math.min(1.0F, this.I.m$5() * 1.6F);
      var4.m$n(var6);
      var4.m$p(0.0F, 0.0F, var1.width, var1.height, 0.0F, -1526266614);
      var4.m$k();
      this.E = 380.0F;
      var var7 = ComponentsHelper7.m$c(var4, InterRegular.REGULAR, this.k, 12.0F, this.E - 44.0F);
      this.t = 98 + var7.size() * 18 + 12 + (this.r != null ? 44 : 0) + 30 + 22;
      this.q = (var1.width - this.E) / 2.0F;
      this.a = (var1.height - this.t) / 2.0F;
      var4.m$m();
      var4.m$3();
      float var8 = 0.94F + 0.06F * var5;
      var4.scale(var8, var1.width / 2.0F, var1.height / 2.0F);
      var4.m$1a(0.0F, (1.0F - var5) * 8.0F);
      var4.m$n(var6);
      var4.m$y(this.q, this.a + 18.0F, this.E, this.t, 12.0F, 30.0F, -1728053248);
      var4.m$s(this.q, this.a, this.E, this.t, 12.0F, -15331043, -15922670);
      var4.m$13(this.q + 0.5F, this.a + 0.5F, this.E - 1.0F, this.t - 1.0F, 11.5F, 1.0F, 1090519039, 301989887);
      float var9 = this.q + 22.0F;
      float var10 = this.a + 22.0F;
      int var11 = this.B ? -495247 : UiHelper2.accent();
      var4.m$p(var9, var10, 42.0F, 42.0F, 13.0F, RenderHelper.m$e(var11, 0.12F));
      var4.m$12(var9, var10, 42.0F, 42.0F, 13.0F, 1.0F, RenderHelper.m$e(var11, 0.25F));
      var4.icon(this.u, var9 + 21.0F, var10 + 21.0F, 19.0F, this.B ? -219739 : UiHelper2.m$0());
      var10 += 56.0F;
      var4.text(InterRegular.SEMIBOLD, this.O, var9, var10, 15.0F, -790792);
      var10 += 26.0F;

      for (String var13 : var7) {
         var4.text(InterRegular.REGULAR, var13, var9, var10, 12.0F, -5791816);
         var10 += 18.0F;
         if (false) {
            int var3 = 0;
            Keybind.r = ++var3;
            break;
         }
      }

      var10 += 12.0F;
      if (this.r != null) {
         float var19 = this.E - 44.0F;
         var4.m$p(var9, var10, var19, 32.0F, 9.0F, 1107296256);
         var4.m$12(var9, var10, var19, 32.0F, 9.0F, 1.0F, UiHelper2.accent(0.55F));
         this.r
            .render(var1, InterRegular.REGULAR, 12.5F, var9 + 11.0F, var10 + 16.0F, var19 - 22.0F, 32.0F, true, -790792);
         var10 += 44.0F;
      }

      this.X = var10;
      this.n = ComponentsHelper7.m$2(var4, 0, this.b, 30.0F);
      this.A = ComponentsHelper7.m$2(var4, 0, "Cancel", 30.0F);
      this.D = this.q + this.E - 22.0F - this.n;
      this.h = this.D - 8.0F - this.A;
      boolean var20 = !this.m;
      float var21 = this.x.m$0(var20 && var1.m$6(this.D, var10, this.n, 30.0F), var4.dt);
      float var14 = this.F.m$0(var20 && var1.m$6(this.h, var10, this.A, 30.0F), var4.dt);
      ComponentsHelper7.m$1(var1, this.h, var10, this.A, 30.0F, 9.0F, 0, "Cancel", 3, var14, 0.0F);
      ComponentsHelper7.m$1(var1, this.D, var10, this.n, 30.0F, 9.0F, 0, this.b, this.B ? 2 : 1, var21, 0.0F);
      if (var21 > 0.5F || var14 > 0.5F) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      var4.m$k();
      var4.m$9();
      var4.m$j();
   }

   @Override
   public boolean mouseClicked(ComponentsHelper4 var1, int var2) {
      if (this.m) {
         return true;
      } else {
         if (var1.m$6(this.D, this.X, this.n, 30.0F)) {
            this.confirm();
         } else if (var1.m$6(this.h, this.X, this.A, 30.0F)) {
            this.cancel();
         } else if (this.r != null && var1.m$6(this.q + 22.0F, this.X - 44.0F, this.E - 44.0F, 32.0F)) {
            this.r.m$4(var1.mouseX, ComponentsHelper4.m$b());
         } else if (!var1.m$6(this.q, this.a, this.E, this.t)) {
            this.cancel();
         }

         return true;
      }
   }

   @Override
   public void mouseDragged(ComponentsHelper4 var1) {
      if (this.r != null) {
         this.r.m$5(var1.mouseX);
      }
   }

   @Override
   public void mouseReleased() {
      if (this.r != null) {
         this.r.m$6();
      }
   }

   @Override
   public boolean keyPressed(int var1, int var2) {
      if (this.r != null && this.r.m$3(var1, var2)) {
         return true;
      } else {
         if (var1 == 256) {
            this.cancel();
         } else if (var1 == 257 || var1 == 335) {
            this.confirm();
         }

         return true;
      }
   }

   @Override
   public boolean charTyped(int var1) {
      if (this.r != null) {
         this.r.m$0(var1);
      }

      return true;
   }

   public static int m$0() {
      return 57747;
   }
}
