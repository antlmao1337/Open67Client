package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.ModelHelper10;
import com.sixtyseven.skins.model.ModelHelper12;
import com.sixtyseven.skins.model.ModelHelper13;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper6;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.ModelRecord;
import com.sixtyseven.skins.model.NoBone;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;

public final class JohnnySinsSkinModel extends ModelHelper16 {
   private static final int S = ModelHelper13.m$8(14657422);
   private static final int t = ModelHelper13.m$8(15316638);
   private static final int i = ModelHelper13.m$8(12355442);
   private static final int Q = ModelHelper13.m$8(7362635);
   private static final int f = ModelHelper13.m$8(15658989);
   private static final int K = ModelHelper13.m$8(13093835);
   private static final int x = ModelHelper13.m$8(2369066);
   private static final int C = ModelHelper13.m$8(3619133);
   private static final int h = ModelHelper13.m$8(12040630);
   private static final float I = 27.35F;
   private static final float F = 32.0F;
   private static final ModelHelper6.CallbackLA m = ModelHelper6.CallbackLA.curve(
      0.12F, 0.85F, 1.12F, 1.25F, 1.34F, 1.4F, 1.41F, 1.43F, 1.36F, 1.09F, 0.0F
   );
   private static final ModelHelper6.CallbackLA q = ModelHelper6.CallbackLA.curve(
      0.55F, 0.99F, 1.03F, 1.06F, 1.02F, 1.01F, 1.04F, 1.14F, 1.1F, 0.86F, 0.0F
   );
   private static final ModelHelper6.CallbackLA u = ModelHelper6.CallbackLA.curve(
      0.28F, 0.72F, 0.99F, 1.17F, 1.29F, 1.34F, 1.35F, 1.32F, 1.18F, 0.88F, 0.0F
   );
   private int E;
   private int V;
   private int o;
   private int w;
   private final int[] v = new int[2];
   private final int[] A = new int[2];
   private final int[] n = new int[2];
   private final int[] y = new int[2];
   private final int[] z = new int[2];
   private final int[] L = new int[2];
   private final int[][] R = new int[2][5];
   private final ModelHelper2 Z = new ModelHelper2();
   private final ModelHelper2.NestedLC D = new ModelHelper2.NestedLC();
   private BufferedImage s;

   public JohnnySinsSkinModel() {
      super(
         "johnny_sins",
         "Johnny Sins",
         ModelHelper16.EnumLA.PEOPLE,
         "White V-neck, black jeans. Reference-built face and physique; animation-ready rest model."
      );
   }

   @Override
   public int m$4() {
      return 1024;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      this.s = k();
      this.k(var1);
      var1.m$9(0).m$7(7.0F);
      this.X(var1);
      this.b(var1);
      int var3 = 0;

      while (var3 < 2) {
         this.b(var1, var3);
         this.k(var1, var3);
         var3++;
         if (false) {
            break;
         }
      }
   }

