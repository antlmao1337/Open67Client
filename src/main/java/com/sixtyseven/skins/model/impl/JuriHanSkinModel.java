package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.MissingModelAsset;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.NoBone;
import java.util.Arrays;

public final class JuriHanSkinModel extends ModelHelper16 {
   private static final String E = "/assets/sixtyseven/models/skins/juri_han.s67";
   private static final float Z = (float) Math.PI;
   private static final int C = 0;
   private static final int w = 1;
   private static final float Q = 1.35F;
   private static final float L = 2.0F;
   private static final float z = 6.0042033F;
   private static final float F = 6.7247076F;
   private static final float s = 3.5F;
   private static final float u = 7.5F;
   private static final float A = 8.6F;
   private static final int y = 0;
   private static final int K = 1;
   private static final int I = 2;
   private final ModelHelper2 x = new ModelHelper2();
   private final ModelHelper2.NestedLC D = new ModelHelper2.NestedLC();
   private final ModelHelper2.NestedLC o = new ModelHelper2.NestedLC();
   private final float[] f = new float[3];
   private final float[] t = new float[1];
   private final float[][] V = new float[2][6];
   private final float[] h = new float[2];
   private final float[] n = new float[2];
   private final int[] q = new int[2];
   private float m = 13.0F;

   public JuriHanSkinModel() {
      super(
         "juri_han",
         "Juri Han",
         ModelHelper16.EnumLA.CHARACTERS,
         "Street Fighter's taekwondo fighter: her bouncing stance, her kicks, her laugh. Model by lawlietrecluze."
      );
      ModelHelper2.NestedLE var1 = this.x.style;
      var1.stride = 0.0F;
      var1.lift = 0.0F;
      var1.runStride = 0.0F;
      var1.runLift = 0.0F;
      var1.heelToe = 0.0F;
      var1.bob = 0.15F;
      var1.bounce = 0.0F;
      var1.sway = 0.42F;
      var1.roll = 4.0F;
      var1.twist = 7.0F;
      var1.lean = 1.0F;
      var1.armSwing = 17.0F;
      var1.armOut = 9.0F;
      var1.elbow = 14.0F;
      var1.elbowSwing = 16.0F;
      var1.steady = 0.85F;
      var1.stance = -0.45F;
      var1.runBob = 0.55F;
      var1.runLean = 21.0F;
      var1.runArmSwing = 58.0F;
      var1.runElbow = 88.0F;
      var1.runTwist = 9.0F;
      var1.crouchDrop = 3.6F;
      var1.crouchLean = 28.0F;
      var1.crouchKneeOut = 14.0F;
      var1.tuck = 1.2F;
      var1.flail = 0.7F;
      var1.squash = 3.6F;
      var1.weightShift = 0.6F;
   }

   @Override
   public int m$4() {
      return 2048;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/juri_han.s67");
      NoBone var3 = var1.m$f();
      ModelHelper2 var4 = this.x;
      var4.hips = var3.m$2("hips");
      var4.spine = var3.m$2("spine");
      var4.chest = var3.m$2("chest");
      var4.neck = var3.m$2("neck");
      var4.head = var3.m$2("head");
      int var5 = 0;

      while (var5 < 2) {
         String var6 = var5 == 0 ? "R" : "L";
         var4.thigh[var5] = var3.m$2("thigh" + var6);
         var4.shin[var5] = var3.m$2("shin" + var6);
         var4.foot[var5] = var3.m$2("foot" + var6);
         var4.arm[var5] = var3.m$2("arm" + var6);
         var4.fore[var5] = var3.m$2("fore" + var6);
         var4.hand[var5] = var3.m$2("hand" + var6);
         this.q[var5] = var3.m$2("fingers" + var6);
         var5++;
         if (false) {
            break;
         }
      }
   }

