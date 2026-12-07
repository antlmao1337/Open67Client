package com.sixtyseven.skins.model;

import java.util.Arrays;
import java.util.IdentityHashMap;

public final class ModelHelper8 {
   public static final int HEAD = 0;
   public static final int BODY = 1;
   public static final int RIGHT_ARM = 2;
   public static final int LEFT_ARM = 3;
   public static final int RIGHT_LEG = 4;
   public static final int LEFT_LEG = 5;
   private static final float[] k = new float[]{
      0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -5.0F, 2.0F, 0.0F, 5.0F, 2.0F, 0.0F, -1.9F, 12.0F, 0.0F, 1.9F, 12.0F, 0.0F
   };
   public static final float ORIGIN_Y = 24.0F;
   public static final int POSE_EMPTY = 0;
   public static final int POSE_ITEM = 1;
   public static final int POSE_BLOCK = 2;
   public static final int POSE_BOW = 3;
   public static final int POSE_THROW = 4;
   public static final int POSE_CROSSBOW_CHARGE = 5;
   public static final int POSE_CROSSBOW_HOLD = 6;
   public static final int POSE_SPYGLASS = 7;
   public static final int POSE_HORN = 8;
   public static final int POSE_BRUSH = 9;
   public static final int POSE_SPEAR = 10;
   public float time;
   public float walkPos;
   public float walkSpeed;
   public float headYaw;
   public float headPitch;
   public boolean crouching;
   public boolean onGround = true;
   public boolean swimming;
   public boolean flying;
   public boolean riding;
   public float flyTilt;
   public boolean sprinting;
   public boolean inWater;
   public float swimAmount;
   public boolean sleeping;
   public float hurt;
   public float dying;
   public float attack;
   public boolean attackRight = true;
   public boolean rightBusy;
   public boolean leftBusy;
   public boolean using;
   public boolean useRight = true;
   public float useTime;
   public int rightPose;
   public int leftPose;
   public float verticalSpeed;
   public float speed;
   public float bodyYaw;
   public float capeLean;
   public float capeLean2;
   public float capeFlap;
   public float still;
   public boolean picture;
   public boolean firstPerson;
   public boolean emote;
   public float showOff;
   public float showOffTime;
   public final float[] vanilla = new float[36];
   public final float[] root = new float[6];
   public final float[] bends = new float[12];
   public float crouch;
   public float sprint;
   public float swim;
   public float fly;
   public float ride;
   public float sleep;
   public float move;
   public float air;
   public float airborne;
   public float landed = 99.0F;
   public float impact;
   public float turn;
   public float idle;
   public final ModelHelper8.NestedLA memory = new ModelHelper8.NestedLA();

   public ModelHelper8 m$8(float var1) {
      this.time = var1;
      this.walkPos = 0.0F;
      this.walkSpeed = 0.0F;
      this.headYaw = 0.0F;
      this.headPitch = 0.0F;
      this.crouching = false;
      this.onGround = true;
      this.swimming = false;
      this.flying = false;
      this.riding = false;
      this.flyTilt = 0.0F;
      this.sprinting = false;
      this.inWater = false;
      this.swimAmount = 0.0F;
      this.sleeping = false;
      this.hurt = 0.0F;
      this.dying = 0.0F;
      this.attack = 0.0F;
      this.attackRight = true;
      this.rightBusy = false;
      this.leftBusy = false;
      this.using = false;
      this.useRight = true;
      this.useTime = 0.0F;
      this.rightPose = 0;
      this.leftPose = 0;
      this.verticalSpeed = 0.0F;
      this.speed = 0.0F;
      this.bodyYaw = 0.0F;
      this.capeLean = 0.0F;
      this.capeLean2 = 0.0F;
      this.capeFlap = 0.0F;
      this.still = 10.0F;
      this.picture = false;
      this.firstPerson = false;
      this.emote = false;
      this.showOff = 0.0F;
      this.showOffTime = 0.0F;
      Arrays.fill(this.root, 0.0F);
      Arrays.fill(this.bends, 0.0F);
      this.m$a();
      return this;
   }

