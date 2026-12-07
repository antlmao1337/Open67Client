package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.MissingModelAsset;
import com.sixtyseven.skins.model.ModelHelper10;
import com.sixtyseven.skins.model.ModelHelper14;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.ModelRecord;
import com.sixtyseven.skins.model.NoBone;
import java.util.Arrays;

public final class CharlieKirkSkinModel extends ModelHelper16 {
   private static final String S = "/assets/sixtyseven/models/skins/charlie_kirk.s67";
   private static final String[] Z = new String[]{"Thumb", "Index", "Middle", "Ring", "Pinky"};
   private static final int L = 0;
   private static final int E = 1;
   private int p;
   private final int[] q = new int[2];
   private final int[] D = new int[2];
   private final int[] W = new int[2];
   private final int[] i = new int[2];
   private final int[][][] f = new int[2][5][3];
   private final ModelHelper2 x = new ModelHelper2();
   private final ModelHelper2.NestedLC o = new ModelHelper2.NestedLC();
   private final float[] F = new float[1];
   private float s = 15.0F;
   private float u = 15.0F;
   private float n = 1.1F;
   private static final int e = 0;
   private static final int v = 1;
   private static final int Q = 2;
   private static final float h = 1.3F;
   private static final float w = 1.15F;
   private static final float A = 1.7F;
   private static final float K = 2.6F;
   private static final float C = 6.0F;
   private static final float z = 6.72F;
   private static final float t = 0.5F;
   private static final float R = 0.38F;
   private static final float m = 1.9F;
   private final CharlieKirkSkinModel.NestedLA U = new CharlieKirkSkinModel.NestedLA();
   private ModelRecord y = ModelRecord.ZERO;
   private final ModelRecord[] J = new ModelRecord[2];
   private final ModelRecord[] V = new ModelRecord[2];
   private final ModelRecord[] I = new ModelRecord[2];

   public CharlieKirkSkinModel() {
      super(
         "charlie_kirk",
         "Charlie Kirk",
         ModelHelper16.EnumLA.PEOPLE,
         "The public speaker in his FREEDOM shirt: walks tall, talks with his hands. Model by 1PlayerChryyzz."
      );
      ModelHelper2.NestedLE var1 = this.x.style;
      var1.tuck = 1.25F;
      var1.squash = 4.0F;
      var1.flail = 0.9F;
   }