   private void k(ModelHelper7 var1) {
      this.E = var1.m$5("hips", 0, 0.0F, 15.3F, 0.0F);
      this.V = var1.m$5("chest", this.E, 0.0F, 19.0F, 0.0F);
      this.o = var1.m$5("neck", this.V, 0.0F, 25.1F, 0.0F);
      this.w = var1.m$5("head", this.o, 0.0F, 27.8F, 0.0F);
      var1.m$5("eyeR", this.w, -0.67F, 30.26F, -1.0F);
      var1.m$5("eyeL", this.w, 0.68F, 30.26F, -1.0F);
      var1.m$5("jaw", this.w, 0.0F, 28.8F, 0.1F);

      for (int var3 = 0; var3 < 2; var3++) {
         float var4 = var3 == 0 ? -1.0F : 1.0F;
         String var5 = var3 == 0 ? "R" : "L";
         this.v[var3] = var1.m$5("arm" + var5, this.V, var4 * 4.0F, 24.8F, 0.0F);
         this.A[var3] = var1.m$5("forearm" + var5, this.v[var3], var4 * 4.65F, 19.6F, 0.0F);
         this.n[var3] = var1.m$5("hand" + var5, this.A[var3], var4 * 4.85F, 15.2F, -0.08F);
         this.y[var3] = var1.m$5("thigh" + var5, this.E, var4 * 1.46F, 15.1F, 0.0F);
         this.z[var3] = var1.m$5("shin" + var5, this.y[var3], var4 * 1.54F, 8.4F, 0.0F);
         this.L[var3] = var1.m$5("foot" + var5, this.z[var3], var4 * 1.55F, 1.4F, 0.0F);
         int var6 = 0;

         while (var6 < 5) {
            float var7 = var6 == 0 ? 4.48F : 4.56F + (var6 - 1) * 0.24F;
            this.R[var3][var6] = var1.m$5(
               "finger" + var6 + var5, this.n[var3], var4 * var7, var6 == 0 ? 14.9F : 14.12F, -0.17F
            );
            var6++;
            if (false) {
               break;
            }
         }

         this.Z.arm[var3] = this.v[var3];
         this.Z.fore[var3] = this.A[var3];
         this.Z.hand[var3] = this.n[var3];
         this.Z.thigh[var3] = this.y[var3];
         this.Z.shin[var3] = this.z[var3];
         this.Z.foot[var3] = this.L[var3];
      }

      this.Z.hips = this.E;
      this.Z.chest = this.V;
      this.Z.neck = this.o;
      this.Z.head = this.w;
   }

   private void b(ModelHelper7 var1) {
      ModelHelper6.CallbackLB var3 = (var0, var1x, var2) -> {
         float var4x = 27.35F + 4.6499996F * var0;
         float var5x = (float)Math.cos(var1x);
         float var6 = m.at(var0);
         float var7 = q.at(var0);
         float var8 = u.at(var0);
         if (var4x > 30.55F) {
            float var9 = (float)Math.sqrt(Math.max(0.0F, 1.0F - X(Math.max(0.0F, var4x - 30.6F) / 1.4F)));
            float var10 = k((var4x - 30.55F) / 0.45F);
            var6 += (1.43F * var9 - var6) * var10;
            var7 += (1.14F * var9 - var7) * var10;
            var8 += (1.32F * var9 - var8) * var10;
         }

         if (var4x < 28.2F) {
            float var12 = (float)Math.sqrt(Math.max(0.0F, 1.0F - X((28.2F - var4x) / 0.8500004F)));
            float var14 = k((28.2F - var4x) / 0.35F);
            var6 += (1.2F * var12 - var6) * var14;
            var7 += (1.08F * var12 - var7) * var14;
            var8 += (1.07F * var12 - var8) * var14;
         }

         float var13;
         float var15;
         label16: {
            var13 = var6 * (float)Math.sin(var1x);
            if (var5x > 0.0F) {
               float var11 = var7 * (float)Math.pow(var5x, 0.65);
               var11 += k(var5x / 0.45F)
                  * (
                     0.16F * k(Math.abs(var13) - 0.92F, var4x - 29.6F, 0.38F, 0.36F)
                        - 0.14F * k(Math.abs(var13) - 0.67F, var4x - 30.25F, 0.37F, 0.23F)
                        + 0.11F * k(Math.abs(var13) - 0.63F, var4x - 30.65F, 0.48F, 0.2F)
                        + 0.22F * k(var13, var4x - 29.96F, 0.23F, 0.58F)
                        + 0.37F * k(var13, var4x - 29.43F, 0.31F, 0.27F)
                        + 0.1F * k(Math.abs(var13) - 0.27F, var4x - 29.32F, 0.17F, 0.15F)
                        + 0.12F * k(var13, var4x - 28.91F, 0.54F, 0.14F)
                        + 0.15F * k(var13, var4x - 28.72F, 0.54F, 0.13F)
                        + 0.15F * k(var13, var4x - 28.1F, 0.61F, 0.28F)
                  );
               var15 = -var11;
               if (true) {
                  break label16;
               }
            }

            var15 = -var8 * var5x;
         }

         var2[0] = -var15 + 0.22F * (1.0F - k((var4x - 27.35F) / 1.1F));
         var2[1] = -var13;
      };
      var1.on(this.w)
         .m$h(768)
         .m$7(80.0F)
         .m$b(
            ModelHelper6.CallbackLC.line(new ModelRecord(0.0F, 27.35F, 0.0F), new ModelRecord(0.0F, 32.0F, 0.0F)),
            var3,
            112,
            104,
            false,
            false,
            this::l
         )
         .m$h(256)
         .m$7(10.0F);
      int var4 = 0;

      while (var4 < 2) {
         float var5 = var4 == 0 ? -1.0F : 1.0F;
         var1.m$b(
            ModelHelper6.CallbackLC.line(
               new ModelRecord(var5 * 1.42F, 28.95F, 0.06F), new ModelRecord(var5 * 1.42F, 30.09F, 0.06F)
            ),
            ModelHelper6.CallbackLB.ellipse(ModelHelper6.CallbackLA.dome(0.32F), ModelHelper6.CallbackLA.dome(0.21F)),
            32,
            24,
            false,
            false,
            var0 -> {
               int var1x = k(var0);
               float var2 = k(Math.abs(var0.p.x()) - 1.53F, var0.p.y() - 29.53F, 0.12F, 0.32F);
               return ModelHelper13.m$5(var1x, ModelHelper13.m$8(11367523), var2 * 0.48F);
            }
         );
         var1.m$i(
            new ModelRecord[]{
               new ModelRecord(var5 * 1.47F, 29.08F, -0.1F),
               new ModelRecord(var5 * 1.59F, 29.48F, -0.19F),
               new ModelRecord(var5 * 1.53F, 29.95F, -0.04F),
               new ModelRecord(var5 * 1.41F, 30.0F, 0.1F)
            },
            ModelHelper6.CallbackLA.of(0.055F),
            JohnnySinsSkinModel::k
         );
         var4++;
         if (false) {
            break;
         }
      }
   }

