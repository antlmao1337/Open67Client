package com.sixtyseven.accounts;

import com.google.gson.JsonObject;
import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.mixin.MinecraftClientMixin;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.SocialInteractionsManager;
import net.minecraft.client.session.ProfileKeys;
import net.minecraft.client.session.Session;

public final class TokenExpiredOrInvalid {
   private String k;
   private String q;
   private String b = "";
   private String X = "";
   private long O;
   private boolean l = true;
   private String r;
   private final boolean h;

   public TokenExpiredOrInvalid(String var1, String var2) {
      this.k = var1 == null ? "" : var1.trim();
      this.q = k(var2);
      this.h = false;
   }

   private TokenExpiredOrInvalid(String var1, String var2, String var3, String var4, boolean var5) {
      this.k = var1;
      this.q = k(var2);
      this.b = var3;
      this.X = var4;
      this.h = var5;
      this.O = System.currentTimeMillis();
   }

   static TokenExpiredOrInvalid m$5(Session var0) {
      return new TokenExpiredOrInvalid(
         var0.getAccessToken(), null, var0.getUsername(), var0.getUuidOrNull().toString(), true
      );
   }

   private static String k(String var0) {
      return var0 != null && !var0.isBlank() ? var0.trim() : null;
   }

   public boolean m$6() {
      return this.h;
   }

   public String username() {
      return this.b;
   }

   public String uuid() {
      return this.X;
   }

   public boolean m$3() {
      return !this.b.isBlank() && !this.X.isBlank();
   }

   public boolean m$7() {
      return this.l;
   }

   public boolean m$4() {
      return this.q != null;
   }

   public long lastValidated() {
      return this.O;
   }

   public String m$8() {
      return this.r;
   }

   Authorization.EnumLE m$c() {
      Authorization.StatusData var2 = Authorization.m$2(this.k);
      switch (var2.status()) {
         case VALID:
            this.b = var2.name();
            this.X = var2.uuid();
            this.O = System.currentTimeMillis();
            this.l = true;
            this.r = null;
            break;
         case INVALID:
            this.l = false;
            this.r = this.q != null ? "Token expired — refreshing…" : "Token expired or invalid";
            break;
         case RATE_LIMITED:
            this.r = "Rate limited — try again shortly";
            break;
         case ERROR:
            this.r = "Network error — check your connection";
      }

      return var2.status();
   }

   boolean m$a() {
      if (this.q == null) {
         return false;
      } else {
         Authorization.AccessTokenData var1 = Authorization.m$1(this.q);
         if (var1 == null) {
            this.r = "Couldn't refresh this token";
            return false;
         } else {
            this.k = var1.accessToken();
            this.q = var1.refreshToken();
            return true;
         }
      }
   }

   public boolean m$1() {
      Authorization.EnumLE var1 = this.m$c();
      if (var1 == Authorization.EnumLE.INVALID && this.q != null && this.m$a()) {
         var1 = this.m$c();
      }

      return var1 == Authorization.EnumLE.VALID;
   }

   public boolean m$9() {
      Authorization.EnumLE var1 = this.h ? Authorization.EnumLE.VALID : this.m$c();
      if (var1 == Authorization.EnumLE.INVALID && this.q != null && this.m$a()) {
         var1 = this.m$c();
      }

      return var1 != Authorization.EnumLE.VALID ? false : this.m$0();
   }

   public boolean m$0() {
      if (!this.m$3()) {
         this.r = "Not validated yet";
         return false;
      } else {
         try {
            MinecraftClient var1 = MinecraftClient.getInstance();
            MinecraftClientMixin var2 = (MinecraftClientMixin)var1;
            Session var3 = new Session(this.b, UUID.fromString(this.X), this.k, Optional.empty(), Optional.empty());
            var2.sixtyseven$setUser(var3);
            YggdrasilAuthenticationService var4 = new YggdrasilAuthenticationService(var1.getNetworkProxy());
            UserApiService var5 = var4.createUserApiService(this.k);
            var2.sixtyseven$setUserApiService(var5);
            var2.sixtyseven$setProfileKeyPairManager(ProfileKeys.create(var5, var3, var1.runDirectory.toPath()));
            var2.sixtyseven$setPlayerSocialManager(new SocialInteractionsManager(var1, var5));
            this.l = true;
            this.r = null;
            SixtysevenHelper.LOG.info("Switched account to {}", this.b);
            return true;
         } catch (Exception var6) {
            this.r = "Couldn't switch: " + var6.getMessage();
            SixtysevenHelper.LOG.error("account switch failed", (Throwable)var6);
            return false;
         }
      }
   }

   JsonObject m$b() {
      JsonObject var2 = new JsonObject();
      var2.addProperty("accessToken", this.k);
      if (this.q != null) {
         var2.addProperty("refreshToken", this.q);
      }

      var2.addProperty("username", this.b);
      var2.addProperty("uuid", this.X);
      var2.addProperty("lastValidated", this.O);
      var2.addProperty("valid", this.l);
      return var2;
   }

   static TokenExpiredOrInvalid m$2(JsonObject var0) {
      String var3 = var0.has("accessToken") ? var0.get("accessToken").getAsString() : "";
      String var4 = var0.has("refreshToken") ? var0.get("refreshToken").getAsString() : null;
      String var5 = var0.has("username") ? var0.get("username").getAsString() : "";
      String var6 = var0.has("uuid") ? var0.get("uuid").getAsString() : "";
      TokenExpiredOrInvalid var7 = new TokenExpiredOrInvalid(var3, var4, var5, var6, false);
      if (var0.has("lastValidated")) {
         var7.O = var0.get("lastValidated").getAsLong();
      }

      if (var0.has("valid")) {
         var7.l = var0.get("valid").getAsBoolean();
      }

      return var7;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof TokenExpiredOrInvalid var2
         && !this.X.isBlank()
         && this.X.equals(var2.X)
         && this.h == var2.h;
   }

   @Override
   public int hashCode() {
      return this.X.hashCode() * 31 + (this.h ? 1 : 0);
   }
}