   @Override
   public int m$1(boolean var1) {
      this.m$f();
      return this.x.arm[var1 ? 0 : 1];
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (!var2.firstPerson) {
         ModelHelper2 var4 = this.x;
         ModelHelper2.NestedLC var5 = this.D;
         var4.m$d(var1);
         this.m = var4.m$b(0);
         if (var2.emote) {
            var4.m$j(var2, var5);
            var4.m$k(var1, var2, var5);
            int var11 = 0;

            while (var11 < 2) {
               var1.m$c(this.q[var11], 0.0F, 0.0F, (var11 == 0 ? 1 : -1) * (var2.m$4(var11 == 0) ? 62 : 18));
               var11++;
               if (false) {
                  break;
               }
            }
         } else {
            for (float[] var9 : this.V) {
               Arrays.fill(var9, 0.0F);
               if (false) {
                  break;
               }
            }

            this.h[0] = this.h[1] = 0.0F;
            this.n[0] = this.n[1] = 18.0F;
            this.X(var2, var5);
            float var10 = this.k(var2, var5);
            this.k_void(var2, var5);
            this.b(var2, var5);
            var4.m$8(var2, var5);
            this.l(var2, var5);
            this.k(var2, var5, var10);
            var4.m$g(var5);
            this.k(var5);
            var4.m$h(var2, var5);
            var4.m$7(var2, var5);
            var4.m$k(var1, var2, var5);
            this.k(var1, var2, var5);
         }
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      ModelHelper2 var4 = this.x;
      float var5 = var1.crouch;
      float var6 = var1.walkPos;
      var2.clear();
      if (var5 < 0.999F) {
         var1.walkPos = var6 * 1.35F;
         var4.m$6(var1, var2);
      }

      if (var5 > 0.001F) {
         ModelHelper2.NestedLC var7 = this.o.clear();
         var1.walkPos = var6 * 2.0F;
         var4.m$6(var1, var7);
         if (var5 < 0.999F) {
            var2.m$1(var7, var5);
         } else {
            var2.m$0(var7);
         }
      }

      var1.walkPos = var6;
      float var19 = var1.sprint * (1.0F - var5);
      float var8 = ModelHelper2.m$3(var1.move / ModelHelper2.m$c(0.8F, 0.24F, var5));
      float var9 = var8 * (1.0F - var1.airborne);
      if (!(var9 <= 0.001F)) {
         float var10 = Math.min(1.0F, var9 * 2.5F);
         float var11 = var1.phase();
         float var12 = 0.0F;
         float var13 = 1.0F - var5;

         for (int var14 = 0; var14 < 2; var14++) {
            ModelHelper2.NestedLD var15 = var2.legs[var14];
            float var16 = var14 == 0 ? 0.0F : (float) Math.PI;
            if (var13 > 0.001F) {
               float var17 = ModelHelper2.m$c(6.0042033F, 6.7247076F, var19) * (float) Math.PI / 1.35F * var10;
               float var18 = ModelHelper2.m$c(1.7F, 4.4F, var19) * var9;
               var12 = Math.max(var12, this.k(k(var11 * 1.35F + var16), var17, var18, var19, 0.0F, var9) * var13);
               var15.forward = var15.forward + this.f[0] * var13;
               var15.up = var15.up + this.f[1] * var13;
               var15.footPitch = var15.footPitch + this.f[2] * var13;
            }

            if (var5 > 0.001F) {
               float var22 = 9.431381F * var10;
               var12 = Math.max(
                  var12, this.k(k(var11 * 2.0F + var16), var22, 2.4F * var9, 0.0F, 1.0F, var9) * var5 * 0.5F
               );
               var15.forward = var15.forward + this.f[0] * var5;
               var15.up = var15.up + this.f[1] * var5;
               var15.footPitch = var15.footPitch + this.f[2] * var5;
            }
         }

         var2.hipY -= var12 + 0.35F * var9 * var13;
         var2.hipY = var2.hipY + 0.9F * (float)Math.cos(2.0F * var11 * 1.35F) * var19 * var9;
         float var20 = var9 * var13 * (1.0F - var19);
         var2.headX -= 3.0F * var20;
         int var21 = 0;

         while (var21 < 2) {
            var2.arms[var21].wristX += 12.0F * var20;
            var2.arms[var21].twist += 6.0F * var20;
            var21++;
            if (false) {
               break;
            }
         }

         var2.headX -= 4.0F * var19 * var9;
         var2.hipPitch -= 6.0F * var19 * var9;
         this.n[0] = this.n[1] = ModelHelper2.m$c(18.0F, 8.0F, var19 * var9);
      }
   }

   private float k(float var1, float var2, float var3, float var4, float var5, float var6) {
      float[] var7 = this.f;
      if (var1 < 0.5F) {
         float var12 = var1 / 0.5F;
         float var13 = k(-var2 / 2.0F, var2 / 2.0F, -var2 * 0.45F, -var2 * 0.45F, var12);
         float var10 = (float)Math.pow(Math.sin(Math.PI * var12), ModelHelper2.m$c(1.2F, 0.7F, var4));
         float var11 = (float)Math.max(0.0, Math.sin(Math.PI * Math.min(1.0F, var12 * 1.6F))) * var4;
         var7[0] = var13 - var11 * 3.0F * var6 * (1.0F - var12);
         var7[1] = var10 * var3
            + var11 * 2.6F * var6
            + 0.7F * (1.0F - ModelHelper15.m$9(var12 / 0.3F)) * var6 * (1.0F - var5);
         var7[2] = (
                  -24.0F * (1.0F - ModelHelper15.m$9(var12 / 0.4F)) * (1.0F - var12)
                     + 8.0F * ModelHelper15.m$2((var12 - 0.55F) / 0.5F)
               )
               * var6
               * (1.0F - var5)
            - 10.0F * var5 * var10;
         return 0.0F;
      } else {
         float var8 = (var1 - 0.5F) / 0.5F;
         var7[0] = ModelHelper2.m$c(var2 / 2.0F, -var2 / 2.0F, var8);
         var7[1] = 0.7F * ModelHelper15.m$9((var8 - 0.7F) / 0.3F) * var6 * (1.0F - var5);
         var7[2] = (5.0F * (1.0F - ModelHelper15.m$9(var8 / 0.25F)) - 16.0F * ModelHelper15.m$9((var8 - 0.7F) / 0.3F))
            * var6;
         float var9 = Math.min(this.m * 0.9F, Math.abs(var7[0]));
         return this.m - (float)Math.sqrt(this.m * this.m - var9 * var9);
      }
   }

   private float k(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      float var4 = (1.0F - var1.airborne)
         * (1.0F - var1.swim)
         * (1.0F - var1.ride)
         * (1.0F - var1.sleep)
         * (1.0F - var1.fly)
         * (var1.dying > 0.0F ? 0 : 1);
      float var5 = ModelHelper2.m$3(var1.move / ModelHelper2.m$c(0.8F, 0.24F, var1.crouch));
      float var6 = (1.0F - Math.min(1.0F, var5 * 2.5F)) * var4;
      float var7 = ModelHelper2.m$3(var1.memory.m$1(this, 0, var6, var1.time, 1.3F, 1.0F));
      if (var7 <= 0.001F) {
         return 0.0F;
      } else {
         float var8 = var1.time;
         float var9 = var7 * (1.0F - var1.crouch);
         float var10 = (float)Math.sin(var8 * (float) Math.PI * 2.0F * 1.85F);
         float var11 = 0.5F + 0.5F * var10;
         var2.hipYaw += 24.0F * var9;
         var2.chestY += 9.0F * var9;
         var2.hipY += (-1.0F + 0.5F * var11) * var9;
         var2.hipX += 0.25F * var9;
         var2.chestX += (-5.0F + 1.2F * var10) * var9;
         var2.headX += 2.0F * var9;
         var2.steady = ModelHelper2.m$c(var2.steady, 1.0F, var9);
         ModelHelper2.NestedLD var12 = var2.legs[1];
         ModelHelper2.NestedLD var13 = var2.legs[0];
         var12.forward += 2.3F * var9;
         var12.out += 0.4F * var9;
         var12.kneeOut += 6.0F * var9;
         var13.forward -= 2.4F * var9;
         var13.out += 0.9F * var9;
         var13.kneeOut += 14.0F * var9;
         var13.turnOut += 16.0F * var9;
         int var14 = 0;

         while (var14 < 2) {
            var2.legs[var14].footPitch -= (4.0F + 7.0F * var11) * var9;
            var14++;
            if (false) {
               break;
            }
         }

         ModelHelper2.NestedLA var17 = var2.arms[1];
         ModelHelper2.NestedLA var15 = var2.arms[0];
         k(var17, var9, 58.0F + 3.0F * var10, 24.0F, -14.0F, 54.0F, 0.0F);
         k(var15, var9, 36.0F + 3.0F * var10, 34.0F, -16.0F, 104.0F, 0.0F);
         this.h[1] = ModelHelper2.m$c(this.h[1], -20.0F, var9);
         this.n[1] = ModelHelper2.m$c(this.n[1], 14.0F, var9);
         this.n[0] = ModelHelper2.m$c(this.n[0], 46.0F, var9);
         float var16 = k(var1) * var9;
         if (var16 > 0.001F) {
            this.k(1, ModelHelper15.m$9(var16 * 1.6F), 74.0F, 14.0F, 6.0F, 104.0F, -28.0F);
            var2.hipY += 0.4F * var16;
            var2.chestX += 4.0F * var16;
         }

         return var7;
      }
   }

   private static float k(ModelHelper8 var0) {
      if (var0.showOff > 0.0F) {
         return 0.0F;
      } else {
         float var1 = var0.still - 3.5F;
         return var1 < 0.0F
            ? ModelHelper15.m$2((var0.still - 1.3F) / 0.8F)
            : ModelHelper15.m$2((ModelHelper15.m$8(var1, 7.5F) - 4.7F) / 0.8F);
      }
   }

   private static void k(
      ModelHelper2.NestedLA var0, float var1, float var2, float var3, float var4, float var5, float var6
   ) {
      var0.x = ModelHelper2.m$c(var0.x, var2, var1);
      var0.out = ModelHelper2.m$c(var0.out, var3, var1);
      var0.twist = ModelHelper2.m$c(var0.twist, var4, var1);
      var0.elbow = ModelHelper2.m$c(var0.elbow, var5, var1);
      var0.wristX = ModelHelper2.m$c(var0.wristX, var6, var1);
   }

   private void k_void(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      float var4 = var1.crouch * (1.0F - var1.airborne) * (1.0F - var1.ride) * (1.0F - var1.swim);
      if (!(var4 <= 0.001F)) {
         float var5 = var1.time;
         float var6 = ModelHelper2.m$3(var1.move / 0.24F);
         float var7 = (float)Math.sin(var5 * 1.3F) * (1.0F - var6);
         var2.hipY -= 0.5F * var4;
         var2.hipPitch -= 7.0F * var4;
         var2.hipX += 0.5F * var7 * var4;
         var2.hipYaw += 10.0F * var4 * (1.0F - var6);
         var2.chestX -= 4.0F * var4;
         var2.chestZ -= 3.0F * var7 * var4;
         var2.steady = ModelHelper2.m$c(var2.steady, 1.0F, var4);
         int var8 = 0;

         while (var8 < 2) {
            ModelHelper2.NestedLA var9 = var2.arms[var8];
            float var10 = var8 == 1 ? 1.0F : 0.0F;
            float var11 = (float)Math.sin(var1.phase() * 2.0F + var8 * (float) Math.PI) * 8.0F * var6;
            k(var9, var4, 40.0F + 14.0F * var10 + var11, 12.0F - 4.0F * var10, -4.0F, 72.0F - 10.0F * var10, -18.0F);
            var2.legs[var8].out += 0.6F * var4;
            var8++;
            if (false) {
               break;
            }
         }
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      float var4 = var1.airborne * (1.0F - var1.swim) * (1.0F - var1.fly) * (1.0F - var1.ride);
      if (!(var4 <= 0.001F)) {
         float var5 = a(var1);
         float var6 = l(var1);
         float var7 = ModelHelper15.m$2(X(var1)) * var6;
         float var8 = ModelHelper15.m$b(var1.air, 0.02F, 0.7F, 0.12F, 0.25F) * var5 * var4 * (1.0F - var7);
         ModelHelper2.NestedLD var9 = var2.legs[0];
         ModelHelper2.NestedLD var10 = var2.legs[1];
         var9.up += 2.6F * var8;
         var9.forward += 1.4F * var8;
         var10.up += 1.2F * var8;
         var10.forward -= 1.0F * var8;
         var9.footPitch -= 18.0F * var8;
         var10.footPitch -= 26.0F * var8;
         int var11 = 0;

         while (var11 < 2) {
            ModelHelper2.NestedLA var12 = var2.arms[var11];
            var12.out = ModelHelper2.m$c(var12.out, 48 + (var11 == 1 ? 10 : 0), var8);
            var12.x = ModelHelper2.m$c(var12.x, var11 == 1 ? 34.0F : 8.0F, var8);
            var12.elbow = ModelHelper2.m$c(var12.elbow, 26.0F, var8);
            var12.wristX = ModelHelper2.m$c(var12.wristX, -12.0F, var8);
            var11++;
            if (false) {
               break;
            }
         }

         var2.chestX -= 4.0F * var8;
         float var16 = var4 * ModelHelper15.m$9((-var1.verticalSpeed - 0.1F) / 0.3F) * (1.0F - var8) * (1.0F - var7);
         float var17 = var16 * (1.0F - ModelHelper15.m$9((var1.air - 0.7F) / 0.5F));
         var9.up += 3.2F * var16;
         var9.forward += 1.5F * var16;
         var9.footPitch -= 16.0F * var16;
         var10.up += 0.8F * var16;
         var10.footPitch -= 22.0F * var16;
         int var13 = 0;

         while (var13 < 2) {
            k(var2.arms[var13], var17, 14.0F, var13 == 1 ? 38.0F : 30.0F, 0.0F, 34.0F, 0.0F);
            var13++;
            if (false) {
               break;
            }
         }

         var13 = 0;

         while (true) {
            if (var13 >= 2) {
               var2.chestX -= 16.0F * var7;
               var2.headX -= 10.0F * var7;
               var2.hipY += 1.5F * var7;
               break;
            }

            ModelHelper2.NestedLD var14 = var2.legs[var13];
            var14.up = ModelHelper2.m$c(var14.up, 6.8F + var13 * 0.4F, var7);
            var14.forward = ModelHelper2.m$c(var14.forward, 2.6F, var7);
            var14.footPitch = ModelHelper2.m$c(var14.footPitch, -30.0F, var7);
            var14.kneeOut = ModelHelper2.m$c(var14.kneeOut, 10.0F, var7);
            ModelHelper2.NestedLA var15 = var2.arms[var13];
            var15.x = ModelHelper2.m$c(var15.x, 62.0F, var7);
            var15.out = ModelHelper2.m$c(var15.out, 14.0F, var7);
            var15.elbow = ModelHelper2.m$c(var15.elbow, 70.0F, var7);
            if (false) {
               break;
            }

            var13++;
         }
      }
   }

   private static float a(ModelHelper8 var0) {
      float var1 = (float)Math.pow(0.98F, var0.air * 20.0F);
      return ModelHelper15.m$9((var0.verticalSpeed + 3.92F * (1.0F - var1) - 0.12F * var1) / (0.15F * var1));
   }

   private static float l(ModelHelper8 var0) {
      return a(var0)
         * (var0.hurt > 0.0F ? 0 : 1)
         * ModelHelper15.m$9((var0.sprint - 0.5F) / 0.3F)
         * (1.0F - var0.crouch)
         * (1.0F - var0.swim)
         * (1.0F - var0.fly)
         * (1.0F - var0.ride);
   }

   private static float b(ModelHelper8 var0) {
      return a(var0)
         * (var0.hurt > 0.0F ? 0 : 1)
         * (1.0F - ModelHelper15.m$9((var0.sprint - 0.5F) / 0.3F))
         * (1.0F - var0.crouch)
         * (1.0F - var0.swim)
         * (1.0F - var0.fly)
         * (1.0F - var0.ride);
   }

   private static float X(ModelHelper8 var0) {
      return ModelHelper2.m$3((var0.air - 0.04F) / 0.4F);
   }

   private void k(NoBone var1, ModelHelper8 var2, ModelHelper2.NestedLC var3) {
      int var5 = 0;

      while (var5 < 2) {
         float var6 = var5 == 0 ? -1.0F : 1.0F;
         float var7 = 1.0F - var3.arms[var5].vanilla * 0.7F;
         var1.m$c(this.x.hand[var5], 0.0F, -var6 * this.h[var5] * var7, 0.0F);
         var1.m$c(
            this.q[var5], 0.0F, 0.0F, -var6 * (var2.m$4(var5 == 0) ? Math.max(this.n[var5], 62.0F) : this.n[var5])
         );
         var5++;
         if (false) {
            break;
         }
      }

      float var8 = X(var2);
      if (!(var2.air <= 0.0F) && !(var8 >= 1.0F) && !(var2.airborne <= 0.001F)) {
         float var9 = 360.0F * ModelHelper15.m$9(var8);
         float var10 = l(var2);
         var1.m$c(this.x.hips, -var9 * var10, b(var2) * var9, 0.0F);
      }
   }

   private void l(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      float var3 = var1.memory.m$1(this, 1, var1.attack > 0.0F ? 1.0F : 0.0F, var1.time, 0.6F, 1.0F);
      float var4 = (1.0F - ModelHelper15.m$9((var3 - 0.7F) / 0.2F))
         * (1.0F - var1.swim)
         * (1.0F - var1.ride)
         * (1.0F - var1.sleep)
         * (1.0F - var1.fly)
         * (var1.dying > 0.0F ? 0 : 1);
      int var5 = var1.attackRight ? 0 : 1;
      float var6 = var1.attack > 0.0F && var1.airborne > 0.5F ? var4 : 0.0F;
      float var7 = ModelHelper2.m$3(var1.memory.m$1(this, 2, var6, var1.time, 2.6F, 1.0F)) * var1.airborne;
      if (var7 > 0.001F) {
         this.k(var2, var5, var7);
      }

      float var8 = var1.attack;
      if (!(var8 <= 0.0F) && !(var4 <= 0.001F)) {
         float var9 = 1.0F - var1.airborne;
         float var10 = ModelHelper15.m$9(var8 / 0.14F)
            * (1.0F - ModelHelper15.m$9((var8 - 0.72F) / 0.28F))
            * var4
            * var9;
         float var11 = ModelHelper15.m$9((var8 - 0.1F) / 0.2F) * (1.0F - ModelHelper15.m$9((var8 - 0.5F) / 0.3F));
         float var12 = var1.crouch;
         if (var12 < 0.999F) {
            this.k(var2, var5, var11, var10 * (1.0F - var12));
         }

         if (var12 > 0.001F) {
            this.X(var2, var5, var11, var10 * var12);
         }
      }
   }

   private void k(ModelHelper2.NestedLC var1, int var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var5 = var2 == 0 ? 1.0F : -1.0F;
         var1.hipYaw = ModelHelper2.m$c(var1.hipYaw, -var5 * (28.0F + 40.0F * var3), var4);
         var1.spineY = ModelHelper2.m$c(var1.spineY, var5 * (8.0F + 18.0F * var3), var4);
         var1.chestY = ModelHelper2.m$c(var1.chestY, var5 * (10.0F + 24.0F * var3), var4);
         var1.spineZ -= var5 * (4.0F + 12.0F * var3) * var4;
         var1.chestZ -= var5 * 6.0F * var3 * var4;
         var1.hipX += var5 * 0.9F * var4;
         var1.hipY -= 0.3F * var4;
         var1.steady = ModelHelper2.m$c(var1.steady, 1.0F, var4);
         ModelHelper2.NestedLD var6 = var1.legs[1 - var2];
         var6.kneeOut += 8.0F * var4;
         var6.footPitch -= 10.0F * var4;
         this.k(
            var2,
            var4,
            ModelHelper2.m$c(70.0F, 22.0F, var3),
            ModelHelper2.m$c(52.0F, 116.0F, var3),
            4.0F,
            ModelHelper2.m$c(122.0F, 4.0F, var3),
            -30.0F
         );
         ModelHelper2.NestedLA var7 = var1.arms[1 - var2];
         k(var7, var4, 44.0F, 6.0F, -10.0F, 104.0F, 0.0F);
      }
   }

   private void X(ModelHelper2.NestedLC var1, int var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var5 = var2 == 0 ? 1.0F : -1.0F;
         var1.hipYaw -= var5 * (10.0F + 34.0F * var3) * var4;
         var1.chestY += var5 * 18.0F * var3 * var4;
         var1.chestZ -= var5 * 10.0F * var3 * var4;
         var1.hipX -= var5 * 0.6F * var4;
         this.k(
            var2,
            var4,
            ModelHelper2.m$c(40.0F, 22.0F, var3),
            ModelHelper2.m$c(30.0F, 66.0F, var3),
            18.0F,
            ModelHelper2.m$c(110.0F, 6.0F, var3),
            -26.0F
         );
      }
   }

