package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.MissingModelAsset;
import com.sixtyseven.skins.model.ModelHelper10;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper5;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.ModelRecord;
import com.sixtyseven.skins.model.NoBone;
import java.util.Arrays;
import java.util.Map;

public final class VeritySkinModel extends ModelHelper16 {
   private static final String s = "/assets/sixtyseven/models/skins/verity.s67";
   private ModelHelper5 K;
   private boolean[] q;
   private int A;
   private final int[] E = new int[2];
   private final int[][] F = new int[2][3];
   private final ModelHelper2 o = new ModelHelper2();
   private final ModelHelper2.NestedLC Z = new ModelHelper2.NestedLC();
   private final float[] m = new float[1];
   private final float[] f = new float[3];
   private final float[] n = new float[2];
   private static final int x = 0;
   private static final int w = 2;
   private static final int t = 4;
   private static final int u = 5;
   private static final float I = 23.7F;
   private static final float h = 19.5F;
   private static final float D = 21.5F;
   private final VeritySkinModel.NestedLA L = new VeritySkinModel.NestedLA();

   public VeritySkinModel() {
      super(
         "verity",
         "Verity",
         ModelHelper16.EnumLA.BRAINROT,
         "The Verity monster from PnTMC's horror series: tall, thin, long arms, that grin. Model by GranDussek."
      );
      ModelHelper2.NestedLE var1 = this.o.style;
      var1.tuck = 1.9F;
      var1.squash = 5.5F;
      var1.flail = 1.2F;
      var1.breath = 0.0F;
      var1.weightShift = 0.0F;
   }

   @Override
   public int m$4() {
      return 1024;
   }

