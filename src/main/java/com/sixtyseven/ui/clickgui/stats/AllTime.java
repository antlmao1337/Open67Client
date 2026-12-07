package com.sixtyseven.ui.clickgui.stats;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.config.ConfigHelper;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsInterface2;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;

public final class AllTime extends StatsHelper {
   private static final int[] X = new int[]{7, 30, 90, 0};
   private static final String[] q = new String[]{"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
   private final StatsHelper2 l = new StatsHelper2("7 days", "30 days", "90 days", "All time");
   private final AnimationHelper2 b = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private final Object[] O = new Object[168];
   private float a;
   private float r;
   private float h;
   private float B;

   public AllTime(ComponentsInterface2 var1) {
      super(var1);
      int var3 = 0;

      while (var3 < this.O.length) {
         this.O[var3] = new Object();
         var3++;
         if (false) {
            break;
         }
      }
   }

   @Override
   public void m$b() {
      super.m$b();
      this.b.snap(0.0F);
      this.B = 0.0F;
   }

   public void m$d(int var1) {
      this.l.selected = Math.max(0, Math.min(3, var1));
      this.B = 0.0F;
   }

   private List<LocalDate> k(int var1) {
      LocalDate var3 = LocalDate.now();
      int var4 = var1;
      if (var1 == 0) {
         long var5 = Math.min(
            ConfigHelper.m$8().firstSeenDay,
            ConfigHelper.m$8().daily.keySet().stream().mapToLong(Long::longValue).min().orElse(var3.toEpochDay())
         );
         var4 = (int)Math.max(7L, var3.toEpochDay() - var5 + 1L);
      }

      ArrayList var7 = new ArrayList(var4);
      int var6 = var4 - 1;

      while (var6 >= 0) {
         var7.add(var3.minusDays(var6));
         var6--;
         if (false) {
            break;
         }
      }

      return var7;
   }

   @Override
   public void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      this.shown = this.shown + var8.dt;
      this.r = var3;
      this.h = var5;
      float var9 = Math.max(0.0F, this.a - var5);
      this.b.target = Math.max(0.0F, Math.min(var9, this.b.target));
      float var10 = this.b.m$2(var8.dt);
      var1.m$8(var2 - 4.0F, var3, var4 + 8.0F, var5);
      boolean var11 = var6 && var1.m$5();
      float var12 = var3 - var10;
      int var14 = X[this.l.selected];
      ConfigHelper var15 = ConfigHelper.m$8();
      var var16 = this.k(var14);
      this.l.render(var1, var2, var12, 0.0F, 32.0F, 11.8F, var11);
      String var17 = var14 == 0 ? "Everything since you joined" : "Compared with the previous " + var14 + " days";
      var8.m$17(InterRegular.REGULAR, var17, var2 + var4, var12 + 16.0F, 11.5F, -9344641, false);
      float var13 = var12 + 44.0F;
      double var18 = 0.0;
      double var20 = 0.0;
      int var22 = 0;
      int var23 = 0;
      int var24 = 0;
      int var25 = 0;
      Iterator var26 = var16.iterator();

      double var10000;
      while (true) {
         if (var26.hasNext()) {
            LocalDate var27 = (LocalDate)var26.next();
            var18 += var15.m$h(var27);
            if (true) {
               var22 += var15.m$i(var27);
               var24 += var15.m$h(var27) >= 60.0 ? 1 : 0;
               if (var14 > 0) {
                  LocalDate var28 = var27.minusDays(var14);
                  var20 += var15.m$h(var28);
                  var23 += var15.m$i(var28);
                  var25 += var15.m$h(var28) >= 60.0 ? 1 : 0;
               }
               continue;
            }
         } else if (var22 > 0) {
            var10000 = var18 / var22;
            break;
         }

         var10000 = 0.0;
         break;
      }

      double var44 = var10000;
      double var45 = var23 > 0 ? var20 / var23 : 0.0;
      float var30 = 76.0F;
      var8.m$n(this.m$1(0.02F));
      Singleplayer.m$0(var8, var2, var13, var4, var30);
      String[] var31 = new String[]{"Playtime", "Sessions", "Avg. session", "Active days"};
      String[] var32 = new String[]{
         Singleplayer.duration(var18),
         String.valueOf(var22),
         Singleplayer.duration(var44),
         var24 + " / " + var16.size()
      };
      Integer[] var33 = var14 == 0
         ? new Integer[]{null, null, null, null}
         : new Integer[]{
            Singleplayer.m$1(var18, var20),
            Singleplayer.m$1(var22, var23),
            Singleplayer.m$1(var44, var45),
            Singleplayer.m$1(var24, var25)
         };
      int var34 = 0;

      while (var34 < 4) {
         float var35 = var2 + var34 * var4 / 4.0F;
         if (var34 > 0) {
            var8.m$p(var35, var13 + 14.0F, 1.0F, var30 - 28.0F, 0.0F, 234881023);
         }

         Singleplayer.m$6(var8, var31[var34], var35 + 18.0F, var13 + 22.0F);
         float var36 = var8.text(InterRegular.BOLD, var32[var34], var35 + 18.0F, var13 + 36.0F, 20.0F, -790792);
         Singleplayer.m$3(var8, var35 + 18.0F + var36 + 8.0F, var13 + 48.0F, var33[var34]);
         var34++;
         if (false) {
            break;
         }
      }

      var8.m$k();
      var13 += var30 + 12.0F;
      float var46 = Math.max(170.0F, var5 - 44.0F - (var30 + 12.0F) - 34.0F);
      var8.m$n(this.m$1(0.08F));
      Singleplayer.m$0(var8, var2, var13, var4, var46);
      var8.text(InterRegular.SEMIBOLD, "Playtime", var2 + 18.0F, var13 + 14.0F, 13.0F, -790792);
      var8.m$17(
         InterRegular.REGULAR,
         var16.size() <= 14 ? "Per day" : "Per day · hover for details",
         var2 + var4 - 18.0F,
         var13 + 21.0F,
         11.0F,
         -9344641,
         false
      );
      this.B = Math.min(1.0F, this.B + var8.dt * 1.6F);
      if (var16.size() <= 14) {
         this.k(var1, var16, var2 + 18.0F, var13 + 44.0F, var4 - 36.0F, var46 - 44.0F - 12.0F, var11);
      } else {
         this.X(var1, var16, var2 + 18.0F, var13 + 44.0F, var4 - 36.0F, var46 - 44.0F - 14.0F, var11);
      }

      var8.m$k();
      var13 += var46 + 12.0F;
      float var47 = (var4 - 12.0F) / 2.0F;
      float var48 = 196.0F;
      var8.m$n(this.m$1(0.14F));
      this.k(var1, var2, var13, var47, var48, var11);
      this.X(var1, var2 + var47 + 12.0F, var13, var47, var48);
      var8.m$k();
      var13 += var48 + 12.0F;
      var8.m$n(this.m$1(0.2F));
      this.b(var1, var2, var13, var47, var48);
      this.k(var1, var2 + var47 + 12.0F, var13, var47, var48);
      var8.m$k();
      var13 += var48;
      this.a = var13 - var12 + 4.0F;
      var1.m$7();
      float var37 = Math.min(1.0F, var10 / 20.0F);
      float var38 = Math.min(1.0F, (var9 - var10) / 20.0F);
      if (var37 > 0.01F) {
         int var39 = RenderHelper.m$6(-15331043, -15922670, 0.4F);
         var8.m$s(
            var2 - 4.0F, var3, var4 + 8.0F, 24.0F, 0.0F, RenderHelper.m$3(var39, var37), RenderHelper.m$e(var39, 0.0F)
         );
      }

      if (var38 > 0.01F) {
         int var49 = RenderHelper.m$6(-15331043, -15922670, 0.9F);
         var8.m$s(
            var2 - 4.0F,
            var3 + var5 - 24.0F,
            var4 + 8.0F,
            24.0F,
            0.0F,
            RenderHelper.m$e(var49, 0.0F),
            RenderHelper.m$3(var49, var38)
         );
      }
   }

