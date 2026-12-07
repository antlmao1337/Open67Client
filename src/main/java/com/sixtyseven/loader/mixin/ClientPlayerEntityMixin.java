package com.sixtyseven.loader.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.sixtyseven.legacy.module.impl.HitBoxModule;
import com.sixtyseven.loader.runtime.RuntimeHelper;
import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {
   @WrapOperation(
      method = "getCrosshairTarget(Lnet/minecraft/entity/Entity;DDF)Lnet/minecraft/util/hit/HitResult;",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/entity/projectile/ProjectileUtil;raycast(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Box;Ljava/util/function/Predicate;D)Lnet/minecraft/util/hit/EntityHitResult;"
      )
   )
   private static EntityHitResult sixsevenclient$expandedSelection(
      Entity var0,
      Vec3d var1,
      Vec3d var2,
      Box var3,
      Predicate<Entity> var4,
      double var5,
      Operation<EntityHitResult> var7
   ) {
      EntityHitResult var8 = (EntityHitResult)var7.call(var0, var1, var2, var3, var4, var5);
      HitBoxModule var9 = RuntimeHelper.boxes;
      return var9 != null && RuntimeHelper.m$2() ? var9.m$1w(var8, var0, var1, var2, var3, var4, var5) : var8;
   }
}
