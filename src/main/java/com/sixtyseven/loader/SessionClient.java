package com.sixtyseven.loader;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sixtyseven.loader.device.DeviceInterface;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandler;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.time.Duration;
import java.util.Base64;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class SessionClient {
   private static final SecureRandom O = new SecureRandom();
   private final HttpClient l = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).build();
   private final TrustConfig X;
   private final DeviceInterface B;
   private final String k;
   private final String a;
   private final Path b;

   public SessionClient(TrustConfig var1, DeviceInterface var2, String var3, Path var4) throws Exception {
      this.X = var1;
      this.B = var2;
      this.k = var3;
      this.a = FileHasher.m$0(var4);
      this.b = var4;
   }

   public URI m$1() {
      return this.X.origin().resolve("/loader/link");
   }

   private JsonObject k(String var1, JsonObject var2) throws Exception {
      HttpRequest var3 = HttpRequest.newBuilder(this.X.origin().resolve(var1))
         .timeout(Duration.ofSeconds(12L))
         .header("Content-Type", "application/json")
         .POST(BodyPublishers.ofString(var2.toString()))
         .build();
      AtomicInteger var4 = new AtomicInteger();
      BodyHandler var5 = BoundedBodySubscriber.handler(262144);
      CompletableFuture var6 = this.l.sendAsync(var3, var2x -> {
         var4.set(var2x.statusCode());
         return var5.apply(var2x);
      });

      HttpResponse var7;
      try {
         var7 = (HttpResponse)var6.get(15L, TimeUnit.SECONDS);
      } catch (TimeoutException | ExecutionException var13) {
         var6.cancel(true);
         int var9 = var4.get();
         if (var9 != 401 && var9 != 403 && var9 != 409) {
            throw var13;
         }

         throw new SessionClient.NestedLE(var9, "unavailable");
      } catch (InterruptedException var14) {
         var6.cancel(true);
         Thread.currentThread().interrupt();
         throw var14;
      }

      String var8 = new String((byte[])var7.body(), StandardCharsets.UTF_8);
      if (var7.statusCode() == 200) {
         return JsonParser.parseString(var8).getAsJsonObject();
      } else {
         String var15 = "unavailable";

         try {
            String var10 = JsonParser.parseString(var8).getAsJsonObject().get("error").getAsString();
            if (var10.matches("[a-z_]{1,64}")) {
               var15 = var10;
            }
         } catch (RuntimeException var12) {
         }

         if (var7.statusCode() == 429 && "rate_limited".equals(var15)) {
            long var16 = var7.headers().firstValueAsLong("Retry-After").orElse(0L);
            if (var16 > 0L && var16 <= 60L) {
               throw new SessionClient.NestedLD(var16);
            }
         }

         throw new SessionClient.NestedLE(var7.statusCode(), var15);
      }
   }

   private SessionClient.BodyData2 X(String var1) throws Exception {
      try {
         return this.k(var1);
      } catch (SessionClient.NestedLD var3) {
         TimeUnit.SECONDS.sleep(var3.seconds);
         return this.k(var1);
      }
   }

   private SessionClient.BodyData2 k(String var1) throws Exception {
      return this.k(var1, this.k(var1, this.a, null));
   }

   private void k_void(String var1) throws Exception {
      ZipFile var2 = new ZipFile(this.b.toFile());

      label86: {
         label85: {
            label90: {
               try {
                  ZipEntry var3 = var2.getEntry("67client-trust.json");
                  if (var3 == null || var3.getSize() < 1L || var3.getSize() > 131072L) {
                     break label86;
                  }

                  try (InputStream var4 = var2.getInputStream(var3)) {
                     byte[] var5 = var4.readNBytes(131073);
                     if (var5.length != var3.getSize()) {
                        break label85;
                     }

                     JsonObject var6 = JsonParser.parseString(new String(var5, StandardCharsets.UTF_8))
                        .getAsJsonObject();
                     if (!this.X.buildId().equals(var6.get("buildId").getAsString())) {
                        break label90;
                     }
                  }
               } catch (Throwable var10) {
                  try {
                     var2.close();
                  } catch (Throwable var7) {
                     var10.addSuppressed(var7);
                  }

                  throw var10;
               }

               var2.close();
               String var11 = FileHasher.codeHash(this.b);
               if (var1.equals(FileHasher.m$0(this.b))) {
                  this.k("integrity", var1, var11);
               }

               return;
            }

            var2.close();
            return;
         }

         var2.close();
         return;
      }

      var2.close();
   }

   private SessionClient.BodyData k(String var1, String var2, String var3) throws Exception {
      byte[] var4 = new byte[32];
      O.nextBytes(var4);
      String var5 = Base64.getUrlEncoder().withoutPadding().encodeToString(var4);
      String var6 = this.B.publicKey();
      JsonObject var7 = new JsonObject();
      var7.addProperty("device", var6);
      var7.addProperty("clientNonce", var5);
      var7.addProperty("hwid", this.k);
      var7.addProperty("host", var2);
      var7.addProperty("operation", var1);
      if (var3 != null) {
         var7.addProperty("buildId", this.X.buildId());
         var7.addProperty("codeHash", var3);
      }

      long var8 = System.nanoTime();
      String var10 = this.k("/api/loader/challenge", var7).get("nonce").getAsString();
      if (!var10.matches("[A-Za-z0-9_-]{43}")) {
         throw new IOException("Invalid server challenge");
      } else {
         JsonObject var11 = new JsonObject();
         var11.addProperty("nonce", var10);
         String var12 = String.join("\n", "67client-loader-v2", var10, var5, var6, this.k, var2, var1);
         if (var3 != null) {
            var12 = var12 + "\n" + this.X.buildId() + "\n" + var3;
         }

         var11.addProperty(
            "signature", Base64.getEncoder().encodeToString(this.B.sign(var12.getBytes(StandardCharsets.UTF_8)))
         );
         JsonObject var13 = this.k("/api/loader/authorize", var11);
         return new SessionClient.BodyData(var13, var6, var10, var5, var8);
      }
   }

   private SessionClient.BodyData2 k(String var1, SessionClient.BodyData var2) throws Exception {
      JsonObject var3 = var2.body();
      String var4 = var3.get("grant").getAsString();
      if (!ReleaseChecks.verifyGrant(
         this.X.server(),
         var4.getBytes(StandardCharsets.UTF_8),
         Base64.getDecoder().decode(var3.get("signature").getAsString())
      )) {
         throw new GeneralSecurityException("Invalid website signature");
      } else {
         JsonObject var5 = JsonParser.parseString(var4).getAsJsonObject();
         if ("67client".equals(var5.get("product").getAsString())
            && this.a.equals(var5.get("host").getAsString())
            && var2.device().equals(var5.get("device").getAsString())
            && this.k.equals(var5.get("hwid").getAsString())
            && var1.equals(var5.get("operation").getAsString())
            && var2.nonce().equals(var5.get("nonce").getAsString())
            && var2.clientNonce().equals(var5.get("clientNonce").getAsString())) {
            long var6 = var5.get("issued").getAsBigDecimal().longValueExact();
            long var8 = var5.get("until").getAsBigDecimal().longValueExact();
            long var10 = Math.subtractExact(var8, var6);
            long var12 = var1.equals("pair") ? 600000L : 300000L;
            if (var6 > 0L && var10 > 0L && var10 <= var12) {
               long var14 = Math.min(var10, var8 - System.currentTimeMillis());
               if (var14 <= 0L) {
                  throw new GeneralSecurityException("Permission expired");
               } else {
                  long var16 = var2.began() + TimeUnit.MILLISECONDS.toNanos(var14);
                  if (var16 - System.nanoTime() <= 0L) {
                     throw new GeneralSecurityException("Permission expired in transit");
                  } else {
                     return new SessionClient.BodyData2(var3, var5, var16);
                  }
               }
            } else {
               throw new GeneralSecurityException("Invalid permission lifetime");
            }
         } else {
            throw new GeneralSecurityException("Permission belongs to a different request");
         }
      }
   }

   public String pair() throws Exception {
      String var1 = this.X("pair").claims().get("code").getAsString();
      if (!var1.matches("[A-F0-9]{10}")) {
         throw new IOException("Invalid link code");
      } else {
         return var1;
      }
   }

   public SessionClient.EffectData m$0(String var1) throws Exception {
      return Offline.serve(this.X, var1);
   }

   private record BodyData(JsonObject body, String device, String nonce, String clientNonce, long began) {
   }

   private record BodyData2(JsonObject body, JsonObject claims, long deadline) {
   }

   public record EffectData(Object effect, long deadline) {
   }

   private static final class NestedLD extends IOException {
      final long seconds;

      NestedLD(long var1) {
         super("Website request limit");
         this.seconds = var1;
      }
   }

   public static final class NestedLE extends IOException {
      public final int status;
      public final String reason;

      NestedLE(int var1, String var2) {
         super("67client (" + var1 + "): " + var2);
         this.status = var1;
         this.reason = var2;
      }
   }
}
