package com.sixtyseven.ui.clickgui.stats;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.animation.AnimationHelper;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.profile.ChooseAProfilePicture;
import com.sixtyseven.profile.ProfileHelper;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsInterface;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;

public final class ProfilePictureUpdated implements ComponentsInterface {
   private static final float r = 532.0F;
   private static final float E = 300.0F;
   private static final float J = 128.0F;
   private static final float s = 4.0F;
   private final ProfileHelper.WidthData w;
   private final Identifier K = SixtysevenHelper.id("avatar/crop_" + System.nanoTime());
   private final AnimationHelper n = new AnimationHelper(
         0.32F, 0.16F, AnimationInterface.OUT_BACK, AnimationInterface.IN_CUBIC
      )
      .m$4(true);
   private final ComponentsHelper2 I = new ComponentsHelper2();
   private final ComponentsHelper2 Q = new ComponentsHelper2();
   private final ComponentsHelper2 z = new ComponentsHelper2();
   private final Runnable i;
   private TextureSetup X;
   private float C = 1.0F;
   private float v = 1.0F;
   private float o;
   private float x;
   private boolean F;
   private boolean B;
   private boolean y;
   private int q;
   private float V;
   private float R;
   private float a;
   private float k;
   private float L;
   private float t;
   private float m;
   private float S;
   private float l;
   private float b;
   private float A;
   private float f;
   private float O;
   private float D;
   private float Z;
   private float h;
   private float u;

   public ProfilePictureUpdated(ProfileHelper.WidthData var1, Runnable var2) {
      this.w = var1;
      this.i = var2;
      UiHelper.m$0(UiHelper.EnumLA.EXPAND, 1.05F);
   }

   private void k(RenderHelper2 var1) {
      ProfileHelper.WidthData var2 = ProfileHelper.m$2(this.w, 1024);
      MinecraftClient.getInstance()
         .getTextureManager()
         .registerTexture(this.K, new NativeImageBackedTexture(() -> "67client avatar crop", ProfileHelper.m$7(var2)));
      this.X = var1.m$18(this.K, true);
   }

   private void X() {
      if (this.X != null && !this.y) {
         this.y = true;
         Identifier var1 = this.K;
         MinecraftClient.getInstance()
            .send(() -> MinecraftClient.getInstance().getTextureManager().destroyTexture(var1));
      }
   }

   private float k(float var1) {
      return Math.max(256.0F / this.w.width(), 256.0F / this.w.height()) * var1;
   }

   private void a() {
      float var1 = this.k(this.C);
      float var2 = Math.max(0.0F, this.w.width() * var1 / 2.0F - 128.0F);
      float var3 = Math.max(0.0F, this.w.height() * var1 / 2.0F - 128.0F);
      this.o = Math.max(-var2, Math.min(var2, this.o));
      this.x = Math.max(-var3, Math.min(var3, this.x));
   }

   private void k_void(float var1) {
      float var2 = Math.max(1.0F, Math.min(4.0F, var1));
      if (var2 != this.C) {
         float var3 = var2 / this.C;
         this.o *= var3;
         this.x *= var3;
         this.C = var2;
         this.a();
         UiHelper.m$0(UiHelper.EnumLA.SLIDER, 0.8F + var2 * 0.08F);
      }
   }

   @Override
   public boolean finished() {
      return this.F && this.n.m$2();
   }

   @Override
   public boolean closing() {
      return this.F;
   }

   private void b() {
      if (!this.F) {
         this.F = true;
         this.n.m$4(false);
      }
   }

