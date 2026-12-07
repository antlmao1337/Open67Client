package com.sixtyseven.emotes.choreography;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class ChoreographyHelper8 {
   private static final float[][] k = new float[][]{
      {0.0F, -1.0F, 1.0F, 0.0F, 0.0F},
      {0.23F, -1.0F, 1.0F, 0.0F, 0.0F},
      {0.57F, -0.2F, 0.15F, 0.0F, 0.0F},
      {0.83F, 0.0F, 0.0F, -0.04F, 0.0F},
      {1.03F, 0.0F, 0.0F, -0.1F, 0.0F},
      {1.37F, 0.0F, 0.0F, -0.02F, 0.0F},
      {1.7F, 0.0F, 0.05F, 0.0F, 0.0F},
      {2.03F, 1.0F, 0.12F, 0.045F, -0.16F},
      {2.2F, 1.0F, 0.12F, 0.04F, -0.17F},
      {2.47F, 0.0F, 0.1F, -0.04F, 0.0F},
      {2.77F, -1.0F, 0.13F, -0.04F, 0.12F},
      {2.93F, -0.8F, 0.12F, -0.01F, 0.1F},
      {3.03F, -0.3F, 0.25F, 0.0F, 0.02F},
      {3.23F, -1.0F, 1.0F, -0.06F, 0.08F},
      {3.33F, -1.0F, 1.0F, -0.07F, 0.1F},
      {3.43F, 0.0F, 0.5F, 0.0F, 0.0F},
      {3.6F, 1.0F, 0.93F, 0.06F, -0.1F},
      {3.7F, 0.85F, 0.92F, 0.04F, -0.08F},
      {3.8F, 0.0F, 0.55F, 0.0F, 0.0F},
      {4.0F, -1.0F, 1.0F, -0.1F, 0.16F},
      {4.17F, -0.94F, 0.94F, -0.075F, 0.16F},
      {4.37F, -1.0F, 1.0F, -0.085F, 0.11F},
      {4.5F, 0.0F, 0.55F, 0.0F, 0.0F},
      {4.73F, 1.0F, 1.0F, 0.095F, -0.15F},
      {4.93F, 0.95F, 0.96F, 0.075F, -0.13F},
      {5.1F, 0.55F, 0.88F, 0.035F, -0.08F},
      {5.23F, 0.0F, 0.55F, 0.0F, 0.0F},
      {5.43F, -1.0F, 1.0F, -0.09F, 0.16F},
      {5.63F, -1.0F, 0.96F, -0.08F, 0.15F},
      {5.8F, -0.75F, 0.93F, -0.06F, 0.09F},
      {6.03F, -0.5F, 0.7F, -0.01F, 0.0F},
      {6.17F, -0.65F, 0.8F, 0.035F, -0.06F},
      {6.43F, -0.55F, 0.77F, 0.05F, -0.07F},
      {6.6F, -0.4F, 0.7F, 0.01F, -0.02F},
      {6.73F, 0.4F, 0.8F, 0.045F, -0.1F},
      {6.9F, 1.0F, 1.0F, 0.1F, -0.22F},
      {7.07F, 0.92F, 0.94F, 0.085F, -0.2F},
      {7.2F, 0.8F, 0.94F, 0.06F, -0.16F},
      {7.33F, 0.0F, 0.6F, 0.0F, -0.02F},
      {7.57F, -1.0F, 1.0F, -0.09F, 0.13F},
      {7.77F, -0.94F, 0.96F, -0.075F, 0.14F},
      {7.93F, -0.85F, 0.94F, -0.07F, 0.1F},
      {8.07F, 0.0F, 0.55F, 0.0F, 0.0F},
      {8.3F, 1.0F, 1.0F, 0.11F, -0.15F},
      {8.5F, 0.95F, 0.94F, 0.09F, -0.16F},
      {8.67F, 0.75F, 0.92F, 0.065F, -0.12F},
      {8.83F, -0.4F, 0.63F, 0.0F, -0.04F},
      {9.0F, -0.65F, 0.72F, -0.005F, 0.02F},
      {9.17F, -0.5F, 0.68F, -0.01F, 0.03F},
      {9.37F, -0.65F, 0.75F, -0.045F, 0.1F},
      {9.53F, -0.65F, 0.79F, -0.06F, 0.13F},
      {9.7F, -1.0F, 1.0F, -0.095F, 0.22F},
      {9.87F, -0.95F, 0.95F, -0.085F, 0.22F},
      {10.03F, -0.8F, 0.96F, -0.07F, 0.16F},
      {10.17F, 0.0F, 0.55F, 0.0F, 0.02F},
      {10.37F, 1.0F, 1.0F, 0.095F, -0.12F},
      {10.57F, 0.95F, 0.95F, 0.085F, -0.14F},
      {10.73F, 0.8F, 0.93F, 0.06F, -0.1F},
      {10.87F, 0.0F, 0.55F, 0.0F, 0.0F},
      {11.07F, -1.0F, 1.0F, -0.095F, 0.14F},
      {11.23F, -0.95F, 0.95F, -0.08F, 0.14F},
      {11.433F, -0.8F, 0.96F, -0.07F, 0.12F}
   };
   private static final float[][] X = new float[][]{
      {0.64F, 1.0F, 0.36F},
      {0.86F, -1.0F, 0.3F},
      {1.12F, 1.0F, 0.22F},
      {1.33F, -1.0F, 0.22F},
      {1.92F, -1.0F, 0.22F},
      {2.38F, 1.0F, 0.22F},
      {2.72F, -1.0F, 0.2F},
      {3.27F, -1.0F, 1.0F},
      {3.6F, 1.0F, 0.86F},
      {4.0F, -1.0F, 1.0F},
      {4.37F, -1.0F, 0.9F},
      {4.77F, 1.0F, 1.0F},
      {5.1F, 1.0F, 0.87F},
      {5.43F, -1.0F, 1.0F},
      {5.8F, -1.0F, 0.86F},
      {6.13F, -1.0F, 0.96F},
      {6.47F, -1.0F, 1.05F},
      {6.9F, 1.0F, 1.0F},
      {7.2F, 1.0F, 0.86F},
      {7.57F, -1.0F, 1.04F},
      {7.93F, -1.0F, 0.91F},
      {8.3F, 1.0F, 1.0F},
      {8.63F, 1.0F, 0.88F},
      {8.97F, -1.0F, 0.98F},
      {9.33F, -1.0F, 0.96F},
      {9.7F, -1.0F, 1.0F},
      {10.03F, -1.0F, 0.9F},
      {10.37F, 1.0F, 0.99F},
      {10.73F, 1.0F, 0.88F},
      {11.07F, -1.0F, 1.0F},
      {11.4F, -1.0F, 0.87F}
   };

   private ChoreographyHelper8() {
   }

   public static void m$0(BipedEntityModel<?> var0, float var1, float var2) {
      if (!(var2 <= 0.001F)) {
         float var4 = Math.clamp(var1, 0.0F, 11.433F);
         float var5 = Math.clamp(var2, 0.0F, 1.0F);
         int var6 = 0;

         while (var6 < k.length - 2 && var4 > k[var6 + 1][0]) {
            var6++;
         }

         float[] var7 = k[var6];
         float[] var8 = k[var6 + 1];
         float var9 = k(Math.clamp((var4 - var7[0]) / (var8[0] - var7[0]), 0.0F, 1.0F));
         float var10 = k(var7[1], var8[1], var9);
         float var11 = k(var7[2], var8[2], var9);
         float var12 = k(var7[3], var8[3], var9);
         float var13 = k(var7[4], var8[4], var9);
         float var14 = k(var4, 1.0F);
         float var15 = k(var4, -1.0F);
         float var16 = var15 - var14;
         float var17 = k(Math.clamp((var4 - 1.55F) / 1.55F, 0.0F, 1.0F));
         float var18 = (var4 - 3.351F) * 170.0F / 60.0F;
         float var19 = (float)Math.pow(Math.sin(Math.PI * var18), 2.0) * var17;
         float var20 = 0.12F + 0.15F * var19;
         float var21 = var20 + 1.2F * var14;
         float var22 = var20 + 1.2F * var15;
         var0.getRootPart().originX += (-0.7F * var16 + 0.28F * var10 * var17) * var5;
         ModelPart var27 = var0.getRootPart();
         var27.originY = var27.originY + (12.0F - 12.0F * (float)Math.cos(var20 / 2.0F)) * var5;
         var27 = var0.getRootPart();
         var27.originZ = var27.originZ + (0.28F * var19 + (var4 < 1.45F ? -0.7F * k(var4 / 1.45F) : -0.7F)) * var5;
         var0.getRootPart().yaw = k(var0.getRootPart().yaw, var13, var5);
         float var23 = 0.02F + 0.025F * var19;
         Quaternionf var24 = new Quaternionf().rotationZYX(var12 * var5, -0.25F * var13 * var5, var23 * var5);
         k(var0.body, var24, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, var5);
         k(var0.head, var24, 0.0F, 0.0F, 0.0F, -0.035F - 0.045F * var19, -0.4F * var13, -0.4F * var12, var5);
         float var25 = Math.max(var10, 0.0F);
         float var26 = Math.max(-var10, 0.0F);
         k(var0.rightArm, var24, true, var25, var26, var11, var19, var5);
         k(var0.leftArm, var24, false, var26, var25, var11, var19, var5);
         k(var0.rightLeg, var14, var21, true, var16, var5);
         k(var0.leftLeg, var15, var22, false, var16, var5);
         ChoreographyHelper3.m$0(
            var0,
            -(0.55F + var25 * (0.25F + 1.12F * var11)) * var5,
            -(0.55F + var26 * (0.25F + 1.12F * var11)) * var5,
            var21 * var5,
            var22 * var5
         );
      }
   }

   private static void k(
      ModelPart var0, Quaternionf var1, boolean var2, float var3, float var4, float var5, float var6, float var7
   ) {
      float var8 = var2 ? 1.0F : -1.0F;
      float var9 = -0.06F - 0.06F * var6 - var3 * (0.1F + 0.74F * var5);
      float var10 = -var8 * var3 * (0.65F + 0.13F * var5);
      float var11 = var8 * (0.14F + 0.1F * var4 - var3 * 0.18F);
      k(
         var0,
         var1,
         var0.getDefaultTransform().x(),
         var0.getDefaultTransform().y(),
         var0.getDefaultTransform().z(),
         var9,
         var10,
         var11,
         var7
      );
   }

   private static void k(ModelPart var0, float var1, float var2, boolean var3, float var4, float var5) {
      float var6 = var3 ? 1.0F : -1.0F;
      var0.pitch = k(var0.pitch, -var2 / 2.0F - 0.43F * var1, var5);
      var0.yaw = k(var0.yaw, -var6 * (0.075F + 0.16F * var1), var5);
      var0.roll = k(var0.roll, var6 * (0.055F + 0.095F * var1) - 0.025F * var4, var5);
   }

   private static void k(
      ModelPart var0,
      Quaternionf var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8
   ) {
      Vector3f var9 = var1.transform(new Vector3f(var2, var3 - 12.0F, var4)).add(0.0F, 12.0F, 0.0F);
      var0.originX = k(var0.originX, var2, var8) + var9.x - var2;
      var0.originY = k(var0.originY, var3, var8) + var9.y - var3;
      var0.originZ = k(var0.originZ, var4, var8) + var9.z - var4;
      Quaternionf var10 = new Quaternionf()
         .rotationZYX(k(var0.roll, var7, var8), k(var0.yaw, var6, var8), k(var0.pitch, var5, var8));
      Vector3f var11 = new Quaternionf(var1).mul(var10).getEulerAnglesZYX(new Vector3f());
      var0.setAngles(var11.x, var11.y, var11.z);
   }

   private static float k(float var0, float var1) {
      float var3 = 0.0F;

      for (float[] var7 : X) {
         if (var7[1] == var1) {
            float var8 = var0 - var7[0];
            float var9 = var8 < 0.0F ? 0.15F : 0.17F;
            if (Math.abs(var8) < var9) {
               var3 = Math.max(var3, (1.0F - k(Math.abs(var8) / var9)) * var7[2]);
            }
         }
      }

      return var3;
   }

   private static float k(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private static float k(float var0) {
      return var0 * var0 * (3.0F - 2.0F * var0);
   }
}
