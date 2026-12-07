package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.MissingModelAsset;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper5;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.NoBone;
import java.util.Map;
import java.util.WeakHashMap;

public final class DancingBananaSkinModel extends ModelHelper16 {
   private static final String E = "/assets/sixtyseven/models/skins/dancing_banana.s67";
   private final ModelHelper2 Z = new ModelHelper2();
   private final ModelHelper2.NestedLC C = new ModelHelper2.NestedLC();
   private final ModelHelper2.NestedLC w = new ModelHelper2.NestedLC();
   private ModelHelper5 Q;
   private ModelHelper5 L;
   private ModelHelper5 z;
   private int F;
   private final int[] s = new int[3];
   private final int[] u = new int[2];
   private final int[] A = new int[2];
   private final int[] y = new int[2];
   private final Map<ModelHelper8.NestedLA, DancingBananaSkinModel.NestedLA> K = new WeakHashMap<>();
   private static final int I = 0;
   private static final int x = 1;
   private static final int D = 2;
   private static final float o = 0.45F;
   private static final DancingBananaSkinModel.ClipData[] f = new DancingBananaSkinModel.ClipData[]{
      new DancingBananaSkinModel.ClipData(0, 0.6F, 3.4F),
      new DancingBananaSkinModel.ClipData(1, 0.3F, 3.4F),
      new DancingBananaSkinModel.ClipData(0, 2.6F, 2.8F),
      new DancingBananaSkinModel.ClipData(2, 0.0F, 4.8F)
   };
   private final float[] t = new float[1];
   private final ModelHelper5[] V = new ModelHelper5[3];
   private final float[] h = new float[3];
   private final float[] n = new float[3];
   private int q;
   private final float[] m = new float[6];

   public DancingBananaSkinModel() {
      super(
         "dancing_banana",
         "Dancing Banana",
         ModelHelper16.EnumLA.CHARACTERS,
         "Fortnite's dancing banana, with his real Boogie Down, AfroHouse and Acrobatic Superhero emotes."
      );
      ModelHelper2.NestedLE var1 = this.Z.style;
      var1.stride = 4.6F;
      var1.lift = 1.9F;
      var1.bob = 0.6F;
      var1.bounce = 0.7F;
      var1.sway = 0.25F;
      var1.roll = 3.0F;
      var1.twist = 6.0F;
      var1.lean = 4.0F;
      var1.armSwing = 30.0F;
      var1.armOut = 13.0F;
      var1.elbow = 14.0F;
      var1.elbowSwing = 20.0F;
      var1.heelToe = 16.0F;
      var1.steady = 0.3F;
      var1.runStride = 7.6F;
      var1.runLift = 3.8F;
      var1.runBob = 0.9F;
      var1.runLean = 14.0F;
      var1.runArmSwing = 46.0F;
      var1.runElbow = 84.0F;
      var1.runTwist = 9.0F;
      var1.crouchDrop = 3.6F;
      var1.crouchLean = 14.0F;
      var1.crouchKneeOut = 12.0F;
      var1.squash = 3.0F;
      var1.tuck = 1.7F;
   }

   @Override
   public int m$4() {
      return 1024;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      Map var3 = MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/dancing_banana.s67");
      this.Q = (ModelHelper5)var3.get("Emote Boogie Down");
      this.L = (ModelHelper5)var3.get("Emote AfroHouse");
      this.z = (ModelHelper5)var3.get("Emote Acrobatic Superhero");
      NoBone var4 = var1.m$f();
      ModelHelper2 var5 = this.Z;
      this.F = var4.m$2("pelvis_04");
      var5.hips = this.F;
      var5.spine = var4.m$2("spine_02_06");
      var5.chest = var4.m$2("spine_04_08");
      var5.head = var4.m$2("spine_05_09");
      String[][] var6 = new String[][]{
         {"upperarm_r_039", "lowerarm_r_040", "hand_r_041"}, {"upperarm_l_011", "lowerarm_l_012", "hand_l_013"}
      };
      String[][] var7 = new String[][]{
         {"thigh_r_082", "calf_r_083", "foot_r_086"}, {"thigh_l_074", "calf_l_075", "foot_l_078"}
      };
      int var8 = 0;

      while (var8 < 2) {
         var5.arm[var8] = this.u[var8] = var4.m$2(var6[var8][0]);
         var5.fore[var8] = var4.m$2(var6[var8][1]);
         var5.hand[var8] = var4.m$2(var6[var8][2]);
         var5.thigh[var8] = var4.m$2(var7[var8][0]);
         var5.shin[var8] = var4.m$2(var7[var8][1]);
         var5.foot[var8] = var4.m$2(var7[var8][2]);
         var8++;
         if (false) {
            break;
         }
      }

      this.A[0] = var4.m$2("eye_r");
      this.A[1] = var4.m$2("eye_l");
      this.y[0] = var4.m$2("brow_r");
      this.y[1] = var4.m$2("brow_l");
      this.s[0] = var4.m$2("dyn_flap_r_070");
      this.s[1] = var4.m$2("dyn_flap_01_l_072");
      this.s[2] = var4.m$2("dyn_flap_02_l_073");
      this.w.clear();
      this.w.look = 0.0F;
      this.w.steady = 0.0F;
   }