   @Override
   public float m$b() {
      return 0.79F;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      Map var3 = MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/verity.s67");
      this.K = (ModelHelper5)var3.get("mixamo.com");
      NoBone var4 = var1.m$f();
      ModelHelper2 var5 = this.o;
      var5.hips = k(var4, "Hips");
      var5.spine = k(var4, "Spine");
      this.A = k(var4, "Spine1");
      var5.chest = k(var4, "Spine2");
      var5.neck = k(var4, "Neck");
      var5.head = k(var4, "Head");

      for (int var6 = 0; var6 < 2; var6++) {
         String var7 = var6 == 0 ? "Right" : "Left";
         var5.thigh[var6] = k(var4, var7 + "UpLeg");
         var5.shin[var6] = k(var4, var7 + "Leg");
         var5.foot[var6] = k(var4, var7 + "Foot");
         this.E[var6] = k(var4, var7 + "Shoulder");
         var5.arm[var6] = k(var4, var7 + "Arm");
         var5.fore[var6] = k(var4, var7 + "ForeArm");
         var5.hand[var6] = k(var4, var7 + "Hand");
         int var8 = 0;

         while (var8 < 3) {
            this.F[var6][var8] = k(var4, var7 + "HandIndex" + (var8 + 1));
            var8++;
            if (false) {
               break;
            }
         }
      }

      this.q = new boolean[var4.m$1()];
      Arrays.fill(this.q, true);

      for (int var9 = 0; var9 < 2; var9++) {
         this.q[this.E[var9]] = false;
         boolean[] var10 = var4.m$b(var5.arm[var9]);

         for (int var11 = 0; var11 < var10.length; var11++) {
            if (var10[var11]) {
               this.q[var11] = false;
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

      throw new IllegalStateException("Verity has no bone " + var1);
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (!var2.firstPerson) {
         ModelHelper2 var3 = this.o;
         ModelHelper2.NestedLC var4 = this.Z;
         VeritySkinModel.NestedLA var5 = this.L;
         var5.clear();
         var3.m$d(var1);
         if (var2.emote) {
            var3.m$j(var2, var4);
            var3.m$k(var1, var2, var4);
            var5.hunch = -6.0F;
            var5.shrug = 0.4F;
            var5.curl = 25.0F;
            this.n[0] = this.n[1] = 0.0F;
            this.k(var1, var2, var5);
         } else {
            var4.clear();
            this.k(var2, var4, var5);
            var3.m$0(var2, var4);
            var3.m$a(var2, var4);
            this.k(var2, var4);
            var3.m$8(var2, var4);
            this.X(var2, var4, var5);
            this.b(var2, var4, var5);
            var3.m$g(var4);
            this.k(var1, var4, var5.knees);
            var3.m$h(var2, var4);
            this.l(var2, var4, var5);
            var3.m$7(var2, var4);
            var3.m$k(var1, var2, var4);
            this.k(var1, var2, var5);
         }
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, VeritySkinModel.NestedLA var3) {
      float var5 = var1.time;
      float var6 = var1.crouch;
      float var7 = var1.sprint * (1.0F - var6);
      float var8 = ModelHelper2.m$3(var1.move / ModelHelper2.m$c(0.55F, 0.18F, var6));
      float var9 = var8 * (1.0F - var1.airborne);
      float var10 = 1.0F - Math.min(1.0F, var8 * 3.0F);
      float var11 = var1.phase();
      float var12 = (float)Math.sin(var5 * 1.6F);
      var2.breath = (0.5F + 0.5F * var12) * var10;
      float var13 = (float)Math.sin(var5 * 0.95F + 0.6F * (float)Math.sin(var5 * 0.31F));
      float var14 = (float)Math.sin(var5 * 0.63F + 1.3F);
      var2.hipX += 0.55F * var13 * var10 * (1.0F - var6 * 0.5F);
      var2.hipRoll += 2.2F * var13 * var10;
      var2.chestZ -= 3.2F * var13 * var10;
      var2.hipPitch += 1.2F * var14 * var10;
      var2.chestX += (1.1F * var12 - 1.5F * var14) * var10;
      boolean var4 = false;
      var3.shrug += 0.15F * (0.5F + 0.5F * var12) * var10;
      var2.neckZ += 2.5F * var13 * var10;
      float var15 = ModelHelper2.m$c(-9.0F, -28.0F, var7) * (1.0F - var6) - 40.0F * var6;
      var3.hunch += var15;
      var2.spineX += var15 * 0.35F;
      var2.chestX += var15 * 0.35F;
      var2.hipPitch = var2.hipPitch + (ModelHelper2.m$c(-2.0F, -14.0F, var7) * (1.0F - var6) - 12.0F * var6);
      var2.neckX = var2.neckX + (ModelHelper2.m$c(-8.0F, -4.0F, var7) - 6.0F * var6);
      var3.shrug += 0.55F + 0.25F * var6;
      var2.steady = ModelHelper2.m$c(0.75F, 0.95F, Math.max(var7, var6));
      float var16 = ModelHelper2.m$c(19.5F, 21.5F, var7) * var9;
      float var17 = ModelHelper2.m$c(2.2F, 6.5F, var7) * var9;
      float var18 = 0.0F;
      float[] var19 = this.f;
      int var20 = 0;

      while (var20 < 2) {
         ModelHelper2.NestedLD var21 = var2.legs[var20];
         float var22 = var20 == 0 ? 0.0F : (float) Math.PI;
         float var23 = 1.0F - var6;
         if (var23 > 0.001F) {
            var18 = Math.max(var18, k(k(var11 + var22), var16, var17, var7, 0.0F, var9, var19) * var23);
            var21.forward = var21.forward + var19[0] * var23;
            var21.up = var21.up + var19[1] * var23;
            var21.footPitch = var21.footPitch + var19[2] * var23;
         }

         if (var6 > 0.001F) {
            k(k(2.0F * var11 + var22), 9.75F * var9, 3.4F * var9, 0.0F, 1.0F, var9, var19);
            var21.forward = var21.forward + var19[0] * var6;
            var21.up = var21.up + var19[1] * var6;
            var21.footPitch = var21.footPitch + var19[2] * var6;
         }

         var21.kneeOut = 4.0F * var9 * (1.0F - var6);
         var21.out = 1.6F * var6;
         var20++;
         if (var4) {
            break;
         }
      }

      float var25 = k(var11);
      float var26 = ModelHelper15.m$2((var25 - 0.5F) / 0.32F) * var9 * (1.0F - var7) * (1.0F - var6);
      var2.hipY -= var18 + 0.5F * var9 + 1.3F * var26;
      var2.hipRoll += 3.5F * var26;
      var2.chestX -= 5.0F * var26;
      var2.chestZ -= 2.5F * var26;
      var2.neckX += 6.0F * var26;
      var3.shrug -= 0.25F * var26;
      float var27 = ModelHelper2.m$c((float)Math.cos(var11), (float)Math.cos(2.0F * var11), var6);
      float var28 = ModelHelper2.m$c((float)Math.sin(var11), (float)Math.sin(2.0F * var11), var6);
      var2.hipX = var2.hipX + ModelHelper2.m$c(0.7F, 0.3F, var7) * var28 * var9 * (1.0F + var6);
      var2.hipRoll = var2.hipRoll + ModelHelper2.m$c(4.0F, 2.0F, var7) * var28 * var9;
      var2.chestZ = var2.chestZ - ModelHelper2.m$c(3.0F, 1.0F, var7) * var28 * var9 * (1.0F + var6 * 1.5F);
      float var24 = ModelHelper2.m$c(6.0F, 9.0F, var7) * var9;
      var2.hipYaw += var24 * var27;
      var2.chestY -= var24 * 1.5F * var27;
      var3.roll += var28 * var9 * (0.6F + 0.8F * var6);
      var2.hipY = var2.hipY + 1.1F * (float)Math.cos(2.0F * var11) * var7 * var9;
      var2.hipY -= 8.5F * var6;
      var3.knees = var3.knees + 30.0F * var6 * (1.0F - var1.airborne);
      var2.hipZ += 1.2F * var6;
      var2.headX += 6.0F * var6;
      var3.curl += 20.0F * var6;
      var3.curl += 18.0F;
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      float var4 = var1.time;
      float var5 = var1.crouch;
      float var6 = var1.sprint * (1.0F - var5) * (1.0F - var1.airborne);
      float var7 = ModelHelper2.m$3(var1.move / ModelHelper2.m$c(0.55F, 0.18F, var5));
      float var8 = var7 * (1.0F - var1.airborne);
      float var9 = var1.phase();
      float var10 = var2.hipPitch + var2.spineX + var2.chestX;
      int var11 = 0;

      while (var11 < 2) {
         ModelHelper2.NestedLA var12 = var2.arms[var11];
         float var13 = var11 == 0 ? 1.0F : -1.0F;
         float var14 = (float)Math.cos(var9) * var13;
         float var15 = -var10 * 0.95F;
         float var16 = 9.0F * var14 * var8 * (1.0F - var6);
         float var17 = (26.0F + 6.0F * var14 * var8) * var5;
         float var18 = (float)Math.sin(var4 * 9.5F + var13 * 1.7F) * 0.6F
            + (float)Math.sin(var9 * 1.5F + var11 * 2.4F) * 0.7F;
         float var19 = (-32.0F + 16.0F * var18) * var6;
         float var20 = var15 * (1.0F - var6 * 0.7F) + var16 + var17 + var19;
         float var21 = var1.memory.m$1(this, 0 + var11, var20, var4, 1.7F, 0.32F);
         var12.x += var21;
         float var22 = -1.0F + 3.5F * var5 + (6.0F + 6.0F * var18) * var6 - var13 * 2.5F * var2.hipRoll * 0.4F;
         var12.out = var12.out + var1.memory.m$1(this, 2 + var11, var22, var4, 1.3F, 0.35F);
         var12.elbow = var12.elbow
            + (7.0F + 12.0F * var5 + (22.0F + 14.0F * var18) * var6 + 4.0F * var8 * Math.max(0.0F, var14));
         var12.twist += 6.0F * var6;
         var11++;
         if (false) {
            break;
         }
      }
   }

   private void l(ModelHelper8 var1, ModelHelper2.NestedLC var2, VeritySkinModel.NestedLA var3) {
      float var5 = var1.airborne * (1.0F - var1.swim) * (1.0F - var1.fly);
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper2.m$3(-var1.verticalSpeed / 0.4F);
         float var7 = ModelHelper2.m$3(var1.verticalSpeed / 0.25F);
         var3.curl -= 25.0F * var6 * var5;
         int var8 = 0;

         while (true) {
            if (var8 >= 2) {
               var3.shrug += 0.3F * var7 * var5;
               break;
            }

            ModelHelper2.NestedLA var9 = var2.arms[var8];
            float var10 = var1.memory.m$1(this, 5 + var8, var6, var1.time, 1.6F + 0.3F * var8, 0.4F);
            var9.x = ModelHelper2.m$c(var9.x, 6.0F + 12.0F * var7 - 6.0F * var10, var5);
            var9.out = ModelHelper2.m$c(var9.out, 14.0F + 38.0F * var10, var5);
            var9.elbow = ModelHelper2.m$c(var9.elbow, 16.0F + 22.0F * var10, var5);
            if (false) {
               break;
            }

            var8++;
         }

         float var12 = ModelHelper15.m$9((var1.air - 0.6F) / 0.4F) * var6 * var5;
         if (var12 > 0.001F) {
            int var13 = 0;

            while (var13 < 2) {
               ModelHelper2.NestedLA var14 = var2.arms[var13];
               float var11 = (float)Math.sin(var1.time * 7.0F + var13 * 1.6F);
               var14.out = ModelHelper2.m$c(var14.out, 128.0F + 16.0F * var11, var12);
               var14.x = ModelHelper2.m$c(var14.x, 8.0F + 18.0F * var11, var12);
               var14.elbow = ModelHelper2.m$c(var14.elbow, 18.0F + 14.0F * var11, var12);
               var13++;
               if (false) {
                  break;
               }
            }

            var2.headX += 12.0F * var12;
         }
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, VeritySkinModel.NestedLA var3) {
      if (var1.showOff > 0.0F) {
         float var9 = var1.showOffTime % 9.2F;
         float var10 = var1.showOff;
         this.k(var1, var2, var3, var9, ModelHelper15.m$b(var9, 0.0F, 3.2F, 0.3F, 0.25F) * var10, 1.0F);
         this.X(var1, var2, var3, var9 - 2.6F, ModelHelper15.m$b(var9, 2.6F, 4.1F, 0.12F, 0.2F) * var10, 0.9F);
         this.b(var1, var2, var3, var9 - 3.9F, ModelHelper15.m$b(var9, 3.9F, 6.3F, 0.9F, 0.25F) * var10);
         this.l(var1, var2, var3, var9 - 6.0F, ModelHelper15.m$b(var9, 6.0F, 9.2F, 0.12F, 1.0F) * var10);
      } else {
         float var5 = (1.0F - var1.airborne)
            * (1.0F - var1.crouch)
            * (1.0F - var1.swim)
            * (1.0F - var1.ride)
            * (1.0F - var1.sleep)
            * (1.0F - var1.fly);
         float var6 = var1.idle * var5 * (var1.dying > 0.0F ? 0 : 1);
         if (!(var6 <= 0.001F)) {
            int var7 = ModelHelper15.m$5(var1.still, 3.0F, 7.5F, 4, 32321, this.m);
            float var8 = this.m[0];
            switch (var7) {
               case 0:
                  this.k(
                     var1,
                     var2,
                     var3,
                     var8,
                     ModelHelper15.m$b(var8, 0.0F, 4.6F, 0.4F, 0.6F) * var6,
                     var8 > 3.4F ? 0 : 1
                  );
                  break;
               case 1:
                  this.X(var1, var2, var3, var8, ModelHelper15.m$b(var8, 0.0F, 1.8F, 0.1F, 0.3F) * var6, 0.7F);
                  break;
               case 2:
                  this.X(var1, var2, var3, var8, ModelHelper15.m$b(var8, 0.0F, 4.2F, 0.3F, 0.3F) * var6);
                  break;
               case 3:
                  this.k(var1, var2, var3, var8, ModelHelper15.m$b(var8, 0.0F, 3.6F, 0.3F, 0.5F) * var6);
            }
         }
      }
   }

   private void k(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, VeritySkinModel.NestedLA var3, float var4, float var5, float var6
   ) {
      if (!(var5 <= 0.001F)) {
         float var7 = ModelHelper15.m$9(var4 / 2.2F);
         float var8 = 1.5F * (float)Math.sin(var4 * 31.0F) * ModelHelper15.m$9((var4 - 1.6F) / 0.4F);
         var2.headZ += (-62.0F * var7 + var8) * var5;
         var3.neckZ += -22.0F * var7 * var5;
         var2.headX -= 6.0F * var7 * var5;
         var2.headY += 8.0F * var7 * var5;
         var2.chestZ += 4.0F * var7 * var5;
         var2.look *= 1.0F - 0.6F * var5;
         var3.curl += 10.0F * var7 * var5;
      }
   }

   private void X(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, VeritySkinModel.NestedLA var3, float var4, float var5, float var6
   ) {
      if (!(var5 <= 0.001F)) {
         int var8 = (int)Math.floor(var4 * 13.0F);
         float var9 = var5 * var6;
         var2.headZ = var2.headZ + 34.0F * k(var8, 1) * var9;
         var2.headY = var2.headY + 26.0F * k(var8, 2) * var9;
         var2.headX = var2.headX + 16.0F * k(var8, 3) * var9;
         var2.chestZ = var2.chestZ + 6.0F * k(var8, 4) * var9;
         var3.shrug = var3.shrug + 0.6F * Math.abs(k(var8, 5)) * var9;
         var3.curl = var3.curl + 40.0F * k(var8, 6) * var9;
         int var10 = 0;

         while (var10 < 2) {
            ModelHelper2.NestedLA var11 = var2.arms[var10];
            var11.x = var11.x + 12.0F * k(var8, 7 + var10) * var9;
            var11.out = var11.out + 8.0F * k(var8, 9 + var10) * var9;
            var11.elbow = var11.elbow + 18.0F * Math.abs(k(var8, 11 + var10)) * var9;
            var10++;
            if (false) {
               break;
            }
         }
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, VeritySkinModel.NestedLA var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         var3.spread = Math.max(var3.spread, var5 * 0.92F);
         int var7 = 0;

         while (true) {
            if (var7 < 2) {
               ModelHelper2.NestedLA var8 = var2.arms[var7];
               var8.x *= 1.0F - var5;
               if (false) {
                  break;
               }

               var8.out *= 1.0F - var5;
               var8.elbow *= 1.0F - var5 * 0.7F;
               var7++;
               if (true) {
                  continue;
               }
            }

            var3.curl -= 30.0F * var5;
            var3.shrug += 0.2F * var5;
            var2.chestX += 5.0F * var5;
            var2.headX += 4.0F * var5;
            var2.headZ = var2.headZ
               + 3.0F * (float)Math.sin(var4 * 23.0F) * ModelHelper15.m$9((var4 - 1.2F) / 0.3F) * var5;
            break;
         }
      }
   }

   private void l(ModelHelper8 var1, ModelHelper2.NestedLC var2, VeritySkinModel.NestedLA var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var7 = ModelHelper15.m$9(var4 / 0.35F) * (1.0F - ModelHelper15.m$9((var4 - 0.35F) / 0.12F));
         float var8 = ModelHelper15.m$9((var4 - 0.35F) / 0.16F) * (1.0F - ModelHelper15.m$9((var4 - 1.7F) / 1.1F));
         float var9 = (float)Math.sin(var4 * 47.0F) * ModelHelper15.m$9((var4 - 0.5F) / 0.1F) * var8;
         var2.hipY -= (3.0F * var7 + 4.5F * var8) * var5;
         var2.hipZ += (1.5F * var7 - 5.5F * var8) * var5;
         var2.hipPitch -= 8.0F * var8 * var5;
         var2.spineX -= 8.0F * var8 * var5;
         var2.chestX += (-10.0F * var7 - 14.0F * var8) * var5;
         var2.headX += 22.0F * var8 * var5;
         var2.headZ += 1.2F * var9 * var5;
         var3.shrug += (0.4F * var7 + 0.3F * var8) * var5;
         var3.curl += (35.0F * var7 - 45.0F * var8) * var5;
         ModelHelper2.NestedLD var10 = var2.legs[1];
         var10.forward += 7.0F * var8 * var5;
         var10.up = var10.up + 2.5F * ModelHelper15.m$2((var4 - 0.35F) / 0.3F) * var5;
         var10.kneeOut += 12.0F * var8 * var5;
         var2.legs[0].forward -= 3.0F * var8 * var5;
         var2.legs[0].kneeOut += 10.0F * (var7 + var8) * var5;
         int var11 = 0;

         while (var11 < 2) {
            ModelHelper2.NestedLA var12 = var2.arms[var11];
            float var13 = ModelHelper2.m$c(-10.0F, 108.0F, var8);
            var12.x = ModelHelper2.m$c(var12.x, var13 + 2.0F * var9, var5 * Math.max(var7, var8));
            var12.out = ModelHelper2.m$c(var12.out, ModelHelper2.m$c(10.0F, 4.0F, var8), var5 * Math.max(var7, var8));
            var12.elbow = ModelHelper2.m$c(
               var12.elbow, ModelHelper2.m$c(40.0F, 4.0F, var8), var5 * Math.max(var7, var8)
            );
            var12.twist = ModelHelper2.m$c(var12.twist, -16.0F * var8, var5);
            var11++;
            if (false) {
               break;
            }
         }
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, VeritySkinModel.NestedLA var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper15.m$9(var4 / 1.6F) * (1.0F - ModelHelper15.m$9((var4 - 3.0F) / 0.18F));
         var2.headY += 95.0F * var6 * var5;
         var2.neckY += 25.0F * var6 * var5;
         var2.headZ -= 10.0F * var6 * var5;
         var2.chestY += 10.0F * var6 * var5;
         var2.look *= 1.0F - var5;
         var2.headY = var2.headY - 14.0F * ModelHelper15.m$2((var4 - 3.05F) / 0.35F) * var5;
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, VeritySkinModel.NestedLA var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper15.m$9(var4 / 1.8F) * (1.0F - ModelHelper15.m$9((var4 - 2.4F) / 0.2F));
         ModelHelper2.NestedLA var7 = var2.arms[0];
         var7.x += 62.0F * var6 * var5;
         var7.out += 6.0F * var6 * var5;
         var7.elbow += 10.0F * var6 * var5;
         var7.wristX -= 25.0F * var6 * var5;
         var3.curl -= 40.0F * var6 * var5;
         var2.headX += 6.0F * var6 * var5;
         var2.headZ += 12.0F * var6 * var5;
         var2.chestY -= 8.0F * var6 * var5;
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, VeritySkinModel.NestedLA var3) {
      if (!(var1.sleep > 0.5F) && !(var1.dying > 0.0F)) {
         float var4 = var1.time;
         float var5 = 3.1F;
         int var6 = (int)Math.floor(var4 / var5);
         float var7 = var6 * var5 + ModelHelper10.m$0(var6, 21, 32321) * var5 * 0.5F;
         float var8 = 0.25F + ModelHelper10.m$0(var6, 22, 32321) * 0.6F;
         float var9 = var4 - var7;
         float var10 = var9 <= 0.0F
            ? 0.0F
            : ModelHelper15.m$9(var9 / 0.06F) * (1.0F - ModelHelper15.m$9((var9 - var8) / 0.7F));
         float var11 = ModelHelper10.m$0(var6, 23, 32321);
         float var12 = ModelHelper10.m$0(var6, 24, 32321) < 0.5F ? -1.0F : 1.0F;
         float var13 = 0.6F + 0.6F * ModelHelper10.m$0(var6, 25, 32321);
         float var14 = var10 * (var11 < 0.85F ? 1 : 0) * (1.0F - var1.showOff);
         if (var14 > 0.001F) {
            var2.headZ += var12 * (var11 < 0.55F ? 24 : 9) * var13 * var14;
            var2.headY += var12 * (var11 < 0.55F ? 6 : 22) * var13 * var14;
            var2.headX = var2.headX + (ModelHelper10.m$0(var6, 26, 32321) - 0.5F) * 14.0F * var14;
            var3.shrug += 0.25F * var14 * (var11 < 0.55F ? 1 : 0);
         }

         var3.curl = var3.curl + 12.0F * k((int)Math.floor(var4 * 2.3F), 30) * (1.0F - var1.sprint);
      }
   }

   private void k(NoBone var1, ModelHelper8 var2, VeritySkinModel.NestedLA var3) {
      float var5 = var2.time;
      float var6 = Math.max(
         Math.max(var2.swim, var2.fly),
         Math.max(var2.sleep, Math.max(var2.ride * 0.6F, var2.dying > 0.0F ? 1.0F : 0.0F))
      );
      float var7 = 1.0F - var6;
      float var8 = var2.memory.m$1(this, 4, var3.hunch * var7, var5, 3.0F, 0.9F);
      var1.m$c(this.A, var8 * 0.3F, 0.0F, 0.0F);
      ModelHelper2 var9 = this.o;
      float var10 = var3.shrug * var7;

      for (int var11 = 0; var11 < 2; var11++) {
         float var12 = var11 == 0 ? -1.0F : 1.0F;
         float var13 = var3.roll * (var11 == 0 ? 1 : -1);
         float var14 = 9.0F * var10 + 4.0F * var13;
         float var15 = 10.0F * var10;
         var1.m$c(this.E[var11], 0.0F, var12 * var15, var12 * var14);
         var1.m$c(var9.arm[var11], 0.0F, -var12 * var15 * 0.6F, -var12 * var14);
         float var16 = Math.max(-35.0F, Math.min(70.0F, var2.m$4(var11 == 0) ? 70.0F : var3.curl))
            * (1.0F - var3.spread);
         int var17 = 0;

         while (var17 < 3) {
            var1.m$c(this.F[var11][var17], 0.0F, 0.0F, -var12 * var16 * (var17 == 0 ? 0.45F : 0.75F));
            var17++;
            if (false) {
               break;
            }
         }
      }

      for (int var18 = 0; var18 < 2; var18++) {
         if (this.n[var18] != 0.0F) {
            var1.m$c(var9.foot[var18], 0.0F, this.n[var18] * var7, 0.0F);
         }
      }

      if (var3.neckZ != 0.0F) {
         var1.m$c(var9.neck, 0.0F, 0.0F, var3.neckZ);
      }

      if (var3.spread > 0.001F && this.K != null) {
         this.K.m$0(var1, 0.0F, var3.spread, false, this.q);
      }
   }

   private void k(NoBone var1, ModelHelper2.NestedLC var2, float var3) {
      ModelHelper2 var5 = this.o;

      for (int var6 = 0; var6 < 2; var6++) {
         this.n[var6] = 0.0F;
         if (!(var3 <= 0.01F)) {
            ModelHelper2.NestedLD var7 = var2.legs[var6];
            float var8 = var6 == 0 ? -1.0F : 1.0F;
            float[] var9 = k(var7.thighX, -var8 * var7.turnOut, var8 * var7.thighZ);
            float[] var10 = k(-var7.knee, 0.0F, 0.0F);
            float[] var11 = k(var7.footX, 0.0F, var8 * var7.footZ);
            ModelRecord var12 = var1.m$4(var5.thigh[var6]);
            ModelRecord var13 = var1.m$4(var5.shin[var6]);
            ModelRecord var14 = var1.m$4(var5.foot[var6]);
            float[] var15 = k(var9, var10);
            ModelRecord var16 = k(var9, var13.sub(var12)).add(k(var15, var14.sub(var13)));
            float[] var17 = k(var16.norm(), var8 * var3);
            float[] var18 = k(var17, var9);
            float[] var19 = X(var18);
            var7.thighX = var19[0];
            var7.turnOut = -var8 * var19[1];
            var7.thighZ = var8 * var19[2];
            float[] var20 = X(k(k(k(var18, var10)), k(var15, var11)));
            var7.footX = var20[0];
            var7.footZ = var8 * var20[2];
            this.n[var6] = var20[1];
         }
      }
   }

   private static float[] k(float var0, float var1, float var2) {
      double var3 = Math.toRadians(var0);
      double var5 = Math.toRadians(var1);
      double var7 = Math.toRadians(var2);
      float var9 = (float)Math.sin(var3);
      float var10 = (float)Math.cos(var3);
      float var11 = (float)Math.sin(var5);
      float var12 = (float)Math.cos(var5);
      float var13 = (float)Math.sin(var7);
      float var14 = (float)Math.cos(var7);
      return new float[]{
         var14 * var12,
         var14 * var11 * var9 - var13 * var10,
         var14 * var11 * var10 + var13 * var9,
         var13 * var12,
         var13 * var11 * var9 + var14 * var10,
         var13 * var11 * var10 - var14 * var9,
         -var11,
         var12 * var9,
         var12 * var10
      };
   }

   private static float[] X(float[] var0) {
      float var1 = (float)Math.toDegrees(Math.asin(Math.max(-1.0F, Math.min(1.0F, -var0[6]))));
      float var2 = (float)Math.toDegrees(Math.atan2(var0[7], var0[8]));
      float var3 = (float)Math.toDegrees(Math.atan2(var0[3], var0[0]));
      return new float[]{var2, var1, var3};
   }

   private static float[] k(ModelRecord var0, float var1) {
      float var2 = (float)Math.toRadians(var1);
      float var3 = (float)Math.cos(var2);
      float var4 = (float)Math.sin(var2);
      float var5 = 1.0F - var3;
      float var6 = var0.x();
      float var7 = var0.y();
      float var8 = var0.z();
      return new float[]{
         var3 + var6 * var6 * var5,
         var6 * var7 * var5 - var8 * var4,
         var6 * var8 * var5 + var7 * var4,
         var7 * var6 * var5 + var8 * var4,
         var3 + var7 * var7 * var5,
         var7 * var8 * var5 - var6 * var4,
         var8 * var6 * var5 - var7 * var4,
         var8 * var7 * var5 + var6 * var4,
         var3 + var8 * var8 * var5
      };
   }

   private static float[] k(float[] var0, float[] var1) {
      float[] var3 = new float[9];

      for (int var4 = 0; var4 < 3; var4++) {
         int var5 = 0;

         while (var5 < 3) {
            var3[var4 * 3 + var5] = var0[var4 * 3] * var1[var5]
               + var0[var4 * 3 + 1] * var1[3 + var5]
               + var0[var4 * 3 + 2] * var1[6 + var5];
            var5++;
            if (false) {
               break;
            }
         }
      }

      return var3;
   }

   private static float[] k(float[] var0) {
      return new float[]{var0[0], var0[3], var0[6], var0[1], var0[4], var0[7], var0[2], var0[5], var0[8]};
   }

   private static ModelRecord k(float[] var0, ModelRecord var1) {
      return new ModelRecord(
         var0[0] * var1.x() + var0[1] * var1.y() + var0[2] * var1.z(),
         var0[3] * var1.x() + var0[4] * var1.y() + var0[5] * var1.z(),
         var0[6] * var1.x() + var0[7] * var1.y() + var0[8] * var1.z()
      );
   }

   private static float k(float var0, float var1, float var2, float var3, float var4, float var5, float[] var6) {
      if (var0 < 0.5F) {
         float var11 = var0 / 0.5F;
         float var12 = k(-var1 / 2.0F, var1 / 2.0F, -var1 * 0.45F, -var1 * 0.45F, var11);
         float var9 = (float)Math.pow(Math.sin(Math.PI * var11), ModelHelper2.m$c(1.2F, 0.7F, var3));
         float var10 = (float)Math.max(0.0, Math.sin(Math.PI * Math.min(1.0F, var11 * 1.6F))) * var3;
         var6[0] = var12 - var10 * 3.5F * var5 * (1.0F - var11);
         var6[1] = var9 * var2 + var10 * 2.5F * var5;
         var6[2] = (
                  -28.0F * (1.0F - ModelHelper15.m$9(var11 / 0.4F)) * (1.0F - var11)
                     + 18.0F * ModelHelper15.m$2((var11 - 0.55F) / 0.5F)
               )
               * var5
               * (1.0F - var4)
            - 30.0F * var4 * var9;
         return 0.0F;
      } else {
         float var7 = (var0 - 0.5F) / 0.5F;
         var6[0] = ModelHelper2.m$c(var1 / 2.0F, -var1 / 2.0F, var7);
         var6[1] = 0.0F;
         var6[2] = (
               10.0F * (1.0F - ModelHelper15.m$9(var7 / 0.25F)) * (1.0F - var4)
                  - 22.0F * ModelHelper15.m$9((var7 - 0.7F) / 0.3F)
            )
            * var5;
         float var8 = Math.min(21.33F, Math.abs(var6[0]));
         return 23.7F - (float)Math.sqrt(561.69006F - var8 * var8);
      }
   }

   private static float k(float var0) {
      float var1 = (float)(var0 / (Math.PI * 2));
      return var1 - (float)Math.floor(var1);
   }

   private static float k(float var0, float var1, float var2, float var3, float var4) {
      float var5 = var4 * var4;
      float var6 = var5 * var4;
      return (2.0F * var6 - 3.0F * var5 + 1.0F) * var0
         + (var6 - 2.0F * var5 + var4) * var2
         + (-2.0F * var6 + 3.0F * var5) * var1
         + (var6 - var5) * var3;
   }

   private static float k(int var0, int var1) {
      return ModelHelper10.m$0(var0, var1, 32321) * 2.0F - 1.0F;
   }

   @Override
   public int m$1(boolean var1) {
      this.m$f();
      return this.o.arm[var1 ? 0 : 1];
   }

   private static final class NestedLA {
      float hunch;
      float shrug;
      float roll;
      float curl;
      float spread;
      float neckZ;
      float knees;

      void clear() {
         this.hunch = this.shrug = this.roll = this.curl = this.spread = this.neckZ = this.knees = 0.0F;
      }
   }
}