   @Override
   public int m$4() {
      return 1024;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/charlie_kirk.s67");
      NoBone var3 = var1.m$f();
      ModelHelper2 var4 = this.x;
      var4.hips = k(var3, "Hips");
      var4.spine = k(var3, "Spine");
      this.p = k(var3, "Spine1");
      var4.chest = k(var3, "Spine2");
      var4.neck = k(var3, "Neck");
      var4.head = k(var3, "Head");

      for (int var5 = 0; var5 < 2; var5++) {
         String var6 = var5 == 0 ? "Right" : "Left";
         var4.thigh[var5] = k(var3, var6 + "UpLeg");
         var4.shin[var5] = k(var3, var6 + "Leg");
         var4.foot[var5] = k(var3, var6 + "Foot");
         this.q[var5] = k(var3, var6 + "Shoulder");
         var4.arm[var5] = k(var3, var6 + "Arm");
         var4.fore[var5] = k(var3, var6 + "ForeArm");
         this.D[var5] = k(var3, var6 + "ForeArm1");
         this.W[var5] = k(var3, var6 + "ForeArm2");
         var4.hand[var5] = k(var3, var6 + "Hand");
         this.i[var5] = k(var3, var6 + "Eye");

         for (int var7 = 0; var7 < 5; var7++) {
            for (int var8 = 0; var8 < 3; var8++) {
               int[] var10000 = this.f[var5][var7];
               String var10004 = Z[var7];
               int var9 = var8 + 1;
               String var10 = var10004;
               var10000[var8] = k(var3, var6 + "Hand" + var10 + var9);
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

      throw new IllegalStateException("Charlie Kirk has no bone " + var1);
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (!var2.firstPerson) {
         ModelHelper2 var3 = this.x;
         ModelHelper2.NestedLC var4 = this.o;
         CharlieKirkSkinModel.NestedLA var5 = this.U;
         var5.clear();
         this.k(var1);
         if (var2.emote) {
            var3.m$j(var2, var4);
            var3.m$k(var1, var2, var4);
            var5.curl[0] = var5.curl[1] = 8.0F;
            this.k(var1, var2, var5);
         } else {
            var4.clear();
            this.l(var2, var4, var5);
            var3.m$0(var2, var4);
            var3.m$a(var2, var4);
            var3.m$8(var2, var4);
            this.b(var2, var4, var5);
            this.X(var2, var4, var5);
            this.k(var4);
            var3.m$h(var2, var4);
            this.k(var2, var4, var5);
            var3.m$7(var2, var4);
            var3.m$k(var1, var2, var4);
            this.k(var1, var2, var5);
         }
      }
   }

   private void k(NoBone var1) {
      ModelHelper2 var3 = this.x;
      boolean var4 = var3.m$b(0) <= 0.0F;
      var3.m$d(var1);
      if (var4) {
         this.s = var3.m$b(0);
         this.u = var1.m$4(var3.thigh[0]).y() - var1.m$4(var3.foot[0]).y();
         this.n = var1.m$4(var3.foot[0]).z() - var1.m$4(var3.thigh[0]).z();
         this.y = var1.m$4(var3.hips);
         int var5 = 0;

         while (var5 < 2) {
            this.J[var5] = var1.m$4(var3.thigh[var5]);
            this.V[var5] = var1.m$4(var3.shin[var5]);
            this.I[var5] = var1.m$4(var3.foot[var5]);
            var5++;
            if (false) {
               break;
            }
         }
      }
   }

   private void k(ModelHelper2.NestedLC var1) {
      for (int var3 = 0; var3 < 2; var3++) {
         ModelHelper2.NestedLD var4 = var1.legs[var3];
         float var5 = var3 == 0 ? -1.0F : 1.0F;
         ModelHelper14 var6 = new ModelHelper14().m$9(var1.hipPitch, var1.hipYaw, var1.hipRoll);
         ModelRecord var7 = this.y.add(var1.hipX, var1.hipY, var1.hipZ).add(var6.m$3(this.J[var3].sub(this.y)));
         ModelRecord var8 = this.I[var3].add(var5 * var4.out, var4.up, -var4.forward);
         ModelRecord var9 = k(var6, var8.sub(var7));
         float var10 = this.V[var3].dist(this.J[var3]);
         float var11 = this.I[var3].dist(this.V[var3]);
         float var12 = var9.len();
         if (!(var12 < 1.0E-4F)) {
            float var13 = Math.max(Math.abs(var10 - var11) + 0.02F, Math.min(var10 + var11 - 0.002F, var12));
            ModelRecord var14 = var9.mul(1.0F / var12);
            float var15 = (float)Math.toRadians(var4.kneeOut);
            ModelRecord var16 = new ModelRecord(var5 * (float)Math.sin(var15), 0.0F, -((float)Math.cos(var15)));
            ModelRecord var17 = var16.sub(var14.mul(var16.dot(var14)));
            var17 = var17.len() < 1.0E-4F ? ModelRecord.FRONT : var17.norm();
            float var18 = (var10 * var10 + var13 * var13 - var11 * var11) / (2.0F * var10 * var13);
            float var19 = (float)Math.acos(Math.max(-1.0F, Math.min(1.0F, var18)));
            ModelRecord var20 = var14.mul((float)Math.cos(var19)).add(var17.mul((float)Math.sin(var19)));
            ModelRecord var21 = var20.mul(var10);
            ModelRecord var22 = var14.mul(var13).sub(var21).norm();
            ModelRecord var23 = this.V[var3].sub(this.J[var3]).norm();
            ModelRecord var24 = this.I[var3].sub(this.V[var3]).norm();
            float var25 = k(var20) - k(var23);
            float var26 = X(var20) - X(var23);
            ModelRecord var27 = k(new ModelHelper14().m$9(var25, 0.0F, var26), var22);
            float var28 = b(var27) - b(var24);
            float var29 = l(var27) - l(var24);
            var4.thighX = var25;
            var4.thighZ = var26 * var5;
            var4.knee = -var28;
            var4.footX = -(var1.hipPitch + var25 + var28) + var4.footPitch;
            var4.footZ = -(var1.hipRoll + var26 + var29) * var5;
         }
      }
   }

   private static float k(ModelRecord var0) {
      return (float)Math.toDegrees(Math.atan2(-var0.z(), Math.sqrt(var0.x() * var0.x() + var0.y() * var0.y())));
   }

   private static float X(ModelRecord var0) {
      return (float)Math.toDegrees(Math.atan2(var0.x(), -var0.y()));
   }

   private static float b(ModelRecord var0) {
      return (float)Math.toDegrees(Math.atan2(-var0.z(), -var0.y()));
   }

   private static float l(ModelRecord var0) {
      return (float)Math.toDegrees(Math.atan2(var0.x(), Math.sqrt(var0.y() * var0.y() + var0.z() * var0.z())));
   }

   private static ModelRecord k(ModelHelper14 var0, ModelRecord var1) {
      float[] var2 = var0.m;
      return new ModelRecord(
         var2[0] * var1.x() + var2[4] * var1.y() + var2[8] * var1.z(),
         var2[1] * var1.x() + var2[5] * var1.y() + var2[9] * var1.z(),
         var2[2] * var1.x() + var2[6] * var1.y() + var2[10] * var1.z()
      );
   }

   private void l(ModelHelper8 var1, ModelHelper2.NestedLC var2, CharlieKirkSkinModel.NestedLA var3) {
      float var5 = var1.time;
      float var6 = var1.crouch;
      float var7 = var1.sprint * (1.0F - var6);
      float var8 = ModelHelper2.m$3(var1.move / ModelHelper2.m$c(0.8F, 0.24F, var6));
      float var9 = var8 * (1.0F - var1.airborne);
      float var10 = 1.0F - Math.min(1.0F, var8 * 3.0F);
      var3.spineX += 2.5F * (1.0F - var6) * (1.0F - var7);
      var2.chestX++;
      int var11 = 0;

      while (var11 < 2) {
         var3.push[var11] = var3.push[var11] - 0.35F * (1.0F - var6);
         var11++;
         if (false) {
            break;
         }
      }

      float var32 = (float)Math.sin(var5 * 1.5F);
      var2.breath = (0.5F + 0.5F * var32) * (1.0F - 0.6F * var9);
      var2.chestX += 0.8F * var32 * var10;
      float var12 = (float)Math.sin(var5 * 0.42F + 0.5F * (float)Math.sin(var5 * 0.17F));
      var12 = Math.signum(var12) * (float)Math.pow(Math.abs(var12), 0.6F) * var10 * (1.0F - var6 * 0.6F);
      var2.hipX += 0.55F * var12;
      var2.hipRoll += 2.4F * var12;
      var2.chestZ -= 1.8F * var12;
      var2.neckZ += 0.8F * var12;
      int var13 = var12 > 0.0F ? 0 : 1;
      var2.legs[var13].kneeOut = var2.legs[var13].kneeOut + 6.0F * Math.abs(var12);
      var2.legs[var13].forward = var2.legs[var13].forward + 0.5F * Math.abs(var12);
      int var14 = 0;

      while (var14 < 2) {
         var2.legs[var14].out += 0.25F * var10;
         var2.legs[var14].turnOut += 4.0F;
         var14++;
         if (false) {
            break;
         }
      }

      float var34 = 14.499659F;
      float var15 = 11.087974F;
      float var16 = 13.951949F;
      float var17 = 0.0F;
      float[] var18 = new float[2];
      float var19 = 0.0F;
      float[] var20 = new float[6];
      float[] var21 = new float[6];
      float[] var22 = new float[6];
      int var23 = 0;

      while (var23 < 2) {
         ModelHelper2.NestedLD var24 = var2.legs[var23];
         float var25 = var23 == 0 ? 0.0F : 0.5F;
         Arrays.fill(var20, 0.0F);
         Arrays.fill(var21, 0.0F);
         Arrays.fill(var22, 0.0F);
         float var26 = 1.0F - Math.max(var7, var6);
         if (var26 > 0.001F) {
            this.k(var20, var1.phase() * 1.3F, var25, 0.5F, var34 * var9, 1.6F * var9, 0.0F, 0.0F, var9);
         }

         if (var6 * (1.0F - var7) > 0.001F) {
            this.k(var21, var1.phase() * 1.7F, var25, 0.5F, var15 * var9, 1.3F * var9, 0.0F, 0.0F, var9);
            var21[3] = Math.max(0.0F, var21[3] - 2.6F);
         }

         if (var7 > 0.001F) {
            this.k(var22, var1.phase() * 1.15F, var25, 0.38F, var16 * var9, 4.6F * var9, var9, -1.2F * var9, var9);
         }

         float[] var27 = var20;
         int var28 = 0;

         while (var28 < 6) {
            float var29 = ModelHelper2.m$c(var20[var28], var21[var28], var6);
            var27[var28] = ModelHelper2.m$c(var29, var22[var28], var7);
            var28++;
            if (false) {
               break;
            }
         }

         var24.forward = var24.forward + var27[0];
         var24.up = var24.up + var27[1];
         var24.footPitch = var24.footPitch + var27[2];
         var17 = Math.max(var17, var27[3]);
         var18[var23] = var27[4];
         if (var23 == 0) {
            var19 = var27[5];
         }

         var24.kneeOut += 3.0F * var9 + 12.0F * var6;
         var24.out += 0.5F * var6 + 0.3F * var9;
         var24.turnOut += 5.0F * var6;
         var23++;
         if (false) {
            break;
         }
      }

      float var35 = var7 * var9 * ModelHelper15.m$9(1.0F - var17 / 1.5F) * 0.9F;
      var2.hipY -= var17 * (1.0F - 0.15F * var7) + 0.25F * var9 - var35;
      float var36 = var18[0];
      var2.hipX = var2.hipX + ModelHelper2.m$c(0.35F, 0.15F, var7) * var19 * var9;
      var2.hipRoll = var2.hipRoll + ModelHelper2.m$c(2.2F, 1.2F, var7) * var19 * var9;
      var2.chestZ = var2.chestZ - ModelHelper2.m$c(1.2F, 0.6F, var7) * var19 * var9;
      float var37 = ModelHelper2.m$c(5.0F, 9.0F, var7) * var9;
      var2.hipYaw += var37 * var36;
      var2.chestY -= var37 * 1.5F * var36;
      var3.spineY -= var37 * 0.4F * var36;
      var2.chestX = var2.chestX - ModelHelper2.m$c(1.5F, 10.0F, var7) * var9;
      var2.hipPitch = var2.hipPitch - ModelHelper2.m$c(0.5F, 4.0F, var7) * var9;
      var2.headX = var2.headX + ModelHelper2.m$c(1.0F, 6.0F, var7) * var9;
      var2.steady = ModelHelper2.m$c(0.85F, 0.95F, var7);
      int var38 = 0;

      while (var38 < 2) {
         ModelHelper2.NestedLA var40 = var2.arms[var38];
         float var42 = var18[var38];
         float var30 = 19.0F * var42 * (1.0F - 0.6F * var6);
         float var31 = 48.0F * var42 + 8.0F;
         var40.x = var40.x + ModelHelper2.m$c(var30, var31, var7) * var9;
         var40.out = var40.out + (0.5F + ModelHelper2.m$c(1.0F, 7.0F, var7) * var9 + 0.6F * var32 * var10);
         var40.elbow = var40.elbow
            + (11.0F + ModelHelper2.m$c(12.0F * Math.max(0.0F, var42), 74.0F + 14.0F * var42, var7) * var9);
         var40.twist = var40.twist + ModelHelper2.m$c(2.0F, 10.0F, var7) * var9;
         var3.curl[var38] = var3.curl[var38] + 30.0F * var7 * var9;
         var3.push[var38] = var3.push[var38] + 0.25F * var42 * var9 * (1.0F - var7);
         var38++;
         if (false) {
            break;
         }
      }

      if (var6 > 0.001F) {
         var2.hipY -= 2.6F * var6;
         var2.hipZ += 1.2F * var6;
         var2.hipPitch -= 6.0F * var6;
         var2.chestX -= 18.0F * var6;
         var3.spineX -= 6.0F * var6;
         var2.headX += 2.0F * var6;
         var38 = 0;

         while (var38 < 2) {
            ModelHelper2.NestedLA var41 = var2.arms[var38];
            var41.x += 26.0F * var6;
            var41.out += 5.0F * var6;
            if (false) {
               return;
            }

            var41.elbow += 30.0F * var6;
            var3.curl[var38] = var3.curl[var38] + 10.0F * var6;
            var38++;
            if (false) {
               break;
            }
         }

         var3.eyeY = var3.eyeY + 10.0F * (float)Math.sin(var5 * 1.3F) * var6 * var9;
      }
   }

   private void k(
      float[] var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9
   ) {
      float var10 = k(var2 / (float) (Math.PI * 2) + var3);
      float[] var11 = k(var10, var4, var5, var6, var7);
      var1[0] = var11[0] + this.n * var9 + var8;
      var1[1] = var11[1];
      var1[2] = var11[2] * var9;
      var1[3] = var11[3] >= 0.0F ? this.k(var1[0], var1[1]) + 1.3F * var7 * ModelHelper15.m$2(var11[3]) : 0.0F;
      var1[4] = (float)Math.cos((Math.PI * 2) * (var10 - (1.0F - var4)) + Math.PI);
      float var12 = 1.0F - var4;
      var1[5] = var10 < var12
         ? (float)Math.sin(Math.PI * var10 / var12)
         : -((float)Math.sin(Math.PI * (var10 - var12) / var4));
   }

   private static float[] k(float var0, float var1, float var2, float var3, float var4) {
      float var8;
      float var9;
      float var10;
      float var15;
      label18: {
         float var6 = 1.0F - var1;
         var10 = -1.0F;
         if (var0 < var6) {
            float var11 = var0 / var6;
            float var12 = -var2 * var6 / var1 * 0.5F;
            var15 = k_float(-var2 / 2.0F, var2 / 2.0F, var12, var12, var11);
            float var13 = (float)Math.pow(Math.sin(Math.PI * var11), ModelHelper2.m$c(1.1F, 0.8F, var4));
            float var14 = (float)Math.sin(Math.PI * Math.min(1.0F, var11 / 0.65F)) * var4;
            var8 = var13 * var3 + var14 * var3 * 0.45F;
            var15 -= var14 * var2 * 0.18F * (1.0F - var11);
            var9 = -24.0F * (1.0F - ModelHelper15.m$9(var11 / 0.45F))
               + 14.0F * ModelHelper15.m$2((var11 - 0.5F) / 0.55F)
               - 30.0F * var14;
            if (true) {
               break label18;
            }
         }

         float var16 = (var0 - var6) / var1;
         var10 = var16;
         var15 = ModelHelper2.m$c(var2 / 2.0F, -var2 / 2.0F, var16);
         var8 = 0.0F;
         var9 = 6.0F * (1.0F - ModelHelper15.m$9(var16 / 0.2F)) - 24.0F * ModelHelper15.m$9((var16 - 0.62F) / 0.38F);
      }

      if (var9 < 0.0F && var2 > 0.01F) {
         var8 += 1.9F * (float)Math.sin(Math.toRadians(-var9)) * Math.min(1.0F, var2 / 6.0F);
      }

      return new float[]{var15, var8, var9, var10};
   }

   private float k(float var1, float var2) {
      float var3 = var1 - this.n;
      float var4 = this.s * 0.995F;
      float var5 = (float)Math.sqrt(Math.max(1.0F, var4 * var4 - var3 * var3 - 1.1F));
      return Math.max(0.0F, this.u - var2 - var5);
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, CharlieKirkSkinModel.NestedLA var3) {
      float var5 = var1.airborne * (1.0F - var1.swim) * (1.0F - var1.fly) * (1.0F - var1.ride);
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper2.m$3(-var1.verticalSpeed / 0.4F);
         int var7 = 0;

         while (var7 < 2) {
            var3.curl[var7] = var3.curl[var7] - 10.0F * var6 * var5;
            var7++;
            if (false) {
               break;
            }
         }

         var3.eyeX -= 12.0F * var6 * var5;
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, CharlieKirkSkinModel.NestedLA var3) {
      if (var1.showOff > 0.0F) {
         float var10 = var1.showOffTime % 9.0F;
         float var11 = var1.showOff;
         this.k(var1, var2, var3, var10, ModelHelper15.m$b(var10, 0.0F, 3.3F, 0.45F, 0.4F) * var11, true);
         this.l(var1, var2, var3, var10 - 3.0F, ModelHelper15.m$b(var10, 3.0F, 5.7F, 0.35F, 0.4F) * var11);
         this.b(var1, var2, var3, var10 - 5.4F, ModelHelper15.m$b(var10, 5.4F, 9.0F, 0.45F, 0.55F) * var11);
         var3.busy = Math.max(var3.busy, var11);
      } else {
         float var5 = (1.0F - var1.airborne)
            * (1.0F - var1.crouch)
            * (1.0F - var1.swim)
            * (1.0F - var1.ride)
            * (1.0F - var1.sleep)
            * (1.0F - var1.fly);
         float var6 = var1.idle * var5 * (var1.dying > 0.0F ? 0 : 1);
         if (!(var6 <= 0.001F)) {
            int var7 = ModelHelper15.m$5(var1.still, 3.0F, 8.0F, 4, 50343, this.F);
            float var8 = this.F[0];
            float var9 = 0.0F;
            switch (var7) {
               case 0:
                  var9 = ModelHelper15.m$b(var8, 0.0F, 3.6F, 0.45F, 0.5F) * var6;
                  this.k(var1, var2, var3, var8, var9, false);
                  break;
               case 1:
                  var9 = ModelHelper15.m$b(var8, 0.0F, 2.9F, 0.35F, 0.45F) * var6;
                  this.l(var1, var2, var3, var8, var9);
                  break;
               case 2:
                  var9 = ModelHelper15.m$b(var8, 0.0F, 3.4F, 0.3F, 0.4F) * var6;
                  this.X(var1, var2, var3, var8, var9);
                  break;
               case 3:
                  var9 = ModelHelper15.m$b(var8, 0.0F, 2.7F, 0.3F, 0.45F) * var6;
                  this.k(var1, var2, var3, var8, var9);
            }

            var3.busy = Math.max(var3.busy, var9);
         }
      }
   }

   private void k(
      ModelHelper8 var1,
      ModelHelper2.NestedLC var2,
      CharlieKirkSkinModel.NestedLA var3,
      float var4,
      float var5,
      boolean var6
   ) {
      if (!(var5 <= 0.001F)) {
         float var8 = (float)Math.pow(Math.max(0.0, Math.sin(var4 * Math.PI * 2.0 * 1.6F)), 3.0);
         float var9 = (float)Math.sin(var4 * 2.1F + 0.6F);
         int var10 = 0;

         while (true) {
            if (var10 < 2) {
               ModelHelper2.NestedLA var11 = var2.arms[var10];
               float var12 = (float)Math.pow(
                  Math.max(0.0, Math.sin(var4 * Math.PI * 2.0 * 1.6F - 0.5 - var10 * 0.25F)), 3.0
               );
               if (false) {
                  break;
               }

               float var13 = var10 == 0 ? 1.0F : 0.75F;
               var11.x = ModelHelper2.m$c(var11.x, 26.0F + 5.0F * var13 - 5.0F * var12, var5);
               var11.out = ModelHelper2.m$c(var11.out, 12.0F + 7.0F * var9, var5);
               var11.elbow = ModelHelper2.m$c(var11.elbow, 74.0F - 12.0F * var12 * var13, var5);
               var11.twist = ModelHelper2.m$c(var11.twist, 6.0F - 8.0F * var9, var5);
               var11.wristX = ModelHelper2.m$c(var11.wristX, -8.0F + 10.0F * var12, var5);
               var3.palm[var10] = var3.palm[var10] + (48.0F + 10.0F * var9) * var5;
               var3.curl[var10] = ModelHelper2.m$c(var3.curl[var10], 6.0F, var5);
               var10++;
               if (true) {
                  continue;
               }
            }

            var2.headX -= 4.5F * var8 * var5;
            var2.neckX -= 1.5F * var8 * var5;
            var2.chestX -= 1.5F * var8 * var5;
            break;
         }

         if (var6) {
            float var14 = (float)Math.sin(var4 * 1.25F - 0.4F);
            var2.chestY += 9.0F * var14 * var5;
            var3.spineY += 4.0F * var14 * var5;
            var2.headY += 8.0F * var14 * var5;
            var2.steady = ModelHelper2.m$c(var2.steady, 0.4F, var5);
         }

         var3.eyeY += 4.0F * var9 * var5;
      }
   }

   private void l(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, CharlieKirkSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         float var7 = 0.0F;
         int var8 = 0;

         while (var8 < 3) {
            var7 += ModelHelper15.m$7(var4, 0.55F + var8 * 0.5F, 0.42F);
            var8++;
            if (false) {
               break;
            }
         }

         ModelHelper2.NestedLA var10 = var2.arms[0];
         var10.x = ModelHelper2.m$c(var10.x, 58.0F + 7.0F * var7, var5);
         var10.out = ModelHelper2.m$c(var10.out, 5.0F, var5);
         var10.elbow = ModelHelper2.m$c(var10.elbow, 34.0F - 18.0F * var7, var5);
         var10.twist = ModelHelper2.m$c(var10.twist, -4.0F, var5);
         var10.wristX = ModelHelper2.m$c(var10.wristX, 6.0F * var7, var5);
         var3.point[0] = Math.max(var3.point[0], var5);
         var3.palm[0] = var3.palm[0] - 25.0F * var5;
         ModelHelper2.NestedLA var9 = var2.arms[1];
         var9.x = ModelHelper2.m$c(var9.x, 8.0F, var5);
         var9.elbow = ModelHelper2.m$c(var9.elbow, 24.0F, var5);
         var9.out = ModelHelper2.m$c(var9.out, 1.0F, var5);
         var3.curl[1] = var3.curl[1] + 6.0F * var5;
         var2.chestY -= 9.0F * var5;
         var3.spineY -= 3.0F * var5;
         var2.chestX -= (2.0F + 3.0F * var7) * var5;
         var2.headX -= 5.0F * var7 * var5;
         var2.headY += 6.0F * var5;
         var3.push[0] = var3.push[0] + 0.6F * var5;
         var3.eyeY += 3.0F * var5;
      }
   }

   private void X(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, CharlieKirkSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         float var7 = ModelHelper15.m$9(var4 / 0.4F) * (1.0F - ModelHelper15.m$9((var4 - 1.4F) / 0.6F));
         var2.hipX += 0.7F * var7 * var5;
         var2.hipRoll += 2.5F * var7 * var5;
         ModelHelper2.NestedLD var8 = var2.legs[0];
         float var9 = ModelHelper15.m$2((var4 - 0.45F) / 0.55F);
         float var10 = ModelHelper15.m$9((var4 - 0.45F) / 0.5F);
         var8.up += 1.4F * var9 * var5;
         var8.out += 0.7F * var10 * var5;
         var8.forward += 0.4F * var9 * var5;
         var2.legs[1].out += 0.3F * var10 * var5;
         float var11 = ModelHelper15.m$2((var4 - 1.0F) / 1.0F);
         int var12 = 0;

         while (var12 < 2) {
            var3.shrug[var12] = var3.shrug[var12] + 0.8F * var11 * var5;
            var3.push[var12] = var3.push[var12]
               + (0.5F - 1.3F * ModelHelper15.m$9((var4 - 1.2F) / 0.5F)) * var11 * var5;
            var12++;
            if (false) {
               break;
            }
         }

         var2.chestX += 3.0F * var11 * var5;
         var2.breath += 0.6F * var11 * var5;
         float var16 = ModelHelper15.m$b(var4, 1.9F, 3.3F, 0.3F, 0.35F);
         float var13 = ModelHelper15.m$7(var4, 2.3F, 0.5F);
         int var14 = 0;

         while (true) {
            if (var14 < 2) {
               ModelHelper2.NestedLA var15 = var2.arms[var14];
               var15.x = ModelHelper2.m$c(var15.x, 9.0F - 3.0F * var13, var16 * var5);
               var15.out = ModelHelper2.m$c(var15.out, 1.0F, var16 * var5);
               var15.elbow = ModelHelper2.m$c(var15.elbow, 34.0F - 14.0F * var13, var16 * var5);
               if (false) {
                  break;
               }

               var15.twist = ModelHelper2.m$c(var15.twist, 20.0F, var16 * var5);
               var3.curl[var14] = ModelHelper2.m$c(var3.curl[var14], 55.0F, var16 * var5);
               var14++;
               if (true) {
                  continue;
               }
            }

            var2.headX -= 8.0F * var16 * var5;
            var3.eyeX -= 10.0F * var16 * var5;
            break;
         }
      }
   }

   private void k(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, CharlieKirkSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         float var6 = (float)Math.sin(Math.min(var4, 1.8F) * Math.PI * 2.0 * 1.65F)
            * (1.0F - ModelHelper15.m$9((var4 - 1.3F) / 0.5F));
         var2.headX -= (3.0F + 5.0F * var6) * var5;
         var2.neckX -= 2.0F * var6 * var5;
         float var7 = ModelHelper15.m$9((var4 - 0.3F) / 0.5F);
         ModelHelper2.NestedLA var8 = var2.arms[0];
         var8.x = ModelHelper2.m$c(var8.x, 22.0F, var7 * var5);
         var8.out = ModelHelper2.m$c(var8.out, 22.0F, var7 * var5);
         var8.elbow = ModelHelper2.m$c(var8.elbow, 62.0F, var7 * var5);
         var8.twist = ModelHelper2.m$c(var8.twist, -12.0F, var7 * var5);
         var3.palm[0] = var3.palm[0] + 70.0F * var7 * var5;
         var3.curl[0] = ModelHelper2.m$c(var3.curl[0], 4.0F, var7 * var5);
         var2.chestY -= 5.0F * var7 * var5;
         var2.headZ += 4.0F * var5;
      }
   }

