package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.MissingModelAsset;
import com.sixtyseven.skins.model.ModelHelper13;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper4;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.ModelHelper9;
import com.sixtyseven.skins.model.NoBone;

public final class SkibidiToiletSkinModel extends ModelHelper16 {
   private static final String F = "/assets/sixtyseven/models/skins/skibidi_toilet.s67";
   private static final int m = 0;
   private static final int t = 1;
   private static final int v = 2;
   private static final int Y = 3;
   private static final int z = 4;
   private static final int q = 5;
   private static final int f = 6;
   private static final int R = 7;
   private static final int i = 8;
   private static final int w = 9;
   private static final int s = 10;
   private static final float I = 2.4F;
   private static final float[][] h = new float[][]{
      {0.0F, 0.12F, 0.5F},
      {0.16F, 0.12F, 0.42F},
      {0.32F, 0.15F, 0.55F},
      {0.55F, 0.17F, 0.75F},
      {0.8F, 0.17F, 0.75F},
      {1.05F, 0.17F, 0.75F},
      {1.35F, 0.32F, 1.0F},
      {1.85F, 0.36F, 1.0F}
   };
   private static final float[] J = new float[]{0.55F, 0.8F, 1.05F};
   private static final float[] C = new float[]{1.35F, 1.85F};
   private static final int Q = 1;
   private static final int K = 2;
   private static final int Z = 3;
   private static final int A = 5;
   private static final int o = 9;
   private static final float U = 0.27F;
   private static final int e = ModelHelper13.m$8(14210763);
   private int L = -1;
   private int D;
   private int u;
   private int x;
   private final int[] S = new int[3];
   private int W;
   private int n;
   private final int[] E = new int[2];
   private final int[] y = new int[2];
   private final SkibidiToiletSkinModel.NestedLA p = new SkibidiToiletSkinModel.NestedLA();
   private final float[] V = new float[1];

   public SkibidiToiletSkinModel() {
      super(
         "skibidi_toilet",
         "Skibidi Toilet",
         ModelHelper16.EnumLA.BRAINROT,
         "The very first Skibidi Toilet: a singing head on a long neck that pops out of the bowl. Skibidi dop dop dop yes yes."
      );
   }

   @Override
   public int m$4() {
      return 1024;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      MissingModelAsset.m$0(var1, "/assets/sixtyseven/models/skins/skibidi_toilet.s67");
      this.X(var1);
      this.k(var1);
   }

   private void X(ModelHelper7 var1) {
      ModelHelper9 var3 = var1.m$c();
      ModelHelper4 var4 = var1.m$0();

      for (int[] var8 : var3.tris) {
         for (byte var9 = 0; var9 + 2 < var8.length; var9 += 3) {
            int var10 = var8[var9];
            int var11 = var8[var9 + 1];
            int var12 = var8[var9 + 2];
            int var13 = var3.bones[var10 * 2];
            if (var13 == 1 || var13 == 2 || var13 == 3 || var13 == 5) {
               float var14 = var3.normal[var10 * 3] + var3.normal[var11 * 3] + var3.normal[var12 * 3];
               float var15 = var3.normal[var10 * 3 + 1] + var3.normal[var11 * 3 + 1] + var3.normal[var12 * 3 + 1];
               float var16 = var3.normal[var10 * 3 + 2] + var3.normal[var11 * 3 + 2] + var3.normal[var12 * 3 + 2];
               float var17 = (float)Math.sqrt(var14 * var14 + var15 * var15 + var16 * var16);
               if (!(var17 < 1.0E-6F)) {
                  float var18 = (var3.pos[var10 * 3] + var3.pos[var11 * 3] + var3.pos[var12 * 3]) / 3.0F;
                  float var19 = (var3.pos[var10 * 3 + 2] + var3.pos[var11 * 3 + 2] + var3.pos[var12 * 3 + 2]) / 3.0F;
                  if (var13 != 1
                     || !(var16 / var17 < 0.6F)
                        && !(var15 / var17 < -0.55F)
                        && !(var14 * var18 + var16 * (var19 + 5.5F) < 0.0F)) {
                     int var20 = var13 == 1 ? ModelHelper13.m$9(e, 0.8F) : e;
                     k(
                        var4,
                        var20,
                        var3.uv[var10 * 2],
                        var3.uv[var10 * 2 + 1],
                        var3.uv[var11 * 2],
                        var3.uv[var11 * 2 + 1],
                        var3.uv[var12 * 2],
                        var3.uv[var12 * 2 + 1]
                     );
                  }
               }
            }
         }
      }
   }

