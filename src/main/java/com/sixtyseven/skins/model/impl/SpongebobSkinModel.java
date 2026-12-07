package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.MissingModelAsset;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.NoBone;

public final class SpongebobSkinModel extends ModelHelper16 {
   private static final String D = "/assets/sixtyseven/models/skins/spongebob.s67";
   private static final int n = 0;
   private static final int I = 2;
   private static final int F = 3;
   private static final int K = 4;
   private static final int q = 5;
   private final ModelHelper2 m = new ModelHelper2();
   private final ModelHelper2.NestedLC o = new ModelHelper2.NestedLC();
   private final float[] E = new float[1];
   private int u;
   private int t;
   private int A;
   private final int[] x = new int[2];
   private final int[] h = new int[2];
   private final SpongebobSkinModel.NestedLA s = new SpongebobSkinModel.NestedLA();

   public SpongebobSkinModel() {
      super(
         "spongebob",
         "SpongeBob SquarePants",
         ModelHelper16.EnumLA.CHARACTERS,
         "The yellow sponge from Bikini Bottom, with his square pants and striped socks."
      );
      ModelHelper2.NestedLE var1 = this.m.style;
      var1.stride = 3.0F;
      var1.lift = 1.5F;
      var1.bob = 0.85F;
      var1.bounce = 1.0F;
      var1.sway = 0.25F;
      var1.roll = 5.0F;
      var1.twist = 5.0F;
      var1.lean = 2.0F;
      var1.armSwing = 40.0F;
      var1.armOut = 6.0F;
      var1.elbow = 10.0F;
      var1.elbowSwing = 22.0F;
      var1.heelToe = 18.0F;
      var1.steady = 0.0F;
      var1.runStride = 3.6F;
      var1.runLift = 2.4F;
      var1.runBob = 0.6F;
      var1.runLean = 16.0F;
      var1.runArmSwing = 70.0F;
      var1.runElbow = 95.0F;
      var1.crouchDrop = 1.5F;
      var1.crouchLean = 12.0F;
      var1.crouchKneeOut = 18.0F;
      var1.squash = 1.6F;
      var1.tuck = 0.75F;
   }

   @Override
   public int m$4() {
      return 2048;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/spongebob.s67");
      NoBone var3 = var1.m$f();
      ModelHelper2 var4 = this.m;
      var4.hips = var3.m$2("hips");
      var4.chest = this.u = var3.m$2("body");
      this.t = var3.m$2("tie");
      this.A = var3.m$2("tongue");
      String[] var5 = new String[]{"R", "L"};
      int var6 = 0;

      while (var6 < 2) {
         this.x[var6] = var3.m$2("eye" + var5[var6]);
         var4.arm[var6] = this.h[var6] = var3.m$2("arm" + var5[var6]);
         var4.fore[var6] = var3.m$2("fore" + var5[var6]);
         var4.hand[var6] = var3.m$2("hand" + var5[var6]);
         var4.thigh[var6] = var3.m$2("thigh" + var5[var6]);
         var4.shin[var6] = var3.m$2("shin" + var5[var6]);
         var4.foot[var6] = var3.m$2("foot" + var5[var6]);
         var6++;
         if (false) {
            break;
         }
      }
   }

