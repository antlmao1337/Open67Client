package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.MissingModelAsset;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.ModelRecord;
import com.sixtyseven.skins.model.NoBone;
import java.util.ArrayList;

public final class GhostAzraelSkinModel extends ModelHelper16 {
   private static final String U = "/assets/sixtyseven/models/skins/ghost_azrael.s67";
   private static final float y = (float) Math.PI;
   private static final int E = 0;
   private static final int w = 1;
   private static final int x = 2;
   private static final int e = 3;
   private static final int N = 4;
   private static final int C = 5;
   private static final float[] S = new float[]{0.25F, 0.3F, 0.35F, 0.42F, 0.5F};
   private static final float[] A = new float[]{0.55F, 0.72F, 0.82F, 0.88F, 0.92F};
   private static final float[] o = new float[]{0.9F, 1.0F, 1.0F, 1.0F, 1.0F};
   private static final float[] i = new float[]{0.85F, 0.0F, 1.0F, 1.0F, 1.0F};
   private static final float[] u = new float[]{0.9F, 0.0F, 0.0F, 1.0F, 1.0F};
   private static final float[] h = new float[]{0.0F, -0.2F, -0.2F, -0.22F, -0.25F};
   private final ModelHelper2 Q = new ModelHelper2();
   private final ModelHelper2.NestedLC I = new ModelHelper2.NestedLC();
   private final GhostAzraelSkinModel.NestedLA m = new GhostAzraelSkinModel.NestedLA();
   private final float[] p = new float[1];
   private int F;
   private final int[] P = new int[2];
   private final int[] f = new int[2];
   private final int[] q = new int[2];
   private final int[][][] K = new int[2][5][3];
   private final int[] W = new int[2];
   private final int[] J = new int[2];
   private final int[] s = new int[2];
   private final int[][] M = new int[2][2];
   private final int[][] L = new int[2][2];
   private final ModelRecord[][] D = new ModelRecord[2][5];
   private int[][] V;
   private final float[] t = new float[2];
   private final float[] Y = new float[2];
   private final float[] Z = new float[2];
   private final ModelRecord[] v = new ModelRecord[2];
   private final ModelRecord[] R = new ModelRecord[2];
   private final ModelRecord[] z = new ModelRecord[2];
   private float G;
   private float n;

   public GhostAzraelSkinModel() {
      super(
         "ghost_azrael",
         "Ghost (Azrael)",
         ModelHelper16.EnumLA.CHARACTERS,
         "Ghost in the Azrael look: skull mask, hood and torn poncho. Moves like a Call of Duty operator. Model by Xeniophases."
      );
      ModelHelper2.NestedLE var1 = this.Q.style;
      var1.tuck = 0.85F;
      var1.flail = 0.3F;
      var1.squash = 4.4F;
      var1.breath = 0.8F;
   }

   @Override
   public int m$4() {
      return 1024;
   }

   @Override
   public int m$1(boolean var1) {
      this.m$f();
      return this.Q.arm[var1 ? 0 : 1];
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/ghost_azrael.s67");
      NoBone var3 = var1.m$f();
      ModelHelper2 var4 = this.Q;
      var4.hips = k(var3, "ValveBiped.Bip01_Pelvis");
      var4.spine = k(var3, "ValveBiped.Bip01_Spine1");
      var4.chest = k(var3, "ValveBiped.Bip01_Spine2");
      this.F = k(var3, "ValveBiped.Bip01_Spine4");
      var4.neck = k(var3, "ValveBiped.Bip01_Neck1");
      var4.head = k(var3, "ValveBiped.Bip01_Head1");

      for (int var5 = 0; var5 < 2; var5++) {
         String var6 = "ValveBiped.Bip01_" + (var5 == 0 ? "R" : "L") + "_";
         String var7 = var5 == 0 ? "ri" : "le";
         var4.thigh[var5] = k(var3, var6 + "Thigh");
         var4.shin[var5] = k(var3, var6 + "Calf");
         var4.foot[var5] = k(var3, var6 + "Foot");
         this.q[var5] = k(var3, var6 + "Toe0");
         this.P[var5] = k(var3, var6 + "Clavicle");
         var4.arm[var5] = k(var3, var6 + "UpperArm");
         var4.fore[var5] = k(var3, var6 + "Forearm");
         var4.hand[var5] = k(var3, var6 + "Hand");
         this.f[var5] = k(var3, var6 + "Wrist");
         this.K[var5][0] = new int[]{k(var3, var6 + "Finger0"), k(var3, var6 + "Finger01"), k(var3, var6 + "Finger02")};
         int var8 = 1;

         while (var8 < 5) {
            this.K[var5][var8] = new int[]{
               k(var3, var6 + "Finger" + var8),
               k(var3, var6 + "Finger" + var8 + "1"),
               k(var3, var6 + "Finger" + var8 + "2")
            };
            var8++;
            if (false) {
               break;
            }
         }

         this.W[var5] = k(var3, "j_eyeball_" + var7);
         this.J[var5] = k(var3, "j_eye_lid_top_" + var7);
         this.s[var5] = k(var3, "j_eye_lid_bot_" + var7);
         var8 = 0;

         while (var8 < 2) {
            this.M[var5][var8] = k(var3, "j_eyelash_top_" + var7 + "_" + (var8 + 1));
            this.L[var5][var8] = k(var3, "j_eyelash_bot_" + var7 + "_" + (var8 + 1));
            var8++;
            if (false) {
               break;
            }
         }
      }

      ArrayList<int[]> var13 = new ArrayList<>();

      for (int var14 = 0; var14 < var3.m$1(); var14++) {
         if (var3.names[var14].startsWith("j_cosmetic_cape") && var3.m$3(var14) == this.F) {
            ArrayList<Integer> var18 = new ArrayList<>();
            int var24 = var14;

            while (var24 >= 0) {
               var18.add(var24);
               int var9 = -1;

               for (int var10 = var24 + 1; var10 < var3.m$1(); var10++) {
                  if (var3.m$3(var10) == var24 && var3.names[var10].startsWith("j_cosmetic_cape")) {
                     var9 = var10;
                     break;
                  }
               }

               var24 = var9;
            }

            var13.add(var18.stream().mapToInt(Integer::intValue).toArray());
         }
      }

      this.V = var13.toArray(new int[0][]);

      for (int var15 = 0; var15 < 2; var15++) {
         int var19 = 0;

         while (var19 < 5) {
            int[] var25 = this.K[var15][var19];
            ModelRecord var27 = var3.m$4(var25[1]).sub(var3.m$4(var25[0]));
            ModelRecord var29 = var3.m$4(var25[2]).sub(var3.m$4(var25[1]));
            ModelRecord var11 = var27.cross(var29);
            this.D[var15][var19] = var11.len() > 0.001F * var27.len() * var29.len() ? var11.norm() : null;
            var19++;
            if (false) {
               break;
            }
         }

         for (int var20 = 0; var20 < 5; var20++) {
            if (this.D[var15][var20] == null) {
               this.D[var15][var20] = this.D[var15][2] != null
                  ? this.D[var15][2]
                  : new ModelRecord(0.0F, 0.0F, var15 == 0 ? 1.0F : -1.0F);
            }
         }
      }

      int var16 = 0;

      while (var16 < 2) {
         ModelRecord var21 = var3.m$4(var4.arm[var16]);
         ModelRecord var26 = var3.m$4(var4.fore[var16]);
         ModelRecord var28 = var3.m$4(var4.hand[var16]);
         this.t[var16] = var26.dist(var21);
         this.Y[var16] = var28.dist(var26);
         ModelRecord var30 = var26.sub(var21).norm();
         ModelRecord var31 = var28.sub(var26).norm();
         this.v[var16] = var30;
         this.Z[var16] = (float)Math.toDegrees(Math.acos(Math.max(-1.0F, Math.min(1.0F, var30.dot(var31)))));
         ModelRecord var12 = new ModelRecord(1.0F, 0.0F, 0.0F);
         this.R[var16] = var12.sub(var30.mul(var12.dot(var30))).norm();
         this.z[var16] = var30.cross(this.R[var16]);
         var16++;
         if (false) {
            break;
         }
      }

      ModelRecord var17 = var3.m$4(var4.thigh[0]);
      ModelRecord var22 = var3.m$4(var4.foot[0]);
      this.G = var22.dist(var3.m$4(var4.shin[0])) + var17.dist(var3.m$4(var4.shin[0]));
      this.n = var22.z() - var17.z();
   }

