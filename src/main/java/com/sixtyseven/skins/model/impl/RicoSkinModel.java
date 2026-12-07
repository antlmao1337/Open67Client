package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.MissingModelAsset;
import com.sixtyseven.skins.model.ModelHelper10;
import com.sixtyseven.skins.model.ModelHelper13;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.ModelRecord;
import com.sixtyseven.skins.model.NoBone;
import java.util.ArrayList;
import java.util.List;

public final class RicoSkinModel extends ModelHelper16 {
   private static final String C = "/assets/sixtyseven/models/skins/rico.s67";
   private static final int E = 0;
   private static final int G = 1;
   private static final int h = 2;
   private static final int P = 3;
   private static final int f = 4;
   private static final int e = 5;
   private static final int S = 6;
   private static final int o = 7;
   private static final int t = 1;
   private static final int x = 2;
   private static final int V = 3;
   private static final long N = 14L;
   private static final float s = 1.45F;
   private static final float g = 8.4F;
   private static final int q = 344;
   private static final int R = 488;
   private static final int[] J = new int[]{
      ModelHelper13.m$8(12855842),
      ModelHelper13.m$8(8787471),
      ModelHelper13.m$8(15392704),
      ModelHelper13.m$8(2761761),
      ModelHelper13.m$8(16769898),
      ModelHelper13.m$8(16747036),
      ModelHelper13.m$8(11842222),
      ModelHelper13.m$8(7828858)
   };
   private static final int c = 0;
   private static final int Q = 1;
   private static final int M = 2;
   private static final int j = 3;
   private static final int L = 4;
   private static final int u = 5;
   private static final int Y = 6;
   private static final int v = 7;
   private final ModelHelper2 K = new ModelHelper2();
   private final ModelHelper2.NestedLC W = new ModelHelper2.NestedLC();
   private final RicoSkinModel.NestedLB m = new RicoSkinModel.NestedLB();
   private final float[] I = new float[1];
   private int n;
   private int T;
   private int p;
   private final int[] A = new int[2];
   private final int[] z = new int[2];
   private final int[] i = new int[2];
   private final int[] U = new int[2];
   private int w;
   private int Z;
   private int D;
   private int F;
   private int y;

   public RicoSkinModel() {
      super(
         "rico",
         "Rico",
         ModelHelper16.EnumLA.CHARACTERS,
         "The penguins' demolitions expert from Madagascar, with a stomach full of dynamite."
      );
      ModelHelper2.NestedLE var1 = this.K.style;
      var1.pelvisTuck = 0.0F;
      var1.stride = 3.4F;
      var1.lift = 0.9F;
      var1.bob = 0.35F;
      var1.bounce = 1.0F;
      var1.sway = 0.0F;
      var1.roll = 0.0F;
      var1.twist = 7.0F;
      var1.lean = 2.0F;
      var1.armSwing = 5.0F;
      var1.armOut = 9.0F;
      var1.elbow = 3.0F;
      var1.elbowSwing = 4.0F;
      var1.steady = 0.3F;
      var1.heelToe = 10.0F;
      var1.runStride = 3.6F;
      var1.runLift = 1.2F;
      var1.runBob = 0.4F;
      var1.runLean = 6.0F;
      var1.runArmSwing = 8.0F;
      var1.runElbow = 6.0F;
      var1.runTwist = 7.0F;
      var1.crouchDrop = 2.0F;
      var1.crouchLean = 18.0F;
      var1.crouchKneeOut = 14.0F;
      var1.tuck = 0.6F;
      var1.flail = 0.0F;
      var1.squash = 1.4F;
      var1.weightShift = 0.6F;
   }

   @Override
   public int m$4() {
      return 512;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/rico.s67");
      NoBone var4 = var1.m$f();
      ModelHelper2 var5 = this.K;
      var5.hips = var4.m$2("hips");
      this.n = var4.m$2("body");
      var5.chest = var4.m$2("chest");
      var5.head = this.T = var4.m$2("head");
      this.p = var4.m$2("jaw");
      boolean var2 = false;
      String[] var6 = new String[]{"R", "L"};
      int var7 = 0;

      while (true) {
         if (var7 < 2) {
            this.A[var7] = var4.m$2("eye" + var6[var7]);
            this.z[var7] = var4.m$2("lidTop" + var6[var7]);
            this.i[var7] = var4.m$2("lidBot" + var6[var7]);
            var5.arm[var7] = this.U[var7] = var4.m$2("arm" + var6[var7]);
            var5.fore[var7] = var4.m$2("fore" + var6[var7]);
            var5.hand[var7] = var4.m$2("hand" + var6[var7]);
            if (var2) {
               break;
            }

            var5.thigh[var7] = var4.m$2("thigh" + var6[var7]);
            var5.shin[var7] = var4.m$2("shin" + var6[var7]);
            var5.foot[var7] = var4.m$2("foot" + var6[var7]);
            var7++;
            if (!var2) {
               continue;
            }

            int var3 = 0;
            ModelHelper16.k = ++var3;
         }

         var7 = 0;
         break;
      }

      while (var7 < J.length) {
         var1.m$0().m$5(344 + var7 * 8, 488, 8, 8, J[var7]);
         var7++;
         if (var2) {
            break;
         }
      }

      ModelRecord var15 = new ModelRecord(0.0F, 28.95F, -6.2F);
      this.w = var1.m$5("beakStick", this.p, var15);
      this.Z = this.k(var1, 1, this.w, var15.add(0.0F, 0.0F, 1.6F), var15.add(0.0F, 0.0F, -1.6F), ModelRecord.UP);
      int var8 = var5.hand[0];
      ModelRecord var9 = var1.m$d(var8);
      ModelRecord var10 = var9.sub(var1.m$d(var5.fore[0])).norm();
      ModelRecord var11 = var9.add(var10.mul(0.6F)).add(0.8F, 0.0F, -0.1F);
      this.D = var1.m$5("flipperStick", var8, var11);
      this.F = this.k(var1, 2, this.D, var11.sub(var10.mul(1.6F)), var11.add(var10.mul(1.6F)), ModelRecord.FRONT);
      ModelRecord var12 = new ModelRecord(0.0F, 29.3F, -7.4F);
      this.y = var1.m$5("smoke", this.T, var12);
      RicoSkinModel.NestedLA var13 = new RicoSkinModel.NestedLA(this.y);
      var13.m$0(var12.add(0.0F, 0.2F, -0.3F), 1.0F, 6);
      var13.m$0(var12.add(-0.8F, 0.5F, -0.4F), 0.75F, 6);
      var13.m$0(var12.add(0.75F, 0.4F, -0.5F), 0.7F, 7);
      var13.m$0(var12.add(0.1F, 1.0F, -0.8F), 0.6F, 7);
      var13.add(var1, 3);
   }

