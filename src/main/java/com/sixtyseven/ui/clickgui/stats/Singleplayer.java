package com.sixtyseven.ui.clickgui.stats;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.config.ConfigHelper;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.components.ComponentsHelper7;
import java.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public final class Singleplayer {
   public static final int CARD = 134217727;
   public static final int CARD_LINE = 251658239;
   public static final int DIVIDER = 234881023;
   public static final float RADIUS = 12.0F;
   public static final float PAD = 18.0F;
   public static final float GAP = 12.0F;
   private static final int[] X = new int[]{-9787946, -8864614, -2450582, -6188073, -1461404, -7553819, -2854798};
   private static final Map<String, Identifier> b = new HashMap<>();
   private static final Map<String, Boolean> k = new HashMap<>();

   private Singleplayer() {
   }

   public static void m$0(RenderHelper2 var0, float var1, float var2, float var3, float var4) {
      var0.m$p(var1, var2, var3, var4, 12.0F, 134217727);
      var0.m$12(var1, var2, var3, var4, 12.0F, 1.0F, 251658239);
   }

   public static float m$6(RenderHelper2 var0, String var1, float var2, float var3) {
      return ComponentsHelper7.m$9(
         var0, InterRegular.BOLD, var1.toUpperCase(Locale.ROOT), var2, var3, 9.8F, 0.09F, -9344641
      );
   }

   public static float m$7(RenderHelper2 var0, String var1, float var2, float var3) {
      String var4 = var1.toUpperCase(Locale.ROOT);
      float var5 = ComponentsHelper7.m$a(var0, InterRegular.SEMIBOLD, var4, 9.8F, 0.04F);
      ComponentsHelper7.m$9(var0, InterRegular.SEMIBOLD, var4, var2 - var5, var3, 9.8F, 0.04F, -11646887);
      return var5;
   }

   public static float m$3(RenderHelper2 var0, float var1, float var2, @Nullable Integer var3) {
      float var4 = 20.0F;
      if (var3 != null && var3 != 0) {
         boolean var9 = var3 > 0;
         int var10 = var9 ? -11870592 : -219739;
         String var7 = Math.abs(var3) + "%";
         float var8 = 17.0F + var0.width(InterRegular.SEMIBOLD, var7, 10.5F, true) + 6.0F;
         var0.m$p(var1, var2 - var4 / 2.0F, var8, var4, 6.0F, RenderHelper.m$e(var9 ? -11870592 : -495247, 0.1F));
         var0.icon(var9 ? '\ue04a' : '\ue042', var1 + 4.0F + 5.5F, var2, 11.0F, var10);
         var0.m$15(InterRegular.SEMIBOLD, var7, var1 + 17.0F, var2, 10.5F, var10, true);
         return var8;
      } else {
         String var5 = var3 == null ? "—" : "0%";
         float var6 = var0.width(InterRegular.SEMIBOLD, var5, 10.5F) + 14.0F;
         var0.m$p(var1, var2 - var4 / 2.0F, var6, var4, 6.0F, 234881023);
         var0.m$14(InterRegular.SEMIBOLD, var5, var1 + var6 / 2.0F, var2, 10.5F, -9344641);
         return var6;
      }
   }

   public static @Nullable Integer m$1(double var0, double var2) {
      return var2 <= 1.0E-4 ? null : (int)Math.round((var0 - var2) / var2 * 100.0);
   }

   public static String duration(double var0) {
      long var2 = Math.round(var0 / 60.0);
      return var2 >= 60L ? var2 / 60L + "h " + String.format(Locale.ROOT, "%02d", var2 % 60L) + "m" : var2 + "m";
   }

   public static String m$5(double var0) {
      double var2 = var0 / 3600.0;
      return var2 >= 100.0 ? String.format(Locale.ROOT, "%.0f h", var2) : String.format(Locale.ROOT, "%.1f h", var2);
   }

   public static String m$8(long var0) {
      return String.format(Locale.ROOT, "%,d", var0);
   }

   public static String m$4(double var0) {
      return var0 >= 1000.0
         ? String.format(Locale.ROOT, "%.1f km", var0 / 1000.0)
         : String.format(Locale.ROOT, "%.0f m", var0);
   }

   public static int m$9(ConfigHelper.NestedLA var0) {
      return X[Math.floorMod(var0.name.toLowerCase(Locale.ROOT).hashCode(), X.length)];
   }

   public static void m$a(
      RenderHelper2 var0, String var1, ConfigHelper.@Nullable NestedLA var2, float var3, float var4, float var5
   ) {
      float var7 = var5 * 0.27F;
      TextureSetup var8 = var2 == null ? null : k(var0, var1, var2);
      if (var8 != null) {
         var0.m$p(var3, var4, var5, var5, var7, -15724526);
         var0.image(var8, var3, var4, var5, var5, var7, 0.0F, 0.0F, 1.0F, 1.0F, -1);
         var0.m$12(var3, var4, var5, var5, var7, 1.0F, 536870911);
      } else {
         int var9 = var2 == null ? -11646887 : m$9(var2);
         var0.m$y(var3, var4 + 3.0F, var5, var5, var7, 5.0F, RenderHelper.m$e(var9, 0.28F));
         var0.m$q(
            var3,
            var4,
            var5,
            var5,
            var7,
            RenderHelper.m$b(var9, 0.12F),
            var9,
            RenderHelper.m$b(var9, -0.32F),
            RenderHelper.m$b(var9, -0.1F)
         );
         var0.m$12(var3, var4, var5, var5, var7, 1.0F, 788529151);
         String var10 = var2 != null && !var2.name.isEmpty() ? var2.name : "?";
         String var11 = var2 != null && var2.address.equals("Singleplayer")
            ? ""
            : var10.substring(0, var10.offsetByCodePoints(0, 1)).toUpperCase(Locale.ROOT);
         if (var11.isEmpty()) {
            var0.icon(57576, var3 + var5 / 2.0F, var4 + var5 / 2.0F, var5 * 0.48F, -1);
         } else {
            var0.m$14(InterRegular.BOLD, var11, var3 + var5 / 2.0F, var4 + var5 / 2.0F, var5 * 0.46F, -1);
         }
      }
   }

   private static @Nullable TextureSetup k(RenderHelper2 var0, String var1, ConfigHelper.NestedLA var2) {
      if (var2.icon != null && !k.containsKey(var1)) {
         Identifier var3 = b.get(var1);
         if (var3 == null) {
            try {
               byte[] var4 = Base64.getDecoder().decode(var2.icon);
               NativeImage var5 = NativeImage.read(var4);
               var3 = SixtysevenHelper.id("place/" + Integer.toHexString(var1.hashCode()));
               MinecraftClient.getInstance()
                  .getTextureManager()
                  .registerTexture(var3, new NativeImageBackedTexture(() -> "67client server icon", var5));
               b.put(var1, var3);
            } catch (Exception var6) {
               k.put(var1, true);
               return null;
            }
         }

         return var0.m$18(var3, true);
      } else {
         return null;
      }
   }

   public static void m$2(RenderHelper2 var0, float var1, float var2, float var3, int var4) {
      float var6 = var1;

      while (var6 < var2) {
         var0.m$p(var6, var3 - 0.5F, Math.min(3.0F, var2 - var6), 1.0F, 0.0F, var4);
         var6 += 7.0F;
         if (false) {
            break;
         }
      }
   }
}
