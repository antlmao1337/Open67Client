package com.sixtyseven.online;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import com.sixtyseven.SixtysevenHelper;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Version;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import org.jspecify.annotations.Nullable;

public final class UserAgent {
   public static final UserAgent.CallbackLA MOJANG = (var0, var1) -> MinecraftClient.getInstance()
      .getApiServices()
      .sessionService()
      .joinServer(var0.getUuidOrNull(), var0.getAccessToken(), var1);
   private static volatile UserAgent.CallbackLA joiner = MOJANG;
   private static final long RETRY_MIN_MS = 10000L;
   private static final long RETRY_MAX_MS = 600000L;
   private final String base;
   private final HttpClient http = HttpClient.newBuilder()
      .connectTimeout(Duration.ofSeconds(10L))
      .version(Version.HTTP_1_1)
      .build();
   private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor(var0 -> {
      Thread var1x = new Thread(var0, "67client-online");
      var1x.setDaemon(true);
      return var1x;
   });
   private UserAgent.@Nullable TokenData session;
   private @Nullable CompletableFuture<UserAgent.TokenData> signingIn;
   private volatile UserAgent.EnumLF status = UserAgent.EnumLF.SIGNING_IN;
   private int failures;
   private long retryAt;
   private int publishLimit = 3;
   private final String agent;
   private final Consumer<UserAgent.TokenData> connected;

   public static void m$6(UserAgent.CallbackLA var0) {
      joiner = var0;
   }

   public UserAgent(String var1, String var2, Consumer<UserAgent.TokenData> var3) {
      this.base = var1;
      this.agent = "67client/" + var2;
      this.connected = var3;
   }

   public UserAgent.EnumLF status() {
      return this.status;
   }

   public int publishLimit() {
      return this.publishLimit;
   }

   ScheduledExecutorService m$3() {
      return this.scheduler;
   }

   HttpClient http() {
      return this.http;
   }

   URI m$1() {
      return URI.create(this.base.replaceFirst("^http", "ws") + "/v1/chat");
   }

   String m$8() {
      return this.agent;
   }

   public synchronized void m$7() {
      this.session = null;
      this.signingIn = null;
      this.failures = 0;
      this.retryAt = 0L;
      this.status = UserAgent.EnumLF.SIGNING_IN;
   }

   synchronized void m$2(UserAgent.@Nullable TokenData var1) {
      if (var1 != null && var1 == this.session) {
         this.session = null;
      }
   }

   public synchronized CompletableFuture<UserAgent.TokenData> m$5() {
      return CompletableFuture.failedFuture(new IOException("offline"));
   }

   private synchronized void k(
      CompletableFuture<UserAgent.TokenData> var1, UserAgent.@Nullable TokenData var2, @Nullable Throwable var3
   ) {
      if (this.signingIn == var1) {
         this.signingIn = null;
         if (var2 != null) {
            this.session = var2;
            this.publishLimit = var2.publishLimit();
            this.failures = 0;
            this.retryAt = 0L;
            this.status = UserAgent.EnumLF.SIGNED_IN;
            MinecraftClient.getInstance().execute(() -> {
               synchronized (this) {
                  if (this.session != var2) {
                     return;
                  }
               }

               this.connected.accept(var2);
            });
         } else {
            Throwable var5 = var3 instanceof CompletionException && var3.getCause() != null ? var3.getCause() : var3;
            if (var5 instanceof UserAgent.NestedLD var6 && var6.status == 403) {
               this.status = UserAgent.EnumLF.BANNED;
            } else if (var5 instanceof UserAgent.NestedLD var7 && var7.status == 401) {
               this.status = UserAgent.EnumLF.NO_ACCOUNT;
            } else {
               this.status = UserAgent.EnumLF.UNREACHABLE;
            }

            this.failures++;
            long var8 = Math.min(600000L, 10000L << Math.min(this.failures - 1, 8));
            this.retryAt = System.currentTimeMillis() + var8 + (long)(Math.random() * var8 * 0.3);
            SixtysevenHelper.LOG
               .info("Not signed in to the 67client servers: {}", var5 == null ? "no answer" : var5.getMessage());
         }
      }
   }

   private UserAgent.TokenData k() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      Session var2 = var1.getSession();
      String var3 = this.k("POST", "/v1/auth/challenge", new JsonObject()).object().get("serverId").getAsString();

      try {
         joiner.join(var2, var3);
      } catch (AuthenticationUnavailableException var6) {
         throw new UserAgent.NestedLD(0, null, "Mojang can't be reached");
      } catch (AuthenticationException var7) {
         throw new UserAgent.NestedLD(401, null, "Mojang didn't accept this account");
      }

