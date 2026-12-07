package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.SixtySevenClientMod;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.OverlayMessageS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
abstract class ClientPlayNetworkHandlerMixin2 {
   @Inject(method = "onOverlayMessage", at = @At("TAIL"))
   private void h0(OverlayMessageS2CPacket var1, CallbackInfo var2) {
      SixtySevenClientMod.serverNotice(var1.text(), true);
   }
}
