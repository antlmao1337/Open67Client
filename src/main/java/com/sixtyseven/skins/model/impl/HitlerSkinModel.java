package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.MissingModelAsset;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.NoBone;

public final class HitlerSkinModel extends ModelHelper16 {
   private final ModelHelper2 F = new ModelHelper2();
   private final ModelHelper2.NestedLC n = new ModelHelper2.NestedLC();
   private final int[] q = new int[2];
   private final int[] K = new int[2];
   private final int[][][] D = new int[2][5][3];
   private int h;

   public HitlerSkinModel() {
      super(
         "hitler",
         "Adolf Hitler",
         ModelHelper16.EnumLA.PEOPLE,
         "Historical figure with painted materials and full-body movement. Model by thejakeburton (CC BY 4.0)."
      );
      ModelHelper2.NestedLE var1 = this.F.style;
      var1.stride = 5.4F;
      var1.lift = 1.5F;
      var1.bob = 0.23F;
      var1.sway = 0.18F;
      var1.roll = 1.7F;
      var1.twist = 3.8F;
      var1.lean = 1.3F;
      var1.armSwing = 18.0F;
      var1.armOut = 2.0F;
      var1.elbow = 9.0F;
      var1.elbowSwing = 12.0F;
      var1.runStride = 8.0F;
      var1.runLift = 3.1F;
      var1.runBob = 0.65F;
      var1.runArmSwing = 40.0F;
      var1.runElbow = 68.0F;
      var1.steady = 0.88F;
      var1.breath = 0.65F;
      var1.weightShift = 0.6F;
      var1.flail = 0.55F;
   }

   @Override
   public int m$4() {
      return 2048;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/hitler.s67");
      NoBone var3 = var1.m$f();
      ModelHelper2 var4 = this.F;
      var4.hips = k(var3, "Hips");
      var4.spine = k(var3, "Spine");
      this.h = k(var3, "Spine1");
      var4.chest = k(var3, "Spine2");
      var4.neck = k(var3, "Neck");
      var4.head = k(var3, "Head");
      String[] var5 = new String[]{"Thumb", "Index", "Middle", "Ring", "Pinky"};

      for (int var6 = 0; var6 < 2; var6++) {
         String var7 = var6 == 0 ? "Right" : "Left";
         var4.thigh[var6] = k(var3, var7 + "UpLeg");
         var4.shin[var6] = k(var3, var7 + "Leg");
         var4.foot[var6] = k(var3, var7 + "Foot");
         this.K[var6] = k(var3, var7 + "ToeBase");
         this.q[var6] = k(var3, var7 + "Shoulder");
         var4.arm[var6] = k(var3, var7 + "Arm");
         var4.fore[var6] = k(var3, var7 + "ForeArm");
         var4.hand[var6] = k(var3, var7 + "Hand");

         for (int var8 = 0; var8 < 5; var8++) {
            int var9 = 0;

            while (var9 < 3) {
               int[] var10000 = this.D[var6][var8];
               String var10004 = var5[var8];
               int var10 = var9 + 1;
               String var11 = var10004;
               var10000[var9] = k(var3, var7 + "Hand" + var11 + var10);
               var9++;
               if (false) {
                  break;
               }
            }
         }
      }
   }

   private static int k(NoBone var0, String var1) {
      for (int var3 = 0; var3 < var0.m$1(); var3++) {
         String var4 = var0.names[var3];
         if (var4.equals(var1)
            || var4.startsWith(var1 + "_") && var4.substring(var1.length() + 1).chars().allMatch(Character::isDigit)) {
            return var3;
         }
      }

      throw new IllegalStateException("Missing Hitler joint: " + var1);
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (var2.firstPerson) {
         this.k(var1, var2, 0.0F);
      } else {
         ModelHelper2 var4 = this.F;
         var4.m$d(var1);
         ModelHelper2.NestedLC var5 = var4.m$6(var2, this.n.clear());
         float var6 = (1.0F - var2.move) * (1.0F - var2.crouch) * (1.0F - var2.airborne);
         float var7 = Math.max(Math.max(var2.swim, var2.fly), Math.max(var2.ride, var2.sleep));
         float var8 = ModelHelper15.m$9(var2.showOff) * var6 * (1.0F - var7) * (var2.dying > 0.0F ? 0 : 1);
         float var9 = var2.showOffTime % 7.0F;
         float var10 = ModelHelper15.m$9((var9 - 1.0F) / 0.6F)
            * (1.0F - ModelHelper15.m$9((var9 - 3.5F) / 0.7F))
            * var8;
         var5.arms[0].x += 16.0F * var10;
         var5.arms[0].elbow += 58.0F * var10;
         var5.arms[0].twist -= 28.0F * var10;
         var5.arms[1].x += 13.0F * var10;
         var5.arms[1].elbow += 40.0F * var10;
         var5.arms[1].twist += 24.0F * var10;
         var5.headX -= 7.0F * var10;
         var5.headY = var5.headY + 14.0F * (float)Math.sin(var2.showOffTime * 0.7F) * var8;
         var4.m$8(var2, var5);
         var4.m$g(var5);
         var4.m$h(var2, var5);
         var4.m$7(var2, var5);
         if (var2.emote) {
            var4.m$j(var2, var5);
         }

         var4.m$k(var1, var2, var5);
         var1.m$c(this.h, var5.chestX * 0.12F, var5.chestY * 0.18F, 0.0F);
         int var11 = 0;

         while (var11 < 2) {
            float var12 = var11 == 0 ? -1.0F : 1.0F;
            float var13 = var2.walkPos * 0.6662F + var11 * (float) Math.PI;
            var1.m$c(this.q[var11], 0.0F, var12 * (float)Math.cos(var13) * 1.3F * var2.move * (1.0F - var7), 0.0F);
            var1.m$c(this.K[var11], -Math.max(0.0F, -var5.legs[var11].footPitch) * 0.25F * (1.0F - var7), 0.0F, 0.0F);
            var11++;
            if (false) {
               break;
            }
         }

         this.k(var1, var2, var10);
      }
   }

   private void k(NoBone var1, ModelHelper8 var2, float var3) {
      for (int var5 = 0; var5 < 2; var5++) {
         boolean var6 = var2.m$7(var5 == 0) || (var5 == 0 ? var2.rightBusy : var2.leftBusy);
         boolean var7 = var2.using && var2.useRight == (var5 == 0);
         float var8 = var2.emote ? 7.0F : ModelHelper2.m$c(14.0F, 30.0F, var2.sprint);
         if (var6 || var7) {
            var8 = 62.0F;
         }

         var8 = ModelHelper2.m$c(var8, 24.0F, var3);

         for (int var9 = 0; var9 < 5; var9++) {
            float var10 = !var6 && !var7 ? 1.8F * (float)Math.sin(var2.time * 1.1F + var9 * 0.8F + var5) : 0.0F;
            int var11 = 0;

            while (var11 < 3) {
               float var12 = (var8 + var10 + var9 * 1.1F) * (var9 == 0 ? 0.32F : (var11 == 0 ? 0.5F : 0.7F));
               var1.m$c(this.D[var5][var9][var11], var12, 0.0F, 0.0F);
               var11++;
               if (false) {
                  break;
               }
            }
         }
      }
   }

   @Override
   public int m$1(boolean var1) {
      this.m$f();
      return this.F.arm[var1 ? 0 : 1];
   }
}
