package com.sixtyseven.legacy.module.impl;

import com.sixtyseven.legacy.module.Keybind;
import com.sixtyseven.legacy.module.LegacyCategory;
import com.sixtyseven.legacy.setting.SettingHelper;
import com.sixtyseven.legacy.setting.SettingHelper7;
import com.sixtyseven.legacy.setting.SettingHelper8;

public class PlayerESPModule extends Keybind {
   public final SettingHelper7 style = this.m$5(
      new SettingHelper7("Style", "Highlight style", "Outline", "Box", "Outline", "Glow")
   );
   public final SettingHelper color = this.m$5(
      new SettingHelper("Color", "Highlight color; follows the theme until edited", -49508).m$1e()
   );
   public final SettingHelper8 tracers = this.m$5(
      new SettingHelper8("Tracers", "Thin lines from the crosshair to nearby players", false)
   );

   public PlayerESPModule() {
      super("PlayerESP", "Highlights players through walls", LegacyCategory.RENDER);
   }
}
