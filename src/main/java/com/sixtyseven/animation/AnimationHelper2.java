package com.sixtyseven.animation;

public final class AnimationHelper2 {
   public float value;
   public float target;
   public float velocity;
   public float stiffness;
   public float damping;

   public AnimationHelper2(float var1) {
      this(var1, 380.0F, 30.0F);
   }

   public AnimationHelper2(float var1, float var2, float var3) {
      this.value = var1;
      this.target = var1;
      this.stiffness = var2;
      this.damping = var3;
   }

   public AnimationHelper2 m$0(float var1) {
      this.target = var1;
      return this;
   }

   public AnimationHelper2 snap(float var1) {
      this.value = var1;
      this.target = var1;
      this.velocity = 0.0F;
      return this;
   }

   public float m$2(float var1) {
      if (AnimationHelper3.m$2()) {
         this.value = this.target;
         this.velocity = 0.0F;
         return this.value;
      } else {
         float var3 = Math.min(var1 * AnimationHelper3.speed(), 0.1F);

         while (true) {
            if (var3 > 0.0F) {
               float var4 = Math.min(var3, 0.004166667F);
               float var5 = -this.stiffness * (this.value - this.target) - this.damping * this.velocity;
               this.velocity += var5 * var4;
               if (false) {
                  break;
               }

               this.value = this.value + this.velocity * var4;
               var3 -= var4;
               if (true) {
                  continue;
               }
            }

            if (this.m$1()) {
               this.value = this.target;
               this.velocity = 0.0F;
            }
            break;
         }

         return this.value;
      }
   }

   public boolean m$1() {
      return Math.abs(this.value - this.target) < 0.002F && Math.abs(this.velocity) < 0.01F;
   }
}
