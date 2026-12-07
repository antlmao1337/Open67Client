package com.sixtyseven.features.kernels;

import com.sixtyseven.loader.contracts.ClockContract;
import com.sixtyseven.loader.contracts.ClockContract.FpsData;

public final class PingKernel implements ClockContract {
   public static int a;
   public static boolean b;

   @Override
   public String text(FpsData var1) {
      return Integer.toString(var1.ping());
   }

   @Override
   public String unit(FpsData var1) {
      return "ms";
   }
}
