package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.MissingModelAsset;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.NoBone;

public final class SixSevenKidSkinModel extends ModelHelper16 {
   private static final String q = "/assets/sixtyseven/models/skins/six_seven_kid.s67";
   private static final float u = 22.0F;
   private static final float L = 80.0F;
   private final ModelHelper2 F = new ModelHelper2();
   private final ModelHelper2.NestedLC A = new ModelHelper2.NestedLC();
   private final float[] E = new float[1];
   private boolean f;
   private int h;
   private int I;
   private final int[] K = new int[2];
   private final int[] w = new int[2];
   private static final int t = 0;
   private static final int y = 1;
   private static final int s = 2;
   private static final int n = 3;
   private static final int D = 4;
   private static final int Z = 5;
   private static final int o = 6;
   private final SixSevenKidSkinModel.NestedLA x = new SixSevenKidSkinModel.NestedLA();
   private static final float m = 8.4F;

   public SixSevenKidSkinModel() {
      super(
         "six_seven_kid",
         "67 Kid",
         ModelHelper16.EnumLA.BRAINROT,
         "The six seven kid in his hoodie, shouting \"six seven!\" with his hands going up and down like scales."
      );
      ModelHelper2.NestedLE var1 = this.F.style;
      var1.stride = 4.2F;
      var1.lift = 1.9F;
      var1.bob = 0.55F;
      var1.bounce = 0.85F;
      var1.sway = 0.25F;
      var1.roll = 3.0F;
      var1.twist = 6.0F;
      var1.lean = 4.0F;
      var1.armSwing = 30.0F;
      var1.armOut = 5.0F;
      var1.elbow = 14.0F;
      var1.elbowSwing = 24.0F;
      var1.steady = 0.6F;
      var1.heelToe = 16.0F;
      var1.runStride = 7.0F;
      var1.runLift = 3.8F;
      var1.runBob = 0.9F;
      var1.runLean = 15.0F;
      var1.runArmSwing = 58.0F;
      var1.runElbow = 85.0F;
      var1.runTwist = 9.0F;
      var1.crouchDrop = 2.6F;
      var1.crouchLean = 18.0F;
      var1.crouchKneeOut = 12.0F;
      var1.tuck = 1.2F;
      var1.flail = 1.1F;
      var1.squash = 3.4F;
      var1.breath = 1.1F;
      var1.weightShift = 1.1F;
   }

   @Override
   public int m$4() {
      return 1024;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/six_seven_kid.s67");
   }

   private void k(NoBone var1) {
      if (!this.f) {
         ModelHelper2 var3 = this.F;
         var3.hips = var1.m$2("hips");
         var3.spine = var1.m$2("spine");
         var3.chest = var1.m$2("chest");
         var3.neck = var1.m$2("neck");
         var3.head = var1.m$2("head");
         this.h = var1.m$2("jaw");
         this.I = var1.m$2("hair");
         String[] var4 = new String[]{"Right", "Left"};
         int var5 = 0;

         while (true) {
            if (var5 >= 2) {
               this.f = true;
               break;
            }

            this.K[var5] = var3.arm[var5] = var1.m$2(var4[var5] + "Arm");
            var3.fore[var5] = var1.m$2(var4[var5] + "ForeArm");
            this.w[var5] = var3.hand[var5] = var1.m$2(var4[var5] + "Hand");
            var3.thigh[var5] = var1.m$2(var4[var5] + "UpLeg");
            var3.shin[var5] = var1.m$2(var4[var5] + "Leg");
            var3.foot[var5] = var1.m$2(var4[var5] + "Foot");
            if (false) {
               break;
            }

            var5++;
         }
      }
   }

