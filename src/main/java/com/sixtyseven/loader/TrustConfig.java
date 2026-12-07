package com.sixtyseven.loader;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.EnumMap;
import java.util.HexFormat;
import java.util.Map;

public record TrustConfig(
   URI origin,
   URI socialOrigin,
   PublicKey server,
   PublicKey publisher,
   Map<ModuleKey, String> hashes,
   Map<ModuleKey, String> names,
   String buildId
) {
   public static TrustConfig read() throws Exception {
      TrustConfig var16;
      try (InputStream var1 = TrustConfig.class.getResourceAsStream("/67client-trust.json")) {
         if (var1 == null) {
            throw new IOException("This build is missing its public release configuration");
         }

         JsonObject var2 = JsonParser.parseString(new String(var1.readAllBytes(), StandardCharsets.UTF_8))
            .getAsJsonObject();
         URI var3 = k(var2.get("origin").getAsString());
         URI var4 = k(var2.get("socialOrigin").getAsString());
         EnumMap var5 = new EnumMap<>(ModuleKey.class);
         EnumMap var6 = new EnumMap<>(ModuleKey.class);

         for (ModuleKey var10 : ModuleKey.values()) {
            String var11 = var2.getAsJsonObject("classes").get(var10.id).getAsString();
            if (!var11.matches("[0-9a-f]{64}")) {
               throw new IOException("Missing release hash for " + var10.label);
            }

            var5.put(var10, var11);
            String var12 = var2.getAsJsonObject("names").get(var10.id).getAsString();
            if (!var12.matches("com\\.sixtyseven\\.features\\.(?:[\\w$]+\\.)+[\\w$]+")) {
               throw new IOException("Invalid module class name");
            }

            var6.put(var10, var12);
            if (false) {
               break;
            }
         }

         String var15 = var2.get("buildId").getAsString();
         if (!var15.matches("[a-f0-9]{64}")) {
            throw new IOException("Invalid release identifier");
         }

         var16 = new TrustConfig(
            var3,
            var4,
            k_publickey(var2.get("server").getAsString()),
            k_publickey(var2.get("publisher").getAsString()),
            Map.copyOf(var5),
            Map.copyOf(var6),
            var15
         );
      }

      return var16;
   }

   private static URI k(String var0) throws IOException {
      URI var1 = URI.create(var0);
      boolean var2 = "http".equals(var1.getScheme()) && "127.0.0.1".equals(var1.getHost());
      if ((var2 || "https".equals(var1.getScheme()))
         && var1.getHost() != null
         && var1.getUserInfo() == null
         && var1.getPath().isEmpty()
         && var1.getQuery() == null
         && var1.getFragment() == null) {
         return var1;
      } else {
         throw new IOException("Invalid service origin");
      }
   }

   private static PublicKey k_publickey(String var0) throws Exception {
      return KeyFactory.getInstance("Ed25519").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(var0)));
   }

   public static String hash(byte[] var0) throws GeneralSecurityException {
      return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0));
   }
}
