package com.sixtyseven.cave;

public final class CaveHelper extends CaveHelper2 {
   private static final double r = 1.25;
   int spotX;
   int spotY;
   int spotZ;
   private int n;
   private int q;
   private int k;
   private boolean O;
   private int B;
   private int l;
   private int a;
   private int X;
   private int h;
   private int b;
   int misses;
   boolean gone;
   boolean wanted;

   CaveHelper(CaveHelper11.CellsData var1) {
      this.k = var1.cells();
      this.O = var1.cut();
      this.k(var1);
      this.X(var1);
      this.x = this.spotX + 0.5;
      this.y = this.spotY + 0.5;
      this.z = this.spotZ + 0.5;
      this.floor = this.n;
   }

   void m$m(CaveHelper11.CellsData var1) {
      boolean var3;
      label25: {
         var3 = this.O;
         if (!var1.cut()) {
            this.k = var1.cells();
            this.O = false;
            this.k(var1);
            if (true) {
               break label25;
            }
         }

         if (var1.cells() > this.k) {
            this.k = var1.cells();
            this.O = true;
            this.B = Math.min(this.B, var1.minX());
            this.l = Math.min(this.l, var1.minY());
            this.a = Math.min(this.a, var1.minZ());
            this.X = Math.max(this.X, var1.maxX());
            this.h = Math.max(this.h, var1.maxY());
            this.b = Math.max(this.b, var1.maxZ());
         }
      }

      if (var3 && !var1.cut() || var1.cells() >= this.q * 1.25) {
         this.X(var1);
      }
   }

   private void k(CaveHelper11.CellsData var1) {
      this.B = var1.minX();
      this.l = var1.minY();
      this.a = var1.minZ();
      this.X = var1.maxX();
      this.h = var1.maxY();
      this.b = var1.maxZ();
   }

   private void X(CaveHelper11.CellsData var1) {
      this.spotX = var1.x();
      this.spotY = var1.y();
      this.spotZ = var1.z();
      this.n = var1.floorY();
      this.q = var1.cells();
   }

   void m$c(float var1) {
      this.x = this.x + (this.spotX + 0.5 - this.x) * var1;
      this.y = this.y + (this.spotY + 0.5 - this.y) * var1;
      this.z = this.z + (this.spotZ + 0.5 - this.z) * var1;
      this.floor = this.floor + (this.n - this.floor) * var1;
   }

   public int m$f() {
      return CaveHelper11.m$0(this.k);
   }

   public int m$4() {
      return this.k;
   }

   public boolean m$7() {
      return this.O;
   }

   public int m$h() {
      return this.X - this.B + 1;
   }

   public int m$i() {
      return this.h - this.l + 1;
   }

   public int m$j() {
      return this.b - this.a + 1;
   }

   public int m$b() {
      return this.n;
   }

   public boolean gone() {
      return this.gone;
   }

   public boolean m$n() {
      return this.wanted;
   }

   public boolean m$5(double var1, double var3, double var5) {
      return this.m$8(var1, var3, var5) == 0.0;
   }

   public double m$8(double var1, double var3, double var5) {
      double var7 = Math.max(0.0, Math.max(this.B - var1, var1 - this.X - 1.0));
      double var9 = Math.max(0.0, Math.max(this.l - var3, var3 - this.h - 1.0));
      double var11 = Math.max(0.0, Math.max(this.a - var5, var5 - this.b - 1.0));
      return Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
   }
}
