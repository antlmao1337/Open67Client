package com.sixtyseven.legacy.mixin;

import com.sixtyseven.legacy.module.impl.FreecamModule;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraMixin {
   @Shadow
   protected abstract void setPos(Vec3d var1);

   @Shadow
   protected abstract void setRotation(float var1, float var2);

   @Inject(method = "update", at = @At("TAIL"))
   private void h0(World var1, Entity var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      FreecamModule var7 = FreecamModule.m$25();
      if (var7 != null && var7.m$32()) {
         this.setRotation(var7.m$2e(var5), var7.m$2a(var5));
         this.setPos(var7.m$2b(var5));
      }
   }
}
