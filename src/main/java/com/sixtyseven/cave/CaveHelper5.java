package com.sixtyseven.cave;

import java.util.Arrays;
import java.util.List;

final class CaveHelper5 {
   private static final byte G = 1;
   private static final byte W = 6;
   private static final int z = 64;
   private static final int j = 128;
   private static final int P = 96;
   private static final float k = 0.5F;
   private static final float km = 1.6F;
   private static final int H = Math.round(6.4F);
   private static final int b = 5;
   private static final int k6 = 8;
   private static final float v = 2.5F;
   private static final float o = 0.5F;
   private static final int Z = 5;
   private static final float O = 0.25F;
   private static final float S = 3.25F;
   private static final float w = 1.25F;
   private static final float e = 4.75F;
   private static final float d = 1.5F;
   private static final int A = 6;
   private static final int L = 1;
   private static final int kM = 2;
   private static final int h = 4;
   private static final int F = 8;
   private static final int M = 16;
   private static final int y = 32;
   private static final int T = 64;
   private static final int[] c = new int[]{1, 0, 2};
   private static final float kA = 0.5F;
   private static final int D = 6;
   private static final int I = 9;
   private static final float[] B = new float[96];
   private static final float[] x = new float[96];
   private byte[] V;
   private int R;
   private int N;
   private int u;
   private int t;
   private int l;
   private CaveHelper6 m;
   private List<CaveHelper11.DataLC> p;
   private byte[] g = new byte[0];
   private int[] E = new int[0];
   private int[] J = new int[0];
   private int[] K = new int[0];
   private int[] Q = new int[0];
   private int[] C = new int[0];
   private int s;
   private float[] i = new float[0];
   private float[] f = new float[0];
   private boolean[] U = new boolean[0];
   private float[] X = new float[0];
   private int[] Y = new int[0];
   private int a;
   private byte[] q = new byte[0];
   private final float[] k_ = new float[3];
   private final float[] r = new float[3];
   private boolean kY;
   private boolean n;

   void m$0(CaveHelper6 var1, byte[] var2, int var3, int var4, int var5, int var6, List<CaveHelper11.DataLC> var7) {
      this.m = var1;
      this.V = var2;
      this.R = var3;
      this.N = var5;
      this.u = var3 * var5;
      this.t = var6;
      this.l = Math.max(12, Math.round(var6 * 1.6F));
      this.p = var7;
      int var9 = this.u;
      if (this.g.length < var9) {
         this.g = new byte[var9];
         this.E = new int[var9];
         this.J = new int[var9];
         this.K = new int[var9];
         this.Q = new int[var9];
         this.C = new int[var9];
      }

      this.a = (int)((var3 + var5) / 0.5F) + 2;
      if (this.Y.length < this.a * 2 + 2) {
         this.Y = new int[this.a * 2 + 2];
      }

      for (int var10 = 1; var10 + 3 < var4; var10++) {
         if (this.k_int(var10) >= this.l) {
            this.k();
            this.k_void(var10);
         }
      }

      this.m = null;
      this.p = null;
   }

   private boolean X(int var1) {
      return (this.V[var1] & 6) != 0;
   }

   private boolean k(int var1) {
      return (this.V[var1] & 7) == 1;
   }

   private int k_int(int var1) {
      int var3 = 0;
      int var4 = var1 * this.u;

      for (int var5 = 0; var5 < this.u; var5++) {
         int var6 = var4 + var5;
         boolean var7 = this.X(var6)
            && this.X(var6 + this.u)
            && this.X(var6 + 2 * this.u)
            && this.k(var6 - this.u)
            && this.k(var6 + 3 * this.u);
         this.g[var5] = (byte)(var7 ? 1 : 0);
         if (var7) {
            var3++;
         }
      }

      return var3;
   }

   private void k() {
      Arrays.fill(this.K, 0, this.u, Integer.MAX_VALUE);
      this.X(1, 0);
      this.X(0, 1);
      this.X(1, 1);
      this.X(1, -1);

      for (int var2 = 0; var2 < this.u; var2++) {
         if (this.g[var2] != 0 && this.K[var2] <= 5) {
            this.g[var2] = 2;
         }
      }
   }

