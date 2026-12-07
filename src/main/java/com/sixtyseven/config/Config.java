package com.sixtyseven.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.social.Singleplayer;
import com.sixtyseven.social.SocialHelper2;
import com.sixtyseven.ui.components.ComponentsHelper8;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import net.fabricmc.loader.api.FabricLoader;

public abstract class Config {
   protected static final int MAX_NAME = 32;
   private static final Set<String> RESERVED = Set.of(
      "con",
      "prn",
      "aux",
      "nul",
      "com1",
      "com2",
      "com3",
      "com4",
      "com5",
      "com6",
      "com7",
      "com8",
      "com9",
      "lpt1",
      "lpt2",
      "lpt3",
      "lpt4",
      "lpt5",
      "lpt6",
      "lpt7",
      "lpt8",
      "lpt9"
   );
   protected static final Gson GSON = new GsonBuilder()
      .setPrettyPrinting()
      .disableHtmlEscaping()
      .serializeSpecialFloatingPointValues()
      .create();
   protected static final Path DIR = FabricLoader.getInstance().getConfigDir().resolve("67client");
   protected static final Type FRIEND_LIST = (new TypeToken<List<SocialHelper2>>() {}).getType();
   protected static boolean profileDirty;
   protected static boolean friendsDirty;
   private static long nextPlayerSave;

   public static String m$1(String var0) {
      String var2 = var0 == null
         ? ""
         : var0.replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]", " ").replaceAll("\\s+", " ").trim();

      while (var2.endsWith(".")) {
         var2 = var2.substring(0, var2.length() - 1).trim();
      }

      var2 = ComponentsHelper8.m$1(var2, 32).trim();
      if (var2.isEmpty()) {
         var2 = "Config";
      }

      if (RESERVED.contains(var2.toLowerCase(Locale.ROOT))) {
         var2 = var2 + " config";
      }

      return var2;
   }

   public static Path m$3() {
      return DIR;
   }

   public static void m$q() {
      long var0 = System.nanoTime();
      if (var0 - nextPlayerSave >= 0L) {
         nextPlayerSave = var0 + TimeUnit.SECONDS.toNanos(30L);
         if (profileDirty) {
            m$n();
         }

         if (friendsDirty) {
            m$m();
         }
      }
   }

   public static void m$c(Supplier<? extends Iterable<Keybind>> var0) {
      ConfigHelper.m$m(var0);
      ConfigHelper var1 = m$h(DIR.resolve("profile.json"), ConfigHelper.class);
      if (var1 != null) {
         ConfigHelper.m$j(var1);
      }

      List var2 = m$h(DIR.resolve("friends.json"), FRIEND_LIST);
      Singleplayer.m$5(var2);
   }

   static void m$f() {
      profileDirty = true;
   }

   public static void m$e() {
      friendsDirty = true;
   }

   public static void m$n() {
      m$s(DIR.resolve("profile.json"), GSON.toJson(ConfigHelper.m$8()));
      profileDirty = false;
   }

   public static void m$m() {
      m$s(DIR.resolve("friends.json"), GSON.toJson(Singleplayer.m$1(), FRIEND_LIST));
      friendsDirty = false;
   }

   protected static void m$0(Path var0) {
      if (Files.exists(var0)) {
         try {
            Path var1 = var0.resolveSibling(var0.getFileName() + "." + System.currentTimeMillis() + ".broken");
            Files.copy(var0, var1, StandardCopyOption.REPLACE_EXISTING);
            SixtysevenHelper.LOG
               .warn("Config {} could not be read; kept a backup at {}", var0.getFileName(), var1.getFileName());
         } catch (IOException var2) {
            SixtysevenHelper.LOG.error("Could not back up {}", var0, var2);
         }
      }
   }

   protected static <T> T m$h(Path var0, Class<T> var1) {
      return m$h(var0, (Type)var1);
   }

   protected static <T> T m$h(Path var0, Type var1) {
      if (!Files.exists(var0)) {
         return null;
      } else {
         try {
            Object var2 = GSON.fromJson(Files.readString(var0, StandardCharsets.UTF_8), var1);
            if (var2 == null) {
               m$0(var0);
            }

            return (T)var2;
         } catch (Exception var3) {
            SixtysevenHelper.LOG.error("Could not read {}", var0, var3);
            m$0(var0);
            return null;
         }
      }
   }

   protected static void m$s(Path var0, String var1) {
      try {
         Files.createDirectories(var0.getParent());
         Path var2 = Files.createTempFile(var0.getParent(), var0.getFileName() + ".", ".tmp");

         try {
            Files.write(var2, var1.getBytes(StandardCharsets.UTF_8));

            try {
               Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException var8) {
               Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING);
            }
         } finally {
            Files.deleteIfExists(var2);
         }
      } catch (IOException var10) {
         SixtysevenHelper.LOG.error("Could not write {}", var0, var10);
      }
   }
}
