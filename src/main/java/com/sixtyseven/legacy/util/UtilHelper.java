package com.sixtyseven.legacy.util;

public final class UtilHelper {
   private UtilHelper() {
   }

   public static int m$1(int var0, int var1, int var2, int var3) {
      return (var0 & 0xFF) << 24 | (var1 & 0xFF) << 16 | (var2 & 0xFF) << 8 | var3 & 0xFF;
   }

   public static int m$a(int var0, int var1, int var2) {
      return m$1(255, var0, var1, var2);
   }

   public static int m$0(int var0) {
      return var0 >>> 24 & 0xFF;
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

   public static int m$d(int var0, int var1) {
      return var0 & 16777215 | (var1 & 0xFF) << 24;
   }

   public static int m$d(int var0, float var1) {
      return m$d(var0, (int)(Math.clamp(var1, 0.0F, 1.0F) * 255.0F + 0.5F));
   }

   public static float[] m$b(int var0) {
      float var3 = m$9(var0) / 255.0F;
      float var4 = m$5(var0) / 255.0F;
      float var5 = m$2(var0) / 255.0F;
      float var6 = Math.max(var3, Math.max(var4, var5));
      float var7 = Math.min(var3, Math.min(var4, var5));
      float var8 = var6 - var7;
      float var9;
      if (var8 == 0.0F) {
         var9 = 0.0F;
      } else if (var6 == var3) {
         var9 = 60.0F * ((var4 - var5) / var8 % 6.0F);
      } else if (var6 == var4) {
         var9 = 60.0F * ((var5 - var3) / var8 + 2.0F);
      } else {
         var9 = 60.0F * ((var3 - var4) / var8 + 4.0F);
      }

      if (var9 < 0.0F) {
         var9 += 360.0F;
      }

      return new float[]{var9, var6 == 0.0F ? 0.0F : var8 / var6, var6};
   }

   public static int m$6(float var0, float var1, float var2) {
      var0 = (var0 % 360.0F + 360.0F) % 360.0F;
      float var4 = var2 * var1;
      boolean var3 = false;
      float var5 = var4 * (1.0F - Math.abs(var0 / 60.0F % 2.0F - 1.0F));
      float var6 = var2 - var4;
      if (var0 < 60.0F) {
         float var9 = 0.0F;
         if (!var3) {
            return m$a(
               Math.round((var4 + var6) * 255.0F),
               Math.round((var5 + var6) * 255.0F),
               Math.round((var9 + var6) * 255.0F)
            );
         }
      }

      if (var0 < 120.0F) {
         float var13 = 0.0F;
         if (!var3) {
            return m$a(
               Math.round((var5 + var6) * 255.0F),
               Math.round((var4 + var6) * 255.0F),
               Math.round((var13 + var6) * 255.0F)
            );
         }
      }

      if (var0 < 180.0F) {
         float var7 = 0.0F;
         if (!var3) {
            return m$a(
               Math.round((var7 + var6) * 255.0F),
               Math.round((var4 + var6) * 255.0F),
               Math.round((var5 + var6) * 255.0F)
            );
         }
      }

      if (var0 < 240.0F) {
         float var11 = 0.0F;
         if (!var3) {
            return m$a(
               Math.round((var11 + var6) * 255.0F),
               Math.round((var5 + var6) * 255.0F),
               Math.round((var4 + var6) * 255.0F)
            );
         }
      }

      if (var0 < 300.0F) {
         float var8 = 0.0F;
         if (!var3) {
            return m$a(
               Math.round((var5 + var6) * 255.0F),
               Math.round((var8 + var6) * 255.0F),
               Math.round((var4 + var6) * 255.0F)
            );
         }
      }

      float var12 = 0.0F;
      return m$a(
         Math.round((var4 + var6) * 255.0F), Math.round((var12 + var6) * 255.0F), Math.round((var5 + var6) * 255.0F)
      );
   }

   public static String m$c(int var0) {
      return String.format("%06X", var0 & 16777215);
   }

   public static int m$4(String var0, int var1) {
      String var2 = var0.startsWith("#") ? var0.substring(1) : var0;
      if (var2.length() != 6) {
         return var1;
      } else {
         try {
            return 0xFF000000 | Integer.parseInt(var2, 16);
         } catch (NumberFormatException var4) {
            return var1;
         }
      }
   }

   public static int m$7(int var0, int var1, float var2) {
      var2 = Math.clamp(var2, 0.0F, 1.0F);
      return m$1(
         (int)(m$0(var0) + (m$0(var1) - m$0(var0)) * var2),
         (int)(m$9(var0) + (m$9(var1) - m$9(var0)) * var2),
         (int)(m$5(var0) + (m$5(var1) - m$5(var0)) * var2),
         (int)(m$2(var0) + (m$2(var1) - m$2(var0)) * var2)
      );
   }

   public static int m$8(int var0, float var1) {
      return m$7(var0, m$d(-1, m$0(var0)), var1);
   }

   public static int m$3(int var0, float var1) {
      return m$7(var0, m$d(-16777216, m$0(var0)), var1);
   }
}
