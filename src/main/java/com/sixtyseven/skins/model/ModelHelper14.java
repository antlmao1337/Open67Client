package com.sixtyseven.skins.model;

public final class ModelHelper14 {
   public final float[] m = new float[]{1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F};

   public ModelHelper14 m$2() {
      float[] var1 = this.m;
      var1[0] = 1.0F;
      var1[1] = 0.0F;
      var1[2] = 0.0F;
      var1[3] = 0.0F;
      var1[4] = 0.0F;
      var1[5] = 1.0F;
      var1[6] = 0.0F;
      var1[7] = 0.0F;
      var1[8] = 0.0F;
      var1[9] = 0.0F;
      var1[10] = 1.0F;
      var1[11] = 0.0F;
      return this;
   }

   public ModelHelper14 m$7(ModelHelper14 var1) {
      System.arraycopy(var1.m, 0, this.m, 0, 12);
      return this;
   }

   public ModelHelper14 m$0() {
      return new ModelHelper14().m$7(this);
   }

   public ModelHelper14 mul(ModelHelper14 var1) {
      return this.k(var1.m);
   }

   private ModelHelper14 k(float[] var1) {
      float[] var2 = this.m;
      float var3 = var2[0] * var1[0] + var2[1] * var1[4] + var2[2] * var1[8];
      float var4 = var2[0] * var1[1] + var2[1] * var1[5] + var2[2] * var1[9];
      float var5 = var2[0] * var1[2] + var2[1] * var1[6] + var2[2] * var1[10];
      float var6 = var2[0] * var1[3] + var2[1] * var1[7] + var2[2] * var1[11] + var2[3];
      float var7 = var2[4] * var1[0] + var2[5] * var1[4] + var2[6] * var1[8];
      float var8 = var2[4] * var1[1] + var2[5] * var1[5] + var2[6] * var1[9];
      float var9 = var2[4] * var1[2] + var2[5] * var1[6] + var2[6] * var1[10];
      float var10 = var2[4] * var1[3] + var2[5] * var1[7] + var2[6] * var1[11] + var2[7];
      float var11 = var2[8] * var1[0] + var2[9] * var1[4] + var2[10] * var1[8];
      float var12 = var2[8] * var1[1] + var2[9] * var1[5] + var2[10] * var1[9];
      float var13 = var2[8] * var1[2] + var2[9] * var1[6] + var2[10] * var1[10];
      float var14 = var2[8] * var1[3] + var2[9] * var1[7] + var2[10] * var1[11] + var2[11];
      var2[0] = var3;
      var2[1] = var4;
      var2[2] = var5;
      var2[3] = var6;
      var2[4] = var7;
      var2[5] = var8;
      var2[6] = var9;
      var2[7] = var10;
      var2[8] = var11;
      var2[9] = var12;
      var2[10] = var13;
      var2[11] = var14;
      return this;
   }

   public ModelHelper14 m$8(float var1, float var2, float var3) {
      float[] var4 = this.m;
      var4[3] += var4[0] * var1 + var4[1] * var2 + var4[2] * var3;
      var4[7] += var4[4] * var1 + var4[5] * var2 + var4[6] * var3;
      var4[11] += var4[8] * var1 + var4[9] * var2 + var4[10] * var3;
      return this;
   }

   public ModelHelper14 scale(float var1, float var2, float var3) {
      float[] var4 = this.m;
      var4[0] *= var1;
      var4[4] *= var1;
      var4[8] *= var1;
      var4[1] *= var2;
      var4[5] *= var2;
      var4[9] *= var2;
      var4[2] *= var3;
      var4[6] *= var3;
      var4[10] *= var3;
      return this;
   }

   public ModelHelper14 m$4(float var1) {
      if (var1 == 0.0F) {
         return this;
      } else {
         float var2 = (float)Math.cos(var1);
         float var3 = (float)Math.sin(var1);
         return this.k(new float[]{1.0F, 0.0F, 0.0F, 0.0F, 0.0F, var2, -var3, 0.0F, 0.0F, var3, var2, 0.0F});
      }
   }

   public ModelHelper14 m$5(float var1) {
      if (var1 == 0.0F) {
         return this;
      } else {
         float var2 = (float)Math.cos(var1);
         float var3 = (float)Math.sin(var1);
         return this.k(new float[]{var2, 0.0F, var3, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, -var3, 0.0F, var2, 0.0F});
      }
   }

   public ModelHelper14 m$6(float var1) {
      if (var1 == 0.0F) {
         return this;
      } else {
         float var2 = (float)Math.cos(var1);
         float var3 = (float)Math.sin(var1);
         return this.k(new float[]{var2, -var3, 0.0F, 0.0F, var3, var2, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F});
      }
   }

   public ModelHelper14 m$9(float var1, float var2, float var3) {
      return this.m$6(var3 * (float) (Math.PI / 180.0))
         .m$5(var2 * (float) (Math.PI / 180.0))
         .m$4(var1 * (float) (Math.PI / 180.0));
   }

   public ModelRecord m$3(ModelRecord var1) {
      float[] var2 = this.m;
      return new ModelRecord(
         var2[0] * var1.x() + var2[1] * var1.y() + var2[2] * var1.z() + var2[3],
         var2[4] * var1.x() + var2[5] * var1.y() + var2[6] * var1.z() + var2[7],
         var2[8] * var1.x() + var2[9] * var1.y() + var2[10] * var1.z() + var2[11]
      );
   }

   public ModelRecord m$1(ModelRecord var1) {
      float[] var2 = this.m;
      return new ModelRecord(
         var2[0] * var1.x() + var2[1] * var1.y() + var2[2] * var1.z(),
         var2[4] * var1.x() + var2[5] * var1.y() + var2[6] * var1.z(),
         var2[8] * var1.x() + var2[9] * var1.y() + var2[10] * var1.z()
      );
   }

   public static final class NestedLA {
      public static final float DEG = (float) (Math.PI / 180.0);

      private NestedLA() {
      }
   }
}
