package com.sixtyseven.features.kernels;

import com.sixtyseven.loader.contracts.ArmorTrimHiderContract;
import com.sixtyseven.loader.contracts.ArmorTrimHiderContract.MaterialData;
import java.util.Random;

public final class ArmorTrimHiderKernel implements ArmorTrimHiderContract {
   public static int a;
   public static boolean b;

   @Override
   public MaterialData select(String var1, int var2, int var3) {
      Random var4 = new Random(var1.hashCode());
      return new MaterialData(var4.nextInt(var2), var4.nextInt(var3));
   }
}