   private void X(int var1, int var2) {
      int var4 = this.R;
      int var5 = this.N;
      boolean var6 = var2 >= 0;

      for (int var7 = 0; var7 < var5; var7++) {
         int var8 = var6 ? var7 : var5 - 1 - var7;

         for (int var9 = 0; var9 < var4; var9++) {
            int var10 = var8 * var4 + var9;
            if (this.g[var10] == 0) {
               this.E[var10] = 0;
            } else {
               int var11 = var9 - var1;
               int var12 = var8 - var2;
               this.E[var10] = var11 >= 0 && var11 < var4 && var12 >= 0 && var12 < var5
                  ? this.E[var12 * var4 + var11] + 1
                  : 1;
            }
         }
      }

      for (int var14 = var5 - 1; var14 >= 0; var14--) {
         int var15 = var6 ? var14 : var5 - 1 - var14;

         for (int var16 = var4 - 1; var16 >= 0; var16--) {
            int var17 = var15 * var4 + var16;
            if (this.g[var17] != 0) {
               int var18 = var16 + var1;
               int var19 = var15 + var2;
               int var13 = var19 * var4 + var18;
               this.J[var17] = var18 >= 0 && var18 < var4 && var19 >= 0 && var19 < var5 && this.g[var13] != 0
                  ? this.J[var13]
                  : this.E[var17];
               this.K[var17] = Math.min(this.K[var17], this.J[var17]);
            }
         }
      }
   }

   private void k_void(int var1) {
      int var3 = this.R;
      int var4 = this.N;

      for (int var5 = 0; var5 < this.u; var5++) {
         if (this.g[var5] == 2 && this.Q[var5] != this.s + 1) {
            int var6 = 0;
            this.C[var6++] = var5;
            this.Q[var5] = this.s + 1;

            for (int var7 = 0; var7 < var6; var7++) {
               int var8 = this.C[var7];
               int var9 = var8 % var3;
               int var10 = var8 / var3;

               for (int var11 = -2; var11 <= 2; var11++) {
                  int var12 = var10 + var11;
                  if (var12 >= 0 && var12 < var4) {
                     for (int var13 = -2; var13 <= 2; var13++) {
                        int var14 = var9 + var13;
                        if (var14 >= 0 && var14 < var3) {
                           int var15 = var12 * var3 + var14;
                           if (this.g[var15] == 2 && this.Q[var15] != this.s + 1) {
                              this.Q[var15] = this.s + 1;
                              this.C[var6++] = var15;
                           }
                        }
                     }
                  }
               }
            }

            if (var6 >= this.l) {
               this.k(var1, var6);
            }
         }
      }

      this.s++;
   }

