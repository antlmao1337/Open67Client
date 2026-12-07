package com.sixtyseven.ui.clickgui.pages;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.config.Config;
import com.sixtyseven.config.ConfigHelper;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.profile.Aurora;
import com.sixtyseven.profile.ChooseAProfilePicture;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.social.Singleplayer;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiHelper3;
import com.sixtyseven.ui.clickgui.stats.AllTime;
import com.sixtyseven.ui.clickgui.stats.FirstHour;
import com.sixtyseven.ui.clickgui.stats.Minecraft;
import com.sixtyseven.ui.clickgui.stats.ProfilePictureUpdated;
import com.sixtyseven.ui.clickgui.stats.StatsHelper;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsHelper9;
import com.sixtyseven.ui.components.ComponentsInterface2;
import com.sixtyseven.util.UtilHelper;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.Util;

public final class AddFriend extends ClickguiHelper2<AddFriend.CallbackLA> {
   private static final float T = 24.0F;
   private static final float n = 16.0F;
   private static final float E = 104.0F;
   private static final float a = 88.0F;
   private static final float G = 12.0F;
   private static final float z = 62.0F;
   private static final float D = 34.0F;
   private static final float N = 26.0F;
   private static final float B = 14.0F;
   private static final float w = 12.0F;
   private static final String[] t = new String[]{"Overview", "Activity", "Friends"};
   private final Aurora L = new Aurora();
   private final FirstHour g;
   private final AllTime M;
   private final Minecraft e;
   private final StatsHelper[] R;
   private int x;
   private int km = -1;
   private float u = 1.0F;
   private final AnimationHelper2 s = new AnimationHelper2(0.0F, 520.0F, 38.0F);
   private final AnimationHelper2 v = new AnimationHelper2(0.0F, 520.0F, 38.0F);
   private boolean K;
   private final float[] k6 = new float[3];
   private final float[] U = new float[3];
   private final ComponentsHelper2[] c = new ComponentsHelper2[]{
      new ComponentsHelper2(), new ComponentsHelper2(), new ComponentsHelper2()
   };
   private final ComponentsHelper2 C = new ComponentsHelper2(16.0F, 10.0F);
   private final ComponentsHelper2 o = new ComponentsHelper2(10.0F, 6.0F);
   private final ComponentsHelper2 d = new ComponentsHelper2();
   private final ComponentsHelper2 Y = new ComponentsHelper2(20.0F, 12.0F);
   private float b;
   private float p;
   private float J;
   private final ComponentsHelper2 q = new ComponentsHelper2(16.0F, 14.0F);
   private final ComponentsHelper2[] X = new ComponentsHelper2[Aurora.PRESETS.size()];
   private final ClickguiHelper3 I;
   private final ClickguiHelper3 Z;
   private boolean j;
   private PlayerEntityModel F;
   private PlayerEntityModel Q;
   private float i = -18.0F;
   private float P;
   private boolean S;
   private float A;
   private float W;
   private float l;
   private float kY;
   private float O;
   private float r;
   private float H;
   private float f;
   private float y;
   private float h;
   private float kA;
   private float m;
   private float V;

   public AddFriend(AddFriend.CallbackLA var1) {
      super(var1);
      this.g = new FirstHour(var1);
      this.M = new AllTime(var1);
      this.e = new Minecraft(var1);
      this.R = new StatsHelper[]{this.g, this.M, this.e};

      for (int var3 = 0; var3 < this.X.length; var3++) {
         this.X[var3] = new ComponentsHelper2();
      }

      this.I = new ClickguiHelper3(57762, "Add friend", 1, () -> {
         this.k(2);
         this.e.m$5();
      });
      this.Z = new ClickguiHelper3(57526, "", 0, this::k);
   }

   @Override
   public String title() {
      return "Profile";
   }

   @Override
   public String m$13() {
      return "";
   }

   @Override
   public boolean m$4() {
      return true;
   }

