package com.sixtyseven.emotes.choreography;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import org.joml.Vector3f;

public final class ChoreographyHelper5 {
   public static final float BPM = 145.0F;
   public static final long DURATION_MILLIS = 14371L;
   private static final float X = (float) (Math.PI / 180.0);
   private static final float[][] a = new float[][]{
      {0.0F, 180.0F, 8.0F, 12.0F, 0.0F},
      {0.267F, 197.0F, 11.0F, -12.0F, 0.0F},
      {0.533F, 185.0F, 18.0F, 10.0F, 0.0F},
      {0.8F, 180.0F, 24.0F, -7.0F, 0.0F},
      {0.933F, 195.0F, 28.0F, -5.0F, -2.0F},
      {1.2F, 268.0F, 27.0F, 0.0F, -3.0F},
      {1.467F, 342.0F, 25.0F, 2.0F, -3.0F},
      {1.733F, 360.0F, 12.0F, 1.0F, -2.0F},
      {2.0F, 350.0F, 4.0F, 0.0F, 4.0F},
      {2.267F, 354.0F, 5.0F, 0.0F, 7.0F},
      {2.533F, 360.0F, 11.0F, 0.0F, 3.0F},
      {2.8F, 360.0F, 9.0F, -6.0F, 0.0F},
      {3.067F, 360.0F, 3.0F, -13.0F, -4.0F},
      {3.333F, 365.0F, 7.0F, -3.0F, -7.0F},
      {3.6F, 417.0F, 20.0F, 6.0F, -3.0F},
      {3.867F, 486.0F, 26.0F, 3.0F, 0.0F},
      {4.133F, 534.0F, 21.0F, 0.0F, 0.0F},
      {4.4F, 540.0F, 7.0F, 0.0F, 0.0F},
      {4.667F, 540.0F, 4.0F, 0.0F, 0.0F}
   };
   private static final float[][] k = new float[][]{
      {4.933F, 5.267F, 5.567F}, {6.6F, 6.933F, 7.267F}, {11.333F, 11.667F, 12.033F}, {13.067F, 13.433F, 13.767F}
   };
   private static final float[][] l = new float[][]{
      {5.767F, 6.133F, 6.433F}, {7.433F, 7.767F, 8.067F}, {12.167F, 12.567F, 12.9F}, {13.867F, 14.267F, 14.6F}
   };
   private static final float[][] b = new float[][]{
      {0.0F, 0.0F},
      {4.433F, 0.0F},
      {4.8F, 0.13F},
      {7.9F, 0.13F},
      {8.267F, 0.42F},
      {8.533F, 0.68F},
      {8.933F, 0.82F},
      {9.333F, 0.92F},
      {9.733F, 1.0F},
      {10.133F, 0.91F},
      {10.467F, 0.35F},
      {10.9F, 0.22F},
      {11.3F, 0.13F},
      {14.371F, 0.13F}
   };

   private ChoreographyHelper5() {
   }

