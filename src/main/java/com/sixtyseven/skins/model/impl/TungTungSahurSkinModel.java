package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.MissingModelAsset;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.NoBone;

public final class TungTungSahurSkinModel extends ModelHelper16 {
   private static final int s = 1;
   private static final String K = "/assets/sixtyseven/models/skins/tung_tung_sahur.s67";
   private final ModelHelper2 q = new ModelHelper2();
   private final ModelHelper2.NestedLC A = new ModelHelper2.NestedLC();
   private boolean E;
   private int F;
   private int o;
   private final int[] Z = new int[2];
   private final int[] m = new int[2];
   private final int[] f = new int[2];
   private final int[] n = new int[2];
   private static final int x = 0;
   private static final int w = 1;
   private static final int t = 2;
   private static final int u = 6;
   private static final float I = 8.0F;
   private static final float h = 0.55F;
   private final TungTungSahurSkinModel.NestedLA D = new TungTungSahurSkinModel.NestedLA();
   private final float[] L = new float[1];

   public TungTungSahurSkinModel() {
      super(
         "tung_tung_sahur",
         "Tung Tung Tung Sahur",
         ModelHelper16.EnumLA.BRAINROT,
         "The wooden sahur log with his bat, knocking \"tung tung tung\" to wake everyone for sahur."
      );
      ModelHelper2.NestedLE var1 = this.q.style;
      var1.stride = 3.4F;
      var1.lift = 1.1F;
      var1.bob = 0.35F;
      var1.bounce = 0.6F;
      var1.sway = 0.55F;
      var1.roll = 7.0F;
      var1.twist = 1.5F;
      var1.lean = 1.0F;
      var1.armSwing = 14.0F;
      var1.armOut = 5.0F;
      var1.elbow = 6.0F;
      var1.elbowSwing = 6.0F;
      var1.steady = 0.0F;
      var1.heelToe = 8.0F;
      var1.runStride = 5.6F;
      var1.runLift = 1.8F;
      var1.runBob = 0.55F;
      var1.runLean = 14.0F;
      var1.runArmSwing = 30.0F;
      var1.runElbow = 40.0F;
      var1.runTwist = 3.0F;
      var1.crouchDrop = 2.4F;
      var1.crouchLean = 14.0F;
      var1.crouchKneeOut = 14.0F;
      var1.tuck = 0.55F;
      var1.flail = 0.6F;
      var1.squash = 2.6F;
      var1.breath = 0.6F;
      var1.weightShift = 0.8F;
   }

   @Override
   public int m$4() {
      return 1024;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/tung_tung_sahur.s67");
   }

