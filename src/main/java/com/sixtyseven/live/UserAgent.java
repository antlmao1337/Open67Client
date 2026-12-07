package com.sixtyseven.live;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sixtyseven.SixtysevenHelper;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

public final class UserAgent {
   private static final String[] c = new String[]{
      "67client Live Channels",
      "[,;\\s]+",
      "yt",
      "[Staff Live] check of {} failed: {}",
      " (",
      "https://www.youtube.com/@",
      "/live",
      "User-Agent",
      "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0 Safari/537.36",
      "Accept-Language",
      "en-US,en;q=0.9",
      "Accept-Encoding",
      "gzip",
      "Cookie",
      "SOCS=CAI; CONSENT=YES+",
      "Content-Encoding",
      "<link rel=\"canonical\" href=\"",
      "/watch?v=",
      "<meta name=\"title\" content=\"",
      "\"isLiveNow\":true",
      "\"startTimestamp\":\"",
      "https://www.tiktok.com/api-live/user/room/?aid=1988&app_language=en&app_name=tiktok_web&sourceType=54&uniqueId=",
      "User-Agent",
      "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0 Safari/537.36",
      "Accept",
      "application/json",
      "data",
      "liveRoom",
      "status",
      "status",
      "user",
      "nickname",
      "nickname",
      "title",
      "title",
      "startTime",
      "startTime",
      "https://www.tiktok.com/@",
      "/live",
      "&quot;",
      "&#39;",
      "&lt;",
      "&gt;",
      "&amp;",
      "\\s+",
      "gzip",
      "^(yt|tt):@?([A-Za-z0-9._-]+)$",
      "<link rel=\"canonical\" href=\"",
      "\"isLiveNow\":true",
      "<meta name=\"title\" content=\"",
      "\"startTimestamp\":\""
   };
   private static final String D = UserAgent.c[23];
   private static final Pattern h = Pattern.compile("^(yt|tt):@?([A-Za-z0-9._-]+)$", 2);
   private static final String b;
   private static final String a;
   private static final String k;
   private static final String r;
   private final Supplier<String> K;
   private final Supplier<Integer> B;
   private final Consumer<UserAgent.KeyData> l;
   private final HttpClient O = HttpClient.newBuilder()
      .followRedirects(Redirect.NORMAL)
      .connectTimeout(Duration.ofSeconds(10L))
      .build();
   private final Map<String, Boolean> F = new ConcurrentHashMap<>();
   private final Map<String, UserAgent.KeyData> q = new ConcurrentHashMap<>();
   private volatile Thread n;

   public UserAgent(Supplier<String> var1, Supplier<Integer> var2, Consumer<UserAgent.KeyData> var3) {
      this.K = var1;
      this.B = var2;
      this.l = var3;
   }

   public synchronized void start() {
      if (this.n == null) {
         this.F.clear();
         this.q.clear();
         Thread var1 = new Thread(this::k, "67client Live Channels");
         var1.setDaemon(true);
         this.n = var1;
         var1.start();
      }
   }

   public synchronized void m$3() {
      Thread var1 = this.n;
      this.n = null;
      if (var1 != null) {
         var1.interrupt();
      }

      this.q.clear();
   }

   public boolean m$2() {
      return this.n != null;
   }

   public List<UserAgent.KeyData> live() {
      return this.q.values().stream().sorted(Comparator.comparingLong(UserAgent.KeyData::seenAt)).toList();
   }

   public static List<UserAgent.YoutubeData> m$1(String var0) {
      ArrayList var2 = new ArrayList();
      if (var0 == null) {
         return var2;
      } else {
         for (String var6 : var0.split("[,;\\s]+")) {
            Matcher var7 = h.matcher(var6.trim());
            if (var7.find()) {
               var2.add(new UserAgent.YoutubeData(var7.group(1).equalsIgnoreCase("yt"), var7.group(2)));
            }
         }

         return var2;
      }
   }

   private void k() {
      long var2 = 0L;

      while (this.n == Thread.currentThread()) {
         if (System.currentTimeMillis() >= var2) {
            HashSet var4 = new HashSet();

            for (UserAgent.YoutubeData var6 : m$1(this.K.get())) {
               if (this.n != Thread.currentThread()) {
                  return;
               }

               var4.add(var6.key());
               this.k(var6);
               if (false) {
                  break;
               }
            }

            this.F.keySet().retainAll(var4);
            this.q.keySet().retainAll(var4);
            var2 = System.currentTimeMillis() + Math.max(15, this.B.get()) * 1000L;
         }

         try {
            Thread.sleep(1000L);
         } catch (InterruptedException var7) {
            return;
         }
      }
   }

