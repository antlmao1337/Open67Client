package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.AnchorMacroFeature;
import com.sixtyseven.loader.runtime.DoubleAnchorFeature;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin2 {
   @Inject(method = "doItemUse", at = @At("HEAD"), cancellable = true)
   private void h0(CallbackInfo var1) {
      AnchorMacroFeature var2 = AnchorMacroFeature.instance;
      DoubleAnchorFeature var3 = DoubleAnchorFeature.instance;
      if (var3 != null && var3.m$6b() || var2 != null && var2.m$2p()) {
         var1.cancel();
      }
   }
}
