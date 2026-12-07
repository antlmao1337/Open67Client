package com.sixtyseven.ui.clickgui.stats;

import com.mojang.authlib.GameProfile;
import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.config.Pink;
import com.sixtyseven.profile.ChooseAProfilePicture;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.social.SocialHelper2;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsHelper8;
import com.sixtyseven.ui.components.ComponentsHelper9;
import com.sixtyseven.ui.components.ComponentsInterface2;
import com.sixtyseven.util.UtilHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.network.PlayerListEntry;
import org.jspecify.annotations.Nullable;

public final class Minecraft extends StatsHelper {
   private static final float g = 50.0F;
   private static final float K = 28.0F;
   private static final int[] e = new int[]{-9583725, -7553819, -1461404, -4739866, -1863794, -1663559, -790792};
   private final ComponentsHelper8 n = new ComponentsHelper8();
   private final ComponentsHelper8 m = new ComponentsHelper8();
   private final StatsHelper2 E = new StatsHelper2("Minecraft", "67client");
   private final AnimationHelper2 r = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private final AnimationHelper2 u = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private final Map<Object, ComponentsHelper2> z = new HashMap<>();
   private final ComponentsHelper2 Q = new ComponentsHelper2();
   private final ComponentsHelper2 P = new ComponentsHelper2(14.0F, 10.0F);
   private final ComponentsHelper2 A = new ComponentsHelper2(14.0F, 10.0F);
   private final AnimationHelper2 Z = new AnimationHelper2(Pink.m$0().friendMiddleClick ? 1.0F : 0.0F, 520.0F, 28.0F);
   private final AnimationHelper2 D = new AnimationHelper2(Pink.m$0().friendProtect ? 1.0F : 0.0F, 520.0F, 28.0F);
   private final ComponentsHelper2 S = new ComponentsHelper2(16.0F, 14.0F);
   private final AnimationHelper2 R = new AnimationHelper2(Pink.m$0().friendHighlight ? 1.0F : 0.0F, 520.0F, 28.0F);
   private @Nullable ComponentsHelper8 w;
   private String y;
   private float a;
   private boolean C;
   private float B;
   private float l;
   private float v;
   private float i;
   private float p;
   private float b;
   private float o;
   private float V;
   private float h;
   private float c;
   private float I;
   private float x;
   private float N;
   private float M;
   private float X;
   private float W;
   private float O;
   private float f;
   private float t;
   private float J;
   private float q;
   private float F;
   private float U;
   private float Y;
   private float L;
   private final List<Object[]> s = new ArrayList<>();
   private final List<Object[]> G = new ArrayList<>();

   public Minecraft(ComponentsInterface2 var1) {
      super(var1);
      this.n.placeholder = "Search friends";
      this.n.maxLength = 24;
      this.n.onEscape = () -> this.k((ComponentsHelper8)null);
      this.m.placeholder = "Minecraft name";
      this.m.maxLength = 24;
      this.m.filter = var0 -> var0 > 32 && var0 != 127 && var0 < 65536;
      this.m.onEnter = this::k_void;
      this.m.onEscape = () -> this.k((ComponentsHelper8)null);
      this.m.onChange = var1x -> this.y = null;
   }

   @Override
   public void m$b() {
      super.m$b();
      com.sixtyseven.social.Singleplayer.m$b();
   }

   public void m$5() {
      this.k(this.m);
      this.m.m$8();
   }

   public void m$c(boolean var1) {
      this.E.selected = var1 ? 1 : 0;
   }

   private void k(@Nullable ComponentsHelper8 var1) {
      this.w = var1;
      if (var1 != null) {
         var1.m$7();
      }
   }

   private SocialHelper2.EnumLA k() {
      return this.E.selected == 1 ? SocialHelper2.EnumLA.ACCOUNT : SocialHelper2.EnumLA.MINECRAFT;
   }

   private void k_void() {
      String var2 = this.m.text().trim();
      SocialHelper2.EnumLA var3 = this.k();
      if (var2.isEmpty()) {
         this.k((String)null);
      } else {
         switch (com.sixtyseven.social.Singleplayer.add(var2, var3)) {
            case INVALID:
               this.k(
                  var3 == SocialHelper2.EnumLA.ACCOUNT
                     ? "Use 3–24 letters, numbers, spaces, dots, dashes or _"
                     : "Minecraft names are 2–16 letters, numbers or _"
               );
               break;
            case ALREADY:
               this.k(var2 + " is already on your list");
               break;
            default:
               this.m.m$9("");
               this.y = null;
               UiHelper.m$0(UiHelper.EnumLA.SUCCESS, 1.15F, 0.8F);
               ComponentsHelper5.m$1(
                  ComponentsHelper5.EnumLB.GOOD,
                  57760,
                  "Added " + var2,
                  var3 != SocialHelper2.EnumLA.ACCOUNT
                     ? "You'll see when they're online"
                     : (
                        com.sixtyseven.social.Singleplayer.accounts().online()
                           ? "On your friends list, on every PC"
                           : "Goes on your account once you're connected"
                     )
               );
         }
      }
   }

