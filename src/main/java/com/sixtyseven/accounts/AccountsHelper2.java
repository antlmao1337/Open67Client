package com.sixtyseven.accounts;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.jna.Platform;
import com.sun.jna.platform.win32.Crypt32Util;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.Base64;

final class AccountsHelper2 {
   private static final String b = "windowsDpapiV1";
   private final Path X;
   private byte[] l;
   private boolean k;

   AccountsHelper2(Path var1) {
      this.X = var1;
   }

   synchronized JsonObject m$1() throws IOException {
      this.k = false;
      byte[] var2 = this.k();
      JsonObject var3 = k(var2);
      if (var3.has("windowsDpapiV1")) {
         if (!Platform.isWindows()) {
            throw new IOException("A Windows profile is required to open these accounts");
         }

         byte[] var4 = Crypt32Util.cryptUnprotectData(
            Base64.getDecoder().decode(var3.get("windowsDpapiV1").getAsString())
         );

         try {
            var3 = k(var4);
         } finally {
            Arrays.fill(var4, (byte)0);
         }
      } else if (Platform.isWindows()) {
         var2 = this.k(var2, var3);
      }

      k(var3);
      this.l = var2;
      this.k = true;
      return var3;
   }

   void m$0() throws IOException {
      if (Platform.isWindows()) {
         byte[] var1 = this.k();
         if (var1 != null) {
            JsonObject var2 = k(var1);
            if (!var2.has("windowsDpapiV1")) {
               this.k(var1, var2);
            }
         }
      }
   }

   private byte[] k(byte[] var1, JsonObject var2) throws IOException {
      if (var1 != null && var1.length != 0) {
         k(var2);
         byte[] var3 = k_arr(var1);
         this.k(var1, var3);
         Arrays.fill(var1, (byte)0);
         return var3;
      } else {
         return var1;
      }
   }

   private static JsonObject k(byte[] var0) {
      String var1 = var0 == null ? "" : new String(var0, StandardCharsets.UTF_8);
      if (!var1.isBlank()) {
         return JsonParser.parseString(var1).getAsJsonObject();
      } else {
         JsonObject var2 = new JsonObject();
         var2.add("accounts", new JsonArray());
         return var2;
      }
   }

   private static void k(JsonObject var0) throws IOException {
      if (!var0.has("accounts") || !var0.get("accounts").isJsonArray()) {
         throw new IOException("Unknown account file format");
      }
   }

   synchronized void m$2(JsonObject var1) throws IOException {
      if (!this.k) {
         throw new IOException("The existing account file could not be opened");
      } else {
         byte[] var2 = var1.toString().getBytes(StandardCharsets.UTF_8);
         byte[] var3 = var2;
         if (Platform.isWindows()) {
            try {
               var3 = k_arr(var2);
            } finally {
               Arrays.fill(var2, (byte)0);
            }
         }

         this.k(this.l, var3);
         this.l = var3;
      }
   }

   private static byte[] k_arr(byte[] var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("windowsDpapiV1", Base64.getEncoder().encodeToString(Crypt32Util.cryptProtectData(var0)));
      return var1.toString().getBytes(StandardCharsets.UTF_8);
   }

   private byte[] k() throws IOException {
      try {
         return Files.readAllBytes(this.X);
      } catch (NoSuchFileException var2) {
         return null;
      }
   }

   private void k(byte[] var1, byte[] var2) throws IOException {
      Files.createDirectories(this.X.getParent());
      Path var3 = this.X.resolveSibling(this.X.getFileName() + ".lock");

      try (
         FileChannel var4 = FileChannel.open(var3, StandardOpenOption.CREATE, StandardOpenOption.WRITE);
         FileLock var5 = var4.lock();
      ) {
         if (!Arrays.equals(var1, this.k())) {
            throw new IOException("Another client changed the account file");
         }

         Path var6 = Files.createTempFile(this.X.getParent(), "accounts-", ".tmp");

         try {
            Files.write(var6, var2);

            try {
               Files.move(var6, this.X, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException var17) {
               Files.move(var6, this.X, StandardCopyOption.REPLACE_EXISTING);
            }
         } finally {
            Files.deleteIfExists(var6);
         }
      }
   }
}
