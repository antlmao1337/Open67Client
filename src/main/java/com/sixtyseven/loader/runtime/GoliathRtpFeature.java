package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.GoliathRtpContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.region.RegionHelper2;
import com.sixtyseven.ui.rtp.GoliathRtpScreen;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.text.Text;

final class GoliathRtpFeature extends Keybind {
   private Set<RegionHelper2.RegionData> h = Set.of();

   GoliathRtpFeature() {
      super(
         "Goliath RTP",
         ModuleCategory.UTILITY,
         "Pick destinations on the Goliath map and request a random teleport in their region."
      );
      this.m$2("Destination", "Open map", false, this::k);
   }

   private void k() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.isEnabled() && var1.player != null && var1.getNetworkHandler() != null) {
         ClientPlayNetworkHandler var2 = var1.getNetworkHandler();
         var1.setScreen(
            new GoliathRtpScreen(
               var1.currentScreen,
               this.h,
               var3 -> {
                  if (var3 != null
                     && !var3.isEmpty()
                     && this.isEnabled()
                     && var1.getNetworkHandler() == var2
                     && var1.player != null) {
                     this.h = Set.copyOf(var3);
                     GoliathRtpContract var5 = (GoliathRtpContract)SixtySevenClientMod.effect(ModuleKey.GOLIATH_RTP);
                     if (var5 != null) {
                        RegionHelper2.EnumLC[] var6 = RegionHelper2.EnumLC.values();
                        int[] var7 = new int[var6.length];
                        int[] var8 = new int[var6.length];

                        for (RegionHelper2.EnumLC var12 : var6) {
                           var8[var12.ordinal()] = var12.hasRtp() ? var12.size() : 0;
                           if (false) {
                              break;
                           }
                        }

                        for (RegionHelper2.RegionData var15 : var3) {
                           var7[var15.region().ordinal()]++;
                           if (false) {
                              break;
                           }
                        }

                        int var14 = var5.best(-1, var7, var8);
                        if (var14 >= 0) {
                           var2.sendChatCommand("rtp " + var6[var14].rtp);
                        } else {
                           var1.player.sendMessage(Text.literal("The selected region has no /rtp destination."), false);
                        }
                     }
                  }
               }
            )
         );
      }
   }
}
