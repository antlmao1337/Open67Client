package com.sixtyseven.render.font;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.texture.NativeImage.Format;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.freetype.FT_Bitmap;
import org.lwjgl.util.freetype.FT_GlyphSlot;
import org.lwjgl.util.freetype.FT_Vector;
import org.lwjgl.util.freetype.FreeType;

public final class FontHelper {
   public static final int SUBPIXELS = 4;
   private static final int O = 1024;
   private static final int X = 1;
   private static final int k = 4;
   private static final int a = 65536;
   private static final int[] b = new int[256];
   private final List<FontHelper.NestedLA> B = new ArrayList<>();
   private final Long2ObjectOpenHashMap<FontHelper.PageData> r = new Long2ObjectOpenHashMap<>();
   private GpuSampler l;

   public FontHelper.PageData m$0(InvalidFont var1, float var2, int var3, int var4) {
      int var5 = Math.min(8191, Math.round(var2 * 4.0F));
      long var6 = (long)var1.id << 58 | (long)var5 << 40 | (long)var4 << 36 | var3 & 4294967295L;
      FontHelper.PageData var8 = this.r.get(var6);
      if (var8 == null) {
         var8 = this.k(var1, var5 / 4.0F, var3, var4);
         this.r.put(var6, var8);
      }

      return var8;
   }

   private FontHelper.PageData k(InvalidFont var1, float var2, int var3, int var4) {
      int var6 = var1.m$2(var3);
      if (var6 == 0 && var3 != 32) {
         return FontHelper.PageData.EMPTY;
      } else {
         var1.m$6(var2);

         try (MemoryStack var7 = MemoryStack.stackPush()) {
            FT_Vector var8 = FT_Vector.calloc(var7);
            var8.x(Math.round(var4 * 64.0F / 4.0F));
            var8.y(0L);
            FreeType.FT_Set_Transform(var1.ftFace, null, var8);
         }

         if (FreeType.FT_Load_Glyph(var1.ftFace, var6, 65540) != 0) {
            return FontHelper.PageData.EMPTY;
         } else {
            FT_GlyphSlot var23 = var1.ftFace.glyph();
            if (var23 == null) {
               return FontHelper.PageData.EMPTY;
            } else {
               FT_Bitmap var24 = var23.bitmap();
               int var9 = var24.width();
               int var10 = var24.rows();
               if (var9 > 0 && var10 > 0 && var24.pixel_mode() == 2) {
                  int var11 = var24.pitch();
                  ByteBuffer var12 = var24.buffer(Math.abs(var11) * var10);
                  if (var12 == null) {
                     return FontHelper.PageData.EMPTY;
                  } else {
                     FontHelper.NestedLA var13 = null;
                     int[] var14 = new int[2];

                     for (FontHelper.NestedLA var16 : this.B) {
                        if (var16.m$0(var9, var10, var14)) {
                           var13 = var16;
                           break;
                        }
                     }

                     if (var13 == null) {
                        var13 = new FontHelper.NestedLA(this.B.size(), this.k());
                        this.B.add(var13);
                        if (!var13.m$0(var9, var10, var14)) {
                           return FontHelper.PageData.EMPTY;
                        }
                     }

                     int var25 = var14[0];
                     int var26 = var14[1];

                     for (int var17 = 0; var17 < var10; var17++) {
                        int var18 = var11 >= 0 ? var17 * var11 : (var10 - 1 - var17) * -var11;
                        int var19 = 0;

                        while (var19 < var9) {
                           int var20 = var12.get(var18 + var19) & 255;
                           var13.image.setColorArgb(var25 + var19, var26 + var17, b[var20] << 24 | 16777215);
                           var19++;
                           if (false) {
                              break;
                           }
                        }
                     }

                     RenderSystem.getDevice()
                        .createCommandEncoder()
                        .writeToTexture(var13.texture, var13.image, 0, 0, var25, var26, var9, var10, var25, var26);
                     float var27 = 9.765625E-4F;
                     return new FontHelper.PageData(
                        var13.setup,
                        var25 * var27,
                        var26 * var27,
                        (var25 + var9) * var27,
                        (var26 + var10) * var27,
                        var9,
                        var10,
                        var23.bitmap_left(),
                        var23.bitmap_top()
                     );
                  }
               } else {
                  return FontHelper.PageData.EMPTY;
               }
            }
         }
      }
   }

   private GpuSampler k() {
      if (this.l == null) {
         this.l = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
      }

      return this.l;
   }

   static {
      for (int var0 = 0; var0 < 256; var0++) {
         b[var0] = Math.round((float)Math.pow(var0 / 255.0, 0.78125) * 255.0F);
      }
   }

   private static final class NestedLA {
      final GpuTexture texture;
      final GpuTextureView view;
      final NativeImage image;
      final TextureSetup setup;
      int shelfX = 1;
      int shelfY = 1;
      int shelfH;

      NestedLA(int var1, GpuSampler var2) {
         this.texture = RenderSystem.getDevice()
            .createTexture(() -> "67client glyphs #" + var1, 5, TextureFormat.RGBA8, 1024, 1024, 1, 1);
         this.view = RenderSystem.getDevice().createTextureView(this.texture);
         this.image = new NativeImage(Format.RGBA, 1024, 1024, false);
         this.image.fillRect(0, 0, 1024, 1024, 16777215);
         RenderSystem.getDevice().createCommandEncoder().writeToTexture(this.texture, this.image);
         this.setup = TextureSetup.of(this.view, var2);
      }

      boolean m$0(int var1, int var2, int[] var3) {
         if (var1 + 2 <= 1024 && var2 + 2 <= 1024) {
            if (this.shelfX + var1 + 1 > 1024) {
               this.shelfY = this.shelfY + this.shelfH + 1;
               this.shelfX = 1;
               this.shelfH = 0;
            }

            if (this.shelfY + var2 + 1 > 1024) {
               return false;
            } else {
               var3[0] = this.shelfX;
               var3[1] = this.shelfY;
               this.shelfX += var1 + 1;
               this.shelfH = Math.max(this.shelfH, var2);
               return true;
            }
         } else {
            return false;
         }
      }
   }

   public record PageData(
      TextureSetup page, float u0, float v0, float u1, float v1, int width, int height, int left, int top
   ) {
      static final FontHelper.PageData EMPTY = new FontHelper.PageData(null, 0.0F, 0.0F, 0.0F, 0.0F, 0, 0, 0, 0);

      public boolean empty() {
         return this.page == null;
      }
   }
}
