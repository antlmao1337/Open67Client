package com.sixtyseven.legacy.render;

import com.sixtyseven.legacy.module.impl.MobESPModule;
import com.sixtyseven.legacy.module.impl.PlayerESPModule;
import com.sixtyseven.legacy.setting.SettingHelper6;
import com.sixtyseven.legacy.util.UtilHelper;
import com.sixtyseven.loader.contracts.MobEspContract;
import com.sixtyseven.loader.contracts.PlayerEspContract;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class Glow {
   private Glow() {
   }

   public static void m$1(Immediate var0, MatrixStack var1, Vec3d var2, PlayerESPModule var3, PlayerEspContract var4) {
      MinecraftClient var6 = MinecraftClient.getInstance();
      ClientWorld var7 = var6.world;
      if (var7 != null && var6.player != null) {
         int var8 = var3.color.get();
         boolean var9 = var3.style.is("Glow");
         boolean var10 = var3.style.is("Box");
         float var11 = var6.getRenderTickCounter().getTickProgress(false);
         boolean var12 = var3.tracers.get();

         for (AbstractClientPlayerEntity var14 : var7.getPlayers()) {
            if (var14 != var6.player && var14.isAlive() && !var14.isSpectator()) {
               Box var15 = k(var14, var11);
               k(var0, var1, var2, var15, var8, var10, var9, var4.passes(var10, var9));
               if (var12) {
                  k(var15, var8, true);
               }
            }
         }

         RenderHelper3.m$1(var0);
      }
   }

   public static void m$0(Immediate var0, MatrixStack var1, Vec3d var2, MobESPModule var3, MobEspContract var4) {
      MinecraftClient var6 = MinecraftClient.getInstance();
      ClientWorld var7 = var6.world;
      if (var7 != null) {
         int var8 = var3.hostile.get();
         float var9 = var6.getRenderTickCounter().getTickProgress(false);
         boolean var10 = var3.tracers.get();

         for (Entity var12 : var7.getEntities()) {
            if (var12 instanceof MobEntity && var12.isAlive()) {
               SettingHelper6.NestedLA var13 = var3.m$1v(var12.getType());
               if (var4.show(var13 != null, var13 != null && var13.enabled.get(), var12 instanceof Monster)) {
                  int var14 = var13 != null ? var13.color.get() : var8;
                  Box var15 = k(var12, var9);
                  k(var0, var1, var2, var15, var14, false, false, 1);
                  if (var10) {
                     k(var15, var14, false);
                  }
               }
            }
         }

         RenderHelper3.m$1(var0);
      }
   }

   private static Box k(Entity var0, float var1) {
      Vec3d var2 = var0.getLerpedPos(var1);
      return var0.getBoundingBox().offset(var2.x - var0.getX(), var2.y - var0.getY(), var2.z - var0.getZ());
   }

   private static void k(
      Immediate var0, MatrixStack var1, Vec3d var2, Box var3, int var4, boolean var5, boolean var6, int var7
   ) {
      if (var5 || var6) {
         RenderHelper3.m$0(
            var0,
            var1,
            var2,
            var3.minX,
            var3.minY,
            var3.minZ,
            var3.maxX,
            var3.maxY,
            var3.maxZ,
            UtilHelper.m$d(var4, var6 ? 0.18F : 0.3F)
         );
      }

      int var9 = 0;

      while (var9 < var7) {
         double var10 = var9 * 0.0025;
         RenderHelper3.m$4(
            var0,
            var1,
            var2,
            var3.minX - var10,
            var3.minY - var10,
            var3.minZ - var10,
            var3.maxX + var10,
            var3.maxY + var10,
            var3.maxZ + var10,
            var4,
            1.0F
         );
         var9++;
         if (false) {
            break;
         }
      }
   }

   private static void k(Box var0, int var1, boolean var2) {
      int var4 = var1 >>> 24;
      boolean var3 = false;
      if (var4 == 0) {
         var1 |= -16777216;
      }

      double var5 = (var0.minX + var0.maxX) * 0.5;
      double var7 = (var0.minY + var0.maxY) * 0.5;
      double var9 = (var0.minZ + var0.maxZ) * 0.5;
      if (var2) {
         RenderHelper10.m$0(var5, var7, var9, var1, 1.0F, 0.0F);
         if (!var3) {
            return;
         }
      }

      RenderHelper10.add(var5, var7, var9, var1, 1.0F, 0.0F);
   }
}
