package com.sixtyseven.config;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.loader.runtime.RuntimeHelper7;
import com.sixtyseven.loader.runtime.SixtySevenClientMod;
import java.io.IOException;

public final class Imported extends CouldNotListConfigs {
   private Imported() {
   }

   public static void m$d() {
      Pink.m$1();
   }

   public static void m$l(String var0) {
      try {
         SixtySevenClientMod.saveConfig(m$1(var0));
      } catch (IOException var2) {
         SixtysevenHelper.LOG.error("Could not save config {}", var0, var2);
      }
   }

   public static boolean m$b(String var0) {
      try {
         SixtySevenClientMod.selectConfig(m$1(var0));
         return true;
      } catch (IOException var2) {
         SixtysevenHelper.LOG.error("Could not load config {}", var0, var2);
         return false;
      }
   }

   public static void m$o(String var0) {
      m$b(var0);
   }

   public static JsonObject m$p(JsonObject var0) {
      return RuntimeHelper7.m$3(var0);
   }

   public static JsonObject m$7(String var0) {
      JsonObject var1 = RuntimeHelper7.m$0(var0);
      if (var1 != null) {
         return var1;
      } else {
         JsonObject var2 = m$j(m$8(var0));
         return var2 == null ? null : m$p(var2);
      }
   }

   public static String m$a(JsonObject var0, String var1) {
      return RuntimeHelper7.m$2(var1, "", var0);
   }

   public static String m$9(String var0) {
      try {
         JsonObject var1 = JsonParser.parseString(var0).getAsJsonObject();
         return m$a(var1, var1.has("name") ? var1.get("name").getAsString() : "Imported");
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public record NameData(String name, int enabled, int total, long modified) {
   }
}