   private void k(int var1, int var2) {
      if (this.i.length < var2) {
         this.i = new float[var2];
         this.f = new float[var2];
         this.U = new boolean[var2];
         this.X = new float[var2];
      }

      int var4 = 0;

      while (var4 < var2) {
         int var5 = this.C[var4];
         this.i[var4] = var5 % this.R + 0.5F;
         this.f[var4] = var5 / this.R + 0.5F;
         this.U[var4] = true;
         var4++;
         if (false) {
            break;
         }
      }

      var4 = var2;
      int var32 = 0;

      label188:
      while (var32 < 8 && var4 >= this.l) {
         int var6 = 0;
         int var7 = 0;
         float var8 = 0.0F;
         int var9 = 0;

         while (var9 < 96) {
            float var10 = x[var9];
            float var11 = B[var9];
            int var12 = Integer.MAX_VALUE;
            if (false) {
               continue label188;
            }

            int var13 = Integer.MIN_VALUE;

            for (int var14 = 0; var14 < var2; var14++) {
               if (this.U[var14]) {
                  int var15 = (int)Math.floor((this.f[var14] * var11 - this.i[var14] * var10) / 0.5F) + this.a;
                  this.Y[var15]++;
                  var12 = Math.min(var12, var15);
                  var13 = Math.max(var13, var15);
               }
            }

            int var39 = 0;

            for (int var42 = var12; var42 <= var13; var42++) {
               var39 += this.Y[var42];
               if (var42 - H >= var12) {
                  var39 -= this.Y[var42 - H];
               }

               if (var39 > var6) {
                  var6 = var39;
                  var7 = var9;
                  var8 = (var42 + 1 - H / 2.0F - this.a) * 0.5F;
               }
            }

            Arrays.fill(this.Y, var12, var13 + 1, 0);
            var9++;
            if (false) {
               break;
            }
         }

         float var33 = B[var7];
         float var34 = x[var7];
         float var35 = -var34 * var8;
         float var36 = var33 * var8;
         int var37 = 0;

         while (var37 < 2) {
            double var40 = 0.0;
            double var16 = 0.0;
            double var18 = 0.0;

            for (int var20 = 0; var20 < var2; var20++) {
               if (this.U[var20]
                  && Math.abs((this.i[var20] - var35) * -var34 + (this.f[var20] - var36) * var33) <= 1.6F) {
                  var40++;
                  var16 += this.i[var20];
                  var18 += this.f[var20];
               }
            }

            if (var40 < 3.0) {
               break;
            }

            var16 /= var40;
            var18 /= var40;
            double var50 = 0.0;
            double var22 = 0.0;
            double var24 = 0.0;

            for (int var26 = 0; var26 < var2; var26++) {
               if (this.U[var26]
                  && Math.abs((this.i[var26] - var35) * -var34 + (this.f[var26] - var36) * var33) <= 1.6F) {
                  double var27 = this.i[var26] - var16;
                  double var29 = this.f[var26] - var18;
                  var50 += var27 * var27;
                  var22 += var27 * var29;
                  var24 += var29 * var29;
               }
            }

            double var53 = 0.5 * Math.atan2(2.0 * var22, var50 - var24);
            float var28 = (float)Math.cos(var53);
            float var54 = (float)Math.sin(var53);
            float var30 = var28 * var33 + var54 * var34;
            if (Math.abs(var30) >= 0.96F) {
               var33 = var30 < 0.0F ? -var28 : var28;
               var34 = var30 < 0.0F ? -var54 : var54;
            }

            var35 = (float)var16;
            var36 = (float)var18;
            var37++;
            if (false) {
               break;
            }
         }

         float var38 = -var34;
         float var41 = var33;
         int var43 = 0;

         for (int var45 = 0; var45 < var2; var45++) {
            if (this.U[var45] && Math.abs((this.i[var45] - var35) * var38 + (this.f[var45] - var36) * var41) <= 1.6F) {
               this.X[var43++] = (this.i[var45] - var35) * var33 + (this.f[var45] - var36) * var34;
            }
         }

         if (var43 == 0) {
            break;
         }

         Arrays.sort(this.X, 0, var43);
         int var46 = 0;
         int var17 = 0;
         int var48 = 0;

         for (int var19 = 1; var19 <= var43; var19++) {
            if (var19 == var43 || this.X[var19] - this.X[var19 - 1] > 2.5F) {
               if (this.X[var19 - 1] - this.X[var48] > this.X[var17] - this.X[var46]) {
                  var46 = var48;
                  var17 = var19 - 1;
               }

               var48 = var19;
            }
         }

         float var49 = this.X[var46];
         float var51 = this.X[var17];
         if (var51 - var49 + 1.0F >= this.t) {
            this.X(var1, var49, var51, var35, var36, var33, var34);
         }

         int var21 = 0;

         for (int var52 = 0; var52 < var2; var52++) {
            if (this.U[var52] && Math.abs((this.i[var52] - var35) * var38 + (this.f[var52] - var36) * var41) <= 1.6F) {
               float var23 = (this.i[var52] - var35) * var33 + (this.f[var52] - var36) * var34;
               if (var23 >= var49 - 1.0F && var23 <= var51 + 1.0F) {
                  this.U[var52] = false;
                  var21++;
               }
            }
         }

         if (var21 == 0) {
            break;
         }

         var4 -= var21;
         var32++;
         if (false) {
            break;
         }
      }
   }

