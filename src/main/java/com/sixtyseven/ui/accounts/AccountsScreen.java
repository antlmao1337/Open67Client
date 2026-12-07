package com.sixtyseven.ui.accounts;

import com.mojang.authlib.GameProfile;
import com.sixtyseven.accounts.AccountsHelper;
import com.sixtyseven.accounts.TokenExpiredOrInvalid;
import com.sixtyseven.animation.AnimationHelper;
import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.config.Pink;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.profile.ChooseAProfilePicture;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsHelper8;
import com.sixtyseven.util.UtilHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public final class AccountsScreen extends Screen {
   private final @Nullable Screen A;
   private final ComponentsHelper4 L = new ComponentsHelper4();
   private final AnimationHelper a = new AnimationHelper(
      0.5F, 0.2F, AnimationInterface.OUT_QUART, AnimationInterface.IN_CUBIC
   );
   private final AnimationHelper U = new AnimationHelper(
      0.34F, 0.2F, AnimationInterface.OUT_QUART, AnimationInterface.IN_CUBIC
   );
   private final AnimationHelper2 j = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private final Map<Object, ComponentsHelper2> E = new HashMap<>();
   private boolean Q;
   private boolean r;
   private final ComponentsHelper8 P = new ComponentsHelper8();
   private final ComponentsHelper8 t = new ComponentsHelper8();
   private @Nullable ComponentsHelper8 i;
   private @Nullable String w;
   private float Z;
   private volatile boolean m;
   private @Nullable TokenExpiredOrInvalid v;
   private @Nullable String s;
   private float p;
   private float I;
   private float Y;
   private float q;
   private float C;
   private float f;
   private float g;
   private float z;
   private float y;
   private float d;
   private float l;
   private float T;
   private float K;
   private float k;
   private float u;
   private final List<Object[]> V = new ArrayList<>();
   private final List<Object[]> R = new ArrayList<>();
   private float B;
   private float x;
   private float c;
   private float D;
   private float e;
   private float J;
   private float X;
   private float n;
   private float G;
   private float O;
   private float F;
   private float N;
   private float o;
   private float h;
   private float M;
   private float S;
   private float b;

   public AccountsScreen(@Nullable Screen var1) {
      super(Text.literal("Accounts"));
      this.A = var1;
      this.a.m$4(true);
      this.P.placeholder = "Paste your access token";
      this.P.maxLength = 4096;
      boolean var2 = false;
      this.P.filter = var0 -> var0 >= 33 && var0 <= 126;
      this.P.onEnter = this::k;
      this.P.onEscape = () -> this.X((ComponentsHelper8)null);
      this.P.onChange = var1x -> this.w = null;
      this.t.placeholder = "Refresh token (optional)";
      this.t.maxLength = 4096;
      this.t.filter = var0 -> var0 >= 33 && var0 <= 126;
      this.t.onEnter = this::k;
      this.t.onEscape = () -> this.X((ComponentsHelper8)null);
      UiHelper.m$0(UiHelper.EnumLA.OPEN);
   }

   @Override
   protected void init() {
      this.L.layout();
   }

   private ComponentsHelper2 k(Object var1) {
      return this.E.computeIfAbsent(var1, var0 -> new ComponentsHelper2(20.0F, 12.0F));
   }

   private float k(Object var1, boolean var2, float var3) {
      return this.k(var1).m$0(var2, var3);
   }

   private void X(@Nullable ComponentsHelper8 var1) {
      this.i = var1;
      this.L.focus = var1;
      if (var1 != null) {
         var1.m$7();
      }
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      if (this.client.world == null) {
         this.renderPanoramaBackground(context, deltaTicks);
      }

      if (Pink.m$0().blur && Pink.m$0().blurStrength > 0) {
         context.applyBlur();
      }
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      ComponentsHelper4 var7 = this.L;
      var7.layout();
      Window var8 = this.client.getWindow();
      var7.m$a(this.client.mouse.getScaledX(var8), this.client.mouse.getScaledY(var8));
      RenderHelper2 var9 = var7.ui;
      var9.m$2(context, var7.base);
      var7.m$9();
      Pink var10 = Pink.m$0();
      AnimationHelper3.m$1(var10.animations, var10.animationSpeed);
      UiHelper2.m$f(var9.dt);
      UiHelper2.m$a(var10.panelOpacity);
      this.a.m$7(var9.dt);
      this.U.m$7(var9.dt);
      boolean var5 = false;
      this.Z = Math.max(0.0F, this.Z - var9.dt * 2.8F);
      float var11 = this.a.m$8();
      boolean var12 = !this.Q;
      var9.m$n(var11);
      var9.m$s(
         0.0F,
         0.0F,
         var7.width,
         var7.height,
         0.0F,
         RenderHelper.m$e(-16317174, 0.55F),
         RenderHelper.m$e(-16317174, 0.78F)
      );
      int var13 = RenderHelper.m$e(-16382966, 0.55F);
      var9.m$y(-420.0F, -200.0F, 420.0F, var7.height + 400.0F, 0.0F, 200.0F, var13);
      var9.m$y(var7.width, -200.0F, 420.0F, var7.height + 400.0F, 0.0F, 200.0F, var13);
      var9.m$k();
      this.Y = 500.0F;
      this.q = Math.min(var7.height - 120.0F, 560.0F);
      this.p = (var7.width - this.Y) / 2.0F;
      this.I = (var7.height - this.q) / 2.0F;
      var9.m$m();
      boolean var14 = var11 < 0.999F;
      if (var14) {
         var9.m$3();
         var9.scale(0.95F + 0.05F * var11, var7.width / 2.0F, var7.height / 2.0F);
         var9.m$1a(0.0F, (1.0F - var11) * 10.0F);
      }

      var9.m$n(var11);
      this.k(var7, var12);
      var9.m$k();
      if (var14) {
         var9.m$9();
      }

      var9.m$j();
      var9.m$n(var11);
      ComponentsHelper5.render(var9, var7.width - 22.0F, var7.height - 22.0F, var7.mouseX, var7.mouseY, var12);
      var9.m$k();
      var9.m$8();
      context.setCursor(var7.m$c());
      if (this.Q && this.a.m$2()) {
         this.client.setScreen(this.A);
      }

      if (var5) {
         int var6 = 0;
         Keybind.r = ++var6;
      }
   }

   private void k(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var3 = var1.ui;
      float var4 = this.p;
      float var5 = this.I;
      float var6 = this.Y;
      float var7 = this.q;
      ComponentsHelper7.m$7(var3, var4, var5, var6, var7, 20.0F, UiHelper2.m$c(), 1.0F);
      var3.m$p(var4 + 22.0F, var5 + 22.0F, 34.0F, 34.0F, 11.0F, UiHelper2.accent(0.14F));
      var3.icon(57764, var4 + 22.0F + 17.0F, var5 + 22.0F + 17.0F, 18.0F, UiHelper2.m$0());
      var3.text(InterRegular.SEMIBOLD, "Accounts", var4 + 68.0F, var5 + 24.0F, 16.0F, -790792);
      var3.text(
         InterRegular.REGULAR,
         "Play as your main account or switch with a token",
         var4 + 68.0F,
         var5 + 43.0F,
         11.5F,
         -9344641
      );
      this.C = var4 + var6 - 22.0F - 28.0F;
      this.f = var5 + 20.0F;
      float var8 = this.k("close", var2 && var1.m$6(this.C, this.f, 28.0F, 28.0F), var1.ui.dt);
      var3.m$p(this.C, this.f, 28.0F, 28.0F, 9.0F, RenderHelper.m$e(-1, 0.05F * var8));
      var3.icon(57778, this.C + 14.0F, this.f + 14.0F, 14.0F, RenderHelper.m$6(-9344641, -790792, var8));
      if (var2 && var1.m$6(this.C, this.f, 28.0F, 28.0F)) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      var3.m$p(var4, var5 + 68.0F, var6, 1.0F, 0.0F, 268435455);
      float var9 = var4 + 22.0F;
      float var10 = var5 + 80.0F;
      float var11 = var6 - 44.0F;
      float var12 = var7 - 80.0F - 20.0F;
      float var13 = this.U.m$8();
      if (var13 < 0.999F) {
         var3.m$n(1.0F - var13);
         var3.m$m();
         if (var13 > 0.001F) {
            var3.m$3();
            var3.scale(1.0F - 0.03F * var13, var4 + var6 / 2.0F, var10 + var12 / 2.0F);
            var3.m$1a(-var13 * 16.0F, 0.0F);
         }

         this.X(var1, var9, var10, var11, var12, var2 && !this.r);
         if (var13 > 0.001F) {
            var3.m$9();
         }

         var3.m$j();
         var3.m$k();
      }

      if (var13 > 0.001F) {
         var3.m$n(var13);
         var3.m$m();
         if (var13 < 0.999F) {
            var3.m$3();
            var3.scale(0.97F + 0.03F * var13, var4 + var6 / 2.0F, var10 + var12 / 2.0F);
            var3.m$1a((1.0F - var13) * 16.0F, 0.0F);
         }

         this.k(var1, var9, var10, var11, var12, var2 && this.r);
         if (var13 < 0.999F) {
            var3.m$9();
         }

         var3.m$j();
         var3.m$k();
      }
   }

   private void X(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      AccountsHelper var9 = AccountsHelper.m$1();
      var var10 = var9.m$0();
      this.u = 40.0F;
      float var11 = 12.0F;
      this.g = var2;
      this.z = var3;
      this.y = var4;
      this.d = var5 - this.u - var11;
      float var12 = 62.0F;
      float var13 = 8.0F;
      float var14 = Math.max(0.0F, this.l - this.d);
      this.j.target = Math.max(0.0F, Math.min(var14, this.j.target));
      float var15 = this.j.m$2(var8.dt);
      var1.m$8(var2, var3, var4, this.d);
      boolean var16 = var6 && var1.m$5();
      this.V.clear();
      this.R.clear();
      float var17 = var3 - var15;
      int var18 = 0;

      for (TokenExpiredOrInvalid var20 : var10) {
         this.k(var1, var20, var2, var17, var4, var12, var18++, var16);
         var17 += var12 + var13;
         if (false) {
            break;
         }
      }

      this.l = var17 + var15 - var3;
      var1.m$7();
      if (var15 > 1.0F) {
         var8.m$s(var2, var3, var4, 16.0F, 0.0F, -870770405, 1644827);
      }

      if (var14 - var15 > 1.0F) {
         var8.m$s(var2, var3 + this.d - 16.0F, var4, 16.0F, 0.0F, 1644827, -870770405);
      }

      this.T = var2;
      this.K = var3 + var5 - this.u;
      this.k = var4;
      float var22 = this.k("add", var6 && var1.m$6(this.T, this.K, this.k, this.u), var8.dt);
      var8.m$p(this.T, this.K, this.k, this.u, 11.0F, RenderHelper.m$e(-1, 0.04F + 0.03F * var22));
      var8.m$12(this.T, this.K, this.k, this.u, 11.0F, 1.0F, RenderHelper.m$6(352321535, UiHelper2.accent(0.4F), var22));
      float var23 = var8.width(InterRegular.SEMIBOLD, "Add an account", 12.5F);
      float var21 = this.T + (this.k - var23 - 20.0F) / 2.0F;
      var8.icon(57762, var21 + 8.0F, this.K + this.u / 2.0F, 15.0F, RenderHelper.m$6(-5791816, UiHelper2.m$0(), var22));
      var8.m$15(
         InterRegular.SEMIBOLD,
         "Add an account",
         var21 + 20.0F,
         this.K + this.u / 2.0F,
         12.5F,
         RenderHelper.m$6(-5791816, -790792, var22)
      );
      if (var6 && var1.m$6(this.T, this.K, this.k, this.u)) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }
   }

   private void k(
      ComponentsHelper4 var1,
      TokenExpiredOrInvalid var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      boolean var8
   ) {
      RenderHelper2 var10 = var1.ui;
      if (!(var4 + var6 < this.z) && !(var4 > this.z + this.d)) {
         AccountsHelper var11 = AccountsHelper.m$1();
         boolean var12 = var11.m$3(var2);
         boolean var13 = this.m && this.v == var2;
         boolean var14 = var8 && var1.m$6(var3, var4, var5, var6) && !var13;
         float var15 = this.k(var2, var14, var10.dt);
         int var16 = var12 ? UiHelper2.accent(0.1F) : RenderHelper.m$e(-1, 0.03F + 0.035F * var15);
         var10.m$p(var3, var4, var5, var6, 13.0F, var16);
         if (var12) {
            var10.m$12(var3, var4, var5, var6, 13.0F, 1.0F, UiHelper2.accent(0.4F));
         } else if (var15 > 0.01F) {
            var10.m$12(var3, var4, var5, var6, 13.0F, 1.0F, RenderHelper.m$e(-1, 0.06F * var15));
         }

         float var17 = 44.0F;
         float var18 = var3 + 11.0F;
         float var19 = var4 + (var6 - var17) / 2.0F;
         this.k(var10, var2, var18, var19, var17);
         int var20 = RenderHelper.m$6(
            -15265250, var12 ? RenderHelper.m$6(-15265250, UiHelper2.accent(), 0.25F) : -14936538, 1.0F
         );
         int var21 = var2.m$6() ? -11870592 : (var2.m$7() ? UiHelper2.m$0() : -495247);
         ChooseAProfilePicture.status(var10, var18, var19, var17, var21, var20);
         float var22 = var18 + var17 + 14.0F;
         String var23 = var2.m$3() ? var2.username() : "Token account";
         float var24 = var10.m$15(InterRegular.SEMIBOLD, var23, var22, var4 + 23.0F, 13.5F, -790792);
         if (!var2.m$6()) {
            float var25 = var22 + var24 + 8.0F;
            float var26 = var10.width(InterRegular.BOLD, "67", 9.0F) + 11.0F;
            var10.m$p(var25, var4 + 23.0F - 7.5F, var26, 15.0F, 5.0F, UiHelper2.accent(0.13F));
            var10.m$12(var25, var4 + 23.0F - 7.5F, var26, 15.0F, 5.0F, 1.0F, UiHelper2.accent(0.22F));
            var10.m$14(InterRegular.BOLD, "67", var25 + var26 / 2.0F, var4 + 23.0F, 9.0F, UiHelper2.m$0());
         }

         var10.m$15(InterRegular.REGULAR, this.k(var2), var22, var4 + 40.0F, 11.0F, -9344641);
         float var30 = var3 + var5 - 14.0F;
         if (var13) {
            this.k(var10, var30 - 12.0F, var4 + var6 / 2.0F, 9.0F);
         } else {
            label123: {
               if (var12) {
                  float var31 = var10.width(InterRegular.BOLD, "ACTIVE", 9.5F) + 18.0F;
                  var10.m$p(var30 - var31, var4 + var6 / 2.0F - 10.0F, var31, 20.0F, 6.0F, UiHelper2.accent(0.16F));
                  var10.m$14(
                     InterRegular.BOLD, "ACTIVE", var30 - var31 / 2.0F, var4 + var6 / 2.0F, 9.5F, UiHelper2.m$0()
                  );
                  if (true) {
                     break label123;
                  }
               }

               if (!var2.m$6()) {
                  float var32 = var30 - 30.0F;
                  float var27 = var4 + var6 / 2.0F - 15.0F;
                  boolean var28 = var8 && var1.m$6(var32, var27, 30.0F, 30.0F);
                  float var29 = this.k(var2.uuid() + "#x", var28, var10.dt);
                  if (var15 > 0.01F || var29 > 0.01F) {
                     var10.m$n(Math.max(var15, var29));
                     var10.m$p(var32, var27, 30.0F, 30.0F, 9.0F, RenderHelper.m$e(-495247, 0.12F * var29));
                     var10.icon(57742, var32 + 15.0F, var27 + 15.0F, 13.0F, RenderHelper.m$6(-9344641, -219739, var29));
                     var10.m$k();
                  }

                  this.R.add(new Object[]{var2, var32, var27, 30.0F, 30.0F});
                  if (var28) {
                     var1.m$2(StandardCursors.POINTING_HAND);
                  }

                  var30 = var32 - 6.0F;
               }

               if (var15 > 0.01F) {
                  var10.m$n(var15);
                  var10.icon(57417, var30 - 10.0F, var4 + var6 / 2.0F, 15.0F, -5791816);
                  var10.m$k();
               }
            }
         }

         if (var14) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }

         this.V.add(new Object[]{var2, var3, var4, var5, var6});
      }
   }

   private void k(RenderHelper2 var1, TokenExpiredOrInvalid var2, float var3, float var4, float var5) {
      if (var2.m$6()) {
         UtilHelper.m$0(var1, this.client.getGameProfile(), var3, var4, var5, var5 / 2.0F);
      } else {
         if (var2.m$3()) {
            try {
               UtilHelper.m$0(
                  var1, new GameProfile(UUID.fromString(var2.uuid()), var2.username()), var3, var4, var5, var5 / 2.0F
               );
               return;
            } catch (Exception var8) {
               ChooseAProfilePicture.initials(
                  var1, var3, var4, var5, var5 / 2.0F, var2.username(), -12434876, -14213069
               );
               if (true) {
                  return;
               }
            }
         }

         ChooseAProfilePicture.initials(var1, var3, var4, var5, var5 / 2.0F, "?", -12434876, -14213069);
      }
   }

   private String k(TokenExpiredOrInvalid var1) {
      if (this.m && this.v == var1 && this.s != null) {
         return this.s;
      } else if (var1.m$6()) {
         return AccountsHelper.m$1().m$3(var1) ? "Your main account" : "Your main account · tap to switch back";
      } else if (!var1.m$7()) {
         return var1.m$8() != null ? var1.m$8() : "Token expired";
      } else {
         return var1.m$4() ? "Token account · stays signed in" : "Token account";
      }
   }

   private void k(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      var8.text(InterRegular.SEMIBOLD, "Add a token account", var2, var3 + 4.0F, 13.5F, -790792);
      var var9 = ComponentsHelper7.m$c(
         var8,
         InterRegular.REGULAR,
         "Paste a Minecraft access token for one of your accounts. Add a refresh token too and it stays signed in. Saved on this PC, like the launcher keeps its accounts.",
         11.0F,
         var4
      );
      float var10 = var3 + 24.0F;

      for (String var12 : var9) {
         var8.text(InterRegular.REGULAR, var12, var2, var10, 11.0F, -9344641);
         var10 += 15.0F;
      }

      label68: {
         float var15 = 40.0F;
         this.F = 64.0F;
         float var16 = var10 + 10.0F;
         var8.text(InterRegular.MEDIUM, "Access token", var2, var16, 10.5F, -5791816);
         var16 += 18.0F;
         this.B = var2;
         this.x = var16;
         this.c = var4 - this.F - 8.0F;
         this.D = var15;
         this.k(var1, this.P, 57611, this.B, this.x, this.c, var15, var6, this.w != null);
         this.G = var2 + this.c + 8.0F;
         this.k(var1, "paste-token", this.G, var16, this.F, var15, this.P, var6);
         var16 += var15 + 12.0F;
         var8.text(InterRegular.MEDIUM, "Refresh token", var2, var16, 10.5F, -5791816);
         var8.m$15(
            InterRegular.REGULAR,
            "optional",
            var2 + var8.width(InterRegular.MEDIUM, "Refresh token", 10.5F) + 7.0F,
            var16 + 5.0F,
            10.0F,
            -11646887
         );
         var16 += 18.0F;
         this.e = var2;
         this.J = var16;
         this.X = var4 - this.F - 8.0F;
         this.n = var15;
         this.k(var1, this.t, 57669, this.e, this.J, this.X, var15, var6, false);
         this.O = var2 + this.X + 8.0F;
         this.k(var1, "paste-refresh", this.O, var16, this.F, var15, this.t, var6);
         var16 += var15 + 14.0F;
         if (this.m && this.s != null) {
            this.k(var8, var2 + 8.0F, var16 + 6.0F, 7.0F);
            var8.m$15(InterRegular.REGULAR, this.s, var2 + 22.0F, var16 + 6.0F, 11.5F, -5791816);
            if (true) {
               break label68;
            }
         }

         if (this.w != null) {
            var8.icon(57476, var2 + 8.0F, var16 + 6.0F, 13.0F, -219739);
            var8.m$15(InterRegular.REGULAR, this.w, var2 + 22.0F, var16 + 6.0F, 11.5F, -219739);
         }
      }

      this.M = 34.0F;
      this.o = var3 + var5 - this.M;
      this.h = Math.max(120.0F, ComponentsHelper7.m$2(var8, 57452, "Validate & add", this.M));
      this.N = var2 + var4 - this.h;
      this.b = ComponentsHelper7.m$2(var8, 0, "Back", this.M);
      this.S = this.N - 8.0F - this.b;
      float var13 = this.k("confirm", var6 && !this.m && var1.m$6(this.N, this.o, this.h, this.M), var8.dt);
      float var14 = this.k("cancel", var6 && var1.m$6(this.S, this.o, this.b, this.M), var8.dt);
      ComponentsHelper7.m$1(var1, this.S, this.o, this.b, this.M, 9.0F, 0, "Back", 3, var14, 0.0F);
      var8.m$n(this.m ? 0.5F : 1.0F);
      ComponentsHelper7.m$1(var1, this.N, this.o, this.h, this.M, 9.0F, 57452, "Validate & add", 1, var13, 0.0F);
      var8.m$k();
      if (var6 && !this.m && (var1.m$6(this.N, this.o, this.h, this.M) || var1.m$6(this.S, this.o, this.b, this.M))) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }
   }

   private void k(
      ComponentsHelper4 var1,
      ComponentsHelper8 var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      boolean var8,
      boolean var9
   ) {
      RenderHelper2 var10 = var1.ui;
      float var11 = this.k((Object)("focus-" + var2.hashCode())).m$0(this.i == var2, var10.dt);
      float var12 = var4 + (var2 == this.P ? (float)Math.sin(this.Z * 20.0F) * 5.0F * this.Z : 0.0F);
      int var13 = var9 ? RenderHelper.m$e(-495247, 0.6F) : RenderHelper.m$6(318767103, UiHelper2.accent(0.6F), var11);
      var10.m$p(var12, var5, var6, var7, 10.0F, 1107296256);
      var10.m$12(var12, var5, var6, var7, 10.0F, 1.0F, var13);
      var10.icon(var3, var12 + 18.0F, var5 + var7 / 2.0F, 13.0F, RenderHelper.m$6(-11646887, UiHelper2.m$0(), var11));
      var2.render(
         var1,
         InterRegular.REGULAR,
         12.0F,
         var12 + 34.0F,
         var5 + var7 / 2.0F,
         var6 - 46.0F,
         var7,
         this.i == var2,
         -790792
      );
      if (var8 && var1.m$6(var4, var5, var6, var7)) {
         var1.m$2(StandardCursors.IBEAM);
      }
   }

   private void k(
      ComponentsHelper4 var1,
      String var2,
      float var3,
      float var4,
      float var5,
      float var6,
      ComponentsHelper8 var7,
      boolean var8
   ) {
      RenderHelper2 var9 = var1.ui;
      float var10 = this.k(var2, var8 && var1.m$6(var3, var4, var5, var6), var9.dt);
      var9.m$p(var3, var4, var5, var6, 10.0F, RenderHelper.m$e(-1, 0.05F + 0.04F * var10));
      var9.m$12(var3, var4, var5, var6, 10.0F, 1.0F, 318767103);
      var9.icon(
         57477, var3 + var5 / 2.0F - 17.0F, var4 + var6 / 2.0F, 13.0F, RenderHelper.m$6(-9344641, -790792, var10)
      );
      var9.m$15(
         InterRegular.MEDIUM,
         "Paste",
         var3 + var5 / 2.0F - 6.0F,
         var4 + var6 / 2.0F,
         11.0F,
         RenderHelper.m$6(-9344641, -790792, var10)
      );
      if (var8 && var1.m$6(var3, var4, var5, var6)) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }
   }

   private void k(RenderHelper2 var1, float var2, float var3, float var4) {
      float var5 = var1.time * 4.0F;
      var1.m$t(var2, var3, var4, 2.0F, 587202559);
      var1.m$1(var2, var3, var4, 2.0F, var5 % (float) (Math.PI * 2), 1.8F, UiHelper2.m$0());
   }

   private void b() {
      this.r = true;
      this.U.m$4(true);
      this.w = null;
      this.P.m$9("");
      this.t.m$9("");
      this.X(this.P);
      UiHelper.m$0(UiHelper.EnumLA.EXPAND, 1.1F, 0.8F);
   }

   private void X() {
      this.r = false;
      this.U.m$4(false);
      this.X((ComponentsHelper8)null);
      this.w = null;
      UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.1F, 0.8F);
   }

   private void k(ComponentsHelper8 var1) {
      String var2 = this.client.keyboard.getClipboard();
      if (var2 != null && !var2.isBlank()) {
         var1.m$9(var2.trim());
         this.w = null;
         UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.2F, 0.7F);
      }
   }

   private void X(TokenExpiredOrInvalid var1) {
      AccountsHelper var2 = AccountsHelper.m$1();
      if (!this.m && !var2.m$3(var1)) {
         this.m = true;
         this.v = var1;
         this.s = var1.m$6() ? "Switching back…" : "Signing in…";
         UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.0F, 0.7F);
         CompletableFuture.runAsync(
            () -> {
               boolean var3 = var1.m$9();
               this.client
                  .execute(
                     () -> {
                        this.m = false;
                        this.v = null;
                        this.s = null;
                        if (var3) {
                           var2.m$7(var1);
                           UiHelper.m$0(UiHelper.EnumLA.SUCCESS, 1.1F, 0.8F);
                           ComponentsHelper5.m$1(
                              ComponentsHelper5.EnumLB.GOOD,
                              57760,
                              "Playing as " + var1.username(),
                              var1.m$6() ? "Your main account" : "Switched with a token"
                           );
                        } else {
                           UiHelper.m$0(UiHelper.EnumLA.ERROR, 1.1F, 0.6F);
                           ComponentsHelper5.m$1(
                              ComponentsHelper5.EnumLB.BAD,
                              57476,
                              "Couldn't switch",
                              var1.m$8() != null ? var1.m$8() : "Try again"
                           );
                        }
                     }
                  );
            }
         );
      }
   }

   private void k() {
      if (!this.m) {
         String var1 = this.P.text().trim();
         String var2 = this.t.text().trim();
         if (var1.isEmpty()) {
            this.k("Paste an access token first");
         } else {
            this.m = true;
            this.s = "Checking the token…";
            this.w = null;
            TokenExpiredOrInvalid var3 = new TokenExpiredOrInvalid(var1, var2.isEmpty() ? null : var2);
            CompletableFuture.runAsync(
               () -> {
                  boolean var2x = var3.m$1();
                  this.client
                     .execute(
                        () -> {
                           this.m = false;
                           this.s = null;
                           if (var2x) {
                              AccountsHelper var4 = AccountsHelper.m$1();

                              try {
                                 var4.add(var3);
                              } catch (IllegalStateException var6) {
                                 this.k(var6.getMessage());
                                 return;
                              }

                              UiHelper.m$0(UiHelper.EnumLA.SUCCESS, 1.15F, 0.8F);
                              ComponentsHelper5.m$1(
                                 ComponentsHelper5.EnumLB.GOOD,
                                 57760,
                                 "Added " + var3.username(),
                                 var3.m$4() ? "Stays signed in" : "Ready to switch to"
                              );
                              this.X();
                              this.j.target = 1000000.0F;
                              if (true) {
                                 return;
                              }
                           }

                           this.k(var3.m$8() != null ? var3.m$8() : "That token didn't work");
                        }
                     );
               }
            );
         }
      }
   }

   private void k(String var1) {
      this.w = var1;
      this.Z = 1.0F;
      UiHelper.m$0(UiHelper.EnumLA.ERROR, 1.2F, 0.5F);
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      ComponentsHelper4 var4 = this.L;
      var4.m$a(click.x(), click.y());
      int var5 = click.button();
      if (this.Q || var5 != 0) {
         return true;
      } else if (var4.m$6(this.C, this.f, 28.0F, 28.0F)) {
         this.close();
         return true;
      } else if (!this.r) {
         if (this.m) {
            return true;
         } else if (var4.m$6(this.T, this.K, this.k, this.u)) {
            this.b();
            return true;
         } else {
            for (Object[] var7 : this.R) {
               if (var4.m$6((Float)var7[1], (Float)var7[2], (Float)var7[3], (Float)var7[4])) {
                  this.k_void((TokenExpiredOrInvalid)var7[0]);
                  return true;
               }
            }

            for (Object[] var10 : this.V) {
               if (var4.m$6((Float)var10[1], (Float)var10[2], (Float)var10[3], (Float)var10[4])
                  && var4.mouseY >= this.z
                  && var4.mouseY <= this.z + this.d) {
                  TokenExpiredOrInvalid var8 = (TokenExpiredOrInvalid)var10[0];
                  if (AccountsHelper.m$1().m$3(var8)) {
                     this.close();
                  } else {
                     this.X(var8);
                  }

                  return true;
               }
            }

            return true;
         }
      } else {
         if (var4.m$6(this.B, this.x, this.c, this.D)) {
            this.X(this.P);
            this.P.m$4(var4.mouseX, ComponentsHelper4.m$b());
            if (true) {
               return true;
            }
         }

         if (var4.m$6(this.e, this.J, this.X, this.n)) {
            this.X(this.t);
            this.t.m$4(var4.mouseX, ComponentsHelper4.m$b());
            if (true) {
               return true;
            }
         }

         if (var4.m$6(this.G, this.x, this.F, this.D)) {
            this.k(this.P);
         } else if (var4.m$6(this.O, this.J, this.F, this.n)) {
            this.k(this.t);
         } else if (!this.m && var4.m$6(this.N, this.o, this.h, this.M)) {
            this.k();
         } else if (var4.m$6(this.S, this.o, this.b, this.M)) {
            this.X();
         } else {
            this.X((ComponentsHelper8)null);
         }

         return true;
      }
   }

   private void k_void(TokenExpiredOrInvalid var1) {
      try {
         AccountsHelper.m$1().m$5(var1);
      } catch (IllegalStateException var3) {
         ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.BAD, 57476, "Couldn't remove account", var3.getMessage());
         return;
      }

      this.E.remove(var1);
      UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.0F, 0.8F);
      ComponentsHelper5.m$1(
         ComponentsHelper5.EnumLB.OFF,
         57761,
         "Removed " + (var1.m$3() ? var1.username() : "account"),
         "Taken off this PC"
      );
   }

   @Override
   public boolean mouseReleased(Click click) {
      this.L.m$a(click.x(), click.y());
      this.P.m$6();
      this.t.m$6();
      return true;
   }

   @Override
   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      this.L.m$a(click.x(), click.y());
      if (this.i == this.P) {
         this.P.m$5(this.L.mouseX);
      } else if (this.i == this.t) {
         this.t.m$5(this.L.mouseX);
      }

      return true;
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      this.L.m$a(mouseX, mouseY);
      if (!this.r) {
         this.j.target -= (float)verticalAmount * 46.0F;
      }

      return true;
   }

   @Override
   public boolean keyPressed(KeyInput input) {
      int var3 = input.key();
      int var4 = ComponentsHelper4.m$4(input.modifiers());
      if (this.Q) {
         return true;
      } else {
         if (this.i != null) {
            if (var3 == 256) {
               this.X((ComponentsHelper8)null);
               return true;
            }

            if (this.i.m$3(var3, var4)) {
               return true;
            }
         }

         if (var3 == 256) {
            if (this.r) {
               this.X();
            } else {
               this.close();
            }

            return true;
         } else {
            return true;
         }
      }
   }

   @Override
   public boolean charTyped(CharInput input) {
      if (this.i != null) {
         this.i.m$0(input.codepoint());
      }

      return true;
   }

   @Override
   public void close() {
      if (!this.Q) {
         this.Q = true;
         this.a.m$4(false);
         UiHelper.m$0(UiHelper.EnumLA.CLOSE);
      }
   }

   @Override
   public boolean shouldPause() {
      return false;
   }

   @Override
   public boolean shouldCloseOnEsc() {
      return false;
   }

   public static void open() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      var0.setScreen(new AccountsScreen(var0.currentScreen));
   }
}