   @Override
   public int m$1(boolean var1) {
      this.m$f();
      return this.u[var1 ? 0 : 1];
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (!var2.firstPerson) {
         ModelHelper2 var3 = this.Z;
         ModelHelper2.NestedLC var4 = this.C;
         var3.m$d(var1);
         DancingBananaSkinModel.NestedLA var5 = this.K
            .computeIfAbsent(var2.memory, var0 -> new DancingBananaSkinModel.NestedLA());
         if (var2.emote) {
            var5.clear();
            var3.m$j(var2, var4);
            var4.look = 0.0F;
            var3.m$k(var1, var2, var4);
            this.k(var1, var2, 1.0F);
            this.X(var1, var2, var4.hipY);
         } else {
            var4.clear();
            var3.m$6(var2, var4);
            this.b(var2, var4);
            this.k(var2, var4);
            this.X(var2, var4);
            var3.m$8(var2, var4);
            var4.look = 0.55F;
            var3.m$g(var4);
            var3.m$h(var2, var4);
            var3.m$7(var2, var4);
            float var6 = this.X(var2, var5);
            if (var6 > 0.001F) {
               var4.m$1(this.w, var6);
            }

            var3.m$k(var1, var2, var4);
            this.k(var1, var2, var4);
            this.k(var1);
            this.k(var1, var2, var6);
            this.X(var1, var2, var4.hipY);
         }
      }
   }

