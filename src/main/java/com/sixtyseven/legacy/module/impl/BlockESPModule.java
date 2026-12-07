package com.sixtyseven.legacy.module.impl;

import com.sixtyseven.legacy.module.Keybind;
import com.sixtyseven.legacy.module.LegacyCategory;
import com.sixtyseven.legacy.render.Full2;
import com.sixtyseven.legacy.setting.SettingHelper3;
import com.sixtyseven.legacy.setting.SettingHelper4;
import com.sixtyseven.legacy.setting.SettingHelper7;
import com.sixtyseven.legacy.setting.SettingHelper8;

public class BlockESPModule extends Keybind {
   public final SettingHelper4 targets = this.m$5(new SettingHelper4("Target Blocks", "Pick which blocks to highlight"));
   public final SettingHelper7 mode = this.m$5(
      new SettingHelper7("Mode", "Zerio box style", "Outline", "Outline", "Full")
   );
   public final SettingHelper8 tracers = this.m$5(
      new SettingHelper8("Tracers", "Zerio screen-space tracers to nearby blocks", false)
   );
   public final SettingHelper3 highlightAlpha = this.m$5(
      new SettingHelper3("Highlight Alpha", "Box opacity", 255.0, 0.0, 255.0, 5.0)
   );
   public final SettingHelper3 rangeExtraChunks = this.m$5(
      new SettingHelper3("Range Extra Chunks", "Extra scan radius beyond render distance", 1.0, 0.0, 4.0, 1.0)
   );
   public final SettingHelper3 maxYLevel = this.m$5(
      new SettingHelper3("Max Y Level", "Only scan blocks at or below this Y level", 319.0, -64.0, 319.0, 1.0)
   );

   public BlockESPModule() {
      super("BlockESP", "Highlights chosen blocks through walls", LegacyCategory.RENDER);
      this.targets.m$14();
   }

   @Override
   public void m$4f() {
      Full2.m$1(this);
   }

   @Override
   protected void m$41() {
      Full2.clear();
   }
}
