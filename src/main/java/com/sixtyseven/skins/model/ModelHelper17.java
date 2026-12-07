package com.sixtyseven.skins.model;

public final class ModelHelper17 {
   public int hips = -1;
   public int chest = -1;
   public int head = -1;
   public int rightArm = -1;
   public int rightForearm = -1;
   public int rightHand = -1;
   public int leftArm = -1;
   public int leftForearm = -1;
   public int leftHand = -1;
   public int rightThigh = -1;
   public int rightShin = -1;
   public int rightFoot = -1;
   public int leftThigh = -1;
   public int leftShin = -1;
   public int leftFoot = -1;
   public float knee = 58.0F;
   public float elbow = 14.0F;
   public float elbowSwing = 26.0F;
   public float bob = 0.55F;
   public float twist = 7.0F;
   public float lean = 4.0F;

   public void m$0(NoBone var1, ModelHelper8 var2) {
      float var3 = var2.phase();
      float var4 = Math.min(1.0F, var2.walkSpeed);
      boolean var5 = var2.crouching;
      if (this.hips >= 0) {
         float var6 = (1.0F - Math.abs((float)Math.cos(var3))) * this.bob * var4;
         var1.m$9(this.hips, 0.0F, var6 - (var5 ? 2.2F : 0.0F), var5 ? 1.6F : 0.0F);
         var1.m$c(this.hips, 0.0F, (float)Math.cos(var3) * this.twist * var4, 0.0F);
      }

      if (this.chest >= 0) {
         var1.m$c(
            this.chest, -this.lean * var4 - (var5 ? 24 : 0), -((float)Math.cos(var3)) * this.twist * 1.4F * var4, 0.0F
         );
         var1.m$c(this.chest, var5 ? 0.0F : var2.m$g(1), var2.m$h(1), var2.m$i(1));
      }

      if (this.head >= 0) {
         var1.m$c(this.head, var2.m$g(0) + (var5 ? 20 : 0), var2.m$h(0), var2.m$i(0));
      }

      this.X(var1, var2, this.rightThigh, this.rightShin, this.rightFoot, 4, var3, var4, var5);
      this.X(var1, var2, this.leftThigh, this.leftShin, this.leftFoot, 5, var3 + (float) Math.PI, var4, var5);
      this.k(
         var1, var2, this.rightArm, this.rightForearm, this.rightHand, 2, var3 + (float) Math.PI, var4, var2.rightBusy
      );
      this.k(var1, var2, this.leftArm, this.leftForearm, this.leftHand, 3, var3, var4, var2.leftBusy);
   }

   private void X(
      NoBone var1, ModelHelper8 var2, int var3, int var4, int var5, int var6, float var7, float var8, boolean var9
   ) {
      if (var3 >= 0) {
         float var10 = var2.m$g(var6);
         float var11 = Math.max(0.0F, (float)Math.sin(var7 + 0.35F));
         float var12 = var8 * (this.knee * var11 + 8.0F) + (var9 ? 48 : 0);
         var1.m$c(var3, var10 + (var9 ? 26 : 0), var2.m$h(var6), var2.m$i(var6));
         if (var4 >= 0) {
            var1.m$c(var4, -var12, 0.0F, 0.0F);
         }

         if (var5 >= 0) {
            var1.m$c(var5, -(var10 + (var9 ? 26 : 0) - var12) * 0.7F, 0.0F, 0.0F);
         }
      }
   }

   private void k(
      NoBone var1, ModelHelper8 var2, int var3, int var4, int var5, int var6, float var7, float var8, boolean var9
   ) {
      if (var3 >= 0) {
         var1.m$c(var3, var2.m$g(var6), var2.m$h(var6), var2.m$i(var6));
         var1.m$9(var3, var2.m$b(var6), 0.0F, var2.m$d(var6));
         if (var4 >= 0) {
            float var10 = Math.max(0.0F, (float)Math.cos(var7));
            float var11 = this.elbow + this.elbowSwing * var8 * (0.4F + 0.6F * var10);
            float var12 = !var9 && !(var2.attack > 0.0F) ? var11 : this.elbow * 0.4F;
            var1.m$c(var4, var12, 0.0F, 0.0F);
         }
      }
   }
}
