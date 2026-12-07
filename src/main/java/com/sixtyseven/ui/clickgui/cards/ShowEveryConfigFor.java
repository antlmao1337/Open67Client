package com.sixtyseven.ui.clickgui.cards;

import com.sixtyseven.animation.AnimationHelper;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.cloud.CloudHelper;
import com.sixtyseven.cloud.SharedConfig;
import com.sixtyseven.cloud.VarIntTooLong;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.ResetArrangementScreen;
import com.sixtyseven.ui.clickgui.stats.Singleplayer;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class ShowEveryConfigFor implements ComponentsInterface {
   private static final float y = 460.0F;
   private static final int A = 2;
   private final ResetArrangementScreen u;
   private final CloudHelper q;
   private final Consumer<String> C;
   private final AnimationHelper k = new AnimationHelper(
         0.32F, 0.16F, AnimationInterface.OUT_BACK, AnimationInterface.IN_CUBIC
      )
      .m$4(true);
   private final ComponentsHelper2 B = new ComponentsHelper2();
   private final ComponentsHelper2 Q = new ComponentsHelper2();
   private final ComponentsHelper2 f = new ComponentsHelper2();
   private final ComponentsHelper2 m = new ComponentsHelper2();
   private final ComponentsHelper2 O = new ComponentsHelper2();
   private final ComponentsHelper2 x = new ComponentsHelper2();
   private final ComponentsHelper2 a = new ComponentsHelper2();
   private float D = -1.0F;
   private float r;
   private float b;
   private boolean z;
   private float Z;
   private float L;
   private float X;
   private float E;
   private float n;
   private float l;
   private float s;
   private float o = -1.0F;
   private float K;
   private float w = -1.0F;
   private float h;
   private float R = -1.0F;
   private float t;
   private float V = -1.0F;
   private float I;
   private float F;

   public ShowEveryConfigFor(ResetArrangementScreen var1, CloudHelper var2, Consumer<String> var3) {
      this.u = var1;
      this.q = var2;
      this.C = var3;
      UiHelper.m$0(UiHelper.EnumLA.EXPAND);
   }

   @Override
   public boolean finished() {
      return this.z && this.k.m$2();
   }

   @Override
   public boolean closing() {
      return this.z;
   }

   private void k() {
      if (!this.z) {
         this.z = true;
         this.k.m$4(false);
      }
   }

   @Override
   public void render(ComponentsHelper4 var1) {
      RenderHelper2 var4 = var1.ui;
      CloudHelper var5 = this.q;
      this.k.m$7(var4.dt);
      float var6 = this.k.m$8();
      float var7 = Math.min(1.0F, this.k.m$5() * 1.6F);
      var4.m$n(var7);
      var4.m$p(0.0F, 0.0F, var1.width, var1.height, 0.0F, -1945697014);
      var4.m$k();
      float var8 = 416.0F;
      List<String> var9 = ComponentsHelper7.m$c(
         var4, InterRegular.REGULAR, var5.description.isBlank() ? "No description." : var5.description, 12.5F, var8
      );
      if (var9.size() > 3) {
         var9 = new ArrayList<>(var9.subList(0, 3));
         var9.set(2, var4.m$7(InterRegular.REGULAR, (String)var9.get(2) + "…", 12.5F, var8));
      }

      var var10 = var5.m$1();
      ArrayList var11 = new ArrayList();
      ArrayList var12 = new ArrayList();
      k(var4, var10, var8, var11, var12);
      int var13 = var11.isEmpty() ? 0 : (int)(((float[])var11.get(var11.size() - 1))[1] / 30.0F) + 1;
      this.X = 90
         + var9.size() * 19
         + 12
         + 14
         + 18
         + 1
         + 16
         + 12
         + 10
         + Math.max(1, var13) * 30
         - 6
         + 12
         + 14
         + 22
         + 34
         + 22;
      this.Z = (var1.width - 460.0F) / 2.0F;
      this.L = (var1.height - this.X) / 2.0F;
      boolean var14 = !this.z;
      var4.m$m();
      var4.m$3();
      var4.scale(0.94F + 0.06F * var6, var1.width / 2.0F, var1.height / 2.0F);
      var4.m$1a(0.0F, (1.0F - var6) * 8.0F);
      var4.m$n(var7);
      var4.m$y(this.Z, this.L + 18.0F, 460.0F, this.X, 18.0F, 30.0F, -1728053248);
      var4.m$p(this.Z, this.L, 460.0F, this.X, 18.0F, -98756825);
      var4.m$12(this.Z, this.L, 460.0F, this.X, 18.0F, 1.0F, 486539263);
      float var15 = this.Z + 22.0F;
      float var16 = this.L + 22.0F;
      VarIntTooLong.m$0(var4, var5.server, var15, var16, 52.0F, 14.0F, SharedConfig.m$d());
      float var17 = var15 + 52.0F + 14.0F;
      var4.m$15(
         InterRegular.BOLD,
         var4.m$7(InterRegular.BOLD, var5.name, 16.0F, 438.0F - (var17 - this.Z)),
         var17,
         var16 + 17.0F,
         16.0F,
         -790792
      );
      float var18 = var17;
      boolean var19 = var5.author != null && !var5.author.isBlank();
      if (var19) {
         var18 = var17 + var4.m$15(InterRegular.REGULAR, "by ", var17, var16 + 37.0F, 12.0F, -9344641);
         var18 += var4.m$15(
            InterRegular.MEDIUM,
            var4.m$7(InterRegular.MEDIUM, var5.author, 12.0F, 160.0F),
            var18,
            var16 + 37.0F,
            12.0F,
            -5791816
         );
      }

      this.V = -1.0F;
      if (var5.m$2()) {
         if (var19) {
            var18 += var4.m$15(InterRegular.REGULAR, " · ", var18, var16 + 37.0F, 12.0F, -9344641);
         }

         String var20 = var4.m$7(
            InterRegular.MEDIUM, var5.server.trim(), 12.0F, this.Z + 460.0F - 22.0F - var18 - (var5.mine() ? 40 : 0)
         );
         this.V = var18;
         this.I = var16 + 29.0F;
         this.F = var4.width(InterRegular.MEDIUM, var20, 12.0F);
         boolean var21 = var14 && var1.m$6(this.V, this.I, this.F, 16.0F);
         float var22 = this.x.m$0(var21, var4.dt);
         var18 += var4.m$15(
            InterRegular.MEDIUM, var20, var18, var16 + 37.0F, 12.0F, RenderHelper.m$6(-5791816, UiHelper2.m$0(), var22)
         );
         if (var21) {
            var1.m$2(StandardCursors.POINTING_HAND);
            this.u.tooltip().m$1(this.x, "Show every config for " + var5.server.trim(), null);
         }
      }

      if (var5.mine()) {
         You.you(var4, var18 > var17 ? var18 + 8.0F : var18, var16 + 37.0F);
      }

      var16 += 68.0F;
      Iterator var38 = var9.iterator();

      while (true) {
         if (!var38.hasNext()) {
            var16 += 12.0F;
            break;
         }

         String var42 = (String)var38.next();
         var4.text(InterRegular.REGULAR, var42, var15, var16, 12.5F, -5791816);
         if (false) {
            break;
         }

         var16 += 19.0F;
      }

      float var39 = var15
         + (k(var4, 57586, You.m$1(var5.likes) + (var5.likes == 1 ? " heart" : " hearts"), var15, var16 + 7.0F) + 16.0F);
      float var40 = var39
         + (k(var4, 57522, You.uses(var5.uses) + (var5.uses == 1 ? " use" : " uses"), var39, var16 + 7.0F) + 16.0F);
      float var41 = var40 + (k(var4, 57479, "Updated " + You.m$0(var5.updated), var40, var16 + 7.0F) + 16.0F);
      this.D = -1.0F;
      if (var5.code != null && !var5.code.isEmpty()) {
         this.D = var41;
         this.r = var16;
         this.b = k(var4, 57583, var5.code, var41, var16 + 7.0F);
         boolean var43 = var14 && var1.m$6(this.D, this.r, this.b, 14.0F);
         this.a.m$0(var43, var4.dt);
         if (var43) {
            var1.m$2(StandardCursors.POINTING_HAND);
            this.u.tooltip().m$1(this.a, "Copy this config's code", "Anyone can get it with Configs → Enter code");
         }
      }

      var16 += 32.0F;
      var4.m$p(var15, var16, var8, 1.0F, 0.0F, 318767103);
      var16 += 17.0F;
      String var30 = var10.size() == 1 ? " module" : " modules";
      int var31 = var10.size();
      Singleplayer.m$6(var4, "What's inside · " + var31 + var30, var15, var16 + 6.0F);
      var16 += 22.0F;
      if (var11.isEmpty()) {
         var4.m$15(InterRegular.REGULAR, "Every module off", var15, var16 + 12.0F, 11.5F, -9344641);
      }

      int var44 = 0;
      boolean var44_fav = false;

      while (true) {
         if (var44 < var11.size()) {
            float[] var45 = (float[])var11.get(var44);
            boolean var23 = ((String)var12.get(var44)).startsWith("+");
            if (false) {
               break;
            }

            if (var23) {
               var4.m$12(var15 + var45[0], var16 + var45[1], var45[2], 24.0F, 7.0F, 1.0F, 318767103);
            } else {
               var4.m$p(var15 + var45[0], var16 + var45[1], var45[2], 24.0F, 7.0F, 234881023);
            }

            var4.m$14(
               InterRegular.REGULAR,
               (String)var12.get(var44),
               var15 + var45[0] + var45[2] / 2.0F,
               var16 + var45[1] + 12.0F,
               11.0F,
               var23 ? -9344641 : -5791816
            );
            var44++;
            if (true) {
               continue;
            }
         }

         float var36 = var16 + (Math.max(1, var13) * 30 - 6 + 12);
         var4.icon(57452, var15 + 6.0F, var36 + 7.0F, 12.0F, -11870592);
         var4.m$15(
            InterRegular.REGULAR,
            "Settings, keybinds and HUD layout included",
            var15 + 18.0F,
            var36 + 7.0F,
            11.5F,
            -9344641
         );
         var16 = var36 + 36.0F;
         this.E = var16;
         this.n = var15;
         var44_fav = SharedConfig.m$4(var5);
         break;
      }

      boolean var46 = var14 && var1.m$6(this.n, var16, 34.0F, 34.0F);
      You.m$3(
         var4, this.n, var16, 34.0F, var44_fav, this.B.m$0(var46, var4.dt), SearchFavorites.m$8(var5.id + ":star")
      );
      if (var46) {
         var1.m$2(StandardCursors.POINTING_HAND);
         this.u.tooltip().m$1(this.B, var44_fav ? "In your favorites" : "Add to favorites", null);
      }

      float var47 = this.n + 34.0F + 8.0F;
      this.w = -1.0F;
      this.R = -1.0F;
      this.s = 0.0F;
      if (var5.mine()) {
         this.h = ComponentsHelper7.m$2(var4, 57849, "Edit listing", 34.0F);
         this.w = var47;
         boolean var24 = var14 && var1.m$6(this.w, var16, this.h, 34.0F);
         ComponentsHelper7.m$1(
            var1, this.w, var16, this.h, 34.0F, 10.0F, 57849, "Edit listing", 0, this.m.m$0(var24, var4.dt), 0.0F
         );
         this.t = ComponentsHelper7.m$2(var4, 57531, "Unpublish", 34.0F);
         this.R = this.w + this.h + 8.0F;
         boolean var25 = var14 && var1.m$6(this.R, var16, this.t, 34.0F);
         ComponentsHelper7.m$1(
            var1, this.R, var16, this.t, 34.0F, 10.0F, 57531, "Unpublish", 3, this.O.m$0(var25, var4.dt), 0.0F
         );
         if (var24 || var25) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }
      } else {
         String var48 = You.m$1(var5.likes);
         this.l = var47;
         this.s = You.m$7(var4, var48, 34.0F);
         boolean var50 = var14 && var1.m$6(this.l, var16, this.s, 34.0F);
         You.m$6(
            var4,
            this.l,
            var16,
            34.0F,
            var48,
            SharedConfig.liked(var5),
            this.Q.m$0(var50, var4.dt),
            SearchFavorites.m$8(var5.id + ":heart")
         );
         if (var50) {
            var1.m$2(StandardCursors.POINTING_HAND);
            this.u
               .tooltip()
               .m$1(
                  this.Q,
                  SharedConfig.liked(var5) ? "You gave this a heart" : "Give a heart",
                  "Configs with the most hearts are listed first"
               );
         }
      }

      label271: {
         boolean var49 = SharedConfig.m$9(var5);
         String var51 = var49 ? "In use" : (SharedConfig.m$a(var5) != null ? "Switch to it" : "Use config");
         int var26 = var49 ? '\ue06c' : '\ue0b2';
         this.K = ComponentsHelper7.m$2(var4, var26, var51, 34.0F) + 8.0F;
         float var27 = this.Z + 460.0F - 22.0F - this.K;
         if (var49) {
            this.o = -1.0F;
            var4.m$p(var27, var16, this.K, 34.0F, 10.0F, 268435455);
            float var28 = var4.width(InterRegular.SEMIBOLD, var51, 12.0F);
            float var29 = var27 + (this.K - var28 - 13.5F - 7.0F) / 2.0F;
            var4.icon(57452, var29 + 6.75F, var16 + 17.0F, 13.5F, -11870592);
            var4.m$15(InterRegular.SEMIBOLD, var51, var29 + 13.5F + 7.0F, var16 + 17.0F, 12.0F, -5791816);
            if (true) {
               break label271;
            }
         }

         this.o = var27;
         boolean var52 = var14 && var1.m$6(var27, var16, this.K, 34.0F);
         ComponentsHelper7.m$1(
            var1, var27, var16, this.K, 34.0F, 10.0F, var26, var51, 1, this.f.m$0(var52, var4.dt), 0.0F
         );
         if (var52) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }
      }

      var4.m$k();
      var4.m$9();
      var4.m$j();
   }

   private static float k(RenderHelper2 var0, int var1, String var2, float var3, float var4) {
      var0.icon(var1, var3 + 6.0F, var4, 12.5F, -11646887);
      return 18.0F + var0.m$15(InterRegular.REGULAR, var2, var3 + 18.0F, var4, 11.5F, -9344641);
   }

   private static void k(RenderHelper2 var0, List<String> var1, float var2, List<float[]> var3, List<String> var4) {
      float var6 = 0.0F;
      int var7 = 0;

      for (int var8 = 0; var8 < var1.size(); var8++) {
         float var9 = var0.width(InterRegular.REGULAR, (String)var1.get(var8), 11.0F) + 18.0F;
         if (var6 > 0.0F && var6 + var9 > var2) {
            var7++;
            var6 = 0.0F;
         }

         if (var7 < 2) {
            var3.add(new float[]{var6, var7 * 30, var9});
            var4.add((String)var1.get(var8));
            var6 += var9 + 6.0F;
            if (true) {
               continue;
            }
         }

         float var10 = 30.0F;

         do {
            String var11 = "+" + (var1.size() - var3.size()) + " more";
            float var12 = var0.width(InterRegular.REGULAR, var11, 11.0F) + 18.0F;
            float[] var13 = var3.isEmpty() ? null : (float[])var3.get(var3.size() - 1);
            float var14 = var13 != null && var13[1] == var10 ? var13[0] + var13[2] + 6.0F : 0.0F;
            if (var14 + var12 <= var2 || var13 == null || var13[1] != var10) {
               var3.add(new float[]{var14, var10, var12});
               var4.add(var11);
               return;
            }

            var3.remove(var3.size() - 1);
            var4.remove(var4.size() - 1);
         } while (true);
      }
   }

   @Override
   public boolean mouseClicked(ComponentsHelper4 var1, int var2) {
      if (this.z) {
         return true;
      } else {
         CloudHelper var4 = this.q;
         if (!var1.m$6(this.Z, this.L, 460.0F, this.X)) {
            UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.0F, 0.8F);
            this.k();
            if (true) {
               return true;
            }
         }

         if (var1.m$6(this.n, this.E, 34.0F, 34.0F)) {
            SearchFavorites.m$d(var4);
         } else if (this.s > 0.0F && var1.m$6(this.l, this.E, this.s, 34.0F)) {
            SearchFavorites.m$e(var4);
         } else {
            if (this.o >= 0.0F && var1.m$6(this.o, this.E, this.K, 34.0F)) {
               this.k();
               SearchFavorites.use(var4);
               if (true) {
                  return true;
               }
            }

            if (this.w >= 0.0F && var1.m$6(this.w, this.E, this.h, 34.0F)) {
               this.k();
               this.u.openModal(new Name(this.u, var4.source));
               if (true) {
                  return true;
               }
            }

            if (this.R >= 0.0F && var1.m$6(this.R, this.E, this.t, 34.0F)) {
               this.k();
               SearchFavorites.m$f(this.u, var4.source);
               if (true) {
                  return true;
               }
            }

            if (this.D >= 0.0F && var1.m$6(this.D, this.r, this.b, 14.0F)) {
               MinecraftClient.getInstance().keyboard.setClipboard(var4.code);
               UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.15F);
               ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.GOOD, 57477, "Code " + var4.code + " copied", var4.name);
               if (true) {
                  return true;
               }
            }

            if (this.V >= 0.0F && var1.m$6(this.V, this.I, this.F, 16.0F)) {
               UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.15F);
               this.k();
               this.C.accept(var4.server.trim());
            }
         }

         return true;
      }
   }

   @Override
   public void mouseDragged(ComponentsHelper4 var1) {
   }

   @Override
   public void mouseReleased() {
   }

   @Override
   public boolean keyPressed(int var1, int var2) {
      if (var1 == 256) {
         UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.0F, 0.8F);
         this.k();
         if (true) {
            return true;
         }
      }

      if ((var1 == 257 || var1 == 335) && this.o >= 0.0F) {
         this.k();
         SearchFavorites.use(this.q);
      }

      return true;
   }

   @Override
   public boolean charTyped(int var1) {
      return true;
   }
}
