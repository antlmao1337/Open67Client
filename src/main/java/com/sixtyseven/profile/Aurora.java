package com.sixtyseven.profile;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.ui.UiHelper2;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public final class Aurora {
   public static final List<Aurora.DataLA> PRESETS = List.of(
      new Aurora.DataLA("accent", "67", null),
      new Aurora.DataLA("aurora", "Aurora", new int[]{-8864614, -9787946, -6188073}),
      new Aurora.DataLA("sunset", "Sunset", new int[]{-2450582, -2719838, -1461404}),
      new Aurora.DataLA("ocean", "Ocean", new int[]{-11366978, -7553819, -8864614}),
      new Aurora.DataLA("dusk", "Dusk", new int[]{-7701568, -2719838, -10854754}),
      new Aurora.DataLA("forest", "Forest", new int[]{-10508925, -5847170, -12686505}),
      new Aurora.DataLA("mono", "Mono", new int[]{-1579030, -7631987, -10921637})
   );
   private static final int a = 236;
   private static final int q = 32;
   private static final int B = -15724527;
   private static final float[][] k = new float[][]{
      {0.13F, 0.0F, 0.23F, 1.05F, 0.6F, 0.07F, 0.12F, 17.0F},
      {0.54F, 0.4F, 0.2F, 0.95F, 0.46F, -0.09F, 0.08F, 21.0F},
      {0.89F, 0.65F, 0.25F, 1.05F, 0.52F, -0.06F, -0.1F, 24.0F}
   };
   private final Identifier O = SixtysevenHelper.id("banner/" + Integer.toHexString(System.identityHashCode(this)));
   private @Nullable NativeImageBackedTexture X;
   private float r;
   private float b = 1.0F;
   private int l;

   public static Aurora.DataLA m$1(String var0) {
      for (Aurora.DataLA var3 : PRESETS) {
         if (var3.id().equals(var0)) {
            return var3;
         }
      }

      return PRESETS.get(0);
   }

   public static int[] m$0(Aurora.DataLA var0) {
      return var0.colors() != null
         ? var0.colors()
         : new int[]{UiHelper2.accent(), UiHelper2.m$1(), UiHelper2.EnumLA.LAVENDER.lo};
   }

   public TextureSetup m$2(RenderHelper2 var1, Aurora.DataLA var2) {
      this.r = this.r + var1.dt;
      this.b = this.b + var1.dt;
      int[] var3 = m$0(var2);
      int var4 = var3[0] * 31 + var3[1] * 17 + var3[2];
      if (this.X == null) {
         this.X = new NativeImageBackedTexture(() -> "67client banner", 236, 32, false);
         MinecraftClient.getInstance().getTextureManager().registerTexture(this.O, this.X);
         this.b = 1.0F;
      }

      if (this.b >= 0.05F || var4 != this.l) {
         this.b = 0.0F;
         this.l = var4;
         this.k(var3, this.r);
         this.X.upload();
      }

      return var1.m$18(this.O, true);
   }

   private void k(int[] var1, float var2) {
      NativeImage var4 = this.X.getImage();
      if (var4 != null) {
         float[][] var5 = new float[3][];
         int var6 = 0;

         while (var6 < 3) {
            float[] var7 = k[var6];
            float var8 = (float)(0.5 - 0.5 * Math.cos((Math.PI * 2) * var2 / (var7[7] * 2.0F)));
            float var9 = 1.0F + (var6 == 1 ? -0.06F : 0.07F) * var8;
            var5[var6] = new float[]{
               var7[0] + var7[5] * var8, var7[1] + var7[6] * var8, var7[2] * var9, var7[3] * var9, var7[4]
            };
            var6++;
            if (false) {
               break;
            }
         }

         var6 = 67;

         for (int var22 = 0; var22 < 32; var22++) {
            float var23 = (var22 + 0.5F) / 32.0F;
            int var24 = 0;

            while (var24 < 236) {
               float var10 = (var24 + 0.5F) / 236.0F;
               float var11 = RenderHelper.m$9(-15724527);
               float var12 = RenderHelper.m$5(-15724527);
               float var13 = RenderHelper.m$2(-15724527);
               int var14 = 0;

               while (var14 < 3) {
                  float[] var15 = var5[var14];
                  float var16 = (var10 - var15[0]) / var15[2];
                  float var17 = (var23 - var15[1]) / var15[3];
                  float var18 = var16 * var16 + var17 * var17;
                  float var19 = (float)Math.exp(-2.2F * var18) * var15[4];
                  int var20 = var1[var14];
                  var11 += (RenderHelper.m$9(var20) - var11) * var19;
                  var12 += (RenderHelper.m$5(var20) - var12) * var19;
                  var13 += (RenderHelper.m$2(var20) - var13) * var19;
                  var14++;
                  if (false) {
                     break;
                  }
               }

               float var31 = var23 < 0.45F ? 0.05F * (1.0F - var23 / 0.45F) : 0.0F;
               float var32 = var23 > 0.45F ? 0.5F * (var23 - 0.45F) / 0.55F : 0.0F;
               var11 += (255.0F - var11) * var31;
               var12 += (255.0F - var12) * var31;
               var13 += (255.0F - var13) * var31;
               var11 += (10.0F - var11) * var32;
               var12 += (8.0F - var12) * var32;
               var13 += (14.0F - var13) * var32;
               var6 = var6 * 1103515245 + 12345;
               float var33 = (var6 >>> 16 & 0xFF) / 255.0F - 0.5F;
               var4.setColorArgb(
                  var24,
                  var22,
                  RenderHelper.m$1(255, Math.round(var11 + var33), Math.round(var12 + var33), Math.round(var13 + var33))
               );
               var24++;
               if (false) {
                  break;
               }
            }
         }
      }
   }

   public void close() {
      if (this.X != null) {
         MinecraftClient.getInstance().getTextureManager().destroyTexture(this.O);
         this.X = null;
      }
   }

   public record DataLA(String id, String name, int @Nullable [] colors) {
   }
}
