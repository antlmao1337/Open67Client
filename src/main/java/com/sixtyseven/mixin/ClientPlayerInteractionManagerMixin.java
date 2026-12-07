package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.AntiGhostBlockModule;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerMixin {
   @Shadow
   private int blockBreakingCooldown;

   @Shadow
   public abstract void cancelBlockBreaking();

   @Inject(method = "breakBlock", at = @At("HEAD"), cancellable = true)
   private void h0(BlockPos var1, CallbackInfoReturnable<Boolean> var2) {
      if (AntiGhostBlockModule.m$2v(var1)) {
         var2.setReturnValue(false);
      }
   }

   @Inject(method = "attackBlock", at = @At("HEAD"), cancellable = true)
   private void h1(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      if (AntiGhostBlockModule.m$72(var1)) {
         this.cancelBlockBreaking();
         var3.setReturnValue(false);
      }
   }

   @Inject(method = "updateBlockBreakingProgress", at = @At("HEAD"), cancellable = true, order = 1100)
   private void h2(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      if (AntiGhostBlockModule.m$72(var1)) {
         if (this.blockBreakingCooldown > 0) {
            this.blockBreakingCooldown--;
         }

         this.cancelBlockBreaking();
         var3.setReturnValue(false);
      }
   }
}