   private void k(NoBone var1) {
      if (!this.E) {
         ModelHelper2 var3 = this.q;
         this.F = var3.hips = var1.m$2("hips");
         this.o = var3.chest = var1.m$2("log");
         String[] var4 = new String[]{"R", "L"};
         int var5 = 0;

         while (true) {
            if (var5 >= 2) {
               this.E = true;
               break;
            }

            this.Z[var5] = var3.arm[var5] = var1.m$2("arm" + var4[var5]);
            var3.fore[var5] = var1.m$2("fore" + var4[var5]);
            this.m[var5] = var3.hand[var5] = var1.m$2("hand" + var4[var5]);
            var3.thigh[var5] = var1.m$2("thigh" + var4[var5]);
            var3.shin[var5] = var1.m$2("shin" + var4[var5]);
            var3.foot[var5] = var1.m$2("foot" + var4[var5]);
            this.f[var5] = var1.m$2("eye" + var4[var5]);
            this.n[var5] = var1.m$2("brow" + var4[var5]);
            if (false) {
               break;
            }

            var5++;
         }
      }
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (!var2.firstPerson) {
         this.k(var1);
         ModelHelper2 var3 = this.q;
         ModelHelper2.NestedLC var4 = this.A;
         TungTungSahurSkinModel.NestedLA var5 = this.D;
         var5.clear();
         var3.m$d(var1);
         if (var2.emote) {
            var3.m$j(var2, var4);
            var4.look = 0.0F;
            var3.m$k(var1, var2, var4);
            this.k(var1, var2, var5);
         } else {
            var4.clear();
            var3.m$6(var2, var4);
            float var6 = var2.sprint * (1.0F - var2.crouch) * (1.0F - var2.airborne);
            this.X(var2, var4, var5);
            this.X(var2, var4, var5, var6);
            this.l(var2, var4, var5);
            var3.m$8(var2, var4);
            this.a(var2, var4, var5);
            float var7 = k(var2.m$h(0), -70.0F, 70.0F);
            float var8 = k(var2.m$g(0), -60.0F, 60.0F);
            var4.look = 0.0F;
            var4.chestY += var7 * 0.22F;
            var4.chestX += var8 * 0.08F;
            var5.lookX -= var7 / 70.0F;
            var5.lookY += var8 / 60.0F;
            var3.m$g(var4);
            var3.m$h(var2, var4);
            this.b(var2, var4, var5);
            var3.m$7(var2, var4);
            this.k(var2, var4, var5);
            var3.m$k(var1, var2, var4);
            this.k(var1, var2, var5);
         }
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, TungTungSahurSkinModel.NestedLA var3) {
      float var5 = ModelHelper2.m$3(var1.move / ModelHelper2.m$c(0.8F, 0.24F, var1.crouch));
      float var6 = var5 * (1.0F - var1.airborne) * (1.0F - var1.sprint);
      if (!(var6 <= 0.001F)) {
         float var7 = var1.phase();
         float var8 = (float)Math.sin(var7);
         var2.chestZ += 8.0F * var8 * var6;
         var2.hipRoll -= 3.0F * var8 * var6;
         var2.chestX += 1.5F * var6;
         int var9 = 0;

         while (var9 < 2) {
            ModelHelper2.NestedLA var10 = var2.arms[var9];
            var10.elbow = ModelHelper2.m$c(var10.elbow, 4.0F, var6);
            var9++;
            if (false) {
               break;
            }
         }

         ModelHelper2.NestedLA var11 = var2.arms[0];
         float var12 = var6 * k(var1);
         var11.x = ModelHelper2.m$c(var11.x, 6.0F + 5.0F * (float)Math.cos(var7), var12);
         var11.elbow = ModelHelper2.m$c(var11.elbow, 10.0F, var12);
         var3.batX += 3.0F * var8 * var12;
      }
   }

   private static void k(
      ModelHelper2.NestedLA var0, TungTungSahurSkinModel.NestedLA var1, float var2, float var3, float var4, float var5
   ) {
      var0.x = ModelHelper2.m$c(var0.x, 0.0F, var5);
      var0.out = ModelHelper2.m$c(var0.out, var2, var5);
      var0.elbow = ModelHelper2.m$c(var0.elbow, var3, var5);
      var0.twist = ModelHelper2.m$c(var0.twist, 0.0F, var5);
      var1.batX += var4 * var5;
   }

   private static float k(ModelHelper8 var0) {
      return !var0.rightBusy && !var0.m$0(true) ? 1.0F : 0.0F;
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, TungTungSahurSkinModel.NestedLA var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var5 = var1.phase();
         k(var2.arms[0], var3, 125.0F + 6.0F * (float)Math.sin(var5 * 2.0F), 22.0F, -48.0F, var4 * k(var1));
         ModelHelper2.NestedLA var6 = var2.arms[1];
         float var7 = (float)Math.cos(var5);
         var6.x = ModelHelper2.m$c(var6.x, 12.0F - 26.0F * var7, var4);
         var6.out = ModelHelper2.m$c(var6.out, 16.0F, var4);
         var6.elbow = ModelHelper2.m$c(var6.elbow, 18.0F, var4);
         var2.chestZ = var2.chestZ + 4.0F * (float)Math.sin(var5) * var4;
         var3.brow -= 0.9F * var4;
         var3.wide += 0.4F * var4;
      }
   }

