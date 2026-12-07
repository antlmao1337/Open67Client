package com.sixtyseven.loader.runtime;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sixtyseven.config.Pink;
import com.sixtyseven.hud.Fps;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper3;
import com.sixtyseven.radio.RadioListenerFailed;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.util.InputUtil;

final class InvalidConfigNameFeature {
   final Path path;
   final JsonObject modules;
   final boolean hasMenuKey;
   private final Path a;
   private final JsonObject k;
   private final JsonObject B;
   private final boolean X;
   private JsonObject O;
   private static final Set<String> b = Arrays.stream(ModuleKey.values())
      .filter(var0 -> var0.isReadout() || var0 == ModuleKey.WATERMARK)
      .map(var0 -> var0.label)
      .collect(Collectors.toUnmodifiableSet());
   private static final ModuleKey[] l = new ModuleKey[]{ModuleKey.PANIC_ORDER, ModuleKey.RELOG_METHOD};

   InvalidConfigNameFeature(Path var1) throws IOException {
      this.a = var1.resolve("client.json");
      JsonObject var3 = X(this.a);
      this.k = k(var3, "moduleDeviceSettings");
      Pink var4 = Pink.m$0();
      var4.lastTab = m$c(var3, "lastTab", "modules");
      var4.rememberTab = m$4(var3, "rememberTab", var4.rememberTab);
      this.hasMenuKey = var3.has("menuKey")
         && var3.get("menuKey").isJsonPrimitive()
         && var3.getAsJsonPrimitive("menuKey").isString();
      var4.menuKey = m$c(var3, "menuKey", var4.menuKey);
      var4.settingsSection = m$c(var3, "settingsSection", var4.settingsSection);
      var4.tooltips = m$4(var3, "tooltips", var4.tooltips);
      var4.animations = m$4(var3, "animations", var4.animations);
      var4.animationSpeed = (float)m$6(var3, "animationSpeed", var4.animationSpeed, 0.5, 2.0);
      var4.sounds = m$4(var3, "sounds", var4.sounds);
      var4.volume = (float)m$6(var3, "volume", var4.volume, 0.0, 1.0);
      var4.hoverSounds = m$4(var3, "hoverSounds", var4.hoverSounds);
      var4.typingSounds = m$4(var3, "typingSounds", var4.typingSounds);
      var4.pauseSingleplayer = m$4(var3, "pauseSingleplayer", var4.pauseSingleplayer);
      var4.panelOpacity = (float)m$6(var3, "panelOpacity", var4.panelOpacity, 0.6, 1.0);
      var4.blur = m$4(var3, "blur", var4.blur);
      var4.blurStrength = (int)m$6(var3, "blurStrength", var4.blurStrength, 1.0, 12.0);
      var4.dim = (float)m$6(var3, "dim", var4.dim, 0.0, 1.0);
      var4.filmGrain = m$4(var3, "filmGrain", var4.filmGrain);
      var4.autoSave = m$4(var3, "autoSave", var4.autoSave);
      var4.toggleNotifications = m$4(var3, "toggleNotifications", var4.toggleNotifications);
      var4.anticheatAlerts = m$4(var3, "anticheatAlerts", var4.anticheatAlerts);
      var4.anticheatChat = m$4(var3, "anticheatChat", var4.anticheatChat);
      var4.anticheatSound = m$4(var3, "anticheatSound", var4.anticheatSound);
      var4.guiStyle = m$c(var3, "guiStyle", var4.guiStyle);
      JsonObject var5 = k(var3, "panels");
      Iterator var6 = Arrays.stream(ModuleCategory.values()).map(Enum::name).toList().iterator();

      while (true) {
         if (var6.hasNext()) {
            String var7 = (String)var6.next();
            JsonObject var8 = k(var5, var7);
            if (false) {
               break;
            }

            Pink.NestedLA var9 = var4.m$3(var7);
            var9.x = (float)m$6(var8, "x", Double.NaN, -8192.0, 8192.0);
            var9.y = (float)m$6(var8, "y", Double.NaN, -8192.0, 8192.0);
            var9.collapsed = m$4(var8, "collapsed", false);
            if (true) {
               continue;
            }
         }

         var4.uiScale = (float)m$6(var3, "uiScale", var4.uiScale, 0.5, 3.0);
         var4.hudScale = (float)m$6(var3, "hudScale", var4.hudScale, 0.5, 3.0);
         var4.hudBackgrounds = m$4(var3, "hudBackgrounds", var4.hudBackgrounds);
         var4.friendMiddleClick = m$4(var3, "friendMiddleClick", var4.friendMiddleClick);
         var4.friendProtect = m$4(var3, "friendProtect", var4.friendProtect);
         var4.friendHighlight = m$4(var3, "friendHighlight", var4.friendHighlight);
         var4.friendColor = (int)m$6(var3, "friendColor", var4.friendColor, -2.1474836E9F, 2.147483647E9);
         var4.wardrobeSkin = m$c(var3, "wardrobeSkin", "");
         var4.wardrobeShow = m$4(var3, "wardrobeShow", var4.wardrobeShow);
         var4.emoteKey = m$c(var3, "emoteKey", var4.emoteKey);

         try {
            InputUtil.fromTranslationKey(var4.emoteKey);
         } catch (IllegalArgumentException var10) {
            var4.emoteKey = "key.keyboard.b";
         }
         break;
      }

      var4.emoteThirdPerson = m$4(var3, "emoteThirdPerson", var4.emoteThirdPerson);
      var4.emoteMusicVolume = (int)m$6(var3, "emoteMusicVolume", var4.emoteMusicVolume, 0.0, 100.0);
      JsonElement var11 = var3.get("emoteWheel");
      if (var11 != null && var11.isJsonArray() && var11.getAsJsonArray().size() == var4.emoteWheel.length) {
         int var12 = 0;

         while (var12 < var4.emoteWheel.length) {
            JsonElement var14 = var11.getAsJsonArray().get(var12);
            var4.emoteWheel[var12] = var14.isJsonPrimitive() && var14.getAsJsonPrimitive().isString()
               ? var14.getAsString()
               : "";
            var12++;
            if (false) {
               break;
            }
         }
      }

      var4.radioVolume = (float)m$6(var3, "radioVolume", var4.radioVolume, 0.0, 1.0);
      var4.radioStation = m$c(var3, "radioStation", "");
      var4.font = m$c(var3, "font", var4.font);
      var4.accent = m$c(var3, "accent", var4.accent);
      var4.customAccent = m$4(var3, "customAccent", false);
      var4.customAccentColor = (int)m$6(var3, "customAccentColor", var4.customAccentColor, -2.1474836E9F, 2.147483647E9);
      String var13 = m$c(var3, "activeConfig", "Default");
      Path var15 = var1.resolve("configs");
      this.path = k(var13) && Files.isRegularFile(var15.resolve(var13 + ".json"))
         ? var15.resolve(var13 + ".json")
         : var15.resolve("Default.json");
      var4.activeConfig = this.m$0();
      this.X = Files.notExists(this.path);
      JsonObject var16 = k(this.path);
      this.modules = k(var16, "modules");
      this.B = k(var16, "hud");
   }

