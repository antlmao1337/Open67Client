package com.sixtyseven.ui.components;

import com.sixtyseven.animation.AnimationHelper;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class ComponentsHelper9 {
   private static final float O = 30.0F;
   private static final float a = 9.0F;
   private static final float x = 445.0F;
   private static final float F = 90.0F;
   private final List<ComponentsHelper9.IconData> D;
   private final float b;
   private final float I;
   private final boolean E;
   private final AnimationHelper K = new AnimationHelper(
         0.2F, 0.12F, AnimationInterface.OUT_CUBIC, AnimationInterface.IN_CUBIC
      )
      .m$4(true);
   private float k;
   private float h;
   private float o;
   private float r;
   private int u = -1;
   private final ComponentsHelper2 t = new ComponentsHelper2(30.0F, 30.0F);
   private float n;
   private boolean X;
   private final ComponentsHelper2 l = new ComponentsHelper2(22.0F, 22.0F);
   private float m;
   private float q;
   private int A = -1;
   private float s = Float.NaN;
   private float B = Float.NaN;

   public ComponentsHelper9(float var1, float var2, boolean var3, List<ComponentsHelper9.IconData> var4) {
      this.b = var1;
      this.I = var2;
      this.E = var3;
      this.D = new ArrayList<>(var4);
      UiHelper.m$0(UiHelper.EnumLA.EXPAND, 1.25F, 0.7F);
   }

   public void close() {
      if (!this.X) {
         this.X = true;
         this.K.m$4(false);
      }
   }

   public boolean m$1() {
      return this.X && this.K.m$2();
   }

   public boolean m$0(ComponentsHelper4 var1) {
      return var1.m$6(this.k, this.h, this.o, this.r);
   }

   private float k(int var1) {
      float var3 = 5.0F;
      int var4 = 0;

      while (var4 < var1) {
         var3 += this.D.get(var4) == ComponentsHelper9.IconData.SEPARATOR ? 9.0F : 30.0F;
         var4++;
         if (false) {
            break;
         }
      }

      return var3;
   }

   public ComponentsHelper9 m$5(int var1) {
      this.A = var1;
      return this;
   }

   private void X(int var1) {
      float var2 = this.k(var1);
      this.k(Math.max(var2 + 30.0F + 5.0F - this.r, Math.min(var2 - 5.0F, this.m)));
   }

   private void k(float var1) {
      this.m = Math.max(0.0F, Math.min(this.q, var1));
   }

   public boolean m$4(ComponentsHelper4 var1, double var2) {
      if (!this.X && !(this.q <= 0.0F) && this.m$0(var1)) {
         this.u = -1;
         this.k(this.m - (float)var2 * 90.0F);
         return true;
      } else {
         return false;
      }
   }

   public void render(ComponentsHelper4 var1) {
      RenderHelper2 var3 = var1.ui;
      this.K.m$7(var3.dt);
      float var4 = this.K.m$8();
      float var5 = 190.0F;

      for (ComponentsHelper9.IconData var7 : this.D) {
         if (var7 != ComponentsHelper9.IconData.SEPARATOR) {
            float var8 = var3.width(InterRegular.MEDIUM, var7.label(), 12.0F)
               + 46.0F
               + (var7.shortcut() != null ? var3.width(InterRegular.MEDIUM, var7.shortcut(), 10.5F) + 16.0F : 0.0F);
            var5 = Math.max(var5, var8);
         }
      }

      this.o = var5;
      float var21 = 10.0F;

      for (ComponentsHelper9.IconData var25 : this.D) {
         var21 += var25 == ComponentsHelper9.IconData.SEPARATOR ? 9.0F : 30.0F;
      }

      this.r = Math.min(var21, 445.0F);
      this.k = this.E ? this.b - this.o : this.b;
      this.h = this.I;
      if (this.h + this.r > var1.height - 8.0F) {
         this.h = this.I - this.r - 36.0F;
         if (this.h < 8.0F) {
            float var23 = var1.height - 8.0F - this.I;
            float var26 = this.I - 36.0F - 8.0F;
            this.r = Math.max(40.0F, Math.max(var23, var26));
            this.h = var23 >= var26 ? this.I : Math.max(8.0F, this.I - this.r - 36.0F);
         }
      }

      this.k = Math.max(8.0F, Math.min(this.k, var1.width - this.o - 8.0F));
      this.q = Math.max(0.0F, var21 - this.r);
      boolean var24 = this.q > 0.0F;
      if (this.A >= 0) {
         this.k(this.k(this.A) + 15.0F - this.r / 2.0F);
         this.l.snap(this.m);
         this.A = -1;
      }

      this.k(this.m);
      float var27 = this.l.to(this.m, var3.dt);
      if (var1.mouseX != this.s || var1.mouseY != this.B) {
         this.s = var1.mouseX;
         this.B = var1.mouseY;
         this.u = -1;
      }

      int var9 = !this.X && this.m$0(var1) ? this.k_int(var1.mouseY) : -1;
      int var10 = this.u >= 0 ? this.u : var9;
      var3.m$m();
      var3.m$3();
      float var11 = 0.95F + 0.05F * var4;
      var3.scale(var11, this.E ? this.k + this.o : this.k, this.h);
      var3.m$1a(0.0F, (1.0F - var4) * -4.0F);
      var3.m$n(Math.min(1.0F, this.K.m$5() * 1.4F));
      var3.m$y(this.k, this.h + 3.0F, this.o, this.r, 10.0F, 14.0F, 1610612736);
      var3.m$s(
         this.k, this.h, this.o, this.r, 10.0F, RenderHelper.m$e(-14870745, 0.98F), RenderHelper.m$e(-15462628, 0.98F)
      );
      var3.m$12(this.k, this.h, this.o, this.r, 10.0F, 1.0F, 452984831);
      if (var24) {
         var1.m$8(this.k, this.h + 1.0F, this.o, this.r - 2.0F);
      }

      float var12;
      label146: {
         var12 = this.h - var27;
         if (var10 >= 0) {
            float var13 = this.k(var10);
            if (this.n < 0.05F) {
               this.t.snap(var13);
            }

            this.t.to(var13, var3.dt);
            this.n = Math.min(1.0F, this.n + var3.dt * 10.0F);
            if (true) {
               break label146;
            }
         }

         this.n = Math.max(0.0F, this.n - var3.dt * 8.0F);
      }

      if (this.n > 0.01F) {
         ComponentsHelper9.IconData var28 = var10 >= 0 ? this.D.get(var10) : null;
         int var14 = var28 != null && var28.danger() ? RenderHelper.m$e(-495247, 0.1F) : UiHelper2.accent(0.12F);
         var3.m$n(this.n);
         var3.m$p(this.k + 5.0F, var12 + this.t.value, this.o - 10.0F, 30.0F, 6.0F, var14);
         var3.m$k();
      }

      float var29 = var12 + 5.0F;

      for (int var30 = 0; var30 < this.D.size(); var30++) {
         ComponentsHelper9.IconData var15 = this.D.get(var30);
         float var16 = var15 == ComponentsHelper9.IconData.SEPARATOR ? 9.0F : 30.0F;
         float var17 = var29;
         var29 += var16;
         if (!(var17 + var16 < this.h) && !(var17 > this.h + this.r)) {
            if (var15 == ComponentsHelper9.IconData.SEPARATOR) {
               var3.m$p(this.k + 11.0F, var17 + 4.5F, this.o - 22.0F, 1.0F, 0.0F, 318767103);
            } else {
               boolean var18 = var30 == var10;
               int var19 = var15.danger() ? -219739 : (var18 ? UiHelper2.m$0() : -790792);
               int var20 = var15.danger() ? -219739 : (var18 ? UiHelper2.m$0() : -9344641);
               var3.icon(var15.icon(), this.k + 22.0F, var17 + 15.0F, 14.0F, var20);
               var3.m$15(InterRegular.MEDIUM, var15.label(), this.k + 38.0F, var17 + 15.0F, 12.0F, var19);
               if (var15.shortcut() != null) {
                  var3.m$17(
                     InterRegular.MEDIUM,
                     var15.shortcut(),
                     this.k + this.o - 14.0F,
                     var17 + 15.0F,
                     10.5F,
                     -11646887,
                     false
                  );
               }
            }
         }
      }

      if (var24) {
         var1.m$7();
         float var31 = this.r - 8.0F;
         float var32 = Math.max(24.0F, var31 * this.r / var21);
         var3.m$p(
            this.k + this.o - 6.0F, this.h + 4.0F + (var31 - var32) * (var27 / this.q), 3.0F, var32, 1.5F, 956301311
         );
      }

      if (var9 >= 0) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      var3.m$k();
      var3.m$9();
      var3.m$j();
   }

   public boolean m$3(ComponentsHelper4 var1) {
      if (this.X) {
         return false;
      } else if (!this.m$0(var1)) {
         this.close();
         return false;
      } else {
         int var2 = this.k_int(var1.mouseY);
         if (var2 >= 0) {
            this.k_void(var2);
         }

         return true;
      }
   }

   private int k_int(float var1) {
      float var3 = var1 - this.h - 5.0F + this.l.value;
      if (var3 < 0.0F) {
         return -1;
      } else {
         for (int var4 = 0; var4 < this.D.size(); var4++) {
            boolean var5 = this.D.get(var4) == ComponentsHelper9.IconData.SEPARATOR;
            var3 -= var5 ? 9.0F : 30.0F;
            if (var3 < 0.0F) {
               return var5 ? -1 : var4;
            }
         }

         return -1;
      }
   }

   private void k_void(int var1) {
      ComponentsHelper9.IconData var2 = this.D.get(var1);
      this.close();
      UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.1F);
      var2.action().run();
   }

   private boolean k(char var1) {
      int var3 = this.D.size();

      for (int var4 = 1; var4 <= var3; var4++) {
         int var5 = Math.floorMod(this.u + var4, var3);
         ComponentsHelper9.IconData var6 = this.D.get(var5);
         if (var6 != ComponentsHelper9.IconData.SEPARATOR
            && !var6.label().isEmpty()
            && Character.toUpperCase(var6.label().charAt(0)) == var1) {
            this.u = var5;
            this.k(this.k(var5) - 5.0F);
            UiHelper.m$0(UiHelper.EnumLA.HOVER, 1.2F);
            break;
         }
      }

      return true;
   }

   public boolean m$2(int var1) {
      if (this.X) {
         return false;
      } else {
         switch (var1) {
            case 256:
               this.close();
               UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.2F, 0.7F);
               return true;
            case 257:
            case 335:
               if (this.u >= 0) {
                  this.k_void(this.u);
               }

               return true;
            case 264:
            case 265:
               int var3 = var1 == 264 ? 1 : -1;
               int var4 = this.u < 0 ? (var3 > 0 ? -1 : this.D.size()) : this.u;

               do {
                  var4 = Math.floorMod(var4 + var3, this.D.size());
               } while (this.D.get(var4) == ComponentsHelper9.IconData.SEPARATOR);

               this.u = var4;
               this.X(var4);
               UiHelper.m$0(UiHelper.EnumLA.HOVER, 1.2F);
               return true;
            default:
               return this.q > 0.0F && var1 >= 65 && var1 <= 90 && this.k((char)var1);
         }
      }
   }

   public record IconData(int icon, String label, String shortcut, boolean danger, Runnable action) {
      public static final ComponentsHelper9.IconData SEPARATOR = new ComponentsHelper9.IconData(
         0, null, null, false, null
      );
   }
}
