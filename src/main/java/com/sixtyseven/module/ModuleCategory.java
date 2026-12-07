package com.sixtyseven.module;

public enum ModuleCategory {
   COMBAT("Combat", 58036),
   MOVEMENT("Movement", 58297),
   VISUAL("Visual", 57530),
   PLAYER("Player", 57759),
   WORLD("World", 57576),
   UTILITY("Utility", 58012),
   ANTI_CHEAT_OFF("Anti-Cheat Off", 57855),
   HUD("HUD", 57793);

   public final String label;
   public final int icon;

   private ModuleCategory(String var3, int var4) {
      this.label = var3;
      this.icon = var4;
   }
}
