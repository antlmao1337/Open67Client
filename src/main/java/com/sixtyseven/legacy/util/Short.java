package com.sixtyseven.legacy.util;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;

public final class Short {
   private static final String[] b = new String[]{"qt", "q", "t", "b", "m", "k"};
   private static final String[] X = new String[]{"QT", "Q", "T", "B", "M", "k"};
   private static final int[] l = new int[]{18, 15, 12, 9, 6, 3};
   private static final Pattern k = Pattern.compile("\\d[\\d.,]*(?:\\s?(?:[qQ][tT]|[kKmMbBtTqQ]))?");

   private Short() {
   }

   public static double m$3(String var0) {
      if (var0 == null) {
         return Double.NaN;
      } else {
         String var2 = var0.trim().toLowerCase(Locale.ROOT).replaceAll("[,\\s_]", "");

         while (!var2.isEmpty() && (var2.charAt(0) == '$' || var2.charAt(0) == 8364 || var2.charAt(0) == 163)) {
            var2 = var2.substring(1);
         }

         if (var2.isEmpty()) {
            return Double.NaN;
         } else {
            for (int var3 = 0; var3 < b.length; var3++) {
               if (var2.endsWith(b[var3]) && var2.length() > b[var3].length()) {
                  String var4 = var2.substring(0, var2.length() - b[var3].length());

                  try {
                     return Double.parseDouble(var4) * Math.pow(10.0, l[var3]);
                  } catch (NumberFormatException var6) {
                     return Double.NaN;
                  }
               }
            }

            try {
               return Double.parseDouble(var2);
            } catch (NumberFormatException var7) {
               return Double.NaN;
            }
         }
      }
   }

   public static String m$7(double var0) {
      double var3 = Math.abs(var0);

      for (int var5 = 0; var5 < l.length; var5++) {
         double var6 = Math.pow(10.0, l[var5]);
         if (var3 >= var6) {
            double var8 = Math.round(var0 / var6 * 10.0) / 10.0;
            return k(var8) + X[var5];
         }
      }

      return Long.toString(Math.round(var0));
   }

   public static String m$0(double var0) {
      return String.format(Locale.US, "%,d", (long)Math.floor(var0));
   }

   public static String m$4(double var0) {
      return Long.toString((long)Math.floor(var0));
   }

   public static String m$1(double var0, String var2) {
      return switch (var2) {
         case "Short" -> m$7(var0);
         case "Plain" -> m$4(var0);
         default -> m$0(var0);
      };
   }

   private static String k(double var0) {
      return var0 == Math.floor(var0) && !Double.isInfinite(var0) ? Long.toString((long)var0) : String.valueOf(var0);
   }

   public static int[] m$2(String var0) {
      Matcher var2 = k.matcher(var0);
      int var3 = -1;
      int var4 = -1;

      while (var2.find()) {
         var3 = var2.start();
         var4 = var2.end();
         if (false) {
            break;
         }
      }

      return var3 < 0 ? null : new int[]{var3, var4};
   }

   public static int[] m$8(String var0) {
      for (int var2 = 0; var2 < var0.length(); var2++) {
         if (Character.isDigit(var0.charAt(var2))) {
            return new int[]{var2, var0.length()};
         }
      }

      return null;
   }

   public static Text m$5(Text var0, String var1) {
      return k(var0, var1, false);
   }

   public static Text m$6(Text var0, String var1) {
      return k(var0, var1, true);
   }

   private static Text k(Text var0, String var1, boolean var2) {
      ArrayList var4 = new ArrayList();
      ArrayList<String> var5 = new ArrayList<>();
      var0.visit((var2x, var3) -> {
         var4.add(var2x);
         var5.add(var3);
         return Optional.empty();
      }, Style.EMPTY);
      StringBuilder var6 = new StringBuilder();

      for (String var8 : var5) {
         var6.append(var8);
      }

      int[] var20 = var2 ? m$8(var6.toString()) : m$2(var6.toString());
      if (var20 == null) {
         return var0;
      } else {
         int var21 = var20[0];
         int var9 = var20[1];
         MutableText var10 = Text.empty();
         int var11 = 0;
         boolean var12 = false;
         int var13 = 0;

         while (var13 < var5.size()) {
            String var14 = (String)var5.get(var13);
            Style var15 = (Style)var4.get(var13);
            int var17 = var11 + var14.length();
            int var18 = Math.min(var17, var21);
            if (var18 > var11) {
               var10.append(Text.literal(var14.substring(0, var18 - var11)).setStyle(var15));
            }

            if (!var12 && var21 >= var11 && var21 < var17) {
               var10.append(Text.literal(var1).setStyle(var15));
               var12 = true;
            }

            int var19 = Math.max(var11, var9);
            if (var17 > var19) {
               var10.append(Text.literal(var14.substring(var19 - var11)).setStyle(var15));
            }

            var11 = var17;
            var13++;
            if (false) {
               break;
            }
         }

         if (!var12) {
            var10.append(Text.literal(var1));
         }

         return var10;
      }
   }
}
