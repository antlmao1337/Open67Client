package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.MissingModelAsset;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.ModelRecord;
import com.sixtyseven.skins.model.NoBone;

public final class SixSevenSkinModel extends ModelHelper16 {
   private int E;
   private int Z;
   private final int[] C = new int[2];
   private final int[] w = new int[2];
   private final int[] Q = new int[2];
   private final int[] L = new int[2];
   private final int[] z = new int[2];
   private final int[] F = new int[2];
   private final int[] s = new int[2];
   private final int[] u = new int[2];
   private final int[] A = new int[2];
   private final ModelRecord[] y = new ModelRecord[2];
   private final ModelRecord[] K = new ModelRecord[2];
   private final ModelHelper2 I = new ModelHelper2();
   private final ModelHelper2.NestedLC x = new ModelHelper2.NestedLC();
   private final float[] D = new float[1];
   private static final int o = 0;
   private static final int f = 1;
   private static final int t = 2;
   private static final int V = 3;
   private static final int h = 4;
   private static final int n = 5;
   private static final int q = 7;
   private final SixSevenSkinModel.NestedLA m = new SixSevenSkinModel.NestedLA();

   public SixSevenSkinModel() {
      super(
         "six_seven",
         "Six Seven",
         ModelHelper16.EnumLA.BRAINROT,
         "67 from Steal a Brainrot: the blue digits on two legs, doing the six seven hands."
      );
      ModelHelper2.NestedLE var1 = this.I.style;
      var1.stride = 3.6F;
      var1.lift = 1.6F;
      var1.bob = 0.7F;
      var1.bounce = 1.0F;
      var1.sway = 0.35F;
      var1.roll = 4.0F;
      var1.twist = 6.0F;
      var1.lean = 2.0F;
      var1.armSwing = 26.0F;
      var1.armOut = 3.0F;
      var1.elbow = 24.0F;
      var1.elbowSwing = 16.0F;
      var1.heelToe = 14.0F;
      var1.steady = 0.0F;
      var1.runStride = 5.2F;
      var1.runLift = 3.4F;
      var1.runBob = 0.9F;
      var1.runLean = 14.0F;
      var1.runArmSwing = 60.0F;
      var1.runElbow = 55.0F;
      var1.runTwist = 9.0F;
      var1.crouchDrop = 1.7F;
      var1.crouchLean = 12.0F;
      var1.crouchKneeOut = 3.0F;
      var1.squash = 2.4F;
      var1.tuck = 0.9F;
   }

   @Override
   public int m$4() {
      return 256;
   }