   private InvalidConfigNameFeature(InvalidConfigNameFeature var1, Path var2, JsonObject var3) {
      this.a = var1.a;
      this.k = var1.k;
      this.hasMenuKey = var1.hasMenuKey;
      this.path = var2;
      this.X = false;
      this.modules = k(var3, "modules");
      this.B = k(var3, "hud");
   }

   private static boolean k(String var0) {
      return !var0.isBlank()
         && var0.length() <= 64
         && !var0.endsWith(".")
         && !var0.matches(".*[\\\\/:*?\"<>|\\p{Cntrl}].*");
   }

   List<String> m$5() throws IOException {
      var var1 = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
      var1.add(this.m$0());
      if (Files.isDirectory(this.path.getParent())) {
         try (var var2 = Files.list(this.path.getParent())) {
            var2.filter(var0 -> Files.isRegularFile(var0, LinkOption.NOFOLLOW_LINKS))
               .map(var0 -> var0.getFileName().toString())
               .filter(var0 -> var0.endsWith(".json"))
               .map(var0 -> var0.substring(0, var0.length() - 5))
               .filter(InvalidConfigNameFeature::k)
               .forEach(var1::add);
         }
      }

      return List.copyOf(var1);
   }

   InvalidConfigNameFeature m$b(String var1) throws IOException {
      if (!k(var1)) {
         throw new IOException("Invalid config name");
      } else {
         Path var2 = this.path.resolveSibling(var1 + ".json");
         if (!Files.isRegularFile(var2, LinkOption.NOFOLLOW_LINKS)) {
            throw new IOException("Config no longer exists");
         } else {
            JsonObject var3 = k(var2);
            if (var3.has("modules") && !var3.get("modules").isJsonObject()) {
               throw new IOException("Invalid modules in config");
            } else {
               JsonObject var4 = X(this.a);
               var4.addProperty("activeConfig", var1);
               k(this.a, var4);
               Pink.m$0().activeConfig = var1;
               return new InvalidConfigNameFeature(this, var2, var3);
            }
         }
      }
   }

