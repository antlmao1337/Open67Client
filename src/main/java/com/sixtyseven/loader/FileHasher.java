package com.sixtyseven.loader;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class FileHasher {
   private FileHasher() {
   }

   private static MessageDigest k() throws NoSuchAlgorithmException {
      return MessageDigest.getInstance("SHA-256");
   }

   public static String m$0(Path var0) throws Exception {
      MessageDigest var2 = k();

      try (InputStream var3 = Files.newInputStream(var0)) {
         byte[] var4 = new byte[65536];

         int var5;
         while ((var5 = var3.read(var4)) != -1) {
            var2.update(var4, 0, var5);
         }
      }

      return HexFormat.of().formatHex(var2.digest());
   }

   public static String codeHash(Path var0) throws Exception {
      TreeMap<String, byte[]> var2 = new TreeMap<>();
      HashSet var3 = new HashSet();
      ZipFile var4 = new ZipFile(var0.toFile());

      try {
         byte[] var5 = new byte[65536];
         long var6 = 0L;
         Enumeration var8 = var4.entries();

         while (var8.hasMoreElements()) {
            ZipEntry var9 = (ZipEntry)var8.nextElement();
            String var10 = var9.getName();
            if (!var3.add(var10) || var3.size() > 65536) {
               throw new IOException("Invalid archive inventory");
            }

            if (!var9.isDirectory()
               && (var10.endsWith(".class") || var10.endsWith(".jar") || var10.startsWith("dev/jnic/"))) {
               MessageDigest var11 = k();
               CRC32 var12 = new CRC32();
               long var13 = 0L;

               int var16;
               try (InputStream var15 = var4.getInputStream(var9)) {
                  while ((var16 = var15.read(var5)) != -1) {
                     var13 += var16;
                     var6 += var16;
                     if (var6 > 268435456L) {
                        throw new IOException("Oversized executable inventory");
                     }

                     var11.update(var5, 0, var16);
                     var12.update(var5, 0, var16);
                     if (false) {
                        break;
                     }
                  }
               }

               if (var13 != var9.getSize() || var12.getValue() != var9.getCrc()) {
                  throw new IOException("Damaged archive entry");
               }

               var2.put(var10, var11.digest());
            }
         }
      } catch (Throwable var21) {
         try {
            var4.close();
         } catch (Throwable var18) {
            var21.addSuppressed(var18);
         }

         throw var21;
      }

      var4.close();
      if (var2.isEmpty()) {
         throw new IOException("Missing executable inventory");
      } else {
         MessageDigest var22 = k();

         for (Entry var24 : var2.entrySet()) {
            var22.update(((String)var24.getKey()).getBytes(StandardCharsets.UTF_8));
            var22.update((byte)0);
            var22.update((byte[])var24.getValue());
            if (false) {
               break;
            }
         }

         return HexFormat.of().formatHex(var22.digest());
      }
   }
}
