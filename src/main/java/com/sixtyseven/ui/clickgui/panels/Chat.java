package com.sixtyseven.ui.clickgui.panels;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.chat.ChatHelper3;
import com.sixtyseven.config.Pink;
import com.sixtyseven.radio.RadioListenerFailed;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.BackToModules;
import com.sixtyseven.ui.clickgui.ClickguiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiInterface;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper7;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public final class Chat {
   public static final float TITLE_H = 54.0F;
   private static final float A = 16.0F;
   private static final float Y = 12.0F;
   private static final float p = 7.0F;
   public static final BackToModules.EnumLB[] TABS = new BackToModules.EnumLB[]{
      BackToModules.EnumLB.MODULES,
      BackToModules.EnumLB.HUD,
      BackToModules.EnumLB.EMOTES,
      BackToModules.EnumLB.WARDROBE,
      BackToModules.EnumLB.CHAT,
      BackToModules.EnumLB.CONFIGS,
      BackToModules.EnumLB.PROFILE,
      BackToModules.EnumLB.GAMBLE,
      BackToModules.EnumLB.SETTINGS
   };
   private static final float R = 22.0F;
   private static final float k = 4.0F;
   private static final float w = 106.0F;
   private static final float b = 44.0F;
   private static final float D = 200.0F;
   private static final float Q = 150.0F;
   private final Chat.CallbackLA S;
   public final SearchModules modules;
   private final AnimationHelper2 F = new AnimationHelper2(0.0F, 240.0F, 30.0F);
   private final AnimationHelper2 B = new AnimationHelper2(0.0F, 240.0F, 30.0F);
   private final AnimationHelper2 m = new AnimationHelper2(0.0F, 240.0F, 30.0F);
   private final AnimationHelper2 O = new AnimationHelper2(0.0F, 240.0F, 30.0F);
   private boolean E;
   private final AnimationHelper2 r = new AnimationHelper2(0.0F, 300.0F, 26.0F);
   private final AnimationHelper2 V = new AnimationHelper2(0.0F, 340.0F, 34.0F);
   private boolean x;
   private final ComponentsHelper2[] J = new ComponentsHelper2[TABS.length];
   private final ComponentsHelper2[] f = new ComponentsHelper2[TABS.length];
   private final float[] y = new float[TABS.length];
   private final float[] i = new float[TABS.length];
   private float K = 13.0F;
   private int e = -1;
   private int s = -1;
   private final ComponentsHelper2 u = new ComponentsHelper2();
   private final ComponentsHelper2 a = new ComponentsHelper2();
   private BackToModules.@Nullable EnumLB z;
   private BackToModules.@Nullable EnumLB X;
   private float[] L = new float[]{0.0F, 0.0F, 0.0F, 0.0F};
   private float t = 1.0F;
   private int G = 1;
   private float h;
   private float v;
   private float U = 0.55F;
   private boolean Z;
   private final AnimationHelper2 W = new AnimationHelper2(196.0F, 120.0F, 22.0F);
   private @Nullable TextureSetup q;
   private float l;
   private float I;
   private float o;
   private float C;
   private boolean n;

   public Chat(Chat.CallbackLA var1) {
      this.S = var1;
      this.modules = new SearchModules(var1);
      int var3 = 0;

      while (var3 < TABS.length) {
         this.J[var3] = new ComponentsHelper2(20.0F, 10.0F);
         this.f[var3] = new ComponentsHelper2(30.0F, 12.0F);
         var3++;
         if (false) {
            break;
         }
      }
   }

   public float[] m$0() {
      return new float[]{this.l, this.I, this.o, this.C};
   }

   private static int k(BackToModules.EnumLB var0) {
      for (int var2 = 0; var2 < TABS.length; var2++) {
         if (TABS[var2] == var0) {
            return var2;
         }
      }

      return 0;
   }

   public float[] m$6(BackToModules.EnumLB var1) {
      int var2 = k(var1);
      return new float[]{this.y[var2] + this.i[var2] / 2.0F, this.I + 27.0F};
   }

   private static float k(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return 1.0F - (1.0F - var0) * (1.0F - var0) * (1.0F - var0);
   }

   private void k(ComponentsHelper4 var1, float var2) {
      BackToModules.EnumLB var3 = this.S.tab();
      ClickguiHelper2 var4 = var3 == BackToModules.EnumLB.MODULES ? null : this.S.page(var3);
      boolean var5 = var4 != null && var4.m$17();
      float var6 = Math.min(var5 ? 1400.0F : 940.0F, var1.width - 48.0F);
      float var7 = var5 ? Math.min(920.0F, var1.height - 72.0F) : Math.min(656.0F, var1.height - 48.0F);
      float var8 = Math.round((var1.width - var6) / 2.0F);
      float var9 = Math.round((var1.height - var7) / 2.0F - var1.height * 0.012F);
      if (!this.E) {
         this.F.snap(var8);
         this.B.snap(var9);
         this.m.snap(var6);
         this.O.snap(var7);
         this.E = true;
      }

      this.F.m$0(var8);
      this.B.m$0(var9);
      this.m.m$0(var6);
      this.O.m$0(var7);
      this.l = this.F.m$2(var2);
      this.I = this.B.m$2(var2);
      this.o = this.m.m$2(var2);
      this.C = this.O.m$2(var2);
   }

   private float[] k() {
      float var1 = this.B.target + 54.0F;
      return new float[]{this.F.target, var1, this.m.target, this.O.target - 54.0F - 12.0F};
   }

   public void render(ComponentsHelper4 var1, float var2, boolean var3, TextureSetup var4) {
      RenderHelper2 var5 = var1.ui;
      float var6 = var5.dt;
      BackToModules.EnumLB var7 = this.S.tab();
      if (this.z == null) {
         this.z = var7;
         if (var7 == BackToModules.EnumLB.MODULES) {
            this.modules.m$d();
         }
      }

      if (var7 != this.z) {
         this.X = this.z;
         this.L = this.k();
         this.G = Integer.signum(k(var7) - k(this.z));
         this.z = var7;
         this.t = 0.0F;
         if (var7 == BackToModules.EnumLB.MODULES) {
            this.modules.m$d();
         }
      }

      this.t = AnimationHelper3.m$2() ? 1.0F : Math.min(1.0F, this.t + var6 * AnimationHelper3.speed() / 0.3F);
      this.k(var1, var6);
      float var8 = k(var2);
      this.n = var2 < 0.999F;
      boolean var9 = var3 && !this.n;
      var5.m$m();
      if (this.n) {
         var5.m$3();
         var5.m$1a(0.0F, (1.0F - var8) * 26.0F);
         var5.scale(0.94F + 0.06F * var8, this.l + this.o / 2.0F, this.I + this.C / 2.0F);
      }

      var5.m$n(Math.min(1.0F, var2 * 1.2F));
      ComponentsHelper7.m$b(var5, this.l, this.I, this.o, this.C, 16.0F, 7.0F);
      float var10 = this.I + 54.0F;
      float var11 = this.C - 54.0F - 12.0F;
      boolean var12 = var7 == BackToModules.EnumLB.MODULES || this.S.page(var7) == null || this.S.page(var7).m$9();
      var1.m$8(this.l, var10, this.o, var11);
      this.k(
         var1, this.l, var10, this.o, var11, var9, var4, var7 == BackToModules.EnumLB.MODULES ? 196.0F : 0.0F, var12
      );
      var1.m$7();
      this.k(var1, var9, var4);
      this.k(var1, var9);
      var5.m$k();
      if (this.n) {
         var5.m$9();
      }

      var5.m$j();
   }

   private void k(
      ComponentsHelper4 var1,
      float var2,
      float var3,
      float var4,
      float var5,
      boolean var6,
      TextureSetup var7,
      float var8,
      boolean var9
   ) {
      RenderHelper2 var11;
      float var12;
      boolean var13;
      float var16;
      float var17;
      label55: {
         var11 = var1.ui;
         var12 = Math.min(0.1F, var11.dt);
         var13 = var6 && var1.m$6(var2, var3, var4, var5);
         double var14 = System.nanoTime() % 600000000000L / 1.0E9;
         if (var13) {
            var16 = var1.mouseX;
            var17 = var1.mouseY;
            if (true) {
               break label55;
            }
         }

         if (!AnimationHelper3.m$2()) {
            var16 = var2 + var4 * (0.5F + 0.26F * (float)Math.sin(var14 * 0.13));
            var17 = var3 + var5 * (0.45F + 0.24F * (float)Math.sin(var14 * 0.089 + 1.7));
            if (true) {
               break label55;
            }
         }

         var16 = var2 + var4 * 0.5F;
         var17 = var3 + var5 * 0.45F;
      }

      label62: {
         if (!this.Z || AnimationHelper3.m$2()) {
            this.h = var16;
            this.v = var17;
            this.U = var13 ? 1.0F : 0.55F;
            this.Z = true;
            if (true) {
               break label62;
            }
         }

         float var18 = 1.0F - (float)Math.exp(-var12 * 7.0F);
         this.h = this.h + (var16 - this.h) * var18;
         this.v = this.v + (var17 - this.v) * var18;
         this.U = this.U + ((var13 ? 1.0F : 0.55F) - this.U) * (1.0F - (float)Math.exp(-var12 * 4.0F));
      }

      float var22 = this.h;
      float var19 = this.v;
      float var20 = this.U;
      var11.m$y(var22 - 150.0F, var19 - 150.0F, 300.0F, 300.0F, 150.0F, 130.0F, UiHelper2.accent(0.05F * var20));
      this.W.m$0(var8);
      float var21 = this.W.m$2(var12);
      if (var9) {
         this.k(var11, var7, var2 + var21, var3, var4 - var21, var5, var22, var19, var20);
      }

      this.k(var11, var2, var3, var4, var5, var22, var19, var20);
   }

   private void k(
      RenderHelper2 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8
   ) {
      int var10 = 83886079;
      int var11 = RenderHelper.m$b(UiHelper2.m$0(), 0.55F);
      int var12 = var11 & 16777215;
      float var13 = (var6 - (var2 + var4 / 2.0F)) * -0.014F;
      float var14 = (var7 - (var3 + var5 / 2.0F)) * -0.014F;
      float var15 = var13 - 44.0F * (float)Math.floor(var13 / 44.0F);
      float var16 = var14 - 44.0F * (float)Math.floor(var14 / 44.0F);

      for (float var17 = var2 + var15; var17 <= var2 + var4; var17 += 44.0F) {
         var1.m$p(var17, var3, 1.0F, var5, 0.0F, var10);
         float var18 = Math.abs(var6 - var17) / 200.0F;
         if (var18 < 1.0F) {
            int var19 = RenderHelper.m$e(var11, 0.115F * (1.0F - var18) * (1.0F - var18) * var8);
            var1.m$s(var17, var7 - 200.0F, 1.0F, 200.0F, 0.0F, var12, var19);
            var1.m$s(var17, var7, 1.0F, 200.0F, 0.0F, var19, var12);
         }
      }

      for (float var21 = var3 + var16; var21 <= var3 + var5; var21 += 44.0F) {
         var1.m$p(var2, var21, var4, 1.0F, 0.0F, var10);
         float var23 = Math.abs(var7 - var21) / 200.0F;
         if (var23 < 1.0F) {
            int var25 = RenderHelper.m$e(var11, 0.115F * (1.0F - var23) * (1.0F - var23) * var8);
            var1.m$r(var6 - 200.0F, var21, 200.0F, 1.0F, 0.0F, var12, var25);
            var1.m$r(var6, var21, 200.0F, 1.0F, 0.0F, var25, var12);
         }
      }

      for (float var22 = var2 + var15; var22 <= var2 + var4; var22 += 44.0F) {
         if (!(Math.abs(var6 - var22) > 150.0F)) {
            for (float var24 = var3 + var16; var24 <= var3 + var5; var24 += 44.0F) {
               if (!(Math.abs(var7 - var24) > 150.0F)) {
                  float var26 = (float)Math.hypot(var6 - var22, var7 - var24) / 150.0F;
                  float var20 = 0.3F * (1.0F - var26) * (1.0F - var26) * var8;
                  if (var26 < 1.0F && var20 > 0.012F) {
                     var1.m$p(var22 - 0.3F, var24 - 0.3F, 1.6F, 1.6F, 0.8F, RenderHelper.m$e(var11, var20));
                  }
               }
            }
         }
      }
   }

   private void k(
      RenderHelper2 var1,
      TextureSetup var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9
   ) {
      float var10 = var6 * 0.33F;
      float var11 = var10 / 246.0F;
      float var12 = 470.0F * var11;
      float var13 = var3 + var5 / 2.0F;
      float var14 = var4 + var6 * 0.7F;
      float var15 = var13 - var12 / 2.0F;
      float var16 = var14 - var10 / 2.0F;
      float var17 = var13 - var7;
      float var18 = var14 - var8;
      float var19 = (float)Math.hypot(var17, var18);
      float var20 = var19 < 0.001F ? 0.0F : var17 / var19;
      float var21 = var19 < 0.001F ? 0.0F : var18 / var19;
      float var22 = 0.55F + 0.45F * var9;
      float var23 = 2.2F;
      float var24 = 21.0F * var11;
      float var25 = 512.0F * var11;
      float var26 = 288.0F * var11;
      int var27 = 67108863;
      int var28 = RenderHelper.m$e(-16777216, 0.3F * var22);
      int var29 = RenderHelper.m$e(RenderHelper.m$b(UiHelper2.m$0(), 0.6F), 0.055F * var22);
      var1.m$x(var2, var15 - var24, var16 - var24, var25, var26, var27, var27, 0.0F);
      var1.m$x(var2, var15 - var20 * var23 - var24, var16 - var21 * var23 - var24, var25, var26, var28, var28, 0.0F);
      var1.m$x(var2, var15 + var20 * var23 - var24, var16 + var21 * var23 - var24, var25, var26, var29, var29, 0.0F);
   }

   private void k(ComponentsHelper4 var1, boolean var2, TextureSetup var3) {
      RenderHelper2 var5 = var1.ui;
      float var6 = var5.dt;
      float var7 = this.l;
      float var8 = this.I;
      float var9 = this.o;
      var5.m$s(
         var7,
         var8,
         var9,
         54.0F,
         16.0F,
         16.0F,
         0.0F,
         0.0F,
         UiHelper2.m$6(-14870745, 1.03F),
         UiHelper2.m$6(-15462628, 1.03F)
      );
      var1.m$8(var7, var8, var9, 54.0F);
      double var10 = AnimationHelper3.m$2() ? 0.0 : System.nanoTime() % 600000000000L / 1.0E9;
      float var12 = var7 + var9 * (0.2F + 0.1F * (float)Math.sin(var10 * 0.17));
      var5.m$y(var12 - 60.0F, var8 + 33.48F - 26.0F, 120.0F, 52.0F, 26.0F, 46.0F, UiHelper2.accent(0.07F));
      var1.m$7();
      var5.m$13(var7 + 0.5F, var8 + 0.5F, var9 - 1.0F, 54.0F, 15.5F, 1.0F, 1090519039, 16777215);
      var5.m$p(var7, var8 + 54.0F - 1.0F, var9, 1.0F, 0.0F, 318767103);
      float var13 = 24.0F;
      float var14 = var13 / 246.0F;
      float var15 = 470.0F * var14;
      float var16 = var7 + 20.0F;
      float var17 = var8 + (54.0F - var13) / 2.0F;
      float var18 = 21.0F * var14;
      var5.m$x(
         var3,
         var16 - var18,
         var17 - var18 + 0.5F,
         512.0F * var14,
         288.0F * var14,
         UiHelper2.accent(0.3F),
         UiHelper2.accent(0.3F),
         0.35F
      );
      var5.m$x(
         var3, var16 - var18, var17 - var18, 512.0F * var14, 288.0F * var14, UiHelper2.m$0(), UiHelper2.m$0(), 0.0F
      );
      float var19 = var7 + var9 - 154.0F;
      float var20 = var16 + var15 + 24.0F;
      this.K = 13.0F;

      while (true) {
         float var21 = 0.0F;

         for (BackToModules.EnumLB var25 : TABS) {
            var21 += var5.width(InterRegular.SEMIBOLD, var25.label, this.K) + 22.0F + 4.0F;
            if (false) {
               break;
            }
         }

         if (var20 + var21 < var19 - 12.0F || this.K <= 9.5F) {
            float var48 = Math.max(12.0F, Math.min(22.0F, 22.0F - (var20 + var21 - (var19 - 12.0F)) / TABS.length));
            float var49 = var20;
            int var50 = 0;

            while (true) {
               if (var50 >= TABS.length) {
                  var50 = k(this.S.tab());
                  break;
               }

               this.i[var50] = var5.width(InterRegular.SEMIBOLD, TABS[var50].label, this.K) + var48;
               this.y[var50] = var49;
               var49 += this.i[var50] + 4.0F;
               if (false) {
                  break;
               }

               var50++;
            }

            float var51 = this.y[var50] - var20 + this.i[var50] / 2.0F;
            if (!this.x) {
               this.r.snap(var51);
               this.V.snap(this.i[var50]);
               this.x = true;
            }

            this.r.m$0(var51);
            this.V.m$0(this.i[var50]);
            float var26 = this.r.m$2(var6);
            float var27 = this.V.m$2(var6);
            float var28 = Math.min(14.0F, Math.abs(this.r.velocity) * 0.05F);
            float var29 = var20 + var26 - (var27 + var28) / 2.0F;
            var5.m$p(var29 + var48 / 2.0F, var8 + 54.0F - 4.0F, var27 + var28 - var48, 2.0F, 1.0F, UiHelper2.m$0());
            boolean var30 = false;

            for (int var31 = 0; var31 < TABS.length; var31++) {
               BackToModules.EnumLB var32 = TABS[var31];
               boolean var33 = var31 == var50;
               float var34 = this.y[var31] + 2.0F;
               float var35 = var8 + 11.0F;
               float var36 = this.i[var31] - 4.0F;
               float var37 = 30.0F;
               boolean var38 = var2 && var1.m$6(this.y[var31], var8 + 6.0F, this.i[var31], 42.0F);
               var30 |= var38;
               float var39 = this.J[var31].m$0(var38 && !var33, var6);
               float var40 = this.f[var31].m$0(var38 && this.s == var31, var6);
               float var41 = 1.5F * var39 - var40;
               int var42 = var33 ? UiHelper2.m$e() : RenderHelper.m$6(-14870745, -14213069, var39);
               int var43 = var33 ? UiHelper2.accent(0.45F) : RenderHelper.m$e(-1, 0.14F + 0.15F * var39);
               ComponentsHelper7.m$6(var5, var34, var35, var36, var37, 6.0F, 3.0F, var41, var42, -15462628, var43);
               int var44 = var33 ? -790792 : RenderHelper.m$6(-9344641, -5791816, var39);
               float var45 = var35 - var41 + var37 / 2.0F;
               var5.m$14(InterRegular.SEMIBOLD, var32.label, var34 + var36 / 2.0F, var45, this.K, var44);
               if (var32 == BackToModules.EnumLB.CHAT && !var33 && ChatHelper3.m$j() > 0) {
                  String var46 = ChatHelper3.m$j() > 9 ? "9+" : String.valueOf(ChatHelper3.m$j());
                  float var47 = Math.max(13.0F, var5.width(InterRegular.BOLD, var46, 8.0F) + 7.0F);
                  var5.m$p(
                     var34 + var36 - var47 / 2.0F - 2.0F, var35 - var41 - 5.0F, var47, 13.0F, 6.5F, UiHelper2.accent()
                  );
                  var5.m$14(InterRegular.BOLD, var46, var34 + var36 - 2.0F, var35 - var41 + 1.5F, 8.0F, UiHelper2.m$7());
               }

               if (var32 == BackToModules.EnumLB.GAMBLE && RadioListenerFailed.on()) {
                  float var59 = (float)(0.6 + 0.4 * Math.sin(var5.time * 6.0F));
                  var5.m$5(var34 + var36 - 5.0F, var35 - var41 + 5.0F, 2.4F, UiHelper2.m$0(var59));
               }

               if (var38) {
                  var1.m$2(StandardCursors.POINTING_HAND);
                  if (this.e != var31) {
                     this.e = var31;
                     if (!var33) {
                        UiHelper.m$0(UiHelper.EnumLA.HOVER, 1.0F + var31 * 0.04F);
                     }
                  }

                  if (var32 == BackToModules.EnumLB.CHAT && ChatHelper3.m$j() > 0 && !var33) {
                     this.S
                        .tooltip()
                        .m$1(
                           this.J[var31],
                           "Chat",
                           ChatHelper3.m$j() == 1 ? "1 new message" : ChatHelper3.m$j() + " new messages"
                        );
                  }
               }
            }

            if (!var30) {
               this.e = -1;
            }

            float var52 = var8 + 13.0F;
            boolean var53 = var2 && var1.m$6(var19, var52, 106.0F, 28.0F);
            float var54 = this.a.m$0(var53, var6);
            var5.m$p(var19, var52, 106.0F, 28.0F, 7.0F, UiHelper2.accent(0.045F + var54 * 0.09F));
            var5.m$12(var19, var52, 106.0F, 28.0F, 7.0F, 1.0F, UiHelper2.accent(0.16F + var54 * 0.22F));
            var5.m$15(
               InterRegular.SEMIBOLD,
               "Dropdown",
               var19 + 12.0F,
               var52 + 14.0F,
               10.5F,
               RenderHelper.m$6(-5791816, -790792, var54)
            );
            var5.icon(57453, var19 + 106.0F - 16.0F, var52 + 14.0F, 12.0F, UiHelper2.m$0());
            if (var53) {
               var1.m$2(StandardCursors.POINTING_HAND);
               this.S.tooltip().m$1(this.a, "Dropdown layout", "Category panels with the pages underneath");
            }

            float var55 = var7 + var9 - 24.0F;
            float var56 = var8 + 27.0F;
            boolean var57 = var2 && var1.m$6(var55 - 14.0F, var56 - 14.0F, 28.0F, 28.0F);
            float var58 = this.u.m$0(var57, var6);
            if (var58 > 0.01F) {
               var5.m$5(var55, var56, 12.0F, RenderHelper.m$e(-1, 0.07F * var58));
            }

            var5.icon(57778, var55, var56, 13.0F, RenderHelper.m$6(-9344641, -790792, var58), var58 * 0.2F);
            if (var57) {
               var1.m$2(StandardCursors.POINTING_HAND);
            }

            return;
         }

         this.K -= 0.5F;
      }
   }

   private void k(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4;
      float var5;
      label35: {
         var4 = var1.ui;
         var5 = k(this.t);
         var1.m$8(this.l, this.I + 54.0F, this.o, this.C - 54.0F - 2.0F);
         if (this.X != null && this.t < 0.999F) {
            float[] var6 = this.L;
            var4.m$m();
            var4.m$3();
            var4.m$1a(-this.G * 40 * var5, 0.0F);
            var4.m$n(1.0F - var5 * var5);
            this.k(var1, this.X, var6[0], var6[1], var6[2], var6[3], false);
            var4.m$k();
            var4.m$9();
            var4.m$j();
            if (true) {
               break label35;
            }
         }

         this.X = null;
      }

      boolean var8 = var5 < 0.999F;
      float[] var7 = this.k();
      var4.m$m();
      if (var8) {
         var4.m$3();
         var4.m$1a(this.G * 40 * (1.0F - var5), 0.0F);
      }

      var4.m$n(var5);
      this.k(var1, this.z, var7[0], var7[1], var7[2], var7[3], var2 && var5 > 0.98F);
      var4.m$k();
      if (var8) {
         var4.m$9();
      }

      var4.m$j();
      var1.m$7();
   }

   private void k(
      ComponentsHelper4 var1,
      BackToModules.@Nullable EnumLB var2,
      float var3,
      float var4,
      float var5,
      float var6,
      boolean var7
   ) {
      if (var2 != null) {
         RenderHelper2 var8 = var1.ui;
         if (var2 == BackToModules.EnumLB.MODULES) {
            this.modules.render(var1, var3, var4, var5, var6, var7);
         } else {
            ClickguiHelper2 var9 = this.S.page(var2);
            if (var9 != null) {
               if (var9.m$4()) {
                  var9.render(var1, var3, var4, var5, var6, var7);
               } else {
                  var8.text(InterRegular.BOLD, var9.title(), var3 + 26.0F, var4 + 18.0F, 19.0F, -790792);
                  var8.text(InterRegular.REGULAR, var9.m$13(), var3 + 26.0F, var4 + 44.0F, 11.5F, -9344641);
                  var9.m$u(var1, var3 + var5 - 26.0F, var4 + 34.0F, var7);
                  var8.m$p(var3 + 26.0F, var4 + 66.0F, var5 - 52.0F, 1.0F, 0.0F, 318767103);
                  var1.m$8(var3, var4 + 67.0F, var5, var6 - 67.0F);
                  var9.render(
                     var1, var3 + 26.0F, var4 + 67.0F + 16.0F, var5 - 52.0F, var6 - 67.0F - 16.0F - 10.0F, var7
                  );
                  var1.m$7();
               }
            }
         }
      }
   }

   public boolean m$1(ComponentsHelper4 var1) {
      return var1.m$6(this.l, this.I, this.o, this.C);
   }

   public boolean m$4(ComponentsHelper4 var1, int var2) {
      if (this.n) {
         return true;
      } else {
         float var4 = this.l + this.o - 24.0F;
         float var5 = this.I + 27.0F;
         if (var2 == 0 && var1.m$6(var4 - 14.0F, var5 - 14.0F, 28.0F, 28.0F)) {
            UiHelper.m$0(UiHelper.EnumLA.CLICK);
            this.S.close();
            return true;
         } else {
            float var6 = this.l + this.o - 154.0F;
            if (var2 == 0 && var1.m$6(var6, this.I + 13.0F, 106.0F, 28.0F)) {
               this.S.switchStyle();
               return true;
            } else {
               for (int var7 = 0; var7 < TABS.length; var7++) {
                  if (var1.m$6(this.y[var7], this.I + 6.0F, this.i[var7], 42.0F)) {
                     this.s = var7;
                     if (var2 == 0) {
                        this.S.selectTab(TABS[var7]);
                     }

                     return true;
                  }
               }

               if (var1.m$6(this.l, this.I, this.o, 54.0F)) {
                  return true;
               } else {
                  return this.S.tab() == BackToModules.EnumLB.MODULES && this.t > 0.98F
                     ? this.modules.m$9(var1, var2) || this.m$1(var1)
                     : false;
               }
            }
         }
      }
   }

   public void m$5(ComponentsHelper4 var1, int var2) {
      this.s = -1;
      this.modules.m$b(var1, var2);
   }

   public void m$2(ComponentsHelper4 var1, float var2) {
      RenderHelper2 var3 = var1.ui;
      Pink var4 = Pink.m$0();
      float var5 = var1.width;
      float var6 = var1.height;
      var3.m$n(var2);
      var3.m$p(0.0F, 0.0F, var5, var6, 0.0F, RenderHelper.m$e(-16317174, Math.min(1.0F, 0.12F + var4.dim * 0.55F)));
      this.k(var3, var5, var6, var2);
      var3.m$k();
   }

   public void m$3(ComponentsHelper4 var1, float var2) {
      RenderHelper2 var3 = var1.ui;
      Pink var4 = Pink.m$0();
      float var5 = var1.width;
      float var6 = var1.height;
      float[] var7 = this.m$0();
      if (var7[2] <= 0.0F) {
         var7 = new float[]{var5 / 2.0F - 470.0F, var6 / 2.0F - 310.0F, 940.0F, 620.0F};
      }

      float var8 = Math.min(1.0F, var4.dim) * var2;
      var3.m$p(0.0F, 0.0F, var5, var6, 0.0F, RenderHelper.m$e(-16317174, var8 * 0.3F));
      float var9 = Math.max(var5, var6) * 0.32F;
      var3.m$y(
         var7[0] - 40.0F,
         var7[1] - 30.0F,
         var7[2] + 80.0F,
         var7[3] + 60.0F,
         60.0F,
         var9,
         RenderHelper.m$e(-16317174, Math.min(1.0F, var8 * 0.95F))
      );
      this.k(var3, var5, var6, var2);
   }

   private void k(RenderHelper2 var1, float var2, float var3, float var4) {
      if (Pink.m$0().filmGrain && !(var4 <= 0.01F)) {
         TextureSetup var6 = this.grain(var1);
         float var7 = 128.0F;
         long var8 = AnimationHelper3.m$2() ? 0L : System.nanoTime() / 41000000L;
         float var10 = (float)(var8 * 37L % (long)var7);
         float var11 = (float)(var8 * 61L % (long)var7);
         int var12 = RenderHelper.m$e(-1, 0.03F * var4);

         for (float var13 = -var11; var13 < var3; var13 += var7) {
            for (float var14 = -var10; var14 < var2; var14 += var7) {
               var1.image(var6, var14, var13, var7, var7, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, var12);
            }
         }
      }
   }

   public TextureSetup grain(RenderHelper2 var1) {
      if (this.q == null) {
         this.q = var1.m$18(Identifier.of("sixtyseven", "textures/gui/grain.png"), false);
      }

      return this.q;
   }

   public interface CallbackLA extends ClickguiInterface {
      BackToModules.EnumLB tab();

      ClickguiHelper2<?> page(BackToModules.EnumLB var1);

      void selectTab(BackToModules.EnumLB var1);

      void switchStyle();

      void close();
   }
}