   private void k(UserAgent.YoutubeData var1) {
      UserAgent.LiveData var2;
      try {
         var2 = var1.youtube() ? this.k(var1.handle()) : this.X(var1.handle());
      } catch (InterruptedException var11) {
         Thread.currentThread().interrupt();
         return;
      } catch (Exception var12) {
         SixtysevenHelper.LOG.debug("[Staff Live] check of {} failed: {}", var1.key(), var12.toString());
         return;
      }

      if (var2 != null) {
         Boolean var3 = this.F.put(var1.key(), var2.live());
         if (!var2.live()) {
            this.q.remove(var1.key());
         } else {
            if (!Boolean.TRUE.equals(var3) || !this.q.containsKey(var1.key())) {
               long var4 = System.currentTimeMillis();
               long var6 = var2.started() > 0L && var2.started() <= var4 ? var2.started() : var4;
               String var8 = var2.nick() != null && !var2.nick().equalsIgnoreCase(var1.handle())
                  ? var1.handle() + " (" + var2.nick() + ")"
                  : var1.handle();
               String var9 = var2.link() != null ? var2.link() : var1.fallbackUrl();
               UserAgent.KeyData var10 = new UserAgent.KeyData(
                  var1.key(), var8, var1.platform(), var2.title(), var9, var6, var4
               );
               this.q.put(var1.key(), var10);
               if (!Boolean.TRUE.equals(var3)) {
                  this.l.accept(var10);
               }
            }
         }
      }
   }

   private UserAgent.LiveData k(String var1) throws Exception {
      HttpRequest var3 = HttpRequest.newBuilder(URI.create("https://www.youtube.com/@" + var1 + "/live"))
         .timeout(Duration.ofSeconds(20L))
         .header(
            "User-Agent",
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0 Safari/537.36"
         )
         .header("Accept-Language", "en-US,en;q=0.9")
         .header("Accept-Encoding", "gzip")
         .header("Cookie", "SOCS=CAI; CONSENT=YES+")
         .build();
      boolean var2 = false;
      HttpResponse var4 = this.O.send(var3, BodyHandlers.ofInputStream());

      UserAgent.LiveData var20;
      try (InputStream var5 = (InputStream)var4.body()) {
         if (var4.statusCode() != 200) {
            return null;
         }

         boolean var6 = var4.headers()
            .firstValue("Content-Encoding")
            .map(var0 -> var0.equalsIgnoreCase("gzip"))
            .orElse(false);
         InputStreamReader var7 = new InputStreamReader(
            (InputStream)(var6 ? new GZIPInputStream(var5) : var5), StandardCharsets.UTF_8
         );
         char[] var8 = new char[16384];
         StringBuilder var9 = new StringBuilder();
         String var10 = null;
         String var11 = null;
         boolean var12 = false;

         UserAgent.LiveData var10000;
         label123: {
            while (true) {
               int var13;
               if ((var13 = var7.read(var8)) > 0) {
                  var9.append(var8, 0, var13);
                  if (var2) {
                     break;
                  }

                  if (var10 == null) {
                     String var14 = k(var9, "<link rel=\"canonical\" href=\"");
                     if (var14 != null) {
                        if (!var14.contains("/watch?v=")) {
                           return UserAgent.LiveData.OFFLINE;
                        }

                        var10 = var14;
                     }
                  }

                  if (var10 != null && var11 == null) {
                     var11 = k(var9, "<meta name=\"title\" content=\"");
                  }

                  if (var10 != null && !var12) {
                     var12 = var9.indexOf("\"isLiveNow\":true") >= 0;
                  }

                  if (var12) {
                     String var19 = k(var9, "\"startTimestamp\":\"");
                     if (var19 != null || var9.length() > 4096) {
                        return new UserAgent.LiveData(true, m$0(var11), var10, null, k_long(var19));
                     }

                     if (!var2) {
                        continue;
                     }
                  }

                  if (var9.length() <= 4096) {
                     continue;
                  }

                  var9.delete(0, var9.length() - 512);
                  if (!var2) {
                     continue;
                  }
               }

               if (var12) {
                  var10000 = new UserAgent.LiveData(true, m$0(var11), var10, null, 0L);
                  break label123;
               }
               break;
            }

            var10000 = UserAgent.LiveData.OFFLINE;
         }

         var20 = var10000;
      }

      return var20;
   }

