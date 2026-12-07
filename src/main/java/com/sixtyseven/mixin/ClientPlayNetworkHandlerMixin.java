package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.GambleRiggerModule;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin {
   @Inject(method = "onOpenScreen", at = @At("TAIL"))
   private void h0(OpenScreenS2CPacket var1, CallbackInfo var2) {
      GambleRiggerModule var3 = GambleRiggerModule.m$1f();
      if (var3 != null) {
         var3.m$5v().m$5(var1);
      }
   }

   @Inject(method = "onInventory", at = @At("TAIL"))
   private void h1(InventoryS2CPacket var1, CallbackInfo var2) {
      GambleRiggerModule var3 = GambleRiggerModule.m$1f();
      if (var3 != null) {
         var3.m$5v().m$4(var1);
      }
   }
}
