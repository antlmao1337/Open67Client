package com.sixtyseven.ui.clickgui.pages;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.skins.SkinsHelper2;
import com.sixtyseven.skins.SkinsHelper3;
import com.sixtyseven.skins.SkinsHelper5;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper3;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsInterface2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.cursor.StandardCursors;
import org.jspecify.annotations.Nullable;

public final class Wardrobe extends ClickguiHelper2<ComponentsInterface2> {
   private static final float m = 288.0F;
   private static final float A = 26.0F;
   private static final float z = 150.0F;
   private static final float P = 10.0F;
   private static final int D = 4;
   private static final String y = "";
   private static final String[] r = new String[]{"All", "Brainrot", "People", "Characters"};
   private static final SkinsHelper5.EnumLA[] K = new SkinsHelper5.EnumLA[]{
      SkinsHelper5.EnumLA.IDLE,
      SkinsHelper5.EnumLA.WALK,
      SkinsHelper5.EnumLA.RUN,
      SkinsHelper5.EnumLA.SNEAK,
      SkinsHelper5.EnumLA.JUMP,
      SkinsHelper5.EnumLA.SHOW_OFF
   };
   private static final String[] O = new String[]{"Idle", "Walk", "Run", "Sneak", "Jump", "Show off"};
   private static final float f = 20.0F;
   private final SkinsHelper5 E = SkinsHelper5.m$0();
   private final SkinsHelper5 c = SkinsHelper5.m$1();
   private final Map<String, ComponentsHelper2> kA = new HashMap<>();
   private final Map<String, ComponentsHelper2> u = new HashMap<>();
   private final Map<String, Float> F = new HashMap<>();
   private final Map<String, ComponentsHelper2> X = new HashMap<>();
   private final AnimationHelper2 g = new AnimationHelper2(0.0F, 320.0F, 28.0F);
   private final AnimationHelper2 I = new AnimationHelper2(0.0F, 320.0F, 28.0F);
   private boolean o;
   private final AnimationHelper2 L = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private final AnimationHelper2 e = new AnimationHelper2(10.0F, 60.0F, 13.0F);
   private final ComponentsHelper2 s = new ComponentsHelper2();
   private final ComponentsHelper2 G = new ComponentsHelper2(0.0F, 14.0F, 14.0F);
   private final List<Wardrobe.KeyData> B = new ArrayList<>();
   private final List<Wardrobe.KeyData> a = new ArrayList<>();
   private final List<Wardrobe.KeyData> J = new ArrayList<>();
   private final Map<String, ComponentsHelper2> w = new HashMap<>();
   private final AnimationHelper2 T = new AnimationHelper2(0.0F, 320.0F, 28.0F);
   private final AnimationHelper2 i = new AnimationHelper2(0.0F, 320.0F, 28.0F);
   private final ComponentsHelper2 U = new ComponentsHelper2(0.0F, 12.0F, 12.0F);
   private boolean h;
   private int W = -1;
   private float Q;
   private int q;
   private @Nullable String R;
   private @Nullable String n;
   private float N;
   private boolean C;
   private float Z;
   private float v;
   private boolean d;
   private float b;
   private float p;
   private float S;
   private float x;
   private float H;
   private float l;
   private float Y;
   private float j;
   private float t;
   private float V;
   private float M;

   public Wardrobe(ComponentsInterface2 var1) {
      super(var1);
   }

   @Override
   public String title() {
      return "Wardrobe";
   }

   @Override
   public String m$13() {
      return "Point at a skin to see it move, click to wear it";
   }

   @Override
   public void m$j() {
      this.t = 0.0F;
      this.d = false;
   }

   private List<ModelHelper16> k() {
      ArrayList var2 = new ArrayList();

      for (ModelHelper16 var4 : ModelHelper3.ALL) {
         if (this.q == 0 || r[this.q].equals(var4.group.label)) {
            var2.add(var4);
         }
      }

      return var2;
   }

