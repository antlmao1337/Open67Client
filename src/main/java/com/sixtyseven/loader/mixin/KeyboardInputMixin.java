package com.sixtyseven.loader.mixin;

import com.sixtyseven.legacy.module.impl.FreecamModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public class KeyboardInputMixin {
   @Inject(method = "tick", at = @At("TAIL"))
   private void h0(CallbackInfo var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.player.input == (Object)this) {
         FreecamModule var3 = FreecamModule.m$25();
         if (var3 != null && var3.m$32()) {
            FreecamModule.m$58(var2);
         }
      }
   }
}
