package com.sixtyseven.legacy.staff;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

public final class StarOnly {
   private static final String[] a = new String[]{
      "Star Only",
      "Rank Only",
      "Names Only",
      "Staff",
      "(?i)",
      "coowner",
      "owner",
      "manager",
      "administrator",
      "admin",
      "developer",
      "dev",
      "srmod",
      "seniormod",
      "moderator",
      "mod",
      "srhelper",
      "seniorhelper",
      "helper",
      "trialmod",
      "trial",
      "builder",
      "support",
      "staff",
      ", ",
      "coowner",
      "Co-Owner",
      "owner",
      "Owner",
      "manager",
      "Manager",
      "administrator",
      "Admin",
      "admin",
      "Admin",
      "developer",
      "Dev",
      "dev",
      "Dev",
      "srmod",
      "Sr.Mod",
      "seniormod",
      "Sr.Mod",
      "moderator",
      "Mod",
      "mod",
      "Mod",
      "srhelper",
      "Sr.Helper",
      "seniorhelper",
      "Sr.Helper",
      "helper",
      "Helper",
      "trialmod",
      "Trial",
      "trial",
      "Trial",
      "builder",
      "Builder",
      "support",
      "Support",
      "staff",
      "Staff",
      "Star + Rank",
      "Star Only",
      "Rank Only",
      "Names Only",
      "★☆✦✧✪✩✫✬✭✮✯⭐✰❂⚝✴✵✶✷✸✹⍟"
   };
   public static final String MODE_STAR_RANK = StarOnly.a[63];
   public static final String MODE_STAR;
   public static final String MODE_RANK;
   public static final String MODE_NAMES;
   public static final String DEFAULT_SYMBOLS;
   public static final List<String> DEFAULT_RANK_KEYWORDS = List.of(
      "coowner",
      "owner",
      "manager",
      "administrator",
      "admin",
      "developer",
      "dev",
      "srmod",
      "seniormod",
      "moderator",
      "mod",
      "srhelper",
      "seniorhelper",
      "helper",
      "trialmod",
      "trial",
      "builder",
      "support",
      "staff"
   );
   public static final String DEFAULT_RANK_KEYWORDS_STRING = String.join(", ", DEFAULT_RANK_KEYWORDS);
   private static final Map<String, String> k = Map.ofEntries(
      Map.entry("coowner", "Co-Owner"),
      Map.entry("owner", "Owner"),
      Map.entry("manager", "Manager"),
      Map.entry("administrator", "Admin"),
      Map.entry("admin", "Admin"),
      Map.entry("developer", "Dev"),
      Map.entry("dev", "Dev"),
      Map.entry("srmod", "Sr.Mod"),
      Map.entry("seniormod", "Sr.Mod"),
      Map.entry("moderator", "Mod"),
      Map.entry("mod", "Mod"),
      Map.entry("srhelper", "Sr.Helper"),
      Map.entry("seniorhelper", "Sr.Helper"),
      Map.entry("helper", "Helper"),
      Map.entry("trialmod", "Trial"),
      Map.entry("trial", "Trial"),
      Map.entry("builder", "Builder"),
      Map.entry("support", "Support"),
      Map.entry("staff", "Staff")
   );

   private StarOnly() {
   }

   public static StaffNameRecord m$0(
      String var0, Text var1, Text var2, Text var3, String var4, boolean var5, int var6, StarOnly.ModeData var7
   ) {
      if (var0 != null && !var0.isEmpty()) {
         boolean var9 = var7.names().contains(var0.toLowerCase(Locale.ROOT));
         Integer var10 = m$1(var1, var7);
         if (var10 == null) {
            var10 = m$1(var2, var7);
         }

         if (var10 == null) {
            var10 = m$1(var3, var7);
         }

         boolean var11 = var10 != null;
         String var12 = k(var1) + " " + k(var2) + " " + k(var3) + " " + (var4 == null ? "" : var4);
         StarOnly.LabelData var13 = k(k(var12, var0), var7.rankKeywords());
         boolean var14 = var13 != null;
         String var16 = var7.mode();

         boolean var15 = switch (var16) {
            case "Star Only" -> var11;
            case "Rank Only" -> var14;
            case "Names Only" -> false;
            default -> var11 || var14;
         };
         if (!var9 && !var15) {
            return null;
         } else {
            int var19 = var11 ? var10 : 0;
            String var20 = var14 ? var13.label() : "";
            int var18 = var14 ? var13.priority() : (var11 ? 1 : 0);
            return new StaffNameRecord(var0, var20, var19, var5, var6, var18);
         }
      } else {
         return null;
      }
   }

   static Integer m$1(Text var0, StarOnly.ModeData var1) {
      return var0 == null ? null : var0.<Integer>visit((var1x, var2) -> {
         int var4 = 0;

         while (var4 < var2.length()) {
            int var5 = var2.codePointAt(var4);
            var4 += Character.charCount(var5);
            if (k(var5, var1)) {
               TextColor var6 = var1x.getColor();
               return Optional.of(var6 != null ? 0xFF000000 | var6.getRgb() : 0);
            }
         }

         return Optional.empty();
      }, Style.EMPTY).orElse(null);
   }

   private static boolean k(int var0, StarOnly.ModeData var1) {
      if (var1.symbols().indexOf(var0) >= 0) {
         return true;
      } else {
         return !var1.fontIcons()
            ? false
            : var0 >= 57344 && var0 <= 63743 || var0 >= 983040 && var0 <= 1048573 || var0 >= 1048576 && var0 <= 1114109;
      }
   }

   private static StarOnly.LabelData k(String var0, List<String> var1) {
      String var3 = k(var0.toLowerCase(Locale.ROOT));
      if (var3.isEmpty()) {
         return null;
      } else {
         for (int var4 = 0; var4 < var1.size(); var4++) {
            String var5 = (String)var1.get(var4);
            if (!var5.isEmpty() && var3.contains(var5)) {
               return new StarOnly.LabelData(X(var5), var1.size() - var4);
            }
         }

         return null;
      }
   }

   private static String X(String var0) {
      String var1 = k.get(var0);
      if (var1 != null) {
         return var1;
      } else {
         return var0.isEmpty() ? "Staff" : Character.toUpperCase(var0.charAt(0)) + var0.substring(1);
      }
   }

   private static String k(Text var0) {
      return var0 == null ? "" : var0.getString();
   }

   private static String k(String var0) {
      StringBuilder var2 = new StringBuilder(var0.length());

      for (int var3 = 0; var3 < var0.length(); var3++) {
         char var4 = var0.charAt(var3);
         if (var4 >= 'a' && var4 <= 'z') {
            var2.append(var4);
         }
      }

      return var2.toString();
   }

   private static String k(String var0, String var1) {
      return var1 != null && !var1.isEmpty() ? var0.replaceAll("(?i)" + Pattern.quote(var1), " ") : var0;
   }

   static {
      String[] var10000 = a;
      MODE_STAR = var10000[64];
      MODE_RANK = var10000[65];
      MODE_NAMES = var10000[66];
      DEFAULT_SYMBOLS = var10000[67];
   }

   private record LabelData(String label, int priority) {
   }

   public record ModeData(
      String mode,
      Set<String> names,
      List<String> rankKeywords,
      String symbols,
      boolean fontIcons,
      boolean showVanished
   ) {
   }
}