   private static void k(
      ModelHelper4 var0, int var1, float var2, float var3, float var4, float var5, float var6, float var7
   ) {
      float var9 = var2 * var0.w;
      float var10 = var3 * var0.h;
      float var11 = var4 * var0.w;
      float var12 = var5 * var0.h;
      float var13 = var6 * var0.w;
      float var14 = var7 * var0.h;
      float var15 = (var11 - var9) * (var14 - var10) - (var13 - var9) * (var12 - var10);
      if (!(Math.abs(var15) < 0.001F)) {
         int var16 = Math.max(0, (int)Math.floor(Math.min(var9, Math.min(var11, var13))) - 2);
         int var17 = Math.min(var0.w - 1, (int)Math.ceil(Math.max(var9, Math.max(var11, var13))) + 2);
         int var18 = Math.max(0, (int)Math.floor(Math.min(var10, Math.min(var12, var14))) - 2);
         int var19 = Math.min(var0.h - 1, (int)Math.ceil(Math.max(var10, Math.max(var12, var14))) + 2);
         float var20 = 2.5F / (float)Math.sqrt(Math.abs(var15));
         int var21 = 0;
         int var22 = 0;

         for (int var23 = 0; var23 < 2; var23++) {
            boolean var24 = var23 == 1 && var22 * 3 > var21;
            int var25 = var18;

            label65:
            while (var25 <= var19) {
               for (int var26 = var16; var26 <= var17; var26++) {
                  float var27 = var26 + 0.5F;
                  float var28 = var25 + 0.5F;
                  float var29 = ((var11 - var27) * (var14 - var28) - (var13 - var27) * (var12 - var28)) / var15;
                  float var30 = ((var13 - var27) * (var10 - var28) - (var9 - var27) * (var14 - var28)) / var15;
                  if (false) {
                     continue label65;
                  }

                  float var31 = 1.0F - var29 - var30;
                  if (!(var29 < -var20) && !(var30 < -var20) && !(var31 < -var20)) {
                     int var32 = var0.m$6(var26, var25);
                     float var33 = (ModelHelper13.m$7(var32) + ModelHelper13.m$3(var32) + ModelHelper13.b(var32))
                        / 3.0F
                        / 255.0F;
                     if (var23 == 0) {
                        var21++;
                        var22 += var33 < 0.27F ? 1 : 0;
                     } else if (var24) {
                        var0.m$d(var26, var25, var1);
                     } else if (var33 < 0.27F) {
                        var0.m$d(var26, var25, ModelHelper13.m$5(var1, var32, ModelHelper15.m$9(var33 / 0.27F)));
                     }
                  }
               }

               var25++;
            }
         }
      }
   }

   private void k(ModelHelper7 var1) {
      float[][] var3 = new float[][]{{-1.3F, 18.55F, -8.26F, -1.86F, -0.78F}, {1.03F, 18.55F, -8.26F, 0.5F, 1.56F}};
      var1.m$a(ModelHelper9.EnumLA.DOUBLE);

      for (int var4 = 0; var4 < 2; var4++) {
         float[] var5 = var3[var4];
         this.y[var4] = var1.m$5(var4 == 0 ? "LidR" : "LidL", 9, var5[0], var5[1], var5[2]);
         byte var6 = 6;
         byte var7 = 3;
         int var8 = (var6 + 1) * (var7 + 1);
         float[] var9 = new float[var8 * 3];
         float[] var10 = new float[var8 * 3];
         float[] var11 = new float[var8 * 2];
         int[] var12 = new int[var8 * 2];
         float[] var13 = new float[var8];
         int[] var14 = new int[var6 * var7 * 6];
         int var15 = 0;
         int var16 = 0;

         label47:
         while (var16 <= var7) {
            int var17 = 0;

            while (var17 <= var6) {
               float var18 = (float)var17 / var6;
               float var19 = var5[3] + (var5[4] - var5[3]) * var18;
               float var20 = 2.0F * var18 - 1.0F;
               if (false) {
                  continue label47;
               }

               float var21 = var5[1] - 0.16F * var20 * var20;
               float var22 = var21 - 0.54F * (float)Math.sqrt(Math.max(0.0F, 1.0F - var20 * var20)) * var16 / var7;
               float var23 = var5[2] - 0.04F * (1.0F - var20 * var20);
               var9[var15 * 3] = var19;
               var9[var15 * 3 + 1] = var22;
               var9[var15 * 3 + 2] = var23;
               var10[var15 * 3 + 2] = -1.0F;
               var11[var15 * 2] = (var4 == 0 ? 0.216F : 0.285F) + 0.0266F * (var19 - var5[0]);
               var11[var15 * 2 + 1] = 0.684F + 0.006F * var16 / var7;
               var12[var15 * 2] = this.y[var4];
               var12[var15 * 2 + 1] = this.y[var4];
               var13[var15] = 1.0F;
               var15++;
               var17++;
               if (false) {
                  break;
               }
            }

            var16++;
         }

         var16 = 0;

         for (int var30 = 0; var30 < var7; var30++) {
            int var31 = 0;

            while (var31 < var6) {
               int var32 = var30 * (var6 + 1) + var31;
               int var33 = var32 + var6 + 1;
               var14[var16++] = var32;
               var14[var16++] = var33;
               var14[var16++] = var32 + 1;
               var14[var16++] = var32 + 1;
               var14[var16++] = var33;
               var14[var16++] = var33 + 1;
               var31++;
               if (false) {
                  break;
               }
            }
         }

         var1.m$c(var9, var10, var11, var12, var13, var14);
      }

      var1.m$a(ModelHelper9.EnumLA.SOLID);
   }

