package com.sixtyseven.module;

import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;

public class CustomFov extends Keybind {
   public final SettingHelper4 fov = this.number("FOV", 95.0, 30.0, 140.0, 1.0, "°").m$5("Target field of view");
   public final SettingHelper7 smooth = this.m$o("Smooth", true).m$5("Ease FOV changes in and out");
   public final SettingHelper7 noSprintZoom = this.m$o("No sprint zoom", true)
      .m$5("Cancel the vanilla sprint and speed FOV punch");
   public final SettingHelper7 speedFov = this.m$o("Speed FOV", false).m$5("Widen the view with your movement speed");
   public final SettingHelper4 speedStrength = this.number("Speed strength", 12.0, 0.0, 30.0, 1.0, "°")
      .m$5("Extra degrees at full sprint")
      .m$r(this.speedFov::on);

   public CustomFov() {
      super("Custom FOV", ModuleCategory.VISUAL, "Overrides the field of view, with smooth transitions.");
      boolean var1 = false;
      if (var1) {
         int var2 = 0;
         Keybind.r = ++var2;
      }
   }
}
