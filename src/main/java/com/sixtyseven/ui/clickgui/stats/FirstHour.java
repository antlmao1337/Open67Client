package com.sixtyseven.ui.clickgui.stats;

import com.sixtyseven.config.ConfigHelper;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsInterface2;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.function.DoubleSupplier;

public final class FirstHour extends StatsHelper {
   private static final int x = 26;
   private static final float n = 12.0F;
   private static final float l = 15.0F;
   private static final float B = 18.0F;
   private static final float X = 220.0F;
   private static final float q = 23.0F;
   private static final float F = 49.0F;
   private static final float O = 23.0F;
   private static final float a = 30.0F;
   private final ComponentsHelper2[] r = new ComponentsHelper2[7];
   private final float[] D = new float[7];
   private Object h = new Object();
   private long K = Long.MIN_VALUE;
   private final List<FirstHour.IconData> b = new ArrayList<>();

   public FirstHour(ComponentsInterface2 var1) {
      super(var1);
      int var3 = 0;

      while (var3 < 7) {
         this.r[var3] = new ComponentsHelper2(20.0F, 10.0F);
         var3++;
         if (false) {
            break;
         }
      }

      this.b.add(new FirstHour.IconData(57479, "First hour", 3600.0, () -> ConfigHelper.m$8().totalSeconds));
      this.b.add(new FirstHour.IconData(57824, "10 hours", 36000.0, () -> ConfigHelper.m$8().totalSeconds));
      this.b.add(new FirstHour.IconData(58227, "100 hours", 360000.0, () -> ConfigHelper.m$8().totalSeconds));
      this.b.add(new FirstHour.IconData(57554, "7-day streak", 7.0, () -> ConfigHelper.m$8().m$2()));
      this.b.add(new FirstHour.IconData(58041, "30-day streak", 30.0, () -> ConfigHelper.m$8().m$2()));
      this.b.add(new FirstHour.IconData(58036, "1,000 hits", 1000.0, () -> ConfigHelper.m$8().hits));
      this.b.add(new FirstHour.IconData(58035, "10,000 hits", 10000.0, () -> ConfigHelper.m$8().hits));
      this.b.add(new FirstHour.IconData(58297, "10 km travelled", 10000.0, () -> ConfigHelper.m$8().m$l()));
      this.b.add(new FirstHour.IconData(58686, "100 km travelled", 100000.0, () -> ConfigHelper.m$8().m$l()));
      this.b.add(new FirstHour.IconData(57400, "50 sessions", 50.0, () -> ConfigHelper.m$8().sessions));
      this.b.add(new FirstHour.IconData(57764, "5 friends", 5.0, com.sixtyseven.social.Singleplayer::m$3));
      this.b.add(new FirstHour.IconData(57576, "5 places", 5.0, () -> ConfigHelper.m$8().places.size()));
   }

   @Override
   public void m$b() {
      super.m$b();
      Arrays.fill(this.D, 0.0F);
   }

