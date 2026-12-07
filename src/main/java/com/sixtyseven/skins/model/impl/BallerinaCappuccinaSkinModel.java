package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.ModelHelper10;
import com.sixtyseven.skins.model.ModelHelper13;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper6;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.ModelHelper9;
import com.sixtyseven.skins.model.ModelInterface;
import com.sixtyseven.skins.model.ModelRecord;
import com.sixtyseven.skins.model.NoBone;

public final class BallerinaCappuccinaSkinModel extends ModelHelper16 {
   private static final int F = ModelHelper13.m$8(16774111);
   private static final int m = ModelHelper13.m$8(14995380);
   private static final int t = ModelHelper13.m$8(15912372);
   private static final int v = ModelHelper13.m$8(14066569);
   private static final int Y = ModelHelper13.m$8(15709882);
   private static final int z = ModelHelper13.m$8(16769242);
   private static final int q = ModelHelper13.m$8(13340317);
   private static final int f = ModelHelper13.m$8(12539744);
   private static final int R = ModelHelper13.m$8(3153944);
   private static final int i = ModelHelper13.m$8(6636076);
   private static final int w = ModelHelper13.m$8(16773841);
   private static final float s = 24.0F;
   private static final float I = 32.0F;
   private static final ModelHelper6.CallbackLA h = ModelHelper6.CallbackLA.curve(
      0.9F, 2.7F, 3.65F, 4.35F, 4.8F, 5.05F, 5.12F
   );
   private static final ModelHelper6.CallbackLA J = ModelHelper6.CallbackLA.curve(
      0.8F, 2.25F, 3.05F, 3.63F, 4.02F, 4.23F, 4.28F
   );
   private static final ModelHelper6.CallbackLA C = ModelHelper6.CallbackLA.curve(
      2.25F, 2.55F, 2.05F, 1.72F, 1.88F, 2.32F, 2.55F, 2.12F, 0.85F
   );
   private static final ModelHelper6.CallbackLA Q = ModelHelper6.CallbackLA.curve(
      1.2F, 1.48F, 1.22F, 1.03F, 1.18F, 1.43F, 1.34F, 1.0F, 0.68F
   );
   private final int[] K = new int[2];
   private final int[] Z = new int[2];
   private final int[] A = new int[2];
   private final int[] o = new int[2];
   private final int[] U = new int[2];
   private final int[] e = new int[2];
   private int L;
   private int D;
   private int u;
   private int x;
   private int S;
   private final ModelHelper2 W = new ModelHelper2();
   private final ModelHelper2.NestedLC n = new ModelHelper2.NestedLC();
   private static final ModelInterface E = var0 -> {
      int var1 = ModelHelper13.m$5(v, t, 0.68F + 0.32F * Math.max(0.0F, -var0.n.z()));
      return ModelHelper13.m$9(
         var1,
         1.0F
            + (ModelHelper10.m$0(Math.round(var0.p.x() * 18.0F), Math.round(var0.p.y() * 18.0F), 341) - 0.5F) * 0.015F
      );
   };
   private static final ModelInterface y = var0 -> {
      ModelRecord var1 = var0.p;
      boolean var2 = var1.z() < 0.0F;
      float var3 = k(var1.x(), var2);
      if (var1.y() > var3) {
         return E.color(var0);
      } else {
         int var4 = k(var1.x(), var1.y());
         if (var3 - var1.y() < 0.1F) {
            return z;
         } else {
            float var5 = 0.8F + 0.18F * Math.max(0.0F, var1.y() - 17.2F);
            if (Math.abs(Math.abs(var1.x()) - var5) < 0.035F || !var2 && Math.abs(var1.x()) < 0.035F) {
               var4 = ModelHelper13.m$5(var4, q, 0.55F);
            }

            if (var2 && var1.y() > 20.0F && var1.y() < var3 - 0.18F) {
               float var6 = (float)Math.sin(var1.x() * 13.0F + var1.y() * 7.0F)
                  * (float)Math.sin(var1.x() * 8.0F - var1.y() * 12.0F);
               if (var6 > 0.65F) {
                  var4 = ModelHelper13.m$5(var4, z, 0.65F);
               }
            }

            return var4;
         }
      }
   };
   private static final ModelInterface p = var0 -> {
      int var1 = ModelHelper13.m$5(m, F, 0.76F + 0.24F * Math.max(0.0F, -var0.n.z()));
      if (var0.p.z() < -1.0F) {
         float var2 = (Math.abs(var0.p.x()) - 2.65F) / 1.2F;
         float var3 = (var0.p.y() - 27.15F) / 0.82F;
         float var4 = Math.max(0.0F, 1.0F - var2 * var2 - var3 * var3);
         var1 = ModelHelper13.m$5(var1, ModelHelper13.m$8(15312539), var4 * 0.46F);
         float var5 = (float)Math.exp(
            -var0.p.x() * var0.p.x() / 0.22F - (var0.p.y() - 27.1F) * (var0.p.y() - 27.1F) / 0.2F
         );
         var1 = ModelHelper13.m$5(var1, t, var5 * 0.23F);
         if (Math.abs(Math.abs(var0.p.x()) - 0.24F) < 0.065F && Math.abs(var0.p.y() - 26.99F) < 0.045F) {
            var1 = ModelHelper13.m$5(var1, ModelHelper13.m$8(11435364), 0.6F);
         }
      }

      return var1;
   };
   private static final ModelInterface V = var0 -> {
      float var2 = var0.p.x();
      float var3 = var0.p.z();
      float var4 = (float)Math.sqrt(var2 * var2 / 24.2064F + var3 * var3 / 17.0569F);
      float var5 = ModelHelper10.m$0(Math.round(var2 * 40.0F), Math.round(var3 * 40.0F), 350);
      int var6 = ModelHelper13.m$5(ModelHelper13.m$8(11097632), ModelHelper13.m$8(14259783), 0.5F + var5 * 0.14F);
      if (var4 > 0.91F) {
         return ModelHelper13.m$5(ModelHelper13.m$8(9127196), ModelHelper13.m$8(13010499), var5);
      } else {
         float var7 = 0.07F * (float)Math.sin(var3 * 1.1F);
         boolean var8 = var3 > -2.85F && var3 < 2.65F && Math.abs(var2 - var7) < 0.06F;

         for (int var9 = 0; var9 < 10; var9++) {
            float var10 = -2.35F + var9 * 0.43F;
            float var11 = 3.45F * (1.0F - var9 / 11.0F);
            float var12 = Math.abs(var2 - var7);
            float var13 = var10 + 0.3F * var12 + 0.13F * var12 * var12;
            float var14 = 0.1F + 0.12F * (float)Math.sin(Math.PI * Math.min(1.0F, var12 / var11));
            if (var12 < var11 && Math.abs(var3 - var13) < var14) {
               var8 = true;
            }
         }

         return var8 && var4 < 0.88F ? ModelHelper13.m$5(w, ModelHelper13.m$8(16777215), var5 * 0.1F) : var6;
      }
   };

