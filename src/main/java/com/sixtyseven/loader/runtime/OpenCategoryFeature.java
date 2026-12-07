package com.sixtyseven.loader.runtime;

import com.sixtyseven.config.Pink;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper2;
import com.sixtyseven.ui.clickgui.BackToModules;
import com.sixtyseven.ui.clickgui.ResetArrangementScreen;
import com.sixtyseven.ui.clickgui.pages.PanelOpacity;
import com.sixtyseven.ui.settings.SettingsHelper3;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.option.KeyBinding;

final class OpenCategoryFeature extends PanelOpacity<ChatFeature> {
   OpenCategoryFeature(ChatFeature var1) {
      super(
         var1,
         List.of(
            PanelOpacity.EnumLB.APPEARANCE,
            PanelOpacity.EnumLB.INTERFACE,
            PanelOpacity.EnumLB.MOTION,
            PanelOpacity.EnumLB.SOUND,
            PanelOpacity.EnumLB.ALERTS,
            PanelOpacity.EnumLB.ABOUT
         )
      );
   }

   @Override
   protected void m$y(boolean var1) {
      this.screen.setDropdown(var1);
   }

   @Override
   protected void m$c(Pink var1) {
      super.m$c(var1);
      SettingHelper2 var2 = new SettingHelper2(
         "",
         "Open category",
         false,
         () -> {
            this.screen.openAntiCheat();
            this.screen.selectTab(BackToModules.EnumLB.MODULES);
            ModuleCategory var2x = ModuleCategory.ANTI_CHEAT_OFF;
            if (this.screen.menuStyle() == ResetArrangementScreen.EnumLA.DROPDOWN) {
               this.screen
                  .panels()
                  .stream()
                  .filter(var1x -> var1x.category == var2x)
                  .findFirst()
                  .ifPresent(var0 -> var0.m$b(false));
            } else {
               this.screen.modulesView().m$j(var2x);
            }
         }
      );
      this.rows
         .add(
            new PanelOpacity.TitleData(
               "Anti-Cheat Off", "Browse the modules in this category.", new SettingsHelper3(var2, this.screen), 230.0F
            )
         );
   }

   @Override
   protected void m$0(Pink var1) {
      this.rows
         .add(
            new PanelOpacity.TitleData(
               "Anti-cheat status",
               "Notify when your server announces that its anti-cheat is off or back on.",
               this.m$14(var1.anticheatAlerts, var1x -> {
                  var1.anticheatAlerts = var1x;
                  AntiCheatIsOnFeature.m$1();
               }),
               230.0F
            )
         );
      this.rows
         .add(
            new PanelOpacity.TitleData(
               "Chat message",
               "Also show action-bar announcements in Minecraft chat.",
               this.m$14(var1.anticheatChat, var1x -> var1.anticheatChat = var1x),
               230.0F
            )
         );
      this.rows
         .add(
            new PanelOpacity.TitleData(
               "Alert sound",
               "Play a sound when the server reports a status change.",
               this.m$14(var1.anticheatSound, var1x -> var1.anticheatSound = var1x),
               230.0F
            )
         );
   }

   @Override
   protected void m$v() {
      this.screen.resetPanelLayout();
   }

   @Override
   protected KeyBinding menuKey() {
      return SixtySevenClientMod.menuKey();
   }

   @Override
   protected String m$p() {
      return "Made by antlmao1337 · GPLv3";
   }

   @Override
   protected String version() {
      return FabricLoader.getInstance()
         .getModContainer("sixtyseven_loader")
         .orElseThrow()
         .getMetadata()
         .getVersion()
         .getFriendlyString();
   }

   @Override
   protected void m$b(Pink var1) {
      super.m$b(var1);
      this.rows
         .add(
            new PanelOpacity.TitleData(
               "HUD scale",
               "Size of the on-screen readouts",
               this.slider(
                  "",
                  Math.round(var1.hudScale * 100.0F),
                  50.0,
                  200.0,
                  5.0,
                  "%",
                  var1x -> var1.hudScale = (float)(var1x / 100.0)
               ),
               230.0F
            )
         );
      this.rows
         .add(
            new PanelOpacity.TitleData(
               "HUD backgrounds",
               "Draw the background of enabled readouts",
               this.m$14(var1.hudBackgrounds, var1x -> var1.hudBackgrounds = var1x),
               230.0F
            )
         );
   }
}
