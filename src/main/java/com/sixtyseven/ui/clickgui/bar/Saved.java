package com.sixtyseven.ui.clickgui.bar;

import com.sixtyseven.chat.ChatInterface2;
import com.sixtyseven.chat.Custom;
import com.sixtyseven.config.ConfigHelper;
import com.sixtyseven.profile.Aurora;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.stats.Singleplayer;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsInterface2;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Locale;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;

public final class Saved {
   public static final float H = 64.0F;
   public static final float MAX_W = 380.0F;
   private static final float O = 28.0F;
   private static final float h = 40.0F;
   private static final long F = 600000L;
   private static final int[] l = new int[]{-2719838, -9787946, -8864614, -2450582, -6188073, -1461404, -2854798};
   public final ChatInterface2 attachment;
   private final String q;
   private final boolean r;
   private final boolean n;
   private final long b;
   private final ComponentsHelper2 E = new ComponentsHelper2(20.0F, 12.0F);
   private final ComponentsHelper2 t = new ComponentsHelper2(20.0F, 12.0F);
   private final ComponentsHelper2 D = new ComponentsHelper2(20.0F, 12.0F);
   public final BarHelper pad = new BarHelper();
   private final ConfigHelper.@Nullable NestedLA B;
   private boolean L;
   private ChatInterface2.@Nullable AccentData X;
   private float k;
   private float a;
   private float A;
   private float u;
   private float I;
   private float o;
   private float m;
   private float s;
   private float K;

   public Saved(ChatInterface2 var1, String var2, boolean var3, boolean var4, long var5) {
      this.attachment = var1;
      this.q = var2;
      this.r = var3;
      this.n = var4;
      this.b = var5;
      if (var1 instanceof ChatInterface2.NameData2 var8) {
         ConfigHelper.NestedLA var9 = new ConfigHelper.NestedLA();
         var9.name = var8.name();
         var9.address = var8.address();
         var9.icon = k(var8.icon());
         this.B = var9;
         if (true) {
            return;
         }
      }

      this.B = null;
   }

