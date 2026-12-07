package com.sixtyseven.emotes.choreography;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;

public final class ChoreographyHelper14 {
   public static final long DURATION_MILLIS = 15045L;
   public static final float MUSIC_BPM = 146.0F;
   public static final float HOP_SECONDS = 0.36666667F;
   public static final float SPIN_START_SECONDS = 13.166667F;
   private static final float X = 14.7F;
   private static final float l = (float) (Math.PI * 2);
   private static final float b = (float) (Math.PI / 180.0);
   private static final float[][] k = new float[][]{
      {4.2F, -86.0F, -79.0F, -5.0F, -3.0F, 10.0F},
      {7.3F, -94.0F, -86.0F, -7.0F, -6.0F, 11.0F},
      {7.8F, -96.0F, -88.0F, -8.0F, -7.0F, 11.0F},
      {8.7F, -99.0F, -91.0F, -9.0F, -8.0F, 12.0F},
      {6.1F, -92.0F, -85.0F, -6.0F, -4.0F, 11.0F},
      {2.4F, -83.0F, -77.0F, -2.0F, 1.0F, 10.0F},
      {0.3F, -77.0F, -72.0F, 2.0F, 4.0F, 9.0F},
      {0.0F, -76.0F, -70.0F, 3.0F, 5.0F, 9.0F},
      {0.0F, -76.0F, -70.0F, 3.0F, 5.0F, 9.0F},
      {0.16F, -78.0F, -72.0F, 1.0F, 3.0F, 9.0F},
      {1.7F, -81.0F, -75.0F, -2.0F, 0.0F, 10.0F}
   };

   private ChoreographyHelper14() {
   }

   public static void m$0(BipedEntityModel<?> var0, float var1, float var2) {
      if (Float.isFinite(var1) && Float.isFinite(var2) && !(var2 <= 0.0F)) {
         var2 = Math.clamp(var2, 0.0F, 1.0F);
         float var3 = Math.max(0.0F, var1) * 30.0F;
         float var4 = k(var3, 0);
         float var5 = k(var3, 1) * (float) (Math.PI / 180.0);
         float var6 = k(var3, 2) * (float) (Math.PI / 180.0);
         float var7 = k(var3, 3) * (float) (Math.PI / 180.0);
         float var8 = k(var3, 4) * (float) (Math.PI / 180.0);
         float var9 = k(var3, 5) * (float) (Math.PI / 180.0);
         k(var0.rightLeg, var5 + 0.034906585F, var9, 0.02617994F, var2);
         k(var0.leftLeg, var5 - 0.034906585F, -var9, -0.02617994F, var2);
         k(var0.rightArm, var6 + 0.05235988F, (float) (-Math.PI / 20), 0.13962634F, var2);
         k(var0.leftArm, var6, (float) (Math.PI / 20), -0.13962634F, var2);
         k(var0.body, var7, 0.0F, 0.0F, var2);
         k(var0.head, var8, -0.034906585F, 0.0F, var2);
         float var10 = 12.0F * (float)Math.cos(var0.body.pitch);
         float var11 = 12.0F * (float)Math.sin(var0.body.pitch);
         var0.rightLeg.originY = k(var0.rightLeg.originY, var10, var2);
         var0.leftLeg.originY = k(var0.leftLeg.originY, var10, var2);
         var0.rightLeg.originZ = k(var0.rightLeg.originZ, var11, var2);
         var0.leftLeg.originZ = k(var0.leftLeg.originZ, var11, var2);
         float var12 = Math.max(k(var0.rightLeg), k(var0.leftLeg));
         var0.getRootPart().originY += 24.0F - var12 - (var4 + 0.12F) * var2;
         var0.getRootPart().originZ += 1.1F * var2;
         var0.getRootPart().pitch = k(var0.getRootPart().pitch, 0.0F, var2);
         var0.getRootPart().roll = k(var0.getRootPart().roll, 0.0F, var2);
         float var13 = Math.clamp((var1 - 13.166667F) / 1.5333328F, 0.0F, 1.0F);
         float var14 = -31.415928F * k(var13);
         float var15 = (float)Math.IEEEremainder(var14, (float) (Math.PI * 2));
         var0.getRootPart().yaw = k(var0.getRootPart().yaw, var15, var2);
      }
   }

   private static float k(ModelPart var0) {
      float var1 = (float)Math.sin(var0.pitch);
      float var2 = (float)Math.cos(var0.pitch);
      float var3 = (float)Math.sin(var0.yaw);
      float var4 = (float)Math.cos(var0.yaw);
      float var5 = (float)Math.sin(var0.roll);
      float var6 = (float)Math.cos(var0.roll);
      float var7 = var5 * var4;
      float var8 = var5 * var3 * var1 + var6 * var2;
      float var9 = var5 * var3 * var2 - var6 * var1;
      return var0.originY + 2.0F * Math.abs(var7) + Math.max(0.0F, 12.0F * var8) + 2.0F * Math.abs(var9);
   }

   private static float k(float var0, int var1) {
      int var2 = (int)Math.floor(var0);
      float var3 = var0 - var2;
      int var4 = Math.floorMod(var2, k.length);
      float var5 = k[(var4 + k.length - 1) % k.length][var1];
      float var6 = k[var4][var1];
      float var7 = k[(var4 + 1) % k.length][var1];
      float var8 = k[(var4 + 2) % k.length][var1];
      float var9 = k(var6 - var5, var7 - var6);
      float var10 = k(var7 - var6, var8 - var7);
      float var11 = var3 * var3;
      float var12 = var11 * var3;
      return (2.0F * var12 - 3.0F * var11 + 1.0F) * var6
         + (var12 - 2.0F * var11 + var3) * var9
         + (-2.0F * var12 + 3.0F * var11) * var7
         + (var12 - var11) * var10;
   }

   private static float k(float var0, float var1) {
      return var0 * var1 <= 0.0F ? 0.0F : 2.0F * var0 * var1 / (var0 + var1);
   }

   private static void k(ModelPart var0, float var1, float var2, float var3, float var4) {
      var0.pitch = k(var0.pitch, var1, var4);
      var0.yaw = k(var0.yaw, var2, var4);
      var0.roll = k(var0.roll, var3, var4);
   }

   private static float k(float var0) {
      return var0 * var0 * var0 * (var0 * (var0 * 6.0F - 15.0F) + 10.0F);
   }

   private static float k(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }
}
