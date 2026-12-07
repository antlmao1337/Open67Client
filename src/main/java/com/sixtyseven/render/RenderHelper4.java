package com.sixtyseven.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.jspecify.annotations.Nullable;

final class RenderHelper4 implements SimpleGuiElementRenderState {
   private final RenderPipeline q;
   private final TextureSetup b;
   private final @Nullable ScreenRect n;
   private final @Nullable ScreenRect K;
   private final boolean h;
   private final float[] l;
   private final int[] O;
   private final int @Nullable [] a;
   private final int B;
   private final int X;
   private final int r;
   private final float k;
   private final float F;

   RenderHelper4(
      RenderPipeline var1,
      TextureSetup var2,
      @Nullable ScreenRect var3,
      boolean var4,
      float[] var5,
      int[] var6,
      int @Nullable [] var7,
      int var8,
      int var9,
      int var10,
      float var11,
      float var12
   ) {
      this.q = var1;
      this.b = var2;
      this.n = var3;
      this.h = var4;
      this.l = var5;
      this.O = var6;
      this.a = var7;
      this.B = var8;
      this.X = var9;
      this.r = var10;
      this.k = var11;
      this.F = var12;
      float var14 = Float.MAX_VALUE;
      float var15 = Float.MAX_VALUE;
      float var16 = -Float.MAX_VALUE;
      float var17 = -Float.MAX_VALUE;
      int var18 = 0;

      while (var18 < var8) {
         float var19 = var5[var18 * 4];
         float var20 = var5[var18 * 4 + 1];
         var14 = Math.min(var14, var19);
         var15 = Math.min(var15, var20);
         var16 = Math.max(var16, var19);
         var17 = Math.max(var17, var20);
         var18++;
         if (false) {
            break;
         }
      }

      var18 = (int)Math.floor(var14);
      int var24 = (int)Math.floor(var15);
      int var25 = (int)Math.ceil(var16);
      int var21 = (int)Math.ceil(var17);
      ScreenRect var22 = new ScreenRect(var18, var24, Math.max(1, var25 - var18), Math.max(1, var21 - var24));
      this.K = var3 != null ? var3.intersection(var22) : var22;
   }

   boolean visible() {
      return this.K != null && this.B > 0;
   }

   @Override
   public void setupVertices(VertexConsumer vertices) {
      for (int var3 = 0; var3 < this.B; var3++) {
         int var4 = var3 * 4;
         vertices.vertex(this.l[var4], this.l[var4 + 1], this.F)
            .color(this.O[var3])
            .texture(this.l[var4 + 2], this.l[var4 + 3]);
         if (this.h) {
            int var5 = this.a != null ? this.a[var3] : this.X;
            vertices.overlay((short)var5, (short)(var5 >> 16))
               .light((short)this.r, (short)(this.r >> 16))
               .lineWidth(this.k);
         }
      }
   }

   @Override
   public RenderPipeline pipeline() {
      return this.q;
   }

   @Override
   public TextureSetup textureSetup() {
      return this.b;
   }

   @Override
   public @Nullable ScreenRect scissorArea() {
      return this.n;
   }

   @Override
   public @Nullable ScreenRect bounds() {
      return this.K;
   }
}
