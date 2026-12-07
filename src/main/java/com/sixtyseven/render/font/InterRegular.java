package com.sixtyseven.render.font;

import java.util.Arrays;
import java.util.Locale;

public final class InterRegular {
   private static final String k = "/assets/sixtyseven/fonts/";
   public static InvalidFont REGULAR;
   public static InvalidFont MEDIUM;
   public static InvalidFont SEMIBOLD;
   public static InvalidFont BOLD;
   public static InvalidFont EXTRABOLD;
   public static InvalidFont ICONS;
   public static final FontHelper ATLAS = new FontHelper();
   private static InterRegular.EnumLA X = InterRegular.EnumLA.INTER;

   private InterRegular() {
   }

   public static void m$1() {
      InvalidFont[] var1 = InterRegular.EnumLA.INTER.X;
      var1[0] = InvalidFont.m$5("Inter Regular", "/assets/sixtyseven/fonts/Inter-Regular.ttf");
      var1[1] = InvalidFont.m$5("Inter Medium", "/assets/sixtyseven/fonts/Inter-Medium.ttf");
      var1[2] = InvalidFont.m$5("Inter SemiBold", "/assets/sixtyseven/fonts/Inter-SemiBold.ttf");
      var1[3] = InvalidFont.m$5("Inter Bold", "/assets/sixtyseven/fonts/Inter-Bold.ttf");
      var1[4] = InvalidFont.m$5("Inter ExtraBold", "/assets/sixtyseven/fonts/Inter-ExtraBold.ttf");
      InterRegular.EnumLA.XUONG
         .k(InvalidFont.m$5("Xuong", "/assets/sixtyseven/fonts/Xuong-Regular.ttf", 0.92F, var1[3]));
      InterRegular.EnumLA.MONOCRAFT
         .k(InvalidFont.m$5("Monocraft", "/assets/sixtyseven/fonts/Monocraft.ttf", 0.9F, var1[1]));
      ICONS = InvalidFont.m$5("Lucide", "/assets/sixtyseven/fonts/lucide.ttf");
      use(InterRegular.EnumLA.INTER);
   }

   public static void use(InterRegular.EnumLA var0) {
      X = var0;
      REGULAR = var0.regular();
      MEDIUM = var0.medium();
      SEMIBOLD = var0.semibold();
      BOLD = var0.bold();
      EXTRABOLD = var0.extrabold();
   }

   public static InterRegular.EnumLA m$0() {
      return X;
   }

   public static enum EnumLA {
      INTER("Inter", "Clean and modern"),
      XUONG("Xuong", "Bold 67client capitals"),
      MONOCRAFT("Monocraft", "Minecraft-style pixels");

      public final String label;
      public final String description;
      private final InvalidFont[] X = new InvalidFont[5];

      private EnumLA(String var3, String var4) {
         this.label = var3;
         this.description = var4;
      }

      public InvalidFont regular() {
         return this.X[0];
      }

      public InvalidFont medium() {
         return this.X[1];
      }

      public InvalidFont semibold() {
         return this.X[2];
      }

      public InvalidFont bold() {
         return this.X[3];
      }

      public InvalidFont extrabold() {
         return this.X[4];
      }

      private void k(InvalidFont var1) {
         Arrays.fill(this.X, var1);
      }

      public static InterRegular.EnumLA of(String var0) {
         try {
            return valueOf(var0.toUpperCase(Locale.ROOT));
         } catch (NullPointerException | IllegalArgumentException var2) {
            return XUONG;
         }
      }
   }
}
