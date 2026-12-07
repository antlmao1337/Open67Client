package com.sixtyseven.render;

public final class RenderHelper {
   private RenderHelper() {
   }

   public static int m$1(int var0, int var1, int var2, int var3) {
      return k_int(var0) << 24 | k_int(var1) << 16 | k_int(var2) << 8 | k_int(var3);
   }

   public static int m$a(int var0) {
      return 0xFF000000 | var0;
   }

   public static int m$0(int var0) {
      return var0 >>> 24;
   }

   public static int m$9(int var0) {
      return var0 >> 16 & 0xFF;
   }

   public static int m$5(int var0) {
      return var0 >> 8 & 0xFF;
   }

   public static int m$2(int var0) {
      return var0 & 0xFF;
   }

   public static int m$e(int var0, float var1) {
      return k_int(Math.round(var1 * 255.0F)) << 24 | var0 & 16777215;
   }

   public static int m$3(int var0, float var1) {
      return var1 >= 1.0F ? var0 : k_int(Math.round((var0 >>> 24) * Math.max(0.0F, var1))) << 24 | var0 & 16777215;
   }

   public static int m$6(int var0, int var1, float var2) {
      if (var2 <= 0.0F) {
         return var0;
      } else if (var2 >= 1.0F) {
         return var1;
      } else {
         int var3 = Math.round(m$0(var0) + (m$0(var1) - m$0(var0)) * var2);
         int var4 = Math.round(m$9(var0) + (m$9(var1) - m$9(var0)) * var2);
         int var5 = Math.round(m$5(var0) + (m$5(var1) - m$5(var0)) * var2);
         int var6 = Math.round(m$2(var0) + (m$2(var1) - m$2(var0)) * var2);
         return m$1(var3, var4, var5, var6);
      }
   }

   public static int m$b(int var0, float var1) {
      return var1 >= 0.0F ? m$6(var0, var0 & 0xFF000000 | 16777215, var1) : m$6(var0, var0 & 0xFF000000, -var1);
   }

   public static int m$4(float var0, float var1, float var2, int var3) {
      var0 = (var0 % 360.0F + 360.0F) % 360.0F;
      float var5 = var2 * var1;
      boolean var4 = false;
      float var6 = var5 * (1.0F - Math.abs(var0 / 60.0F % 2.0F - 1.0F));
      float var7 = var2 - var5;
      if (var0 < 60.0F) {
         float var10 = 0.0F;
         if (!var4) {
            return m$1(
               var3,
               Math.round((var5 + var7) * 255.0F),
               Math.round((var6 + var7) * 255.0F),
               Math.round((var10 + var7) * 255.0F)
            );
         }
      }

      if (var0 < 120.0F) {
         float var14 = 0.0F;
         if (!var4) {
            return m$1(
               var3,
               Math.round((var6 + var7) * 255.0F),
               Math.round((var5 + var7) * 255.0F),
               Math.round((var14 + var7) * 255.0F)
            );
         }
      }

      if (var0 < 180.0F) {
         float var8 = 0.0F;
         if (!var4) {
            return m$1(
               var3,
               Math.round((var8 + var7) * 255.0F),
               Math.round((var5 + var7) * 255.0F),
               Math.round((var6 + var7) * 255.0F)
            );
         }
      }

      if (var0 < 240.0F) {
         float var12 = 0.0F;
         if (!var4) {
            return m$1(
               var3,
               Math.round((var12 + var7) * 255.0F),
               Math.round((var6 + var7) * 255.0F),
               Math.round((var5 + var7) * 255.0F)
            );
         }
      }

      if (var0 < 300.0F) {
         float var9 = 0.0F;
         if (!var4) {
            return m$1(
               var3,
               Math.round((var6 + var7) * 255.0F),
               Math.round((var9 + var7) * 255.0F),
               Math.round((var5 + var7) * 255.0F)
            );
         }
      }

      float var13 = 0.0F;
      return m$1(
         var3,
         Math.round((var5 + var7) * 255.0F),
         Math.round((var13 + var7) * 255.0F),
         Math.round((var6 + var7) * 255.0F)
      );
   }

   public static float[] m$d(int var0) {
      float var2 = m$9(var0) / 255.0F;
      float var3 = m$5(var0) / 255.0F;
      float var4 = m$2(var0) / 255.0F;
      float var5 = Math.max(var2, Math.max(var3, var4));
      float var6 = Math.min(var2, Math.min(var3, var4));
      float var7 = var5 - var6;
      float var8 = 0.0F;
      if (var7 > 0.0F) {
         if (var5 == var2) {
            var8 = 60.0F * ((var3 - var4) / var7 % 6.0F);
         } else if (var5 == var3) {
            var8 = 60.0F * ((var4 - var2) / var7 + 2.0F);
         } else {
            var8 = 60.0F * ((var2 - var3) / var7 + 4.0F);
         }
      }

      if (var8 < 0.0F) {
         var8 += 360.0F;
      }

      return new float[]{var8, var5 == 0.0F ? 0.0F : var7 / var5, var5};
   }

   public static String m$c(int var0, boolean var1) {
      String var2 = String.format("%06X", var0 & 16777215);
      return var1 ? var2 + String.format("%02X", m$0(var0)) : var2;
   }

   public static Integer m$8(String var0) {
      String var1 = var0.trim();
      if (var1.startsWith("#")) {
         var1 = var1.substring(1);
      }

      try {
         if (var1.length() == 6) {
            return 0xFF000000 | Integer.parseInt(var1, 16);
         }

         if (var1.length() == 8) {
            long var2 = Long.parseLong(var1, 16);
            return (int)((var2 & 255L) << 24 | var2 >> 8);
         }
      } catch (NumberFormatException var4) {
      }

      return null;
   }

   public static float m$7(int var0) {
      return 0.2126F * k(m$9(var0)) + 0.7152F * k(m$5(var0)) + 0.0722F * k(m$2(var0));
   }

   private static float k(int var0) {
      float var1 = var0 / 255.0F;
      return var1 <= 0.04045F ? var1 / 12.92F : (float)Math.pow((var1 + 0.055F) / 1.055F, 2.4F);
   }

   private static int k_int(int var0) {
      return Math.max(0, Math.min(255, var0));
   }
}
