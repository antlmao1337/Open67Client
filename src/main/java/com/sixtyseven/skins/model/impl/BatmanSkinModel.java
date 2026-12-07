package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.MissingModelAsset;
import com.sixtyseven.skins.model.ModelHelper10;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.ModelRecord;
import com.sixtyseven.skins.model.NoBone;

public final class BatmanSkinModel extends ModelHelper16 {
   private static final String Q = "/assets/sixtyseven/models/skins/batman.s67";
   private static final int V = 7;
   private static final int i = 5;
   private static final float J = 0.0F;
   private static final float z = 0.0F;
   private static final int E = 0;
   private static final int q = 6;
   private static final int Z = 7;
   private static final int I = 8;
   private static final int v = 9;
   private static final int s = 10;
   private static final int h = 11;
   private static final int D = 12;
   private static final int R = 13;
   private int x = -1;
   private final int[] p = new int[2];
   private final int[] o = new int[]{-1, -1};
   private final int[] w = new int[]{-1, -1};
   private final float[] L = new float[2];
   private final int[][] f = new int[7][5];
   private final float[] F = new float[7];
   private final float[] y = new float[7];
   private final ModelHelper2 C = new ModelHelper2();
   private final ModelHelper2.NestedLC m = new ModelHelper2.NestedLC();
   private final BatmanSkinModel.NestedLA A = new BatmanSkinModel.NestedLA();
   private final float[] e = new float[1];
   private final ModelHelper2.NestedLC S = new ModelHelper2.NestedLC();
   private static final float[] K = new float[]{0.0F, 2.0F, 4.0F, 5.0F, 5.0F};
   private final float[] u = new float[5];
   private final float[] t = new float[2];
   private final float[] n = new float[3];

   public BatmanSkinModel() {
      super(
         "batman",
         "Batman",
         ModelHelper16.EnumLA.CHARACTERS,
         "The Dark Knight from Batman: Arkham City: armoured suit, cowl and the long cape that turns into wings."
      );
      ModelHelper2.NestedLE var1 = this.C.style;
      var1.stride = 5.0F;
      var1.lift = 1.4F;
      var1.bob = 0.45F;
      var1.bounce = 0.15F;
      var1.sway = 0.35F;
      var1.roll = 2.2F;
      var1.twist = 6.0F;
      var1.lean = 4.0F;
      var1.armSwing = 16.0F;
      var1.armOut = 9.0F;
      var1.elbow = 14.0F;
      var1.elbowSwing = 14.0F;
      var1.steady = 0.75F;
      var1.heelToe = 14.0F;
      var1.stance = 0.5F;
      var1.runStride = 8.5F;
      var1.runLift = 3.6F;
      var1.runBob = 0.8F;
      var1.runLean = 22.0F;
      var1.runArmSwing = 56.0F;
      var1.runElbow = 88.0F;
      var1.runTwist = 9.0F;
      var1.crouchDrop = 3.4F;
      var1.crouchLean = 30.0F;
      var1.crouchKneeOut = 10.0F;
      var1.tuck = 0.9F;
      var1.flail = 0.0F;
      var1.squash = 3.6F;
      var1.breath = 0.8F;
      var1.weightShift = 0.6F;
   }

   @Override
   public int m$4() {
      return 1024;
   }

