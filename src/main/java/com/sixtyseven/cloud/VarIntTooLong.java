package com.sixtyseven.cloud;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.config.ConfigHelper;
import com.sixtyseven.config.Imported;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.Address;
import net.minecraft.client.network.AllowedAddressResolver;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.option.ServerList;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public final class VarIntTooLong {
   private static final Path O = Imported.m$3().resolve("cache").resolve("servers");
   private static final long X = 259200000L;
   private static final long k = 120000L;
   private static final int b = 4000;
   private static final int a = 262144;
   private static final Map<String, VarIntTooLong.NestedLA> r = new ConcurrentHashMap<>();
   private static final ExecutorService B = Executors.newFixedThreadPool(2, var0 -> {
      Thread var1 = new Thread(var0, "67client server icons");
      var1.setDaemon(true);
      return var1;
   });
   private static int l;

   private VarIntTooLong() {
   }

   public static String key(@Nullable String var0) {
      String var2 = var0 == null ? "" : var0.trim().toLowerCase(Locale.ROOT);
      if (var2.endsWith(":25565")) {
         var2 = var2.substring(0, var2.length() - 6);
      }

      while (var2.endsWith(".")) {
         var2 = var2.substring(0, var2.length() - 1);
      }

      return var2;
   }

   public static VarIntTooLong.EnumLB state(@Nullable String var0) {
      String var1 = key(var0);
      VarIntTooLong.NestedLA var2 = var1.isEmpty() ? null : r.get(var1);
      return var2 == null ? VarIntTooLong.EnumLB.NONE : var2.state;
   }

   public static void m$3(@Nullable String var0) {
      String var2 = key(var0);
      if (!var2.isEmpty()) {
         VarIntTooLong.NestedLA var3 = r.get(var2);
         if ((
               var3 == null
                  || var3.state == VarIntTooLong.EnumLB.FAILED
                     && System.currentTimeMillis() - var3.finishedAt > 120000L
            )
            && SharedConfig.m$q(var2)) {
            VarIntTooLong.NestedLA var4 = new VarIntTooLong.NestedLA();
            r.put(var2, var4);
            byte[] var5 = X(var2);
            if (var5 != null) {
               k(var4, var5);
            } else {
               B.execute(() -> k(var2, var4));
            }
         }
      }
   }

   public static void m$1(@Nullable String var0, @Nullable String var1) {
      String var2 = key(var0);
      if (!var2.isEmpty() && var1 != null && !r.containsKey(var2)) {
         try {
            VarIntTooLong.NestedLA var3 = new VarIntTooLong.NestedLA();
            k(var3, Base64.getMimeDecoder().decode(var1));
            if (var3.state == VarIntTooLong.EnumLB.READY) {
               r.put(var2, var3);
            }
         } catch (IllegalArgumentException var4) {
         }
      }
   }

   public static @Nullable Identifier m$4(@Nullable String var0) {
      return m$4(var0, true);
   }

   public static @Nullable Identifier m$4(@Nullable String var0, boolean var1) {
      String var2 = key(var0);
      if (var2.isEmpty()) {
         return null;
      } else {
         if (var1) {
            m$3(var2);
         }

         VarIntTooLong.NestedLA var3 = r.get(var2);
         if (var3 == null || var3.state != VarIntTooLong.EnumLB.READY) {
            return null;
         } else {
            if (var3.texture == null) {
               try {
                  NativeImage var4 = NativeImage.read(var3.png);
                  Identifier var5 = SixtysevenHelper.id("server_icon/" + l++);
                  MinecraftClient.getInstance()
                     .getTextureManager()
                     .registerTexture(var5, new NativeImageBackedTexture(() -> "67client server icon " + var2, var4));
                  var3.texture = var5;
               } catch (RuntimeException | IOException var6) {
                  var3.state = VarIntTooLong.EnumLB.FAILED;
                  var3.finishedAt = System.currentTimeMillis();
                  return null;
               }
            }

            return var3.texture;
         }
      }
   }

   public static void m$0(RenderHelper2 var0, @Nullable String var1, float var2, float var3, float var4, float var5) {
      m$0(var0, var1, var2, var3, var4, var5, true);
   }

   public static void m$0(
      RenderHelper2 var0, @Nullable String var1, float var2, float var3, float var4, float var5, boolean var6
   ) {
      Identifier var8 = m$4(var1, var6);
      if (var8 != null) {
         var0.m$p(var2, var3, var4, var4, var5, -15724526);
         var0.image(var0.m$18(var8, true), var2, var3, var4, var4, var5, 0.0F, 0.0F, 1.0F, 1.0F, -1);
         var0.m$12(var2, var3, var4, var4, var5, 1.0F, 352321535);
      } else {
         var0.m$p(var2, var3, var4, var4, var5, 234881023);
         var0.m$12(var2, var3, var4, var4, var5, 1.0F, 268435455);
         String var9 = var1 == null ? "" : var1.trim();
         if (var9.isEmpty()) {
            var0.icon(57576, var2 + var4 / 2.0F, var3 + var4 / 2.0F, var4 * 0.42F, -9344641);
         } else {
            String var10 = var9.substring(0, var9.offsetByCodePoints(0, 1)).toUpperCase(Locale.ROOT);
            var0.m$14(InterRegular.BOLD, var10, var2 + var4 / 2.0F, var3 + var4 / 2.0F, var4 * 0.4F, -5791816);
         }
      }
   }

   public static List<String> m$2(int var0) {
      var var2 = new ArrayList<>(ConfigHelper.m$8().places.values());
      var2.removeIf(
         var0x -> var0x.address == null
            || var0x.address.isBlank()
            || "Singleplayer".equals(var0x.address)
            || !SharedConfig.m$q(var0x.address)
      );
      var2.sort(Comparator.comparingLong(var0x -> -var0x.lastPlayed));
      ArrayList var3 = new ArrayList();
      HashSet var4 = new HashSet();

      for (ConfigHelper.NestedLA var6 : var2) {
         if (var3.size() >= var0) {
            break;
         }

         if (var4.add(key(var6.address))) {
            var3.add(var6.address.trim());
         }
      }

      return var3;
   }

   private static byte @Nullable [] X(String var0) {
      for (ConfigHelper.NestedLA var3 : ConfigHelper.m$8().places.values()) {
         if (var3.icon != null && key(var3.address).equals(var0)) {
            try {
               return Base64.getDecoder().decode(var3.icon);
            } catch (IllegalArgumentException var5) {
            }
         }
      }

      return null;
   }

   private static void k(String var0, VarIntTooLong.NestedLA var1) {
      byte[] var2 = k(var0, 259200000L);
      if (var2 == null) {
         var2 = k(var0);
      }

      if (var2 == null) {
         try {
            var2 = b(var0);
            if (var2 != null) {
               k(var0, var2);
            }
         } catch (RuntimeException | IOException var4) {
            SixtysevenHelper.LOG.debug("No server icon for {}: {}", var0, var4.toString());
         }
      }

      if (var2 == null) {
         var2 = k(var0, Long.MAX_VALUE);
      }

      k(var1, var2);
   }

   private static void k(VarIntTooLong.NestedLA var0, byte @Nullable [] var1) {
      byte[] var2 = var1 == null ? null : ServerInfo.validateFavicon(var1);
      var0.png = var2;
      var0.finishedAt = System.currentTimeMillis();
      var0.state = var2 != null ? VarIntTooLong.EnumLB.READY : VarIntTooLong.EnumLB.FAILED;
   }

   private static byte @Nullable [] k(String var0) {
      try {
         ServerList var2 = new ServerList(MinecraftClient.getInstance());
         var2.loadFile();

         for (int var3 = 0; var3 < var2.size(); var3++) {
            ServerInfo var4 = var2.get(var3);
            if (key(var4.address).equals(var0) && var4.getFavicon() != null) {
               return var4.getFavicon();
            }
         }
      } catch (RuntimeException var5) {
      }

      return null;
   }

   private static Path k_path(String var0) {
      return O.resolve(var0.replaceAll("[^a-z0-9.-]", "_") + ".png");
   }

   private static byte @Nullable [] k(String var0, long var1) {
      Path var3 = k_path(var0);

      try {
         if (Files.isRegularFile(var3)
            && System.currentTimeMillis() - Files.getLastModifiedTime(var3).toMillis() < var1) {
            return Files.readAllBytes(var3);
         }
      } catch (IOException var5) {
      }

      return null;
   }

   private static void k(String var0, byte[] var1) {
      try {
         Files.createDirectories(O);
         Path var2 = O.resolve(k_path(var0).getFileName() + ".tmp");
         Files.write(var2, var1);
         Files.move(var2, k_path(var0), StandardCopyOption.REPLACE_EXISTING);
      } catch (IOException var3) {
      }
   }

   private static byte @Nullable [] b(String var0) throws IOException {
      var var1 = AllowedAddressResolver.DEFAULT.resolve(ServerAddress.parse(var0));
      if (var1.isEmpty()) {
         return null;
      } else {
         InetSocketAddress var2 = ((Address)var1.get()).getInetSocketAddress();

         byte[] var15;
         try (Socket var3 = new Socket()) {
            var3.connect(var2, 4000);
            var3.setSoTimeout(4000);
            ByteArrayOutputStream var4 = new ByteArrayOutputStream();
            DataOutputStream var5 = new DataOutputStream(var4);
            k(var5, 0);
            k(var5, SharedConstants.getProtocolVersion());
            k(var5, ((Address)var1.get()).getHostName());
            var5.writeShort(((Address)var1.get()).getPort());
            k(var5, 1);
            DataOutputStream var6 = new DataOutputStream(new BufferedOutputStream(var3.getOutputStream()));
            k(var6, var4.size());
            var6.write(var4.toByteArray());
            k(var6, 1);
            k(var6, 0);
            var6.flush();
            DataInputStream var7 = new DataInputStream(new BufferedInputStream(var3.getInputStream()));
            int var8 = k(var7);
            if (var8 <= 0 || var8 > 262144 || k(var7) != 0) {
               return null;
            }

            int var9 = k(var7);
            if (var9 <= 0 || var9 > 262144) {
               return null;
            }

            byte[] var10 = var7.readNBytes(var9);
            JsonElement var11 = JsonParser.parseString(new String(var10, StandardCharsets.UTF_8));
            if (!var11.isJsonObject()) {
               return null;
            }

            JsonObject var12 = var11.getAsJsonObject();
            JsonElement var13 = var12.get("favicon");
            String var14 = "data:image/png;base64,";
            if (var13 == null || !var13.isJsonPrimitive() || !var13.getAsString().startsWith(var14)) {
               return null;
            }

            var15 = Base64.getMimeDecoder().decode(var13.getAsString().substring(var14.length()));
         }

         return var15;
      }
   }

   private static void k(DataOutputStream var0, int var1) throws IOException {
      int var3;
      for (var3 = var1; (var3 & -128) != 0; var3 >>>= 7) {
         var0.writeByte(var3 & 127 | 128);
      }

      var0.writeByte(var3);
   }

   private static int k(DataInputStream var0) throws IOException {
      int var2 = 0;

      for (int var3 = 0; var3 < 5; var3++) {
         int var4 = var0.readUnsignedByte();
         var2 |= (var4 & 127) << 7 * var3;
         if ((var4 & 128) == 0) {
            return var2;
         }
      }

      throw new IOException("VarInt too long");
   }

   private static void k(DataOutputStream var0, String var1) throws IOException {
      byte[] var2 = var1.getBytes(StandardCharsets.UTF_8);
      k(var0, var2.length);
      var0.write(var2);
   }

   public static enum EnumLB {
      NONE,
      LOADING,
      READY,
      FAILED;
   }

   private static final class NestedLA {
      volatile VarIntTooLong.EnumLB state = VarIntTooLong.EnumLB.LOADING;
      volatile byte @Nullable [] png;
      volatile long finishedAt;
      @Nullable Identifier texture;
   }
}