   private void X(ModelHelper7 var1) {
      ModelHelper6.CallbackLA var2 = ModelHelper6.CallbackLA.curve(
         2.75F, 2.55F, 2.63F, 2.93F, 3.45F, 3.73F, 3.7F, 3.6F, 1.18F
      );
      ModelHelper6.CallbackLA var3 = ModelHelper6.CallbackLA.curve(
         1.49F, 1.32F, 1.43F, 1.63F, 1.83F, 1.86F, 1.7F, 1.33F, 0.94F
      );
      ModelHelper6.CallbackLB var4 = (var2x, var3x, var4x) -> {
         float var5 = (float)Math.cos(var3x);
         float var6 = var2.at(var2x) * (float)Math.sin(var3x);
         float var7 = 15.65F + 10.6F * var2x;
         float var8 = var3.at(var2x) * var5;
         if (var5 > 0.0F) {
            var8 += 0.18F * k(Math.abs(var6) - 1.5F, var7 - 23.0F, 1.05F, 0.85F) * var5;
            var8 -= 0.055F * k(var6, var7 - 23.0F, 0.28F, 1.6F);
         }

         float var9 = 0.035F * (float)Math.sin(var7 * 5.0F + var6 * 1.8F) * k(var7 - 16.55F, var6, 0.9F, 4.0F);
         var4x[0] = var8 + var9;
         var4x[1] = var6;
      };
      var1.m$3(this.E, this.V, (var0, var1x) -> 1.0F - k((var1x.y() - 17.3F) / 3.8F))
         .m$b(
            ModelHelper6.CallbackLC.line(new ModelRecord(0.0F, 15.65F, 0.0F), new ModelRecord(0.0F, 26.25F, 0.0F)),
            var4,
            60,
            44,
            true,
            true,
            JohnnySinsSkinModel::b
         );
      var1.m$3(this.o, this.w, (var0, var1x) -> 1.0F - k((var1x.y() - 27.0F) / 0.9F))
         .m$b(
            k(
               new ModelRecord(0.0F, 24.45F, 0.1F),
               new ModelRecord(0.0F, 26.3F, 0.15F),
               new ModelRecord(0.0F, 28.8F, 0.28F)
            ),
            ModelHelper6.CallbackLB.ellipse(
               ModelHelper6.CallbackLA.curve(1.05F, 1.01F, 0.9F, 0.64F, 0.55F),
               ModelHelper6.CallbackLA.curve(1.48F, 1.24F, 1.08F, 0.78F, 0.62F)
            ),
            48,
            32,
            true,
            true,
            JohnnySinsSkinModel::k
         );
      var1.on(this.V)
         .m$i(
            new ModelRecord[]{
               new ModelRecord(-1.1F, 26.15F, -0.82F),
               new ModelRecord(-0.75F, 25.53F, -1.15F),
               new ModelRecord(0.0F, 24.83F, -1.54F),
               new ModelRecord(0.75F, 25.53F, -1.15F),
               new ModelRecord(1.1F, 26.15F, -0.82F)
            },
            ModelHelper6.CallbackLA.of(0.055F),
            var0 -> ModelHelper13.m$8(14212314)
         );
      var1.on(this.E)
         .m$b(
            ModelHelper6.CallbackLC.line(new ModelRecord(0.0F, 13.6F, 0.05F), new ModelRecord(0.0F, 16.1F, 0.05F)),
            ModelHelper6.CallbackLB.ellipse(
               ModelHelper6.CallbackLA.curve(0.4F, 1.24F, 1.35F), ModelHelper6.CallbackLA.curve(0.86F, 2.59F, 2.63F)
            ),
            48,
            22,
            true,
            true,
            JohnnySinsSkinModel::X
         );
   }