   private void b(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, CharlieKirkSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper15.m$9(var4 / 0.5F);
         float var7 = (float)Math.sin((var4 - 0.35F) * Math.PI * 2.0 * 1.9F) * ModelHelper15.m$9((var4 - 0.35F) / 0.3F);
         ModelHelper2.NestedLA var8 = var2.arms[0];
         var8.x = ModelHelper2.m$c(var8.x, 70.0F, var6 * var5);
         var8.twist = ModelHelper2.m$c(var8.twist, -64.0F, var6 * var5);
         var8.out = ModelHelper2.m$c(var8.out, 36.0F + 7.0F * var7, var6 * var5);
         var8.elbow = ModelHelper2.m$c(var8.elbow, 98.0F + 6.0F * var7, var6 * var5);
         var8.wristX = ModelHelper2.m$c(var8.wristX, 14.0F * var7, var6 * var5);
         var3.curl[0] = ModelHelper2.m$c(var3.curl[0], 2.0F, var6 * var5);
         var3.shrug[0] = var3.shrug[0] + 0.5F * var6 * var5;
         var2.arms[1].elbow += 10.0F * var5;
         float var9 = (float)Math.sin(Math.min(var4 / 2.6F, 1.0F) * Math.PI * 2.0 - 0.3F);
         var2.chestY += 10.0F * var9 * var5;
         var3.spineY += 4.0F * var9 * var5;
         var2.headY += 14.0F * var9 * var5;
         var2.steady = ModelHelper2.m$c(var2.steady, 0.3F, var5);
         var3.eyeY += 6.0F * var9 * var5;
         var2.headX = var2.headX - 6.0F * ModelHelper15.m$2((var4 - 2.6F) / 0.6F) * var5;
         var2.chestX += 2.0F * var6 * var5;
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, CharlieKirkSkinModel.NestedLA var3) {
      float var4 = var1.time;
      float var5 = var1.idle
         * (1.0F - var3.busy)
         * (1.0F - var1.crouch)
         * (1.0F - var1.airborne)
         * (1.0F - var1.sleep)
         * (var1.dying > 0.0F ? 0 : 1);
      float var6 = 5.5F;
      int var7 = (int)Math.floor(var4 / var6);
      float var8 = var7 * var6 + 1.0F + ModelHelper10.m$0(var7, 31, 50343) * 1.5F;
      float var9 = var4 - var8;
      float var10 = ModelHelper10.m$0(var7, 32, 50343) < 0.5F ? -1.0F : 1.0F;
      float var11 = 0.6F + 0.4F * ModelHelper10.m$0(var7, 33, 50343);
      float var12 = var10
         * var11
         * ModelHelper15.m$9(var9 / 0.9F)
         * (1.0F - ModelHelper15.m$9((var9 - 1.9F) / 0.9F))
         * var5;
      float var13 = var1.memory.m$1(this, 0, var12, var4, 1.2F, 0.9F);
      var2.headY += 26.0F * var13;
      var2.neckY += 6.0F * var13;
      var2.chestY += 4.0F * var13;
      var2.headX = var2.headX + 3.0F * Math.abs(var13);
      var3.eyeY += 14.0F * var12;
      var3.eyeY = var3.eyeY + 7 * ModelHelper15.m$6(var4, 3.3F, 50343) * (1.0F - var1.sleep);
      var3.eyeX = var3.eyeX + 3 * ModelHelper15.m$6(var4 + 1.7F, 4.1F, 50353);
      var3.eyeY = var3.eyeY + Math.max(-10.0F, Math.min(10.0F, var1.m$h(0) * 0.15F));
      var3.eyeX = var3.eyeX + Math.max(-6.0F, Math.min(6.0F, var1.m$g(0) * 0.1F));
   }

