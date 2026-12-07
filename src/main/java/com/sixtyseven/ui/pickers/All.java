package com.sixtyseven.ui.pickers;

import com.sixtyseven.animation.AnimationHelper;
import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.config.Imported;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.stats.StatsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsHelper8;
import com.sixtyseven.ui.components.ComponentsInterface;
import com.sixtyseven.ui.components.ComponentsInterface2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.item.ItemStack;
import org.jspecify.annotations.Nullable;

public final class All implements ComponentsInterface {
   private static final float E = 236.0F;
   private static final float m = 44.0F;
   private static final float C = 5.0F;
   private static final float N = 49.0F;
   private static final float F = 18.0F;
   private static final float Z = 62.0F;
   private static final float O = 8.0F;
   private static final float n = 14.0F;
   private static final float B = 256.0F;
   private static final float w = 14.0F;
   private static final float u = 52.0F;
   private final PickersInterface M;
   private final ComponentsInterface2 H;
   private final String x;
   private final List<All.NestedLB> K = new ArrayList<>();
   private final List<All.NestedLB> k = new ArrayList<>();
   private final ComponentsHelper8 c = new ComponentsHelper8();
   private final String[] t = new String[]{"All", "Selected"};
   private final StatsHelper2 s = new StatsHelper2(this.t);
   private final AnimationHelper o = new AnimationHelper(
         0.26F, 0.13F, AnimationInterface.OUT_QUART, AnimationInterface.IN_CUBIC
      )
      .m$4(true);
   private final AnimationHelper2 p = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private final ComponentsHelper2 I = new ComponentsHelper2(24.0F, 14.0F);
   private final ComponentsHelper2 Y = new ComponentsHelper2(24.0F, 14.0F);
   private final ComponentsHelper2 a = new ComponentsHelper2(24.0F, 14.0F);
   private final ComponentsHelper2 l = new ComponentsHelper2(20.0F, 10.0F);
   private All.@Nullable NestedLA S;
   private @Nullable ComponentsHelper4 L;
   private boolean g;
   private boolean R;
   private float W;
   private long q;
   private float e;
   private float z;
   private float r;
   private float Q;
   private float h;
   private float G;
   private float V;
   private float f;
   private int i = 1;
   private float T;
   private float X;
   private float J;
   private float v;
   private float D;
   private float j;
   private float b = -1.0F;
   private float U = -1.0F;
   private float d;
   private boolean A;
   private float y;
   private float P;

   public All(PickersInterface var1, ComponentsInterface2 var2) {
      this.M = var1;
      this.H = var2;
      this.x = var1.title();
      Iterator var4 = var1.cells().iterator();

      while (true) {
         if (var4.hasNext()) {
            PickersInterface2 var5 = (PickersInterface2)var4.next();
            this.K.add(new All.NestedLB(var5));
            if (true) {
               continue;
            }
            break;
         }

         this.c.maxLength = 48;
         this.c.placeholder = var1.searchHint();
         this.c.onChange = var1x -> this.k();
         this.k();
         UiHelper.m$0(UiHelper.EnumLA.EXPAND, 1.0F, 0.9F);
         break;
      }
   }

   private void k() {
      this.k.clear();
      String[] var2 = this.c.text().trim().toLowerCase(Locale.ROOT).split("\\s+");
      boolean var3 = !var2[0].isEmpty();
      boolean var4 = this.s.selected == 1;
      ArrayList var5 = new ArrayList();

      for (All.NestedLB var7 : this.K) {
         if (!var4 || var7.cell.selected()) {
            if (!var3) {
               this.k.add(var7);
            } else {
               int var8 = m$6(k(var7.cell), var2);
               if (var8 > 0) {
                  (var8 == 2 ? this.k : var5).add(var7);
               }
            }
         }
      }

      this.k.addAll(var5);
      this.p.snap(0.0F);
   }

   private static String k(PickersInterface2 var0) {
      String var1 = var0.id();
      int var2 = var1.indexOf(58);
      String var3 = var2 >= 0 && var1.startsWith("minecraft:") ? var1.substring(var2 + 1) : var1;
      return (var0.name() + " " + var0.defaultName() + " " + var3.replace('_', ' ') + " " + var0.keywords())
         .toLowerCase(Locale.ROOT);
   }

   static int m$6(String var0, String[] var1) {
      for (String var6 : var1) {
         if (!var0.contains(var6)) {
            return 0;
         }
      }

      return !var0.startsWith(var1[0]) && !var0.contains(" " + var1[0]) ? 1 : 2;
   }