   @Override
   public int m$1(boolean var1) {
      this.k(this.m$f());
      return this.K[var1 ? 0 : 1];
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (!var2.firstPerson) {
         this.k(var1);
         ModelHelper2 var3 = this.F;
         ModelHelper2.NestedLC var4 = this.A;
         SixSevenKidSkinModel.NestedLA var5 = this.x;
         var5.clear();
         var3.m$d(var1);
         if (var2.emote) {
            var3.m$j(var2, var4);
            var3.m$k(var1, var2, var4);
            var5.mouth = 0.6F + 0.4F * Math.abs((float)Math.sin(var2.time * 5.0F));
            this.k(var1, var2, var5);
         } else {
            var4.clear();
            var3.m$6(var2, var4);
            float var6 = var2.sprint * (1.0F - var2.crouch) * (1.0F - var2.airborne);
            this.X(var2, var4, var5, var6);
            this.k(var2, var4, var5, var6);
            this.b(var2, var4, var5);
            var3.m$8(var2, var4);
            this.X(var2, var4, var5);
            this.k(var2, var4, var5);
            var3.m$g(var4);
            var3.m$h(var2, var4);
            this.l(var2, var4, var5);
            var3.m$7(var2, var4);
            var3.m$k(var1, var2, var4);
            this.k(var1, var2, var5);
         }
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenKidSkinModel.NestedLA var3, float var4) {
      float var6 = ModelHelper2.m$3(var1.move / ModelHelper2.m$c(0.8F, 0.24F, var1.crouch));
      float var7 = var6 * (1.0F - var1.airborne) * (1.0F - var4) * (1.0F - var1.crouch);
      if (!(var7 <= 0.001F)) {
         float var8 = var1.phase();
         float var9 = (float)Math.cos(2.0F * var8);
         var2.headX -= 2.5F * var9 * var7;
         var2.chestZ = var2.chestZ + 1.5F * (float)Math.sin(var8) * var7;
         int var10 = 0;

         while (var10 < 2) {
            float var11 = (float)Math.cos(var8 + (var10 == 0 ? 0.0 : Math.PI));
            var2.arms[var10].wristX -= 10.0F * var11 * var7;
            var10++;
            if (false) {
               break;
            }
         }

         var3.mouth += 0.12F * var9 * var7;
         var3.hair += 0.5F * var9 * var7;
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenKidSkinModel.NestedLA var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var6 = var1.phase();
         int var7 = 0;

         while (var7 < 2) {
            float var8 = var6 + (var7 == 0 ? 0.0F : (float) Math.PI);
            ModelHelper2.NestedLD var9 = var2.legs[var7];
            var9.up = var9.up + 1.0F * Math.max(0.0F, (float)Math.sin(var8)) * var4;
            ModelHelper2.NestedLA var10 = var2.arms[var7];
            var10.out += 6.0F * var4;
            var10.wristX += 8.0F * var4;
            var7++;
            if (false) {
               break;
            }
         }

         var2.spineX -= 7.0F * var4;
         var2.headX += 6.0F * var4;
         var2.headY = var2.headY + 4.0F * (float)Math.cos(var6) * var4;
         var3.mouth = ModelHelper2.m$c(var3.mouth, 0.85F + 0.15F * (float)Math.cos(2.0F * var6), var4);
         var3.hair = var3.hair + 1.2F * (float)Math.cos(2.0F * var6) * var4;
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenKidSkinModel.NestedLA var3) {
      float var5 = var1.crouch * (1.0F - var1.airborne) * (1.0F - var1.swim);
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper2.m$3(var1.move / 0.24F);
         float var7 = var1.phase();
         int var8 = 0;

         while (true) {
            if (var8 < 2) {
               ModelHelper2.NestedLA var9 = var2.arms[var8];
               float var10 = (float)Math.sin(var7 * 2.0F + var8) * 5.0F * var6;
               if (false) {
                  break;
               }

               var9.x = ModelHelper2.m$c(var9.x, 48.0F + var10, var5);
               var9.out = ModelHelper2.m$c(var9.out, -2.0F, var5);
               var9.elbow = ModelHelper2.m$c(var9.elbow, 105.0F - var10, var5);
               var9.wristX = ModelHelper2.m$c(var9.wristX, -40.0F, var5);
               ModelHelper2.NestedLD var11 = var2.legs[var8];
               float var12 = var7 + (var8 == 0 ? 0.0F : (float) Math.PI);
               var11.up = var11.up + Math.max(0.0F, (float)Math.sin(var12)) * 0.9F * var6 * var5;
               var11.footPitch = ModelHelper2.m$c(var11.footPitch, -26.0F, var5 * 0.8F);
               var8++;
               if (true) {
                  continue;
               }
            }

            var2.hipY += 0.5F * var5;
            var2.headX += 6.0F * var5;
            var2.headY = var2.headY + 14.0F * (float)Math.sin(var1.time * 1.3F) * var5;
            var3.mouth = ModelHelper2.m$c(var3.mouth, 0.05F, var5);
            break;
         }
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenKidSkinModel.NestedLA var3) {
      float var4 = (1.0F - ModelHelper2.m$3(var1.move * 3.0F)) * (1.0F - var1.airborne);
      if (!(var4 <= 0.001F)) {
         float var5 = var1.time;
         var3.mouth = var3.mouth + 0.08F * (float)Math.sin(var5 * 1.55F) * var4;
         var2.headY = var2.headY + 12 * ModelHelper15.m$6(var5, 5.2F, 67) * var4 * (1.0F - var1.crouch);
      }
   }

   private void l(ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenKidSkinModel.NestedLA var3) {
      float var5 = var1.airborne * (1.0F - var1.swim) * (1.0F - var1.fly) * (1.0F - var1.ride);
      float var6 = var1.onGround ? 0.0F : ModelHelper2.m$3(var1.verticalSpeed / 0.08F);
      float var7 = ModelHelper2.m$3(var1.memory.m$1(this, 5, var6, var1.time, 3.5F, 1.0F) * 1.3F);
      if (!(var5 <= 0.001F)) {
         var7 *= ModelHelper2.m$3(var5 * 1.7F) * (1.0F - ModelHelper15.m$9((var1.air - 0.6F) / 0.4F));
         if (var7 > 0.001F) {
            int var8 = 0;

            label38: {
               while (var8 < 2) {
                  ModelHelper2.NestedLA var9 = var2.arms[var8];
                  var9.x = ModelHelper2.m$c(var9.x, 15.0F, var7);
                  var9.out = ModelHelper2.m$c(var9.out, 145.0F, var7);
                  var9.elbow = ModelHelper2.m$c(var9.elbow, 15.0F, var7);
                  var9.twist = ModelHelper2.m$c(var9.twist, -10.0F, var7);
                  if (false) {
                     break label38;
                  }

                  ModelHelper2.NestedLD var10 = var2.legs[var8];
                  var10.thighX += (var8 == 0 ? 26 : 16) * var7;
                  var10.knee += (var8 == 0 ? 44 : 32) * var7;
                  var8++;
                  if (false) {
                     break;
                  }
               }

               var2.chestX += 6.0F * var7;
            }

            var2.headX += 8.0F * var7;
         }

         float var12 = ModelHelper15.m$9((var1.air - 0.6F) / 0.4F)
            * ModelHelper2.m$3(-var1.verticalSpeed / 0.4F)
            * var5;
         var3.mouth = Math.max(var3.mouth, Math.max(0.6F * var5 + 0.4F * var7, var12));
         var3.hair = var3.hair - 2.5F * ModelHelper2.m$3(var1.verticalSpeed / 0.4F) * var5;
         var3.hair = var3.hair + 2.5F * ModelHelper2.m$3(-var1.verticalSpeed / 0.5F) * var5;
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenKidSkinModel.NestedLA var3) {
      if (var1.showOff > 0.0F) {
         this.k(var1, var2, var3, var1.showOffTime % 8.4F, var1.showOff);
      } else {
         boolean var5 = var1.m$0(true) || var1.m$0(false) || var1.attack > 0.0F || var1.using;
         float var6 = 1.0F - ModelHelper2.m$3(var1.memory.m$1(this, 6, var5 ? 1.0F : 0.0F, var1.time, 4.0F, 1.0F));
         float var7 = (1.0F - var1.airborne)
            * (1.0F - var1.crouch)
            * (1.0F - var1.swim)
            * (1.0F - var1.ride)
            * (1.0F - var1.sleep)
            * (1.0F - var1.fly);
         float var8 = var1.idle
            * var7
            * var6
            * (var1.dying > 0.0F ? 0 : 1)
            * (var1.hurt > 0.0F ? 1.0F - var1.hurt : 1.0F);
         if (!(var8 <= 0.001F)) {
            int var9 = ModelHelper15.m$5(var1.still, 3.0F, 7.0F, 4, 67, this.E);
            float var10 = this.E[0];
            switch (var9) {
               case 0:
               case 2:
                  this.l(var1, var2, var3, var10, ModelHelper15.m$b(var10, 0.0F, 3.0F, 0.35F, 0.45F) * var8);
                  break;
               case 1:
                  this.b(var1, var2, var3, var10, ModelHelper15.m$b(var10, 0.0F, 2.5F, 0.2F, 0.45F) * var8);
                  break;
               case 3:
                  this.X(var1, var2, var3, var10, ModelHelper15.m$b(var10, 0.0F, 2.4F, 0.25F, 0.4F) * var8);
            }
         }
      }
   }

   private void k(ModelHelper2.NestedLC var1, SixSevenKidSkinModel.NestedLA var2, float var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var7 = (float)Math.sin(var3);
         int var8 = 0;

         while (var8 < 2) {
            float var9 = var7 * (var8 == 0 ? 1 : -1) * var4;
            ModelHelper2.NestedLA var10 = var1.arms[var8];
            var10.x = ModelHelper2.m$c(var10.x, 14.0F + 5.0F * var9, var5);
            var10.out = ModelHelper2.m$c(var10.out, -14.0F, var5);
            var10.twist = ModelHelper2.m$c(var10.twist, 14.0F, var5);
            var10.elbow = ModelHelper2.m$c(var10.elbow, 84.0F + 17.0F * var9, var5);
            var10.wristX = ModelHelper2.m$c(var10.wristX, 0.0F, var5);
            var10.wristZ = ModelHelper2.m$c(var10.wristZ, 0.0F, var5);
            var2.palms[var8] = Math.max(var2.palms[var8], var5);
            var8++;
            if (false) {
               break;
            }
         }

         float var11 = Math.abs(var7);
         var1.hipY -= 0.5F * var11 * var4 * var5;
         var1.chestZ -= 4.0F * var7 * var4 * var5;
         var1.headZ += 5.0F * var7 * var4 * var5;
         var1.headX -= 3.0F * var11 * var4 * var5;
         var2.mouth = ModelHelper2.m$c(var2.mouth, 0.45F + 0.55F * var11, var5);
         var2.hair += 0.6F * var11 * var4 * var5;
      }
   }

   private void l(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenKidSkinModel.NestedLA var3, float var4, float var5
   ) {
      float var6 = (float)(10.05309664129015 * Math.max(0.0F, var4 - 0.3F));
      this.k(var2, var3, var6, 1.0F, var5);
   }

   private void b(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenKidSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         float var7 = 0.5F + 0.5F * (float)Math.cos(13.823007975400712 * Math.max(0.0F, var4 - 0.35F));
         ModelHelper2.NestedLA var8 = var2.arms[0];
         var8.x = ModelHelper2.m$c(var8.x, 74.0F + 24.0F * var7, var5);
         var8.out = ModelHelper2.m$c(var8.out, -8.0F, var5);
         var8.elbow = ModelHelper2.m$c(var8.elbow, 6.0F + 20.0F * (1.0F - var7), var5);
         var8.wristX = ModelHelper2.m$c(var8.wristX, -6.0F, var5);
         var8.twist = ModelHelper2.m$c(var8.twist, 0.0F, var5);
         ModelHelper2.NestedLA var9 = var2.arms[1];
         var9.x = ModelHelper2.m$c(var9.x, -12.0F, var5);
         var9.out = ModelHelper2.m$c(var9.out, 18.0F, var5);
         var9.elbow = ModelHelper2.m$c(var9.elbow, 30.0F, var5);
         var2.chestX -= 8.0F * var5;
         var2.chestY -= 12.0F * var5;
         var2.headY += 8.0F * var5;
         var2.hipY += 0.4F * var5;
         int var10 = 0;

         while (true) {
            if (var10 >= 2) {
               var3.mouth = ModelHelper2.m$c(var3.mouth, 0.8F + 0.2F * var7, var5);
               var3.hair += 0.8F * (1.0F - var7) * var5;
               break;
            }

            var2.legs[var10].footPitch -= 14.0F * var5;
            var2.legs[var10].up += 0.4F * var5;
            if (false) {
               break;
            }

            var10++;
         }
      }
   }

   private void X(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenKidSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         float var7 = Math.abs((float)Math.sin(8.16814059972784 * var4));
         this.k(var2, 0.9F * var7 * var5);
         int var8 = 0;

         while (var8 < 2) {
            float var9 = (float)Math.sin(16.33628119945568 * var4 + (var8 == 0 ? 0.0F : 0.7F));
            ModelHelper2.NestedLA var10 = var2.arms[var8];
            var10.x = ModelHelper2.m$c(var10.x, 40.0F + 14.0F * var9, var5);
            var10.out = ModelHelper2.m$c(var10.out, 10.0F, var5);
            var10.elbow = ModelHelper2.m$c(var10.elbow, 95.0F + 15.0F * var9, var5);
            var10.wristX = ModelHelper2.m$c(var10.wristX, -20.0F, var5);
            var8++;
            if (false) {
               break;
            }
         }

         var2.headX -= 5.0F * var7 * var5;
         var2.chestX -= 3.0F * var5;
         var3.mouth = ModelHelper2.m$c(var3.mouth, 0.7F + 0.3F * var7, var5);
         var3.hair += 1.2F * var7 * var5;
      }
   }

