package com.sixtyseven.mixin;

import com.sixtyseven.render.shader.sky.SkyHelper10;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.world.ClientWorld;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {
   @Inject(method = "getFogColor", at = @At("RETURN"))
   private void h0(
      Camera var1, float var2, ClientWorld var3, int var4, float var5, CallbackInfoReturnable<Vector4f> var6
   ) {
      SkyHelper10.m$g((Vector4f)var6.getReturnValue(), var1);
   }
}