   @Override
   public float m$b() {
      return 0.96F;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/batman.s67");
      NoBone var3 = var1.m$f();
      ModelHelper2 var4 = this.C;
      var4.hips = var3.m$2("hips");
      var4.spine = var3.m$2("spine");
      var4.chest = var3.m$2("chest");
      var4.neck = var3.m$2("neck");
      var4.head = var3.m$2("head");
      this.x = var3.m$2("eyes");
      int var5 = 0;

      while (var5 < 2) {
         String var6 = var5 == 0 ? "R" : "L";
         var4.arm[var5] = this.p[var5] = var3.m$2("arm" + var6);
         var4.fore[var5] = var3.m$2("fore" + var6);
         var4.hand[var5] = var3.m$2("hand" + var6);
         this.o[var5] = var3.m$2("fingers" + var6);
         this.w[var5] = var3.m$2("twist" + var6);
         var4.thigh[var5] = var3.m$2("thigh" + var6);
         var4.shin[var5] = var3.m$2("shin" + var6);
         var4.foot[var5] = var3.m$2("foot" + var6);
         var5++;
         if (false) {
            break;
         }
      }

      var5 = 0;

      while (var5 < 7) {
         int var8 = 0;

         while (true) {
            if (var8 < 5) {
               this.f[var5][var8] = var3.m$2("cape" + var5 + "_" + var8);
               var8++;
               if (true) {
                  continue;
               }
            }

            ModelRecord var9 = var3.m$4(this.f[var5][0]);
            this.y[var5] = (float)Math.atan2(var9.x() - 0.0F, var9.z() - 0.0F);
            this.F[var5] = (var5 + 0.5F) / 7.0F * 2.0F - 1.0F;
            var5++;
            if (false) {
               return;
            }
            break;
         }
      }
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (!var2.firstPerson) {
         ModelHelper2 var3 = this.C;
         ModelHelper2.NestedLC var4 = this.m;
         BatmanSkinModel.NestedLA var5 = this.A.clear();
         this.L[0] = this.L[1] = 0.0F;
         var3.m$d(var1);
         if (var2.emote) {
            var3.m$j(var2, var4);
            var3.m$k(var1, var2, var4);
            var5.fist = 0.6F;
            this.O(var2, var4, var5);
            this.k(var1, var2, var4, var5);
            this.k(var1, var2, var5);
         } else {
            var4.clear();
            var3.m$6(var2, var4);
            this.b(var2, var4, var5);
            this.r(var2, var4, var5);
            this.B(var2, var4, var5);
            this.a(var2, var4, var5);
            var3.m$8(var2, var4);
            this.X(var2, var4, var5);
            this.l(var2, var4, var5);
            var3.m$g(var4);
            var3.m$h(var2, var4);
            this.k(var2, var4, var5);
            this.q(var2, var4, var5);
            var3.m$7(var2, var4);
            var3.m$k(var1, var2, var4);
            this.O(var2, var4, var5);
            this.k(var1, var2, var4, var5);
            this.k(var1, var2, var5);
         }
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, BatmanSkinModel.NestedLA var3) {
      float var5 = (1.0F - var1.airborne) * (1.0F - var1.crouch);
      float var6 = ModelHelper2.m$3(var1.move / 0.8F) * var5 * (1.0F - var1.sprint);
      float var7 = var1.phase();
      var2.chestX = var2.chestX - (3.0F + 4.0F * var6) * (1.0F - var1.crouch);
      var2.neckX += 3.0F * var6;
      var2.headX -= 2.0F * var5;
      float var8 = (float)Math.pow(Math.abs((float)Math.cos(var7)), 6.0);
      var2.hipY -= 0.25F * var8 * var6;
      var2.chestZ = var2.chestZ + 2.5F * (float)Math.sin(var7) * var6;
      var2.chestY = var2.chestY + 2.0F * (float)Math.cos(var7) * var6;
      int var9 = 0;

      while (var9 < 2) {
         ModelHelper2.NestedLA var10 = var2.arms[var9];
         var10.x += 4.0F * var5;
         var10.twist += 8.0F;
         var9++;
         if (false) {
            break;
         }
      }

      var3.wind += 4.0F * var6;
      var3.side = var3.side + 3.0F * (float)Math.sin(var7) * var6;
      var3.billow = var3.billow + 2.0F * var6 * Math.abs((float)Math.sin(var7));
   }

   private void r(ModelHelper8 var1, ModelHelper2.NestedLC var2, BatmanSkinModel.NestedLA var3) {
      float var5 = var1.sprint * (1.0F - var1.crouch) * (1.0F - var1.airborne);
      if (!(var5 <= 0.001F)) {
         float var6 = var1.phase();
         var2.chestX -= 8.0F * var5;
         var2.hipPitch -= 8.0F * var5;
         var2.headX += 12.0F * var5;
         int var7 = 0;

         while (var7 < 2) {
            ModelHelper2.NestedLA var8 = var2.arms[var7];
            var8.out = ModelHelper2.m$c(var8.out, 7.0F, var5);
            var8.twist = ModelHelper2.m$c(var8.twist, 14.0F, var5);
            var7++;
            if (false) {
               break;
            }
         }

         var3.wind += 30.0F * var5;
         var3.billow += 6.0F * var5;
         var3.flutter = Math.max(var3.flutter, 0.6F * var5);
         var3.side = var3.side + 4.0F * (float)Math.sin(var6) * var5;
      }
   }

   private void B(ModelHelper8 var1, ModelHelper2.NestedLC var2, BatmanSkinModel.NestedLA var3) {
      float var5 = var1.crouch * (1.0F - var1.airborne);
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper2.m$3(var1.move / 0.24F);
         float var7 = var1.phase();
         var2.hipY -= 0.3F * var5;
         var2.hipZ += 1.2F * var5;
         var2.hipPitch -= 14.0F * var5;
         var2.chestX -= 4.0F * var5;
         var2.headX += 14.0F * var5;
         var2.chestZ = var2.chestZ + 3.0F * (float)Math.sin(var7) * var6 * var5;
         var2.hipX = var2.hipX + 0.4F * (float)Math.sin(var7) * var6 * var5;
         int var8 = 0;

         while (var8 < 2) {
            ModelHelper2.NestedLA var9 = var2.arms[var8];
            float var10 = (float)Math.cos(var7 + (var8 == 0 ? 0.0 : Math.PI)) * 8.0F * var6;
            var9.x = ModelHelper2.m$c(var9.x, 38.0F + var10, var5);
            var9.out = ModelHelper2.m$c(var9.out, 10.0F, var5);
            var9.elbow = ModelHelper2.m$c(var9.elbow, 48.0F, var5);
            var9.twist = ModelHelper2.m$c(var9.twist, 18.0F, var5);
            ModelHelper2.NestedLD var11 = var2.legs[var8];
            var11.out += 0.4F * var5;
            var11.up *= 1.0F - 0.45F * var5;
            var8++;
            if (false) {
               break;
            }
         }

         var3.wrap = Math.max(var3.wrap, var5);
         var3.wind -= 4.0F * var5;
      }
   }

