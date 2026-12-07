package com.sixtyseven.skins.model;

public record ModelRecord(float x, float y, float z) {
   public static final ModelRecord ZERO = new ModelRecord(0.0F, 0.0F, 0.0F);
   public static final ModelRecord UP = new ModelRecord(0.0F, 1.0F, 0.0F);
   public static final ModelRecord DOWN = new ModelRecord(0.0F, -1.0F, 0.0F);
   public static final ModelRecord FRONT = new ModelRecord(0.0F, 0.0F, -1.0F);
   public static final ModelRecord BACK = new ModelRecord(0.0F, 0.0F, 1.0F);
   public static final ModelRecord RIGHT = new ModelRecord(-1.0F, 0.0F, 0.0F);
   public static final ModelRecord LEFT = new ModelRecord(1.0F, 0.0F, 0.0F);

   public static ModelRecord of(double var0, double var2, double var4) {
      return new ModelRecord((float)var0, (float)var2, (float)var4);
   }

   public ModelRecord add(ModelRecord var1) {
      return new ModelRecord(this.x + var1.x, this.y + var1.y, this.z + var1.z);
   }

   public ModelRecord add(float var1, float var2, float var3) {
      return new ModelRecord(this.x + var1, this.y + var2, this.z + var3);
   }

   public ModelRecord sub(ModelRecord var1) {
      return new ModelRecord(this.x - var1.x, this.y - var1.y, this.z - var1.z);
   }

   public ModelRecord mul(float var1) {
      return new ModelRecord(this.x * var1, this.y * var1, this.z * var1);
   }

   public ModelRecord mul(float var1, float var2, float var3) {
      return new ModelRecord(this.x * var1, this.y * var2, this.z * var3);
   }

   public float dot(ModelRecord var1) {
      return this.x * var1.x + this.y * var1.y + this.z * var1.z;
   }

   public ModelRecord cross(ModelRecord var1) {
      return new ModelRecord(
         this.y * var1.z - this.z * var1.y, this.z * var1.x - this.x * var1.z, this.x * var1.y - this.y * var1.x
      );
   }

   public float len() {
      return (float)Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
   }

   public ModelRecord norm() {
      float var1 = this.len();
      return var1 < 1.0E-6F ? this : this.mul(1.0F / var1);
   }

   public ModelRecord lerp(ModelRecord var1, float var2) {
      return new ModelRecord(
         this.x + (var1.x - this.x) * var2, this.y + (var1.y - this.y) * var2, this.z + (var1.z - this.z) * var2
      );
   }

   public float dist(ModelRecord var1) {
      return this.sub(var1).len();
   }

   public ModelRecord mirror() {
      return new ModelRecord(-this.x, this.y, this.z);
   }

   public static ModelRecord bezier(ModelRecord var0, ModelRecord var1, ModelRecord var2, ModelRecord var3, float var4) {
      float var5 = 1.0F - var4;
      float var6 = var5 * var5 * var5;
      float var7 = 3.0F * var5 * var5 * var4;
      float var8 = 3.0F * var5 * var4 * var4;
      float var9 = var4 * var4 * var4;
      return new ModelRecord(
         var0.x * var6 + var1.x * var7 + var2.x * var8 + var3.x * var9,
         var0.y * var6 + var1.y * var7 + var2.y * var8 + var3.y * var9,
         var0.z * var6 + var1.z * var7 + var2.z * var8 + var3.z * var9
      );
   }

   public static ModelRecord through(ModelRecord[] var0, float var1) {
      if (var0.length == 1) {
         return var0[0];
      } else {
         float var2 = Math.max(0.0F, Math.min(1.0F, var1)) * (var0.length - 1);
         int var3 = Math.min(var0.length - 2, (int)Math.floor(var2));
         float var4 = var2 - var3;
         ModelRecord var5 = var0[Math.max(0, var3 - 1)];
         ModelRecord var6 = var0[var3];
         ModelRecord var7 = var0[var3 + 1];
         ModelRecord var8 = var0[Math.min(var0.length - 1, var3 + 2)];
         float var9 = var4 * var4;
         float var10 = var9 * var4;
         return new ModelRecord(
            k(var5.x, var6.x, var7.x, var8.x, var4, var9, var10),
            k(var5.y, var6.y, var7.y, var8.y, var4, var9, var10),
            k(var5.z, var6.z, var7.z, var8.z, var4, var9, var10)
         );
      }
   }

   private static float k(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      return 0.5F
         * (
            2.0F * var1
               + (-var0 + var2) * var4
               + (2.0F * var0 - 5.0F * var1 + 4.0F * var2 - var3) * var5
               + (-var0 + 3.0F * var1 - 3.0F * var2 + var3) * var6
         );
   }
}
