package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.MissingModelAsset;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.ModelRecord;
import com.sixtyseven.skins.model.NoBone;
import java.util.Arrays;

public final class BreckieHillSkinModel extends ModelHelper16 {
   private static final String E = "/assets/sixtyseven/models/skins/breckie_hill.s67";
   private static final int Z = 2048;
   private static final float C = 0.001953125F;
   private static final float w = 0.005859375F;
   private static final float Q = 0.001953125F;
   private static final int L = 0;
   private static final int z = 1;
   private static final int F = 2;
   private static final int s = 4;
   private static final int u = 6;
   private static final int A = 7;
   private final ModelHelper2 y = new ModelHelper2();
   private final ModelHelper2.NestedLC K = new ModelHelper2.NestedLC();
   private boolean I;
   private int x;
   private int D;
   private final int[] o = new int[2];
   private final int[] f = new int[2];
   private final int[] t = new int[2];
   private final int[] V = new int[2];
   private final int[] h = new int[2];
   private final int[] n = new int[2];
   private final float[] q = new float[1];
   private final BreckieHillSkinModel.NestedLA m = new BreckieHillSkinModel.NestedLA();

   public BreckieHillSkinModel() {
      super(
         "breckie_hill",
         "Breckie Hill",
         ModelHelper16.EnumLA.PEOPLE,
         "Fortnite-style Breckie Hill: long blonde hair, black tee, grey leggings and white sneakers."
      );
      ModelHelper2.NestedLE var1 = this.y.style;
      var1.stride = 4.4F;
      var1.lift = 1.3F;
      var1.bob = 0.3F;
      var1.sway = 0.22F;
      var1.roll = 2.5F;
      var1.twist = 5.0F;
      var1.lean = 1.5F;
      var1.armSwing = 22.0F;
      var1.armOut = 1.5F;
      var1.elbow = 12.0F;
      var1.elbowSwing = 18.0F;
      var1.heelToe = 18.0F;
      var1.steady = 0.8F;
      var1.runStride = 7.2F;
      var1.runLift = 3.6F;
      var1.runBob = 0.55F;
      var1.runLean = 13.0F;
      var1.runArmSwing = 44.0F;
      var1.runElbow = 94.0F;
      var1.runTwist = 8.0F;
      var1.crouchDrop = 3.6F;
      var1.crouchLean = 22.0F;
      var1.crouchKneeOut = 8.0F;
      var1.tuck = 1.15F;
      var1.flail = 0.7F;
      var1.squash = 2.8F;
      var1.breath = 0.8F;
      var1.weightShift = 1.1F;
   }

   @Override
   public int m$4() {
      return 2048;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/breckie_hill.s67");
      int[] var3 = var1.m$0().m$b();

      for (int var4 = 0; var4 < 8; var4++) {
         int var5 = 0;

         while (var5 < 16) {
            var3[var4 * 2048 + var5] = var5 < 8 ? -14277076 : -6564619;
            var5++;
            if (false) {
               break;
            }
         }
      }

      byte var27 = 15;
      ModelRecord var28 = var1.m$d(var27).add(0.26F, -2.78F, 0.05F);
      int var6 = var1.m$5("phone", var27, var28);
      float[][] var7 = new float[][]{{0.17F, -0.98F, 0.0F}, {-0.98F, -0.17F, 0.0F}, {0.0F, 0.0F, 1.0F}};
      float[] var8 = new float[]{1.5F, 0.08F, 0.72F};
      float[] var9 = new float[72];
      float[] var10 = new float[72];
      float[] var11 = new float[48];
      int[] var12 = new int[48];
      Arrays.fill(var12, var6);
      float[] var13 = new float[24];
      Arrays.fill(var13, 1.0F);
      int[] var14 = new int[36];
      int var15 = 0;
      int var16 = 0;

      for (int var17 = 0; var17 < 3; var17++) {
         for (byte var18 = -1; var18 <= 1; var18 += 2) {
            int var19 = (var17 + 1) % 3;
            int var20 = (var17 + 2) % 3;
            int var21 = 0;

            while (var21 < 4) {
               float var22 = var21 != 0 && var21 != 3 ? 1.0F : -1.0F;
               float var23 = var21 < 2 ? -1.0F : 1.0F;
               int var24 = 0;

               while (var24 < 3) {
                  var9[var15 * 3 + var24] = (var24 == 0 ? var28.x() : (var24 == 1 ? var28.y() : var28.z()))
                     + var7[var17][var24] * var18 * var8[var17]
                     + var7[var19][var24] * var22 * var18 * var8[var19]
                     + var7[var20][var24] * var23 * var8[var20];
                  var10[var15 * 3 + var24] = var7[var17][var24] * var18;
                  var24++;
                  if (false) {
                     break;
                  }
               }

               var11[var15 * 2] = var17 == 1 && var18 == 1 ? 0.005859375F : 0.001953125F;
               var11[var15 * 2 + 1] = 0.001953125F;
               var15++;
               var21++;
               if (false) {
                  break;
               }
            }

            var21 = var15 - 4;
            int[] var30 = new int[]{0, 1, 2, 0, 2, 3};

            for (int var26 : var30) {
               var14[var16++] = var21 + var26;
               if (false) {
                  break;
               }
            }
         }
      }

      var1.m$c(var9, var10, var11, var12, var13, var14);
   }