   private void k(NoBone var1, ModelHelper8 var2, CharlieKirkSkinModel.NestedLA var3) {
      float var5 = var2.time;
      float var6 = Math.max(
         Math.max(var2.swim, var2.fly),
         Math.max(var2.sleep, Math.max(var2.ride * 0.6F, var2.dying > 0.0F ? 1.0F : 0.0F))
      );
      float var7 = 1.0F - var6;
      var1.m$c(this.p, var3.spineX * var7, var3.spineY * var7, 0.0F);
      ModelHelper2 var8 = this.x;

      for (int var9 = 0; var9 < 2; var9++) {
         float var10 = var9 == 0 ? -1.0F : 1.0F;
         float var11 = 8.0F * var3.shrug[var9] * var7;
         float var12 = 9.0F * var3.push[var9] * var7;
         var1.m$c(this.q[var9], 0.0F, var10 * var12, var10 * var11);
         var1.m$c(var8.arm[var9], 0.0F, -var10 * var12 * 0.6F, -var10 * var11);
         float var13 = var3.palm[var9];
         var1.m$c(var8.hand[var9], 0.0F, -var10 * var13, 0.0F);
         var1.m$c(this.W[var9], 0.0F, -var10 * var13 * 0.6F, 0.0F);
         var1.m$c(this.D[var9], 0.0F, -var10 * var13 * 0.25F, 0.0F);
         float var14 = Math.max(-10.0F, Math.min(85.0F, var2.m$4(var9 == 0) ? 78.0F : var3.curl[var9]));
         float var15 = ModelHelper2.m$3(var3.point[var9]);

         for (int var16 = 0; var16 < 5; var16++) {
            float var17 = var16 == 1 ? var14 * (1.0F - var15) : ModelHelper2.m$c(var14, 85.0F, var15);
            if (var16 == 0) {
               var17 = ModelHelper2.m$c(var14 * 0.4F, 35.0F, var15);
            }

            var17 += 3.0F * (float)Math.sin(var5 * 0.9F + var16 * 0.7F + var9 * 2.1F);
            int var18 = 0;

            while (var18 < 3) {
               float var19 = var16 == 0 ? 0.5F : (var18 == 0 ? 0.55F : 0.8F);
               var1.m$c(this.f[var9][var16][var18], 0.0F, 0.0F, -var10 * var17 * var19);
               var18++;
               if (false) {
                  break;
               }
            }
         }
      }

      float var20 = (1.0F - var2.sleep) * (var2.dying > 0.0F ? 0 : 1);
      float var21 = var2.memory.m$1(this, 1, Math.max(-22.0F, Math.min(22.0F, var3.eyeY)) * var20, var5, 7.0F, 0.8F);
      float var22 = var2.memory
         .m$1(this, 2, Math.max(-14.0F, Math.min(12.0F, var3.eyeX)) * var20 - 18.0F * (1.0F - var20), var5, 7.0F, 0.8F);
      int var23 = 0;

      while (var23 < 2) {
         var1.m$c(this.i[var23], var22, var21, 0.0F);
         var23++;
         if (false) {
            break;
         }
      }
   }