   public BallerinaCappuccinaSkinModel() {
      super(
         "ballerina_cappuccina",
         "Ballerina Cappuccina",
         ModelHelper16.EnumLA.BRAINROT,
         "Porcelain cappuccino cup, latte-art rosetta, pink tulle tutu and satin pointe shoes."
      );
   }

   @Override
   public int m$4() {
      return 1024;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      this.k(var1);
      this.X(var1);
      this.a(var1);
      this.l(var1);
      int var3 = 0;

      while (var3 < 2) {
         this.X(var1, var3);
         this.k(var1, var3);
         var3++;
         if (false) {
            break;
         }
      }

      this.b(var1);
   }

   private void k(ModelHelper7 var1) {
      this.L = var1.m$5("hips", 0, 0.0F, 15.7F, 0.0F);
      this.D = var1.m$5("chest", this.L, 0.0F, 18.0F, 0.0F);
      int var3 = var1.m$5("neck", this.D, 0.0F, 22.8F, 0.0F);
      this.u = var1.m$5("head", var3, 0.0F, 24.05F, 0.0F);
      this.x = var1.m$5("tutu", this.L, 0.0F, 16.7F, 0.0F);
      this.S = var1.m$5("cupHandle", this.u, 4.5F, 29.1F, 0.18F);
      int var4 = 0;

      while (var4 < 2) {
         float var5 = var4 == 0 ? -1.0F : 1.0F;
         String var6 = var4 == 0 ? "R" : "L";
         this.K[var4] = var1.m$5("arm" + var6, this.D, var5 * 2.55F, 22.35F, 0.0F);
         this.Z[var4] = var1.m$5("fore" + var6, this.K[var4], var5 * 4.7F, 20.35F, -0.12F);
         this.A[var4] = var1.m$5("hand" + var6, this.Z[var4], var5 * 6.65F, 18.35F, -0.38F);
         this.o[var4] = var1.m$5("thigh" + var6, this.L, var5 * 1.24F, 15.9F, 0.0F);
         this.U[var4] = var1.m$5("shin" + var6, this.o[var4], var5 * 1.02F, 9.2F, -0.08F);
         this.e[var4] = var1.m$5("foot" + var6, this.U[var4], var5 * 0.76F, 3.15F, 0.05F);
         this.W.arm[var4] = this.K[var4];
         this.W.fore[var4] = this.Z[var4];
         this.W.hand[var4] = this.A[var4];
         this.W.thigh[var4] = this.o[var4];
         this.W.shin[var4] = this.U[var4];
         this.W.foot[var4] = this.e[var4];
         var4++;
         if (false) {
            break;
         }
      }

      this.W.hips = this.L;
      this.W.chest = this.D;
      this.W.neck = var3;
      this.W.head = this.u;
   }

