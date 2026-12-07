package com.sixtyseven.cave;

import com.sixtyseven.render.RenderHelper;
import java.util.Arrays;

final class CaveHelper12 {
   private static final int[] k = new int[]{1, -1, 0, 0, 0, 0};
   private static final int[] r = new int[]{0, 0, 1, -1, 0, 0};
   private static final int[] b = new int[]{0, 0, 0, 0, 1, -1};
   private static final float X = 0.02F;
   private byte[] B = new byte[256];
   private int[] l = new int[4096];
   private int O;
   private int q;
   private int a;

   CaveHelper4 m$0(
      long var1,
      int var3,
      int var4,
      byte[] var5,
      byte[] var6,
      byte[] var7,
      byte[] var8,
      byte[] var9,
      CaveHelper12.DataLB var10,
      CaveHelper12.FluidsData var11
   ) {
      this.O = 0;
      this.q = Integer.MAX_VALUE;
      this.a = Integer.MIN_VALUE;
      int var13 = var10.top() - var10.bottom() + 1;
      if (this.B.length < 16 * Math.max(16, var13)) {
         this.B = new byte[16 * Math.max(16, var13)];
      }

      for (int var14 = 0; var14 < 6; var14++) {
         boolean var15 = r[var14] != 0;
         int var16 = var15 ? var13 : 16;
         int var17 = var15 ? 16 : var13;

         for (int var18 = 0; var18 < var16; var18++) {
            boolean var19 = false;

            for (int var20 = 0; var20 < 16; var20++) {
               int var21 = 0;

               while (var21 < var17) {
                  int var22;
                  int var23;
                  int var24;
                  label109: {
                     if (k[var14] != 0) {
                        var22 = var18;
                        var24 = var20;
                        var23 = var10.bottom() + var21;
                        if (true) {
                           break label109;
                        }
                     }

                     if (var15) {
                        var23 = var10.bottom() + var18;
                        var22 = var20;
                        var24 = var21;
                        if (true) {
                           break label109;
                        }
                     }

                     var24 = var18;
                     var22 = var20;
                     var23 = var10.bottom() + var21;
                  }

                  int var25 = CaveHelper7.m$4(var5, CaveHelper7.index(var22, var23, var24, var10.lo()));
                  byte var26 = 0;
                  if ((var25 == 1 || var11.fluids() && (var25 == 2 || var25 == 3))
                     && k(var22 + k[var14], var23 + r[var14], var24 + b[var14], var5, var6, var7, var8, var9, var10)) {
                     var26 = (byte)var25;
                     var19 = true;
                  }

                  this.B[var20 * var17 + var21] = var26;
                  var21++;
                  if (false) {
                     break;
                  }
               }
            }

            if (var19) {
               this.k(var17, var14, var18, var10, var11);
            }
         }
      }

      int var27 = this.O / 16;
      return new CaveHelper4(
         var1,
         var3 << 4,
         var10.lo(),
         var4 << 4,
         var27 == 0 ? var10.lo() : this.q,
         var27 == 0 ? var10.lo() : this.a,
         var27,
         Arrays.copyOf(this.l, this.O)
      );
   }

   private static boolean k(
      int var0,
      int var1,
      int var2,
      byte[] var3,
      byte[] var4,
      byte[] var5,
      byte[] var6,
      byte[] var7,
      CaveHelper12.DataLB var8
   ) {
      if (var1 >= var8.lo() && var1 <= var8.hi()) {
         byte[] var10 = var3;
         if (var0 < 0) {
            var10 = var5;
            var0 += 16;
            if (true) {
               return var5 != null && CaveHelper7.m$4(var5, CaveHelper7.index(var0, var1, var2, var8.lo())) == 0;
            }
         }

         if (var0 > 15) {
            var10 = var4;
            var0 -= 16;
            if (true) {
               return var4 != null && CaveHelper7.m$4(var4, CaveHelper7.index(var0, var1, var2, var8.lo())) == 0;
            }
         }

         if (var2 < 0) {
            var10 = var7;
            var2 += 16;
            if (true) {
               return var7 != null && CaveHelper7.m$4(var7, CaveHelper7.index(var0, var1, var2, var8.lo())) == 0;
            }
         }

         if (var2 > 15) {
            var10 = var6;
            var2 -= 16;
         }

         return var10 != null && CaveHelper7.m$4(var10, CaveHelper7.index(var0, var1, var2, var8.lo())) == 0;
      } else {
         return false;
      }
   }

