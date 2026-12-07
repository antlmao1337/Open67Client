package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.MissingModelAsset;
import com.sixtyseven.skins.model.ModelHelper10;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.NoBone;
import java.util.Map;
import java.util.WeakHashMap;

public final class BonnieSkinModel extends ModelHelper16 {
   private static final String G = "/assets/sixtyseven/models/skins/bonnie.s67";
   private static final float L = 8.4F;
   private final ModelHelper2 w = new ModelHelper2();
   private final ModelHelper2.NestedLC t = new ModelHelper2.NestedLC();
   private int W;
   private int o;
   private int e;
   private final int[] E = new int[2];
   private final int[] q = new int[2];
   private final int[] y = new int[2];
   private final int[] U = new int[2];
   private final int[] f = new int[2];
   private final int[][] Y = new int[2][3];
   private final int[][] Q = new int[2][6];
   private final int[][] Z = new int[2][2];
   private static final int m = 0;
   private static final int N = 1;
   private static final int I = 2;
   private static final int v = 3;
   private static final int R = 4;
   private static final int K = 5;
   private static final int h = 6;
   private static final int z = 8;
   private final BonnieSkinModel.NestedLA p = new BonnieSkinModel.NestedLA();
   private final float[] n = new float[1];
   private final Map<ModelHelper8.NestedLA, float[]> D = new WeakHashMap<>();
   private static final float[] u = new float[]{0.25F, 22.0F, 0.55F, -10.0F, 0.8F, 14.0F, 1.25F, 0.0F};
   private static final float[] F = new float[]{0.25F, 12.0F, 0.55F, -6.0F, 0.8F, 4.0F, 1.25F, 0.0F};
   private static final float[] s = new float[]{0.25F, -4.0F, 0.8F, 6.0F, 1.25F, 0.0F};
   private static final float[] S = new float[]{
      0.3F, 48.0F, 0.42F, -6.0F, 0.55F, 0.0F, 0.95F, 44.0F, 1.06F, -4.0F, 1.2F, 0.0F
   };
   private static final float[] A = new float[]{0.35F, 1.0F, 0.6F, 0.2F, 0.85F, 1.0F, 1.15F, 0.3F, 1.7F, 0.0F};
   private static final float[] J = new float[]{0.25F, 1.0F, 0.5F, -0.6F, 0.9F, 0.8F, 1.6F, 0.0F};
   private static final float[] x = new float[]{0.0F, 0.0F, 0.1F, -0.25F, 0.2F, 1.0F, 1.3F, 1.0F, 1.55F, 0.0F};
   private static final float[] C = new float[]{0.17F, 1.0F, 1.32F, 0.0F};
   private static final float[] V = new float[]{0.18F, 1.0F, 1.45F, 0.6F, 1.6F, 0.25F, 1.75F, 0.0F};
   private static final float[] i = new float[]{2.25F, 1.0F, 2.45F, 0.0F};

   public BonnieSkinModel() {
      super(
         "bonnie",
         "Bonnie",
         ModelHelper16.EnumLA.CHARACTERS,
         "The guitarist bunny from Five Nights at Freddy's: stiff, twitchy, and he will jump you."
      );
      ModelHelper2.NestedLE var1 = this.w.style;
      var1.stride = 8.2F;
      var1.lift = 1.7F;
      var1.bob = 0.42F;
      var1.bounce = 0.0F;
      var1.sway = 0.45F;
      var1.roll = 3.5F;
      var1.twist = 4.5F;
      var1.lean = 4.0F;
      var1.armSwing = 15.0F;
      var1.armOut = 4.0F;
      var1.elbow = 6.0F;
      var1.elbowSwing = 5.0F;
      var1.heelToe = 11.0F;
      var1.stance = 0.2F;
      var1.steady = 0.92F;
      var1.runStride = 11.5F;
      var1.runLift = 3.3F;
      var1.runBob = 1.15F;
      var1.runLean = 17.0F;
      var1.runArmSwing = 32.0F;
      var1.runElbow = 34.0F;
      var1.runTwist = 6.0F;
      var1.crouchDrop = 3.0F;
      var1.crouchLean = 7.0F;
      var1.crouchKneeOut = 6.0F;
      var1.squash = 3.9F;
      var1.tuck = 0.6F;
      var1.flail = 0.3F;
      var1.breath = 0.0F;
      var1.weightShift = 0.3F;
   }

   @Override
   public int m$4() {
      return 1024;
   }

