package com.sixtyseven.hud.widgets;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.hud.Split;
import com.sixtyseven.loader.contracts.SpotifyContract;
import com.sixtyseven.media.MediaActiveRecord;
import com.sixtyseven.media.MediaHelper3;
import com.sixtyseven.media.Playpause;
import com.sixtyseven.media.UserAgent;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import java.util.Locale;
import net.minecraft.client.texture.TextureSetup;

public abstract class SpotifyWidget extends Background {
   private static final float k7 = 12.0F;
   private static final float km = 46.0F;
   private static final float c = 70.0F;
   private static final float kK = 22.0F;
   private static final float kW = 9.0F;
   private static final float u = 13.0F;
   private static final float ke = 10.0F;
   private static final float ku = 26.0F;
   private static final float m = 15.0F;
   private static final float kB = 12.5F;
   private static final float j = 10.5F;
   private static final int e = -790792;
   private static final int G = -6515539;
   private static final int s = -6515539;
   private static final long H = 5000L;
   private static final int U = 0;
   private static final int kY = 1;
   private static final int kc = 2;
   private static final int v = 3;
   private static final int W = 4;
   private static final int kp = 5;
   private static final int w = 57695;
   private static final int V = 57696;
   private static final int kO = 57770;
   private static final int N = 57624;
   private static final long kv = 40000L;
   private static final MediaActiveRecord kE = new MediaActiveRecord(
      true, "Spotify.exe", "Midnight Drive", "Nova Lane", "Neon Skyline", 186000L, true, true, 64, 0
   );
   private static final MediaHelper3 kP = MediaHelper3.m$2(
      186000L,
      0,
      "",
      3200,
      "City lights are fading into blue",
      6900,
      "Every corner whispers back to you",
      10600,
      "Hold the wheel, we're racing with the dawn",
      14300,
      "Sing it louder till the night is gone",
      18000,
      "",
      22400,
      "Oh, we're running on a neon heart",
      26000,
      "Lighting up the sky right from the start",
      29600,
      "Don't look back, the road is ours tonight",
      33300,
      "Sixty-seven miles of golden light",
      37000,
      ""
   );
   private final SettingHelper8 C;
   private final SettingHelper7 J;
   private final SettingHelper4 I;
   private final SettingHelper7 z;
   private final SettingHelper4 P;
   private final SettingHelper4 T;
   private final WidgetsHelper kx = new WidgetsHelper();
   private final AnimationHelper2 Q = new AnimationHelper2(92.0F, 210.0F, 27.0F);
   private final ComponentsHelper2 S = new ComponentsHelper2(9.0F, 7.0F);
   private final ComponentsHelper2 A = new ComponentsHelper2(14.0F, 9.0F);
   private final ComponentsHelper2 i = new ComponentsHelper2(5.0F, 3.0F);
   private final ComponentsHelper2 k6 = new ComponentsHelper2(7.0F, 7.0F);
   private final ComponentsHelper2 k5 = new ComponentsHelper2(6.0F, 6.0F);
   private final ComponentsHelper2 R = new ComponentsHelper2(16.0F, 10.0F);
   private final ComponentsHelper2 kA = new ComponentsHelper2(14.0F, 9.0F);
   private final ComponentsHelper2[] Z = new ComponentsHelper2[]{
      new ComponentsHelper2(),
      new ComponentsHelper2(),
      new ComponentsHelper2(),
      new ComponentsHelper2(),
      new ComponentsHelper2(),
      new ComponentsHelper2()
   };
   private String g = "";
   private String M = "";
   private long p;
   private int d = -1;
   private UserAgent.EnumLD Y = UserAgent.EnumLD.LOADING;
   private long k_;
   private boolean E;
   private double kM;
   private long t;
   private int L = 70;
   private float kb;
   private float o;
   private float kR;
   private float f;

   protected abstract SpotifyContract m$1s();

   protected SpotifyWidget() {
      super("Spotify", 58186, "What's playing on Spotify, with synced lyrics and controls.", true, 2, 1, 16.0F, 0.0F);
      this.m$2n("Lyrics");
      this.z = this.m$o("Show lyrics", true);
      this.P = this.number("Lines", 3.0, 1.0, 5.0, 1.0, "").m$r(this.z::on);
      this.T = this.number("Lyrics offset", 0.0, -1000.0, 1000.0, 25.0, " ms").m$r(this.z::on);
      this.T.m$5("Positive shows the lyrics sooner, negative later. Per song: chat open, then − / + on the lyrics.");
      this.m$2n("Player");
      this.C = this.m$3p("Source", "Spotify", "Spotify", "Any player");
      this.J = this.m$o("Hide when idle", true);
      this.I = this.number("Width", 300.0, 260.0, 400.0, 10.0, "");
   }

