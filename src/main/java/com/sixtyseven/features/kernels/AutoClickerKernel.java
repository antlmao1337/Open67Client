package com.sixtyseven.features.kernels;

import com.sixtyseven.loader.contracts.AutoClickerContract;

public final class AutoClickerKernel implements AutoClickerContract {
   public static int a;
   public static boolean b;

   @Override
   public int next(int var1, int var2) {
      return var1 >= Math.max(0, var2) ? 0 : var1 + 1;
   }
}
