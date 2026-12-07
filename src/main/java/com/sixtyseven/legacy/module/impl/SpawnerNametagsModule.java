package com.sixtyseven.legacy.module.impl;

import com.sixtyseven.legacy.module.Keybind;
import com.sixtyseven.legacy.module.LegacyCategory;
import com.sixtyseven.legacy.render.RenderHelper9;
import com.sixtyseven.legacy.setting.SettingHelper3;
import com.sixtyseven.legacy.setting.SettingHelper8;
import net.minecraft.block.Blocks;

public class SpawnerNametagsModule extends Keybind {
   public final SettingHelper8 nametag = this.m$5(new SettingHelper8("Nametag", "Floating type + distance label", true));
   public final SettingHelper8 box = this.m$5(new SettingHelper8("Box", "Through-wall box on the spawner", true));
   public final SettingHelper8 rangeRing = this.m$5(
      new SettingHelper8("Range Ring", "Draw the 16-block activation ring", true)
   );
   public final SettingHelper8 distance = this.m$5(
      new SettingHelper8("Distance", "Append the distance in blocks", true)
   );
   public final SettingHelper3 opacity = this.m$5(
      new SettingHelper3("Opacity", "Nametag transparency", 100.0, 10.0, 100.0, 5.0, "%")
   );
   public final SettingHelper8 tracers = this.m$5(
      new SettingHelper8("Tracers", "Thin lines from the crosshair to nearby spawners", false)
   );
   public final RenderHelper9 scan = new RenderHelper9(var0 -> var0.isOf(Blocks.SPAWNER), 12, 8, 400, 96.0);

   public SpawnerNametagsModule() {
      super("SpawnerNametags", "Shows spawner type + activation range", LegacyCategory.RENDER);
   }

   @Override
   public void m$4f() {
      this.scan.m$1();
   }

   @Override
   protected void m$41() {
      this.scan.clear();
   }
}
