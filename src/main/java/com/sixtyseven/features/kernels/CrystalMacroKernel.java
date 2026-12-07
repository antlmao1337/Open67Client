package com.sixtyseven.features.kernels;

import com.sixtyseven.loader.contracts.AnchorAuraContract;

public final class CrystalMacroKernel implements AnchorAuraContract {
   public static int a;
   public static boolean b;

   @Override
   public boolean ready(int var1, int var2) {
      return var1 >= Math.max(1, var2);
   }
}
