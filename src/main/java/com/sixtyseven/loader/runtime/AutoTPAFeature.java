package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.AutoTpaContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

final class AutoTPAFeature extends Keybind {
   private final SettingHelper8 n = this.m$3p("Mode", "TPA", "TPA", "TPAHere");
   private final SettingHelper5 K = this.text("Target", "", "Player name");
   private final SettingHelper7 h = this.m$o("Notify", false);

   AutoTPAFeature() {
      super("AutoTPA", ModuleCategory.UTILITY, "Send a single teleport request to your selected player.");
      this.m$2("Request", "Send request", false, this::k);
   }

   private void k() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && SixtySevenClientMod.effect(ModuleKey.AUTO_TPA) instanceof AutoTpaContract var3) {
         String var5 = var3.command(this.n.is("TPAHere"), this.K.get().trim());
         if (var5.isEmpty()) {
            var2.player.sendMessage(Text.literal("Enter a Minecraft username."), true);
         } else {
            var2.player.networkHandler.sendChatCommand(var5);
            if (this.h.on()) {
               var2.player.sendMessage(Text.literal("/" + var5), true);
            }
         }
      }
   }
}