   private static int k(float var0, float var1) {
      float var2 = ModelHelper10.m$0(Math.round(var0 * 35.0F), Math.round(var1 * 35.0F), 344);
      return ModelHelper13.m$9(ModelHelper13.m$5(q, Y, 0.8F), 0.99F + 0.02F * var2);
   }

   private static float k(float var0, boolean var1) {
      float var2 = Math.abs(var0);
      return var1 ? 20.9F + 0.85F * (float)Math.sin(Math.min(1.0F, var2 / 2.6F) * Math.PI) : 20.6F;
   }

   private void X(ModelHelper7 var1) {
      var1.m$7(9.0F)
         .m$2(this.L, this.D, 0.15F, 0.55F)
         .m$b(
            ModelHelper6.CallbackLC.line(new ModelRecord(0.0F, 15.2F, 0.0F), new ModelRecord(0.0F, 23.5F, 0.0F)),
            ModelHelper6.CallbackLB.ellipse(Q, C),
            48,
            38,
            true,
            true,
            y
         );
      var1.m$3(this.u, this.D, (var0, var1x) -> var0)
         .m$i(
            new ModelRecord[]{
               new ModelRecord(0.0F, 22.6F, 0.0F),
               new ModelRecord(0.0F, 23.6F, 0.06F),
               new ModelRecord(0.0F, 24.6F, 0.05F)
            },
            ModelHelper6.CallbackLA.curve(0.88F, 0.69F, 0.77F),
            E
         );
      boolean var2 = false;
      float[] var3 = new float[]{-1.0F, 1.0F};
      int var4 = var3.length;
      int var5 = 0;

      while (true) {
         if (var5 < var4) {
            float var6 = var3[var5];
            if (var2) {
               break;
            }

            var1.on(this.D)
               .m$7(6.0F)
               .m$i(
                  new ModelRecord[]{
                     new ModelRecord(var6 * 1.92F, 21.55F, -1.02F),
                     new ModelRecord(var6 * 1.9F, 22.55F, -0.65F),
                     new ModelRecord(var6 * 1.8F, 22.85F, 0.12F),
                     new ModelRecord(var6 * 1.9F, 21.7F, 0.98F),
                     new ModelRecord(var6 * 1.88F, 20.65F, 1.08F)
                  },
                  ModelHelper6.CallbackLA.of(0.085F),
                  var0 -> z
               );
            var5++;
            if (!var2) {
               continue;
            }
         }

         var1.on(this.x)
            .m$b(
               ModelHelper6.CallbackLC.line(new ModelRecord(0.0F, 16.55F, 0.0F), new ModelRecord(0.0F, 16.92F, 0.0F)),
               ModelHelper6.CallbackLB.ellipse(ModelHelper6.CallbackLA.of(1.31F), ModelHelper6.CallbackLA.of(2.18F)),
               48,
               3,
               false,
               false,
               var0 -> z
            );
         break;
      }
   }

