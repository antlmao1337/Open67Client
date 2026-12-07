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

public final class CharizardSkinModel extends ModelHelper16 {
   private static final int E = 0;
   private static final float Z = 9.5F;
   private static final float[][] C = new float[][]{
      {0.0F, 20.0F, -8.0F}, {0.0F, 30.0F, 10.0F}, {0.0F, 25.0F, 5.0F}, {0.0F, 15.0F, 5.0F}
   };
   private static final float w = 27.0F;
   private Map<String, ModelHelper5> Q = Map.of();
   private ModelHelper5 L;
   private boolean z;
   private int F;
   private int s;
   private int u;
   private final int[] A = new int[3];
   private int y;
   private int K;
   private final int[] I = new int[3];
   private final int[] x = new int[4];
   private final int[][] D = new int[2][4];
   private final int[][] o = new int[2][3];
   private final int[][] f = new int[2][6];
   private final int[] t = new int[2];
   private final ModelHelper2 V = new ModelHelper2();
   private final ModelHelper2.NestedLC h = new ModelHelper2.NestedLC();
   private final ModelHelper2.NestedLC n = new ModelHelper2.NestedLC();
   private final float[] q = new float[1];
   private final CharizardSkinModel.NestedLA m = new CharizardSkinModel.NestedLA();

   public CharizardSkinModel() {
      super(
         "charizard",
         "Charizard",
         ModelHelper16.EnumLA.CHARACTERS,
         "The fire dragon Pokémon. Its tail sways, its wings beat when it jumps, and it really flies on an elytra."
      );
      ModelHelper2.NestedLE var1 = this.V.style;
      var1.pelvisTuck = 0.0F;
      var1.stride = 5.2F;
      var1.lift = 1.7F;
      var1.bob = 0.55F;
      var1.bounce = 0.25F;
      var1.sway = 0.55F;
      var1.roll = 5.0F;
      var1.twist = 7.0F;
      var1.lean = 5.0F;
      var1.armSwing = 12.0F;
      var1.armOut = 24.0F;
      var1.elbow = 62.0F;
      var1.elbowSwing = 12.0F;
      var1.steady = 0.85F;
      var1.heelToe = 12.0F;
      var1.stance = 0.4F;
      var1.runStride = 7.8F;
      var1.runLift = 3.0F;
      var1.runBob = 1.0F;
      var1.runLean = 16.0F;
      var1.runArmSwing = 26.0F;
      var1.runElbow = 84.0F;
      var1.runTwist = 6.0F;
      var1.crouchDrop = 2.3F;
      var1.crouchLean = 24.0F;
      var1.crouchKneeOut = 6.0F;
      var1.tuck = 0.8F;
      var1.flail = 0.25F;
      var1.squash = 2.4F;
      var1.breath = 1.3F;
   }

   @Override
   public int m$4() {
      return 1024;
   }

   @Override
   public float m$b() {
      return 0.86F;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      this.Q = MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/charizard.s67");
      this.L = this.Q.get("Flying");
   }

   @Override
   public int m$1(boolean var1) {
      this.k(this.m$f());
      return this.t[var1 ? 0 : 1];
   }

