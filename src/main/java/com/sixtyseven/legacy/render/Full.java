package com.sixtyseven.legacy.render;

import com.sixtyseven.legacy.module.impl.HoleESPModule;
import com.sixtyseven.loader.contracts.HoleEspContract;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public final class Full {
   private static final int O = 8;
   private static final int l = 32;
   private static final int X = 512;
   private static final double B = 0.002;
   private static final double k = 0.45;
   private static volatile List<Full.DataLA> a = List.of();
   private static int b;

   private Full() {
   }

   public static void clear() {
      a = List.of();
      b = 0;
   }

   public static int m$0() {
      return a.size();
   }

   public static void m$1(HoleESPModule var0) {
      if (b++ % 8 == 0) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         ClientWorld var3 = var2.world;
         ClientPlayerEntity var4 = var2.player;
         if (var3 != null && var4 != null) {
            int var5 = var0.range.m$g();
            double var6 = (double)var5 * var5;
            int var8 = var0.minimumDepth.m$g();
            boolean var9 = !var0.shape.is("1x3");
            boolean var10 = !var0.shape.is("1x1");
            BlockPos var11 = var4.getBlockPos();
            Mutable var12 = new Mutable();
            HashMap var13 = new HashMap();

            for (Full.DataLA var15 : a) {
               var13.put(var15.id(), var15.firstSeenNanos());
               if (false) {
                  break;
               }
            }

            long var28 = System.nanoTime();
            ArrayList<Full.DataLA> var16 = new ArrayList<>();
            int var17 = Math.max(var3.getBottomY() + 1, var11.getY() - 32);
            int var18 = Math.min(var3.getTopYInclusive() - 2, var11.getY() + 32);

            label167:
            for (int var19 = -var5 - 2; var19 <= var5 + 1; var19++) {
               for (int var20 = -var5 - 2; var20 <= var5 + 1; var20++) {
                  int var21 = var11.getX() + var19;
                  int var22 = var11.getZ() + var20;
                  boolean var23 = var9 && k(var4, var21 + 0.5, var22 + 0.5, var6);
                  boolean var24 = var10 && k(var4, var21 + 1.5, var22 + 0.5, var6);
                  boolean var25 = var10 && k(var4, var21 + 0.5, var22 + 1.5, var6);
                  if (var23 || var24 || var25) {
                     for (int var26 = var18; var26 >= var17; var26--) {
                        if (k(var3, var12, var21, var26, var22)
                           && X(var3, var12, var21 - 1, var26, var22)
                           && X(var3, var12, var21, var26, var22 - 1)) {
                           if (var23) {
                              int var27 = k(var3, var12, var21, var26, var22, 1, 1, var8);
                              if (var27 >= var8) {
                                 k(var16, var13, var28, var21, var26, var22, 1, 1, var27);
                                 if (var16.size() >= 512) {
                                    break label167;
                                 }
                              }
                           }

                           if (var10) {
                              if (var24) {
                                 int var36 = k(var3, var12, var21, var26, var22, 3, 1, var8);
                                 if (var36 >= var8) {
                                    k(var16, var13, var28, var21, var26, var22, 3, 1, var36);
                                    if (var16.size() >= 512) {
                                       break label167;
                                    }
                                 }
                              }

                              if (var25) {
                                 int var37 = k(var3, var12, var21, var26, var22, 1, 3, var8);
                                 if (var37 >= var8) {
                                    k(var16, var13, var28, var21, var26, var22, 1, 3, var37);
                                    if (var16.size() >= 512) {
                                       break label167;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            if (var16.size() < 512 && !a.isEmpty()) {
               HashSet var29 = new HashSet();

               for (Full.DataLA var32 : var16) {
                  var29.add(var32.id());
               }

               for (Full.DataLA var33 : a) {
                  if (var16.size() < 512
                     && !var29.contains(var33.id())
                     && (var33.topY() < var17 || var33.topY() > var18)) {
                     boolean var34 = var33.width() == 1 && var33.length() == 1 ? var9 : var10;
                     if (var34 && k(var4, var33.x() + var33.width() * 0.5, var33.z() + var33.length() * 0.5, var6)) {
                        int var35 = k(
                           var3, var12, var33.x(), var33.topY(), var33.z(), var33.width(), var33.length(), var8
                        );
                        if (var35 >= var8) {
                           var16.add(new Full.DataLA(var33.id(), var35, var33.firstSeenNanos()));
                           var29.add(var33.id());
                        }
                     }
                  }
               }
            }

            a = List.copyOf(var16);
         }
      }
   }

   private static void k(
      List<Full.DataLA> var0,
      Map<Full.DataLB, Long> var1,
      long var2,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9
   ) {
      Full.DataLB var10 = new Full.DataLB(var4, var5, var6, var7, var8);
      var0.add(new Full.DataLA(var10, var9, var1.getOrDefault(var10, var2)));
   }

   private static boolean k(ClientPlayerEntity var0, double var1, double var3, double var5) {
      double var7 = var1 - var0.getX();
      double var9 = var3 - var0.getZ();
      return var7 * var7 + var9 * var9 <= var5;
   }

   public static void render(Immediate var0, MatrixStack var1, Vec3d var2, HoleESPModule var3, HoleEspContract var4) {
      var var6 = a;
      if (!var6.isEmpty()) {
         MinecraftClient var7 = MinecraftClient.getInstance();
         ClientWorld var8 = var7.world;
         ClientPlayerEntity var9 = var7.player;
         if (var8 != null && var9 != null) {
            int var10 = var3.color.get() & 16777215;
            int var11 = Math.clamp((long)var3.highlightAlpha.m$g(), 0, 255);
            boolean var12 = var3.mode.is("Full");
            boolean var13 = var3.animations.get();
            boolean var14 = var3.tracers.get();
            double var15 = var3.range.get();
            double var17 = var15 * var15;
            float var19 = var7.getRenderTickCounter().getTickProgress(false);
            Box var20 = var9.getBoundingBox();
            var20 = var20.union(var20.offset(var9.getLerpedPos(var19).subtract(var9.getEntityPos())));
            BlockPos var21 = var7.interactionManager != null
                  && var7.currentScreen == null
                  && !var9.isSpectator()
                  && var7.options.attackKey.isPressed()
                  && var7.crosshairTarget instanceof BlockHitResult var22
                  && var22.getType() == Type.BLOCK
               ? var22.getBlockPos()
               : null;
            long var60 = System.nanoTime();
            double var24 = var60 / 1.0E9;

            for (Full.DataLA var27 : var6) {
               if (!k(var27, var20, var21)) {
                  double var28 = var27.x() + var27.width() * 0.5;
                  double var30 = var27.z() + var27.length() * 0.5;
                  double var32 = var28 - var9.getX();
                  double var34 = var30 - var9.getZ();
                  if (!(var32 * var32 + var34 * var34 > var17) && k(var8, var27)) {
                     double var36 = var13
                        ? k(Math.clamp((var60 - var27.firstSeenNanos()) / 1.0E9 / 0.45, 0.0, 1.0))
                        : 1.0;
                     double var38 = k(var27.id());
                     int var40 = var4.opacity(var11, var36, var13, var24, var38);
                     int var41 = (int)Math.round(var40 * 0.08);
                     if (var40 > 0) {
                        double var42 = var27.x() - 0.002;
                        double var44 = var27.z() - 0.002;
                        double var46 = var27.x() + var27.width() + 0.002;
                        double var48 = var27.z() + var27.length() + 0.002;
                        double var50 = var27.bottomY() - 0.002;
                        double var52 = var27.topY() + 1.0 + 0.002;
                        RenderHelper3.m$2(
                           var0,
                           var1,
                           var2,
                           var42,
                           var50,
                           var44,
                           var46,
                           var52,
                           var48,
                           var10,
                           var40,
                           var41,
                           var12,
                           1.25F
                        );
                        if (var14) {
                           RenderHelper10.add(
                              var28,
                              var27.topY() + 0.5,
                              var30,
                              (int)Math.round(180.0 * var36) << 24 | var10,
                              1.0F,
                              0.0F
                           );
                        }

                        if (var13) {
                           double var54 = k(var24 * 0.34 + var38, 1.0);
                           double var56 = var52 - (var52 - var50) * var54;
                           int var58 = (int)Math.round(Math.min(255.0, var11 * var36 * (0.22 + 0.48 * var54)));
                           RenderHelper3.m$3(
                              var0, var1, var2, var42, var56, var44, var46, var48, var58 << 24 | var10, 1.7F
                           );
                        }
                     }
                  }
               }
            }

            RenderHelper3.m$1(var0);
         }
      }
   }

   private static boolean k(Full.DataLA var0, Box var1, BlockPos var2) {
      return var1.maxX > var0.x() - 0.002
            && var1.minX < var0.x() + var0.width() + 0.002
            && var1.maxZ > var0.z() - 0.002
            && var1.minZ < var0.z() + var0.length() + 0.002
            && var1.minY <= var0.topY() + 1.0 + 0.002
         ? true
         : var2 != null
            && var2.getX() >= var0.x()
            && var2.getX() < var0.x() + var0.width()
            && var2.getZ() >= var0.z()
            && var2.getZ() < var0.z() + var0.length()
            && var2.getY() >= var0.bottomY() - 1
            && var2.getY() <= var0.topY();
   }

   private static int k(ClientWorld var0, Mutable var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (!k(var0, var2, var4, var5, var6)) {
         return -1;
      } else if (!k(var0, var1, var2, var3 + 1, var4, var5, var6)) {
         return -1;
      } else {
         int var9 = k(var5, var6);
         if (k_int(var0, var1, var2, var3, var4, var5, var6) != var9) {
            return -1;
         } else if (k_int(var0, var1, var2, var3 + 1, var4, var5, var6) == var9) {
            return -1;
         } else {
            int var10 = var9 / 2;
            int var11 = 0;
            int var12 = 0;
            int var13 = 0;

            while (var3 - var11 >= var0.getBottomY()) {
               int var14 = var3 - var11;
               if (!k(var0, var1, var2, var14, var4, var5, var6)) {
                  break;
               }

               var11++;
               if (k_int(var0, var1, var2, var14, var4, var5, var6) >= var10) {
                  var12 = var11;
                  var13 = 0;
                  if (true) {
                     continue;
                  }
               }

               if (++var13 >= 2) {
                  break;
               }
            }

            return var12 >= var7 ? var12 : -1;
         }
      }
   }

   private static boolean k(ClientWorld var0, Mutable var1, int var2, int var3, int var4, int var5, int var6) {
      for (int var8 = 0; var8 < var5; var8++) {
         for (int var9 = 0; var9 < var6; var9++) {
            if (!k(var0, var1, var2 + var8, var3, var4 + var9)) {
               return false;
            }
         }
      }

      return true;
   }

   private static int k(int var0, int var1) {
      return var0 * 2 + var1 * 2;
   }

   private static int k_int(ClientWorld var0, Mutable var1, int var2, int var3, int var4, int var5, int var6) {
      int var8 = 0;

      for (int var9 = 0; var9 < var5; var9++) {
         if (X(var0, var1, var2 + var9, var3, var4 - 1)) {
            var8++;
         }

         if (X(var0, var1, var2 + var9, var3, var4 + var6)) {
            var8++;
         }
      }

      for (int var10 = 0; var10 < var6; var10++) {
         if (X(var0, var1, var2 - 1, var3, var4 + var10)) {
            var8++;
         }

         if (X(var0, var1, var2 + var5, var3, var4 + var10)) {
            var8++;
         }
      }

      return var8;
   }

   private static boolean k(ClientWorld var0, Mutable var1, int var2, int var3, int var4) {
      var1.set(var2, var3, var4);
      BlockState var5 = var0.getBlockState(var1);
      return var5.getCollisionShape(var0, var1).isEmpty();
   }

   private static boolean X(ClientWorld var0, Mutable var1, int var2, int var3, int var4) {
      var1.set(var2, var3, var4);
      return !var0.getBlockState(var1).getCollisionShape(var0, var1).isEmpty();
   }

   private static boolean k(ClientWorld var0, int var1, int var2, int var3, int var4) {
      int var6 = var1 - 1 >> 4;
      int var7 = var1 + var3 >> 4;
      int var8 = var2 - 1 >> 4;
      int var9 = var2 + var4 >> 4;
      int var10 = var6;
      boolean var5 = false;

      int var10000;
      while (true) {
         if (var10 <= var7) {
            var10000 = var8;
            if (var5) {
               break;
            }

            int var11 = var8;

            label31: {
               while (var11 <= var9) {
                  if (var5) {
                     break label31;
                  }

                  if (!var0.getChunkManager().isChunkLoaded(var10, var11)) {
                     return false;
                  }

                  var11++;
                  if (var5) {
                     break;
                  }
               }

               var10++;
            }

            if (!var5) {
               continue;
            }
         }

         var10000 = 1;
         break;
      }

      return var10000 != 0;
   }

   private static boolean k(ClientWorld var0, Full.DataLA var1) {
      return k(var0, var1.x(), var1.z(), var1.width(), var1.length());
   }

   private static double k(Full.DataLB var0) {
      long var1 = BlockPos.asLong(var0.x(), var0.topY(), var0.z());
      var1 ^= (long)var0.width() << 19;
      var1 ^= (long)var0.length() << 27;
      return (var1 & 65535L) / 65536.0;
   }

   private static double k(double var0) {
      return var0 * var0 * (3.0 - 2.0 * var0);
   }

   private static double k(double var0, double var2) {
      double var4 = var0 % var2;
      return var4 < 0.0 ? var4 + var2 : var4;
   }

   private record DataLA(Full.DataLB id, int depth, long firstSeenNanos) {
      int x() {
         return this.id.x();
      }

      int topY() {
         return this.id.topY();
      }

      int z() {
         return this.id.z();
      }

      int width() {
         return this.id.width();
      }

      int length() {
         return this.id.length();
      }

      int bottomY() {
         return this.topY() - this.depth + 1;
      }
   }

   private record DataLB(int x, int topY, int z, int width, int length) {
   }
}