   boolean enabled(ModuleKey var1) {
      return var1 == ModuleKey.RADIO
         ? RadioListenerFailed.on()
         : m$4(k(this.modules, var1.label), "enabled", var1.defaultEnabled());
   }

   JsonObject settings(ModuleKey var1) {
      return k(k(this.modules, var1.label), "settings");
   }

   static boolean m$1(JsonElement var0) {
      if (!var0.isJsonObject()) {
         return false;
      } else {
         JsonElement var2 = var0.getAsJsonObject().get("parts");
         if (var2 != null && var2.isJsonArray() && var2.getAsJsonArray().size() >= 2) {
            for (JsonElement var4 : var2.getAsJsonArray()) {
               if (!var4.isJsonPrimitive() || !b.contains(var4.getAsString())) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      }
   }

   void m$8() {
      if (this.X) {
         Fps.m$c();
      } else {
         JsonArray var2 = new JsonArray();
         JsonElement var3 = this.B.get("groups");
         if (var3 != null && var3.isJsonArray()) {
            for (JsonElement var5 : var3.getAsJsonArray()) {
               if (m$1(var5)) {
                  var2.add(var5);
               }
            }
         }

         JsonObject var6 = new JsonObject();
         var6.add("groups", var2);
         Fps.m$a(var6);
      }

      this.O = this.X ? new JsonObject() : Fps.m$7();
   }

   void m$f() throws IOException {
      JsonObject var2 = Fps.m$7();
      if (!var2.equals(this.O)) {
         JsonObject var3 = X(this.path);
         JsonObject var4 = k(var3, "hud");
         JsonArray var5 = var2.getAsJsonArray("groups").deepCopy();
         JsonElement var6 = var4.get("groups");
         if (var6 != null && var6.isJsonArray()) {
            for (JsonElement var8 : var6.getAsJsonArray()) {
               if (!m$1(var8)) {
                  var5.add(var8);
               }
            }
         }

         var4.add("groups", var5);
         var3.add("hud", var4);
         k(this.path, var3);
         this.O = var2;
      }
   }

   String m$0() {
      return this.path.getFileName().toString().replaceFirst("\\.json$", "");
   }

   void m$9(String var1) throws IOException {
      if (!k(var1)) {
         throw new IOException("Invalid config name");
      } else if (!var1.equals(this.m$0()) || !Files.isRegularFile(this.path)) {
         Path var3 = this.path.resolveSibling(var1 + ".json");
         JsonObject var4 = k(var3);
         JsonObject var5 = k(var4, "modules");
         ModuleKey[] var6 = ModuleKey.values();
         int var7 = var6.length;
         int var8 = 0;

         while (true) {
            if (var8 < var7) {
               ModuleKey var9 = var6[var8];
               JsonObject var10 = k(var5, var9.label);
               JumpHeightFeature2 var11 = SixtySevenClientMod.control(var9);
               if (false) {
                  break;
               }

               JsonObject var12 = var11.m$1();

               for (String var16 : new String[]{"key", "layout", "list"}) {
                  if (var12.has(var16)) {
                     var10.add(var16, var12.get(var16));
                  }
               }

               var10.addProperty("enabled", this.enabled(var9));
               JsonObject var23 = k(var10, "settings");
               var12.getAsJsonObject("settings").asMap().forEach(var23::add);
               var10.add("settings", var23);
               var5.add(var9.label, var10);
               var8++;
               if (true) {
                  continue;
               }
            }

            var4.add("modules", var5);
            break;
         }

         JsonObject var17 = k(var4, "hud");
         JsonArray var18 = new JsonArray();
         if (var17.has("groups") && var17.get("groups").isJsonArray()) {
            for (JsonElement var21 : var17.getAsJsonArray("groups")) {
               if (!m$1(var21)) {
                  var18.add(var21);
               }
            }
         }

         for (JsonElement var22 : Fps.m$7().getAsJsonArray("groups")) {
            var18.add(var22);
         }

         var17.add("groups", var18);
         var4.add("hud", var17);
         k(var3, var4);
      }
   }

   JsonObject m$3() {
      JsonObject var2 = new JsonObject();

      for (ModuleKey var6 : ModuleKey.values()) {
         JsonObject var7 = k(this.modules, var6.label);
         JsonObject var8 = new JsonObject();
         var8.addProperty("enabled", this.enabled(var6));
         JumpHeightFeature2 var9 = SixtySevenClientMod.control(var6);
         JsonObject var10 = new JsonObject();
         JsonObject var11 = k(var7, "settings");

         for (SettingHelper3 var13 : var9.module.settings) {
            if (!var13.m$f() && var13.m$h() && var11.has(var13.name)) {
               var10.add(var13.name, var13.m$n());
            }
         }

         if (!var10.isEmpty()) {
            var8.add("settings", var10);
         }

         for (String var15 : new String[]{"layout", "key", "list"}) {
            if (var7.has(var15)) {
               var8.add(var15, var7.get(var15).deepCopy());
            }
         }

         var2.add(var6.label, var8);
         if (false) {
            break;
         }
      }

      JsonObject var16 = new JsonObject();
      var16.add("modules", var2);
      var16.add("hud", Fps.m$7());
      return var16;
   }

   void m$7() {
      for (ModuleKey var5 : l) {
         JsonObject var6 = k(this.k, var5.id);

         for (SettingHelper3 var8 : SixtySevenClientMod.control(var5).module.settings) {
            if (var8.m$f() && var6.has(var8.name)) {
               var8.m$c(var6.get(var8.name));
            }
         }
      }
   }

   void m$a() throws IOException {
      JsonObject var3 = X(this.a);
      Pink var4 = Pink.m$0();
      var3.addProperty("panelOpacity", var4.panelOpacity);
      var3.addProperty("blur", var4.blur);
      var3.addProperty("blurStrength", var4.blurStrength);
      var3.addProperty("dim", var4.dim);
      var3.addProperty("filmGrain", var4.filmGrain);
      var3.addProperty("autoSave", var4.autoSave);
      var3.addProperty("toggleNotifications", var4.toggleNotifications);
      var3.addProperty("anticheatAlerts", var4.anticheatAlerts);
      var3.addProperty("anticheatChat", var4.anticheatChat);
      var3.addProperty("anticheatSound", var4.anticheatSound);
      var3.addProperty("rememberTab", var4.rememberTab);
      boolean var1 = false;
      var3.addProperty("lastTab", var4.lastTab);
      if (SixtySevenClientMod.menuKey() != null) {
         var3.addProperty("menuKey", KeyBindingHelper.getBoundKeyOf(SixtySevenClientMod.menuKey()).getTranslationKey());
      }

      var3.addProperty("settingsSection", var4.settingsSection);
      var3.addProperty("font", var4.font);
      var3.addProperty("accent", var4.accent);
      var3.addProperty("customAccent", var4.customAccent);
      var3.addProperty("customAccentColor", var4.customAccentColor);
      var3.addProperty("uiScale", var4.uiScale);
      var3.addProperty("hudScale", var4.hudScale);
      var3.addProperty("hudBackgrounds", var4.hudBackgrounds);
      var3.addProperty("friendMiddleClick", var4.friendMiddleClick);
      var3.addProperty("friendProtect", var4.friendProtect);
      var3.addProperty("friendHighlight", var4.friendHighlight);
      var3.addProperty("friendColor", var4.friendColor);
      var3.addProperty("pauseSingleplayer", var4.pauseSingleplayer);
      var3.addProperty("tooltips", var4.tooltips);
      var3.addProperty("animations", var4.animations);
      var3.addProperty("animationSpeed", var4.animationSpeed);
      var3.addProperty("sounds", var4.sounds);
      var3.addProperty("volume", var4.volume);
      var3.addProperty("hoverSounds", var4.hoverSounds);
      var3.addProperty("typingSounds", var4.typingSounds);
      var3.addProperty("guiStyle", var4.guiStyle);
      JsonObject var5 = k(var3, "panels");
      Iterator var6 = Arrays.stream(ModuleCategory.values()).map(Enum::name).toList().iterator();

      while (true) {
         if (var6.hasNext()) {
            String var7 = (String)var6.next();
            if (var1) {
               break;
            }

            Pink.NestedLA var8;
            JsonObject var9;
            label91: {
               var8 = var4.m$3(var7);
               var9 = k(var5, var7);
               if (Float.isFinite(var8.x)) {
                  var9.addProperty("x", var8.x);
                  if (!var1) {
                     break label91;
                  }

                  int var2 = 0;
                  Keybind.r = ++var2;
               }

               var9.remove("x");
            }

            label85: {
               if (Float.isFinite(var8.y)) {
                  var9.addProperty("y", var8.y);
                  if (!var1) {
                     break label85;
                  }
               }

               var9.remove("y");
            }

            var9.addProperty("collapsed", var8.collapsed);
            var5.add(var7, var9);
            if (!var1) {
               continue;
            }
         }

         var3.add("panels", var5);
         break;
      }

      ModuleKey[] var15 = l;
      int var17 = var15.length;
      int var19 = 0;

      while (true) {
         if (var19 < var17) {
            ModuleKey var21 = var15[var19];
            JumpHeightFeature2 var10 = SixtySevenClientMod.control(var21);
            if (var1) {
               break;
            }

            label71: {
               if (var10 != null) {
                  JsonObject var11 = k(this.k, var21.id);

                  for (SettingHelper3 var13 : var10.module.settings) {
                     if (var1) {
                        break label71;
                     }

                     if (var13.m$f()) {
                        var11.add(var13.name, var13.m$n());
                     }

                     if (var1) {
                        break;
                     }
                  }

                  this.k.add(var21.id, var11);
               }

               var19++;
            }

            if (!var1) {
               continue;
            }
         }

         var3.add("moduleDeviceSettings", this.k);
         var3.addProperty("wardrobeSkin", var4.wardrobeSkin);
         var3.addProperty("wardrobeShow", var4.wardrobeShow);
         var3.addProperty("emoteKey", var4.emoteKey);
         var3.addProperty("emoteThirdPerson", var4.emoteThirdPerson);
         var3.addProperty("emoteMusicVolume", var4.emoteMusicVolume);
         break;
      }

      JsonArray var16 = new JsonArray();
      String[] var18 = var4.emoteWheel;
      var19 = var18.length;
      int var22 = 0;

      while (true) {
         if (var22 < var19) {
            String var23 = var18[var22];
            if (var1) {
               break;
            }

            var16.add(var23);
            var22++;
            if (!var1) {
               continue;
            }
         }

         var3.add("emoteWheel", var16);
         var3.addProperty("radioStation", Pink.m$0().radioStation);
         var3.addProperty("radioVolume", Pink.m$0().radioVolume);
         k(this.a, var3);
         break;
      }
   }

   JsonObject m$2(ModuleKey var1) {
      return k(this.modules, var1.label);
   }

   void m$d(JumpHeightFeature2 var1, JsonObject var2) throws IOException {
      JsonObject var4 = X(this.path);
      JsonObject var5 = k(var4, "modules");
      JsonObject var6 = k(var5, var1.id.label);

      for (String var10 : new String[]{"key", "list"}) {
         if (!var2.get(var10).equals(var1.saved.get(var10))) {
            var6.add(var10, var2.get(var10).deepCopy());
         }
      }

      if (var2.has("layout") && !var2.get("layout").equals(var1.saved.get("layout"))) {
         JsonObject var11 = k(var6, "layout");

         for (Entry var15 : var2.getAsJsonObject("layout").entrySet()) {
            var11.add((String)var15.getKey(), ((JsonElement)var15.getValue()).deepCopy());
         }

         var6.add("layout", var11);
      }

      JsonObject var12 = k(var6, "settings");

      for (Entry var16 : var2.getAsJsonObject("settings").entrySet()) {
         if (!((JsonElement)var16.getValue())
            .equals(var1.saved.getAsJsonObject("settings").get((String)var16.getKey()))) {
            var12.add((String)var16.getKey(), ((JsonElement)var16.getValue()).deepCopy());
         }
      }

      var6.add("settings", var12);
      var5.add(var1.id.label, var6);
      var4.add("modules", var5);
      k(this.path, var4);
      this.modules.add(var1.id.label, var6);
      var1.saved = var2;
   }

   void m$e(Map<ModuleKey, Boolean> var1) throws IOException {
      JsonObject var2 = X(this.path);
      JsonObject var3 = k(var2, "modules");
      var1.forEach((var1x, var2x) -> {
         JsonObject var3x = k(var3, var1x.label);
         var3x.addProperty("enabled", var2x);
         var3.add(var1x.label, var3x);
      });
      var2.add("modules", var3);
      k(this.path, var2);
      var1.keySet().forEach(var2x -> this.modules.add(var2x.label, var3.get(var2x.label)));
   }

   private static void k(Path var0, JsonObject var1) throws IOException {
      Files.createDirectories(var0.getParent());
      Path var2 = Files.createTempFile(var0.getParent(), ".visual-", ".tmp");

      try {
         Files.writeString(var2, new GsonBuilder().setPrettyPrinting().create().toJson((JsonElement)var1));

         try {
            Files.move(var2, var0, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var7) {
            Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(var2);
      }
   }

   static String m$c(JsonObject var0, String var1, String var2) {
      JsonElement var3 = var0.get(var1);
      return var3 != null && var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isString() ? var3.getAsString() : var2;
   }

   static boolean m$4(JsonObject var0, String var1, boolean var2) {
      JsonElement var3 = var0.get(var1);
      return var3 != null && var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isBoolean()
         ? var3.getAsBoolean()
         : var2;
   }

   static double m$6(JsonObject var0, String var1, double var2, double var4, double var6) {
      JsonElement var8 = var0.get(var1);
      if (var8 != null && var8.isJsonPrimitive() && var8.getAsJsonPrimitive().isNumber()) {
         double var9 = var8.getAsDouble();
         return Double.isFinite(var9) ? Math.clamp(var9, var4, var6) : var2;
      } else {
         return var2;
      }
   }

   private static JsonObject k(Path var0) throws IOException {
      JsonObject var2 = X(var0);
      JsonObject var3 = k(var2, "modules");
      JsonObject var4 = k(var3, "Speed");
      if (!var3.has("Movement Speed") && !var4.has("layout")) {
         JsonElement var5 = k(var4, "settings").get("Speed");
         if (var5 != null && var5.isJsonPrimitive() && var5.getAsJsonPrimitive().isNumber()) {
            var3.add("Movement Speed", var3.remove("Speed"));
            k(var0, var2);
         }
      }

      if (var3.has("FastUse") && var3.get("FastUse").isJsonObject()) {
         JsonObject var13 = var3.remove("FastUse").getAsJsonObject();
         JsonObject var6 = k(var3, "Fast Use");
         boolean var7 = m$4(var13, "enabled", false);
         boolean var8 = m$4(var6, "enabled", false);
         JsonObject var9 = k(var6, "settings");
         JsonObject var10 = k(var13, "settings");
         if (!var8 && var10.has("Items")) {
            var9.add("Items", var10.get("Items"));
         }

         if (var7 && !var8) {
            var9.addProperty("Cooldown", 0);
         }

         for (Entry var12 : var13.entrySet()) {
            if (!var6.has((String)var12.getKey())) {
               var6.add((String)var12.getKey(), (JsonElement)var12.getValue());
            }
         }

         if (var7 && !var8 && var13.has("key")) {
            var6.add("key", var13.get("key"));
         }

         var6.add("settings", var9);
         var6.addProperty("enabled", var8 || var7);
         var3.add("Fast Use", var6);
         k(var0, var2);
         return var2;
      } else {
         return var2;
      }
   }

   private static JsonObject X(Path var0) throws IOException {
      if (Files.notExists(var0)) {
         return new JsonObject();
      } else {
         try {
            JsonObject var2;
            try (BufferedReader var1 = Files.newBufferedReader(var0)) {
               var2 = JsonParser.parseReader(var1).getAsJsonObject();
            }

            return var2;
         } catch (RuntimeException var6) {
            throw new IOException("Unreadable config: " + var0.getFileName(), var6);
         }
      }
   }

   private static JsonObject k(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).isJsonObject() ? var0.getAsJsonObject(var1) : new JsonObject();
   }
}