   private static int k(NoBone var0, String var1) {
      for (int var3 = 0; var3 < var0.m$1(); var3++) {
         String var4 = var0.names[var3];
         if (var4.equals(var1)
            || var4.startsWith(var1 + "_")
               && var4.length() > var1.length() + 1
               && var4.substring(var1.length() + 1).chars().allMatch(Character::isDigit)) {
            return var3;
         }
      }

      throw new IllegalStateException("Ghost has no bone " + var1);
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (!var2.firstPerson) {
         ModelHelper2 var4 = this.Q;
         ModelHelper2.NestedLC var5 = this.I;
         GhostAzraelSkinModel.NestedLA var6 = this.m;
         var6.clear();
         var4.m$d(var1);
         if (var2.emote) {
            var4.m$j(var2, var5);
            var4.m$k(var1, var2, var5);

            for (int var7 = 0; var7 < 2; var7++) {
               if (var2.m$4(var7 == 0)) {
                  k(var6, var7, A, 1.0F);
               }
            }

            this.k(var1, var2, var5, var6);
         } else {
            var5.clear();
            this.l(var2, var5, var6);
            var4.m$0(var2, var5);
            this.k(var2, var5, var6);
            this.B(var2, var5, var6);
            this.X(var2, var5, var6);
            this.O(var2, var5, var6);
            var4.m$8(var2, var5);
            this.b(var2, var5, var6);
            this.a(var2, var5, var6);
            var4.m$g(var5);
            var4.m$h(var2, var5);
            this.k(var2, var6);
            var4.m$7(var2, var5);
            var4.m$k(var1, var2, var5);
            this.k(var1, var2, var5, var6);
         }
      }
   }

   private void l(ModelHelper8 var1, ModelHelper2.NestedLC var2, GhostAzraelSkinModel.NestedLA var3) {
      float var5 = var1.time;
      float var6 = var1.crouch;
      float var7 = var1.sprint * (1.0F - var6);
      float var8 = ModelHelper2.m$3(var1.move / ModelHelper2.m$c(0.8F, 0.24F, var6));
      float var9 = var8 * (1.0F - var1.airborne);
      float var10 = 1.0F - Math.min(1.0F, var8 * 3.0F);
      float var11 = var1.phase();
      var2.steady = 0.85F;
      float var12 = (float)Math.sin(var5 * 1.45F);
      var2.breath = (0.5F + 0.5F * var12) * ModelHelper2.m$c(0.8F, 0.3F, var9);
      var2.chestX += 0.7F * var12 * var10;
      float var13 = (float)Math.sin(var5 * 0.5F + 0.5F * (float)Math.sin(var5 * 0.19F));
      float var14 = var10 * (1.0F - var6);
      var2.hipX += 0.3F * var13 * var14;
      var2.hipRoll += 1.3F * var13 * var14;
      var2.chestZ -= 1.0F * var13 * var14;
      var2.hipY -= 0.35F * var14;
      var2.hipYaw += 6.0F * var14;
      var2.chestY -= 5.0F * var14;
      var2.legs[1].forward += 0.9F * var14;
      var2.legs[0].forward -= 0.5F * var14;
      int var15 = 0;

      while (var15 < 2) {
         var2.legs[var15].out += 0.5F * var14;
         var2.legs[var15].turnOut += 5.0F * var14;
         var15++;
         if (false) {
            break;
         }
      }

      float var29 = ModelHelper2.m$c(ModelHelper2.m$c(0.45F, 0.62F, var7), 0.4F, var6);
      float var16 = ModelHelper2.m$c(ModelHelper2.m$c(15.5F, 16.0F, var7), 16.0F, var6) * var9;
      float var17 = ModelHelper2.m$c(ModelHelper2.m$c(1.6F, 4.2F, var7), 2.2F, var6) * var9;
      float var18 = -var16 * var29 / (1.0F - var29) * 0.8F;
      float var19 = 0.0F;
      int var20 = 0;

      while (var20 < 2) {
         ModelHelper2.NestedLD var21;
         float var23;
         label30: {
            var21 = var2.legs[var20];
            float var22 = k(var11 + (var20 == 0 ? 0.0F : (float) Math.PI), var29);
            if (var22 < var29) {
               float var24 = var22 / var29;
               var21.forward = var21.forward + k(-var16 / 2.0F, var16 / 2.0F, var18, var18, var24);
               float var25 = (float)Math.pow(Math.sin((float) Math.PI * var24), ModelHelper2.m$c(1.3F, 0.8F, var7));
               float var26 = (float)Math.max(0.0, Math.sin((float) Math.PI * Math.min(1.0F, var24 * 1.7F))) * var7;
               var21.up += var25 * var17 + var26 * 2.2F * var9;
               var21.forward -= var26 * 3.2F * var9 * (1.0F - var24);
               var21.footPitch = var21.footPitch
                  + (
                        -24.0F * (1.0F - ModelHelper15.m$9(var24 / 0.35F)) * (1.0F - var24)
                           + 16.0F * ModelHelper15.m$2((var24 - 0.55F) / 0.5F)
                     )
                     * var9;
               var23 = 1.0F - ModelHelper15.m$9(var24 / 0.15F) + ModelHelper15.m$9((var24 - 0.85F) / 0.15F);
               if (true) {
                  break label30;
               }
            }

            float var34 = (var22 - var29) / (1.0F - var29);
            var21.forward = var21.forward + ModelHelper2.m$c(var16 / 2.0F, -var16 / 2.0F, var34);
            var21.footPitch = var21.footPitch
               + (8.0F * (1.0F - ModelHelper15.m$9(var34 / 0.2F)) - 20.0F * ModelHelper15.m$9((var34 - 0.72F) / 0.28F))
                  * var9;
            var23 = 1.0F;
         }

         float var35 = Math.min(this.G * 0.92F, Math.abs(var21.forward - this.n));
         var19 = Math.max(var19, var23 * (this.G - (float)Math.sqrt(this.G * this.G - var35 * var35)));
         var21.kneeOut = var21.kneeOut + ModelHelper2.m$c(3.0F, 9.0F, var6) * var9;
         var21.out += 0.3F * var9 + 0.7F * var6;
         var21.turnOut += 4.0F * var9 + 6.0F * var6;
         var20++;
         if (false) {
            break;
         }
      }

      float var30 = ModelHelper2.m$c(ModelHelper2.m$c(0.8F, 1.1F, var7), 4.6F, var6);
      float var31 = var1.memory.m$1(this, 3, Math.max(0.0F, var19 - var30) * var9, var5, 7.0F, 0.8F);
      var2.hipY = var2.hipY - (var31 + ModelHelper2.m$c(0.8F, 1.1F, var7) * var9);
      var2.hipY = var2.hipY + 0.6F * Math.max(0.0F, (float)Math.cos(2.0F * var11)) * var7 * var9;
      float var32 = (float)Math.cos(var11);
      float var33 = (float)Math.sin(var11);
      var2.hipX = var2.hipX + ModelHelper2.m$c(0.45F, 0.25F, var7) * var33 * var9;
      var2.hipRoll = var2.hipRoll + ModelHelper2.m$c(2.5F, 1.5F, var7) * var33 * var9;
      var2.chestZ -= 1.4F * var33 * var9;
      float var36 = ModelHelper2.m$c(ModelHelper2.m$c(4.0F, 10.0F, var7), 5.0F, var6) * var9;
      var2.hipYaw += var36 * var32;
      var2.chestY = var2.chestY - var36 * ModelHelper2.m$c(1.25F, 1.5F, var7) * var32;
      var2.chestX = var2.chestX - ModelHelper2.m$c(4.0F, 13.0F, var7) * var9;
      var2.hipPitch = var2.hipPitch - ModelHelper2.m$c(2.0F, 6.0F, var7) * var9;
      var2.headX = var2.headX + ModelHelper2.m$c(2.0F, 8.0F, var7) * var9;
      if (var6 > 0.0F) {
         var2.hipY -= 3.8F * var6;
         var2.hipZ += 0.7F * var6;
         var2.hipPitch -= 10.0F * var6;
         var2.chestX -= 9.0F * var6;
         var2.headX += 12.0F * var6;
      }

      float var37 = (1.0F - var1.showOff) * (1.0F - var1.airborne) * (1.0F - var7);
      int var38 = ModelHelper15.m$6(var5, 3.1F, 61);
      float var27 = ModelHelper2.m$c(ModelHelper2.m$c(26.0F, 12.0F, var9), 22.0F, var6) * var37;
      float var28 = var1.memory.m$1(this, 1, var38 * var27, var5, 1.9F, 0.85F);
      var2.headY += var28;
      var2.chestY += var28 * 0.15F;
      var3.lookX = var3.lookX + var1.memory.m$1(this, 2, var38 * var37, var5, 6.0F, 0.8F) * 0.8F;
   }