   private void k(NoBone var1) {
      if (!this.I) {
         ModelHelper2 var3 = this.y;
         var3.hips = var1.m$2("hips");
         var3.spine = var1.m$2("spine");
         var3.chest = var1.m$2("chest");
         var3.neck = var1.m$2("neck");
         var3.head = var1.m$2("head");
         this.x = var1.m$2("hairBack");
         this.D = var1.m$2("phone");
         String[] var4 = new String[]{"R", "L"};
         int var5 = 0;

         while (true) {
            if (var5 < 2) {
               var3.arm[var5] = var1.m$2("arm" + var4[var5]);
               var3.fore[var5] = var1.m$2("fore" + var4[var5]);
               if (false) {
                  break;
               }

               var3.hand[var5] = var1.m$2("hand" + var4[var5]);
               var3.thigh[var5] = var1.m$2("thigh" + var4[var5]);
               var3.shin[var5] = var1.m$2("shin" + var4[var5]);
               var3.foot[var5] = var1.m$2("foot" + var4[var5]);
               this.o[var5] = var1.m$2("hairFront" + var4[var5]);
               this.f[var5] = var1.m$2("eye" + var4[var5]);
               this.t[var5] = var1.m$2("smile" + var4[var5]);
               this.V[var5] = var1.m$2("fingers" + var4[var5]);
               this.h[var5] = var1.m$2("pinky" + var4[var5]);
               this.n[var5] = var1.m$2("thumb" + var4[var5]);
               var5++;
               if (true) {
                  continue;
               }
            }

            this.I = true;
            break;
         }
      }
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (!var2.firstPerson) {
         this.k(var1);
         ModelHelper2 var4 = this.y;
         ModelHelper2.NestedLC var5 = this.K;
         BreckieHillSkinModel.NestedLA var6 = this.m;
         var6.clear();
         var4.m$d(var1);
         if (var2.emote) {
            var4.m$j(var2, var5);
            var4.m$k(var1, var2, var5);
            var6.smile = 0.6F;

            for (int var9 = 0; var9 < 2; var9++) {
               if (var2.m$4(var9 == 0)) {
                  var6.curl[var9] = var6.pinky[var9] = 62.0F;
                  var6.thumb[var9] = 40.0F;
               }
            }

            this.k(var1, var2, var6);
         } else {
            var5.clear();
            var4.m$6(var2, var5);
            float var7 = var2.sprint * (1.0F - var2.crouch) * (1.0F - var2.airborne);
            this.k(var2, var5, var6, var7);
            this.b(var2, var5, var6);
            this.k(var2, var5);
            this.X(var2, var5, var6);
            var4.m$8(var2, var5);
            this.k(var2, var5, var6);
            var4.m$g(var5);
            var4.m$h(var2, var5);
            var4.m$7(var2, var5);

            for (int var8 = 0; var8 < 2; var8++) {
               if (var2.m$7(var8 == 0) || var2.m$0(var8 == 0)) {
                  var6.curl[var8] = var6.pinky[var8] = 62.0F;
                  var6.thumb[var8] = 40.0F;
               }
            }

            var4.m$k(var1, var2, var5);
            this.k(var1, var2, var6);
         }
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, BreckieHillSkinModel.NestedLA var3, float var4) {
      if (!(var4 <= 0.001F)) {
         int var6 = 0;

         while (true) {
            if (var6 < 2) {
               var2.arms[var6].out = ModelHelper2.m$c(var2.arms[var6].out, 3.0F, var4);
               var2.arms[var6].wristX -= 12.0F * var4;
               var3.curl[var6] = ModelHelper2.m$c(var3.curl[var6], 58.0F, var4);
               if (false) {
                  break;
               }

               var3.pinky[var6] = ModelHelper2.m$c(var3.pinky[var6], 62.0F, var4);
               var3.thumb[var6] = ModelHelper2.m$c(var3.thumb[var6], 34.0F, var4);
               var6++;
               if (true) {
                  continue;
               }
            }

            var2.headX += 7.0F * var4;
            break;
         }
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, BreckieHillSkinModel.NestedLA var3) {
      float var5 = var1.crouch * (1.0F - var1.airborne);
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper2.m$3(var1.move / 0.24F);
         float var7 = var1.phase();
         int var8 = 0;

         while (var8 < 2) {
            ModelHelper2.NestedLA var9 = var2.arms[var8];
            float var10 = var7 + (var8 == 0 ? 0.0F : (float) Math.PI);
            float var11 = (float)Math.cos(var10) * 9.0F * var6;
            var9.x = ModelHelper2.m$c(var9.x, 34.0F + var11, var5);
            var9.out = ModelHelper2.m$c(var9.out, 0.0F, var5);
            var9.twist = ModelHelper2.m$c(var9.twist, 14.0F, var5);
            var9.elbow = ModelHelper2.m$c(var9.elbow, 62.0F, var5);
            var9.wristX -= 8.0F * var5;
            var3.curl[var8] = ModelHelper2.m$c(var3.curl[var8], 38.0F, var5);
            var3.pinky[var8] = ModelHelper2.m$c(var3.pinky[var8], 38.0F, var5);
            var2.legs[var8].out += 0.25F * var5;
            var8++;
            if (false) {
               break;
            }
         }

         var2.headX += 18.0F * var5;
         var2.hipPitch -= 10.0F * var5;
         var2.spineX -= 7.0F * var5;
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      float var4 = var1.airborne * (1.0F - var1.swim) * (1.0F - var1.fly) * (1.0F - var1.ride);
      if (!(var4 <= 0.001F)) {
         float var5 = ModelHelper2.m$3(var1.verticalSpeed / 0.25F);
         float var6 = ModelHelper2.m$3(-var1.verticalSpeed / 0.35F);
         float var7 = var5 * var4;
         ModelHelper2.NestedLD var8 = var2.legs[0];
         ModelHelper2.NestedLD var9 = var2.legs[1];
         var9.up += 1.1F * var7;
         var8.up += 0.5F * var7;
         var8.forward += 0.6F * var7;
         var9.forward += 1.4F * var7;
         int var10 = 0;

         while (true) {
            if (var10 < 2) {
               ModelHelper2.NestedLA var11 = var2.arms[var10];
               var11.x = ModelHelper2.m$c(var11.x, 34.0F, var7);
               if (false) {
                  break;
               }

               var11.out = ModelHelper2.m$c(var11.out, 20.0F, var7);
               var11.elbow = ModelHelper2.m$c(var11.elbow, 58.0F, var7);
               var2.legs[var10].up -= 0.6F * var6 * var4;
               var11.out = ModelHelper2.m$c(var11.out, 14.0F, var6 * var4);
               var11.x = ModelHelper2.m$c(var11.x, 14.0F, var6 * var4);
               var11.elbow = ModelHelper2.m$c(var11.elbow, 32.0F, var6 * var4);
               var10++;
               if (true) {
                  continue;
               }
            }

            var2.chestX += 3.0F * var6 * var4;
            break;
         }
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, BreckieHillSkinModel.NestedLA var3) {
      float var4 = (1.0F - ModelHelper2.m$3(var1.move * 4.0F))
         * (1.0F - var1.airborne)
         * (1.0F - var1.crouch)
         * (1.0F - var1.swim)
         * (1.0F - var1.ride)
         * (1.0F - var1.sleep)
         * (1.0F - var1.fly);
      if (!(var4 <= 0.001F)) {
         var2.hipX += 0.22F * var4;
         var2.hipRoll -= 1.4F * var4;
         var2.chestZ += 1.2F * var4;
         var2.legs[1].out += 0.15F * var4;
         var2.legs[0].turnOut += 7.0F * var4;
         var2.legs[0].kneeOut += 4.0F * var4;
         var2.arms[0].elbow += 6.0F * var4;
         var2.headY = var2.headY + 9 * ModelHelper15.m$6(var1.time, 4.6F, 41) * var4;
         var2.headZ = var2.headZ + (float)Math.sin(var1.time * 0.47F) * 1.2F * var4;
         var3.smile = Math.max(var3.smile, 0.18F * var4);
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, BreckieHillSkinModel.NestedLA var3) {
      if (var1.showOff > 0.0F) {
         float var9 = var1.showOffTime % 9.0F;
         this.k(var2, var3, var9, X(var9, 0.0F, 2.6F) * var1.showOff);
         this.k(var1, var2, var3, var9 - 2.4F, X(var9, 2.4F, 6.2F) * var1.showOff);
         this.k(var2, var3, var9 - 6.0F, X(var9, 6.0F, 9.0F) * var1.showOff, 0, 1.0F);
      } else {
         float var5 = (1.0F - var1.airborne)
            * (1.0F - var1.crouch)
            * (1.0F - var1.swim)
            * (1.0F - var1.ride)
            * (1.0F - var1.sleep)
            * (1.0F - var1.fly);
         float var6 = var1.idle * var5 * (var1.dying > 0.0F ? 0 : 1) * (var1.using ? 0 : 1);
         if (!(var6 <= 0.001F)) {
            int var7 = ModelHelper15.m$5(var1.still, 3.0F, 7.5F, 4, 41, this.q);
            float var8 = this.q[0];
            switch (var7) {
               case 0:
                  this.X(var2, var3, var8, X(var8, 0.0F, 2.6F) * var6);
                  break;
               case 1:
                  this.k(var2, var3, var8, X(var8, 0.0F, 2.6F) * var6 * 0.9F);
                  break;
               case 2:
                  this.k(var2, var3, var8, X(var8, 0.0F, 2.5F) * var6, 1, 0.0F);
                  break;
               case 3:
                  this.b(var2, var3, var8, X(var8, 0.0F, 4.2F) * var6);
            }
         }
      }
   }

   private static void k(
      ModelHelper2.NestedLC var0,
      int var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8
   ) {
      ModelHelper2.NestedLA var9 = var0.arms[var1];
      var9.x = ModelHelper2.m$c(var9.x, var3, var2);
      var9.out = ModelHelper2.m$c(var9.out, var4, var2);
      var9.twist = ModelHelper2.m$c(var9.twist, var5, var2);
      var9.elbow = ModelHelper2.m$c(var9.elbow, var6, var2);
      var9.wristX = ModelHelper2.m$c(var9.wristX, var7, var2);
      var9.wristZ = ModelHelper2.m$c(var9.wristZ, var8, var2);
   }

   private void X(ModelHelper2.NestedLC var1, BreckieHillSkinModel.NestedLA var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var5 = ModelHelper15.m$9((var3 - 0.7F) / 0.8F);
         k(var1, 0, var4, ModelHelper2.m$c(50.0F, 44.0F, var5), 36.0F, -30.0F, 164.0F, -10.0F, 34.0F);
         var1.headZ += 9.0F * var4;
         var1.headY -= 8.0F * var4;
         var1.chestZ -= 2.0F * var4;
         var2.frontX[0] = var2.frontX[0] - 7.0F * var5 * var4;
         var2.frontZ[0] = var2.frontZ[0] - 5.0F * var5 * var4;
         var2.curl[0] = ModelHelper2.m$c(var2.curl[0], 30.0F, var4);
         var2.pinky[0] = ModelHelper2.m$c(var2.pinky[0], 34.0F, var4);
         var2.smile = Math.max(var2.smile, 0.5F * var4);
      }
   }

   private void k(ModelHelper2.NestedLC var1, BreckieHillSkinModel.NestedLA var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var5 = ModelHelper15.m$9(var3 / 0.5F);
         float var6 = ModelHelper15.m$9((var3 - 0.62F) / 0.28F);
         float var7 = ModelHelper15.m$9((var3 - 1.3F) / 0.8F);
         float var8 = var5 * (1.0F - var6);
         float var9 = var6 * (1.0F - var7);
         var1.headX += (-13.0F * var8 + 20.0F * var9) * var4;
         var1.headY += (20.0F * var8 - 22.0F * var9) * var4;
         var1.headZ += (10.0F * var8 - 8.0F * var9) * var4;
         var1.chestY += (9.0F * var8 - 10.0F * var9) * var4;
         var1.chestX += 4.0F * var9 * var4;
         var1.look = ModelHelper2.m$c(var1.look, 0.3F, var4);
         k(
            var1,
            0,
            var4 * (1.0F - var7),
            ModelHelper2.m$c(66.0F, 60.0F, var6),
            16.0F + 10.0F * var6,
            -44.0F - 12.0F * var6,
            ModelHelper2.m$c(148.0F, 136.0F, var6),
            -14.0F,
            8.0F
         );
         var2.curl[0] = ModelHelper2.m$c(var2.curl[0], 12.0F, var4);
         var2.pinky[0] = ModelHelper2.m$c(var2.pinky[0], 12.0F, var4);
         var2.hairX += (5.0F * var8 - 26.0F * var9) * var4;
         var2.hairZ += (-9.0F * var8 + 12.0F * var9) * var4;
         var2.frontX[0] = var2.frontX[0] + (4.0F * var8 - 20.0F * var9) * var4;
         var2.frontZ[0] = var2.frontZ[0] - 16.0F * var9 * var4;
         var2.frontX[1] = var2.frontX[1] + (4.0F * var8 - 10.0F * var9) * var4;
         var2.smile = Math.max(var2.smile, 0.8F * var6 * var4);
      }
   }

   private void k(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, BreckieHillSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper15.m$9((var4 - 1.75F) / 0.3F);
         float var7 = ModelHelper15.m$7(var4, 1.3F, 0.26F) + ModelHelper15.m$7(var4, 3.0F, 0.26F);
         k(var2, 1, var5, 92.0F, 4.0F, -14.0F, 55.0F - 6.0F * var7, 0.0F, 0.0F);
         var3.roll[1] = ModelHelper2.m$c(var3.roll[1], -96.0F, var5);
         var3.curl[1] = ModelHelper2.m$c(var3.curl[1], 12.0F, var5);
         var3.pinky[1] = ModelHelper2.m$c(var3.pinky[1], 12.0F, var5);
         var3.thumb[1] = ModelHelper2.m$c(var3.thumb[1], 34.0F, var5);
         var3.phone = Math.max(var3.phone, var5);
         k(var2, 0, var5, 52.0F, 4.0F, 16.0F, 134.0F, -10.0F, 0.0F);
         var3.roll[0] = ModelHelper2.m$c(var3.roll[0], 70.0F, var5);
         var3.curl[0] = ModelHelper2.m$c(var3.curl[0], 0.0F, var5);
         var3.pinky[0] = ModelHelper2.m$c(var3.pinky[0], 95.0F, var5);
         var3.thumb[0] = ModelHelper2.m$c(var3.thumb[0], 70.0F, var5);
         var2.headY = var2.headY - ModelHelper2.m$c(16.0F, 22.0F, var6) * var5;
         var2.headX = var2.headX + ModelHelper2.m$c(6.0F, 3.0F, var6) * var5;
         var2.headZ = var2.headZ + ModelHelper2.m$c(-10.0F, 5.0F, var6) * var5;
         var2.chestZ = var2.chestZ + ModelHelper2.m$c(-3.0F, 2.0F, var6) * var5;
         var2.chestY -= 8.0F * var5;
         var2.hipX = var2.hipX + ModelHelper2.m$c(0.25F, -0.2F, var6) * var5;
         var2.hipRoll = var2.hipRoll + ModelHelper2.m$c(-1.5F, 1.2F, var6) * var5;
         var2.look = ModelHelper2.m$c(var2.look, 0.25F, var5);
         var3.hairZ = var3.hairZ + ModelHelper2.m$c(3.0F, -2.0F, var6) * var5;
         var3.smile = Math.max(var3.smile, var5);
      }
   }

   private void k(
      ModelHelper2.NestedLC var1, BreckieHillSkinModel.NestedLA var2, float var3, float var4, int var5, float var6
   ) {
      if (!(var4 <= 0.001F)) {
         float var8 = (float)Math.sin(var3 * Math.PI * 2.0 * 2.1F);
         float var9 = ModelHelper2.m$c(58.0F, 14.0F, var6);
         float var10 = ModelHelper2.m$c(50.0F, 136.0F, var6);
         float var11 = ModelHelper2.m$c(118.0F, 26.0F, var6) + var8 * ModelHelper2.m$c(10.0F, 26.0F, var6);
         k(var1, var5, var4, var9, var10, ModelHelper2.m$c(-30.0F, 0.0F, var6), var11, 0.0F, 16.0F * var8);
         var2.curl[var5] = ModelHelper2.m$c(var2.curl[var5], 4.0F, var4);
         var2.pinky[var5] = ModelHelper2.m$c(var2.pinky[var5], 4.0F, var4);
         float var12 = var5 == 0 ? -1.0F : 1.0F;
         var1.chestZ = var1.chestZ - var12 * ModelHelper2.m$c(2.0F, 5.0F, var6) * var4;
         var1.headZ = var1.headZ + var12 * ModelHelper2.m$c(3.0F, 6.0F, var6) * var4;
         float var13 = Math.abs((float)Math.sin(var3 * Math.PI * 2.1F)) * var6;
         var1.hipY += 0.35F * var13 * var4;

         for (int var14 = 0; var14 < 2; var14++) {
            var1.legs[var14].footPitch = ModelHelper2.m$c(var1.legs[var14].footPitch, -10.0F * var13, var4);
         }

         var2.hairZ += 3.0F * var8 * var6 * var4;
         var2.smile = Math.max(var2.smile, var4);
      }
   }

   private void b(ModelHelper2.NestedLC var1, BreckieHillSkinModel.NestedLA var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var5 = (float)Math.sin(var3 * Math.PI * 2.0 * 1.3F);
         k(var1, 1, var4, 38.0F, -6.0F, 8.0F, 96.0F, 0.0F, 0.0F);
         var2.roll[1] = ModelHelper2.m$c(var2.roll[1], -82.0F, var4);
         var2.curl[1] = ModelHelper2.m$c(var2.curl[1], 12.0F, var4);
         var2.pinky[1] = ModelHelper2.m$c(var2.pinky[1], 12.0F, var4);
         var2.thumb[1] = ModelHelper2.m$c(var2.thumb[1], 30.0F + 12.0F * var5, var4);
         var2.phone = Math.max(var2.phone, var4);
         k(var1, 0, var4, 34.0F, -14.0F, 44.0F, 88.0F + 4.0F * var5, -14.0F, 0.0F);
         var2.curl[0] = ModelHelper2.m$c(var2.curl[0], 16.0F, var4);
         var2.pinky[0] = ModelHelper2.m$c(var2.pinky[0], 56.0F, var4);
         var1.headX -= 18.0F * var4;
         var1.headY += 6.0F * var4;
         var1.chestX -= 3.0F * var4;
         var1.look = ModelHelper2.m$c(var1.look, 0.2F, var4);
         float var6 = ModelHelper15.m$9((var3 - 2.0F) / 0.3F) * (1.0F - ModelHelper15.m$9((var3 - 3.1F) / 0.4F));
         var1.chestX = var1.chestX + 2.5F * var6 * (float)Math.abs(Math.sin(var3 * 13.0F)) * var4;
         var2.smile = Math.max(var2.smile, Math.max(0.2F, var6) * var4);
      }
   }

