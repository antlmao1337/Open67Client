package com.sixtyseven.emotes.choreography;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import java.util.Iterator;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

public final class ChoreographyHelper4 {
   private static final RenderLayer k = RenderLayer.of(
      "sixtyseven:emote_confetti",
      RenderSetup.builder(
            RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
               .withLocation("sixtyseven/pipeline/emote_confetti")
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
               .withDepthWrite(false)
               .build()
         )
         .translucent()
         .build()
   );

   private ChoreographyHelper4() {
   }

   public static void render(Immediate var0, MatrixStack var1, Vec3d var2, ChoreographyHelper10 var3) {
      if (!var3.m$1().isEmpty()) {
         float var5 = MinecraftClient.getInstance().getRenderTickCounter().getTickProgress(false);
         VertexConsumer var6 = var0.getBuffer(k);
         Entry var7 = var1.peek();
         Iterator var8 = var3.m$1().iterator();

         while (true) {
            if (var8.hasNext()) {
               ChoreographyHelper10.NestedLA var9 = (ChoreographyHelper10.NestedLA)var8.next();
               Vec3d var10 = var9.previous.lerp(var9.position, var5).subtract(var2);
               float var11 = MathHelper.lerp(var5, var9.previousRoll, var9.roll);
               float var12 = MathHelper.lerp(var5, var9.previousTilt, var9.tilt);
               Vector3f var13 = new Vector3f(var9.halfLength, 0.0F, 0.0F)
                  .rotateZ(var11)
                  .rotateX(var12)
                  .rotateY(var9.phase);
               Vector3f var14 = new Vector3f(0.0F, var9.halfWidth, 0.0F)
                  .rotateZ(var11)
                  .rotateX(var12)
                  .rotateY(var9.phase);
               Vector3f var15 = new Vector3f(0.0F, 0.0F, var9.halfWidth * 0.17F)
                  .rotateZ(var11)
                  .rotateX(var12)
                  .rotateY(var9.phase);
               int var16 = (int)(var9.m$0(var5) * 255.0F);
               int var17 = 222 + (int)(33.0 * Math.abs(Math.cos(var12)));
               int var18 = var16 << 24 | var17 << 16 | var17 << 8 | var17;
               int var19 = var16 << 24 | var17 - 25 << 16 | var17 - 25 << 8 | var17 - 22;
               k(var6, var7, var10, var13, var14, var15, -1.0F, -1.0F, 0.0F, var18);
               if (false) {
                  break;
               }

               k(var6, var7, var10, var13, var14, var15, 1.0F, -1.0F, 0.0F, var18);
               k(var6, var7, var10, var13, var14, var15, 1.0F, 0.0F, 1.0F, var18);
               k(var6, var7, var10, var13, var14, var15, -1.0F, 0.0F, 1.0F, var18);
               k(var6, var7, var10, var13, var14, var15, -1.0F, 0.0F, 1.0F, var19);
               k(var6, var7, var10, var13, var14, var15, 1.0F, 0.0F, 1.0F, var19);
               k(var6, var7, var10, var13, var14, var15, 1.0F, 1.0F, 0.0F, var19);
               k(var6, var7, var10, var13, var14, var15, -1.0F, 1.0F, 0.0F, var19);
               if (true) {
                  continue;
               }
            }

            var0.draw(k);
            break;
         }
      }
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      Vec3d var2,
      Vector3f var3,
      Vector3f var4,
      Vector3f var5,
      float var6,
      float var7,
      float var8,
      int var9
   ) {
      var0.vertex(
            var1,
            (float)var2.x + var3.x * var6 + var4.x * var7 + var5.x * var8,
            (float)var2.y + var3.y * var6 + var4.y * var7 + var5.y * var8,
            (float)var2.z + var3.z * var6 + var4.z * var7 + var5.z * var8
         )
         .color(var9);
   }
}
