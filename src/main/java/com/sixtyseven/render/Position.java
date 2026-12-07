package com.sixtyseven.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.sixtyseven.SixtysevenHelper;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.VertexFormats;

public final class Position {
   public static final VertexFormat SHAPE_FORMAT = VertexFormat.builder()
      .add("Position", VertexFormatElement.POSITION)
      .add("Color", VertexFormatElement.COLOR)
      .add("UV0", VertexFormatElement.UV0)
      .add("UV1", VertexFormatElement.UV1)
      .add("UV2", VertexFormatElement.UV2)
      .add("LineWidth", VertexFormatElement.LINE_WIDTH)
      .build();
   private static final Snippet k = RenderPipeline.builder(RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .buildSnippet();
   public static final RenderPipeline ROUND_RECT = RenderPipeline.builder(k)
      .withLocation(SixtysevenHelper.id("pipeline/round_rect"))
      .withVertexShader(SixtysevenHelper.id("core/shape"))
      .withFragmentShader(SixtysevenHelper.id("core/round_rect"))
      .withVertexFormat(SHAPE_FORMAT, DrawMode.QUADS)
      .build();
   public static final RenderPipeline SHADOW = RenderPipeline.builder(k)
      .withLocation(SixtysevenHelper.id("pipeline/shadow"))
      .withVertexShader(SixtysevenHelper.id("core/shape"))
      .withFragmentShader(SixtysevenHelper.id("core/shadow"))
      .withVertexFormat(SHAPE_FORMAT, DrawMode.QUADS)
      .build();
   public static final RenderPipeline ARC = RenderPipeline.builder(k)
      .withLocation(SixtysevenHelper.id("pipeline/arc"))
      .withVertexShader(SixtysevenHelper.id("core/shape"))
      .withFragmentShader(SixtysevenHelper.id("core/arc"))
      .withVertexFormat(SHAPE_FORMAT, DrawMode.QUADS)
      .build();
   public static final RenderPipeline RING_SEGMENT = RenderPipeline.builder(k)
      .withLocation(SixtysevenHelper.id("pipeline/ring_segment"))
      .withVertexShader(SixtysevenHelper.id("core/shape"))
      .withFragmentShader(SixtysevenHelper.id("core/ring_segment"))
      .withVertexFormat(SHAPE_FORMAT, DrawMode.QUADS)
      .build();
   public static final RenderPipeline ROUND_TEXTURE = RenderPipeline.builder(k)
      .withLocation(SixtysevenHelper.id("pipeline/round_texture"))
      .withVertexShader(SixtysevenHelper.id("core/shape_tex"))
      .withFragmentShader(SixtysevenHelper.id("core/round_texture"))
      .withSampler("Sampler0")
      .withVertexFormat(SHAPE_FORMAT, DrawMode.QUADS)
      .build();
   public static final RenderPipeline SDF_MASK = RenderPipeline.builder(k)
      .withLocation(SixtysevenHelper.id("pipeline/sdf_mask"))
      .withVertexShader(SixtysevenHelper.id("core/shape_tex"))
      .withFragmentShader(SixtysevenHelper.id("core/sdf_mask"))
      .withSampler("Sampler0")
      .withVertexFormat(SHAPE_FORMAT, DrawMode.QUADS)
      .build();
   public static final RenderPipeline TEXT = RenderPipeline.builder(k)
      .withLocation(SixtysevenHelper.id("pipeline/text"))
      .withVertexShader("core/position_tex_color")
      .withFragmentShader("core/position_tex_color")
      .withSampler("Sampler0")
      .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
      .build();

   private Position() {
   }
}
