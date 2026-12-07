package com.sixtyseven.emotes;

import com.sixtyseven.skins.SkinsHelper2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.render.SpecialGuiElementRenderer;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.DiffuseLighting.Type;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.jspecify.annotations.Nullable;

final class EmotesHelper6<T extends EmotesHelper> extends SpecialGuiElementRenderer<T> {
   private static final float l = -5.0F;
   private static final int k = 15728880;
   private final Class<T> a;
   private @Nullable PlayerEntityModel b;
   private @Nullable PlayerEntityModel X;

   EmotesHelper6(Class<T> var1, Immediate var2) {
      super(var2);
      this.a = var1;
   }

   @Override
   public Class<T> getElementClass() {
      return this.a;
   }

   @Override
   protected void render(T var1, MatrixStack var2) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      if (this.b == null || this.X == null) {
         this.b = new PlayerEntityModel(var4.getLoadedEntityModels().getModelPart(EntityModelLayers.PLAYER), false);
         this.X = new PlayerEntityModel(var4.getLoadedEntityModels().getModelPart(new net.minecraft.client.render.entity.model.EntityModelLayer(net.minecraft.util.Identifier.ofVanilla("player_slim"), "main")), true);
      }

      PlayerEntityModel var5 = var1.slim ? this.X : this.b;
      var4.gameRenderer.getDiffuseLighting().setShaderLights(Type.PLAYER_SKIN);
      float var6 = (var1.x1() + var1.x2()) / 2.0F;
      float var7 = var1.y2();

      for (EmotesHelper.EmoteData var9 : var1.dancers) {
         EmotesHelper2.m$2(var5, var9.emote(), var9.seconds(), var9.mix());
         var2.push();
         var2.translate(var9.x() - var6, var9.y() - var7, -var9.front() * var9.block());
         var2.scale(var9.block(), var9.block(), var9.block());
         var2.translate(0.0F, -1.0F, 0.0F);
         var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-5.0F));
         var2.translate(0.0F, 1.0F, 0.0F);
         var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-var9.yaw() - EmotesHelper2.m$5(var9.emote())));
         var2.translate(0.0F, -1.501F, 0.0F);
         if (!SkinsHelper2.m$2(var5, this.vertexConsumers, var2, 15728880, var9.tint())) {
            VertexConsumer var10 = this.vertexConsumers.getBuffer(var5.getLayer(var1.skin));
            var5.render(var2, var10, 15728880, OverlayTexture.DEFAULT_UV, var9.tint());
         }

         var2.pop();
      }
   }

   @Override
   protected String getName() {
      return "67client dance stage";
   }
}
