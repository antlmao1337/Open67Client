package com.sixtyseven.legacy.module;

public enum LegacyCategory {
   COMBAT("Combat", "combat"),
   MISC("Misc", "misc"),
   RENDER("Render", "render"),
   VISUALS("Visuals", "visuals"),
   CLIENT("Client", "client");

   private final String b;
   private final String X;

   private LegacyCategory(String var3, String var4) {
      this.b = var3;
      this.X = var4;
   }

   public String getDisplayName() {
      return this.b;
   }

   public String getIconId() {
      return this.X;
   }
}
