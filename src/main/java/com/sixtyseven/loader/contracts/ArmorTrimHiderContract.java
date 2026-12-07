package com.sixtyseven.loader.contracts;

public interface ArmorTrimHiderContract {
   ArmorTrimHiderContract.MaterialData select(String var1, int var2, int var3);

   public record MaterialData(int material, int pattern) {
   }
}
