package com.sixtyseven.emotes.choreography;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import org.joml.Vector3f;

public final class ChoreographyHelper6 {
   public static final float BPM = 150.0F;
   public static final long DURATION_MILLIS = 25267L;
   public static final float CYCLE_SECONDS = 0.8F;
   private static final float[][] k = new float[][]{
      {0.0F, -0.34F, 1.05F, 0.42F, -0.16F, 0.1F, 0.28F, 0.05F},
      {0.17F, -0.14F, 1.35F, 0.08F, -0.1F, 0.14F, 0.18F, 0.0F},
      {0.34F, -0.15F, 1.32F, 0.1F, -0.13F, 0.12F, 0.24F, 0.1F},
      {0.55F, -0.6F, 0.8F, 0.92F, -0.3F, 0.14F, 0.55F, 1.2F},
      {0.72F, -0.8F, 0.3F, 1.35F, -0.7F, 0.42F, 1.24F, 2.25F},
      {0.88F, -0.3F, 0.14F, 0.62F, -0.8F, 0.75F, 1.0F, 1.1F},
      {1.0F, -0.16F, 0.1F, 0.28F, -0.34F, 1.05F, 0.42F, 0.05F}
   };

   private ChoreographyHelper6() {
   }

   public static void m$0(BipedEntityModel<?> var0, float var1, float var2) {
      float var5 = var1 * 2.0F / 0.8F;
      float var6 = var5 - (float)Math.floor(var5);
      boolean var7 = ((int)Math.floor(var5) & 1) == 0;
      int var8 = 0;

      while (var8 < k.length - 2 && var6 > k[var8 + 1][0]) {
         var8++;
      }

      float[] var9 = k[var8];
      float[] var10 = k[var8 + 1];
      float var11 = (var6 - var9[0]) / (var10[0] - var9[0]);
      var11 = var11 * var11 * (3.0F - 2.0F * var11);
      float var12 = k(var9[1], var10[1], var11);
      float var13 = k(var9[2], var10[2], var11);
      float var14 = k(var9[3], var10[3], var11);
      float var15 = k(var9[4], var10[4], var11);
      float var16 = k(var9[5], var10[5], var11);
      float var17 = k(var9[6], var10[6], var11);
      float var18 = k(var9[7], var10[7], var11);
      float var19 = (float)Math.cos(var5 * Math.PI);
      float var20 = (float)Math.sin(var5 * Math.PI * 2.0);
      k(var0.rightLeg, var7 ? var15 : var12, -0.06F, var7 ? var16 : var13, var2);
      k(var0.leftLeg, var7 ? var12 : var15, 0.06F, var7 ? -var13 : -var16, var2);
      float var21 = (var7 ? var17 : var14) * var2;
      float var22 = (var7 ? var14 : var17) * var2;
      k(var0.rightArm, -0.5F, 0.0F, 2.55F + 0.025F * var20, var2);
      k(var0.leftArm, -0.18F, 0.06F, -0.76F + 0.035F * var19, var2);
      ChoreographyHelper3.m$0(
         var0, -0.47F * var2, -0.28F * var2, var21, var22, (1.21F - 0.025F * var20) * var2, 1.63F * var2
      );
      ChoreographyHelper3.m$3(var0, var2 > 0.5F);
      k(var0.body, 0.045F + 0.025F * var20, -0.035F * var19, 0.025F * var19, var2);
      k(var0.head, -0.035F - 0.035F * var20, 0.045F * var19, -0.035F * var19, var2);
      k(var0.getRootPart(), 0.0F, 0.035F * var19, -0.018F * var19, var2);
      var0.getRootPart().originX += 0.3F * var19 * var2;
      float var23 = Math.max(k(var0, var0.rightLeg, var21), k(var0, var0.leftLeg, var22));
      var0.getRootPart().originY += 24.0F - var23 - var18 * var2;
   }

   private static float k(BipedEntityModel<?> var0, ModelPart var1, float var2) {
      float var4 = -Float.MAX_VALUE;
      Vector3f var5 = new Vector3f();
      byte var6 = -1;

      label24:
      while (var6 <= 1) {
         for (byte var7 = -1; var7 <= 1; var7 += 2) {
            var5.set(var6 * 2.0F, 6.0F, var7 * 2.0F)
               .rotateX(var2)
               .add(0.0F, 6.0F, 0.0F)
               .rotateX(var1.pitch)
               .rotateY(var1.yaw)
               .rotateZ(var1.roll)
               .add(var1.originX, var1.originY, var1.originZ)
               .rotateX(var0.getRootPart().pitch)
               .rotateY(var0.getRootPart().yaw)
               .rotateZ(var0.getRootPart().roll);
            var4 = Math.max(var4, var5.y);
            if (false) {
               continue label24;
            }
         }

         var6 += 2;
      }

      return var4;
   }

   private static void k(ModelPart var0, float var1, float var2, float var3, float var4) {
      var0.pitch = k(var0.pitch, var1, var4);
      var0.yaw = k(var0.yaw, var2, var4);
      var0.roll = k(var0.roll, var3, var4);
   }

   private static float k(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }
}