   @Override
   public float m$b() {
      return 0.9F;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/bonnie.s67");
      NoBone var3 = var1.m$f();
      ModelHelper2 var4 = this.w;
      var4.hips = k(var3, "bip_pelvis");
      var4.chest = k(var3, "bip_spine_0");
      var4.neck = k(var3, "bip_neck");
      var4.head = k(var3, "bip_head");
      this.W = k(var3, "bip_jaw");
      this.o = k(var3, "bip_endoJaw");
      this.e = k(var3, "bip_bowtie");
      String[] var5 = new String[]{"R", "L"};
      String[] var6 = new String[]{"index", "middle", "pinky"};
      int var7 = 0;

      while (var7 < 2) {
         String var8 = var5[var7];
         var4.thigh[var7] = k(var3, "bip_hip_" + var8);
         var4.shin[var7] = k(var3, "bip_knee_" + var8);
         var4.foot[var7] = k(var3, "bip_foot_" + var8);
         var4.arm[var7] = this.E[var7] = k(var3, "bip_upperArm_" + var8);
         var4.fore[var7] = k(var3, "bip_lowerArm_" + var8);
         var4.hand[var7] = k(var3, "bip_hand_" + var8);
         this.q[var7] = k(var3, "bip_shoulderPad_" + var8);
         this.y[var7] = k(var3, "bip_eye_" + var8);
         this.U[var7] = k(var3, "bip_eyeLid_0_" + var8);
         this.f[var7] = k(var3, "bip_eyeLid_1_" + var8);
         int var9 = 0;

         while (var9 < 3) {
            this.Y[var7][var9] = k(var3, "bip_ear_" + var9 + "_" + var8);
            var9++;
            if (false) {
               break;
            }
         }

         var9 = 0;

         while (true) {
            if (var9 < 3) {
               this.Q[var7][var9 * 2] = k(var3, "bip_" + var6[var9] + "_0_" + var8);
               this.Q[var7][var9 * 2 + 1] = k(var3, "bip_" + var6[var9] + "_1_" + var8);
               var9++;
               if (true) {
                  continue;
               }
            }

            this.Z[var7][0] = k(var3, "bip_thumb_0_" + var8);
            this.Z[var7][1] = k(var3, "bip_thumb_1_" + var8);
            var7++;
            if (false) {
               return;
            }
            break;
         }
      }
   }

   private static int k(NoBone var0, String var1) {
      for (int var3 = 0; var3 < var0.m$1(); var3++) {
         String var4 = var0.names[var3];
         if (var4.length() > var1.length() + 1
            && var4.startsWith(var1)
            && var4.charAt(var1.length()) == '_'
            && Character.isDigit(var4.charAt(var1.length() + 1))) {
            return var3;
         }
      }

      throw new IllegalArgumentException("No bone " + var1);
   }

   @Override
   public int m$1(boolean var1) {
      this.m$f();
      return this.E[var1 ? 0 : 1];
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (!var2.firstPerson) {
         ModelHelper2 var4 = this.w;
         ModelHelper2.NestedLC var5 = this.t;
         BonnieSkinModel.NestedLA var6 = this.p;
         var6.clear();
         var4.m$d(var1);
         if (var2.emote) {
            var4.m$j(var2, var5);
            var4.m$k(var1, var2, var5);

            for (int var12 = 0; var12 < 2; var12++) {
               if (var2.m$4(var12 == 0)) {
                  var6.claw[var12] = 1.0F;
               }
            }

            var6.jaw = 0.12F + 0.12F * Math.abs(k(var2.time, 6.0F, 3));
            this.k(var1, var2, var6);
         } else {
            var5.clear();
            float var7 = var2.walkPos;
            var2.walkPos = this.k(var2);
            var4.m$6(var2, var5);
            float var8 = ModelHelper2.m$3(var2.move / 0.8F) * (1.0F - var2.airborne) * (1.0F - var2.crouch);
            this.l(var2, var5, var6, var8 * (1.0F - var2.sprint));
            this.k(var2, var5, var6, var8 * var2.sprint);
            this.X(var2, var5, var6, var2.crouch * (1.0F - var2.airborne));
            var2.walkPos = var7;
            var4.m$8(var2, var5);
            this.b(var2, var5, var6, var2.hurt);
            float var9 = ModelHelper2.m$3(var2.showOff);
            float var10 = k(var2.m$h(0), -80.0F, 80.0F) * (1.0F - 0.85F * var9);
            float var11 = k(var2.m$g(0), -55.0F, 55.0F) * (1.0F - 0.85F * var9);
            var5.look = 0.0F;
            var5.headY = var5.headY + var2.memory.m$1(this, 1, var10, var2.time, 6.5F, 0.62F);
            var5.headX = var5.headX + var2.memory.m$1(this, 0, var11, var2.time, 6.5F, 0.62F);
            var6.eyeY = var6.eyeY + k(var10 * 0.22F, -12.0F, 12.0F);
            var6.eyeX = var6.eyeX + k(var11 * 0.2F, -10.0F, 10.0F);
            this.X(var2, var5, var6);
            this.k(var2, var5, var6);
            var4.m$g(var5);
            var4.m$h(var2, var5);
            this.b(var2, var5, var6);
            var4.m$7(var2, var5);
            var6.jaw = Math.max(var6.jaw, 0.45F * ModelHelper15.m$2(Math.min(1.0F, var2.attack * 1.3F)));
            var6.headX = var5.headX + var5.chestX + var5.hipPitch;
            var6.headY = var5.headY + var5.chestY + var5.hipYaw;
            var6.headZ = var5.headZ + var5.chestZ + var5.hipRoll;
            var4.m$k(var1, var2, var5);
            this.k(var1, var2, var5);
            this.k(var1, var2, var6);
         }
      }
   }

