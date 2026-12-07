package com.sixtyseven.skins.model;

public final class ModelHelper11 {
   private float B = Float.NaN;
   private float b;
   private float F;
   private float a;
   private float l;
   private float k;
   private float h;
   private float x;
   private float q;
   private float r;
   private float K = 99.0F;
   private float n;
   private float O;
   private float X;
   private float D = Float.NaN;

   public ModelHelper8 m$0(ModelHelper8 var1) {
      float var3 = Float.isNaN(this.B) ? -1.0F : var1.time - this.B;
      this.B = var1.time;
      if (!(var3 < 0.0F) && !(var3 > 0.5F)) {
         label114: {
            this.b = k(this.b, var1.crouching ? 1.0F : 0.0F, var3, 11.0F);
            boolean var4 = var1.sprinting && var1.walkSpeed > 0.25F;
            this.F = k(this.F, var4 ? 1.0F : 0.0F, var3, var4 ? 6.0F : 4.0F);
            this.a = k(this.a, Math.max(var1.swimAmount, var1.swimming ? 1.0F : 0.0F), var3, 7.0F);
            this.l = k(this.l, var1.flying ? 1.0F : 0.0F, var3, 6.0F);
            this.k = k(this.k, var1.riding ? 1.0F : 0.0F, var3, 9.0F);
            this.h = k(this.h, var1.sleeping ? 1.0F : 0.0F, var3, 5.0F);
            this.x = k(this.x, Math.min(1.0F, var1.walkSpeed), var3, 10.0F);
            boolean var5 = var1.onGround
               || var1.riding
               || var1.swimming
               || var1.flying
               || var1.inWater
               || var1.sleeping;
            if (!var5) {
               this.q += var3;
               this.O = Math.max(this.O, -var1.verticalSpeed);
               if (true) {
                  break label114;
               }
            }

            if (this.q > 0.12F && this.O > 0.1F) {
               this.K = 0.0F;
               this.n = ModelHelper15.m$9((this.O - 0.12F) / 1.0F);
            }

            this.q = 0.0F;
            this.O = 0.0F;
         }

         this.K = Math.min(99.0F, this.K + var3);
         this.r = k(this.r, this.q > 0.06F ? 1.0F : 0.0F, var3, this.q > 0.0F ? 9.0F : 22.0F);
         if (!Float.isNaN(this.D) && var3 > 1.0E-4F) {
            float var6 = var1.bodyYaw - this.D;
            var6 -= 360 * Math.round(var6 / 360.0F);
            float var7 = Math.max(-1.0F, Math.min(1.0F, var6 / var3 / 300.0F));
            this.X = k(this.X, var7, var3, 6.0F);
         }

         this.D = var1.bodyYaw;
         this.k(var1);
         return var1;
      } else {
         var1.m$a();
         this.b = var1.crouch;
         this.F = var1.sprint;
         this.a = var1.swim;
         this.l = var1.fly;
         this.k = var1.ride;
         this.h = var1.sleep;
         this.x = var1.move;
         this.q = var1.onGround ? 0.0F : 0.3F;
         this.r = var1.airborne;
         this.K = 99.0F;
         this.n = 0.0F;
         this.O = 0.0F;
         this.X = 0.0F;
         this.D = var1.bodyYaw;
         this.k(var1);
         return var1;
      }
   }

   private void k(ModelHelper8 var1) {
      var1.crouch = this.b;
      var1.sprint = this.F;
      var1.swim = this.a;
      var1.fly = this.l;
      var1.ride = this.k;
      var1.sleep = this.h;
      var1.move = this.x;
      var1.air = this.q;
      var1.airborne = this.r;
      var1.landed = this.K;
      var1.impact = this.n;
      var1.turn = this.X;
      var1.idle = ModelHelper15.m$9((var1.still - 0.4F) / 1.2F);
   }

   private static float k(float var0, float var1, float var2, float var3) {
      return var1 + (var0 - var1) * (float)Math.exp(-var2 * var3);
   }
}
