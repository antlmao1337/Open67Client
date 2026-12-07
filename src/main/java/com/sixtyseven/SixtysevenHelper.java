package com.sixtyseven;

import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SixtysevenHelper {
   private static final String[] a = new String[]{"sixtyseven", "67client", "1.0.0", "67client", "sixtyseven"};
   public static final String VERSION = SixtysevenHelper.a[2];
   public static final String NAME;
   public static final String MOD_ID;
   public static final Logger LOG = LoggerFactory.getLogger("67client");
   public static boolean k;

   private SixtysevenHelper() {
   }

   public static Identifier id(String var0) {
      return Identifier.of("sixtyseven", var0);
   }

   static {
      String[] var10000 = a;
      NAME = var10000[3];
      MOD_ID = var10000[4];
   }
}
