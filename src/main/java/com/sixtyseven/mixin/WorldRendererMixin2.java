package com.sixtyseven.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.sixtyseven.module.impl.FreelookModule;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = WorldRenderer.class, priority = 1001)
public abstract class WorldRendererMixin2 {
   @Unique
   private boolean sixtyseven$freelookUnculled;

   @Shadow
   public abstract void scheduleTerrainUpdate();

   @Inject(method = "updateCamera", at = @At("HEAD"))
   private void h0(Camera var1, Frustum var2, boolean var3, CallbackInfo var4) {
      boolean var5 = FreelookModule.m$6v(var1);
      if (var5 != this.sixtyseven$freelookUnculled) {
         this.sixtyseven$freelookUnculled = var5;
         this.scheduleTerrainUpdate();
      }
   }

   @ModifyExpressionValue(
      method = "updateCamera",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/MinecraftClient;chunkCullingEnabled:Z"),
      require = 0
   )
   private boolean sixtyseven$freelookTerrain(boolean var1, Camera var2) {
      return var1 && !FreelookModule.m$6v(var2);
   }
}