   private void k(NoBone var1) {
      if (this.L < 0) {
         this.D = var1.m$2("TankCap");
         this.u = var1.m$2("Seat");
         this.x = var1.m$2("Lid");
         this.S[0] = var1.m$2("Neck1");
         this.S[1] = var1.m$2("Neck2");
         this.S[2] = var1.m$2("Neck3");
         this.W = var1.m$2("Head");
         this.n = var1.m$2("Jaw");
         this.E[0] = var1.m$2("EyeR");
         this.E[1] = var1.m$2("EyeL");
         this.L = var1.m$2("Toilet");
      }
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      if (!var2.firstPerson) {
         this.k(var1);
         SkibidiToiletSkinModel.NestedLA var4 = this.p;
         var4.clear();
         if (var2.emote) {
            this.b(var2, var4);
         } else {
            float var5 = 1.0F - ModelHelper15.m$9(var2.dying / 0.4F);
            float var6 = (1.0F - var2.swim) * (1.0F - var2.fly) * (1.0F - var2.ride) * (1.0F - var2.sleep) * var5;
            float var7 = (1.0F - var2.crouch) * (1.0F - var2.sleep) * var5;
            var4.lift += 1.4F * var7;
            var4.stretch += 2.2F * var7;
            this.l(var2, var4, var6);
            this.X(var2, var4, var6);
            this.b(var2, var4, var6);
            this.O(var2, var4);
            this.k(var2, var4, var6);
            this.X(var2, var4);
            this.l(var2, var4);
            this.h(var2, var4);
            this.r(var2, var4);
            this.a(var2, var4);
            this.a(var2, var4, var6);
            this.k(var2, var4);
            this.q(var2, var4);
            this.B(var2, var4);
         }

         this.k(var1, var2, var4);
      }
   }

   private void l(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2, float var3) {
      float var4 = 0.55F * (1.0F - 0.45F * var1.move) * (1.0F - var1.crouch) * (1.0F - var1.airborne) * var3;
      if (!(var4 <= 0.001F)) {
         float var5 = ModelHelper15.m$8(var1.time, 3.2F);
         this.k(var2, var5, var4, false);
         var2.bendZ = var2.bendZ + 3.5F * (float)Math.sin(var1.time * Math.PI * 2.0 / 1.6F) * var4;
         var2.stretch = var2.stretch + 0.35F * (float)Math.sin(var1.time * Math.PI * 2.0 / 3.2F) * var3;
      }
   }

   private void k(SkibidiToiletSkinModel.NestedLA var1, float var2, float var3, boolean var4) {
      if (!(var3 <= 0.001F) && !(var2 < 0.0F) && !(var2 > 2.4F)) {
         float var6 = ModelHelper15.m$b(var2, 0.0F, 0.52F, 0.06F, 0.12F);
         float var7 = (float)Math.sin(var2 / 0.32F * Math.PI * 2.0);
         var1.headZ += 13.0F * var7 * var6 * var3;
         var1.bendZ += 9.0F * var7 * var6 * var3;
         var1.slide += 1.0F * var7 * var6 * var3;

         for (int var8 = 0; var8 < J.length; var8++) {
            float var9 = ModelHelper15.m$7(var2, J[var8], 0.24F);
            var1.headY += (var8 == 1 ? -16 : 16) * var9 * var3;
            var1.headX -= 7.0F * var9 * var3;
            var1.stretch -= 0.7F * var9 * var3;
            var1.lid += 14.0F * var9 * var3;
            if (var4) {
               var1.y = var1.y + 1.6F * ModelHelper15.m$2((var2 - J[var8]) / 0.2F) * var3;
            }
         }

         for (float var11 : C) {
            float var12 = ModelHelper15.m$2((var2 - var11) / 0.42F);
            float var13 = ModelHelper15.m$2((var2 - var11 - 0.08F) / 0.3F);
            var1.stretch += 2.4F * var12 * var3;
            var1.headX -= 22.0F * var13 * var3;
            var1.bendX -= 5.0F * var13 * var3;
            var1.lid = var1.lid + 22.0F * ModelHelper15.m$7(var2, var11, 0.32F) * var3;
            var1.wide += 0.5F * var12 * var3;
            if (false) {
               break;
            }
         }

         for (float[] var19 : h) {
            var1.mouth = Math.max(
               var1.mouth, var19[2] * ModelHelper15.m$2((var2 - var19[0]) / var19[1]) * Math.min(1.0F, var3 * 1.6F)
            );
            if (false) {
               break;
            }
         }

         var1.song = Math.max(var1.song, var3);
      }
   }