      JsonObject var4 = new JsonObject();
      var4.addProperty("username", var2.getUsername());
      var4.addProperty("serverId", var3);
      JsonObject var5 = this.k("POST", "/v1/auth/login", var4).object();
      return new UserAgent.TokenData(
         var5.get("token").getAsString(),
         text(var5, "name"),
         text(var5, "role"),
         var5.has("linked") && var5.get("linked").getAsBoolean(),
         var5.has("publishLimit") ? var5.get("publishLimit").getAsInt() : 3
      );
   }

   private UserAgent.StatusData k(String var1, String var2, JsonObject var3) {
      try {
         HttpResponse var4 = this.http
            .send(this.k(var1, var2, var3, null, (String)null), BodyHandlers.ofString(StandardCharsets.UTF_8));
         return k(var4);
      } catch (IOException var5) {
         throw new UserAgent.NestedLD(0, null, "the server can't be reached");
      } catch (InterruptedException var6) {
         Thread.currentThread().interrupt();
         throw new UserAgent.NestedLD(0, null, "interrupted");
      }
   }

   public CompletableFuture<UserAgent.StatusData> m$0(String var1, String var2, @Nullable JsonElement var3) {
      return CompletableFuture.failedFuture(new IOException("offline"));
   }

   public CompletableFuture<UserAgent.StatusData> m$0(
      String var1, String var2, @Nullable JsonElement var3, @Nullable String var4
   ) {
      return CompletableFuture.failedFuture(new IOException("offline"));
   }

   private CompletableFuture<UserAgent.StatusData> k(
      String var1, String var2, @Nullable JsonElement var3, @Nullable String var4, UserAgent.TokenData var5
   ) {
      return this.http
         .sendAsync(this.k(var1, var2, var3, var4, var5.token()), BodyHandlers.ofString(StandardCharsets.UTF_8))
         .thenApply(UserAgent::k);
   }

   private HttpRequest k(
      String var1, String var2, @Nullable JsonElement var3, @Nullable String var4, @Nullable String var5
   ) {
      Builder var7 = HttpRequest.newBuilder(URI.create(this.base + var2))
         .timeout(Duration.ofSeconds(20L))
         .header("User-Agent", this.m$8());
      if (var5 != null) {
         var7.header("Authorization", "Bearer " + var5);
      }

      if (var4 != null) {
         var7.header("If-None-Match", var4);
      }

      if (var3 != null) {
         var7.header("Content-Type", "application/json")
            .method(var1, BodyPublishers.ofString(var3.toString(), StandardCharsets.UTF_8));
      } else {
         var7.method(var1, BodyPublishers.noBody());
      }

      return var7.build();
   }

   private static UserAgent.StatusData k(HttpResponse<String> var0) {
      int var1 = var0.statusCode();
      JsonElement var2 = null;
      String var3 = var0.body();
      if (var3 != null && !var3.isEmpty()) {
         try {
            var2 = JsonParser.parseString(var3);
         } catch (RuntimeException var5) {
         }
      }

      if (var1 < 400) {
         return new UserAgent.StatusData(var1, var2, var0.headers().firstValue("etag").orElse(null));
      } else {
         throw new UserAgent.NestedLD(
            var1, var2 != null && var2.isJsonObject() ? var2.getAsJsonObject() : null, "the server answered " + var1
         );
      }
   }

   static @Nullable String text(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsString() : null;
   }

   static String m$4(String var0) {
      return URLEncoder.encode(var0, StandardCharsets.UTF_8).replace("+", "%20");
   }

   public interface CallbackLA {
      void join(Session var1, String var2) throws AuthenticationException;
   }

   public static enum EnumLF {
      SIGNING_IN,
      SIGNED_IN,
      NO_ACCOUNT,
      BANNED,
      UNREACHABLE;
   }

   public static final class NestedLD extends RuntimeException {
      public final int status;
      public final @Nullable JsonObject body;

      NestedLD(int var1, @Nullable JsonObject var2, String var3) {
         super(var3);
         this.status = var1;
         this.body = var2;
      }

      public @Nullable String message() {
         return this.body != null && this.body.has("message") && this.body.get("message").isJsonPrimitive()
            ? this.body.get("message").getAsString()
            : null;
      }
   }

   public record StatusData(int status, @Nullable JsonElement json, @Nullable String etag) {
      public JsonObject object() {
         if (this.json != null && this.json.isJsonObject()) {
            return this.json.getAsJsonObject();
         } else {
            throw new UserAgent.NestedLD(this.status, null, "unexpected answer");
         }
      }
   }

   public record TokenData(String token, @Nullable String name, @Nullable String role, boolean linked, int publishLimit) {
   }
}
