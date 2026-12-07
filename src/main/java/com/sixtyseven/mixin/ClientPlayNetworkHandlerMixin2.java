package com.sixtyseven.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import com.sixtyseven.module.impl.CrystalPulseModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.particle.BlockParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.util.collection.WeightedPool;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin2 {
   @Inject(
      method = "onExplosion",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/world/ClientWorld;addParticleClient(Lnet/minecraft/particle/ParticleEffect;DDDDDD)V"
      )
   )
   private void h0(ExplosionS2CPacket var1, CallbackInfo var2, @Share("crystalClean") LocalBooleanRef var3) {
      CrystalPulseModule var4 = CrystalPulseModule.m$25();
      if (var4 != null && var4.isEnabled()) {
         MinecraftClient var5 = MinecraftClient.getInstance();
         boolean var6 = var4.m$43(var1.center());
         var3.set(var6 && var4.cleanExplosions.on() && var5.player != null && !var5.player.isSpectator());
      }
   }

   @WrapWithCondition(
      method = "onExplosion",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/world/ClientWorld;addParticleClient(Lnet/minecraft/particle/ParticleEffect;DDDDDD)V"
      )
   )
   private boolean sixtyseven$cleanCrystalCloud(
      ClientWorld var1,
      ParticleEffect var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      @Share("crystalClean") LocalBooleanRef var15
   ) {
      return !var15.get();
   }

   @WrapWithCondition(
      method = "onExplosion",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/world/ClientWorld;addBlockParticleEffects(Lnet/minecraft/util/math/Vec3d;FILnet/minecraft/util/collection/WeightedPool;)V"
      )
   )
   private boolean sixtyseven$cleanCrystalDebris(
      ClientWorld var1,
      Vec3d var2,
      float var3,
      int var4,
      WeightedPool<BlockParticleEffect> var5,
      @Share("crystalClean") LocalBooleanRef var6
   ) {
      return !var6.get();
   }
}
