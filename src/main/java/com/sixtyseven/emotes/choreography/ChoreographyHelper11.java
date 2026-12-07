package com.sixtyseven.emotes.choreography;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;

public final class ChoreographyHelper11 {
   public static final float BPM = 128.4F;
   public static final float BEAT_OFFSET_SECONDS = 0.26F;
   public static final long DURATION_MILLIS = 13200L;
   private static final float k = (float) (Math.PI / 180.0);
   private static final ChoreographyHelper11.NestedLA l = ChoreographyHelper11.NestedLA.m$0(
      4,
      "-.56 -10 0 12 -18\n0 -30 -10 30 -55\n.45 -20 -5 18 -35\n1 -78 -28 12 -60\n1.25 -78 -28 12 -60\n1.65 -32 -12 30 -85\n2 -28 -8 58 -90\n2.28 -28 -8 58 -90\n2.75 -18 -5 24 -40\n3 -62 -35 -12 -95\n3.55 -65 -25 2 -70\n4 -100 -12 8 -12\n4.20 -100 -12 8 -12\n4.75 -52 -12 32 -110\n5 -30 -5 54 -125\n5.18 -30 -5 54 -125\n5.55 -82 -22 5 -25\n6 -35 -5 42 -115\n6.22 -35 -5 42 -115\n6.5 -52 -35 -12 -100\n7 -28 0 78 -80\n7.6 -28 0 78 -80\n8 -32 10 45 -60\n8.5 -80 -35 -8 -95\n9 -110 -12 18 -65\n9.5 -60 5 70 -35\n10 -15 12 45 -35\n10.5 -65 -35 -8 -100\n11 -95 -5 18 -80\n11.5 -38 10 65 -35\n12 -145 0 28 -40\n12.25 -150 0 22 -30\n12.75 -75 0 82 -28\n13 -25 0 65 -65\n13.35 -25 0 65 -65\n13.5 -58 -18 28 -105\n13.75 -20 0 70 -70\n14 -58 -18 28 -105\n14.18 -58 -18 28 -105\n14.5 -22 0 70 -65\n15 -50 -30 -8 -95\n15.5 -50 -30 -8 -95\n16 -42 -22 -10 -40\n16.65 -18 15 35 -25\n17 -60 -25 -8 -80\n17.5 -90 -20 10 -65\n18 -130 -5 30 -35\n18.6 -110 0 55 -20\n19 -30 8 65 -65\n19.6 -40 -15 30 -80\n20 -102 -10 10 -10\n20.18 -102 -10 10 -10\n20.5 -25 0 65 -120\n20.75 -25 0 65 -120\n21 -148 0 38 -15\n21.2 -148 0 38 -15\n21.5 -55 -25 -8 -105\n22 -65 -30 -12 -100\n22.25 -135 -8 48 -20\n22.5 -65 -30 -12 -100\n23 -25 0 85 -35\n23.4 -25 0 85 -35\n24 -70 -25 -8 -110\n24.5 -65 -20 4 -110\n25 -60 -15 8 -100\n25.5 -72 -5 20 -65\n26 -115 -12 38 -10\n26.35 -115 -12 38 -10\n27 -82 -12 20 -15\n27.7 -82 -12 20 -15\n"
   );
   private static final ChoreographyHelper11.NestedLA X = ChoreographyHelper11.NestedLA.m$0(
      4,
      "-.56 -10 0 -12 -18\n0 -15 5 -22 -25\n.5 -48 15 -28 -65\n1 -28 8 -42 -95\n1.4 -28 8 -42 -95\n2 -65 30 10 -90\n2.25 -65 30 10 -90\n2.75 -35 5 -30 -50\n3 -20 -10 -62 -65\n3.55 -62 20 -8 -55\n4 -95 12 -8 -18\n4.2 -95 12 -8 -18\n4.75 -62 8 -28 -90\n5 -35 5 -48 -115\n5.18 -35 5 -48 -115\n5.55 -78 18 -6 -30\n6 -28 -5 -55 -125\n6.22 -28 -5 -55 -125\n6.5 -90 5 -30 -65\n7 -125 0 -30 -25\n7.6 -125 0 -30 -25\n8 -70 25 5 -100\n8.5 -35 -10 -65 -35\n9 -20 -10 -50 -30\n9.5 -68 30 10 -95\n10 -112 8 -24 -70\n10.5 -58 -5 -70 -35\n11 -20 -10 -42 -35\n11.5 -65 25 5 -85\n12 -60 0 -78 -35\n12.5 -148 0 -25 -30\n13 -95 0 -65 -20\n13.35 -95 0 -65 -20\n13.5 -25 0 -70 -60\n13.75 -55 18 -28 -105\n14 -20 0 -70 -70\n14.18 -20 0 -70 -70\n14.5 -55 18 -28 -105\n15 -35 10 -45 -105\n15.5 -35 10 -45 -105\n16 -45 22 10 -35\n16.65 -15 -15 -35 -25\n17 -42 20 5 -60\n17.5 -65 20 -10 -80\n18 -95 15 -20 -60\n18.6 -138 0 -35 -25\n19 -90 -5 -70 -30\n19.6 -45 15 -25 -75\n20 -98 10 -10 -10\n20.18 -98 10 -10 -10\n20.5 -35 0 -55 -120\n20.75 -35 0 -55 -120\n21 -52 28 5 -100\n21.2 -52 28 5 -100\n21.5 -150 0 -35 -15\n21.7 -150 0 -35 -15\n22 -50 25 8 -100\n22.25 -50 25 8 -100\n22.5 -138 5 -48 -20\n23 -25 0 -85 -35\n23.4 -25 0 -85 -35\n24 -70 25 8 -110\n24.5 -65 20 -4 -110\n25 -60 15 -8 -100\n25.5 -30 10 -55 -80\n26 -22 5 -62 -95\n26.35 -22 5 -62 -95\n27 -18 10 -42 -100\n27.7 -18 10 -42 -100\n"
   );
   private static final ChoreographyHelper11.NestedLA a = ChoreographyHelper11.NestedLA.m$0(
      6,
      "-.56 0 0 0 0 0 0\n0 4 -8 -5 -8 12 4\n.5 1 0 3 -3 -5 -3\n1 -4 12 7 -8 -18 -6\n1.25 -4 12 7 -8 -18 -6\n2 6 -15 -9 3 20 7\n2.25 6 -15 -9 3 20 7\n3 -2 18 7 -10 -22 -5\n3.5 8 0 0 0 0 0\n4 16 -6 -3 -3 8 0\n4.2 16 -6 -3 -3 8 0\n5 -12 12 6 -14 -15 -5\n5.18 -12 12 6 -14 -15 -5\n5.55 12 -8 -4 0 10 2\n6 -10 -14 -7 -12 18 5\n6.22 -10 -14 -7 -12 18 5\n7 -6 15 12 -9 -24 -10\n7.6 -6 15 12 -9 -24 -10\n8 6 10 7 -4 -15 -5\n9 3 -15 -9 -8 18 5\n10 8 14 9 -4 -18 -6\n11 3 -12 -8 -8 16 5\n12 -5 -12 -8 -18 18 6\n12.5 -8 6 2 -20 -8 -2\n13 2 16 9 -5 -20 -7\n13.35 2 16 9 -5 -20 -7\n13.5 8 -12 -7 0 15 5\n13.75 -6 12 7 -10 -16 -5\n14 8 -12 -7 0 15 5\n14.18 8 -12 -7 0 15 5\n14.5 -6 12 7 -10 -16 -5\n15 -5 0 0 -10 20 -8\n15.5 -5 0 0 -10 20 -8\n16 26 -12 -10 8 18 6\n16.65 20 12 10 4 -18 -6\n17 30 16 8 12 -20 -6\n17.5 12 5 2 -3 -8 -2\n18 -14 -10 -6 -18 14 4\n18.6 -8 -16 -10 -12 20 7\n19 5 12 8 -5 -16 -6\n19.6 10 0 0 0 0 0\n20 20 -5 -4 2 8 0\n20.18 20 -5 -4 2 8 0\n20.5 -15 12 8 -15 -18 -6\n20.75 -15 12 8 -15 -18 -6\n21 -6 -18 -12 -12 25 8\n21.2 -6 -18 -12 -12 25 8\n21.5 -6 18 12 -12 -25 -8\n21.7 -6 18 12 -12 -25 -8\n22 12 0 0 0 0 0\n22.25 -5 -16 -10 -10 20 7\n22.5 -5 16 10 -10 -20 -7\n23 -10 0 0 -16 0 0\n23.4 -10 0 0 -16 0 0\n24 8 -18 -5 -6 35 2\n24.5 3 8 3 -8 25 -2\n25 0 8 3 -8 20 -2\n25.5 6 4 0 -8 10 0\n26 -5 -12 -9 -12 20 6\n26.35 -5 -12 -9 -12 20 6\n27 -3 -8 -6 -8 15 4\n27.7 -3 -8 -6 -8 15 4\n"
   );
   private static final ChoreographyHelper11.NestedLA B = ChoreographyHelper11.NestedLA.m$0(
      13,
      "-.56 0 0 0 0 0  0 0 0 0 0  0 0 0\n0 -8 -8 8 20 0  -5 8 -8 15 0  0 0 0\n.5 -18 12 6 28 1.5  0 -8 -4 12 0  1 0 .2\n1 0 -12 12 15 0  -10 12 -12 25 0  2 0 0\n1.3 0 -12 12 15 0  -10 12 -12 25 0  2 0 0\n2 -12 -12 10 28 0  0 12 -10 15 0  -2 0 0\n2.3 -12 -12 10 28 0  0 12 -10 15 0  -2 0 0\n3 0 -10 10 12 0  -22 10 -6 35 2  1 0 .2\n3.5 -12 -10 12 30 0  -12 10 -12 30 0  0 -1 0\n4 -12 -15 14 30 0  -4 12 -12 18 0  0 -1.8 0\n4.2 -12 -15 14 30 0  -4 12 -12 18 0  0 -1.8 0\n5 -2 -15 14 18 0  -24 8 -8 38 2.5  1 1.2 0\n5.18 -2 -15 14 18 0  -24 8 -8 38 2.5  1 1.2 0\n5.55 -15 -12 12 32 0  -10 12 -12 24 0  0 -1 0\n6 -28 -8 8 42 2.8  0 15 -14 18 0  -1 1.3 0\n6.22 -28 -8 8 42 2.8  0 15 -14 18 0  -1 1.3 0\n7 -2 -18 16 18 0  -2 18 -16 18 0  -1 .3 0\n7.6 -2 -18 16 18 0  -2 18 -16 18 0  -1 .3 0\n8 -18 18 6 30 1.8  0 -12 -6 15 0  2 0 .15\n8.5 10 -18 8 12 0  -6 15 -8 18 0  2.5 -.8 0\n9 0 10 6 15 0  -28 -15 -4 45 2.6  1.2 0 .3\n9.5 -6 -15 8 18 0  12 18 -8 12 0  -1.2 .8 0\n10 -32 15 4 48 2.5  0 -10 -6 15 0  -2 0 .4\n10.5 12 -18 8 12 0  -8 15 -8 20 0  -2 -.8 0\n11 0 12 6 15 0  -20 -15 -6 32 1.7  -.8 0 .15\n11.5 -5 -12 8 18 0  8 18 -8 10 0  .8 .5 0\n12 -10 -15 14 25 0  -10 15 -14 25 0  0 0 0\n12.5 -2 -10 8 10 0  -26 10 -4 40 2  1 0 .3\n13 -12 -15 14 28 0  -8 15 -14 20 0  2 0 0\n13.35 -12 -15 14 28 0  -8 15 -14 20 0  2 0 0\n13.5 -16 -12 12 35 0  -5 12 -12 16 0  -1 0 0\n13.75 -5 -12 12 16 0  -16 12 -12 35 0  1 0 0\n14 -16 -12 12 35 0  -5 12 -12 16 0  -1 0 0\n14.18 -16 -12 12 35 0  -5 12 -12 16 0  -1 0 0\n14.5 -5 -12 12 16 0  -16 12 -12 35 0  1 0 0\n15 -2 -5 4 10 0  -35 8 -4 55 3.5  0 0 0\n15.5 -2 -5 4 10 0  -35 8 -4 55 3.5  0 0 0\n16 -32 -18 22 70 0  -25 18 -22 60 0  -2 0 0\n16.65 -24 -18 22 58 0  -34 18 -22 72 0  2 0 0\n17 -28 -18 20 65 0  -28 18 -20 65 0  1 -1 0\n17.5 -18 -15 16 42 0  -18 15 -16 42 0  0 0 0\n18 -3 -12 12 15 0  -3 12 -12 15 0  -1 1 0\n18.6 -5 -10 10 15 0  -20 12 -6 30 1.5  -2 0 .2\n19 -24 -10 8 38 2  0 15 -10 15 0  1 0 0\n19.6 -12 -12 12 28 0  -12 12 -12 28 0  0 -.5 0\n20 -15 -18 18 36 0  -5 15 -14 20 0  0 -2 0\n20.18 -15 -18 18 36 0  -5 15 -14 20 0  0 -2 0\n20.5 0 -15 16 15 0  -40 8 -6 60 4  1 1.5 .25\n20.75 0 -15 16 15 0  -40 8 -6 60 4  1 1.5 .25\n21 -5 -18 18 16 0  -12 18 -18 30 0  -2 0 0\n21.2 -5 -18 18 16 0  -12 18 -18 30 0  -2 0 0\n21.5 -12 -18 18 30 0  -5 18 -18 16 0  2 0 0\n21.7 -12 -18 18 30 0  -5 18 -18 16 0  2 0 0\n22 -20 -12 12 45 0  -20 12 -12 45 0  0 0 0\n22.25 -8 -18 18 20 0  -20 18 -14 38 1  -1 0 .1\n22.5 -22 -18 14 40 1  -8 18 -18 20 0  1 0 .1\n23 -4 -20 20 18 0  -4 20 -20 18 0  0 0 0\n23.4 -4 -20 20 18 0  -4 20 -20 18 0  0 0 0\n24 -14 12 5 32 0  -10 -12 -5 25 0  0 0 0\n24.5 -28 -10 3 42 2.5  0 8 -3 12 0  0 0 .3\n25 0 -8 3 12 0  -28 10 -3 42 2.5  0 0 .3\n25.5 -15 -12 10 30 0  -15 12 -10 30 0  0 0 0\n26 -4 -18 18 15 0  -12 18 -14 28 0  -1 0 0\n26.35 -4 -18 18 15 0  -12 18 -14 28 0  -1 0 0\n27 -3 -12 12 14 0  -3 12 -12 14 0  0 0 0\n27.7 -3 -12 12 14 0  -3 12 -12 14 0  0 0 0\n"
   );
   private static final ChoreographyHelper11.NestedLA b = ChoreographyHelper11.NestedLA.m$0(
      1, "-.56 0\n23.4 0\n24 -25\n24.5 75\n25 220\n25.5 345\n26 360\n27.7 360\n"
   );

