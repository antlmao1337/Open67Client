package com.sixtyseven.legacy.mixin;

import com.sixtyseven.legacy.module.impl.FreecamModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {
   @Inject(method = "tickMovement", at = @At("HEAD"))
   private void h0(CallbackInfo var1) {
      this.sixsevenclient$reapply();
   }

   @Inject(method = "sendMovementPackets", at = @At("HEAD"))
   private void h1(CallbackInfo var1) {
      this.sixsevenclient$reapply();
   }

   private void sixsevenclient$reapply() {
      ClientPlayerEntity var1 = (ClientPlayerEntity)(Object)this;
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player == var1) {
         FreecamModule var3 = FreecamModule.m$25();
         if (var3 != null && var3.m$32()) {
            FreecamModule.m$58(var2);
         }
      }
   }
}