   private int k(ModelHelper7 var1, int var2, int var3, ModelRecord var4, ModelRecord var5, ModelRecord var6) {
      RicoSkinModel.NestedLA var7 = new RicoSkinModel.NestedLA(var3);
      ModelRecord var8 = var5.sub(var4).norm();
      float var9 = 0.52F;
      var7.m$1(var4, var4.add(var8.mul(0.35F)), var9 * 0.96F, 10, 1, true, false);
      var7.m$1(var4.add(var8.mul(0.35F)), var5.sub(var8.mul(0.35F)), var9, 10, 0, false, false);
      ModelRecord var10 = var4.lerp(var5, 0.5F);
      var7.m$1(var10.sub(var8.mul(0.5F)), var10.add(var8.mul(0.5F)), var9 * 1.04F, 10, 2, false, false);
      var7.m$1(var5.sub(var8.mul(0.35F)), var5, var9 * 0.96F, 10, 1, false, true);
      ModelRecord var11 = var5.sub(var8.mul(0.05F));
      ModelRecord var12 = var5.add(var8.mul(0.45F)).add(var6.mul(0.12F));
      ModelRecord var13 = var5.add(var8.mul(0.85F)).add(var6.mul(0.45F));
      var7.m$1(var11, var12, 0.1F, 5, 3, false, false);
      var7.m$1(var12, var13, 0.09F, 5, 3, false, true);
      var7.add(var1, var2);
      int var14 = var1.m$5("spark" + var2, var3, var13);
      RicoSkinModel.NestedLA var15 = new RicoSkinModel.NestedLA(var14);
      var15.m$2(var13, 0.42F, 5);
      var15.m$2(var13, 0.24F, 4);
      var15.add(var1, var2);
      return var14;
   }

   @Override
   public int m$1(boolean var1) {
      this.m$f();
      return this.U[var1 ? 0 : 1];
   }

