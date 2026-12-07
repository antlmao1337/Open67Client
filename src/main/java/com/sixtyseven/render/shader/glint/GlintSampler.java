package com.sixtyseven.render.shader.glint;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.mixin.RenderLayerMixin;
import com.sixtyseven.mixin.RenderSetupMixin;
import com.sixtyseven.mixin.RenderSetup_TextureSpecMixin;
import com.sixtyseven.module.impl.CustomGlintModule;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.TextureTransform;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.RenderSetup.Builder;
import net.minecraft.client.texture.Sprite;
import org.joml.Matrix4f;

public final class GlintSampler {
   private static final Map<GlintSampler.OriginalData, RenderLayer> X = new HashMap<>();
   private static final Map<GlintSampler.OriginalData2, RenderPipeline> b = new HashMap<>();
   private static final Map<RenderLayer, Boolean> k = new IdentityHashMap<>();

   private GlintSampler() {
   }

   private static TextureTransform k(Sprite var0) {
      return new TextureTransform(
         "sixtyseven:glint_parameters",
         () -> {
            CustomGlintModule var1 = CustomGlintModule.m$25();
            return var1 == null
               ? new Matrix4f()
               : new Matrix4f()
                  .m00(var1.m$6e())
                  .m11(var1.m$67())
                  .m22(var1.glow.m$7() / 100.0F)
                  .m33(var1.scale.m$7() / 100.0F)
                  .m01(var0 == null ? 0.0F : var0.getMinU())
                  .m02(var0 == null ? 0.0F : var0.getMinV())
                  .m10(var0 == null ? 3.0F : 2.0F / (var0.getMaxU() - var0.getMinU()))
                  .m12(var0 == null ? 3.0F : 2.0F / (var0.getMaxV() - var0.getMinV()));
         }
      );
   }

   public static boolean m$1(RenderLayer var0) {
      return Boolean.TRUE.equals(k.get(var0));
   }

   public static boolean m$0(RenderLayer var0) {
      return k.containsKey(var0);
   }

   public static boolean m$2(RenderLayer var0) {
      return var0 == RenderLayers.glint()
         || var0 == RenderLayers.glintTranslucent()
         || var0 == RenderLayers.entityGlint()
         || var0 == RenderLayers.armorEntityGlint();
   }

   public static RenderLayer m$3(RenderLayer var0, boolean var1) {
      return m$3(var0, var1, null);
   }

   public static RenderLayer m$3(RenderLayer var0, boolean var1, Sprite var2) {
      return var0 != null
            && !m$0(var0)
            && var0.getVertexFormat() == VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL
         ? X.computeIfAbsent(
            new GlintSampler.OriginalData(var0, var1, var2), var0x -> k(var0x.original(), var0x.item(), var0x.sprite())
         )
         : var0;
   }

   private static RenderLayer k(RenderLayer var0, boolean var1, Sprite var2) {
      GlintHelper2.m$0();
      RenderSetupMixin var3 = (RenderSetupMixin)(Object)((RenderLayerMixin)var0).sixtyseven$setup();
      RenderPipeline var4 = b.computeIfAbsent(
         new GlintSampler.OriginalData2(var0.getRenderPipeline(), var1), GlintSampler::k
      );
      Builder var5 = RenderSetup.builder(var4)
         .expectedBufferSize(var0.getExpectedBufferSize())
         .layeringTransform(var3.sixtyseven$layering())
         .outputTarget(var3.sixtyseven$output())
         .outlineMode(var3.sixtyseven$outline())
         .textureTransform(k(var2));
      var3.sixtyseven$textures().forEach((var1x, var2x) -> {
         RenderSetup_TextureSpecMixin var3x = (RenderSetup_TextureSpecMixin)var2x;
         var5.texture(var1x, var3x.sixtyseven$location(), var3x.sixtyseven$sampler());
      });
      var5.texture(
         "GlintSampler", GlintHelper2.TEXTURE, () -> RenderSystem.getSamplerCache().getRepeated(FilterMode.LINEAR)
      );
      if (var3.sixtyseven$lightmap()) {
         var5.useLightmap();
      }

      if (var3.sixtyseven$overlay()) {
         var5.useOverlay();
      }

      if (var0.isTranslucent()) {
         var5.translucent();
      }

      if (var0.hasCrumbling()) {
         var5.crumbling();
      }

      RenderLayer var6 = RenderLayer.of("sixtyseven:glint_" + X.size(), var5.build());
      k.put(var6, var1);
      return var6;
   }

   private static RenderPipeline k(GlintSampler.OriginalData2 var0) {
      RenderPipeline var1 = var0.original();
      com.mojang.blaze3d.pipeline.RenderPipeline.Builder var2 = RenderPipeline.builder()
         .withLocation(SixtysevenHelper.id("pipeline/glint_" + b.size()))
         .withVertexShader(SixtysevenHelper.id("core/custom_glint"))
         .withFragmentShader(SixtysevenHelper.id("core/custom_glint"))
         .withVertexFormat(var1.getVertexFormat(), var1.getVertexFormatMode())
         .withDepthTestFunction(var1.getDepthTestFunction())
         .withDepthWrite(var1.isWriteDepth())
         .withColorWrite(var1.isWriteColor(), var1.isWriteAlpha())
         .withCull(var1.isCull())
         .withPolygonMode(var1.getPolygonMode())
         .withColorLogic(var1.getColorLogic())
         .withDepthBias(var1.getDepthBiasScaleFactor(), var1.getDepthBiasConstant());
      var1.getBlendFunction().ifPresentOrElse(var2::withBlend, var2::withoutBlend);
      var1.getUniforms().forEach(var1x -> var2.withUniform(var1x.name(), var1x.type()));
      var1.getSamplers()
         .stream()
         .filter(
            var2x -> !var2x.equals("Sampler1")
               || !var0.item() && !var1.getShaderDefines().flags().contains("NO_OVERLAY")
         )
         .forEach(var2::withSampler);
      var2.withSampler("GlintSampler");
      var1.getShaderDefines().flags().forEach(var2::withShaderDefine);
      var1.getShaderDefines().values().forEach((var1x, var2x) -> var2.withShaderDefine(var1x, Float.parseFloat(var2x)));
      if (var0.item()) {
         var2.withShaderDefine("GLINT_ITEM");
      }

      return RenderPipelines.register(var2.build());
   }

   public static void clear() {
      X.clear();
      k.clear();
   }

   private record OriginalData(RenderLayer original, boolean item, Sprite sprite) {
   }

   private record OriginalData2(RenderPipeline original, boolean item) {
   }
}
