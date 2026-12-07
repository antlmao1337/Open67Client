package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.RelogMethodContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper6;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.world.ClientWorld;

final class RelogMethodFeature extends Keybind {
   private final SettingHelper6 h = this.key("Reconnect", InputUtil.UNKNOWN_KEY).local();

   RelogMethodFeature() {
      super(
         "Relog Method", ModuleCategory.UTILITY, "Manually reconnect to the current multiplayer server with one key."
      );
   }

   @Override
   public void m$46(Key var1) {
      if (var1.equals(this.h.get())) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         ServerInfo var3 = var2.getCurrentServerEntry();
         RelogMethodContract var4 = (RelogMethodContract)SixtySevenClientMod.effect(ModuleKey.RELOG_METHOD);
         if (var4 != null
            && var3 != null
            && var4.available(
               var2.player != null && var2.currentScreen == null, var2.isIntegratedServerRunning(), var3.address
            )) {
            MultiplayerScreen var5 = new MultiplayerScreen(new TitleScreen());
            ServerAddress var6 = ServerAddress.parse(var3.address);
            var2.disconnect(ClientWorld.QUITTING_MULTIPLAYER_TEXT);
            ConnectScreen.connect(var5, var2, var6, var3, false, null);
         }
      }
   }
}