   @Override
   public long groups(ModelHelper8 var1) {
      if (!var1.firstPerson && !var1.emote && !(var1.showOff <= 0.0F)) {
         float var2 = var1.showOffTime % 8.4F;
         long var3 = 0L;
         if (var2 > 1.75F && var2 < 2.75F || var2 > 4.95F && var2 < 5.35F) {
            var3 |= 2L;
         }

         if (var2 >= 2.75F && var2 <= 4.95F) {
            var3 |= 4L;
         }

         if (var2 > 5.95F && var2 < 7.0499997F) {
            var3 |= 8L;
         }

         return -15L | var3;
      } else {
         return -15L;
      }
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (!var2.firstPerson) {
         ModelHelper2 var3 = this.K;
         ModelHelper2.NestedLC var4 = this.W;
         RicoSkinModel.NestedLB var5 = this.m;
         var5.clear();
         var3.m$d(var1);
         if (var2.emote) {
            var3.m$j(var2, var4);
            var3.m$k(var1, var2, var4);
            var5.happy = 0.6F;
            var5.jaw = 6.0F;
            this.k(var1, var2, var5, 0.0F);
         } else {
            var4.clear();
            float var6 = var2.walkPos;
            var2.walkPos = var6 * 1.45F;
            var3.m$6(var2, var4);
            var2.walkPos = var6;
            float var7 = var6 * 0.6662F * 1.45F;
            float var8 = this.k(var2);
            this.k(var2, var4, var7, var8);
            this.k(var2, var4, var5, var7);
            this.X(var2, var4, var5, var8);
            var3.m$8(var2, var4);
            this.X(var2, var4, var5);
            this.l(var2, var4, var5);
            var3.m$g(var4);
            this.X(var2, var4, var5, var7, var8);
            var3.m$h(var2, var4);
            this.b(var2, var4, var5);
            var3.m$7(var2, var4);
            this.k(var2, var4, var5);
            var3.m$k(var1, var2, var4);
            this.k(var1, var2, var5, var7);
         }
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, float var3, float var4) {
      float var6 = ModelHelper2.m$3(var1.move / ModelHelper2.m$c(0.8F, 0.24F, var1.crouch));
      float var7 = var6 * (1.0F - var1.airborne) * (1.0F - var4);
      if (!(var7 <= 0.001F)) {
         float var8 = (float)Math.sin(var3);
         float var9 = -9.0F * var8 * var7 * (1.0F - 0.4F * var1.crouch);
         float var10 = 4.1F * Math.signum(var8) * Math.min(1.0F, Math.abs(var8) * 3.0F);
         float var11 = var9 * (float) (Math.PI / 180.0);
         float var12 = (float)Math.cos(var11);
         float var13 = (float)Math.sin(var11);
         float var14 = -var10;
         float var15 = 7.0F;
         var2.hipX += var14 * var12 - var15 * var13 - var14;
         var2.hipY += var14 * var13 + var15 * var12 - var15;
         var2.hipRoll += var9;
         var2.chestZ += var9 * 0.25F;
         var2.headZ -= var9 * 0.35F;
         int var16 = 0;

         while (var16 < 2) {
            ModelHelper2.NestedLD var17 = var2.legs[var16];
            var17.turnOut += 14.0F * var7;
            var17.kneeOut += 8.0F * var7;
            ModelHelper2.NestedLA var18 = var2.arms[var16];
            float var19 = var16 == 0 ? 1.0F : -1.0F;
            var18.out += (6.0F + 4.0F * var19 * var8) * var7;
            var18.x -= 8.0F * var7;
            var18.wristZ = var18.wristZ + 10.0F * Math.abs(var8) * var7;
            var16++;
            if (false) {
               break;
            }
         }
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, RicoSkinModel.NestedLB var3, float var4) {
      float var6 = var1.crouch * (1.0F - var1.airborne) * (1.0F - var1.ride);
      if (!(var6 <= 0.001F)) {
         float var7 = ModelHelper2.m$3(var1.move / 0.24F);
         int var8 = 0;

         while (true) {
            if (var8 < 2) {
               ModelHelper2.NestedLA var9 = var2.arms[var8];
               float var10 = (float)Math.sin(var4 * 2.0F + var8 * 1.3F) * 5.0F * var7;
               var9.x = ModelHelper2.m$c(var9.x, -34.0F + var10, var6);
               var9.out = ModelHelper2.m$c(var9.out, 24.0F, var6);
               if (false) {
                  break;
               }

               var9.elbow = ModelHelper2.m$c(var9.elbow, 8.0F, var6);
               var9.twist = ModelHelper2.m$c(var9.twist, -8.0F, var6);
               ModelHelper2.NestedLD var11 = var2.legs[var8];
               float var12 = var4 + (var8 == 0 ? 0.0F : (float) Math.PI);
               var11.up = var11.up + (Math.max(0.0F, (float)Math.sin(var12)) * 0.8F + 1.1F) * var7 * var6;
               var11.footPitch = ModelHelper2.m$c(var11.footPitch, -14.0F, var6 * var7);
               var8++;
               if (true) {
                  continue;
               }
            }

            var2.hipPitch -= 7.0F * var6;
            break;
         }

         float var13 = (float)Math.tanh(Math.sin(var1.time * 1.9F) * 3.0);
         var2.headY += 28.0F * var13 * var6;
         var3.lookX += 14.0F * var13 * var6;
         var3.squint = Math.max(var3.squint, 0.55F * var6);
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, RicoSkinModel.NestedLB var3, float var4) {
      float var6 = var1.airborne * (1.0F - var1.swim) * (1.0F - var1.fly) * (1.0F - var4) * (1.0F - var1.ride);
      if (!(var6 <= 0.001F)) {
         float var7 = ModelHelper2.m$3(var1.verticalSpeed / 0.25F);
         float var8 = ModelHelper2.m$3(-var1.verticalSpeed / 0.35F);
         int var9 = 0;

         while (true) {
            if (var9 < 2) {
               ModelHelper2.NestedLD var10 = var2.legs[var9];
               var10.up = ModelHelper2.m$c(var10.up, (1.5F * var7 + 0.7F * (1.0F - var8)) * 0.9F, var6);
               var10.forward = ModelHelper2.m$c(var10.forward, 0.4F * var7 - 0.2F * var8, var6);
               var10.footPitch = ModelHelper2.m$c(var10.footPitch, -24.0F * var7 + 6.0F * var8, var6);
               var10.kneeOut = ModelHelper2.m$c(var10.kneeOut, 12.0F, var6);
               ModelHelper2.NestedLA var11 = var2.arms[var9];
               if (false) {
                  break;
               }

               var11.x = ModelHelper2.m$c(var11.x, -22.0F + 10.0F * var8, var6);
               var11.out = ModelHelper2.m$c(var11.out, 28.0F + 26.0F * var7 + 14.0F * var8, var6);
               var11.elbow = ModelHelper2.m$c(var11.elbow, 6.0F, var6);
               var11.wristZ = ModelHelper2.m$c(var11.wristZ, 14.0F * var7, var6);
               var9++;
               if (true) {
                  continue;
               }
            }

            var2.chestX += (-3.0F * var7 + 4.0F * var8) * var6;
            var3.squash += 0.07F * var7 * var6;
            var3.wide = Math.max(var3.wide, 0.35F * var6);
            break;
         }

         float var14 = ModelHelper15.m$9((var1.air - 0.6F) / 0.45F) * var8 * var6;
         if (var14 > 0.001F) {
            float var15 = (float)Math.sin(var1.time * 26.0F);
            int var16 = 0;

            label29: {
               while (var16 < 2) {
                  ModelHelper2.NestedLA var12 = var2.arms[var16];
                  var12.out = ModelHelper2.m$c(var12.out, 75.0F + 45.0F * var15, var14);
                  var12.x = ModelHelper2.m$c(var12.x, -10.0F + 8.0F * var15, var14);
                  var12.wristZ = ModelHelper2.m$c(var12.wristZ, -25.0F * var15, var14);
                  ModelHelper2.NestedLD var13 = var2.legs[var16];
                  if (false) {
                     break label29;
                  }

                  var13.up = var13.up + (0.6F + 0.5F * (float)Math.sin(var1.time * 13.0F + var16 * Math.PI)) * var14;
                  var16++;
                  if (false) {
                     break;
                  }
               }

               var2.headX -= 8.0F * var14;
               var3.wide = Math.max(var3.wide, var14);
               var3.jaw = Math.max(var3.jaw, 22.0F * var14);
            }

            var3.lookY += 12.0F * var14;
         }
      }
   }

   private float k(ModelHelper8 var1) {
      float var2 = var1.sprint
         * (1.0F - var1.crouch)
         * (1.0F - var1.swim)
         * (1.0F - var1.fly)
         * (1.0F - var1.ride)
         * (1.0F - var1.sleep)
         * (var1.dying > 0.0F ? 0 : 1);
      float var3 = var1.memory.m$1(this, 2, var2, var1.time, 2.4F, 0.55F);
      return Math.max(0.0F, Math.min(1.12F, var3));
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, RicoSkinModel.NestedLB var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var7 = var1.time;
         float var8 = var1.airborne;
         var2.hipPitch -= 80.0F * var5;
         var2.hipZ += 7.5F * var5;
         var2.hipY = var2.hipY + (0.2F * var5 + 0.15F * (float)Math.sin(var7 * 9.0F) * (1.0F - var8) * var5);
         var2.hipRoll = var2.hipRoll + 3.0F * (float)Math.sin(var7 * 4.5F) * var5;
         var2.chestX += 4.0F * var5;
         var2.headX += 52.0F * var5;
         var2.steady = var2.steady * (1.0F - Math.min(1.0F, var5));
         var2.look = ModelHelper2.m$c(var2.look, 0.5F, Math.min(1.0F, var5));
         float var9 = ModelHelper15.m$4(var7, 0.9F, 0.45F) * (1.0F - var8);
         int var10 = 0;

         while (var10 < 2) {
            ModelHelper2.NestedLD var11 = var2.legs[var10];
            float var12 = var7 * 11.0F + (var10 == 0 ? 0.0F : (float) Math.PI);
            float var13 = (float)Math.sin(var12) * (1.0F - var8 * 0.7F);
            var11.thighX = ModelHelper2.m$c(var11.thighX, -14.0F + 16.0F * var13, Math.min(1.0F, var5));
            var11.thighY = ModelHelper2.m$c(var11.thighY, 0.0F, Math.min(1.0F, var5));
            var11.thighZ = ModelHelper2.m$c(var11.thighZ, 4.0F, Math.min(1.0F, var5));
            var11.knee = ModelHelper2.m$c(var11.knee, 18.0F + 14.0F * Math.max(0.0F, var13), Math.min(1.0F, var5));
            var11.footX = ModelHelper2.m$c(var11.footX, -38.0F + 10.0F * var13, Math.min(1.0F, var5));
            var11.footY = ModelHelper2.m$c(var11.footY, 0.0F, Math.min(1.0F, var5));
            var11.footZ = ModelHelper2.m$c(var11.footZ, 0.0F, Math.min(1.0F, var5));
            ModelHelper2.NestedLA var14 = var2.arms[var10];
            var14.x = ModelHelper2.m$c(var14.x, -12.0F + 8.0F * var9 - 6.0F * var8, Math.min(1.0F, var5));
            var14.out = ModelHelper2.m$c(var14.out, 20.0F + 52.0F * var9 + 26.0F * var8, Math.min(1.0F, var5));
            var14.elbow = ModelHelper2.m$c(var14.elbow, 4.0F, Math.min(1.0F, var5));
            var14.wristZ = ModelHelper2.m$c(var14.wristZ, 10.0F, Math.min(1.0F, var5));
            var10++;
            if (false) {
               break;
            }
         }

         var3.squint = Math.max(var3.squint, 0.25F * var5);
         var3.happy = Math.max(var3.happy, 0.5F * var5);
         var3.jaw = Math.max(var3.jaw, 5.0F * var5);
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, RicoSkinModel.NestedLB var3) {
      float var5 = var1.time;
      if (var1.swim > 0.001F) {
         float var6 = var1.swim;
         float var7 = (float)Math.sin(var5 * 7.5F);
         int var8 = 0;

         while (var8 < 2) {
            ModelHelper2.NestedLA var9 = var2.arms[var8];
            var9.vanilla = ModelHelper2.m$c(var9.vanilla, 0.0F, var6);
            var9.x = ModelHelper2.m$c(var9.x, -30.0F + 30.0F * (float)Math.cos(var5 * 7.5F), var6);
            var9.out = ModelHelper2.m$c(var9.out, 45.0F + 40.0F * var7, var6);
            var9.elbow = ModelHelper2.m$c(var9.elbow, 6.0F, var6);
            var9.wristZ = ModelHelper2.m$c(var9.wristZ, -18.0F * var7, var6);
            ModelHelper2.NestedLD var10 = var2.legs[var8];
            var10.thighX = ModelHelper2.m$c(var10.thighX, -6.0F + 5.0F * (float)Math.sin(var5 * 3.5F + var8), var6);
            var10.thighZ = ModelHelper2.m$c(var10.thighZ, -3.0F, var6);
            var10.knee = ModelHelper2.m$c(var10.knee, 4.0F, var6);
            var10.footX = ModelHelper2.m$c(var10.footX, -55.0F, var6);
            var8++;
            if (false) {
               break;
            }
         }

         var2.chestX += 3.0F * var7 * var6;
         var3.squint = Math.max(var3.squint, 0.2F * var6);
      }

      if (var1.fly > 0.001F) {
         float var11 = var1.fly;
         float var13 = (float)Math.sin(var5 * 13.0F) * 4.0F;
         int var16 = 0;

         while (var16 < 2) {
            ModelHelper2.NestedLA var19 = var2.arms[var16];
            var19.x = ModelHelper2.m$c(var19.x, -6.0F, var11);
            var19.out = ModelHelper2.m$c(var19.out, 84.0F + var13, var11);
            var19.elbow = ModelHelper2.m$c(var19.elbow, 4.0F, var11);
            var19.wristZ = ModelHelper2.m$c(var19.wristZ, -8.0F + var13, var11);
            ModelHelper2.NestedLD var21 = var2.legs[var16];
            var21.thighX = ModelHelper2.m$c(var21.thighX, -4.0F, var11);
            var21.thighZ = ModelHelper2.m$c(var21.thighZ, -2.0F, var11);
            var21.knee = ModelHelper2.m$c(var21.knee, 4.0F, var11);
            var21.footX = ModelHelper2.m$c(var21.footX, -50.0F, var11);
            var16++;
            if (false) {
               break;
            }
         }

         var3.happy = Math.max(var3.happy, 0.7F * var11);
         var3.jaw = Math.max(var3.jaw, 8.0F * var11);
      }

      float var12 = var1.memory
         .m$1(this, 6, var1.inWater && !var1.onGround && var1.swim < 0.5F ? 1.0F - var1.ride : 0.0F, var5, 2.2F, 1.0F);
      label55:
      if (var12 > 0.001F) {
         float var14 = (float)Math.sin(var5 * 9.0F);
         int var17 = 0;

         while (var17 < 2) {
            ModelHelper2.NestedLA var20 = var2.arms[var17];
            var20.out = ModelHelper2.m$c(var20.out, 55.0F + 22.0F * var14, var12);
            var20.x = ModelHelper2.m$c(var20.x, 10.0F + 14.0F * (float)Math.cos(var5 * 9.0F), var12);
            if (false) {
               break label55;
            }

            var20.elbow = ModelHelper2.m$c(var20.elbow, 10.0F, var12);
            var20.wristZ = ModelHelper2.m$c(var20.wristZ, 20.0F * var14, var12);
            var17++;
            if (false) {
               break;
            }
         }

         var2.headX -= 6.0F * var12;
      }

      if (var1.ride > 0.001F) {
         for (int var15 = 0; var15 < 2; var15++) {
            ModelHelper2.NestedLA var18 = var2.arms[var15];
            var18.x = ModelHelper2.m$c(var18.x, 18.0F, var1.ride);
            var18.out = ModelHelper2.m$c(var18.out, 16.0F, var1.ride);
            var18.elbow = ModelHelper2.m$c(var18.elbow, 12.0F, var1.ride);
            if (false) {
               return;
            }
         }
      }

      if (var1.sleep > 0.001F) {
         var3.jaw = Math.max(var3.jaw, (3.0F + 3.0F * (float)Math.sin(var5 * 0.9F)) * var1.sleep);
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, RicoSkinModel.NestedLB var3) {
      if (!(var1.attack <= 0.0F)) {
         float var4 = ModelHelper15.m$2(Math.min(1.0F, var1.attack * 1.1F));
         if (!var1.m$0(var1.attackRight)) {
            float var5 = ModelHelper15.m$9(var1.attack / 0.28F);
            float var6 = ModelHelper15.m$9((var1.attack - 0.28F) / 0.27F);
            ModelHelper2.NestedLA var7 = var2.arms[var1.attackRight ? 0 : 1];
            ModelHelper2.NestedLA var8 = var2.arms[var1.attackRight ? 1 : 0];
            float var9 = Math.min(1.0F, var4 * 2.5F);
            var7.vanilla = 0.0F;
            var7.x = ModelHelper2.m$c(var7.x, 30.0F + 125.0F * var5 - 120.0F * var6, var9);
            var7.out = ModelHelper2.m$c(var7.out, 14.0F - 8.0F * var6, var9);
            var7.elbow = ModelHelper2.m$c(var7.elbow, 18.0F * (1.0F - var6), var9);
            var7.twist = ModelHelper2.m$c(var7.twist, 22.0F * var6, var9);
            var8.x = ModelHelper2.m$c(var8.x, 34.0F, var9);
            var8.out = ModelHelper2.m$c(var8.out, 2.0F, var9);
            var2.chestY = var2.chestY + (var1.attackRight ? 1 : -1) * (-12.0F + 26.0F * var6) * var9;
         }

         var2.chestX -= 6.0F * var4;
         var2.hipY -= 0.3F * var4;
         var3.jaw = Math.max(var3.jaw, 16.0F * var4);
         var3.squint = Math.max(var3.squint, 0.6F * var4);
      }
   }

   private void l(ModelHelper8 var1, ModelHelper2.NestedLC var2, RicoSkinModel.NestedLB var3) {
      float var4 = X(var1.m$h(0), -80.0F, 80.0F);
      float var5 = X(var1.m$g(0), -50.0F, 50.0F);
      var2.look = 0.0F;
      var2.headY = var2.headY + X(var4, -60.0F, 60.0F) * 0.85F;
      var2.chestY = var2.chestY
         + (var4 * 0.15F + (Math.abs(var4) > 60.0F ? (var4 - Math.signum(var4) * 60.0F) * 0.3F : 0.0F));
      var2.headX = var2.headX + var5 * ModelHelper2.m$c(0.75F, 1.0F, Math.max(var1.swim, var1.fly));
      var3.lookX += var4 * 0.22F;
      var3.lookY += var5 * 0.25F;
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, RicoSkinModel.NestedLB var3) {
      if (var1.showOff > 0.0F) {
         this.k(var1, var2, var3, var1.showOffTime % 8.4F, var1.showOff);
      } else {
         float var5 = (1.0F - var1.airborne)
            * (1.0F - var1.crouch)
            * (1.0F - var1.swim)
            * (1.0F - var1.ride)
            * (1.0F - var1.sleep)
            * (1.0F - var1.fly)
            * (1.0F - var1.sprint);
         boolean var6 = var1.attack > 0.0F || var1.hurt > 0.0F || var1.using || var1.m$0(true) || var1.m$0(false);
         float var7 = var1.memory.m$1(this, 7, var6 ? 0.0F : 1.0F, var1.time, 3.5F, 1.0F);
         float var8 = var1.idle * var5 * var7 * (var1.dying > 0.0F ? 0 : 1);
         if (!(var8 <= 0.001F)) {
            int var9 = ModelHelper15.m$5(var1.still, 3.0F, 7.0F, 4, 54, this.I);
            float var10 = this.I[0];
            switch (var9) {
               case 0:
                  this.X(var2, var3, var10, k(var10, 0.0F, 3.0F) * var8);
                  break;
               case 1:
                  this.k(var2, var3, var10, ModelHelper15.m$b(var10, 0.0F, 2.8F, 0.5F, 0.5F) * var8);
                  break;
               case 2:
                  this.l(var2, var3, var10, k(var10, 0.0F, 2.4F) * var8);
                  break;
               case 3:
                  this.b(var2, var3, var10, k(var10, 0.0F, 2.6F) * var8);
            }
         }
      }
   }

   private void X(ModelHelper2.NestedLC var1, RicoSkinModel.NestedLB var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var6 = ModelHelper15.m$9((var3 - 0.25F) / 0.18F)
            - 2.0F * ModelHelper15.m$9((var3 - 1.2F) / 0.2F)
            + ModelHelper15.m$9((var3 - 2.2F) / 0.25F);
         var1.headY += 55.0F * var6 * var4;
         var1.chestY += 10.0F * var6 * var4;
         var1.chestX -= 4.0F * var4;
         var2.lookX += 18.0F * var6 * var4;
         var2.squint = Math.max(var2.squint, 0.7F * var4);
         int var7 = 0;

         while (var7 < 2) {
            var1.arms[var7].out += 6.0F * var4;
            var1.arms[var7].x -= 8.0F * var4;
            var7++;
            if (false) {
               break;
            }
         }
      }
   }

   private void k(ModelHelper2.NestedLC var1, RicoSkinModel.NestedLB var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         ModelHelper2.NestedLA var5 = var1.arms[0];
         float var6 = (float)Math.sin(var3 * 13.0F);
         var5.out = ModelHelper2.m$c(var5.out, 138.0F, var4);
         var5.x = ModelHelper2.m$c(var5.x, 14.0F + 16.0F * var6, var4);
         var5.elbow = ModelHelper2.m$c(var5.elbow, 12.0F + 26.0F * var6, var4);
         var5.wristX = ModelHelper2.m$c(var5.wristX, 20.0F * var6, var4);
         var1.headZ -= 12.0F * var4;
         var1.chestZ -= 3.0F * var4;
         var1.headX += 4.0F * var4;
         var2.happy = Math.max(var2.happy, var4);
         var2.jaw = Math.max(var2.jaw, 3.0F * var4);
      }
   }

   private void l(ModelHelper2.NestedLC var1, RicoSkinModel.NestedLB var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var5 = ModelHelper15.m$7(var3, 0.2F, 0.45F) + ModelHelper15.m$7(var3, 0.75F, 0.45F);
         this.k(var1, var2, var5 * var4);
         float var6 = ModelHelper15.m$b(var3, 1.35F, 2.4F, 0.2F, 0.3F) * var4;
         ModelHelper2.NestedLA var7 = var1.arms[1];
         float var8 = Math.abs((float)Math.sin((var3 - 1.35F) * 14.0F));
         var7.x = ModelHelper2.m$c(var7.x, 34.0F + 7.0F * var8, var6);
         var7.out = ModelHelper2.m$c(var7.out, -14.0F, var6);
         var7.twist = ModelHelper2.m$c(var7.twist, 25.0F, var6);
         var7.elbow = ModelHelper2.m$c(var7.elbow, 12.0F, var6);
         var2.happy = Math.max(var2.happy, 0.6F * var6);
      }
   }

   private void k(ModelHelper2.NestedLC var1, RicoSkinModel.NestedLB var2, float var3) {
      if (!(var3 <= 0.001F)) {
         var1.hipPitch -= 8.0F * var3;
         var1.chestX -= 14.0F * var3;
         var1.headX += 30.0F * var3;
         var1.hipZ += 0.6F * var3;
         var1.hipY -= 0.5F * var3;
         int var5 = 0;

         while (var5 < 2) {
            var1.arms[var5].out += 22.0F * var3;
            var1.arms[var5].x -= 20.0F * var3;
            var5++;
            if (false) {
               break;
            }
         }

         var2.jaw = Math.max(var2.jaw, 18.0F * var3);
         var2.wide = Math.max(var2.wide, var3);
         var2.squash -= 0.07F * var3;
         var2.lookY += 10.0F * var3;
      }
   }

   private void b(ModelHelper2.NestedLC var1, RicoSkinModel.NestedLB var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var6 = (float)Math.sin(var3 * 18.0F);
         int var7 = 0;

         while (var7 < 2) {
            ModelHelper2.NestedLA var8 = var1.arms[var7];
            var8.x = ModelHelper2.m$c(var8.x, 62.0F + 6.0F * var6 * (var7 == 0 ? 1 : -1), var4);
            var8.out = ModelHelper2.m$c(var8.out, 0.0F, var4);
            var8.elbow = ModelHelper2.m$c(var8.elbow, 14.0F, var4);
            var8.twist = ModelHelper2.m$c(var8.twist, 50.0F, var4);
            var7++;
            if (false) {
               break;
            }
         }

         var1.chestX -= 6.0F * var4;
         var1.headX += 4.0F * var4;
         var1.hipY = var1.hipY + 0.25F * (float)Math.sin(var3 * 25.0F) * var4;
         var2.chatter = Math.max(var2.chatter, var4);
         var2.crazy = Math.max(var2.crazy, var4);
         var2.shake = Math.max(var2.shake, 0.5F * var4);
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, RicoSkinModel.NestedLB var3, float var4, float var5) {
      ModelHelper2.NestedLA var7 = var2.arms[0];
      ModelHelper2.NestedLA var8 = var2.arms[1];
      float var9 = ModelHelper15.m$7(var4, 0.3F, 0.5F) * 0.7F
         + ModelHelper15.m$7(var4, 0.85F, 0.5F) * 0.85F
         + ModelHelper15.m$7(var4, 1.4F, 0.55F);
      this.k(var2, var3, var9 * var5);
      float var10 = ModelHelper15.m$b(var4, 1.6999999F, 2.95F, 0.2F, 0.3F) * var5;
      var2.headX += 18.0F * var10;
      var3.jaw = Math.max(var3.jaw, 22.0F * ModelHelper15.m$b(var4, 1.6999999F, 2.8F, 0.12F, 0.2F) * var5);
      var3.wide = Math.max(var3.wide, var10);
      var3.stickOut = ModelHelper15.m$9((var4 - 1.8F) / 0.35F);
      float var11 = (
            ModelHelper15.m$b(var4, 2.25F, 3.2F, 0.35F, 0.4F) + ModelHelper15.m$b(var4, 4.5F, 5.3F, 0.3F, 0.3F)
         )
         * var5;
      var7.x = ModelHelper2.m$c(var7.x, 108.0F, var11);
      var7.out = ModelHelper2.m$c(var7.out, 0.0F, var11);
      var7.elbow = ModelHelper2.m$c(var7.elbow, 10.0F, var11);
      var7.twist = ModelHelper2.m$c(var7.twist, 62.0F, var11);
      float var12 = ModelHelper15.m$b(var4, 2.95F, 4.75F, 0.35F, 0.3F) * var5;
      float var13 = (float)Math.sin(var4 * 5.0F);
      var7.x = ModelHelper2.m$c(var7.x, 128.0F + 6.0F * var13, var12);
      var7.out = ModelHelper2.m$c(var7.out, 12.0F, var12);
      var7.elbow = ModelHelper2.m$c(var7.elbow, 22.0F, var12);
      var7.twist = ModelHelper2.m$c(var7.twist, 24.0F, var12);
      var2.headY -= 22.0F * var12;
      boolean var6 = false;
      var2.headZ += 10.0F * var12;
      var2.chestY -= 6.0F * var12;
      var3.lookX -= 22.0F * var12;
      var3.lookY += 6.0F * var12;
      var3.crazy = Math.max(var3.crazy, var12);
      float var14 = ModelHelper15.m$b(var4, 3.5F, 4.6F, 0.15F, 0.2F) * var5;
      var3.chatter = Math.max(var3.chatter, var14);
      var3.shake = Math.max(var3.shake, 0.6F * var14);
      var8.x = ModelHelper2.m$c(var8.x, 30.0F, var14);
      var8.out = ModelHelper2.m$c(var8.out, 30.0F + 10.0F * (float)Math.sin(var4 * 20.0F), var14);
      var3.lit = var4 > 3.0F && var4 < 5.35F ? 1.0F : 0.0F;
      float var15 = ModelHelper15.m$b(var4, 4.55F, 5.3F, 0.15F, 0.12F) * var5;
      var3.jaw = Math.max(var3.jaw, 20.0F * var15);
      if (var4 > 4.95F) {
         var3.stickOut = 1.0F - ModelHelper15.m$9((var4 - 4.95F - 0.05F) / 0.3F);
      }

      float var16 = ModelHelper15.m$7(var4, 5.25F, 0.4F) * var5;
      var2.headX += 16.0F * var16;
      var3.squash += 0.05F * var16;
      float var17 = ModelHelper15.m$b(var4, 5.4F, 6.0F, 0.12F, 0.05F) * var5;
      var2.headX -= 18.0F * var17;
      var3.lookY -= 18.0F * var17;
      var3.wide = Math.max(var3.wide, var17);
      float var18 = ModelHelper15.m$b(var4, 5.95F, 7.3F, 0.05F, 0.9F) * var5;
      float var19 = ModelHelper15.m$7(var4, 5.95F, 0.5F) * var5;
      var3.swell = Math.max(var3.swell, var18);
      var2.hipY += 1.6F * var19;
      int var20 = 0;

      while (true) {
         if (var20 < 2) {
            var2.legs[var20].up += 1.6F * var19;
            var2.legs[var20].footPitch -= 20.0F * var19;
            ModelHelper2.NestedLA var21 = var2.arms[var20];
            if (var6) {
               break;
            }

            var21.out = ModelHelper2.m$c(var21.out, 70.0F, var18);
            var21.x = ModelHelper2.m$c(var21.x, -10.0F, var18);
            var21.elbow = ModelHelper2.m$c(var21.elbow, 4.0F, var18);
            var20++;
            if (!var6) {
               continue;
            }
         }

         var3.wide = Math.max(var3.wide, var19);
         var3.jaw = Math.max(var3.jaw, 14.0F * ModelHelper15.m$b(var4, 6.0F, 6.85F, 0.08F, 0.4F) * var5);
         break;
      }

      var3.smoke = var4 > 5.95F ? (var4 - 5.95F) / 1.1F : 0.0F;
      float var24 = ModelHelper15.m$b(var4, 6.3999996F, 7.4F, 0.25F, 0.3F) * var5;
      var2.headZ = var2.headZ + 9.0F * (float)Math.sin(var4 * 6.0F) * var24;
      var2.headX = var2.headX + 5.0F * (float)Math.cos(var4 * 6.0F) * var24;
      var3.squint = Math.max(var3.squint, 0.5F * var24);
      var3.lookY += 10.0F * var24;
      float var25 = ModelHelper15.m$b(var4, 7.0F, 8.25F, 0.25F, 0.3F) * var5;
      float var22 = Math.abs((float)Math.sin((var4 - 7.0F) * 12.0F));
      var8.x = ModelHelper2.m$c(var8.x, 34.0F + 7.0F * var22, var25);
      var8.out = ModelHelper2.m$c(var8.out, -14.0F, var25);
      var8.twist = ModelHelper2.m$c(var8.twist, 25.0F, var25);
      var8.elbow = ModelHelper2.m$c(var8.elbow, 12.0F, var25);
      var3.happy = Math.max(var3.happy, var25);
      float var23 = ModelHelper15.m$7(var4, 7.55F, 0.35F) * var5;
      var3.jaw = Math.max(var3.jaw, 15.0F * var23);
      var2.headX += 8.0F * var23;
      var3.squash += 0.04F * var23;
   }

   private void k(NoBone var1, ModelHelper8 var2, RicoSkinModel.NestedLB var3, float var4) {
      float var6 = var2.time;
      float var7 = ModelHelper2.m$9(var2) * (0.4F + 0.6F * var2.impact);
      float var8 = var2.move * (1.0F - var2.airborne);
      float var9 = 1.0F
         + var3.squash
         - 0.13F * var7
         - 0.08F * var2.hurt * var2.hurt
         - 0.02F * Math.abs((float)Math.cos(var4)) * var8;
      float var10 = var2.memory.m$1(this, 0, var9, var6, 4.5F, 0.3F);
      var10 += 0.03F * (float)Math.sin(var6 * Math.PI * 2.0 * 9.0) * var3.shake;
      var10 = X(var10, 0.78F, 1.2F);
      float var11 = Math.max(0.0F, var2.memory.m$1(this, 1, var3.swell, var6, 3.2F, 0.22F));
      float var12 = 1.0F / (float)Math.sqrt(var10);
      float var13 = var12 * (1.0F + 0.3F * var11);
      boolean var5 = false;
      float var14 = var10 * (1.0F + 0.08F * var11);
      var1.scale(this.n, var13, var14, var13);
      if (var11 > 0.001F) {
         var1.scale(this.T, 1.0F / (1.0F + 0.3F * var11), 1.0F / (1.0F + 0.08F * var11), 1.0F / (1.0F + 0.3F * var11));
         int var15 = 0;

         while (var15 < 2) {
            var1.scale(
               this.U[var15], 1.0F / (1.0F + 0.3F * var11), 1.0F / (1.0F + 0.08F * var11), 1.0F / (1.0F + 0.3F * var11)
            );
            var15++;
            if (var5) {
               break;
            }
         }
      }

      float var29 = var2.memory.m$1(this, 5, -var2.turn * 4.0F, var6, 2.5F, 0.4F);
      var1.m$c(this.n, 0.0F, 0.0F, var29 * (1.0F - var2.swim) * (1.0F - var2.fly));
      float var16 = ModelHelper15.m$0(var6, 3.8F, 41);
      float var17 = Math.max(Math.max(var16, var3.shut), Math.max(var2.sleep, var2.dying > 0.0F ? 1.0F : 0.0F));
      var17 = Math.max(var17, var2.hurt * 0.95F);
      float var18 = var2.memory
         .m$1(this, 3, X(var3.lookX + 14 * ModelHelper15.m$6(var6, 4.4F, 51), -28.0F, 28.0F), var6, 6.0F, 0.8F);
      float var19 = var2.memory.m$1(this, 4, X(var3.lookY, -20.0F, 20.0F), var6, 6.0F, 0.8F);
      int var20 = 0;

      float var10000;
      while (true) {
         if (var20 < 2) {
            var10000 = 1.0F;
            if (var5) {
               break;
            }

            float var21 = Math.min(1.0F, var3.squint + (var20 == 0 ? 0.75F : 0.0F) * var3.crazy);
            float var22 = Math.min(1.0F, var3.wide + (var20 == 1 ? 1 : 0) * var3.crazy) * (1.0F - var17);
            float var23 = Math.max(var17, var21 * 0.55F);
            var1.m$c(this.z[var20], -54.0F * var23 + 12.0F * var22 + 6.0F * var3.happy * (1.0F - var23), 0.0F, 0.0F);
            var1.m$c(this.i[var20], 16.0F * var23 + 20.0F * var3.happy * (1.0F - var23) - 10.0F * var22, 0.0F, 0.0F);
            float var24 = 1.0F + 0.15F * var22;
            var1.scale(this.A[var20], var24, var24 * (1.0F - 0.82F * var17), var24 * (1.0F - 0.25F * var17));
            var1.m$c(this.A[var20], -var19, var18 + (var20 == 0 ? 2 : -2) * var3.crazy, 0.0F);
            var20++;
            if (!var5) {
               continue;
            }
         }

         var10000 = var3.chatter * (0.5F + 0.5F * (float)Math.sin(var6 * 34.0F)) * 9.0F;
         break;
      }

      float var31 = var10000;
      float var32 = var2.sprint * 3.0F + var2.hurt * 18.0F + (var2.dying > 0.0F ? 14 : 0);
      var1.m$c(this.p, -X(var3.jaw + var31 + var32, 0.0F, 26.0F), 0.0F, 0.0F);
      var1.m$9(this.w, 0.0F, 0.0F, 3.6F * (1.0F - var3.stickOut));
      var1.scale(this.w, 0.4F + 0.6F * var3.stickOut);
      float var33 = 0.75F + 0.5F * ModelHelper10.m$0((int)(var6 * 30.0F), 7, 51);

      for (int var26 : new int[]{this.Z, this.F}) {
         var1.scale(var26, var3.lit > 0.0F ? var33 : 0.001F);
         var1.m$c(var26, 0.0F, var6 * 900.0F % 360.0F, 0.0F);
         if (var5) {
            break;
         }
      }

      float var35 = var3.smoke;
      var1.scale(
         this.y,
         var35 > 0.0F && var35 < 1.0F
            ? 0.3F + 1.4F * ModelHelper15.m$9(var35 / 0.35F) * (1.0F - ModelHelper15.m$9((var35 - 0.55F) / 0.45F))
            : 0.001F
      );
      var1.m$9(this.y, 0.0F, 2.6F * var35 * var35, -2.2F * var35);
   }

   private static float k(float var0, float var1, float var2) {
      return ModelHelper15.m$b(var0, var1, var2, 0.3F, 0.35F);
   }

   private static float X(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static final class NestedLA {
      private final int l;
      private final List<float[]> k = new ArrayList<>();
      private final List<int[]> a = new ArrayList<>();
      private float b;
      private float X;

      NestedLA(int var1) {
         this.l = var1;
      }

      private void k(int var1) {
         this.b = (344 + var1 * 8 + 4) / 512.0F;
         this.X = 0.9609375F;
      }

      private int k(ModelRecord var1, ModelRecord var2) {
         this.k.add(new float[]{var1.x(), var1.y(), var1.z(), var2.x(), var2.y(), var2.z(), this.b, this.X});
         return this.k.size() - 1;
      }

      void m$1(ModelRecord var1, ModelRecord var2, float var3, int var4, int var5, boolean var6, boolean var7) {
         this.k(var5);
         ModelRecord var9 = var2.sub(var1).norm();
         ModelRecord var10 = Math.abs(var9.y()) > 0.9F ? ModelRecord.LEFT : ModelRecord.UP;
         ModelRecord var11 = var9.cross(var10).norm();
         ModelRecord var12 = var9.cross(var11).norm();
         int var13 = this.k.size();
         int var14 = 0;

         while (var14 <= var4) {
            double var15 = (Math.PI * 2) * var14 / var4;
            ModelRecord var17 = var11.mul((float)Math.cos(var15)).add(var12.mul((float)Math.sin(var15)));
            this.k(var1.add(var17.mul(var3)), var17);
            this.k(var2.add(var17.mul(var3)), var17);
            var14++;
            if (false) {
               break;
            }
         }

         var14 = 0;

         while (var14 < var4) {
            int var19 = var13 + var14 * 2;
            this.a.add(new int[]{var19, var19 + 2, var19 + 1});
            this.a.add(new int[]{var19 + 1, var19 + 2, var19 + 3});
            var14++;
            if (false) {
               break;
            }
         }

         if (var6) {
            this.k(var1, var9.mul(-1.0F), var11, var12, var3, var4);
         }

         if (var7) {
            this.k(var2, var9, var11, var12, var3, var4);
         }
      }

      private void k(ModelRecord var1, ModelRecord var2, ModelRecord var3, ModelRecord var4, float var5, int var6) {
         int var8 = this.k(var1, var2);
         int var9 = this.k.size();
         int var10 = 0;

         while (var10 <= var6) {
            double var11 = (Math.PI * 2) * var10 / var6;
            this.k(var1.add(var3.mul((float)Math.cos(var11) * var5)).add(var4.mul((float)Math.sin(var11) * var5)), var2);
            var10++;
            if (false) {
               break;
            }
         }

         var10 = 0;

         while (var10 < var6) {
            this.a.add(new int[]{var8, var9 + var10, var9 + var10 + 1});
            var10++;
            if (false) {
               break;
            }
         }
      }

      void m$0(ModelRecord var1, float var2, int var3) {
         this.k(var3);
         byte var5 = 6;
         byte var6 = 9;
         int var7 = this.k.size();
         int var8 = 0;

         label41:
         while (var8 <= var5) {
            double var9 = Math.PI * var8 / var5 - (Math.PI / 2);

            for (int var11 = 0; var11 <= var6; var11++) {
               double var12 = (Math.PI * 2) * var11 / var6;
               ModelRecord var14 = new ModelRecord(
                  (float)(Math.cos(var9) * Math.cos(var12)),
                  (float)Math.sin(var9),
                  (float)(Math.cos(var9) * Math.sin(var12))
               );
               this.k(var1.add(var14.mul(var2)), var14);
               if (false) {
                  continue label41;
               }
            }

            var8++;
         }

         for (int var15 = 0; var15 < var5; var15++) {
            int var16 = 0;

            while (var16 < var6) {
               int var10 = var7 + var15 * (var6 + 1) + var16;
               this.a.add(new int[]{var10, var10 + var6 + 1, var10 + 1});
               this.a.add(new int[]{var10 + 1, var10 + var6 + 1, var10 + var6 + 2});
               var16++;
               if (false) {
                  break;
               }
            }
         }
      }

      void m$2(ModelRecord var1, float var2, int var3) {
         this.k(var3);
         ModelRecord[] var5 = new ModelRecord[]{
            ModelRecord.UP, ModelRecord.DOWN, ModelRecord.LEFT, ModelRecord.RIGHT, ModelRecord.FRONT, ModelRecord.BACK
         };
         int[][] var6 = new int[][]{
            {0, 2, 4}, {0, 4, 3}, {0, 3, 5}, {0, 5, 2}, {1, 4, 2}, {1, 3, 4}, {1, 5, 3}, {1, 2, 5}
         };
         boolean var4 = false;

         for (int[] var10 : var6) {
            ModelRecord var11 = var5[var10[0]].add(var5[var10[1]]).add(var5[var10[2]]).norm();
            int var12 = this.k(var1.add(var5[var10[0]].mul(var2)), var11);
            int var13 = this.k(var1.add(var5[var10[1]].mul(var2)), var11);
            int var14 = this.k(var1.add(var5[var10[2]].mul(var2)), var11);
            this.a.add(new int[]{var12, var13, var14});
            if (var4) {
               break;
            }
         }
      }

      void add(ModelHelper7 var1, int var2) {
         int var4 = this.k.size();
         float[] var5 = new float[var4 * 3];
         float[] var6 = new float[var4 * 3];
         float[] var7 = new float[var4 * 2];
         int[] var8 = new int[var4 * 2];
         float[] var9 = new float[var4];
         int var10 = 0;

         while (var10 < var4) {
            float[] var11 = this.k.get(var10);
            System.arraycopy(var11, 0, var5, var10 * 3, 3);
            System.arraycopy(var11, 3, var6, var10 * 3, 3);
            var7[var10 * 2] = var11[6];
            var7[var10 * 2 + 1] = var11[7];
            var8[var10 * 2] = this.l;
            var8[var10 * 2 + 1] = this.l;
            var9[var10] = 1.0F;
            var10++;
            if (false) {
               break;
            }
         }

         int[] var12 = new int[this.a.size() * 3];

         for (int var13 = 0; var13 < this.a.size(); var13++) {
            System.arraycopy(this.a.get(var13), 0, var12, var13 * 3, 3);
         }

         var1.m$9(var2).m$c(var5, var6, var7, var8, var9, var12).m$9(0);
      }
   }

   private static final class NestedLB {
      float squint;
      float happy;
      float shut;
      float wide;
      float crazy;
      float jaw;
      float chatter;
      float lookX;
      float lookY;
      float squash;
      float swell;
      float shake;
      float stickOut;
      float lit;
      float smoke;

      void clear() {
         this.squint = this.happy = this.shut = this.wide = this.crazy = 0.0F;
         this.jaw = this.chatter = this.lookX = this.lookY = 0.0F;
         this.squash = this.swell = this.shake = 0.0F;
         this.stickOut = this.lit = this.smoke = 0.0F;
      }
   }

   private static final class NestedLC {
      static final float OUT = 1.8F;
      static final float TAKE = 2.75F;
      static final float GIVE = 4.95F;
      static final float SWALLOWED = 5.35F;
      static final float BOOM = 5.95F;
   }
}
