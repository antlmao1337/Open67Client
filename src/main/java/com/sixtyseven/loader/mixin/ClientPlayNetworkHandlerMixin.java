package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.MediaBaseFinderFeature;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
abstract class ClientPlayNetworkHandlerMixin {
   @Inject(method = "onPlayerList", at = @At("TAIL"))
   private void h0(PlayerListS2CPacket var1, CallbackInfo var2) {
      MediaBaseFinderFeature.m$5l((ClientPlayNetworkHandler)(Object)this, var1);
   }
}