   private void l(ModelHelper8 var1, ModelHelper2.NestedLC var2, TungTungSahurSkinModel.NestedLA var3) {
      float var4 = var1.crouch * (1.0F - var1.airborne);
      if (!(var4 <= 0.001F)) {
         float var5 = var4 * k(var1);
         ModelHelper2.NestedLA var6 = var2.arms[0];
         var6.x = ModelHelper2.m$c(var6.x, 42.0F, var5);
         var6.elbow = ModelHelper2.m$c(var6.elbow, 62.0F, var5);
         var6.out = ModelHelper2.m$c(var6.out, 18.0F, var5);
         var3.batX += 18.0F * var5;
         ModelHelper2.NestedLA var7 = var2.arms[1];
         var7.x = ModelHelper2.m$c(var7.x, 28.0F, var4);
         var7.out = ModelHelper2.m$c(var7.out, 14.0F, var4);
         var7.elbow = ModelHelper2.m$c(var7.elbow, 30.0F, var4);
         var3.lookX = var3.lookX + (float)Math.sin(var1.time * 1.4F) * 0.7F * var4;
         var3.brow -= 0.7F * var4;
         var3.squint += 0.3F * var4;
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, TungTungSahurSkinModel.NestedLA var3) {
      float var4 = var1.airborne * (1.0F - var1.swim) * (1.0F - var1.fly);
      if (!(var4 <= 0.001F)) {
         var3.wide += 0.5F * var4;
         var3.brow += 0.6F * var4;
         float var5 = ModelHelper15.m$9((var1.air - 0.6F) / 0.4F) * ModelHelper2.m$3(-var1.verticalSpeed / 0.4F) * var4;
         float var6 = var4 * (1.0F - var5);
         ModelHelper2.NestedLA var7 = var2.arms[0];
         ModelHelper2.NestedLA var8 = var2.arms[1];
         float var9 = var6 * k(var1);
         var7.x = ModelHelper2.m$c(var7.x, 12.0F, var9);
         var7.out = ModelHelper2.m$c(var7.out, 9.0F, var9);
         var7.elbow = ModelHelper2.m$c(var7.elbow, 8.0F, var9);
         var8.x = ModelHelper2.m$c(var8.x, 6.0F, var6);
         var8.out = ModelHelper2.m$c(var8.out, 22.0F, var6);
         var8.elbow = ModelHelper2.m$c(var8.elbow, 6.0F, var6);
         if (var5 > 0.001F) {
            var3.wide += var5;
            var3.brow += var5;
            float var10 = (float)Math.sin(var1.time * 13.0F);
            k(var2.arms[0], var3, 150.0F + 8.0F * var10, 8.0F, -55.0F, var5 * k(var1));
            ModelHelper2.NestedLA var11 = var2.arms[1];
            var11.x = ModelHelper2.m$c(var11.x, 0.0F, var5);
            var11.out = ModelHelper2.m$c(var11.out, 150.0F - 8.0F * var10, var5);
            var11.elbow = ModelHelper2.m$c(var11.elbow, 8.0F, var5);
         }
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, TungTungSahurSkinModel.NestedLA var3) {
      if (!(var1.attack <= 0.0F) && var1.attackRight && !(k(var1) <= 0.0F)) {
         float var4 = Math.min(1.0F, var1.attack * 1.1F);
         float var5 = ModelHelper15.m$9(var4 / 0.3F);
         float var6 = ModelHelper15.m$9((var4 - 0.3F) / 0.22F);
         float var7 = ModelHelper15.m$9((var4 - 0.72F) / 0.28F);
         float var8 = var5 * (1.0F - var7);
         ModelHelper2.NestedLA var9 = var2.arms[0];
         var9.vanilla = 0.0F;
         var9.x = ModelHelper2.m$c(var9.x, ModelHelper2.m$c(0.0F, 85.0F, var6), var8);
         var9.out = ModelHelper2.m$c(var9.out, ModelHelper2.m$c(145.0F, 10.0F, var6), var8);
         var9.elbow = ModelHelper2.m$c(var9.elbow, ModelHelper2.m$c(15.0F, 10.0F, var6), var8);
         var9.twist = ModelHelper2.m$c(var9.twist, 0.0F, var8);
         var3.batX = var3.batX + ModelHelper2.m$c(-55.0F, -45.0F, var6) * var8;
         var2.chestX += (5.0F * var5 * (1.0F - var6) - 13.0F * var6) * (1.0F - var7);
         var2.hipY -= 0.5F * var6 * (1.0F - var7);
         var3.thud = var3.thud + ModelHelper15.m$2((var4 - 0.46F) / 0.36F);
         var3.brow -= 0.9F * var8;
      }
   }

   private void a(ModelHelper8 var1, ModelHelper2.NestedLC var2, TungTungSahurSkinModel.NestedLA var3) {
      if (var1.showOff > 0.0F) {
         this.X_void(var1, var2, var3, var1.showOffTime % 8.0F, var1.showOff);
      } else {
         float var5 = (1.0F - var1.airborne)
            * (1.0F - var1.crouch)
            * (1.0F - var1.swim)
            * (1.0F - var1.ride)
            * (1.0F - var1.sleep)
            * (1.0F - var1.fly);
         float var6 = var1.idle * var5 * (var1.dying > 0.0F ? 0 : 1);
         if (!(var6 <= 0.001F)) {
            float var7 = k(var1);
            int var8 = ModelHelper15.m$5(var1.still, 3.0F, 7.0F, 4, 67, this.L);
            float var9 = this.L[0];
            float var10 = 0.0F;
            if (var7 <= 0.0F && (var8 == 0 || var8 == 1)) {
               var8 += 2;
            }

            switch (var8) {
               case 0:
                  var10 = this.k(var1, var2, var3, var9, X(var9, 0.0F, 2.7F) * var6);
                  break;
               case 1:
                  var10 = this.l(var1, var2, var3, var9, X(var9, 0.0F, 4.4F) * var6);
                  break;
               case 2:
                  var10 = this.b(var1, var2, var3, var9, X(var9, 0.0F, 3.6F) * var6);
                  break;
               case 3:
                  var10 = this.X(var1, var2, var3, var9, X(var9, 0.0F, 3.2F) * var6);
            }

            this.k(var1, var2, var3, var6 * (1.0F - var10) * var7);
         }
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, TungTungSahurSkinModel.NestedLA var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var5 = ModelHelper15.m$8(var1.time, 2.6F);
         float var6 = ModelHelper15.m$9(var5 / 0.38F) * (1.0F - ModelHelper15.m$9((var5 - 0.42F) / 0.1F));
         ModelHelper2.NestedLA var7 = var2.arms[0];
         var7.x += 6.0F * var6 * var4;
         var7.elbow += 9.0F * var6 * var4;
         var3.thud = var3.thud + ModelHelper15.m$7(var5, 0.5F, 0.25F) * 0.45F * var4;
         var3.batX -= 5.5F * var4;
      }
   }

   private float k(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, TungTungSahurSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (var5 <= 0.001F) {
         return 0.0F;
      } else {
         float var6 = Math.max(0.0F, var4 - 0.35F) / 0.55F;
         int var7 = (int)var6;
         float var8 = var6 - var7;
         float var9 = var7 < 3
            ? (var8 < 0.62F ? ModelHelper15.m$9(var8 / 0.62F) : 1.0F - ModelHelper15.m$9((var8 - 0.62F) / 0.1F))
            : 0.0F;
         float var10 = var7 < 3 ? ModelHelper15.m$7(var8, 0.7F, 0.3F) : 0.0F;
         float var11 = ModelHelper15.m$9(var4 / 0.35F) * var5;
         ModelHelper2.NestedLA var12 = var2.arms[0];
         var12.x = ModelHelper2.m$c(var12.x, 4.0F + 34.0F * var9, var11);
         var12.elbow = ModelHelper2.m$c(var12.elbow, 8.0F + 36.0F * var9, var11);
         var12.out = ModelHelper2.m$c(var12.out, 7.0F, var11);
         var3.batX += -7.0F * (1.0F - var9) * var11;
         var2.chestX += (3.0F * var9 - 5.0F * var10) * var11;
         var2.chestZ += 2.5F * var10 * var11;
         var2.hipY -= 0.45F * var10 * var11;
         var3.thud += var10 * var5;
         var3.brow -= 0.5F * var11;
         var3.lookY -= 0.35F * var11;
         return var5;
      }
   }

   private float l(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, TungTungSahurSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (var5 <= 0.001F) {
         return 0.0F;
      } else {
         float var6 = Math.max(0.0F, (float)Math.sin((var4 - 1.2F) * Math.PI * 2.0 / 0.8F))
            * ModelHelper15.m$b(var4, 1.2F, 3.4F, 0.1F, 0.1F);
         ModelHelper2.NestedLA var7 = var2.arms[0];
         var7.x = ModelHelper2.m$c(var7.x, 35.0F + 3.0F * var6, var5);
         var7.out = ModelHelper2.m$c(var7.out, 30.0F, var5);
         var7.elbow = ModelHelper2.m$c(var7.elbow, 95.0F - 6.0F * var6, var5);
         var7.twist = ModelHelper2.m$c(var7.twist, 0.0F, var5);
         var3.batX += (52.0F - 12.0F * var6) * var5;
         var3.batZ += 32.0F * var5;
         var2.chestZ -= 3.0F * var5;
         var3.lookX = var3.lookX + 0.6F * ModelHelper15.m$b(var4, 0.7F, 2.2F, 0.2F, 0.2F) * var5;
         var3.squint += 0.3F * var5;
         return var5;
      }
   }

   private float b(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, TungTungSahurSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (var5 <= 0.001F) {
         return 0.0F;
      } else {
         float var6 = ModelHelper15.m$9(var4 / 1.4F);
         var2.chestX -= 6.0F * var6 * var5;
         var2.chestZ += 5.0F * var6 * var5;
         var2.breath *= 1.0F - var5;
         var3.wide += 0.9F * var5;
         var3.brow -= 1.0F * var5;
         var3.stare = Math.max(var3.stare, var5);
         var3.lookX *= 1.0F - var5;
         var3.lookY *= 1.0F - var5;
         return var5;
      }
   }

   private float X(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, TungTungSahurSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (var5 <= 0.001F) {
         return 0.0F;
      } else {
         float var6 = ModelHelper15.m$9((var4 - 0.15F) / 0.4F)
            - 2.0F * ModelHelper15.m$9((var4 - 1.35F) / 0.4F)
            + ModelHelper15.m$9((var4 - 2.45F) / 0.4F);
         float var7 = ModelHelper15.m$9(var4 / 0.25F)
            - 2.0F * ModelHelper15.m$9((var4 - 1.2F) / 0.25F)
            + ModelHelper15.m$9((var4 - 2.3F) / 0.25F);
         var2.chestY += 24.0F * var6 * var5;
         var3.lookX -= 0.9F * var7 * var5;
         return var5 * 0.5F;
      }
   }

   private void X_void(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, TungTungSahurSkinModel.NestedLA var3, float var4, float var5
   ) {
      this.k(var1, var2, var3, var4, ModelHelper15.m$b(var4, 0.0F, 2.75F, 0.3F, 0.3F) * var5);
      this.k_void(var1, var2, var3, var4 - 2.5F, ModelHelper15.m$b(var4, 2.5F, 5.7F, 0.3F, 0.5F) * var5);
      this.b(var1, var2, var3, var4 - 5.4F, ModelHelper15.m$b(var4, 5.4F, 8.0F, 0.4F, 0.4F) * var5);
   }

   private void k_void(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, TungTungSahurSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         float var7 = ModelHelper15.m$9(var4 / 0.25F) * var5;
         float var8 = (float)Math.sin(var4 * 30.0F) * ModelHelper15.m$b(var4, 0.3F, 2.2F, 0.1F, 0.4F);
         k(var2.arms[0], var3, 135.0F + 5.0F * var8, 10.0F, -45.0F, var7);
         ModelHelper2.NestedLA var9 = var2.arms[1];
         var9.x = ModelHelper2.m$c(var9.x, 8.0F, var7);
         var9.out = ModelHelper2.m$c(var9.out, 128.0F - 4.0F * var8, var7);
         var9.elbow = ModelHelper2.m$c(var9.elbow, 14.0F, var7);
         var2.chestX += 7.0F * var7;
         var2.hipY += 0.7F * var7;
         int var10 = 0;

         while (true) {
            if (var10 >= 2) {
               var3.wide += 1.2F * var7;
               var3.brow += 1.0F * var7;
               break;
            }

            var2.legs[var10].footPitch -= 22.0F * var7;
            var2.legs[var10].up += 0.7F * var7;
            if (false) {
               break;
            }

            var10++;
         }
      }
   }

   private void k(NoBone var1, ModelHelper8 var2, TungTungSahurSkinModel.NestedLA var3) {
      float var5 = var2.time;
      float var6 = var2.memory.m$1(this, 2, -var2.turn * 6.0F, var5, 2.2F, 0.45F);
      var1.m$c(this.o, 0.0F, 0.0F, var6 * (1.0F - var2.swim));
      float var7 = var2.memory.m$1(this, 6, var3.thud, var5, 7.0F, 0.35F);
      var1.m$9(this.o, 0.0F, -0.15F * var7, 0.0F);
      var1.m$c(this.m[0], var3.batX, 0.0F, var3.batZ);
      boolean var4 = false;
      float var8 = ModelHelper15.m$0(var5, 3.8F, 67) * (1.0F - var3.stare);
      float var9 = Math.max(var8, Math.max(var2.sleep, var2.dying > 0.0F ? 1.0F : 0.0F));
      var9 = Math.max(var9, Math.max(var3.squint * 0.5F, var2.hurt * 0.8F));
      float var10 = (1.0F - 0.9F * var9) * (1.0F + 0.12F * Math.min(1.0F, var3.wide));
      float var11 = var2.memory
         .m$1(
            this,
            0,
            k(var3.lookX + 0.35F * ModelHelper15.m$6(var5, 4.4F, 67) * (1.0F - var3.stare), -1.0F, 1.0F),
            var5,
            5.0F,
            0.75F
         );
      float var12 = var2.memory.m$1(this, 1, k(var3.lookY, -1.0F, 1.0F), var5, 5.0F, 0.75F);
      float var13 = 1.0F + 0.06F * Math.min(1.0F, var3.wide);
      int var14 = 0;

      while (var14 < 2) {
         var1.scale(this.f[var14], var13, var10, var13);
         var1.m$9(this.f[var14], 0.0F, -0.3F * var9, 0.0F);
         var1.m$c(this.f[var14], var12 * 22.0F, -var11 * 28.0F, 0.0F);
         float var15 = k(var3.brow + 0.5F * var2.hurt, -1.0F, 1.0F);
         var1.m$9(this.n[var14], 0.0F, 0.35F * var15, 0.0F);
         var1.m$c(this.n[var14], 0.0F, 0.0F, (var14 == 0 ? 1 : -1) * Math.min(0.0F, var15) * 12.0F);
         var14++;
         if (var4) {
            break;
         }
      }
   }

   private static float X(float var0, float var1, float var2) {
      return ModelHelper15.m$b(var0, var1, var2, 0.3F, 0.35F);
   }

   private static float k(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   @Override
   public long groups(ModelHelper8 var1) {
      boolean var2 = var1.rightBusy || var1.firstPerson || var1.emote || var1.swim > 0.5F || var1.sleep > 0.5F;
      return var2 ? -3L : -1L;
   }

   @Override
   public int m$1(boolean var1) {
      NoBone var2 = this.m$f();
      this.k(var2);
      return this.Z[var1 ? 0 : 1];
   }

   private static final class NestedLA {
      float wide;
      float squint;
      float lookX;
      float lookY;
      float brow;
      float batX;
      float batZ;
      float thud;
      float stare;

      void clear() {
         this.wide = this.squint = this.lookX = this.lookY = this.brow = 0.0F;
         this.batX = this.batZ = this.thud = this.stare = 0.0F;
      }
   }
}