   private void k(ModelHelper8 var1, ModelHelper2.NestedLC var2, GhostAzraelSkinModel.NestedLA var3) {
      float var4 = ModelHelper2.m$3(var1.move / 0.24F);
      float var5 = var1.crouching && var4 < 0.25F && var1.onGround ? 1.0F : 0.0F;
      var5 *= (1.0F - var1.swim)
         * (1.0F - var1.ride)
         * (1.0F - var1.fly)
         * (1.0F - var1.sleep)
         * (var1.dying > 0.0F ? 0 : 1);
      float var6 = ModelHelper2.m$3(var1.memory.m$1(this, 0, var5, var1.time, 2.6F, 0.95F))
         * var1.crouch
         * (1.0F - var1.airborne);
      var3.kneel = var6;
      if (!(var6 <= 0.001F)) {
         var2.hipY = ModelHelper2.m$c(var2.hipY, -7.9F, var6);
         var2.hipZ = ModelHelper2.m$c(var2.hipZ, 0.8F, var6);
         var2.hipX = ModelHelper2.m$c(var2.hipX, 0.0F, var6);
         var2.hipPitch = ModelHelper2.m$c(var2.hipPitch, -3.0F, var6);
         var2.hipYaw = ModelHelper2.m$c(var2.hipYaw, 10.0F, var6);
         var2.hipRoll = ModelHelper2.m$c(var2.hipRoll, 0.0F, var6);
         var2.chestX = ModelHelper2.m$c(var2.chestX, -9.0F, var6);
         var2.chestY = ModelHelper2.m$c(var2.chestY, -9.0F, var6);
         var2.headX = ModelHelper2.m$c(var2.headX, 9.0F, var6);
         ModelHelper2.NestedLD var7 = var2.legs[0];
         var7.forward = ModelHelper2.m$c(var7.forward, -6.6F, var6);
         var7.up = ModelHelper2.m$c(var7.up, 0.9F, var6);
         var7.out = ModelHelper2.m$c(var7.out, 0.2F, var6);
         var7.footPitch = ModelHelper2.m$c(var7.footPitch, -62.0F, var6);
         var7.kneeOut = ModelHelper2.m$c(var7.kneeOut, 4.0F, var6);
         var7.turnOut = ModelHelper2.m$c(var7.turnOut, 0.0F, var6);
         ModelHelper2.NestedLD var8 = var2.legs[1];
         var8.forward = ModelHelper2.m$c(var8.forward, 6.2F, var6);
         var8.up = ModelHelper2.m$c(var8.up, 0.0F, var6);
         var8.out = ModelHelper2.m$c(var8.out, 0.6F, var6);
         var8.footPitch = ModelHelper2.m$c(var8.footPitch, 0.0F, var6);
         var8.kneeOut = ModelHelper2.m$c(var8.kneeOut, 12.0F, var6);
         var8.turnOut = ModelHelper2.m$c(var8.turnOut, 8.0F, var6);
         var3.toes[0] = var3.toes[0] + 65.0F * var6;
      }
   }