   private void X(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2, float var3) {
      float var4 = ModelHelper2.m$3(var1.move / 0.35F) * (1.0F - var1.airborne) * var3;
      if (!(var4 <= 0.001F)) {
         float var5 = var1.sprint;
         float var6 = var1.crouch;
         float var7 = var1.phase() / (float) Math.PI;
         float var8 = var7 - (float)Math.floor(var7);
         float var9 = ((int)Math.floor(var7) & 1) == 0 ? 1.0F : -1.0F;
         float var10 = 4.0F * var8 * (1.0F - var8);
         float var11 = ModelHelper2.m$c(ModelHelper2.m$c(1.9F, 3.1F, var5), 0.5F, var6);
         var2.y += var10 * var11 * var4;
         var2.pitch = var2.pitch
            + (float)Math.sin(var8 * Math.PI * 2.0) * ModelHelper2.m$c(5.0F, 7.0F, var5) * (1.0F - var6 * 0.7F) * var4;
         float var12 = (float)Math.sin(var8 * Math.PI);
         var2.roll = var2.roll + var9 * var12 * ModelHelper2.m$c(4.0F, 2.5F, var5) * var4;
         var2.yaw = var2.yaw + var9 * var12 * ModelHelper2.m$c(6.0F, 3.0F, var5) * var4;
         var2.lid = var2.lid + var10 * ModelHelper2.m$c(10.0F, 20.0F, var5) * (1.0F - var6) * var4;
         var2.seat = var2.seat + var10 * ModelHelper2.m$c(2.5F, 4.0F, var5) * (1.0F - var6) * var4;
         var2.pitch -= 6.0F * var5 * var4;
         var2.bendX -= 16.0F * var5 * var4;
         var2.headX += 12.0F * var5 * var4;
         var2.poke += 2.6F * var5 * var4;
         var2.stretch += 2.2F * var5 * var4;
         var2.mouth = Math.max(var2.mouth, (0.25F + 0.2F * var10) * var5 * var4);
         var2.headX -= 5.0F * (1.0F - var10) * (1.0F - var5) * var4;
      }
   }

   private void b(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2, float var3) {
      float var4 = var1.crouch * var3;
      if (!(var4 <= 0.001F)) {
         var2.lift -= 4.6F * var4;
         var2.headX += 4.0F * var4;
         var2.lid += 28.0F * var4;
         var2.wide += 0.3F * var4;
         float var5 = ModelHelper2.m$3(var1.move / 0.2F) * var4;
         var2.lookX = var2.lookX + (float)Math.sin(var1.time * 1.9F) * 0.9F * var5;
         var2.headY = var2.headY + 10.0F * (float)Math.sin(var1.time * 1.9F) * var5;
      }
   }

   private void O(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2) {
      float var3 = var1.airborne * (1.0F - var1.swim) * (1.0F - var1.fly) * (1.0F - var1.ride) * (1.0F - var1.sleep);
      if (!(var3 <= 0.001F)) {
         float var4 = ModelHelper2.m$3(var1.verticalSpeed / 0.3F);
         float var5 = ModelHelper2.m$3(-var1.verticalSpeed / 0.45F);
         var2.pitch += (5.0F * var4 - 4.0F * var5) * var3;
         var2.stretch += (2.8F * var4 + 1.2F * var5) * var3;
         var2.headX += (9.0F * var4 - 4.0F * var5) * var3;
         var2.lid += (34.0F * var4 + 12.0F * var5) * var3;
         var2.seat += 4.0F * var5 * var3;
         var2.mouth = Math.max(var2.mouth, 0.35F * var4 * var3);
         var2.wide += 0.5F * var3;
         float var6 = ModelHelper15.m$9((var1.air - 0.6F) / 0.4F) * var5 * var3;
         if (var6 > 0.001F) {
            float var7 = (float)Math.sin(var1.time * 19.0F);
            var2.lid += (8.0F + 16.0F * var7) * var6;
            var2.seat = var2.seat + (5.0F + 5.0F * (float)Math.sin(var1.time * 23.0F + 1.0F)) * var6;
            var2.stretch += 2.0F * var6;
            var2.headX += 10.0F * var6;
            var2.headY = var2.headY + 8.0F * (float)Math.sin(var1.time * 11.0F) * var6;
            var2.mouth = Math.max(var2.mouth, var6);
            var2.wide += var6;
         }
      }
   }