   private void b(ModelHelper7 var1, int var2) {
      float var3 = var2 == 0 ? -1.0F : 1.0F;
      ModelRecord var4 = new ModelRecord(var3 * 4.3F, 22.95F, 0.0F);
      ModelRecord var5 = new ModelRecord(var3 * 4.65F, 19.6F, 0.0F);
      ModelRecord var6 = new ModelRecord(var3 * 4.85F, 15.2F, -0.08F);
      var1.m$3(this.v[var2], this.A[var2], (var0, var1x) -> k((var1x.y() - 19.0F) / 1.2F))
         .m$b(
            k(var4, new ModelRecord(var3 * 4.55F, 21.1F, 0.0F), var5, new ModelRecord(var3 * 4.8F, 17.8F, -0.04F), var6),
            ModelHelper6.CallbackLB.ellipse(
               ModelHelper6.CallbackLA.curve(0.96F, 1.0F, 0.76F, 0.71F, 0.8F, 0.68F, 0.44F),
               ModelHelper6.CallbackLA.curve(0.95F, 1.0F, 0.75F, 0.7F, 0.78F, 0.64F, 0.43F)
            ),
            40,
            48,
            true,
            true,
            JohnnySinsSkinModel::k
         );
      var1.on(this.v[var2])
         .m$b(
            k(
               new ModelRecord(var3 * 2.8F, 24.4F, 0.0F),
               new ModelRecord(var3 * 4.0F, 23.56F, 0.0F),
               new ModelRecord(var3 * 4.41F, 22.3F, 0.0F)
            ),
            ModelHelper6.CallbackLB.ellipse(
               ModelHelper6.CallbackLA.curve(0.9F, 1.13F, 1.1F), ModelHelper6.CallbackLA.curve(0.91F, 1.14F, 1.1F)
            ),
            40,
            24,
            false,
            false,
            var0 -> {
               int var1x = b(var0);
               return var0.t > 0.96F ? ModelHelper13.m$5(var1x, K, 0.28F) : var1x;
            }
         );
      this.X(var1, var2);
   }