   private void k(ModelHelper2.NestedLC var1, float var2) {
      if (!(var2 <= 0.001F)) {
         var1.hipY += var2;
         int var4 = 0;

         while (var4 < 2) {
            ModelHelper2.NestedLD var5 = var1.legs[var4];
            var5.up += var2 * 0.85F;
            var5.footPitch -= 30.0F * var2;
            var4++;
            if (false) {
               break;
            }
         }
      }
   }

   private void X(ModelHelper2.NestedLC var1, float var2) {
      if (!(var2 <= 0.001F)) {
         var1.hipY += var2;
         int var4 = 0;

         while (var4 < 2) {
            ModelHelper2.NestedLD var5 = var1.legs[var4];
            var5.up += var2 * 1.3F;
            var5.forward += 0.25F * var2;
            var5.footPitch = var5.footPitch - 14.0F * Math.min(1.0F, var2);
            var4++;
            if (false) {
               break;
            }
         }
      }
   }

   private void k(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, SixSevenKidSkinModel.NestedLA var3, float var4, float var5
   ) {
      float var7 = ModelHelper15.m$9(var4 / 0.45F) * (1.0F - ModelHelper15.m$9((var4 - 5.75F) / 0.25F));
      float var8 = ModelHelper15.m$2(var4 / 0.5F);
      var2.hipY -= 0.9F * var8 * var5;
      float var9 = 5.2F;
      float var10 = Math.max(0.0F, Math.min(var9, var4 - 0.5F));
      float var11 = 1.4F;
      float var12 = 5.0F;
      float var13 = (float)((Math.PI * 2) * (var11 * var10 + (var12 - var11) * var10 * var10 / (2.0F * var9)));
      float var14 = var10 / var9;
      float var15 = 1.1F - 0.35F * var14;
      boolean var6 = false;
      this.k(var2, var3, var13, var15, var7 * var5);
      float var16 = Math.abs((float)Math.sin(var13));
      this.k(var2, (0.15F + 0.75F * var14) * var16 * var7 * var5);
      var2.chestX -= 3.0F * var14 * var7 * var5;
      var3.hair += 1.0F * var14 * var16 * var7 * var5;
      float var17 = ModelHelper15.m$2((var4 - 5.7F) / 0.75F);
      this.X(var2, 2.8F * var17 * var5);
      float var18 = ModelHelper15.m$b(var4, 5.7F, 8.1F, 0.22F, 0.45F) * var5;
      if (var18 > 0.001F) {
         float var19 = (float)Math.sin(var4 * Math.PI * 2.0 * 3.2F);
         int var20 = 0;

         while (var20 < 2) {
            ModelHelper2.NestedLA var21 = var2.arms[var20];
            if (var6) {
               return;
            }

            float var22 = var20 == 0 ? 1.0F : -1.0F;
            var21.x = ModelHelper2.m$c(var21.x, 10.0F + 6.0F * var19 * var22, var18);
            var21.out = ModelHelper2.m$c(var21.out, 140.0F + 6.0F * var19 * var22, var18);
            var21.elbow = ModelHelper2.m$c(var21.elbow, 10.0F, var18);
            var21.twist = ModelHelper2.m$c(var21.twist, -10.0F, var18);
            var21.wristX = ModelHelper2.m$c(var21.wristX, 0.0F, var18);
            var3.palms[var20] = Math.max(var3.palms[var20], var18 * 0.6F);
            var20++;
            if (var6) {
               break;
            }
         }

         float var24 = ModelHelper15.m$b(var4, 6.4F, 8.1F, 0.2F, 0.45F) * var5;
         float var25 = Math.abs((float)Math.sin(var4 * Math.PI * 3.2F));
         this.k(var2, 0.8F * var25 * var24);
         var2.chestX += 8.0F * var18;
         var2.headX += 12.0F * var18;
         var3.mouth = Math.max(var3.mouth, var18);
         var3.hair += 1.5F * var25 * var24;
      }

      float var23 = ModelHelper15.m$2((var4 - 6.35F) / 0.35F);
      var2.hipY -= 1.2F * var23 * var5;
   }

