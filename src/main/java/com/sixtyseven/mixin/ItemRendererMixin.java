package com.sixtyseven.mixin;

import com.sixtyseven.render.shader.glint.GlintHelper3;
import com.sixtyseven.render.shader.glint.GlintSampler;
import java.util.List;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.item.ItemRenderState.Glint;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.util.math.ColorHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {
   @Inject(method = "renderItem", at = @At("HEAD"), cancellable = true)
   private static void h0(
      ItemDisplayContext var0,
      MatrixStack var1,
      VertexConsumerProvider var2,
      int var3,
      int var4,
      int[] var5,
      List<BakedQuad> var6,
      RenderLayer var7,
      Glint var8,
      CallbackInfo var9
   ) {
      if (GlintSampler.m$1(var7)) {
         VertexConsumer var10 = var2.getBuffer(var7);

         for (BakedQuad var12 : var6) {
            int var13 = var12.hasTint() && var12.tintIndex() >= 0 && var12.tintIndex() < var5.length
               ? var5[var12.tintIndex()]
               : -1;
            new GlintHelper3(var10, var12.sprite())
               .quad(
                  var1.peek(),
                  var12,
                  ColorHelper.getRed(var13) / 255.0F,
                  ColorHelper.getGreen(var13) / 255.0F,
                  ColorHelper.getBlue(var13) / 255.0F,
                  ColorHelper.getAlpha(var13) / 255.0F,
                  var3,
                  var4
               );
         }

         var9.cancel();
      }
   }
}
