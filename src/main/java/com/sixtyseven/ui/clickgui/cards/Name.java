package com.sixtyseven.ui.clickgui.cards;

import com.sixtyseven.animation.AnimationHelper;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.cloud.CloudHelper;
import com.sixtyseven.cloud.SharedConfig;
import com.sixtyseven.cloud.VarIntTooLong;
import com.sixtyseven.profile.ChooseAProfilePicture;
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
import com.sixtyseven.ui.components.ComponentsHelper8;
import com.sixtyseven.ui.components.ComponentsInterface;
import java.util.List;
import net.minecraft.client.gui.cursor.StandardCursors;
import org.jspecify.annotations.Nullable;

public final class Name implements ComponentsInterface {
   private static final float L = 440.0F;
   private static final float r = 34.0F;
   private static final float I = 58.0F;
   private final ResetArrangementScreen k;
   private final String O;
   private final @Nullable CloudHelper E;
   private final ComponentsHelper8[] B = new ComponentsHelper8[]{
      new ComponentsHelper8(), new ComponentsHelper8(), new ComponentsHelper8()
   };
   private final float[] y = new float[3];
   private final List<String> s = VarIntTooLong.m$2(3);
   private final float[] h = new float[3];
   private final float[] n = new float[3];
   private final AnimationHelper o = new AnimationHelper(
         0.32F, 0.16F, AnimationInterface.OUT_BACK, AnimationInterface.IN_CUBIC
      )
      .m$4(true);
   private final ComponentsHelper2 b = new ComponentsHelper2();
   private final ComponentsHelper2 a = new ComponentsHelper2();
   private int m;
   private boolean q;
   private boolean w;
   private boolean A;
   private String t = "";
   private long x;
   private float V;
   private float K;
   private float f;
   private float X;
   private float Z;
   private float u;
   private float l;
   private float D;
   private float F;

   public Name(ResetArrangementScreen var1, String var2) {
      boolean var3 = false;
      this.k = var1;
      this.O = var2;
      this.E = SharedConfig.m$g(var2);
      ComponentsHelper8 var4 = this.B[0];
      ComponentsHelper8 var5 = this.B[1];
      ComponentsHelper8 var6 = this.B[2];
      var4.maxLength = 32;
      var4.placeholder = "Name";
      var5.maxLength = 80;
      var5.placeholder = "What makes it good, in one line";
      var6.maxLength = 48;
      var6.placeholder = "Server address (optional), e.g. DonutSMP.net";
      var6.filter = var0 -> var0 > 32 && var0 != 127;
      var6.onChange = var1x -> {
         this.x = System.currentTimeMillis();
         this.A = false;
      };
      var4.m$9(this.E != null ? this.E.name : var2);
      var5.m$9(this.E != null ? this.E.description : "");
      var6.m$9(this.E != null ? this.E.server : "");
      ComponentsHelper8[] var7 = this.B;
      int var8 = var7.length;
      int var9 = 0;

      while (true) {
         if (var9 < var8) {
            ComponentsHelper8 var10 = var7[var9];
            var10.onEnter = this::k_void;
            var10.onEscape = this::X;
            if (var3) {
               break;
            }

            var9++;
            if (!var3) {
               continue;
            }
         }

         this.m = this.E != null ? 1 : 0;
         break;
      }

      if (this.E == null) {
         var4.m$8();
      }

      UiHelper.m$0(UiHelper.EnumLA.EXPAND);
   }

   private ComponentsHelper8 k() {
      return this.B[Math.max(0, this.m)];
   }

   @Override
   public boolean finished() {
      return this.q && this.o.m$2();
   }

   @Override
   public boolean closing() {
      return this.q;
   }

