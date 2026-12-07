package com.sixtyseven.emotes.choreography;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;

public final class ChoreographyHelper2 {
   private static final float k = (float) (Math.PI * 2);

   private ChoreographyHelper2() {
   }

   public static void m$0(BipedEntityModel<?> var0, EmoteType var1, float var2, float var3, float var4) {
      if (!(var4 <= 0.001F)) {
         float var6 = var2 * var3 / 60.0F;
         switch (var1) {
            case TWERKING:
               ChoreographyHelper5.m$0(var0, var2, var4);
               break;
            case TAKE_THE_L:
               ChoreographyHelper6.m$0(var0, var2, var4);
               break;
            case POP:
               X(var0, var6, var4);
               break;
            case SHUFFLE:
               b(var0, var6, var4);
               break;
            case WAVE:
               k(var0, var6, var4);
               break;
            case WIZOX_BAN:
               WizoxKeyOrder.m$0(var0, var2, var4);
               break;
            case ORANGE_JUSTICE:
               ChoreographyHelper13.m$0(var0, var2, var4);
               break;
            case PASSINHO_DO_JAMAL:
               ChoreographyHelper8.m$0(var0, var2, var4);
               break;
            case HOPPIN_DIH:
               ChoreographyHelper14.m$0(var0, var2, var4);
               break;
            case LUSH_LIFE:
               ChoreographyHelper9.m$0(var0, var2, var4);
               break;
            case FAREX_PULL_MY_PEARL:
               ChoreographyHelper11.m$0(var0, var2, var4);
               break;
            case JERKING_OFF:
               ChoreographyHelper.m$0(var0, var2, var4);
         }
      }
   }

   private static void X(BipedEntityModel<?> var0, float var1, float var2) {
      float var3 = b(var1 * 0.5F);
      float var4 = b(var1);
      float var5 = k(var1 * 0.5F);
      float var6 = l(var1 * 2.0F);
      k(var0.getRootPart(), -1.05F * var6, 0.035F * var4, 0.08F * var5, -0.045F * var3, var2);
      k(var0.body, 0.1F + 0.08F * var4, -0.07F * var3, -0.09F * var5, var2);
      k(var0.head, -0.1F * var4, 0.1F * var3, 0.06F * var5, var2);
      k(var0.rightArm, -0.88F - 0.43F * var3, -0.12F * var4, 0.56F + 0.18F * var4, var2);
      k(var0.leftArm, -0.88F + 0.43F * var3, 0.12F * var4, -0.56F + 0.18F * var4, var2);
      k(var0.rightLeg, 0.16F * var3 - 0.1F * var6, -0.04F * var4, 0.07F * var5, var2);
      k(var0.leftLeg, -0.16F * var3 - 0.1F * var6, 0.04F * var4, 0.07F * var5, var2);
   }

   private static void b(BipedEntityModel<?> var0, float var1, float var2) {
      float var3 = k(var1);
      float var4 = k(var1 * 0.5F);
      float var5 = k(var1 * 0.25F);
      float var6 = l(var1 * 2.0F);
      k(var0.getRootPart(), -0.75F * var6, 0.045F, 0.075F * var5, 0.08F * var4, var2);
      k(var0.body, 0.11F, -0.09F * var5, 0.11F * var4, var2);
      k(var0.head, -0.035F, 0.11F * var5, -0.075F * var4, var2);
      k(var0.rightArm, -0.35F - 0.34F * var3, 0.08F * var4, 0.27F + 0.13F * var4, var2);
      k(var0.leftArm, -0.35F + 0.34F * var3, 0.08F * var4, -0.27F + 0.13F * var4, var2);
      X(var0.rightLeg, 0.12F * var3 - 0.06F * var6, -0.1F * var4, -0.08F * var4, var2);
      X(var0.leftLeg, -0.12F * var3 - 0.06F * var6, 0.1F * var4, -0.08F * var4, var2);
   }

   private static void k(BipedEntityModel<?> var0, float var1, float var2) {
      float var3 = k(var1 * 0.5F);
      float var4 = k(var1 * 0.25F);
      float var5 = k(var1 * 0.5F - 0.55F);
      float var6 = k(var1 * 0.5F + 0.55F);
      float var7 = l(var1);
      k(var0.getRootPart(), -0.7F * var7, 0.02F, 0.1F * var4, 0.1F * var3, var2);
      k(var0.body, 0.065F, -0.09F * var4, 0.16F * var3, var2);
      k(var0.head, -0.04F, 0.13F * var4, -0.1F * var3, var2);
      k(var0.rightArm, -1.18F + 0.34F * var5, -0.16F * var4, 0.86F + 0.28F * var5, var2);
      k(var0.leftArm, -1.18F + 0.34F * var6, 0.16F * var4, -0.86F + 0.28F * var6, var2);
      k(var0.rightLeg, 0.17F * var3 - 0.06F * var7, -0.04F, 0.08F * var3, var2);
      k(var0.leftLeg, -0.17F * var3 - 0.06F * var7, 0.04F, 0.08F * var3, var2);
   }

   private static float k(float var0) {
      return (float)Math.sin(var0 * (float) (Math.PI * 2));
   }

   private static float l(float var0) {
      float var1 = (float)Math.sin(X(var0) * Math.PI);
      return var1 * var1;
   }

   private static float b(float var0) {
      int var1 = (int)Math.floor(var0);
      float var2 = (float)Math.sin(X(var0) * Math.PI);
      var2 *= var2;
      return (var1 & 1) == 0 ? var2 : -var2;
   }

   private static float X(float var0) {
      return var0 - (float)Math.floor(var0);
   }

   private static void k(ModelPart var0, float var1, float var2, float var3, float var4, float var5) {
      var0.originY += var1 * var5;
      var0.pitch = k(var0.pitch, var2, var5);
      var0.yaw = k(var0.yaw, var3, var5);
      var0.roll = k(var0.roll, var4, var5);
   }

   private static void k(ModelPart var0, float var1, float var2, float var3, float var4) {
      var0.pitch = k(var0.pitch, var1, var4);
      var0.yaw = k(var0.yaw, var2, var4);
      var0.roll = k(var0.roll, var3, var4);
   }

   private static void X(ModelPart var0, float var1, float var2, float var3, float var4) {
      var0.pitch += var1 * var4;
      var0.yaw += var2 * var4;
      var0.roll += var3 * var4;
   }

   private static float k(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }
}