   private void X(ModelHelper7 var1, int var2) {
      float var4 = var2 == 0 ? -1.0F : 1.0F;
      var1.on(this.n[var2])
         .m$b(
            ModelHelper6.CallbackLC.line(
               new ModelRecord(var4 * 4.85F, 15.4F, -0.08F), new ModelRecord(var4 * 4.92F, 13.98F, -0.14F)
            ),
            ModelHelper6.CallbackLB.ellipse(
               ModelHelper6.CallbackLA.curve(0.34F, 0.36F, 0.28F), ModelHelper6.CallbackLA.curve(0.42F, 0.5F, 0.39F)
            ),
            24,
            12,
            true,
            true,
            JohnnySinsSkinModel::k
         );
      int var5 = 0;

      while (var5 < 4) {
         float var6 = var4 * (4.56F + var5 * 0.24F);
         float var7 = new float[]{0.86F, 1.02F, 0.96F, 0.74F}[var5];
         var1.on(this.R[var2][var5 + 1])
            .m$i(
               new ModelRecord[]{
                  new ModelRecord(var6, 14.12F, -0.17F),
                  new ModelRecord(var6, 13.66F, -0.21F),
                  new ModelRecord(var6, 14.08F - var7, -0.37F)
               },
               ModelHelper6.CallbackLA.lerp(0.135F, 0.105F),
               var1x -> {
                  int var2x = k(var1x);
                  return var1x.p.y() < 14.29F - var7 && var1x.n.z() > 0.5F
                     ? ModelHelper13.m$5(var2x, ModelHelper13.m$8(15585469), 0.55F)
                     : var2x;
               }
            );
         var5++;
         if (false) {
            break;
         }
      }

      var1.on(this.R[var2][0])
         .m$i(
            new ModelRecord[]{
               new ModelRecord(var4 * 4.48F, 14.9F, -0.12F),
               new ModelRecord(var4 * 4.22F, 14.43F, -0.22F),
               new ModelRecord(var4 * 4.25F, 14.04F, -0.39F)
            },
            ModelHelper6.CallbackLA.lerp(0.19F, 0.13F),
            JohnnySinsSkinModel::k
         );
   }

   private void k(ModelHelper7 var1, int var2) {
      float var4 = var2 == 0 ? -1.0F : 1.0F;
      var1.m$2(this.y[var2], this.z[var2], 0.39F, 0.57F)
         .m$b(
            k(
               new ModelRecord(var4 * 1.46F, 15.3F, 0.08F),
               new ModelRecord(var4 * 1.54F, 8.4F, 0.0F),
               new ModelRecord(var4 * 1.55F, 1.15F, 0.08F)
            ),
            ModelHelper6.CallbackLB.ellipse(
               ModelHelper6.CallbackLA.curve(1.3F, 1.31F, 1.02F, 0.91F, 0.94F, 0.72F, 0.64F),
               ModelHelper6.CallbackLA.curve(1.34F, 1.3F, 1.02F, 0.9F, 0.86F, 0.67F, 0.63F)
            ),
            36,
            50,
            true,
            true,
            JohnnySinsSkinModel::X
         );
      var1.on(this.L[var2])
         .m$b(
            ModelHelper6.CallbackLC.line(
               new ModelRecord(var4 * 1.55F, 0.16F, -0.48F), new ModelRecord(var4 * 1.55F, 1.64F, -0.48F)
            ),
            ModelHelper6.CallbackLB.squircle(
               ModelHelper6.CallbackLA.curve(1.4F, 1.48F, 1.34F, 0.69F),
               ModelHelper6.CallbackLA.curve(0.72F, 0.82F, 0.78F, 0.61F),
               2.9F
            ),
            36,
            16,
            true,
            true,
            var0 -> {
               if (var0.p.y() < 0.44F) {
                  return Math.abs(var0.p.y() - 0.31F) < 0.035F ? ModelHelper13.m$9(h, 0.8F) : h;
               } else {
                  return ModelHelper13.m$5(K, f, 0.72F + 0.1F * var0.n.y());
               }
            }
         );
      var1.m$8(new ModelRecord(var4 * 1.55F, 1.15F, -0.79F), 0.39F, 0.52F, 0.52F, var0 -> ModelHelper13.m$8(14803934));
      int var5 = 0;

      while (var5 < 4) {
         float var6 = 0.94F + 0.13F * var5;
         float var7 = -1.39F + 0.13F * var5;
         var1.m$i(
            new ModelRecord[]{
               new ModelRecord(var4 * 1.55F - 0.3F, var6, var7),
               new ModelRecord(var4 * 1.55F, var6 + 0.055F, var7 - 0.07F),
               new ModelRecord(var4 * 1.55F + 0.3F, var6, var7)
            },
            ModelHelper6.CallbackLA.of(0.035F),
            var0 -> ModelHelper13.m$8(15987436)
         );
         var5++;
         if (false) {
            break;
         }
      }
   }

