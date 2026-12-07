package com.sixtyseven.cave;

public final class CaveHelper8 extends CaveHelper2 {
   private static final double b = 1.5;
   private static final double X = 2.0;
   private static final double q = Math.cos(Math.toRadians(10.0));
   private static final double O = 14.0;
   private static final String[] r = new String[]{"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
   final int floorY;
   private double F;
   private double n;
   private double B;
   private double k;
   private CaveHelper11.EnumLE a;
   private CaveHelper11.EnumLE D;
   private boolean l;
   private double h;
   private double K;
   int misses;
   int seenInScan;
   boolean gone;
   boolean wanted;
   public double shownAX;
   public double shownAZ;
   public double shownBX;
   public double shownBZ;

   CaveHelper8(CaveHelper11.DataLC var1, double var2, double var4) {
      this.floorY = var1.y();
      this.F = var1.ax();
      this.n = var1.az();
      this.B = var1.bx();
      this.k = var1.bz();
      this.a = var1.endA();
      this.D = var1.endB();
      this.l = this.k(var2, var4);
      this.k();
      this.x = this.h;
      this.y = this.floorY + 1.5;
      this.z = this.K;
      this.floor = this.floorY;
      this.shownAX = this.F;
      this.shownAZ = this.n;
      this.shownBX = this.B;
      this.shownBZ = this.k;
   }

   private boolean k(double var1, double var3) {
      if (this.a == CaveHelper11.EnumLE.DEAD && this.D != CaveHelper11.EnumLE.DEAD) {
         return false;
      } else if (this.D == CaveHelper11.EnumLE.DEAD && this.a != CaveHelper11.EnumLE.DEAD) {
         return true;
      } else if (this.a == CaveHelper11.EnumLE.OPEN && this.D == CaveHelper11.EnumLE.EDGE) {
         return true;
      } else if (this.D == CaveHelper11.EnumLE.OPEN && this.a == CaveHelper11.EnumLE.EDGE) {
         return false;
      } else {
         double var5 = (var1 - this.F) * (var1 - this.F) + (var3 - this.n) * (var3 - this.n);
         double var7 = (var1 - this.B) * (var1 - this.B) + (var3 - this.k) * (var3 - this.k);
         return var5 <= var7;
      }
   }

   boolean matches(CaveHelper11.DataLC var1) {
      return Math.abs(var1.y() - this.floorY) <= 1 && this.k(var1.ax(), var1.az(), var1.bx(), var1.bz());
   }

   private boolean k(double var1, double var3, double var5, double var7) {
      double var9 = this.m$e();
      double var11 = Math.hypot(var5 - var1, var7 - var3);
      if (!(var9 < 0.001) && !(var11 < 0.001)) {
         double var13 = (this.B - this.F) / var9;
         double var15 = (this.k - this.n) / var9;
         if (Math.abs(((var5 - var1) * var13 + (var7 - var3) * var15) / var11) < q) {
            return false;
         } else {
            double var17 = (var1 - this.F) * -var15 + (var3 - this.n) * var13;
            double var19 = (var5 - this.F) * -var15 + (var7 - this.n) * var13;
            if (!(Math.abs(var17) > 2.0) && !(Math.abs(var19) > 2.0)) {
               double var21 = (var1 - this.F) * var13 + (var3 - this.n) * var15;
               double var23 = (var5 - this.F) * var13 + (var7 - this.n) * var15;
               return Math.max(var21, var23) >= -14.0 && Math.min(var21, var23) <= var9 + 14.0;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   void extend(CaveHelper11.DataLC var1) {
      this.k(var1.ax(), var1.az(), var1.endA(), var1.bx(), var1.bz(), var1.endB());
   }

   void m$0(CaveHelper8 var1) {
      this.k(var1.F, var1.n, var1.a, var1.B, var1.k, var1.D);
   }

   private void k(
      double var1, double var3, CaveHelper11.EnumLE var5, double var6, double var8, CaveHelper11.EnumLE var10
   ) {
      double var12 = this.m$e();
      double var14 = (this.B - this.F) / var12;
      boolean var11 = false;
      double var16 = (this.k - this.n) / var12;
      double var18 = (var1 - this.F) * var14 + (var3 - this.n) * var16;
      double var20 = (var6 - this.F) * var14 + (var8 - this.n) * var16;
      if (var18 > var20) {
         double var22 = var18;
         var18 = var20;
         var20 = var22;
         double var24 = var1;
         var1 = var6;
         var6 = var24;
         double var26 = var3;
         var3 = var8;
         var8 = var26;
         CaveHelper11.EnumLE var28 = var5;
         var5 = var10;
         var10 = var28;
      }

      double var29;
      double var30;
      label44: {
         var29 = this.F;
         var30 = this.n;
         if (var18 < -1.0) {
            var29 = var1;
            var30 = var3;
            this.a = var5;
            if (!var11) {
               break label44;
            }
         }

         if (var18 <= 1.5 && var5 != CaveHelper11.EnumLE.EDGE) {
            this.a = var5;
         }
      }

      label39: {
         if (var20 > var12 + 1.0) {
            this.B = var6;
            this.k = var8;
            this.D = var10;
            if (!var11) {
               break label39;
            }
         }

         if (var20 >= var12 - 1.5 && var10 != CaveHelper11.EnumLE.EDGE) {
            this.D = var10;
         }
      }

      label34: {
         this.F = var29;
         this.n = var30;
         if (this.a == CaveHelper11.EnumLE.DEAD && this.D != CaveHelper11.EnumLE.DEAD) {
            this.l = false;
            if (!var11) {
               break label34;
            }
         }

         if (this.D == CaveHelper11.EnumLE.DEAD && this.a != CaveHelper11.EnumLE.DEAD) {
            this.l = true;
         }
      }

      this.k();
   }

   private void k() {
      double var2 = this.m$e();
      double var4 = Math.min(1.5, var2 / 2.0);
      boolean var1 = false;
      double var6 = (this.B - this.F) / var2;
      double var8 = (this.k - this.n) / var2;
      if (this.l) {
         this.h = this.F + var6 * var4;
         this.K = this.n + var8 * var4;
         if (!var1) {
            return;
         }
      }

      this.h = this.B - var6 * var4;
      this.K = this.k - var8 * var4;
   }

   boolean m$6(CaveHelper11.CavesData var1) {
      return var1.covers(this.F, this.floorY + 1.5, this.n, 3.0) && var1.covers(this.B, this.floorY + 1.5, this.k, 3.0);
   }

   void m$c(float var1) {
      this.x = this.x + (this.h - this.x) * var1;
      this.z = this.z + (this.K - this.z) * var1;
      this.shownAX = this.shownAX + (this.F - this.shownAX) * var1;
      this.shownAZ = this.shownAZ + (this.n - this.shownAZ) * var1;
      this.shownBX = this.shownBX + (this.B - this.shownBX) * var1;
      this.shownBZ = this.shownBZ + (this.k - this.shownBZ) * var1;
   }

   public double m$e() {
      return Math.hypot(this.B - this.F, this.k - this.n);
   }

   public boolean m$7() {
      return this.a == CaveHelper11.EnumLE.EDGE || this.D == CaveHelper11.EnumLE.EDGE;
   }

   public int m$b() {
      return this.floorY;
   }

   public boolean gone() {
      return this.gone;
   }

   public boolean m$n() {
      return this.wanted;
   }

   public CaveHelper11.EnumLE m$9() {
      return this.l ? this.a : this.D;
   }

   public CaveHelper11.EnumLE m$a() {
      return this.l ? this.D : this.a;
   }

   public int m$k() {
      return (int)Math.floor(this.h);
   }

   public int m$l() {
      return (int)Math.floor(this.K);
   }

   public double m$2() {
      double var1 = this.l ? this.B - this.F : this.F - this.B;
      double var3 = this.l ? this.k - this.n : this.n - this.k;
      double var5 = Math.toDegrees(Math.atan2(var1, -var3));
      return var5 < 0.0 ? var5 + 360.0 : var5;
   }

   public String m$d() {
      return r[(int)Math.round(this.m$2() / 45.0) & 7];
   }

   public double m$8(double var1, double var3, double var5) {
      double var7 = this.B - this.F;
      double var9 = this.k - this.n;
      double var11 = var7 * var7 + var9 * var9;
      double var13 = var11 < 1.0E-6
         ? 0.0
         : Math.max(0.0, Math.min(1.0, ((var1 - this.F) * var7 + (var5 - this.n) * var9) / var11));
      double var15 = var1 - (this.F + var7 * var13);
      double var17 = var5 - (this.n + var9 * var13);
      double var19 = Math.max(0.0, Math.sqrt(var15 * var15 + var17 * var17) - 1.5);
      double var21 = Math.max(0.0, Math.max(this.floorY - var3, var3 - (this.floorY + 3)));
      return Math.sqrt(var19 * var19 + var21 * var21);
   }

   boolean m$g(int var1, double var2, double var4, double var6, double var8) {
      return Math.abs(var1 - this.floorY) <= 1 && this.k(var2, var4, var6, var8);
   }

   public double m$1() {
      return this.F;
   }

   public double az() {
      return this.n;
   }

   public double m$3() {
      return this.B;
   }

   public double bz() {
      return this.k;
   }
}