   private ChoreographyHelper11() {
   }

   public static void m$0(BipedEntityModel<?> var0, float var1, float var2) {
      if (Float.isFinite(var1) && Float.isFinite(var2) && !(var2 <= 0.0F)) {
         float var3 = Math.clamp(var2, 0.0F, 1.0F);
         float var4 = (Math.clamp(var1, 0.0F, 13.2F) - 0.26F) * 128.4F / 60.0F;
         k(var0.rightArm, l, 0, var4, var3);
         k(var0.leftArm, X, 0, var4, var3);
         k(var0.body, a, 0, var4, var3);
         k(var0.head, a, 3, var4, var3);
         k(var0.rightLeg, B, 0, var4, var3);
         k(var0.leftLeg, B, 5, var4, var3);
         float var5 = k(var0.rightArm, l.at(var4, 3), var3, true);
         float var6 = k(var0.leftArm, X.at(var4, 3), var3, true);
         float var7 = k(var0.rightLeg, B.at(var4, 3), var3, false);
         float var8 = k(var0.leftLeg, B.at(var4, 8), var3, false);
         ChoreographyHelper3.m$0(var0, var5, var6, var7, var8);
         var0.rightLeg.originY = var0.rightLeg.originY - B.at(var4, 4) * var3;
         var0.leftLeg.originY = var0.leftLeg.originY - B.at(var4, 9) * var3;
         float var9 = var0.body.pitch;
         float var10 = var0.body.yaw;
         float var11 = var0.body.roll;
         k(var0.body, var9, var10, var11);
         k(var0.head, var9, var10, var11);
         k(var0.rightArm, var9, var10, var11);
         k(var0.leftArm, var9, var10, var11);
         ModelPart var12 = var0.getRootPart();
         var12.originX = var12.originX + B.at(var4, 10) * var3;
         var12.originZ = var12.originZ + B.at(var4, 11) * var3;
         float var13 = b.at(var4, 0);
         var12.yaw += (var4 >= 26.0F ? var13 - 360.0F : var13) * (float) (Math.PI / 180.0) * var3;
         float var14 = Math.max(k(var0.rightLeg, var7), k(var0.leftLeg, var8));
         var12.originY = var12.originY + (24.0F - var14 - B.at(var4, 12) * var3);
      }
   }

