package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.ToggleSprintContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import net.minecraft.client.MinecraftClient;

public abstract class ToggleSprintModule extends Keybind {
   public final SettingHelper8 mode = this.m$3p("Mode", "Toggle", "Toggle", "Always");
   public final SettingHelper7 showStatus = this.m$o("Show status", true);
   public final SettingHelper5 statusText = this.text("Status text", "Sprinting (toggled)", "Shown in the module list");

   protected abstract ToggleSprintContract m$1s();

   protected ToggleSprintModule() {
      super("Toggle Sprint", ModuleCategory.MOVEMENT, "Sprint without holding the sprint key.", true, m$3d(86));
   }

   @Override
   public void m$4f() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      ToggleSprintContract var2 = this.m$1s();
      if (var2 != null && var2.hold(var1.player != null, var1.currentScreen != null)) {
         var1.options.sprintKey.setPressed(true);
      }
   }

   @Override
   protected void m$41() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.options != null) {
         var1.options.sprintKey.setPressed(false);
      }
   }

   @Override
   public String m$31() {
      return this.mode.get();
   }
}
