package com.sixtyseven.media;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.profile.ProfileHelper;
import com.sixtyseven.render.RenderHelper2;
import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;

final class MediaHelper {
   private static final int[] l = new int[]{192, 96};
   private volatile MediaHelper.@Nullable VersionData k;
   private volatile int a = -1;
   private int b = -1;
   private Identifier @Nullable [] X;

   void m$1(int var1, byte @Nullable [] var2) {
      this.a = var1;
      if (var2 == null) {
         this.k = new MediaHelper.VersionData(var1, null);
      } else {
         CompletableFuture.runAsync(() -> {
            MediaHelper.VersionData var3;
            try {
               var3 = k(var1, var2);
            } catch (RuntimeException | IOException var5) {
               SixtysevenHelper.LOG.debug("Could not read the album art: {}", var5.toString());
               var3 = new MediaHelper.VersionData(var1, null);
            }

            if (this.a == var1) {
               this.k = var3;
            }
         }, Util.getDownloadWorkerExecutor());
      }
   }

   private static MediaHelper.VersionData k(int var0, byte[] var1) throws IOException {
      ProfileHelper.WidthData var3 = ProfileHelper.m$6(var1, 1024);
      double var4 = Math.min(var3.width(), var3.height());
      double var6 = (var3.width() - var4) / 2.0;
      double var8 = (var3.height() - var4) / 2.0;
      ProfileHelper.WidthData[] var10 = new ProfileHelper.WidthData[l.length];
      int var11 = 0;
      boolean var2 = false;

      while (var11 < l.length) {
         var10[var11] = ProfileHelper.m$0(var3, var6, var8, var4, var4, l[var11], l[var11]);
         var11++;
         if (var2) {
            break;
         }
      }

      return new MediaHelper.VersionData(var0, var10);
   }

   @Nullable TextureSetup m$0(RenderHelper2 var1, float var2) {
      this.k();
      if (this.X == null) {
         return null;
      } else {
         int var4 = 0;

         for (int var5 = 0; var5 < l.length; var5++) {
            if (l[var5] >= var2) {
               var4 = var5;
            }
         }

         return var1.m$18(this.X[var4], true);
      }
   }

   private void k() {
      MediaHelper.VersionData var2 = this.k;
      if (var2 != null && var2.version != this.b && MinecraftClient.getInstance().isOnThread()) {
         this.b = var2.version;
         this.X();
         if (var2.levels != null) {
            Identifier[] var3 = new Identifier[l.length];
            int var4 = 0;

            while (var4 < l.length) {
               var3[var4] = SixtysevenHelper.id("music/art_" + (var2.version & 2147483647) + "_" + l[var4]);
               k(var3[var4], var2.levels[var4]);
               var4++;
               if (false) {
                  break;
               }
            }

            this.X = var3;
         }
      }
   }

   private static void k(Identifier var0, ProfileHelper.WidthData var1) {
      MinecraftClient.getInstance()
         .getTextureManager()
         .registerTexture(var0, new NativeImageBackedTexture(() -> "67client album art", ProfileHelper.m$7(var1)));
   }

   private void X() {
      if (this.X != null) {
         for (Identifier var5 : this.X) {
            MinecraftClient.getInstance().getTextureManager().destroyTexture(var5);
            if (false) {
               break;
            }
         }

         this.X = null;
      }
   }

   private record VersionData(int version, ProfileHelper.WidthData @Nullable [] levels) {
   }
}
