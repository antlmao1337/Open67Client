package com.sixtyseven.profile;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.config.Config;
import com.sixtyseven.config.ConfigHelper;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.util.UtilHelper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.tinyfd.TinyFileDialogs;

public final class ChooseAProfilePicture {
   public static final int SIZE = 256;
   private static final int[] k = new int[]{256, 128, 64, 32};
   private static Identifier @Nullable [] l;
   private static int b = Integer.MIN_VALUE;

   private ChooseAProfilePicture() {
   }

   public static Path m$3() {
      return Config.m$3().resolve("avatar.png");
   }

   public static String source() {
      String var0 = ConfigHelper.m$8().avatar;
      if ("image".equals(var0)) {
         return Files.exists(m$3()) ? "image" : "skin";
      } else {
         return "initials".equals(var0) ? "initials" : "skin";
      }
   }

   public static String name() {
      String var0 = ConfigHelper.m$8().displayName;
      return var0 == null ? "" : var0.trim();
   }

   public static boolean m$4() {
      return !name().isEmpty();
   }

   public static String m$1() {
      return name();
   }

   public static void m$2(RenderHelper2 var0, float var1, float var2, float var3) {
      m$2(var0, var1, var2, var3, var3 / 2.0F);
   }

   public static void m$2(RenderHelper2 var0, float var1, float var2, float var3, float var4) {
      String var6 = source();
      if (var6.equals("image")) {
         TextureSetup var7 = k(var0, var3 * var0.m$i());
         if (var7 != null) {
            var0.m$p(var1, var2, var3, var3, var4, -15067871);
            var0.image(var7, var1, var2, var3, var3, var4, 0.0F, 0.0F, 1.0F, 1.0F, -1);
            var0.m$12(var1, var2, var3, var3, var4, 1.0F, 352321535);
            return;
         }
      } else if (var6.equals("initials")) {
         initials(
            var0,
            var1,
            var2,
            var3,
            var4,
            m$4() ? name() : MinecraftClient.getInstance().getSession().getUsername(),
            UiHelper2.m$0(),
            UiHelper2.m$1()
         );
         return;
      }

      UtilHelper.m$0(var0, MinecraftClient.getInstance().getGameProfile(), var1, var2, var3, var4);
   }

   public static void initials(
      RenderHelper2 var0, float var1, float var2, float var3, float var4, String var5, int var6, int var7
   ) {
      String var9 = var5.isEmpty() ? "?" : var5.substring(0, var5.offsetByCodePoints(0, 1)).toUpperCase(Locale.ROOT);
      var0.m$q(
         var1,
         var2,
         var3,
         var3,
         var4,
         var6,
         RenderHelper.m$6(var6, var7, 0.5F),
         var7,
         RenderHelper.m$6(var6, var7, 0.5F)
      );
      var0.m$12(var1, var2, var3, var3, var4, 1.0F, 536870911);
      int var10 = RenderHelper.m$7(RenderHelper.m$6(var6, var7, 0.5F)) > 0.2F ? -15265250 : -1;
      var0.m$14(InterRegular.BOLD, var9, var1 + var3 / 2.0F, var2 + var3 / 2.0F, var3 * 0.42F, var10);
   }

   public static void status(RenderHelper2 var0, float var1, float var2, float var3, int var4, int var5) {
      float var6 = Math.max(8.0F, Math.min(20.0F, var3 * 0.24F));
      float var7 = Math.max(2.0F, Math.min(5.0F, var3 * 0.05F));
      float var8 = var1 + var3 - var6 / 2.0F - var3 * 0.01F;
      float var9 = var2 + var3 - var6 / 2.0F - var3 * 0.01F;
      var0.m$5(var8, var9, var6 / 2.0F + var7, var5);
      var0.m$5(var8, var9, var6 / 2.0F, var4);
   }

   private static @Nullable TextureSetup k(RenderHelper2 var0, float var1) {
      X();
      if (l == null) {
         return null;
      } else {
         int var3 = 0;

         for (int var4 = 0; var4 < k.length; var4++) {
            if (k[var4] >= var1) {
               var3 = var4;
            }
         }

         return var0.m$18(l[var3], true);
      }
   }

   private static void X() {
      int var1 = ConfigHelper.m$8().avatarVersion;
      if (var1 != b) {
         b = var1;
         k();
         Path var2 = m$3();
         if (Files.exists(var2)) {
            try (NativeImage var3 = NativeImage.read(Files.readAllBytes(var2))) {
               ProfileHelper.WidthData var4 = ProfileHelper.m$3(var3);
               Identifier[] var5 = new Identifier[k.length];
               int var6 = 0;

               while (var6 < k.length) {
                  ProfileHelper.WidthData var7 = ProfileHelper.m$0(
                     var4, 0.0, 0.0, var4.width(), var4.height(), k[var6], k[var6]
                  );
                  var5[var6] = SixtysevenHelper.id("avatar/" + k[var6] + "_" + (var1 & 2147483647));
                  int var8 = k[var6];
                  MinecraftClient.getInstance()
                     .getTextureManager()
                     .registerTexture(
                        var5[var6],
                        new NativeImageBackedTexture(() -> "67client avatar " + var8, ProfileHelper.m$7(var7))
                     );
                  var6++;
                  if (false) {
                     break;
                  }
               }

               l = var5;
            } catch (RuntimeException | IOException var11) {
               SixtysevenHelper.LOG.warn("Could not load the profile picture: {}", var11.toString());
               l = null;
            }
         }
      }
   }