   private MediaActiveRecord k(boolean var1) {
      MediaActiveRecord var2 = Playpause.m$2();
      return !var2.active() && var1 ? kE : var2;
   }

   private boolean k(MediaActiveRecord var1) {
      return var1 == kE;
   }

   private double k(RenderHelper2 var1, MediaActiveRecord var2) {
      if (this.k(var2)) {
         return var1.time * 1000.0 % 40000.0;
      } else {
         return this.E ? this.kM : Playpause.m$5();
      }
   }

   private UserAgent.StatusData k_c0019187677277(MediaActiveRecord var1) {
      return this.k(var1) ? new UserAgent.StatusData(UserAgent.EnumLD.SYNCED, kP) : UserAgent.m$1(var1);
   }

   private float k(UserAgent.EnumLD var1) {
      if (!this.z.on()) {
         return 0.0F;
      } else {
         int var2 = this.P.m$d();

         return switch (var1) {
            case SYNCED, LOADING -> 9.0F + WidgetsHelper.height(var2) + 13.0F;
            default -> System.currentTimeMillis() - this.k_ < 5000L ? 42.0F : 0.0F;
         };
      }
   }

   @Override
   public void render(RenderHelper2 var1, boolean var2) {
      Playpause.source(this.C.is("Any player") ? "any" : "spotify");
      MediaActiveRecord var3 = this.k(var2);
      float var4 = this.I.m$7();
      this.width = var4;
      boolean var5 = var3.active() || !this.J.on();
      float var6 = this.S.m$0(var5, var1.dt);
      if (var6 <= 0.01F) {
         this.height = 0.0F;
         this.Q.snap(92.0F);
      } else {
         if (!var3.key().equals(this.g)) {
            this.g = var3.key();
            this.k5.snap(0.0F);
            this.E = false;
         }

         this.k5.m$0(true, var1.dt);
         String var7 = var3.key() + Math.round(var3.durationMs() / 1000.0);
         if (!var7.equals(this.M)) {
            this.M = var7;
            this.p = System.currentTimeMillis();
         }

         boolean var8 = this.k(var3) || System.currentTimeMillis() - this.p >= 700L;
         UserAgent.StatusData var9 = !var3.active()
            ? new UserAgent.StatusData(UserAgent.EnumLD.NONE, null)
            : (var8 ? this.k_c0019187677277(var3) : new UserAgent.StatusData(UserAgent.EnumLD.LOADING, null));
         if (var9.status() != this.Y) {
            this.Y = var9.status();
            this.k_ = System.currentTimeMillis();
         }

         float var10 = 70.0F + (var3.active() ? 22.0F : 0.0F) + (var3.active() ? this.k(var9.status()) : 0.0F);
         this.Q.m$0(var10);
         float var11 = this.Q.m$2(var1.dt);
         this.height = var11;
         boolean var12 = HudHelper3.m$0(this);
         float[] var13 = Split.m$9(this);
         boolean var14 = var13 != null && var13[0] >= 0.0F && var13[1] >= 0.0F && var13[0] <= var4 && var13[1] <= var11;
         boolean var15 = var3.active() && !this.k(var3);
         float var16 = this.A.m$0(var14 && var15, var1.dt);
         double var17 = this.k(var1, var3);
         var1.m$n(var6);
         var1.m$m();
         if (var6 < 0.999F) {
            var1.m$3();
            var1.m$1a(0.0F, (1.0F - var6) * 10.0F);
         }

         if (var12) {
            HudHelper3.m$7(var1, 0.0F, 0.0F, var4, var11, 10.0F);
         }

         var1.m$o(0.0F, 0.0F, var4, var11);
         this.k(var1, var3, var4, var16, var13, var12);
         if (var3.active()) {
            this.k(var1, var3, var17, var4, var13, var15);
            float var19 = var11 - 70.0F - 22.0F;
            if (var19 > 1.0F && this.z.on()) {
               this.k(var1, var3, var9, var17, var4, var19, var13, var15, var12);
            }
         }

         var1.m$l();
         if (var6 < 0.999F) {
            var1.m$9();
         }

         var1.m$j();
         var1.m$k();
      }
   }