   private static void k(ModelPart var0, ChoreographyHelper11.NestedLA var1, int var2, float var3, float var4) {
      var0.pitch = var0.pitch + (var1.at(var3, var2) * (float) (Math.PI / 180.0) - var0.pitch) * var4;
      var0.yaw = var0.yaw + (var1.at(var3, var2 + 1) * (float) (Math.PI / 180.0) - var0.yaw) * var4;
      var0.roll = var0.roll + (var1.at(var3, var2 + 2) * (float) (Math.PI / 180.0) - var0.roll) * var4;
   }

   private static float k(ModelPart var0, float var1, float var2, boolean var3) {
      float var4 = var1 * (float) (Math.PI / 180.0) * var2;
      var0.pitch = var0.pitch - (float)Math.atan2(6.0F * X(var4), (var3 ? 4 : 6) + 6.0F * k(var4));
      return var4;
   }

   private static void k(ModelPart var0, float var1, float var2, float var3) {
      float var4 = var0.originX;
      float var5 = var0.originY - 12.0F;
      float var6 = var0.originZ;
      float var7 = var5 * k(var1) - var6 * X(var1);
      float var8 = var5 * X(var1) + var6 * k(var1);
      float var9 = var4 * k(var2) + var8 * X(var2);
      float var10 = -var4 * X(var2) + var8 * k(var2);
      var0.originX = var9 * k(var3) - var7 * X(var3);
      var0.originY = 12.0F + var9 * X(var3) + var7 * k(var3);
      var0.originZ = var10;
   }