   private void k(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2, float var3) {
      float var4 = ModelHelper2.m$9(var1) * (0.35F + 0.65F * var1.impact) * var3;
      if (!(var4 <= 0.001F)) {
         var2.stretch -= 3.2F * var4;
         var2.lift -= 1.4F * var4;
         var2.headX -= 14.0F * var4;
         var2.bendX -= 4.0F * var4;
         var2.lid += 30.0F * var4;
         var2.seat += 7.0F * var4;
         var2.cap += 0.9F * var4;
         var2.pitch -= 2.5F * var4;
         var2.shut = Math.max(var2.shut, 0.7F * var4 * var1.impact);
      }
   }

   private void X(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2) {
      float var3 = var1.swim * (1.0F - var1.ride);
      if (var3 > 0.001F) {
         float var4 = (float)Math.sin(var1.time * 6.0F);
         var2.stretch += 2.6F * var3;
         var2.lid += (14.0F + 10.0F * var4) * var3;
         var2.seat += (3.0F + 3.0F * var4) * var3;
         var2.headX += 6.0F * var3;
         var2.mouth = Math.max(var2.mouth, 0.15F * var3);
      }

      float var6 = (var1.inWater && !var1.onGround && var1.swim < 0.5F ? 1 : 0)
         * (1.0F - var1.ride)
         * (1.0F - var1.fly);
      var6 = var1.memory.m$1(this, 10, var6, var1.time, 2.2F, 1.0F);
      if (var6 > 0.01F) {
         float var5 = var1.time * 4.2F;
         var2.y = var2.y + 0.6F * (float)Math.sin(var5) * var6;
         var2.stretch += 2.2F * var6;
         var2.lid = var2.lid + (14.0F + 12.0F * (float)Math.sin(var5)) * var6;
         var2.headY = var2.headY + 18.0F * (float)Math.sin(var1.time * 0.9F) * var6;
         var2.wide += 0.4F * var6;
      }
   }

   private void l(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2) {
      float var3 = var1.fly;
      if (!(var3 <= 0.001F)) {
         var2.stretch += 3.0F * var3;
         var2.headX += 10.0F * var3;
         var2.lid = var2.lid + (10.0F + 6.0F * (float)Math.sin(var1.time * 13.0F)) * var3;
         var2.seat = var2.seat + (2.0F + 2.0F * (float)Math.sin(var1.time * 17.0F)) * var3;
         var2.wide += 0.6F * var3;
         var2.mouth = Math.max(var2.mouth, 0.3F * var3);
      }
   }

   private void h(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2) {
      float var3 = var1.ride;
      if (!(var3 <= 0.001F)) {
         var2.y += 11.0F * var3;
         float var4 = ModelHelper15.m$8(var1.time, 4.0F);
         this.k(var2, var4, 0.35F * var3, false);
      }
   }

   private void r(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2) {
      float var3 = var1.sleep;
      if (!(var3 <= 0.001F)) {
         float var4 = (float)Math.sin(var1.time * 0.9F);
         var2.lift += 1.2F * var3;
         var2.bendX -= 16.0F * var3;
         var2.bendZ += 6.0F * var3;
         var2.poke += 1.6F * var3;
         var2.headX -= 20.0F * var3;
         var2.headZ += 14.0F * var3;
         var2.stretch += (1.9F + 0.25F * var4) * var3;
         var2.shut = Math.max(var2.shut, var3);
         var2.mouth = Math.max(var2.mouth, (0.22F + 0.08F * var4) * var3);
         var2.lid += 6.0F * var3;
      }
   }

   private void a(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2) {
      if (!(var1.dying <= 0.0F)) {
         float var3 = ModelHelper15.m$9(var1.dying / 0.6F);
         var2.bendX -= 8.0F * var3;
         var2.bendZ -= 20.0F * var3;
         var2.headX -= 12.0F * var3;
         var2.headZ -= 26.0F * var3;
         var2.lift += 1.0F * var3;
         var2.stretch += 1.2F * var3;
         var2.shut = Math.max(var2.shut, var3);
         var2.mouth = Math.max(var2.mouth, 0.7F * var3);
         var2.lid += 18.0F * var3;
      }
   }