   private int l(ModelHelper12 var1) {
      ModelRecord var2 = var1.p;
      int var3 = k(var1);
      float var4 = (float)Math.atan2(var2.x(), -var2.z());
      float var5 = 29.28F - Math.abs(var2.x()) * 0.1F;
      float var6 = k((var5 - var2.y()) / 0.42F) * k((2.05F - Math.abs(var4)) / 0.45F);
      float var7 = ModelHelper10.m$0(
         Math.round(var2.x() * 100.0F + var2.z() * 47.0F), Math.round(var2.y() * 100.0F), 65
      );
      var3 = ModelHelper13.m$5(var3, Q, var6 * (0.22F + var7 * 0.37F));
      float var8 = 219.0F + var2.x() * 96.0F;
      float var9 = 36.0F + (32.0F - var2.y()) / 4.6499996F * 437.0F;
      float var10 = k((-var2.z() - 0.1F) / 0.55F);
      float var11 = k((1.43F - Math.abs(var2.x())) / 0.26F);
      float var12 = var10 * var11;
      float var13 = 1.0F - k((var2.y() - 30.55F) / 0.4F) * (1.0F - k((1.1F - Math.abs(var2.x())) / 0.22F));
      var12 *= var13 * (1.0F - k((var2.y() - 30.95F) / 0.3F));
      if (var12 > 0.0F && var8 >= 0.0F && var9 >= 0.0F && var8 < this.s.getWidth() - 1 && var9 < this.s.getHeight() - 1
         )
       {
         var3 = ModelHelper13.m$5(var3, k(this.s, var8, var9), var12);
      }

      return var3;
   }

   private static int k(ModelHelper12 var0) {
      float var1 = ModelHelper10.m$1(var0.p.x() * 4.0F + var0.p.z(), var0.p.y() * 4.0F, 53);
      int var2 = ModelHelper13.m$5(S, t, (var1 - 0.3F) * 0.14F);
      float var3 = ModelHelper10.m$0(
         Math.round(var0.p.x() * 65.0F + var0.p.z() * 37.0F), Math.round(var0.p.y() * 65.0F), 54
      );
      var2 = ModelHelper13.m$9(var2, 1.0F + (var3 - 0.5F) * 0.035F);
      if (var0.p.y() > 25.0F && var0.p.y() < 28.0F) {
         float var4 = k(Math.abs(var0.p.x()) - (0.6F + (27.6F - var0.p.y()) * 0.14F), var0.p.z() + 0.72F, 0.12F, 0.28F);
         var2 = ModelHelper13.m$5(var2, i, 0.14F * var4);
      }

      return var2;
   }

   private static int b(ModelHelper12 var0) {
      ModelRecord var1 = var0.p;
      float var2 = 24.83F + Math.abs(var1.x()) * 1.25F;
      if (var1.z() < -0.1F && Math.abs(var1.x()) < 1.12F && var1.y() > var2) {
         return k(var0);
      } else {
         float var3 = 0.035F * (float)Math.sin(var1.y() * 6.2F + var1.x() * 2.3F);
         var3 *= k(var1.y() - 16.55F, var1.x(), 1.0F, 4.2F);
         float var4 = ModelHelper10.m$0(
            Math.round(var1.x() * 40.0F + var1.z() * 23.0F), Math.round(var1.y() * 40.0F), 71
         );
         int var5 = ModelHelper13.m$9(f, 0.98F + var3 + (var4 - 0.5F) * 0.025F);
         return var1.y() < 15.83F ? ModelHelper13.m$5(var5, K, 0.24F) : var5;
      }
   }