   private float k(ModelHelper8 var1) {
      float[] var2 = this.D.computeIfAbsent(var1.memory, var1x -> new float[]{var1.walkPos, var1.walkPos});
      float var3 = var1.walkPos - var2[0];
      var2[0] = var1.walkPos;
      if (var3 > 0.0F && var3 < 4.0F) {
         var2[1] += var3 * ModelHelper2.m$c(ModelHelper2.m$c(0.58F, 0.84F, var1.sprint), 1.0F, var1.crouch);
      }

      return var2[1];
   }

   private void l(ModelHelper8 var1, ModelHelper2.NestedLC var2, BonnieSkinModel.NestedLA var3, float var4) {
      if (!(var4 <= 0.001F)) {
         var2.hipY -= 0.65F * var4;
         float var6 = k(var1.phase()) * var4;
         var2.hipY -= 0.6F * var6;
         var2.chestX -= 1.6F * var6;
         var2.headX -= 2.4F * var6;
         var3.jolt += var6;
         float var7 = var1.phase();
         var2.chestZ = var2.chestZ + 2.2F * (float)Math.sin(var7) * var4;
         var2.chestX -= 3.0F * var4;
         var2.headX -= 5.0F * var4;
         var3.eyeX += 6.0F * var4;
         int var8 = 0;

         while (var8 < 2) {
            ModelHelper2.NestedLA var9 = var2.arms[var8];
            var9.x += 5.0F * var4;
            var9.out -= 0.5F * var4;
            var3.claw[var8] = var3.claw[var8] + 0.2F * var4;
            var8++;
            if (false) {
               break;
            }
         }
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, BonnieSkinModel.NestedLA var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var6 = var1.phase();
         float var7 = k(var6) * var4;
         var2.hipY -= 1.1F * var4;
         var2.chestX -= (4.0F + 5.0F * var7) * var4;
         var2.chestZ = var2.chestZ + 3.5F * (float)Math.sin(var6) * var4;
         var2.hipY -= 0.6F * var7;
         float var8 = (float)Math.max(0.0, Math.cos(var6));
         var2.hipY -= 0.35F * var7 * var8;
         var2.headX += 2.0F * var4 - 3.0F * var7;
         var2.headZ = var2.headZ - 3.0F * (float)Math.sin(var6) * var4;
         var3.jolt += 1.3F * var7;
         var3.jaw = Math.max(var3.jaw, (0.12F + 0.14F * var7) * var4);
         var3.shake += 0.12F * var4;
         var3.earBack += 12.0F * var4;
         int var9 = 0;

         while (var9 < 2) {
            ModelHelper2.NestedLA var10 = var2.arms[var9];
            var10.x += 14.0F * var4;
            var10.out += 3.0F * var4;
            var3.claw[var9] = var3.claw[var9] + 0.45F * var4;
            var9++;
            if (false) {
               break;
            }
         }
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, BonnieSkinModel.NestedLA var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var6 = ModelHelper2.m$3(var1.move / 0.24F);
         float var7 = var1.phase();
         int var8 = 0;

         while (var8 < 2) {
            ModelHelper2.NestedLA var9 = var2.arms[var8];
            var9.x += 10.0F * var4;
            var9.elbow -= 18.0F * var4;
            var9.out -= 2.0F * var4;
            var3.claw[var8] = var3.claw[var8] + 0.5F * var4;
            ModelHelper2.NestedLD var10 = var2.legs[var8];
            float var11 = var7 + (var8 == 0 ? 0.0F : (float) Math.PI);
            var10.up = var10.up + Math.max(0.0F, (float)Math.sin(var11)) * 0.5F * var6 * var4;
            var10.footPitch *= 1.0F - 0.6F * var4;
            var8++;
            if (false) {
               break;
            }
         }

         float var12 = (float)Math.sin(k(var1.time, 2.5F) * 0.85F);
         var2.headY += 22.0F * var12 * var4;
         var2.headX -= 6.0F * var4;
         var3.eyeY += 8.0F * var12 * var4;
         var3.wide += 0.25F * var4;
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, BonnieSkinModel.NestedLA var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var5 = var4 * var4;
         float var6 = ModelHelper10.m$0((int)Math.floor(var1.time * 0.7F), 5, 67) < 0.5F ? -1.0F : 1.0F;
         var2.headZ += 16.0F * var6 * var5;
         var2.headY += 10.0F * var6 * var5;
         var3.jaw = Math.max(var3.jaw, 0.55F * var4);
         var3.shake += 0.8F * var4;
         var3.shut = Math.max(var3.shut, var4 > 0.25F && k(var1.time, 14.0F, 9) > 0.1F ? 1.0F : 0.0F);
         var3.jolt += var4;
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, BonnieSkinModel.NestedLA var3) {
      float var6;
      label64: {
         float var5 = var1.airborne * (1.0F - var1.swim) * (1.0F - var1.fly) * (1.0F - var1.ride);
         if (var5 > 0.001F) {
            var6 = ModelHelper2.m$3(-var1.verticalSpeed / 0.35F);

            for (int var7 = 0; var7 < 2; var7++) {
               ModelHelper2.NestedLA var8 = var2.arms[var7];
               var8.out -= 6.0F * var5;
               var8.elbow *= 1.0F - 0.6F * var5;
               var3.claw[var7] = var3.claw[var7] + 0.3F * var5;
               if (false) {
                  break label64;
               }
            }

            float var10 = ModelHelper15.m$9((var1.air - 0.6F) / 0.4F) * var6 * var5;
            if (var10 > 0.001F) {
               int var12 = 0;

               label53: {
                  while (var12 < 2) {
                     ModelHelper2.NestedLA var9 = var2.arms[var12];
                     var9.x = ModelHelper2.m$c(var9.x, 75.0F, var10);
                     var9.out = ModelHelper2.m$c(var9.out, 30.0F, var10);
                     var9.elbow = ModelHelper2.m$c(var9.elbow, 8.0F, var10);
                     if (false) {
                        break label53;
                     }

                     var3.claw[var12] = var3.claw[var12] + 0.5F * var10;
                     var12++;
                     if (false) {
                        break;
                     }
                  }

                  var3.jaw = Math.max(var3.jaw, 0.6F * var10 + 0.15F * var10 * k(var1.time, 16.0F, 4));
                  var3.shake += 0.6F * var10;
                  var3.wide += var10;
               }

               var3.earBack += 25.0F * var10;
            }
         }

         var6 = ModelHelper2.m$9(var1) * (0.35F + 0.65F * var1.impact);
      }

      if (var6 > 0.001F) {
         var3.jaw = Math.max(var3.jaw, 0.35F * var6 * var1.impact);
         var3.jolt += 2.2F * var6;
         var3.shut = Math.max(var3.shut, var6 > 0.55F && var1.impact > 0.4F ? 1.0F : 0.0F);
      }

      var3.earBack = var3.earBack + 28.0F * Math.max(var1.fly, var1.swim);
      if (var1.sleep > 0.001F) {
         var3.shut = Math.max(var3.shut, var1.sleep);
         var3.jaw = Math.max(var3.jaw, 0.16F * var1.sleep);
         var3.droop = var3.droop + var1.sleep;
      }

      if (var1.dying > 0.0F) {
         float var11 = 1.0F - ModelHelper15.m$9((var1.dying - 0.35F) / 0.5F);
         var3.shake += 1.3F * var11;
         var3.jaw = Math.max(
            var3.jaw, 0.6F * ModelHelper15.m$9(var1.dying / 0.3F) + 0.25F * var11 * k(var1.time, 18.0F, 6)
         );
         var3.shut = Math.max(var3.shut, ModelHelper15.m$9((var1.dying - 0.55F) / 0.25F));
         var3.droop = var3.droop + ModelHelper15.m$9((var1.dying - 0.4F) / 0.6F);
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, BonnieSkinModel.NestedLA var3) {
      float var5 = var1.time;
      float var6 = 1.0F - 0.6F * ModelHelper2.m$3(var1.move / 0.8F);
      var2.headY = var2.headY + 0.7F * k(var5, 9.0F, 11) * var6;
      var2.headX = var2.headX + 0.5F * k(var5, 8.0F, 12) * var6;
      var2.headZ = var2.headZ + 0.4F * k(var5, 7.0F, 13) * var6;
      int var7 = 0;

      while (var7 < 2) {
         var2.arms[var7].x = var2.arms[var7].x + 0.5F * k(var5, 6.0F, 14 + var7);
         var2.arms[var7].out = var2.arms[var7].out + 0.35F * k(var5, 5.0F, 16 + var7);
         var7++;
         if (false) {
            break;
         }
      }

      float var13 = 3.1F;
      int var8 = (int)Math.floor(var5 / var13);
      float var9 = var5 - var8 * var13 - ModelHelper10.m$0(var8, 1, 67) * 2.2F;
      if (ModelHelper10.m$0(var8, 2, 67) < 0.55F && var9 > 0.0F && var9 < 0.5F) {
         float var10 = ModelHelper15.m$9(var9 / 0.05F) * (1.0F - ModelHelper15.m$9((var9 - 0.3F) / 0.08F));
         float var11 = ModelHelper10.m$0(var8, 3, 67) * 2.0F - 1.0F;
         float var12 = (1.0F - var1.airborne) * (1.0F - ModelHelper2.m$3(var1.showOff)) * (1.0F - var1.sleep);
         var2.headZ += 5.0F * var11 * var10 * var12;
         var2.headY += 4.0F * var11 * var10 * var12;
         var3.flick[var11 < 0.0F ? 0 : 1] = var3.flick[var11 < 0.0F ? 0 : 1] + 18.0F * var10 * var12;
      }

      float var14 = ModelHelper15.m$0(var5, 5.2F, 67);
      var3.shut = Math.max(var3.shut, ModelHelper15.m$9((var14 - 0.25F) / 0.3F));
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, BonnieSkinModel.NestedLA var3) {
      if (var1.showOff > 0.0F) {
         float var9 = var1.showOffTime % 8.4F;
         float var10 = ModelHelper2.m$3(var1.showOff);
         this.k(var1, var2, var3, var9, k(var9, 0.0F, 3.05F, 0.3F, 0.45F, 4) * var10);
         this.a(var1, var2, var3, var9 - 2.95F, k(var9, 2.95F, 5.5F, 0.08F, 0.12F, 1) * var10);
         this.b(var1, var2, var3, var9 - 5.3F, ModelHelper15.m$b(var9, 5.3F, 8.4F, 0.06F, 0.4F) * var10);
      } else {
         float var5 = (1.0F - var1.airborne)
            * (1.0F - var1.crouch)
            * (1.0F - var1.swim)
            * (1.0F - var1.ride)
            * (1.0F - var1.sleep)
            * (1.0F - var1.fly);
         float var6 = var1.idle * var5 * (var1.dying > 0.0F ? 0 : 1);
         if (!(var6 <= 0.001F)) {
            int var7 = ModelHelper15.m$5(var1.still, 3.0F, 6.5F, 4, 1987, this.n);
            float var8 = this.n[0];
            switch (var7) {
               case 0:
                  this.k(var2, var3, var8, ModelHelper15.m$b(var8, 0.0F, 1.8F, 0.05F, 0.1F) * var6);
                  break;
               case 1:
                  this.X(var2, var3, var8, ModelHelper15.m$b(var8, 0.0F, 1.9F, 0.1F, 0.2F) * var6);
                  break;
               case 2:
                  this.l(var1, var2, var3, var8, k(var8, 0.0F, 4.6F, 0.15F, 0.1F, 1) * var6);
                  break;
               case 3:
                  this.X(var1, var2, var3, var8, ModelHelper15.m$b(var8, 0.0F, 2.2F, 0.05F, 0.2F) * var6);
            }
         }
      }
   }

   private void k(ModelHelper2.NestedLC var1, BonnieSkinModel.NestedLA var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         var1.headZ = var1.headZ + k(var3, 0.045F, u) * var4;
         var1.headY = var1.headY + k(var3, 0.045F, F) * var4;
         var1.headX = var1.headX + k(var3, 0.045F, s) * var4;
         var1.chestZ = var1.chestZ - k(var3, 0.06F, u) * 0.08F * var4;
         var2.shut = Math.max(var2.shut, ModelHelper15.m$b(var3, 0.25F, 0.36F, 0.02F, 0.03F) * var4);
         var2.jaw = Math.max(var2.jaw, 0.18F * ModelHelper15.m$b(var3, 0.55F, 0.75F, 0.03F, 0.05F) * var4);
      }
   }

   private void X(ModelHelper2.NestedLC var1, BonnieSkinModel.NestedLA var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         var2.flick[1] = var2.flick[1] + k(var3, 0.04F, S) * var4;
         var1.headZ = var1.headZ - 5.0F * ModelHelper15.m$b(var3, 0.2F, 1.4F, 0.06F, 0.15F) * var4;
         var1.headY = var1.headY + 3.0F * ModelHelper15.m$b(var3, 0.2F, 1.4F, 0.06F, 0.15F) * var4;
         var2.eyeY = var2.eyeY + 10.0F * ModelHelper15.m$b(var3, 0.25F, 1.3F, 0.05F, 0.1F) * var4;
      }
   }