   @Override
   public void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      this.shown = this.shown + var1.ui.dt;
      float var7 = 12.0F;
      float var8 = Math.round((var4 - var7) * 0.665F);
      float var9 = var4 - var7 - var8;
      float var10 = Math.max(92.0F, Math.min(112.0F, var5 - 220.0F - var7));
      float var11 = Math.max(220.0F, var5 - var10 - var7);
      this.X(var1, var2, var3, var8, var11, var6);
      this.b(var1, var2 + var8 + var7, var3, var9, var11, var6);
      this.k(var1, var2, var3 + var11 + var7, var8, var10);
      this.k(var1, var2 + var8 + var7, var3 + var11 + var7, var9, var10, var6);
   }

   private void X(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      ConfigHelper var9 = ConfigHelper.m$8();
      var8.m$n(this.m$1(0.0F));
      Singleplayer.m$0(var8, var2, var3, var4, var5);
      LocalDate var10 = LocalDate.now();
      LocalDate var11 = var10.minusDays(var10.getDayOfWeek().getValue() - 1).minusWeeks(25L);
      double var12 = 60.0;
      double var14 = 0.0;
      LocalDate var16 = var11;

      while (!var16.isAfter(var10)) {
         double var17 = var9.m$h(var16);
         var12 = Math.max(var12, var17);
         var14 += var17;
         var16 = var16.plusDays(1L);
         if (false) {
            break;
         }
      }

      float var55 = var2 + 18.0F;
      float var56 = var2 + var4 - 18.0F;
      Singleplayer.m$6(var8, "Last 6 months", var55, var3 + 23.0F);
      long var18 = Math.round(var14 / 60.0);
      float var20 = var8.m$15(
         InterRegular.BOLD, var18 / 60L + "h " + var18 % 60L + "m", var55, var3 + 49.0F, 24.0F, -790792
      );
      if (var14 <= 0.0) {
         var8.m$15(
            InterRegular.REGULAR,
            "Your first sessions will fill this in",
            var55 + var20 + 12.0F,
            var3 + 49.0F,
            11.5F,
            -9344641
         );
      }

      int var21 = var9.streak();
      int var22 = Math.max(var21, var9.m$2());
      String var23 = var21 + "-day streak";
      String var24 = "Best " + var22;
      float var25 = 29.0F
         + var8.width(InterRegular.SEMIBOLD, var23, 11.5F)
         + 7.0F
         + var8.width(InterRegular.MEDIUM, var24, 11.5F)
         + 10.0F;
      float var26 = var56 - var25;
      int var27 = UiHelper2.EnumLA.SUNSET.base;
      var8.m$p(var26, var3 + 49.0F - 13.0F, var25, 26.0F, 8.0F, RenderHelper.m$e(var27, var21 > 0 ? 0.1F : 0.05F));
      var8.m$12(
         var26, var3 + 49.0F - 13.0F, var25, 26.0F, 8.0F, 1.0F, RenderHelper.m$e(var27, var21 > 0 ? 0.22F : 0.1F)
      );
      var8.icon(57554, var26 + 10.0F + 6.5F, var3 + 49.0F, 13.0F, var21 > 0 ? var27 : -11646887);
      float var28 = var26
         + 10.0F
         + 13.0F
         + 6.0F
         + var8.m$15(
            InterRegular.SEMIBOLD,
            var23,
            var26 + 10.0F + 13.0F + 6.0F,
            var3 + 49.0F,
            11.5F,
            var21 > 0 ? UiHelper2.EnumLA.SUNSET.hi : -9344641
         );
      var8.m$15(InterRegular.MEDIUM, var24, var28 + 7.0F, var3 + 49.0F, 11.5F, -9344641);
      float var29 = var3 + var5 - 23.0F;
      float var30 = 102.0F;
      float var31 = var29 - 9.0F - var30;
      float var32 = var31 - 9.0F;
      float var33 = var55 + 30.0F;
      float var34 = 387.0F;
      String[] var35 = new String[]{"Mon", "", "Wed", "", "Fri", "", ""};

      for (int var36 = 0; var36 < 7; var36++) {
         if (!var35[var36].isEmpty()) {
            var8.m$15(InterRegular.REGULAR, var35[var36], var55, var31 + var36 * 15.0F + 6.0F, 9.5F, -9344641);
         }
      }

      int var57 = -1;
      LocalDate var37 = null;
      float var38 = 0.0F;
      float var39 = 0.0F;

      for (int var40 = 0; var40 < 26; var40++) {
         LocalDate var41 = var11.plusWeeks(var40);
         if (var41.getMonthValue() != var57) {
            var57 = var41.getMonthValue();
            if (var40 < 24) {
               var8.m$15(
                  InterRegular.REGULAR,
                  var41.getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH),
                  var33 + var40 * 15.0F,
                  var32,
                  9.5F,
                  -9344641
               );
            }
         }

         for (int var42 = 0; var42 < 7; var42++) {
            LocalDate var43 = var41.plusDays(var42);
            if (!var43.isAfter(var10)) {
               double var44 = var9.m$h(var43);
               int var46 = var44 < 60.0 ? 0 : Math.min(4, 1 + (int)(var44 / var12 * 3.999));
               float var47 = var33 + var40 * 15.0F;
               float var48 = var31 + var42 * 15.0F;
               float var49 = this.m$1(0.05F + var40 * 0.012F + var42 * 0.004F);
               if (!(var49 <= 0.01F)) {
                  var8.m$m();
                  if (var49 < 0.999F) {
                     var8.m$3();
                     var8.scale(0.4F + 0.6F * var49, var47 + 6.0F, var48 + 6.0F);
                  }

                  var8.m$n(var49);
                  m$2(var8, var47, var48, 12.0F, var46);
                  var8.m$k();
                  if (var49 < 0.999F) {
                     var8.m$9();
                  }

                  var8.m$j();
                  if (var6 && var1.m$6(var47 - 1.5F, var48 - 1.5F, 15.0F, 15.0F)) {
                     var37 = var43;
                     var38 = var47;
                     var39 = var48;
                  }
               }
            }
         }
      }

      if (var37 != null) {
         var8.m$12(var38 - 2.0F, var39 - 2.0F, 16.0F, 16.0F, 4.5F, 1.0F, -1275068417);
         double var58 = var9.m$h(var37);
         if (this.K != var37.toEpochDay()) {
            this.K = var37.toEpochDay();
            this.h = new Object();
         }

         this.screen
            .tooltip()
            .m$1(
               this.h,
               var58 >= 60.0 ? Singleplayer.duration(var58) + " played" : "No play",
               var37.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.ENGLISH)
                  + " "
                  + var37.getDayOfMonth()
                  + " "
                  + var37.getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH)
            );
      }

      float var59 = var33 + var34;
      float var60 = var8.width(InterRegular.REGULAR, "More", 9.5F);
      var8.m$15(InterRegular.REGULAR, "More", var59 - var60, var29, 9.5F, -9344641);
      float var61 = var59 - var60 - 6.0F - 66.0F;
      int var62 = 0;

      while (var62 < 5) {
         m$2(var8, var61 + var62 * 14, var29 - 5.0F, 10.0F, var62);
         var62++;
         if (false) {
            break;
         }
      }

      var8.m$17(InterRegular.REGULAR, "Less", var61 - 6.0F, var29, 9.5F, -9344641, false);
      float var63 = var32 - 6.0F;
      float var64 = var29 + 6.0F;
      float var45 = var59 + 18.0F;
      float var65 = var45 + 18.0F;
      float var66 = var56 - var65;
      var8.m$p(var45, var63, 1.0F, var64 - var63, 0.0F, 234881023);
      double var67 = var9.sessions > 0 ? (double)var9.totalSeconds / var9.sessions : 0.0;
      String[][] var50 = new String[][]{
         {"Sessions", String.valueOf(var9.sessions)},
         {"Avg. session", Singleplayer.duration(var67)},
         {"Longest", Singleplayer.duration(var9.longestSession)}
      };
      float var51 = (var64 - var63) / 3.0F;

      for (int var52 = 0; var52 < 3; var52++) {
         float var53 = var63 + var52 * var51;
         float var54 = var53 + var51 / 2.0F;
         var8.m$15(
            InterRegular.REGULAR,
            var8.m$7(InterRegular.REGULAR, var50[var52][0], 10.5F, var66),
            var65,
            var54 - 9.0F,
            10.5F,
            -9344641
         );
         var8.m$15(InterRegular.SEMIBOLD, var50[var52][1], var65, var54 + 8.0F, 14.5F, -790792, true);
         if (var52 < 2) {
            var8.m$p(var65, var53 + var51 - 0.5F, var66, 1.0F, 0.0F, 201326591);
         }
      }

      var8.m$k();
   }

   static void m$2(RenderHelper2 var0, float var1, float var2, float var3, int var4) {
      switch (var4) {
         case 0:
            var0.m$p(var1, var2, var3, var3, 3.0F, 234881023);
            break;
         case 1:
            var0.m$p(var1, var2, var3, var3, 3.0F, UiHelper2.accent(0.24F));
            break;
         case 2:
            var0.m$p(var1, var2, var3, var3, 3.0F, UiHelper2.accent(0.44F));
            break;
         case 3:
            var0.m$p(var1, var2, var3, var3, 3.0F, UiHelper2.accent(0.7F));
            break;
         default:
            var0.m$p(var1, var2, var3, var3, 3.0F, UiHelper2.m$0());
      }
   }

   private void b(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      ConfigHelper var9 = ConfigHelper.m$8();
      var8.m$n(this.m$1(0.06F));
      Singleplayer.m$0(var8, var2, var3, var4, var5);
      Singleplayer.m$6(var8, "This week", var2 + 18.0F, var3 + 23.0F);
      LocalDate var10 = LocalDate.now();
      double var11 = 0.0;
      double var13 = 0.0;
      double var15 = 60.0;
      double[] var17 = new double[7];
      int var18 = 0;

      while (var18 < 7) {
         var17[var18] = var9.m$h(var10.minusDays(6 - var18));
         var11 += var17[var18];
         var15 = Math.max(var15, var17[var18]);
         var13 += var9.m$h(var10.minusDays(13 - var18));
         var18++;
         if (false) {
            break;
         }
      }

      float var34 = var8.m$15(
         InterRegular.BOLD, Singleplayer.duration(var11), var2 + 18.0F, var3 + 49.0F, 24.0F, -790792
      );
      Singleplayer.m$3(var8, var2 + 18.0F + var34 + 10.0F, var3 + 49.0F, Singleplayer.m$1(var11, var13));
      float var19 = var3 + var5 - 23.0F;
      float var20 = var3 + 49.0F + 22.0F;
      float var21 = var19 - 11.0F;
      float var22 = 8.0F;
      float var23 = (var4 - 36.0F - var22 * 6.0F) / 7.0F;
      var8.m$p(var2 + 18.0F, var21, var4 - 36.0F, 1.0F, 0.0F, 234881023);

      for (int var24 = 0; var24 < 7; var24++) {
         LocalDate var25 = var10.minusDays(6 - var24);
         float var26 = var2 + 18.0F + var24 * (var23 + var22);
         float var27 = (float)Math.max(0.03, var17[var24] / var15);
         float var28 = this.m$1(0.15F + var24 * 0.04F);
         this.D[var24] = this.D[var24] + (var27 * var28 - this.D[var24]) * Math.min(1.0F, var8.dt * 9.0F);
         float var29 = Math.max(3.0F, (var21 - var20) * this.D[var24]);
         boolean var30 = var6 && var1.m$6(var26 - var22 / 2.0F, var20, var23 + var22, var21 - var20 + 22.0F);
         float var31 = this.r[var24].m$0(var30, var8.dt);
         boolean var32 = var24 == 6;
         if (var32) {
            var8.m$p(
               var26,
               var21 - var29,
               var23,
               var29,
               4.0F,
               4.0F,
               0.0F,
               0.0F,
               RenderHelper.m$b(UiHelper2.accent(), 0.12F * var31)
            );
         } else {
            var8.m$p(
               var26, var21 - var29, var23, var29, 4.0F, 4.0F, 0.0F, 0.0F, RenderHelper.m$e(-1, 0.09F + 0.09F * var31)
            );
         }

         String var33 = var25.getDayOfWeek().getDisplayName(TextStyle.NARROW, Locale.ENGLISH);
         var8.m$14(
            var32 ? InterRegular.BOLD : InterRegular.REGULAR,
            var33,
            var26 + var23 / 2.0F,
            var19,
            9.5F,
            var32 ? -790792 : -9344641
         );
         if (var30) {
            this.screen
               .tooltip()
               .m$1(
                  this.r[var24],
                  Singleplayer.duration(var17[var24]),
                  var25.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH)
               );
         }
      }

      var8.m$k();
   }

   private void k(ComponentsHelper4 var1, float var2, float var3, float var4, float var5) {
      RenderHelper2 var7 = var1.ui;
      ConfigHelper var8 = ConfigHelper.m$8();
      var7.m$n(this.m$1(0.12F));
      Singleplayer.m$0(var7, var2, var3, var4, var5);
      float[] var9 = new float[]{1.35F, 1.3F, 0.75F, 0.85F};
      float var10 = 0.0F;

      for (float var14 : var9) {
         var10 += var14;
         if (false) {
            break;
         }
      }

      float var23 = var2;
      float var24 = var3 + 23.0F;
      float var25 = var3 + var5 - 23.0F;
      float var26 = var25 - 18.0F;
      int var15 = 0;

      while (var15 < 4) {
         float var16 = var4 * var9[var15] / var10;
         float var17 = var23 + 18.0F;
         float var18 = var16 - 18.0F - 10.0F;
         if (var15 > 0) {
            var7.m$p(var23, var3 + 18.0F, 1.0F, var5 - 36.0F, 0.0F, 234881023);
         }

         switch (var15) {
            case 0:
               Singleplayer.m$6(var7, "Favourite server", var17, var24);
               ConfigHelper.NestedLA var29 = var8.m$7();
               String var31 = var29 == null
                  ? ""
                  : var8.places
                     .entrySet()
                     .stream()
                     .filter(var1x -> var1x.getValue() == var29)
                     .map(Entry::getKey)
                     .findFirst()
                     .orElse("");
               if (var29 == null) {
                  this.k(var7, var17, var26, var25, "—", "Join a server or world", var18);
               } else {
                  float var21 = 28.0F;
                  Singleplayer.m$a(var7, var31, var29, var17, (var26 + var25) / 2.0F - var21 / 2.0F, var21);
                  this.k(
                     var7,
                     var17 + var21 + 10.0F,
                     var26,
                     var25,
                     var29.name,
                     Singleplayer.m$5(var29.seconds) + " played",
                     var18 - var21 - 10.0F
                  );
               }
               break;
            case 1:
               Singleplayer.m$6(var7, "Most used module", var17, var24);
               String var28 = var8.m$6();
               double var30 = var28 == null ? 0.0 : var8.moduleSeconds.getOrDefault(var28, 0.0);
               String var32 = var28 == null
                  ? "Switch a few on to find out"
                  : (
                     var30 > 0.0 && var8.totalSeconds > 0L
                        ? "on in "
                           + Math.min(100L, Math.round(var30 / var8.totalSeconds * 100.0))
                           + "% of your playtime"
                        : (var8.m$5() == 1 ? "switched on once" : "switched on " + var8.m$5() + " times")
                  );
               this.k(var7, var17, var26, var25, var28 == null ? "—" : var28, var32, var18);
               break;
            case 2:
               Singleplayer.m$6(var7, "Best CPS", var17, var24);
               String var27 = var8.bestCps > 0
                  ? "on "
                     + LocalDate.ofEpochDay(var8.bestCpsDay).getDayOfMonth()
                     + " "
                     + LocalDate.ofEpochDay(var8.bestCpsDay).getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH)
                  : "Click away";
               this.k(var7, var17, var26, var25, var8.bestCps > 0 ? String.valueOf(var8.bestCps) : "—", var27, var18);
               break;
            default:
               Singleplayer.m$6(var7, "Travelled", var17, var24);
               String var19 = var8.m$a();
               String var10000;
               if (var19 == null) {
                  var10000 = "Go for a walk";
               } else {
                  switch (var19) {
                     case "sprint":
                        var10000 = "mostly sprinting";
                        break;
                     case "swim":
                        var10000 = "mostly swimming";
                        break;
                     case "fly":
                        var10000 = "mostly flying";
                        break;
                     case "ride":
                        var10000 = "mostly riding";
                        break;
                     default:
                        var10000 = "mostly walking";
                  }
               }

               String var20 = var10000;
               this.k(var7, var17, var26, var25, var8.m$l() > 0.0 ? Singleplayer.m$4(var8.m$l()) : "—", var20, var18);
         }

         var23 += var16;
         var15++;
         if (false) {
            break;
         }
      }

      var7.m$k();
   }

   private void k(RenderHelper2 var1, float var2, float var3, float var4, String var5, String var6, float var7) {
      var1.m$15(InterRegular.SEMIBOLD, var1.m$7(InterRegular.SEMIBOLD, var5, 14.0F, var7), var2, var3, 14.0F, -790792);
      var1.m$15(InterRegular.REGULAR, var1.m$7(InterRegular.REGULAR, var6, 10.5F, var7), var2, var4, 10.5F, -9344641);
   }

   private void k(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      var8.m$n(this.m$1(0.18F));
      Singleplayer.m$0(var8, var2, var3, var4, var5);
      ArrayList<FirstHour.IconData> var9 = new ArrayList<>();
      ArrayList<FirstHour.IconData> var10 = new ArrayList<>();

      for (FirstHour.IconData var12 : this.b) {
         (var12.progress() >= 1.0 ? var9 : var10).add(var12);
      }

      var10.sort((var0, var1x) -> Double.compare(var1x.progress(), var0.progress()));
      Singleplayer.m$6(var8, "Milestones", var2 + 18.0F, var3 + 23.0F);
      Singleplayer.m$7(var8, var9.size() + " of " + this.b.size(), var2 + var4 - 18.0F, var3 + 23.0F);
      ArrayList var24 = new ArrayList(var9.subList(Math.max(0, var9.size() - 3), var9.size()));

      for (FirstHour.IconData var13 : var10) {
         if (var24.size() >= 5) {
            break;
         }

         var24.add(var13);
      }

      float var26 = var3 + var5 - 23.0F;
      float var27 = var3 + 23.0F + 10.0F;
      float var14 = var26 - 11.0F;
      float var15 = Math.min(36.0F, var14 - var27);
      float var16 = (var4 - 36.0F - var15 * 5.0F) / 4.0F;
      float var17 = (var27 + var14) / 2.0F;

      for (int var18 = 0; var18 < var24.size(); var18++) {
         FirstHour.IconData var19;
         boolean var21;
         boolean var22;
         label64: {
            var19 = (FirstHour.IconData)var24.get(var18);
            float var20 = var2 + 18.0F + var18 * (var15 + var16) + var15 / 2.0F;
            var21 = var19.progress() >= 1.0;
            var22 = var6 && var1.m$6(var20 - var15 / 2.0F, var17 - var15 / 2.0F, var15, var15);
            float var23 = var22 ? 2.0F : 0.0F;
            if (var21) {
               var8.m$5(var20, var17 - var23, var15 / 2.0F, UiHelper2.accent(0.18F));
               var8.m$t(var20, var17 - var23, var15 / 2.0F, 1.0F, UiHelper2.accent(0.4F));
               var8.icon(var19.icon(), var20, var17 - var23, 15.0F, UiHelper2.m$0());
               if (true) {
                  break label64;
               }
            }

            var8.m$5(var20, var17 - var23, var15 / 2.0F, 184549375);
            var8.m$t(var20, var17 - var23, var15 / 2.0F - 1.5F, 2.5F, 285212671);
            var8.m$1(
               var20,
               var17 - var23,
               var15 / 2.0F - 0.25F,
               2.5F,
               0.0F,
               (float)((Math.PI * 2) * var19.progress()),
               UiHelper2.accent()
            );
            var8.icon(var19.icon(), var20, var17 - var23, 15.0F, -9344641);
         }

         if (var22) {
            this.screen
               .tooltip()
               .m$1(var19, var19.name(), var21 ? "Unlocked" : Math.round(var19.progress() * 100.0) + "% there");
         }
      }

      label55: {
         FirstHour.IconData var28 = var10.isEmpty() ? null : (FirstHour.IconData)var10.get(0);
         if (var28 != null) {
            float var29 = var2
               + 18.0F
               + var8.m$15(InterRegular.REGULAR, "Next: ", var2 + 18.0F, var26, 10.5F, -9344641);
            var29 += var8.m$15(InterRegular.SEMIBOLD, var28.name(), var29, var26, 10.5F, -790792);
            var8.m$15(
               InterRegular.REGULAR, " · " + Math.round(var28.progress() * 100.0) + "%", var29, var26, 10.5F, -9344641
            );
            if (true) {
               break label55;
            }
         }

         var8.m$15(InterRegular.SEMIBOLD, "Every milestone unlocked", var2 + 18.0F, var26, 10.5F, UiHelper2.m$0());
      }

      var8.m$k();
   }

   private record IconData(int icon, String name, double target, DoubleSupplier value) {
      double progress() {
         return Math.min(1.0, this.value.getAsDouble() / this.target);
      }
   }
}
