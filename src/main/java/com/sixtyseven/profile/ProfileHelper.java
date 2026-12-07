package com.sixtyseven.profile;

import com.sixtyseven.module.Keybind;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.texture.NativeImage;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class ProfileHelper {
   public static final int MAX_FILE_BYTES = 41943040;
   private static final int X = 8192;
   private static final long k = 50000000L;

   private ProfileHelper() {
   }

   public static ProfileHelper.WidthData m$6(byte[] var0, int var1) throws IOException {
      return m$4(m$2(m$1(var0), var1), m$5(var0));
   }

   public static ProfileHelper.WidthData m$1(byte[] var0) throws IOException {
      if (var0.length != 0 && var0.length <= 41943040) {
         ByteBuffer var3 = MemoryUtil.memAlloc(var0.length);

         ProfileHelper.WidthData var32;
         try (MemoryStack var4 = MemoryStack.stackPush()) {
            var3.put(var0).flip();
            IntBuffer var5 = var4.mallocInt(1);
            IntBuffer var6 = var4.mallocInt(1);
            IntBuffer var7 = var4.mallocInt(1);
            if (!STBImage.stbi_info_from_memory(var3, var5, var6, var7) || var5.get(0) <= 0 || var6.get(0) <= 0) {
               throw new IOException("not an image we can read");
            }

            if (var5.get(0) > 8192 || var6.get(0) > 8192) {
               throw new IOException("That image is too big (max 8192 px a side)");
            }

            if ((long)var5.get(0) * var6.get(0) > 50000000L) {
               throw new IOException("That image is too big (max 50 megapixels)");
            }

            ByteBuffer var8 = STBImage.stbi_load_from_memory(var3, var5, var6, var7, 4);
            if (var8 == null) {
               throw new IOException(STBImage.stbi_failure_reason());
            }

            try {
               int var9 = var5.get(0);
               int var10 = var6.get(0);
               int[] var11 = new int[var9 * var10];
               int var12 = 0;

               while (var12 < var11.length) {
                  int var13 = var8.get(var12 * 4) & 255;
                  int var14 = var8.get(var12 * 4 + 1) & 255;
                  int var15 = var8.get(var12 * 4 + 2) & 255;
                  int var16 = var8.get(var12 * 4 + 3) & 255;
                  var11[var12] = var16 << 24 | var13 << 16 | var14 << 8 | var15;
                  var12++;
                  if (false) {
                     int var2 = 0;
                     Keybind.r = ++var2;
                     break;
                  }
               }

               var32 = new ProfileHelper.WidthData(var9, var10, var11);
            } finally {
               STBImage.stbi_image_free(var8);
            }
         } finally {
            MemoryUtil.memFree(var3);
         }

         return var32;
      } else {
         throw new IOException("unsupported size");
      }
   }

   static int m$5(byte[] var0) {
      if (var0.length >= 4 && (var0[0] & 255) == 255 && (var0[1] & 255) == 216) {
         int var2 = 2;

         while (var2 + 4 <= var0.length) {
            if ((var0[var2] & 255) != 255) {
               return 1;
            }

            int var3 = var0[var2 + 1] & 255;
            if (var3 != 255) {
               if (var3 == 218 || var3 == 217) {
                  return 1;
               }

               int var4 = (var0[var2 + 2] & 255) << 8 | var0[var2 + 3] & 255;
               if (var4 < 2) {
                  return 1;
               }

               if (var3 == 225
                  && var4 >= 16
                  && var2 + 10 <= var0.length
                  && var0[var2 + 4] == 69
                  && var0[var2 + 5] == 120
                  && var0[var2 + 6] == 105
                  && var0[var2 + 7] == 102
                  && var0[var2 + 8] == 0
                  && var0[var2 + 9] == 0) {
                  return k(var0, var2 + 10, Math.min(var0.length, var2 + 2 + var4));
               }

               var2 += 2 + var4;
            } else {
               var2++;
            }
         }

         return 1;
      } else {
         return 1;
      }
   }

   private static int k(byte[] var0, int var1, int var2) {
      if (var1 + 8 > var2) {
         return 1;
      } else {
         boolean var4;
         if (var0[var1] == 73 && var0[var1 + 1] == 73) {
            var4 = true;
         } else {
            if (var0[var1] != 77 || var0[var1 + 1] != 77) {
               return 1;
            }

            var4 = false;
         }

         if (k(var0, var1 + 2, var4) != 42) {
            return 1;
         } else {
            long var5 = k_long(var0, var1 + 4, var4);
            if (var5 >= 8L && var1 + var5 + 2L <= var2) {
               int var7 = (int)(var1 + var5);
               int var8 = k(var0, var7, var4);
               var7 += 2;
               int var9 = 0;

               while (var9 < var8 && var7 + 12 <= var2) {
                  if (k(var0, var7, var4) == 274) {
                     int var10 = k(var0, var7 + 2, var4);
                     int var11 = var10 == 3
                        ? k(var0, var7 + 8, var4)
                        : (var10 == 4 ? (int)k_long(var0, var7 + 8, var4) : 1);
                     return var11 >= 1 && var11 <= 8 ? var11 : 1;
                  }

                  var9++;
                  var7 += 12;
                  if (false) {
                     break;
                  }
               }

               return 1;
            } else {
               return 1;
            }
         }
      }
   }

   private static int k(byte[] var0, int var1, boolean var2) {
      int var3 = var0[var1] & 255;
      int var4 = var0[var1 + 1] & 255;
      return var2 ? var3 | var4 << 8 : var3 << 8 | var4;
   }

   private static long k_long(byte[] var0, int var1, boolean var2) {
      long var3 = k(var0, var2 ? var1 : var1 + 2, var2);
      long var5 = k(var0, var2 ? var1 + 2 : var1, var2);
      return var5 << 16 | var3;
   }

   static ProfileHelper.WidthData m$4(ProfileHelper.WidthData var0, int var1) {
      if (var1 > 1 && var1 <= 8) {
         int var3 = var0.width();
         int var4 = var0.height();
         boolean var5 = var1 >= 5;
         int var6 = var5 ? var4 : var3;
         int var7 = var5 ? var3 : var4;
         int[] var8 = var0.argb();
         int[] var9 = new int[var6 * var7];

         for (int var10 = 0; var10 < var7; var10++) {
            int var11 = 0;

            while (var11 < var6) {
               int var12 = var11;
               int var13 = var10;
               switch (var1) {
                  case 2:
                     var12 = var3 - 1 - var11;
                     break;
                  case 3:
                     var12 = var3 - 1 - var11;
                     var13 = var4 - 1 - var10;
                     break;
                  case 4:
                     var13 = var4 - 1 - var10;
                     break;
                  case 5:
                     var12 = var10;
                     var13 = var11;
                     break;
                  case 6:
                     var12 = var10;
                     var13 = var4 - 1 - var11;
                     break;
                  case 7:
                     var12 = var3 - 1 - var10;
                     var13 = var4 - 1 - var11;
                     break;
                  default:
                     var12 = var3 - 1 - var10;
                     var13 = var11;
               }

               var9[var10 * var6 + var11] = var8[var13 * var3 + var12];
               var11++;
               if (false) {
                  break;
               }
            }
         }

         return new ProfileHelper.WidthData(var6, var7, var9);
      } else {
         return var0;
      }
   }

   public static ProfileHelper.WidthData m$2(ProfileHelper.WidthData var0, int var1) {
      int var2 = Math.max(var0.width(), var0.height());
      if (var2 <= var1) {
         return var0;
      } else {
         double var3 = (double)var1 / var2;
         return m$0(
            var0,
            0.0,
            0.0,
            var0.width(),
            var0.height(),
            Math.max(1, (int)Math.round(var0.width() * var3)),
            Math.max(1, (int)Math.round(var0.height() * var3))
         );
      }
   }

   public static ProfileHelper.WidthData m$0(
      ProfileHelper.WidthData var0, double var1, double var3, double var5, double var7, int var9, int var10
   ) {
      int[] var12 = new int[var9 * var10];
      double var13 = var5 / var9;
      boolean var11 = false;
      double var15 = var7 / var10;
      int var17 = 0;

      while (var17 < var10) {
         int var18 = 0;

         while (true) {
            if (var18 < var9) {
               double var19 = var1 + var18 * var13;
               if (var11) {
                  break;
               }

               double var21 = var3 + var17 * var15;
               var12[var17 * var9 + var18] = !(var13 >= 1.0) && !(var15 >= 1.0)
                  ? k(var0, var19 + var13 / 2.0 - 0.5, var21 + var15 / 2.0 - 0.5)
                  : k(var0, var19, var21, var19 + var13, var21 + var15);
               var18++;
               if (!var11) {
                  continue;
               }
            }

            var17++;
            break;
         }

         if (var11) {
            break;
         }
      }

      return new ProfileHelper.WidthData(var9, var10, var12);
   }

   private static int k(ProfileHelper.WidthData var0, double var1, double var3, double var5, double var7) {
      int var10 = (int)Math.floor(var1);
      int var11 = (int)Math.floor(var3);
      int var12 = (int)Math.ceil(var5);
      int var13 = (int)Math.ceil(var7);
      double var14 = 0.0;
      double var16 = 0.0;
      double var18 = 0.0;
      double var20 = 0.0;
      double var22 = 0.0;

      for (int var24 = var11; var24 < var13; var24++) {
         double var25 = Math.min((double)(var24 + 1), var7) - Math.max((double)var24, var3);
         if (!(var25 <= 0.0)) {
            int var27 = Math.max(0, Math.min(var0.height() - 1, var24));

            for (int var28 = var10; var28 < var12; var28++) {
               double var29 = Math.min((double)(var28 + 1), var5) - Math.max((double)var28, var1);
               if (!(var29 <= 0.0)) {
                  int var31 = Math.max(0, Math.min(var0.width() - 1, var28));
                  int var32 = var0.argb()[var27 * var0.width() + var31];
                  double var33 = var29 * var25;
                  double var35 = (var32 >>> 24) / 255.0 * var33;
                  var14 += var35;
                  var16 += (var32 >> 16 & 0xFF) * var35;
                  var18 += (var32 >> 8 & 0xFF) * var35;
                  var20 += (var32 & 0xFF) * var35;
                  var22 += var33;
               }
            }
         }
      }

      return !(var22 <= 0.0) && !(var14 <= 0.0) ? k(var14 / var22, var16 / var14, var18 / var14, var20 / var14) : 0;
   }

   private static int k(ProfileHelper.WidthData var0, double var1, double var3) {
      int var6 = (int)Math.floor(var1);
      int var7 = (int)Math.floor(var3);
      double var8 = var1 - var6;
      double var10 = var3 - var7;
      double var12 = 0.0;
      double var14 = 0.0;
      double var16 = 0.0;
      double var18 = 0.0;

      for (int var20 = 0; var20 < 2; var20++) {
         int var21 = 0;

         while (var21 < 2) {
            double var22 = (var21 == 0 ? 1.0 - var8 : var8) * (var20 == 0 ? 1.0 - var10 : var10);
            int var24 = Math.max(0, Math.min(var0.width() - 1, var6 + var21));
            int var25 = Math.max(0, Math.min(var0.height() - 1, var7 + var20));
            int var26 = var0.argb()[var25 * var0.width() + var24];
            double var27 = (var26 >>> 24) / 255.0 * var22;
            var12 += var27;
            var14 += (var26 >> 16 & 0xFF) * var27;
            var16 += (var26 >> 8 & 0xFF) * var27;
            var18 += (var26 & 0xFF) * var27;
            var21++;
            if (false) {
               break;
            }
         }
      }

      return var12 <= 0.0 ? 0 : k(var12, var14 / var12, var16 / var12, var18 / var12);
   }

   private static int k(double var0, double var2, double var4, double var6) {
      int var8 = (int)Math.round(Math.max(0.0, Math.min(1.0, var0)) * 255.0);
      int var9 = (int)Math.round(Math.max(0.0, Math.min(255.0, var2)));
      int var10 = (int)Math.round(Math.max(0.0, Math.min(255.0, var4)));
      int var11 = (int)Math.round(Math.max(0.0, Math.min(255.0, var6)));
      return var8 << 24 | var9 << 16 | var10 << 8 | var11;
   }

   public static NativeImage m$7(ProfileHelper.WidthData var0) {
      NativeImage var2 = new NativeImage(var0.width(), var0.height(), false);

      for (int var3 = 0; var3 < var0.height(); var3++) {
         int var4 = 0;

         while (var4 < var0.width()) {
            var2.setColorArgb(var4, var3, var0.argb()[var3 * var0.width() + var4]);
            var4++;
            if (false) {
               break;
            }
         }
      }

      return var2;
   }

   public static ProfileHelper.WidthData m$3(NativeImage var0) {
      int[] var2 = new int[var0.getWidth() * var0.getHeight()];

      for (int var3 = 0; var3 < var0.getHeight(); var3++) {
         for (int var4 = 0; var4 < var0.getWidth(); var4++) {
            var2[var3 * var0.getWidth() + var4] = var0.getColorArgb(var4, var3);
         }
      }

      return new ProfileHelper.WidthData(var0.getWidth(), var0.getHeight(), var2);
   }

   public record WidthData(int width, int height, int[] argb) {
   }
}