   private void k(int var1, int var2, int var3, CaveHelper12.DataLB var4, CaveHelper12.FluidsData var5) {
      byte[] var7 = this.B;

      label68:
      for (int var8 = 0; var8 < 16; var8++) {
         int var9 = 0;

         while (var9 < var1) {
            byte var10 = var7[var8 * var1 + var9];
            if (var10 == 0) {
               var9++;
            } else {
               int var11 = 1;

               while (var9 + var11 < var1 && var7[var8 * var1 + var9 + var11] == var10) {
                  var11++;
               }

               int var12;
               label52:
               for (var12 = 1; var8 + var12 < 16; var12++) {
                  int var13 = (var8 + var12) * var1 + var9;

                  for (int var14 = 0; var14 < var11; var14++) {
                     if (var7[var13 + var14] != var10) {
                        break label52;
                     }
                  }
               }

               int var15 = 0;

               while (true) {
                  if (var15 < var12) {
                     Arrays.fill(var7, (var8 + var15) * var1 + var9, (var8 + var15) * var1 + var9 + var11, (byte)0);
                     var15++;
                     if (true) {
                        continue;
                     }
                  }

                  this.k(var2, var3, var8, var9, var12, var11, var10, var4, var5);
                  var9 += var11;
                  if (false) {
                     continue label68;
                  }
                  break;
               }
            }
         }
      }
   }

   private void k(
      int var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      CaveHelper12.DataLB var8,
      CaveHelper12.FluidsData var9
   ) {
      int var11 = var2 + (var1 % 2 == 0 ? 1 : 0);
      int var12 = var8.bottom() - var8.lo();
      if (this.l.length < this.O + 16) {
         this.l = Arrays.copyOf(this.l, this.l.length * 2);
      }

      boolean var13 = var1 == 1 || var1 == 3 || var1 == 4;
      int var14 = 0;

      while (var14 < 4) {
         int var18;
         int var19;
         int var20;
         label90: {
            int var15 = var13 ? (4 - var14) % 4 : var14;
            int var16 = var15 != 1 && var15 != 2 ? var3 : var3 + var5;
            int var17 = var15 >= 2 ? var4 + var6 : var4;
            if (k[var1] != 0) {
               var18 = var11;
               var19 = var12 + var17;
               var20 = var16;
               if (true) {
                  break label90;
               }
            }

            if (r[var1] != 0) {
               var18 = var16;
               var19 = var12 + var11;
               var20 = var17;
               if (true) {
                  break label90;
               }
            }

            var18 = var16;
            var19 = var12 + var17;
            var20 = var11;
         }

         int var21 = var8.lo() + var19;
         this.q = Math.min(this.q, var21);
         this.a = Math.max(this.a, var21);
         float var22 = var1 % 2 == 0 ? -0.02F : 0.02F;
         this.l[this.O++] = Float.floatToRawIntBits(var18 + (k[var1] != 0 ? var22 : 0.0F));
         this.l[this.O++] = Float.floatToRawIntBits(var19 + (r[var1] != 0 ? var22 : 0.0F));
         this.l[this.O++] = Float.floatToRawIntBits(var20 + (b[var1] != 0 ? var22 : 0.0F));
         this.l[this.O++] = k(k(var7, var21, var8, var9));
         var14++;
         if (false) {
            break;
         }
      }
   }

   private static int k(int var0, int var1, CaveHelper12.DataLB var2, CaveHelper12.FluidsData var3) {
      if (var0 == 2) {
         return var3.water();
      } else if (var0 == 3) {
         return var3.lava();
      } else {
         float var4 = (float)(var1 - var2.bottom()) / Math.max(1, var2.top() + 1 - var2.bottom());
         return RenderHelper.m$6(var3.bottom(), var3.top(), Math.max(0.0F, Math.min(1.0F, var4)));
      }
   }

   private static int k(int var0) {
      return var0 & -16711936 | (var0 & 0xFF) << 16 | var0 >> 16 & 0xFF;
   }

   record DataLB(int id, int bottom, int top, int lo, int hi) {
   }

   record FluidsData(boolean fluids, int top, int bottom, int water, int lava) {
   }
}
