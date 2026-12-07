package com.sixtyseven.loader.mixin;

import com.sixtyseven.social.Singleplayer;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerListHud.class)
abstract class PlayerListHudMixin {
   @Inject(method = "getPlayerName", at = @At("RETURN"), cancellable = true)
   private void h0(PlayerListEntry var1, CallbackInfoReturnable<Text> var2) {
      var2.setReturnValue(Singleplayer.highlight(var1.getProfile(), (Text)var2.getReturnValue()));
   }
}
