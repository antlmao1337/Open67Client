package com.sixtyseven.config;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.ui.components.ComponentsHelper8;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public abstract class CouldNotListConfigs extends Config {
   protected static final Path CONFIGS = DIR.resolve("configs");
   private static final Path BIN = CONFIGS.resolve(".bin");

   public static Path m$2() {
      return CONFIGS;
   }

   public static <T> T m$i(String var0, Type var1) {
      return m$h(DIR.resolve(var0), var1);
   }

   public static void m$t(String var0, Object var1) {
      m$s(DIR.resolve(var0), GSON.toJson(var1));
   }

   public static boolean m$5(String var0) {
      return Files.exists(m$8(var0));
   }

   public static String m$r(String var0) {
      String var2 = m$1(var0);
      if (!m$5(var2)) {
         return var2;
      } else {
         int var3 = 2;

         while (true) {
            String var4 = m$1(ComponentsHelper8.m$1(var2, 28) + " " + var3);
            if (!m$5(var4)) {
               return var4;
            }

            var3++;
         }
      }
   }

   public static List<Imported.NameData> list() {
      ArrayList var1 = new ArrayList();

      try {
         label75: {
            var var2 = Files.list(CONFIGS);

            try {
               for (Path var4 : var2.filter(var0 -> var0.toString().endsWith(".json")).toList()) {
                  String var5 = var4.getFileName().toString();
                  var5 = var5.substring(0, var5.length() - 5);
                  if (false) {
                     break label75;
                  }

                  int var6 = 0;
                  int var7 = 0;

                  try {
                     JsonObject var8 = JsonParser.parseString(Files.readString(var4, StandardCharsets.UTF_8))
                        .getAsJsonObject();
                     JsonObject var9 = var8.getAsJsonObject("modules");
                     if (var9 != null) {
                        for (String var11 : var9.keySet()) {
                           var7++;
                           JsonElement var12 = var9.get(var11);
                           if (var12.isJsonObject()
                              && var12.getAsJsonObject().has("enabled")
                              && var12.getAsJsonObject().get("enabled").isJsonPrimitive()
                              && var12.getAsJsonObject().get("enabled").getAsBoolean()) {
                              var6++;
                           }
                        }
                     }
                  } catch (Exception var14) {
                  }

                  var1.add(new Imported.NameData(var5, var6, var7, Files.getLastModifiedTime(var4).toMillis()));
               }
            } catch (Throwable var15) {
               if (var2 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var13) {
                     var15.addSuppressed(var13);
                  }
               }

               throw var15;
            }

            if (var2 != null) {
               var2.close();
            }
         }
      } catch (IOException var16) {
         SixtysevenHelper.LOG.error("Could not list configs", (Throwable)var16);
      }

      String var17 = Pink.m$0().activeConfig;
      var1.sort(
         Comparator.<Imported.NameData, Boolean>comparing(var1x -> !var1x.name().equalsIgnoreCase(var17))
            .thenComparing(Imported.NameData::modified, Comparator.reverseOrder())
      );
      return var1;
   }

   public static boolean delete(String var0) {
      try {
         Files.createDirectories(BIN);
         Files.move(
            m$8(var0),
            BIN.resolve(m$1(var0) + "-" + System.currentTimeMillis() + ".json"),
            StandardCopyOption.REPLACE_EXISTING
         );
         return true;
      } catch (IOException var2) {
         SixtysevenHelper.LOG.error("Could not delete config {}", var0, var2);
         return false;
      }
   }

   public static boolean m$k(String var0, String var1) {
      String var3 = m$1(var1);
      boolean var4 = var3.equalsIgnoreCase(m$1(var0)) && !var3.equals(m$1(var0));
      if (!var3.isBlank() && (!m$5(var3) || var4)) {
         try {
            label30: {
               if (var4) {
                  Path var5 = CONFIGS.resolve(".rename-" + System.nanoTime() + ".tmp");
                  Files.move(m$8(var0), var5);
                  Files.move(var5, m$8(var3));
                  if (true) {
                     break label30;
                  }
               }

               Files.move(m$8(var0), m$8(var3));
            }

            if (Pink.m$0().activeConfig.equalsIgnoreCase(m$1(var0))) {
               Imported.m$o(var3);
            }

            return true;
         } catch (IOException var6) {
            return false;
         }
      } else {
         return false;
      }
   }

   public static String m$4(String var0) {
      String var1 = m$r(var0 + " copy");

      try {
         Files.copy(m$8(var0), m$8(var1));
         return var1;
      } catch (IOException var3) {
         return null;
      }
   }

   public static String m$6(String var0) {
      JsonObject var1 = m$j(m$8(var0));
      if (var1 == null) {
         return null;
      } else {
         var1.addProperty("name", m$1(var0));
         return new Gson().toJson((JsonElement)var1);
      }
   }

   public static JsonElement m$g(JsonObject var0, Keybind var1) {
      JsonElement var2 = var0.get(var1.name);
      return var2 == null && var1.m$20() != null ? var0.get(var1.m$20()) : var2;
   }

   protected static Path m$8(String var0) {
      return CONFIGS.resolve(m$1(var0) + ".json");
   }

   protected static JsonObject m$j(Path var0) {
      if (!Files.exists(var0)) {
         return null;
      } else {
         try {
            JsonElement var1 = JsonParser.parseString(Files.readString(var0, StandardCharsets.UTF_8));
            return var1.isJsonObject() ? var1.getAsJsonObject() : null;
         } catch (Exception var2) {
            SixtysevenHelper.LOG.error("Could not read {}", var0, var2);
            return null;
         }
      }
   }
}
