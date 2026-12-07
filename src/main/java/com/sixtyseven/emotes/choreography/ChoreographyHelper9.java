package com.sixtyseven.emotes.choreography;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;

public final class ChoreographyHelper9 {
   public static final float BPM = 98.0F;
   public static final long DURATION_MILLIS = 14419L;
   private static final float X = (float) (Math.PI / 180.0);
   private static final ChoreographyHelper9.NestedLA k = ChoreographyHelper9.NestedLA.m$0(
      3,
      "0.000 -8 0 20\n0.400 -5 0 16\n0.767 -12 -4 20\n1.100 -6 0 14\n1.433 -4 0 12\n1.800 -12 -5 20\n2.000 -22 -8 27\n2.200 -48 -15 35\n2.433 -22 -8 20\n2.700 -58 -15 30\n2.933 -43 -8 28\n3.100 -27 -12 25\n3.333 -42 -15 42\n3.533 -18 -5 28\n3.733 -4 0 10\n4.067 -10 -5 18\n4.333 -12 -8 21\n4.600 -24 -10 64\n4.800 -22 -8 70\n5.000 -26 -10 66\n5.233 -24 -8 71\n5.533 -18 -8 55\n5.767 -12 -4 29\n6.067 -5 0 13\n6.233 -15 -10 8\n6.400 -65 -45 -8\n6.567 -115 -10 15\n6.733 -35 -8 12\n6.933 -8 0 13\n7.167 -12 -4 9\n7.400 -10 0 14\n7.633 -45 -20 10\n7.767 -95 -12 12\n7.933 -74 -34 -8\n8.033 -72 -28 12\n8.200 -139 -6 24\n8.400 -153 0 20\n8.667 -151 0 19\n9.100 -150 -3 22\n9.400 -151 0 18\n9.767 -148 -4 22\n10.133 -145 -4 22\n10.367 -131 -5 26\n10.567 -48 -8 25\n10.733 -28 -8 22\n10.933 -48 -15 37\n11.167 -45 -12 35\n11.400 -65 -10 20\n11.600 -56 -4 17\n11.800 -34 -10 13\n12.033 -93 -33 -6\n12.200 -83 -36 -8\n12.433 -40 -25 -8\n12.667 -30 -15 5\n12.867 -56 -5 12\n13.033 -100 -8 15\n13.200 -76 -5 15\n13.400 -8 0 17\n13.733 -14 -5 23\n14.067 -9 -5 20\n14.167 -38 -15 15\n14.300 -116 -8 25\n14.419 -122 -5 25\n"
   );
   private static final ChoreographyHelper9.NestedLA a = ChoreographyHelper9.NestedLA.m$0(
      3,
      "0.000 -10 0 -23\n0.400 -5 0 -16\n0.767 -4 0 -12\n1.100 -8 3 -16\n1.433 -7 0 -15\n1.800 -16 5 -22\n2.033 -36 12 -26\n2.200 -62 18 -30\n2.433 -35 10 -20\n2.700 -60 18 -35\n2.933 -36 10 -34\n3.100 -28 8 -33\n3.333 -46 14 -42\n3.567 -38 8 -22\n3.767 -4 0 -10\n4.067 -7 0 -16\n4.300 -18 5 -16\n4.433 -65 38 8\n4.600 -140 8 -25\n4.767 -82 12 -65\n4.933 -20 10 -35\n5.067 -66 38 8\n5.200 -138 8 -25\n5.400 -60 10 -58\n5.567 -15 5 -22\n5.700 -62 38 10\n5.867 -115 8 -16\n6.033 -73 10 -20\n6.167 -8 0 -15\n6.400 -14 8 -20\n6.667 -13 5 -22\n6.800 -53 12 -25\n7.000 -118 12 -18\n7.200 -80 43 10\n7.400 -90 5 -6\n7.633 -92 0 -6\n7.833 -93 2 -8\n8.000 -48 30 10\n8.233 -24 18 11\n8.500 -23 20 12\n8.900 -24 20 12\n9.300 -23 20 12\n9.467 -65 30 8\n9.633 -90 40 10\n9.767 -94 25 -8\n9.967 -57 4 -65\n10.100 -61 8 -53\n10.267 -90 42 10\n10.433 -55 10 -48\n10.633 -18 4 -20\n10.867 -30 8 -30\n11.067 -42 12 -40\n11.267 -48 8 -34\n11.467 -67 5 -20\n11.600 -55 4 -17\n11.800 -34 10 -13\n12.033 -93 33 6\n12.200 -83 36 8\n12.433 -40 25 8\n12.667 -30 15 -5\n12.867 -56 5 -12\n13.033 -100 8 -15\n13.200 -76 5 -15\n13.400 -8 0 -17\n13.733 -14 5 -23\n14.067 -9 5 -20\n14.167 -38 15 -15\n14.300 -116 8 -25\n14.419 -122 5 -25\n"
   );
   private static final ChoreographyHelper9.NestedLA b = ChoreographyHelper9.NestedLA.m$0(
      6,
      "0.000 0 0 -3 -4 -3 -12\n0.400 0 0 -1 -2 0 -3\n0.767 1 -2 3 -4 2 6\n1.100 0 0 0 -2 0 1\n1.433 1 2 -3 -2 -2 -4\n1.800 2 0 2 -3 2 4\n2.200 2 -3 -3 -5 2 -5\n2.433 1 0 0 -2 0 0\n2.700 2 3 2 -4 -2 4\n3.100 0 -2 -3 -5 3 -6\n3.433 1 2 3 -6 -3 6\n3.767 0 0 0 -3 0 0\n4.233 1 0 -1 -2 0 -2\n4.633 3 -6 -4 -5 4 -5\n4.933 2 4 4 -3 -4 3\n5.233 3 -5 -4 -4 4 -5\n5.533 2 5 4 -3 -3 5\n5.867 2 -5 -5 -5 5 -7\n6.167 1 0 0 -4 0 0\n6.533 1 7 6 -6 -5 7\n6.800 1 0 0 -3 0 0\n7.100 2 -7 -6 -5 4 -6\n7.433 3 -3 -3 -5 2 -4\n7.800 3 4 4 -6 -3 4\n8.233 -2 -4 -3 -8 3 -5\n8.533 -3 -6 -5 -6 -15 -5\n8.767 -4 -8 -6 -5 -25 -6\n9.067 0 -5 -3 -4 -24 -5\n9.300 -4 -8 -6 -6 -24 -6\n9.633 -1 -5 -3 -5 -22 -4\n9.933 -4 -7 -5 -6 -24 -6\n10.267 -1 -5 -2 -4 -21 -3\n10.467 1 0 0 -3 -12 0\n10.667 2 5 1 -3 16 0\n10.933 3 8 2 -4 20 2\n11.167 2 6 1 -4 22 2\n11.400 1 3 -2 -5 15 -4\n11.600 1 0 0 -4 0 0\n12.033 -3 -2 -2 -7 2 -4\n12.300 5 0 2 -1 0 2\n12.600 5 0 0 1 0 0\n12.967 -2 0 -2 -5 0 -3\n13.267 2 0 2 -2 0 4\n13.500 1 -3 -4 -4 3 -7\n13.833 1 3 4 -4 -3 5\n14.067 0 0 0 -3 0 0\n14.300 3 0 1 -5 0 1\n14.419 2 0 0 -4 0 0\n"
   );
   private static final ChoreographyHelper9.NestedLA B = ChoreographyHelper9.NestedLA.m$0(
      10,
      "0.000 0 -3 1 0 3 -1 0 0 0 0\n0.400 -3 -2 0 2 2 0 0 0 -0.2 0\n0.767 2 -2 0 -3 2 0 0 0 0.2 0\n1.100 -2 -2 0 1 2 0 0 0 0 0\n1.433 0 -3 1 -12 4 -3 0 0.9 -0.3 0\n1.667 -8 -3 2 0 3 -1 0.5 0 0.2 0\n1.900 0 -3 0 -6 3 -1 0 0.4 -0.2 0\n2.200 -5 -4 2 1 4 -2 0.2 0 -0.2 0\n2.433 1 -3 1 -4 3 -1 0 0.2 0.2 0\n2.700 -3 -3 1 1 3 -1 0 0 0 0\n3.100 1 -3 1 -3 3 -1 0 0 0.2 0\n3.433 -3 -3 1 1 3 -1 0 0 -0.2 0\n3.767 0 -3 1 0 3 -1 0 0 0 0\n4.267 0 -4 2 -4 5 -3 0 0.3 0 0\n4.567 0 -5 3 -14 7 -17 0 1.2 0.3 0\n4.800 -7 -8 9 -2 8 -14 0 0 0.7 0\n5.033 -3 -8 13 -8 8 -9 0 0 -0.5 0\n5.300 -9 -8 8 -2 8 -14 0 0 0.6 0\n5.600 -2 -8 14 -8 8 -9 0 0 -0.5 0\n5.900 -8 -8 9 -2 8 -14 0 0 0.6 0\n6.200 -2 -8 13 -7 8 -9 0 0 -0.5 0\n6.500 -8 -8 9 -2 8 -14 0 0 0.6 0\n6.800 -2 -6 10 -8 6 -10 0 0 -0.3 0\n7.033 0 -4 4 -17 5 -8 0 1.4 0.2 0\n7.267 -8 -3 1 -2 3 -1 0.4 0 0 0\n7.433 -3 -3 1 2 3 -1 0 0 -0.2 0\n7.767 2 -3 1 -4 3 -1 0 0 0.2 0\n8.067 -3 -3 1 0 3 -1 0 0 0 0\n8.333 -5 0 1 0 4 -1 0.2 0 0 0\n8.567 -13 -5 2 -8 4 -2 0 0 -0.5 0.5\n8.767 -21 -3 2 -15 5 -2 0 0 -0.8 0.8\n9.033 -8 -3 2 -5 5 -2 0 0 -0.3 0.4\n9.300 -22 -3 2 -16 5 -2 0 0 -0.8 0.8\n9.600 -9 -3 2 -6 5 -2 0 0 -0.3 0.4\n9.933 -22 -3 2 -16 5 -2 0 0 -0.8 0.8\n10.233 -9 -3 2 -6 5 -2 0 0 -0.3 0.4\n10.467 -6 -4 2 -10 5 -3 0 0.5 0 0.3\n10.733 -10 -8 3 8 8 -4 0.8 0 -0.4 0.6\n10.933 5 -5 2 23 6 -5 0 1.7 -0.3 1\n11.133 -10 -4 4 32 8 -6 0 2.1 0 1.6\n11.333 16 -5 3 -9 4 -3 1.2 0 0.3 2.1\n11.567 -4 -3 1 0 3 -1 0 0 0 2.5\n11.800 0 -3 1 9 3 -1 0 0.6 0.1 2.8\n12.033 11 -3 2 -5 3 -1 0.8 0 -0.2 3.3\n12.233 -6 -3 1 1 3 -1 0 0 0 3.8\n12.433 -4 -3 1 12 3 -2 0 0.9 0.2 4.3\n12.667 10 -3 2 -4 3 -1 0.7 0 -0.2 4.7\n12.867 -4 -3 1 8 3 -1 0 0.5 0.1 5\n13.067 -3 -3 1 0 3 -1 0 0 0 5.2\n13.267 -3 -5 5 -12 8 -16 0 1 0.4 5.2\n13.500 -7 -8 9 -2 8 -14 0 0 0.6 5.2\n13.800 -2 -8 14 -7 8 -9 0 0 -0.5 5.2\n14.067 -6 -8 10 -3 8 -13 0 0 0.4 5.2\n14.300 -8 -6 8 -8 6 -8 0 0 0 5.2\n14.419 -5 -6 8 -5 6 -8 0 0 0 5.2\n"
   );
   private static final ChoreographyHelper9.NestedLA O = ChoreographyHelper9.NestedLA.m$0(
      1,
      "0.000 0\n8.267 0\n8.500 12\n8.733 36\n10.367 36\n10.533 50\n10.733 98\n10.933 172\n11.133 219\n11.333 287\n11.567 360\n14.419 360\n"
   );
   private static final ChoreographyHelper9.NestedLA l = ChoreographyHelper9.NestedLA.m$0(
      4,
      "0.000 -18 -20 8 8\n1.100 -15 -15 6 6\n1.433 -15 -15 5 20\n1.800 -20 -25 18 8\n2.200 -80 -90 12 8\n2.433 -50 -65 8 12\n2.700 -95 -95 10 10\n3.100 -65 -55 10 8\n3.333 -70 -75 8 10\n3.767 -12 -12 8 8\n4.333 -15 -35 10 10\n4.600 -22 -118 12 25\n4.800 -15 -55 18 10\n5.067 -18 -90 10 20\n5.200 -20 -118 18 10\n5.400 -18 -60 12 16\n5.567 -20 -25 10 20\n5.867 -20 -112 20 10\n6.167 -18 -18 10 16\n6.400 -95 -22 12 16\n6.567 -110 -20 18 10\n6.800 -20 -55 10 15\n7.033 -18 -112 8 28\n7.200 -20 -95 18 10\n7.433 -18 -18 10 10\n7.767 -75 -20 12 12\n7.933 -85 -40 12 12\n8.200 -112 -75 8 8\n8.500 -118 -70 18 15\n8.767 -118 -70 40 34\n9.033 -118 -70 18 16\n9.300 -118 -70 40 34\n9.600 -118 -50 18 16\n9.933 -116 -70 40 34\n10.233 -112 -40 18 16\n10.467 -95 -70 20 20\n10.733 -55 -40 24 18\n10.933 -70 -65 12 35\n11.133 -65 -60 15 45\n11.333 -75 -65 32 15\n11.600 -80 -80 12 12\n11.800 -65 -65 10 20\n12.033 -100 -100 22 12\n12.433 -80 -80 12 24\n12.667 -55 -55 22 12\n13.033 -100 -100 12 12\n13.400 -20 -20 15 20\n13.733 -20 -20 20 12\n14.067 -20 -20 12 20\n14.300 -108 -108 20 20\n14.419 -108 -108 15 15\n"
   );

