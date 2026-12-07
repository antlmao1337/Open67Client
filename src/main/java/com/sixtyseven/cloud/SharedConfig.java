package com.sixtyseven.cloud;

import com.google.gson.JsonObject;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.config.Imported;
import com.sixtyseven.config.Pink;
import com.sixtyseven.profile.ChooseAProfilePicture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import org.jspecify.annotations.Nullable;

public final class SharedConfig {
   private static final String[] a = new String[]{
      "community.json",
      "community.json",
      "local-",
      "\\p{Cntrl}",
      "\\s+",
      "\\.",
      "[0-9.]+",
      "[0-9]+",
      "Could not publish {}: {}",
      "no answer",
      "Could not look up a config code: {}",
      "Shared config",
      "Could not share {}: {}",
      "no answer",
      "no config",
      "Could not load community configs: {}",
      "\\d{5}",
      "(?i)[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?(?:\\.[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?)+(?::(\\d{1,5}))?",
      "local-"
   };
   private static final String h = SharedConfig.a[1];
   static final String LOCAL_PREFIX;
   private static final Pattern q = Pattern.compile("\\d{5}");
   public static final int NAME_MAX = 32;
   public static final int DESCRIPTION_MAX = 80;
   public static final int SERVER_MAX = 48;
   private static final Pattern k = Pattern.compile(
      "(?i)[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?(?:\\.[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?)+(?::(\\d{1,5}))?"
   );
   public static final Comparator<CloudHelper> MOST_LIKED = Comparator.<CloudHelper>comparingInt(var0 -> -var0.likes)
      .thenComparingLong(var0 -> -var0.updated);
   public static final Comparator<CloudHelper> NEWEST = Comparator.<CloudHelper>comparingLong(var0 -> -var0.updated)
      .thenComparingInt(var0 -> -var0.likes);
   private static CloudInterface O = new CrystalPvP();
   private static SharedConfig.@Nullable NestedLB r;
   private static final List<CloudHelper> X = new ArrayList<>();
   private static boolean n;
   private static long l;
   private static int b;
   private static int K;

   private SharedConfig() {
   }

   public static CloudInterface m$j() {
      return O;
   }

   public static void m$m(@Nullable CloudInterface var0) {
      O = (CloudInterface)(var0 == null ? new CrystalPvP() : var0);
      n = false;
      X.clear();
      l = 0L;
      b = 0;
      K++;
   }

   public static boolean online() {
      return O.online();
   }

   public static boolean m$d() {
      return O.preview();
   }

   public static int limit() {
      return O.publishLimit();
   }

   public static int version() {
      return K;
   }

   public static boolean m$b() {
      return n && X.isEmpty();
   }

   private static SharedConfig.NestedLB k() {
      if (r == null) {
         SharedConfig.NestedLB var1 = Imported.m$i("community.json", SharedConfig.NestedLB.class);
         if (var1 == null) {
            var1 = new SharedConfig.NestedLB();
         }

         var1.liked = var1.liked == null ? new ArrayList<>() : new ArrayList<>(var1.liked);
         var1.favorites = var1.favorites == null ? new ArrayList<>() : new ArrayList<>(var1.favorites);
         var1.installed = var1.installed == null ? new LinkedHashMap<>() : new LinkedHashMap<>(var1.installed);
         var1.published = var1.published == null ? new ArrayList<>() : new ArrayList<>(var1.published);
         var1.published.removeIf(var0 -> var0 == null || var0.id == null || var0.source == null);
         var1.codes = var1.codes == null ? new LinkedHashMap<>() : new LinkedHashMap<>(var1.codes);

         for (CloudHelper var3 : var1.published) {
            if (var3.config == null) {
               var3.config = new JsonObject();
            }

            if (var3.code == null) {
               var3.code = "";
            }
         }

         r = var1;
      }

      return r;
   }

   private static void k_void() {
      Imported.m$t("community.json", k());
      K++;
   }