   private void a(ModelHelper8 var1, ModelHelper2.NestedLC var2, BatmanSkinModel.NestedLA var3) {
      float var5 = var1.airborne * (1.0F - var1.swim) * (1.0F - var1.fly) * (1.0F - var1.ride);
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper2.m$3(var1.verticalSpeed / 0.25F);
         float var7 = ModelHelper2.m$3(-var1.verticalSpeed / 0.35F);
         var3.spread = Math.max(var3.spread, (0.25F + 0.25F * var7) * var5);
         var3.wind += (-8.0F * var6 + 26.0F * var7) * var5;
         var3.billow += 12.0F * var7 * var5;
         var3.flutter = Math.max(var3.flutter, var7 * var5);
         int var8 = 0;

         while (var8 < 2) {
            ModelHelper2.NestedLA var9 = var2.arms[var8];
            var9.out = ModelHelper2.m$c(var9.out, 22.0F + 10.0F * var7, var5);
            var9.elbow = ModelHelper2.m$c(var9.elbow, 40.0F, var5);
            var8++;
            if (false) {
               break;
            }
         }
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, BatmanSkinModel.NestedLA var3) {
      float var4 = ModelHelper2.m$3((-var1.verticalSpeed - 0.3F) / 0.4F);
      float var5 = ModelHelper15.m$9((var1.air - 0.55F) / 0.45F)
         * var4
         * var1.airborne
         * (1.0F - var1.swim)
         * (1.0F - var1.ride)
         * (1.0F - var1.fly);
      float var6 = var1.memory.m$1(this, 12, Math.max(var5, var1.fly), var1.time, 2.6F, 0.9F);
      var6 = ModelHelper2.m$3(var6);
      if (!(var6 <= 0.001F)) {
         ModelHelper2.NestedLC var7 = this.k(var1);
         float var8 = Math.max(0.0F, var6 - var1.fly);
         var7.hipPitch -= 38.0F * var8;
         var7.headX += 30.0F * var8;
         var2.m$1(var7, var6);
         var3.spread = Math.max(var3.spread, var6);
         var3.wind += 30.0F * var6;
         var3.flutter = Math.max(var3.flutter, var6);
      }
   }

   private ModelHelper2.NestedLC k(ModelHelper8 var1) {
      ModelHelper2.NestedLC var3 = this.S.clear();
      var3.breath = this.m.breath;
      float var4 = (float)Math.sin(var1.time * 1.7F);
      var3.chestX = 4.0F;
      var3.headX = 10.0F;
      var3.chestZ = 3.0F * var4;
      int var5 = 0;

      while (var5 < 2) {
         ModelHelper2.NestedLA var6 = var3.arms[var5];
         var6.x = -6.0F;
         var6.out = 78.0F + 3.0F * var4 * (var5 == 0 ? 1 : -1);
         var6.twist = -10.0F;
         var6.elbow = 10.0F;
         var6.wristX = -10.0F;
         ModelHelper2.NestedLD var7 = var3.legs[var5];
         var7.thighX = -4.0F;
         var7.thighZ = -3.0F;
         var7.knee = 4.0F;
         var7.footX = -32.0F;
         var5++;
         if (false) {
            break;
         }
      }

      return var3;
   }