   private void a(ModelHelper7 var1) {
      ModelHelper6.CallbackLB var2 = (var0, var1x, var2x) -> {
         float var3 = h.at(var0) * (float)Math.sin(var1x);
         float var4 = 24.0F + 8.0F * var0;
         float var5 = (float)Math.cos(var1x);
         var2x[0] = J.at(var0) * var5 + (var5 > 0.0F ? X(var3, var4) : 0.0F);
         var2x[1] = var3;
      };
      var1.on(this.u)
         .m$7(14.0F)
         .m$b(
            ModelHelper6.CallbackLC.line(new ModelRecord(0.0F, 24.0F, 0.0F), new ModelRecord(0.0F, 32.0F, 0.0F)),
            var2,
            112,
            64,
            true,
            false,
            p
         );
      k(var1, 0.0F, 31.99F, 0.0F, 5.04F, 4.2F, 0.13F, var0 -> F);
      var1.m$a(ModelHelper9.EnumLA.DOUBLE)
         .m$b(
            ModelHelper6.CallbackLC.line(new ModelRecord(0.0F, 31.65F, 0.0F), new ModelRecord(0.0F, 32.0F, 0.0F)),
            ModelHelper6.CallbackLB.ellipse(ModelHelper6.CallbackLA.of(4.13F), ModelHelper6.CallbackLA.of(4.92F)),
            80,
            3,
            false,
            false,
            var0 -> m
         );
      var1.m$a(ModelHelper9.EnumLA.DOUBLE)
         .m$7(16.0F)
         .m$b(
            ModelHelper6.CallbackLC.line(new ModelRecord(0.0F, 31.78F, 0.0F), new ModelRecord(0.0F, 31.82F, 0.0F)),
            ModelHelper6.CallbackLB.ellipse(ModelHelper6.CallbackLA.of(4.13F), ModelHelper6.CallbackLA.of(4.92F)),
            80,
            1,
            false,
            true,
            V
         );
      var1.m$a(ModelHelper9.EnumLA.SOLID).m$7(8.0F).on(this.S);
      var1.m$b(
         ModelHelper6.CallbackLC.through(
            new ModelRecord(0.0F, 0.0F, -1.0F),
            new ModelRecord[]{
               new ModelRecord(4.9F, 30.3F, 0.15F),
               new ModelRecord(6.03F, 30.85F, 0.15F),
               new ModelRecord(6.9F, 30.2F, 0.15F),
               new ModelRecord(6.97F, 29.05F, 0.15F),
               new ModelRecord(6.25F, 27.7F, 0.15F),
               new ModelRecord(3.55F, 26.9F, 0.15F)
            }
         ),
         ModelHelper6.CallbackLB.round(ModelHelper6.CallbackLA.curve(0.36F, 0.39F, 0.4F, 0.37F, 0.32F, 0.35F)),
         16,
         42,
         true,
         true,
         p
      );
   }

   private static float k_float(float var0, float var1) {
      float var2 = Math.max(0.0F, Math.min(1.0F, (var1 - 24.0F) / 8.0F));
      float var3 = h.at(var2);
      return -J.at(var2) * (float)Math.sqrt(Math.max(0.015F, 1.0F - var0 * var0 / (var3 * var3))) - X(var0, var1);
   }

   private static float X(float var0, float var1) {
      float var2 = 0.25F * (float)Math.exp(-var0 * var0 / 0.17F - (var1 - 27.65F) * (var1 - 27.65F) / 0.62F);
      float var3 = 0.43F * (float)Math.exp(-var0 * var0 / 0.17F - (var1 - 27.1F) * (var1 - 27.1F) / 0.075F);
      float var4 = Math.abs(var0) - 2.55F;
      float var5 = 0.1F * (float)Math.exp(-var4 * var4 / 0.9F - (var1 - 27.0F) * (var1 - 27.0F) / 0.7F);
      return var2 + var3 + var5;
   }

   private static ModelRecord k(float var0, float var1, float var2) {
      return new ModelRecord(var0, var1, k_float(var0, var1) - var2);
   }

