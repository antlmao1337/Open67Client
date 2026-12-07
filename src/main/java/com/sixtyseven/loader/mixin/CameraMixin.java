package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.FakeLootDropFeature;
import com.sixtyseven.loader.runtime.LocalEquipmentRemovedFeature;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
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
      FakeLootDropFeature var7 = FakeLootDropFeature.m$25();
      if (var7 != null && var7.preview.m$5()) {
         LocalEquipmentRemovedFeature var8 = var7.preview;
         Vec3d var9 = var8.m$6(var5).add(0.0, 1.2, 0.0);
         if (var3) {
            Vec3d var10 = var9.add(Vec3d.fromPolar(var8.pitch(), var8.yaw()).multiply(var4 ? 4.0 : -4.0));
            BlockHitResult var11 = var1.raycast(
               new RaycastContext(var9, var10, ShapeType.VISUAL, FluidHandling.NONE, var2)
            );
            var9 = var9.lerp(var11.getPos(), 0.95);
         }

         this.setRotation(var8.yaw() + (var3 && var4 ? 180 : 0), var3 && var4 ? -var8.pitch() : var8.pitch());
         this.setPos(var9);
      }
   }
}