   private UserAgent.LiveData X(String var1) throws Exception {
      String var2 = "https://www.tiktok.com/api-live/user/room/?aid=1988&app_language=en&app_name=tiktok_web&sourceType=54&uniqueId="
         + URLEncoder.encode(var1, StandardCharsets.UTF_8);
      HttpRequest var3 = HttpRequest.newBuilder(URI.create(var2))
         .timeout(Duration.ofSeconds(20L))
         .header(
            "User-Agent",
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0 Safari/537.36"
         )
         .header("Accept", "application/json")
         .build();
      HttpResponse var4 = this.O.send(var3, BodyHandlers.ofString());
      if (var4.statusCode() != 200) {
         return null;
      } else {
         JsonElement var5 = JsonParser.parseString((String)var4.body());
         if (!var5.isJsonObject()) {
            return null;
         } else {
            JsonObject var6 = k(var5.getAsJsonObject(), "data");
            JsonObject var7 = k(var6, "liveRoom");
            if (var7 != null && var7.has("status")) {
               boolean var8 = var7.get("status").getAsInt() == 2;
               JsonObject var9 = k(var6, "user");
               String var10 = var9 != null && var9.has("nickname") ? var9.get("nickname").getAsString() : null;
               String var11 = var7.has("title") ? var7.get("title").getAsString() : null;
               long var12 = var7.has("startTime") ? var7.get("startTime").getAsLong() * 1000L : 0L;
               return new UserAgent.LiveData(
                  var8, m$0(var11), "https://www.tiktok.com/@" + var1 + "/live", var10, var12
               );
            } else {
               return null;
            }
         }
      }
   }

   private static String k(CharSequence var0, String var1) {
      String var2 = var0.toString();
      int var3 = var2.indexOf(var1);
      int var4 = var3 < 0 ? -1 : var2.indexOf(34, var3 + var1.length());
      return var4 < 0 ? null : var2.substring(var3 + var1.length(), var4);
   }

   static String m$0(String var0) {
      if (var0 == null) {
         return null;
      } else {
         var0 = var0.replace("&quot;", "\"")
            .replace("&#39;", "'")
            .replace("&lt;", "<")
            .replace("&gt;", ">")
            .replace("&amp;", "&");
         StringBuilder var1 = new StringBuilder(var0.length());
         var0.codePoints()
            .filter(var0x -> var0x >= 32 && var0x < 8192 || var0x >= 8208 && var0x < 9728)
            .forEach(var1::appendCodePoint);
         return var1.toString().replaceAll("\\s+", " ").trim();
      }
   }

   private static long k_long(String var0) {
      try {
         return var0 == null ? 0L : OffsetDateTime.parse(var0).toInstant().toEpochMilli();
      } catch (RuntimeException var2) {
         return 0L;
      }
   }

   private static JsonObject k(JsonObject var0, String var1) {
      if (var0 == null) {
         return null;
      } else {
         JsonElement var2 = var0.get(var1);
         return var2 != null && var2.isJsonObject() ? var2.getAsJsonObject() : null;
      }
   }

   static {
      String[] var10000 = c;
      b = var10000[47];
      a = var10000[48];
      k = var10000[49];
      r = var10000[50];
   }

   public record KeyData(String key, String who, String platform, String title, String url, long since, long seenAt) {
      public String handle() {
         return this.key.substring(this.key.indexOf(58) + 1);
      }

      public String name() {
         int var1 = this.who.indexOf(" (");
         return var1 < 0 ? this.who : this.who.substring(0, var1);
      }
   }

   private record LiveData(boolean live, String title, String link, String nick, long started) {
      static final UserAgent.LiveData OFFLINE = new UserAgent.LiveData(false, null, null, null, 0L);
   }

   public record YoutubeData(boolean youtube, String handle) {
      public String key() {
         return (this.youtube ? "yt:" : "tt:") + this.handle.toLowerCase(Locale.ROOT);
      }

      public String platform() {
         return this.youtube ? "YouTube" : "TikTok";
      }

      public String fallbackUrl() {
         return this.youtube
            ? "https://www.youtube.com/@" + this.handle + "/live"
            : "https://www.tiktok.com/@" + this.handle + "/live";
      }
   }
}
