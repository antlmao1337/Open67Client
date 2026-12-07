package com.sixtyseven.media;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.config.Config;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.time.Duration;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.jspecify.annotations.Nullable;

public final class UserAgent {
   private static final String[] c = new String[]{
      "offsets.json",
      "Could not save the lyrics timing: {}",
      "offsets.json",
      "Could not read the lyrics timing: {}",
      ".json",
      "get?",
      "track_name",
      "artist_name",
      "album_name",
      "&duration=",
      "track_name",
      "artist_name",
      "search?",
      "instrumental",
      "syncedLyrics",
      "plainLyrics",
      "syncedLyrics",
      "duration",
      "trackName",
      "artistName",
      "duration",
      "plainLyrics",
      "trackName",
      "https://lrclib.net/api/",
      "User-Agent",
      "67client 1.0.0 (Fabric mod for Minecraft 1.21.11)",
      "interrupted",
      "Retry-After",
      "LRCLIB answered ",
      "LRCLIB is busy",
      "lyrics",
      "SHA-1",
      "status",
      "time",
      "lrc",
      "status",
      "time",
      "id",
      "id",
      "track",
      "artist",
      "artistName",
      "lrc",
      "Could not cache lyrics: {}",
      "(?i)\\s*[(\\[](feat\\.?|ft\\.?|with|featuring)\\s[^)\\]]*[)\\]]",
      "(?i)\\s+-\\s+.*\\b(remaster(ed)?|version|edit|mix|live|mono|stereo|acoustic|from|deluxe|single|bonus|explicit|clean)\\b.*$",
      "(?i)\\s*[(\\[][^)\\]]*\\b(remaster(ed)?|version|edit|live|mono|stereo|deluxe|explicit|clean)\\b[^)\\]]*[)\\]]",
      "(?i)\\s*(,|;|&| x | feat\\.? | ft\\.? | featuring | with )\\s*",
      "\\p{M}",
      "and",
      "[^\\p{L}\\p{N}]+",
      "Lyrics lookup failed for {}: {}",
      "67client lyrics",
      "https://lrclib.net/api/",
      "67client 1.0.0 (Fabric mod for Minecraft 1.21.11)"
   };
   private static final String D = UserAgent.c[53];
   private static final String h;
   private static final double b = 3.0;
   private static final long a = 172800000L;
   private static final long k = 20000L;
   private static final Gson r = new Gson();
   private static final Map<String, UserAgent.StatusData> K = new ConcurrentHashMap<>();
   private static final Map<String, Long> B = new ConcurrentHashMap<>();
   private static final Map<String, Integer> l = new ConcurrentHashMap<>();
   private static final ExecutorService O = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "67client lyrics");
      var1.setDaemon(true);
      return var1;
   });
   private static final HttpClient F = HttpClient.newBuilder()
      .connectTimeout(Duration.ofSeconds(6L))
      .followRedirects(Redirect.NORMAL)
      .build();
   private static long q;
   private static volatile String[] n = new String[]{"", ""};
   private static @Nullable Map<String, Integer> X;

   private UserAgent() {
   }

   public static UserAgent.StatusData m$1(MediaActiveRecord var0) {
      if (var0.active() && !var0.title().isBlank()) {
         String var2 = k(var0);
         UserAgent.StatusData var3 = K.get(var2);
         if (var3 == null
            || var3.status == UserAgent.EnumLD.OFFLINE && System.currentTimeMillis() >= B.getOrDefault(var2, 0L)) {
            if (var3 == null) {
               K.put(var2, UserAgent.StatusData.LOADING);
            } else {
               B.put(var2, Long.MAX_VALUE);
            }

            O.execute(() -> {
               UserAgent.StatusData var2x;
               try {
                  var2x = k(var0, var2);
                  B.remove(var2);
                  l.remove(var2);
               } catch (RuntimeException | IOException var5) {
                  SixtysevenHelper.LOG.info("Lyrics lookup failed for {}: {}", var0.title(), var5.toString());
                  int var4 = l.merge(var2, 1, Integer::sum);
                  B.put(var2, System.currentTimeMillis() + Math.min(300000L, 20000L << Math.min(4, var4 - 1)));
                  var2x = new UserAgent.StatusData(UserAgent.EnumLD.OFFLINE, null);
               }

               K.put(var2, var2x);
            });
            return var3 != null ? var3 : UserAgent.StatusData.LOADING;
         } else {
            return var3;
         }
      } else {
         return new UserAgent.StatusData(UserAgent.EnumLD.NONE, null);
      }
   }

   public static void m$5(MediaActiveRecord var0, MediaHelper3 var1) {
      K.put(k(var0), new UserAgent.StatusData(UserAgent.EnumLD.SYNCED, var1));
   }

   public static int offset(MediaActiveRecord var0) {
      return k().getOrDefault(var0.key(), 0);
   }

   public static void m$4(MediaActiveRecord var0, int var1) {
      var var3 = k();
      int var4 = Math.max(-5000, Math.min(5000, var3.getOrDefault(var0.key(), 0) + var1));
      if (var4 == 0) {
         var3.remove(var0.key());
      } else {
         var3.put(var0.key(), var4);
      }

      try {
         Files.createDirectories(k_path());
         Files.writeString(k_path().resolve("offsets.json"), r.toJson(var3), StandardCharsets.UTF_8);
      } catch (IOException var6) {
         SixtysevenHelper.LOG.warn("Could not save the lyrics timing: {}", var6.toString());
      }
   }

   private static synchronized Map<String, Integer> k() {
      if (X == null) {
         X = new ConcurrentHashMap<>();
         Path var0 = k_path().resolve("offsets.json");

         try {
            if (Files.exists(var0)) {
               Map<String, Integer> var1 = r.fromJson(
                  Files.readString(var0, StandardCharsets.UTF_8),
                  (new TypeToken<HashMap<String, Integer>>() {}).getType()
               );
               if (var1 != null) {
                  X.putAll(var1);
               }
            }
         } catch (RuntimeException | IOException var2) {
            SixtysevenHelper.LOG.warn("Could not read the lyrics timing: {}", var2.toString());
         }
      }

      return X;
   }

   private static UserAgent.StatusData k(MediaActiveRecord var0, String var1) throws IOException {
      Path var3 = k_path().resolve(var1 + ".json");
      UserAgent.StatusData var4 = k(var3, var0);
      if (var4 != null) {
         return var4;
      } else {
         double var5 = var0.durationMs() / 1000.0;
         String var7 = var0.title();
         String var8 = var0.artist();
         boolean var9 = false;
         int var10 = var0.album().isBlank() ? 1 : 2;

         for (int var11 = 0; var11 < var10; var11++) {
            StringBuilder var12 = new StringBuilder("get?")
               .append(k("track_name", var7))
               .append('&')
               .append(k("artist_name", var8));
            if (var11 == 0 && var10 == 2) {
               var12.append('&').append(k("album_name", var0.album()));
            }

            if (var5 >= 1.0) {
               var12.append("&duration=").append(Math.round(var5));
            }

            JsonElement var13 = k(var12.toString());
            if (var13 != null && var13.isJsonObject()) {
               UserAgent.StatusData var14 = k(var13.getAsJsonObject(), var0);
               if (var14.status == UserAgent.EnumLD.SYNCED || var14.status == UserAgent.EnumLD.INSTRUMENTAL) {
                  return k(var3, var14, var13.getAsJsonObject());
               }

               var9 |= var14.status == UserAgent.EnumLD.UNSYNCED;
            }
         }

         String var21 = m$0(var7);
         String var22 = m$2(var8);
         String[] var23 = new String[]{
            k("track_name", var7) + "&" + k("artist_name", var8),
            k("track_name", var21) + "&" + k("artist_name", var22),
            k("q", var21 + " " + var22)
         };
         String var24 = "";

         for (String var18 : var23) {
            if (!var18.equals(var24)) {
               var24 = var18;
               JsonElement var19 = k("search?" + var18);
               if (var19 != null && var19.isJsonArray()) {
                  JsonObject var20 = k(var19.getAsJsonArray(), var0, var5);
                  if (var20 != null) {
                     return k(var3, k(var20, var0), var20);
                  }

                  var9 |= k_bool(var19.getAsJsonArray(), var0, var5);
               }
            }
         }

         UserAgent.StatusData var25 = new UserAgent.StatusData(
            var9 ? UserAgent.EnumLD.UNSYNCED : UserAgent.EnumLD.NONE, null
         );
         return k(var3, var25, null);
      }
   }

   private static UserAgent.StatusData k(JsonObject var0, MediaActiveRecord var1) {
      if (Boolean.parseBoolean(k_str(var0, "instrumental"))) {
         return new UserAgent.StatusData(UserAgent.EnumLD.INSTRUMENTAL, null);
      } else {
         String var2 = k_str(var0, "syncedLyrics");
         if (!var2.isBlank()) {
            MediaHelper3 var3 = MediaHelper3.m$3(var2, var1.durationMs());
            if (!var3.m$1()) {
               return new UserAgent.StatusData(UserAgent.EnumLD.SYNCED, var3);
            }
         }

         return new UserAgent.StatusData(
            k_str(var0, "plainLyrics").isBlank() ? UserAgent.EnumLD.NONE : UserAgent.EnumLD.UNSYNCED, null
         );
      }
   }

   private static double k(double var0, MediaActiveRecord var2) {
      double var3 = var2.durationMs() / 1000.0;
      double var5 = var2.reportedMs() / 1000.0;
      if (var3 < 1.0) {
         return 0.0;
      } else {
         double var7 = Math.min(Math.abs(var0 - var3), Math.abs(var0 - var5));
         if (var7 <= 3.0) {
            return var7;
         } else {
            boolean var9 = var2.isSpotify() && var2.durationMs() == var2.reportedMs();
            double var10 = var0 - var5;
            return var9 && var10 > 0.0 && var10 <= 12.5 ? 4.0 + var10 : -1.0;
         }
      }
   }

   private static @Nullable JsonObject k(JsonArray var0, MediaActiveRecord var1, double var2) {
      String var5 = m$3(m$0(var1.title()));
      String var6 = m$3(m$2(var1.artist()));
      JsonObject var7 = null;
      double var8 = Double.MAX_VALUE;

      for (JsonElement var11 : var0) {
         if (var11.isJsonObject()) {
            JsonObject var12 = var11.getAsJsonObject();
            if (!k_str(var12, "syncedLyrics").isBlank()) {
               double var13 = k(k(var12, "duration"), var1);
               if (!(var13 < 0.0)) {
                  String var15 = m$3(m$0(k_str(var12, "trackName")));
                  String var16 = m$3(k_str(var12, "artistName"));
                  boolean var17 = var15.equals(var5);
                  boolean var18 = !var15.isEmpty() && !var5.isEmpty() && (var15.contains(var5) || var5.contains(var15));
                  boolean var19 = !var6.isEmpty() && (var16.contains(var6) || var6.contains(var16));
                  if (var17 || var18 && var19) {
                     var13 += (var17 ? 0.0 : 1.5) + (var19 ? 0.0 : 2.5);
                     if (var13 < var8) {
                        var8 = var13;
                        var7 = var12;
                     }
                  }
               }
            }
         }
      }

      return var7;
   }

   private static boolean k_bool(JsonArray var0, MediaActiveRecord var1, double var2) {
      String var5 = m$3(m$0(var1.title()));

      for (JsonElement var7 : var0) {
         if (var7.isJsonObject()) {
            JsonObject var8 = var7.getAsJsonObject();
            boolean var9 = k(k(var8, "duration"), var1) >= 0.0;
            if (var9 && !k_str(var8, "plainLyrics").isBlank() && m$3(m$0(k_str(var8, "trackName"))).equals(var5)) {
               return true;
            }
         }
      }

      return false;
   }

   private static @Nullable JsonElement k(String var0) throws IOException {
      HttpRequest var2 = HttpRequest.newBuilder(URI.create("https://lrclib.net/api/" + var0))
         .timeout(Duration.ofSeconds(10L))
         .header("User-Agent", "67client 1.0.0 (Fabric mod for Minecraft 1.21.11)")
         .GET()
         .build();
      boolean var1 = false;
      int var3 = 0;

      while (var3 < 4) {
         long var4 = q + 350L - System.currentTimeMillis();
         k(var4);
         q = System.currentTimeMillis();

         HttpResponse var6;
         try {
            var6 = F.send(var2, BodyHandlers.ofString(StandardCharsets.UTF_8));
         } catch (InterruptedException var10) {
            Thread.currentThread().interrupt();
            throw new IOException("interrupted");
         }

         int var7 = var6.statusCode();
         if (var7 == 404) {
            return null;
         }

         if ((var7 == 429 || var7 == 503) && var3 < 3) {
            long var8 = var6.headers().firstValueAsLong("Retry-After").orElse(1L << var3);
            k(Math.min(15L, Math.max(1L, var8)) * 1000L);
            if (!var1) {
               var3++;
               if (!var1) {
                  continue;
               }
               break;
            }
         }

         if (var7 != 200) {
            throw new IOException("LRCLIB answered " + var7);
         }

         return JsonParser.parseString((String)var6.body());
      }

      throw new IOException("LRCLIB is busy");
   }

   private static void k(long var0) {
      if (var0 > 0L) {
         try {
            Thread.sleep(var0);
         } catch (InterruptedException var3) {
            Thread.currentThread().interrupt();
         }
      }
   }

   private static Path k_path() {
      return Config.m$3().resolve("lyrics");
   }

   private static String k(MediaActiveRecord var0) {
      String var1 = var0.key() + Math.round(var0.durationMs() / 1000.0);
      String[] var2 = n;
      if (var2[0].equals(var1)) {
         return var2[1];
      } else {
         String var3;
         try {
            byte[] var4 = MessageDigest.getInstance("SHA-1").digest(var1.getBytes(StandardCharsets.UTF_8));
            var3 = HexFormat.of().formatHex(var4, 0, 12);
         } catch (NoSuchAlgorithmException var5) {
            var3 = Integer.toHexString(var1.hashCode());
         }

         n = new String[]{var1, var3};
         return var3;
      }
   }

   private static UserAgent.@Nullable StatusData k(Path var0, MediaActiveRecord var1) {
      try {
         if (!Files.exists(var0)) {
            return null;
         } else {
            JsonObject var2 = JsonParser.parseString(Files.readString(var0, StandardCharsets.UTF_8)).getAsJsonObject();
            UserAgent.EnumLD var3 = UserAgent.EnumLD.valueOf(k_str(var2, "status"));
            if (var3 == UserAgent.EnumLD.NONE && System.currentTimeMillis() - var2.get("time").getAsLong() > 172800000L
               )
             {
               return null;
            } else if (var3 == UserAgent.EnumLD.SYNCED) {
               MediaHelper3 var4 = MediaHelper3.m$3(k_str(var2, "lrc"), var1.durationMs());
               return var4.m$1() ? null : new UserAgent.StatusData(var3, var4);
            } else {
               return new UserAgent.StatusData(var3, null);
            }
         }
      } catch (RuntimeException | IOException var5) {
         return null;
      }
   }

   private static UserAgent.StatusData k(Path var0, UserAgent.StatusData var1, @Nullable JsonObject var2) {
      JsonObject var3 = new JsonObject();
      var3.addProperty("status", var1.status.name());
      var3.addProperty("time", System.currentTimeMillis());
      if (var2 != null) {
         JsonElement var4 = var2.get("id");
         if (var4 != null && var4.isJsonPrimitive() && var4.getAsJsonPrimitive().isNumber()) {
            var3.add("id", var4);
         }

         var3.addProperty("track", k_str(var2, "trackName"));
         var3.addProperty("artist", k_str(var2, "artistName"));
         var3.addProperty("duration", k(var2, "duration"));
         if (var1.status == UserAgent.EnumLD.SYNCED) {
            var3.addProperty("lrc", k_str(var2, "syncedLyrics"));
         }
      }

      try {
         Files.createDirectories(var0.getParent());
         Files.writeString(var0, r.toJson((JsonElement)var3), StandardCharsets.UTF_8);
      } catch (IOException var5) {
         SixtysevenHelper.LOG.debug("Could not cache lyrics: {}", var5.toString());
      }

      return var1;
   }

   static String m$0(String var0) {
      String var2 = var0.replaceAll("(?i)\\s*[(\\[](feat\\.?|ft\\.?|with|featuring)\\s[^)\\]]*[)\\]]", "");
      var2 = var2.replaceAll(
         "(?i)\\s+-\\s+.*\\b(remaster(ed)?|version|edit|mix|live|mono|stereo|acoustic|from|deluxe|single|bonus|explicit|clean)\\b.*$",
         ""
      );
      var2 = var2.replaceAll(
         "(?i)\\s*[(\\[][^)\\]]*\\b(remaster(ed)?|version|edit|live|mono|stereo|deluxe|explicit|clean)\\b[^)\\]]*[)\\]]",
         ""
      );
      return var2.isBlank() ? var0.strip() : var2.strip();
   }

   static String m$2(String var0) {
      String var1 = var0.split("(?i)\\s*(,|;|&| x | feat\\.? | ft\\.? | featuring | with )\\s*")[0];
      return var1.isBlank() ? var0.strip() : var1.strip();
   }

   static String m$3(String var0) {
      String var1 = Normalizer.normalize(var0.toLowerCase(Locale.ROOT), Form.NFKD).replaceAll("\\p{M}", "");
      return var1.replace("&", "and").replaceAll("[^\\p{L}\\p{N}]+", " ").strip();
   }

   private static String k(String var0, String var1) {
      return var0 + "=" + URLEncoder.encode(var1, StandardCharsets.UTF_8);
   }

   private static double k(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      if (var2 != null && var2.isJsonPrimitive()) {
         try {
            double var3 = var2.getAsDouble();
            return Double.isFinite(var3) ? var3 : 0.0;
         } catch (NumberFormatException var5) {
            return 0.0;
         }
      } else {
         return 0.0;
      }
   }

   private static String k_str(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && var2.isJsonPrimitive() ? var2.getAsString() : "";
   }

   static {
      String[] var10000 = c;
      h = var10000[54];
   }

   public static enum EnumLD {
      LOADING,
      SYNCED,
      UNSYNCED,
      INSTRUMENTAL,
      NONE,
      OFFLINE;
   }

   public record StatusData(UserAgent.EnumLD status, @Nullable MediaHelper3 lyrics) {
      static final UserAgent.StatusData LOADING = new UserAgent.StatusData(UserAgent.EnumLD.LOADING, null);
   }
}
