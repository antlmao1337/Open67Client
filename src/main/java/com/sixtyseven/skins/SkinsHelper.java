package com.sixtyseven.skins;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper8;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.render.SpecialGuiElementRenderer;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.DiffuseLighting.Type;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.jspecify.annotations.Nullable;

final class SkinsHelper<T extends SkinsHelper7> extends SpecialGuiElementRenderer<T> {
   private static final int O = 15728880;
   private final Class<T> l;
   private final SkinsHelper4 X = new SkinsHelper4();
   private final ModelHelper8 B = new ModelHelper8();
   private @Nullable PlayerEntityModel k;
   private @Nullable PlayerEntityModel a;
   private boolean b;

   SkinsHelper(Class<T> var1, Immediate var2) {
      super(var2);
      this.l = var1;
   }

   @Override
   public Class<T> getElementClass() {
      return this.l;
   }

   @Override
   protected void render(T var1, MatrixStack var2) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      var4.gameRenderer.getDiffuseLighting().setShaderLights(Type.PLAYER_SKIN);
      float var5 = (var1.x1() + var1.x2()) / 2.0F;
      float var6 = var1.y2();

      for (SkinsHelper7.CharacterData var8 : var1.figures) {
         var2.push();
         var2.translate(var8.x() - var5, var8.y() - var6, 0.0F);
         var2.scale(var8.block(), var8.block(), var8.block());
         var2.translate(0.0F, -1.0F, 0.0F);
         var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-var8.tilt()));
         var2.translate(0.0F, 1.0F, 0.0F);
         var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-var8.yaw()));
         var2.translate(0.0F, -1.501F, 0.0F);
         int var9 = Math.round(Math.max(0.0F, Math.min(1.0F, var8.shade())) * 255.0F);
         int var10 = 0xFF000000 | var9 << 16 | var9 << 8 | var9;
         ModelHelper16 var11 = var8.character();
         if (var11 != null && var11.ready() && !this.b) {
            try {
               ModelHelper8 var12 = this.B.m$8(var8.time()).m$f();
               var12.picture = true;
               act(var12, var8.act(), var8.time(), var8.actTime());
               this.X.m$3(var11, var12);
               this.X
                  .m$0(
                     this.vertexConsumers,
                     var2.peek(),
                     SkinsHelper6.m$1(var11, var8.time()),
                     15728880,
                     OverlayTexture.DEFAULT_UV,
                     var10
                  );
            } catch (RuntimeException var13) {
               this.b = true;
               SixtysevenHelper.LOG.error("3D skin " + var11.id + " failed in the wardrobe", (Throwable)var13);
            }
         } else {
            this.k((T)var1, var8, var2, var10);
         }

         var2.pop();
      }
   }

   static void act(ModelHelper8 var0, SkinsHelper5.EnumLA var1, float var2, float var3) {
      switch (var1) {
         case WALK:
            var0.walkSpeed = 0.86F;
            var0.walkPos = var3 * 0.86F * 20.0F;
            var0.still = 0.0F;
            break;
         case RUN:
            var0.walkSpeed = 1.0F;
            var0.walkPos = var3 * 20.0F;
            var0.sprinting = true;
            var0.still = 0.0F;
            break;
         case SNEAK:
            var0.walkSpeed = 0.26F;
            var0.walkPos = var3 * 0.26F * 20.0F;
            var0.crouching = true;
            var0.still = 0.0F;
            break;
         case JUMP:
            var0.still = 0.0F;
            break;
         case SHOW_OFF:
            var0.showOff = 1.0F;
            var0.showOffTime = var3;
            var0.still = 0.0F;
            break;
         default:
            var0.still = 2.0F + var3;
      }

      var0.m$f();
      var0.m$a();
      if (var1 == SkinsHelper5.EnumLA.JUMP) {
         k(var0, var3 % 1.7F);
      }
   }

   private static void k(ModelHelper8 var0, float var1) {
      float var3 = 0.35F;
      if (!(var1 < var3)) {
         float var4 = (var1 - var3) * 20.0F;
         double var5 = 0.0;
         double var7 = 0.42;
         int var9 = (int)var4;
         float var10 = -1.0F;
         double var11 = 0.0;

         for (int var13 = 0; var13 < var9; var13++) {
            var5 += var7;
            var7 = (var7 - 0.08) * 0.98;
            var11 = Math.max(var11, -var7);
            if (var5 <= 0.0) {
               var10 = (var13 + 1) / 20.0F;
               break;
            }
         }

         if (var10 < 0.0F) {
            var0.onGround = false;
            var0.verticalSpeed = (float)var7;
            var0.air = var4 / 20.0F;
            var0.airborne = ModelHelper15.m$9(var0.air / 0.08F);
         } else {
            float var14 = var1 - var3 - var10;
            var0.landed = var14;
            var0.impact = ModelHelper15.m$9(((float)var11 - 0.12F) / 1.0F);
            var0.airborne = Math.max(0.0F, 1.0F - var14 * 22.0F);
         }
      }
   }

   private void k(T var1, SkinsHelper7.CharacterData var2, MatrixStack var3, int var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      if (this.k == null || this.a == null) {
         this.k = new PlayerEntityModel(var5.getLoadedEntityModels().getModelPart(EntityModelLayers.PLAYER), false);
         this.a = new PlayerEntityModel(var5.getLoadedEntityModels().getModelPart(new net.minecraft.client.render.entity.model.EntityModelLayer(net.minecraft.util.Identifier.ofVanilla("player_slim"), "main")), true);
      }

      PlayerEntityModel var6 = var1.slim ? this.a : this.k;
      var6.resetTransforms();
      float var7 = var2.time();
      float var8 = MathHelper.sin(var7 * 1.1F);
      var6.rightArm.roll = 0.055F + var8 * 0.012F;
      var6.leftArm.roll = -0.055F - var8 * 0.012F;
      if (var2.act() == SkinsHelper5.EnumLA.WALK) {
         float var9 = var7 * 7.0F;
         var6.rightLeg.pitch = MathHelper.sin(var9) * 0.62F;
         var6.leftLeg.pitch = -MathHelper.sin(var9) * 0.62F;
         var6.rightArm.pitch = -MathHelper.sin(var9) * 0.52F;
         var6.leftArm.pitch = MathHelper.sin(var9) * 0.52F;
      }

      var6.head.pitch = MathHelper.sin(var7 * 0.61F) * 0.03F;
      var6.head.yaw = MathHelper.sin(var7 * 0.37F) * 0.05F;
      VertexConsumer var10 = this.vertexConsumers.getBuffer(var6.getLayer(var1.skin.body().texturePath()));
      var6.render(var3, var10, 15728880, OverlayTexture.DEFAULT_UV, var4);
   }

   @Override
   protected String getName() {
      return "67client wardrobe skins";
   }
}
