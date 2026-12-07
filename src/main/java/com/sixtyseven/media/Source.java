package com.sixtyseven.media;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.config.Config;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Locale;
import java.util.function.Consumer;
import org.jspecify.annotations.Nullable;

final class Source {
   private static final long B = 30000L;
   private final Consumer<JsonObject> k;
   private final Object b = new Object();
   private static final boolean r = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win");
   private @Nullable Process O;
   private @Nullable BufferedWriter h;
   private volatile boolean n;
   private volatile long a;
   private volatile String l = "spotify";
   private long X;
   private int q;

   Source(Consumer<JsonObject> var1) {
      this.k = var1;
   }

   static boolean m$0() {
      return r;
   }

   void m$1() {
      long var1 = System.currentTimeMillis();
      this.a = var1;
      if (!this.n && r) {
         synchronized (this.b) {
            if (this.n || var1 < this.X) {
               return;
            }

            this.n = true;
         }

         Thread var6 = new Thread(this::k, "67client media bridge");
         var6.setDaemon(true);
         var6.start();
      }
   }

   void source(String var1) {
      if (!var1.equals(this.l)) {
         this.l = var1;
         this.send("SOURCE " + var1);
      }
   }

   boolean send(String var1) {
      synchronized (this.b) {
         if (this.h == null) {
            return false;
         } else {
            boolean var10000;
            try {
               this.h.write(var1);
               this.h.newLine();
               this.h.flush();
               var10000 = true;
            } catch (IOException var5) {
               SixtysevenHelper.LOG.debug("Media bridge command failed: {}", var5.toString());
               return false;
            }

            return var10000;
         }
      }
   }

   private void k() {
      long var2 = System.currentTimeMillis();

      Process var4;
      try {
         Path var5 = this.k_path();
         ProcessBuilder var6 = new ProcessBuilder(
            "powershell.exe",
            "-NoProfile",
            "-NonInteractive",
            "-MTA",
            "-WindowStyle",
            "Hidden",
            "-ExecutionPolicy",
            "Bypass",
            "-File",
            var5.toString(),
            "-Source",
            this.l
         );
         var4 = var6.start();
      } catch (RuntimeException | IOException var20) {
         SixtysevenHelper.LOG.warn("Could not start the media bridge: {}", var20.toString());
         this.k(var2);
         return;
      }

      synchronized (this.b) {
         this.O = var4;
         this.h = new BufferedWriter(new OutputStreamWriter(var4.getOutputStream(), StandardCharsets.UTF_8));
      }

      Thread var25 = new Thread(() -> k(var4), "67client media bridge errors");
      var25.setDaemon(true);
      var25.start();

      try {
         String var7;
         try (BufferedReader var26 = new BufferedReader(
               new InputStreamReader(var4.getInputStream(), StandardCharsets.UTF_8)
            )) {
            while ((var7 = var26.readLine()) != null) {
               if (var7.startsWith("{")) {
                  try {
                     this.k.accept(JsonParser.parseString(var7).getAsJsonObject());
                  } catch (RuntimeException var18) {
                     SixtysevenHelper.LOG.debug("Bad media bridge line: {}", var18.toString());
                  }
               }

               if (System.currentTimeMillis() - this.a > 30000L) {
                  break;
               }
            }
         } catch (IOException var22) {
            SixtysevenHelper.LOG.debug("Media bridge closed: {}", var22.toString());
         }
      } finally {
         var4.destroy();
         this.k(var2);
      }
   }

   private void k(long var1) {
      synchronized (this.b) {
         this.O = null;
         this.h = null;
         this.n = false;
         if (System.currentTimeMillis() - this.a > 30000L) {
            this.q = 0;
            this.X = 0L;
         } else {
            this.q = System.currentTimeMillis() - var1 > 60000L ? 1 : this.q + 1;
            this.X = System.currentTimeMillis() + Math.min(60000L, 1000L << Math.min(6, this.q));
         }
      }

      this.k.accept(k_jsonobject());
   }

   private static JsonObject k_jsonobject() {
      JsonObject var0 = new JsonObject();
      var0.addProperty("t", "s");
      var0.addProperty("active", false);
      return var0;
   }

   private static void k(Process var0) {
      try (BufferedReader var2 = new BufferedReader(
            new InputStreamReader(var0.getErrorStream(), StandardCharsets.UTF_8)
         )) {
         int var4 = 0;

         String var3;
         while ((var3 = var2.readLine()) != null) {
            if (!var3.isBlank() && var4++ < 50) {
               SixtysevenHelper.LOG.info("Media bridge: {}", var3);
            }
         }
      } catch (IOException var7) {
      }
   }

   private Path k_path() throws IOException {
      Path var1 = Config.m$3().resolve("music");
      Files.createDirectories(var1);
      Path var2 = var1.resolve("smtc_bridge.ps1");

      byte[] var3;
      try (InputStream var4 = Source.class.getResourceAsStream("/assets/sixtyseven/music/smtc_bridge.ps1")) {
         if (var4 == null) {
            throw new IOException("bridge script missing from the mod");
         }

         var3 = var4.readAllBytes();
      }

      if (!Files.exists(var2) || !Arrays.equals(Files.readAllBytes(var2), var3)) {
         Files.write(var2, var3);
      }

      return var2;
   }
}