   @Override
   public float m$b() {
      return 0.83F;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/six_seven.s67");
      NoBone var3 = var1.m$f();
      this.E = var3.m$2("hips");
      this.Z = var3.m$2("body");
      String[] var4 = new String[]{"six", "seven"};
      String[] var5 = new String[]{"Right", "Left"};
      int var6 = 0;

      while (var6 < 2) {
         this.C[var6] = var3.m$2(var4[var6]);
         this.w[var6] = var3.m$2(var4[var6] + "_block");
         this.Q[var6] = var3.m$2(var6 == 0 ? "eye6" : "eye7");
         this.L[var6] = var3.m$2(var6 == 0 ? "pupil6" : "pupil7");
         this.z[var6] = var3.m$2(var5[var6] + "Arm");
         this.F[var6] = var3.m$2(var5[var6] + "Hand");
         this.s[var6] = var3.m$2(var5[var6] + "Index");
         this.u[var6] = var3.m$2(var5[var6] + "Fingers");
         this.A[var6] = var3.m$2(var5[var6] + "Thumb");
         ModelRecord var7 = var3.m$4(this.C[var6]);
         this.y[var6] = var3.m$4(this.Q[var6]).sub(var7);
         this.K[var6] = var3.m$4(this.z[var6]).sub(var7);
         ModelHelper2 var8 = this.I;
         var8.thigh[var6] = var3.m$2(var5[var6] + "Leg");
         var8.shin[var6] = var3.m$2(var5[var6] + "Shin");
         var8.foot[var6] = var3.m$2(var5[var6] + "Foot");
         var8.arm[var6] = this.z[var6];
         var8.fore[var6] = var3.m$2(var5[var6] + "ForeArm");
         var8.hand[var6] = this.F[var6];
         var6++;
         if (false) {
            break;
         }
      }

      this.I.hips = this.E;
      this.I.chest = this.Z;
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (!var2.firstPerson) {
         ModelHelper2 var3 = this.I;
         ModelHelper2.NestedLC var4 = this.x;
         SixSevenSkinModel.NestedLA var5 = this.m;
         var5.clear();
         var3.m$d(var1);
         if (var2.emote) {
            var3.m$j(var2, var4);
            var4.look = 0.0F;
            var4.breath = 0.0F;
            var3.m$k(var1, var2, var4);
            var5.spread = 2.0F * (float)Math.sin(var2.time * 8.0F);
            this.k(var1, var2, var5);
         } else {
            var4.clear();
            var3.m$6(var2, var4);
            var4.breath = 0.0F;
            this.k(var2, var4, var5);
            this.b(var2, var4, var5);
            var3.m$8(var2, var4);
            this.l(var2, var4, var5);
            float var6 = k(var2.m$h(0), -70.0F, 70.0F);
            float var7 = k(var2.m$g(0), -60.0F, 60.0F);
            var4.look = 0.0F;
            var4.chestY += var6 * 0.25F;
            var4.chestX += var7 * 0.1F;
            var5.lookX -= var6 / 70.0F * 0.9F;
            var5.lookY += var7 / 60.0F * 0.8F;
            var3.m$g(var4);
            var3.m$h(var2, var4);
            this.X(var2, var4, var5);
            var3.m$7(var2, var4);
            var3.m$k(var1, var2, var4);
            this.k(var1, var2, var5);
         }
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenSkinModel.NestedLA var3) {
      float var5 = 1.0F - var1.airborne;
      float var6 = ModelHelper2.m$3(var1.move / ModelHelper2.m$c(0.8F, 0.24F, var1.crouch)) * var5;
      if (!(var6 <= 0.001F)) {
         float var7 = var1.sprint * (1.0F - var1.crouch) * var5;
         float var8 = var1.phase();
         float var9 = (float)Math.sin(var8);
         float var10 = 1.0F - Math.abs(var9);
         var3.spread += var6 * (1.2F + 2.6F * var10 * var10) * (1.0F + var7);
         var3.seesaw += var9 * 0.25F * var6 * (1.0F + var7 * 1.5F);
         if (var7 > 0.001F) {
            int var11 = 0;

            while (var11 < 2) {
               ModelHelper2.NestedLA var12 = var2.arms[var11];
               float var13 = var11 == 0 ? 1.0F : -1.0F;
               float var14 = (float)Math.cos(var8) * var13;
               var12.out = ModelHelper2.m$c(var12.out, 34.0F + 12.0F * Math.abs(var14), var7);
               var12.x = ModelHelper2.m$c(var12.x, 42.0F * var14 + 6.0F, var7);
               var12.elbow = ModelHelper2.m$c(var12.elbow, 34.0F + 30.0F * Math.max(0.0F, var14), var7);
               ModelHelper2.NestedLD var15 = var2.legs[var11];
               float var16 = var8 + (var11 == 0 ? 0.0F : (float) Math.PI);
               var15.up = var15.up + Math.max(0.0F, (float)Math.sin(var16)) * 0.7F * var7;
               var15.forward = var15.forward + Math.max(0.0F, (float)Math.sin(var16)) * 0.5F * var7;
               var11++;
               if (false) {
                  break;
               }
            }

            var2.chestZ += 3.0F * var9 * var7;
            var3.squash -= 0.03F * var10 * var7;
         }
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenSkinModel.NestedLA var3) {
      float var5 = var1.crouch * (1.0F - var1.airborne);
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper2.m$3(var1.move / 0.24F);
         float var7 = var1.phase();
         int var8 = 0;

         while (var8 < 2) {
            ModelHelper2.NestedLA var9 = var2.arms[var8];
            float var10 = (float)Math.sin(var7 * 2.0F + var8 * 1.7F) * 6.0F * var6;
            var9.x = ModelHelper2.m$c(var9.x, 52.0F + var10, var5);
            var9.out = ModelHelper2.m$c(var9.out, -6.0F, var5);
            var9.elbow = ModelHelper2.m$c(var9.elbow, 62.0F - var10, var5);
            var9.wristX = ModelHelper2.m$c(var9.wristX, -38.0F, var5);
            ModelHelper2.NestedLD var11 = var2.legs[var8];
            var11.up *= 1.0F - 0.45F * var5;
            var11.footPitch = ModelHelper2.m$c(var11.footPitch, -8.0F * var6, var5);
            var8++;
            if (false) {
               break;
            }
         }

         var2.hipY += 0.2F * var5;
         var3.lookX = var3.lookX + (float)Math.sin(var1.time * 1.9F) * 0.9F * var5;
         var3.lookY -= 0.25F * var5;
         var3.spread -= 1.2F * var5;
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenSkinModel.NestedLA var3) {
      float var4 = var1.airborne * (1.0F - var1.swim) * (1.0F - var1.fly) * (1.0F - var1.ride);
      if (!(var4 <= 0.001F)) {
         float var5 = ModelHelper2.m$3(var1.verticalSpeed / 0.25F);
         float var6 = ModelHelper2.m$3(-var1.verticalSpeed / 0.35F);
         var3.squash += 0.08F * var5 * var4;
         var3.spread += (2.5F * var5 + 3.0F * var6) * var4;
         float var7 = ModelHelper15.m$9((var1.air - 0.6F) / 0.4F) * var6 * var4;
         var3.wide += 0.3F * var4 + var7;
         var3.lookY += 0.5F * var7 - 0.3F * var6 * var4;
      }
   }

   private void l(ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenSkinModel.NestedLA var3) {
      if (var1.showOff > 0.0F) {
         this.X(var1, var2, var3, var1.showOffTime % 8.4F, var1.showOff);
      } else {
         float var5 = (1.0F - var1.airborne)
            * (1.0F - var1.crouch)
            * (1.0F - var1.swim)
            * (1.0F - var1.ride)
            * (1.0F - var1.sleep)
            * (1.0F - var1.fly);
         float var6 = var1.idle * var5 * (var1.dying > 0.0F ? 0 : 1) * (1.0F - var1.hurt);
         if (!(var6 <= 0.001F)) {
            int var7 = ModelHelper15.m$5(var1.still, 3.0F, 6.5F, 5, 67, this.D);
            float var8 = this.D[0];
            switch (var7) {
               case 0:
               case 3:
                  float var9 = ModelHelper15.m$b(var8, 0.0F, 2.9F, 0.4F, 0.45F) * var6;
                  this.k(var1, var2, var3, (float)(var8 * Math.PI * 2.0 * 1.7F), 1.0F, var9);
                  break;
               case 1:
                  this.X(var2, var3, var8, ModelHelper15.m$b(var8, 0.0F, 3.0F, 0.35F, 0.45F) * var6);
                  break;
               case 2:
                  this.k(var1, var2, var3, var8, ModelHelper15.m$b(var8, 0.0F, 2.6F, 0.3F, 0.4F) * var6);
                  break;
               case 4:
                  this.k(var2, var3, var8, ModelHelper15.m$b(var8, 0.0F, 2.8F, 0.4F, 0.45F) * var6);
            }
         }
      }
   }

   private void k(
      ModelHelper8 var1,
      ModelHelper2.NestedLC var2,
      SixSevenSkinModel.NestedLA var3,
      float var4,
      float var5,
      float var6
   ) {
      if (!(var6 <= 0.001F)) {
         float var8 = (float)Math.sin(var4);
         int var9 = 0;

         while (var9 < 2) {
            float var10 = var9 == 0 ? 1.0F : -1.0F;
            float var11 = var8 * var10 * var5;
            ModelHelper2.NestedLA var12 = var2.arms[var9];
            var12.x = ModelHelper2.m$c(var12.x, 8.0F + 6.0F * var11, var6);
            var12.out = ModelHelper2.m$c(var12.out, -9.0F, var6);
            var12.twist = ModelHelper2.m$c(var12.twist, 0.0F, var6);
            var12.elbow = ModelHelper2.m$c(var12.elbow, 80.0F + 19.0F * var11, var6);
            var12.wristX = ModelHelper2.m$c(var12.wristX, -9.0F * var11, var6);
            var12.wristZ = ModelHelper2.m$c(var12.wristZ, 0.0F, var6);
            var9++;
            if (false) {
               break;
            }
         }

         k(var3, var6);
         var2.hipY = var2.hipY - 0.45F * Math.abs(var8) * var5 * var6;
         var2.chestZ -= 3.0F * var8 * var5 * var6;
         var3.seesaw += 0.45F * var8 * var5 * var6;
         var3.lookX -= 0.45F * var8 * var6;
         var3.lookY -= 0.2F * var6;
      }
   }

   private void X(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenSkinModel.NestedLA var3, float var4, float var5
   ) {
      float var7 = ModelHelper15.m$9(var4 / 0.5F) * (1.0F - ModelHelper15.m$9((var4 - 5.7F) / 0.35F));
      float var8 = k(var4 - 0.5F, 0.0F, 5.2F);
      float var9 = 1.3F;
      float var10 = 4.6F;
      float var11 = (float)((Math.PI * 2) * (var9 * var8 + (var10 - var9) * var8 * var8 / 10.4F));
      float var12 = var9 + (var10 - var9) * var8 / 5.2F;
      float var13 = 1.15F - 0.35F * (var12 - var9) / (var10 - var9);
      this.k(var1, var2, var3, var11, var13, var7 * var5);
      boolean var6 = false;
      float var14 = Math.abs((float)Math.sin(var11));
      var2.hipY += (0.3F + 0.5F * (var12 - var9) / (var10 - var9)) * var14 * var7 * var5;
      var2.chestX += 3.0F * var7 * var5;
      var3.wide += 0.35F * var7 * var5 * (var12 - var9) / (var10 - var9);
      float var15 = ModelHelper15.m$2(var4 / 0.45F);
      this.k(var2, 1.6F * var15 * var5);
      float var16 = ModelHelper15.m$9((var4 - 5.75F) / 0.8F);
      float var17 = ModelHelper15.m$2((var4 - 5.7F) / 0.9F);
      var3.spin += 360.0F * var16 * var5;
      this.k(var2, 2.6F * var17 * var5);
      int var18 = 0;

      while (true) {
         if (var18 < 2) {
            ModelHelper2.NestedLA var19 = var2.arms[var18];
            var19.out = ModelHelper2.m$c(var19.out, 70.0F, var17 * var5);
            if (var6) {
               break;
            }

            var19.elbow = ModelHelper2.m$c(var19.elbow, 20.0F, var17 * var5);
            var19.x = ModelHelper2.m$c(var19.x, 10.0F, var17 * var5);
            var18++;
            if (!var6) {
               continue;
            }
         }

         var3.spread += 6.0F * var17 * var5;
         break;
      }

      float var22 = ModelHelper15.m$b(var4, 6.4F, 8.25F, 0.2F, 0.4F) * var5;
      float var23 = ModelHelper15.m$2((var4 - 6.4F) / 0.35F);
      var2.hipY -= 0.9F * var23 * var5;
      if (var22 > 0.001F) {
         ModelHelper2.NestedLA var20 = var2.arms[0];
         var20.x = ModelHelper2.m$c(var20.x, 86.0F, var22);
         var20.out = ModelHelper2.m$c(var20.out, -15.0F, var22);
         var20.elbow = ModelHelper2.m$c(var20.elbow, 4.0F, var22);
         var20.wristX = ModelHelper2.m$c(var20.wristX, -4.0F, var22);
         var20.twist = ModelHelper2.m$c(var20.twist, 0.0F, var22);
         ModelHelper2.NestedLA var21 = var2.arms[1];
         var21.x = ModelHelper2.m$c(var21.x, 16.0F, var22);
         var21.out = ModelHelper2.m$c(var21.out, 14.0F, var22);
         var21.elbow = ModelHelper2.m$c(var21.elbow, 78.0F, var22);
         var3.palms[1] = Math.max(var3.palms[1], var22);
         var3.point[0] = var22;
         var2.chestX += 6.0F * var22;
         var2.chestY -= 5.0F * var22;
         var2.chestZ += 4.0F * var22;
         var3.wide += 0.6F * var22;
         var3.lookX -= 0.3F * var22;
         var3.squash += 0.04F * var22;
      }
   }

   private void k(ModelHelper2.NestedLC var1, float var2) {
      if (!(var2 <= 0.001F)) {
         var1.hipY += var2;
         int var4 = 0;

         while (var4 < 2) {
            var1.legs[var4].up += var2 * 0.85F;
            var1.legs[var4].footPitch -= 8.0F * var2;
            var4++;
            if (false) {
               break;
            }
         }
      }
   }

   private void X(ModelHelper2.NestedLC var1, SixSevenSkinModel.NestedLA var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var5 = ModelHelper15.m$9((var3 - 0.1F) / 0.45F) - 2.0F * ModelHelper15.m$9((var3 - 1.3F) / 0.5F);
         float var6 = ModelHelper15.m$9(var3 / 0.25F) - 2.0F * ModelHelper15.m$9((var3 - 1.15F) / 0.25F);
         var1.chestY += 18.0F * var5 * var4;
         var1.chestZ -= 2.0F * var5 * var4;
         var2.lookX -= var6 * var4;
         var2.spread = var2.spread + 1.5F * Math.abs(var5) * var4;
      }
   }

   private void k(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         float var7 = (float)Math.max(0.0, Math.sin(var4 * Math.PI * 2.0 * 2.6F));
         ModelHelper2.NestedLD var8 = var2.legs[1];
         var8.footPitch += 22.0F * var7 * var5;
         var8.up += 0.25F * var7 * var5;
         var2.hipX -= 0.3F * var5;
         float var9 = ModelHelper15.m$2((var4 - 0.7F) / 1.3F);
         int var10 = 0;

         while (true) {
            if (var10 < 2) {
               ModelHelper2.NestedLA var11 = var2.arms[var10];
               var11.x = ModelHelper2.m$c(var11.x, 8.0F, var9 * var5);
               var11.out = ModelHelper2.m$c(var11.out, 22.0F, var9 * var5);
               if (false) {
                  break;
               }

               var11.elbow = ModelHelper2.m$c(var11.elbow, 70.0F, var9 * var5);
               var10++;
               if (true) {
                  continue;
               }
            }

            k(var3, var9 * var5);
            var2.hipY += 0.35F * var9 * var5;
            var3.seesaw += 0.15F * var7 * var5;
            var3.lookY += 0.35F * var9 * var5;
            var3.lookX += 0.5F * var9 * var5;
            break;
         }
      }
   }

