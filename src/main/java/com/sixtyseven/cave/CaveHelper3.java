package com.sixtyseven.cave;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public final class CaveHelper3 {
   private static final int O = 48;
   private static final int l = 2;
   private static final int X = 256;
   private final List<CaveHelper8> B = new ArrayList<>();
   private final List<CaveHelper8> k = new ArrayList<>();
   private final List<double[]> a = new ArrayList<>();
   private int b;

   public List<CaveHelper8> m$2() {
      return this.B;
   }

   public void m$1(CaveHelper11.CavesData var1, double var2, double var4) {
      this.b++;

      for (CaveHelper11.DataLC var8 : var1.tunnels()) {
         CaveHelper8 var9 = null;

         for (CaveHelper8 var11 : this.B) {
            if (!var11.gone && var11.matches(var8)) {
               var11.seenInScan = this.b;
               if (var9 == null) {
                  var9 = var11;
               } else {
                  CaveHelper8 var12 = var11.m$e() > var9.m$e() ? var11 : var9;
                  CaveHelper8 var13 = var12 == var11 ? var9 : var11;
                  var12.m$0(var13);
                  var13.gone = true;
                  var9 = var12;
               }
            }
         }

         if (var9 == null) {
            CaveHelper8 var16 = new CaveHelper8(var8, var2, var4);
            var16.seenInScan = this.b;
            this.B.add(var16);
            if (!this.k(var16)) {
               this.k.add(var16);
            }
         } else {
            var9.extend(var8);
         }
      }

      for (CaveHelper8 var15 : this.B) {
         if (var15.seenInScan == this.b) {
            var15.misses = 0;
         } else if (var15.m$6(var1) && ++var15.misses >= 2) {
            var15.gone = true;
         }
      }
   }

   private boolean k(CaveHelper8 var1) {
      for (double[] var4 : this.a) {
         if (var1.m$g((int)var4[0], var4[1], var4[2], var4[3], var4[4])) {
            return true;
         }
      }

      return false;
   }

   public List<CaveHelper8> m$4() {
      ArrayList var2 = new ArrayList();

      for (CaveHelper8 var4 : this.k) {
         if (!var4.gone) {
            var2.add(var4);
            if (this.a.size() >= 256) {
               this.a.remove(0);
            }

            this.a.add(new double[]{var4.floorY, var4.m$1(), var4.az(), var4.m$3(), var4.bz()});
         }
      }

      this.k.clear();
      return var2;
   }

   public void m$3(double var1, double var3, double var5, int var7, double var8) {
      this.B.sort(Comparator.comparingDouble(var6 -> var6.m$8(var1, var3, var5)));
      int var11 = 0;
      int var12 = 0;

      for (CaveHelper8 var14 : this.B) {
         if (++var12 > 48 || var14.m$8(var1, var3, var5) > var8) {
            var14.gone = true;
         }

         var14.wanted = !var14.gone && var11 < var7;
         if (var14.wanted) {
            var11++;
         }
      }
   }

   public void m$0(float var1, boolean var2) {
      float var4 = 1.0F - (float)Math.exp(-var1 * 7.0F);
      boolean var3 = false;
      float var5 = 1.0F - (float)Math.exp(-var1 * 3.0F);
      Iterator var6 = this.B.iterator();

      while (true) {
         if (var6.hasNext()) {
            CaveHelper8 var7 = (CaveHelper8)var6.next();
            if (var3) {
               break;
            }

            var7.fade = var7.fade + ((var2 && var7.wanted && !var7.gone ? 1 : 0) - var7.fade) * var4;
            var7.m$c(var5);
            if (!var3) {
               continue;
            }
         }

         this.B.removeIf(var0 -> var0.gone && var0.fade < 0.01F);
         break;
      }
   }

   public void clear() {
      this.B.clear();
      this.k.clear();
      this.a.clear();
   }
}