   private void B(ModelHelper8 var1, ModelHelper2.NestedLC var2, GhostAzraelSkinModel.NestedLA var3) {
      float var4 = Math.max(var1.crouch, var3.kneel);
      float var5 = var1.sprint * (1.0F - var1.crouch);
      float var6 = ModelHelper2.m$3(var1.move / ModelHelper2.m$c(0.8F, 0.24F, var1.crouch));
      float var7 = var6 * (1.0F - var1.airborne);
      float var8 = var1.phase();
      float var9 = (float)Math.sin(2.0F * var8) * var7 * 0.3F;
      float var10 = (float)Math.sin(var1.time * 1.45F) * 0.15F * (1.0F - var7);
      byte var11 = 0;
      byte var12 = 1;
      this.k(var2, var11, k(var11, 2.4F, -6.9F + var9 + var10, 4.6F), k(var11, -0.8F, -0.2F, -0.9F), 1.0F);
      this.k(var2, var12, k(var12, 3.0F, -5.9F + var9 + var10, 6.6F), k(var12, -0.9F, -0.6F, -0.3F), 1.0F);
      this.k(var2, var11, k(var11, 2.3F, -3.8F + var9, 5.2F), k(var11, -1.0F, -0.6F, -0.4F), var4);
      this.k(var2, var12, k(var12, 3.3F, -2.9F + var9, 8.0F), k(var12, -0.8F, -1.0F, 0.0F), var4);
      k(var3, var11, A, 1.0F);
      k(var3, var12, A, 0.85F);
      var3.roll[var12] = var3.roll[var12] + 25.0F * (1.0F - var5);
      if (var5 > 0.001F) {
         float var13 = (float)Math.cos(var8);
         float var14 = (float)Math.cos(2.0F * var8) * 0.35F * var7;
         this.k(var2, var11, k(var11, 2.7F, -2.4F + var14, 3.2F), k(var11, -1.0F, -0.5F, 0.5F), var5);
         ModelHelper2.NestedLA var15 = var2.arms[var12];
         var15.x = ModelHelper2.m$c(var15.x, 12.0F - 52.0F * var13 * var7, var5);
         var15.out = ModelHelper2.m$c(var15.out, 10.0F, var5);
         var15.twist = ModelHelper2.m$c(var15.twist, 8.0F, var5);
         var15.elbow = ModelHelper2.m$c(var15.elbow, 88.0F + 14.0F * var13 * var7, var5);
         k(var3, var12, o, var5 * 0.7F);
         k(var3, var11, o, var5 * 0.5F);
      }
   }

