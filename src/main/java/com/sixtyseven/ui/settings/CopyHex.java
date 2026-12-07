package com.sixtyseven.ui.settings;

import com.sixtyseven.animation.AnimationHelper;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsHelper8;
import com.sixtyseven.ui.components.ComponentsInterface2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class CopyHex extends ResetToDefault<SettingHelper10> {
   private static final int[] p = new int[]{
      UiHelper2.EnumLA.PINK.base,
      -1,
      UiHelper2.EnumLA.LAVENDER.base,
      UiHelper2.EnumLA.OCEAN.base,
      UiHelper2.EnumLA.MINT.base,
      -2055622,
      -495247
   };
   private static final int[] Q = new int[]{-65536, -256, -16711936, -16711681, -16776961, -65281, -65536};
   private static final float o = 96.0F;
   private final AnimationHelper R = new AnimationHelper(
      0.34F, 0.24F, AnimationInterface.OUT_QUART, AnimationInterface.OUT_CUBIC
   );
   private final ComponentsHelper2 n = new ComponentsHelper2();
   private final ComponentsHelper2 L = new ComponentsHelper2();
   private final ComponentsHelper2 J;
   private final ComponentsHelper8 C = new ComponentsHelper8();
   private float A;
   private float I;
   private float K;
   private int D = -1;
   private int e;
   private boolean E;
   private float Z;
   private float f;
   private float V;
   private float z;
   private float F;
   private float s;
   private float u;
   private float v;
   private float t = 92.0F;
   private boolean m;
   private boolean i = true;
   private final Object S = new Object();

   public CopyHex m$z() {
      this.i = false;
      return this;
   }

   public CopyHex m$q() {
      this.m = true;
      this.R.m$3(true);
      return this;
   }

   public CopyHex(SettingHelper10 var1, ComponentsInterface2 var2) {
      super(var1, var2);
      this.J = new ComponentsHelper2(var1.chroma() ? 1.0F : 0.0F, 14.0F, 14.0F);
      this.k();
      this.C.maxLength = var1.allowAlpha ? 8 : 6;
      this.C.filter = var0 -> var0 >= 48 && var0 <= 57 || var0 >= 97 && var0 <= 102 || var0 >= 65 && var0 <= 70;
      this.C.onChange = var1x -> {
         Integer var2x = RenderHelper.m$8(var1x);
         if (var2x != null) {
            this.setting.set(var2x);
            this.e = this.setting.get();
            float[] var3 = RenderHelper.m$d(var2x);
            this.A = var3[0];
            this.I = var3[1];
            this.K = var3[2];
         }
      };
      this.C.onEnter = () -> this.E = false;
      this.C.onEscape = () -> this.E = false;
   }

   private void k() {
      int var1 = this.setting.get();
      float[] var2 = RenderHelper.m$d(var1);
      if (var2[1] > 0.001F && var2[2] > 0.001F) {
         this.A = var2[0];
      }

      this.I = var2[1];
      this.K = var2[2];
      this.e = var1;
      this.C.m$9(RenderHelper.m$c(var1, this.setting.allowAlpha && RenderHelper.m$0(var1) < 255));
   }

   @Override
   protected void m$o() {
      this.k();
   }

   private float k_float() {
      return 124.0F + (this.setting.allowAlpha ? 20 : 0) + 10.0F + 16.0F + 10.0F + 24.0F + (this.i ? 28 : 0) + 6.0F;
   }

   @Override
   public float height(float var1) {
      return 28.0F + this.k_float() * this.R.m$8();
   }

   private void k(int var1) {
      int var2 = RenderHelper.m$4(this.A, this.I, this.K, var1);
      this.setting.set(var2);
      this.e = this.setting.get();
      if (!this.E) {
         this.C.m$9(RenderHelper.m$c(this.e, this.setting.allowAlpha && RenderHelper.m$0(this.e) < 255));
      }
   }

   @Override
   protected void m$7(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      this.R.m$7(var4.dt);
      if (this.setting.get() != this.e && this.D < 0) {
         this.k();
      }

      if (this.E && var1.focus != this) {
         this.E = false;
      }

      boolean var5 = var2 && this.m$d(var1);
      float var6 = this.y + 14.0F;
      this.Z = this.x + this.w - 30.0F;
      this.m$g(var1, this.setting.name, var6, this.Z - 6.0F, var5);
      boolean var7 = !this.m && var5 && var1.m$6(this.Z - 2.0F, var6 - 10.0F, 34.0F, 20.0F);
      float var8 = this.n.m$0(var7 || !this.m && this.R.m$1(), var4.dt);
      int var9 = this.setting.color();
      var4.m$m();
      if (var8 > 0.01F) {
         var4.m$3();
         var4.scale(1.0F + 0.06F * var8, this.Z + 15.0F, var6);
      }

      var4.m$p(this.Z, var6 - 8.0F, 30.0F, 16.0F, 5.0F, -14079702);
      var4.m$p(this.Z + 15.0F, var6 - 8.0F, 15.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F, -13092806);
      var4.m$p(this.Z, var6, 15.0F, 8.0F, 0.0F, 0.0F, 0.0F, 5.0F, -13092806);
      var4.m$p(this.Z, var6 - 8.0F, 30.0F, 16.0F, 5.0F, var9);
      var4.m$12(this.Z, var6 - 8.0F, 30.0F, 16.0F, 5.0F, 1.0F, RenderHelper.m$e(-1, 0.16F + 0.14F * var8));
      if (var8 > 0.01F) {
         var4.m$9();
      }

      var4.m$j();
      if (var7) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      float var10 = this.R.m$8();
      if (!(var10 <= 0.002F)) {
         var1.m$8(this.x - 4.0F, this.y + 28.0F, this.w + 8.0F, this.k_float() * var10);
         var4.m$n(Math.min(1.0F, var10 * 1.3F));
         float var11 = this.y + 28.0F + 8.0F;
         boolean var12 = var2 && this.R.m$1();
         this.f = var11;
         int var13 = RenderHelper.m$4(this.A, 1.0F, 1.0F, 255);
         var4.m$p(this.x, var11, this.w, 96.0F, 9.0F, var13);
         var4.m$r(this.x, var11, this.w, 96.0F, 9.0F, -1, 16777215);
         var4.m$s(this.x, var11, this.w, 96.0F, 9.0F, 0, -16777216);
         var4.m$12(this.x, var11, this.w, 96.0F, 9.0F, 1.0F, 352321535);
         float var14 = this.x + this.I * this.w;
         float var15 = var11 + (1.0F - this.K) * 96.0F;
         var4.m$y(var14 - 7.0F, var15 - 7.0F, 14.0F, 14.0F, 7.0F, 3.0F, Integer.MIN_VALUE);
         var4.m$5(var14, var15, 7.0F, -1);
         var4.m$5(var14, var15, 5.0F, RenderHelper.m$4(this.A, this.I, this.K, 255));
         if (var12 && var1.m$6(this.x, var11, this.w, 96.0F)) {
            var1.m$2(StandardCursors.CROSSHAIR);
         }

         var11 += 106.0F;
         this.V = var11;
         float var16 = this.w / 6.0F;
         int var17 = 0;

         while (var17 < 6) {
            float var18 = this.x + var17 * var16 - (var17 > 0 ? 0.5F : 0.0F);
            float var19 = var16 + (var17 > 0 ? 0.5F : 0.0F) + (var17 < 5 ? 0.5F : 0.0F);
            float var20 = var17 == 0 ? 5.0F : 0.0F;
            float var21 = var17 == 5 ? 5.0F : 0.0F;
            var4.m$r(var18, var11, var19, 10.0F, var20, var21, var21, var20, Q[var17], Q[var17 + 1]);
            var17++;
            if (false) {
               break;
            }
         }

         this.k(var4, this.x + this.A / 360.0F * this.w, var11 + 5.0F);
         var11 += 20.0F;
         if (this.setting.allowAlpha) {
            this.z = var11;
            var17 = RenderHelper.m$0(this.setting.get());
            var4.m$p(this.x, var11, this.w, 10.0F, 5.0F, -13092806);

            for (float var31 = this.x + 5.0F; var31 < this.x + this.w - 5.0F; var31 += 10.0F) {
               var4.m$p(var31, var11, 5.0F, 5.0F, 0.0F, -11382188);
               if (var31 + 5.0F < this.x + this.w - 5.0F) {
                  var4.m$p(var31 + 5.0F, var11 + 5.0F, 5.0F, 5.0F, 0.0F, -11382188);
               }
            }

            int var32 = RenderHelper.m$4(this.A, this.I, this.K, 255);
            var4.m$r(this.x, var11, this.w, 10.0F, 5.0F, var32 & 16777215, var32);
            var4.m$12(this.x, var11, this.w, 10.0F, 5.0F, 1.0F, 352321535);
            this.k(var4, this.x + var17 / 255.0F * this.w, var11 + 5.0F);
            var11 += 20.0F;
         }

         this.v = var11;
         float var30 = (this.w - 16.0F) / (p.length - 1);
         int var33 = 0;

         while (var33 < p.length) {
            float var35 = this.x + var33 * var30;
            boolean var37 = var12 && var1.m$6(var35 - 2.0F, var11 - 2.0F, 20.0F, 20.0F);
            boolean var39 = (p[var33] & 16777215) == (this.setting.get() & 16777215);
            var4.m$m();
            if (var37) {
               var4.m$3();
               var4.scale(1.15F, var35 + 8.0F, var11 + 8.0F);
            }

            var4.m$p(var35, var11, 16.0F, 16.0F, 5.0F, p[var33]);
            var4.m$12(var35, var11, 16.0F, 16.0F, 5.0F, 1.0F, 788529151);
            if (var39) {
               var4.m$t(var35 + 8.0F, var11 + 8.0F, 11.0F, 1.5F, UiHelper2.accent(0.85F));
            }

            if (var37) {
               var4.m$9();
               var1.m$2(StandardCursors.POINTING_HAND);
            }

            var4.m$j();
            var33++;
            if (false) {
               break;
            }
         }

         var11 += 26.0F;
         this.F = var11;
         float var34 = this.w - 30.0F;
         this.t = var34;
         boolean var36 = var12 && var1.m$6(this.x, var11, var34, 24.0F);
         var4.m$p(this.x, var11, var34, 24.0F, 7.0F, 1107296256);
         var4.m$12(
            this.x, var11, var34, 24.0F, 7.0F, 1.0F, this.E ? UiHelper2.accent(0.6F) : (var36 ? 486539263 : 318767103)
         );
         var4.m$15(InterRegular.MEDIUM, "#", this.x + 8.0F, var11 + 12.0F, 11.2F, -11646887);
         this.C
            .render(
               var1, InterRegular.MEDIUM, 11.2F, this.x + 17.0F, var11 + 12.0F, var34 - 24.0F, 24.0F, this.E, -790792
            );
         if (var36) {
            var1.m$2(StandardCursors.IBEAM);
         }

         this.u = this.x + var34 + 6.0F;
         boolean var38 = var12 && var1.m$6(this.u, var11, 24.0F, 24.0F);
         float var40 = this.L.m$0(var38, var4.dt);
         var4.m$p(this.u, var11, 24.0F, 24.0F, 7.0F, RenderHelper.m$e(-1, 0.04F + 0.05F * var40));
         var4.icon(57502, this.u + 12.0F, var11 + 12.0F, 12.0F, RenderHelper.m$6(-9344641, -790792, var40));
         if (var38) {
            var1.m$2(StandardCursors.POINTING_HAND);
            this.host.tooltip().m$1(this.S, "Copy hex", "Paste it into any other colour field");
         }

         var11 += 32.0F;
         if (this.i) {
            this.s = var11;
            float var22 = this.J.m$0(this.setting.chroma(), var4.dt);
            float var23 = var4.m$15(InterRegular.REGULAR, "Chroma", this.x, var11 + 10.0F, 11.0F, -5791816);
            String var24 = var4.m$7(InterRegular.REGULAR, "rainbow cycle", 11.0F, this.w - var23 - 44.0F);
            var4.m$15(InterRegular.REGULAR, var24, this.x + var23 + 5.0F, var11 + 10.0F, 11.0F, -11646887);
            ComponentsHelper7.m$8(var4, this.x + this.w - 30.0F, var11 + 1.5F, var22, var22, 0.0F, 0.0F);
            if (var12 && var1.m$6(this.x, var11, this.w, 20.0F)) {
               var1.m$2(StandardCursors.POINTING_HAND);
            }
         }

         var4.m$k();
         var1.m$7();
      }
   }

   private void k(RenderHelper2 var1, float var2, float var3) {
      var1.m$y(var2 - 4.0F, var3 - 7.0F, 8.0F, 14.0F, 4.0F, 2.0F, Integer.MIN_VALUE);
      var1.m$p(var2 - 4.0F, var3 - 7.0F, 8.0F, 14.0F, 4.0F, -1);
   }

   private void k(ComponentsHelper4 var1) {
      int var3 = RenderHelper.m$0(this.setting.get());
      switch (this.D) {
         case 0:
            this.I = Math.max(0.0F, Math.min(1.0F, (var1.mouseX - this.x) / this.w));
            this.K = 1.0F - Math.max(0.0F, Math.min(1.0F, (var1.mouseY - this.f) / 96.0F));
            break;
         case 1:
            this.A = Math.max(0.0F, Math.min(359.9F, (var1.mouseX - this.x) / this.w * 360.0F));
            break;
         case 2:
            var3 = Math.round(Math.max(0.0F, Math.min(1.0F, (var1.mouseX - this.x) / this.w)) * 255.0F);
            break;
         default:
            return;
      }

      if (!this.setting.allowAlpha) {
         var3 = 255;
      }

      this.k(var3);
   }

   @Override
   public boolean m$j(ComponentsHelper4 var1, int var2) {
      if (!this.m$d(var1)) {
         this.E = false;
         if (!this.m && this.R.m$1() && !this.m$d(var1, this.x - 10.0F, this.y - 10.0F, this.w + 20.0F, this.h + 20.0F)
            )
          {
            this.R.m$4(false);
         }

         return false;
      } else {
         float var4 = this.y + 14.0F;
         if (var2 == 0 && this.m$3(var1)) {
            return true;
         } else if (!this.m && var1.m$6(this.Z - 2.0F, var4 - 10.0F, 34.0F, 20.0F)) {
            boolean var9 = !this.R.m$1();
            this.R.m$4(var9);
            UiHelper.m$0(var9 ? UiHelper.EnumLA.EXPAND : UiHelper.EnumLA.COLLAPSE, 1.1F, 0.8F);
            return true;
         } else if (!this.R.m$1()) {
            return true;
         } else {
            this.E = false;
            if (var1.m$6(this.x, this.f, this.w, 96.0F)) {
               this.D = 0;
            } else if (var1.m$6(this.x - 4.0F, this.V - 4.0F, this.w + 8.0F, 18.0F)) {
               this.D = 1;
            } else {
               if (!this.setting.allowAlpha || !var1.m$6(this.x - 4.0F, this.z - 4.0F, this.w + 8.0F, 18.0F)) {
                  if (var1.m$6(this.x, this.F, this.t, 24.0F)) {
                     this.E = true;
                     var1.focus = this;
                     this.C.m$4(var1.mouseX, ComponentsHelper4.m$b());
                     return true;
                  }

                  if (var1.m$6(this.u, this.F, 24.0F, 24.0F)) {
                     MinecraftClient.getInstance()
                        .keyboard
                        .setClipboard("#" + RenderHelper.m$c(this.setting.get(), this.setting.allowAlpha));
                     UiHelper.m$0(UiHelper.EnumLA.SUCCESS, 1.5F, 0.5F);
                     return true;
                  }

                  if (this.i && var1.m$6(this.x, this.s, this.w, 20.0F)) {
                     this.setting.m$l(!this.setting.chroma());
                     UiHelper.m$0(
                        this.setting.chroma() ? UiHelper.EnumLA.TOGGLE_ON : UiHelper.EnumLA.TOGGLE_OFF, 1.12F, 0.8F
                     );
                     return true;
                  }

                  float var5 = (this.w - 16.0F) / (p.length - 1);

                  for (int var6 = 0; var6 < p.length; var6++) {
                     float var7 = this.x + var6 * var5;
                     if (var1.m$6(var7 - 2.0F, this.v - 2.0F, 20.0F, 20.0F)) {
                        int var8 = this.setting.allowAlpha ? RenderHelper.m$0(this.setting.get()) : 255;
                        this.setting.set(p[var6] & 16777215 | var8 << 24);
                        this.k();
                        UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.2F);
                        return true;
                     }
                  }

                  return true;
               }

               this.D = 2;
            }

            var1.dragging = this;
            this.host.tooltip().m$0();
            this.k(var1);
            return true;
         }
      }
   }

   @Override
   public void m$k(ComponentsHelper4 var1) {
      if (this.D >= 0) {
         this.k(var1);
      } else if (this.E) {
         this.C.m$5(var1.mouseX);
      }
   }

   @Override
   public void m$l(ComponentsHelper4 var1, int var2) {
      if (this.D >= 0) {
         UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.35F, 0.5F);
      }

      this.D = -1;
      this.C.m$6();
      if (var1.dragging == this) {
         var1.dragging = null;
      }
   }

   @Override
   public boolean m$f(ComponentsHelper4 var1, int var2, int var3) {
      if (this.E) {
         this.C.m$3(var2, var3);
         if (!this.E && var1.focus == this) {
            var1.focus = null;
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean m$2(ComponentsHelper4 var1, int var2) {
      return this.E && this.C.m$0(var2);
   }

   public boolean m$8() {
      return this.E;
   }

   public boolean m$e() {
      return !this.m && this.R.m$1();
   }

   @Override
   public void m$5() {
      this.E = false;
      if (!this.m && this.R.m$1()) {
         this.R.m$4(false);
      }
   }
}