   private void l(ModelHelper7 var1) {
      int var3 = 0;

      label54:
      while (var3 < 2) {
         final float var4 = var3 == 0 ? -1.0F : 1.0F;
         String var5 = var3 == 0 ? "R" : "L";
         int var6 = var1.m$5("eye" + var5, this.u, k(var4 * 1.85F, 28.72F, 0.15F));
         int var7 = var1.m$5("lid" + var5, this.u, k(var4 * 1.85F, 28.72F, 0.15F));
         int var8 = var1.m$5("brow" + var5, this.u, k(var4 * 1.85F, 30.0F, 0.05F));
         ModelHelper6.CallbackLC var9 = new ModelHelper6.CallbackLC() {
            @Override
            public ModelRecord at(float var1) {
               return BallerinaCappuccinaSkinModel.k(var4 * (0.65F + 2.37F * var1), 28.42F + 0.31F * var1, 0.1F);
            }

            @Override
            public ModelRecord ref() {
               return ModelRecord.UP;
            }
         };
         ModelHelper6.CallbackLB var10 = (var0, var1x, var2) -> {
            float var3x = (float)Math.pow(Math.sin(Math.PI * var0), 0.8F);
            float var4x = (float)Math.cos(var1x);
            var2[0] = var3x * (var4x > 0.0F ? 0.79F : 0.58F) * var4x;
            var2[1] = var3x * 0.22F * (float)Math.sin(var1x);
         };
         var1.on(var6).m$7(40.0F).m$b(var9, var10, 32, 28, false, false, k(var4));
         var1.on(var7).m$7(10.0F);
         ModelRecord[] var11 = new ModelRecord[13];
         ModelRecord[] var12 = new ModelRecord[13];
         int var13 = 0;

         while (true) {
            if (var13 >= var11.length) {
               var1.m$i(var11, ModelHelper6.CallbackLA.curve(0.03F, 0.09F, 0.12F, 0.05F), var0 -> R);
               var1.m$i(var12, ModelHelper6.CallbackLA.of(0.035F), var0 -> ModelHelper13.m$8(10450017));
               break;
            }

            float var14 = var13 / 12.0F;
            float var15 = var4 * (0.65F + 2.37F * var14);
            float var16 = (float)Math.pow(Math.sin(Math.PI * var14), 0.8F);
            float var17 = 28.42F + 0.31F * var14;
            var11[var13] = k(var15, var17 + 0.79F * var16, 0.19F);
            var12[var13] = k(var15, var17 - 0.58F * var16, 0.18F);
            if (false) {
               break;
            }

            var13++;
         }

         var13 = 0;

         while (true) {
            if (var13 < 5) {
               float var25 = 2.3F + var13 * 0.145F;
               float var26 = 29.1F - var13 * 0.072F;
               var1.m$i(
                  new ModelRecord[]{
                     k(var4 * var25, var26, 0.2F),
                     k(var4 * (var25 + 0.22F), var26 + 0.11F, 0.23F),
                     k(var4 * (var25 + 0.39F), var26 + 0.31F, 0.23F)
                  },
                  ModelHelper6.CallbackLA.lerp(0.065F, 0.009F),
                  var0 -> R
               );
               var13++;
               if (true) {
                  continue;
               }
            }

            var1.on(var8)
               .m$i(
                  new ModelRecord[]{
                     k(var4 * 0.78F, 30.0F, 0.06F),
                     k(var4 * 1.55F, 30.3F, 0.07F),
                     k(var4 * 2.28F, 30.25F, 0.07F),
                     k(var4 * 3.04F, 29.98F, 0.04F)
                  },
                  ModelHelper6.CallbackLA.curve(0.12F, 0.19F, 0.13F, 0.012F),
                  var0 -> ModelHelper13.m$5(i, R, ModelHelper10.m$0(Math.round(var0.t * 120.0F), 0, 353) * 0.17F)
               );
            var3++;
            if (false) {
               break label54;
            }
            break;
         }
      }

      var1.on(this.u).m$7(12.0F);
      var3 = var1.m$5("mouth", this.u, k(0.0F, 26.28F, 0.05F));
      var1.on(var3)
         .m$7(20.0F)
         .m$b(
            ModelHelper6.CallbackLC.through(
               ModelRecord.UP,
               new ModelRecord[]{k(-1.15F, 26.51F, 0.03F), k(0.0F, 26.28F, 0.09F), k(1.15F, 26.51F, 0.03F)}
            ),
            ModelHelper6.CallbackLB.ellipse(ModelHelper6.CallbackLA.dome(0.26F), ModelHelper6.CallbackLA.dome(0.12F)),
            20,
            28,
            false,
            false,
            var0 -> {
               float var1x = var0.p.x() / 1.15F;
               return var0.p.y() > 26.29F + 0.23F * var1x * var1x
                  ? ModelHelper13.m$8(16775144)
                  : ModelHelper13.m$8(6499370);
            }
         );
      ModelRecord[] var19 = new ModelRecord[17];
      ModelRecord[] var20 = new ModelRecord[17];
      int var21 = 0;

      while (var21 < var19.length) {
         float var22 = -1.15F + 2.3F * var21 / 16.0F;
         float var23 = var22 / 1.15F;
         var19[var21] = k(
            var22, 26.49F + 0.08F * var23 * var23 + 0.065F * (float)Math.sin(Math.abs(var23) * Math.PI * 2.0), 0.12F
         );
         var20[var21] = k(var22, 26.05F + 0.49F * var23 * var23, 0.11F);
         var21++;
         if (false) {
            break;
         }
      }

      var1.m$i(var19, ModelHelper6.CallbackLA.curve(0.01F, 0.09F, 0.095F, 0.09F, 0.01F), var0 -> f);
      var1.m$i(
         var20,
         ModelHelper6.CallbackLA.curve(0.01F, 0.12F, 0.14F, 0.12F, 0.01F),
         var0 -> ModelHelper13.m$5(f, ModelHelper13.m$8(15966869), 0.35F)
      );
      var1.m$7(6.0F);
   }

