package com.sixtyseven.render.shader.sky;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.sixtyseven.SixtysevenHelper;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;

public final class Rings2 {
   private static final int k = 1048576;
   private static final String[] r = new String[]{
      "GAS",
      "ROCK",
      "ICE",
      "CLOUDS",
      "HAZE",
      "ICE_HAZE",
      "RINGS",
      "OCEAN",
      "OCEAN_CLOUDS",
      "OCEAN_HAZE",
      "VOLCANIC",
      "VOLCANIC_HAZE"
   };
   private static boolean u;
   private static BufferAllocator a;
   private static Immediate n;
   private static BufferAllocator q;
   private static Immediate m;
   private static RenderPipeline X;
   private static RenderPipeline F;
   private static RenderPipeline l;
   private static RenderPipeline E;
   private static RenderPipeline K;
   private static RenderPipeline t;
   private static RenderPipeline D;
   private static RenderPipeline b;
   private static RenderLayer B;
   private static final Map<String, RenderLayer> A = new HashMap<>();
   private static final Map<String, RenderLayer> x = new HashMap<>();
   private static final Map<String, RenderPipeline> O = new HashMap<>();

   private Rings2() {
   }

   private static Identifier b(String var0) {
      return SixtysevenHelper.id("textures/sky/" + var0 + ".png");
   }

   private static Identifier k(String var0) {
      return SixtysevenHelper.id("pipeline/" + var0);
   }

   private static Identifier X(String var0) {
      return Identifier.ofVanilla("core/" + var0);
   }

   public static void m$0() {
      if (!u) {
         u = true;

         try {
            E = RenderPipelines.register(k_renderpipeline("rocket_model").withDepthWrite(true).build());
            K = RenderPipelines.register(k_renderpipeline("rocket_glass").withDepthWrite(false).build());
            t = RenderPipelines.register(
               RenderPipeline.builder(RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET)
                  .withLocation(k("rocket_plume"))
                  .withVertexShader(SixtysevenHelper.id("core/rocket_plume"))
                  .withFragmentShader(SixtysevenHelper.id("core/rocket_plume"))
                  .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
                  .withBlend(BlendFunction.ADDITIVE)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build()
            );

            for (String var4 : r) {
               O.put(
                  var4,
                  RenderPipelines.register(
                     RenderPipeline.builder(RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET)
                        .withLocation(k("planet_" + var4.toLowerCase(Locale.ROOT)))
                        .withVertexShader(SixtysevenHelper.id("core/planet"))
                        .withFragmentShader(SixtysevenHelper.id("core/planet"))
                        .withShaderDefine(var4)
                        .withVertexFormat(VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL, DrawMode.QUADS)
                        .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                        .withDepthWrite(false)
                        .withCull(!"RINGS".equals(var4))
                        .build()
                  )
               );
               if (false) {
                  break;
               }
            }

            X = RenderPipelines.register(
               RenderPipeline.builder(RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET)
                  .withLocation(k("sky_gradient"))
                  .withVertexShader(X("position_color"))
                  .withFragmentShader(X("position_color"))
                  .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
                  .withBlend(BlendFunction.TRANSLUCENT)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build()
            );
            F = RenderPipelines.register(
               X_renderpipeline("sky_sprite")
                  .withBlend(BlendFunction.ADDITIVE)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .build()
            );
            l = RenderPipelines.register(
               X_renderpipeline("sky_sprite_soft")
                  .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .build()
            );
            D = RenderPipelines.register(
               X_renderpipeline("mote_additive")
                  .withBlend(BlendFunction.ADDITIVE)
                  .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                  .build()
            );
            b = RenderPipelines.register(
               X_renderpipeline("mote_soft")
                  .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                  .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                  .build()
            );
         } catch (Throwable var5) {
            SixtysevenHelper.LOG.error("Could not build the Sky render pipelines", var5);
            X = null;
         }
      }
   }

   private static Builder X_renderpipeline(String var0) {
      return RenderPipeline.builder(RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET)
         .withLocation(k(var0))
         .withVertexShader(X("position_tex_color"))
         .withFragmentShader(X("position_tex_color"))
         .withSampler("Sampler0")
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .withDepthWrite(false)
         .withCull(false);
   }

   private static Builder k_renderpipeline(String var0) {
      return RenderPipeline.builder(RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET)
         .withLocation(k(var0))
         .withVertexShader(SixtysevenHelper.id("core/rocket"))
         .withFragmentShader(SixtysevenHelper.id("core/rocket"))
         .withSampler("Sampler0")
         .withVertexFormat(VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL, DrawMode.TRIANGLES)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withCull(false);
   }

   public static boolean m$4() {
      return X != null;
   }

   static RenderLayer m$1() {
      if (B == null) {
         B = RenderLayer.of("67sky_gradient", RenderSetup.builder(X).build());
      }

      return B;
   }

   static RenderLayer sky(String var0, boolean var1) {
      String var2 = var0 + (var1 ? "_add" : "_soft");
      return A.computeIfAbsent(
         var2,
         var2x -> RenderLayer.of(
            "67sky_" + var2x, RenderSetup.builder(var1 ? F : l).texture("Sampler0", b(var0)).build()
         )
      );
   }

   static RenderLayer m$3(String var0) {
      return A.computeIfAbsent(
         "__planet/" + var0, var1 -> RenderLayer.of("67sky_planet_" + var0, RenderSetup.builder(O.get(var0)).build())
      );
   }

   static RenderLayer m$5(Identifier var0, boolean var1) {
      Identifier var2 = var0 == null ? b("mote") : var0;
      var var10000 = A;
      String var4 = String.valueOf(var2);
      return var10000.computeIfAbsent(
         "__rocket/" + var4 + var1,
         var2x -> {
            String var4x = var2.getPath();
            return RenderLayer.of(
               "67sky_rocket_" + var4x + var1, RenderSetup.builder(var1 ? K : E).texture("Sampler0", var2).build()
            );
         }
      );
   }

   static RenderLayer m$6() {
      return A.computeIfAbsent(
         "__rocket_plume", var0 -> RenderLayer.of("67sky_rocket_plume", RenderSetup.builder(t).build())
      );
   }

   static RenderLayer m$7() {
      return sky(SkyParticleType.MOTES.sprite(), true);
   }

   static RenderLayer motes(SkyParticleType var0, boolean var1) {
      String var2 = var0.sprite() + (var1 ? "_add" : "_soft");
      return x.computeIfAbsent(
         var2,
         var2x -> RenderLayer.of(
            "67sky_" + var2x, RenderSetup.builder(var1 ? D : b).texture("Sampler0", b(var0.sprite())).build()
         )
      );
   }

   static Immediate source() {
      if (n == null) {
         a = new BufferAllocator(1048576);
         n = VertexConsumerProvider.immediate(a);
      }

      return n;
   }

   static Immediate m$2() {
      if (m == null) {
         q = new BufferAllocator(1048576);
         m = VertexConsumerProvider.immediate(q);
      }

      return m;
   }
}