   private void k(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2) {
      if (!(var1.attack <= 0.0F)) {
         float var3 = var1.attack;
         float var4 = ModelHelper15.m$2(Math.min(1.0F, var3 / 0.3F)) * (var3 < 0.3F ? 1 : 0);
         float var5 = ModelHelper15.m$7(var3, 0.12F, 0.86F);
         var2.bendX += 10.0F * var4 - 24.0F * var5;
         var2.stretch += 3.4F * var5 - 0.8F * var4;
         var2.poke += 3.6F * var5;
         var2.headX += 6.0F * var4 - 4.0F * var5;
         float var6 = ModelHelper15.m$9(var3 / 0.15F) * (1.0F - ModelHelper15.m$9((var3 - 0.36F) / 0.08F));
         var2.mouth = Math.max(var2.mouth, var6);
         var2.headY = var2.headY
            + 9.0F * (float)Math.sin(var3 * 40.0F) * ModelHelper15.m$b(var3, 0.42F, 0.85F, 0.05F, 0.2F);
         var2.wide += 0.6F * var6;
         var2.yaw = var2.yaw + var1.m$h(1) * 0.5F;
         var2.lid += 14.0F * var5;
      }
   }

   private void q(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2) {
      float var3 = var1.hurt;
      if (!(var3 <= 0.001F)) {
         float var4 = var3 * var3;
         var2.bendX += 16.0F * var4;
         var2.headX += 16.0F * var4;
         var2.stretch -= 1.4F * var4;
         var2.poke -= 1.6F * var4;
         var2.pitch += 3.0F * var4;
         var2.shut = Math.max(var2.shut, 0.85F * var4);
         var2.mouth = Math.max(var2.mouth, 0.6F * var4);
         var2.lid += 12.0F * var4;
      }
   }

   private void B(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2) {
      float var3 = k(var1.m$h(0), -80.0F, 80.0F);
      float var4 = k(var1.m$g(0), -60.0F, 60.0F);
      var2.twist += var3 * 0.35F;
      var2.headY += var3 * 0.65F;
      var2.headX += var4 * 0.75F;
      var2.bendX += var4 * 0.25F;
   }

   private void b(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2) {
      var2.pitch = var1.m$g(1) * 0.5F;
      var2.yaw = var1.m$h(1);
      var2.roll = var1.m$i(1) * 0.5F;
      var2.x = var1.m$b(1) * 0.5F;
      var2.y = Math.max(0.0F, var1.m$5());
      var2.headX = var1.m$g(0);
      var2.headY = var1.m$h(0) * 0.7F;
      var2.twist = var1.m$h(0) * 0.3F;
      var2.headZ = var1.m$i(0);
      var2.lift = 1.4F - k(var1.root[1], -2.0F, 8.0F) * 0.45F;
      var2.stretch = 2.2F + k(var1.m$c(0), -3.0F, 4.0F);
      float var4 = 0.0F;

      for (int var8 : new int[]{2, 3}) {
         var4 += Math.max(Math.abs(var1.m$g(var8)), Math.abs(var1.m$i(var8)));
         if (false) {
            break;
         }
      }

      var2.lid = k(var4 * 0.18F, 0.0F, 45.0F);
      var2.mouth = 0.35F + 0.25F * (float)Math.sin(var1.time * 9.0F);
   }

   private void a(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2, float var3) {
      if (var1.showOff > 0.0F) {
         this.k(var1, var2, var1.showOffTime % 8.4F, var1.showOff);
      } else {
         float var5 = var1.idle * var3 * (1.0F - var1.crouch) * (1.0F - var1.airborne);
         if (!(var5 <= 0.001F)) {
            int var6 = ModelHelper15.m$5(var1.still, 3.0F, 7.0F, 4, 67, this.V);
            float var7 = this.V[0];
            switch (var6) {
               case 0:
                  this.k(var2, var7 - 0.2F, ModelHelper15.m$b(var7, 0.0F, 2.9F, 0.25F, 0.4F) * var5, true);
                  break;
               case 1:
                  this.l(var1, var2, var7, ModelHelper15.m$b(var7, 0.0F, 3.0F, 0.4F, 0.5F) * var5);
                  break;
               case 2:
                  this.X(var1, var2, var7, ModelHelper15.m$b(var7, 0.0F, 2.3F, 0.2F, 0.35F) * var5);
                  break;
               case 3:
                  this.b(var1, var2, var7, ModelHelper15.m$b(var7, 0.0F, 2.6F, 0.35F, 0.45F) * var5);
            }
         }
      }
   }