   private void X(ModelHelper8 var1, ModelHelper2.NestedLC var2, GhostAzraelSkinModel.NestedLA var3) {
      float var5 = var1.airborne * (1.0F - var1.swim) * (1.0F - var1.fly);
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper2.m$3(-var1.verticalSpeed / 0.35F);
         float var7 = ModelHelper15.m$9((var1.air - 0.6F) / 0.5F) * var6 * var5;
         float var8 = ModelHelper2.m$3(var1.verticalSpeed / 0.25F);
         ModelHelper2.NestedLD var9 = var2.legs[0];
         ModelHelper2.NestedLD var10 = var2.legs[1];
         var9.up += (3.6F * var8 + 1.6F * (1.0F - var6)) * var5;
         var9.forward += 2.2F * var8 * var5;
         var10.up += (1.8F * var8 + 1.1F * (1.0F - var6)) * var5;
         var10.forward -= 1.4F * var8 * var5;
         var2.chestX -= 5.0F * var8 * var5;
         var2.arms[1].out += 8.0F * var5;
         var2.arms[0].out += 4.0F * var5;
         if (var7 > 0.001F) {
            int var11 = 0;

            while (true) {
               if (var11 >= 2) {
                  var2.chestX += 4.0F * var7;
                  break;
               }

               ModelHelper2.NestedLA var12 = var2.arms[var11];
               float var13 = (float)Math.sin(var1.time * 5.0F + var11 * 2.2F);
               var12.x = ModelHelper2.m$c(var12.x, 32.0F + 10.0F * var13, var7);
               var12.out = ModelHelper2.m$c(var12.out, 42.0F + 8.0F * var13, var7);
               var12.twist = ModelHelper2.m$c(var12.twist, 0.0F, var7);
               var12.elbow = ModelHelper2.m$c(var12.elbow, 40.0F, var7);
               k(var3, var11, h, var7 * 0.6F);
               if (false) {
                  break;
               }

               var11++;
            }
         }
      }
   }

   private void O(ModelHelper8 var1, ModelHelper2.NestedLC var2, GhostAzraelSkinModel.NestedLA var3) {
      float var5 = var1.landed;
      if (!(var5 > 0.95F)) {
         float var6 = Math.max(
            ModelHelper15.m$9((var1.impact - 0.22F) / 0.3F),
            0.7F * var1.sprint * ModelHelper15.m$9((var1.impact - 0.08F) / 0.12F)
         );
         float var7 = ModelHelper2.m$9(var1) * (0.55F + 0.45F * var1.impact) * (1.0F - var6);
         if (var7 > 0.001F) {
            var2.hipY = var2.hipY - this.Q.style.squash * var7;
            var2.hipZ += 0.5F * var7;
            var2.chestX -= 10.0F * var7;
            var2.headX += 6.0F * var7;
            int var8 = 0;

            while (var8 < 2) {
               var2.legs[var8].kneeOut += 8.0F * var7;
               var2.arms[var8].out += 8.0F * var7;
               var8++;
               if (false) {
                  break;
               }
            }
         }

         float var12 = var6 * ModelHelper15.m$9(var5 / 0.07F) * (1.0F - ModelHelper15.m$9((var5 - 0.32F) / 0.6F));
         if (!(var12 <= 0.001F)) {
            var2.hipY = ModelHelper2.m$c(var2.hipY, -6.8F, var12);
            var2.hipZ = ModelHelper2.m$c(var2.hipZ, 0.8F, var12);
            var2.hipPitch = ModelHelper2.m$c(var2.hipPitch, 4.0F, var12);
            var2.hipYaw = ModelHelper2.m$c(var2.hipYaw, 12.0F, var12);
            var2.hipRoll = ModelHelper2.m$c(var2.hipRoll, -4.0F, var12);
            var2.chestX = ModelHelper2.m$c(var2.chestX, -4.0F, var12);
            var2.chestY = ModelHelper2.m$c(var2.chestY, -10.0F, var12);
            var2.headX = ModelHelper2.m$c(var2.headX, 6.0F, var12);
            ModelHelper2.NestedLD var9 = var2.legs[1];
            var9.forward = ModelHelper2.m$c(var9.forward, 8.4F, var12);
            var9.up = ModelHelper2.m$c(var9.up, 0.3F, var12);
            var9.footPitch = ModelHelper2.m$c(var9.footPitch, 24.0F, var12);
            var9.kneeOut = ModelHelper2.m$c(var9.kneeOut, 4.0F, var12);
            ModelHelper2.NestedLD var10 = var2.legs[0];
            var10.forward = ModelHelper2.m$c(var10.forward, -3.2F, var12);
            var10.up = ModelHelper2.m$c(var10.up, 0.5F, var12);
            var10.out = ModelHelper2.m$c(var10.out, 0.8F, var12);
            var10.footPitch = ModelHelper2.m$c(var10.footPitch, -30.0F, var12);
            var10.kneeOut = ModelHelper2.m$c(var10.kneeOut, 34.0F, var12);
            var3.toes[0] = var3.toes[0] + 30.0F * var12;
            ModelHelper2.NestedLA var11 = var2.arms[1];
            var11.x = ModelHelper2.m$c(var11.x, 18.0F, var12);
            var11.out = ModelHelper2.m$c(var11.out, 52.0F, var12);
            var11.twist = ModelHelper2.m$c(var11.twist, -10.0F, var12);
            var11.elbow = ModelHelper2.m$c(var11.elbow, 20.0F, var12);
            k(var3, 1, h, var12);
         }
      }
   }

   private void a(ModelHelper8 var1, ModelHelper2.NestedLC var2, GhostAzraelSkinModel.NestedLA var3) {
      for (int var5 = 0; var5 < 2; var5++) {
         boolean var6 = var5 == 0;
         if (var1.m$7(var6) && !var1.m$0(var6)) {
            var2.arms[var5].x -= 12.0F;
            var2.arms[var5].elbow = var2.arms[var5].elbow - 24.0F * (1.0F - var1.m$e(var6));
         }

         if (var1.m$7(var6) || var1.m$0(var6)) {
            k(var3, var5, A, 1.0F);
         }
      }
   }

   private void k(ModelHelper8 var1, GhostAzraelSkinModel.NestedLA var2) {
      float var4 = Math.max(Math.max(var1.swim, var1.fly), Math.max(var1.sleep, var1.dying > 0.0F ? 1.0F : 0.0F));
      int var5 = 0;

      while (var5 < 2) {
         k(var2, var5, S, var4);
         k(var2, var5, A, var1.ride * (1.0F - var4));
         var2.roll[var5] = var2.roll[var5] * (1.0F - Math.max(var4, var1.ride));
         var5++;
         if (false) {
            break;
         }
      }

      var2.kneel *= 1.0F - var4;
   }

   private void b(ModelHelper8 var1, ModelHelper2.NestedLC var2, GhostAzraelSkinModel.NestedLA var3) {
      if (var1.showOff > 0.0F) {
         float var9 = var1.showOffTime % 9.0F;
         float var10 = var1.showOff;
         this.k(var1, var2, var3, var9, k(var9, 0.0F, 1.55F) * var10);
         this.a(var1, var2, var3, var9 - 1.3F, k(var9, 1.3F, 3.1F) * var10);
         this.l(var1, var2, var3, var9 - 2.9F, k(var9, 2.9F, 4.65F) * var10);
         this.X(var1, var2, var3, var9 - 4.4F, k(var9, 4.4F, 5.8F) * var10);
         this.B(var1, var2, var3, var9 - 5.55F, ModelHelper15.m$b(var9, 5.55F, 7.55F, 0.25F, 0.2F) * var10);
         this.O(var1, var2, var3, var9 - 7.4F, ModelHelper15.m$b(var9, 7.4F, 9.0F, 0.35F, 0.45F) * var10);
      } else {
         float var5 = (1.0F - var1.airborne)
            * (1.0F - var1.crouch)
            * (1.0F - var1.swim)
            * (1.0F - var1.ride)
            * (1.0F - var1.sleep)
            * (1.0F - var1.fly);
         float var6 = var1.idle * var5 * (var1.dying > 0.0F ? 0 : 1);
         if (!(var6 <= 0.001F)) {
            int var7 = ModelHelper15.m$5(var1.still, 3.0F, 7.5F, 5, 61, this.p);
            float var8 = this.p[0];
            switch (var7) {
               case 0:
                  this.k(var1, var2, var3, var8, k(var8, 0.0F, 2.1F) * var6);
                  break;
               case 1:
                  this.a(var1, var2, var3, var8, k(var8, 0.0F, 2.3F) * var6);
                  break;
               case 2:
                  this.l(var1, var2, var3, var8, k(var8, 0.0F, 2.2F) * var6);
                  break;
               case 3:
                  this.b(var1, var2, var3, var8, k(var8, 0.0F, 2.6F) * var6);
                  break;
               case 4:
                  this.r(var1, var2, var3, var8, k(var8, 0.0F, 3.4F) * var6);
            }
         }
      }
   }

   private void k(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, GhostAzraelSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         byte var6 = 0;
         float var7 = ModelHelper15.m$9(var4 / 0.22F);
         float var8 = var5 * var7;
         this.k(
            var2,
            var6,
            k(var6, -4.6F, 4.4F + 0.25F * ModelHelper15.m$2((var4 - 0.15F) / 0.3F), 1.6F),
            k(var6, -1.0F, -0.5F, 0.1F),
            var8
         );
         k(var3, var6, o, var8);
         var3.roll[var6] = var3.roll[var6] + 10.0F * var8;
         var2.chestX += 2.0F * var8;
         var2.chestY -= 4.0F * var8;
         var2.headY *= 1.0F - 0.7F * var8;
         var3.lookX *= 1.0F - var8;
         var3.squint = Math.max(var3.squint, 0.3F * var8);
      }
   }

   private void a(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, GhostAzraelSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         byte var6 = 0;
         float var7 = ModelHelper15.m$9((var4 - 0.75F) / 0.35F);
         ModelRecord var8 = k(var6, 2.4F, 2.2F, 3.7F);
         ModelRecord var9 = k(var6, 1.6F, 1.6F + 0.2F * ModelHelper15.m$2((var4 - 1.1F) / 0.3F), 8.8F);
         this.k(var2, var6, var8.lerp(var9, var7), k(var6, -0.6F, -1.0F, 0.1F + 0.6F * var7), var5);
         k(var3, var6, u, var5 * ModelHelper15.m$9(var4 / 0.3F));
         var3.roll[var6] = var3.roll[var6] + ModelHelper2.m$c(-20.0F, 70.0F, var7) * var5;
         var2.chestY -= 6.0F * var5 * var7;
         var2.headX -= 3.0F * var5 * var7;
         var3.lookX *= 1.0F - var5;
      }
   }

   private void l(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, GhostAzraelSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         byte var6 = 1;
         float var7 = ModelHelper15.m$9(var4 / 0.3F);
         float var8 = ModelHelper15.m$2((var4 - 0.55F) / 0.42F) + ModelHelper15.m$2((var4 - 1.0F) / 0.42F);
         float var9 = var5 * var7;
         ModelRecord var10 = k(var6, 1.2F, 3.4F, 6.2F);
         ModelRecord var11 = k(var6, 1.3F, -0.6F, 8.9F);
         this.k(
            var2, var6, var10.lerp(var11, ModelHelper2.m$3(0.25F + 0.75F * var8)), k(var6, -0.7F, -1.0F, 0.3F), var9
         );
         k(var3, var6, i, var9 * (1.0F - ModelHelper15.m$9((var4 - 0.45F) / 0.15F)));
         k(var3, var6, h, var9 * ModelHelper15.m$9((var4 - 0.45F) / 0.15F));
         var3.roll[var6] = var3.roll[var6] - var3.roll[var6] * var9;
         var2.chestX -= 4.0F * var9 * var8;
         var2.chestY += 8.0F * var9;
         var2.hipYaw -= 3.0F * var9;
         var2.headX -= 2.0F * var9;
         var3.lookX *= 1.0F - var9;
      }
   }

   private void X(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, GhostAzraelSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         byte var6 = 0;
         float var7 = var4 * 2.0F * (float) Math.PI * 1.45F;
         float var8 = 1.3F * ModelHelper15.m$9(var4 / 0.4F);
         this.k(
            var2,
            var6,
            k(var6, 1.4F + var8 * (float)Math.cos(var7), 7.6F, 1.2F + var8 * (float)Math.sin(var7)),
            k(var6, -1.0F, 0.0F, 0.2F),
            var5
         );
         k(var3, var6, i, var5);
         var3.roll[var6] = var3.roll[var6] + 15.0F * var5;
         var3.shrug[var6] = var3.shrug[var6] + 6.0F * var5;
         var2.chestX += 3.0F * var5;
         var2.headX += 4.0F * var5;
         var2.headY *= 1.0F - var5;
         var3.lookX *= 1.0F - var5;
      }
   }

   private void B(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, GhostAzraelSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         byte var7 = 0;
         byte var8 = 1;
         float var9 = ModelHelper15.m$9(var4 / 0.18F) * (1.0F - ModelHelper15.m$9((var4 - 1.65F) / 0.18F));
         int var10 = 0;

         while (var10 < 2) {
            ModelHelper2.NestedLD var11 = var2.legs[var10];
            var11.out = ModelHelper2.m$c(var11.out, -0.45F, var5);
            var11.forward = ModelHelper2.m$c(var11.forward, 0.0F, var5);
            var11.turnOut = ModelHelper2.m$c(var11.turnOut, 8.0F, var5);
            var10++;
            if (false) {
               break;
            }
         }

         var2.hipY = ModelHelper2.m$c(var2.hipY, 0.15F, var5);
         var2.hipYaw = ModelHelper2.m$c(var2.hipYaw, 0.0F, var5);
         var2.hipX = ModelHelper2.m$c(var2.hipX, 0.0F, var5);
         var2.hipRoll = ModelHelper2.m$c(var2.hipRoll, 0.0F, var5);
         var2.chestX = ModelHelper2.m$c(var2.chestX, 3.0F, var5);
         var2.chestY = ModelHelper2.m$c(var2.chestY, 0.0F, var5);
         var2.chestZ = ModelHelper2.m$c(var2.chestZ, 0.0F, var5);
         var2.headY = ModelHelper2.m$c(var2.headY, 0.0F, var5);
         var2.look = ModelHelper2.m$c(var2.look, 0.3F, var5);
         this.k(var2, var8, k(var8, -0.4F, -9.6F, 0.4F), k(var8, -0.3F, 0.0F, -1.0F), var5);
         k(var3, var8, S, var5);
         var3.roll[var8] = var3.roll[var8] - var3.roll[var8] * var5;
         this.k(var2, var7, k(var7, 0.9F, 3.7F, 2.6F), k(var7, -1.0F, -0.3F, 0.15F), var5 * var9);
         this.k(var2, var7, k(var7, -0.3F, -9.6F, 0.4F), k(var7, 0.3F, 0.0F, -1.0F), var5 * (1.0F - var9));
         k(var3, var7, h, var5);
         var3.roll[var7] = ModelHelper2.m$c(var3.roll[var7], 0.0F, var5);
         var2.arms[var7].wristZ += 10.0F * var5 * var9;
         var3.lookX *= 1.0F - var5;
         var3.lookY += 0.2F * var5;
      }
   }

   private void O(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, GhostAzraelSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         byte var6 = 0;
         byte var7 = 1;
         float var8 = ModelHelper15.m$9(var4 / 1.2F);
         this.k(var2, var6, k(var6, -0.6F, -9.5F, 0.6F), k(var6, 0.2F, 0.0F, -1.0F), var5);
         this.k(var2, var7, k(var7, -0.6F, -9.5F, 0.6F), k(var7, 0.2F, 0.0F, -1.0F), var5);
         k(var3, var6, o, 0.6F * var5);
         k(var3, var7, o, 0.6F * var5);
         var3.roll[var6] = var3.roll[var6] * (1.0F - var5);
         var3.roll[var7] = var3.roll[var7] * (1.0F - var5);
         var2.chestX = ModelHelper2.m$c(var2.chestX, -3.0F * var8, var5);
         var2.chestY = ModelHelper2.m$c(var2.chestY, 0.0F, var5);
         var2.headY = ModelHelper2.m$c(var2.headY, 0.0F, var5);
         var2.headX -= 11.0F * var5 * var8;
         var2.headZ += 5.0F * var5 * var8;
         var2.look = ModelHelper2.m$c(var2.look, 0.2F, var5);
         var3.shrug[var6] = var3.shrug[var6] + 3.0F * var5;
         var3.shrug[var7] = var3.shrug[var7] + 3.0F * var5;
         var3.lookX *= 1.0F - var5;
         var3.lookY += 0.9F * var5 * var8;
         var3.squint = Math.max(var3.squint, 0.35F * var5);
      }
   }

   private void b(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, GhostAzraelSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         float var6 = ModelHelper15.m$9(var4 / 0.4F) * (1.0F - ModelHelper15.m$9((var4 - 1.15F) / 0.35F));
         float var7 = ModelHelper15.m$9((var4 - 1.35F) / 0.3F) * (1.0F - ModelHelper15.m$9((var4 - 2.0F) / 0.35F));
         float var8 = var6 - 0.6F * var7;
         var2.headY += 62.0F * var8 * var5;
         var2.chestY += 24.0F * var8 * var5;
         var2.hipYaw += 6.0F * var8 * var5;
         var3.lookX += var8 * var5;
         var3.shrug[1] = var3.shrug[1] + 4.0F * var6 * var5;
      }
   }

   private void r(
      ModelHelper8 var1, ModelHelper2.NestedLC var2, GhostAzraelSkinModel.NestedLA var3, float var4, float var5
   ) {
      if (!(var5 <= 0.001F)) {
         byte var6 = 0;
         byte var7 = 1;
         float var8 = ModelHelper15.m$2((var4 - 0.35F) / 0.35F) + ModelHelper15.m$2((var4 - 0.75F) / 0.35F);
         float var9 = var5 * (1.0F - ModelHelper15.m$9((var4 - 1.35F) / 0.3F));
         this.k(var2, var6, k(var6, 2.2F, -1.4F - 0.9F * var8, 2.7F), k(var6, -1.0F, -0.6F, 0.0F), var9);
         this.k(var2, var7, k(var7, 2.2F, -1.4F - 0.9F * var8, 2.7F), k(var7, -1.0F, -0.6F, 0.0F), var9);
         k(var3, var6, o, var9);
         k(var3, var7, o, var9);
         var3.roll[var7] = var3.roll[var7] * (1.0F - var9);
         var2.chestX += (3.0F * var8 - 1.0F) * var9;
         var3.shrug[var6] = var3.shrug[var6] + 6.0F * var8 * var9;
         var3.shrug[var7] = var3.shrug[var7] + 6.0F * var8 * var9;
         float var10 = var5 * ModelHelper15.m$9((var4 - 1.35F) / 0.3F);
         float var11 = ModelHelper15.m$2((var4 - 1.9F) / 0.9F);
         this.k(var2, var7, k(var7, 1.4F, -1.2F, 2.6F + 0.15F * var11), k(var7, -1.0F, -0.4F, 0.0F), var10);
         k(var3, var7, u, var10);
         var3.roll[var7] = ModelHelper2.m$c(var3.roll[var7], -10.0F, var10);
         var2.headZ -= 9.0F * var10;
         var2.headX -= 6.0F * var10;
         var2.headY -= 10.0F * var10;
         var3.lookX -= 0.6F * var10;
      }
   }

   private void k(NoBone var1, ModelHelper8 var2, ModelHelper2.NestedLC var3, GhostAzraelSkinModel.NestedLA var4) {
      ModelHelper2 var6 = this.Q;
      float var7 = var2.time;
      var1.m$c(var6.chest, -0.4F * var3.chestX, -0.4F * var3.chestY, -0.4F * var3.chestZ);
      var1.m$c(this.F, 0.4F * var3.chestX, 0.4F * var3.chestY, 0.4F * var3.chestZ);
      int var8 = 0;

      label85:
      while (var8 < 2) {
         float var9 = var8 == 0 ? -1.0F : 1.0F;
         ModelHelper2.NestedLA var10 = var3.arms[var8];
         float var11 = var10.vanilla > 0.5F ? 0.0F : this.k(var8, var10);
         float var12 = 16.0F * ModelHelper15.m$9((var11 - 70.0F) / 70.0F) + var4.shrug[var8];
         var1.m$c(this.P[var8], 0.0F, 0.0F, var9 * var12);
         float var13 = var4.roll[var8] * (1.0F - ModelHelper2.m$3(var10.vanilla));
         var1.m$c(var6.hand[var8], 0.0F, -var9 * var13, 0.0F);
         var1.m$c(this.f[var8], 0.5F * var10.wristX, -var9 * var13 * 0.5F, 0.5F * var9 * var10.wristZ);
         float[] var14 = var4.curl[var8];
         int[][] var15 = this.K[var8];
         ModelRecord[] var16 = this.D[var8];
         k(var1, var15[0][0], var16[1], 22.0F * var14[0]);
         k(var1, var15[0][1], var16[0], 30.0F * var14[0]);
         k(var1, var15[0][2], var16[0], 40.0F * var14[0]);
         int var17 = 1;

         while (true) {
            if (var17 < 5) {
               k(var1, var15[var17][0], var16[var17], 75.0F * var14[var17]);
               k(var1, var15[var17][1], var16[var17], 90.0F * var14[var17]);
               k(var1, var15[var17][2], var16[var17], 55.0F * var14[var17]);
               var17++;
               if (true) {
                  continue;
               }
            }

            ModelHelper2.NestedLD var35 = var3.legs[var8];
            var1.m$c(this.q[var8], Math.max(0.0F, -var35.footPitch) * 0.7F + var4.toes[var8], 0.0F, 0.0F);
            var8++;
            if (false) {
               break label85;
            }
            break;
         }
      }

      float var23 = Math.max(ModelHelper15.m$0(var7, 3.8F, 61), Math.max(var2.sleep, var2.dying > 0.0F ? 1.0F : 0.0F));
      float var24 = Math.max(var23, Math.max(var4.squint, var2.hurt * 0.8F));
      float var25 = Math.max(-1.0F, Math.min(1.0F, var4.lookX));
      float var26 = Math.max(-1.0F, Math.min(1.0F, var4.lookY));
      int var27 = 0;

      label73:
      while (var27 < 2) {
         var1.m$9(this.J[var27], 0.0F, -0.13F * var24, 0.02F * var24);
         var1.m$9(this.s[var27], 0.0F, 0.05F * var24, 0.0F);

         for (int var29 = 0; var29 < 2; var29++) {
            var1.m$9(this.M[var27][var29], 0.0F, -0.13F * var24, 0.02F * var24);
            var1.m$9(this.L[var27][var29], 0.0F, 0.05F * var24, 0.0F);
            if (false) {
               continue label73;
            }
         }

         var1.m$c(this.W[var27], -var26 * 14.0F, var25 * 22.0F, 0.0F);
         var27++;
      }

      float var28 = var3.hipPitch + var3.spineX + var3.chestX;
      float var30 = ModelHelper2.m$3(var2.move / ModelHelper2.m$c(0.8F, 0.24F, var2.crouch));
      float var31 = var30 * ModelHelper2.m$c(ModelHelper2.m$c(19.0F, 32.0F, var2.sprint), 16.0F, var2.crouch)
         + 0.35F * var2.capeLean
         + 30.0F * Math.max(0.0F, -var2.verticalSpeed) * var2.airborne;
      var31 *= 1.0F - Math.max(var2.swim, var2.sleep);
      float var33 = var2.memory.m$1(this, 4, -var31 - 0.85F * var28 - 6.0F * var4.kneel, var7, 2.1F, 0.38F);
      float var34 = var2.memory
         .m$1(this, 5, var2.turn * 10.0F - var3.hipRoll * 0.6F + var2.capeLean2 * 0.3F, var7, 1.8F, 0.4F);
      float var36 = (var2.move + var2.sprint) * (1.0F - var2.swim);

      for (int var18 = 0; var18 < this.V.length; var18++) {
         int[] var19 = this.V[var18];
         float var20 = (float)Math.sin(var7 * 8.5F + var18 * 0.35F) * 1.8F * var36;
         int var21 = 0;

         while (var21 < var19.length) {
            float var22 = var21 == 0 ? 0.5F : 0.5F / (var19.length - 1);
            var1.m$c(var19[var21], var33 * var22 + var20 * (var21 == 0 ? 0.3F : 1.0F), 0.0F, var34 * var22);
            var21++;
            if (false) {
               break;
            }
         }
      }
   }

   private float k(int var1, ModelHelper2.NestedLA var2) {
      float var3 = var1 == 0 ? -1.0F : 1.0F;
      float var4 = (float)Math.toRadians(var2.x);
      float var5 = (float)Math.toRadians(var3 * var2.twist);
      float var6 = (float)Math.toRadians(var3 * var2.out);
      float var7 = -((float)Math.cos(var4));
      float var8 = -((float)Math.sin(var4));
      float var9 = var8 * (float)Math.sin(var5);
      float var10 = var8 * (float)Math.cos(var5);
      float var11 = var9 * (float)Math.sin(var6) + var7 * (float)Math.cos(var6);
      return (float)Math.toDegrees(Math.acos(Math.max(-1.0F, Math.min(1.0F, -var11))));
   }

   private void k(ModelHelper2.NestedLC var1, int var2, ModelRecord var3, ModelRecord var4, float var5) {
      if (!(var5 <= 0.001F)) {
         float var7 = this.t[var2];
         float var8 = this.Y[var2];
         float var9 = var3.len();
         if (!(var9 < 1.0E-4F)) {
            ModelRecord var10 = var3.mul(1.0F / var9);
            var9 = Math.max(Math.abs(var7 - var8) + 0.4F, Math.min((var7 + var8) * 0.985F, var9));
            float var11 = (var7 * var7 + var9 * var9 - var8 * var8) / (2.0F * var7 * var9);
            float var12 = (float)Math.sqrt(Math.max(0.0F, 1.0F - var11 * var11));
            ModelRecord var13 = var4.sub(var10.mul(var4.dot(var10)));
            if (var13.len() < 1.0E-4F) {
               var13 = ModelRecord.BACK.sub(var10.mul(ModelRecord.BACK.dot(var10)));
            }

            var13 = var13.norm();
            ModelRecord var14 = var10.mul(var11).add(var13.mul(var12));
            ModelRecord var15 = var10.mul(var9).sub(var14.mul(var7)).norm();
            ModelRecord var16 = var14.cross(var15);
            if (var16.len() < 1.0E-4F) {
               var16 = var14.cross(var13);
            }

            float var28;
            float var29;
            float var30;
            label26: {
               var16 = var16.norm();
               ModelRecord var17 = var14.cross(var16);
               ModelRecord var18 = this.v[var2];
               ModelRecord var19 = this.R[var2];
               ModelRecord var20 = this.z[var2];
               float var21 = var14.x() * var18.x() + var16.x() * var19.x() + var17.x() * var20.x();
               float var22 = var14.y() * var18.x() + var16.y() * var19.x() + var17.y() * var20.x();
               float var23 = var14.y() * var18.y() + var16.y() * var19.y() + var17.y() * var20.y();
               float var24 = var14.y() * var18.z() + var16.y() * var19.z() + var17.y() * var20.z();
               float var25 = var14.z() * var18.x() + var16.z() * var19.x() + var17.z() * var20.x();
               float var26 = var14.z() * var18.y() + var16.z() * var19.y() + var17.z() * var20.y();
               float var27 = var14.z() * var18.z() + var16.z() * var19.z() + var17.z() * var20.z();
               var28 = (float)Math.toDegrees(Math.asin(Math.max(-1.0F, Math.min(1.0F, -var25))));
               if (Math.abs(var25) < 0.9995F) {
                  var29 = (float)Math.toDegrees(Math.atan2(var26, var27));
                  var30 = (float)Math.toDegrees(Math.atan2(var22, var21));
                  if (true) {
                     break label26;
                  }
               }

               var29 = (float)Math.toDegrees(Math.atan2(-var24, var23));
               var30 = 0.0F;
            }

            float var31 = (float)Math.toDegrees(Math.acos(Math.max(-1.0F, Math.min(1.0F, var14.dot(var15)))))
               - this.Z[var2];
            float var32 = var2 == 0 ? -1.0F : 1.0F;
            ModelHelper2.NestedLA var33 = var1.arms[var2];
            var33.x = ModelHelper2.m$c(var33.x, var29, var5);
            var33.twist = ModelHelper2.m$c(var33.twist, var28 * var32, var5);
            var33.out = ModelHelper2.m$c(var33.out, var30 * var32, var5);
            var33.elbow = ModelHelper2.m$c(var33.elbow, var31, var5);
         }
      }
   }

   private static void k(NoBone var0, int var1, ModelRecord var2, float var3) {
      if (!(Math.abs(var3) < 0.01F)) {
         float var5 = var3 * (float) (Math.PI / 180.0);
         float var6 = (float)Math.cos(var5);
         float var7 = (float)Math.sin(var5);
         float var8 = 1.0F - var6;
         float var9 = var2.x();
         float var10 = var2.y();
         float var11 = var2.z();
         float var12 = var8 * var9 * var9 + var6;
         float var13 = var8 * var9 * var10 + var7 * var11;
         float var14 = var8 * var10 * var10 + var6;
         float var15 = var8 * var10 * var11 - var7 * var9;
         float var16 = var8 * var9 * var11 - var7 * var10;
         float var17 = var8 * var10 * var11 + var7 * var9;
         float var18 = var8 * var11 * var11 + var6;
         float var19 = (float)Math.toDegrees(Math.asin(Math.max(-1.0F, Math.min(1.0F, -var16))));
         if (Math.abs(var16) < 0.9995F) {
            var0.m$c(
               var1,
               (float)Math.toDegrees(Math.atan2(var17, var18)),
               var19,
               (float)Math.toDegrees(Math.atan2(var13, var12))
            );
         } else {
            var0.m$c(var1, (float)Math.toDegrees(Math.atan2(-var15, var14)), var19, 0.0F);
         }
      }
   }

   private static ModelRecord k(int var0, float var1, float var2, float var3) {
      return new ModelRecord(var0 == 0 ? var1 : -var1, var2, -var3);
   }

   private static void k(GhostAzraelSkinModel.NestedLA var0, int var1, float[] var2, float var3) {
      if (!(var3 <= 0.001F)) {
         float[] var5 = var0.curl[var1];
         int var6 = 0;

         while (var6 < 5) {
            var5[var6] = ModelHelper2.m$c(var5[var6], var2[var6], Math.min(1.0F, var3));
            var6++;
            if (false) {
               break;
            }
         }
      }
   }

   private static float k(float var0, float var1) {
      float var2 = (var0 - (float) Math.PI) / (float) (Math.PI * 2) + var1;
      return var2 - (float)Math.floor(var2);
   }

   private static float k(float var0, float var1, float var2, float var3, float var4) {
      float var5 = var4 * var4;
      float var6 = var5 * var4;
      return (2.0F * var6 - 3.0F * var5 + 1.0F) * var0
         + (var6 - 2.0F * var5 + var4) * var2
         + (-2.0F * var6 + 3.0F * var5) * var1
         + (var6 - var5) * var3;
   }

   private static float k(float var0, float var1, float var2) {
      return ModelHelper15.m$b(var0, var1, var2, 0.28F, 0.32F);
   }

   private static final class NestedLA {
      final float[][] curl = new float[2][5];
      final float[] roll = new float[2];
      final float[] shrug = new float[2];
      final float[] toes = new float[2];
      float kneel;
      float lookX;
      float lookY;
      float squint;

      void clear() {
         int var2 = 0;

         while (true) {
            if (var2 >= 2) {
               this.kneel = this.lookX = this.lookY = this.squint = 0.0F;
               break;
            }

            System.arraycopy(GhostAzraelSkinModel.S, 0, this.curl[var2], 0, 5);
            this.roll[var2] = this.shrug[var2] = this.toes[var2] = 0.0F;
            if (false) {
               break;
            }

            var2++;
         }
      }
   }
}
