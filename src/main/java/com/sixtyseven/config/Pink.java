package com.sixtyseven.config;

import java.util.HashMap;
import java.util.Map;

public final class Pink {
   private static Runnable preferenceWriter = () -> {};
   private static Runnable dirtyListener = () -> {};
   private static Pink instance = new Pink();
   public String accent = "PINK";
   public boolean customAccent = false;
   public int customAccentColor = -40008;
   public String font = "XUONG";
   public String guiStyle = "PANEL";
   public float uiScale = 1.0F;
   public float panelOpacity = 0.95F;
   public boolean blur = true;
   public int blurStrength = 7;
   public float dim = 0.4F;
   public boolean filmGrain = true;
   public int lookVersion = 0;
   public String menuKey = "key.keyboard.right.shift";
   public boolean rememberTab = true;
   public boolean tooltips = true;
   public boolean pauseSingleplayer = false;
   public boolean toggleNotifications = true;
   public boolean animations = true;
   public float animationSpeed = 1.0F;
   public boolean sounds = true;
   public float volume = 0.8F;
   public boolean hoverSounds = true;
   public boolean typingSounds = true;
   public String[] emoteWheel = new String[]{
      "TAKE_THE_L",
      "HOPPIN_DIH",
      "WIZOX_BAN",
      "FAREX_PEARL",
      "TWERKING",
      "JERKING_OFF",
      "ORANGE_JUSTICE",
      "PASSINHO",
      "LUSH_LIFE",
      "WHOLESOME_MOMENT"
   };
   public boolean emoteThirdPerson = true;
   public String emoteKey = "key.keyboard.b";
   public int emoteMusicVolume = 75;
   public float hudScale = 1.0F;
   public boolean hudBackgrounds = true;
   public boolean friendMiddleClick = true;
   public boolean friendProtect = false;
   public boolean friendHighlight = true;
   public int friendColor = -9583725;
   public boolean anticheatAlerts = false;
   public String anticheatStyle = "Dance";
   public boolean anticheatSound = true;
   public String anticheatSoundName = "Alarm";
   public String anticheatKey = "key.keyboard.y";
   public int anticheatSeconds = 20;
   public boolean anticheatChat = true;
   public boolean anticheatOnlyDonut = true;
   public boolean anticheatOldNumbers = false;
   public String radioStation = "";
   public float radioVolume = 0.6F;
   public String wardrobeSkin = "";
   public boolean wardrobeShow = true;
   public String lastTab = "modules";
   public String settingsSection = "appearance";
   public String activeConfig = "Default";
   public boolean autoSave = true;
   public Map<String, Pink.NestedLA> panels = new HashMap<>();

   public static void m$2(Runnable var0, Runnable var1) {
      preferenceWriter = var0;
      dirtyListener = var1;
   }

   public static void m$4() {
      preferenceWriter.run();
   }

   public static void m$1() {
      dirtyListener.run();
   }

   public static Pink m$0() {
      return instance;
   }

   static void m$5(Pink var0) {
      instance = var0;
   }

   public Pink.NestedLA m$3(String var1) {
      return this.panels.computeIfAbsent(var1, var0 -> new Pink.NestedLA());
   }

   public static final class NestedLA {
      public float x = Float.NaN;
      public float y = Float.NaN;
      public boolean collapsed;
   }
}
