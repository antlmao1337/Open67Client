package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.AntiInstantBreakContract;
import com.sixtyseven.loader.mixin.ClientPlayerInteractionManagerMixin;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;

final class AntiInstantBreakFeature extends Keybind {
   private final SettingHelper4 h = this.number("Progress Cap", 0.72, 0.1, 0.95, 0.01, "");

   AntiInstantBreakFeature() {
      super(
         "Anti Instant Break",
         ModuleCategory.ANTI_CHEAT_OFF,
         "Limit local mining progress to prevent accidental breaks."
      );
   }

   @Override
   public void m$4f() {
      ClientPlayerInteractionManager var1 = MinecraftClient.getInstance().interactionManager;
      if (var1 != null && var1.isBreakingBlock()) {
         AntiInstantBreakContract var2 = (AntiInstantBreakContract)SixtySevenClientMod.effect(
            ModuleKey.ANTI_INSTANT_BREAK
         );
         if (var2 != null) {
            ClientPlayerInteractionManagerMixin var3 = (ClientPlayerInteractionManagerMixin)var1;
            float var4 = var3.sixtyseven$getProgress();
            if (var4 > this.h.m$7()) {
               var3.sixtyseven$setProgress(var2.limit(var4, this.h.m$7()));
            }
         }
      }
   }
}
