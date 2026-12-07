package com.sixtyseven.animation;

public final class AnimationHelper {
   private float a;
   private boolean b;
   private final float k;
   private final float l;
   private final AnimationInterface B;
   private final AnimationInterface X;

   public AnimationHelper(float var1, float var2, AnimationInterface var3, AnimationInterface var4) {
      this.k = var1;
      this.l = var2;
      this.B = var3;
      this.X = var4;
   }

   public AnimationHelper(float var1, AnimationInterface var2) {
      this(var1, var1, var2, var2);
   }

   public AnimationHelper m$4(boolean var1) {
      this.b = var1;
      return this;
   }

   public AnimationHelper m$3(boolean var1) {
      this.b = var1;
      this.a = var1 ? 1.0F : 0.0F;
      return this;
   }

   public boolean m$1() {
      return this.b;
   }

   public void m$7(float var1) {
      if (AnimationHelper3.m$2()) {
         this.a = this.b ? 1.0F : 0.0F;
      } else {
         float var3 = var1 * AnimationHelper3.speed();
         if (this.b) {
            this.a = Math.min(1.0F, this.a + var3 / this.k);
         } else {
            this.a = Math.max(0.0F, this.a - var3 / this.l);
         }
      }
   }

   public float m$5() {
      return this.a;
   }

   public float m$8() {
      return this.b ? this.B.apply(this.a) : 1.0F - this.X.apply(1.0F - this.a);
   }

   public float m$6(float var1, float var2) {
      float var5 = this.k;
      float var6 = (this.a * var5 - var1) / Math.max(1.0E-4F, Math.min(var2, var5 - var1));
      var6 = Math.max(0.0F, Math.min(1.0F, var6));
      return this.b ? this.B.apply(var6) : 1.0F - this.X.apply(1.0F - var6);
   }

   public boolean m$0() {
      return this.b ? this.a >= 1.0F : this.a <= 0.0F;
   }

   public boolean m$2() {
      return !this.b && this.a <= 0.0F;
   }
}