   private void l(ModelHelper8 var1, ModelHelper2.NestedLC var2, BatmanSkinModel.NestedLA var3) {
      float var4 = var1.landed;
      float var5 = ModelHelper15.m$9((var1.impact - 0.35F) / 0.3F);
      if (!(var4 > 1.6F) && !(var5 <= 0.001F)) {
         float var6 = ModelHelper15.m$9(var4 / 0.12F);
         float var7 = 1.0F - ModelHelper15.m$9((var4 - 0.85F) / 0.6F);
         float var8 = var6 * var7 * var5;
         if (!(var8 <= 0.001F)) {
            var2.hipY = ModelHelper2.m$c(var2.hipY, -7.2F, var8);
            var2.hipZ = ModelHelper2.m$c(var2.hipZ, 1.6F, var8);
            var2.hipPitch = ModelHelper2.m$c(var2.hipPitch, -8.0F, var8);
            var2.chestX = ModelHelper2.m$c(var2.chestX, -40.0F, var8);
            var2.spineX = ModelHelper2.m$c(var2.spineX, -12.0F, var8);
            var2.chestY = ModelHelper2.m$c(var2.chestY, 6.0F, var8);
            var2.headX = ModelHelper2.m$c(var2.headX, 6.0F, var8);
            ModelHelper2.NestedLD var9 = var2.legs[0];
            var9.forward = ModelHelper2.m$c(var9.forward, -4.6F, var8);
            var9.up = ModelHelper2.m$c(var9.up, 0.6F, var8);
            var9.footPitch = ModelHelper2.m$c(var9.footPitch, -40.0F, var8);
            var9.kneeOut = ModelHelper2.m$c(var9.kneeOut, 4.0F, var8);
            ModelHelper2.NestedLD var10 = var2.legs[1];
            var10.forward = ModelHelper2.m$c(var10.forward, 3.6F, var8);
            var10.out = ModelHelper2.m$c(var10.out, 0.6F, var8);
            var10.kneeOut = ModelHelper2.m$c(var10.kneeOut, 14.0F, var8);
            ModelHelper2.NestedLA var11 = var2.arms[0];
            var11.x = ModelHelper2.m$c(var11.x, 66.0F, var8);
            var11.out = ModelHelper2.m$c(var11.out, 12.0F, var8);
            var11.elbow = ModelHelper2.m$c(var11.elbow, 4.0F, var8);
            var11.twist = ModelHelper2.m$c(var11.twist, 10.0F, var8);
            ModelHelper2.NestedLA var12 = var2.arms[1];
            var12.x = ModelHelper2.m$c(var12.x, -20.0F, var8);
            var12.out = ModelHelper2.m$c(var12.out, 34.0F, var8);
            var12.elbow = ModelHelper2.m$c(var12.elbow, 30.0F, var8);
            var3.spread = Math.max(var3.spread, 0.3F * var8 * (1.0F - ModelHelper15.m$9(var4 / 0.5F)));
            var3.wind -= 10.0F * var8;
         }
      }
   }