   public ModelHelper8 m$a() {
      this.crouch = this.crouching ? 1.0F : 0.0F;
      this.sprint = this.sprinting ? 1.0F : 0.0F;
      this.swim = Math.max(this.swimAmount, this.swimming ? 1.0F : 0.0F);
      this.fly = this.flying ? 1.0F : 0.0F;
      this.ride = this.riding ? 1.0F : 0.0F;
      this.sleep = this.sleeping ? 1.0F : 0.0F;
      this.move = Math.min(1.0F, this.walkSpeed);
      this.air = this.onGround ? 0.0F : 0.5F;
      this.airborne = this.onGround ? 0.0F : 1.0F;
      this.landed = 99.0F;
      this.impact = 0.0F;
      this.turn = 0.0F;
      this.idle = ModelHelper15.m$9((this.still - 0.4F) / 1.2F);
      return this;
   }

   public ModelHelper8 m$f() {
      Arrays.fill(this.vanilla, 0.0F);
      int var2 = 0;

      while (var2 < 6) {
         this.vanilla[var2 * 6 + 3] = k[var2 * 3];
         this.vanilla[var2 * 6 + 4] = k[var2 * 3 + 1];
         this.vanilla[var2 * 6 + 5] = k[var2 * 3 + 2];
         var2++;
         if (false) {
            break;
         }
      }

      float var11 = this.walkPos * 0.6662F;
      float var3 = this.walkSpeed;
      this.vanilla[0] = this.headPitch * (float) (Math.PI / 180.0);
      this.vanilla[1] = this.headYaw * (float) (Math.PI / 180.0);
      this.vanilla[12] = (float)Math.cos(var11 + Math.PI) * var3;
      this.vanilla[18] = (float)Math.cos(var11) * var3;
      this.vanilla[24] = (float)Math.cos(var11) * 1.4F * var3;
      this.vanilla[30] = (float)Math.cos(var11 + Math.PI) * 1.4F * var3;
      if (this.riding) {
         this.vanilla[12] = this.vanilla[12] + (float) (-Math.PI / 5);
         this.vanilla[18] = this.vanilla[18] + (float) (-Math.PI / 5);
         this.vanilla[24] = -1.4137167F;
         this.vanilla[25] = (float) (Math.PI / 10);
         this.vanilla[30] = -1.4137167F;
         this.vanilla[31] = (float) (-Math.PI / 10);
      }

      if (this.attack > 0.0F) {
         int var4 = this.attackRight ? 2 : 3;
         float var5 = this.attackRight ? 1.0F : -1.0F;
         float var6 = this.attack;
         float var7 = (float)Math.sin(Math.sqrt(var6) * Math.PI * 2.0) * 0.2F * var5;
         this.vanilla[7] = var7;
         this.vanilla[13] = this.vanilla[13] + var7;
         this.vanilla[19] = this.vanilla[19] + var7;
         float var8 = 1.0F - var6;
         var8 = 1.0F - var8 * var8 * var8 * var8;
         float var9 = (float)Math.sin(var8 * Math.PI);
         float var10 = (float)Math.sin(var6 * Math.PI) * -(this.vanilla[0] - 0.7F) * 0.75F;
         this.vanilla[var4 * 6] = this.vanilla[var4 * 6] - (var9 * 1.2F + var10);
         this.vanilla[var4 * 6 + 1] = this.vanilla[var4 * 6 + 1] + var7 * 2.0F;
         this.vanilla[var4 * 6 + 2] = this.vanilla[var4 * 6 + 2] + (float)Math.sin(var6 * Math.PI) * -0.4F * var5;
      }

      float var12 = this.time * 20.0F;
      this.vanilla[14] = this.vanilla[14] + ((float)Math.cos(var12 * 0.09F) * 0.05F + 0.05F);
      this.vanilla[20] = this.vanilla[20] - ((float)Math.cos(var12 * 0.09F) * 0.05F + 0.05F);
      this.vanilla[12] = this.vanilla[12] + (float)Math.sin(var12 * 0.067F) * 0.05F;
      this.vanilla[18] = this.vanilla[18] - (float)Math.sin(var12 * 0.067F) * 0.05F;
      if (this.crouching) {
         this.vanilla[6] = 0.5F;
         this.vanilla[12] = this.vanilla[12] + 0.4F;
         this.vanilla[18] = this.vanilla[18] + 0.4F;
         this.vanilla[29] = 4.0F;
         this.vanilla[35] = 4.0F;
         this.vanilla[28] = 12.2F;
         this.vanilla[34] = 12.2F;
         this.vanilla[4] = 4.2F;
         this.vanilla[10] = 3.2F;
         this.vanilla[16] = 5.2F;
         this.vanilla[22] = 5.2F;
      }

      return this;
   }

