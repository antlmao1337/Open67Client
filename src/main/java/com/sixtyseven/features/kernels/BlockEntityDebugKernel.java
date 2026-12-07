package com.sixtyseven.features.kernels;

import com.sixtyseven.loader.contracts.BlockEntityEspContract;

public final class BlockEntityDebugKernel implements BlockEntityEspContract {
   public static int a;
   public static boolean b;

   @Override
   public boolean includes(double var1, double var3) {
      return var1 >= 0.0 && var1 <= var3 * var3;
   }
}
