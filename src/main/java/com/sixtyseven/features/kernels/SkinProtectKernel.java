package com.sixtyseven.features.kernels;

import com.sixtyseven.loader.contracts.SkinProtectContract;

public final class SkinProtectKernel implements SkinProtectContract {
   public static int a;

   @Override
   public boolean applies(String var1, boolean var2) {
      return switch (var1) {
         case "Self" -> var2;
         case "Others" -> !var2;
         default -> true;
      };
   }
}
