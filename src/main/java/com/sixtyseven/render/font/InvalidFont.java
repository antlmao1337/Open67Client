package com.sixtyseven.render.font;

import it.unimi.dsi.fastutil.ints.Int2FloatOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.font.FreeTypeUtil;
import org.jspecify.annotations.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.freetype.FT_Face;
import org.lwjgl.util.freetype.FreeType;

public final class InvalidFont {
   private static int B;
   public final int id;
   public final String name;
   final ByteBuffer data;
   final STBTTFontinfo info;
   final FT_Face ftFace;
   final float unitsPerEm;
   final float scale;
   public final float ascent;
   public final float descent;
   public final float capHeight;
   public final float xHeight;
   private final @Nullable InvalidFont r;
   private final Int2IntOpenHashMap l = new Int2IntOpenHashMap();
   private final Int2FloatOpenHashMap b = new Int2FloatOpenHashMap();
   private final Long2FloatOpenHashMap a = new Long2FloatOpenHashMap();
   private float k = -1.0F;
   private float X = -1.0F;

   private InvalidFont(String var1, ByteBuffer var2, float var3, @Nullable InvalidFont var4) {
      this.id = B++;
      this.name = var1;
      this.data = var2;
      this.scale = var3;
      this.r = var4;
      this.info = STBTTFontinfo.malloc();
      if (!STBTruetype.stbtt_InitFont(this.info, var2)) {
         throw new IllegalStateException("Invalid font " + var1);
      } else {
         try (MemoryStack var5 = MemoryStack.stackPush()) {
            IntBuffer var6 = var5.mallocInt(1);
            IntBuffer var7 = var5.mallocInt(1);
            IntBuffer var8 = var5.mallocInt(1);
            STBTruetype.stbtt_GetFontVMetrics(this.info, var6, var7, var8);
            float var9 = STBTruetype.stbtt_ScaleForMappingEmToPixels(this.info, 1.0F);
            this.unitsPerEm = 1.0F / var9;
            this.ascent = var6.get(0) * var9 * var3;
            this.descent = -var7.get(0) * var9 * var3;
            this.capHeight = this.k(72, var9, 0.727F) * var3;
            this.xHeight = this.k(120, var9, 0.545F) * var3;
            PointerBuffer var10 = var5.mallocPointer(1);
            synchronized (FreeTypeUtil.LOCK) {
               int var12 = FreeType.FT_New_Memory_Face(FreeTypeUtil.initialize(), var2, 0L, var10);
               if (var12 != 0) {
                  throw new IllegalStateException("FreeType could not open " + var1 + " (" + var12 + ")");
               }
            }

            this.ftFace = FT_Face.create(var10.get(0));
         }

         this.l.defaultReturnValue(-1);
         this.b.defaultReturnValue(Float.NaN);
         this.a.defaultReturnValue(Float.NaN);
      }
   }

   private float k(int var1, float var2, float var3) {
      try (MemoryStack var4 = MemoryStack.stackPush()) {
         IntBuffer var5 = var4.mallocInt(1);
         IntBuffer var6 = var4.mallocInt(1);
         IntBuffer var7 = var4.mallocInt(1);
         IntBuffer var8 = var4.mallocInt(1);
         if (STBTruetype.stbtt_GetCodepointBox(this.info, var1, var5, var6, var7, var8)) {
            return var8.get(0) * var2;
         }
      }

      return var3;
   }

   public static InvalidFont m$5(String var0, String var1) {
      return m$5(var0, var1, 1.0F, null);
   }

   public static InvalidFont m$5(String var0, String var1, float var2, @Nullable InvalidFont var3) {
      try {
         InvalidFont var7;
         try (InputStream var4 = InvalidFont.class.getResourceAsStream(var1)) {
            if (var4 == null) {
               throw new IllegalStateException("Missing font resource " + var1);
            }

            byte[] var5 = var4.readAllBytes();
            ByteBuffer var6 = MemoryUtil.memAlloc(var5.length);
            var6.put(var5).flip();
            var7 = new InvalidFont(var0, var6, var2, var3);
         }

         return var7;
      } catch (IOException var10) {
         throw new IllegalStateException("Could not read font " + var1, var10);
      }
   }

   public boolean m$3(int var1) {
      return this.m$2(var1) != 0;
   }

   int m$2(int var1) {
      int var2 = this.l.get(var1);
      if (var2 < 0) {
         var2 = STBTruetype.stbtt_FindGlyphIndex(this.info, var1);
         this.l.put(var1, var2);
      }

      return var2;
   }

   public InvalidFont m$1(int var1) {
      if (this.r != null && var1 != 32 && !this.m$3(var1)) {
         return this.r.m$3(var1) ? this.r : this;
      } else {
         return this;
      }
   }

   public float m$0(int var1) {
      float var2 = this.b.get(var1);
      if (!Float.isNaN(var2)) {
         return var2;
      } else {
         float var3;
         try (MemoryStack var4 = MemoryStack.stackPush()) {
            IntBuffer var5 = var4.mallocInt(1);
            IntBuffer var6 = var4.mallocInt(1);
            STBTruetype.stbtt_GetCodepointHMetrics(this.info, var1, var5, var6);
            var3 = var5.get(0) / this.unitsPerEm * this.scale;
         }

         this.b.put(var1, var3);
         return var3;
      }
   }

   public float m$4(int var1, int var2) {
      long var3 = (long)var1 << 32 | var2 & 4294967295L;
      float var5 = this.a.get(var3);
      if (!Float.isNaN(var5)) {
         return var5;
      } else {
         float var6 = STBTruetype.stbtt_GetCodepointKernAdvance(this.info, var1, var2) / this.unitsPerEm * this.scale;
         this.a.put(var3, var6);
         return var6;
      }
   }

   public float m$7() {
      if (this.k < 0.0F) {
         float var2 = 0.0F;
         int var3 = 48;

         while (var3 <= 57) {
            var2 = Math.max(var2, this.m$0(var3));
            var3++;
            if (false) {
               break;
            }
         }

         this.k = var2;
      }

      return this.k;
   }

   void m$6(float var1) {
      if (var1 != this.X) {
         FreeType.FT_Set_Char_Size(this.ftFace, 0L, Math.round(var1 * this.scale * 64.0F), 72, 72);
         this.X = var1;
      }
   }
}
