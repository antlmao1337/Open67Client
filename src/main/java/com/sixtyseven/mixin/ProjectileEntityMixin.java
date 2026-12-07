package com.sixtyseven.mixin;

import com.sixtyseven.playtime.PlaytimeHelper;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ProjectileEntity.class)
public abstract class ProjectileEntityMixin {
   @Inject(method = "onSpawnPacket", at = @At("TAIL"))
   private void h0(EntitySpawnS2CPacket var1, CallbackInfo var2) {
      if ((Object)this instanceof EnderPearlEntity var3) {
         PlaytimeHelper.m$2(var3, var1.getEntityData());
      }
   }
}
