package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.FakeLootDropFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public class KeyboardInputMixin2 {
   @Inject(method = "tick", at = @At("TAIL"))
   private void h0(CallbackInfo var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.player.input == (Object)this) {
         FakeLootDropFeature var3 = FakeLootDropFeature.m$25();
         if (var3 != null && var2.isInSingleplayer()) {
            var3.preview.m$1();
         }
      }
   }
}
