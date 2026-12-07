package com.sixtyseven.loader.device;

import com.sun.jna.platform.win32.Advapi32Util;
import com.sun.jna.platform.win32.WinReg;
import java.net.NetworkInterface;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HexFormat;
import java.util.Locale;

public final class MachineGuid {
   private MachineGuid() {
   }

   public static String m$0() {
      String var1 = l();
      String var2 = System.getProperty("os.arch", "?");
      return k("67c|" + var1 + "|" + var2);
   }

   private static String l() {
      String var0 = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
      String var1 = null;

      try {
         if (var0.contains("win")) {
            var1 = k();
         } else if (!var0.contains("mac") && !var0.contains("darwin")) {
            var1 = a();
         } else {
            var1 = b();
         }
      } catch (Exception var3) {
      }

      if (var1 != null && !var1.isBlank()) {
         return "mid:" + var1.trim();
      } else {
         String var2 = X();
         if (!var2.isEmpty()) {
            return "mac:" + var2;
         } else {
            throw new IllegalStateException("No machine identifier is available for device linking");
         }
      }
   }

   private static String k() throws Exception {
      return Advapi32Util.registryGetStringValue(
         WinReg.HKEY_LOCAL_MACHINE, "SOFTWARE\\Microsoft\\Cryptography", "MachineGuid"
      );
   }

   private static String a() throws Exception {
      for (String var4 : new String[]{"/etc/machine-id", "/var/lib/dbus/machine-id"}) {
         Path var5 = Path.of(var4);
         if (Files.exists(var5)) {
            String var6 = Files.readString(var5).trim();
            if (!var6.isBlank()) {
               return var6;
            }
         }
      }

      return null;
   }

   private static String b() throws Exception {
      Process var1 = new ProcessBuilder("/usr/sbin/ioreg", "-rd1", "-c", "IOPlatformExpertDevice")
         .redirectErrorStream(true)
         .start();
      String var2 = k(var1);

      for (String var6 : var2.split("\\R")) {
         if (var6.contains("IOPlatformUUID")) {
            int var7 = var6.indexOf(61);
            if (var7 >= 0) {
               return var6.substring(var7 + 1).replace('"', ' ').trim();
            }
         }
      }

      return null;
   }

   private static String X() {
      ArrayList var1 = new ArrayList();

      try {
         Enumeration var2 = NetworkInterface.getNetworkInterfaces();

         while (var2.hasMoreElements()) {
            NetworkInterface var3 = (NetworkInterface)var2.nextElement();

            try {
               if (!var3.isLoopback() && !var3.isVirtual() && var3.isUp()) {
                  byte[] var4 = var3.getHardwareAddress();
                  if (var4 != null && var4.length != 0) {
                     var1.add(HexFormat.of().formatHex(var4));
                  }
               }
            } catch (Throwable var5) {
            }
         }
      } catch (Throwable var6) {
      }

      Collections.sort(var1);
      return String.join(",", var1);
   }

   private static String k(Process var0) throws Exception {
      byte[] var1 = var0.getInputStream().readAllBytes();
      var0.waitFor();
      return new String(var1, StandardCharsets.UTF_8);
   }

   private static String k(String var0) {
      try {
         MessageDigest var1 = MessageDigest.getInstance("SHA-256");
         return HexFormat.of().formatHex(var1.digest(var0.getBytes(StandardCharsets.UTF_8)));
      } catch (Exception var2) {
         throw new RuntimeException(var2);
      }
   }
}