   private void k(NoBone var1, ModelHelper8 var2, ModelHelper2.NestedLC var3) {
      float var5 = var3.headX + var2.m$g(0) * var3.look - (var3.hipPitch + var3.spineX + var3.chestX) * var3.steady;
      float var6 = var3.headY + var2.m$h(0) * var3.look - (var3.hipYaw + var3.spineY + var3.chestY) * var3.steady;
      int var7 = 0;
      boolean var4 = false;

      while (var7 < 2) {
         float var8 = ModelHelper2.m$3(var3.arms[var7].vanilla);
         if (var8 > 0.001F) {
            var1.m$c(this.u[var7], -var5 * var8, -var6 * var8, 0.0F);
         }

         var7++;
         if (var4) {
            break;
         }
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      float var4 = ModelHelper2.m$3(var1.move / 0.8F) * (1.0F - var1.airborne) * (1.0F - var1.crouch);
      if (!(var4 <= 0.001F)) {
         float var5 = var1.sprint;
         float var6 = var1.phase();
         var2.hipY = var2.hipY + 0.35F * Math.abs((float)Math.sin(var6)) * var4 * (1.0F - 0.4F * var5);
         var2.chestZ = var2.chestZ + 2.0F * (float)Math.sin(var6) * var4;
         int var7 = 0;

         while (true) {
            if (var7 >= 2) {
               var2.headX += 3.0F * var4 * var5;
               break;
            }

            ModelHelper2.NestedLA var8 = var2.arms[var7];
            var8.elbow += 36.0F * var4 * (1.0F - var5);
            var8.x += 6.0F * var4 * (1.0F - var5);
            var8.twist -= 8.0F * var4;
            var8.wristX -= 8.0F * var4;
            if (false) {
               break;
            }

            var7++;
         }
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      float var4 = var1.crouch * (1.0F - var1.airborne);
      if (!(var4 <= 0.001F)) {
         float var5 = ModelHelper2.m$3(var1.move / 0.24F);
         float var6 = var1.phase();
         int var7 = 0;

         while (var7 < 2) {
            ModelHelper2.NestedLA var8 = var2.arms[var7];
            float var9 = var7 == 0 ? (float)Math.cos(var6) : -((float)Math.cos(var6));
            var8.x = ModelHelper2.m$c(var8.x, 30.0F + 12.0F * var9 * var5, var4);
            var8.out = ModelHelper2.m$c(var8.out, 20.0F, var4);
            var8.elbow = ModelHelper2.m$c(var8.elbow, 58.0F - 8.0F * var9 * var5, var4);
            var8.twist = ModelHelper2.m$c(var8.twist, -6.0F, var4);
            var7++;
            if (false) {
               break;
            }
         }

         var2.hipX = var2.hipX + 0.25F * (float)Math.sin(var6) * var5 * var4;
         var2.chestY = var2.chestY + 3.0F * (float)Math.cos(var6) * var5 * var4;
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      float var4 = var1.airborne * (1.0F - var1.swim) * (1.0F - var1.fly) * (1.0F - var1.ride);
      if (!(var4 <= 0.001F)) {
         float var5 = ModelHelper2.m$3(var1.verticalSpeed / 0.25F);
         float var6 = ModelHelper2.m$3(-var1.verticalSpeed / 0.35F);
         int var7 = 0;

         while (var7 < 2) {
            ModelHelper2.NestedLA var8 = var2.arms[var7];
            float var9 = var7 == 0 ? 1.0F : -1.0F;
            var8.out = ModelHelper2.m$c(var8.out, 62.0F + 22.0F * var6, var4);
            var8.x = ModelHelper2.m$c(var8.x, 26.0F * var5 + 8.0F + 6.0F * var9 * var5, var4);
            var8.elbow = ModelHelper2.m$c(var8.elbow, 40.0F - 15.0F * var5, var4);
            var8.twist = ModelHelper2.m$c(var8.twist, 0.0F, var4);
            var7++;
            if (false) {
               break;
            }
         }

         float var10 = var4 * (0.35F + 0.65F * var5) * (1.0F - 0.5F * var6);
         var2.legs[0].up += 3.4F * var10;
         var2.legs[0].forward += 1.5F * var10;
         var2.legs[1].up += 2.2F * var10;
         var2.legs[1].forward -= 0.7F * var10;
         var2.chestX += 4.0F * var5 * var4;
      }
   }

   private float X(ModelHelper8 var1, DancingBananaSkinModel.NestedLA var2) {
      float var4 = Float.isNaN(var2.last) ? 0.0F : var1.time - var2.last;
      var2.last = var1.time;
      if (var4 < 0.0F || var4 > 0.5F) {
         var2.clear();
         var4 = 0.0F;
      }

      float var5;
      label65: {
         this.q = 0;
         if (var1.showOff > 0.0F) {
            var5 = this.b(var1, var2);
            var2.tailOfShowOff = true;
            var2.calm = 0.0F;
            if (true) {
               break label65;
            }
         }

         var2.showing = false;
         var2.tailOfShowOff = var2.tailOfShowOff & var2.clip != null;
         var2.calm = var2.tailOfShowOff ? 0.0F : var2.calm + var4;
         var5 = var2.tailOfShowOff ? 0.0F : this.k(var1, var2);
      }

      if (this.q > 0) {
         int var6 = 0;

         for (int var7 = 1; var7 < this.q; var7++) {
            if (this.n[var7] > this.n[var6]) {
               var6 = var7;
            }
         }

         var2.clip = this.V[var6];
         var2.at = this.h[var6];
         var2.weight = this.n[var6];
         return ModelHelper2.m$3(var5);
      } else if (var2.clip == null) {
         return 0.0F;
      } else {
         var2.at += var4;
         var2.weight = var2.weight * (float)Math.exp(-var4 * 10.0F);
         if (var2.weight < 0.01F) {
            var2.clip = null;
            return 0.0F;
         } else {
            this.k(var2.clip, var2.at, var2.weight);
            return var2.weight;
         }
      }
   }

   private float b(ModelHelper8 var1, DancingBananaSkinModel.NestedLA var2) {
      if (!var2.showing || var1.showOffTime < var2.lastShow) {
         var2.first = (var2.first + 1) % 3;
      }

      var2.showing = true;
      var2.lastShow = var1.showOffTime;
      ModelHelper5[] var4 = new ModelHelper5[]{this.Q, this.L, this.z};
      float var5 = 0.0F;

      for (ModelHelper5 var9 : var4) {
         var5 += var9.m$1() - 0.45F;
         if (false) {
            break;
         }
      }

      float var15 = var1.showOffTime;
      float var16 = 0.0F;
      float var17 = 0.0F;
      int var18 = 0;

      while (var18 < var4.length) {
         ModelHelper5 var10 = var4[(var2.first + var18) % var4.length];
         float var11 = var10.m$1();
         float var12 = var15 - var17;
         if (var12 >= 0.0F) {
            float var13 = var12 - (float)Math.floor(var12 / var5) * var5;
            if (var13 < var11) {
               float var14 = ModelHelper15.m$9(var13 / 0.45F)
                  * ModelHelper15.m$9((var11 - var13) / 0.45F)
                  * var1.showOff;
               this.k(var10, var13, var14);
               var16 += var14;
            }
         }

         var17 += var11 - 0.45F;
         var18++;
         if (false) {
            break;
         }
      }

      return var16;
   }

   private float k(ModelHelper8 var1, DancingBananaSkinModel.NestedLA var2) {
      float var3 = (1.0F - var1.airborne)
         * (1.0F - var1.crouch)
         * (1.0F - var1.swim)
         * (1.0F - var1.ride)
         * (1.0F - var1.sleep)
         * (1.0F - var1.fly);
      boolean var4 = !var1.using
         && var1.attack <= 0.0F
         && !var1.m$0(true)
         && !var1.m$0(false)
         && var1.dying <= 0.0F
         && var1.hurt <= 0.01F;
      int var5 = var4 && var3 > 0.99F && var1.move < 0.02F
         ? ModelHelper15.m$5(var1.still, 3.5F, 9.0F, f.length, 67, this.t)
         : -1;
      if (var5 < 0) {
         var2.calm = 0.0F;
         return 0.0F;
      } else if (this.t[0] >= f[var5].length) {
         return 0.0F;
      } else {
         DancingBananaSkinModel.ClipData var6 = f[var5];
         float var7 = ModelHelper15.m$9(Math.min(this.t[0], var2.calm) / 0.45F)
            * ModelHelper15.m$9((var6.length - this.t[0]) / 0.45F);
         this.k(var6.clip == 0 ? this.Q : (var6.clip == 1 ? this.L : this.z), var6.from + this.t[0], var7);
         return var7;
      }
   }

   private void k(ModelHelper5 var1, float var2, float var3) {
      if (!(var3 <= 0.001F) && this.q < this.V.length) {
         this.V[this.q] = var1;
         this.h[this.q] = var2;
         this.n[this.q] = var3;
         this.q++;
      }
   }

   private void k(NoBone var1) {
      for (int var3 = 0; var3 < this.q; var3++) {
         this.k(this.V[var3], var1, this.h[var3], this.n[var3]);
      }

      this.q = 0;
   }

   private void k(ModelHelper5 var1, NoBone var2, float var3, float var4) {
      float[] var6 = this.m;

      for (int var7 = 0; var7 < var2.m$1(); var7++) {
         if (var1.m$2(var7)) {
            var1.m$3(var7, var3, false, var6);
            var2.m$c(var7, k(var6[0]) * var4, k(var6[1]) * var4, k(var6[2]) * var4);
            var2.m$9(var7, var6[3] * var4, var6[4] * var4, var6[5] * var4);
         }
      }
   }

   private static float k(float var0) {
      return var0 - 360 * Math.round(var0 / 360.0F);
   }

   private void k(NoBone var1, ModelHelper8 var2, float var3) {
      float var5 = ModelHelper15.m$0(var2.time, 3.4F, 67);
      float var6 = Math.max(Math.max(var5, var2.sleep), Math.max(var2.dying > 0.0F ? 1.0F : 0.0F, 0.75F * var2.hurt));
      float var7 = 1.0F - 0.88F * var6;
      float var8 = 0.22F * var3 - 0.16F * var2.hurt - 0.08F * var5;
      int var9 = 0;

      while (var9 < 2) {
         var1.scale(this.A[var9], 1.0F, var7, 1.0F);
         var1.m$9(this.y[var9], 0.0F, var8, 0.0F);
         var9++;
         if (false) {
            break;
         }
      }
   }

   private void X(NoBone var1, ModelHelper8 var2, float var3) {
      float var4 = var2.time;
      float var5 = var2.memory.m$1(this, 0, var3, var4, 3.2F, 0.3F);
      float var6 = Math.max(-2.5F, Math.min(2.5F, var5 - var3));
      float var7 = var2.memory.m$1(this, 1, var2.turn, var4, 2.6F, 0.35F);
      float var8 = var2.memory.m$1(this, 2, -var2.turn * 4.0F, var4, 2.5F, 0.45F);
      float var9 = var6 * 9.0F + ModelHelper2.m$9(var2) * 10.0F * (0.4F + 0.6F * var2.impact);
      var1.m$c(this.s[0], 0.0F, 0.0F, -var9 - var7 * 10.0F);
      var1.m$c(this.s[1], 0.0F, 0.0F, var9 * 0.6F - var7 * 10.0F);
      var1.m$c(this.s[2], 0.0F, 0.0F, var9 * 0.5F - var7 * 6.0F);
      var1.m$c(this.F, 0.0F, 0.0F, var8 * (1.0F - var2.swim) * (1.0F - var2.fly));
   }

   private record ClipData(int clip, float from, float length) {
   }

   private static final class NestedLA {
      float last = Float.NaN;
      boolean showing;
      float lastShow;
      int first = -1;
      float calm;
      ModelHelper5 clip;
      boolean tailOfShowOff;
      float at;
      float weight;

      void clear() {
         this.clip = null;
         this.weight = 0.0F;
         this.showing = false;
         this.tailOfShowOff = false;
         this.calm = 0.0F;
      }
   }
}