   private void X(int var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var9 = -var7;
      float var10 = var6;
      int var11 = (int)((var3 - var2) / 0.5F) + 1;
      if (this.q.length < var11) {
         this.q = new byte[var11 * 2];
      }

      int var12 = 0;

      while (true) {
         if (var12 >= var11) {
            var12 = -1;
            break;
         }

         float var13 = var2 + var12 * 0.5F;
         this.q[var12] = (byte)this.k(var1, var4 + var6 * var13, var5 + var7 * var13, var9, var10);
         if (false) {
            break;
         }

         var12++;
      }

      int var28 = -1;
      int var14 = 0;
      int var15 = 0;
      int var16 = 0;
      int var17 = 0;
      int var18 = 0;
      int var19 = 0;
      int var20 = 0;
      int var21 = 0;
      int var22 = 0;

      for (int var23 = 0; var23 <= var11; var23++) {
         byte var24 = var23 < var11 ? this.q[var23] : 0;
         if ((var24 & 1) != 0) {
            if (var12 < 0) {
               var12 = var23;
            }

            var28 = var23;
            var14++;
            var15 += (var24 & 2) != 0 ? 1 : 0;
            var16 += (var24 & 16) != 0 ? 1 : 0;
            var17 += (var24 & 64) != 0 ? 1 : 0;
            var18 += (var24 & 4) != 0 ? 1 : 0;
            var19 += var21;
            var20 += var22 + ((var24 & 32) != 0 ? 1 : 0);
            var21 = 0;
            var22 = 0;
            if (true) {
               continue;
            }
         }

         if (var12 >= 0) {
            var21 += (var24 & 8) != 0 ? 1 : 0;
            var22 += (var24 & 32) != 0 ? 1 : 0;
            if (var23 >= var11 || var23 - var28 > 5) {
               int var25 = var28 - var12 + 1;
               float var26 = (var28 - var12) * 0.5F + 1.0F;
               boolean var27 = var26 >= this.t
                  && var14 * 5 >= var25 * 4
                  && var15 * 10 >= var14 * 7
                  && var16 * 10 >= var14 * 6
                  && var17 * 10 >= var14 * 9
                  && var20 * 20 <= var25
                  && var19 * 12 <= var25
                  && var18 * 4 <= var14;
               if (var27) {
                  this.k(var1, var2 + var12 * 0.5F - 0.5F, var2 + var28 * 0.5F + 0.5F, var4, var5, var6, var7);
               }

               var12 = -1;
               var14 = 0;
               var15 = 0;
               var16 = 0;
               var17 = 0;
               var18 = 0;
               var19 = 0;
               var20 = 0;
               var21 = 0;
               var22 = 0;
            }
         }
      }
   }

   private int k(int var1, float var2, float var3, float var4, float var5) {
      int var7 = this.k(var2, var3);
      if (var7 < 0) {
         return 0;
      } else {
         int var8 = var1 * this.u + var7;
         int var9 = 0;
         int var10 = 0;

         while (var10 < 3) {
            byte var11 = this.V[var8 + var10 * this.u];
            var9 |= (var11 & 64) != 0 ? 32 : 0;
            var9 |= (var11 & 128) != 0 ? 8 : 0;
            var10++;
            if (false) {
               break;
            }
         }

         if (this.X(var8) && this.X(var8 + this.u) && this.X(var8 + 2 * this.u)) {
            int var21 = 0;
            int var23 = 0;
            boolean var12 = this.k(var8 - this.u);
            boolean var13 = this.k(var8 + 3 * this.u);
            var21 += (var12 ? 1 : 0) + (var13 ? 1 : 0);
            var23 += var12 && (this.V[var8 - this.u] & 128) != 0 ? 1 : 0;
            var23 += var13 && (this.V[var8 + 3 * this.u] & 128) != 0 ? 1 : 0;
            this.n = false;
            int var14 = 0;

            while (var14 < 3) {
               float var15 = this.k_float(var1 + var14, var2, var3, -var4, -var5);
               var23 += var15 > 0.0F && this.kY ? 1 : 0;
               float var16 = this.k_float(var1 + var14, var2, var3, var4, var5);
               var23 += var16 > 0.0F && this.kY ? 1 : 0;
               var21 += (var15 > 0.0F ? 1 : 0) + (var16 > 0.0F ? 1 : 0);
               this.k_[var14] = var15;
               this.r[var14] = var16;
               var14++;
               if (false) {
                  break;
               }
            }

            float var27 = -1.0F;
            float var28 = 0.0F;

            for (int var19 : c) {
               if (this.k_[var19] > 0.0F && this.r[var19] > 0.0F) {
                  var27 = this.k_[var19] + this.r[var19];
                  var28 = Math.abs(this.r[var19] - this.k_[var19]) / 2.0F;
                  break;
               }
            }

            if (var21 >= 6 && var27 >= 1.25F && var27 <= 4.75F && var28 <= 1.5F) {
               var9 |= 1;
            }

            if (var12 && var13) {
               var9 |= 2;
            }

            if (k(this.k_) && k(this.r)) {
               var9 |= 16;
            }

            if (this.k(var1, var7, var4, var5) >= 3) {
               var9 |= 64;
            }

            if (var23 * 2 > var21) {
               var9 |= 4;
            }

            if (this.n) {
               var9 |= 32;
            }

            return var9;
         } else {
            return var9;
         }
      }
   }

