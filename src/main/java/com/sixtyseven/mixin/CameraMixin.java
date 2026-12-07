package com.sixtyseven.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.sixtyseven.module.impl.FreelookModule;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(Camera.class)
public abstract class CameraMixin {
   @ModifyArgs(
      method = "update",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setRotation(FF)V")
   )
   private void h0(Args var1) {
      FreelookModule var2 = FreelookModule.m$25();
      if (var2 != null && var2.m$4n()) {
         float var3 = var1.<Float>get(0);
         float var4 = var1.<Float>get(1);
         var1.set(0, var2.m$v(var3));
         var1.set(1, var2.m$u(var4));
      }
   }

   @WrapOperation(
      method = "update",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;clipToSpace(F)F")
   )
   private float sixtyseven$freelookDistance(Camera var1, float var2, Operation<Float> var3) {
      FreelookModule var4 = FreelookModule.m$25();
      if (var4 != null && var4.m$4n()) {
         float var5 = var4.m$r(var2);
         float var6;
         if (var4.m$15()) {
            var6 = var4.active() ? var5 : var4.m$5i(var5, (Float)var3.call(var1, var2));
         } else {
            var6 = (Float)var3.call(var1, var4.m$5i(var5, var2));
         }

         var4.m$s(var6, var2);
         return var6;
      } else {
         return (Float)var3.call(var1, var2);
      }
   }
}