   private void k(
      ComponentsHelper4 var1, List<LocalDate> var2, float var3, float var4, float var5, float var6, boolean var7
   ) {
      RenderHelper2 var9 = var1.ui;
      ConfigHelper var10 = ConfigHelper.m$8();
      double var11 = 3600.0;
      double var13 = 0.0;

      for (LocalDate var16 : var2) {
         var11 = Math.max(var11, var10.m$h(var16));
         var13 += var10.m$h(var16);
      }

      double var37 = Math.ceil(var11 / 3600.0) * 3600.0;
      float var17 = var3 + 34.0F;
      float var18 = var5 - 34.0F;
      float var19 = var6 - 22.0F;
      int var20 = 0;

      while (var20 <= 2) {
         float var21 = var4 + var19 - var19 * var20 / 2.0F;
         var9.m$p(var17, var21, var18, 1.0F, 0.0F, 234881023);
         var9.m$17(
            InterRegular.REGULAR, var20 == 0 ? "0" : k(var37 * var20 / 2.0), var17 - 8.0F, var21, 9.5F, -9344641, false
         );
         var20++;
         if (false) {
            break;
         }
      }

      double var38 = var13 / var2.size();
      float var22 = var18 / var2.size();
      float var23 = Math.min(66.0F, var22 - 18.0F);
      LocalDate var24 = LocalDate.now();
      int var25 = 0;

      while (var25 < var2.size()) {
         LocalDate var26 = (LocalDate)var2.get(var25);
         double var27 = var10.m$h(var26);
         float var29 = Math.max(0.0F, Math.min(1.0F, this.B * 1.4F - var25 * 0.05F));
         float var30 = 1.0F - (1.0F - var29) * (1.0F - var29) * (1.0F - var29);
         float var31 = Math.max(2.0F, (float)(var27 / var37) * var19 * var30);
         float var32 = var17 + var25 * var22 + (var22 - var23) / 2.0F;
         float var33 = var4 + var19 - var31;
         boolean var34 = var26.equals(var24);
         boolean var35 = var7 && var1.m$6(var17 + var25 * var22, var4, var22, var6);
         if (var34) {
            var9.m$p(var32, var33, var23, var31, 7.0F, 7.0F, 4.0F, 4.0F, UiHelper2.accent());
         } else {
            var9.m$p(var32, var33, var23, var31, 7.0F, 7.0F, 4.0F, 4.0F, RenderHelper.m$e(-1, var35 ? 0.18F : 0.1F));
         }

         if ((var34 || var35) && var30 > 0.5F) {
            var9.m$14(
               InterRegular.SEMIBOLD,
               Singleplayer.duration(var27),
               var32 + var23 / 2.0F,
               var33 - 10.0F,
               10.5F,
               var34 ? UiHelper2.m$0() : -5791816
            );
         }

         String var36 = var34 ? "Today" : var26.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
         var9.m$14(
            var34 ? InterRegular.SEMIBOLD : InterRegular.REGULAR,
            var36,
            var32 + var23 / 2.0F,
            var4 + var6 - 6.0F,
            10.5F,
            var34 ? -790792 : -9344641
         );
         var25++;
         if (false) {
            break;
         }
      }

      float var39 = var4 + var19 - (float)(var38 / var37) * var19;
      if (var38 > 0.0) {
         Singleplayer.m$2(var9, var17, var17 + var18, var39, 872415231);
         k(var9, "avg " + Singleplayer.duration(var38), var17 + 2.0F, var39);
      }
   }

