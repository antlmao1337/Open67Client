package com.sixtyseven.legacy.render;

import com.sixtyseven.legacy.module.impl.SpawnerBeamModule;
import com.sixtyseven.loader.contracts.SpawnerBeamContract;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class Beacon {
   private static final double X = Math.PI * 2;
   private static final int b = 12;
   private static final int k = 32;

   private Beacon() {
   }

   public static void render(
      Immediate var0, MatrixStack var1, Vec3d var2, SpawnerBeamModule var3, SpawnerBeamContract var4
   ) {
      var var6 = var3.scan.m$0();
      if (!var6.isEmpty()) {
         MinecraftClient var7 = MinecraftClient.getInstance();
         ClientWorld var8 = var7.world;
         if (var8 != null) {
            ArrayList<BlockPos> var9 = new ArrayList<>(var6.size());

            for (BlockPos var11 : var6) {
               if (var8.getChunkManager().isChunkLoaded(var11.getX() >> 4, var11.getZ() >> 4)
                  && var8.getBlockState(var11).isOf(Blocks.SPAWNER)) {
                  var9.add(var11);
               }
            }

            if (!var9.isEmpty()) {
               double var21 = System.nanoTime() % 1000000000000L / 1.0E9;
               double var12 = var3.animationSpeed.get();
               float var14 = var3.opacity.m$f() / 100.0F;
               float var15 = var3.glow.m$f() / 100.0F;
               VertexConsumer var16 = var0.getBuffer(RenderHelper2.FILL);
               Entry var17 = var1.peek();

               for (BlockPos var19 : var9) {
                  Beacon.BottomData var20 = k(var3, var21, var19, var4);
                  k(var16, var17, var2, var19, var3, var20, var21, var12, var14, var15);
                  if (var3.groundGlow.get()) {
                     k(var16, var17, var2, var19, var3, var20, var21, var12, var14);
                  }
               }

               var0.draw(RenderHelper2.FILL);

               for (BlockPos var23 : var9) {
                  Beacon.BottomData var24 = k(var3, var21, var23, var4);
                  k(var0, var1, var2, var23, var3, var24, var21, var12, var14);
                  if (var3.tracers.get()) {
                     RenderHelper10.m$0(
                        var23.getX() + 0.5,
                        var23.getY() + 0.5,
                        var23.getZ() + 0.5,
                        k(var24.bottom(), Math.round(var14 * 210.0F)),
                        1.25F,
                        0.0F
                     );
                  }
               }

               var0.draw(RenderHelper2.LINES);
            }
         }
      }
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      Vec3d var2,
      BlockPos var3,
      SpawnerBeamModule var4,
      Beacon.BottomData var5,
      double var6,
      double var8,
      float var10,
      float var11
   ) {
      double var13;
      double var15;
      double var19;
      double var21;
      double var23;
      double var25;
      double var27;
      byte var29;
      double var30;
      double var32;
      label34: {
         var13 = k(var3);
         var15 = var6 * var8;
         boolean var12 = false;
         double var17 = var4.pulse.get() ? 1.0 + Math.sin(var15 * (Math.PI * 2) * 0.55 + var13) * 0.085 : 1.0;
         var19 = var3.getX() + 0.5 - var2.x;
         var21 = var3.getZ() + 0.5 - var2.z;
         var23 = var3.getY() + 0.08 - var2.y;
         var25 = var23 + var4.height.get();
         var27 = var4.beamWidth.get() * 0.5 * var17;
         if (var4.style.is("Beacon")) {
            var29 = 4;
            var30 = Math.PI / 4;
            var32 = 0.0;
            if (!var12) {
               break label34;
            }
         }

         if (var4.style.is("Prism")) {
            var29 = 6;
            var30 = var15 * 0.55 + var13;
            var32 = 0.3;
            if (!var12) {
               break label34;
            }
         }

         var29 = 12;
         var30 = var15 * 0.28 + var13;
         var32 = 0.7;
      }

      if (var11 > 0.001F) {
         double var34 = var27 * (1.15 + var11 * 1.85);
         k(
            var0,
            var1,
            var19,
            var23,
            var21,
            var25,
            var34,
            Math.max(8, var29),
            var30 * 0.45,
            var32 * 0.35,
            var5.bottom(),
            var5.top(),
            var10 * var11 * 0.18F,
            var15 + var13,
            true
         );
      }

      k(
         var0,
         var1,
         var19,
         var23,
         var21,
         var25,
         var27,
         var29,
         var30,
         var32,
         var5.bottom(),
         var5.top(),
         var10 * 0.46F,
         var15 + var13,
         false
      );
      k(
         var0,
         var1,
         var19,
         var23,
         var21,
         var25,
         Math.max(0.09, var27 * 0.22),
         var4.style.is("Beacon") ? 4 : 8,
         -var30 * 0.65,
         -var32 * 0.45,
         k(var5.bottom(), 0.42F),
         k(var5.top(), 0.42F),
         var10 * 0.92F,
         var15 + var13 + 0.5,
         false
      );
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      int var12,
      double var13,
      double var15,
      int var17,
      int var18,
      float var19,
      double var20,
      boolean var22
   ) {
      if (!(var19 <= 0.001F) && !(var10 <= 0.001)) {
         for (int var24 = 0; var24 < 12; var24++) {
            float var25 = var24 / 12.0F;
            float var26 = (var24 + 1) / 12.0F;
            double var27 = MathHelper.lerp((double)var25, var4, var8);
            double var29 = MathHelper.lerp((double)var26, var4, var8);
            double var31 = var13 + var15 * var25;
            double var33 = var13 + var15 * var26;
            int var35 = k(var17, var18, var25);
            int var36 = k(var17, var18, var26);
            float var37 = 0.88F + 0.12F * (float)Math.sin(var20 * 3.1 + var25 * 15.0);
            float var38 = 0.88F + 0.12F * (float)Math.sin(var20 * 3.1 + var26 * 15.0);
            float var39 = var22 ? k(var25) : 1.0F;
            float var40 = var22 ? k(var26) : 1.0F;
            int var41 = k(var35, Math.round(255.0F * var19 * var37 * var39));
            int var42 = k(var36, Math.round(255.0F * var19 * var38 * var40));
            int var43 = 0;

            while (var43 < var12) {
               double var44 = (Math.PI * 2) * var43 / var12;
               double var46 = (Math.PI * 2) * (var43 + 1) / var12;
               float var48 = (float)(var2 + Math.cos(var44 + var31) * var10);
               float var49 = (float)(var6 + Math.sin(var44 + var31) * var10);
               float var50 = (float)(var2 + Math.cos(var46 + var31) * var10);
               float var51 = (float)(var6 + Math.sin(var46 + var31) * var10);
               float var52 = (float)(var2 + Math.cos(var46 + var33) * var10);
               float var53 = (float)(var6 + Math.sin(var46 + var33) * var10);
               float var54 = (float)(var2 + Math.cos(var44 + var33) * var10);
               float var55 = (float)(var6 + Math.sin(var44 + var33) * var10);
               k(
                  var0,
                  var1,
                  var48,
                  (float)var27,
                  var49,
                  var41,
                  var50,
                  (float)var27,
                  var51,
                  var41,
                  var52,
                  (float)var29,
                  var53,
                  var42,
                  var54,
                  (float)var29,
                  var55,
                  var42
               );
               var43++;
               if (false) {
                  break;
               }
            }
         }
      }
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      Vec3d var2,
      BlockPos var3,
      SpawnerBeamModule var4,
      Beacon.BottomData var5,
      double var6,
      double var8,
      float var10
   ) {
      double var12 = k(var3);
      double var14 = var4.pulse.get() ? 1.0 + Math.sin(var6 * var8 * (Math.PI * 2) * 0.55 + var12) * 0.06 : 1.0;
      double var16 = var4.groundRadius.get() * var14;
      double var18 = var3.getX() + 0.5 - var2.x;
      double var20 = var3.getY() + 0.035 - var2.y;
      double var22 = var3.getZ() + 0.5 - var2.z;
      byte var24 = 5;

      for (int var25 = 0; var25 < var24; var25++) {
         double var26 = var16 * var25 / var24;
         double var28 = var16 * (var25 + 1) / var24;
         float var30 = 1.0F - (float)var25 / var24;
         float var31 = 1.0F - (float)(var25 + 1) / var24;
         int var32 = k(k(var5.bottom(), var5.top(), (float)var25 / var24), Math.round(var10 * 72.0F * var30 * var30));
         int var33 = k(
            k(var5.bottom(), var5.top(), (float)(var25 + 1) / var24), Math.round(var10 * 72.0F * var31 * var31)
         );
         int var34 = 0;

         while (var34 < 32) {
            double var35 = (Math.PI * 2) * var34 / 32.0;
            double var37 = (Math.PI * 2) * (var34 + 1) / 32.0;
            k(
               var0,
               var1,
               (float)(var18 + Math.cos(var35) * var26),
               (float)var20,
               (float)(var22 + Math.sin(var35) * var26),
               var32,
               (float)(var18 + Math.cos(var35) * var28),
               (float)var20,
               (float)(var22 + Math.sin(var35) * var28),
               var33,
               (float)(var18 + Math.cos(var37) * var28),
               (float)var20,
               (float)(var22 + Math.sin(var37) * var28),
               var33,
               (float)(var18 + Math.cos(var37) * var26),
               (float)var20,
               (float)(var22 + Math.sin(var37) * var26),
               var32
            );
            var34++;
            if (false) {
               break;
            }
         }
      }
   }

   private static void k(
      Immediate var0,
      MatrixStack var1,
      Vec3d var2,
      BlockPos var3,
      SpawnerBeamModule var4,
      Beacon.BottomData var5,
      double var6,
      double var8,
      float var10
   ) {
      if (var4.spawnerBox.get()) {
         RenderHelper3.m$4(
            var0,
            var1,
            var2,
            var3.getX() - 0.025,
            var3.getY() - 0.025,
            var3.getZ() - 0.025,
            var3.getX() + 1.025,
            var3.getY() + 1.025,
            var3.getZ() + 1.025,
            k(var5.bottom(), Math.round(var10 * 255.0F)),
            2.5F
         );
      }

      double var12 = k(var3);
      double var14 = var4.pulse.get() ? 1.0 + Math.sin(var6 * var8 * (Math.PI * 2) * 0.55 + var12) * 0.06 : 1.0;
      if (var4.groundGlow.get()) {
         double var16 = var4.groundRadius.get() * var14;
         int var18 = 0;

         while (var18 < 3) {
            double var19 = var8 <= 0.001
               ? var18 / 3.0
               : (var6 * var8 * 0.22 + var18 / 3.0 + var12 / (Math.PI * 2)) % 1.0;
            double var21 = var16 * (0.28 + var19 * 0.72);
            float var23 = (float)(1.0 - var19);
            int var24 = k(var5.bottom(), var5.top(), (float)var19);
            RenderHelper3.m$5(
               var0,
               var1,
               var2,
               var3.getX() + 0.5,
               var3.getY() + 0.055,
               var3.getZ() + 0.5,
               var21,
               32,
               k(var24, Math.round(var10 * 210.0F * var23)),
               1.4F + var23
            );
            var18++;
            if (false) {
               break;
            }
         }
      }

      if (var4.energySpiral.get()) {
         k(var0, var1.peek(), var2, var3, var4, var5, var6, var8, var10);
      }
   }

   private static void k(
      Immediate var0,
      Entry var1,
      Vec3d var2,
      BlockPos var3,
      SpawnerBeamModule var4,
      Beacon.BottomData var5,
      double var6,
      double var8,
      float var10
   ) {
      VertexConsumer var12 = var0.getBuffer(RenderHelper2.LINES);
      double var13 = var4.height.get();
      double var15 = var4.beamWidth.get() * 0.69;
      double var17 = var3.getX() + 0.5 - var2.x;
      double var19 = var3.getY() + 0.12 - var2.y;
      double var21 = var3.getZ() + 0.5 - var2.z;
      double var23 = k(var3) + var6 * var8 * 1.15;
      boolean var11 = false;
      int var25 = Math.clamp((long)((int)(var13 / 5.0)), 56, 144);
      double var26 = Math.clamp(var13 / 42.0, 3.0, 11.0);
      int var28 = 0;

      while (var28 < 2) {
         double var10000 = var23 + var28 * Math.PI;

         label37:
         while (true) {
            double var29 = var10000;
            int var31 = 0;

            while (var31 < var25) {
               float var32 = (float)var31 / var25;
               float var33 = (float)(var31 + 1) / var25;
               double var34 = var29 + var26 * (Math.PI * 2) * var32;
               var10000 = var29;
               if (var11) {
                  continue label37;
               }

               double var36 = var29 + var26 * (Math.PI * 2) * var33;
               double var38 = var15 * (0.92 + 0.08 * Math.sin(var32 * (Math.PI * 2) * 3.0 + var23));
               double var40 = var15 * (0.92 + 0.08 * Math.sin(var33 * (Math.PI * 2) * 3.0 + var23));
               float var42 = (float)(var17 + Math.cos(var34) * var38);
               float var43 = (float)(var21 + Math.sin(var34) * var38);
               float var44 = (float)(var17 + Math.cos(var36) * var40);
               float var45 = (float)(var21 + Math.sin(var36) * var40);
               float var46 = (float)(var19 + var13 * var32);
               float var47 = (float)(var19 + var13 * var33);
               int var48 = k(var28 == 0 ? var5.bottom() : var5.top(), var28 == 0 ? var5.top() : var5.bottom(), var32);
               float var49 = Math.min(1.0F, (1.0F - var32) * 8.0F);
               int var50 = k(var48, Math.round(var10 * 225.0F * var49));
               k(var12, var1, var42, var46, var43, var44, var47, var45, var50, 1.35F);
               var31++;
               if (var11) {
                  break;
               }
            }

            var28++;
            if (var11) {
               return;
            }
            break;
         }
      }
   }

   private static Beacon.BottomData k(SpawnerBeamModule var0, double var1, BlockPos var3, SpawnerBeamContract var4) {
      if (var0.colorMode.is("Rainbow")) {
         float var8 = var4.hue(var1, var0.animationSpeed.get(), k(var3));
         int var9 = MathHelper.hsvToRgb(var8, 0.72F, 1.0F) & 16777215;
         int var7 = MathHelper.hsvToRgb((var8 + 0.18F) % 1.0F, 0.62F, 1.0F) & 16777215;
         return new Beacon.BottomData(var9, var7);
      } else {
         int var5 = var0.primaryColor.get() & 16777215;
         int var6 = var0.colorMode.is("Single") ? var5 : var0.accentColor.get() & 16777215;
         return new Beacon.BottomData(var5, var6);
      }
   }

   private static double k(BlockPos var0) {
      long var1 = var0.asLong() * -7046029254386353131L;
      return (var1 >>> 40 & 65535L) / 65535.0 * (Math.PI * 2);
   }

   private static float k(float var0) {
      return var0 <= 0.82F ? 1.0F : MathHelper.lerp((var0 - 0.82F) / 0.18F, 1.0F, 0.08F);
   }

   private static int k(int var0, float var1) {
      return k(var0, 16777215, var1);
   }

   private static int k(int var0, int var1, float var2) {
      var2 = Math.clamp(var2, 0.0F, 1.0F);
      int var3 = Math.round(MathHelper.lerp(var2, (float)(var0 >> 16 & 0xFF), (float)(var1 >> 16 & 0xFF)));
      int var4 = Math.round(MathHelper.lerp(var2, (float)(var0 >> 8 & 0xFF), (float)(var1 >> 8 & 0xFF)));
      int var5 = Math.round(MathHelper.lerp(var2, (float)(var0 & 0xFF), (float)(var1 & 0xFF)));
      return var3 << 16 | var4 << 8 | var5;
   }

   private static int k(int var0, int var1) {
      return Math.clamp((long)var1, 0, 255) << 24 | var0 & 16777215;
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      float var2,
      float var3,
      float var4,
      int var5,
      float var6,
      float var7,
      float var8,
      int var9,
      float var10,
      float var11,
      float var12,
      int var13,
      float var14,
      float var15,
      float var16,
      int var17
   ) {
      var0.vertex(var1, var2, var3, var4).color(var5);
      var0.vertex(var1, var6, var7, var8).color(var9);
      var0.vertex(var1, var10, var11, var12).color(var13);
      var0.vertex(var1, var14, var15, var16).color(var17);
   }

   private static void k(
      VertexConsumer var0,
      Entry var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      float var9
   ) {
      float var11;
      float var13;
      float var15;
      label11: {
         var11 = var5 - var2;
         var15 = var6 - var3;
         var13 = var7 - var4;
         float var14 = (float)Math.sqrt(var11 * var11 + var15 * var15 + var13 * var13);
         if (var14 > 1.0E-6F) {
            var11 /= var14;
            var15 /= var14;
            var13 /= var14;
            if (true) {
               break label11;
            }
         }

         var15 = 1.0F;
      }

      var0.vertex(var1, var2, var3, var4).color(var8).normal(var1, var11, var15, var13).lineWidth(var9);
      var0.vertex(var1, var5, var6, var7).color(var8).normal(var1, var11, var15, var13).lineWidth(var9);
   }

   private record BottomData(int bottom, int top) {
   }
}