   private void k(NoBone var1, ModelHelper8 var2, BreckieHillSkinModel.NestedLA var3) {
      float var5 = var2.time;
      ModelHelper2 var6 = this.y;
      float var7 = var2.sprint * (1.0F - var2.crouch);
      float var8 = ModelHelper2.m$3(var2.move * 1.2F) * (1.0F - var2.airborne);
      float var9 = var2.swim;
      float var10 = (float)Math.sin(var2.phase() * 2.0F) * var8;
      float var11 = -(4.0F * var8 + 7.0F * var7) * (1.0F - var9)
         - 9.0F * ModelHelper2.m$3(-var2.verticalSpeed / 0.6F) * var2.airborne
         + 5.0F * var2.hurt * var2.hurt
         + 1.4F * var10
         + 0.8F * (float)Math.sin(var5 * 1.1F)
         + var3.hairX;
      float var12 = -7.0F * var2.turn
         + 1.1F * (float)Math.sin(var5 * 0.8F + 1.0F)
         + 1.2F * (float)Math.cos(var2.phase()) * var8
         + var3.hairZ;
      float var13 = k(var2.memory.m$1(this, 0, var11, var5, 2.8F, 0.42F), -24.0F, 5.0F);
      float var14 = k(var2.memory.m$1(this, 1, var12, var5, 2.4F, 0.42F), -13.0F, 13.0F);
      var1.m$c(this.x, var13, 0.0F, var14);
      int var15 = 0;

      while (var15 < 2) {
         float var16 = -(3.0F * var8 + 5.0F * var7) * (1.0F - var9)
            + 1.8F * var10
            - 6.0F * ModelHelper2.m$3(-var2.verticalSpeed / 0.6F) * var2.airborne
            + 0.7F * (float)Math.sin(var5 * 1.3F + var15 * 1.7F)
            + var3.frontX[var15];
         float var17 = -5.0F * var2.turn + var3.frontZ[var15] + (var15 == 0 ? -1 : 1) * 0.5F * var8;
         var16 = k(var2.memory.m$1(this, 2 + var15, var16, var5, 3.2F, 0.45F), -24.0F, 7.0F);
         var17 = k(var2.memory.m$1(this, 4 + var15, var17, var5, 3.2F, 0.45F), -15.0F, 15.0F);
         var1.m$c(this.o[var15], var16, 0.0F, var17);
         float var18 = var15 == 0 ? 1.0F : -1.0F;
         var1.m$c(var6.hand[var15], 0.0F, var3.roll[var15], 0.0F);
         var1.m$c(this.V[var15], 0.0F, 0.0F, var18 * var3.curl[var15]);
         var1.m$c(this.h[var15], 0.0F, 0.0F, var18 * var3.pinky[var15]);
         var1.m$c(this.n[var15], 0.0F, var18 * var3.thumb[var15] * 0.6F, var18 * var3.thumb[var15]);
         var15++;
         if (false) {
            break;
         }
      }

      float var20 = var2.memory.m$1(this, 6, -var2.turn * 3.0F, var5, 2.2F, 0.5F);
      var1.m$c(var6.chest, 0.0F, 0.0F, var20 * (1.0F - var9));
      var1.scale(this.D, var3.phone > 0.02F ? ModelHelper15.m$9(var3.phone * 2.5F) : 0.0F);
      float var22 = ModelHelper15.m$0(var5, 3.8F, 41);
      float var24 = Math.max(var22, Math.max(var2.sleep, var2.dying > 0.0F ? 1.0F : 0.0F));
      var24 = Math.max(var24, Math.max(0.7F * var2.hurt, 0.22F * var3.smile));
      int var26 = 0;

      while (var26 < 2) {
         var1.scale(this.f[var26], 1.0F, 1.0F - 0.86F * var24, 1.0F);
         var26++;
         if (false) {
            break;
         }
      }

      float var27 = var2.memory.m$1(this, 7, var3.smile, var5, 5.0F, 0.9F);
      int var19 = 0;

      while (var19 < 2) {
         var1.m$9(this.t[var19], (var19 == 0 ? -1 : 1) * 0.05F * var27, 0.075F * var27, 0.0F);
         var19++;
         if (false) {
            break;
         }
      }
   }

   private static float X(float var0, float var1, float var2) {
      return ModelHelper15.m$b(var0, var1, var2, 0.35F, 0.4F);
   }

   private static float k(float var0, float var1, float var2) {
      return var0 < var1 ? var1 : (var0 > var2 ? var2 : var0);
   }

   @Override
   public int m$1(boolean var1) {
      NoBone var2 = this.m$f();
      this.k(var2);
      return this.y.arm[var1 ? 0 : 1];
   }

   private static final class NestedLA {
      float smile;
      float phone;
      final float[] roll = new float[2];
      final float[] curl = new float[2];
      final float[] pinky = new float[2];
      final float[] thumb = new float[2];
      float hairX;
      float hairZ;
      final float[] frontX = new float[2];
      final float[] frontZ = new float[2];

      void clear() {
         this.smile = this.phone = this.hairX = this.hairZ = 0.0F;
         boolean var1 = false;
         int var2 = 0;

         while (var2 < 2) {
            this.roll[var2] = 0.0F;
            this.curl[var2] = this.pinky[var2] = 18.0F;
            this.thumb[var2] = 12.0F;
            this.frontX[var2] = this.frontZ[var2] = 0.0F;
            var2++;
            if (var1) {
               break;
            }
         }
      }
   }
}
