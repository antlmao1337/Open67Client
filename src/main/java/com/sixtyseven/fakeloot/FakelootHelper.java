package com.sixtyseven.fakeloot;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.particle.ItemPickupParticle;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;

public final class FakelootHelper {
   private FakelootHelper() {
   }

   public static ItemEntity m$0(ClientWorld var0, BlockPos var1, Direction var2, ItemStack var3) {
      Vec3d var5 = Vec3d.ofCenter(var1).offset(var2, 0.7);
      double var6 = var5.y - (var2.getAxis() == Axis.Y ? 0.125 : 0.15625);
      FakelootHelper3 var8 = new FakelootHelper3(var0, var5.x, var6, var5.z, var3.copy());
      double var9 = var0.random.nextDouble() * 0.1 + 0.2;
      double var11 = 0.103365;
      var8.setVelocity(
         var0.random.nextTriangular(var2.getOffsetX() * var9, var11),
         var0.random.nextTriangular(0.2, var11),
         var0.random.nextTriangular(var2.getOffsetZ() * var9, var11)
      );
      return var8;
   }

   public static void m$1(ClientWorld var0, BlockPos var1, Direction var2) {
      var0.syncWorldEvent(1000, var1, 0);
      var0.syncWorldEvent(2000, var1, var2.getIndex());
   }

   public static void pickup(ClientWorld var0, ItemEntity var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      var0.playSoundClient(
         var1.getX(),
         var1.getY(),
         var1.getZ(),
         SoundEvents.ENTITY_ITEM_PICKUP,
         SoundCategory.PLAYERS,
         0.2F,
         (var0.random.nextFloat() - var0.random.nextFloat()) * 1.4F + 2.0F,
         false
      );
      var2.particleManager
         .addParticle(
            new ItemPickupParticle(
               var0,
               var2.getEntityRenderDispatcher().getAndUpdateRenderState(var1, 1.0F),
               var2.player,
               var1.getVelocity()
            )
         );
   }
}
