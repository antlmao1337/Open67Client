package com.sixtyseven.online;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sixtyseven.chat.ChatInterface2;
import org.jspecify.annotations.Nullable;

final class OnlineHelper {
   private OnlineHelper() {
   }

   static JsonObject m$1(ChatInterface2 var0) {
      JsonObject var2 = new JsonObject();
      switch (var0) {
         case ChatInterface2.NameData var5:
            var2.addProperty("type", "config");
            var2.addProperty("name", var5.name());
            var2.addProperty("enabled", var5.enabled());
            var2.addProperty("total", var5.total());
            var2.addProperty("json", var5.json());
            break;
         case ChatInterface2.TitleData var6:
            var2.addProperty("type", "song");
            var2.addProperty("title", var6.title());
            var2.addProperty("artist", var6.artist());
            var2.addProperty("app", var6.app());
            var2.addProperty("playing", var6.playing());
            break;
         case ChatInterface2.NameData2 var7:
            var2.addProperty("type", "server");
            var2.addProperty("name", var7.name());
            var2.addProperty("address", var7.address());
            var2.addProperty("online", var7.online());
            var2.addProperty("max", var7.max());
            break;
         case ChatInterface2.ScoreData var8:
            var2.addProperty("type", "cps");
            var2.addProperty("score", var8.score());
            break;
         case ChatInterface2.AccentData var9:
            var2.addProperty("type", "look");
            var2.addProperty("accent", var9.accent());
            var2.addProperty("banner", var9.banner());
            break;
         default:
            throw new MatchException(null, null);
      }

      return var2;
   }

   static @Nullable ChatInterface2 m$0(@Nullable JsonElement var0) {
      if (var0 != null && var0.isJsonObject()) {
         JsonObject var2 = var0.getAsJsonObject();

         try {
            String var3 = var2.get("type").getAsString();

            return (ChatInterface2)(switch (var3) {
               case "config" -> new ChatInterface2.NameData(
                  var2.get("name").getAsString(),
                  var2.get("enabled").getAsInt(),
                  var2.get("total").getAsInt(),
                  var2.get("json").getAsString()
               );
               case "song" -> new ChatInterface2.TitleData(
                  var2.get("title").getAsString(),
                  var2.get("artist").getAsString(),
                  var2.get("app").getAsString(),
                  var2.get("playing").getAsBoolean()
               );
               case "server" -> new ChatInterface2.NameData2(
                  var2.get("name").getAsString(),
                  var2.get("address").getAsString(),
                  var2.get("online").getAsInt(),
                  var2.get("max").getAsInt(),
                  UserAgent.text(var2, "icon")
               );
               case "cps" -> new ChatInterface2.ScoreData(var2.get("score").getAsFloat());
               case "look" -> new ChatInterface2.AccentData(
                  var2.get("accent").getAsString(), var2.get("banner").getAsString()
               );
               default -> null;
            });
         } catch (RuntimeException var6) {
            return null;
         }
      } else {
         return null;
      }
   }
}
