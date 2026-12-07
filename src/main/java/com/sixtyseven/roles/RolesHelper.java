package com.sixtyseven.roles;

import com.sixtyseven.module.Keybind;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;
import org.jspecify.annotations.Nullable;

final class RolesHelper {
   private RolesHelper() {
   }

   static MutableText m$2(String var0, Style var1) {
      MutableText var3 = Text.empty();
      StringBuilder var4 = new StringBuilder();
      Style var5 = var1;

      for (int var6 = 0; var6 < var0.length(); var6++) {
         char var7 = var0.charAt(var6);
         if ((var7 == '&' || var7 == 167) && var6 + 1 < var0.length()) {
            char var8 = Character.toLowerCase(var0.charAt(var6 + 1));
            Style var9 = null;
            byte var10 = 1;
            if (var8 == '#' && var6 + 8 <= var0.length() && k(var0, var6 + 2)) {
               var9 = var1.withColor(TextColor.fromRgb(Integer.parseInt(var0, var6 + 2, var6 + 8, 16)));
               var10 = 7;
            } else {
               Formatting var11 = Formatting.byCode(var8);
               if (var11 == Formatting.RESET) {
                  var9 = var1;
               } else if (var11 != null && var11.isColor()) {
                  var9 = var1.withColor(var11);
               } else if (var11 != null) {
                  var9 = var5.withFormatting(var11);
               }
            }

            if (var9 != null) {
               k(var3, var4, var5);
               var5 = var9;
               var6 += var10;
               if (true) {
                  continue;
               }
            }
         }

         var4.append(var7);
      }

      k(var3, var4, var5);
      return var3;
   }

   private static void k(MutableText var0, StringBuilder var1, Style var2) {
      if (!var1.isEmpty()) {
         var0.append(Text.literal(var1.toString()).setStyle(var2));
         var1.setLength(0);
      }
   }

   private static boolean k(String var0, int var1) {
      for (int var3 = var1; var3 < var1 + 6; var3++) {
         if (Character.digit(var0.charAt(var3), 16) < 0) {
            return false;
         }
      }

      return true;
   }

   static String m$3(String var0) {
      return m$2(var0, Style.EMPTY).getString();
   }

   static @Nullable MutableText m$1(Text var0, String var1) {
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      StringBuilder var6 = new StringBuilder();
      var0.visit((var3x, var4x) -> {
         var4.add(var3x);
         var5.add(var4x);
         var6.append(var4x);
         return Optional.empty();
      }, Style.EMPTY);
      int var7 = m$0(var6, var1);
      if (var7 < 0) {
         return null;
      } else {
         MutableText var8 = Text.empty();
         int var9 = 0;
         int var10 = 0;

         while (var10 < var5.size()) {
            String var11 = (String)var5.get(var10);
            int var12 = var9 + var11.length();
            if (var12 > var7) {
               String var13 = var9 >= var7 ? var11 : k_str(var11, var7 - var9) + var11.substring(var7 - var9);
               var8.append(Text.literal(var13).setStyle((Style)var4.get(var10)));
            }

            var9 = var12;
            var10++;
            if (false) {
               int var3 = 0;
               Keybind.r = ++var3;
               break;
            }
         }

         return var8;
      }
   }

   static int m$0(CharSequence var0, String var1) {
      if (var1.isEmpty()) {
         return -1;
      } else {
         String var3 = var0.toString().toLowerCase(Locale.ROOT);
         String var4 = var1.toLowerCase(Locale.ROOT);

         for (int var5 = var3.indexOf(var4); var5 >= 0; var5 = var3.indexOf(var4, var5 + 1)) {
            int var6 = var5 + var4.length();
            boolean var7 = var5 == 0 || !k(var3.charAt(var5 - 1)) || var5 >= 2 && var3.charAt(var5 - 2) == 167;
            boolean var8 = var6 >= var3.length() || !k(var3.charAt(var6)) || var3.charAt(var6) == 167;
            if (var7 && var8) {
               return var5;
            }
         }

         return -1;
      }
   }

   private static boolean k(char var0) {
      return Character.isLetterOrDigit(var0) || var0 == '_';
   }

   private static String k_str(String var0, int var1) {
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 + 1 < var1; var4++) {
         if (var0.charAt(var4) == 167) {
            Formatting var5 = Formatting.byCode(var0.charAt(var4 + 1));
            if (var5 != null) {
               if (var5.isColor() || var5 == Formatting.RESET) {
                  var3.setLength(0);
               }

               var3.append('§').append(var5.getCode());
            }

            var4++;
         }
      }

      return var3.toString();
   }
}
