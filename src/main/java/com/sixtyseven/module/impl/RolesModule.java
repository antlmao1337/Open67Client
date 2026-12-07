package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.RolesContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;

public abstract class RolesModule extends Keybind {
   private static final String[] c = new String[]{
      "Roles",
      "DonutSMP's staff and media icons before your name. Only you see them.",
      "Icons",
      "Staff star",
      "A green ★, as DonutSMP's staff wear it",
      "Media",
      "The pink camera with its plus",
      "Donut level",
      "None",
      "None",
      "++",
      "+++",
      "One, two or three light blue plusses",
      "Custom prefix",
      "&6[VIP]",
      "Any text before your name; &c, &6 … colour it",
      "Shown",
      "Worn by",
      "Only you",
      "Only you",
      "Everyone",
      "Only your name, or every player's",
      "Tab list",
      "The icons in the player list too",
      "Own nametag",
      "Your own vanilla nametag in third person (F5), so you see your icons",
      "Everyone"
   };
   public static final String NONE = RolesModule.c[9];
   public static final String YOU;
   public static final String EVERYONE;
   private static RolesModule h;
   public final SettingHelper7 staff;
   public final SettingHelper7 media;
   public final SettingHelper8 donut;
   public final SettingHelper5 prefix;
   public final SettingHelper8 wornBy;
   public final SettingHelper7 tabList;
   public final SettingHelper7 ownTag;

   public abstract RolesContract m$1s();

   protected RolesModule() {
      super("Roles", ModuleCategory.PLAYER, "DonutSMP's staff and media icons before your name. Only you see them.");
      this.m$2n("Icons");
      this.staff = this.m$o("Staff star", true).m$5("A green ★, as DonutSMP's staff wear it");
      this.media = this.m$o("Media", false).m$5("The pink camera with its plus");
      this.donut = this.m$3p("Donut level", "None", "None", "+", "++", "+++")
         .m$5("One, two or three light blue plusses");
      this.prefix = this.text("Custom prefix", "", "&6[VIP]").m$5("Any text before your name; &c, &6 … colour it");
      this.m$2n("Shown");
      this.wornBy = this.m$3p("Worn by", "Only you", "Only you", "Everyone").m$5("Only your name, or every player's");
      this.tabList = this.m$o("Tab list", true).m$5("The icons in the player list too");
      this.ownTag = this.m$o("Own nametag", true)
         .m$5("Your own vanilla nametag in third person (F5), so you see your icons");
      h = this;
   }

   public static RolesModule m$25() {
      return h;
   }

   public boolean everyone() {
      return this.wornBy.is("Everyone");
   }

   static {
      String[] var10000 = c;
      YOU = var10000[19];
      EVERYONE = var10000[26];
   }
}
