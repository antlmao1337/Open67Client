package com.sixtyseven.legacy.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.sixtyseven.legacy.module.impl.HitBoxModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class RenderHelper8 {
   private static final RenderLayer k = RenderLayer.of(
      "sixsevenclient:hitbox_lines",
      RenderSetup.builder(
            RenderPipelines.register(
               RenderPipeline.builder(RenderPipelines.RENDERTYPE_LINES_SNIPPET)
                  .withLocation("sixsevenclient/pipeline/hitbox_lines")
                  .withDepthWrite(false)
                  .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                  .build()
            )
         )
         .build()
   );

   private RenderHelper8() {
   }

   public static void render(Immediate var0, MatrixStack var1, Vec3d var2, HitBoxModule var3) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      if (var3.m$32(var5) && var3.enableRender.get() && !var5.options.hudHidden) {
         float var6 = var5.getRenderTickCounter().getTickProgress(false);
         double var7 = var3.renderRange.get();
         VertexConsumer var9 = null;

         for (Entity var11 : var5.world
            .getOtherEntities(var5.player, var5.player.getBoundingBox().expand(var7), var2x -> var3.m$0(var5, var2x))) {
            if (!(var11.getBoundingBox().squaredMagnitude(var5.player.getEyePos()) > var7 * var7)) {
               if (var9 == null) {
                  var9 = var0.getBuffer(k);
               }

               Vec3d var12 = var11.getLerpedPos(var6).subtract(var11.getEntityPos()).subtract(var2);
               if (var3.showOriginal.get()) {
                  k(
                     var9,
                     var1.peek(),
                     var11.getBoundingBox().expand(var11.getTargetingMargin()).offset(var12),
                     1895825407,
                     1.0F
                  );
               }

               int var13 = var5.targetedEntity == var11 ? var3.targetColor.get() : var3.color.get();
               k(var9, var1.peek(), var3.m$5t(var11).offset(var12), var13, var3.lineWidth.m$f());
               if (false) {
                  break;
               }
            }
         }

         if (var9 != null) {
            var0.draw(k);
         }
      }
   }

   private static void k(VertexConsumer var0, Entry var1, Box var2, int var3, float var4) {
      int var6 = 0;

      while (var6 < 4) {
         double var7 = (var6 & 1) == 0 ? var2.minX : var2.maxX;
         double var9 = (var6 & 1) == 0 ? var2.minY : var2.maxY;
         double var11 = (var6 & 2) == 0 ? var2.minZ : var2.maxZ;
         k(var0, var1, var2.minX, var9, var11, var2.maxX, var9, var11, var3, var4);
         k(var0, var1, var7, var2.minY, var11, var7, var2.maxY, var11, var3, var4);
         k(
            var0,
            var1,
            var7,
            (var6 & 2) == 0 ? var2.minY : var2.maxY,
            var2.minZ,
            var7,
            (var6 & 2) == 0 ? var2.minY : var2.maxY,
            var2.maxZ,
            var3,
            var4
         );
         var6++;
         if (false) {
            break;
         }
      }
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      int var14,
      float var15
   ) {
      Vec3d var16 = new Vec3d(var8 - var2, var10 - var4, var12 - var6).normalize();
      var0.vertex(var1, (float)var2, (float)var4, (float)var6)
         .color(var14)
         .normal(var1, (float)var16.x, (float)var16.y, (float)var16.z)
         .lineWidth(var15);
      var0.vertex(var1, (float)var8, (float)var10, (float)var12)
         .color(var14)
         .normal(var1, (float)var16.x, (float)var16.y, (float)var16.z)
         .lineWidth(var15);
   }
}