   private void k(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2, float var3, float var4) {
      float var5 = ModelHelper15.m$b(var3, 0.0F, 0.55F, 0.15F, 0.2F);
      var2.lift -= 3.5F * var5 * var4;
      var2.lid += 20.0F * var5 * var4;
      float var6 = ModelHelper15.m$b(var3, 0.4F, 8.1F, 0.35F, 0.3F);
      var2.stretch += 4.0F * var6 * var4;
      var2.lift += 1.2F * var6 * var4;
      var2.wide += 0.3F * var6 * var4;
      this.k(var2, var3 - 0.7F, ModelHelper15.m$b(var3, 0.6F, 3.2F, 0.1F, 0.15F) * var4 * 1.25F, false);
      this.k(var2, var3 - 3.2F, ModelHelper15.m$b(var3, 3.1F, 5.7F, 0.1F, 0.15F) * var4 * 1.35F, true);
      this.b(var1, var2, var3 - 5.6F, ModelHelper15.m$b(var3, 5.6F, 7.3F, 0.25F, 0.3F) * var4);
      float var7 = ModelHelper15.m$2((var3 - 7.15F) / 0.75F);
      var2.stretch += 2.0F * var7 * var4;
      var2.headX = var2.headX - 24.0F * ModelHelper15.m$2((var3 - 7.35F) / 0.45F) * var4;
      var2.lid = var2.lid + 40.0F * ModelHelper15.m$7(var3, 7.2F, 0.6F) * var4;
      var2.mouth = Math.max(var2.mouth, var7 * var4);
      var2.y = var2.y + 1.4F * ModelHelper15.m$2((var3 - 7.15F) / 0.35F) * var4;
   }