   private static float k(float var0) {
      return var0 - (float)Math.floor(var0);
   }

   private static float k_float(float var0, float var1, float var2, float var3, float var4) {
      float var5 = var4 * var4;
      float var6 = var5 * var4;
      return (2.0F * var6 - 3.0F * var5 + 1.0F) * var0
         + (var6 - 2.0F * var5 + var4) * var2
         + (-2.0F * var6 + 3.0F * var5) * var1
         + (var6 - var5) * var3;
   }

   @Override
   public int m$1(boolean var1) {
      this.m$f();
      return this.x.arm[var1 ? 0 : 1];
   }

   private static final class NestedLA {
      final float[] curl = new float[2];
      final float[] point = new float[2];
      final float[] palm = new float[2];
      final float[] shrug = new float[2];
      final float[] push = new float[2];
      float spineX;
      float spineY;
      float eyeY;
      float eyeX;
      float busy;

      void clear() {
         int var2 = 0;

         while (true) {
            if (var2 >= 2) {
               this.spineX = this.spineY = this.eyeY = this.eyeX = this.busy = 0.0F;
               break;
            }

            this.curl[var2] = 16.0F;
            this.point[var2] = this.palm[var2] = this.shrug[var2] = this.push[var2] = 0.0F;
            if (false) {
               break;
            }

            var2++;
         }
      }
   }
}
