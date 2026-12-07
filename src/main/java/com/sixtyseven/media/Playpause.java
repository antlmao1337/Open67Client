package com.sixtyseven.media;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.config.Config;
import com.sixtyseven.render.RenderHelper2;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.Base64;
import java.util.Locale;
import net.minecraft.client.texture.TextureSetup;
import org.jspecify.annotations.Nullable;

public final class Playpause {
   private static final double K = 350.0;
   private static final double r = 1500.0;
   private static final double h = 1.2E8;
   private static final long u = 12500L;
   private static final long E = 800000000L;
   private static final Source F = new Source(Playpause::k);
   private static final MediaHelper k = new MediaHelper();
   private static final @Nullable Path n = X();
   private static final Playpause.TrackData q = new Playpause.TrackData(
      MediaActiveRecord.NONE, new Playpause.PosData(0.0, 0L, false, 1.0, 0L), 0.0, 0L
   );
   private static volatile Playpause.TrackData B = q;
   private static volatile Playpause.@Nullable TrackData O;
   private static volatile byte @Nullable [] X;
   private static volatile @Nullable JsonObject D;
   private static long l;
   private static long b;
   private static long x;
   private static long a = k_long();

   private Playpause() {
   }

   public static MediaActiveRecord m$2() {
      Playpause.TrackData var0 = O;
      if (var0 != null) {
         return var0.track;
      } else {
         F.m$1();
         k();
         return B.track;
      }
   }

   public static double m$5() {
      Playpause.TrackData var0 = O;
      if (var0 != null) {
         return var0.position(System.nanoTime());
      } else {
         F.m$1();
         k();
         return B.position(System.nanoTime());
      }
   }

   public static long m$6() {
      return Math.round(m$5());
   }

   public static void source(String var0) {
      F.source(var0);
   }

   public static boolean m$9() {
      return Source.m$0();
   }

   public static @Nullable TextureSetup art(RenderHelper2 var0, float var1) {
      return O != null ? null : k.m$0(var0, var1 * var0.m$i());
   }

   public static byte @Nullable [] m$0() {
      return X;
   }

   public static int m$1() {
      return m$2().artVersion();
   }

   public static synchronized void m$a() {
      if (F.send("PLAYPAUSE")) {
         long var0 = System.nanoTime();
         Playpause.TrackData var2 = B;
         boolean var3 = !var2.track.playing();
         if (var3) {
            b = var0;
         }

         Playpause.PosData var4 = new Playpause.PosData(
            var2.position(var0), var0, var3, var2.clock.rate, var2.clock.durationMs
         );
         B = new Playpause.TrackData(var2.track.withPlaying(var3), var4, 0.0, var0);
      }
   }

   public static void m$3() {
      F.send("NEXT");
   }

   public static void m$7() {
      F.send("PREV");
   }

   public static synchronized void seek(long var0) {
      Playpause.TrackData var2 = B;
      long var3 = Math.max(0L, var2.track.durationMs() > 0L ? Math.min(var0, var2.track.durationMs()) : var0);
      if (F.send("SEEK " + var3)) {
         long var5 = System.nanoTime();
         B = new Playpause.TrackData(
            var2.track,
            new Playpause.PosData((double)var3, var5, var2.clock.running, var2.clock.rate, var2.clock.durationMs),
            0.0,
            var5
         );
      }
   }

   public static synchronized void m$8(int var0) {
      int var1 = Math.max(0, Math.min(100, var0));
      if (F.send("VOLUME " + var1)) {
         Playpause.TrackData var2 = B;
         B = new Playpause.TrackData(var2.track.withVolume(var1), var2.clock, var2.correction, var2.correctionNanos);
      }
   }

   public static void m$4(@Nullable MediaActiveRecord var0, double var1) {
      m$4(var0, var1, var0 != null && var0.playing());
   }

   public static void m$4(@Nullable MediaActiveRecord var0, double var1, boolean var3) {
      if (var0 == null) {
         O = null;
      } else {
         long var4 = System.nanoTime();
         O = new Playpause.TrackData(var0, new Playpause.PosData(var1, var4, var3, 1.0, var0.durationMs()), 0.0, var4);
      }
   }

   private static void k(JsonObject var0) {
      String var2 = k(var0, "t");
      if (var2.equals("a")) {
         byte[] var3 = null;
         String var4 = k(var0, "data");
         if (!var4.isEmpty()) {
            try {
               var3 = Base64.getDecoder().decode(var4);
            } catch (IllegalArgumentException var6) {
               SixtysevenHelper.LOG.debug("Bad album art from the media bridge");
            }
         }

         X = var3;
         k.m$1((int)k_long2(var0, "v"), var3);
         if (true) {
            return;
         }
      }

      if (var2.equals("s")) {
         k(var0, true);
      }
   }

   private static void k() {
      if (D != null && System.nanoTime() - l > 800000000L) {
         synchronized (Playpause.class) {
            JsonObject var1 = D;
            if (var1 != null && System.nanoTime() - l > 800000000L) {
               D = null;
               k(var1, false);
            }
         }
      }
   }

