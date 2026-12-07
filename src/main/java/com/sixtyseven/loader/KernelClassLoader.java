package com.sixtyseven.loader;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

final class KernelClassLoader extends ClassLoader {
   private KernelClassLoader() {
      super(ModuleKey.class.getClassLoader());
   }

   static Object open(ModuleKey var0, TrustConfig var1, byte[] var2, byte[] var3, String var4) throws Exception {
      byte[] var7 = null;
      byte[] var8 = null;

      Object var10;
      try {
         if (var2.length < 93 || var2.length > 131072 || var3.length != 32 || !TrustConfig.hash(var2).equals(var4)) {
            throw new GeneralSecurityException("Wrong module package");
         }

         Cipher var9 = Cipher.getInstance("AES/GCM/NoPadding");
         var9.init(2, new SecretKeySpec(var3, "AES"), new GCMParameterSpec(128, var2, 0, 12));
         var7 = var9.doFinal(var2, 12, var2.length - 12);
         var8 = Arrays.copyOfRange(var7, 64, var7.length);
         if (!ReleaseChecks.verifyPackage(var1.publisher(), var1.hashes().get(var0), var8, Arrays.copyOf(var7, 64))) {
            throw new GeneralSecurityException(var0.label + " publisher or version mismatch");
         }

         var10 = new KernelClassLoader()
            .defineClass(var1.names().get(var0), var8, 0, var8.length)
            .asSubclass(var0.contract)
            .getConstructor()
            .newInstance();
      } finally {
         Arrays.fill(var3, (byte)0);
         if (var7 != null) {
            Arrays.fill(var7, (byte)0);
         }

         if (var8 != null) {
            Arrays.fill(var8, (byte)0);
         }
      }

      return var10;
   }
}
