package com.sixtyseven.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.sixtyseven.module.impl.NameProtectModule;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerListHud.class)
public abstract class PlayerListHudMixin2 {
   @ModifyReturnValue(method = "getPlayerName", at = @At("RETURN"))
   private Text sixtyseven$protectTabName(Text var1, PlayerListEntry var2) {
      NameProtectModule var3 = NameProtectModule.active();
      return var3 == null ? var1 : var3.m$z(var1);
   }
}