   private void q(ModelHelper8 var1, ModelHelper2.NestedLC var2, BatmanSkinModel.NestedLA var3) {
      if (!(var1.attack <= 0.0F)) {
         boolean var5 = var1.attackRight;
         if (!var1.m$7(var5) && !var1.m$0(var5)) {
            int var6 = var5 ? 0 : 1;
            float var7 = var5 ? 1.0F : -1.0F;
            float var8 = var1.attack;
            int var9 = (int)(ModelHelper10.m$0(Math.round((var1.time - var8 * 0.3F) * 20.0F), 7, 1939) * 3.0F);
            float var10 = ModelHelper15.m$9(var8 / 0.25F) * (1.0F - ModelHelper15.m$9((var8 - 0.25F) / 0.15F));
            float var11 = ModelHelper15.m$9((var8 - 0.2F) / 0.2F) * (1.0F - ModelHelper15.m$9((var8 - 0.7F) / 0.3F));
            ModelHelper2.NestedLA var12 = var2.arms[var6];
            ModelHelper2.NestedLA var13 = var2.arms[1 - var6];
            switch (var9) {
               case 0:
                  var12.x = 30.0F + 58.0F * var11 - 6.0F * var10;
                  var12.out = 6.0F - 2.0F * var11;
                  var12.elbow = 120.0F - 116.0F * var11;
                  var12.twist = 40.0F - 20.0F * var11;
                  break;
               case 1:
                  var12.x = 30.0F + 45.0F * var11;
                  var12.out = 6.0F + 34.0F * var11 + 14.0F * var10;
                  var12.elbow = 120.0F - 40.0F * var11;
                  var12.twist = 40.0F + 20.0F * var11 - 30.0F * var10;
                  break;
               default:
                  var12.x = 30.0F + 105.0F * var11 - 30.0F * var10;
                  var12.out = 6.0F;
                  var12.elbow = 120.0F - 50.0F * var11 + 10.0F * var10;
                  var12.twist = 40.0F - 10.0F * var11;
            }

            var12.vanilla = 0.0F;
            var13.vanilla = 0.0F;
            this.k(var13, 1 - var6, 30.0F, 8.0F, 58.0F, 125.0F, 1.0F);
            var2.chestY -= var7 * (22.0F * var11 - 10.0F * var10);
            var2.hipYaw -= var7 * 8.0F * var11;
            var2.chestX -= 6.0F * var11;
            var3.twist -= var7 * 18.0F * var11;
            var3.side -= var7 * 6.0F * var11;
         }
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, BatmanSkinModel.NestedLA var3) {
      if (var1.showOff > 0.0F) {
         float var10 = var1.showOffTime % 8.6F;
         float var11 = var1.showOff;
         this.l(var1, var2, var3, var10, ModelHelper15.m$b(var10, 0.0F, 2.7F, 0.3F, 0.35F) * var11);
         this.k(var1, var2, var3, var10 - 2.6F, ModelHelper15.m$b(var10, 2.6F, 5.9F, 0.4F, 0.5F) * var11);
         this.B(var1, var2, var3, var10 - 5.8F, ModelHelper15.m$b(var10, 5.8F, 8.6F, 0.45F, 0.45F) * var11);
      } else {
         float var5 = (1.0F - var1.airborne)
            * (1.0F - var1.crouch)
            * (1.0F - var1.swim)
            * (1.0F - var1.ride)
            * (1.0F - var1.sleep)
            * (1.0F - var1.fly);
         float var6 = var1.idle * var5 * (var1.dying > 0.0F ? 0 : 1);
         float var7 = ModelHelper15.m$9((var1.still - 1.5F) / 1.5F) * var6;
         var2.headY = var2.headY
            + 14.0F * (float)Math.sin(var1.time * 0.31F) * (float)Math.sin(var1.time * 0.17F + 1.0F) * var7;
         var2.chestY = var2.chestY + 3.0F * (float)Math.sin(var1.time * 0.31F) * var7;
         if (!(var6 <= 0.001F)) {
            int var8 = ModelHelper15.m$5(var1.still, 3.5F, 7.5F, 3, 1939, this.e);
            float var9 = this.e[0];
            switch (var8) {
               case 0:
                  this.X(var1, var2, var3, var9, ModelHelper15.m$b(var9, 0.0F, 2.6F, 0.35F, 0.5F) * var6);
                  break;
               case 1:
                  this.b(var1, var2, var3, var9, ModelHelper15.m$b(var9, 0.0F, 2.8F, 0.4F, 0.45F) * var6);
                  break;
               case 2:
                  this.a(var1, var2, var3, var9, ModelHelper15.m$b(var9, 0.0F, 2.7F, 0.45F, 0.55F) * var6);
            }
         }
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, BatmanSkinModel.NestedLA var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper15.m$9(var4 / 0.5F) - ModelHelper15.m$9((var4 - 1.3F) / 0.7F);
         var2.chestY += 24.0F * var6 * var5;
         var2.hipYaw += 10.0F * var6 * var5;
         var2.headY -= 10.0F * var6 * var5;
         var2.arms[1].out += 30.0F * var6 * var5;
         var2.arms[1].x -= 14.0F * var6 * var5;
         var3.twist += 14.0F * var6 * var5;
         var3.side += 7.0F * var6 * var5;
         var3.wind = var3.wind + 16.0F * ModelHelper15.m$2(var4 / 1.8F) * var5;
         var3.billow = var3.billow + 10.0F * ModelHelper15.m$2(var4 / 1.8F) * var5;
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, BatmanSkinModel.NestedLA var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper15.m$7(var4, 0.8F, 0.35F) + ModelHelper15.m$7(var4, 1.5F, 0.35F);
         float var7 = (float)Math.sin(var4 * 6.0F) * ModelHelper15.m$b(var4, 1.9F, 2.6F, 0.2F, 0.2F);
         ModelHelper2.NestedLA var8 = var2.arms[0];
         this.k(var8, 0, 58.0F, 6.0F, 70.0F, 85.0F, var5);
         var8.wristX = ModelHelper2.m$c(var8.wristX, 10.0F * var7, var5);
         ModelHelper2.NestedLA var9 = var2.arms[1];
         this.k(var9, 1, 58.0F, 4.0F, 84.0F, 80.0F, var5);
         var9.wristZ = ModelHelper2.m$c(var9.wristZ, 12.0F * var6, var5);
         var2.chestX -= 3.0F * var5;
         var2.headX += 10.0F * var5;
         var2.chestZ += 2.0F * var6 * var5;
         var3.fist = ModelHelper2.m$c(var3.fist, 1.0F, var5);
      }
   }

   private void k(ModelHelper2.NestedLA var1, int var2, float var3, float var4, float var5, float var6, float var7) {
      var1.x = ModelHelper2.m$c(var1.x, var3, var7);
      var1.twist = ModelHelper2.m$c(var1.twist, 0.0F, var7);
      var1.out = ModelHelper2.m$c(var1.out, var4, var7);
      var1.elbow = ModelHelper2.m$c(var1.elbow, var6, var7);
      this.L[var2] = ModelHelper2.m$c(this.L[var2], var5, var7);
   }

   private void a(ModelHelper8 var1, ModelHelper2.NestedLC var2, BatmanSkinModel.NestedLA var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper15.m$9((var4 - 0.15F) / 0.45F) - ModelHelper15.m$9((var4 - 1.7F) / 0.6F);
         var2.chestY -= 20.0F * var6 * var5;
         var2.neckY -= 18.0F * var6 * var5;
         var2.headY -= 34.0F * var6 * var5;
         var2.headX += 6.0F * var6 * var5;
         var2.hipYaw -= 5.0F * var6 * var5;
         var2.look = ModelHelper2.m$c(var2.look, 0.3F, var5);
         var3.twist -= 10.0F * var6 * var5;
      }
   }

