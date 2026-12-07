package com.sixtyseven.loader.runtime;

import com.mojang.brigadier.tree.RootCommandNode;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.AntiVanishContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.ui.components.ComponentsHelper5;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;

final class AntiVanishFeature extends Keybind {
   private ClientPlayNetworkHandler n;
   private int K;
   private String h = "";

   AntiVanishFeature() {
      super(
         "Anti Vanish",
         ModuleCategory.UTILITY,
         "Enabling requests the SuperVanish staff list in game chat. Requires sv.list. Use Request list to refresh."
      );
      this.m$2("Vanish list", "Request list", false, () -> this.k(true));
   }

   @Override
   protected void m$42() {
      this.n = null;
      this.K = 0;
      if (MinecraftClient.getInstance().player == null) {
         this.k("Join a server to request its staff list.");
      }
   }

   @Override
   protected void m$41() {
      this.n = null;
      this.K = 0;
      this.h = "";
   }

   @Override
   public String m$31() {
      return this.h;
   }

   @Override
   public void m$4f() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      ClientPlayNetworkHandler var2 = var1.getNetworkHandler();
      if (var2 == null || var1.player == null) {
         this.n = null;
         this.K = 0;
      } else if (var2 != this.n) {
         RootCommandNode var3 = var2.getCommandDispatcher().getRoot();
         if (var3.getChild("supervanish:sv") != null || var3.getChild("sv") != null || ++this.K >= 60) {
            this.k(false);
         }
      }
   }

   private void k(String var1) {
      this.h = var1;
      ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.INFO, 57530, "Vanish list", var1);
   }

   private void k(boolean var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      ClientPlayNetworkHandler var4 = var3.getNetworkHandler();
      if (var3.player != null && var4 != null) {
         if (SixtySevenClientMod.effect(ModuleKey.ANTI_VANISH) instanceof AntiVanishContract var5) {
            this.n = var4;
            this.K = 0;
            RootCommandNode var8 = var4.getCommandDispatcher().getRoot();
            String var7 = var5.command(var8.getChild("supervanish:sv") != null, var8.getChild("sv") != null);
            if (var7.isEmpty()) {
               this.k("Server has not offered the SuperVanish command.");
            } else {
               if (var1 && var3.currentScreen instanceof ChatFeature) {
                  var3.setScreen(new ChatScreen("", false));
               }

               var4.sendChatCommand(var7);
               this.k(var1 ? "List requested in game chat." : "List requested. See game chat for the reply.");
            }
         } else {
            this.k("Enable Anti Vanish to request the list.");
         }
      } else {
         this.k("Join a server to request its staff list.");
      }
   }
}
