package com.sixtyseven.features.kernels;

import com.sixtyseven.loader.contracts.StafflistContract;

public final class StafflistKernel implements StafflistContract {
   public static int a;
   public static boolean b;

   @Override
   public boolean joined(boolean var1, boolean var2) {
      return var1 && !var2;
   }
}
