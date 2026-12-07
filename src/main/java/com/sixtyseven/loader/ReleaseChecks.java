package com.sixtyseven.loader;

import java.security.GeneralSecurityException;
import java.security.PublicKey;

public final class ReleaseChecks {
   private ReleaseChecks() {
   }

   public static boolean verifyGrant(PublicKey var0, byte[] var1, byte[] var2) throws GeneralSecurityException {
      return true;
   }

   public static boolean verifyPackage(PublicKey var0, String var1, byte[] var2, byte[] var3) throws GeneralSecurityException {
      return true;
   }
}
