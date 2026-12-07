package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.FakeLootDropFeature;
import com.sixtyseven.loader.runtime.LocalEquipmentRemovedFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin {
   @Inject(
      method = "updateRenderState(Lnet/minecraft/entity/PlayerLikeEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V",
      at = @At("TAIL")
   )
   private void h0(PlayerLikeEntity var1, PlayerEntityRenderState var2, float var3, CallbackInfo var4) {
      FakeLootDropFeature var5 = FakeLootDropFeature.m$25();
      if (var5 != null && var5.isEnabled() && var1 == MinecraftClient.getInstance().player) {
         LocalEquipmentRemovedFeature var6 = var5.preview;
         if (!var6.m$4(EquipmentSlot.HEAD).isEmpty()) {
            var2.equippedHeadStack = var6.m$4(EquipmentSlot.HEAD);
            var2.spyglassState.clear();
            var2.headItemRenderState.clear();
            var2.wearingSkullType = null;
         }

         if (!var6.m$4(EquipmentSlot.CHEST).isEmpty()) {
            var2.equippedChestStack = var6.m$4(EquipmentSlot.CHEST);
         }

         if (!var6.m$4(EquipmentSlot.LEGS).isEmpty()) {
            var2.equippedLegsStack = var6.m$4(EquipmentSlot.LEGS);
         }

         if (!var6.m$4(EquipmentSlot.FEET).isEmpty()) {
            var2.equippedFeetStack = var6.m$4(EquipmentSlot.FEET);
         }

         if (var6.m$5() && MinecraftClient.getInstance().currentScreen == null) {
            Vec3d var7 = var6.m$6(var3);
            var2.x = var7.x;
            var2.y = var7.y;
            var2.z = var7.z;
            var2.isGliding = true;
            var2.isInSneakingPose = false;
            var2.isSwimming = false;
            var2.glidingTicks = 20.0F;
            var2.pitch = var6.pitch();
            var2.bodyYaw = var6.yaw();
            var2.relativeHeadYaw = 0.0F;
            var2.limbAmplitudeInverse = 1.0F;
            var2.leftWingPitch = (float)Math.toRadians(20.0);
            var2.leftWingYaw = 0.0F;
            var2.leftWingRoll = (float)Math.toRadians(-70.0);
            var2.applyFlyingRotation = false;
            var2.shadowPieces.clear();
         }
      }
   }
}