   private static void k(RenderHelper2 var0, String var1, float var2, float var3) {
      float var4 = var0.width(InterRegular.MEDIUM, var1, 9.5F) + 10.0F;
      var0.m$p(var2, var3 - 8.0F, var4, 16.0F, 5.0F, -266397399);
      var0.m$12(var2, var3 - 8.0F, var4, 16.0F, 5.0F, 1.0F, 352321535);
      var0.m$15(InterRegular.MEDIUM, var1, var2 + 5.0F, var3, 9.5F, -5791816);
   }

   private static String k(double var0) {
      double var2 = var0 / 3600.0;
      return var2 == Math.floor(var2) ? (long)var2 + "h" : String.format(Locale.ROOT, "%.1fh", var2);
   }

   private void X(
      ComponentsHelper4 var1, List<LocalDate> var2, float var3, float var4, float var5, float var6, boolean var7
   ) {
      RenderHelper2 var9 = var1.ui;
      ConfigHelper var10 = ConfigHelper.m$8();
      boolean var11 = var2.size() > 120;
      ArrayList<double[]> var12 = new ArrayList<>();
      ArrayList var13 = new ArrayList();
      if (var11) {
         int var14 = var2.size();

         while (var14 >= 7) {
            double var15 = 0.0;
            int var17 = var14 - 7;

            while (var17 < var14) {
               var15 += var10.m$h((LocalDate)var2.get(var17));
               var17++;
               if (false) {
                  break;
               }
            }

            var12.add(0, new double[]{var15});
            var13.add(0, (LocalDate)var2.get(var14 - 7));
            var14 -= 7;
            if (false) {
               break;
            }
         }
      } else {
         for (LocalDate var46 : var2) {
            var12.add(new double[]{var10.m$h(var46)});
            var13.add(var46);
            if (false) {
               break;
            }
         }
      }

      int var45 = var12.size();
      double var47 = 3600.0;
      double var48 = 0.0;

      for (double[] var20 : var12) {
         var47 = Math.max(var47, var20[0]);
         var48 += var20[0];
      }

      double var49 = Math.ceil(var47 / 3600.0) * 3600.0;
      float var21 = var3 + 34.0F;
      float var22 = var5 - 34.0F - 6.0F;
      float var23 = var6 - 20.0F;
      int var24 = 0;

      while (var24 <= 2) {
         float var25 = var4 + var23 - var23 * var24 / 2.0F;
         var9.m$p(var21, var25, var22, 1.0F, 0.0F, 234881023);
         var9.m$17(
            InterRegular.REGULAR, var24 == 0 ? "0" : k(var49 * var24 / 2.0), var21 - 8.0F, var25, 9.5F, -9344641, false
         );
         var24++;
         if (false) {
            break;
         }
      }

      float[] var50 = new float[var45];
      float[] var51 = new float[var45];
      int var26 = 0;

      while (var26 < var45) {
         var50[var26] = var21 + (var45 == 1 ? 0.0F : var22 * var26 / (var45 - 1));
         var51[var26] = var4 + var23 - (float)(((double[])var12.get(var26))[0] / var49) * var23;
         var26++;
         if (false) {
            break;
         }
      }

      ArrayList var52 = new ArrayList();
      int var27 = var45 <= 40 ? 6 : (var45 <= 100 ? 3 : 1);

      for (int var28 = 0; var28 < var45 - 1; var28++) {
         float var29 = var50[Math.max(0, var28 - 1)];
         float var30 = var51[Math.max(0, var28 - 1)];
         float var31 = var50[Math.min(var45 - 1, var28 + 2)];
         float var32 = var51[Math.min(var45 - 1, var28 + 2)];
         int var33 = 0;

         while (var33 < var27) {
            float var34 = (float)var33 / var27;
            float var35 = k(var29, var50[var28], var50[var28 + 1], var31, var34);
            float var36 = k(var30, var51[var28], var51[var28 + 1], var32, var34);
            var52.add(new float[]{var35, Math.min(var4 + var23, Math.max(var4, var36))});
            var33++;
            if (false) {
               break;
            }
         }
      }

      var52.add(new float[]{var50[var45 - 1], var51[var45 - 1]});
      float var53 = 1.0F - (1.0F - this.B) * (1.0F - this.B) * (1.0F - this.B);
      float var54 = var21 + var22 * var53;
      float var55 = var4 + var23;
      int var56 = 0;

      while (true) {
         if (var56 < var52.size() - 1) {
            float[] var58 = (float[])var52.get(var56);
            float[] var60 = (float[])var52.get(var56 + 1);
            if (false) {
               break;
            }

            if (!(var58[0] > var54)) {
               float var64 = Math.min(var60[0], var54);
               float var68 = var60[0] > var54
                  ? var58[1] + (var60[1] - var58[1]) * (var54 - var58[0]) / Math.max(0.001F, var60[0] - var58[0])
                  : var60[1];
               int var72 = UiHelper2.accent(0.2F * (var55 - var58[1]) / var23);
               int var37 = UiHelper2.accent(0.2F * (var55 - var68) / var23);
               var9.m$a(
                  var58[0],
                  var58[1],
                  var64,
                  var68,
                  var64,
                  var55,
                  var58[0],
                  var55,
                  var72,
                  var37,
                  UiHelper2.accent(0.0F),
                  UiHelper2.accent(0.0F)
               );
               var56++;
               if (true) {
                  continue;
               }
            }
         }

         var56 = 0;
         break;
      }

      while (var56 < var52.size() - 1) {
         float[] var59 = (float[])var52.get(var56);
         float[] var61 = (float[])var52.get(var56 + 1);
         if (var59[0] > var54) {
            break;
         }

         float var65 = Math.min(var61[0], var54);
         float var69 = var61[0] > var54
            ? var59[1] + (var61[1] - var59[1]) * (var54 - var59[0]) / Math.max(0.001F, var61[0] - var59[0])
            : var61[1];
         var9.m$h(var59[0], var59[1], var65, var69, 2.0F, UiHelper2.m$0());
         var56++;
         if (false) {
            break;
         }
      }

      double var57 = var48 / var45;
      if (var57 > 0.0) {
         float var62 = var55 - (float)(var57 / var49) * var23;
         Singleplayer.m$2(var9, var21, var21 + var22, var62, 872415231);
         String var10001 = Singleplayer.duration(var57);
         String var42 = var11 ? " a week" : "";
         String var43 = var10001;
         k(var9, "avg " + var43 + var42, var21 + 2.0F, var62);
      }

      int[] var63 = new int[]{0, var45 / 3, 2 * var45 / 3, var45 - 1};
      int var66 = 0;

      while (var66 < var63.length) {
         int var70 = var63[var66];
         String var73 = ((LocalDate)var13.get(var70)).getDayOfMonth()
            + " "
            + ((LocalDate)var13.get(var70)).getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
         float var75 = var9.width(InterRegular.REGULAR, var73, 9.5F);
         float var38 = var66 == 0
            ? var50[var70]
            : (var66 == var63.length - 1 ? var50[var70] - var75 : var50[var70] - var75 / 2.0F);
         var9.m$15(InterRegular.REGULAR, var73, var38, var4 + var6 - 4.0F, 9.5F, -9344641);
         var66++;
         if (false) {
            break;
         }
      }

      if (var7 && var1.m$6(var21 - 6.0F, var4, var22 + 12.0F, var23 + 4.0F) && var53 > 0.95F) {
         var66 = Math.max(0, Math.min(var45 - 1, Math.round((var1.mouseX - var21) / var22 * (var45 - 1))));
         var9.m$p(var50[var66] - 0.5F, var4, 1.0F, var23, 0.0F, 956301311);
         var9.m$5(var50[var66], var51[var66], 6.0F, UiHelper2.accent());
         var9.m$5(var50[var66], var51[var66], 3.5F, -1);
         String var71 = Singleplayer.duration(((double[])var12.get(var66))[0]);
         LocalDate var74 = (LocalDate)var13.get(var66);
         String var76 = (
               var11 ? "Week of " : var74.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.ENGLISH) + " "
            )
            + var74.getDayOfMonth()
            + " "
            + var74.getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
         float var77 = var9.width(InterRegular.SEMIBOLD, var71, 12.0F)
            + 8.0F
            + var9.width(InterRegular.REGULAR, var76, 10.5F)
            + 18.0F;
         float var39 = Math.max(var21, Math.min(var21 + var22 - var77, var50[var66] - var77 / 2.0F));
         float var40 = Math.max(var4 - 4.0F, var51[var66] - 38.0F);
         var9.m$y(var39, var40 + 6.0F, var77, 26.0F, 8.0F, 8.0F, 1711276032);
         var9.m$p(var39, var40, var77, 26.0F, 8.0F, -149088473);
         var9.m$12(var39, var40, var77, 26.0F, 8.0F, 1.0F, 486539263);
         float var41 = var39
            + 9.0F
            + var9.m$15(InterRegular.SEMIBOLD, var71, var39 + 9.0F, var40 + 13.0F, 12.0F, -790792);
         var9.m$15(InterRegular.REGULAR, var76, var41 + 8.0F, var40 + 13.0F, 10.5F, -9344641);
      }
   }

   private static float k(float var0, float var1, float var2, float var3, float var4) {
      float var5 = var4 * var4;
      float var6 = var5 * var4;
      return 0.5F
         * (
            2.0F * var1
               + (-var0 + var2) * var4
               + (2.0F * var0 - 5.0F * var1 + 4.0F * var2 - var3) * var5
               + (-var0 + 3.0F * var1 - 3.0F * var2 + var3) * var6
         );
   }

   private void k(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      ConfigHelper var9 = ConfigHelper.m$8();
      Singleplayer.m$0(var8, var2, var3, var4, var5);
      var8.text(InterRegular.SEMIBOLD, "When you play", var2 + 18.0F, var3 + 14.0F, 13.0F, -790792);
      var8.m$17(
         InterRegular.REGULAR, "Your week, hour by hour", var2 + var4 - 18.0F, var3 + 21.0F, 11.0F, -9344641, false
      );
      double var10 = 1.0;

      for (double var15 : var9.weekHours) {
         var10 = Math.max(var10, var15);
         if (false) {
            break;
         }
      }

      float var24 = var2 + 18.0F + 30.0F;
      float var25 = var4 - 36.0F - 30.0F;
      float var26 = var25 / 24.0F;
      float var27 = var26 - 2.5F;
      float var16 = var3 + 44.0F;
      int var17 = -1;

      for (int var18 = 0; var18 < 7; var18++) {
         float var19 = var16 + var18 * 14;
         var8.m$15(InterRegular.REGULAR, q[var18], var2 + 18.0F, var19 + 5.5F, 9.5F, -9344641);

         for (int var20 = 0; var20 < 24; var20++) {
            int var21 = var18 * 24 + var20;
            float var22 = (float)(var9.weekHours[var21] / var10);
            float var23 = var24 + var20 * var26;
            var8.m$p(var23, var19, var27, 11.0F, 3.0F, UiHelper2.accent(0.04F + var22 * 0.86F));
            if (var6 && var1.m$6(var23 - 1.0F, var19 - 1.5F, var26, 14.0F)) {
               var17 = var21;
               var8.m$12(var23 - 1.5F, var19 - 1.5F, var27 + 3.0F, 14.0F, 4.0F, 1.0F, -1275068417);
            }
         }
      }

      int[] var28 = new int[]{0, 6, 12, 18};
      int var30 = var28.length;
      int var32 = 0;

      while (true) {
         if (var32 >= var30) {
            if (var17 >= 0) {
               this.screen
                  .tooltip()
                  .m$1(
                     this.O[var17],
                     q[var17 / 24] + " " + String.format(Locale.ROOT, "%02d:00", var17 % 24),
                     Singleplayer.duration(var9.weekHours[var17]) + " played at this hour, all time"
                  );
            }
            break;
         }

         int var34 = var28[var32];
         var8.m$15(
            InterRegular.MEDIUM,
            String.format(Locale.ROOT, "%02d:00", var34),
            var24 + var34 * var26,
            var16 + 98.0F + 6.0F,
            9.5F,
            -9344641
         );
         if (false) {
            break;
         }

         var32++;
      }

      int var29 = var9.m$3();
      float var31 = var3 + var5 - 16.0F - 16.0F;
      var8.m$p(var2 + 18.0F, var31 - 2.0F, var4 - 36.0F, 32.0F, 9.0F, UiHelper2.accent(0.07F));
      var8.icon(
         var29 < 0 || var29 % 24 < 18 && var29 % 24 >= 5 ? '\ue179' : '\ue215',
         var2 + 34.0F,
         var31 + 14.0F,
         14.0F,
         UiHelper2.m$0()
      );
      if (var29 < 0) {
         var8.m$15(
            InterRegular.REGULAR,
            "Play a little and your rhythm shows up here.",
            var2 + 48.0F,
            var31 + 14.0F,
            11.5F,
            -5791816
         );
      } else {
         var32 = var29 % 24;
         String var35 = var32 < 5
            ? "nights"
            : (var32 < 12 ? "mornings" : (var32 < 17 ? "afternoons" : (var32 < 22 ? "evenings" : "nights")));
         String var36 = ConfigHelper.m$o(var29).getDisplayName(TextStyle.FULL, Locale.ENGLISH);
         float var37 = var2
            + 48.0F
            + var8.m$15(InterRegular.REGULAR, "You play most on ", var2 + 48.0F, var31 + 14.0F, 11.5F, -5791816);
         var37 += var8.m$15(InterRegular.SEMIBOLD, var36 + " " + var35, var37, var31 + 14.0F, 11.5F, -790792);
         var8.m$15(
            InterRegular.REGULAR,
            String.format(Locale.ROOT, ", around %02d:00 – %02d:00.", var32, (var32 + 2) % 24),
            var37,
            var31 + 14.0F,
            11.5F,
            -5791816
         );
      }
   }

   private void X(ComponentsHelper4 var1, float var2, float var3, float var4, float var5) {
      RenderHelper2 var7 = var1.ui;
      ConfigHelper var8 = ConfigHelper.m$8();
      Singleplayer.m$0(var7, var2, var3, var4, var5);
      var7.text(InterRegular.SEMIBOLD, "Where you play", var2 + 18.0F, var3 + 14.0F, 13.0F, -790792);
      var var9 = new ArrayList<>(var8.places.entrySet());
      var9.sort(
         (var0, var1x) -> Double.compare(
            ((ConfigHelper.NestedLA)var1x.getValue()).seconds, ((ConfigHelper.NestedLA)var0.getValue()).seconds
         )
      );
      var7.m$17(
         InterRegular.REGULAR,
         var9.size() == 1 ? "1 place" : var9.size() + " places",
         var2 + var4 - 18.0F,
         var3 + 21.0F,
         11.0F,
         -9344641,
         false
      );
      if (var9.isEmpty()) {
         var7.m$14(
            InterRegular.REGULAR,
            "Servers and worlds you play on show up here.",
            var2 + var4 / 2.0F,
            var3 + var5 / 2.0F + 8.0F,
            11.5F,
            -9344641
         );
      } else {
         double var10 = 0.0;

         for (Entry var13 : var9) {
            var10 += ((ConfigHelper.NestedLA)var13.getValue()).seconds;
            if (false) {
               break;
            }
         }

         float var20 = var3 + 42.0F;
         int var21 = 0;

         while (var21 < Math.min(4, var9.size())) {
            Entry var14 = (Entry)var9.get(var21);
            ConfigHelper.NestedLA var15 = (ConfigHelper.NestedLA)var14.getValue();
            float var16 = var10 > 0.0 ? (float)(var15.seconds / var10) : 0.0F;
            Singleplayer.m$a(var7, (String)var14.getKey(), var15, var2 + 18.0F, var20 + 2.0F, 30.0F);
            float var17 = var2 + 18.0F + 42.0F;
            float var18 = var2 + var4 - 18.0F;
            var7.m$15(
               InterRegular.SEMIBOLD,
               var7.m$7(InterRegular.SEMIBOLD, var15.name, 12.5F, var18 - var17 - 60.0F),
               var17,
               var20 + 7.0F,
               12.5F,
               -790792
            );
            var7.m$17(InterRegular.SEMIBOLD, Singleplayer.m$5(var15.seconds), var18, var20 + 7.0F, 12.0F, -790792, true);
            var7.m$15(
               InterRegular.REGULAR,
               var7.m$7(InterRegular.REGULAR, var15.address, 10.5F, var18 - var17 - 40.0F),
               var17,
               var20 + 21.0F,
               10.5F,
               -9344641
            );
            var7.m$17(
               InterRegular.REGULAR, Math.round(var16 * 100.0F) + "%", var18, var20 + 21.0F, 10.5F, -9344641, true
            );
            float var19 = (var18 - var17) * var16 * this.m$1(0.25F + var21 * 0.06F);
            var7.m$p(var17, var20 + 30.0F, var18 - var17, 4.0F, 2.0F, 234881023);
            if (var19 > 0.5F) {
               var7.m$p(
                  var17,
                  var20 + 30.0F,
                  Math.max(4.0F, var19),
                  4.0F,
                  2.0F,
                  var15.icon != null ? UiHelper2.accent() : Singleplayer.m$9(var15)
               );
            }

            var20 += 38.0F;
            var21++;
            if (false) {
               break;
            }
         }
      }
   }

   private void b(ComponentsHelper4 var1, float var2, float var3, float var4, float var5) {
      RenderHelper2 var7 = var1.ui;
      ConfigHelper var8 = ConfigHelper.m$8();
      Singleplayer.m$0(var7, var2, var3, var4, var5);
      var7.text(InterRegular.SEMIBOLD, "Modules you use most", var2 + 18.0F, var3 + 14.0F, 13.0F, -790792);
      var7.m$17(InterRegular.REGULAR, "Time switched on", var2 + var4 - 18.0F, var3 + 21.0F, 11.0F, -9344641, false);
      var var9 = new ArrayList<>(var8.moduleSeconds.entrySet());
      var9.sort((var0, var1x) -> Double.compare((Double)var1x.getValue(), (Double)var0.getValue()));
      if (var9.isEmpty()) {
         var7.m$14(
            InterRegular.REGULAR,
            "Play with a few modules on and they show up here.",
            var2 + var4 / 2.0F,
            var3 + var5 / 2.0F + 8.0F,
            11.5F,
            -9344641
         );
      } else {
         double var10 = (Double)((Entry)var9.get(0)).getValue();
         float var12 = var3 + 50.0F;
         int var13 = 0;

         while (var13 < Math.min(5, var9.size())) {
            Entry var14 = (Entry)var9.get(var13);
            float var15 = var2 + 18.0F + 112.0F;
            float var16 = var4 - 36.0F - 112.0F - 58.0F;
            var7.m$15(
               InterRegular.REGULAR,
               var7.m$7(InterRegular.REGULAR, (String)var14.getKey(), 12.0F, 104.0F),
               var2 + 18.0F,
               var12,
               12.0F,
               -5791816
            );
            var7.m$p(var15, var12 - 4.0F, var16, 8.0F, 4.0F, 184549375);
            float var17 = (float)(var16 * (Double)var14.getValue() / var10) * this.m$1(0.3F + var13 * 0.05F);
            if (var17 > 1.0F) {
               var7.m$p(var15, var12 - 4.0F, Math.max(8.0F, var17), 8.0F, 4.0F, UiHelper2.accent());
            }

            var7.m$17(
               InterRegular.SEMIBOLD,
               Singleplayer.m$5((Double)var14.getValue()),
               var2 + var4 - 18.0F,
               var12,
               11.5F,
               -790792,
               true
            );
            var12 += 29.0F;
            var13++;
            if (false) {
               break;
            }
         }
      }
   }

   private void k(ComponentsHelper4 var1, float var2, float var3, float var4, float var5) {
      RenderHelper2 var7 = var1.ui;
      ConfigHelper var8 = ConfigHelper.m$8();
      Singleplayer.m$0(var7, var2, var3, var4, var5);
      var7.text(InterRegular.SEMIBOLD, "All-time", var2 + 18.0F, var3 + 14.0F, 13.0F, -790792);
      LocalDate var9 = LocalDate.ofEpochDay(var8.firstSeenDay);
      var7.m$17(
         InterRegular.REGULAR,
         "Since " + var9.getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH) + " " + var9.getYear(),
         var2 + var4 - 18.0F,
         var3 + 21.0F,
         11.0F,
         -9344641,
         false
      );
      Object[][] var10 = new Object[][]{
         {58036, Singleplayer.m$8(var8.hits), "Hits landed"},
         {57632, var8.bestCps > 0 ? String.valueOf(var8.bestCps) : "—", "Best CPS"},
         {58822, Singleplayer.m$8(var8.blocksBroken), "Blocks broken"},
         {58297, Singleplayer.m$4(var8.m$l()), "Distance travelled"},
         {57889, Singleplayer.m$8(var8.deaths), "Deaths"},
         {57700, Singleplayer.m$8(var8.m$4()), "Emotes played"}
      };
      float var11 = (var4 - 36.0F - 14.0F) / 2.0F;
      int var12 = 0;

      while (var12 < var10.length) {
         float var13 = var2 + 18.0F + var12 % 2 * (var11 + 14.0F);
         float var14 = var3 + 46.0F + var12 / 2 * 46;
         var7.m$p(var13, var14, 32.0F, 32.0F, 10.0F, 184549375);
         var7.icon((Integer)var10[var12][0], var13 + 16.0F, var14 + 16.0F, 15.0F, -9344641);
         var7.m$15(InterRegular.SEMIBOLD, (String)var10[var12][1], var13 + 43.0F, var14 + 9.0F, 14.0F, -790792, true);
         var7.m$15(InterRegular.REGULAR, (String)var10[var12][2], var13 + 43.0F, var14 + 25.0F, 10.5F, -9344641);
         var12++;
         if (false) {
            break;
         }
      }
   }

   @Override
   public boolean m$7(ComponentsHelper4 var1, int var2) {
      if (!var1.m$6(0.0F, this.r, 1000000.0F, this.h)) {
         return false;
      } else {
         int var3 = this.l.click(var1);
         if (var3 >= 0) {
            this.B = 0.0F;
            UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.15F);
            return true;
         } else {
            return var3 == -2;
         }
      }
   }

   @Override
   public boolean m$a(ComponentsHelper4 var1, double var2) {
      float var4 = Math.max(0.0F, this.a - this.h);
      this.b.m$0(Math.max(0.0F, Math.min(var4, this.b.target - (float)var2 * 60.0F)));
      return true;
   }
}