   private static synchronized void k(JsonObject var0, boolean var1) {
      long var3 = System.nanoTime();
      if (k_bool(var0, "active") && !k(var0, "title").isBlank()) {
         boolean var5 = k_bool(var0, "playing");
         double var6 = var0.has("rate") ? var0.get("rate").getAsDouble() : 1.0;
         long var8 = k_long2(var0, "dur");
         long var10 = k_long2(var0, "pos");
         Playpause.TrackData var12 = B;
         MediaActiveRecord var13 = new MediaActiveRecord(
            true, k(var0, "app"), k(var0, "title"), k(var0, "artist"), k(var0, "album"), var8, var5, false, -1, 0
         );
         boolean var14 = var12.track.sameSong(var13);
         if (var1
            && var14
            && D == null
            && var10 < 2500L
            && var12.position(var3) > 5000.0
            && Math.abs(var8 - var12.track.reportedMs()) > 1000L) {
            l = var3;
            D = var0;
         } else {
            JsonObject var15 = D;
            D = null;
            if (!var14) {
               x = var8;
               label133:
               if (var15 != null) {
                  long var16 = k_long2(var15, "dur");
                  if (var16 - var8 >= 1000L && var16 - var8 <= 12500L) {
                     k(var16 - var8);
                     x = var16;
                     if (true) {
                        break label133;
                     }
                  }

                  if (Math.abs(var16 - var8) < 500L) {
                     k(0L);
                  }
               }
            } else if (var5 && !var12.track.playing() && x - var8 >= 1000L && x - var8 <= 12500L) {
               k(x - var8);
            }

            x = Math.max(x, var8);
            long var31 = x;
            if (var31 == var8 && a > 0L && var5 && var13.isSpotify()) {
               var31 = var8 + a;
            }

            MediaActiveRecord var18 = new MediaActiveRecord(
               true,
               k(var0, "app"),
               k(var0, "title"),
               k(var0, "artist"),
               k(var0, "album"),
               var31,
               var5,
               k_bool(var0, "seek"),
               var0.has("vol") ? (int)k_long2(var0, "vol") : -1,
               (int)k_long2(var0, "art"),
               var8
            );
            double var19 = var10;
            long var21 = k_long2(var0, "upd");
            double var23 = 0.0;
            if (var5 && var21 > 0L) {
               Instant var25 = Instant.now();
               double var26 = var25.getEpochSecond() * 1000.0 + var25.getNano() / 1000000.0;
               var23 = Math.max(0.0, Math.min(2.16E7, var26 - var21));
               var19 += var23 * var6;
            }

            if (var5 && (!var14 || !var12.track.playing())) {
               b = var3;
            }

            double var32 = var12.position(var3);
            double var27 = 0.0;
            double var29 = var3 - b < 3000000000L ? 1500.0 : 350.0;
            if (var14 && var12.track.playing() == var5 && var5 && Math.abs(var32 - var19) <= var29) {
               var27 = var32 - var19;
            }

            B = new Playpause.TrackData(var18, new Playpause.PosData(var19, var3, var5, var6, var31), var27, var3);
            if (n != null) {
               k(
                  String.format(
                     Locale.ROOT,
                     "%d,%d,%s,%d,%d,%.1f,%.1f,%.1f,%s%n",
                     var3,
                     System.currentTimeMillis(),
                     var5,
                     k_long2(var0, "pos"),
                     var21,
                     var23,
                     var19,
                     var14 && var12.track.playing() == var5 ? var32 - var19 : Double.NaN,
                     var18.title().replace(',', ' ')
                  )
               );
            }
         }
      } else {
         B = q;
         D = null;
      }
   }

   private static Path k_path() {
      return Config.m$3().resolve("music").resolve("crossfade.txt");
   }

   private static long k_long() {
      try {
         Path var0 = k_path();
         return Files.exists(var0)
            ? Math.max(0L, Math.min(12500L, Long.parseLong(Files.readString(var0).strip())))
            : 0L;
      } catch (RuntimeException | IOException var1) {
         return 0L;
      }
   }

   private static void k(long var0) {
      if (Math.abs(var0 - a) >= 50L) {
         a = var0;

         try {
            Files.createDirectories(k_path().getParent());
            Files.writeString(k_path(), Long.toString(var0));
         } catch (IOException var3) {
            SixtysevenHelper.LOG.debug("Could not save the crossfade: {}", var3.toString());
         }
      }
   }

   private static String k(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && !var2.isJsonNull() ? var2.getAsString() : "";
   }

   private static long k_long2(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && !var2.isJsonNull() ? var2.getAsLong() : 0L;
   }

   private static boolean k_bool(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && !var2.isJsonNull() && var2.getAsBoolean();
   }

   private static @Nullable Path X() {
      String var0 = System.getProperty("sixtyseven.musiclog");
      if (var0 != null && !var0.isBlank()) {
         Path var1 = Path.of(var0);

         try {
            Files.writeString(
               var1, "nanos,unixMs,playing,pos,upd,ageMs,measured,shownMinusMeasured,title\n", StandardCharsets.UTF_8
            );
            return var1;
         } catch (IOException var3) {
            return null;
         }
      } else {
         return null;
      }
   }

   private static void k(String var0) {
      try {
         Files.writeString(n, var0, StandardCharsets.UTF_8, StandardOpenOption.APPEND);
      } catch (IOException var2) {
      }
   }

   private record PosData(double pos, long nanos, boolean running, double rate, long durationMs) {
      double at(long var1) {
         double var3 = this.running ? this.pos + (var1 - this.nanos) / 1000000.0 * this.rate : this.pos;
         return Math.max(0.0, this.durationMs > 0L ? Math.min(var3, (double)this.durationMs) : var3);
      }
   }

   private record TrackData(MediaActiveRecord track, Playpause.PosData clock, double correction, long correctionNanos) {
      double position(long var1) {
         double var3 = this.clock.at(var1);
         if (this.correction != 0.0) {
            var3 += this.correction * Math.exp(-(var1 - this.correctionNanos) / 1.2E8);
         }

         return Math.max(0.0, var3);
      }
   }
}