   private void l(ModelHelper8 var1, ModelHelper2.NestedLC var2, BatmanSkinModel.NestedLA var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper15.m$9((var4 - 0.1F) / 0.4F);
         float var7 = ModelHelper15.m$9((var4 - 0.6F) / 0.35F);
         float var8 = ModelHelper15.m$9((var4 - 1.05F) / 0.14F);
         float var9 = ModelHelper15.m$9((var4 - 1.8F) / 0.6F);
         ModelHelper2.NestedLA var10 = var2.arms[0];
         float var11 = ModelHelper2.m$c(ModelHelper2.m$c(ModelHelper2.m$c(4.0F, 8.0F, var6), 56.0F, var7), 80.0F, var8);
         float var12 = ModelHelper2.m$c(ModelHelper2.m$c(ModelHelper2.m$c(9.0F, 2.0F, var6), 2.0F, var7), 42.0F, var8);
         float var13 = ModelHelper2.m$c(ModelHelper2.m$c(ModelHelper2.m$c(0.0F, 34.0F, var6), 86.0F, var7), -8.0F, var8);
         float var14 = ModelHelper2.m$c(
            ModelHelper2.m$c(ModelHelper2.m$c(14.0F, 58.0F, var6), 112.0F, var7), 6.0F, var8
         );
         this.k(var10, 0, var11, var12, var13, var14, var5 * (1.0F - var9));
         var10.wristZ = ModelHelper2.m$c(var10.wristZ, -30.0F * var7 * (1.0F - var8), var5);
         float var15 = var7 * (1.0F - var8);
         var2.chestY += (26.0F * var15 - 30.0F * var8 * (1.0F - var9)) * var5;
         var2.hipYaw += (8.0F * var15 - 10.0F * var8 * (1.0F - var9)) * var5;
         var2.headY -= 26.0F * var8 * (1.0F - var9) * var5;
         var2.chestX -= 6.0F * var8 * (1.0F - var9) * var5;
         var2.legs[1].forward += 1.2F * var7 * var5;
         ModelHelper2.NestedLA var16 = var2.arms[1];
         var16.out = ModelHelper2.m$c(var16.out, 18.0F + 14.0F * var8 * (1.0F - var9), var5);
         var16.x = ModelHelper2.m$c(var16.x, 20.0F - 30.0F * var8 * (1.0F - var9), var5);
         var3.twist += (10.0F * var15 - 14.0F * var8 * (1.0F - var9)) * var5;
         var3.wind = var3.wind + 10.0F * ModelHelper15.m$2((var4 - 1.0F) / 1.2F) * var5;
         var3.fist = ModelHelper2.m$c(var3.fist, 1.0F - 0.8F * var8 * (1.0F - var9), var5);
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, BatmanSkinModel.NestedLA var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var7 = ModelHelper15.m$9(var4 / 0.8F) * (1.0F - ModelHelper15.m$9((var4 - 2.5F) / 0.7F));
         float var8 = var7 * var5;
         int var9 = 0;

         while (var9 < 2) {
            ModelHelper2.NestedLA var10 = var2.arms[var9];
            var10.x = ModelHelper2.m$c(var10.x, 14.0F, var8);
            var10.out = ModelHelper2.m$c(var10.out, 82.0F, var8);
            var10.twist = ModelHelper2.m$c(var10.twist, -16.0F, var8);
            var10.elbow = ModelHelper2.m$c(var10.elbow, 18.0F, var8);
            var10.wristX = ModelHelper2.m$c(var10.wristX, -8.0F, var8);
            var2.legs[var9].out += 0.6F * var8;
            var9++;
            if (false) {
               break;
            }
         }

         var2.chestX += 4.0F * var8;
         var2.headX += 12.0F * var8;
         var2.breath += 0.6F * var8;
         var3.spread = Math.max(var3.spread, var8);
         var3.wind += 8.0F * var8;
         var3.flutter = Math.max(var3.flutter, 0.25F * var8);
      }
   }

   private void B(ModelHelper8 var1, ModelHelper2.NestedLC var2, BatmanSkinModel.NestedLA var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper15.m$7(var4, 1.1F, 0.9F);
         ModelHelper2.NestedLA var7 = var2.arms[0];
         this.k(var7, 0, 64.0F, 6.0F, 92.0F, 78.0F, var5);
         this.k(var2.arms[1], 1, 56.0F, 6.0F, 94.0F, 72.0F, var5);
         var2.hipX += 0.5F * var5;
         var2.hipRoll += 2.0F * var5;
         var2.chestX += 2.0F * var5;
         var2.headX += 10.0F * var6 * var5;
         var2.legs[1].out += 0.5F * var5;
         var2.legs[1].forward += 0.8F * var5;
      }
   }

   private void O(ModelHelper8 var1, ModelHelper2.NestedLC var2, BatmanSkinModel.NestedLA var3) {
      float var4 = var1.capeLean * 0.5F + Math.max(0.0F, var1.capeFlap) * 0.6F;
      var3.wind = Math.max(var3.wind, var4 * (1.0F - var1.fly));
      var3.side = var3.side + (var1.capeLean2 * 0.5F - var1.turn * 12.0F);
      var3.twist = var3.twist - var1.turn * 8.0F;
      var3.wind = var3.wind + 14.0F * var1.hurt * var1.hurt;
      float var5 = var1.time;
      var3.wind = ModelHelper2.m$c(var3.wind, 24.0F + 6.0F * (float)Math.sin(var5 * 2.6F), var1.swim);
      var3.flutter = Math.max(var3.flutter, 0.3F * var1.swim);
      float var6 = var1.inWater && !var1.onGround ? 1.0F - var1.swim : 0.0F;
      var3.wind = var3.wind + (12.0F + 5.0F * (float)Math.sin(var5 * 1.8F)) * var6;
      var3.spread = Math.max(var3.spread, 0.25F * var6);
      var3.wind = Math.max(var3.wind, 30.0F * var1.ride);
      float var7 = Math.max(var1.sleep, var1.dying > 0.0F ? 1.0F : 0.0F);
      var3.wind *= 1.0F - var7;
      var3.spread *= 1.0F - var7;
      var3.flutter *= 1.0F - var7;
      var3.side *= 1.0F - var7;
      var3.twist *= 1.0F - var7;
      if (!(var7 > 0.5F)) {
         var3.wind = var3.wind + (1.5F + 1.5F * (float)Math.sin(var1.time * 1.1F));
         var3.side = var3.side + 1.2F * (float)Math.sin(var1.time * 0.7F + 1.0F);
      }
   }

   private void k(NoBone var1, ModelHelper8 var2, ModelHelper2.NestedLC var3, BatmanSkinModel.NestedLA var4) {
      float var6 = var2.time;
      float var7 = ModelHelper2.m$3(var2.memory.m$1(this, 8, var4.spread, var6, 2.2F, 0.7F));
      float var8 = ModelHelper2.m$3(var2.memory.m$1(this, 9, var4.wrap, var6, 2.4F, 0.8F));
      float var9 = var2.memory.m$1(this, 6, k(var4.side, -35.0F, 35.0F), var6, 1.6F, 0.5F);
      float var10 = var2.memory.m$1(this, 7, k(var4.twist, -50.0F, 50.0F), var6, 1.8F, 0.6F);
      float var11 = Math.max(0.0F, k(var4.wind, -10.0F, 85.0F));
      float[] var12 = this.u;
      int var13 = 0;

      while (var13 < 5) {
         float var14 = 2.2F - 0.25F * var13;
         float var15 = 0.42F - 0.03F * var13;
         var12[var13] = var2.memory.m$1(this, 0 + var13, var11 * (0.45F + 0.15F * var13), var6, var14, var15);
         var13++;
         if (false) {
            break;
         }
      }

      float var30 = -(var3.hipPitch + var3.spineX + var3.chestX);
      float var31 = Math.max(0.0F, var30) * (1.0F - var2.fly) * (1.0F - var2.swim);
      float[] var32 = this.t;
      int var16 = 0;

      while (var16 < 2) {
         ModelHelper2.NestedLD var17 = var3.legs[var16];
         var32[var16] = Math.max(0.0F, -var17.thighX - var3.hipPitch);
         var16++;
         if (false) {
            break;
         }
      }

      float var33 = var4.flutter;

      for (int var34 = 0; var34 < 7; var34++) {
         float var18 = this.F[var34];
         float var19 = Math.abs(var18);
         float var20 = this.y[var34];
         float var21 = (float)Math.cos(var20);
         float var22 = var18 < 0.0F ? var32[0] : var32[1];
         var22 = ModelHelper2.m$c(Math.max(var32[0], var32[1]), var22, Math.min(1.0F, var19 * 1.6F));
         float var23 = var7 * (float)Math.pow(var19, 0.8F);
         float var24 = var8 * var19;
         float var25 = 0.0F;
         int var26 = 0;

         while (var26 < 5) {
            float var27 = var12[var26];
            var27 -= var31
                  * (
                     var26 == 0
                        ? 0.0F
                        : (var26 == 1 ? 0.2F : (var26 == 2 ? 0.55F + 0.15F * var8 : 0.8F + 0.25F * var8))
                  )
               + K[var26]
               + (var26 >= 3 ? 8.0F * var8 : 0.0F);
            if (var26 >= 2) {
               var27 = Math.max(var27, Math.max(0.0F, var22 - 12.0F) * (0.6F + 0.1F * var26));
            }

            var27 = Math.min(var27, 80.0F);
            var27 += var33 * (float)Math.sin(var6 * 17.0F - var26 * 1.3F + var34 * 0.9F) * (1.2F + 1.4F * var26);
            double[] var28;
            if (var26 == 0) {
               var28 = k(k(k(X(var9), k(var10)), b(-var27 + 12.0F * var24)), k(var20, 84.0F * var23 - 8.0F * var24));
            } else {
               float var29 = (var27 - var25) * var21;
               var29 += var26 == 1
                  ? 4.0F * var23 - 10.0F * var24
                  : (var26 == 2 ? -78.0F * var23 + 4.0F * var24 : (var26 == 3 ? -12.0F * var23 : 0.0F));
               var29 += var4.billow * 0.35F * (var26 - 1) * (0.5F + 0.5F * var21);
               var28 = k(b(-(var27 - var25) * (1.0F - var21)), k(var20, var29));
            }

            var25 = var27;
            k(var28, this.n);
            var1.m$c(this.f[var34][var26], this.n[0], this.n[1], this.n[2]);
            var26++;
            if (false) {
               break;
            }
         }
      }
   }

   private static double[] b(float var0) {
      double var1 = Math.toRadians(var0);
      double var3 = Math.cos(var1);
      double var5 = Math.sin(var1);
      return new double[]{1.0, 0.0, 0.0, 0.0, var3, -var5, 0.0, var5, var3};
   }

   private static double[] k(float var0) {
      double var1 = Math.toRadians(var0);
      double var3 = Math.cos(var1);
      double var5 = Math.sin(var1);
      return new double[]{var3, 0.0, var5, 0.0, 1.0, 0.0, -var5, 0.0, var3};
   }

   private static double[] X(float var0) {
      double var1 = Math.toRadians(var0);
      double var3 = Math.cos(var1);
      double var5 = Math.sin(var1);
      return new double[]{var3, -var5, 0.0, var5, var3, 0.0, 0.0, 0.0, 1.0};
   }

   private static double[] k(float var0, float var1) {
      double var2 = -Math.cos(var0);
      double var4 = Math.sin(var0);
      double var6 = Math.toRadians(var1);
      double var8 = Math.cos(var6);
      double var10 = Math.sin(var6);
      double var12 = 1.0 - var8;
      return new double[]{
         var8 + var2 * var2 * var12,
         -var4 * var10,
         var2 * var4 * var12,
         var4 * var10,
         var8,
         -var2 * var10,
         var2 * var4 * var12,
         var2 * var10,
         var8 + var4 * var4 * var12
      };
   }

   private static double[] k(double[] var0, double[] var1) {
      double[] var3 = new double[9];

      for (int var4 = 0; var4 < 3; var4++) {
         for (int var5 = 0; var5 < 3; var5++) {
            var3[var4 * 3 + var5] = var0[var4 * 3] * var1[var5]
               + var0[var4 * 3 + 1] * var1[3 + var5]
               + var0[var4 * 3 + 2] * var1[6 + var5];
         }
      }

      return var3;
   }

   private static void k(double[] var0, float[] var1) {
      double var2 = Math.asin(Math.max(-1.0, Math.min(1.0, -var0[6])));
      var1[0] = (float)Math.toDegrees(Math.atan2(var0[7], var0[8]));
      var1[1] = (float)Math.toDegrees(var2);
      var1[2] = (float)Math.toDegrees(Math.atan2(var0[3], var0[0]));
   }

   private void k(NoBone var1, ModelHelper8 var2, BatmanSkinModel.NestedLA var3) {
      int var5 = 0;

      while (var5 < 2) {
         var1.m$c(this.w[var5], 0.0F, (var5 == 0 ? -1 : 1) * this.L[var5], 0.0F);
         var5++;
         if (false) {
            break;
         }
      }

      float var10 = Math.max(
         ModelHelper15.m$0(var2.time, 4.1F, 1939), Math.max(var2.sleep, var2.dying > 0.0F ? 1.0F : 0.0F)
      );
      float var11 = Math.max(var10, 0.6F * var2.hurt);
      var1.scale(this.x, 1.0F, 1.0F - 0.4F * var11, 1.0F);
      int var6 = 0;

      while (var6 < 2) {
         boolean var7 = var6 == 0;
         float var8 = !var2.m$7(var7) && !var2.m$0(var7) ? 1.0F : 0.6F;
         float var9 = var3.fist * var8 * (1.0F - 0.6F * var2.sleep) * (var2.dying > 0.0F ? 0.4F : 1.0F);
         var1.m$c(this.o[var6], 10.0F * var9, 0.0F, (var7 ? 75 : -75) * var9);
         var6++;
         if (false) {
            break;
         }
      }
   }

   private static float k(float var0, float var1, float var2) {
      return var0 < var1 ? var1 : (var0 > var2 ? var2 : var0);
   }

   @Override
   public int m$1(boolean var1) {
      this.m$f();
      return this.p[var1 ? 0 : 1];
   }

   private static final class NestedLA {
      float wind;
      float side;
      float twist;
      float billow;
      float spread;
      float wrap;
      float flutter;
      float fist;

      BatmanSkinModel.NestedLA clear() {
         this.wind = this.side = this.twist = this.billow = this.spread = this.wrap = this.flutter = 0.0F;
         this.fist = 1.0F;
         return this;
      }
   }
}