   private void l(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var5 = ModelHelper15.m$9((var3 - 0.4F) / 0.4F)
            - 2.0F * ModelHelper15.m$9((var3 - 1.3F) / 0.5F)
            + ModelHelper15.m$9((var3 - 2.2F) / 0.4F);
         var2.stretch += 4.0F * var4;
         var2.lift += 1.2F * var4;
         var2.headY += 40.0F * var5 * var4;
         var2.twist += 14.0F * var5 * var4;
         var2.headX += 6.0F * var4;
         var2.lookX -= var5 * var4;
         var2.wide += 0.7F * var4;
      }
   }

   private void X(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var5 = ModelHelper15.m$b(var3, 0.0F, 1.15F, 0.25F, 0.12F);
         var2.lift -= 5.0F * var5 * var4;
         var2.lid += 34.0F * var5 * var4;
         var2.lookX = var2.lookX + 0.8F * (float)Math.sin(var3 * 7.0F) * var5 * var4;
         float var6 = ModelHelper15.m$7(var3, 1.1F, 0.9F);
         var2.stretch += 4.0F * var6 * var4;
         var2.headX = var2.headX - 16.0F * ModelHelper15.m$2((var3 - 1.35F) / 0.4F) * var4;
         var2.mouth = Math.max(var2.mouth, var6 * var4);
         var2.lid -= 10.0F * var6 * var4;
         var2.wide += var6 * var4;
      }
   }

   private void b(ModelHelper8 var1, SkibidiToiletSkinModel.NestedLA var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var5 = var3 / 1.1F * (float) Math.PI * 2.0F;
         float var6 = (float)Math.cos(var5);
         float var7 = (float)Math.sin(var5);
         var2.bendX += 12.0F * var6 * var4;
         var2.bendZ += 12.0F * var7 * var4;
         var2.headX -= 8.0F * var6 * var4;
         var2.headZ -= 8.0F * var7 * var4;
         var2.stretch += 1.5F * var4;
         var2.mouth = Math.max(var2.mouth, (0.35F + 0.3F * Math.abs(var7)) * var4);
         var2.lid += 8.0F * (1.0F + var6) * var4;
      }
   }

   private void k(NoBone var1, ModelHelper8 var2, SkibidiToiletSkinModel.NestedLA var3) {
      float var5 = var2.time;
      float var6 = var2.memory.m$1(this, 3, var3.y, var5, 3.2F, 0.32F);
      var3.stretch = var3.stretch + k((var6 - var3.y) * 0.9F, -2.5F, 2.5F);
      float var7 = var2.memory.m$1(this, 4, var3.roll, var5, 2.6F, 0.35F);
      var3.bendZ = var3.bendZ + (var7 - var3.roll) * 1.4F;
      float var8 = var2.memory.m$1(this, 5, var3.pitch, var5, 2.6F, 0.35F);
      var3.bendX = var3.bendX + (var8 - var3.pitch) * 1.2F;
      float var9 = var2.memory.m$1(this, 6, -var2.turn * 4.0F, var5, 2.5F, 0.45F);
      var3.roll = var3.roll + var9 * (1.0F - var2.swim) * (1.0F - var2.fly);
      float var10 = k(var3.pitch, -30.0F, 30.0F);
      float var11 = k(var3.roll, -25.0F, 25.0F);
      float var12 = 7.8F * (float)Math.sin(Math.toRadians(Math.abs(var10)))
         + 4.2F * (float)Math.sin(Math.toRadians(Math.abs(var11)));
      var1.m$9(this.L, var3.x, var3.y + var12, var3.z);
      var1.m$c(this.L, var10, var3.yaw, var11);
      float var13 = k(var3.stretch, -3.5F, 9.0F);
      float var14 = Math.max(1.0F, 8.0F + var3.lift + var13);
      float var15 = (float)Math.toDegrees(Math.atan2(6.2F + Math.max(0.0F, var3.poke), var14)) - 3.0F;
      float var16 = var2.memory.m$1(this, 0, k(var3.lid, 0.0F, var15), var5, 3.4F, 0.22F);
      var1.m$c(this.x, -Math.min(Math.abs(var16), var15), 0.0F, 0.0F);
      float var17 = var2.memory.m$1(this, 1, k(var3.seat, 0.0F, 15.0F), var5, 5.5F, 0.25F);
      var1.m$c(this.u, Math.min(Math.abs(var17), 18.0F), 0.0F, 0.0F);
      float var18 = Math.abs(var2.memory.m$1(this, 2, var3.cap, var5, 7.0F, 0.3F));
      var1.m$9(this.D, 0.0F, var18, 0.0F);
      var1.m$c(this.D, 0.0F, 0.0F, 2.5F * var18);
      var1.m$9(this.S[0], var3.slide * 0.3F, var3.lift, 0.0F);
      int var19 = 0;

      while (var19 < 3) {
         var1.m$c(this.S[var19], var3.bendX / 3.0F, var3.twist / 3.0F, var3.bendZ / 3.0F);
         var19++;
         if (false) {
            break;
         }
      }

      var1.m$9(this.S[1], var3.slide * 0.3F, var13 / 3.0F, -var3.poke * 0.2F);
      var1.m$9(this.S[2], 0.0F, var13 / 3.0F, -var3.poke * 0.3F);
      var1.m$9(this.W, var3.slide * 0.4F, var13 / 3.0F, -var3.poke * 0.5F);
      var1.m$c(this.W, k(var3.headX, -60.0F, 60.0F), k(var3.headY, -80.0F, 80.0F), k(var3.headZ, -40.0F, 40.0F));
      float var24 = var2.memory.m$1(this, 7, ModelHelper2.m$3(var3.mouth), var5, 11.0F, 0.7F);
      var1.m$c(this.n, -15.0F * ModelHelper2.m$3(var24), 0.0F, 0.0F);
      float var20 = var2.memory
         .m$1(this, 8, k(var3.lookX + 0.4F * ModelHelper15.m$6(var5, 4.4F, 67), -1.0F, 1.0F), var5, 5.0F, 0.75F);
      float var21 = var2.memory.m$1(this, 9, k(var3.lookY, -1.0F, 1.0F), var5, 5.0F, 0.75F);
      float var22 = 1.0F + 0.12F * Math.min(1.0F, var3.wide);
      int var23 = 0;

      while (var23 < 2) {
         var1.scale(this.E[var23], var22, var22, 1.0F);
         var1.m$9(this.E[var23], -var20 * 0.22F, var21 * 0.18F, 0.0F);
         var23++;
         if (false) {
            break;
         }
      }

      float var25 = Math.max(
         ModelHelper15.m$0(var5, 3.6F, 67), Math.max(var3.shut, Math.max(var2.sleep, var2.dying > 0.0F ? 1.0F : 0.0F))
      );
      this.k(var1, var25);
   }

   private void k(NoBone var1, float var2) {
      float var4 = ModelHelper2.m$3(var2);
      int var5 = 0;

      while (var5 < 2) {
         var1.scale(this.y[var5], 1.0F, var4, 1.0F);
         var5++;
         if (false) {
            break;
         }
      }
   }

   private static float k(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   @Override
   public boolean m$9() {
      return false;
   }

   private static final class NestedLA {
      float x;
      float y;
      float z;
      float pitch;
      float yaw;
      float roll;
      float lift;
      float stretch;
      float bendX;
      float bendZ;
      float twist;
      float headX;
      float headY;
      float headZ;
      float poke;
      float slide;
      float mouth;
      float lid;
      float seat;
      float cap;
      float shut;
      float wide;
      float lookX;
      float lookY;
      float song;

      void clear() {
         this.x = this.y = this.z = this.pitch = this.yaw = this.roll = 0.0F;
         this.lift = this.stretch = this.bendX = this.bendZ = this.twist = 0.0F;
         this.headX = this.headY = this.headZ = this.poke = this.slide = this.mouth = 0.0F;
         this.lid = this.seat = this.cap = this.shut = this.wide = this.lookX = this.lookY = 0.0F;
         this.song = 0.0F;
      }
   }
}
