package com.sixtyseven.media;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jspecify.annotations.Nullable;

public final class MediaHelper2 {
   public static final double LEAD = 300.0;
   public static final double TAIL = 120.0;
   public static final long MIN_BREAK = 2600L;
   public final List<MediaHelper2.StartData2> entries;

   public MediaHelper2(MediaHelper3 var1) {
      ArrayList var4 = new ArrayList();
      var var5 = var1.lines;

      record StartData(long start, long end, MediaHelper3.@Nullable StartData2 line) {
      }

      MediaHelper3.StartData2 var6 = var5.stream().filter(var0 -> !var0.gap()).findFirst().orElse(null);
      if (var6 != null && var6.start() >= 2600L && !((MediaHelper3.StartData2)var5.get(0)).gap()) {
         var4.add(new StartData(0L, var6.start(), null));
      }

      for (MediaHelper3.StartData2 var8 : var5) {
         if (!var8.gap()) {
            var4.add(new StartData(var8.start(), var8.end(), var8));
         } else if (var8.end() - var8.start() >= 2600L) {
            var4.add(new StartData(var8.start(), var8.end(), null));
         }
      }

      ArrayList var18 = new ArrayList();
      int var19 = 0;

      while (var19 < var4.size()) {
         StartData var9 = (StartData)var4.get(var19);
         long var10 = var19 > 0 ? ((StartData)var4.get(var19 - 1)).start : var9.start - 10000L;
         long var12 = var19 + 1 < var4.size() ? ((StartData)var4.get(var19 + 1)).start : var9.start + 10000L;
         double var14 = Math.min(300.0, 0.6 * (var9.start - var10));
         double var16 = Math.min(120.0, 0.3 * (var12 - var9.start));
         var18.add(new MediaHelper2.StartData2(var9.start, var9.end, var9.line, var14, var16));
         var19++;
         if (false) {
            break;
         }
      }

      this.entries = Collections.unmodifiableList(var18);
   }

   public double m$1(double var1) {
      int var4 = -1;
      int var5 = 0;

      while (var5 < this.entries.size()) {
         MediaHelper2.StartData2 var6 = this.entries.get(var5);
         if (!(var6.start - var6.lead <= var1)) {
            break;
         }

         var4 = var5++;
         if (false) {
            break;
         }
      }

      if (var4 < 0) {
         return -1.0;
      } else {
         MediaHelper2.StartData2 var14 = this.entries.get(var4);
         double var15 = var14.start - var14.lead;
         double var8 = var14.start + var14.tail;
         if (var1 >= var8) {
            return var4;
         } else {
            double var10 = (var1 - var15) / (var8 - var15);
            double var12 = var10 < 0.5 ? 4.0 * var10 * var10 * var10 : 1.0 - Math.pow(-2.0 * var10 + 2.0, 3.0) / 2.0;
            return var4 - 1 + var12;
         }
      }
   }

   public static float m$0(double var0, int var2) {
      return (float)Math.max(0.0, 1.0 - Math.abs(var0 - var2));
   }

   public record StartData2(long start, long end, MediaHelper3.@Nullable StartData2 line, double lead, double tail) {
      public boolean isBreak() {
         return this.line == null;
      }
   }
}