   @Override
   public int m$1(boolean var1) {
      this.m$f();
      return this.h[var1 ? 0 : 1];
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (!var2.firstPerson) {
         ModelHelper2 var3 = this.m;
         ModelHelper2.NestedLC var4 = this.o;
         SpongebobSkinModel.NestedLA var5 = this.s;
         var5.clear();
         var3.m$d(var1);
         if (var2.emote) {
            var3.m$j(var2, var4);
            var4.look = 0.0F;
            var3.m$k(var1, var2, var4);
            var5.tongue = 0.4F;
            this.k(var1, var2, var5);
         } else {
            var4.clear();
            var3.m$6(var2, var4);
            float var6 = var2.sprint * (1.0F - var2.crouch) * (1.0F - var2.airborne);
            this.k(var2, var4, var6);
            this.b(var2, var4, var5);
            var3.m$8(var2, var4);
            this.X(var2, var4, var5);
            float var7 = k(var2.m$h(0), -70.0F, 70.0F);
            float var8 = k(var2.m$g(0), -60.0F, 60.0F);
            var4.look = 0.0F;
            var4.chestY += var7 * 0.2F;
            var4.chestX += var8 * 0.12F;
            var5.lookX -= var7 / 70.0F * 0.85F;
            var5.lookY += var8 / 60.0F * 0.7F;
            var3.m$g(var4);
            var3.m$h(var2, var4);
            this.k(var2, var4, var5);
            var3.m$7(var2, var4);
            var3.m$k(var1, var2, var4);
            this.k(var1, var2, var5);
         }
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, float var3) {
      if (!(var3 <= 0.001F)) {
         float var5 = var1.phase() * 1.6F;
         float var6 = 2.1F;
         int var7 = 0;

         while (var7 < 2) {
            float var8 = var5 + (var7 == 0 ? 0.0F : (float) Math.PI);
            ModelHelper2.NestedLD var9 = var2.legs[var7];
            var9.forward = ModelHelper2.m$c(var9.forward, -var6 * (float)Math.sin(var8), var3);
            var9.up = ModelHelper2.m$c(var9.up, var6 * 0.8F * (1.0F - (float)Math.cos(var8)), var3);
            var9.footPitch = ModelHelper2.m$c(
               var9.footPitch,
               -30.0F * (float)Math.max(0.0, Math.sin(var8 - 0.6F)) + 12.0F * (float)Math.max(0.0, -Math.sin(var8)),
               var3
            );
            var9.kneeOut = ModelHelper2.m$c(var9.kneeOut, 6.0F, var3);
            ModelHelper2.NestedLA var10 = var2.arms[var7];
            float var11 = (float)Math.cos(var5 + (var7 == 0 ? 0.0F : (float) Math.PI));
            var10.x = ModelHelper2.m$c(var10.x, 70.0F * var11 + 10.0F, var3);
            var10.out = ModelHelper2.m$c(var10.out, 14.0F, var3);
            var10.elbow = ModelHelper2.m$c(var10.elbow, 95.0F - 20.0F * var11, var3);
            var7++;
            if (false) {
               break;
            }
         }

         var2.hipY = var2.hipY + (0.45F + 0.3F * (float)Math.cos(2.0F * var5)) * var3;
         var2.chestX -= 6.0F * var3;
         var2.chestY = ModelHelper2.m$c(var2.chestY, 4.0F * (float)Math.cos(var5), var3);
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, SpongebobSkinModel.NestedLA var3) {
      float var5 = var1.crouch * (1.0F - var1.airborne);
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper2.m$3(var1.move / 0.24F);
         float var7 = var1.phase();
         int var8 = 0;

         while (true) {
            if (var8 < 2) {
               ModelHelper2.NestedLA var9 = var2.arms[var8];
               float var10 = (float)Math.sin(var7 * 2.0F + var8) * 6.0F * var6;
               var9.x = ModelHelper2.m$c(var9.x, 66.0F + var10, var5);
               var9.out = ModelHelper2.m$c(var9.out, -4.0F, var5);
               var9.elbow = ModelHelper2.m$c(var9.elbow, 100.0F - var10, var5);
               var9.wristX = ModelHelper2.m$c(var9.wristX, -60.0F, var5);
               ModelHelper2.NestedLD var11 = var2.legs[var8];
               if (false) {
                  break;
               }

               float var12 = var7 + (var8 == 0 ? 0.0F : (float) Math.PI);
               var11.up = var11.up + Math.max(0.0F, (float)Math.sin(var12)) * 1.1F * var6 * var5;
               var11.footPitch = ModelHelper2.m$c(var11.footPitch, -34.0F, var5);
               var8++;
               if (true) {
                  continue;
               }
            }

            var2.hipY += 0.5F * var5;
            var2.chestX -= 4.0F * var5;
            var3.lookX = var3.lookX + (float)Math.sin(var1.time * 1.7F) * 0.8F * var5;
            var3.wide += 0.35F * var5;
            break;
         }
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, SpongebobSkinModel.NestedLA var3) {
      float var5 = var1.airborne * (1.0F - var1.swim) * (1.0F - var1.fly);
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper2.m$3(var1.verticalSpeed / 0.25F);
         var3.squash += 0.09F * var6 * var5;
         float var7 = ModelHelper15.m$9((var1.air - 0.6F) / 0.4F) * ModelHelper2.m$3(-var1.verticalSpeed / 0.4F) * var5;
         var3.wide += var7 + 0.3F * var5;
         var3.lookY += 0.6F * var7;
         var3.tongue = Math.max(var3.tongue, var7);
         if (var7 > 0.001F) {
            int var8 = 0;

            while (var8 < 2) {
               ModelHelper2.NestedLA var9 = var2.arms[var8];
               float var10 = (float)Math.sin(var1.time * 16.0F + var8 * 2.1F);
               var9.out = ModelHelper2.m$c(var9.out, 150.0F + 15.0F * var10, var7);
               var9.x = ModelHelper2.m$c(var9.x, 15.0F + 10.0F * var10, var7);
               var9.elbow = ModelHelper2.m$c(var9.elbow, 25.0F + 20.0F * var10, var7);
               var8++;
               if (false) {
                  break;
               }
            }
         }
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, SpongebobSkinModel.NestedLA var3) {
      if (var1.showOff > 0.0F) {
         float var9 = var1.showOffTime % 8.4F;
         this.X(
            var1,
            var2,
            var3,
            var9,
            ModelHelper15.m$9(var9 / 0.25F) * ModelHelper15.m$9((2.75F - var9) / 0.3F) * var1.showOff
         );
         this.l(var1, var2, var3, var9 - 2.6F, X(var9, 2.6F, 5.5F) * var1.showOff);
         this.b(var1, var2, var3, var9 - 5.4F, X(var9, 5.4F, 8.4F) * var1.showOff);
      } else {
         float var5 = (1.0F - var1.airborne)
            * (1.0F - var1.crouch)
            * (1.0F - var1.swim)
            * (1.0F - var1.ride)
            * (1.0F - var1.sleep)
            * (1.0F - var1.fly);
         float var6 = var1.idle * var5 * (var1.dying > 0.0F ? 0 : 1);
         if (!(var6 <= 0.001F)) {
            int var7 = ModelHelper15.m$5(var1.still, 3.0F, 8.0F, 4, 67, this.E);
            float var8 = this.E[0];
            switch (var7) {
               case 0:
                  this.l(var1, var2, var3, var8, X(var8, 0.0F, 2.5F) * var6);
                  break;
               case 1:
                  this.k(var1, var2, var3, var8, X(var8, 0.0F, 2.8F) * var6);
                  break;
               case 2:
                  this.X(var1, var2, var3, var8, X(var8, 0.0F, 1.9F) * var6);
                  break;
               case 3:
                  this.b(var1, var2, var3, var8, X(var8, 0.0F, 2.6F) * var6);
            }
         }
      }
   }

   private void X(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, SpongebobSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         float var7 = Math.abs((float)Math.sin(var4 * Math.PI * 3.4F));
         var2.hipY += 2.4F * var7 * var5;
         var2.chestX += 4.0F * var5;
         int var8 = 0;

         while (true) {
            if (var8 < 2) {
               ModelHelper2.NestedLD var9 = var2.legs[var8];
               var9.up += 2.4F * var7 * var5;
               var9.footPitch = ModelHelper2.m$c(var9.footPitch, -28.0F * var7, var5);
               if (false) {
                  break;
               }

               ModelHelper2.NestedLA var10 = var2.arms[var8];
               float var11 = (float)Math.sin(var4 * Math.PI * 3.4F + (var8 == 0 ? 0.0F : 1.2F));
               var10.x = ModelHelper2.m$c(var10.x, 10.0F, var5);
               var10.out = ModelHelper2.m$c(var10.out, 140.0F + 18.0F * var11, var5);
               var10.elbow = ModelHelper2.m$c(var10.elbow, 35.0F + 30.0F * var11, var5);
               var8++;
               if (true) {
                  continue;
               }
            }

            var3.squash += 0.08F * (var7 - 0.5F) * var5;
            var3.wide += 0.6F * var5;
            var3.tongue = Math.max(var3.tongue, 0.6F * var5);
            break;
         }
      }
   }

   private void l(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, SpongebobSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         float var7 = (float)Math.sin(var4 * Math.PI * 2.0 * 4.2F);
         var2.chestX += (10.0F + 2.0F * var7) * var5;
         var2.chestZ = var2.chestZ + 3.0F * (float)Math.sin(var4 * 2.3F) * var5;
         var2.hipY += 0.25F * var7 * var5;
         int var8 = 0;

         while (true) {
            if (var8 < 2) {
               ModelHelper2.NestedLA var9 = var2.arms[var8];
               var9.x = ModelHelper2.m$c(var9.x, 52.0F + 6.0F * var7, var5);
               var9.out = ModelHelper2.m$c(var9.out, -14.0F, var5);
               var9.elbow = ModelHelper2.m$c(var9.elbow, 88.0F, var5);
               if (false) {
                  break;
               }

               var9.twist = ModelHelper2.m$c(var9.twist, 22.0F, var5);
               var8++;
               if (true) {
                  continue;
               }
            }

            var3.shake += var5;
            var3.squint = Math.max(var3.squint, 0.55F * var5);
            var3.lookY += 0.5F * var5;
            var3.tongue = Math.max(var3.tongue, (0.5F + 0.5F * Math.abs(var7)) * var5);
            break;
         }
      }
   }