   @Override
   public void m$u(ComponentsHelper4 var1, float var2, float var3, boolean var4) {
      RenderHelper2 var5 = var1.ui;
      float var6 = 30.0F;
      float var7 = 17.0F;
      this.V = var2 - var6;
      this.M = var3 - var7 / 2.0F;
      boolean var8 = var4 && var1.m$6(this.V - 4.0F, this.M - 4.0F, var6 + 8.0F, var7 + 8.0F);
      float var9 = this.s.m$0(var8, var5.dt);
      float var10 = this.G.m$0(SkinsHelper3.m$1(), var5.dt);
      ComponentsHelper7.m$8(var5, this.V, this.M, var10, var10, var9, 0.0F);
      var5.m$17(
         InterRegular.SEMIBOLD,
         "Show in game",
         this.V - 8.0F,
         var3,
         11.0F,
         RenderHelper.m$6(-9344641, -5791816, var10),
         false
      );
      if (var8) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }
   }

   @Override
   public void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var7 = var1.ui;
      this.t = Math.min(1.0F, this.t + var7.dt * 2.2F);
      float var8 = var2 + 288.0F + 18.0F;
      float var9 = var4 - 288.0F - 18.0F;
      float var10 = this.k(var1, var8, var3, var6);
      this.x = var8;
      this.H = var10 + 10.0F;
      this.l = var9;
      this.Y = var3 + var5 - this.H;
      this.k(var1, var6);
      this.k(var1, var2, var3, 288.0F, var5, var6);
   }

   private String k_str() {
      if (this.R != null) {
         return this.R;
      } else {
         ModelHelper16 var1 = SkinsHelper3.m$4();
         return var1 == null ? "" : var1.id;
      }
   }

   private void k(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      this.b = var2;
      this.p = var3;
      this.S = var5;
      var8.m$s(var2, var3, var4, var5, 14.0F, 218103807, 100663295);
      var8.m$12(var2, var3, var4, var5, 14.0F, 1.0F, 285212671);
      boolean var9 = var6 && var1.m$6(var2, var3, var4, var5 - 64.0F);
      if (var9 || this.C) {
         var1.m$2(this.C ? StandardCursors.RESIZE_ALL : StandardCursors.POINTING_HAND);
      }

      String var10 = this.k_str();
      if (!var10.equals(this.n)) {
         this.n = var10;
         this.N = var8.time;
      }

      label108: {
         if (this.C) {
            float var11 = var1.mouseX - this.Z;
            this.Z = var1.mouseX;
            this.v += var11 * 0.9F;
            this.e.snap(this.v);
            if (true) {
               break label108;
            }
         }

         if (!this.d) {
            this.e.m$0((float)Math.sin(var8.time * 0.42F) * 22.0F + 8.0F);
         }
      }

      float var26 = this.e.m$2(var8.dt);
      ModelHelper16 var12 = var10.isEmpty() ? null : ModelHelper3.m$0(var10);
      float var13 = var12 == null ? 1.0F : var12.m$b();
      float var14 = Math.min(var5 - 110.0F, 400.0F) * 0.66F * var13;
      float var15 = var2 + var4 / 2.0F;
      float var16 = var3 + var5 - 92.0F;
      var8.m$y(
         var15 - var14 * 0.42F,
         var16 - var14 * 0.05F,
         var14 * 0.84F,
         var14 * 0.1F,
         var14 * 0.05F,
         24.0F,
         UiHelper2.accent(0.1F)
      );
      var8.m$y(var15 - var14 * 0.2F, var16 - 4.0F, var14 * 0.4F, 8.0F, 4.0F, 10.0F, -1610612736);
      float var17 = var8.time - this.N;
      boolean var18 = this.R != null || var17 % 12.0F < 7.0F && var17 > 1.5F;
      float var19 = this.R != null ? var17 : var17 % 12.0F - 1.5F;
      SkinsHelper5.EnumLA var20 = var18 ? SkinsHelper5.EnumLA.SHOW_OFF : SkinsHelper5.EnumLA.IDLE;
      if (this.W >= 0 && var12 != null) {
         var20 = K[this.W];
         var19 = var8.time - this.Q;
      }

      var1.m$8(var2 + 1.0F, var3 + 1.0F, var4 - 2.0F, var5 - 66.0F);
      this.E
         .add(var8, var12, var15, var16, var14, var26, 6.0F, var20, SkinsHelper2.clock(), Math.max(0.0F, var19), 1.0F);
      var1.m$7();
      this.E.m$3(var8, var2 + 1.0F, var3 + 1.0F, var4 - 2.0F, var5 - 66.0F);
      this.k(var1, var2, var3 + 10.0F, var4, var12 != null && var12.ready(), var6);
      float var21 = var3 + var5 - 54.0F;
      var8.m$p(var2 + 14.0F, var21 - 8.0F, var4 - 28.0F, 1.0F, 0.0F, 285212671);
      String var22 = var12 == null ? "Your own skin" : var12.name;
      String var23 = var12 == null
         ? "Your normal Minecraft skin. Pick a 3D skin on the right."
         : (!var12.ready() ? "Loading..." : var12.about);
      var8.m$15(InterRegular.BOLD, var22, var2 + 16.0F, var21 + 8.0F, 14.0F, -790792);
      List var24 = ComponentsHelper7.m$c(var8, InterRegular.REGULAR, var23, 11.0F, var4 - 32.0F);
      int var25 = 0;

      while (var25 < Math.min(2, var24.size())) {
         var8.m$15(
            InterRegular.REGULAR, (String)var24.get(var25), var2 + 16.0F, var21 + 24.0F + var25 * 13, 11.0F, -9344641
         );
         var25++;
         if (false) {
            break;
         }
      }
   }

   private void k(ComponentsHelper4 var1, float var2, float var3, float var4, boolean var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      this.J.clear();
      float var9 = this.U.m$0(var5, var8.dt);
      if (!(var9 <= 0.01F)) {
         float var10 = 10.5F;
         float var11 = 0.0F;

         for (String var15 : O) {
            var11 += var8.width(InterRegular.SEMIBOLD, var15, var10) + 16.0F;
            if (false) {
               break;
            }
         }

         float var21 = var2 + (var4 - var11) / 2.0F;
         var8.m$n(var9);
         var8.m$p(var21, var3, var11, 20.0F, 10.0F, 335544320);
         var8.m$p(var21, var3, var11, 20.0F, 10.0F, 184549375);
         int var22 = 0;

         while (var22 < O.length) {
            float var24 = var8.width(InterRegular.SEMIBOLD, O[var22], var10) + 16.0F;
            if (var22 == this.W) {
               if (!this.h) {
                  this.T.snap(var21);
                  this.i.snap(var24);
                  this.h = true;
               }

               this.T.m$0(var21);
               this.i.m$0(var24);
            }

            this.J.add(new Wardrobe.KeyData(String.valueOf(var22), var21, var3, var24, 20.0F));
            var21 += var24;
            var22++;
            if (false) {
               break;
            }
         }

         float var23 = this.T.m$2(var8.dt);
         float var25 = this.i.m$2(var8.dt);
         if (this.W >= 0) {
            var8.m$p(var23 + 1.0F, var3 + 1.0F, var25 - 2.0F, 18.0F, 9.0F, UiHelper2.accent(0.26F));
         } else {
            this.h = false;
         }

         for (Wardrobe.KeyData var16 : this.J) {
            int var17 = Integer.parseInt(var16.key());
            boolean var18 = var6 && var5 && var1.m$6(var16.x(), var16.y(), var16.w(), var16.h());
            float var19 = this.w
               .computeIfAbsent(var16.key(), var0 -> new ComponentsHelper2(18.0F, 10.0F))
               .m$0(var18, var8.dt);
            int var20 = var17 == this.W ? -790792 : RenderHelper.m$6(-9344641, -790792, var19);
            var8.m$14(InterRegular.SEMIBOLD, O[var17], var16.x() + var16.w() / 2.0F, var3 + 10.0F, var10, var20);
            if (var18) {
               var1.m$2(StandardCursors.POINTING_HAND);
            }
         }

         var8.m$k();
         if (!var5) {
            this.J.clear();
         }
      }
   }

   private float k(ComponentsHelper4 var1, float var2, float var3, boolean var4) {
      RenderHelper2 var6 = var1.ui;
      this.B.clear();
      float var7 = var2;
      float var8 = 0.0F;
      String[] var9 = r;
      int var10 = var9.length;
      int var11 = 0;

      while (true) {
         if (var11 >= var10) {
            var6.m$p(var2, var3, var8, 26.0F, 13.0F, 184549375);
            break;
         }

         String var12 = var9[var11];
         var8 += var6.width(InterRegular.SEMIBOLD, var12, 11.5F) + 28.0F;
         if (false) {
            break;
         }

         var11++;
      }

      int var17 = 0;

      while (var17 < r.length) {
         float var19 = var6.width(InterRegular.SEMIBOLD, r[var17], 11.5F) + 28.0F;
         if (var17 == this.q) {
            if (!this.o) {
               this.g.snap(var7);
               this.I.snap(var19);
               this.o = true;
            }

            this.g.m$0(var7);
            this.I.m$0(var19);
         }

         this.B.add(new Wardrobe.KeyData(String.valueOf(var17), var7, var3, var19, 26.0F));
         var7 += var19;
         var17++;
         if (false) {
            break;
         }
      }

      float var18 = this.g.m$2(var6.dt);
      float var20 = this.I.m$2(var6.dt);
      var6.m$p(var18 + 1.0F, var3 + 1.0F, var20 - 2.0F, 24.0F, 12.0F, UiHelper2.accent(0.26F));

      for (Wardrobe.KeyData var22 : this.B) {
         int var13 = Integer.parseInt(var22.key());
         boolean var14 = var4 && var1.m$6(var22.x(), var22.y(), var22.w(), var22.h());
         float var15 = this.X
            .computeIfAbsent(var22.key(), var0 -> new ComponentsHelper2(18.0F, 10.0F))
            .m$0(var14, var6.dt);
         int var16 = var13 == this.q ? -790792 : RenderHelper.m$6(-5791816, -790792, var15);
         var6.m$14(InterRegular.SEMIBOLD, r[var13], var22.x() + var22.w() / 2.0F, var3 + 13.0F, 11.5F, var16);
         if (var14) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }
      }

      return var3 + 26.0F;
   }

   private void k(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      this.a.clear();
      List var5 = this.k();
      float var6 = (this.l - 30.0F) / 4.0F;
      int var7 = var5.size() + 1;
      int var8 = (var7 + 4 - 1) / 4;
      this.j = var8 * 160.0F - 10.0F;
      float var9 = Math.max(0.0F, this.j - this.Y);
      boolean var3 = false;
      this.L.target = Math.max(0.0F, Math.min(var9, this.L.target));
      float var10 = this.L.m$2(var4.dt);
      var1.m$8(this.x - 6.0F, this.H - 4.0F, this.l + 12.0F, this.Y + 8.0F);
      String var11 = null;
      float var12 = SkinsHelper2.clock();
      int var13 = 0;

      while (true) {
         if (var13 < var7) {
            if (var3) {
               break;
            }

            ModelHelper16 var14 = var13 == 0 ? null : (ModelHelper16)var5.get(var13 - 1);
            String var15 = var14 == null ? "" : var14.id;
            float var16 = this.x + var13 % 4 * (var6 + 10.0F);
            float var17 = this.H + var13 / 4 * 160.0F - var10;
            if (!(var17 > this.H + this.Y + 10.0F) && (!(var17 + 150.0F < this.H - 10.0F) || var3)) {
               float var18;
               boolean var19;
               float var20;
               boolean var21;
               float var22;
               label129: {
                  var18 = Math.max(0.0F, Math.min(1.0F, (this.t * 1.6F - var13 * 0.035F) * 1.4F));
                  var19 = var2 && var1.m$6(var16, var17, var6, 150.0F) && var1.m$5();
                  var20 = this.kA
                     .computeIfAbsent(var15, var0 -> new ComponentsHelper2(22.0F, 10.0F))
                     .m$0(var19, var4.dt);
                  var21 = var14 == null ? SkinsHelper3.m$4() == null : SkinsHelper3.m$3(var14.id);
                  var22 = this.u
                     .computeIfAbsent(var15, var1x -> new ComponentsHelper2(var21 ? 1.0F : 0.0F, 14.0F, 14.0F))
                     .m$0(var21, var4.dt);
                  this.a.add(new Wardrobe.KeyData(var15, var16, var17, var6, 150.0F));
                  if (var19) {
                     var11 = var15;
                     this.F.putIfAbsent(var15, var4.time);
                     var1.m$2(StandardCursors.POINTING_HAND);
                     if (!var3) {
                        break label129;
                     }
                  }

                  this.F.remove(var15);
               }

               float var23 = 2.5F * var20;
               var4.m$m();
               boolean var24 = var18 < 0.999F;
               if (var24) {
                  var4.m$3();
                  var4.m$1a(0.0F, (1.0F - var18) * 10.0F);
               }

               var4.m$n(var18);
               if (var20 > 0.01F) {
                  var4.m$y(
                     var16, var17 - var23 + 8.0F, var6, 150.0F, 13.0F, 12.0F, RenderHelper.m$e(-16777216, 0.3F * var20)
                  );
               }

               var4.m$s(
                  var16,
                  var17 - var23,
                  var6,
                  150.0F,
                  13.0F,
                  RenderHelper.m$e(-1, 0.042F + 0.03F * var20),
                  RenderHelper.m$e(-1, 0.018F + 0.02F * var20)
               );
               if (var22 > 0.01F) {
                  var4.m$s(
                     var16,
                     var17 - var23,
                     var6,
                     150.0F,
                     13.0F,
                     UiHelper2.accent(0.1F * var22),
                     UiHelper2.accent(0.03F * var22)
                  );
               }

               float var26;
               label149: {
                  int var25 = RenderHelper.m$6(
                     RenderHelper.m$e(-1, 0.06F + 0.05F * var20), UiHelper2.accent(0.8F), var22
                  );
                  var4.m$12(var16, var17 - var23, var6, 150.0F, 13.0F, 1.0F, var25);
                  var26 = var16 + var6 / 2.0F;
                  float var27 = var17 - var23 + 150.0F - 34.0F;
                  float var28 = var14 == null ? 1.0F : var14.m$b();
                  var4.m$y(var26 - 16.0F, var27 - 2.0F, 32.0F, 4.0F, 2.0F, 5.0F, 1879048192);
                  float var29 = (float)Math.sin(var4.time * 0.7F + var15.hashCode() * 0.01F) * (8.0F + var20 * 10.0F)
                     + 12.0F;
                  Float var30 = this.F.get(var15);
                  boolean var31 = var30 != null;
                  float var32 = var12 + (var15.hashCode() & 1023) * 0.37F;
                  if (var14 != null && !var14.ready()) {
                     var4.m$14(
                        InterRegular.SEMIBOLD, "Loading...", var26, var17 - var23 + 75.0F - 10.0F, 11.0F, -9344641
                     );
                     if (!var3) {
                        break label149;
                     }
                  }

                  this.c
                     .add(
                        var4,
                        var14,
                        var26,
                        var27,
                        92.0F * var28,
                        var29,
                        6.0F,
                        var31 ? SkinsHelper5.EnumLA.SHOW_OFF : SkinsHelper5.EnumLA.IDLE,
                        var32,
                        var31 ? var4.time - var30 : 0.0F,
                        var19 ? 1.0F : 0.92F
                     );
               }

               if (var22 > 0.01F) {
                  var4.m$5(var16 + var6 - 15.0F, var17 - var23 + 15.0F, 8.0F, UiHelper2.accent(var22));
                  var4.icon(
                     57452,
                     var16 + var6 - 15.0F,
                     var17 - var23 + 15.0F,
                     10.0F,
                     RenderHelper.m$e(UiHelper2.m$7(), var22)
                  );
               }

               String var33 = var14 == null ? "Your skin" : var14.name;
               var4.m$14(
                  InterRegular.SEMIBOLD,
                  var4.m$7(InterRegular.SEMIBOLD, var33, 12.0F, var6 - 14.0F),
                  var26,
                  var17 - var23 + 150.0F - 15.0F,
                  12.0F,
                  var21 ? -790792 : -5791816
               );
               var4.m$k();
               if (var24) {
                  var4.m$9();
               }

               var4.m$j();
            }

            var13++;
            if (!var3) {
               continue;
            }
         }

         var1.m$7();
         this.c.m$3(var4, this.x - 6.0F, this.H - 4.0F, this.l + 12.0F, this.Y + 8.0F);
         this.R = var11;
         break;
      }
   }

   @Override
   public boolean m$e(ComponentsHelper4 var1, int var2) {
      if (var2 == 0 && var1.m$6(this.V - 4.0F, this.M - 4.0F, 38.0F, 25.0F)) {
         SkinsHelper3.m$0(!SkinsHelper3.m$1());
         UiHelper.m$0(SkinsHelper3.m$1() ? UiHelper.EnumLA.TOGGLE_ON : UiHelper.EnumLA.TOGGLE_OFF);
         return true;
      } else {
         for (Wardrobe.KeyData var5 : this.J) {
            if (var2 == 0 && var1.m$6(var5.x(), var5.y(), var5.w(), var5.h())) {
               int var6 = Integer.parseInt(var5.key());
               this.W = var6 == this.W ? -1 : var6;
               this.Q = var1.ui.time;
               UiHelper.m$0(UiHelper.EnumLA.TAB);
               return true;
            }
         }

         for (Wardrobe.KeyData var9 : this.B) {
            if (var1.m$6(var9.x(), var9.y(), var9.w(), var9.h())) {
               int var11 = Integer.parseInt(var9.key());
               if (var11 != this.q) {
                  this.q = var11;
                  this.L.snap(0.0F);
                  this.t = 0.0F;
                  this.R = null;
                  UiHelper.m$0(UiHelper.EnumLA.TAB);
               }

               return true;
            }
         }

         if (var1.m$6(this.x, this.H, this.l, this.Y)) {
            for (Wardrobe.KeyData var10 : this.a) {
               if (var1.m$6(var10.x(), var10.y(), var10.w(), var10.h())) {
                  this.k(var10.key());
                  return true;
               }
            }
         }

         if (var2 == 0 && var1.m$6(this.b, this.p, 288.0F, this.S - 64.0F)) {
            this.C = true;
            this.d = true;
            this.Z = var1.mouseX;
            this.v = this.e.value;
            return true;
         } else {
            return false;
         }
      }
   }

   private void k(String var1) {
      boolean var2 = var1.isEmpty() ? SkinsHelper3.m$4() == null : SkinsHelper3.m$3(var1);
      if (!var1.isEmpty() && !var2) {
         SkinsHelper3.m$2(var1);
         if (!SkinsHelper3.m$1()) {
            SkinsHelper3.m$0(true);
         }

         UiHelper.m$0(UiHelper.EnumLA.SUCCESS, 1.2F, 0.7F);
      } else {
         SkinsHelper3.m$2(null);
         UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.2F, 0.7F);
      }
   }

   @Override
   public void m$g(ComponentsHelper4 var1, int var2) {
      this.C = false;
   }

   @Override
   public boolean m$h(ComponentsHelper4 var1, double var2) {
      if (var1.m$6(this.x, this.H, this.l, this.Y)) {
         float var4 = Math.max(0.0F, this.j - this.Y);
         this.L.m$0(Math.max(0.0F, Math.min(var4, this.L.target - (float)var2 * 60.0F)));
         return true;
      } else {
         return false;
      }
   }

   public float[] m$2(String var1) {
      for (Wardrobe.KeyData var4 : this.a) {
         if (var4.key().equals(var1)) {
            return new float[]{var4.x() + var4.w() / 2.0F, var4.y() + var4.h() / 2.0F};
         }
      }

      throw new IllegalArgumentException(var1);
   }

   public float[] m$i(int var1) {
      for (Wardrobe.KeyData var4 : this.J) {
         if (var4.key().equals(String.valueOf(var1))) {
            return new float[]{var4.x() + var4.w() / 2.0F, var4.y() + var4.h() / 2.0F};
         }
      }

      throw new IllegalArgumentException("move " + var1);
   }

   public float[] m$12() {
      return new float[]{this.b + 144.0F, this.p + this.S / 2.0F};
   }

   public void m$l(int var1) {
      this.q = var1;
      this.L.snap(0.0F);
      this.t = 1.0F;
      this.R = null;
   }

   public void m$w(float var1) {
      this.L.snap(var1);
   }

   private record KeyData(String key, float x, float y, float w, float h) {
   }
}