   private void k(ModelHelper2.NestedLC var1, int var2, float var3) {
      var1.chestX += 10.0F * var3;
      var1.headX -= 6.0F * var3;
      this.k(var2, var3, 52.0F, 10.0F, 4.0F, 6.0F, -32.0F);
      this.k(1 - var2, var3, 78.0F, 16.0F, 0.0F, 122.0F, -24.0F);
      int var5 = 0;

      while (var5 < 2) {
         k(var1.arms[var5], var3, var5 == var2 ? -10.0F : 30.0F, 30.0F, 0.0F, 40.0F, 0.0F);
         var5++;
         if (false) {
            break;
         }
      }
   }

   private void k(int var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (!(var2 <= 0.001F)) {
         float[] var8 = this.V[var1];
         var8[0] += var2;
         var8[1] += var3 * var2;
         var8[2] += var4 * var2;
         var8[3] += var5 * var2;
         var8[4] += var6 * var2;
         var8[5] += var7 * var2;
      }
   }

   private void k(ModelHelper2.NestedLC var1) {
      for (int var3 = 0; var3 < 2; var3++) {
         float[] var4 = this.V[var3];
         if (!(var4[0] <= 0.001F)) {
            float var5 = Math.min(1.0F, var4[0]);
            ModelHelper2.NestedLD var6 = var1.legs[var3];
            var6.thighX = ModelHelper2.m$c(var6.thighX, var4[1] / var4[0], var5);
            var6.thighZ = ModelHelper2.m$c(var6.thighZ, var4[2] / var4[0], var5);
            var6.turnOut = ModelHelper2.m$c(var6.turnOut, var4[3] / var4[0], var5);
            var6.knee = ModelHelper2.m$c(var6.knee, var4[4] / var4[0], var5);
            var6.footX = ModelHelper2.m$c(var6.footX, var4[5] / var4[0], var5);
            var6.footZ = ModelHelper2.m$c(var6.footZ, 0.0F, var5);
            var6.thighY = ModelHelper2.m$c(var6.thighY, 0.0F, var5);
            var6.footY = ModelHelper2.m$c(var6.footY, 0.0F, var5);
         }
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, float var3) {
      if (var1.showOff > 0.0F) {
         float var8 = var1.showOffTime % 8.6F;
         float var9 = var1.showOff;
         this.k(var2, var8, k(var8, 0.0F, 1.7F) * var9);
         this.a(var2, var8 - 1.55F, k(var8, 1.55F, 2.6F) * var9);
         this.l(var2, var8 - 2.5F, k(var8, 2.5F, 3.85F) * var9);
         this.b(var2, var8 - 3.75F, k(var8, 3.75F, 5.1F) * var9);
         this.k(var1, var2, var8 - 5.0F, ModelHelper15.m$b(var8, 5.0F, 8.6F, 0.35F, 0.6F) * var9);
      } else {
         float var5 = var1.idle * var3 * (1.0F - var1.crouch) * (1.0F - var1.airborne);
         if (!(var5 <= 0.001F)) {
            int var6 = ModelHelper15.m$5(var1.still, 3.5F, 7.5F, 3, 1953, this.t);
            float var7 = this.t[0];
            switch (var6) {
               case 0:
                  this.k(var2, var7, ModelHelper15.m$b(var7, 0.0F, 1.9F, 0.3F, 0.35F) * var5);
                  break;
               case 1:
                  this.X(var2, var7, ModelHelper15.m$b(var7, 0.0F, 2.3F, 0.3F, 0.35F) * var5);
                  break;
               case 2:
                  this.B(var2, var7, ModelHelper15.m$b(var7, 0.0F, 3.0F, 0.5F, 0.5F) * var5);
            }
         }
      }
   }

   private static float k(float var0, float var1, float var2) {
      return ModelHelper15.m$b(var0, var1, var2, 0.18F, 0.22F);
   }

   private void k(ModelHelper2.NestedLC var1, float var2, float var3) {
      if (!(var3 <= 0.001F)) {
         ModelHelper2.NestedLA var4 = var1.arms[1];
         float var5 = (float)Math.max(0.0, Math.sin((var2 - 0.4F) * (float) Math.PI * 2.0F * 1.9F))
            * ModelHelper15.m$9((var2 - 0.35F) / 0.12F);
         var4.x = ModelHelper2.m$c(var4.x, 66.0F, var3);
         var4.out = ModelHelper2.m$c(var4.out, 16.0F, var3);
         var4.twist = ModelHelper2.m$c(var4.twist, 0.0F, var3);
         var4.elbow = ModelHelper2.m$c(var4.elbow, 34.0F + 10.0F * var5, var3);
         var4.wristX = ModelHelper2.m$c(var4.wristX, 0.0F, var3);
         var4.wristZ = ModelHelper2.m$c(var4.wristZ, 16.0F * var5, var3);
         this.h[1] = ModelHelper2.m$c(this.h[1], 88.0F, var3);
         this.n[1] = ModelHelper2.m$c(this.n[1], 8.0F + 62.0F * var5, var3);
         var1.chestX += 4.0F * var3;
         var1.headX += 6.0F * var3;
         var1.headZ += 7.0F * var3;
      }
   }

   private void X(ModelHelper2.NestedLC var1, float var2, float var3) {
      if (!(var3 <= 0.001F)) {
         float var5 = ModelHelper15.m$7(var2, 0.25F, 0.8F);
         float var6 = ModelHelper15.m$7(var2, 1.1F, 0.8F);
         var1.headZ += (24.0F * var5 - 24.0F * var6) * var3;
         var1.neckZ += (8.0F * var5 - 8.0F * var6) * var3;
         var1.chestZ += (-4.0F * var5 + 4.0F * var6) * var3;
         var1.headX -= 4.0F * (var5 + var6) * var3;
         int var7 = 0;

         while (var7 < 2) {
            k(var1.arms[var7], var3 * 0.6F, 10.0F, 12.0F, 0.0F, 20.0F, 0.0F);
            var7++;
            if (false) {
               break;
            }
         }
      }
   }

   private void B(ModelHelper2.NestedLC var1, float var2, float var3) {
      if (!(var3 <= 0.001F)) {
         float var5 = ModelHelper15.m$9((var2 - 0.3F) / 0.7F) * (1.0F - ModelHelper15.m$9((var2 - 2.2F) / 0.6F));
         float var6 = (float)Math.sin(Math.max(0.0F, var2 - 1.0F) * (float) Math.PI * 2.0F * 1.3F) * 5.0F * var5;
         float var7 = var3 * var5;
         this.k(0, var7, 96.0F + var6, 8.0F, 0.0F, 4.0F, 24.0F);
         var1.hipYaw -= 14.0F * var7;
         var1.chestX -= 8.0F * var7;
         var1.hipX += 0.7F * var7;
         var1.hipPitch -= 6.0F * var7;
         int var8 = 0;

         while (var8 < 2) {
            k(var1.arms[var8], var7, 20.0F, 50.0F, 0.0F, 14.0F, 0.0F);
            var8++;
            if (false) {
               break;
            }
         }
      }
   }

   private void a(ModelHelper2.NestedLC var1, float var2, float var3) {
      if (!(var3 <= 0.001F)) {
         float var4 = ModelHelper15.m$9((var2 - 0.15F) / 0.18F) * (1.0F - ModelHelper15.m$9((var2 - 0.62F) / 0.22F));
         float var5 = ModelHelper15.m$9(var2 / 0.15F) * (1.0F - ModelHelper15.m$9((var2 - 0.78F) / 0.2F));
         this.k(var1, 0, var4, var3 * var5);
      }
   }

   private void l(ModelHelper2.NestedLC var1, float var2, float var3) {
      if (!(var3 <= 0.001F)) {
         float var5 = var3 * ModelHelper15.m$9(var2 / 0.15F) * (1.0F - ModelHelper15.m$9((var2 - 1.05F) / 0.25F));
         float var6 = 0.0F;
         float var7 = 0.0F;

         for (int var8 = 0; var8 < 3; var8++) {
            float var9 = ModelHelper15.m$2((var2 - 0.15F - var8 * 0.3F) / 0.26F);
            if (var9 > var6) {
               var6 = var9;
               var7 = var8;
            }
         }

         float var10 = ModelHelper2.m$c(70.0F, ModelHelper2.m$c(18.0F, 48.0F, var7 / 2.0F), var6);
         float var11 = ModelHelper2.m$c(36.0F, ModelHelper2.m$c(56.0F, 92.0F, var7 / 2.0F), var6);
         this.k(1, var5, var10, var11, 16.0F, ModelHelper2.m$c(108.0F, 6.0F, var6), -30.0F);
         var1.hipYaw += (24.0F + 22.0F * var6) * var5;
         var1.chestY -= (10.0F + 12.0F * var6) * var5;
         var1.chestZ += (6.0F + 10.0F * var6) * var5;
         var1.hipX += 0.9F * var5;
         var1.hipY -= 0.3F * var5;
         k(var1.arms[0], var5, 40.0F, 10.0F, 10.0F, 108.0F, 0.0F);
         k(var1.arms[1], var5, 20.0F, 34.0F, 0.0F, 40.0F, 0.0F);
      }
   }

   private void b(ModelHelper2.NestedLC var1, float var2, float var3) {
      if (!(var3 <= 0.001F)) {
         float var4 = ModelHelper15.m$9((var2 - 0.1F) / 0.42F);
         float var5 = ModelHelper15.m$9((var2 - 0.62F) / 0.16F);
         float var6 = var3 * ModelHelper15.m$9(var2 / 0.12F) * (1.0F - ModelHelper15.m$9((var2 - 0.85F) / 0.2F));
         float var7 = ModelHelper2.m$c(0.0F, 116.0F, var4) * (1.0F - var5) + 18.0F * var5;
         float var8 = ModelHelper2.m$c(30.0F, 6.0F, var4) * (1.0F - var5) + 4.0F * var5;
         this.k(0, var6, var7, var8, 0.0F, 6.0F + 10.0F * var5, -28.0F);
         var1.chestX += (8.0F * var4 * (1.0F - var5) - 12.0F * var5) * var6;
         var1.hipPitch += 4.0F * var4 * (1.0F - var5) * var6;
         var1.hipX += 0.8F * var6 * (1.0F - var5);
         float var9 = ModelHelper15.m$7(var2, 0.74F, 0.4F);
         var1.hipY -= 1.2F * var9 * var3;
         k(var1.arms[1], var6, 36.0F, 22.0F, 0.0F, 90.0F, 0.0F);
         k(var1.arms[0], var6, 20.0F * (1.0F - var5), 40.0F, 0.0F, 50.0F, 0.0F);
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var5 = ModelHelper15.m$9((var3 - 0.5F) / 0.3F) * (1.0F - ModelHelper15.m$9((var3 - 2.9F) / 0.4F));
         float var6 = (float)Math.sin(var3 * (float) Math.PI * 2.0F * 4.5F) * var5;
         var2.hipYaw += 6.0F * var4;
         var2.hipRoll += 4.0F * var4;
         var2.hipX -= 0.5F * var4;
         var2.chestY -= 4.0F * var4;
         var2.chestX += (5.0F + 3.0F * var5 + 1.5F * var6) * var4;
         var2.headX += (6.0F + 8.0F * var5) * var4;
         var2.headZ -= 6.0F * var4;
         ModelHelper2.NestedLD var7 = var2.legs[1];
         var7.forward += 1.4F * var4;
         var7.out += 0.3F * var4;
         var7.kneeOut += 4.0F * var4;
         var7.footPitch -= 18.0F * var4;
         var7.up += 0.3F * var4;
         k(var2.arms[1], var4, -8.0F, 54.0F, 85.0F, 100.0F, 0.0F);
         var2.arms[1].wristZ = ModelHelper2.m$c(var2.arms[1].wristZ, -46.0F, var4);
         this.n[1] = ModelHelper2.m$c(this.n[1], 30.0F, var4);
         k(var2.arms[0], var4, 52.0F + 2.0F * var6, 40.0F, 30.0F, 142.0F, 0.0F);
         var2.arms[0].wristZ = ModelHelper2.m$c(var2.arms[0].wristZ, 34.0F, var4);
         this.n[0] = ModelHelper2.m$c(this.n[0], 34.0F, var4);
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
}