   private void k(RenderHelper2 var1, MediaActiveRecord var2, float var3, float var4, float[] var5, boolean var6) {
      TextureSetup var8 = !this.k(var2) && var2.active() ? Playpause.art(var1, 46.0F) : null;
      if (var2.artVersion() != this.d) {
         this.d = var2.artVersion();
         this.k6.snap(0.0F);
      }

      float var9 = this.k6.m$0(var8 != null, var1.dt);
      HudHelper3.m$9(var1, 12.0F, 12.0F, 46.0F, 46.0F, 6.0F);
      var1.icon(var2.active() ? '\ue34a' : '\ue122', 35.0F, 35.0F, 19.0F, HudHelper3.m$4());
      if (var8 != null && var9 > 0.01F) {
         var1.m$p(12.0F, 12.0F, 46.0F, 46.0F, 6.0F, RenderHelper.m$e(-15264740, var9));
         var1.image(var8, 12.0F, 12.0F, 46.0F, 46.0F, 6.0F, 0.0F, 0.0F, 1.0F, 1.0F, RenderHelper.m$e(-1, var9));
      }

      float var10 = 70.0F;
      float var11 = var3 - 12.0F - (var4 > 0.01F ? 122.0F * var4 + 24.0F * (1.0F - var4) : 24.0F);
      float var12 = this.k5.value;
      String var13 = var2.active() ? var2.title() : "Nothing playing";
      String var14 = var2.active()
         ? var2.artist()
         : (Playpause.m$9() ? "Open Spotify to see it here" : "Needs Windows");
      var1.m$n(0.35F + 0.65F * var12);
      if (!var6) {
         var1.m$15(
            InterRegular.SEMIBOLD,
            var1.m$7(InterRegular.SEMIBOLD, var13, 15.0F, var11 - var10),
            var10 + 1.0F,
            28.0F,
            15.0F,
            -1946157056
         );
      }

      var1.m$15(
         InterRegular.SEMIBOLD,
         var1.m$7(InterRegular.SEMIBOLD, var13, 15.0F, var11 - var10),
         var10,
         27.0F,
         15.0F,
         -790792
      );
      var1.m$15(
         InterRegular.REGULAR,
         var1.m$7(InterRegular.REGULAR, var14, 12.5F, var11 - var10),
         var10,
         44.0F,
         12.5F,
         -6515539
      );
      var1.m$k();
      if (var2.active()) {
         float var15 = this.i.m$0(var2.playing(), var1.dt);
         if (var4 < 0.99F) {
            var1.m$n(1.0F - var4);
            float var16 = var3 - 12.0F - 15.0F;
            float var17 = 41.5F;
            float[] var18 = new float[]{7.3F, 9.6F, 6.1F, 8.4F};
            int var19 = 0;

            while (var19 < 4) {
               float var20 = 0.5F + 0.5F * (float)Math.sin(var1.time * var18[var19] + var19 * 1.7F);
               float var21 = 3.0F + var15 * (4.0F + 8.0F * var20);
               var1.m$p(
                  var16 + var19 * 4.4F,
                  var17 - var21,
                  2.6F,
                  var21,
                  1.3F,
                  RenderHelper.m$6(1509949439, UiHelper2.m$0(), var15)
               );
               var19++;
               if (false) {
                  break;
               }
            }

            var1.m$k();
         }

         if (var4 > 0.01F) {
            this.k(var1, var2, var3, var4, var5);
         }
      }
   }

   private float k(int var1, float var2) {
      float var3 = var2 - 12.0F - 13.0F;

      return switch (var1) {
         case 1 -> var3 - 62.0F;
         case 2 -> var3 - 31.0F;
         case 3 -> var3;
         default -> var3 - 95.0F;
      };
   }

   private static boolean k(float[] var0, float var1, float var2, float var3) {
      return var0 != null && Math.abs(var0[0] - var1) <= var3 && Math.abs(var0[1] - var2) <= var3;
   }

