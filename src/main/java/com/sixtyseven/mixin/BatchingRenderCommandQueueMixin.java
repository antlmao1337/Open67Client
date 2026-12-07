package com.sixtyseven.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.sixtyseven.render.shader.glint.GlintHelper;
import com.sixtyseven.render.shader.glint.GlintSampler;
import java.util.List;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.BatchingRenderCommandQueue;
import net.minecraft.client.render.command.ModelCommandRenderer.CrumblingOverlayCommand;
import net.minecraft.client.render.item.ItemRenderState.Glint;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BatchingRenderCommandQueue.class)
public abstract class BatchingRenderCommandQueueMixin {
   @WrapMethod(method = "submitItem")
   private void sixtyseven$item(
      MatrixStack var1,
      ItemDisplayContext var2,
      int var3,
      int var4,
      int var5,
      int[] var6,
      List<BakedQuad> var7,
      RenderLayer var8,
      Glint var9,
      Operation<Void> var10
   ) {
      if (GlintHelper.active()) {
         var8 = GlintSampler.m$3(var8, true);
         if (GlintSampler.m$0(var8)) {
            var9 = Glint.NONE;
         }
      }

      var10.call(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   @WrapMethod(method = "submitModel")
   private <S> void sixtyseven$model(
      Model<? super S> var1,
      S var2,
      MatrixStack var3,
      RenderLayer var4,
      int var5,
      int var6,
      int var7,
      Sprite var8,
      int var9,
      CrumblingOverlayCommand var10,
      Operation<Void> var11
   ) {
      if (GlintHelper.active()) {
         if (GlintSampler.m$2(var4)) {
            return;
         }

         var4 = GlintSampler.m$3(var4, false, var8);
      }

      var11.call(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   @WrapMethod(method = "submitModelPart")
   private void sixtyseven$part(
      ModelPart var1,
      MatrixStack var2,
      RenderLayer var3,
      int var4,
      int var5,
      Sprite var6,
      boolean var7,
      boolean var8,
      int var9,
      CrumblingOverlayCommand var10,
      int var11,
      Operation<Void> var12
   ) {
      if (GlintHelper.active()) {
         if (GlintSampler.m$2(var3)) {
            return;
         }

         var3 = GlintSampler.m$3(var3, false, var6);
         if (GlintSampler.m$0(var3)) {
            var8 = false;
         }
      }

      var12.call(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }
}