   private void b(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, SpongebobSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper15.m$9(var4 / 0.45F);
         float var7 = ModelHelper15.m$9((var4 - 0.95F) / 0.12F);
         float var8 = 1.0F - ModelHelper15.m$9((var4 - 2.1F) / 0.4F);
         float var9 = var5 * var6;
         ModelHelper2.NestedLD var10 = var2.legs[1];
         var10.up += 3.2F * var9 * var8;
         var10.forward += 1.4F * var9 * var8;
         var10.footPitch -= 30.0F * var9;
         var2.legs[0].kneeOut += 6.0F * var9;
         var2.hipY -= 0.4F * var9;
         var2.hipX += 0.6F * var9;
         ModelHelper2.NestedLA var11 = var2.arms[0];
         var11.x = ModelHelper2.m$c(var11.x, ModelHelper2.m$c(150.0F, 55.0F, var7), var9);
         var11.out = ModelHelper2.m$c(var11.out, ModelHelper2.m$c(20.0F, 8.0F, var7), var9);
         var11.elbow = ModelHelper2.m$c(var11.elbow, ModelHelper2.m$c(70.0F, 0.0F, var7), var9);
         var11.twist = ModelHelper2.m$c(var11.twist, -20.0F, var9);
         ModelHelper2.NestedLA var12 = var2.arms[1];
         var12.x = ModelHelper2.m$c(var12.x, 70.0F, var9);
         var12.out = ModelHelper2.m$c(var12.out, -10.0F, var9);
         var12.elbow = ModelHelper2.m$c(var12.elbow, 90.0F, var9);
         var2.chestY = var2.chestY + ModelHelper2.m$c(-8.0F, 10.0F, var7) * var9;
         var2.chestX -= 4.0F * var7 * var9;
         var3.squint = Math.max(var3.squint, 0.3F * var9);
         var3.lookX -= 0.5F * var9 * (1.0F - var7);
         var3.tongue = Math.max(var3.tongue, ModelHelper15.m$2((var4 - 0.9F) / 0.6F) * var5);
      }
   }

   private void k(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, SpongebobSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper15.m$9(var4 / 0.5F) - 2.0F * ModelHelper15.m$9((var4 - 1.2F) / 0.5F);
         var2.chestY += 16.0F * var6 * var5;
         var2.chestZ -= 2.0F * var6 * var5;
         var3.lookX -= var6 * var5;
         var3.wide += 0.4F * var5;
      }
   }

   private void k(NoBone var1, ModelHelper8 var2, SpongebobSkinModel.NestedLA var3) {
      float var5 = var2.time;
      float var6 = ModelHelper2.m$9(var2) * (0.4F + 0.6F * var2.impact);
      float var7 = 1.0F + var3.squash - 0.16F * var6 - 0.12F * var2.hurt * var2.hurt;
      float var8 = var2.move * (1.0F - var2.airborne) * (1.0F - var2.sprint);
      var7 -= 0.025F * Math.abs((float)Math.cos(var2.phase())) * var8;
      float var9 = var2.memory.m$1(this, 0, var7, var5, 4.2F, 0.28F);
      var9 += 0.045F * (float)Math.sin(var5 * Math.PI * 2.0 * 7.5) * var3.shake;
      var9 = k(var9, 0.72F, 1.25F);
      float var10 = 1.0F / (float)Math.sqrt(var9);
      var1.scale(this.u, var10, var9, var10);
      float var11 = var2.memory.m$1(this, 4, -var2.turn * 5.0F, var5, 2.5F, 0.4F);
      var1.m$c(this.u, 0.0F, 0.0F, var11 * (1.0F - var2.swim));
      float var12 = ModelHelper15.m$0(var5, 3.4F, 67);
      float var13 = Math.max(var12, Math.max(var2.sleep, var2.dying > 0.0F ? 1.0F : 0.0F));
      var13 = Math.max(var13, Math.max(var3.squint, var2.hurt * 0.9F));
      float var14 = (1.0F - 0.9F * var13) * (1.0F + 0.1F * Math.min(1.0F, var3.wide));
      float var15 = 1.0F + 0.06F * Math.min(1.0F, var3.wide);
      float var16 = var2.memory
         .m$1(this, 2, k(var3.lookX + 0.35F * ModelHelper15.m$6(var5, 4.2F, 67), -1.0F, 1.0F), var5, 5.0F, 0.75F);
      float var17 = var2.memory.m$1(this, 3, k(var3.lookY, -1.0F, 1.0F), var5, 5.0F, 0.75F);
      int var18 = 0;

      while (var18 < 2) {
         var1.scale(this.x[var18], var15, var14, 1.0F);
         float var19 = -var16 * 16.0F + (var18 == 0 ? -1.5F : 1.5F) * Math.abs(var16);
         var1.m$c(this.x[var18], var17 * 12.0F, var19, 0.0F);
         var18++;
         if (false) {
            break;
         }
      }

      float var24 = var3.tongue * (float)Math.sin(var5 * 22.0F);
      var1.m$c(this.A, -12.0F * var3.tongue + 6.0F * var24, 0.0F, 4.0F * var24);
      float var25 = var2.memory
         .m$1(
            this,
            5,
            k(var2.move * 18.0F + var2.capeLean * 0.15F - var2.verticalSpeed * 25.0F, -10.0F, 35.0F),
            var5,
            3.2F,
            0.35F
         );
      var1.m$c(this.t, var25, 0.0F, -var2.turn * 6.0F);
   }

   private static float X(float var0, float var1, float var2) {
      return ModelHelper15.m$b(var0, var1, var2, 0.3F, 0.35F);
   }

   private static float k(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static final class NestedLA {
      float squint;
      float wide;
      float lookX;
      float lookY;
      float squash;
      float shake;
      float tongue;

      void clear() {
         this.squint = this.wide = this.lookX = this.lookY = this.squash = this.shake = this.tongue = 0.0F;
      }
   }
}