   private static float k(ModelPart var0, float var1) {
      float var3 = -Float.MAX_VALUE;
      int var4 = 0;

      while (var4 < 8) {
         float var5 = (var4 & 1) == 0 ? -2.0F : 2.0F;
         float var6 = (var4 & 2) == 0 ? 0.0F : 6.0F;
         float var7 = (var4 & 4) == 0 ? -2.0F : 2.0F;
         float var8 = var6 * k(var1) - var7 * X(var1);
         var7 = var6 * X(var1) + var7 * k(var1);
         var6 = 6.0F + var8;
         float var9 = var6 * k(var0.pitch) - var7 * X(var0.pitch);
         float var10 = var6 * X(var0.pitch) + var7 * k(var0.pitch);
         float var11 = var5 * k(var0.yaw) + var10 * X(var0.yaw);
         var3 = Math.max(var3, var0.originY + var11 * X(var0.roll) + var9 * k(var0.roll));
         var4++;
         if (false) {
            break;
         }
      }

      return var3;
   }

   private static float X(float var0) {
      return (float)Math.sin(var0);
   }

   private static float k(float var0) {
      return (float)Math.cos(var0);
   }

   private static final class NestedLA {
      private final float[][] k;
      private final float[][] X;

      private NestedLA(float[][] var1) {
         this.k = var1;
         this.X = new float[var1.length][var1[0].length];

         for (int var2 = 1; var2 < var1.length - 1; var2++) {
            float var3 = var1[var2][0] - var1[var2 - 1][0];
            float var4 = var1[var2 + 1][0] - var1[var2][0];

            for (int var5 = 1; var5 < var1[var2].length; var5++) {
               float var6 = (var1[var2][var5] - var1[var2 - 1][var5]) / var3;
               float var7 = (var1[var2 + 1][var5] - var1[var2][var5]) / var4;
               if (!(var6 * var7 <= 0.0F)) {
                  float var8 = 2.0F * var4 + var3;
                  float var9 = var4 + 2.0F * var3;
                  this.X[var2][var5] = (var8 + var9) / (var8 / var6 + var9 / var7);
               }
            }
         }
      }

