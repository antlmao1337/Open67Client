package com.sixtyseven.cloud;

import com.google.gson.JsonObject;
import com.sixtyseven.config.ConfigHelper;
import com.sixtyseven.module.Keybind;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import org.jspecify.annotations.Nullable;

public final class CrystalPvP implements CloudInterface {
   private static final long X = 86400000L;
   private List<CloudHelper> b;
   private final Map<String, CloudInterface.CodeData> k = new HashMap<>();

   @Override
   public boolean online() {
      return false;
   }

   @Override
   public int publishLimit() {
      return 3;
   }

   @Override
   public CompletableFuture<List<CloudHelper>> fetch() {
      if (this.b == null) {
         this.b = k();
      }

      ArrayList var2 = new ArrayList();

      for (CloudHelper var4 : this.b) {
         var2.add(var4.m$0());
      }

      return CompletableFuture.completedFuture(var2);
   }

   @Override
   public CompletableFuture<CloudHelper> publish(CloudHelper var1) {
      CloudHelper var2 = var1.m$0();
      if (var2.id == null || var2.id.isEmpty()) {
         var2.id = "local-" + UUID.randomUUID().toString().substring(0, 8);
         var2.code = k(var2.id);
      }

      var2.updated = System.currentTimeMillis();
      return CompletableFuture.completedFuture(var2);
   }

   @Override
   public boolean preview() {
      return true;
   }

   @Override
   public CompletableFuture<JsonObject> config(String var1) {
      return this.fetch().thenCompose(var1x -> {
         for (CloudHelper var4 : var1x) {
            if (var4.id.equals(var1)) {
               return CompletableFuture.completedFuture(var4.config);
            }
         }

         return CompletableFuture.failedFuture(new IllegalArgumentException("no such listing"));
      });
   }

   @Override
   public CompletableFuture<CloudInterface.@Nullable LikedData> mine() {
      return CompletableFuture.completedFuture(null);
   }

   @Override
   public CompletableFuture<String> share(@Nullable String var1, String var2, JsonObject var3) {
      String var4 = var1 != null ? var1 : k(UUID.randomUUID().toString());
      this.k.put(var4, new CloudInterface.CodeData(var4, var2, "", var3.deepCopy(), null));
      return CompletableFuture.completedFuture(var4);
   }

   @Override
   public CompletableFuture<CloudInterface.@Nullable CodeData> byCode(String var1) {
      CloudInterface.CodeData var2 = this.k.get(var1);
      return var2 != null ? CompletableFuture.completedFuture(var2) : this.fetch().thenApply(var1x -> {
         for (CloudHelper var4 : var1x) {
            if (var4.code.equals(var1)) {
               return new CloudInterface.CodeData(var4.code, var4.name, var4.author, var4.config, var4.id);
            }
         }

         return null;
      });
   }

   @Override
   public void revoke(String var1) {
      this.k.remove(var1);
   }

   private static String k(String var0) {
      return String.valueOf(10000 + Math.floorMod(var0.hashCode(), 90000));
   }

   @Override
   public CompletableFuture<Boolean> unpublish(String var1) {
      return CompletableFuture.completedFuture(true);
   }

   @Override
   public void like(String var1, boolean var2) {
   }

   @Override
   public void used(String var1) {
   }

   private static List<CloudHelper> k() {
      long var0 = System.currentTimeMillis();
      ArrayList var2 = new ArrayList();
      var2.add(
         k(
            "crystal-pvp",
            "Crystal PvP",
            "Kyra",
            "DonutSMP.net",
            2481,
            8240,
            var0 - 259200000L,
            "Crosshair, zoom and a compact HUD for crystal fights.",
            "Crosshair",
            "Zoom",
            "Toggle Sprint",
            "Armor Status",
            "Keystrokes"
         )
      );
      var2.add(
         k(
            "bedwars-essentials",
            "Bedwars Essentials",
            "nxtvoid",
            "mc.hypixel.net",
            1936,
            12030,
            var0 - 777600000L,
            "Keystrokes, CPS and a tidy module list. Nothing that gets in the way.",
            "Keystrokes",
            "CPS",
            "FPS",
            "Module List",
            "Toggle Sprint",
            "Block Outline",
            "Zoom"
         )
      );
      var2.add(
         k(
            "minimal-fps",
            "Minimal FPS",
            "lumen",
            "",
            1204,
            6410,
            var0 - 1814400000L,
            "No motion blur, only FPS and ping on screen.",
            "FPS",
            "Ping",
            "Toggle Sprint"
         )
      );
      var2.add(
         k(
            "donut-grinder",
            "Donut Grinder",
            "Mauro",
            "DonutSMP.net",
            947,
            3120,
            var0 - 86400000L,
            "Coordinates, armor and potion timers for long survival sessions.",
            "Coordinates",
            "Direction",
            "Armor Status",
            "Potion Effects",
            "Inventory",
            "Clock",
            "Fullbright",
            "Toggle Sprint"
         )
      );
      var2.add(
         k(
            "skywars-sharp",
            "Skywars Sharp",
            "Daantje",
            "play.cubecraft.net",
            588,
            1904,
            var0 - 518400000L,
            "Zoom on C, a clean crosshair and hit particles that pop.",
            "Zoom",
            "Crosshair",
            "Hit Particles",
            "Keystrokes",
            "CPS",
            "Toggle Sprint"
         )
      );
      var2.add(
         k(
            "hoplite-br",
            "Hoplite BR",
            "Rivv",
            "hoplite.gg",
            412,
            1288,
            var0 - 1036800000L,
            "Battle royale setup: radar, armor status and potion timers.",
            "Radar",
            "Armor Status",
            "Potion Effects",
            "Coordinates",
            "Zoom",
            "Toggle Sprint"
         )
      );
      var2.add(
         k(
            "streamer-safe",
            "Streamer Safe",
            "PixelPia",
            "",
            365,
            990,
            var0 - 2592000000L,
            "Hides your name and skin, keeps the HUD readable on camera.",
            "Nick Hider",
            "Skin Protect",
            "Discord Presence",
            "Watermark",
            "Module List",
            "Clock"
         )
      );
      var2.add(
         k(
            "cozy-survival",
            "Cozy Survival",
            "moss",
            "",
            211,
            640,
            var0 - 172800000L,
            "A clock and coordinates for relaxed building.",
            "Clock",
            "Coordinates"
         )
      );
      return var2;
   }

   private static CloudHelper k(
      String var0, String var1, String var2, String var3, int var4, int var5, long var6, String var8, String... var9
   ) {
      CloudHelper var11 = new CloudHelper();
      var11.id = "sample-" + var0;
      var11.code = k(var11.id);
      var11.name = var1;
      var11.author = var2;
      var11.server = var3;
      var11.likes = var4;
      var11.uses = var5;
      boolean var10 = false;
      var11.updated = var6;
      var11.description = var8;
      Set var12 = Set.of(var9);
      JsonObject var13 = new JsonObject();
      Iterator var14 = ConfigHelper.modules().iterator();

      JsonObject var10000;
      while (true) {
         if (var14.hasNext()) {
            Keybind var15 = (Keybind)var14.next();
            var10000 = new JsonObject();
            if (var10) {
               break;
            }

            JsonObject var16 = var10000;
            var16.addProperty("enabled", var12.contains(var15.name));
            var13.add(var15.name, var16);
            if (!var10) {
               continue;
            }
         }

         var10000 = new JsonObject();
         break;
      }

      JsonObject var17 = var10000;
      var17.addProperty("version", 1);
      var17.addProperty("client", "1.0.0");
      var17.add("modules", var13);
      var11.config = var17;
      return var11;
   }
}