   private static int X(ModelHelper12 var0) {
      ModelRecord var1 = var0.p;
      float var2 = ModelHelper10.m$0(Math.round(var1.x() * 45.0F + var1.z() * 21.0F), Math.round(var1.y() * 45.0F), 74);
      float var3 = k(var1.y() - 8.4F, var1.z() + 0.75F, 0.9F, 0.4F);
      float var4 = (float)Math.sin(var1.y() * 7.0F + Math.abs(var1.x()) * 2.7F) * (0.04F + var3 * 0.08F);
      int var5 = ModelHelper13.m$5(x, C, 0.13F + var2 * 0.13F + var3 * 0.15F + var4);
      float var6 = Math.abs(Math.abs(var1.x()) - (var1.y() > 8.5F ? 2.72F : 2.3F));
      if (var6 < 0.035F && Math.abs(var1.z()) < 0.28F) {
         var5 = ModelHelper13.m$5(var5, ModelHelper13.m$8(7827562), 0.4F);
      }

      return var1.z() < -1.0F && Math.abs(var1.x()) < 0.045F && var1.y() > 13.8F
         ? ModelHelper13.m$9(var5, 0.55F)
         : var5;
   }

   private static BufferedImage k() {
      String var0 = "/assets/sixtyseven/textures/skins/johnny_sins_reference.jpg";

      try {
         BufferedImage var3;
         try (InputStream var1 = JohnnySinsSkinModel.class.getResourceAsStream(var0)) {
            if (var1 == null) {
               throw new IllegalStateException("Missing bundled Johnny Sins face: " + var0);
            }

            BufferedImage var2 = ImageIO.read(var1);
            if (var2 == null || var2.getWidth() != 426 || var2.getHeight() != 600) {
               throw new IllegalStateException("Johnny Sins face must be the original 426x600 reference");
            }

            var3 = var2;
         }

         return var3;
      } catch (IOException var6) {
         throw new IllegalStateException("Cannot read bundled Johnny Sins face", var6);
      }
   }

   private static int k(BufferedImage var0, float var1, float var2) {
      int var3 = (int)var1;
      int var4 = (int)var2;
      int var5 = ModelHelper13.m$5(var0.getRGB(var3, var4), var0.getRGB(var3 + 1, var4), var1 - var3);
      int var6 = ModelHelper13.m$5(var0.getRGB(var3, var4 + 1), var0.getRGB(var3 + 1, var4 + 1), var1 - var3);
      return ModelHelper13.m$5(var5, var6, var2 - var4);
   }

   private static ModelHelper6.CallbackLC k(ModelRecord... var0) {
      return ModelHelper6.CallbackLC.through(var0);
   }

   private static float X(float var0) {
      return var0 * var0;
   }

   private static float k(float var0, float var1, float var2, float var3) {
      return (float)Math.exp(-(var0 * var0 / (var2 * var2) + var1 * var1 / (var3 * var3)));
   }

   private static float k(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      this.Z.m$d(var1);
      if (var2.emote) {
         this.Z.m$k(var1, var2, this.Z.m$j(var2, this.D));
      }

      for (int var4 = 0; var4 < 2; var4++) {
         if (var4 == 0 ? var2.rightBusy : var2.leftBusy) {
            int var5 = 1;

            while (var5 < 5) {
               var1.m$c(this.R[var4][var5], 72.0F, 0.0F, 0.0F);
               var5++;
               if (false) {
                  break;
               }
            }

            var1.m$c(this.R[var4][0], 40.0F, 0.0F, 0.0F);
         }
      }
   }

   @Override
   public int m$1(boolean var1) {
      this.m$a();
      return this.v[var1 ? 0 : 1];
   }
}