      static ChoreographyHelper11.NestedLA m$0(int var0, String var1) {
         String[] var2 = var1.strip().split("\\R");
         float[][] var3 = new float[var2.length][var0 + 1];

         for (int var4 = 0; var4 < var2.length; var4++) {
            String[] var5 = var2[var4].strip().split("\\s+");
            if (var5.length != var0 + 1) {
               throw new IllegalArgumentException("Farex key width: " + var2[var4]);
            }

            for (int var6 = 0; var6 < var5.length; var6++) {
               var3[var4][var6] = Float.parseFloat(var5[var6]);
               if (!Float.isFinite(var3[var4][var6])) {
                  throw new IllegalArgumentException("Nonfinite Farex key");
               }
            }

            if (var4 > 0 && var3[var4][0] <= var3[var4 - 1][0]) {
               throw new IllegalArgumentException("Unordered Farex keys");
            }
         }

         return new ChoreographyHelper11.NestedLA(var3);
      }

      float at(float var1, int var2) {
         int var4 = var2 + 1;
         int var5 = this.k.length - 1;
         if (var1 <= this.k[0][0]) {
            return this.k[0][var4];
         } else if (var1 >= this.k[var5][0]) {
            return this.k[var5][var4];
         } else {
            int var6 = 0;
            int var7 = var5;

            while (var7 - var6 > 1) {
               int var8 = var6 + var7 >>> 1;
               if (this.k[var8][0] <= var1) {
                  var6 = var8;
               } else {
                  var7 = var8;
               }
            }

            float var12 = this.k[var7][0] - this.k[var6][0];
            float var9 = (var1 - this.k[var6][0]) / var12;
            float var10 = var9 * var9;
            float var11 = var10 * var9;
            return (2.0F * var11 - 3.0F * var10 + 1.0F) * this.k[var6][var4]
               + (var11 - 2.0F * var10 + var9) * var12 * this.X[var6][var4]
               + (-2.0F * var11 + 3.0F * var10) * this.k[var7][var4]
               + (var11 - var10) * var12 * this.X[var7][var4];
         }
      }
   }
}
