package com.sixtyseven.skins;

import com.mojang.blaze3d.systems.RenderSystem;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.emotes.EmotesHelper5;
import com.sixtyseven.emotes.choreography.ChoreographyHelper3;
import com.sixtyseven.emotes.choreography.ChoreographyInterface;
import com.sixtyseven.skins.model.ModelHelper11;
import com.sixtyseven.skins.model.ModelHelper14;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.ModelRecord;
import com.sixtyseven.skins.model.NoBone;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.model.BipedEntityModel.ArmPose;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityPose;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.joml.Matrix3f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class SkinsHelper2 {
   private static final SkinsHelper4 B = new SkinsHelper4();
   private static final SkinsHelper4 b = new SkinsHelper4();
   private static final SkinsHelper4 F = new SkinsHelper4();
   private static final SkinsHelper4 a = new SkinsHelper4();
   private static final ModelHelper8 l = new ModelHelper8();
   private static final ModelHelper8 k = new ModelHelper8();
   private static final ModelHelper8 h = new ModelHelper8();
   private static final ModelHelper8 x = new ModelHelper8();
   private static final ModelHelper11 q = new ModelHelper11();
   private static final ModelHelper11 r = new ModelHelper11();
   private static final Map<String, boolean[]> K = new HashMap<>();
   private static final ModelHelper14 n = new ModelHelper14();
   private static float O;
   private static long X;
   private static boolean D;

   private SkinsHelper2() {
   }

   public static void m$5() {
      LivingEntityFeatureRendererRegistrationCallback.EVENT.register((var0, var1, var2, var3) -> {
         if (var1 instanceof PlayerEntityRenderer var4) {
            var2.register(new SkinsHelper2.NestedLB(var4));
         }
      });
   }

   public static float clock() {
      return (float)(Util.getMeasuringTimeNano() / 1.0E9 % 3600.0);
   }

   public static boolean m$0(LivingEntityRenderState var0) {
      if (!D && var0 instanceof PlayerEntityRenderState var2) {
         MinecraftClient var3 = MinecraftClient.getInstance();
         return var3.player != null
            && var2.id == var3.player.getId()
            && !var2.spectator
            && !var2.invisible
            && SkinsHelper3.active() != null;
      } else {
         return false;
      }
   }

   public static boolean m$3(LivingEntityRenderState var0) {
      if (!m$0(var0)) {
         return false;
      } else {
         ModelHelper16 var1 = SkinsHelper3.active();
         return var1 != null && var1.m$8();
      }
   }

   public static boolean m$4(LivingEntityRenderState var0) {
      if (!m$0(var0)) {
         return false;
      } else {
         ModelHelper16 var1 = SkinsHelper3.active();
         return var1 != null && !var1.m$9();
      }
   }

   private static ModelHelper8 k(PlayerEntityRenderState var0, PlayerEntityModel var1, boolean var2) {
      ModelHelper8 var3 = (var2 ? k : l).m$8(clock());
      var3.walkPos = var0.limbSwingAnimationProgress;
      var3.walkSpeed = Math.min(1.0F, var0.limbSwingAmplitude);
      var3.headYaw = var0.relativeHeadYaw;
      var3.headPitch = var0.pitch;
      var3.crouching = var0.isInSneakingPose;
      var3.swimming = var0.isSwimming;
      var3.swimAmount = var0.leaningPitch;
      var3.flying = var0.isGliding;
      var3.flyTilt = var0.isGliding && !var0.usingRiptide ? var0.getGlidingProgress() : 0.0F;
      var3.riding = var0.hasVehicle;
      var3.inWater = var0.touchingWater;
      var3.sleeping = var0.pose == EntityPose.SLEEPING;
      var3.dying = var0.deathTime / 20.0F;
      var3.attack = var0.handSwingProgress;
      var3.attackRight = var0.preferredArm == Arm.RIGHT;
      var3.rightBusy = !var0.rightHandItem.isEmpty();
      var3.leftBusy = !var0.leftHandItem.isEmpty();
      var3.rightPose = k(var0.rightArmPose);
      var3.leftPose = k(var0.leftArmPose);
      var3.using = var0.isUsingItem;
      var3.useRight = var0.activeHand == Hand.MAIN_HAND == (var0.mainArm == Arm.RIGHT);
      var3.useTime = var0.itemUseTime / 20.0F;
      var3.bodyYaw = var0.bodyYaw;
      var3.capeLean = var0.field_53537;
      var3.capeLean2 = var0.field_53538;
      var3.capeFlap = var0.field_53536;
      MinecraftClient var4 = MinecraftClient.getInstance();
      ClientPlayerEntity var5 = var4.player;
      if (var5 != null) {
         var3.verticalSpeed = (float)var5.getVelocity().y;
         var3.speed = (float)var5.getVelocity().horizontalLength();
         var3.onGround = var5.isOnGround();
         var3.sprinting = var5.isSprinting();
         float var6 = var4.getRenderTickCounter().getTickProgress(false);
         var3.hurt = var5.hurtTime > 0 ? Math.max(0.0F, Math.min(1.0F, (var5.hurtTime - var6) / 10.0F)) : 0.0F;
      }

      var3.emote = EmotesHelper5.playing() != null;
      var3.picture = var2;
      long var9 = Util.getMeasuringTimeNano();
      if (!var2) {
         if (X != 0L && var9 > X) {
            boolean var8 = var3.walkSpeed > 0.02F
               || var3.attack > 0.0F
               || !var3.onGround
               || var3.crouching
               || var3.riding
               || var3.swimming
               || var3.flying
               || var3.using
               || var3.hurt > 0.0F
               || var3.emote;
            O = var8 ? 0.0F : O + (float)(var9 - X) / 1.0E9F;
         }

         X = var9;
      }

      var3.still = O;
      k(var3, var1);
      return (var2 ? r : q).m$0(var3);
   }

   public static void m$7(PlayerEntityRenderState var0, PlayerEntityModel var1, MatrixStack var2) {
      ModelHelper16 var3 = m$0(var0) ? SkinsHelper3.active() : null;
      if (var3 != null) {
         try {
            NoBone var4 = var3.m$0(k(var0, var1, RenderSystem.outputColorTextureOverride != null));
            ModelHelper2 var5 = var4.m$7();
            if (var5 != null && var5.head >= 0) {
               float[] var6 = var4.m$e(var5.head).m;
               var2.translate(var6[3] / 16.0F, (24.0F - var6[7]) / 16.0F, var6[11] / 16.0F);
            }
         } catch (RuntimeException var7) {
            D = true;
            SixtysevenHelper.LOG
               .error(
                  "3D skin " + var3.id + " failed holding an item to its eye and was switched off for this session",
                  (Throwable)var7
               );
         }
      }
   }

   private static void k(ModelHelper8 var0, PlayerEntityModel var1) {
      k(var0, 0, var1.head);
      k(var0, 1, var1.body);
      k(var0, 2, var1.rightArm);
      k(var0, 3, var1.leftArm);
      k(var0, 4, var1.rightLeg);
      k(var0, 5, var1.leftLeg);
      if (var0.emote) {
         ModelPart var2 = var1.getRootPart();
         var0.root[0] = var2.originX;
         var0.root[1] = var2.originY;
         var0.root[2] = var2.originZ;
         var0.root[3] = var2.pitch;
         var0.root[4] = var2.yaw;
         var0.root[5] = var2.roll;
         ChoreographyHelper3.m$1(var1, var0.bends);
         ((ChoreographyInterface)var1).sixtyseven$orangeJusticeRig().m$1(var0.bends);
      }
   }

   private static void k(MatrixStack var0, ModelHelper8 var1) {
      if (var1.m$6()) {
         var0.translate(var1.root[0] / 16.0F, 0.0F, var1.root[2] / 16.0F);
         var0.multiply(new Quaternionf().rotationZYX(var1.root[5], var1.root[4], var1.root[3]));
      }
   }

   public static boolean m$6(PlayerEntityRenderState var0, PlayerEntityModel var1, Arm var2, MatrixStack var3) {
      if (!m$0(var0)) {
         return false;
      } else {
         ModelHelper16 var4 = SkinsHelper3.active();
         if (var4 == null) {
            return false;
         } else {
            try {
               boolean var5 = var2 == Arm.RIGHT;
               ModelHelper8 var6 = k(var0, var1, RenderSystem.outputColorTextureOverride != null);
               var4.m$0(var6);
               if (!var4.m$7(var5, n)) {
                  return false;
               } else {
                  k(var3, var6);
                  float[] var7 = n.m;
                  Matrix3f var8 = new Matrix3f(
                     var7[0], -var7[4], var7[8], -var7[1], var7[5], -var7[9], var7[2], -var7[6], var7[10]
                  );
                  Vector3f var9 = new Vector3f(var5 ? -1.0F : 1.0F, 9.0F, 0.0F).div(16.0F).mul(var8);
                  var3.translate(
                     var7[3] / 16.0F - var9.x, (24.0F - var7[7]) / 16.0F - var9.y, var7[11] / 16.0F - var9.z
                  );
                  var3.multiply(new Quaternionf().setFromUnnormalized(var8));
                  return true;
               }
            } catch (RuntimeException var10) {
               D = true;
               SixtysevenHelper.LOG
                  .error(
                     "3D skin " + var4.id + " failed holding an item and was switched off for this session",
                     (Throwable)var10
                  );
               return false;
            }
         }
      }
   }

   private static int k(ArmPose var0) {
      return switch (var0) {
         case EMPTY -> 0;
         case ITEM -> 1;
         case BLOCK -> 2;
         case BOW_AND_ARROW -> 3;
         case THROW_TRIDENT -> 4;
         case CROSSBOW_CHARGE -> 5;
         case CROSSBOW_HOLD -> 6;
         case SPYGLASS -> 7;
         case TOOT_HORN -> 8;
         case BRUSH -> 9;
         case SPEAR -> 10;
      };
   }

   public static boolean m$2(PlayerEntityModel var0, VertexConsumerProvider var1, MatrixStack var2, int var3, int var4) {
      ModelHelper16 var5 = SkinsHelper3.active();
      if (var5 != null && !D) {
         try {
            ModelHelper8 var6 = x.m$8(clock());
            var6.picture = true;
            var6.emote = true;
            var6.still = 0.0F;
            var6.m$a();
            k(var6, var0);
            a.m$3(var5, var6);
            var2.push();
            k(var2, var6);
            a.m$0(var1, var2.peek(), SkinsHelper6.m$1(var5, var6.time), var3, OverlayTexture.DEFAULT_UV, var4);
            var2.pop();
            return true;
         } catch (RuntimeException var7) {
            D = true;
            SixtysevenHelper.LOG
               .error(
                  "3D skin " + var5.id + " failed in a picture and was switched off for this session", (Throwable)var7
               );
            return false;
         }
      } else {
         return false;
      }
   }

   private static void k(ModelHelper8 var0, int var1, ModelPart var2) {
      float[] var3 = var0.vanilla;
      var3[var1 * 6] = var2.pitch;
      var3[var1 * 6 + 1] = var2.yaw;
      var3[var1 * 6 + 2] = var2.roll;
      var3[var1 * 6 + 3] = var2.originX;
      var3[var1 * 6 + 4] = var2.originY;
      var3[var1 * 6 + 5] = var2.originZ;
   }

   public static boolean m$1(MatrixStack var0, OrderedRenderCommandQueue var1, int var2, boolean var3) {
      ModelHelper16 var4 = SkinsHelper3.active();
      if (var4 != null && !D) {
         int var5 = var4.m$1(var3);
         if (var5 < 0) {
            return true;
         } else {
            try {
               ModelHelper8 var6 = h.m$8(clock()).m$f();
               var6.firstPerson = true;
               var6.still = 0.0F;
               var6.m$a();
               F.m$3(var4, var6);
               ModelHelper14 var7 = var4.m$f().m$e(var5);
               ModelRecord var8 = new ModelRecord(var7.m[3], var7.m[7], var7.m[11]);
               ModelRecord var9 = new ModelRecord(var3 ? -5.0F : 5.0F, 22.0F, 0.0F);
               float var10 = var3 ? -0.1F : 0.1F;
               float var11 = (float)Math.cos(var10);
               float var12 = (float)Math.sin(var10);
               float var13 = var8.x() * var11 - var8.y() * var12;
               float var14 = var8.x() * var12 + var8.y() * var11;
               F.m$1(var9.x() - var13, var9.y() - var14, var9.z() - var8.z(), var10);
               boolean[] var15 = K.computeIfAbsent(var4.id + (var3 ? "/r" : "/l"), var2x -> var4.m$f().m$b(var5));
               F.m$2(var15)
                  .m$6(var1, var0, SkinsHelper6.m$1(var4, var6.time), var2, OverlayTexture.DEFAULT_UV, -1, true);
               return true;
            } catch (RuntimeException var16) {
               D = true;
               SixtysevenHelper.LOG
                  .error(
                     "3D skin " + var4.id + " failed in first person and was switched off for this session",
                     (Throwable)var16
                  );
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private static final class NestedLB extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
      NestedLB(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> var1) {
         super(var1);
      }

      @Override
      public void render(
         MatrixStack var1,
         OrderedRenderCommandQueue var2,
         int var3,
         PlayerEntityRenderState var4,
         float var5,
         float var6
      ) {
         if (SkinsHelper2.m$0(var4)) {
            ModelHelper16 var7 = SkinsHelper3.active();
            if (var7 != null) {
               boolean var8 = RenderSystem.outputColorTextureOverride != null;

               try {
                  ModelHelper8 var9 = SkinsHelper2.k(var4, this.getContextModel(), var8);
                  SkinsHelper4 var10 = var8 ? SkinsHelper2.b : SkinsHelper2.B;
                  var10.m$3(var7, var9);
                  Identifier var11 = SkinsHelper6.m$1(var7, var9.time);
                  var1.push();
                  SkinsHelper2.k(var1, var9);
                  var10.m$6(var2, var1, var11, var3, LivingEntityRenderer.getOverlay(var4, 0.0F), -1, !var8);
                  var1.pop();
               } catch (RuntimeException var12) {
                  SkinsHelper2.D = true;
                  SixtysevenHelper.LOG
                     .error("3D skin " + var7.id + " failed and was switched off for this session", (Throwable)var12);
               }
            }
         }
      }
   }
}
