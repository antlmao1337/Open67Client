package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.AnchorMacroFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(KeyBinding.class)
public abstract class KeyBindingMixin {
   @Unique
   private int sixsevenclient$anchorPresses;

   @Inject(method = "setPressed", at = @At("HEAD"))
   private void h0(boolean var1, CallbackInfo var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var1 && var3.options != null && (Object)this == var3.options.useKey && !var3.options.useKey.isPressed()) {
         this.sixsevenclient$anchorPresses++;
      }
   }

   @Inject(method = "reset", at = @At("HEAD"))
   private void h1(CallbackInfo var1) {
      this.sixsevenclient$anchorPresses = 0;
   }

   @Inject(method = "wasPressed", at = @At("RETURN"))
   private void h2(CallbackInfoReturnable<Boolean> var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var1.getReturnValueZ()
         && var2.options != null
         && (Object)this == var2.options.useKey
         && this.sixsevenclient$anchorPresses != 0) {
         this.sixsevenclient$anchorPresses--;
         AnchorMacroFeature var3 = AnchorMacroFeature.instance;
         if (var3 != null) {
            var3.m$4g();
         }
      }
   }
}
