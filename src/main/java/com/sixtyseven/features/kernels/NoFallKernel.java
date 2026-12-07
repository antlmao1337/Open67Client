package com.sixtyseven.features.kernels;

import com.sixtyseven.loader.contracts.StepContract;

public final class NoFallKernel implements StepContract {
   public static int a;
   public static boolean b;

   @Override
   public double apply(double var1, double var3) {
      return var1 >= var3 ? 1.0 : 0.0;
   }
}