   private void k(ModelHelper2.NestedLC var1, SixSevenSkinModel.NestedLA var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         ModelHelper2.NestedLA var5 = var1.arms[0];
         var5.x = ModelHelper2.m$c(var5.x, 40.0F, var4);
         var5.out = ModelHelper2.m$c(var5.out, 14.0F, var4);
         var5.elbow = ModelHelper2.m$c(var5.elbow, 95.0F, var4);
         float var6 = ModelHelper15.m$9((var3 - 0.9F) / 0.3F) - ModelHelper15.m$9((var3 - 1.7F) / 0.3F);
         var2.palms[0] = var4 * (1.0F - 2.0F * var6);
         var1.chestY -= 8.0F * var4;
         var1.chestX += 3.0F * var4;
         var2.lookX -= 0.7F * var4;
         var2.lookY -= 0.15F * var4;
         var2.squint = Math.max(var2.squint, 0.25F * var4);
      }
   }

   private void k(NoBone var1, ModelHelper8 var2, SixSevenSkinModel.NestedLA var3) {
      float var5 = var2.time;
      float var6 = ModelHelper2.m$9(var2) * (0.35F + 0.65F * var2.impact);
      float var7 = (float)Math.sin(var5 * 1.55F) * (1.0F - var2.move) * (1.0F - var2.dying);
      float var8 = 1.0F + var3.squash - 0.2F * var6 - 0.06F * var2.hurt * var2.hurt;
      float var9 = k(var2.memory.m$1(this, 0, var8, var5, 4.5F, 0.32F), 0.8F, 1.18F);
      var9 += 0.006F * var7;
      float var10 = 1.0F / (float)Math.sqrt(var9);
      float var11 = var3.spread + 7.0F * var6 + 6.0F * var2.hurt;
      float var12 = k(var2.memory.m$1(this, 1, var11, var5, 3.2F, 0.22F), -3.0F, 12.0F);
      float var13 = var2.memory.m$1(this, 4, -var2.turn * 4.0F, var5, 2.5F, 0.4F) * (1.0F - var2.swim);
      int var14 = 0;

      while (var14 < 2) {
         float var15 = var14 == 0 ? 1.0F : -1.0F;
         var1.m$c(this.C[var14], 0.0F, 0.0F, var15 * var12 + var13);
         var1.m$9(this.C[var14], 0.0F, var15 * var3.seesaw, 0.0F);
         var1.scale(this.w[var14], var10, var9, var10);
         ModelRecord var16 = this.y[var14];
         var1.m$9(this.Q[var14], var16.x() * (var10 - 1.0F), var16.y() * (var9 - 1.0F), var16.z() * (var10 - 1.0F));
         ModelRecord var17 = this.K[var14];
         var1.m$9(this.z[var14], var17.x() * (var10 - 1.0F), var17.y() * (var9 - 1.0F), var17.z() * (var10 - 1.0F));
         var14++;
         if (false) {
            break;
         }
      }

      if (var3.spin != 0.0F) {
         var1.m$c(0, 0.0F, var3.spin, 0.0F);
      }

      float var26 = ModelHelper15.m$0(var5, 3.6F, 67);
      float var27 = Math.max(var26, Math.max(var2.sleep, var2.dying > 0.0F ? 1.0F : 0.0F));
      var27 = Math.max(var27, Math.max(var3.squint, var2.hurt * 0.85F));
      float var29 = (1.0F - 0.9F * var27) * (1.0F + 0.12F * Math.min(1.0F, var3.wide));
      float var30 = 1.0F + 0.08F * Math.min(1.0F, var3.wide);
      float var18 = var2.memory
         .m$1(this, 2, k(var3.lookX + 0.45F * ModelHelper15.m$6(var5, 3.8F, 67), -1.0F, 1.0F), var5, 5.0F, 0.75F);
      float var19 = var2.memory.m$1(this, 3, k(var3.lookY, -1.0F, 1.0F), var5, 5.0F, 0.75F);
      int var20 = 0;

      while (true) {
         if (var20 >= 2) {
            var20 = 0;
            break;
         }

         var1.scale(this.Q[var20], var30, var29, 1.0F);
         var1.m$9(this.L[var20], var18 * 0.62F, var19 * 0.5F, 0.0F);
         if (false) {
            break;
         }

         var20++;
      }

      for (; var20 < 2; var20++) {
         float var21 = var20 == 0 ? 1.0F : -1.0F;
         float var22 = var2.memory.m$1(this, 7 + var20, var3.palms[var20], var5, 6.0F, 0.8F);
         float var23 = var2.memory
            .m$1(this, 5 + var20, var2.move * (float)Math.cos(var2.phase()) * var21, var5, 3.0F, 0.35F);
         var1.m$c(this.F[var20], 10.0F * var23 * (1.0F - Math.abs(var22)), -var21 * 90.0F * var22, 0.0F);
         float var24 = var3.point[var20];
         if (var24 > 0.001F) {
            var1.m$c(this.u[var20], 0.0F, 0.0F, var21 * 95.0F * var24);
            var1.m$c(this.A[var20], -40.0F * var24, 0.0F, var21 * 50.0F * var24);
         }
      }
   }

   private static void k(SixSevenSkinModel.NestedLA var0, float var1) {
      int var3 = 0;

      while (var3 < 2) {
         var0.palms[var3] = Math.max(var0.palms[var3], var1);
         var3++;
         if (false) {
            break;
         }
      }
   }

   private static float k(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   @Override
   public int m$1(boolean var1) {
      this.m$f();
      return this.z[var1 ? 0 : 1];
   }

   private static final class NestedLA {
      float squash;
      float spread;
      float seesaw;
      float lookX;
      float lookY;
      float wide;
      float squint;
      final float[] palms = new float[2];
      final float[] point = new float[2];
      float spin;

      void clear() {
         this.squash = this.spread = this.seesaw = this.lookX = this.lookY = this.wide = this.squint = this.spin = 0.0F;
         this.palms[0] = this.palms[1] = 0.0F;
         this.point[0] = this.point[1] = 0.0F;
      }
   }
}
