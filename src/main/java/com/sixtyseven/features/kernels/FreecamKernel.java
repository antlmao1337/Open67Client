package com.sixtyseven.features.kernels;

import com.sixtyseven.loader.contracts.FreecamContract;

public final class FreecamKernel implements FreecamContract {
   public static int a;
   public static boolean b;

   @Override
   public float scale(boolean var1) {
      return var1 ? 0.5F : 1.0F;
   }
}