   private int k_int() {
      int var2 = 0;

      for (All.NestedLB var4 : this.K) {
         if (var4.cell.selected()) {
            var2++;
         }
      }

      return var2;
   }

   private void X(ComponentsHelper4 var1) {
      int var2 = this.K.size();
      int var3 = var2 <= 8 ? 2 : (var2 <= 24 ? 3 : 4);
      float var4 = var3 * 236.0F + (var3 - 1) * 5.0F + 36.0F;
      this.r = Math.min(var4, var1.width - 48.0F);
      this.i = Math.max(1, Math.min(var3, (int)((this.r - 36.0F + 5.0F) / 241.0F)));
      this.f = (this.r - 36.0F - (this.i - 1) * 5.0F) / this.i;
      int var5 = (var2 + this.i - 1) / this.i;
      float var6 = 78.0F + Math.max(4, var5) * 49.0F - 5.0F + 8.0F + 6.0F;
      this.Q = Math.min(var6, Math.min(760.0F, var1.height - 56.0F));
      this.e = Math.round((var1.width - this.r) / 2.0F);
      this.z = Math.round((var1.height - this.Q) / 2.0F);
      this.V = this.e + 18.0F;
      this.h = m$2(var1, this.z + 62.0F);
      this.G = m$2(var1, this.z + this.Q - 8.0F) - this.h;
   }

   static float m$2(ComponentsHelper4 var0, float var1) {
      return Math.round(var1 * var0.base) / var0.base;
   }

   @Override
   public void render(ComponentsHelper4 var1) {
      this.L = var1;
      RenderHelper2 var2 = var1.ui;
      this.q++;
      this.o.m$7(var2.dt);
      float var3 = this.o.m$8();
      float var4 = Math.min(1.0F, this.o.m$5() * 1.6F);
      var2.m$n(var4);
      var2.m$p(0.0F, 0.0F, var1.width, var1.height, 0.0F, -1526266614);
      var2.m$k();
      this.X(var1);
      boolean var5 = this.o.m$5() < 1.0F;
      var2.m$m();
      if (var5) {
         var2.m$3();
         var2.scale(0.965F + 0.035F * var3, var1.width / 2.0F, var1.height / 2.0F);
         var2.m$1a(0.0F, (1.0F - var3) * 6.0F);
      }

      var2.m$n(var4);
      ComponentsHelper7.m$b(var2, this.e, this.z, this.r, this.Q, 14.0F, 3.0F);
      boolean var6 = !this.g && this.S == null;
      this.k(var1, var6);
      this.X(var1, var6);
      if (this.S != null) {
         this.S.render(var1);
         if (this.S.gone()) {
            this.S = null;
         }
      }

      var2.m$k();
      if (var5) {
         var2.m$9();
      }

      var2.m$j();
   }

   private void k(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      float var5 = this.z + 31.0F;
      float var6 = var4.m$15(InterRegular.SEMIBOLD, this.x, this.e + 18.0F, var5, 15.5F, -790792);
      this.j = this.e + this.r - 18.0F - 26.0F;
      boolean var7 = var2 && var1.m$6(this.j, var5 - 13.0F, 26.0F, 26.0F);
      float var8 = this.I.m$0(var7, var4.dt);
      if (var8 > 0.01F) {
         var4.m$p(this.j, var5 - 13.0F, 26.0F, 26.0F, 8.0F, RenderHelper.m$e(-1, 0.08F * var8));
      }

      var4.icon(57778, this.j + 13.0F, var5, 13.0F, RenderHelper.m$6(-9344641, -790792, var8));
      int var9 = this.k_int();
      this.t[1] = var9 > 0 ? "Selected " + var9 : "Selected";
      float var10 = this.s.m$0(var4, 11.5F);
      float var11 = this.j - 10.0F - var10;
      this.s.render(var1, var11, var5 - 15.0F, 0.0F, 30.0F, 11.5F, var2);
      this.J = this.e + 18.0F + var6 + 18.0F;
      this.v = var11 - 10.0F - this.J;
      this.D = var5 - 15.0F;
      var4.m$p(this.J, this.D, this.v, 30.0F, 9.0F, 1107296256);
      var4.m$12(this.J, this.D, this.v, 30.0F, 9.0F, 1.0F, 318767103);
      var4.icon(57681, this.J + 15.0F, var5, 13.0F, -9344641);
      float var12 = this.J + this.v - 5.0F;
      this.b = -1.0F;
      if (!this.c.text().isEmpty()) {
         this.b = var12 - 20.0F;
         boolean var13 = var2 && var1.m$6(this.b, var5 - 10.0F, 20.0F, 20.0F);
         float var14 = this.a.m$0(var13, var4.dt);
         var4.icon(57778, this.b + 10.0F, var5, 11.0F, RenderHelper.m$6(-9344641, -790792, var14));
         if (var13) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }

         var12 = this.b - 2.0F;
      }

