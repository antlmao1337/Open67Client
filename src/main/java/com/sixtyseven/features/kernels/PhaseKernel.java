package com.sixtyseven.features.kernels;

import com.sixtyseven.loader.contracts.PhaseContract;

public final class PhaseKernel implements PhaseContract {
   public static int a;
   public static boolean b;

   @Override
   public int steps(double var1) {
      return (int)Math.clamp(Math.floor(var1), 2.0, 8.0);
   }
}