   private ChoreographyHelper9() {
   }

   public static void m$0(BipedEntityModel<?> var0, float var1, float var2) {
      if (Float.isFinite(var1) && Float.isFinite(var2) && !(var2 <= 0.0F)) {
         float var3 = Math.clamp(var2, 0.0F, 1.0F);
         float var4 = Math.clamp(var1, 0.0F, 14.419F);
         k(var0.rightArm, k, 0, var4, var3);
         k(var0.leftArm, a, 0, var4, var3);
         k(var0.body, b, 0, var4, var3);
         k(var0.head, b, 3, var4, var3);
         k(var0.rightLeg, B, 0, var4, var3);
         k(var0.leftLeg, B, 3, var4, var3);
         float var5 = k(var0.rightArm, l.at(var4, 0), var3, true);
         float var6 = k(var0.leftArm, l.at(var4, 1), var3, true);
         float var7 = k(var0.rightLeg, l.at(var4, 2), var3, false);
         float var8 = k(var0.leftLeg, l.at(var4, 3), var3, false);
         ChoreographyHelper3.m$0(var0, var5, var6, var7, var8);
         var0.rightLeg.originY = var0.rightLeg.originY - B.at(var4, 6) * var3;
         var0.leftLeg.originY = var0.leftLeg.originY - B.at(var4, 7) * var3;
         float var9 = b.at(var4, 0) * (float) (Math.PI / 180.0) * var3;
         float var10 = b.at(var4, 1) * (float) (Math.PI / 180.0) * var3;
         float var11 = b.at(var4, 2) * (float) (Math.PI / 180.0) * var3;
         k(var0.body, var9, var10, var11);
         k(var0.head, var9, var10, var11);
         k(var0.rightArm, var9, var10, var11);
         k(var0.leftArm, var9, var10, var11);
         ModelPart var12 = var0.getRootPart();
         var12.originX = var12.originX + B.at(var4, 8) * var3;
         var12.originZ = var12.originZ + B.at(var4, 9) * var3;
         var12.yaw = var12.yaw + (float)Math.IEEEremainder(O.at(var4, 0), 360.0) * (float) (Math.PI / 180.0) * var3;
         float var13 = Math.max(k(var0.rightLeg, var7), k(var0.leftLeg, var8));
         var12.originY += (24.0F - var13) * var3;
         float var14 = (var4 - 0.5F) * 98.0F / 60.0F;
         float var15 = (float)(1.0 - Math.cos(var14 * Math.PI * 2.0));
         var12.originY -= var15 * (var4 < 4.4F ? 0.07F : 0.13F) * var3;
      }
   }