   private void k(RenderHelper2 var1, MediaActiveRecord var2, float var3, float var4, float[] var5) {
      float var7 = 35.0F;
      var1.m$n(var4);

      for (int var8 = 0; var8 <= 3; var8++) {
         if (var8 != 0 || var2.volume() >= 0) {
            float var9 = this.k(var8, var3);
            float var10 = this.Z[var8].m$0(k(var5, var9, var7, 13.0F), var1.dt);
            if (var8 == 2) {
               var1.m$5(var9, var7, 14.0F, RenderHelper.m$e(-1, 0.12F + 0.08F * var10));
               var1.icon(var2.playing() ? '\ue12e' : '\ue13c', var9 + (var2.playing() ? 0 : 1), var7, 13.5F, -790792);
            } else {
               var1.m$5(var9, var7, 13.0F, RenderHelper.m$e(-1, 0.075F * var10));

               int var11 = switch (var8) {
                  case 1 -> 57695;
                  case 3 -> 57696;
                  default -> var2.volume() == 0 ? '\ue1ac' : (var2.volume() < 50 ? '\ue1aa' : '\ue1ab');
               };
               var1.icon(var11, var9, var7, 13.0F, RenderHelper.m$6(-4672828, -790792, var10));
            }
         }
      }

      if (var2.volume() >= 0 && System.currentTimeMillis() < this.t) {
         float var12 = this.k(0, var3);
         float var13 = 34.0F;
         float var14 = var7 + 17.0F;
         var1.m$p(var12 - var13 / 2.0F - 4.0F, var14 - 4.0F, var13 + 8.0F, 8.0F, 4.0F, -434892263);
         var1.m$p(var12 - var13 / 2.0F, var14 - 1.25F, var13, 2.5F, 1.25F, 654311423);
         var1.m$p(
            var12 - var13 / 2.0F,
            var14 - 1.25F,
            Math.max(2.5F, var13 * var2.volume() / 100.0F),
            2.5F,
            1.25F,
            UiHelper2.m$0()
         );
      }

      var1.m$k();
   }

   private void k(RenderHelper2 var1, MediaActiveRecord var2, double var3, float var5, float[] var6, boolean var7) {
      float var8 = 78.0F;
      long var9 = var2.durationMs();
      String var11 = this.k(var9);
      float var12 = Math.max(
         var1.width(InterRegular.MEDIUM, "0:00", 10.5F, true), var1.width(InterRegular.MEDIUM, var11, 10.5F, true)
      );
      float var13 = 12.0F + var12 + 9.0F;
      float var14 = var5 - 2.0F * (12.0F + var12 + 9.0F);
      this.kb = var13;
      this.o = var14;
      boolean var15 = var7
         && var2.canSeek()
         && var6 != null
         && var6[1] >= var8 - 9.0F
         && var6[1] <= var8 + 9.0F
         && var6[0] >= var13 - 6.0F
         && var6[0] <= var13 + var14 + 6.0F;
      float var16 = this.R.m$0(var15 || this.E, var1.dt);
      float var17 = var9 > 0L ? (float)Math.max(0.0, Math.min(1.0, var3 / var9)) : 0.0F;
      var1.m$15(InterRegular.MEDIUM, this.k((long)var3), 12.0F, var8, 10.5F, -6515539, true);
      var1.m$17(InterRegular.MEDIUM, var11, var5 - 12.0F, var8, 10.5F, -6515539, true);
      float var18 = 3.0F + var16;
      var1.m$p(var13, var8 - var18 / 2.0F, var14, var18, var18 / 2.0F, 570425343);
      if (var17 > 0.0F) {
         var1.m$r(
            var13,
            var8 - var18 / 2.0F,
            Math.max(var18, var14 * var17),
            var18,
            var18 / 2.0F,
            UiHelper2.m$1(),
            UiHelper2.m$0()
         );
      }

      if (var16 > 0.01F) {
         float var19 = var13 + var14 * var17;
         var1.m$y(var19 - 5.0F, var8 - 5.0F, 10.0F, 10.0F, 5.0F, 3.0F, RenderHelper.m$e(-16777216, 0.4F * var16));
         var1.m$5(var19, var8, 5.0F * var16, -1);
      }
   }

