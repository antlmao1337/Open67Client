package com.sixtyseven.accounts;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sixtyseven.SixtysevenHelper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;

final class Authorization {
   private static final HttpClient X = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).build();
   private static final String[] b = new String[]{
      "00000000402b5328", "000000004C12AE6F", "00000000441cc96b", "810e1c10-3b3c-4d4f-be0b-f7e9a01e8b98"
   };
   private static final String[] k = new String[]{
      "XboxLive.signin%20XboxLive.offline_access",
      "XboxLive.signin%20offline_access",
      "service::user.auth.xboxlive.com::MBI_SSL",
      "XboxLive.signin"
   };

   private Authorization() {
   }

   static Authorization.StatusData m$2(String var0) {
      if (var0 != null && !var0.isBlank()) {
         try {
            HttpRequest var1 = HttpRequest.newBuilder()
               .uri(URI.create("https://api.minecraftservices.com/minecraft/profile"))
               .header("Authorization", "Bearer " + var0)
               .timeout(Duration.ofSeconds(10L))
               .GET()
               .build();
            HttpResponse var2 = X.send(var1, BodyHandlers.ofString());
            int var3 = var2.statusCode();
            if (var3 == 429) {
               return Authorization.StatusData.of(Authorization.EnumLE.RATE_LIMITED);
            } else if (var3 == 401 || var3 == 403) {
               return Authorization.StatusData.of(Authorization.EnumLE.INVALID);
            } else if (var3 != 200) {
               return Authorization.StatusData.of(Authorization.EnumLE.ERROR);
            } else {
               JsonObject var4 = JsonParser.parseString((String)var2.body()).getAsJsonObject();
               return var4.has("id") && var4.has("name")
                  ? new Authorization.StatusData(
                     Authorization.EnumLE.VALID, m$0(var4.get("id").getAsString()), var4.get("name").getAsString()
                  )
                  : Authorization.StatusData.of(Authorization.EnumLE.ERROR);
            }
         } catch (Exception var5) {
            SixtysevenHelper.LOG.debug("Token validation failed ({})", var5.getClass().getSimpleName());
            return Authorization.StatusData.of(Authorization.EnumLE.ERROR);
         }
      } else {
         return Authorization.StatusData.of(Authorization.EnumLE.INVALID);
      }
   }

   static String m$0(String var0) {
      return var0 != null && var0.length() == 32
         ? var0.substring(0, 8)
            + "-"
            + var0.substring(8, 12)
            + "-"
            + var0.substring(12, 16)
            + "-"
            + var0.substring(16, 20)
            + "-"
            + var0.substring(20)
         : var0;
   }

   static Authorization.AccessTokenData m$1(String var0) {
      Authorization.TokenData var1 = k(var0);
      if (var1 == null) {
         return null;
      } else {
         String var2 = k_str(var1.token());
         if (var2 == null) {
            return null;
         } else {
            String[] var3 = k_arr(var2);
            if (var3 == null) {
               return null;
            } else {
               String var4 = k(var3[0], var3[1]);
               return var4 == null
                  ? null
                  : new Authorization.AccessTokenData(var4, var1.refresh() != null ? var1.refresh() : var0);
            }
         }
      }
   }

   private static Authorization.TokenData k(String var0) {
      for (String var5 : b) {
         for (String var9 : k) {
            try {
               String var10 = "client_id="
                  + var5
                  + "&refresh_token="
                  + var0
                  + "&grant_type=refresh_token&redirect_uri=https://login.live.com/oauth20_desktop.srf&scope="
                  + var9;
               HttpRequest var11 = HttpRequest.newBuilder()
                  .uri(URI.create("https://login.live.com/oauth20_token.srf"))
                  .header("Content-Type", "application/x-www-form-urlencoded")
                  .timeout(Duration.ofSeconds(10L))
                  .POST(BodyPublishers.ofString(var10))
                  .build();
               HttpResponse var12 = X.send(var11, BodyHandlers.ofString());
               if (var12.statusCode() == 200) {
                  JsonObject var13 = JsonParser.parseString((String)var12.body()).getAsJsonObject();
                  String var14 = var13.has("refresh_token") ? var13.get("refresh_token").getAsString() : null;
                  return new Authorization.TokenData(var13.get("access_token").getAsString(), var14);
               }
            } catch (Exception var18) {
               SixtysevenHelper.LOG.debug("Microsoft token refresh failed ({})", var18.getClass().getSimpleName());
            }
         }
      }

      return null;
   }

   private static String k_str(String var0) {
      for (String var5 : new String[]{"d=" + var0, "t=" + var0, var0}) {
         try {
            JsonObject var6 = new JsonObject();
            var6.addProperty("AuthMethod", "RPS");
            var6.addProperty("SiteName", "user.auth.xboxlive.com");
            var6.addProperty("RpsTicket", var5);
            JsonObject var7 = new JsonObject();
            var7.add("Properties", var6);
            var7.addProperty("RelyingParty", "http://auth.xboxlive.com");
            var7.addProperty("TokenType", "JWT");
            HttpRequest var8 = HttpRequest.newBuilder()
               .uri(URI.create("https://user.auth.xboxlive.com/user/authenticate"))
               .header("Content-Type", "application/json")
               .header("Accept", "application/json")
               .timeout(Duration.ofSeconds(15L))
               .POST(BodyPublishers.ofString(var7.toString()))
               .build();
            HttpResponse var9 = X.send(var8, BodyHandlers.ofString());
            if (var9.statusCode() == 200) {
               return JsonParser.parseString((String)var9.body()).getAsJsonObject().get("Token").getAsString();
            }
         } catch (Exception var10) {
            SixtysevenHelper.LOG.debug("Xbox authentication failed ({})", var10.getClass().getSimpleName());
         }
      }

      return null;
   }

   private static String[] k_arr(String var0) {
      try {
         JsonArray var1 = new JsonArray();
         var1.add(var0);
         JsonObject var2 = new JsonObject();
         var2.addProperty("SandboxId", "RETAIL");
         var2.add("UserTokens", var1);
         JsonObject var3 = new JsonObject();
         var3.add("Properties", var2);
         var3.addProperty("RelyingParty", "rp://api.minecraftservices.com/");
         var3.addProperty("TokenType", "JWT");
         HttpRequest var4 = HttpRequest.newBuilder()
            .uri(URI.create("https://xsts.auth.xboxlive.com/xsts/authorize"))
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
            .timeout(Duration.ofSeconds(15L))
            .POST(BodyPublishers.ofString(var3.toString()))
            .build();
         HttpResponse var5 = X.send(var4, BodyHandlers.ofString());
         if (var5.statusCode() != 200) {
            return null;
         } else {
            JsonObject var6 = JsonParser.parseString((String)var5.body()).getAsJsonObject();
            String var7 = var6.get("Token").getAsString();
            String var8 = var6.getAsJsonObject("DisplayClaims")
               .getAsJsonArray("xui")
               .get(0)
               .getAsJsonObject()
               .get("uhs")
               .getAsString();
            return new String[]{var7, var8};
         }
      } catch (Exception var9) {
         SixtysevenHelper.LOG.debug("XSTS authentication failed ({})", var9.getClass().getSimpleName());
         return null;
      }
   }

   private static String k(String var0, String var1) {
      try {
         JsonObject var2 = new JsonObject();
         var2.addProperty("identityToken", "XBL3.0 x=" + var1 + ";" + var0);
         HttpRequest var3 = HttpRequest.newBuilder()
            .uri(URI.create("https://api.minecraftservices.com/authentication/login_with_xbox"))
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
            .timeout(Duration.ofSeconds(15L))
            .POST(BodyPublishers.ofString(var2.toString()))
            .build();
         HttpResponse var4 = X.send(var3, BodyHandlers.ofString());
         return var4.statusCode() != 200
            ? null
            : JsonParser.parseString((String)var4.body()).getAsJsonObject().get("access_token").getAsString();
      } catch (Exception var5) {
         SixtysevenHelper.LOG.debug("Minecraft authentication failed ({})", var5.getClass().getSimpleName());
         return null;
      }
   }

   record AccessTokenData(String accessToken, String refreshToken) {
   }

   static enum EnumLE {
      VALID,
      INVALID,
      RATE_LIMITED,
      ERROR;
   }

   record StatusData(Authorization.EnumLE status, String uuid, String name) {
      static Authorization.StatusData of(Authorization.EnumLE var0) {
         return new Authorization.StatusData(var0, "", "");
      }
   }

   private record TokenData(String token, String refresh) {
   }
}