   private static @Nullable String k(@Nullable String var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            return ServerInfo.validateFavicon(Base64.getDecoder().decode(var0)) != null ? var0 : null;
         } catch (RuntimeException var2) {
            return null;
         }
      }
   }

   public static float width(float var0) {
      return Math.min(380.0F, var0);
   }

   public boolean m$3() {
      return this.pad.phase() == BarHelper.EnumLA.RUNNING;
   }

   public boolean m$0(ComponentsHelper4 var1) {
      return var1.m$6(this.u, this.I, this.o, 64.0F);
   }

   public void render(
      ComponentsHelper4 var1, ComponentsInterface2 var2, float var3, float var4, float var5, boolean var6
   ) {
      RenderHelper2 var9 = var1.ui;
      float var10 = var9.dt;
      this.u = var3;
      this.I = var4;
      this.o = var5;
      this.a += var10;
      this.k = Math.max(0.0F, this.k - var10);
      this.pad.m$4(var10);
      boolean var11 = var6 && var1.m$6(var3, var4, var5, 64.0F);
      float var12 = this.E.m$0(var11, var10);
      boolean var13 = this.X();
      if (var13) {
         float var14 = this.pad.flash;
         var9.m$p(
            var3,
            var4,
            var5,
            64.0F,
            12.0F,
            RenderHelper.m$6(UiHelper2.accent(0.07F + 0.04F * var12), UiHelper2.accent(0.17F), var14)
         );
         var9.m$12(var3, var4, var5, 64.0F, 12.0F, 1.0F, UiHelper2.accent(0.26F + 0.24F * var14));
         if (this.m$3()) {
            var9.m$p(var3 + 12.0F, var4 + 64.0F - 5.0F, var5 - 24.0F, 2.0F, 1.0F, 352321535);
            var9.m$p(var3 + 12.0F, var4 + 64.0F - 5.0F, (var5 - 24.0F) * this.pad.m$1(), 2.0F, 1.0F, UiHelper2.accent());
         }
      } else {
         var9.m$p(var3, var4, var5, 64.0F, 12.0F, RenderHelper.m$6(184549375, 268435455, var12));
         var9.m$12(var3, var4, var5, 64.0F, 12.0F, 1.0F, 352321535);
      }

      int var16 = -9344641;
      String var17 = null;
      int var18 = 0;
      int var19 = 0;
      String var20 = null;
      String var15;
      String var31;
      switch (this.attachment) {
         case ChatInterface2.NameData var23:
            var31 = var23.name();
            var15 = var23.enabled() + " of " + var23.total() + " modules on";
            if (!this.r && !this.n) {
               var17 = this.L ? "Saved" : "Save";
               var18 = this.L ? '\ue06c' : '\ue0b2';
               var19 = this.L ? 3 : 0;
            }
            break;
         case ChatInterface2.TitleData var24:
            var31 = var24.title();
            var15 = var24.artist().isEmpty()
               ? var24.app()
               : (var24.app().isEmpty() ? var24.artist() : var24.artist() + " · " + var24.app());
            if (!this.n) {
               var17 = "Listen";
               var18 = 57585;
            }
            break;
         case ChatInterface2.NameData2 var25:
            var31 = var25.name();
            var15 = var25.online() >= 0
               ? var25.address() + " · " + Singleplayer.m$8(var25.online()) + " online"
               : var25.address();
            if (!this.n && Custom.m$5(var25)) {
               var20 = "YOU'RE HERE";
            } else if (!this.n) {
               var17 = this.k > 0.0F ? "Click to join" : "Join";
               var18 = 57417;
               var19 = this.k > 0.0F ? 1 : 0;
            }
            break;
         case ChatInterface2.ScoreData var26:
            BarHelper.EnumLA var38 = this.pad.phase();
            if (var38 == BarHelper.EnumLA.RUNNING) {
               var31 = this.pad.m$0() + (this.pad.m$0() == 1 ? " click" : " clicks");
               var15 = k(this.pad.live()) + " CPS · " + k(this.pad.m$3()) + "s left";
               var16 = UiHelper2.m$0();
               break;
            }

            if (this.n) {
               var31 = var38 == BarHelper.EnumLA.DONE ? k(this.pad.score()) + " CPS" : "Click here to start";
               var15 = var38 == BarHelper.EnumLA.DONE
                  ? "Ready to send · click to try again"
                  : "5 seconds, as fast as you can";
            } else {
               if (this.r) {
                  var31 = k(var26.score()) + " CPS";
                  var15 = "Your challenge: can anyone beat it?";
                  break;
               }

               if (var38 == BarHelper.EnumLA.DONE) {
                  label243: {
                     float var42 = this.pad.score();
                     float var29 = Math.abs(var42 - var26.score());
                     if (var42 > var26.score()) {
                        var31 = "You win with " + k(var42) + " CPS";
                        var15 = k(var29) + " more than " + this.q;
                        var16 = -11870592;
                        if (true) {
                           break label243;
                        }
                     }

                     if (var42 == var26.score()) {
                        var31 = "A tie at " + k(var42) + " CPS";
                        var15 = "Dead even with " + this.q;
                        if (true) {
                           break label243;
                        }
                     }

                     var31 = "You: " + k(var42) + " CPS";
                     var15 = this.q + " wins by " + k(var29);
                  }

                  var17 = "Again";
                  var18 = 57672;
               } else {
                  var31 = "Beat " + k(var26.score()) + " CPS";
                  var15 = this.q + "'s 5 second click challenge";
                  var17 = "Try";
                  var18 = 57632;
                  var19 = 1;
               }
            }
            break;
         case ChatInterface2.AccentData var27:
            var31 = Custom.m$4(var27);
            boolean var28 = Custom.m$6(var27, Custom.look());
            if (this.r || this.n) {
               var15 = "Your accent and banner";
            } else if (this.X != null) {
               var15 = "Trying it on";
               var16 = UiHelper2.m$0();
               var17 = "Undo";
               var18 = 57672;
            } else if (var28) {
               var15 = "Same as yours";
            } else {
               var15 = this.q + "'s accent and banner";
               var17 = "Try on";
               var18 = 58386;
            }
            break;
         default:
            throw new MatchException(null, null);
      }

      this.K = var17 == null ? 0.0F : ComponentsHelper7.m$2(var9, var18, var17, 28.0F);
      this.m = var3 + var5 - 12.0F - this.K;
      this.s = var4 + 18.0F;
      float var32 = var3 + 12.0F + 40.0F + 12.0F;
      float var33 = var20 == null ? 0.0F : var9.width(InterRegular.BOLD, var20, 9.5F) + 12.0F;
      float var34 = this.K > 0.0F
         ? this.m - 12.0F
         : var3 + var5 - 14.0F - (var20 == null ? 0.0F : var33 + 10.0F) - (this.n ? 12 : 0);
      float var35 = Math.max(20.0F, var34 - var32);
      this.k(var9, var3 + 12.0F, var4 + 12.0F, var10);
      String var36 = var9.m$7(InterRegular.SEMIBOLD, var31, 12.5F, var35);
      float var37 = var9.m$15(InterRegular.SEMIBOLD, var36, var32, var4 + 25.0F, 12.5F, -790792);
      var9.m$15(
         InterRegular.REGULAR, var9.m$7(InterRegular.REGULAR, var15, 11.0F, var35), var32, var4 + 42.0F, 11.0F, var16
      );
      if (this.attachment instanceof ChatInterface2.TitleData var39
         && var39.playing()
         && this.k()
         && var37 + 22.0F < var35) {
         this.k(var9, var32 + var37 + 9.0F, var4 + 25.0F);
      }

      if (var20 != null) {
         ComponentsHelper7.m$0(var9, var20, var3 + var5 - 14.0F - var33, var4 + 32.0F, -11870592);
      }

      if (this.K > 0.0F) {
         boolean var40 = var6 && var1.m$6(this.m, this.s, this.K, 28.0F);
         ComponentsHelper7.m$1(
            var1, this.m, this.s, this.K, 28.0F, 8.0F, var18, var17, var19, this.t.m$0(var40, var10), 0.0F
         );
         if (var40) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }
      } else if (var13 && var11) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      if (this.n) {
         boolean var41 = var6 && this.m$2(var1);
         float var44 = this.D.m$0(var41, var10);
         float var45 = var3 + var5 - 6.0F;
         float var30 = var4 + 6.0F;
         var9.m$5(var45, var30, 10.0F, RenderHelper.m$6(-14408665, -13487562, var44));
         var9.m$t(var45, var30, 10.0F, 1.0F, 654311423);
         var9.icon(57778, var45, var30, 11.0F, RenderHelper.m$6(-5791816, -790792, var44));
         if (var41) {
            var1.m$2(StandardCursors.POINTING_HAND);
            var2.tooltip().m$1(this.D, "Remove", null);
         }
      }
   }

   private boolean X() {
      return this.attachment instanceof ChatInterface2.ScoreData && (this.n || this.m$3());
   }

   private boolean k() {
      return System.currentTimeMillis() - this.b < 600000L;
   }

   private void k(RenderHelper2 var1, float var2, float var3, float var4) {
      switch (this.attachment) {
         case ChatInterface2.NameData var8:
            ComponentsHelper7.m$3(var1, var2, var3, 40.0F, 11.0F, 57559, 18.0F, 1.0F);
            break;
         case ChatInterface2.TitleData var9:
            boolean var10 = var9.playing() && this.k();
            this.A = (float)((this.A + var4 * (var10 ? 1.6F : 0.25F) * (1.0F + this.E.value)) % (Math.PI * 2));
            k(var1, var2, var3, l[Math.floorMod(var9.title().hashCode(), l.length)], this.A);
            break;
         case ChatInterface2.NameData2 var13:
            Singleplayer.m$a(
               var1,
               "chat:" + var13.address() + ":" + (this.B.icon == null ? 0 : this.B.icon.hashCode()),
               this.B,
               var2,
               var3,
               40.0F
            );
            break;
         case ChatInterface2.ScoreData var11:
            boolean var14 = !this.r && this.pad.phase() == BarHelper.EnumLA.DONE && this.pad.score() > var11.score();
            if (var14) {
               var1.m$p(var2, var3, 40.0F, 40.0F, 11.0F, RenderHelper.m$e(-11870592, 0.14F));
               var1.icon(58227, var2 + 20.0F, var3 + 20.0F, 18.0F, -11870592);
               break;
            }

            ComponentsHelper7.m$3(var1, var2, var3, 40.0F, 11.0F, 57780, 18.0F, 1.0F);
            break;
         case ChatInterface2.AccentData var12:
            k(var1, var2, var3, var12);
            break;
         default:
            throw new MatchException(null, null);
      }
   }

   private static void k(RenderHelper2 var0, float var1, float var2, int var3, float var4) {
      var0.m$p(var1, var2, 40.0F, 40.0F, 11.0F, RenderHelper.m$b(var3, -0.55F));
      var0.m$12(var1, var2, 40.0F, 40.0F, 11.0F, 1.0F, 536870911);
      float var5 = var1 + 20.0F;
      float var6 = var2 + 20.0F;
      var0.m$y(var5 - 15.0F, var6 - 13.0F, 30.0F, 30.0F, 15.0F, 3.0F, 1493172224);
      var0.m$5(var5, var6, 15.0F, -15856112);
      var0.m$t(var5, var6, 12.0F, 1.0F, 352321535);
      var0.m$t(var5, var6, 9.0F, 1.0F, 285212671);
      var0.m$1(var5, var6, 13.5F, 1.4F, var4, 0.75F, 1040187391);
      var0.m$1(var5, var6, 13.5F, 1.4F, (float)((var4 + Math.PI) % (Math.PI * 2)), 0.75F, 452984831);
      var0.m$5(var5, var6, 5.5F, var3);
      var0.m$5(var5, var6, 1.5F, -15856112);
   }

   private void k(RenderHelper2 var1, float var2, float var3) {
      int var5 = 0;

      while (var5 < 3) {
         float var6 = 3.0F + 7.0F * Math.abs((float)Math.sin(this.a * (5.1F + var5 * 1.7F) + var5 * 1.3F));
         var1.m$p(var2 + var5 * 4.5F, var3 + 5.0F - var6, 2.5F, var6, 1.25F, UiHelper2.m$0());
         var5++;
         if (false) {
            break;
         }
      }
   }

   private static void k(RenderHelper2 var0, float var1, float var2, ChatInterface2.AccentData var3) {
      int var4 = Custom.m$0(var3);
      Aurora.DataLA var5 = Aurora.m$1(var3.banner());
      int[] var6 = var5.colors() != null
         ? var5.colors()
         : new int[]{var4, RenderHelper.m$b(var4, -0.3F), UiHelper2.EnumLA.LAVENDER.lo};
      int var7 = -15791082;
      var0.m$q(
         var1,
         var2,
         40.0F,
         40.0F,
         11.0F,
         RenderHelper.m$6(var7, var6[0], 0.8F),
         RenderHelper.m$6(var7, var6[1], 0.65F),
         RenderHelper.m$6(var7, var6[2], 0.7F),
         var7
      );
      var0.m$12(var1, var2, 40.0F, 40.0F, 11.0F, 1.0F, 536870911);
      float var8 = var1 + 20.0F;
      float var9 = var2 + 20.0F;
      var0.m$y(var8 - 9.0F, var9 - 7.0F, 18.0F, 18.0F, 9.0F, 3.0F, 1929379840);
      var0.m$5(var8, var9, 9.0F, var4);
      var0.m$t(var8, var9, 9.0F, 1.5F, -1929379841);
   }

   private static String k(float var0) {
      return String.format(Locale.ROOT, "%.1f", var0);
   }

   public boolean m$2(ComponentsHelper4 var1) {
      return this.n && Math.hypot(var1.mouseX - (this.u + this.o - 6.0F), var1.mouseY - (this.I + 6.0F)) <= 11.0;
   }

   public boolean m$1(ComponentsHelper4 var1, int var2) {
      if (var2 != 0 || this.m$2(var1) || !this.m$0(var1)) {
         return false;
      } else if (this.X()) {
         this.pad.click();
         return true;
      } else {
         if (this.K > 0.0F && var1.m$6(this.m, this.s, this.K, 28.0F)) {
            this.k_void();
         }

         return true;
      }
   }

   private void k_void() {
      switch (this.attachment) {
         case ChatInterface2.NameData var4:
            if (this.L) {
               return;
            }

            String var5 = Custom.m$7(var4, this.q);
            if (var5 == null) {
               UiHelper.m$0(UiHelper.EnumLA.ERROR, 1.2F, 0.5F);
               ComponentsHelper5.m$1(
                  ComponentsHelper5.EnumLB.BAD, 57559, "Couldn't save that config", "It isn't a 67client config"
               );
               return;
            }

            this.L = true;
            UiHelper.m$0(UiHelper.EnumLA.SUCCESS, 1.1F, 0.8F);
            ComponentsHelper5.m$1(
               ComponentsHelper5.EnumLB.GOOD,
               57559,
               "Saved \"" + var5 + "\"",
               "It's in Configs. Nothing changes until you load it"
            );
            break;
         case ChatInterface2.TitleData var9:
            String var6 = URLEncoder.encode((var9.artist() + " " + var9.title()).trim(), StandardCharsets.UTF_8)
               .replace("+", "%20");
            Util.getOperatingSystem().open("https://open.spotify.com/search/" + var6);
            UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.1F);
            ComponentsHelper5.m$1(
               ComponentsHelper5.EnumLB.INFO, 57529, "Opened your browser", "Spotify · " + var9.title()
            );
            break;
         case ChatInterface2.NameData2 var10:
            if (this.k > 0.0F) {
               Custom.m$2(var10);
               break;
            } else {
               this.k = 3.0F;
               UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.2F);
               break;
            }
         case ChatInterface2.ScoreData var7:
            this.pad.click();
            break;
         case ChatInterface2.AccentData var8:
            if (this.X != null) {
               Custom.m$8(this.X);
               this.X = null;
               UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.1F, 0.8F);
               ComponentsHelper5.m$1(
                  ComponentsHelper5.EnumLB.INFO, 57672, "Back to your own look", Custom.m$4(Custom.look())
               );
               break;
            }

            this.X = Custom.look();
            Custom.m$8(var8);
            UiHelper.m$0(UiHelper.EnumLA.SUCCESS, 1.15F, 0.8F);
            ComponentsHelper5.m$1(
               ComponentsHelper5.EnumLB.GOOD,
               57821,
               "Trying on " + this.q + "'s look",
               "Keep it, or undo it on the card"
            );
            break;
         default:
            throw new MatchException(null, null);
      }
   }
}