   private static void k() {
      if (l != null) {
         for (Identifier var4 : l) {
            MinecraftClient.getInstance().getTextureManager().destroyTexture(var4);
            if (false) {
               break;
            }
         }

         l = null;
      }
   }

   public static void m$a() {
      ConfigHelper.m$8().avatar = "skin";
      Config.m$n();
   }

   public static void m$9() {
      ConfigHelper.m$8().avatar = "initials";
      Config.m$n();
   }

   public static void m$7() {
      try {
         Files.deleteIfExists(m$3());
      } catch (IOException var1) {
         SixtysevenHelper.LOG.warn("Could not delete the profile picture", (Throwable)var1);
      }

      ConfigHelper.m$8().avatar = "skin";
      ConfigHelper.m$8().avatarVersion++;
      Config.m$n();
   }

   public static boolean m$8(ProfileHelper.WidthData var0, double var1, double var3, double var5) {
      ProfileHelper.WidthData var7 = ProfileHelper.m$0(var0, var1, var3, var5, var5, 256, 256);

      try (NativeImage var8 = ProfileHelper.m$7(var7)) {
         Files.createDirectories(m$3().getParent());
         Path var9 = m$3().resolveSibling("avatar.png.tmp");
         var8.writeTo(var9);
         Files.move(var9, m$3(), StandardCopyOption.REPLACE_EXISTING);
      } catch (IOException var13) {
         SixtysevenHelper.LOG.error("Could not save the profile picture", (Throwable)var13);
         return false;
      }

      ConfigHelper.m$8().avatar = "image";
      ConfigHelper.m$8().avatarVersion++;
      Config.m$n();
      return true;
   }

   public static void m$5(Path var0, Consumer<ProfileHelper.WidthData> var1, Consumer<String> var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      CompletableFuture.<ProfileHelper.WidthData>supplyAsync(() -> {
            try {
               long var1x = Files.size(var0);
               if (var1x > 41943040L) {
                  throw new IOException("That image is larger than 40 MB");
               } else {
                  return ProfileHelper.m$6(Files.readAllBytes(var0), 2048);
               }
            } catch (IOException var3x) {
               throw new CompletionException(var3x);
            }
         }, Util.getDownloadWorkerExecutor())
         .whenCompleteAsync(
            (var2x, var3x) -> {
               if (var3x != null || var2x == null) {
                  Throwable var5 = var3x != null && var3x.getCause() != null ? var3x.getCause() : var3x;
                  String var6 = var5 != null && var5.getMessage() != null && var5.getMessage().startsWith("That")
                     ? var5.getMessage()
                     : "Use a PNG, JPG or GIF image";
                  var2.accept(var6);
                  if (true) {
                     return;
                  }
               }

               var1.accept(var2x);
            },
            var3
         );
   }

   public static boolean m$6(Path var0) {
      String var1 = var0.getFileName().toString().toLowerCase(Locale.ROOT);
      return var1.endsWith(".png")
         || var1.endsWith(".jpg")
         || var1.endsWith(".jpeg")
         || var1.endsWith(".gif")
         || var1.endsWith(".bmp")
         || var1.endsWith(".tga");
   }

   public static void m$0(Consumer<@Nullable Path> var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      Thread var2 = new Thread(() -> {
         String var3;
         try (MemoryStack var4 = MemoryStack.stackPush()) {
            PointerBuffer var5 = var4.mallocPointer(6);
            String[] var6 = new String[]{"*.png", "*.jpg", "*.jpeg", "*.gif", "*.bmp", "*.tga"};
            int var7 = var6.length;
            int var8 = 0;

            while (true) {
               if (var8 >= var7) {
                  var5.flip();
                  break;
               }

               String var9 = var6[var8];
               var5.put(var4.UTF8(var9));
               if (false) {
                  break;
               }

               var8++;
            }

            var3 = TinyFileDialogs.tinyfd_openFileDialog("Choose a profile picture", null, var5, "Images", false);
         } catch (Throwable var12) {
            SixtysevenHelper.LOG.warn("No file dialog available: {}", var12.toString());
            var3 = null;
         }

         String var13 = var3;
         var1.execute(() -> var0.accept(var13 == null ? null : Path.of(var13)));
      }, "67client file dialog");
      var2.setDaemon(true);
      var2.start();
   }
}