   private void k(
      RenderHelper2 var1,
      MediaActiveRecord var2,
      UserAgent.StatusData var3,
      double var4,
      float var6,
      float var7,
      float[] var8,
      boolean var9,
      boolean var10
   ) {
      float var12 = 92.0F;
      float var13 = var12 + 9.0F;
      float var14 = var6 - 24.0F;
      int var15 = this.P.m$d();
      float var16 = WidgetsHelper.height(var15);
      var1.m$n(Math.min(1.0F, var7 / 29.0F));
      float var17 = this.k5.value;
      switch (var3.status()) {
         case SYNCED:
            double var22 = var4 + this.T.get() + (this.k(var2) ? 0 : UserAgent.offset(var2));
            var1.m$n(var17 * (var2.playing() ? 1.0F : 0.72F));
            this.kx.render(var1, var3.lyrics(), var22, 12.0F, var13, var14, var16, var15 >= 3 ? 1 : 0, !var10);
            var1.m$k();
            boolean var20 = var9
               && var8 != null
               && var8[1] >= var12
               && var8[1] <= var12 + var7
               && var8[0] >= 0.0F
               && var8[0] <= var6;
            float var21 = this.kA.m$0(var20, var1.dt);
            if (var21 > 0.01F) {
               this.k(var1, var2, var6, var12 + 4.0F, var21, var8);
            }
            break;
         case LOADING:
            this.k(var1, var13, var14, var15);
            break;
         default:
            String var18 = switch (var3.status()) {
               case INSTRUMENTAL -> "Instrumental";
               case UNSYNCED -> "Lyrics aren't synced for this song";
               case OFFLINE -> "Lyrics unavailable right now";
               default -> "No lyrics for this song";
            };
            int var19 = var3.status() == UserAgent.EnumLD.INSTRUMENTAL ? '\ue122' : '\ue118';
            var1.icon(var19, 18.0F, var13 + 10.0F, 12.0F, -6515539);
            var1.m$15(InterRegular.MEDIUM, var18, 30.0F, var13 + 10.0F, 11.5F, -6515539);
      }

      var1.m$k();
   }

   private void k(RenderHelper2 var1, float var2, float var3, int var4) {
      float[] var6 = new float[]{0.72F, 0.9F, 0.58F, 0.8F, 0.66F};
      float var7 = var1.time % 1.4F / 1.4F;
      int var8 = 0;

      while (var8 < var4) {
         float var9 = var3 * var6[var8 % var6.length];
         float var10 = var2 + var8 * 26.0F + 10.0F;
         var1.m$p(12.0F, var10 - 4.5F, var9, 9.0F, 4.5F, 318767103);
         float var11 = -48.0F + (var3 + 120.0F) * var7;
         var1.m$o(12.0F, var10 - 4.5F, var9, 9.0F);
         var1.m$r(var11 - 40.0F, var10 - 4.5F, 40.0F, 9.0F, 0.0F, 16777215, 352321535);
         var1.m$r(var11, var10 - 4.5F, 40.0F, 9.0F, 0.0F, 352321535, 16777215);
         var1.m$l();
         var8++;
         if (false) {
            break;
         }
      }
   }

   private void k(RenderHelper2 var1, MediaActiveRecord var2, float var3, float var4, float var5, float[] var6) {
      int var7 = UserAgent.offset(var2);
      String var8 = var7 == 0 ? "Sync" : String.format(Locale.ROOT, "%+d ms", var7);
      float var9 = Math.max(var1.width(InterRegular.SEMIBOLD, var8, 10.0F, true), 34.0F);
      float var10 = 24.0F + var9 + 6.0F + 18.0F + 8.0F;
      float var11 = var3 - 12.0F - var10;
      this.kR = var11;
      this.f = var10;
      var1.m$n(var5);
      var1.m$y(var11, var4 + 2.0F, var10, 22.0F, 11.0F, 6.0F, 1711276032);
      var1.m$p(var11, var4, var10, 22.0F, 11.0F, -182839520);
      var1.m$12(var11, var4, var10, 22.0F, 11.0F, 1.0F, 486539263);
      float var12 = var11 + 4.0F + 9.0F;
      float var13 = var11 + var10 - 4.0F - 9.0F;
      float var14 = this.Z[4].m$0(k(var6, var12, var4 + 11.0F, 10.0F), var1.dt);
      float var15 = this.Z[5].m$0(k(var6, var13, var4 + 11.0F, 10.0F), var1.dt);
      var1.m$5(var12, var4 + 11.0F, 9.0F, RenderHelper.m$e(-1, 0.05F + 0.08F * var14));
      var1.m$5(var13, var4 + 11.0F, 9.0F, RenderHelper.m$e(-1, 0.05F + 0.08F * var15));
      var1.icon(57628, var12, var4 + 11.0F, 11.0F, RenderHelper.m$6(-4672828, -790792, var14));
      var1.icon(57661, var13, var4 + 11.0F, 11.0F, RenderHelper.m$6(-4672828, -790792, var15));
      var1.m$14(
         InterRegular.SEMIBOLD, var8, var11 + var10 / 2.0F, var4 + 11.0F, 10.0F, var7 == 0 ? -4672828 : UiHelper2.m$0()
      );
      var1.m$k();
   }

