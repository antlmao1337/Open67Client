package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.ChatMacroContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.module.setting.SettingHelper6;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;

public abstract class ChatMacroModule extends Keybind {
   private static final int K = 3;
   public final SettingHelper8 slot;
   public final SettingHelper7 sendInstantly;
   private final SettingHelper5[] n = new SettingHelper5[3];
   private final SettingHelper6[] h = new SettingHelper6[3];

   protected abstract ChatMacroContract m$1s();

   protected ChatMacroModule() {
      super("Chat Macro", ModuleCategory.UTILITY, "Bindable chat messages and commands.");
      this.slot = this.m$3p("Slot", "1", "1", "2", "3").m$5("Macro slot to edit");
      this.sendInstantly = this.m$o("Send instantly", true).m$5("Skip the chat preview and send immediately");
      int var2 = 0;

      while (var2 < 3) {
         String var3 = Integer.toString(var2 + 1);
         this.n[var2] = this.add(new SettingHelper5("Message " + var3, "", "/say hi", 256))
            .m$5("Message or /command for slot " + var3)
            .m$r(() -> this.slot.is(var3));
         this.h[var2] = this.key("Key " + var3, InputUtil.UNKNOWN_KEY)
            .m$5("Key that runs slot " + var3)
            .m$r(() -> this.slot.is(var3));
         var2++;
         if (false) {
            break;
         }
      }
   }

   @Override
   public void m$46(Key var1) {
      for (int var3 = 0; var3 < 3; var3++) {
         if (this.h[var3].m$1() && var1.equals(this.h[var3].get())) {
            this.k(this.n[var3].get());
         }
      }
   }

   private void k(String var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      ChatMacroContract var4 = this.m$1s();
      if (var3.player != null && var4 != null) {
         switch (var4.action(var1, this.sendInstantly.on())) {
            case IGNORE:
            default:
               break;
            case PREVIEW:
               var3.setScreen(new ChatScreen(var1, false));
               break;
            case COMMAND:
               var3.player.networkHandler.sendChatCommand(var1.substring(1));
               break;
            case CHAT:
               var3.player.networkHandler.sendChatMessage(var1);
         }
      }
   }
}
