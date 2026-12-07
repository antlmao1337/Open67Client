package com.sixtyseven.skins.model;

public record ModelRecord2(int x, int y, int w, int h) {
   public int right() {
      return this.x + this.w;
   }

   public int bottom() {
      return this.y + this.h;
   }

   public ModelRecord2 row(int var1) {
      return new ModelRecord2(this.x, this.y + var1, this.w, 1);
   }

   public ModelRecord2 rows(int var1, int var2) {
      return new ModelRecord2(this.x, this.y + var1, this.w, var2);
   }

   public ModelRecord2 col(int var1) {
      return new ModelRecord2(this.x + var1, this.y, 1, this.h);
   }

   public ModelRecord2 cols(int var1, int var2) {
      return new ModelRecord2(this.x + var1, this.y, var2, this.h);
   }

   public ModelRecord2 inset(int var1) {
      return new ModelRecord2(this.x + var1, this.y + var1, this.w - var1 * 2, this.h - var1 * 2);
   }

   public ModelRecord2 sub(int var1, int var2, int var3, int var4) {
      return new ModelRecord2(this.x + var1, this.y + var2, var3, var4);
   }
}