   private void l(ModelHelper8 var1, ModelHelper2.NestedLC var2, BonnieSkinModel.NestedLA var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var6 = k((var4 - 0.2F) / 1.9F, 7) * (1.0F - ModelHelper15.m$9((var4 - 3.9F) / 0.09F));
         var2.headY += 34.0F * var6 * var5;
         var2.headX -= 7.0F * var6 * var5;
         var2.headZ += 9.0F * var6 * var5;
         var2.chestY += 4.0F * var6 * var5;
         float var7 = ModelHelper15.m$9((var4 - 1.4F) / 0.15F) * (1.0F - ModelHelper15.m$9((var4 - 3.9F) / 0.1F));
         var3.wide += var7 * var5;
         var3.pin += var7 * var5;
         var3.eyeX += 6.0F * var6 * var5;
         var3.eyeY += 6.0F * var6 * var5;
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, BonnieSkinModel.NestedLA var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper15.m$b(var4, 0.2F, 1.9F, 0.04F, 0.08F);
         var3.jaw = Math.max(var3.jaw, (0.3F + 0.3F * Math.abs(k(var4, 13.0F, 8))) * var6 * var5);
         var3.shake += 0.55F * var6 * var5;
         var3.shut = Math.max(var3.shut, var6 > 0.5F && k(var4, 9.0F, 10) > 0.55F ? var5 : 0.0F);
         ModelHelper2.NestedLA var7 = var2.arms[0];
         float var8 = k(var4, 0.05F, A);
         var7.x += 30.0F * var8 * var5;
         var7.out += 12.0F * var8 * var5;
         var7.elbow += 25.0F * var8 * var5;
         var3.claw[0] = var3.claw[0] + 0.7F * var8 * var5;
         var2.headZ = var2.headZ + 10.0F * k(var4, 0.04F, J) * var5;
      }
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, BonnieSkinModel.NestedLA var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var6 = var4 * 4.4F;
         int var7 = (int)Math.floor(var6);
         float var8 = var6 - var7;
         float var9 = ModelHelper15.m$9(var8 * 5.0F);
         float var10 = var7 % 2 == 0 ? var9 : 1.0F - var9;
         int var11 = var7 / 8;
         float var12 = var11 == 0 ? 0.0F : (var11 % 2 == 0 ? -1 : 1);
         float var13 = ModelHelper2.m$c(
            var12, var11 % 2 == 0 ? 1.0F : -1.0F, ModelHelper15.m$9((var6 - var11 * 8) * 4.0F)
         );
         var2.headX -= (2.0F + 6.0F * var10) * var5;
         var2.headZ += 7.0F * var13 * var5;
         var2.chestZ -= 2.5F * var13 * var5;
         var2.hipX += 0.4F * var13 * var5;
         ModelHelper2.NestedLA var14 = var2.arms[1];
         float var15 = ModelHelper10.m$0(var7 / 4, 31, 67);
         var14.x = ModelHelper2.m$c(var14.x, 38.0F + 8.0F * var15, var5);
         var14.out = ModelHelper2.m$c(var14.out, 32.0F, var5);
         var14.elbow = ModelHelper2.m$c(var14.elbow, 52.0F, var5);
         var14.twist = ModelHelper2.m$c(var14.twist, 8.0F, var5);
         var14.wristX = ModelHelper2.m$c(var14.wristX, -12.0F, var5);
         ModelHelper2.NestedLA var16 = var2.arms[0];
         float var17 = var10 * 2.0F - 1.0F;
         var16.x = ModelHelper2.m$c(var16.x, 22.0F + 5.0F * var17, var5);
         var16.out = ModelHelper2.m$c(var16.out, -2.0F, var5);
         var16.elbow = ModelHelper2.m$c(var16.elbow, 66.0F - 12.0F * var17, var5);
         var16.twist = ModelHelper2.m$c(var16.twist, 38.0F, var5);
         var16.wristX = ModelHelper2.m$c(var16.wristX, 14.0F * var17, var5);
         var3.claw[1] = var3.claw[1] + 0.55F * var5;
         var3.claw[0] = var3.claw[0] + 0.35F * var5;
         float var18 = ModelHelper10.m$0(var7, 21, 67) > 0.3F ? 0.2F + 0.35F * ModelHelper10.m$0(var7, 22, 67) : 0.0F;
         var3.jaw = Math.max(
            var3.jaw, var18 * ModelHelper15.m$9(var8 * 6.0F) * (1.0F - ModelHelper15.m$9((var8 - 0.55F) * 5.0F)) * var5
         );
         ModelHelper2.NestedLD var19 = var2.legs[0];
         var19.footPitch += 16.0F * (1.0F - var10) * var5;
         var19.up += 0.25F * (1.0F - var10) * var5;
         var3.eyeY += 8.0F * var13 * var5;
         var3.jolt = var3.jolt + 0.4F * (var7 % 2 == 0 ? 1.0F - ModelHelper15.m$9(var8 * 3.0F) : 0.0F) * var5;
      }
   }

   private void a(ModelHelper8 var1, ModelHelper2.NestedLC var2, BonnieSkinModel.NestedLA var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var7 = ModelHelper15.m$9(var4 / 0.07F);
         float var8 = k((var4 - 0.5F) / 1.7F, 8);
         var2.headY += -46.0F * var7 * (1.0F - var8) * var5;
         var2.headX -= (3.0F + 6.0F * var8) * var5;
         var2.headZ += 11.0F * var8 * var5;
         var2.chestY -= 6.0F * var7 * (1.0F - var8) * var5;
         var3.eyeY -= 10.0F * var7 * (1.0F - var8) * var5;
         var3.eyeX += 7.0F * var8 * var5;
         float var9 = ModelHelper15.m$9((var4 - 1.8F) / 0.12F);
         var3.wide += var9 * var5;
         var3.pin += var9 * var5;
         int var10 = 0;

         while (var10 < 2) {
            var3.claw[var10] = var3.claw[var10] + 0.5F * k((var4 - 0.6F) / 1.8F, 5) * var5;
            var10++;
            if (false) {
               break;
            }
         }
      }
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, BonnieSkinModel.NestedLA var3, float var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var7 = k(var4, 0.07F, x);
         float var8 = Math.max(0.0F, var7);
         float var9 = Math.max(0.0F, -var7) * 4.0F;
         float var10 = var8 * ModelHelper15.m$9((1.4F - var4) / 0.15F) * var5;
         var2.hipZ -= 3.4F * var8 * var5;
         var2.hipY -= (1.2F * var8 + 0.4F * var9) * var5;
         var2.chestX += (6.0F * var9 - 20.0F * var8) * var5;
         var2.headX += (14.0F * var8 - 4.0F * var9) * var5;
         ModelHelper2.NestedLD var11 = var2.legs[0];
         var11.forward += 3.2F * var8 * var5;
         var11.up = var11.up + 2.2F * ModelHelper15.m$b(var4, 0.18F, 0.32F, 0.05F, 0.07F) * var5;
         var2.legs[1].forward -= 0.6F * var8 * var5;
         var2.legs[1].kneeOut += 6.0F * var8 * var5;
         var3.shake += 2.2F * var10;
         var2.chestZ = var2.chestZ + 3.0F * k(var1.time, 20.0F, 41) * var10;
         var2.chestY = var2.chestY + 3.0F * k(var1.time, 18.0F, 42) * var10;
         float var12 = k(var4, 0.08F, V);
         int var13 = 0;

         while (var13 < 2) {
            ModelHelper2.NestedLA var14 = var2.arms[var13];
            var14.x = ModelHelper2.m$c(var14.x, 92.0F + 4.0F * k(var1.time, 16.0F, 43 + var13) * var10, var12 * var5);
            var14.out = ModelHelper2.m$c(var14.out, 26.0F, var12 * var5);
            var14.elbow = ModelHelper2.m$c(var14.elbow, 22.0F, var12 * var5);
            var14.twist = ModelHelper2.m$c(var14.twist, -10.0F, var12 * var5);
            var3.claw[var13] = var3.claw[var13] + var12 * var5;
            var13++;
            if (false) {
               break;
            }
         }

         float var15 = k(var4, 0.05F, C);
         var3.jaw = Math.max(var3.jaw, (var15 * 0.88F + 0.12F * var15 * Math.abs(k(var1.time, 22.0F, 44))) * var5);
         var3.wide = var3.wide + Math.max(var8, var15) * var5;
         var3.pin = var3.pin + Math.max(var8, var15) * 0.6F * var5;
         var3.earBack += 20.0F * var8 * var5;
         float var16 = k(var4, 0.045F, i);
         var2.headZ -= 12.0F * var16 * var5;
         var2.headY += 6.0F * var16 * var5;
      }
   }

   private void k(NoBone var1, ModelHelper8 var2, ModelHelper2.NestedLC var3) {
      float var5 = var3.hipPitch + var3.spineX + var3.chestX;
      float var6 = var3.hipRoll + var3.spineZ + var3.chestZ;
      int var7 = 0;

      while (var7 < 2) {
         float var8 = var7 == 0 ? -1.0F : 1.0F;
         ModelHelper2.NestedLA var9 = var3.arms[var7];
         int var10 = var7 == 0 ? 2 : 3;
         float var11 = ModelHelper2.m$3(var9.vanilla);
         float var12 = ModelHelper2.m$c(var9.x, var2.m$g(var10) - var5, var11);
         float var13 = ModelHelper2.m$c(var8 * var9.out, var2.m$i(var10) - var6, var11);
         float var14 = Math.max(0.0F, var8 * var13 - this.w.style.armOut);
         var1.m$c(this.q[var7], k(var12, -60.0F, 120.0F) * 0.3F, 0.0F, var8 * var14 * 0.45F);
         var7++;
         if (false) {
            break;
         }
      }
   }

   private void k(NoBone var1, ModelHelper8 var2, BonnieSkinModel.NestedLA var3) {
      float var5 = var2.time;
      if (var3.shake > 0.001F) {
         float var6 = Math.min(2.5F, var3.shake);
         int var7 = this.w.head;
         var1.m$c(
            var7, 3.2F * k(var5, 22.0F, 51) * var6, 4.0F * k(var5, 19.0F, 52) * var6, 3.5F * k(var5, 24.0F, 53) * var6
         );
      }

      float var23 = ModelHelper2.m$3(var3.jaw);
      var1.m$c(this.W, -34.0F * var23, 0.0F, 0.0F);
      var1.m$c(this.o, -28.0F * var23, 0.0F, 0.0F);
      float var24 = ModelHelper2.m$3(var3.shut);
      float var8 = ModelHelper2.m$3(var3.wide) * (1.0F - var24);
      int var9 = 0;

      while (var9 < 2) {
         var1.m$c(this.U[var9], -36.0F * var24 + 30.0F * var8, 0.0F, 0.0F);
         var1.m$c(this.f[var9], 32.0F * var24 - 16.0F * var8, 0.0F, 0.0F);
         var9++;
         if (false) {
            break;
         }
      }

      float var25 = 9 * ModelHelper15.m$6(var5, 3.7F, 67);
      float var10 = var2.memory.m$1(this, 2, k(var3.eyeX, -16.0F, 16.0F), var5, 13.0F, 0.85F);
      float var11 = var2.memory.m$1(this, 3, k(var3.eyeY + var25, -22.0F, 22.0F), var5, 13.0F, 0.85F);
      float var12 = 1.0F - 0.2F * ModelHelper2.m$3(var3.pin);
      int var13 = 0;

      while (var13 < 2) {
         var1.m$c(this.y[var13], var10, var11, 0.0F);
         var1.scale(this.y[var13], var12);
         var13++;
         if (false) {
            break;
         }
      }

      float var26 = var3.headX - var2.memory.m$1(this, 4, var3.headX, var5, 5.0F, 0.4F);
      float var14 = var3.headY - var2.memory.m$1(this, 5, var3.headY, var5, 5.0F, 0.4F);
      float var15 = var3.headZ - var2.memory.m$1(this, 6, var3.headZ, var5, 5.0F, 0.4F);
      float var16 = ModelHelper2.m$3(var3.droop);

      for (int var17 = 0; var17 < 2; var17++) {
         float var18 = var17 == 0 ? 1.0F : -1.0F;
         float var19 = var3.earBack + var3.flick[var17] + 10.0F * var3.jolt - 0.5F * var26 - 12.0F * var16;
         float var20 = 16.0F * var16 - 0.4F * var15 * var18 + 0.15F * var14 * var18;
         var19 = var2.memory.m$1(this, 8 + var17 * 2, var19, var5, 7.0F, 0.35F);
         var20 = var2.memory.m$1(this, 8 + var17 * 2 + 1, var20, var5, 6.0F, 0.4F);
         float[] var21 = new float[]{0.45F, 0.3F, 0.35F};
         int var22 = 0;

         while (var22 < 3) {
            var1.m$c(this.Y[var17][var22], var19 * var21[var22], 0.0F, var18 * var20 * var21[var22]);
            var22++;
            if (false) {
               break;
            }
         }
      }

      for (int var27 = 0; var27 < 2; var27++) {
         float var29 = ModelHelper2.m$3(var3.claw[var27]);
         float var31 = var27 == 0 ? 1.0F : -1.0F;
         int var33 = 0;

         while (var33 < 3) {
            var1.m$c(this.Q[var27][var33 * 2], 0.0F, 0.0F, var31 * 42.0F * var29);
            var1.m$c(this.Q[var27][var33 * 2 + 1], 0.0F, 0.0F, var31 * 48.0F * var29);
            var33++;
            if (false) {
               break;
            }
         }

         var1.m$c(this.Z[var27][0], 0.0F, 0.0F, var31 * 14.0F * var29);
         var1.m$c(this.Z[var27][1], 0.0F, 0.0F, var31 * 20.0F * var29);
      }

      float var28 = 2.0F * var3.jolt * (float)Math.sin(var5 * 31.0F)
         + 2.0F * k(var5, 20.0F, 61) * Math.min(1.0F, var3.shake);
      var1.m$c(this.e, 0.0F, 0.0F, var28);
   }

   private static float k(float var0) {
      float var1 = (float)((var0 % Math.PI + Math.PI) % Math.PI / Math.PI);
      return Math.min(1.0F, 1.75F * (float)(Math.exp(-var1 * 7.0F) * (1.0 - Math.exp(-var1 * 35.0F))));
   }

   private static float k(float var0, float var1, int var2) {
      float var3 = var0 * var1;
      int var4 = (int)Math.floor(var3);
      float var5 = ModelHelper10.m$0(var4, 7, var2) * 2.0F - 1.0F;
      float var6 = ModelHelper10.m$0(var4 + 1, 7, var2) * 2.0F - 1.0F;
      return var5 + (var6 - var5) * ModelHelper15.m$9((var3 - var4) * 3.0F);
   }

   private static float k(float var0, float var1) {
      float var2 = var0 * var1;
      int var3 = (int)Math.floor(var2);
      return (var3 + ModelHelper15.m$9((var2 - var3) * 3.0F)) / var1;
   }

   private static float k(float var0, int var1) {
      if (var0 <= 0.0F) {
         return 0.0F;
      } else if (var0 >= 1.0F) {
         return 1.0F;
      } else {
         float var2 = var0 * var1;
         int var3 = (int)var2;
         return (var3 + ModelHelper15.m$9((var2 - var3) * 3.0F)) / var1;
      }
   }

   private static float k(float var0, float var1, float var2, float var3, float var4, int var5) {
      return !(var0 <= var1) && !(var0 >= var2) ? k((var0 - var1) / var3, var5) * k((var2 - var0) / var4, var5) : 0.0F;
   }

   private static float k(float var0, float var1, float[] var2) {
      float var4 = 0.0F;
      byte var5 = 0;

      while (var5 < var2.length) {
         var4 += (var2[var5 + 1] - var4) * ModelHelper15.m$9((var0 - var2[var5]) / var1);
         var5 += 2;
         if (false) {
            break;
         }
      }

      return var4;
   }

   private static float k(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static final class NestedLA {
      float jaw;
      float shut;
      float wide;
      float pin;
      float eyeX;
      float eyeY;
      float shake;
      float earBack;
      final float[] flick = new float[2];
      float droop;
      float jolt;
      final float[] claw = new float[2];
      float headX;
      float headY;
      float headZ;

      void clear() {
         this.jaw = this.shut = this.wide = this.pin = this.eyeX = this.eyeY = this.shake = 0.0F;
         this.earBack = this.droop = this.jolt = 0.0F;
         this.flick[0] = this.flick[1] = 0.0F;
         this.claw[0] = this.claw[1] = 0.12F;
         this.headX = this.headY = this.headZ = 0.0F;
      }
   }
}