   private int k(int var1, int var2, float var3, float var4) {
      boolean var6 = Math.abs(var3) >= Math.abs(var4);
      int var7 = var6 ? var2 % this.R : var2 / this.R;
      int var8 = var6 ? this.R : this.N;
      int var9 = var6 ? 1 : this.R;
      int var10 = Integer.MAX_VALUE;
      int var11 = 0;

      while (var11 < 3) {
         int var12 = (var1 + var11) * this.u + var2;
         int var13 = 1;
         int var14 = 1;

         while (var14 <= 4 && var7 - var14 >= 0 && this.X(var12 - var14 * var9)) {
            var13++;
            var14++;
            if (false) {
               break;
            }
         }

         var14 = 1;

         while (true) {
            if (var14 <= 4 && var7 + var14 < var8 && this.X(var12 + var14 * var9)) {
               var13++;
               var14++;
               if (true) {
                  continue;
               }
            }

            var10 = Math.min(var10, var13);
            var11++;
            if (false) {
               return var10;
            }
            break;
         }
      }

      return var10;
   }

   private static boolean k(float[] var0) {
      float var1 = Math.min(var0[0], Math.min(var0[1], var0[2]));
      float var2 = Math.max(var0[0], Math.max(var0[1], var0[2]));
      return var1 > 0.0F && var2 - var1 <= 0.5F;
   }

   private float k_float(int var1, float var2, float var3, float var4, float var5) {
      for (float var7 = 0.25F; var7 <= 3.25F; var7 += 0.25F) {
         int var8 = this.k(var2 + var4 * var7, var3 + var5 * var7);
         if (var8 < 0) {
            return -2.0F;
         }

         int var9 = var1 * this.u + var8;
         if ((this.V[var9] & 1) == 0) {
            return -2.0F;
         }

         if ((this.V[var9] & 64) != 0) {
            this.n = true;
         }

         if (!this.X(var9)) {
            this.kY = (this.V[var9] & 128) != 0;
            return var7;
         }
      }

      return -1.0F;
   }

   private int k(float var1, float var2) {
      int var3 = (int)Math.floor(var1);
      int var4 = (int)Math.floor(var2);
      return var3 >= 0 && var3 < this.R && var4 >= 0 && var4 < this.N ? var4 * this.R + var3 : -1;
   }

   private void k(int var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = -var7;
      CaveHelper11.EnumLE var10 = this.k_c1052321250091(
         var1, var4 + var6 * (var2 - 1.0F), var5 + var7 * (var2 - 1.0F), var8, var6
      );
      CaveHelper11.EnumLE var11 = this.k_c1052321250091(
         var1, var4 + var6 * (var3 + 1.0F), var5 + var7 * (var3 + 1.0F), var8, var6
      );
      CaveHelper6 var12 = this.m;
      this.p
         .add(
            new CaveHelper11.DataLC(
               var12.minY + var1,
               var12.minX + var4 + var6 * var2,
               var12.minZ + var5 + var7 * var2,
               var12.minX + var4 + var6 * var3,
               var12.minZ + var5 + var7 * var3,
               var10,
               var11
            )
         );
   }

   private CaveHelper11.EnumLE k_c1052321250091(int var1, float var2, float var3, float var4, float var5) {
      int var7 = 0;

      for (int var8 = -1; var8 <= 1; var8++) {
         int var9 = this.k(var2 + var4 * var8, var3 + var5 * var8);
         if (var9 < 0) {
            return CaveHelper11.EnumLE.EDGE;
         }

         int var10 = 0;

         while (var10 < 3) {
            int var11 = (var1 + var10) * this.u + var9;
            if ((this.V[var11] & 1) == 0) {
               return CaveHelper11.EnumLE.EDGE;
            }

            var7 += this.X(var11) ? 1 : 0;
            var10++;
            if (false) {
               break;
            }
         }
      }

      return var7 <= 2 ? CaveHelper11.EnumLE.DEAD : CaveHelper11.EnumLE.OPEN;
   }

   static {
      for (int var0 = 0; var0 < 96; var0++) {
         double var1 = Math.PI * var0 / 96.0;
         B[var0] = (float)Math.cos(var1);
         x[var0] = (float)Math.sin(var1);
      }
   }
}