   private String k(long var1) {
      SpotifyContract var3 = this.m$1s();
      return var3 == null ? "" : var3.time(var1);
   }

   @Override
   public boolean m$1o(float var1, float var2, int var3) {
      MediaActiveRecord var4 = Playpause.m$2();
      if (var4.active() && var3 == 0) {
         float var5 = this.I.m$7();
         float var6 = 35.0F;
         if (this.A.value > 0.5F) {
            if (k(new float[]{var1, var2}, this.k(2, var5), var6, 13.0F)) {
               Playpause.m$a();
               UiHelper.m$0(UiHelper.EnumLA.CLICK, var4.playing() ? 0.9F : 1.1F);
               return true;
            }

            if (k(new float[]{var1, var2}, this.k(3, var5), var6, 13.0F)) {
               Playpause.m$3();
               UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.15F);
               return true;
            }

            if (k(new float[]{var1, var2}, this.k(1, var5), var6, 13.0F)) {
               Playpause.m$7();
               UiHelper.m$0(UiHelper.EnumLA.CLICK, 0.95F);
               return true;
            }

            if (var4.volume() >= 0 && k(new float[]{var1, var2}, this.k(0, var5), var6, 13.0F)) {
               if (var4.volume() > 0) {
                  this.L = var4.volume();
               }

               Playpause.m$8(var4.volume() == 0 ? Math.max(5, this.L) : 0);
               this.t = System.currentTimeMillis() + 1200L;
               UiHelper.m$0(var4.volume() == 0 ? UiHelper.EnumLA.TOGGLE_ON : UiHelper.EnumLA.TOGGLE_OFF);
               return true;
            }
         }

         float var7 = 78.0F;
         if (var4.canSeek()
            && var4.durationMs() > 0L
            && var2 >= var7 - 9.0F
            && var2 <= var7 + 9.0F
            && var1 >= this.kb - 6.0F
            && var1 <= this.kb + this.o + 6.0F) {
            this.E = true;
            this.m$1p(var1, var2);
            return true;
         } else {
            if (this.kA.value > 0.5F) {
               float var8 = 96.0F;
               if (k(new float[]{var1, var2}, this.kR + 13.0F, var8 + 11.0F, 10.0F)) {
                  UserAgent.m$4(var4, -50);
                  UiHelper.m$0(UiHelper.EnumLA.SLIDER, 0.9F);
                  return true;
               }

               if (k(new float[]{var1, var2}, this.kR + this.f - 13.0F, var8 + 11.0F, 10.0F)) {
                  UserAgent.m$4(var4, 50);
                  UiHelper.m$0(UiHelper.EnumLA.SLIDER, 1.1F);
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public void m$1p(float var1, float var2) {
      MediaActiveRecord var3 = Playpause.m$2();
      if (this.E && var3.durationMs() > 0L && !(this.o <= 0.0F)) {
         float var4 = Math.max(0.0F, Math.min(1.0F, (var1 - this.kb) / this.o));
         SpotifyContract var5 = this.m$1s();
         if (var5 != null) {
            this.kM = var5.seek(var4, var3.durationMs());
         }
      }
   }

   @Override
   public void m$1q() {
      if (this.E) {
         Playpause.seek(Math.round(this.kM));
         UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.2F, 0.7F);
      }

      this.E = false;
   }

   @Override
   public boolean m$1r(float var1, float var2, double var3) {
      MediaActiveRecord var5 = Playpause.m$2();
      float var6 = this.I.m$7();
      if (var5.active()
         && var5.volume() >= 0
         && !(this.A.value < 0.5F)
         && k(new float[]{var1, var2}, this.k(0, var6), 35.0F, 13.0F)) {
         Playpause.m$8(var5.volume() + (var3 > 0.0 ? 5 : -5));
         this.t = System.currentTimeMillis() + 1200L;
         UiHelper.m$0(UiHelper.EnumLA.SLIDER, 0.8F + var5.volume() / 200.0F);
         return true;
      } else {
         return false;
      }
   }
}
