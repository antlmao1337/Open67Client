package com.sixtyseven.loader.mixin;

import com.sixtyseven.legacy.module.impl.FreecamModule;
import com.sixtyseven.loader.runtime.RuntimeHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public abstract class MouseMixin {
   @Shadow
   private double cursorDeltaX;
   @Shadow
   private double cursorDeltaY;

   @Inject(method = "updateMouse", at = @At("HEAD"), cancellable = true)
   private void h0(double var1, CallbackInfo var3) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      if (var4.currentScreen == null) {
         FreecamModule var5 = FreecamModule.m$25();
         if (var5 != null && var5.m$32()) {
            double var10 = var4.options.getMouseSensitivity().getValue() * 0.6 + 0.2;
            double var8 = var10 * var10 * var10 * 8.0 * var5.m$2i();
            var5.m$5x(
               var5.m$28() + (float)(this.cursorDeltaX * var8 * 0.15),
               var5.m$27() + (float)(this.cursorDeltaY * var8 * 0.15)
            );
            this.cursorDeltaX = this.cursorDeltaY = 0.0;
            var3.cancel();
         } else {
            double[] var6 = RuntimeHelper.m$1(var1, this.cursorDeltaX, this.cursorDeltaY);
            if (var6 != null) {
               this.cursorDeltaX = this.cursorDeltaX + var6[0];
               this.cursorDeltaY = this.cursorDeltaY + var6[1];
            }
         }
      }
   }

   @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
   private void h1(long var1, double var3, double var5, CallbackInfo var7) {
      MinecraftClient var8 = MinecraftClient.getInstance();
      if (var8.getWindow().getHandle() == var1 && var8.currentScreen == null) {
         FreecamModule var9 = FreecamModule.m$25();
         if (var9 != null && var9.m$4b(var5)) {
            var7.cancel();
         }
      }
   }
}