   public float m$g(int var1) {
      return -this.vanilla[var1 * 6] / (float) (Math.PI / 180.0);
   }

   public float m$h(int var1) {
      return this.vanilla[var1 * 6 + 1] / (float) (Math.PI / 180.0);
   }

   public float m$i(int var1) {
      return -this.vanilla[var1 * 6 + 2] / (float) (Math.PI / 180.0);
   }

   public float m$b(int var1) {
      return this.vanilla[var1 * 6 + 3] - k[var1 * 3];
   }

   public float m$c(int var1) {
      return -(this.vanilla[var1 * 6 + 4] - k[var1 * 3 + 1]);
   }

   public float m$d(int var1) {
      return this.vanilla[var1 * 6 + 5] - k[var1 * 3 + 2];
   }

   public float m$1(int var1) {
      return -this.bends[(var1 - 2) * 3] / (float) (Math.PI / 180.0);
   }

   public float m$2(int var1) {
      return this.bends[(var1 - 2) * 3 + 1] / (float) (Math.PI / 180.0);
   }

   public float m$3(int var1) {
      return -this.bends[(var1 - 2) * 3 + 2] / (float) (Math.PI / 180.0);
   }

   public boolean m$6() {
      for (int var2 = 0; var2 < 6; var2++) {
         if (var2 != 1 && this.root[var2] != 0.0F) {
            return true;
         }
      }

      return false;
   }

   public ModelHelper14 m$9(ModelHelper14 var1) {
      var1.m$2();
      var1.m$8(this.root[0], 24.0F, this.root[2]);
      var1.m$9(
         -this.root[3] / (float) (Math.PI / 180.0),
         this.root[4] / (float) (Math.PI / 180.0),
         -this.root[5] / (float) (Math.PI / 180.0)
      );
      var1.m$8(0.0F, -24.0F, 0.0F);
      return var1;
   }

   public float m$5() {
      float[] var2 = k(this.root[3], this.root[4], this.root[5]);
      float var3 = -Float.MAX_VALUE;

      for (int var4 = 4; var4 <= 5; var4++) {
         float[] var5 = k(this.vanilla[var4 * 6], this.vanilla[var4 * 6 + 1], this.vanilla[var4 * 6 + 2]);
         int var6 = (var4 - 2) * 3;
         float[] var7 = k(this.bends[var6], this.bends[var6 + 1], this.bends[var6 + 2]);
         int var8 = 0;

         while (var8 < 4) {
            float var9 = (var8 & 1) == 0 ? -2.0F : 2.0F;
            float var10 = (var8 & 2) == 0 ? -2.0F : 2.0F;
            float var11 = var7[3] * var9 + var7[4] * 6.0F + var7[5] * var10 + 6.0F;
            float var12 = var7[0] * var9 + var7[1] * 6.0F + var7[2] * var10;
            float var13 = var7[6] * var9 + var7[7] * 6.0F + var7[8] * var10;
            float var14 = var5[0] * var12 + var5[1] * var11 + var5[2] * var13 + this.vanilla[var4 * 6 + 3];
            float var15 = var5[3] * var12 + var5[4] * var11 + var5[5] * var13 + this.vanilla[var4 * 6 + 4];
            float var16 = var5[6] * var12 + var5[7] * var11 + var5[8] * var13 + this.vanilla[var4 * 6 + 5];
            var3 = Math.max(var3, var2[3] * var14 + var2[4] * var15 + var2[5] * var16 + this.root[1]);
            var8++;
            if (false) {
               break;
            }
         }
      }

      return 24.0F - var3;
   }

   private static float[] k(float var0, float var1, float var2) {
      float var3 = (float)Math.sin(var0);
      float var4 = (float)Math.cos(var0);
      float var5 = (float)Math.sin(var1);
      float var6 = (float)Math.cos(var1);
      float var7 = (float)Math.sin(var2);
      float var8 = (float)Math.cos(var2);
      return new float[]{
         var8 * var6,
         var8 * var5 * var3 - var7 * var4,
         var8 * var5 * var4 + var7 * var3,
         var7 * var6,
         var7 * var5 * var3 + var8 * var4,
         var7 * var5 * var4 - var8 * var3,
         -var5,
         var6 * var3,
         var6 * var4
      };
   }