   private void l() {
      if (!this.F) {
         UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.0F, 0.8F);
         this.b();
      }
   }

   private void k() {
      if (!this.F && !this.B) {
         label14: {
            this.B = true;
            float var2 = this.k(this.C);
            float var3 = 150.0F + this.o - this.w.width() * var2 / 2.0F;
            float var4 = 150.0F + this.x - this.w.height() * var2 / 2.0F;
            double var5 = (22.0F - var3) / var2;
            double var7 = (22.0F - var4) / var2;
            double var9 = 256.0F / var2;
            if (ChooseAProfilePicture.m$8(this.w, var5, var7, var9)) {
               UiHelper.m$0(UiHelper.EnumLA.SUCCESS, 1.05F, 0.8F);
               ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.GOOD, 57894, "Profile picture updated", "Looking good");
               this.i.run();
               if (true) {
                  break label14;
               }
            }

            UiHelper.m$0(UiHelper.EnumLA.ERROR, 1.0F, 0.6F);
            ComponentsHelper5.m$1(
               ComponentsHelper5.EnumLB.BAD,
               57747,
               "Couldn't save the picture",
               "Check that the config folder is writable"
            );
         }

         this.b();
      }
   }

   @Override
   public void render(ComponentsHelper4 var1) {
      RenderHelper2 var4 = var1.ui;
      if (this.X == null) {
         this.k(var4);
      }

      this.n.m$7(var4.dt);
      if (this.finished()) {
         this.X();
      }

      float var5 = this.n.m$8();
      float var6 = Math.min(1.0F, this.n.m$5() * 1.6F);
      this.v = this.v + (this.C - this.v) * Math.min(1.0F, var4.dt * 18.0F);
      var4.m$n(var6);
      var4.m$p(0.0F, 0.0F, var1.width, var1.height, 0.0F, -1945697014);
      var4.m$k();
      this.m = 490.0F;
      this.L = (var1.width - 532.0F) / 2.0F;
      this.t = (var1.height - this.m) / 2.0F;
      var4.m$m();
      var4.m$3();
      var4.scale(0.94F + 0.06F * var5, var1.width / 2.0F, var1.height / 2.0F);
      var4.m$1a(0.0F, (1.0F - var5) * 8.0F);
      var4.m$n(var6);
      var4.m$y(this.L, this.t + 18.0F, 532.0F, this.m, 18.0F, 30.0F, -1728053248);
      var4.m$p(this.L, this.t, 532.0F, this.m, 18.0F, -98756825);
      var4.m$12(this.L, this.t, 532.0F, this.m, 18.0F, 1.0F, 486539263);
      float var7 = this.L + 22.0F;
      float var8 = this.t + 22.0F;
      var4.m$p(var7, var8, 42.0F, 42.0F, 13.0F, UiHelper2.accent(0.12F));
      var4.m$12(var7, var8, 42.0F, 42.0F, 13.0F, 1.0F, UiHelper2.accent(0.25F));
      var4.icon(57515, var7 + 21.0F, var8 + 21.0F, 19.0F, UiHelper2.m$0());
      var4.text(InterRegular.SEMIBOLD, "Crop your picture", var7 + 56.0F, var8 + 5.0F, 15.0F, -790792);
      var4.text(InterRegular.REGULAR, "Drag to move · scroll to zoom", var7 + 56.0F, var8 + 26.0F, 11.5F, -9344641);
      var8 += 60.0F;
      this.S = var7;
      this.l = var8;
      boolean var9 = !this.F && var1.m$6(var7, var8, 300.0F, 300.0F);
      float var10 = this.k(this.v);
      float var11 = this.w.width() * var10;
      float var12 = this.w.height() * var10;
      float var13 = var7 + 150.0F + this.o * (this.v / this.C) - var11 / 2.0F;
      float var14 = var8 + 150.0F + this.x * (this.v / this.C) - var12 / 2.0F;
      var4.m$p(var7, var8, 300.0F, 300.0F, 14.0F, -15922670);
      var1.m$8(var7, var8, 300.0F, 300.0F);
      var4.image(this.X, var13, var14, var11, var12, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, -1);
      float var15 = var7 + 150.0F;
      float var16 = var8 + 150.0F;
      float var17 = (float)Math.ceil(150.0 * Math.sqrt(2.0)) + 2.0F;
      var4.m$t(var15, var16, var17, var17 - 128.0F, -1559820535);
      var4.m$t(var15, var16, 128.0F, 2.0F, -335544321);
      var1.m$7();
      var4.m$12(var7, var8, 300.0F, 300.0F, 14.0F, 1.0F, 285212671);
      if (var9 || this.q == 1) {
         var1.m$2(this.q == 1 ? StandardCursors.RESIZE_ALL : StandardCursors.POINTING_HAND);
      }

      float var18 = var7 + 300.0F + 20.0F;
      float var19 = var8 + 4.0F;
      ComponentsHelper7.m$9(var4, InterRegular.BOLD, "PREVIEW", var18, var19 + 6.0F, 9.8F, 0.09F, -9344641);
      float[] var20 = new float[]{72.0F, 40.0F, 26.0F};
      float var21 = var18;
      float var22 = var19 + 22.0F + 72.0F;
      float var23 = (var15 - 128.0F - var13) / var11;
      float var24 = (var16 - 128.0F - var14) / var12;
      float var25 = (var15 + 128.0F - var13) / var11;
      float var26 = (var16 + 128.0F - var14) / var12;
      float[] var27 = var20;
      int var28 = var20.length;
      int var29 = 0;

      while (var29 < var28) {
         float var30 = var27[var29];
         var4.m$p(var21, var22 - var30, var30, var30, var30 / 2.0F, -15922670);
         var4.image(this.X, var21, var22 - var30, var30, var30, var30 / 2.0F, var23, var24, var25, var26, -1);
         var4.m$12(var21, var22 - var30, var30, var30, var30 / 2.0F, 1.0F, 452984831);
         var21 += var30 + 14.0F;
         var29++;
         if (false) {
            int var3 = 0;
            Keybind.r = ++var3;
            break;
         }
      }

      float var40 = var22 + 18.0F;

      for (String var43 : ComponentsHelper7.m$c(
         var4, InterRegular.REGULAR, "Shown on your profile, in the menu chip and to friends.", 11.0F, 168.0F
      )) {
         var4.text(InterRegular.REGULAR, var43, var18, var40, 11.0F, -9344641);
         var40 += 16.0F;
         if (false) {
            break;
         }
      }

      var8 += 320.0F;
      var4.icon(57783, var7 + 8.0F, var8 + 8.0F, 15.0F, -9344641);
      this.b = var7 + 28.0F;
      this.f = 432.0F;
      this.A = var8 + 8.0F;
      var4.icon(57782, this.b + this.f + 20.0F, var8 + 8.0F, 15.0F, -9344641);
      float var42 = (this.v - 1.0F) / 3.0F;
      boolean var44 = !this.F && var1.m$6(this.b - 6.0F, var8, this.f + 12.0F, 16.0F);
      float var45 = this.z.m$0(var44 || this.q == 2, var4.dt);
      var4.m$p(this.b, this.A - 2.0F, this.f, 4.0F, 2.0F, 352321535);
      if (var42 > 0.001F) {
         var4.m$p(this.b, this.A - 2.0F, this.f * var42, 4.0F, 2.0F, UiHelper2.accent());
      }

      float var31 = this.b + this.f * var42;
      float var32 = 6.0F + 1.2F * var45;
      if (var45 > 0.01F) {
         var4.m$5(var31, this.A, var32 + 4.0F * var45, RenderHelper.m$e(-1, 0.08F * var45));
      }

      var4.m$y(var31 - var32, this.A - var32 + 1.0F, var32 * 2.0F, var32 * 2.0F, var32, 2.0F, 1929379840);
      var4.m$5(var31, this.A, var32, -1);
      if (var44) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      var8 += 36.0F;
      this.u = var8;
      this.D = ComponentsHelper7.m$2(var4, 57452, "Apply", 30.0F);
      this.h = ComponentsHelper7.m$2(var4, 0, "Cancel", 30.0F);
      this.O = this.L + 532.0F - 22.0F - this.D;
      this.Z = this.O - 8.0F - this.h;
      boolean var33 = !this.F;
      float var34 = this.I.m$0(var33 && var1.m$6(this.O, var8, this.D, 30.0F), var4.dt);
      float var35 = this.Q.m$0(var33 && var1.m$6(this.Z, var8, this.h, 30.0F), var4.dt);
      ComponentsHelper7.m$1(var1, this.Z, var8, this.h, 30.0F, 9.0F, 0, "Cancel", 3, var35, 0.0F);
      ComponentsHelper7.m$1(var1, this.O, var8, this.D, 30.0F, 9.0F, 57452, "Apply", 1, var34, 0.0F);
      if (var34 > 0.5F || var35 > 0.5F) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      var4.m$k();
      var4.m$9();
      var4.m$j();
   }

   @Override
   public boolean mouseClicked(ComponentsHelper4 var1, int var2) {
      if (this.F) {
         return true;
      } else {
         if (var1.m$6(this.O, this.u, this.D, 30.0F)) {
            this.k();
         } else if (var1.m$6(this.Z, this.u, this.h, 30.0F)) {
            this.l();
         } else {
            if (var1.m$6(this.S, this.l, 300.0F, 300.0F)) {
               this.q = 1;
               this.V = var1.mouseX;
               this.R = var1.mouseY;
               this.a = this.o;
               this.k = this.x;
               if (true) {
                  return true;
               }
            }

            if (var1.m$6(this.b - 6.0F, this.A - 8.0F, this.f + 12.0F, 16.0F)) {
               this.q = 2;
               this.mouseDragged(var1);
               if (true) {
                  return true;
               }
            }

            if (!var1.m$6(this.L, this.t, 532.0F, this.m)) {
               this.l();
            }
         }

         return true;
      }
   }

   @Override
   public void mouseDragged(ComponentsHelper4 var1) {
      if (this.q == 1) {
         this.o = this.a + (var1.mouseX - this.V);
         this.x = this.k + (var1.mouseY - this.R);
         this.a();
         if (true) {
            return;
         }
      }

      if (this.q == 2) {
         float var3 = Math.max(0.0F, Math.min(1.0F, (var1.mouseX - this.b) / this.f));
         this.k_void(1.0F + var3 * 3.0F);
      }
   }

   @Override
   public void mouseReleased() {
      this.q = 0;
   }

   @Override
   public boolean mouseScrolled(ComponentsHelper4 var1, double var2) {
      if (!this.F) {
         this.k_void(this.C * (var2 > 0.0 ? 1.1F : 0.9090909F));
      }

      return true;
   }

   @Override
   public boolean keyPressed(int var1, int var2) {
      if (var1 == 256) {
         this.l();
      } else if (var1 == 257 || var1 == 335) {
         this.k();
      } else if (var1 == 61 || var1 == 334) {
         this.k_void(this.C * 1.1F);
      } else if (var1 == 45 || var1 == 333) {
         this.k_void(this.C / 1.1F);
      }

      return true;
   }

   @Override
   public boolean charTyped(int var1) {
      return true;
   }

   @Override
   public void dispose() {
      this.X();
   }
}