   @Override
   public void m$j() {
      this.V = 0.0F;
      this.R[this.x].m$b();
   }

   @Override
   public void m$s() {
      this.L.close();
   }

   public void m$10(int var1) {
      this.k(Math.max(0, Math.min(2, var1)));
   }

   public AllTime activity() {
      return this.M;
   }

   public Minecraft friends() {
      return this.e;
   }

   public void m$z() {
      this.j = true;
   }

   private void k(int var1) {
      if (var1 != this.x) {
         this.km = this.x;
         this.x = var1;
         this.u = 0.0F;
         this.R[var1].m$b();
         UiHelper.m$0(UiHelper.EnumLA.TAB, 1.12F + var1 * 0.03F);
      }
   }

   @Override
   public void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var9 = var1.ui;
      MinecraftClient var10 = MinecraftClient.getInstance();
      ConfigHelper var11 = ConfigHelper.m$8();
      this.V = Math.min(1.0F, this.V + var9.dt * 2.5F);
      boolean var12 = this.j;
      boolean var13 = var6 && !var12;
      float var14 = var2 + 24.0F;
      float var15 = var2 + var4 - 24.0F;
      float var16 = var15 - var14;
      float var17 = var3 + 16.0F;
      this.W = var17;
      Aurora.DataLA var18 = Aurora.m$1(var11.banner);
      var9.image(this.L.m$2(var9, var18), var14, var17, var16, 104.0F, 12.0F, 12.0F, -1);
      var1.m$8(var14, var17, var16, 104.0F);
      this.k(var1, var10, var14, var17, var16, var13);
      var1.m$7();
      int var19 = RenderHelper.m$6(-15331043, -15922670, 0.3F);
      float var20 = 1.0F / var9.m$v() + 1.0F;
      float var21 = 26.0F;
      var9.m$s(var14, var17 + 104.0F - var20 - var21, var16, var21, 0.0F, RenderHelper.m$e(var19, 0.0F), var19);
      var9.m$p(var14, var17 + 104.0F - var20, var16, var20, 0.0F, 0.0F, 12.0F, 12.0F, var19);
      var9.m$12(var14, var17, var16, 104.0F, 12.0F, 1.0F, 352321535);
      float var22 = this.o.m$0(var13 && var1.m$6(var14, var17, var16, 104.0F) || var12, var9.dt);
      this.H = ComponentsHelper7.m$2(var9, 57821, "Customize", 28.0F) - 4.0F;
      this.O = var15 - 12.0F - this.H;
      this.r = var17 + 12.0F;
      if (var22 > 0.01F) {
         boolean var23 = var13 && var1.m$6(this.O, this.r, this.H, 28.0F);
         float var24 = this.d.m$0(var23, var9.dt);
         var9.m$n(var22);
         var9.m$m();
         var9.m$3();
         var9.m$1a(0.0F, (1.0F - var22) * -3.0F);
         var9.m$p(this.O, this.r, this.H, 28.0F, 9.0F, RenderHelper.m$6(1543963914, -1945697014, var24));
         var9.m$12(this.O, this.r, this.H, 28.0F, 9.0F, 1.0F, 536870911);
         var9.icon(57821, this.O + 11.0F + 6.5F, this.r + 14.0F, 13.0F, -335544321);
         var9.m$15(InterRegular.SEMIBOLD, "Customize", this.O + 11.0F + 13.0F + 6.0F, this.r + 14.0F, 11.5F, -335544321);
         var9.m$9();
         var9.m$j();
         var9.m$k();
         if (var23) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }
      }

      this.l = var14 + 18.0F;
      this.kY = var17 + 104.0F - 44.0F - 4.0F;
      float var45 = 4.0F;
      var9.m$y(
         this.l - var45,
         this.kY - var45 + 4.0F,
         88.0F + var45 * 2.0F,
         88.0F + var45 * 2.0F,
         44.0F + var45,
         8.0F,
         1493172224
      );
      var9.m$5(this.l + 44.0F, this.kY + 44.0F, 44.0F + var45, var19);
      ChooseAProfilePicture.m$2(var9, this.l, this.kY, 88.0F);
      boolean var25 = var13
         && var1.m$6(this.l, this.kY, 88.0F, 88.0F)
         && Math.hypot(var1.mouseX - this.l - 44.0F, var1.mouseY - this.kY - 44.0F) <= 44.0;
      float var26 = this.C.m$0(var25, var9.dt);
      if (var26 > 0.01F) {
         var9.m$n(var26);
         var9.m$5(this.l + 44.0F, this.kY + 44.0F, 44.0F, -1727592695);
         var9.icon(57444, this.l + 44.0F, this.kY + 44.0F - 7.0F, 20.0F, -1);
         var9.m$14(InterRegular.SEMIBOLD, "Edit", this.l + 44.0F, this.kY + 44.0F + 15.0F, 11.0F, -1);
         var9.m$k();
      }

      ChooseAProfilePicture.status(var9, this.l, this.kY, 88.0F, var10.world != null ? -11870592 : -11646887, var19);
      if (var25) {
         var1.m$2(StandardCursors.POINTING_HAND);
         this.screen
            .tooltip()
            .m$1(
               this.C, "Profile picture", "Upload an image (or drop one onto the menu), or use your skin or initials."
            );
      }

      float var28;
      float var29;
      float var30;
      boolean var31;
      label168: {
         float var27 = this.l + 88.0F + 16.0F;
         var28 = var17 + 104.0F;
         this.k(var1, var27, var28 + 21.0F, var13);
         var29 = var28 + 45.0F;
         var30 = var27;
         var31 = var10.world != null;
         if (var31) {
            var9.m$y(var27, var29 - 3.5F, 7.0F, 7.0F, 3.5F, 3.0F, RenderHelper.m$e(-11870592, 0.7F));
            var9.m$5(var27 + 3.5F, var29, 3.5F, -11870592);
            var30 = var27 + (13.0F + var9.m$15(InterRegular.MEDIUM, "In game", var27 + 13.0F, var29, 12.0F, -11870592));
            if (true) {
               break label168;
            }

            int var8 = 0;
            Keybind.r = ++var8;
         }

         var30 += var9.m$15(InterRegular.MEDIUM, "In the menus", var30, var29, 12.0F, -5791816);
      }

      String var32 = !var31
         ? null
         : (
            !var10.isInSingleplayer() && var10.getCurrentServerEntry() != null
               ? var10.getCurrentServerEntry().address
               : "Singleplayer"
         );
      if (var32 != null) {
         var30 = this.k(var9, var30, var29);
         var9.icon(57683, var30 + 6.5F, var29, 13.0F, -11646887);
         var30 += 19.0F + var9.m$15(InterRegular.REGULAR, var32, var30 + 19.0F, var29, 12.0F, -9344641);
      }

      var30 = this.k(var9, var30, var29);
      LocalDate var33 = LocalDate.ofEpochDay(var11.firstSeenDay);
      var9.icon(58041, var30 + 6.5F, var29, 13.0F, -11646887);
      var9.m$15(
         InterRegular.REGULAR,
         "Joined " + var33.getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH) + " " + var33.getYear(),
         var30 + 19.0F,
         var29,
         12.0F,
         -9344641
      );
      var30 = var28 + 33.0F - 15.0F;
      float var49 = this.Z.m$2(var1, this.screen, var15, var30, 30.0F, var13);
      this.I.m$2(var1, this.screen, var49 - 8.0F, var30, 30.0F, var13);
      this.h = var28 + 62.0F;
      float var50 = this.h + 17.0F - 1.0F;
      float var51 = var14;
      int var34 = 0;

      while (var34 < 3) {
         String var35 = t[var34];
         float var36 = var9.width(InterRegular.MEDIUM, var35, 13.0F);
         String var37 = var34 == 2 ? String.valueOf(Singleplayer.m$3()) : null;
         float var38 = var37 == null ? 0.0F : var9.width(InterRegular.SEMIBOLD, var37, 10.5F) + 12.0F;
         float var39 = var36 + (var37 == null ? 0.0F : 7.0F + var38);
         this.k6[var34] = var51;
         this.U[var34] = var39;
         boolean var40 = var13 && this.k(var1, var34);
         float var41 = this.c[var34].m$0(var40, var9.dt);
         boolean var42 = var34 == this.x;
         var9.m$15(
            InterRegular.MEDIUM,
            var35,
            var51,
            var50,
            13.0F,
            var42 ? -790792 : RenderHelper.m$6(-9344641, -790792, var41)
         );
         if (var37 != null) {
            float var43 = var51 + var36 + 7.0F;
            var9.m$p(var43, var50 - 8.5F, var38, 17.0F, 6.0F, var42 ? UiHelper2.accent(0.14F) : 318767103);
            var9.m$14(
               InterRegular.SEMIBOLD, var37, var43 + var38 / 2.0F, var50, 10.5F, var42 ? UiHelper2.m$0() : -5791816
            );
         }

         if (var40 && !var42) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }

         var51 += var39 + 26.0F;
         var34++;
         if (false) {
            break;
         }
      }

      var9.m$p(var14, this.h + 34.0F - 1.0F, var16, 1.0F, 0.0F, 318767103);
      this.s.m$0(this.k6[this.x]);
      this.v.m$0(this.U[this.x]);
      if (!this.K) {
         this.s.snap(this.k6[this.x]);
         this.v.snap(this.U[this.x]);
         this.K = true;
      }

      label224: {
         float var52 = this.s.m$2(var9.dt);
         float var53 = this.v.m$2(var9.dt);
         var9.m$p(var52, this.h + 34.0F - 2.0F, var53, 2.0F, 1.0F, UiHelper2.accent());
         float var54 = this.h + 34.0F + 14.0F;
         float var55 = var3 + var5 - (this.screen.profileInPanel() ? 12.0F : 24.0F) - var54;
         this.u = Math.min(1.0F, this.u + var9.dt / 0.32F);
         if (this.km >= 0 && this.u < 0.45F) {
            float var56 = 1.0F - this.u / 0.45F;
            var9.m$n(var56);
            var9.m$m();
            var9.m$3();
            var9.m$1a(0.0F, -(1.0F - var56) * 4.0F);
            this.R[this.km].render(var1, var14, var54, var16, var55, false);
            var9.m$9();
            var9.m$j();
            var9.m$k();
            if (true) {
               break label224;
            }
         }

         float var57 = this.km >= 0 ? (this.u - 0.45F) / 0.55F : 1.0F;
         var57 = 1.0F - (1.0F - var57) * (1.0F - var57) * (1.0F - var57);
         var9.m$n(var57);
         var9.m$m();
         if (var57 < 0.999F) {
            var9.m$3();
            var9.m$1a(0.0F, (1.0F - var57) * 8.0F);
         }

         this.R[this.x].render(var1, var14, var54, var16, var55, var13 && var57 > 0.6F);
         if (var57 < 0.999F) {
            var9.m$9();
         }

         var9.m$j();
         var9.m$k();
      }

      this.k(var1, var6);
   }

   private boolean k(ComponentsHelper4 var1, int var2) {
      return var1.m$6(this.k6[var2] - 13.0F, this.h, this.U[var2] + 26.0F, 34.0F);
   }

   private float k(RenderHelper2 var1, float var2, float var3) {
      var1.m$5(var2 + 10.0F, var3, 1.5F, -11646887);
      return var2 + 20.0F;
   }

   private void k(ComponentsHelper4 var1, float var2, float var3, boolean var4) {
      boolean var7;
      label22: {
         RenderHelper2 var6 = var1.ui;
         this.b = var2;
         this.p = var3 - 18.0F;
         var7 = var4 && var1.m$6(var2, this.p, this.J, 36.0F);
         float var8 = this.Y.m$0(var7, var6.dt);
         if (ChooseAProfilePicture.m$4()) {
            float var9 = var6.m$15(InterRegular.BOLD, ChooseAProfilePicture.name(), var2, var3, 22.0F, -790792);
            float var10 = ComponentsHelper7.m$0(var6, "67+", var2 + var9 + 9.0F, var3, UiHelper2.m$0());
            float var11 = var2 + var9 + 9.0F + var10 + 10.0F;
            var6.m$n(var8);
            var6.icon(57529, var11 + 7.0F, var3, 13.0F, -5791816);
            var6.m$k();
            this.J = var11 + 14.0F - var2;
            if (true) {
               break label22;
            }
         }

         String var12 = "Connect your account";
         float var13 = 36.0F + var6.width(InterRegular.SEMIBOLD, var12, 14.0F) + 15.0F;
         var6.m$p(var2, var3 - 16.0F, var13, 32.0F, 10.0F, UiHelper2.accent(0.1F + 0.05F * var8));
         var6.m$12(var2, var3 - 16.0F, var13, 32.0F, 10.0F, 1.0F, UiHelper2.accent(0.3F + 0.2F * var8));
         var6.icon(57602, var2 + 13.0F + 7.5F, var3, 15.0F, UiHelper2.m$0());
         var6.m$15(InterRegular.SEMIBOLD, var12, var2 + 13.0F + 15.0F + 8.0F, var3, 14.0F, UiHelper2.m$0());
         ComponentsHelper7.m$0(var6, "67+", var2 + var13 + 10.0F, var3, UiHelper2.m$0());
         this.J = var13;
      }

      if (var7) {
         var1.m$2(StandardCursors.POINTING_HAND);
         if (ChooseAProfilePicture.m$4()) {
            this.screen
               .tooltip()
               .m$1(
                  this.Y,
                  "Your 67client username",
                  "Everyone sees it in the chat. Change it on " + this.screen.accountSite() + ", once a month."
               );
         } else {
            this.screen
               .tooltip()
               .m$1(
                  this.Y,
                  "Connect your 67client account",
                  "Claim your username on "
                     + this.screen.accountSite()
                     + " and type its code in the "
                     + this.screen.accountLinkTab()
                     + " tab."
               );
         }
      }
   }

   public void m$7() {
      this.j = false;
      UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.2F);
      if (ChooseAProfilePicture.m$4()) {
         this.screen.openAccountSite();
      } else {
         this.screen.openAccountLink();
      }
   }

   private void k(ComponentsHelper4 var1, MinecraftClient var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var7 = var1.ui;
      if (this.F == null) {
         this.F = new PlayerEntityModel(var2.getLoadedEntityModels().getModelPart(EntityModelLayers.PLAYER), false);
         this.Q = new PlayerEntityModel(var2.getLoadedEntityModels().getModelPart(new net.minecraft.client.render.entity.model.EntityModelLayer(net.minecraft.util.Identifier.ofVanilla("player_slim"), "main")), true);
      }

      float var8 = 104.0F;
      this.y = 200.0F;
      this.f = var3 + var5 - 150.0F - this.y / 2.0F;
      float var9 = this.f + this.y / 2.0F;
      boolean var10 = var6 && var1.m$6(this.f, var4, this.y, 104.0F);
      if (!this.S) {
         float var11 = var10 ? Math.max(-40.0F, Math.min(40.0F, (var1.mouseX - var9) / 5.0F)) : -18.0F;
         this.P = this.P * (float)Math.exp(-var7.dt * 4.0F);
         this.i = this.i + this.P * var7.dt;
         this.i = this.i + (var11 - this.i) * Math.min(1.0F, var7.dt * 3.0F);
      }

      if (var10 || this.S) {
         var1.m$2(this.S ? StandardCursors.RESIZE_ALL : StandardCursors.POINTING_HAND);
      }

      var7.m$y(var9 - 62.0F, var4 + 24.0F, 124.0F, 110.0F, 54.0F, 22.0F, 1191182336);
      if (!(var7.m$0() < 0.6F)) {
         SkinTextures var20 = UtilHelper.skin(var2.getGameProfile());
         PlayerEntityModel var12 = var20.model() == PlayerSkinType.SLIM ? this.Q : this.F;
         float var13 = var4 + 14.0F - 0.05F * var8;
         float var14 = var13 + 2.19F * var8;
         float var15 = var7.m$c(var9 - this.y / 2.0F, var13);
         float var16 = var7.m$d(var9 - this.y / 2.0F, var13);
         float var17 = var7.m$c(var9 + this.y / 2.0F, var14);
         float var18 = var7.m$d(var9 + this.y / 2.0F, var14);
         float var19 = (var17 - var15) / this.y;
         if (!(var19 <= 0.01F)) {
            var1.ui
               .m$b()
               .enableScissor(
                  Math.round(this.f), Math.round(var4), Math.round(this.f + this.y), Math.round(var4 + 104.0F - 1.0F)
               );
            var1.ui
               .m$b()
               .addPlayerSkin(
                  var12,
                  var20.body().texturePath(),
                  var8 * var19,
                  -4.0F,
                  this.i,
                  -1.0625F,
                  Math.round(var15),
                  Math.round(var16),
                  Math.round(var17),
                  Math.round(var18)
               );
            var1.ui.m$b().disableScissor();
         }
      }
   }

   private void k(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      float var5 = this.q.m$0(this.j, var4.dt);
      if (!(var5 < 0.01F)) {
         List var6 = Aurora.PRESETS;
         float var7 = 262.0F;
         float var8 = (var7 - 24.0F - 24.0F) / 4.0F;
         float var9 = (float)Math.ceil(var6.size() / 4.0);
         float var10 = 38.0F + var9 * 56.0F - 4.0F + 8.0F;
         this.kA = this.O + this.H - var7;
         this.m = this.r + 28.0F + 8.0F;
         var4.m$m();
         var4.m$3();
         var4.scale(0.95F + 0.05F * var5, this.kA + var7, this.m);
         var4.m$1a(0.0F, (1.0F - var5) * -4.0F);
         var4.m$n(var5);
         var4.m$y(this.kA, this.m + 12.0F, var7, var10, 12.0F, 18.0F, -1946157056);
         var4.m$p(this.kA, this.m, var7, var10, 12.0F, -98756825);
         var4.m$12(this.kA, this.m, var7, var10, 12.0F, 1.0F, 486539263);
         com.sixtyseven.ui.clickgui.stats.Singleplayer.m$6(var4, "Banner", this.kA + 12.0F, this.m + 20.0F);
         String var11 = ConfigHelper.m$8().banner;

         for (int var12 = 0; var12 < var6.size(); var12++) {
            Aurora.DataLA var13 = (Aurora.DataLA)var6.get(var12);
            float var14 = this.kA + 12.0F + var12 % 4 * (var8 + 8.0F);
            float var15 = this.m + 38.0F + var12 / 4 * 56;
            boolean var16 = var2 && var1.m$6(var14, var15, var8, 52.0F);
            float var17 = this.X[var12].m$0(var16, var4.dt);
            int[] var18 = Aurora.m$0(var13);
            float var19 = 2.0F * var17;
            var4.m$q(
               var14,
               var15 - var19,
               var8,
               34.0F,
               8.0F,
               RenderHelper.m$6(-15791082, var18[0], 0.75F),
               RenderHelper.m$6(-15791082, var18[1], 0.6F),
               RenderHelper.m$6(-15791082, var18[2], 0.65F),
               -15791082
            );
            boolean var20 = var13.id().equals(var11);
            if (var20) {
               var4.m$12(var14 - 2.0F, var15 - var19 - 2.0F, var8 + 4.0F, 38.0F, 10.0F, 2.0F, UiHelper2.m$0());
            } else {
               var4.m$12(var14, var15 - var19, var8, 34.0F, 8.0F, 1.0F, 352321535);
            }

            var4.m$14(
               var20 ? InterRegular.SEMIBOLD : InterRegular.REGULAR,
               var13.name(),
               var14 + var8 / 2.0F,
               var15 + 34.0F + 11.0F,
               10.5F,
               var20 ? -790792 : -9344641
            );
            if (var16) {
               var1.m$2(StandardCursors.POINTING_HAND);
            }
         }

         var4.m$k();
         var4.m$9();
         var4.m$j();
      }
   }

   private void X() {
      ArrayList var1 = new ArrayList();
      var1.add(
         new ComponentsHelper9.IconData(57847, "Upload image…", null, false, () -> ChooseAProfilePicture.m$0(var1x -> {
            if (var1x != null) {
               this.m$o(var1x);
            }
         }))
      );
      var1.add(
         new ComponentsHelper9.IconData(
            57759,
            "Use Minecraft skin",
            null,
            false,
            () -> {
               ChooseAProfilePicture.m$a();
               ComponentsHelper5.m$1(
                  ComponentsHelper5.EnumLB.GOOD, 57759, "Profile picture updated", "Using your Minecraft skin"
               );
            }
         )
      );
      var1.add(new ComponentsHelper9.IconData(57752, "Use initials", null, false, () -> {
         ChooseAProfilePicture.m$9();
         ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.GOOD, 57752, "Profile picture updated", "Using your initials");
      }));
      if (ChooseAProfilePicture.source().equals("image")) {
         var1.add(ComponentsHelper9.IconData.SEPARATOR);
         var1.add(
            new ComponentsHelper9.IconData(
               57742,
               "Remove picture",
               null,
               true,
               () -> {
                  ChooseAProfilePicture.m$7();
                  ComponentsHelper5.m$1(
                     ComponentsHelper5.EnumLB.OFF, 57742, "Picture removed", "Back to your Minecraft skin"
                  );
               }
            )
         );
      }

      this.screen.openMenu(new ComponentsHelper9(this.l, this.kY + 88.0F + 8.0F, false, var1));
   }

   private void k() {
      ArrayList var1 = new ArrayList();
      var1.add(
         ChooseAProfilePicture.m$4()
            ? new ComponentsHelper9.IconData(58876, "Change username", this.screen.accountSite(), false, this::m$7)
            : new ComponentsHelper9.IconData(57602, "Connect your account", null, false, this::m$7)
      );
      var1.add(new ComponentsHelper9.IconData(57444, "Change profile picture", null, false, this::X));
      var1.add(new ComponentsHelper9.IconData(57821, "Customize banner", null, false, () -> this.j = true));
      var1.add(ComponentsHelper9.IconData.SEPARATOR);
      var1.add(
         new ComponentsHelper9.IconData(
            57502,
            "Copy Minecraft UUID",
            null,
            false,
            () -> {
               MinecraftClient var0 = MinecraftClient.getInstance();
               var0.keyboard.setClipboard(var0.getGameProfile().id().toString());
               ComponentsHelper5.m$1(
                  ComponentsHelper5.EnumLB.INFO, 57477, "Copied your UUID", "Paste it anywhere with Ctrl V"
               );
            }
         )
      );
      var1.add(
         new ComponentsHelper9.IconData(
            57802,
            "Change skin",
            "minecraft.net",
            false,
            () -> {
               Util.getOperatingSystem().open("https://www.minecraft.net/msaprofile/mygames/editskin");
               ComponentsHelper5.m$1(
                  ComponentsHelper5.EnumLB.INFO, 57529, "Opened your browser", "minecraft.net · Change skin"
               );
            }
         )
      );
      this.screen.openMenu(new ComponentsHelper9(this.Z.x + this.Z.w, this.Z.y + this.Z.h + 6.0F, true, var1));
   }

   public void m$o(Path var1) {
      this.k(0);
      ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.INFO, 57590, "Opening " + var1.getFileName(), "Just a moment");
      ChooseAProfilePicture.m$5(var1, var1x -> {
         if (MinecraftClient.getInstance().currentScreen == this.screen) {
            this.screen.openModal(new ProfilePictureUpdated(var1x, () -> {}));
         }
      }, var0 -> {
         UiHelper.m$0(UiHelper.EnumLA.ERROR, 1.0F, 0.6F);
         ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.BAD, 57590, "Couldn't open that image", var0);
      });
   }

   @Override
   public boolean m$e(ComponentsHelper4 var1, int var2) {
      if (this.j) {
         List var9 = Aurora.PRESETS;
         float var5 = 53.0F;

         for (int var6 = 0; var6 < var9.size(); var6++) {
            float var7 = this.kA + 12.0F + var6 % 4 * (var5 + 8.0F);
            float var8 = this.m + 38.0F + var6 / 4 * 56;
            if (var1.m$6(var7, var8, var5, 52.0F)) {
               ConfigHelper.m$8().banner = ((Aurora.DataLA)var9.get(var6)).id();
               Config.m$n();
               UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.15F);
               return true;
            }
         }

         this.j = false;
         UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.2F, 0.6F);
         return true;
      } else if (var2 == 0 && var1.m$6(this.b, this.p, this.J, 36.0F)) {
         this.m$7();
         return true;
      } else if (!this.I.m$0(var1) && !this.Z.m$0(var1)) {
         if (var1.m$6(this.O, this.r, this.H, 28.0F)) {
            this.j = true;
            UiHelper.m$0(UiHelper.EnumLA.EXPAND, 1.25F, 0.7F);
            return true;
         } else if (var1.m$6(this.l, this.kY, 88.0F, 88.0F)) {
            this.X();
            return true;
         } else if (var2 == 0 && var1.m$6(this.f, this.W, this.y, 104.0F)) {
            this.S = true;
            this.A = var1.mouseX;
            this.screen.tooltip().m$0();
            return true;
         } else {
            for (int var4 = 0; var4 < 3; var4++) {
               if (this.k(var1, var4)) {
                  this.k(var4);
                  return true;
               }
            }

            return this.R[this.x].m$7(var1, var2);
         }
      } else {
         return true;
      }
   }

   @Override
   public void m$f(ComponentsHelper4 var1) {
      if (this.S) {
         float var2 = var1.mouseX - this.A;
         this.i += var2 * 0.9F;
         this.P = var2 * 40.0F;
         this.A = var1.mouseX;
      } else {
         this.R[this.x].m$8(var1);
      }
   }

   @Override
   public void m$g(ComponentsHelper4 var1, int var2) {
      this.S = false;
      this.I.m$1(var1);
      this.Z.m$1(var1);

      for (StatsHelper var7 : this.R) {
         var7.m$9(var1, var2);
         if (false) {
            break;
         }
      }
   }

   @Override
   public boolean m$h(ComponentsHelper4 var1, double var2) {
      return this.R[this.x].m$a(var1, var2);
   }

   @Override
   public boolean m$d(ComponentsHelper4 var1, int var2, int var3) {
      if (this.j && var2 == 256) {
         this.j = false;
         return true;
      } else {
         return this.R[this.x].m$6(var1, var2, var3);
      }
   }

   @Override
   public boolean m$3(ComponentsHelper4 var1, int var2) {
      return this.R[this.x].m$3(var1, var2);
   }

   @Override
   public boolean m$8() {
      return this.j || this.R[this.x].m$4();
   }

   public interface CallbackLA extends ComponentsInterface2 {
      boolean profileInPanel();

      String accountSite();

      String accountLinkTab();

      void openAccountSite();

      void openAccountLink();
   }
}