   private static ModelInterface k(float var0) {
      return var1 -> {
         float var2 = (var1.p.x() - var0 * 1.85F) / 0.64F;
         float var3 = (var1.p.y() - 28.73F) / 0.69F;
         float var4 = (float)Math.sqrt(var2 * var2 + var3 * var3);
         if ((var2 + 0.28F) * (var2 + 0.28F) + (var3 - 0.4F) * (var3 - 0.4F) < 0.055F
            || (var2 - 0.28F) * (var2 - 0.28F) + (var3 + 0.35F) * (var3 + 0.35F) < 0.009F) {
            return ModelHelper13.m$8(16777215);
         } else if (var4 < 0.5F) {
            return ModelHelper13.m$8(1839116);
         } else if (var4 < 1.0F) {
            float var5 = (float)Math.atan2(var3, var2);
            float var6 = ModelHelper10.m$1(var5 * 21.0F, var4 * 8.0F, 358);
            int var7 = ModelHelper13.m$5(
               ModelHelper13.m$8(7027995), ModelHelper13.m$8(12420926), var6 * 0.65F + Math.max(0.0F, -var3) * 0.26F
            );
            return var4 > 0.86F ? ModelHelper13.m$5(var7, R, 0.7F) : var7;
         } else {
            return ModelHelper13.m$5(
               ModelHelper13.m$8(16775661), ModelHelper13.m$8(14336685), Math.min(0.3F, Math.max(0.0F, var4 - 1.2F))
            );
         }
      };
   }

   private void X(ModelHelper7 var1, int var2) {
      float var4 = var2 == 0 ? -1.0F : 1.0F;
      var1.m$7(7.0F)
         .m$2(this.K[var2], this.Z[var2], 0.4F, 0.62F)
         .m$b(
            ModelHelper6.CallbackLC.through(
               new ModelRecord(var4 * 1.9F, 22.1F, 0.0F),
               new ModelRecord(var4 * 3.3F, 21.85F, 0.0F),
               new ModelRecord(var4 * 4.7F, 20.35F, -0.12F),
               new ModelRecord(var4 * 5.75F, 19.45F, -0.25F),
               new ModelRecord(var4 * 6.65F, 18.35F, -0.38F)
            ),
            ModelHelper6.CallbackLB.round(ModelHelper6.CallbackLA.curve(0.64F, 0.68F, 0.47F, 0.5F, 0.31F)),
            20,
            28,
            false,
            true,
            E
         );
      var1.on(this.A[var2]).m$8(new ModelRecord(var4 * 6.94F, 18.0F, -0.39F), 0.43F, 0.55F, 0.23F, E);
      int var5 = 0;

      while (var5 < 4) {
         float var6 = -0.66F + var5 * 0.18F;
         float var7 = new float[]{0.7F, 0.84F, 0.75F, 0.57F}[var5];
         ModelRecord var8 = new ModelRecord(var4 * 7.12F, 17.75F, var6);
         String var11 = var2 == 0 ? "R" : "L";
         int var9 = var1.m$5("finger" + var11 + var5, this.A[var2], var8);
         var1.on(var9)
            .m$i(
               new ModelRecord[]{
                  var8,
                  var8.add(var4 * var7 * 0.45F, -var7 * 0.45F, -0.04F),
                  var8.add(var4 * var7 * 0.7F, -var7, -0.03F)
               },
               ModelHelper6.CallbackLA.lerp(0.105F, 0.055F),
               E
            );
         var5++;
         if (false) {
            break;
         }
      }

      ModelRecord var12 = new ModelRecord(var4 * 6.7F, 18.05F, -0.58F);
      int var13 = var1.m$5("thumb" + (var2 == 0 ? "R" : "L"), this.A[var2], var12);
      var1.on(var13)
         .m$i(
            new ModelRecord[]{var12, var12.add(var4 * 0.1F, -0.44F, -0.26F), var12.add(var4 * 0.38F, -0.7F, -0.32F)},
            ModelHelper6.CallbackLA.lerp(0.15F, 0.065F),
            E
         );
   }

