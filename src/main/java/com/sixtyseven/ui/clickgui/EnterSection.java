package com.sixtyseven.ui.clickgui;

import com.sixtyseven.animation.AnimationHelper;
import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.config.Pink;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper6;
import com.sixtyseven.ui.components.ComponentsHelper9;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class EnterSection {
   public static final float W = 214.0F;
   public static final float HEADER = 40.0F;
   private static final float f = 12.0F;
   public static final float GAP = 14.0F;
   public final ModuleCategory category;
   private final ClickguiInterface q;
   private final List<ClickguiHelper> r = new ArrayList<>();
   private final Map<ClickguiHelper, ComponentsHelper2> u = new IdentityHashMap<>();
   public float x;
   public float y;
   private final AnimationHelper o = new AnimationHelper(
      0.38F, 0.3F, AnimationInterface.OUT_QUART, AnimationInterface.OUT_CUBIC
   );
   private final AnimationHelper2 X = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private final ComponentsHelper2 I = new ComponentsHelper2(16.0F, 10.0F);
   private final ComponentsHelper2 L = new ComponentsHelper2();
   private final ComponentsHelper2 E = new ComponentsHelper2();
   private final ComponentsHelper2 n = new ComponentsHelper2(20.0F, 6.0F);
   private final ComponentsHelper2 h = new ComponentsHelper2(10.0F, 10.0F);
   private float a;
   private boolean A;
   private boolean B;
   private float t;
   private float s;
   private float l;
   private float k;
   private float m;
   private float D;
   private String F = "";
   private ClickguiHelper w;
   private boolean b;
   public float guideX = Float.NaN;
   public float guideY = Float.NaN;
   public float guideXFrom;
   public float guideXTo;
   public float guideYFrom;
   public float guideYTo;
   private float O = Float.NaN;
   private float K = Float.NaN;

   public EnterSection(ModuleCategory var1, ClickguiInterface var2) {
      this.category = var1;
      this.q = var2;

      for (Keybind var5 : var2.modules(var1)) {
         ClickguiHelper var6 = new ClickguiHelper(var5, var2);
         this.r.add(var6);
         this.u.put(var6, new ComponentsHelper2(1.0F, 12.0F, 14.0F));
         if (false) {
            break;
         }
      }

      Pink.NestedLA var7 = Pink.m$0().m$3(var1.name());
      this.b = this.k();
      this.o.m$3(!var7.collapsed && !this.b);
   }

   private boolean k() {
      return this.category == ModuleCategory.ANTI_CHEAT_OFF && !this.q.antiCheatOpen();
   }

   private void k_void() {
      if (!this.r.isEmpty()) {
         this.q
            .openModal(
               ComponentsHelper6.confirm(
                  this.category.label,
                  "Are you sure you want to enter this section? Every module in here is highly detectable. Only use them on a server with protection switched off.",
                  "Enter section",
                  57611,
                  this.q::openAntiCheat
               )
            );
      }
   }

   public List<ClickguiHelper> m$a() {
      return this.r;
   }

   public boolean m$2() {
      return this.B;
   }

   public void m$c(String var1) {
      this.F = var1;
      Iterator var3 = this.r.iterator();

      while (true) {
         if (var3.hasNext()) {
            ClickguiHelper var4 = (ClickguiHelper)var3.next();
            var4.m$t(var1);
            if (true) {
               continue;
            }
            break;
         }

         if (!var1.isEmpty() && !this.o.m$1() && this.m$5() > 0 && !this.k()) {
            this.o.m$4(true);
         }
         break;
      }
   }

   public int m$5() {
      if (this.k()) {
         return 0;
      } else {
         int var2 = 0;

         for (ClickguiHelper var4 : this.r) {
            if (var4.m$i(this.F)) {
               var2++;
            }
         }

         return var2;
      }
   }

   public ClickguiHelper m$4() {
      if (this.k()) {
         return null;
      } else {
         for (ClickguiHelper var3 : this.r) {
            if (var3.m$i(this.F)) {
               return var3;
            }
         }

         return null;
      }
   }

   public float height() {
      return 41.0F + this.m * this.o.m$8();
   }

   public boolean m$0(ComponentsHelper4 var1) {
      return var1.m$6(this.x, this.y, 214.0F, this.height());
   }

   public void m$d() {
      if (this.k()) {
         this.k_void();
      } else {
         boolean var1 = !this.o.m$1();
         this.o.m$4(var1);
         Pink.m$0().m$3(this.category.name()).collapsed = !var1;
         UiHelper.m$0(var1 ? UiHelper.EnumLA.EXPAND : UiHelper.EnumLA.COLLAPSE);
      }
   }

   public void m$b(boolean var1) {
      if (!this.k()) {
         if (this.o.m$1() == var1) {
            this.o.m$4(!var1);
            Pink.m$0().m$3(this.category.name()).collapsed = var1;
         }
      }
   }

   public void render(ComponentsHelper4 var1, boolean var2, float var3) {
      RenderHelper2 var6 = var1.ui;
      float var7 = var6.dt;
      boolean var8 = this.k();
      if (this.b && !var8) {
         this.o.m$4(!Pink.m$0().m$3(this.category.name()).collapsed);
      }

      this.b = var8;
      this.o.m$7(var7);
      float var9 = this.I.m$0(this.B, var7);
      float var10 = this.o.m$8();
      int var11 = this.m$5();
      float var12 = this.h.m$0(!this.F.isEmpty() && var11 == 0, var7);
      float var13 = 202.0F;
      float var14 = 12.0F;

      for (ClickguiHelper var16 : this.r) {
         float var17 = this.u.get(var16).m$0(var16.m$i(this.F), var7);
         var14 += var16.height(var13) * var17;
      }

      this.D = var14;
      float var38 = this.y + 40.0F + 1.0F;
      float var39 = Math.max(80.0F, var3 - var38);
      this.m = Math.min(var14, var39);
      float var40 = Math.max(0.0F, var14 - this.m);
      if (this.w != null) {
         float var18 = this.k(this.w);
         float var19 = var18 + this.w.height(var13);
         if (var19 - this.X.target > this.m - 6.0F) {
            this.X.m$0(Math.min(var18 - 6.0F, var19 - this.m + 6.0F));
         }

         if (!this.w.m$1()) {
            this.w = null;
         }
      }

      this.X.target = Math.max(0.0F, Math.min(var40, this.X.target));
      float var41 = Math.max(0.0F, Math.min(var40, this.X.m$2(var7)));
      float var42 = this.height();
      var6.m$n(1.0F - 0.6F * var12);
      float var20 = 1.0F + 0.6F * var9;
      var6.m$y(
         this.x,
         this.y + 4.0F * var20,
         214.0F,
         var42,
         12.0F,
         14.0F * var20,
         RenderHelper.m$e(-16777216, 0.35F + 0.12F * var9)
      );
      float var21 = var42 - 40.0F;
      if (var21 > 0.5F) {
         var6.m$s(
            this.x,
            this.y + 40.0F,
            214.0F,
            var21,
            0.0F,
            0.0F,
            12.0F,
            12.0F,
            UiHelper2.m$6(-15331043, 0.95F),
            UiHelper2.m$6(-15922670, 0.95F)
         );
      }

      float var22 = 12.0F * (1.0F - Math.max(0.0F, Math.min(1.0F, var21 / 12.0F)));
      boolean var23 = var2 && var1.m$6(this.x, this.y, 214.0F, 40.0F);
      float var24 = this.L.m$0(var23 && !this.B, var7);
      var6.m$s(
         this.x,
         this.y,
         214.0F,
         40.0F,
         12.0F,
         12.0F,
         var22,
         var22,
         UiHelper2.m$6(-14870745, 1.03F),
         UiHelper2.m$6(-15462628, 1.03F)
      );
      if (var24 > 0.01F) {
         var6.m$s(
            this.x,
            this.y,
            214.0F,
            40.0F,
            12.0F,
            12.0F,
            var22,
            var22,
            UiHelper2.accent(0.08F * var24),
            UiHelper2.accent(0.025F * var24)
         );
      }

      if (var9 > 0.01F) {
         var6.m$12(this.x, this.y, 214.0F, var42, 12.0F, 1.0F, UiHelper2.accent(0.3F * var9));
      }

      if (var10 > 0.01F) {
         var6.m$n(var10);
         var6.m$r(
            this.x + 1.0F, this.y + 40.0F - 1.5F, 212.0F, 1.5F, 0.75F, UiHelper2.accent(0.85F), UiHelper2.m$0(0.5F)
         );
         var6.m$k();
      }

      var6.icon(this.category.icon, this.x + 20.0F, this.y + 20.0F, 16.0F, UiHelper2.m$0());
      var6.m$15(InterRegular.SEMIBOLD, this.category.label, this.x + 36.0F, this.y + 20.0F, 15.0F, -790792);
      float var25 = this.x + 214.0F - 12.0F - 18.0F;
      boolean var26 = var23 && var1.m$6(var25 - 2.0F, this.y + 9.0F, 22.0F, 22.0F);
      float var27 = this.E.m$0(var26, var7);
      if (var27 > 0.01F) {
         var6.m$p(var25, this.y + 11.0F, 18.0F, 18.0F, 6.0F, RenderHelper.m$e(-1, 0.07F * var27));
      }

      if (var8) {
         var6.icon(
            57611,
            var25 + 9.0F,
            this.y + 20.0F,
            12.0F,
            RenderHelper.m$6(-9344641, UiHelper2.m$0(), Math.max(var24 * 0.6F, var27))
         );
      } else {
         var6.icon(
            57453,
            var25 + 9.0F,
            this.y + 20.0F,
            13.0F,
            RenderHelper.m$6(-9344641, UiHelper2.m$0(), Math.max(var24 * 0.6F, var27)),
            (float)((-Math.PI / 2) * (1.0F - var10))
         );
      }

      if (var23) {
         var1.m$2(this.B ? StandardCursors.RESIZE_ALL : StandardCursors.POINTING_HAND);
      }

      if (this.B) {
         var1.m$2(StandardCursors.RESIZE_ALL);
      }

      float var28 = this.m * var10;
      if (var28 > 0.5F) {
         var1.m$8(this.x + 1.0F, var38, 212.0F, var28);
         boolean var29 = var2 && !this.B && var10 > 0.98F;
         float var30 = var38 + 6.0F - var41;

         for (ClickguiHelper var32 : this.r) {
            float var33 = this.u.get(var32).value;
            if (!(var33 <= 0.005F)) {
               float var34;
               var34 = var32.height(var13);
               label129:
               if (var30 + var34 * var33 >= var38 - 4.0F && var30 <= var38 + var28 + 4.0F) {
                  if (var33 < 0.999F) {
                     var1.m$8(this.x + 1.0F, var30, 212.0F, var34 * var33);
                     var6.m$n(var33);
                     var32.render(var1, this.x + 6.0F, var30, var13, false);
                     var6.m$k();
                     var1.m$7();
                     if (true) {
                        break label129;
                     }
                  }

                  var32.render(var1, this.x + 6.0F, var30, var13, var29);
               } else {
                  var32.x = this.x + 6.0F;
                  var32.y = var30;
                  var32.w = var13;
                  var32.h = var34;
               }

               var30 += var34 * var33;
            }
         }

         var1.m$7();
         if (var40 > 0.5F) {
            int var43 = UiHelper2.m$6(-15331043, 0.95F);
            int var44 = UiHelper2.m$6(-15922670, 0.95F);
            if (var41 > 1.0F) {
               var6.m$s(this.x + 1.0F, var38, 212.0F, 18.0F, 0.0F, var43, var43 & 16777215);
            }

            if (var41 < var40 - 1.0F) {
               var6.m$s(
                  this.x + 1.0F,
                  var38 + var28 - 18.0F,
                  212.0F,
                  18.0F,
                  0.0F,
                  0.0F,
                  12.0F,
                  12.0F,
                  var44 & 16777215,
                  var44
               );
            }

            boolean var45 = var2 && var1.m$6(this.x, var38, 214.0F, var28);
            this.a = Math.max(0.0F, this.a - var7);
            float var46 = this.n.m$0(this.a > 0.0F || var45 && var1.mouseX > this.x + 214.0F - 16.0F, var7);
            if (var46 > 0.01F) {
               float var35 = var28 - 8.0F;
               float var36 = Math.max(24.0F, var35 * this.m / var14);
               float var37 = var38 + 4.0F + (var35 - var36) * (var41 / var40);
               var6.m$p(this.x + 214.0F - 6.0F, var37, 3.0F, var36, 1.5F, RenderHelper.m$e(-1, 0.22F * var46));
            }
         }
      }

      var6.m$k();
   }

   private float k(ClickguiHelper var1) {
      float var3 = 202.0F;
      float var4 = 6.0F;

      for (ClickguiHelper var6 : this.r) {
         if (var6 == var1) {
            return var4;
         }

         var4 += var6.height(var3) * this.u.get(var6).value;
      }

      return var4;
   }

   public boolean m$6(ComponentsHelper4 var1, int var2) {
      if (!this.m$0(var1)) {
         return false;
      } else if (var1.m$6(this.x, this.y, 214.0F, 40.0F)) {
         if (var2 == 0) {
            this.A = true;
            this.t = var1.mouseX;
            this.s = var1.mouseY;
            this.l = var1.mouseX - this.x;
            this.k = var1.mouseY - this.y;
            if (true) {
               return true;
            }
         }

         if (var2 == 1) {
            this.k(var1);
         }

         return true;
      } else {
         if (this.o.m$1()) {
            for (ClickguiHelper var5 : this.r) {
               if (this.u.get(var5).value > 0.9F && var5.m$j(var1, var2)) {
                  if (var5.m$9()) {
                     this.w = var5;
                  }

                  return true;
               }
            }
         }

         return true;
      }
   }

   private void k(ComponentsHelper4 var1) {
      if (this.k()) {
         this.k_void();
      } else {
         boolean var2 = this.o.m$1();
         ArrayList var3 = new ArrayList();
         var3.add(
            new ComponentsHelper9.IconData(
               var2 ? '\ue070' : '\ue06d', var2 ? "Collapse" : "Expand", "Click", false, this::m$d
            )
         );
         var3.add(new ComponentsHelper9.IconData(57664, "Enable all", null, false, () -> {
            for (ClickguiHelper var3x : this.r) {
               var3x.module.m$5w(true);
            }

            UiHelper.m$0(UiHelper.EnumLA.TOGGLE_ON);
         }));
         var3.add(new ComponentsHelper9.IconData(57476, "Disable all", null, false, () -> {
            Iterator var2x = this.r.iterator();

            while (true) {
               if (var2x.hasNext()) {
                  ClickguiHelper var3x = (ClickguiHelper)var2x.next();
                  var3x.module.m$5w(false);
                  if (true) {
                     continue;
                  }
                  break;
               }

               UiHelper.m$0(UiHelper.EnumLA.TOGGLE_OFF);
               break;
            }
         }));
         var3.add(new ComponentsHelper9.IconData(57606, "Close all settings", null, false, () -> {
            for (ClickguiHelper var3x : this.r) {
               var3x.m$s(false, false);
               if (false) {
                  break;
               }
            }
         }));
         var3.add(ComponentsHelper9.IconData.SEPARATOR);
         var3.add(
            new ComponentsHelper9.IconData(57672, "Reset " + this.category.label + " modules", null, true, () -> {
               for (ClickguiHelper var3x : this.r) {
                  var3x.module.m$5d();
                  if (false) {
                     break;
                  }
               }
            })
         );
         this.q.openMenu(new ComponentsHelper9(var1.mouseX, var1.mouseY + 6.0F, false, var3));
      }
   }

   public void m$7(ComponentsHelper4 var1, float var2, float var3, List<EnterSection> var4) {
      if (this.A && !this.B && Math.hypot(var1.mouseX - this.t, var1.mouseY - this.s) > 3.0) {
         this.B = true;
         this.q.tooltip().m$0();
         UiHelper.m$0(UiHelper.EnumLA.PICKUP);
      }

      if (this.B) {
         float var20 = var1.mouseX - this.l;
         float var21 = var1.mouseY - this.k;
         this.guideX = Float.NaN;
         this.guideY = Float.NaN;
         if (!ComponentsHelper4.m$b()) {
            float var8 = 8.0F;
            float var9 = 8.0F;
            float var10 = var20;
            float var11 = var21;

            for (EnterSection var13 : var4) {
               if (var13 != this) {
                  float[][] var14 = new float[][]{
                     {var13.x, var13.x, 0.05F},
                     {var13.x + 214.0F + 14.0F, var13.x + 214.0F + 7.0F, 0.0F},
                     {var13.x - 214.0F - 14.0F, var13.x - 7.0F, 0.0F}
                  };

                  for (float[] var18 : var14) {
                     float var19 = Math.abs(var18[0] - var20) - var18[2];
                     if (var19 < var8) {
                        var8 = var19;
                        var10 = var18[0];
                        this.guideX = var18[1];
                     }
                  }

                  if (Math.abs(var13.y - var21) < var9) {
                     var9 = Math.abs(var13.y - var21);
                     var11 = var13.y;
                     this.guideY = var13.y;
                  }
               }
            }

            var20 = var10;
            var21 = var11;
            boolean var22 = !Float.isNaN(this.guideX) && this.guideX != this.O
               || !Float.isNaN(this.guideY) && this.guideY != this.K;
            if (var22) {
               UiHelper.m$0(UiHelper.EnumLA.SNAP);
            }
         }

         this.O = this.guideX;
         this.K = this.guideY;
         this.x = Math.max(-154.0F, Math.min(var2 - 60.0F, var20));
         this.y = Math.max(0.0F, Math.min(var3 - 40.0F, var21));
         if (this.x != var20) {
            this.guideX = Float.NaN;
         }

         if (this.y != var21) {
            this.guideY = Float.NaN;
         }

         this.k(var4);
      } else {
         for (ClickguiHelper var7 : this.r) {
            var7.m$k(var1);
            if (false) {
               break;
            }
         }
      }
   }

   private void k(List<EnterSection> var1) {
      this.guideXFrom = this.y;
      this.guideXTo = this.y + this.height();
      this.guideYFrom = this.x;
      this.guideYTo = this.x + 214.0F;

      for (EnterSection var4 : var1) {
         if (var4 != this) {
            if (!Float.isNaN(this.guideX)
               && (k(var4.x, this.guideX) || k(var4.x - 7.0F, this.guideX) || k(var4.x + 214.0F + 7.0F, this.guideX))) {
               this.guideXFrom = Math.min(this.guideXFrom, var4.y);
               this.guideXTo = Math.max(this.guideXTo, var4.y + var4.height());
            }

            if (!Float.isNaN(this.guideY) && k(var4.y, this.guideY)) {
               this.guideYFrom = Math.min(this.guideYFrom, var4.x);
               this.guideYTo = Math.max(this.guideYTo, var4.x + 214.0F);
            }
         }
      }
   }

   private static boolean k(float var0, float var1) {
      return Math.abs(var0 - var1) < 0.5F;
   }

   public void m$8(ComponentsHelper4 var1, int var2) {
      label27: {
         if (this.B) {
            this.B = false;
            this.guideX = Float.NaN;
            this.guideY = Float.NaN;
            this.O = Float.NaN;
            this.K = Float.NaN;
            UiHelper.m$0(UiHelper.EnumLA.DROP);
            Pink.NestedLA var4 = Pink.m$0().m$3(this.category.name());
            var4.x = this.x;
            var4.y = this.y;
            Pink.m$1();
            if (true) {
               break label27;
            }
         }

         if (this.A && var2 == 0 && var1.m$6(this.x, this.y, 214.0F, 40.0F)) {
            this.m$d();
         }
      }

      this.A = false;

      for (ClickguiHelper var5 : this.r) {
         var5.m$l(var1, var2);
         if (false) {
            break;
         }
      }
   }

   public boolean m$9(ComponentsHelper4 var1, double var2) {
      if (!this.m$0(var1)) {
         return false;
      } else {
         float var5 = Math.max(0.0F, this.D - this.m);
         if (var5 <= 0.0F || ComponentsHelper4.m$1()) {
            for (ClickguiHelper var7 : this.r) {
               if (this.u.get(var7).value > 0.9F && var7.m$m(var1, var2)) {
                  return true;
               }
            }
         }

         if (var5 > 0.0F) {
            this.X.m$0(Math.max(0.0F, Math.min(var5, this.X.target - (float)var2 * 46.0F)));
            this.a = 0.8F;
            this.q.tooltip().m$0();
         }

         return true;
      }
   }

   public void m$1() {
      for (ClickguiHelper var3 : this.r) {
         var3.m$6();
         if (false) {
            break;
         }
      }
   }

   public boolean m$3() {
      for (ClickguiHelper var3 : this.r) {
         if (var3.m$8()) {
            return true;
         }
      }

      return false;
   }
}
