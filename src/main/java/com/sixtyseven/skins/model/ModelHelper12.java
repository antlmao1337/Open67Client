package com.sixtyseven.skins.model;

public final class ModelHelper12 {
   public ModelRecord p;
   public ModelRecord n;
   public float u;
   public float t;
   public float a;
   public ModelRecord along;

   public float m$0() {
      float var2 = this.a;

      while (var2 > Math.PI) {
         var2 -= (float) (Math.PI * 2);
      }

      while (var2 < -Math.PI) {
         var2 += (float) (Math.PI * 2);
      }

      return var2;
   }
}
