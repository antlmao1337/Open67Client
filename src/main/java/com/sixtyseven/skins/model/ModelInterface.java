package com.sixtyseven.skins.model;

@FunctionalInterface
public interface ModelInterface {
   int color(ModelHelper12 var1);

   static ModelInterface solid(int var0) {
      return var1 -> var0;
   }

   default ModelInterface grain(float var1, int var2) {
      return var3 -> {
         int var4 = this.color(var3);
         float var5 = ModelHelper10.m$0(
               Math.round(var3.p.x() * 8.0F), Math.round(var3.p.y() * 8.0F) * 31 + Math.round(var3.p.z() * 8.0F), var2
            )
            - 0.5F;
         return ModelHelper13.m$9(var4, 1.0F + var5 * var1);
      };
   }
}
