package com.sixtyseven.render.shader.glint;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.loader.contracts.CustomGlintContract;
import com.sixtyseven.module.impl.CustomGlintModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;

public final class GlintHelper2 {
   public static final Identifier TEXTURE = SixtysevenHelper.id("dynamic/custom_glint");
   private static final int b = 192;
   private static NativeImageBackedTexture k;
   private static GlintHelper2.StyleData l;
   private static long a;

   private GlintHelper2() {
   }

   public static void m$0() {
      CustomGlintModule var1 = CustomGlintModule.m$25();
      if (var1 != null && var1.isEnabled()) {
         CustomGlintContract var2 = var1.m$3k();
         if (var2 != null) {
            GlintPreset var3 = var1.m$5s();
            double var4 = var1.m$b();
            GlintHelper2.StyleData var6 = new GlintHelper2.StyleData(
               var3, var1.m$4t(var3), (long)Math.floor(var4 * 30.0), var3 == GlintPreset.DEFAULT ? var1.m$g() : 0
            );
            if (!var6.equals(l) || k == null) {
               long var7 = System.nanoTime();
               if (l == null || var6.style() != l.style() || !var6.options().equals(l.options()) || var7 >= a) {
                  if (k == null) {
                     k = new NativeImageBackedTexture(() -> "67Client animated glint", 192, 192, false);
                     MinecraftClient.getInstance().getTextureManager().registerTexture(TEXTURE, k);
                  }

                  NativeImage var9 = k.getImage();

                  for (int var10 = 0; var10 < 192; var10++) {
                     int var11 = 0;

                     while (var11 < 192) {
                        int var12 = var2.pixel(
                           var3.name(),
                           (var11 + 0.5F) / 192.0F,
                           (var10 + 0.5F) / 192.0F,
                           var6.time() / 30.0,
                           1.0F,
                           var6.options()
                        );
                        if (var3 == GlintPreset.DEFAULT) {
                           int var13 = var12 & 0xFF;
                           var12 = 0xFF000000
                              | (var6.tint() >> 16 & 0xFF) * var13 / 255 << 16
                              | (var6.tint() >> 8 & 0xFF) * var13 / 255 << 8
                              | (var6.tint() & 0xFF) * var13 / 255;
                        }

                        var9.setColorArgb(var11, var10, var12);
                        var11++;
                        if (false) {
                           break;
                        }
                     }
                  }

                  k.upload();
                  l = var6;
                  a = System.nanoTime() + 33333333L;
               }
            }
         }
      }
   }

   public static void close() {
      if (k != null) {
         MinecraftClient.getInstance().getTextureManager().destroyTexture(TEXTURE);
      }

      k = null;
      l = null;
      a = 0L;
      GlintSampler.clear();
   }

   private record StyleData(GlintPreset style, CustomGlintContract.SizeData options, long time, int tint) {
   }
}