   public static void m$0(BipedEntityModel<?> var0, float var1, float var2) {
      if (Float.isFinite(var1) && Float.isFinite(var2) && !(var2 <= 0.0F)) {
         var2 = Math.clamp(var2, 0.0F, 1.0F);
         float var3 = Math.clamp(var1, 0.0F, 14.371F);
         float var4 = k(Math.clamp((var3 - 4.35F) / 0.4F, 0.0F, 1.0F));
         float var5 = k(k, var3);
         float var6 = k(l, var3);
         float var7 = k(b, var3, 1);
         float var8 = ChoreographyHelper16.m$0(var3) * var4;
         float var9 = var5 - var6;
         float var10 = 2.2F * var9 + 0.16F * var4 * (float)Math.sin((var3 - 4.6F) * Math.PI * 145.0 / 60.0);
         float var11 = (0.6F + 0.65F * var8 + 0.65F * var7) * var4;
         float var12 = (0.4F + 0.8F * var7 - 0.38F * var8 + 0.94F * var5) * var4;
         float var13 = (0.4F + 0.8F * var7 - 0.38F * var8 + 0.94F * var6) * var4;
         float var14 = (7.0F + 12.0F * var7) * (float) (Math.PI / 180.0) * var4;
         float var15 = var3 < 1.0F ? (float)Math.sin(var3 * Math.PI * 4.0) * 0.25F : 0.0F;
         k(
            var0.rightLeg,
            -var12 * 0.6F - var11 / 12.0F + var15,
            -(6.0F * var4 + 20.0F * var5) * (float) (Math.PI / 180.0),
            var14 + 0.4F * var5 + 0.18F * var9,
            var2
         );
         k(
            var0.leftLeg,
            -var13 * 0.6F - var11 / 12.0F - var15,
            (6.0F * var4 + 20.0F * var6) * (float) (Math.PI / 180.0),
            -var14 - 0.4F * var6 + 0.18F * var9,
            var2
         );
         float var16 = (9.0F * var4 + 11.0F * var7 + 6.0F * var8) * (float) (Math.PI / 180.0);
         float var17 = -7.0F * var9 * (float) (Math.PI / 180.0);
         float var18 = (3.0F * var9 + 0.7F * var8) * (float) (Math.PI / 180.0);
         k(var0.body, var16, var17, var18, var2);
         Vector3f var19 = new Vector3f(0.0F, -12.0F, 0.0F)
            .rotateX(var0.body.pitch)
            .rotateY(var0.body.yaw)
            .rotateZ(var0.body.roll)
            .add(0.0F, 12.0F, 0.0F);
         var0.body.originX = var0.body.originX + var19.x;
         var0.body.originY = var0.body.originY + var19.y;
         var0.body.originZ = var0.body.originZ + var19.z;
         var0.head.originX = var0.head.originX + var19.x;
         var0.head.originY = var0.head.originY + var19.y;
         var0.head.originZ = var0.head.originZ + var19.z;
         k(var0.rightArm, -5.0F, var0.body);
         k(var0.leftArm, 5.0F, var0.body);
         float var20 = k(a, var3, 2) * (float) (Math.PI / 180.0);
         float var21 = k(a, var3, 3) * (float) (Math.PI / 180.0);
         k(
            var0.rightArm,
            var21 + (0.04F + 0.09F * var8) * var4,
            -0.06F * var5,
            var20 + 0.13F * var5 + 0.03F * var7,
            var2
         );
         k(
            var0.leftArm,
            -var21 + (0.04F + 0.09F * var8) * var4,
            0.06F * var6,
            -var20 - 0.13F * var6 - 0.03F * var7,
            var2
         );
         ChoreographyHelper3.m$0(
            var0, (-0.06F - 0.13F * var5) * var2, (-0.06F - 0.13F * var6) * var2, var12 * var2, var13 * var2
         );
         k(
            var0.head,
            (-2.0F * var4 - 2.0F * var8) * (float) (Math.PI / 180.0),
            (12.0F * var5 - 10.0F * var6) * (float) (Math.PI / 180.0),
            k(a, var3, 4) * (float) (Math.PI / 180.0) - var18 * 0.4F,
            var2
         );
         float var22 = k(a, var3, 1) - 180.0F + 8.0F * var9;
         float var23 = (float)Math.IEEEremainder(var22 * (float) (Math.PI / 180.0), Math.PI * 2);
         k(var0.getRootPart(), 0.0F, var23, 0.0F, var2);
         var0.getRootPart().originX += var10 * var2;
         var0.getRootPart().originZ += var11 * var2;
         float var24 = Math.max(k(var0.rightLeg, var12 * var2), k(var0.leftLeg, var13 * var2));
         var0.getRootPart().originY += 24.0F - var24;
      }
   }

   private static void k(ModelPart var0, float var1, ModelPart var2) {
      Vector3f var3 = new Vector3f(var1, -10.0F, 0.0F)
         .rotateX(var2.pitch)
         .rotateY(var2.yaw)
         .rotateZ(var2.roll)
         .add(0.0F, 12.0F, 0.0F);
      var0.originX = var0.originX + (var3.x - var1);
      var0.originY = var0.originY + (var3.y - 2.0F);
      var0.originZ = var0.originZ + var3.z;
   }

   private static float k(ModelPart var0, float var1) {
      float var3 = -Float.MAX_VALUE;
      Vector3f var4 = new Vector3f();
      byte var5 = -1;

      label24:
      while (var5 <= 1) {
         for (byte var6 = -1; var6 <= 1; var6 += 2) {
            var4.set(var5 * 2.0F, 6.0F, var6 * 2.0F)
               .rotateX(var1)
               .add(0.0F, 6.0F, 0.0F)
               .rotateX(var0.pitch)
               .rotateY(var0.yaw)
               .rotateZ(var0.roll)
               .add(var0.originX, var0.originY, var0.originZ);
            var3 = Math.max(var3, var4.y);
            if (false) {
               continue label24;
            }
         }

         var5 += 2;
      }

      return var3;
   }

   private static float k(float[][] var0, float var1) {
      for (float[] var6 : var0) {
         if (var1 >= var6[0] && var1 <= var6[2]) {
            return var1 < var6[1]
               ? k((var1 - var6[0]) / (var6[1] - var6[0]))
               : 1.0F - k((var1 - var6[1]) / (var6[2] - var6[1]));
         }
      }

      return 0.0F;
   }

   private static float k(float[][] var0, float var1, int var2) {
      if (var1 <= var0[0][0]) {
         return var0[0][var2];
      } else {
         for (int var4 = 1; var4 < var0.length; var4++) {
            if (var1 <= var0[var4][0]) {
               float[] var5 = var0[var4 - 1];
               float[] var6 = var0[var4];
               return k(var5[var2], var6[var2], k((var1 - var5[0]) / (var6[0] - var5[0])));
            }
         }

         return var0[var0.length - 1][var2];
      }
   }

   private static float k(float var0) {
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float k(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private static void k(ModelPart var0, float var1, float var2, float var3, float var4) {
      var0.pitch = k(var0.pitch, var1, var4);
      var0.yaw = k(var0.yaw, var2, var4);
      var0.roll = k(var0.roll, var3, var4);
   }
}
