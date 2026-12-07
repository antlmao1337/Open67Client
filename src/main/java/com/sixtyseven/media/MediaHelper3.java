package com.sixtyseven.media;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class MediaHelper3 {
   private static final Pattern l = Pattern.compile("\\[(\\d{1,3}):(\\d{1,2})(?:[.:](\\d{1,3}))?]");
   private static final Pattern b = Pattern.compile("^\\[([a-zA-Z#]+):([^\\]]*)]\\s*$");
   private static final Pattern k = Pattern.compile("<(\\d{1,3}):(\\d{1,2})(?:[.:](\\d{1,3}))?>");
   public final List<MediaHelper3.StartData2> lines;
   public final boolean wordSynced;

   private MediaHelper3(List<MediaHelper3.StartData2> var1) {
      this.lines = Collections.unmodifiableList(var1);
      this.wordSynced = var1.stream().anyMatch(var0 -> !var0.words.isEmpty());
   }

   public int m$0(double var1) {
      int var4 = 0;
      int var5 = this.lines.size() - 1;
      int var6 = -1;

      while (var4 <= var5) {
         int var7 = var4 + var5 >>> 1;
         if (this.lines.get(var7).start <= var1) {
            var6 = var7;
            var4 = var7 + 1;
            if (true) {
               continue;
            }
         }

         var5 = var7 - 1;
      }

      return var6;
   }

   public boolean m$1() {
      return this.lines.stream().allMatch(MediaHelper3.StartData2::gap);
   }

   public static MediaHelper3 m$3(String var0, long var1) {
      record StartData(long start, String text, List<long[]> wordTimes, List<String> wordTexts) {
      }
      ArrayList<StartData> var3 = new ArrayList<>();
      long var4 = 0L;

      for (String var9 : var0.split("\\r?\\n")) {
         String var10 = var9.strip();
         if (!var10.isEmpty()) {
            Matcher var11 = b.matcher(var10);
            if (var11.matches()) {
               if (var11.group(1).equalsIgnoreCase("offset")) {
                  try {
                     var4 = Long.parseLong(var11.group(2).strip().replace("+", ""));
                  } catch (NumberFormatException var27) {
                  }
               }
            } else {
               ArrayList<Long> var12 = new ArrayList<>();
               int var13 = 0;

               for (Matcher var14 = l.matcher(var10); var14.find(var13) && var14.start() == var13; var13 = var14.end()) {
                  var12.add(k(var14.group(1), var14.group(2), var14.group(3)));
               }

               if (!var12.isEmpty()) {
                  String var15 = var10.substring(var13);
                  ArrayList<long[]> var16 = new ArrayList<>();
                  ArrayList<String> var17 = new ArrayList<>();
                  Matcher var18 = k.matcher(var15);
                  int var19 = -1;

                  long var20;
                  for (var20 = 0L; var18.find(); var19 = var18.end()) {
                     if (var19 >= 0) {
                        var17.add(var15.substring(var19, var18.start()));
                        var16.add(new long[]{var20});
                     }

                     var20 = k(var18.group(1), var18.group(2), var18.group(3));
                  }

                  if (var19 >= 0 && var19 < var15.length()) {
                     var17.add(var15.substring(var19));
                     var16.add(new long[]{var20});
                  }

                  String var22 = k(k.matcher(var15).replaceAll(""));

                  for (long var24 : var12) {
                     boolean var26 = var24 == (Long)var12.get(0) && !var17.isEmpty();
                     var3.add(
                        new StartData(
                           var24,
                           var22,
                           var26 ? var16 : List.of(),
                           var26 ? var17 : List.of()
                        )
                     );
                  }
               }
            }
         }
      }

      var3.sort((var0x, var1x) -> Long.compare(var0x.start, var1x.start));
      ArrayList var28 = new ArrayList();

      for (int var29 = 0; var29 < var3.size(); var29++) {
         StartData var30 = (StartData)var3.get(var29);
         long var31 = Math.max(0L, var30.start - var4);
         long var32 = var29 + 1 < var3.size()
            ? Math.max(var31, ((StartData)var3.get(var29 + 1)).start - var4)
            : Math.max(var31, var1 > 0L ? var1 : var31 + 5000L);
         if (var30.text.isEmpty() && !var28.isEmpty() && ((MediaHelper3.StartData2)var28.get(var28.size() - 1)).gap()) {
            MediaHelper3.StartData2 var34 = (MediaHelper3.StartData2)var28.remove(var28.size() - 1);
            var28.add(new MediaHelper3.StartData2(var34.start, var32, "", List.of()));
         } else {
            ArrayList var33 = new ArrayList();

            for (int var35 = 0; var35 < var30.wordTexts.size(); var35++) {
               long var36 = Math.max(var31, var30.wordTimes.get(var35)[0] - var4);
               long var37 = var35 + 1 < var30.wordTexts.size()
                  ? Math.max(var36, var30.wordTimes.get(var35 + 1)[0] - var4)
                  : var32;
               String var38 = var30.wordTexts.get(var35);
               if (!var38.isEmpty()) {
                  var33.add(new MediaHelper3.StartData3(var36, Math.min(var37, var32), var38));
               }
            }

            var28.add(new MediaHelper3.StartData2(var31, var32, var30.text, List.copyOf(var33)));
         }
      }

      return new MediaHelper3(var28);
   }

   public static MediaHelper3 m$2(long var0, Object... var2) {
      StringBuilder var3 = new StringBuilder();

      for (byte var4 = 0; var4 + 1 < var2.length; var4 += 2) {
         long var5 = ((Number)var2[var4]).longValue();
         var3.append(
            String.format(
               Locale.ROOT,
               "[%02d:%02d.%02d]%s%n",
               var5 / 60000L,
               var5 / 1000L % 60L,
               var5 / 10L % 100L,
               var2[var4 + 1]
            )
         );
      }

      return m$3(var3.toString(), var0);
   }

   private static long k(String var0, String var1, String var2) {
      long var3 = Long.parseLong(var0) * 60000L + Long.parseLong(var1) * 1000L;
      if (var2 != null) {
         var3 += switch (var2.length()) {
            case 1 -> Long.parseLong(var2) * 100L;
            case 2 -> Long.parseLong(var2) * 10L;
            default -> Long.parseLong(var2.substring(0, 3));
         };
      }

      return var3;
   }

   private static String k(String var0) {
      String var1 = var0.replace(' ', ' ').replaceAll("\\s+", " ").strip();
      return var1.matches("[♪♫♬♩.·…*\\-\\s]*") ? "" : var1;
   }

   public record StartData2(long start, long end, String text, List<MediaHelper3.StartData3> words) {
      public boolean gap() {
         return this.text.isEmpty();
      }
   }

   public record StartData3(long start, long end, String text) {
   }
}