   private void k(@Nullable String var1) {
      this.y = var1;
      this.a = 1.0F;
      UiHelper.m$0(UiHelper.EnumLA.ERROR, 1.2F, 0.5F);
   }

   private float k(Object var1, boolean var2, float var3) {
      return this.k(var1).m$0(var2, var3);
   }

   private ComponentsHelper2 k(Object var1) {
      return this.z.computeIfAbsent(var1, var0 -> new ComponentsHelper2(20.0F, 12.0F));
   }

   @Override
   public void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var7 = var1.ui;
      this.shown = this.shown + var7.dt;
      this.a = Math.max(0.0F, this.a - var7.dt * 2.8F);
      float var8 = 330.0F;
      float var9 = var4 - var8 - 12.0F;
      boolean var10 = this.C;
      var7.m$n(this.m$1(0.0F));
      this.X(var1, var2, var3, var9, var5, var6 && !var10);
      var7.m$k();
      var7.m$n(this.m$1(0.06F));
      float var11 = this.k(var1, var2 + var9 + 12.0F, var3, var8, var6 && !var10);
      var7.m$k();
      var7.m$n(this.m$1(0.12F));
      this.k(var1, var2 + var9 + 12.0F, var3 + var11 + 12.0F, var8, var5 - var11 - 12.0F, var6 && !var10);
      var7.m$k();
      this.k(var1, var6);
   }

   private void X(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      Singleplayer.m$0(var8, var2, var3, var4, var5);
      this.I = var2 + 40.0F;
      this.x = var3;
      this.N = var4 - 56.0F;
      float var9 = this.A.m$0(this.w == this.n, var8.dt);
      var8.icon(57681, var2 + 22.0F, var3 + 21.0F, 14.0F, RenderHelper.m$6(-9344641, UiHelper2.m$0(), var9));
      this.n.render(var1, InterRegular.REGULAR, 12.5F, this.I, var3 + 21.0F, this.N, 30.0F, this.w == this.n, -790792);
      if (var6 && var1.m$6(var2, var3, var4, 42.0F)) {
         var1.m$2(StandardCursors.IBEAM);
      }

      var8.m$p(var2, var3 + 42.0F, var4, 1.0F, 0.0F, 268435455);
      if (var9 > 0.01F) {
         var8.m$p(var2 + 16.0F, var3 + 41.0F, (var4 - 32.0F) * var9, 1.0F, 0.0F, UiHelper2.accent(0.6F * var9));
      }

      this.J = var3 + var5 - 46.0F;
      this.B = var2;
      this.l = var3 + 43.0F;
      this.v = var4;
      this.i = this.J - this.l;
      String var10 = this.n.text().trim().toLowerCase(Locale.ROOT);
      ArrayList<SocialHelper2> var11 = new ArrayList<>();
      ArrayList<SocialHelper2> var12 = new ArrayList<>();

      for (SocialHelper2 var14 : com.sixtyseven.social.Singleplayer.m$1()) {
         if (var10.isEmpty() || var14.name.toLowerCase(Locale.ROOT).contains(var10)) {
            (var14.online ? var11 : var12).add(var14);
         }
      }

      float var29 = Math.max(0.0F, this.p - this.i);
      this.r.target = Math.max(0.0F, Math.min(var29, this.r.target));
      float var30 = this.r.m$2(var8.dt);
      var1.m$8(var2, this.l, var4, this.i);
      boolean var15 = var6 && var1.m$5();
      this.s.clear();
      float var16 = this.l + 4.0F - var30;
      int var17 = 0;
      if (!var11.isEmpty()) {
         var16 = this.k(var8, "Online", var11.size(), var2, var16);

         for (SocialHelper2 var19 : var11) {
            var16 = this.k(var1, var19, var2 + 8.0F, var16, var4 - 16.0F, var17++, var15);
         }
      }

      if (!var12.isEmpty()) {
         var16 = this.k(var8, var11.isEmpty() ? "Friends" : "Offline", var12.size(), var2, var16);

         for (SocialHelper2 var34 : var12) {
            var16 = this.k(var1, var34, var2 + 8.0F, var16, var4 - 16.0F, var17++, var15);
         }
      }

      this.p = var16 + var30 - this.l + 6.0F;
      if (var11.isEmpty() && var12.isEmpty()) {
         boolean var32 = com.sixtyseven.social.Singleplayer.m$3() == 0;
         float var35 = this.l + this.i / 2.0F;
         var8.m$p(var2 + var4 / 2.0F - 28.0F, var35 - 54.0F, 56.0F, 56.0F, 18.0F, UiHelper2.accent(0.1F));
         var8.icon(var32 ? '\ue1a4' : '\ue579', var2 + var4 / 2.0F, var35 - 26.0F, 26.0F, UiHelper2.m$0());
         var8.m$14(
            InterRegular.SEMIBOLD,
            var32 ? "No friends yet" : "No one called \"" + this.n.text().trim() + "\"",
            var2 + var4 / 2.0F,
            var35 + 16.0F,
            13.5F,
            -790792
         );
         var8.m$14(
            InterRegular.REGULAR,
            var32
               ? "Add someone by name, or middle-click a player in game."
               : "Check the spelling or add them on the right.",
            var2 + var4 / 2.0F,
            var35 + 35.0F,
            11.5F,
            -9344641
         );
      }

      var1.m$7();
      if (var30 > 1.0F) {
         var8.m$s(var2 + 1.0F, this.l, var4 - 2.0F, 18.0F, 0.0F, -870770405, 1644827);
      }

      if (var29 - var30 > 1.0F) {
         var8.m$s(var2 + 1.0F, this.J - 18.0F, var4 - 2.0F, 18.0F, 0.0F, 1644827, -870770405);
      }

      var8.m$p(var2, this.J, var4, 1.0F, 0.0F, 268435455);
      float var33 = this.J + 23.0F;
      Pink var36 = Pink.m$0();
      this.q = var2 + 16.0F;
      this.Z.m$0(var36.friendMiddleClick ? 1.0F : 0.0F);
      float var20 = this.Z.m$2(var8.dt);
      float var21 = this.k("middle", var6 && var1.m$6(this.q, var33 - 10.0F, 200.0F, 20.0F), var8.dt);
      ComponentsHelper7.m$8(var8, this.q, var33 - 8.5F, var20, var20, var21, 0.0F);
      float var22 = this.q
         + 38.0F
         + var8.m$15(InterRegular.REGULAR, "Middle-click players to add", this.q + 38.0F, var33, 11.5F, -5791816);
      this.F = var22 + 20.0F;
      this.D.m$0(var36.friendProtect ? 1.0F : 0.0F);
      float var23 = this.D.m$2(var8.dt);
      float var24 = this.k("protect", var6 && var1.m$6(this.F, var33 - 10.0F, 150.0F, 20.0F), var8.dt);
      ComponentsHelper7.m$8(var8, this.F, var33 - 8.5F, var23, var23, var24, 0.0F);
      var8.m$15(InterRegular.REGULAR, "Can't hit friends", this.F + 38.0F, var33, 11.5F, -5791816);
      float var25 = 26.0F;
      this.U = var2 + var4 - 16.0F - var25;
      float var26 = var8.width(InterRegular.REGULAR, "Friend colour", 11.5F);
      boolean var27 = var6 && var1.m$6(this.U - var26 - 10.0F, var33 - 10.0F, var26 + 10.0F + var25, 20.0F);
      float var28 = this.k("swatch", var27 || this.C, var8.dt);
      var8.m$17(
         InterRegular.REGULAR,
         "Friend colour",
         this.U - 8.0F,
         var33,
         11.5F,
         RenderHelper.m$6(-9344641, -790792, var28),
         false
      );
      var8.m$p(this.U, var33 - 8.0F, var25, 16.0F, 5.0F, com.sixtyseven.social.Singleplayer.color());
      var8.m$12(this.U, var33 - 8.0F, var25, 16.0F, 5.0F, 1.0F, RenderHelper.m$6(872415231, -2130706433, var28));
      if (var6 && (var1.m$6(this.q, var33 - 10.0F, 200.0F, 20.0F) || var1.m$6(this.F, var33 - 10.0F, 150.0F, 20.0F))
         || var27) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      if (var6 && var1.m$6(this.F, var33 - 10.0F, 150.0F, 20.0F)) {
         this.screen
            .tooltip()
            .m$1(
               this.k((Object)"protect"),
               "Can't hit friends",
               "Your attacks won't land on friends, so team fights stay friendly."
            );
      } else if (var6 && var1.m$6(this.q, var33 - 10.0F, 200.0F, 20.0F)) {
         this.screen
            .tooltip()
            .m$1(
               this.k((Object)"middle"),
               "Middle-click players",
               "Point at a player and press the middle mouse button to add or remove them."
            );
      }
   }

   private float k(RenderHelper2 var1, String var2, int var3, float var4, float var5) {
      float var6 = Singleplayer.m$6(var1, var2, var4 + 16.0F, var5 + 15.0F);
      var1.m$15(InterRegular.BOLD, String.valueOf(var3), var4 + 16.0F + var6 + 6.0F, var5 + 15.0F, 9.8F, -9344641);
      return var5 + 28.0F;
   }

   private float k(
      ComponentsHelper4 var1, SocialHelper2 var2, float var3, float var4, float var5, int var6, boolean var7
   ) {
      RenderHelper2 var8 = var1.ui;
      if (!(var4 > this.l + this.i) && !(var4 + 50.0F < this.l)) {
         float var9 = this.m$1(0.04F + var6 * 0.03F);
         boolean var10 = var7 && var1.m$6(var3, var4, var5, 50.0F);
         float var11 = this.k(var2, var10, var8.dt);
         var8.m$n(var9);
         var8.m$m();
         if (var9 < 0.999F) {
            var8.m$3();
            var8.m$1a(0.0F, (1.0F - var9) * 8.0F);
         }

         if (var11 > 0.01F) {
            var8.m$p(var3, var4, var5, 50.0F, 10.0F, RenderHelper.m$e(-1, 0.045F * var11));
         }

         float var12 = var3 + 8.0F;
         float var13 = var4 + 8.0F;
         head(var8, var2, var12, var13, 34.0F);
         int var14 = RenderHelper.m$6(-15066596, -14606045, var11);
         int var15 = var2.online ? -11870592 : (var2.account() ? -2055622 : -11646887);
         ChooseAProfilePicture.status(var8, var12, var13, 34.0F, var15, var14);
         float var16 = var12 + 34.0F + 12.0F;
         boolean var17 = var2.account() && !com.sixtyseven.social.Singleplayer.accounts().online();
         float var18 = var8.m$15(
            InterRegular.SEMIBOLD, var2.name, var16, var4 + 18.0F, 13.0F, var17 ? -5791816 : -790792
         );
         if (var2.account()) {
            float var19 = var16 + var18 + 7.0F;
            float var20 = var8.width(InterRegular.BOLD, "67", 9.0F) + 10.0F;
            var8.m$p(var19, var4 + 18.0F - 7.5F, var20, 15.0F, 5.0F, UiHelper2.accent(0.13F));
            var8.m$12(var19, var4 + 18.0F - 7.5F, var20, 15.0F, 5.0F, 1.0F, UiHelper2.accent(0.22F));
            var8.m$14(InterRegular.BOLD, "67", var19 + var20 / 2.0F, var4 + 18.0F, 9.0F, UiHelper2.m$0());
         }

         var8.m$15(
            InterRegular.REGULAR,
            var8.m$7(InterRegular.REGULAR, k(var2), 11.0F, var5 - 46.0F - 60.0F),
            var16,
            var4 + 34.0F,
            11.0F,
            var17 ? -11646887 : -9344641
         );
         float var23 = var3 + var5 - 8.0F - 30.0F;
         float var24 = var4 + 10.0F;
         boolean var21 = var7 && var1.m$6(var23, var24, 30.0F, 30.0F);
         float var22 = this.k(var2.name + "#x", var21, var8.dt);
         if (var11 > 0.01F) {
            var8.m$n(var11);
            var8.m$p(var23, var24, 30.0F, 30.0F, 9.0F, RenderHelper.m$e(-495247, 0.12F * var22));
            var8.icon(57761, var23 + 15.0F, var24 + 15.0F, 14.0F, RenderHelper.m$6(-9344641, -219739, var22));
            var8.m$k();
         }

         if (var21) {
            var1.m$2(StandardCursors.POINTING_HAND);
            this.screen.tooltip().m$1(this.k((Object)(var2.name + "#x")), "Remove friend", null);
         }

         if (var9 < 0.999F) {
            var8.m$9();
         }

         var8.m$j();
         var8.m$k();
         this.s.add(new Object[]{var2, var3, var4, var5});
         return var4 + 50.0F;
      } else {
         return var4 + 50.0F;
      }
   }

   static void head(RenderHelper2 var0, SocialHelper2 var1, float var2, float var3, float var4) {
      if (var1.account() && var1.profile == null && var1.uuid == null) {
         ChooseAProfilePicture.initials(var0, var2, var3, var4, var4 / 2.0F, var1.name, -12434876, -14213069);
      } else {
         UtilHelper.m$0(var0, com.sixtyseven.social.Singleplayer.m$8(var1), var2, var3, var4, var4 / 2.0F);
      }
   }

   private static String k(SocialHelper2 var0) {
      if (var0.online) {
         return var0.distance >= 0.0F
            ? String.format(Locale.ROOT, "In your world · %d m away", Math.round(var0.distance))
            : "On this server";
      } else if (var0.account() && !com.sixtyseven.social.Singleplayer.accounts().online()) {
         return "67client account · syncs once you're connected";
      } else if (var0.lookup == SocialHelper2.EnumLC.PENDING) {
         return "Looking up this name…";
      } else if (var0.lookup == SocialHelper2.EnumLC.NOT_FOUND) {
         return "Couldn't find this Minecraft name";
      } else if (var0.lastSeen > 0L) {
         String var10000 = m$0(var0.lastSeen);
         String var1 = var0.lastPlace.isEmpty() ? "" : " · " + var0.lastPlace;
         String var2 = var10000;
         return "Last seen " + var2 + var1;
      } else {
         return "Added " + m$0(var0.added);
      }
   }

   static String m$0(long var0) {
      long var2 = Math.max(0L, (System.currentTimeMillis() - var0) / 1000L);
      if (var2 < 60L) {
         return "just now";
      } else if (var2 < 3600L) {
         return var2 / 60L + " min ago";
      } else if (var2 < 86400L) {
         return var2 / 3600L + " h ago";
      } else {
         long var4 = var2 / 86400L;
         if (var4 == 1L) {
            return "yesterday";
         } else {
            return var4 < 14L ? var4 + " days ago" : var4 / 7L + " weeks ago";
         }
      }
   }

   private float k(ComponentsHelper4 var1, float var2, float var3, float var4, boolean var5) {
      RenderHelper2 var7 = var1.ui;
      SocialHelper2.EnumLA var8 = this.k();
      String var9 = this.y != null
         ? this.y
         : (
            var8 == SocialHelper2.EnumLA.MINECRAFT
               ? "Their exact in-game name, like Dinnerbone."
               : "Their 67client username. Friends sync with your account once accounts go live."
         );
      var var10 = ComponentsHelper7.m$c(var7, InterRegular.REGULAR, var9, 10.8F, var4 - 32.0F - 19.0F);
      float var11 = 124.0F + var10.size() * 15.5F + 12.0F;
      Singleplayer.m$0(var7, var2, var3, var4, var11);
      var7.text(InterRegular.SEMIBOLD, "Add a friend", var2 + 16.0F, var3 + 14.0F, 13.0F, -790792);
      this.E.render(var1, var2 + 16.0F, var3 + 38.0F, var4 - 32.0F, 30.0F, 11.5F, var5);
      this.m.placeholder = var8 == SocialHelper2.EnumLA.MINECRAFT ? "Minecraft name" : "67client username";
      float var12 = var2 + 16.0F + (float)Math.sin(this.a * 20.0F) * 5.0F * this.a;
      float var13 = var3 + 78.0F;
      float var14 = var4 - 32.0F;
      float var15 = this.P.m$0(this.w == this.m, var7.dt);
      int var16 = this.y != null
         ? RenderHelper.m$e(-495247, 0.6F)
         : RenderHelper.m$6(318767103, UiHelper2.accent(0.6F), var15);
      var7.m$p(var12, var13, var14, 38.0F, 10.0F, 1107296256);
      var7.m$12(var12, var13, var14, 38.0F, 10.0F, 1.0F, var16);
      var7.icon(57422, var12 + 18.0F, var13 + 19.0F, 13.0F, RenderHelper.m$6(-11646887, UiHelper2.m$0(), var15));
      this.t = ComponentsHelper7.m$2(var7, 57762, "Add", 30.0F);
      this.O = var12 + var14 - 4.0F - this.t;
      this.f = var13 + 4.0F;
      this.M = var12 + 32.0F;
      this.X = var13;
      this.W = this.O - 8.0F - this.M;
      this.m.render(var1, InterRegular.REGULAR, 12.5F, this.M, var13 + 19.0F, this.W, 30.0F, this.w == this.m, -790792);
      boolean var17 = var5 && var1.m$6(this.O, this.f, this.t, 30.0F);
      ComponentsHelper7.m$1(
         var1, this.O, this.f, this.t, 30.0F, 8.0F, 57762, "Add", 1, this.Q.m$0(var17, var7.dt), 0.0F
      );
      if (var17) {
         var1.m$2(StandardCursors.POINTING_HAND);
      } else if (var5 && var1.m$6(this.M, var13, this.W, 38.0F)) {
         var1.m$2(StandardCursors.IBEAM);
      }

      float var18 = var13 + 38.0F + 12.0F;
      var7.icon(
         this.y != null ? '\ue193' : '\ue0f9',
         var2 + 16.0F + 6.0F,
         var18 + 6.0F,
         12.0F,
         this.y != null ? -219739 : -11646887
      );

      for (String var20 : var10) {
         var7.text(InterRegular.REGULAR, var20, var2 + 16.0F + 19.0F, var18, 10.8F, this.y != null ? -219739 : -9344641);
         var18 += 15.5F;
         if (false) {
            break;
         }
      }

      return var11;
   }

   private void k(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      MinecraftClient var9 = MinecraftClient.getInstance();
      Singleplayer.m$0(var8, var2, var3, var4, var5);
      ArrayList<GameProfile> var10 = new ArrayList<>();
      if (var9.getNetworkHandler() != null && var9.player != null) {
         for (PlayerListEntry var12 : var9.getNetworkHandler().getListedPlayerListEntries()) {
            GameProfile var13 = var12.getProfile();
            if (!var13.id().equals(var9.player.getUuid())
               && !com.sixtyseven.social.Singleplayer.m$4(var13.id())
               && !com.sixtyseven.social.Singleplayer.m$4(var13.name())) {
               var10.add(var13);
            }
         }

         var10.sort((var0, var1x) -> var0.name().compareToIgnoreCase(var1x.name()));
      }

      var8.text(
         InterRegular.SEMIBOLD,
         !var9.isInSingleplayer() && var9.getCurrentServerEntry() != null ? "On this server" : "In this world",
         var2 + 16.0F,
         var3 + 14.0F,
         13.0F,
         -790792
      );
      if (var9.world != null) {
         var8.m$17(
            InterRegular.REGULAR,
            var10.size() == 1 ? "1 player" : var10.size() + " players",
            var2 + var4 - 16.0F,
            var3 + 21.0F,
            11.0F,
            -9344641,
            false
         );
      }

      this.b = var2;
      this.o = var3 + 40.0F;
      this.V = var4;
      this.h = var5 - 44.0F;
      this.G.clear();
      if (var9.world != null && !var10.isEmpty()) {
         float var23 = Math.max(0.0F, this.c - this.h);
         this.u.target = Math.max(0.0F, Math.min(var23, this.u.target));
         float var24 = this.u.m$2(var8.dt);
         var1.m$8(var2, this.o, var4, this.h);
         boolean var25 = var6 && var1.m$5();
         float var14 = this.o - var24;

         for (GameProfile var16 : var10) {
            if (!(var14 + 38.0F < this.o) && !(var14 > this.o + this.h)) {
               boolean var17 = var25 && var1.m$6(var2 + 10.0F, var14, var4 - 20.0F, 38.0F);
               float var18 = this.k(var16.id(), var17, var8.dt);
               if (var18 > 0.01F) {
                  var8.m$p(var2 + 10.0F, var14, var4 - 20.0F, 38.0F, 9.0F, RenderHelper.m$e(-1, 0.045F * var18));
               }

               UtilHelper.m$0(var8, var16, var2 + 16.0F, var14 + 6.0F, 26.0F, 13.0F);
               var8.m$15(InterRegular.MEDIUM, var16.name(), var2 + 16.0F + 26.0F + 10.0F, var14 + 19.0F, 12.0F, -790792);
               float var19 = var2 + var4 - 16.0F - 26.0F;
               boolean var20 = var25 && var1.m$6(var19, var14 + 6.0F, 26.0F, 26.0F);
               float var21 = this.k(var16.name() + "#+", var20, var8.dt);
               var8.m$p(var19, var14 + 6.0F, 26.0F, 26.0F, 8.0F, RenderHelper.m$e(-1, 0.06F + 0.05F * var21));
               var8.m$12(var19, var14 + 6.0F, 26.0F, 26.0F, 8.0F, 1.0F, 318767103);
               var8.icon(57661, var19 + 13.0F, var14 + 19.0F, 13.0F, RenderHelper.m$6(-5791816, -790792, var21));
               if (var20) {
                  var1.m$2(StandardCursors.POINTING_HAND);
                  this.screen.tooltip().m$1(this.k((Object)(var16.name() + "#+")), "Add " + var16.name(), null);
               }

               this.G.add(new Object[]{var16, var19, var14 + 6.0F});
               var14 += 38.0F;
               if (false) {
                  break;
               }
            } else {
               var14 += 38.0F;
            }
         }

         this.c = var14 + var24 - this.o;
         var1.m$7();
      } else {
         String var22 = var9.world == null
            ? "Join a world or server to see who's here."
            : "Nobody else here right now.";
         var8.m$14(
            InterRegular.REGULAR, var22, var2 + var4 / 2.0F, var3 + 40.0F + (var5 - 40.0F) / 2.0F, 11.5F, -9344641
         );
      }
   }

   private void k(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      float var5 = this.S.m$0(this.C, var4.dt);
      if (!(var5 < 0.01F)) {
         float var6 = 22.0F;
         float var7 = 8.0F;
         float var8 = e.length * var6 + (e.length - 1) * var7 + 24.0F;
         float var9 = 92.0F;
         this.Y = Math.min(this.U + 26.0F - var8, this.U);
         this.L = this.J - var9 - 4.0F;
         var4.m$m();
         var4.m$3();
         var4.scale(0.95F + 0.05F * var5, this.U + 13.0F, this.J);
         var4.m$n(var5);
         var4.m$y(this.Y, this.L + 10.0F, var8, var9, 12.0F, 16.0F, -1946157056);
         var4.m$p(this.Y, this.L, var8, var9, 12.0F, -98756825);
         var4.m$12(this.Y, this.L, var8, var9, 12.0F, 1.0F, 486539263);
         Singleplayer.m$6(var4, "Friend colour", this.Y + 12.0F, this.L + 15.0F);
         int var10 = com.sixtyseven.social.Singleplayer.color();

         for (int var11 = 0; var11 < e.length; var11++) {
            float var12 = this.Y + 12.0F + var11 * (var6 + var7);
            float var13 = this.L + 28.0F;
            boolean var14 = var2 && var1.m$6(var12 - 2.0F, var13 - 2.0F, var6 + 4.0F, var6 + 4.0F);
            float var15 = this.k("c" + var11, var14, var4.dt);
            if ((e[var11] | 0xFF000000) == var10) {
               var4.m$t(var12 + var6 / 2.0F, var13 + var6 / 2.0F, var6 / 2.0F + 3.5F, 2.0F, -419430401);
            }

            var4.m$5(var12 + var6 / 2.0F, var13 + var6 / 2.0F, var6 / 2.0F + var15, e[var11]);
            if (var14) {
               var1.m$2(StandardCursors.POINTING_HAND);
            }
         }

         float var16 = this.L + 22.0F + 22.0F + 14.0F + 6.0F;
         var4.m$p(this.Y + 10.0F, var16 - 6.0F, var8 - 20.0F, 1.0F, 0.0F, 318767103);
         boolean var17 = Pink.m$0().friendHighlight;
         this.R.m$0(var17 ? 1.0F : 0.0F);
         float var18 = this.R.m$2(var4.dt);
         boolean var19 = var2 && var1.m$6(this.Y + 6.0F, var16, var8 - 12.0F, 24.0F);
         ComponentsHelper7.m$8(
            var4, this.Y + 12.0F, var16 + 3.5F, var18, var18, this.k("highlight", var19, var4.dt), 0.0F
         );
         var4.m$15(
            InterRegular.REGULAR,
            "★ on nametags and in the tab list",
            this.Y + 12.0F + 38.0F,
            var16 + 12.0F,
            11.0F,
            -5791816
         );
         if (var19) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }

         var4.m$k();
         var4.m$9();
         var4.m$j();
      }
   }

   @Override
   public boolean m$7(ComponentsHelper4 var1, int var2) {
      if (this.C) {
         float var14 = 22.0F;
         float var15 = 8.0F;
         float var16 = e.length * var14 + (e.length - 1) * var15 + 24.0F;
         float var17 = this.L + 22.0F + 22.0F + 14.0F + 6.0F;
         if (var1.m$6(this.Y + 6.0F, var17, var16 - 12.0F, 24.0F)) {
            Pink var20 = Pink.m$0();
            var20.friendHighlight = !var20.friendHighlight;
            Pink.m$4();
            UiHelper.m$0(var20.friendHighlight ? UiHelper.EnumLA.TOGGLE_ON : UiHelper.EnumLA.TOGGLE_OFF, 1.12F, 0.8F);
            return true;
         } else {
            for (int var19 = 0; var19 < e.length; var19++) {
               float var22 = this.Y + 12.0F + var19 * (var14 + var15);
               if (var1.m$6(var22 - 2.0F, this.L + 26.0F, var14 + 4.0F, var14 + 4.0F)) {
                  Pink.m$0().friendColor = e[var19];
                  Pink.m$4();
                  UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.15F);
               }
            }

            this.C = false;
            return true;
         }
      } else if (var1.m$6(this.I - 30.0F, this.x, this.N + 30.0F, 42.0F)) {
         this.k(this.n);
         this.n.m$4(var1.mouseX, ComponentsHelper4.m$b());
         var1.dragging = this.n;
         return true;
      } else if (var1.m$6(this.M - 30.0F, this.X, this.W + 30.0F, 38.0F) && !var1.m$6(this.O, this.f, this.t, 30.0F)) {
         this.k(this.m);
         this.m.m$4(var1.mouseX, ComponentsHelper4.m$b());
         var1.dragging = this.m;
         return true;
      } else {
         this.k((ComponentsHelper8)null);
         if (var1.m$6(this.O, this.f, this.t, 30.0F)) {
            this.k_void();
            return true;
         } else {
            int var4 = this.E.click(var1);
            if (var4 >= 0) {
               UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.15F);
               this.y = null;
               this.k(this.m);
               return true;
            } else if (var4 == -2) {
               return true;
            } else {
               float var5 = this.J + 23.0F;
               Pink var6 = Pink.m$0();
               if (var1.m$6(this.q, var5 - 10.0F, 200.0F, 20.0F)) {
                  var6.friendMiddleClick = !var6.friendMiddleClick;
                  Pink.m$4();
                  UiHelper.m$0(
                     var6.friendMiddleClick ? UiHelper.EnumLA.TOGGLE_ON : UiHelper.EnumLA.TOGGLE_OFF, 1.12F, 0.8F
                  );
                  return true;
               } else if (var1.m$6(this.F, var5 - 10.0F, 150.0F, 20.0F)) {
                  var6.friendProtect = !var6.friendProtect;
                  Pink.m$4();
                  UiHelper.m$0(var6.friendProtect ? UiHelper.EnumLA.TOGGLE_ON : UiHelper.EnumLA.TOGGLE_OFF, 1.12F, 0.8F);
                  return true;
               } else {
                  float var7 = var1.ui.width(InterRegular.REGULAR, "Friend colour", 11.5F);
                  if (var1.m$6(this.U - var7 - 10.0F, var5 - 10.0F, var7 + 10.0F + 26.0F, 20.0F)) {
                     this.C = true;
                     UiHelper.m$0(UiHelper.EnumLA.EXPAND, 1.25F, 0.7F);
                     return true;
                  } else {
                     if (var1.m$6(this.B, this.l, this.v, this.i)) {
                        for (Object[] var9 : this.s) {
                           SocialHelper2 var10 = (SocialHelper2)var9[0];
                           float var11 = (Float)var9[1];
                           float var12 = (Float)var9[2];
                           float var13 = (Float)var9[3];
                           if (var1.m$6(var11, var12, var13, 50.0F)) {
                              if (var2 == 1) {
                                 this.k(var1, var10);
                              } else if (var1.m$6(var11 + var13 - 8.0F - 30.0F, var12 + 10.0F, 30.0F, 30.0F)) {
                                 this.k_void2(var10);
                              }

                              return true;
                           }
                        }
                     }

                     if (var1.m$6(this.b, this.o, this.V, this.h)) {
                        for (Object[] var21 : this.G) {
                           GameProfile var23 = (GameProfile)var21[0];
                           if (var1.m$6((Float)var21[1], (Float)var21[2], 26.0F, 26.0F)) {
                              com.sixtyseven.social.Singleplayer.m$0(var23);
                              UiHelper.m$0(UiHelper.EnumLA.SUCCESS, 1.2F, 0.7F);
                              ComponentsHelper5.m$1(
                                 ComponentsHelper5.EnumLB.GOOD,
                                 57760,
                                 "Added " + var23.name(),
                                 "Shown in your friend colour in game"
                              );
                              return true;
                           }
                        }
                     }

                     return false;
                  }
               }
            }
         }
      }
   }

   private void k(ComponentsHelper4 var1, SocialHelper2 var2) {
      ArrayList var3 = new ArrayList();
      var3.add(
         new ComponentsHelper9.IconData(
            57502,
            "Copy name",
            null,
            false,
            () -> {
               MinecraftClient.getInstance().keyboard.setClipboard(var2.name);
               ComponentsHelper5.m$1(
                  ComponentsHelper5.EnumLB.INFO, 57477, "Copied " + var2.name, "Paste it anywhere with Ctrl V"
               );
            }
         )
      );
      var3.add(ComponentsHelper9.IconData.SEPARATOR);
      var3.add(new ComponentsHelper9.IconData(57761, "Remove friend", null, true, () -> this.k_void2(var2)));
      this.screen.openMenu(new ComponentsHelper9(var1.mouseX, var1.mouseY + 6.0F, false, var3));
   }

   private void k_void2(SocialHelper2 var1) {
      com.sixtyseven.social.Singleplayer.m$a(var1);
      UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.0F, 0.8F);
      ComponentsHelper5.m$1(
         ComponentsHelper5.EnumLB.OFF, 57761, "Removed " + var1.name, "They're no longer on your friends list"
      );
   }

   @Override
   public void m$8(ComponentsHelper4 var1) {
      if (var1.dragging == this.n) {
         this.n.m$5(var1.mouseX);
      } else if (var1.dragging == this.m) {
         this.m.m$5(var1.mouseX);
      }
   }

   @Override
   public void m$9(ComponentsHelper4 var1, int var2) {
      this.n.m$6();
      this.m.m$6();
      if (var1.dragging == this.n || var1.dragging == this.m) {
         var1.dragging = null;
      }
   }

   @Override
   public boolean m$a(ComponentsHelper4 var1, double var2) {
      if (var1.m$6(this.b, this.o, this.V, this.h)) {
         float var5 = Math.max(0.0F, this.c - this.h);
         this.u.m$0(Math.max(0.0F, Math.min(var5, this.u.target - (float)var2 * 40.0F)));
         return true;
      } else {
         float var4 = Math.max(0.0F, this.p - this.i);
         this.r.m$0(Math.max(0.0F, Math.min(var4, this.r.target - (float)var2 * 50.0F)));
         return true;
      }
   }

   @Override
   public boolean m$6(ComponentsHelper4 var1, int var2, int var3) {
      if (this.C && var2 == 256) {
         this.C = false;
         return true;
      } else if (this.w != null) {
         if (var2 == 258) {
            this.k(this.w == this.n ? this.m : this.n);
            return true;
         } else {
            this.w.m$3(var2, var3);
            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   public boolean m$3(ComponentsHelper4 var1, int var2) {
      return this.w != null && this.w.m$0(var2);
   }

   @Override
   public boolean m$4() {
      return this.w != null || this.C;
   }
}