   private void k(ModelHelper7 var1, int var2) {
      float var4 = var2 == 0 ? -1.0F : 1.0F;
      var1.m$7(8.0F)
         .m$2(this.o[var2], this.U[var2], 0.4F, 0.58F)
         .m$b(
            ModelHelper6.CallbackLC.through(
               new ModelRecord(var4 * 1.24F, 16.15F, 0.0F),
               new ModelRecord(var4 * 1.3F, 13.1F, 0.1F),
               new ModelRecord(var4 * 1.02F, 9.2F, -0.08F),
               new ModelRecord(var4 * 0.88F, 6.6F, 0.22F),
               new ModelRecord(var4 * 0.76F, 3.15F, 0.05F)
            ),
            ModelHelper6.CallbackLB.ellipse(
               ModelHelper6.CallbackLA.curve(1.0F, 0.98F, 0.62F, 0.7F, 0.34F),
               ModelHelper6.CallbackLA.curve(0.99F, 0.88F, 0.57F, 0.64F, 0.35F)
            ),
            24,
            40,
            true,
            true,
            E
         );
      float var5 = var4 * 0.76F;
      ModelInterface var6 = var1x -> {
         float var2x = (var1x.p.x() - var5) / 0.38F;
         float var3 = (var1x.p.y() - 2.55F) / 0.85F;
         if (var1x.p.z() < -0.28F && var2x * var2x + var3 * var3 < 1.0F && var1x.p.y() > 1.6F) {
            return E.color(var1x);
         } else if (var1x.p.y() < 0.18F) {
            return ModelHelper13.m$8(11700858);
         } else {
            int var4x = k(var1x.p.x(), var1x.p.y());
            return var2x * var2x + var3 * var3 < 1.22F && var1x.p.z() < -0.28F ? z : var4x;
         }
      };
      var1.on(this.e[var2])
         .m$7(10.0F)
         .m$b(
            ModelHelper6.CallbackLC.through(
               new ModelRecord(var5 + var4 * 0.18F, 0.08F, -0.24F),
               new ModelRecord(var5 + var4 * 0.1F, 0.9F, -0.28F),
               new ModelRecord(var5, 2.0F, 0.0F),
               new ModelRecord(var5, 3.25F, 0.05F)
            ),
            ModelHelper6.CallbackLB.ellipse(
               ModelHelper6.CallbackLA.curve(0.28F, 0.44F, 0.52F, 0.36F),
               ModelHelper6.CallbackLA.curve(0.35F, 0.49F, 0.55F, 0.36F)
            ),
            28,
            24,
            true,
            true,
            var6
         );
      var1.on(this.U[var2])
         .m$a(ModelHelper9.EnumLA.DOUBLE)
         .m$7(12.0F)
         .m$b(
            ModelHelper6.CallbackLC.line(new ModelRecord(var5, 3.22F, 0.05F), new ModelRecord(var5, 4.55F, 0.1F)),
            ModelHelper6.CallbackLB.ellipse(
               ModelHelper6.CallbackLA.lerp(0.37F, 0.47F), ModelHelper6.CallbackLA.lerp(0.37F, 0.44F)
            ),
            40,
            12,
            false,
            false,
            var1x -> {
               float var2x = (float)Math.atan2(var1x.p.x() - var5, -(var1x.p.z() - 0.08F));
               float var3 = (var1x.p.y() - 3.22F) / 1.33F;
               float var4x = Math.abs(var3 - (0.23F + 0.26F * (float)Math.sin(var2x)));
               float var5x = Math.abs(var3 - (0.67F - 0.26F * (float)Math.sin(var2x)));
               return Math.min(var4x, var5x) < 0.115F ? z : 0;
            }
         );
      var1.m$a(ModelHelper9.EnumLA.SOLID).m$7(5.0F);

      for (float var10 : new float[]{-1.0F, 1.0F}) {
         var1.m$i(
            new ModelRecord[]{
               new ModelRecord(var5, 3.91F, 0.49F),
               new ModelRecord(var5 + 0.3F * var10, 4.14F, 0.57F),
               new ModelRecord(var5 + 0.38F * var10, 3.85F, 0.59F),
               new ModelRecord(var5, 3.91F, 0.49F)
            },
            ModelHelper6.CallbackLA.of(0.045F),
            var0 -> z
         );
         if (false) {
            break;
         }
      }
   }

