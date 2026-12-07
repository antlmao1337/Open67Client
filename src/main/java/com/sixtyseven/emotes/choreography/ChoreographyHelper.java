package com.sixtyseven.emotes.choreography;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import org.joml.Vector3f;

public final class ChoreographyHelper {
   public static final float BPM = 78.0F;
   public static final long DURATION_MILLIS = 12000L;
   public static final float BUILDUP_SECONDS = 11.2F;
   public static final float START_CYCLES_PER_SECOND = 0.65F;
   public static final float END_CYCLES_PER_SECOND = 5.2F;
   private static final float k = (float) (Math.PI * 2);

   private ChoreographyHelper() {
   }

   public static void m$0(BipedEntityModel<?> var0, float var1, float var2) {
      float var3 = var1 * 2.0F;
      float var4 = 1.0F - k(Math.clamp((var1 - 11.2F) / 0.4F, 0.0F, 1.0F));
      float var5 = (float)Math.sin(m$1(var1) * (float) (Math.PI * 2)) * var4;
      float var6 = (float)Math.sin(var3 * (float) (Math.PI * 2));
      float var7 = 0.5F - 0.5F * (float)Math.cos(var3 * (float) (Math.PI * 2));
      float var8 = (float)Math.sin(var3 * (float) (Math.PI * 2) / 4.0F);
      k(var0.rightArm, -0.23F, -0.9F, -0.3F, var2);
      var0.rightArm.originZ -= 0.9F * var2;
      k(var0.leftArm, -0.1F - 0.05F * var5, -0.06F, -0.2F - 0.035F * var8, var2);
      float var9 = (0.16F + 0.16F * var7) * var2;
      k(var0.rightLeg, -0.08F - 0.08F * var7, -0.06F, 0.1F, var2);
      k(var0.leftLeg, -0.08F - 0.08F * var7, 0.06F, -0.1F, var2);
      ChoreographyHelper3.m$0(var0, (-0.32F + 0.14F * var5) * var2, (-0.3F - 0.12F * var5) * var2, var9, var9);
      k(var0.body, 0.025F + 0.02F * var7, 0.045F * var8, 0.0F, var2);
      k(var0.head, -0.045F + 0.055F * var6, -0.08F + 0.055F * var8, 0.0F, var2);
      k(var0.getRootPart(), 0.0F, 0.035F * var8, 0.0F, var2);
      float var10 = Math.max(k(var0.rightLeg, var9), k(var0.leftLeg, var9));
      var0.getRootPart().originY += 24.0F - var10;
   }

   public static double m$1(double var0) {
      double var2 = Math.max(0.0, var0);
      double var4 = Math.min(1.0, var2 / 11.2F);
      double var6 = var4 * var4 * var4 - 0.5 * var4 * var4 * var4 * var4;
      return 0.65F * Math.min(var2, 11.2F) + 50.959995F * var6 + 5.2F * Math.max(0.0, var2 - 11.2F);
   }

   private static float k(float var0) {
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float k(ModelPart var0, float var1) {
      float var3 = -Float.MAX_VALUE;
      Vector3f var4 = new Vector3f();

      for (byte var5 = -1; var5 <= 1; var5 += 2) {
         byte var6 = -1;

         while (var6 <= 1) {
            var4.set(var5 * 2.0F, 6.0F, var6 * 2.0F)
               .rotateX(var1)
               .add(0.0F, 6.0F, 0.0F)
               .rotateX(var0.pitch)
               .rotateY(var0.yaw)
               .rotateZ(var0.roll)
               .add(var0.originX, var0.originY, var0.originZ);
            var3 = Math.max(var3, var4.y);
            var6 += 2;
            if (false) {
               break;
            }
         }
      }

      return var3;
   }

   private static void k(ModelPart var0, float var1, float var2, float var3, float var4) {
      var0.pitch = var0.pitch + (var1 - var0.pitch) * var4;
      var0.yaw = var0.yaw + (var2 - var0.yaw) * var4;
      var0.roll = var0.roll + (var3 - var0.roll) * var4;
   }
}
