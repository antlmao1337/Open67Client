package com.sixtyseven.mixin;

import com.sixtyseven.fakeloot.FakelootHelper2;
import com.sixtyseven.module.impl.GambleRiggerModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin3 {
   @Shadow
   private int itemUseCooldown;

   @Inject(method = "doItemUse", at = @At("HEAD"), cancellable = true)
   private void h0(CallbackInfo var1) {
      GambleRiggerModule var2 = GambleRiggerModule.m$1f();
      if (var2 != null && var2.m$5v().use()) {
         this.itemUseCooldown = 4;
         var1.cancel();
      }
   }

   @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
   private void h1(Screen var1, CallbackInfo var2) {
      GambleRiggerModule var3 = GambleRiggerModule.m$1f();
      if (var1 instanceof InventoryScreen && var3 != null && var3.m$5v().m$c()) {
         ((MinecraftClient)(Object)this).setScreen(new FakelootHelper2(var3.m$5v(), null));
         var2.cancel();
      }
   }
}
