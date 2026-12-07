package com.sixtyseven.discord;

import com.google.gson.JsonObject;
import java.util.Locale;

public record DiscordDetailsRecord(String details, String state, long startedAt, String largeImage, String largeText) {
   private static final int X = 2;
   private static final int k = 128;

   JsonObject toJson() {
      JsonObject var3 = new JsonObject();
      k(var3, "details", this.details);
      k(var3, "state", this.state);
      if (this.startedAt > 0L) {
         JsonObject var4 = new JsonObject();
         var4.addProperty("start", this.startedAt);
         var3.add("timestamps", var4);
      }

      JsonObject var5 = new JsonObject();
      k(var5, "large_image", this.largeImage);
      k(var5, "large_text", this.largeText);
      if (!var5.isEmpty()) {
         var3.add("assets", var5);
      }

      return var3;
   }

   private static void k(JsonObject var0, String var1, String var2) {
      if (var2 != null && var2.length() >= 2) {
         var0.addProperty(var1, var2.length() > 128 ? var2.substring(0, 128) : var2);
      }
   }

   public static String shareableHost(String var0) {
      String var1 = var0 == null ? "" : var0.trim().toLowerCase(Locale.ROOT);
      int var2 = var1.indexOf(58);
      if (!var1.startsWith("[") && var2 == var1.lastIndexOf(58)) {
         if (var2 >= 0) {
            var1 = var1.substring(0, var2);
         }

         if (var1.endsWith(".")) {
            var1 = var1.substring(0, var1.length() - 1);
         }

         boolean var3 = var1.contains(".") && !var1.matches("[0-9.]+");
         return var3 ? var1 : null;
      } else {
         return null;
      }
   }
}
