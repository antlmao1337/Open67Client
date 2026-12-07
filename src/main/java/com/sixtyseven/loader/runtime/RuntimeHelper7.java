package com.sixtyseven.loader.runtime;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sixtyseven.chat.ChatInterface2;
import com.sixtyseven.chat.Custom;
import com.sixtyseven.config.Config;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.setting.SettingHelper3;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.radio.RadioListenerFailed;
import com.sixtyseven.radio.RadioRecord;
import com.sixtyseven.ui.components.ComponentsHelper8;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class RuntimeHelper7 {
   static void m$1() {
      Custom.m$1(RuntimeHelper7::k, RuntimeHelper7::k, () -> {
         RadioRecord var0 = RadioListenerFailed.m$6();
         if (var0 != null && RadioListenerFailed.state() == RadioListenerFailed.EnumLC.PLAYING) {
            String var1 = RadioListenerFailed.song().isBlank() ? var0.name() : RadioListenerFailed.song();
            return new ChatInterface2.TitleData(ComponentsHelper8.m$1(var1, 80), "", var0.name(), true);
         } else {
            return null;
         }
      }, () -> {});
   }

   private static ChatInterface2.NameData k() {
      SixtySevenClientMod.flushSettings();
      InvalidConfigNameFeature var0 = SixtySevenClientMod.preferences();
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = var0.m$3();
         String var2 = var1.toString();
         if (var2.length() > 65536) {
            return null;
         } else {
            JsonObject var3 = var1.getAsJsonObject("modules");
            int var4 = (int)var3.asMap()
               .values()
               .stream()
               .filter(var0x -> var0x.getAsJsonObject().get("enabled").getAsBoolean())
               .count();
            return new ChatInterface2.NameData(var0.m$0(), var4, var3.size(), var2);
         }
      }
   }

   private static String k(ChatInterface2.NameData var0, String var1) {
      if (var0.json().length() > 65536) {
         return null;
      } else {
         try {
            JsonObject var2 = JsonParser.parseString(var0.json()).getAsJsonObject();
            return m$2(var0.name(), var1, var2);
         } catch (RuntimeException var3) {
            return null;
         }
      }
   }

   public static JsonObject m$0(String var0) {
      InvalidConfigNameFeature var1 = SixtySevenClientMod.preferences();
      if (var1 != null && var1.m$0().equalsIgnoreCase(var0)) {
         SixtySevenClientMod.flushSettings();
         return m$3(var1.m$3());
      } else {
         return null;
      }
   }

   public static JsonObject m$3(JsonObject var0) {
      if (var0 != null && var0.has("modules") && var0.get("modules").isJsonObject()) {
         JsonObject var2 = var0.getAsJsonObject("modules");
         JsonObject var3 = new JsonObject();

         for (Keybind var5 : SixtySevenClientMod.menuModules()) {
            if (var2.has(var5.name) && var2.get(var5.name).isJsonObject()) {
               JsonObject var6 = var2.getAsJsonObject(var5.name);
               JsonObject var7 = new JsonObject();

               for (String var11 : new String[]{"enabled", "key", "list", "layout"}) {
                  if (var6.has(var11)) {
                     var7.add(var11, var6.get(var11));
                  }
               }

               JsonObject var17 = new JsonObject();
               if (var6.has("settings") && var6.get("settings").isJsonObject()) {
                  JsonObject var19 = var6.getAsJsonObject("settings");

                  for (SettingHelper3 var21 : var5.settings) {
                     if (!var21.m$f() && var21.m$h() && !(var21 instanceof SettingHelper5) && var19.has(var21.name)) {
                        var17.add(var21.name, var19.get(var21.name));
                     }
                  }
               }

               var7.add("settings", var17);
               var3.add(var5.name, var7);
            }
         }

         JsonObject var12 = new JsonObject();
         var12.add("modules", var3);
         if (var0.has("hud") && var0.get("hud").isJsonObject()) {
            JsonElement var13 = var0.getAsJsonObject("hud").get("groups");
            if (var13 != null && var13.isJsonArray()) {
               JsonArray var14 = new JsonArray();

               for (JsonElement var18 : var13.getAsJsonArray()) {
                  if (InvalidConfigNameFeature.m$1(var18)) {
                     var14.add(var18);
                  }
               }

               JsonObject var16 = new JsonObject();
               var16.add("groups", var14);
               var12.add("hud", var16);
            }
         }

         return var12;
      } else {
         return null;
      }
   }

   public static String m$2(String var0, String var1, JsonObject var2) {
      try {
         JsonObject var3 = m$3(var2);
         if (var3 == null) {
            return null;
         } else {
            Path var4 = Files.createDirectories(Config.m$3().resolve("configs"));
            String var5 = Config.m$1(ComponentsHelper8.m$1(var0, 20) + (var1.isBlank() ? "" : " (" + var1 + ")"));
            Path var6 = Files.createTempFile(var4, "import-", ".tmp");

            try {
               Files.writeString(var6, var3.toString());
               int var7 = 1;

               while (true) {
                  String var8 = var7 == 1 ? "" : " " + var7;
                  String var9 = ComponentsHelper8.m$1(var5, 32 - var8.length()).stripTrailing() + var8;

                  try {
                     Files.move(var6, var4.resolve(var9 + ".json"));
                     return var9;
                  } catch (FileAlreadyExistsException var15) {
                     var7++;
                  }
               }
            } finally {
               Files.deleteIfExists(var6);
            }
         }
      } catch (IOException | RuntimeException var17) {
         return null;
      }
   }
}
