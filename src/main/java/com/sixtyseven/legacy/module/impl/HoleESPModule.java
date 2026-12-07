package com.sixtyseven.legacy.module.impl;

import com.sixtyseven.legacy.module.Keybind;
import com.sixtyseven.legacy.module.LegacyCategory;
import com.sixtyseven.legacy.render.Full;
import com.sixtyseven.legacy.setting.SettingHelper;
import com.sixtyseven.legacy.setting.SettingHelper3;
import com.sixtyseven.legacy.setting.SettingHelper7;
import com.sixtyseven.legacy.setting.SettingHelper8;

public class HoleESPModule extends Keybind {
   public final SettingHelper7 shape = this.m$5(
      new SettingHelper7("Shape", "Which shaft footprints to detect", "Both", "Both", "1x1", "1x3")
   );
   public final SettingHelper3 minimumDepth = this.m$5(
      new SettingHelper3("Minimum Depth", "Minimum number of dug-down levels", 3.0, 1.0, 64.0, 1.0, " levels")
   );
   public final SettingHelper3 range = this.m$5(
      new SettingHelper3("Range", "Horizontal distance to scan for dig-downs", 32.0, 8.0, 64.0, 4.0)
   );
   public final SettingHelper7 mode = this.m$5(
      new SettingHelper7("Mode", "Hollow outline or translucent box", "Full", "Outline", "Full")
   );
   public final SettingHelper color = this.m$5(new SettingHelper("Color", "Dig-down highlight color", -11937793));
   public final SettingHelper3 highlightAlpha = this.m$5(
      new SettingHelper3("Highlight Alpha", "Maximum opacity at the bottom", 150.0, 0.0, 255.0, 1.0)
   );
   public final SettingHelper8 animations = this.m$5(
      new SettingHelper8("Animations", "Smooth entrance, breathing glow and descending scan line", true)
   );
   public final SettingHelper8 tracers = this.m$5(
      new SettingHelper8("Tracers", "Thin lines from the crosshair to nearby dig-downs", false)
   );

   public HoleESPModule() {
      super("HoleESP", "Highlights 1x1 and 1x3 dig-down shafts", LegacyCategory.RENDER);
   }

   @Override
   protected void m$42() {
      Full.clear();
   }

   @Override
   public void m$4f() {
      Full.m$1(this);
   }

   @Override
   protected void m$41() {
      Full.clear();
   }
}