   public float phase() {
      return this.walkPos * 0.6662F;
   }

   public boolean m$0(boolean var1) {
      return X(var1 ? this.rightPose : this.leftPose) || k(var1 ? this.leftPose : this.rightPose);
   }

   public boolean m$4(boolean var1) {
      return var1 ? this.rightBusy : this.leftBusy;
   }

   public boolean m$7(boolean var1) {
      return (var1 ? this.rightPose : this.leftPose) == 1;
   }

   private static boolean X(int var0) {
      return switch (var0) {
         case 2, 3, 4, 5, 6, 7, 8, 9, 10 -> true;
         default -> false;
      };
   }

   private static boolean k(int var0) {
      return var0 == 3 || var0 == 5 || var0 == 6;
   }

   public float m$e(boolean var1) {
      return this.attack > 0.0F && this.attackRight == var1
         ? ModelHelper15.m$2(Math.min(1.0F, this.attack * 1.15F))
         : 0.0F;
   }

   public static final class NestedLA {
      private static final float X = 0.22F;
      private final IdentityHashMap<Object, float[]> b = new IdentityHashMap<>();
      private final IdentityHashMap<Object, ModelHelper8.NestedLA.NestedLB> k = new IdentityHashMap<>();

      void m$0(Object var1, NoBone var2, boolean var3, float var4) {
         ModelHelper8.NestedLA.NestedLB var6 = this.k
            .computeIfAbsent(var1, var1x -> new ModelHelper8.NestedLA.NestedLB(var2.m$5()));
         float var7 = var4 - var6.seen;
         if (var3 != var6.dancing && var7 >= 0.0F && var7 < 0.25F) {
            System.arraycopy(var6.last, 0, var6.from, 0, var6.from.length);
            var6.start = var4;
            var6.fading = true;
         }

         var6.dancing = var3;
         if (var6.fading) {
            float var8 = (var4 - var6.start) / 0.22F;
            if (!(var8 < 0.0F) && !(var8 >= 1.0F)) {
               var2.m$0(var6.from, ModelHelper15.m$9(var8));
            } else {
               var6.fading = false;
            }
         }

         var2.m$8(var6.last);
         var6.seen = var4;
      }

      public float m$1(Object var1, int var2, float var3, float var4, float var5, float var6) {
         float[] var8 = this.b.get(var1);
         if (var8 == null || var8.length <= var2 * 3 + 2) {
            float[] var9 = new float[Math.max(var2 * 3 + 3, var8 == null ? 24 : var8.length * 2)];
            Arrays.fill(var9, Float.NaN);
            if (var8 != null) {
               System.arraycopy(var8, 0, var9, 0, var8.length);
            }

            var8 = var9;
            this.b.put(var1, var9);
         }

         int var19 = var2 * 3;
         float var10 = var8[var19];
         float var11 = var8[var19 + 1];
         float var12 = var8[var19 + 2];
         float var13 = var4 - var12;
         if (!Float.isNaN(var10) && var13 >= 0.0F && !(var13 > 0.25F)) {
            float var14 = (float) (Math.PI * 2) * var5;
            int var15 = Math.max(1, (int)Math.ceil(var13 / 0.008F));
            float var16 = var13 / var15;
            int var17 = 0;

            while (true) {
               if (var17 < var15) {
                  float var18 = var14 * var14 * (var3 - var10) - 2.0F * var6 * var14 * var11;
                  var11 += var18 * var16;
                  if (false) {
                     break;
                  }

                  var10 += var11 * var16;
                  var17++;
                  if (true) {
                     continue;
                  }
               }

               var8[var19] = var10;
               var8[var19 + 1] = var11;
               var8[var19 + 2] = var4;
               break;
            }

            return var10;
         } else {
            var8[var19] = var3;
            var8[var19 + 1] = 0.0F;
            var8[var19 + 2] = var4;
            return var3;
         }
      }

      public void clear() {
         this.b.clear();
         this.k.clear();
      }

      private static final class NestedLB {
         final float[] last;
         final float[] from;
         boolean dancing;
         boolean fading;
         float start;
         float seen = Float.NaN;

         NestedLB(int var1) {
            this.last = new float[var1];
            this.from = new float[var1];
         }
      }
   }
}