   private static void k(Runnable var0) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.isOnThread()) {
         var0.run();
      } else {
         var2.execute(var0);
      }
   }

   public static void m$h() {
      if (!n && System.currentTimeMillis() - l >= (X.isEmpty() ? 10000L : 60000L)) {
         n = true;
         CloudInterface var0 = O;
         var0.fetch()
            .whenComplete(
               (var1, var2) -> k(
                  () -> {
                     if (var0 == O) {
                        n = false;
                        l = System.currentTimeMillis();
                        if (var1 == null) {
                           SixtysevenHelper.LOG
                              .warn(
                                 "Could not load community configs: {}", var2 == null ? "no answer" : var2.toString()
                              );
                           K++;
                        } else {
                           X.clear();

                           for (CloudHelper var5 : var1) {
                              if (var5 != null && var5.id != null && !var5.id.isEmpty()) {
                                 if (var5.config == null) {
                                    var5.config = new JsonObject();
                                 }

                                 if (var0.preview() && k().liked.contains(var5.id)) {
                                    var5.likes++;
                                 }

                                 X.add(var5);
                              }
                           }

                           K++;
                           var0.mine().whenComplete((var1xx, var2xx) -> k(() -> {
                              if (var1xx != null && var0 == O) {
                                 k(var0, var1xx);
                              }
                           }));
                        }
                     }
                  }
               )
            );
      }
   }

   private static void k(CloudInterface var0, CloudInterface.LikedData var1) {
      k().liked.clear();
      k().liked.addAll(var1.liked());
      b = var1.published().size();
      boolean var3 = false;

      for (CloudHelper var5 : List.copyOf(k().published)) {
         if (var5.id.startsWith("local-")) {
            CloudHelper var6 = var5.m$0();
            var6.id = "";
            var6.code = "";
            var6.config = Imported.m$p(var5.config);
            k().published.remove(var5);
            var3 = true;
            var0.publish(var6).whenComplete((var3x, var4) -> k(() -> {
               if (var3x != null && var0 == O) {
                  var3x.source = var5.source;
                  var3x.config = var6.config;
                  k().published.add(var3x);
                  b++;
                  l = 0L;
                  k_void();
               }
            }));
            if (true) {
               continue;
            }
         }

         if (!var1.published().contains(var5.id)) {
            k().published.remove(var5);
            var3 = true;
            if (true) {
               continue;
            }
         }

         if (var1.author() != null && !var1.author().equals(var5.author)) {
            var5.author = var1.author();
            var3 = true;
         }
      }

      if (var3) {
         k_void();
      } else {
         K++;
      }
   }

   public static List<CloudHelper> listings() {
      m$h();
      LinkedHashMap var1 = new LinkedHashMap();

      for (CloudHelper var3 : k().published) {
         var1.put(var3.id, var3);
         if (false) {
            break;
         }
      }

      ArrayList var6 = new ArrayList();

      for (CloudHelper var4 : X) {
         CloudHelper var5 = (CloudHelper)var1.remove(var4.id);
         if (var5 != null) {
            var5.likes = var4.likes;
            var5.uses = var4.uses;
            var6.add(var5);
            if (true) {
               continue;
            }
         }

         var6.add(var4);
      }

      var6.addAll(var1.values());
      return var6;
   }

   public static @Nullable CloudHelper m$6(String var0) {
      for (CloudHelper var3 : listings()) {
         if (var3.id.equals(var0)) {
            return var3;
         }
      }

      return null;
   }

   public static boolean m$c(CloudHelper var0, String var1) {
      String var2 = var1.trim().toLowerCase(Locale.ROOT);
      return var2.isEmpty()
         || k(var0.name, var2)
         || k(var0.description, var2)
         || k(var0.author, var2)
         || k(var0.server, var2)
         || k(var0.code, var2);
   }

   private static boolean k(@Nullable String var0, String var1) {
      return var0 != null && var0.toLowerCase(Locale.ROOT).contains(var1);
   }

   public static boolean liked(CloudHelper var0) {
      return k().liked.contains(var0.id);
   }

   public static boolean m$4(CloudHelper var0) {
      return k().favorites.contains(var0.id);
   }

   public static int m$5() {
      return k().favorites.size();
   }

   public static void m$l(CloudHelper var0, boolean var1) {
      if (!var0.mine() && liked(var0) != var1) {
         if (var1) {
            k().liked.add(var0.id);
         } else {
            k().liked.remove(var0.id);
         }

         var0.likes = Math.max(0, var0.likes + (var1 ? 1 : -1));
         O.like(var0.id, var1);
         k_void();
      }
   }

   public static void m$k(CloudHelper var0, boolean var1) {
      if (m$4(var0) != var1) {
         if (var1) {
            k().favorites.add(var0.id);
         } else {
            k().favorites.remove(var0.id);
         }

         k_void();
      }
   }

   public static @Nullable String m$a(CloudHelper var0) {
      String var1 = var0.mine() ? var0.source : k().installed.get(var0.id);
      return var1 != null && Imported.m$5(var1) ? var1 : null;
   }

   public static boolean m$9(CloudHelper var0) {
      String var1 = m$a(var0);
      return var1 != null && Imported.m$1(var1).equalsIgnoreCase(Pink.m$0().activeConfig);
   }

   public static @Nullable String use(CloudHelper var0) {
      String var1 = m$a(var0);
      if (var1 == null) {
         var1 = Imported.m$a(var0.config, var0.name);
         if (var1 == null) {
            return null;
         }

         k().installed.put(var0.id, var1);
         if (var0.code != null && !var0.code.isEmpty()) {
            k().codes.put(k(var1), var0.code);
         }

         var0.uses++;
         O.used(var0.id);
         k_void();
      }

      if (Pink.m$0().autoSave) {
         Imported.m$l(Pink.m$0().activeConfig);
      }

      return Imported.m$b(var1) ? var1 : null;
   }

   public static CompletableFuture<CloudHelper> m$7(CloudHelper var0) {
      if (!var0.partial) {
         return CompletableFuture.completedFuture(var0);
      } else {
         CompletableFuture var1 = new CompletableFuture();
         O.config(var0.id).whenComplete((var2, var3) -> k(() -> {
            if (var2 == null) {
               var1.completeExceptionally((Throwable)(var3 != null ? var3 : new IllegalStateException("no config")));
            } else {
               var0.config = var2;
               var0.partial = false;
               var1.complete(var0);
            }
         }));
         return var1;
      }
   }

   private static String k(String var0) {
      return Imported.m$1(var0).toLowerCase(Locale.ROOT);
   }

   public static @Nullable String code(String var0) {
      CloudHelper var1 = m$g(var0);
      return var1 != null && var1.code != null && !var1.code.isEmpty() ? var1.code : k().codes.get(k(var0));
   }

   public static @Nullable String m$0() {
      return code(Pink.m$0().activeConfig);
   }

   public static boolean m$p(@Nullable String var0) {
      return var0 != null && q.matcher(var0.trim()).matches();
   }

   public static CompletableFuture<String> m$n(String var0) {
      CloudHelper var1 = m$g(var0);
      if (var1 != null && var1.code != null && !var1.code.isEmpty()) {
         return CompletableFuture.completedFuture(var1.code);
      } else {
         JsonObject var2 = Imported.m$7(var0);
         if (var2 == null) {
            return CompletableFuture.completedFuture(null);
         } else {
            CompletableFuture var3 = new CompletableFuture();
            O.share(k().codes.get(k(var0)), m$3(var0, var0), var2)
               .whenComplete(
                  (var2x, var3x) -> k(
                     () -> {
                        if (var2x == null) {
                           SixtysevenHelper.LOG
                              .warn("Could not share {}: {}", var0, var3x == null ? "no answer" : var3x.toString());
                           var3.complete(null);
                        } else {
                           k().codes.put(k(var0), var2x);
                           k_void();
                           var3.complete(var2x);
                        }
                     }
                  )
               );
            return var3;
         }
      }
   }

   public static CompletableFuture<SharedConfig.FoundData> m$8(String var0) {
      String var1 = var0.trim();
      CompletableFuture var2 = new CompletableFuture();
      O.byCode(var1).whenComplete((var1x, var2x) -> k(() -> {
         if (var2x != null) {
            SixtysevenHelper.LOG.warn("Could not look up a config code: {}", var2x.toString());
            var2.complete(new SharedConfig.FoundData(false, false, null, null));
         } else if (var1x == null) {
            var2.complete(new SharedConfig.FoundData(false, true, null, null));
         } else {
            String var3 = Imported.m$a(var1x.config(), m$3(var1x.name(), "Shared config"));
            if (var3 == null) {
               var2.complete(new SharedConfig.FoundData(false, true, null, null));
            } else {
               k().codes.put(k(var3), var1x.code());
               if (var1x.listing() != null) {
                  k().installed.put(var1x.listing(), var3);
                  O.used(var1x.listing());
               }

               k_void();
               var2.complete(new SharedConfig.FoundData(true, true, var3, var1x.author()));
            }
         }
      }));
      return var2;
   }

   public static int m$f() {
      return Math.max(k().published.size(), b);
   }

   public static List<CloudHelper> published() {
      return Collections.unmodifiableList(k().published);
   }

   public static @Nullable CloudHelper m$g(String var0) {
      for (CloudHelper var3 : k().published) {
         if (var0.equalsIgnoreCase(var3.source)) {
            return var3;
         }
      }

      return null;
   }

   public static boolean m$1(String var0) {
      return m$g(var0) != null || m$f() < limit();
   }

   public static CompletableFuture<SharedConfig.EnumLD> m$e(String var0, String var1, String var2, String var3) {
      CloudHelper var4 = m$g(var0);
      if (var4 == null && m$f() >= limit()) {
         return CompletableFuture.completedFuture(SharedConfig.EnumLD.LIMIT);
      } else {
         JsonObject var5 = Imported.m$7(var0);
         if (var5 != null && m$q(var3)) {
            CloudHelper var6 = var4 != null ? var4.m$0() : new CloudHelper();
            var6.name = m$3(var1, var0);
            var6.description = m$2(var2, 80);
            var6.server = var3.trim();
            var6.author = ChooseAProfilePicture.m$1();
            var6.config = var5;
            var6.source = var0;
            var6.serverIcon = null;
            var6.updated = System.currentTimeMillis();
            CompletableFuture var7 = new CompletableFuture();
            CloudInterface var8 = O;
            var8.publish(var6)
               .whenComplete(
                  (var3x, var4x) -> k(
                     () -> {
                        if (var8 != O) {
                           var7.complete(SharedConfig.EnumLD.FAILED);
                        } else if (var3x == null) {
                           SixtysevenHelper.LOG
                              .warn("Could not publish {}: {}", var0, var4x == null ? "no answer" : var4x.toString());
                           Throwable var5x = var4x instanceof CompletionException var6x && var6x.getCause() != null
                              ? var6x.getCause()
                              : var4x;
                           var7.complete(
                              var5x instanceof CloudInterface.NestedLD
                                 ? SharedConfig.EnumLD.LIMIT
                                 : SharedConfig.EnumLD.FAILED
                           );
                        } else {
                           var3x.source = var0;
                           var3x.partial = false;
                           k()
                              .published
                              .removeIf(var2xxx -> var2xxx.id.equals(var3x.id) || var0.equalsIgnoreCase(var2xxx.source));
                           k().published.add(var3x);
                           b = Math.max(b, k().published.size());
                           l = 0L;
                           k_void();
                           var7.complete(SharedConfig.EnumLD.OK);
                        }
                     }
                  )
               );
            return var7;
         } else {
            return CompletableFuture.completedFuture(SharedConfig.EnumLD.FAILED);
         }
      }
   }

   public static void m$o(String var0) {
      CloudHelper var1 = m$g(var0);
      if (var1 != null) {
         k().published.remove(var1);
         k().favorites.remove(var1.id);
         b = Math.max(0, b - 1);
         l = 0L;
         k_void();
         O.unpublish(var1.id);
      }
   }

   public static void m$i(String var0, String var1) {
      boolean var3 = false;
      CloudHelper var4 = m$g(var0);
      if (var4 != null) {
         var4.source = var1;
         var3 = true;
      }

      for (Entry var6 : k().installed.entrySet()) {
         if (((String)var6.getValue()).equalsIgnoreCase(var0)) {
            var6.setValue(var1);
            var3 = true;
         }
      }

      String var7 = k().codes.remove(k(var0));
      if (var7 != null) {
         k().codes.put(k(var1), var7);
         var3 = true;
      }

      if (var3) {
         k_void();
      }
   }

   public static void deleted(String var0) {
      m$o(var0);
      boolean var1 = k().installed.values().removeIf(var0::equalsIgnoreCase);
      String var2 = k().codes.remove(k(var0));
      if (var2 != null) {
         O.revoke(var2);
         var1 = true;
      }

      if (var1) {
         k_void();
      }
   }

   public static String m$2(@Nullable String var0, int var1) {
      String var2 = var0 == null ? "" : var0.replaceAll("\\p{Cntrl}", " ").replaceAll("\\s+", " ").trim();
      return var2.length() <= var1 ? var2 : var2.substring(0, var1).trim();
   }

   public static String m$3(@Nullable String var0, String var1) {
      String var2 = m$2(var0, 32);
      return var2.isEmpty() ? m$2(var1, 32) : var2;
   }

   public static boolean m$q(@Nullable String var0) {
      String var1 = var0 == null ? "" : var0.trim();
      if (var1.isEmpty()) {
         return true;
      } else {
         Matcher var2 = k.matcher(var1);
         if (var1.length() <= 48 && var2.matches()) {
            if (var2.group(1) != null) {
               int var3 = Integer.parseInt(var2.group(1));
               if (var3 < 1 || var3 > 65535) {
                  return false;
               }
            }

            String var7 = var2.group(1) != null ? var1.substring(0, var1.lastIndexOf(58)) : var1;
            String[] var4 = var7.split("\\.");
            if (var4.length == 4 && var7.matches("[0-9.]+")) {
               int var5 = Integer.parseInt(var4[0]);
               int var6 = Integer.parseInt(var4[1]);
               return var5 != 0
                  && var5 != 10
                  && var5 != 127
                  && (var5 != 169 || var6 != 254)
                  && (var5 != 172 || var6 < 16 || var6 > 31)
                  && (var5 != 192 || var6 != 168)
                  && Integer.parseInt(var4[2]) <= 255
                  && Integer.parseInt(var4[3]) <= 255
                  && var5 <= 255
                  && var6 <= 255;
            } else {
               return !var4[var4.length - 1].matches("[0-9]+");
            }
         } else {
            return false;
         }
      }
   }

   static {
      String[] var10000 = a;
      LOCAL_PREFIX = var10000[18];
   }

   public static enum EnumLD {
      OK,
      LIMIT,
      FAILED;
   }

   public record FoundData(boolean found, boolean reached, @Nullable String name, @Nullable String author) {
   }

   private static final class NestedLB {
      List<String> liked = new ArrayList<>();
      List<String> favorites = new ArrayList<>();
      Map<String, String> installed = new LinkedHashMap<>();
      List<CloudHelper> published = new ArrayList<>();
      Map<String, String> codes = new LinkedHashMap<>();
   }
}