   private static void k(ModelPart var0, ChoreographyHelper9.NestedLA var1, int var2, float var3, float var4) {
      var0.pitch = var0.pitch + (var1.at(var3, var2) * (float) (Math.PI / 180.0) - var0.pitch) * var4;
      var0.yaw = var0.yaw + (var1.at(var3, var2 + 1) * (float) (Math.PI / 180.0) - var0.yaw) * var4;
      var0.roll = var0.roll + (var1.at(var3, var2 + 2) * (float) (Math.PI / 180.0) - var0.roll) * var4;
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

   private static float k(ModelPart var0, float var1, float var2, boolean var3) {
      float var4 = var1 * (float) (Math.PI / 180.0) * var2;
      float var5 = var3 ? 4.0F : 6.0F;
      var0.pitch = var0.pitch - (float)Math.atan2(6.0F * X(var4), var5 + 6.0F * k(var4));
      return var4;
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

      static ChoreographyHelper9.NestedLA m$0(int var0, String var1) {
         String[] var2 = var1.strip().split("\\R");
         float[][] var3 = new float[var2.length][var0 + 1];

         for (int var4 = 0; var4 < var2.length; var4++) {
            String[] var5 = var2[var4].strip().split("\\s+");
            if (var5.length != var0 + 1) {
               throw new IllegalArgumentException("Lush life key width: " + var2[var4]);
            }

            for (int var6 = 0; var6 < var5.length; var6++) {
               var3[var4][var6] = Float.parseFloat(var5[var6]);
               if (!Float.isFinite(var3[var4][var6])) {
                  throw new IllegalArgumentException("Nonfinite Lush life key");
               }
            }

            if (var4 > 0 && var3[var4][0] <= var3[var4 - 1][0]) {
               throw new IllegalArgumentException("Unordered Lush life keys");
            }
         }

         return new ChoreographyHelper9.NestedLA(var3);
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