      this.U = -1.0F;
      if ((!this.c.text().isBlank() || this.s.selected == 1) && !this.k.isEmpty() && this.X()) {
         this.A = true;

         for (All.NestedLB var19 : this.k) {
            if (!var19.cell.selected()) {
               this.A = false;
               break;
            }
         }

         String var17 = this.A ? "Deselect all" : "Select all";
         this.d = var4.width(InterRegular.MEDIUM, var17, 11.0F) + 16.0F;
         this.U = var12 - this.d;
         boolean var20 = var2 && var1.m$6(this.U, var5 - 11.0F, this.d, 22.0F);
         float var15 = this.Y.m$0(var20, var4.dt);
         var4.m$p(this.U, var5 - 11.0F, this.d, 22.0F, 7.0F, RenderHelper.m$e(-1, 0.05F + 0.06F * var15));
         var4.m$14(
            InterRegular.MEDIUM, var17, this.U + this.d / 2.0F, var5, 11.0F, RenderHelper.m$6(-5791816, -790792, var15)
         );
         if (var20) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }

         var12 = this.U - 4.0F;
      }

      float var18 = this.J + 28.0F;
      this.c
         .render(
            var1,
            InterRegular.REGULAR,
            12.0F,
            var18,
            var5,
            Math.max(10.0F, var12 - var18),
            30.0F,
            this.S == null && !this.g,
            -790792
         );
      boolean var21 = var2 && var1.m$6(this.J, this.D, var12 - this.J, 30.0F);
      if (var21) {
         var1.m$2(StandardCursors.IBEAM);
      }

      if (var7) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }
   }

   private boolean X() {
      for (All.NestedLB var3 : this.k) {
         if (!var3.cell.selectable()) {
            return false;
         }
      }

      return true;
   }

   private void X(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      int var5 = (this.k.size() + this.i - 1) / this.i;
      float var6 = 16.0F + var5 * 49.0F - 5.0F;
      this.T = Math.max(0.0F, var6 - this.G);
      this.p.target = Math.max(0.0F, Math.min(this.T, this.p.target));
      float var7 = Math.max(0.0F, Math.min(this.T, this.p.m$2(var4.dt)));
      this.X = var7;
      var4.m$p(this.e + 1.0F, this.h - 1.0F, this.r - 2.0F, 1.0F, 0.0F, 318767103);
      var1.m$8(this.e + 1.0F, this.h, this.r - 2.0F, this.G);
      if (this.k.isEmpty()) {
         this.b(var1);
      }

      int var8 = Math.max(0, (int)((var7 - 8.0F) / 49.0F)) * this.i;
      int var9 = Math.min(this.k.size(), var8 + this.i * ((int)(this.G / 49.0F) + 2));
      boolean var10 = var2 && !this.R && var1.m$6(this.V, this.h, this.r - 36.0F, this.G);
      int var11 = var8;

      while (true) {
         if (var11 < var9) {
            float var12 = this.V + var11 % this.i * (this.f + 5.0F);
            float var13 = this.h + 8.0F + var11 / this.i * 49.0F - var7;
            if (false) {
               break;
            }

            this.k(var1, this.k.get(var11), var12, var13, var10 && var1.m$6(var12, var13, this.f, 44.0F));
            var11++;
            if (true) {
               continue;
            }
         }

         var1.m$7();
         this.k(var4, var7);
         break;
      }

      if (this.T > 0.5F) {
         float var15 = this.G - 10.0F;
         this.P = Math.max(28.0F, var15 * this.G / var6);
         this.y = this.h + 5.0F + (var15 - this.P) * (var7 / this.T);
         boolean var16 = var2 && var1.m$6(this.e + this.r - 14.0F, this.h, 14.0F, this.G);
         float var17 = this.l.m$0(var16 || this.R, var4.dt);
         float var14 = 3.0F + 1.5F * var17;
         var4.m$p(
            this.e + this.r - 7.0F - var14 / 2.0F,
            this.y,
            var14,
            this.P,
            var14 / 2.0F,
            RenderHelper.m$e(-1, 0.16F + 0.14F * var17)
         );
         if (var16) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }
      }
   }

   private void k(RenderHelper2 var1, float var2) {
      float var3 = 14.0F;
      if (var2 > 1.0F) {
         float var4 = (this.h - this.z) / this.Q;
         int var5 = UiHelper2.m$6(RenderHelper.m$6(-15331043, -15922670, var4), 1.02F);
         var1.m$s(this.e + 1.0F, this.h, this.r - 2.0F, var3, 0.0F, var5, var5 & 16777215);
      }

      if (var2 < this.T - 1.0F) {
         float var7 = this.h + this.G;
         float var8 = (var7 - this.z) / this.Q;
         int var6 = UiHelper2.m$6(RenderHelper.m$6(-15331043, -15922670, var8), 1.02F);
         var1.m$s(this.e + 1.0F, var7 - var3, this.r - 2.0F, var3, 0.0F, var6 & 16777215, var6);
      }
   }

   private void b(ComponentsHelper4 var1) {
      RenderHelper2 var2 = var1.ui;
      float var3 = this.e + this.r / 2.0F;
      float var4 = this.h + this.G / 2.0F;
      boolean var5 = !this.c.text().isBlank();
      var2.m$14(InterRegular.MEDIUM, var5 ? "No matches" : "Nothing selected yet", var3, var4 - 9.0F, 13.0F, -5791816);
      var2.m$14(
         InterRegular.REGULAR,
         var5 ? "Try a shorter search" : "Click something under All to pick it",
         var3,
         var4 + 10.0F,
         11.0F,
         -9344641
      );
   }

   private void k(ComponentsHelper4 var1, All.NestedLB var2, float var3, float var4, boolean var5) {
      RenderHelper2 var7 = var1.ui;
      PickersInterface2 var8 = var2.cell;
      boolean var9 = var8.selected();
      if (var2.seen != this.q - 1L) {
         var2.on.snap(var9 ? 1.0F : 0.0F);
         var2.hover.snap(0.0F);
      }

      var2.seen = this.q;
      boolean var10 = this.S != null && this.S.row == var2 && !this.S.closing;
      float var11 = var2.hover.m$0(var5 || var10, var7.dt);
      float var12 = var2.on.m$0(var9, var7.dt);
      int var13 = 0xFF000000 | var8.color();
      float var14 = var4 + 22.0F;
      var7.m$p(var3, var4, this.f, 44.0F, 10.0F, 167772159);
      if (var12 > 0.01F) {
         int var15 = RenderHelper.m$7(var13) < 0.1F ? RenderHelper.m$6(var13, -1, 0.35F) : var13;
         var7.m$r(
            var3,
            var4,
            this.f,
            44.0F,
            10.0F,
            RenderHelper.m$e(var15, 0.24F * var12),
            RenderHelper.m$e(var15, 0.07F * var12)
         );
         float var16 = 24.0F * var12;
         var7.m$p(var3 + 4.0F, var14 - var16 / 2.0F, 3.0F, var16, 1.5F, var15);
      }

      if (var11 > 0.01F) {
         var7.m$p(var3, var4, this.f, 44.0F, 10.0F, RenderHelper.m$e(-1, 0.06F * var11));
      }

      label79: {
         ItemStack var24 = var8.icon();
         float var25 = var3 + 13.0F + 16.0F;
         if (var24.isEmpty()) {
            var7.m$p(var25 - 13.0F, var14 - 13.0F, 26.0F, 26.0F, 7.0F, 318767103);
            var7.m$14(InterRegular.BOLD, PickersHelper.initials(var8.defaultName()), var25, var14, 10.5F, -9344641);
            if (true) {
               break label79;
            }
         }

         var7.m$f(var24, var25, var14, 32.0F);
      }

      ItemStack var17 = var8.trailIcon();
      boolean var18 = var17.isEmpty() && (var8.tracked() || var9);
      float var19 = var3 + 13.0F + 32.0F + 9.0F;
      float var20 = this.f - (var19 - var3) - (!var17.isEmpty() ? 66.0F : (var18 ? 34.0F : 12.0F));
      int var21 = RenderHelper.m$6(-5791816, -790792, Math.max(var12, var11));
      String var22 = var8.subline();
      if (var22.isEmpty()) {
         var7.m$15(
            InterRegular.MEDIUM, var7.m$7(InterRegular.MEDIUM, var8.name(), 12.0F, var20), var19, var14, 12.0F, var21
         );
      } else {
         var7.m$15(
            InterRegular.MEDIUM,
            var7.m$7(InterRegular.MEDIUM, var8.name(), 12.0F, var20),
            var19,
            var14 - 7.5F,
            12.0F,
            var21
         );
         var7.m$15(
            InterRegular.REGULAR,
            var7.m$7(InterRegular.REGULAR, var22, 10.0F, var20),
            var19,
            var14 + 8.0F,
            10.0F,
            -9344641
         );
      }

      if (!var17.isEmpty()) {
         float var23 = var3 + this.f - 10.0F;
         var7.icon(57417, var23 - 32.0F - 10.0F, var14, 12.0F, RenderHelper.m$6(-11646887, -5791816, var12));
         var7.m$f(var17, var23 - 16.0F, var14, 32.0F);
         if (var12 < 0.99F) {
            var7.m$p(
               var23 - 33.0F, var14 - 17.0F, 34.0F, 34.0F, 6.0F, RenderHelper.m$e(-15396836, 0.62F * (1.0F - var12))
            );
         }
      }

      if (var18) {
         float var26 = var3 + this.f - 12.0F - 14.0F;
         var7.m$p(var26, var14 - 7.0F, 14.0F, 14.0F, 4.5F, RenderHelper.m$3(var13, 0.28F + 0.72F * var12));
         var7.m$12(var26, var14 - 7.0F, 14.0F, 14.0F, 4.5F, 1.0F, RenderHelper.m$e(-1, 0.05F + 0.1F * var12));
      }

      if (var5) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }
   }

   private void k(ComponentsHelper4 var1, All.NestedLB var2, float var3, float var4) {
      All.NestedLA var5 = new All.NestedLA(var2, var3, var4);
      this.S = var5;
      var1.focus = null;
      var5.editor.focus().accept(var1);
      UiHelper.m$0(UiHelper.EnumLA.EXPAND, 1.3F, 0.6F);
   }

   private void k(ComponentsHelper4 var1) {
      if (this.S != null) {
         this.S.close(var1);
      }
   }

   private boolean k_bool() {
      return this.S != null && !this.S.closing;
   }

   private int k_int2(ComponentsHelper4 var1) {
      if (!var1.m$6(this.V, this.h, this.r - 36.0F, this.G)) {
         return -1;
      } else {
         int var2 = (int)((var1.mouseX - this.V) / (this.f + 5.0F));
         int var3 = (int)((var1.mouseY - this.h - 8.0F + this.X) / 49.0F);
         if (var2 >= 0 && var2 < this.i && var3 >= 0 && !(var1.mouseY - this.h - 8.0F + this.X < 0.0F)) {
            float var4 = this.V + var2 * (this.f + 5.0F);
            float var5 = this.h + 8.0F + var3 * 49.0F - this.X;
            if (!var1.m$6(var4, var5, this.f, 44.0F)) {
               return -1;
            } else {
               int var6 = var3 * this.i + var2;
               return var6 < this.k.size() ? var6 : -1;
            }
         } else {
            return -1;
         }
      }
   }

   private float k(int var1) {
      return this.V + var1 % this.i * (this.f + 5.0F);
   }

   private float X(int var1) {
      return this.h + 8.0F + var1 / this.i * 49.0F - this.X;
   }

   @Override
   public boolean mouseClicked(ComponentsHelper4 var1, int var2) {
      if (this.g) {
         return true;
      } else if (this.k_bool()) {
         if (this.S.m$0(var1)) {
            this.S.editor.list().m$j(var1, var2);
            return true;
         } else {
            int var8 = this.k_int2(var1);
            if (var2 == 1 && var8 >= 0) {
               this.S.editor.list().m$5();
               this.k(var1, this.k.get(var8), this.k(var8), this.X(var8));
               if (true) {
                  return true;
               }
            }

            this.k(var1);
            return true;
         }
      } else {
         float var4 = this.z + 31.0F;
         if (var2 == 0) {
            if (var1.m$6(this.j, var4 - 13.0F, 26.0F, 26.0F)) {
               this.X_void();
               return true;
            }

            if (this.b >= 0.0F && var1.m$6(this.b, var4 - 10.0F, 20.0F, 20.0F)) {
               this.c.m$9("");
               this.k();
               UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.25F, 0.6F);
               return true;
            }

            if (this.U >= 0.0F && var1.m$6(this.U, var4 - 11.0F, this.d, 22.0F)) {
               this.b();
               return true;
            }

            if (var1.m$6(this.J, this.D, this.v, 30.0F)) {
               this.c.m$4(var1.mouseX, ComponentsHelper4.m$b());
               return true;
            }

            int var5 = this.s.click(var1);
            if (var5 >= 0) {
               this.k();
               UiHelper.m$0(UiHelper.EnumLA.TAB, 1.2F, 0.7F);
               return true;
            }

            if (var5 == -2) {
               return true;
            }

            if (this.T > 0.5F && var1.m$6(this.e + this.r - 14.0F, this.h, 14.0F, this.G)) {
               this.R = true;
               boolean var10 = var1.mouseY >= this.y && var1.mouseY <= this.y + this.P;
               this.W = var10 ? var1.mouseY - this.y : this.P / 2.0F;
               this.l(var1);
               return true;
            }
         }

         int var9 = this.k_int2(var1);
         if (var9 < 0) {
            if (!var1.m$6(this.e, this.z, this.r, this.Q)) {
               this.X_void();
            }

            return true;
         } else {
            All.NestedLB var6 = this.k.get(var9);
            if (var2 != 1 && (var2 != 0 || !this.k(var1, var6, var9) && var6.cell.selectable())) {
               if (var2 == 0) {
                  boolean var7 = !var6.cell.selected();
                  var6.cell.select(var7);
                  Imported.m$d();
                  UiHelper.m$0(var7 ? UiHelper.EnumLA.TOGGLE_ON : UiHelper.EnumLA.TOGGLE_OFF, 1.12F, 0.8F);
               }
            } else {
               this.k(var1, var6, this.k(var9), this.X(var9));
            }

            return true;
         }
      }
   }

   private boolean k(ComponentsHelper4 var1, All.NestedLB var2, int var3) {
      float var4 = this.k(var3) + this.f - 10.0F;
      float var5 = this.X(var3) + 22.0F;
      return !var2.cell.trailIcon().isEmpty()
         ? var1.m$6(var4 - 32.0F - 18.0F, var5 - 18.0F, 50.0F, 36.0F)
         : (var2.cell.tracked() || var2.cell.selected())
            && var1.m$6(var4 - 2.0F - 14.0F - 3.0F, var5 - 7.0F - 3.0F, 20.0F, 20.0F);
   }

   private void b() {
      ArrayList var2 = new ArrayList(this.k.size());
      Iterator var3 = this.k.iterator();

      while (true) {
         if (var3.hasNext()) {
            All.NestedLB var4 = (All.NestedLB)var3.next();
            var2.add(var4.cell);
            if (true) {
               continue;
            }
            break;
         }

         this.M.selectAll(var2, !this.A);
         Imported.m$d();
         break;
      }

      UiHelper.m$0(this.A ? UiHelper.EnumLA.TOGGLE_OFF : UiHelper.EnumLA.TOGGLE_ON, 1.0F, 0.8F);
   }

   private void l(ComponentsHelper4 var1) {
      float var2 = this.G - 10.0F - this.P;
      if (var2 > 0.0F) {
         float var3 = (var1.mouseY - this.h - 5.0F - this.W) / var2;
         this.p.snap(Math.max(0.0F, Math.min(1.0F, var3)) * this.T);
      }
   }

   @Override
   public void mouseDragged(ComponentsHelper4 var1) {
      if (this.k_bool()) {
         this.S.editor.list().m$k(var1);
      } else if (this.R) {
         this.l(var1);
      } else {
         this.c.m$5(var1.mouseX);
      }
   }

   @Override
   public void mouseReleased() {
      this.R = false;
      this.c.m$6();
      if (this.S != null && this.L != null) {
         this.S.editor.list().m$l(this.L, 0);
      }
   }

   @Override
   public boolean mouseScrolled(ComponentsHelper4 var1, double var2) {
      if (this.k_bool()) {
         if (this.S.m$0(var1)) {
            if (!this.S.editor.list().m$m(var1, var2)) {
               this.S.inner = Math.max(0.0F, Math.min(this.S.innerMax, this.S.inner - (float)var2 * 36.0F));
            }

            return true;
         }

         this.k(var1);
      }

      this.p.m$0(Math.max(0.0F, Math.min(this.T, this.p.target - (float)var2 * 49.0F * 2.0F)));
      return true;
   }

   @Override
   public boolean keyPressed(int var1, int var2) {
      if (this.g) {
         return true;
      } else {
         ComponentsHelper4 var4 = this.L;
         if (this.k_bool() && var4 != null) {
            if (var1 == 256) {
               this.k(var4);
            } else if (var4.focus instanceof ComponentsHelper var5) {
               boolean var7 = var5 == this.S.editor.first();
               var5.m$f(var4, var1, var2);
               if (var7 && (var1 == 257 || var1 == 335)) {
                  this.k(var4);
               }
            }

            return true;
         } else if (var1 == 256) {
            if (this.c.text().isEmpty()) {
               this.X_void();
            } else {
               this.c.m$9("");
               this.k();
            }

            return true;
         } else {
            this.c.m$3(var1, var2);
            return true;
         }
      }
   }

   @Override
   public boolean charTyped(int var1) {
      if (this.g) {
         return true;
      } else {
         ComponentsHelper4 var2 = this.L;
         if (this.k_bool()) {
            if (var2 != null && var2.focus instanceof ComponentsHelper var3) {
               var3.m$2(var2, var1);
            }

            return true;
         } else {
            this.c.m$0(var1);
            return true;
         }
      }
   }

   private void X_void() {
      if (!this.g) {
         this.g = true;
         this.o.m$4(false);
         if (this.L != null) {
            this.k(this.L);
         }

         UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.0F, 0.8F);
      }
   }

   @Override
   public boolean finished() {
      return this.g && this.o.m$2();
   }

   @Override
   public boolean closing() {
      return this.g;
   }

   @Override
   public void dispose() {
      if (this.L != null) {
         if (this.L.focus instanceof ComponentsHelper) {
            this.L.focus = null;
         }

         if (this.L.dragging instanceof ComponentsHelper) {
            this.L.dragging = null;
         }
      }
   }

   public int m$9() {
      return this.k.size();
   }

   public float @Nullable [] m$7(String var1) {
      for (int var3 = 0; var3 < this.k.size(); var3++) {
         if (this.k.get(var3).cell.id().equals(var1)) {
            float var4 = this.X(var3) + 22.0F;
            return !(var4 < this.h) && !(var4 > this.h + this.G)
               ? new float[]{this.k(var3) + this.f * 0.45F, var4}
               : null;
         }
      }

      return null;
   }

   public float @Nullable [] m$a(String var1) {
      float[] var2 = this.m$7(var1);
      return var2 == null ? null : new float[]{var2[0] - this.f * 0.45F + this.f - 12.0F - 7.0F, var2[1]};
   }

   public float[] m$b() {
      return new float[]{this.e + this.r - 7.0F, this.y + this.P / 2.0F};
   }

   public float[] m$c() {
      return new float[]{this.e + this.r - 7.0F, this.h + this.G - 2.0F};
   }

   public float[] m$8(ComponentsHelper4 var1) {
      float var2 = this.s.m$0(var1.ui, 11.5F);
      return new float[]{this.j - 10.0F - var2 * 0.3F, this.z + 31.0F};
   }

   public float[] m$0(ComponentsHelper4 var1) {
      float var2 = this.s.m$0(var1.ui, 11.5F);
      return new float[]{this.j - 10.0F - var2 + 18.0F, this.z + 31.0F};
   }

   public float @Nullable [] m$1() {
      return this.U < 0.0F ? null : new float[]{this.U + this.d / 2.0F, this.z + 31.0F};
   }

   public boolean m$4() {
      return this.k_bool();
   }

   public float @Nullable [] m$3() {
      return this.k_bool() ? new float[]{this.S.px, this.S.py, 256.0F, this.S.ph} : null;
   }

   public @Nullable List<ComponentsHelper> m$5() {
      return this.k_bool() ? this.S.editor.list().m$y() : null;
   }

   private final class NestedLA {
      final All.NestedLB row;
      final float anchorX;
      final float anchorY;
      final PickersListRecord editor;
      final AnimationHelper in = new AnimationHelper(
            0.17F, 0.1F, AnimationInterface.OUT_CUBIC, AnimationInterface.IN_CUBIC
         )
         .m$4(true);
      boolean closing;
      float px;
      float py;
      float ph;
      float listY;
      float listH;
      float inner;
      float innerMax;

      NestedLA(All.NestedLB var2, float var3, float var4) {
         this.row = var2;
         this.anchorX = var3;
         this.anchorY = var4;
         this.editor = var2.cell.editor(All.this.H);
      }

      boolean gone() {
         return this.closing && this.in.m$2();
      }

      void close(ComponentsHelper4 var1) {
         if (!this.closing) {
            this.closing = true;
            this.in.m$4(false);
            this.editor.list().m$5();
            if (var1.focus instanceof ComponentsHelper) {
               var1.focus = null;
            }

            if (var1.dragging instanceof ComponentsHelper) {
               var1.dragging = null;
            }

            UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.25F, 0.5F);
         }
      }

      boolean m$0(ComponentsHelper4 var1) {
         return var1.m$6(this.px, this.py, 256.0F, this.ph);
      }

      void render(ComponentsHelper4 var1) {
         RenderHelper2 var4 = var1.ui;
         this.in.m$7(var4.dt);
         float var5 = this.in.m$8();
         float var6 = 228.0F;
         float var7 = 52.0F + this.editor.list().height(var6) + 10.0F;
         this.ph = Math.min(var7, var1.height - 24.0F);
         this.innerMax = var7 - this.ph;
         this.inner = Math.max(0.0F, Math.min(this.innerMax, this.inner));
         float var8 = this.anchorX + All.this.f;
         float var9 = var8 + 8.0F;
         this.px = var9 + 256.0F <= var1.width - 12.0F ? var9 : Math.max(12.0F, this.anchorX - 256.0F - 8.0F);
         this.py = Math.max(12.0F, Math.min(var1.height - this.ph - 12.0F, this.anchorY - 14.0F));
         boolean var10 = this.in.m$5() < 1.0F;
         var4.m$m();
         if (var10) {
            var4.m$3();
            var4.scale(0.97F + 0.03F * var5, this.px < this.anchorX ? this.px + 256.0F : this.px, this.anchorY + 22.0F);
         }

         PickersInterface2 var11;
         float var12;
         float var14;
         label56: {
            var4.m$n(var5);
            var4.m$y(this.px, this.py + 12.0F, 256.0F, this.ph, 12.0F, 24.0F, -1728053248);
            var4.m$y(this.px, this.py + 2.0F, 256.0F, this.ph, 12.0F, 5.0F, 1493172224);
            var4.m$s(this.px, this.py, 256.0F, this.ph, 12.0F, -14870745, -15922670);
            var4.m$13(this.px + 0.5F, this.py + 0.5F, 255.0F, this.ph - 1.0F, 11.5F, 1.0F, 956301311, 234881023);
            var11 = this.row.cell;
            var12 = this.py + 26.0F;
            ItemStack var13 = var11.icon();
            var14 = this.px + 14.0F + 16.0F;
            if (var13.isEmpty()) {
               var4.m$p(var14 - 13.0F, var12 - 13.0F, 26.0F, 26.0F, 7.0F, 318767103);
               var4.m$14(InterRegular.BOLD, PickersHelper.initials(var11.defaultName()), var14, var12, 10.5F, -9344641);
               if (true) {
                  break label56;
               }

               int var3 = 0;
               Keybind.r = ++var3;
            }

            var4.m$f(var13, var14, var12, 32.0F);
         }

         float var15 = var14 + 16.0F + 9.0F;
         float var16 = this.px + 256.0F - 14.0F - var15;
         String var17 = var11.id().indexOf(58) >= 0 ? var11.id() : "";
         if (var17.isEmpty()) {
            var4.m$15(
               InterRegular.SEMIBOLD,
               var4.m$7(InterRegular.SEMIBOLD, var11.name(), 13.0F, var16),
               var15,
               var12,
               13.0F,
               -790792
            );
         } else {
            var4.m$15(
               InterRegular.SEMIBOLD,
               var4.m$7(InterRegular.SEMIBOLD, var11.name(), 13.0F, var16),
               var15,
               var12 - 7.5F,
               13.0F,
               -790792
            );
            var4.m$15(
               InterRegular.REGULAR,
               var4.m$7(InterRegular.REGULAR, var17, 10.0F, var16),
               var15,
               var12 + 8.5F,
               10.0F,
               -9344641
            );
         }

         var4.m$p(this.px + 1.0F, this.py + 52.0F - 1.0F, 254.0F, 1.0F, 0.0F, 318767103);
         this.listY = this.py + 52.0F;
         this.listH = this.ph - 52.0F - 2.0F;
         var1.m$8(this.px + 2.0F, this.listY, 252.0F, this.listH);
         this.editor
            .list()
            .render(
               var1, this.px + 14.0F, this.listY + 6.0F - this.inner, var6, !this.closing && !var10 && this.m$0(var1)
            );
         var1.m$7();
         var4.m$k();
         if (var10) {
            var4.m$9();
         }

         var4.m$j();
      }
   }

   private static final class NestedLB {
      final PickersInterface2 cell;
      final ComponentsHelper2 hover = new ComponentsHelper2(24.0F, 12.0F);
      final ComponentsHelper2 on = new ComponentsHelper2(16.0F, 16.0F);
      long seen = -1L;

      NestedLB(PickersInterface2 var1) {
         this.cell = var1;
      }
   }
}