   private void X() {
      if (!this.q) {
         this.q = true;
         this.o.m$4(false);
         UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.0F, 0.8F);
      }
   }

   private void k_void() {
      if (!this.q && !this.w) {
         if (!ChooseAProfilePicture.m$4()) {
            this.q = true;
            this.o.m$4(false);
            UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.2F);
            this.k.openAccountLink();
         } else {
            String var1 = this.B[2].text().trim();
            if (!SharedConfig.m$q(var1)) {
               this.A = true;
               this.m = 2;
               UiHelper.m$0(UiHelper.EnumLA.ERROR, 1.2F, 0.5F);
            } else {
               this.w = true;
               boolean var2 = this.E != null;
               SharedConfig.m$e(this.O, this.B[0].text(), this.B[1].text(), var1)
                  .thenAccept(
                     var2x -> {
                        this.w = false;
                        if (var2x == SharedConfig.EnumLD.OK) {
                           this.q = true;
                           this.o.m$4(false);
                           UiHelper.m$0(UiHelper.EnumLA.SUCCESS);
                           CloudHelper var4 = SharedConfig.m$g(this.O);
                           String var5 = var4 != null ? var4.name : this.O;
                           String var10002 = var2 ? "Listing updated" : "Published \"" + var5 + "\"";
                           String var10003;
                           if (var2) {
                              var10003 = "Your latest version is live";
                           } else if (var4 != null && !var4.code.isEmpty()) {
                              var10003 = var4.code;
                              int var10004 = SharedConfig.m$f();
                              int var6 = SharedConfig.limit();
                              int var7 = var10004;
                              String var8 = var10003;
                              var10003 = "Code " + var8 + " · " + var7 + " of " + var6 + " published";
                           } else {
                              var10003 = SharedConfig.m$f() + " of " + SharedConfig.limit() + " published";
                           }

                           ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.GOOD, 57758, var10002, var10003);
                        } else {
                           UiHelper.m$0(UiHelper.EnumLA.ERROR);
                           ComponentsHelper5.m$1(
                              ComponentsHelper5.EnumLB.BAD,
                              57747,
                              var2x == SharedConfig.EnumLD.LIMIT ? "No room left" : "Could not publish",
                              var2x == SharedConfig.EnumLD.LIMIT
                                 ? "Unpublish one of your configs to share another"
                                 : "Try again in a moment"
                           );
                        }
                     }
                  );
            }
         }
      }
   }

   @Override
   public void render(ComponentsHelper4 var1) {
      RenderHelper2 var3 = var1.ui;
      this.o.m$7(var3.dt);
      float var4 = this.o.m$8();
      float var5 = Math.min(1.0F, this.o.m$5() * 1.6F);
      var3.m$n(var5);
      var3.m$p(0.0F, 0.0F, var1.width, var1.height, 0.0F, -1945697014);
      var3.m$k();
      String var6 = this.B[2].text().trim();
      if (!var6.equals(this.t) && System.currentTimeMillis() - this.x > 450L) {
         this.t = var6;
         VarIntTooLong.m$3(var6);
      }

      String var7 = this.E != null ? "Edit \"" + this.E.name + "\"" : "Publish to Community";
      String var8 = this.E != null
         ? "Updates the listing with your latest version of \"" + this.O + "\"."
         : "Share \""
            + this.O
            + "\" with every 67client player. Its modules, settings, keybinds and HUD layout go with it.";
      var var9 = ComponentsHelper7.m$c(var3, InterRegular.REGULAR, var8, 12.0F, 396.0F);
      this.f = 104 + var9.size() * 18 + 4
         + 207.0F
         + (ChooseAProfilePicture.m$4() ? 0.0F : 72.0F)
         + (this.s.isEmpty() ? 0 : 32)
         + 22.0F
         + 30.0F
         + 22.0F;
      this.V = (var1.width - 440.0F) / 2.0F;
      this.K = (var1.height - this.f) / 2.0F;
      boolean var10 = !this.q && !this.w;
      var3.m$m();
      var3.m$3();
      var3.scale(0.94F + 0.06F * var4, var1.width / 2.0F, var1.height / 2.0F);
      var3.m$1a(0.0F, (1.0F - var4) * 8.0F);
      var3.m$n(var5);
      var3.m$y(this.V, this.K + 18.0F, 440.0F, this.f, 18.0F, 30.0F, -1728053248);
      var3.m$p(this.V, this.K, 440.0F, this.f, 18.0F, -98756825);
      var3.m$12(this.V, this.K, 440.0F, this.f, 18.0F, 1.0F, 486539263);
      float var11 = this.V + 22.0F;
      float var12 = this.K + 22.0F;
      float var13 = 396.0F;
      var3.m$p(var11, var12, 42.0F, 42.0F, 13.0F, UiHelper2.accent(0.12F));
      var3.m$12(var11, var12, 42.0F, 42.0F, 13.0F, 1.0F, UiHelper2.accent(0.25F));
      var3.icon(57758, var11 + 21.0F, var12 + 21.0F, 19.0F, UiHelper2.m$0());
      var12 += 56.0F;
      var3.text(
         InterRegular.SEMIBOLD, var3.m$7(InterRegular.SEMIBOLD, var7, 15.0F, var13), var11, var12, 15.0F, -790792
      );
      var12 += 26.0F;

      for (String var15 : var9) {
         var3.text(InterRegular.REGULAR, var15, var11, var12, 12.0F, -5791816);
         var12 += 18.0F;
         if (false) {
            break;
         }
      }

      var12 += 4.0F;
      if (!ChooseAProfilePicture.m$4()) {
         var12 += 14.0F;
         var3.m$p(var11, var12, var13, 58.0F, 11.0F, UiHelper2.accent(0.08F));
         var3.m$12(var11, var12, var13, 58.0F, 11.0F, 1.0F, UiHelper2.accent(0.25F));
         var3.icon(57602, var11 + 20.0F, var12 + 29.0F, 15.0F, UiHelper2.m$0());
         var3.m$15(
            InterRegular.SEMIBOLD, "Connect your 67client account first", var11 + 40.0F, var12 + 20.0F, 12.5F, -790792
         );
         var3.m$15(
            InterRegular.REGULAR,
            var3.m$7(
               InterRegular.REGULAR,
               "Your username from " + this.k.accountSite() + " shows on your listings",
               11.0F,
               var13 - 52.0F
            ),
            var11 + 40.0F,
            var12 + 38.0F,
            11.0F,
            -9344641
         );
         var12 += 58.0F;
      }

      String[] var29 = new String[]{"Name", "Description", "Server"};
      int var30 = 0;

      while (true) {
         if (var30 < 3) {
            ComponentsHelper8 var16 = this.B[var30];
            var12 += 14.0F;
            Singleplayer.m$6(var3, var29[var30], var11, var12 + 7.0F);
            if (false) {
               break;
            }

            String var17 = var30 == 1 ? var16.text().length() + " / 80" : (var30 == 2 ? "Optional" : null);
            if (var17 != null) {
               var3.m$17(InterRegular.REGULAR, var17, var11 + var13, var12 + 7.0F, 10.5F, -11646887, true);
            }

            var12 += 21.0F;
            this.y[var30] = var12;
            boolean var18 = this.m == var30 && !this.q;
            boolean var19 = var30 == 2 && this.A;
            var3.m$p(var11, var12, var13, 34.0F, 9.0F, 1107296256);
            var3.m$12(
               var11,
               var12,
               var13,
               34.0F,
               9.0F,
               1.0F,
               var19 ? RenderHelper.m$e(-495247, 0.6F) : (var18 ? UiHelper2.accent(0.6F) : 318767103)
            );
            float var20 = var11 + 11.0F;
            float var21 = var13 - 22.0F;
            if (var30 == 2) {
               VarIntTooLong.m$0(var3, var6, var11 + 9.0F, var12 + 8.0F, 18.0F, 5.0F, var6.equals(this.t));
               var20 = var11 + 36.0F;
               var21 = var13 - 47.0F - this.k(var3, var6, var11 + var13 - 11.0F, var12 + 17.0F);
            }

            var16.render(var1, InterRegular.REGULAR, 12.5F, var20, var12 + 17.0F, var21, 34.0F, var18, -790792);
            if (var10 && var1.m$6(var11, var12, var13, 34.0F)) {
               var1.m$2(StandardCursors.IBEAM);
            }

            var12 += 34.0F;
            var30++;
            if (true) {
               continue;
            }
         }

         if (!this.s.isEmpty()) {
            var12 += 8.0F;
            this.X = var12;
            float var31 = var11
               + var3.m$15(InterRegular.REGULAR, "Your servers", var11, var12 + 12.0F, 11.0F, -11646887)
               + 8.0F;

            for (int var33 = 0; var33 < this.s.size(); var33++) {
               String var35 = this.s.get(var33);
               float var37 = 26.0F + var3.width(InterRegular.REGULAR, var35, 11.0F) + 9.0F;
               if (var31 + var37 > var11 + var13) {
                  this.n[var33] = 0.0F;
               } else {
                  this.h[var33] = var31;
                  this.n[var33] = var37;
                  boolean var39 = var10 && var1.m$6(var31, var12, var37, 24.0F);
                  var3.m$p(var31, var12, var37, 24.0F, 7.0F, var39 ? 318767103 : 184549375);
                  var3.m$12(var31, var12, var37, 24.0F, 7.0F, 1.0F, 318767103);
                  VarIntTooLong.m$0(var3, var35, var31 + 4.0F, var12 + 4.0F, 16.0F, 4.0F);
                  var3.m$15(
                     InterRegular.REGULAR, var35, var31 + 26.0F, var12 + 12.0F, 11.0F, var39 ? -790792 : -5791816
                  );
                  if (var39) {
                     var1.m$2(StandardCursors.POINTING_HAND);
                  }

                  var31 += var37 + 6.0F;
               }
            }

            var12 += 24.0F;
         }

         var12 += 22.0F;
         this.Z = var12;
         break;
      }

      var30 = SharedConfig.m$f() + (this.E == null ? 1 : 0);
      String var34 = this.E != null
         ? var30 + " of " + SharedConfig.limit() + " published"
         : "Uses " + var30 + " of your " + SharedConfig.limit() + " slots";
      You.m$9(var3, var11, var12 + 15.0F, var30, SharedConfig.limit(), var34);
      boolean var36 = ChooseAProfilePicture.m$4();
      String var38 = !var36 ? "Connect in Chat" : (this.w ? "Publishing…" : (this.E != null ? "Save" : "Publish"));
      int var40 = var36 ? '\ue19e' : '\ue049';
      this.l = ComponentsHelper7.m$2(var3, var40, var38, 30.0F);
      this.u = this.V + 440.0F - 22.0F - this.l;
      this.F = ComponentsHelper7.m$2(var3, 0, "Cancel", 30.0F);
      this.D = this.u - 8.0F - this.F;
      float var41 = this.b.m$0(var10 && var1.m$6(this.u, var12, this.l, 30.0F), var3.dt);
      float var42 = this.a.m$0(var10 && var1.m$6(this.D, var12, this.F, 30.0F), var3.dt);
      ComponentsHelper7.m$1(var1, this.D, var12, this.F, 30.0F, 9.0F, 0, "Cancel", 3, var42, 0.0F);
      ComponentsHelper7.m$1(var1, this.u, var12, this.l, 30.0F, 9.0F, var40, var38, 1, var41, 0.0F);
      if (var41 > 0.5F || var42 > 0.5F) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      var3.m$k();
      var3.m$9();
      var3.m$j();
   }

   private float k(RenderHelper2 var1, String var2, float var3, float var4) {
      if (var2.isEmpty()) {
         return 0.0F;
      } else if (!SharedConfig.m$q(var2)) {
         String var7 = "Not an address";
         var1.m$17(InterRegular.REGULAR, var7, var3, var4, 11.0F, this.A ? -219739 : -9344641, false);
         return var1.width(InterRegular.REGULAR, var7, 11.0F) + 8.0F;
      } else {
         VarIntTooLong.EnumLB var5 = var2.equals(this.t) ? VarIntTooLong.state(var2) : VarIntTooLong.EnumLB.LOADING;
         if (var5 == VarIntTooLong.EnumLB.READY) {
            float var9 = var1.width(InterRegular.REGULAR, "Found", 11.0F);
            var1.m$17(InterRegular.REGULAR, "Found", var3, var4, 11.0F, -11870592, false);
            var1.icon(57452, var3 - var9 - 10.0F, var4, 12.0F, -11870592);
            return var9 + 26.0F;
         } else if (var5 == VarIntTooLong.EnumLB.FAILED) {
            String var8 = "Not reachable";
            var1.m$17(InterRegular.REGULAR, var8, var3, var4, 11.0F, -9344641, false);
            return var1.width(InterRegular.REGULAR, var8, 11.0F) + 8.0F;
         } else {
            float var6 = (float)(System.currentTimeMillis() % 800L) / 800.0F * (float) (Math.PI * 2);
            var1.m$t(var3 - 6.0F, var4, 5.5F, 1.5F, 536870911);
            var1.m$1(var3 - 6.0F, var4, 5.5F, 1.5F, var6, 1.6F, -5791816);
            return 20.0F;
         }
      }
   }

   @Override
   public boolean mouseClicked(ComponentsHelper4 var1, int var2) {
      if (!this.q && !this.w) {
         float var4 = this.V + 22.0F;
         float var5 = 396.0F;
         if (var1.m$6(this.u, this.Z, this.l, 30.0F)) {
            this.k_void();
            return true;
         } else if (var1.m$6(this.D, this.Z, this.F, 30.0F)) {
            this.X();
            return true;
         } else {
            for (int var6 = 0; var6 < 3; var6++) {
               if (var1.m$6(var4, this.y[var6], var5, 34.0F)) {
                  this.m = var6;
                  this.B[var6].m$7();
                  this.B[var6].m$4(var1.mouseX, ComponentsHelper4.m$b());
                  return true;
               }
            }

            for (int var7 = 0; var7 < this.s.size(); var7++) {
               if (this.n[var7] > 0.0F && var1.m$6(this.h[var7], this.X, this.n[var7], 24.0F)) {
                  this.B[2].m$9(this.s.get(var7));
                  this.m = 2;
                  this.x = 0L;
                  this.A = false;
                  UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.15F);
                  return true;
               }
            }

            if (!var1.m$6(this.V, this.K, 440.0F, this.f)) {
               this.X();
            }

            return true;
         }
      } else {
         return true;
      }
   }

   @Override
   public void mouseDragged(ComponentsHelper4 var1) {
      this.k().m$5(var1.mouseX);
   }

   @Override
   public void mouseReleased() {
      this.k().m$6();
   }

   @Override
   public boolean keyPressed(int var1, int var2) {
      if (this.w) {
         return true;
      } else if (var1 == 258) {
         int var3 = (var2 & 1) != 0 ? 2 : 1;
         this.m = Math.floorMod(this.m + var3, 3);
         this.k().m$8();
         this.k().m$7();
         return true;
      } else {
         this.k().m$3(var1, var2);
         return true;
      }
   }

   @Override
   public boolean charTyped(int var1) {
      if (!this.w) {
         this.k().m$0(var1);
      }

      return true;
   }
}
