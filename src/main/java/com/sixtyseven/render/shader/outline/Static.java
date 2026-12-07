package com.sixtyseven.render.shader.outline;

import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.loader.contracts.BlockOutlineContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.impl.BlockOutlineModule;
import java.util.List;
import net.minecraft.client.render.state.OutlineRenderState;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public final class Static {
   private Static.NestedLC a;
   private Static.NestedLC b;
   private Object k;
   private long l;
   private double B;

   public Static.NestedLC m$0() {
      return this.a;
   }

   public Static.NestedLC m$1() {
      return this.b;
   }

   public double time() {
      return this.B;
   }

   public void clear() {
      this.a = null;
      this.b = null;
      this.k = null;
      this.l = 0L;
      this.B = 0.0;
   }

   public void m$2(OutlineRenderState var1, BlockHitResult var2, Object var3, long var4, BlockOutlineModule var6) {
      if (this.k != var3) {
         this.clear();
         this.k = var3;
      }

      double var9 = this.l == 0L ? 0.016666666666666666 : Math.clamp((var4 - this.l) / 1.0E9, 0.0, 0.1);
      this.l = var4;
      boolean var11 = !AnimationHelper3.m$2() && !var6.animation.is("Static") && var6.animationSpeed.m$p() > 0.0;
      BlockOutlineContract var12 = var6.m$1s();
      if (var12 == null) {
         this.clear();
      } else {
         boolean var13 = var11 && var6.transitions.on();
         if (var11) {
            this.B = this.B + var9 * var6.animationSpeed.m$p();
         }

         label66: {
            if (var1 != null && !var1.shape().isEmpty()) {
               if (this.a == null || !this.a.pos.equals(var1.pos())) {
                  Static.NestedLC var14 = this.b != null && this.b.pos.equals(var1.pos()) ? this.b : null;
                  this.b = this.a;
                  this.a = var14 == null ? new Static.NestedLC(var1) : var14;
               }

               this.a.k(var1, var2);
               this.a.b = var12.visibility(this.a.b, var9, true, var13);
               if (true) {
                  break label66;
               }

               int var8 = 0;
               Keybind.r = ++var8;
            }

            if (this.a != null) {
               this.b = this.a;
               this.a = null;
            }
         }

         if (this.b != null) {
            this.b.b = var12.visibility(this.b.b, var9, false, var13);
            if (this.b.b <= 0.0) {
               this.b = null;
            }
         }
      }
   }

   public static final class NestedLC {
      public final BlockPos pos;
      private VoxelShape l;
      private List<Box> X;
      private Box B;
      private Box k;
      private Direction a = Direction.UP;
      private double b;

      private NestedLC(OutlineRenderState var1) {
         this.pos = var1.pos().toImmutable();
         this.k(var1, null);
      }

      public Box m$0() {
         return this.B;
      }

      public Box m$3() {
         return this.k;
      }

      public Direction m$2() {
         return this.a;
      }

      public double m$4() {
         return this.b;
      }

      public double m$1() {
         return 1.0 - Math.pow(1.0 - this.b, 3.0);
      }

      private void k(OutlineRenderState var1, BlockHitResult var2) {
         if (this.l != var1.shape()) {
            this.l = var1.shape();
            this.X = this.l.getBoundingBoxes();
            this.B = this.l.getBoundingBox();
            this.k = this.B;
         }

         if (var2 != null && var2.getBlockPos().equals(this.pos)) {
            this.a = var2.getSide();
            Vec3d var4 = var2.getPos().subtract(this.pos.getX(), this.pos.getY(), this.pos.getZ());
            double var5 = Double.POSITIVE_INFINITY;

            for (Box var8 : this.X) {
               double var9 = Math.clamp(var4.x, var8.minX, var8.maxX);
               double var11 = Math.clamp(var4.y, var8.minY, var8.maxY);
               double var13 = Math.clamp(var4.z, var8.minZ, var8.maxZ);
               switch (this.a) {
                  case DOWN:
                     var11 = var8.minY;
                     break;
                  case UP:
                     var11 = var8.maxY;
                     break;
                  case NORTH:
                     var13 = var8.minZ;
                     break;
                  case SOUTH:
                     var13 = var8.maxZ;
                     break;
                  case WEST:
                     var9 = var8.minX;
                     break;
                  case EAST:
                     var9 = var8.maxX;
               }

               double var15 = var4.squaredDistanceTo(var9, var11, var13);
               if (var15 < var5) {
                  var5 = var15;
                  this.k = var8;
               }
            }
         }
      }
   }
}