   private void k(NoBone var1, ModelHelper8 var2, SixSevenKidSkinModel.NestedLA var3) {
      float var5 = var2.time;
      float var6 = ModelHelper2.m$3(Math.max(var3.mouth, var2.hurt * 0.9F));
      if (var2.sleep > 0.0F) {
         var6 = ModelHelper2.m$c(var6, 0.15F, var2.sleep);
      }

      if (var2.dying > 0.0F) {
         var6 = 0.8F;
      }

      float var7 = ModelHelper2.m$3(var2.memory.m$1(this, 0, var6, var5, 9.0F, 0.8F));
      var1.m$c(this.h, (1.0F - var7) * 22.0F, 0.0F, 0.0F);
      int var8 = 0;

      while (var8 < 2) {
         float var9 = ModelHelper2.m$3(var2.memory.m$1(this, var8 == 0 ? 3 : 4, var3.palms[var8], var5, 7.0F, 0.9F));
         var1.m$c(this.w[var8], 0.0F, (var8 == 0 ? 1 : -1) * 80.0F * var9, 0.0F);
         var8++;
         if (false) {
            break;
         }
      }

      float var11 = ModelHelper2.m$9(var2) * (0.4F + 0.6F * var2.impact);
      float var12 = var2.memory.m$1(this, 1, var3.hair + 2.2F * var11, var5, 3.2F, 0.32F);
      float var10 = var2.memory.m$1(this, 2, -var2.turn * 4.0F, var5, 2.6F, 0.4F);
      var1.m$c(this.I, -2.2F * var12, 0.0F, var10);
      var1.m$9(this.I, 0.0F, -0.12F * var12, 0.0F);
   }

   private static final class NestedLA {
      float mouth;
      final float[] palms = new float[2];
      float hair;

      void clear() {
         this.mouth = 0.5F;
         this.palms[0] = this.palms[1] = 0.0F;
         this.hair = 0.0F;
      }
   }
}
