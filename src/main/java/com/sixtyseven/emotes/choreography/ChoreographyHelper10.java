package com.sixtyseven.emotes.choreography;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class ChoreographyHelper10 {
   public static final double START_SECONDS = 11.2F;
   public static final int PIECES = 64;
   private final List<ChoreographyHelper10.NestedLA> b = new ArrayList<>();
   private final List<ChoreographyHelper10.NestedLA> X = Collections.unmodifiableList(this.b);
   private ClientWorld k;

   public List<ChoreographyHelper10.NestedLA> m$1() {
      return this.X;
   }

   public void clear() {
      this.b.clear();
      this.k = null;
   }

   public void m$0(MinecraftClient var1) {
      this.clear();
      if (var1.world != null && var1.player != null) {
         this.k = var1.world;
         double var3 = Math.toRadians(var1.player.bodyYaw);
         Vec3d var5 = new Vec3d(-Math.sin(var3), 0.0, Math.cos(var3));
         Vec3d var6 = new Vec3d(var5.z, 0.0, -var5.x);
         Random var7 = this.k.random;
         int var8 = 0;

         while (var8 < 64) {
            double var9 = (var7.nextDouble() - 0.5) * 0.27;
            Vec3d var11 = var1.player
               .getEntityPos()
               .add(0.0, 1.45 + var7.nextDouble() * 0.22, 0.0)
               .add(var5.multiply(0.4))
               .add(var6.multiply(var8 % 2 == 0 ? -0.32 : 0.32));
            Vec3d var12 = var5.multiply(0.28 + var7.nextDouble() * 0.22)
               .add(var6.multiply(var9))
               .add(0.0, 0.12 + var7.nextDouble() * 0.12, 0.0);
            this.b
               .add(
                  new ChoreographyHelper10.NestedLA(
                     var11,
                     var12,
                     0.055F + var7.nextFloat() * 0.04F,
                     0.023F + var7.nextFloat() * 0.02F,
                     var7.nextFloat() * 6.283185F,
                     (var7.nextFloat() - 0.5F) * 0.8F,
                     80 + var7.nextInt(21)
                  )
               );
            var8++;
            if (false) {
               break;
            }
         }
      }
   }

   public void m$2(MinecraftClient var1) {
      if (var1.world != this.k || var1.player == null || !var1.player.isAlive()) {
         this.clear();
      } else if (!var1.isPaused()) {
         for (ChoreographyHelper10.NestedLA var4 : this.b) {
            var4.k(var1);
         }

         this.b.removeIf(var0 -> var0.age >= var0.lifetime);
      }
   }

   public static final class NestedLA {
      public Vec3d previous;
      public Vec3d position;
      public final float halfLength;
      public final float halfWidth;
      public final float phase;
      public float previousRoll;
      public float roll;
      public float previousTilt;
      public float tilt;
      public int age;
      public int bounces;
      public final int lifetime;
      private Vec3d b;
      private float X;
      private float l;
      private boolean k;

      private NestedLA(Vec3d var1, Vec3d var2, float var3, float var4, float var5, float var6, int var7) {
         this.previous = this.position = var1;
         this.b = var2;
         this.halfLength = var3;
         this.halfWidth = var4;
         this.phase = var5;
         this.X = var6;
         this.lifetime = var7;
         this.previousRoll = this.roll = var5;
         this.previousTilt = this.tilt = var5 * 0.6F;
      }

      private void k(MinecraftClient var1) {
         this.previous = this.position;
         this.previousRoll = this.roll;
         this.previousTilt = this.tilt;
         this.age++;
         if (this.k) {
            this.tilt = this.tilt + (this.l - this.tilt) * 0.35F;
            this.X *= 0.6F;
            this.roll = this.roll + this.X;
         } else {
            this.b = this.b
               .multiply(0.97, 0.985, 0.97)
               .add(
                  Math.sin(this.age * 0.45 + this.phase) * 0.002,
                  -0.024,
                  Math.cos(this.age * 0.37 + this.phase) * 0.002
               );
            Vec3d var3 = this.position.add(this.b);
            BlockHitResult var4 = var1.world
               .raycast(new RaycastContext(this.position, var3, ShapeType.COLLIDER, FluidHandling.NONE, var1.player));
            if (var4.getType() == Type.BLOCK) {
               Vec3d var5 = Vec3d.of(var4.getSide().getVector());
               this.position = var4.getPos().add(var5.multiply(0.015));
               double var6 = this.b.dotProduct(var5);
               this.b = this.b.subtract(var5.multiply(1.42 * var6)).multiply(0.68);
               this.X *= -0.62F;
               this.bounces++;
               if (var5.y > 0.5 && (Math.abs(var6) < 0.06 || this.bounces >= 4)) {
                  this.k = true;
                  this.b = Vec3d.ZERO;
                  this.l = (float)((Math.PI / 2) + Math.rint((this.tilt - (Math.PI / 2)) / Math.PI) * Math.PI);
               }
            } else {
               this.position = var3;
            }

            if (!this.k) {
               this.roll = this.roll + this.X;
               this.tilt = this.tilt + (0.16F + 0.07F * (float)Math.sin(this.age * 0.31 + this.phase));
            }
         }
      }

      public float m$0(float var1) {
         float var2 = (this.lifetime - this.age - var1) / 20.0F;
         float var3 = Math.clamp(var2, 0.0F, 1.0F);
         return var3 * var3 * (3.0F - 2.0F * var3);
      }
   }
}