   private void b(ModelHelper7 var1) {
      int var3 = 0;

      while (true) {
         if (var3 < 4) {
            int var4 = var3;
            float var5 = 13.45F + var3 * 0.38F;
            float var6 = 6.65F + var3 * 0.29F;
            ModelHelper6.CallbackLB var7 = (var2, var3x, var4x) -> {
               float var5x = (float)Math.cos(36.0F * var3x + var4 * 0.35F);
               float var6x = 2.1F + (var6 - 2.1F) * (float)Math.pow(var2, 0.72F);
               var6x += (0.035F + 0.17F * var2) * var5x;
               var4x[0] = var6x * (float)Math.cos(var3x) * 0.83F;
               var4x[1] = var6x * (float)Math.sin(var3x);
            };
            if (false) {
               break;
            }

            var1.on(this.x)
               .m$a(ModelHelper9.EnumLA.DOUBLE)
               .m$7(9.0F)
               .m$b(
                  ModelHelper6.CallbackLC.line(
                     new ModelRecord(0.0F, 16.65F + var3 * 0.025F, 0.0F), new ModelRecord(0.0F, var5, 0.0F)
                  ),
                  var7,
                  144,
                  12,
                  false,
                  false,
                  var1x -> {
                     float var2 = 0.5F + 0.5F * (float)Math.cos(36.0F * var1x.a + var4 * 0.35F);
                     int var3x = ModelHelper13.m$5(q, z, 0.42F + var4 * 0.06F + 0.29F * var2);
                     float var4x = ModelHelper10.m$0(
                        Math.round(var1x.u * 240.0F), Math.round(var1x.t * 170.0F), 360 + var4
                     );
                     if (var4 == 3 && var1x.t > 0.18F && var4x < 0.07F) {
                        return 0;
                     } else {
                        return var1x.t > 0.985F && var4x < 0.16F ? 0 : ModelHelper13.m$9(var3x, 0.98F + 0.035F * var4x);
                     }
                  }
               );
            var3++;
            if (true) {
               continue;
            }
         }

         var1.m$a(ModelHelper9.EnumLA.SOLID);
         break;
      }
   }

   private static void k(
      ModelHelper7 var0, float var1, float var2, float var3, float var4, float var5, float var6, ModelInterface var7
   ) {
      ModelHelper6.CallbackLC var8 = var5x -> {
         float var6x = var5x * (float) (Math.PI * 2);
         return new ModelRecord(var1 + var4 * (float)Math.cos(var6x), var2, var3 + var5 * (float)Math.sin(var6x));
      };
      var0.m$b(var8, ModelHelper6.CallbackLB.round(ModelHelper6.CallbackLA.of(var6)), 12, 96, false, false, var7);
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      this.W.m$d(var1);
      if (var2.emote) {
         this.W.m$k(var1, var2, this.W.m$j(var2, this.n));
      }

      var1.m$c(this.u, -12.0F, 0.0F, 0.0F);
   }

   @Override
   public int m$1(boolean var1) {
      this.m$f();
      return this.K[var1 ? 0 : 1];
   }
}
