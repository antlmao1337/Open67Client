package com.sixtyseven.cave;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public final class CaveHelper10 {
   private static final int a = 64;
   private static final double b = 8.0;
   private static final int k = 2;
   private final List<CaveHelper> l = new ArrayList<>();
   private List<CaveHelper> B = List.of();
   private CaveHelper X;

   public List<CaveHelper> m$4() {
      return this.l;
   }

   public CaveHelper m$3() {
      return this.X;
   }

   public int[] m$2() {
      this.B = List.copyOf(this.l);
      int[] var2 = new int[this.B.size() * 3];
      int var3 = 0;

      while (var3 < this.B.size()) {
         CaveHelper var4 = this.B.get(var3);
         var2[var3 * 3] = var4.spotX;
         var2[var3 * 3 + 1] = var4.spotY;
         var2[var3 * 3 + 2] = var4.spotZ;
         var3++;
         if (false) {
            break;
         }
      }

      return var2;
   }

   public void m$1(CaveHelper11.CavesData var1) {
      for (CaveHelper11.CellsData var4 : var1.caves()) {
         CaveHelper var5 = null;

         for (int var9 : var4.known()) {
            CaveHelper var10 = this.B.get(var9);
            if (var5 == null || var10.m$4() > var5.m$4()) {
               var5 = var10;
            }
         }

         if (var5 == null) {
            this.l.add(new CaveHelper(var4));
         } else {
            for (int var16 : var4.known()) {
               CaveHelper var17 = this.B.get(var16);
               if (var17 != var5) {
                  var17.gone = true;
               }
            }

            var5.gone = false;
            var5.m$m(var4);
            if (false) {
               break;
            }
         }
      }

      for (int var11 = 0; var11 < var1.blocked().length; var11++) {
         CaveHelper var12 = this.B.get(var11);
         var12.misses = var1.blocked()[var11] ? var12.misses + 1 : 0;
         if (var12.misses >= 2) {
            var12.gone = true;
         }
      }
   }

   public void m$5(double var1, double var3, double var5, int var7, int var8, int var9, double var10) {
      this.l.sort(Comparator.comparingDouble(var6 -> var6.m$8(var1, var3, var5)));
      CaveHelper var13 = null;

      for (CaveHelper var15 : this.l) {
         if (!var15.gone && var15.m$f() >= Math.max(var7, var8)) {
            var13 = var15;
            break;
         }
      }

      boolean var19 = this.X != null
         && !this.X.gone
         && this.X.m$f() >= Math.max(var7, var8)
         && var13 != null
         && this.X.m$8(var1, var3, var5) <= var13.m$8(var1, var3, var5) + 8.0;
      if (!var19) {
         this.X = var13;
      }

      int var20 = this.X != null ? 1 : 0;
      int var16 = 0;

      for (CaveHelper var18 : this.l) {
         if (++var16 > 64 || var18.m$8(var1, var3, var5) > var10) {
            var18.gone = true;
         }

         if (var18 == this.X) {
            var18.wanted = !var18.gone;
         } else {
            var18.wanted = !var18.gone && var18.m$f() >= var7 && var20 < var9;
            if (var18.wanted) {
               var20++;
            }
         }
      }
   }

   public void m$0(float var1, boolean var2) {
      float var4 = 1.0F - (float)Math.exp(-var1 * 7.0F);
      boolean var3 = false;
      float var5 = 1.0F - (float)Math.exp(-var1 * 3.0F);
      Iterator var6 = this.l.iterator();

      while (true) {
         if (var6.hasNext()) {
            CaveHelper var7 = (CaveHelper)var6.next();
            if (var3) {
               break;
            }

            var7.fade = var7.fade + ((var2 && var7.wanted && !var7.gone ? 1 : 0) - var7.fade) * var4;
            var7.highlight = var7.highlight + ((var7 == this.X ? 1 : 0) - var7.highlight) * var4;
            var7.m$c(var5);
            if (!var3) {
               continue;
            }
         }

         this.l.removeIf(var0 -> var0.gone && var0.fade < 0.01F);
         break;
      }
   }

   public void clear() {
      this.l.clear();
      this.B = List.of();
      this.X = null;
   }
}
