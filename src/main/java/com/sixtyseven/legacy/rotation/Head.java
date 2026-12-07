package com.sixtyseven.legacy.rotation;

import com.sixtyseven.legacy.module.ModuleInterface;
import com.sixtyseven.legacy.module.impl.AimAssistModule;
import com.sixtyseven.legacy.util.UtilHelper2;
import com.sixtyseven.social.Singleplayer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class Head implements ModuleInterface {
   private final UtilHelper2 X = new UtilHelper2();
   private LivingEntity b;

   @Override
   public void reset() {
      this.X.m$3();
      this.b = null;
   }

   @Override
   public double[] computePixels(AimAssistModule var1, double var2, double var4, double var6) {
      MinecraftClient var10 = MinecraftClient.getInstance();
      if (var10.player == null || var10.world == null || var10.currentScreen != null) {
         this.reset();
         return null;
      } else if (!var1.alwaysActive.get() && !var10.options.attackKey.isPressed()) {
         this.reset();
         return null;
      } else {
         Vec3d var11 = var10.player.getEyePos();
         LivingEntity var12 = this.k(var1, var10, var11);
         if (var12 == null) {
            this.reset();
            return null;
         } else {
            this.b = var12;
            return this.X
               .m$1(
                  var10,
                  this.k(var1, var12, var11),
                  var1.speed.get(),
                  var1.smoothness.get(),
                  var1.vertical.get(),
                  var2,
                  var4,
                  var6
               );
         }
      }
   }

   private LivingEntity k(AimAssistModule var1, MinecraftClient var2, Vec3d var3) {
      float var5 = var1.range.m$f();
      if (var1.sticky.get() && this.b != null && this.k(var1, var2, this.b, var5, var3)) {
         return this.b;
      } else {
         LivingEntity var6 = null;
         double var7 = (double)var5 * var5;
         Box var9 = var2.player.getBoundingBox().expand(var5);

         for (LivingEntity var11 : var2.world.getNonSpectatingEntities(LivingEntity.class, var9)) {
            if (this.k(var1, var2, var11, var5, var3)) {
               double var12 = var3.squaredDistanceTo(var11.getEntityPos().add(0.0, var11.getHeight() * 0.5, 0.0));
               if (var12 <= var7) {
                  var7 = var12;
                  var6 = var11;
               }
            }
         }

         return var6;
      }
   }

   private boolean k(AimAssistModule var1, MinecraftClient var2, LivingEntity var3, float var4, Vec3d var5) {
      if (Singleplayer.m$4(var3)) {
         return false;
      } else if (var3 == var2.player || !var3.isAlive() || var3.isRemoved()) {
         return false;
      } else if (var3 instanceof ArmorStandEntity) {
         return false;
      } else if (!var1.invisibles.get() && var3.isInvisible()) {
         return false;
      } else if (!this.k(var1, var3)) {
         return false;
      } else if (var2.player.distanceTo(var3) > var4) {
         return false;
      } else {
         return var1.fov.m$f() < 180.0F && this.k(var1, var2, var5, var3) > var1.fov.m$f() * 0.5F
            ? false
            : !var1.wallCheck.get() || k(var2, var3);
      }
   }

   private boolean k(AimAssistModule var1, Entity var2) {
      if (var2 instanceof PlayerEntity) {
         return var1.players.get();
      } else if (var2 instanceof HostileEntity) {
         return var1.hostiles.get();
      } else {
         return var2 instanceof AnimalEntity ? var1.passive.get() : false;
      }
   }

   private float k(AimAssistModule var1, MinecraftClient var2, Vec3d var3, LivingEntity var4) {
      float[] var5 = k(var3, this.k(var1, var4, var3));
      float var6 = Math.abs(MathHelper.wrapDegrees(var5[0] - var2.player.getYaw()));
      float var7 = Math.abs(var5[1] - var2.player.getPitch());
      return (float)Math.sqrt(var6 * var6 + var7 * var7);
   }

   private static boolean k(MinecraftClient var0, LivingEntity var1) {
      Vec3d var2 = var0.player.getEyePos();
      Vec3d var3 = var1.getEyePos();
      return var0.world
            .raycast(new RaycastContext(var2, var3, ShapeType.COLLIDER, FluidHandling.NONE, var0.player))
            .getType()
         == Type.MISS;
   }

   private Vec3d k(AimAssistModule var1, LivingEntity var2, Vec3d var3) {
      String var5 = var1.targetPart.get();

      return switch (var5) {
         case "Head" -> var2.getEyePos();
         case "Feet" -> var2.getEntityPos();
         case "Nearest" -> {
            Box var7 = var2.getBoundingBox();
            yield new Vec3d(
               MathHelper.clamp(var3.x, var7.minX, var7.maxX),
               MathHelper.clamp(var3.y, var7.minY, var7.maxY),
               MathHelper.clamp(var3.z, var7.minZ, var7.maxZ)
            );
         }
         default -> var2.getEntityPos().add(0.0, var2.getHeight() * 0.5, 0.0);
      };
   }

   private static float[] k(Vec3d var0, Vec3d var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.y - var0.y;
      double var6 = var1.z - var0.z;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)Math.toDegrees(Math.atan2(var6, var2)) - 90.0F;
      float var11 = (float)(-Math.toDegrees(Math.atan2(var4, var8)));
      return new float[]{var10, var11};
   }
}