   private void k(NoBone var1) {
      if (!this.z) {
         this.F = var1.m$2("ROOT");
         this.s = var1.m$2("Belly");
         this.u = var1.m$2("chest");
         this.A[0] = var1.m$2("Neck1");
         this.A[1] = var1.m$2("Neck2");
         this.A[2] = var1.m$2("Neck3");
         this.y = var1.m$2("Head");
         this.K = var1.m$2("JAW");
         this.I[0] = var1.m$2("TONG1");
         this.I[1] = var1.m$2("TONG2");
         this.I[2] = var1.m$2("TONG3");
         this.x[0] = var1.m$2("Ta1");
         this.x[1] = var1.m$2("TA2");
         this.x[2] = var1.m$2("TA3");
         this.x[3] = var1.m$2("TA4");
         int var3 = 0;

         label45:
         while (var3 < 2) {
            String var4 = var3 == 0 ? ".R" : ".L";
            this.D[var3][0] = var1.m$2("Wing1" + var4);
            this.D[var3][1] = var1.m$2("Wing2" + var4);
            this.D[var3][2] = var1.m$2("Wing3" + var4);
            this.D[var3][3] = var1.m$2("Wing4" + var4);
            this.o[var3][0] = var1.m$2("WC1" + var4);
            this.o[var3][1] = var1.m$2("WB1" + var4);
            this.o[var3][2] = var1.m$2("Wing5" + var4);
            String[] var5 = new String[]{"FL1", "FM1", "FR1", "FL2", "FM2", "FR2"};
            int var6 = 0;

            while (true) {
               if (var6 < var5.length) {
                  this.f[var3][var6] = var1.m$2(var5[var6] + var4);
                  var6++;
                  if (true) {
                     continue;
                  }
               }

               this.t[var3] = var1.m$2("arm" + var4);
               var3++;
               if (false) {
                  break label45;
               }
               break;
            }
         }

         ModelHelper2 var7 = this.V;
         var7.hips = this.s;
         var7.chest = this.u;
         int var8 = 0;

         while (var8 < 2) {
            String var9 = var8 == 0 ? ".R" : ".L";
            var7.thigh[var8] = var1.m$2("thigh" + var9);
            var7.shin[var8] = var1.m$2("Leg" + var9);
            var7.foot[var8] = var1.m$2("Foot" + var9);
            var7.arm[var8] = this.t[var8];
            var7.fore[var8] = var1.m$2("forarm" + var9);
            var7.hand[var8] = var1.m$2("HAND" + var9);
            var8++;
            if (false) {
               break;
            }
         }

         this.z = true;
      }
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (!var2.firstPerson) {
         this.k(var1);
         ModelHelper2 var3 = this.V;
         ModelHelper2.NestedLC var4 = this.h;
         CharizardSkinModel.NestedLA var5 = this.m;
         var5.clear();
         var3.m$d(var1);
         if (var2.emote) {
            var3.m$j(var2, var4);
            var4.look = 0.0F;
            var3.m$k(var1, var2, var4);
            var5.open = 0.35F;
            var5.tailSwing = 14.0F * (float)Math.sin(var2.time * 5.5F);
            var5.mouth = 0.3F + 0.3F * Math.max(0.0F, (float)Math.sin(var2.time * 7.0F));
            this.k(var1, var2, var4, var5, 0.0F);
         } else {
            var4.clear();
            var3.m$6(var2, var4);
            this.k(var2, var4, var5);
            var3.m$8(var2, var4);
            this.b(var2, var4, var5);
            float var6 = this.k_float(var2, var4, var5);
            var3.m$g(var4);
            var3.m$i(var2, var4);
            var3.ride(var2, var4);
            var3.swim(var2, var4);
            var3.m$f(var2, var4);
            var3.m$4(var2, var4);
            this.X(var2, var4, var5);
            var3.m$7(var2, var4);
            this.l(var2, var4, var5);
            float var7 = Math.max(var2.fly * (1.0F - var2.swim), var6);
            if (var7 > 0.001F) {
               var4.m$1(this.n.clear(), var7);
            }

            var3.m$k(var1, var2, var4);
            this.k(var1, var2, var4, var5, var7);
         }
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, CharizardSkinModel.NestedLA var3) {
      float var4 = ModelHelper2.m$3(var1.move / ModelHelper2.m$c(0.8F, 0.24F, var1.crouch)) * (1.0F - var1.airborne);
      float var5 = var1.sprint * (1.0F - var1.crouch) * (1.0F - var1.airborne);
      float var6 = var4 * (1.0F - var5);
      float var7 = var1.phase();
      float var8 = (float)Math.sin(var7);
      var2.hipPitch -= 4.0F * var6 + 18.0F * var5;
      var2.chestX += 2.0F * var6 + 5.0F * var5;
      var3.tailUp += 6.0F * var6 + 16.0F * var5;
      var3.tailSwing += -var8 * (9.0F * var6 + 6.0F * var5);
      float var9 = (float)Math.cos(2.0F * var7);
      var3.neckX += -2.5F * var9 * var4 - 10.0F * var5;
      var3.headX += 1.5F * var9 * var4;
      var3.open = ModelHelper2.m$c(var3.open, 0.08F, var6);
      var3.open = ModelHelper2.m$c(var3.open, 0.42F, var5);
      var3.raise += 10.0F * var5;
      var3.beat = Math.max(var3.beat, 0.28F * var5);
      var3.beatPhase = var7 * 2.0F;
      var3.mouth = Math.max(var3.mouth, 0.25F * var5);
      float var10 = var1.crouch;
      if (var10 > 0.0F) {
         var2.hipPitch -= 9.0F * var10;
         var3.neckX -= 22.0F * var10;
         var3.tailUp -= 10.0F * var10;
         var3.open *= 1.0F - 0.8F * var10;
         var3.sweep += 10.0F * var10;
         var3.claws -= 0.4F * var10;
         var3.mouth *= 1.0F - var10;
      }

      float var11 = var1.airborne;
      if (var11 > 0.001F) {
         float var12 = ModelHelper2.m$3(var1.verticalSpeed / 0.25F);
         float var13 = ModelHelper2.m$3(-var1.verticalSpeed / 0.35F);
         float var14 = ModelHelper15.m$b(var1.air, 0.0F, 0.45F, 0.05F, 0.25F);
         var3.open = ModelHelper2.m$c(var3.open, 0.75F + 0.25F * var13, var11);
         var3.beat = Math.max(var3.beat, var14);
         if (var14 > 0.0F) {
            var3.beatPhase = ModelHelper2.m$c(0.4F, (float) Math.PI, ModelHelper2.m$3(var1.air / 0.3F));
         }

         float var15 = ModelHelper15.m$9((var1.air - 0.6F) / 0.5F) * var13 * var11;
         if (var15 > 0.0F) {
            var3.beat = Math.max(var3.beat, 0.45F * var15);
            var3.beatPhase = var1.time * 6.0F;
            var3.raise -= 8.0F * var15;
         }

         var3.raise += 14.0F * var12 * var11;
         var3.tailUp += (10.0F * var13 - 6.0F * var12) * var11;
         var3.headX -= 6.0F * var13 * var11;
         var3.mouth = Math.max(var3.mouth, 0.35F * var15);
      }

      float var16 = ModelHelper2.m$9(var1) * (0.35F + 0.65F * var1.impact);
      if (var16 > 0.0F) {
         var3.tailUp -= 12.0F * var16;
         var3.open = Math.max(var3.open, 0.55F * var16);
         var3.neckX -= 6.0F * var16;
      }

      var3.tailSwing = var3.tailSwing - var1.turn * 22.0F;
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, CharizardSkinModel.NestedLA var3) {
      float var5 = var1.time;
      float var6 = ModelHelper2.m$3(var1.move / 0.8F);
      float var7 = (1.0F - Math.min(1.0F, var6 * 3.0F)) * (1.0F - var1.airborne);
      var3.tailSwing = var3.tailSwing
         + var7 * (11.0F * (float)Math.sin(var5 * 0.9F) + 4.0F * (float)Math.sin(var5 * 2.3F + 1.0F));
      var3.tailUp = var3.tailUp + var7 * (4.0F + 3.0F * (float)Math.sin(var5 * 0.7F + 0.5F));
      var3.open = var3.open + var7 * 0.06F * (0.5F + 0.5F * (float)Math.sin(var5 * 1.55F));
      var3.mouth = var3.mouth + var7 * 0.06F * (0.5F + 0.5F * (float)Math.sin(var5 * 1.55F - 0.6F));
      float var8 = var1.idle * var7 * (1.0F - var1.crouch) * (var1.showOff > 0.0F ? 0 : 1);
      if (!(var8 <= 0.001F)) {
         int var9 = ModelHelper15.m$5(var1.still, 3.2F, 6.5F, 4, 4011, this.q);
         float var10 = this.q[0];
         switch (var9) {
            case 0:
               this.b(var2, var3, var10, var8);
               break;
            case 1:
               this.k(var2, var3, var10, var8, 0.6F);
               break;
            case 2:
               this.X(var2, var3, var10, var8);
               break;
            case 3:
               this.k(var2, var3, var10, var8);
         }
      }
   }

   private void b(ModelHelper2.NestedLC var1, CharizardSkinModel.NestedLA var2, float var3, float var4) {
      float var5 = ModelHelper15.m$b(var3, 0.0F, 2.8F, 0.5F, 0.7F) * var4;
      if (!(var5 <= 0.0F)) {
         var2.open = ModelHelper2.m$c(var2.open, 1.0F, var5);
         var2.raise += 10.0F * var5;
         float var6 = ModelHelper15.m$b(var3, 0.6F, 2.2F, 0.2F, 0.3F);
         var2.beat = Math.max(var2.beat, 0.7F * var6 * var5);
         var2.beatPhase = (var3 - 0.6F) * 7.8F;
         var1.chestX += 6.0F * var5;
         var2.neckX += 8.0F * var5;
         var2.headX -= 6.0F * var5;
         var2.tailUp += 6.0F * var5;
      }
   }

   private void k(ModelHelper2.NestedLC var1, CharizardSkinModel.NestedLA var2, float var3, float var4, float var5) {
      float var7 = ModelHelper15.m$b(var3, 0.0F, 2.2F, 0.45F, 0.6F) * var4;
      if (!(var7 <= 0.0F)) {
         float var8 = ModelHelper15.m$b(var3, 0.0F, 0.7F, 0.25F, 0.3F);
         float var9 = ModelHelper15.m$b(var3, 0.55F, 2.0F, 0.15F, 0.5F);
         float var10 = (float)Math.sin(var3 * 38.0F) * var9;
         var1.chestX += (6.0F * var8 + 10.0F * var9) * var7;
         var2.neckX += (-8.0F * var8 + 16.0F * var9) * var7;
         var2.headX += (8.0F * var8 + 10.0F * var9 + 1.5F * var10) * var7;
         var2.headY += 2.0F * var10 * var7;
         var2.mouth = ModelHelper2.m$c(var2.mouth, 0.2F + 1.15F * var9 * (0.8F + 0.2F * var5), var7);
         var2.open = ModelHelper2.m$c(var2.open, 0.35F + 0.65F * var9 * var5, var7);
         var2.raise += 12.0F * var9 * var7;
         var2.claws = ModelHelper2.m$c(var2.claws, var9, var7);
         var2.tailUp += 12.0F * var9 * var7;
         int var11 = 0;

         while (var11 < 2) {
            var1.arms[var11].out += 22.0F * var9 * var7;
            var1.arms[var11].x += 18.0F * var9 * var7;
            var1.arms[var11].elbow -= 25.0F * var9 * var7;
            var11++;
            if (false) {
               break;
            }
         }
      }
   }

   private void X(ModelHelper2.NestedLC var1, CharizardSkinModel.NestedLA var2, float var3, float var4) {
      float var5 = ModelHelper15.m$b(var3, 0.0F, 2.3F, 0.4F, 0.6F) * var4;
      if (!(var5 <= 0.0F)) {
         float var6 = (float)Math.sin(Math.min(1.0F, var3 / 1.7F) * Math.PI * 2.5);
         var2.tailSwing += 34.0F * var6 * var5;
         var2.tailCurl = var2.tailCurl + 22.0F * Math.abs(var6) * var5;
         var2.tailUp += 10.0F * var5;
         var2.headY = var2.headY + 32.0F * ModelHelper15.m$b(var3, 0.2F, 1.9F, 0.4F, 0.4F) * var5;
         var1.chestY = var1.chestY + 10.0F * ModelHelper15.m$b(var3, 0.2F, 1.9F, 0.4F, 0.4F) * var5;
         var2.look = ModelHelper2.m$c(var2.look, 0.3F, var5);
      }
   }

   private void k(ModelHelper2.NestedLC var1, CharizardSkinModel.NestedLA var2, float var3, float var4) {
      float var5 = ModelHelper15.m$b(var3, 0.0F, 2.2F, 0.5F, 0.6F) * var4;
      if (!(var5 <= 0.0F)) {
         var1.chestX -= 14.0F * var5;
         var2.neckX -= 22.0F * var5;
         var2.headX -= 18.0F * var5;
         var2.headY = var2.headY + 10.0F * (float)Math.sin(var3 * 3.0F) * var5;
         var2.mouth = ModelHelper2.m$c(var2.mouth, 0.05F + 0.12F * Math.max(0.0F, (float)Math.sin(var3 * 22.0F)), var5);
         var2.look = ModelHelper2.m$c(var2.look, 0.2F, var5);
         var2.tailUp += 6.0F * var5;
      }
   }

   private void l(ModelHelper8 var1, ModelHelper2.NestedLC var2, CharizardSkinModel.NestedLA var3) {
      if (!(var1.attack <= 0.0F)) {
         float var4 = ModelHelper15.m$2(Math.min(1.0F, var1.attack * 1.3F));
         var3.mouth = Math.max(var3.mouth, 1.2F * var4);
         var3.neckX -= 8.0F * var4;
         var3.headX -= 6.0F * var4;
         var3.open = Math.max(var3.open, 0.3F * var4);
         var3.claws = Math.max(var3.claws, var4);
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, CharizardSkinModel.NestedLA var3) {
      float var4 = var1.time;
      if (var1.hurt > 0.0F) {
         float var5 = var1.hurt * var1.hurt;
         var3.mouth = Math.max(var3.mouth, 1.0F * var5);
         var3.open = Math.max(var3.open, 0.6F * var5);
         var3.tailUp += 14.0F * var5;
         var3.neckX += 10.0F * var5;
      }

      if (var1.swim > 0.001F) {
         float var7 = var1.swim;
         var3.open *= 1.0F - var7;
         var3.sweep += 25.0F * var7;
         var3.raise -= 8.0F * var7;
         var3.tailSwing = ModelHelper2.m$c(var3.tailSwing, 26.0F * (float)Math.sin(var4 * 7.0F), var7);
         var3.tailCurl = ModelHelper2.m$c(var3.tailCurl, 14.0F * (float)Math.sin(var4 * 7.0F - 1.2F), var7);
         var3.neckX += 18.0F * var7;
         var3.headX += 10.0F * var7;
         var3.mouth = ModelHelper2.m$c(var3.mouth, 0.0F, var7);
      }

      boolean var8 = var1.inWater && !var1.onGround && var1.swim < 0.5F && var1.ride < 0.5F;
      if (var8) {
         var3.raise += 16.0F;
         var3.open = Math.max(var3.open, 0.3F);
         var3.beat = Math.max(var3.beat, 0.25F);
         var3.beatPhase = var4 * 6.0F;
         var3.neckX += 10.0F;
         var3.tailSwing = var3.tailSwing + 18.0F * (float)Math.sin(var4 * 4.0F);
      }

      if (var1.ride > 0.001F) {
         float var6 = var1.ride;
         var3.open *= 1.0F - 0.7F * var6;
         var3.tailUp -= 18.0F * var6;
         var3.tailSwing *= 1.0F - 0.6F * var6;
      }

      if (var1.sleep > 0.001F) {
         float var9 = var1.sleep;
         var3.open *= 1.0F - var9;
         var3.sweep += 12.0F * var9;
         var3.raise -= 10.0F * var9;
         var3.neckX = ModelHelper2.m$c(var3.neckX, -24.0F, var9);
         var3.headX = ModelHelper2.m$c(var3.headX, -10.0F, var9);
         var3.mouth = ModelHelper2.m$c(var3.mouth, 0.0F, var9);
         var3.tailSwing = ModelHelper2.m$c(var3.tailSwing, 40.0F, var9);
         var3.tailCurl = ModelHelper2.m$c(var3.tailCurl, 30.0F, var9);
         var3.look *= 1.0F - var9;
      }

      if (var1.dying > 0.0F) {
         float var10 = ModelHelper15.m$9(var1.dying / 0.6F);
         var3.open = ModelHelper2.m$c(var3.open, 0.6F, var10);
         var3.raise -= 25.0F * var10;
         var3.mouth = ModelHelper2.m$c(var3.mouth, 0.7F, var10);
         var3.tailUp -= 10.0F * var10;
         var3.neckX -= 10.0F * var10;
         var3.look *= 1.0F - var10;
      }
   }

   private float k_float(ModelHelper8 var1, ModelHelper2.NestedLC var2, CharizardSkinModel.NestedLA var3) {
      if (var1.showOff <= 0.0F) {
         return 0.0F;
      } else {
         float var4 = var1.showOffTime % 9.5F;
         float var5 = var1.showOff;
         this.k(var2, var3, var4, var5, 1.0F);
         float var6 = ModelHelper15.m$b(var4, 2.0F, 2.75F, 0.25F, 0.15F) * var5;
         var2.hipY -= 2.4F * var6;
         var2.chestX -= 10.0F * var6;
         var3.open = Math.max(var3.open, var6);
         var3.raise += 18.0F * var6;
         float var7 = ModelHelper15.m$b(var4, 2.6F, 7.2F, 0.45F, 0.55F) * var5;
         float var8 = ModelHelper15.m$b(var4, 7.0F, 7.8F, 0.1F, 0.6F) * var5;
         var2.hipY -= 2.2F * var8;
         var2.chestX -= 8.0F * var8;
         var3.open = Math.max(var3.open, 0.8F * var8);
         var3.tailUp -= 10.0F * var8;
         this.X(var2, var3, var4 - 7.5F, var5);
         return var7;
      }
   }

   private static float k(ModelHelper8 var0) {
      if (var0.showOff <= 0.0F) {
         return 0.0F;
      } else {
         float var1 = var0.showOffTime % 9.5F;
         return 4.0F * ModelHelper15.m$b(var1, 2.55F, 7.25F, 0.6F, 0.7F) * var0.showOff;
      }
   }

   private void k(
      NoBone var1, ModelHelper8 var2, ModelHelper2.NestedLC var3, CharizardSkinModel.NestedLA var4, float var5
   ) {
      float var7 = 1.0F - var5;
      float var8 = var2.time;
      float var9 = var3.hipPitch + var3.spineX + var3.chestX;
      float var10 = var3.hipYaw + var3.spineY + var3.chestY;
      float var11 = k(var2.m$h(0), -75.0F, 75.0F) * var4.look;
      float var12 = k(var2.m$g(0), -60.0F, 55.0F) * var4.look;
      float var13 = var12 - (var9 + var4.neckX) * var3.steady + var4.headX;
      float var14 = var11 - var10 * var3.steady + var4.headY;
      float[] var15 = new float[]{0.18F, 0.2F, 0.22F};
      float[] var16 = new float[]{0.45F, 0.3F, 0.25F};
      int var17 = 0;

      while (var17 < 3) {
         var1.m$c(
            this.A[var17], (var4.neckX * var16[var17] + var13 * var15[var17]) * var7, var14 * var15[var17] * var7, 0.0F
         );
         var17++;
         if (false) {
            break;
         }
      }

      var1.m$c(this.y, var13 * 0.4F * var7, var14 * 0.4F * var7, 0.0F);
      float var33 = Math.max(0.0F, var4.mouth);
      var1.m$c(this.K, (27.0F - 27.0F * var33) * var7, 0.0F, 0.0F);
      float var18 = Math.max(0.0F, var33 - 0.6F);
      var1.m$c(this.I[0], 6.0F * var18 * var7, 0.0F, 0.0F);
      var1.m$c(this.I[1], -10.0F * var18 * var7, 0.0F, 0.0F);
      float var19 = var4.tailUp;
      float var20 = var4.tailSwing;
      float[] var21 = new float[]{-0.35F, -0.3F, -0.3F, -0.4F};
      float[] var22 = new float[]{0.3F, 0.32F, 0.38F, 0.45F};
      int var23 = 0;

      while (var23 < 4) {
         float var24 = 3.2F - var23 * 0.45F;
         float var25 = var2.memory.m$1(this, var23, var20 * var22[var23] + var4.tailCurl * 0.25F, var8, var24, 0.55F);
         float var26 = var2.memory.m$1(this, 8 + var23, var19 * var21[var23], var8, var24 + 0.6F, 0.7F);
         var1.m$c(this.x[var23], var26 * var7, var25 * var7, 0.0F);
         var23++;
         if (false) {
            break;
         }
      }

      float var34 = k(var4.open, 0.0F, 1.0F);
      float var35 = var4.beat;

      for (int var36 = 0; var36 < 2; var36++) {
         float var38 = var36 == 0 ? 1.0F : -1.0F;
         int var27 = 0;

         while (var27 < 4) {
            float[] var28 = C[var27];
            float var29 = (1.0F - var34) * var7;
            var1.m$c(this.D[var36][var27], var28[0] * var29, var38 * var28[1] * var29, var38 * var28[2] * var29);
            var27++;
            if (false) {
               break;
            }
         }

         float var39 = -var4.raise;
         float var40 = var4.sweep;
         if (var35 > 0.0F) {
            float var41 = var4.beatPhase;
            var39 += var35 * 38.0F * -((float)Math.cos(var41));
            var40 += var35 * 12.0F * (float)Math.sin(var41);
            var1.m$c(this.D[var36][1], 0.0F, 0.0F, var38 * var35 * 22.0F * -((float)Math.cos(var41 - 0.7F)) * var7);
            var1.m$c(this.D[var36][2], 0.0F, 0.0F, var38 * var35 * 16.0F * -((float)Math.cos(var41 - 1.2F)) * var7);
         }

         var1.m$c(this.D[var36][0], 0.0F, var38 * var40 * var7, var38 * var39 * var7);
         float var42 = var4.claws;
         int var30 = 0;

         while (var30 < 3) {
            float var31 = (var30 - 1) * 14 * Math.max(0.0F, var42);
            float var32 = -Math.min(0.0F, var42) * 30.0F + 8.0F;
            var1.m$c(this.f[var36][var30], var32 * var7, var38 * var31 * var7, 0.0F);
            var1.m$c(this.f[var36][var30 + 3], var32 * 0.8F * var7, 0.0F, 0.0F);
            var30++;
            if (false) {
               break;
            }
         }
      }

      if (var5 > 0.001F && this.L != null) {
         float var37 = var2.showOff > 0.0F ? var2.showOffTime % 9.5F - 2.6F : var8;
         this.L.m$0(var1, var37, var5, true, null);
         var1.m$9(this.F, 0.0F, k(var2), 0.0F);
         if (var2.showOff > 0.0F) {
            var1.scale(0, 1.0F - 0.22F * var5);
         }
      }

      if (var2.flyTilt > 0.0F) {
         var1.m$c(0, 90.0F * var2.flyTilt, 0.0F, 0.0F);
      }
   }

   private static float k(float var0, float var1, float var2) {
      return var0 < var1 ? var1 : (var0 > var2 ? var2 : var0);
   }

   private static final class NestedLA {
      float open;
      float beat;
      float beatPhase;
      float raise;
      float sweep;
      float mouth;
      float neckX;
      float headX;
      float headY;
      float tailUp;
      float tailSwing;
      float tailCurl;
      float claws;
      float look = 1.0F;

      void clear() {
         this.open = 0.18F;
         this.beat = 0.0F;
         this.beatPhase = 0.0F;
         this.raise = 0.0F;
         this.sweep = 0.0F;
         this.mouth = 0.08F;
         this.neckX = 0.0F;
         this.headX = 0.0F;
         this.headY = 0.0F;
         this.tailUp = 0.0F;
         this.tailSwing = 0.0F;
         this.tailCurl = 0.0F;
         this.claws = 0.0F;
         this.look = 1.0F;
      }
   }
}
