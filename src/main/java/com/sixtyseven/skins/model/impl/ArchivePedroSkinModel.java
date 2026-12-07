package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.ModelHelper10;
import com.sixtyseven.skins.model.ModelHelper12;
import com.sixtyseven.skins.model.ModelHelper13;
import com.sixtyseven.skins.model.ModelHelper15;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper6;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.ModelHelper9;
import com.sixtyseven.skins.model.ModelInterface;
import com.sixtyseven.skins.model.ModelRecord;
import com.sixtyseven.skins.model.NoBone;

public final class ArchivePedroSkinModel extends ModelHelper16 {
   private static final int F = ModelHelper13.m$8(12422509);
   private static final int n = ModelHelper13.m$8(11040089);
   private static final int h = ModelHelper13.m$8(14002311);
   private static final int C = ModelHelper13.m$8(1513237);
   private static final int u = ModelHelper13.m$8(2696481);
   private static final int i = ModelHelper13.m$8(1513757);
   private static final int S = ModelHelper13.m$8(2105895);
   private static final int s = ModelHelper13.m$8(2240060);
   private static final ModelInterface y = ArchivePedroSkinModel::k;
   private static final ModelInterface m = ArchivePedroSkinModel::X;
   private static final ModelInterface v = var0 -> {
      float var1 = (float)Math.sin(var0.p.x() * 34.0F + var0.p.y() * 9.0F + var0.p.z() * 12.0F);
      return ModelHelper13.m$5(
         C, u, 0.16F + 0.15F * var1 + 0.08F * ModelHelper10.m$1(var0.p.x() * 6.0F, var0.p.y() * 8.0F, 113)
      );
   };
   private static final ModelInterface R = ModelInterface.solid(i);
   private static final ModelInterface I = k(S, 0.055F, 117);
   private static final ModelInterface f = ArchivePedroSkinModel::b;
   private static final ModelInterface x = k(ModelHelper13.m$8(14210767), 0.035F, 119);
   private int L;
   private int t;
   private int z;
   private int V;
   private final int[] E = new int[2];
   private final int[] q = new int[2];
   private final int[] o = new int[2];
   private final int[] p = new int[2];
   private final int[] Z = new int[2];
   private final int[] Q = new int[2];
   private final int[] w = new int[2];
   private final int[] D = new int[2];
   private final int[][] J = new int[2][5];
   private final ModelHelper2 A = new ModelHelper2();
   private final ModelHelper2.NestedLC K = new ModelHelper2.NestedLC();

   public ArchivePedroSkinModel() {
      super(
         "archive_pedro",
         "archivePedro",
         ModelHelper16.EnumLA.PEOPLE,
         "Pedro with black rectangular glasses, short dark hair and light stubble. Black polo, dark jeans and sneakers."
      );
   }

   @Override
   public int m$4() {
      return 1024;
   }

   private static float k(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }

   private static ModelHelper6.CallbackLC k(ModelRecord... var0) {
      return ModelHelper6.CallbackLC.through(var0);
   }

   private static int k(ModelHelper12 var0) {
      int var1 = ModelHelper13.m$5(n, F, 0.72F + 0.28F * Math.max(0.0F, -var0.n.z()));
      var1 = ModelHelper13.m$5(var1, h, Math.max(0.0F, var0.n.y()) * 0.09F);
      return ModelHelper13.m$9(
         var1,
         0.99F
            + 0.02F
               * ModelHelper10.m$0(
                  Math.round(var0.p.x() * 23.0F), Math.round(var0.p.y() * 23.0F + var0.p.z() * 5.0F), 101
               )
      );
   }

   private static int X(ModelHelper12 var0) {
      ModelRecord var1 = var0.p;
      int var2 = k(var0);
      if (var1.z() > 0.15F) {
         return var2;
      } else {
         float var3 = Math.abs(var1.x());
         float var4 = 27.65F + 0.57F * k((var3 - 0.45F) / 1.5F);
         float var5 = k((var4 - var1.y()) * 2.3F) * k((var1.y() - 25.8F) * 3.0F);
         float var6 = Math.min(1.0F, k((var3 - 0.85F) * 6.0F) + k((27.1F - var1.y()) * 8.0F));
         float var7 = ModelHelper10.m$0(
            Math.round(var1.x() * 37.0F), Math.round(var1.y() * 41.0F + var1.z() * 13.0F), 102
         );
         var2 = ModelHelper13.m$5(var2, ModelHelper13.m$8(6706763), var5 * var6 * (0.2F + 0.07F * var7));
         float var8 = k((0.87F - var3) * 8.0F)
            * k((var3 - 0.035F) * 15.0F)
            * Math.max(0.0F, 1.0F - Math.abs(var1.y() - (27.65F - var3 * 0.12F)) / 0.18F);
         var2 = ModelHelper13.m$5(var2, C, var8 * (0.36F + 0.08F * var7));
         float var9 = Math.max(0.0F, 1.0F - Math.abs(var3 - 1.35F) / 0.65F)
            * Math.max(0.0F, 1.0F - Math.abs(var1.y() - 28.1F) / 0.6F);
         var2 = ModelHelper13.m$5(var2, ModelHelper13.m$8(12353640), var9 * 0.16F);
         float var10 = Math.max(0.0F, 1.0F - Math.abs(var3 - 0.96F) / 0.6F)
            * Math.max(0.0F, 1.0F - Math.abs(var1.y() - 28.72F) / 0.22F);
         return ModelHelper13.m$5(var2, n, var10 * 0.2F);
      }
   }

   private static ModelInterface k(int var0, float var1, int var2) {
      return var3 -> {
         float var4 = ModelHelper10.m$0(
            Math.round(var3.p.x() * 27.0F + var3.p.z() * 11.0F), Math.round(var3.p.y() * 31.0F), var2
         );
         float var5 = ModelHelper10.m$1(var3.p.x() * 1.6F + var3.p.z() * 2.0F, var3.p.y() * 0.9F, var2 + 1);
         return ModelHelper13.m$9(var0, 1.0F - var1 / 2.0F + var4 * var1 + (var5 - 0.5F) * 0.12F);
      };
   }

   private static int b(ModelHelper12 var0) {
      ModelRecord var1 = var0.p;
      float var2 = ModelHelper10.m$0(
         Math.round(var1.x() * 35.0F + var1.y() * 22.0F), Math.round(var1.z() * 30.0F - var1.y() * 18.0F), 121
      );
      float var3 = Math.max(0.0F, 1.0F - Math.abs(var1.y() - 7.1F) / 1.1F) * Math.max(0.0F, -var0.n.z());
      int var4 = ModelHelper13.m$9(s, 0.94F + var2 * 0.12F + var3 * 0.13F);
      if (Math.abs(Math.abs(var1.x()) - 3.0F) < 0.035F && var1.y() > 2.0F && var1.y() < 13.4F) {
         var4 = ModelHelper13.m$5(var4, ModelHelper13.m$8(7828323), 0.35F);
      }

      return var4;
   }

   @Override
   protected void m$6(ModelHelper7 var1) {
      var1.m$7(6.0F);
      this.k(var1);
      this.b(var1);
      this.l(var1);
      this.a(var1);
      this.X(var1);
      int var3 = 0;

      while (var3 < 2) {
         this.k(var1, var3);
         this.X(var1, var3);
         this.l(var1, var3);
         this.b(var1, var3);
         var3++;
         if (false) {
            break;
         }
      }
   }

   private void k(ModelHelper7 var1) {
      this.L = var1.m$5("hips", 0, 0.0F, 13.8F, 0.0F);
      this.t = var1.m$5("chest", this.L, 0.0F, 16.0F, 0.0F);
      int var3 = var1.m$5("neck", this.t, 0.0F, 24.6F, 0.1F);
      this.z = var1.m$5("head", var3, 0.0F, 26.3F, 0.05F);
      this.V = var1.m$5("jaw", this.z, 0.0F, 27.3F, -0.7F);
      int var4 = 0;

      while (var4 < 2) {
         float var5 = var4 == 0 ? -1.0F : 1.0F;
         String var6 = var4 == 0 ? "R" : "L";
         this.E[var4] = var1.m$5("eye" + var6, this.z, 0.94F * var5, 29.16F, -1.85F);
         this.q[var4] = var1.m$5("lid" + var6, this.z, 0.94F * var5, 29.36F, -1.98F);
         this.o[var4] = var1.m$5("arm" + var6, this.t, 4.4F * var5, 23.6F, 0.0F);
         this.p[var4] = var1.m$5("fore" + var6, this.o[var4], 4.95F * var5, 18.6F, 0.12F);
         this.Z[var4] = var1.m$5("hand" + var6, this.p[var4], 5.1F * var5, 14.0F, -0.1F);
         this.Q[var4] = var1.m$5("thigh" + var6, this.L, 1.7F * var5, 13.8F, 0.0F);
         this.w[var4] = var1.m$5("shin" + var6, this.Q[var4], 1.75F * var5, 7.0F, 0.05F);
         this.D[var4] = var1.m$5("foot" + var6, this.w[var4], 1.8F * var5, 1.4F, 0.1F);
         this.A.arm[var4] = this.o[var4];
         this.A.fore[var4] = this.p[var4];
         this.A.hand[var4] = this.Z[var4];
         this.A.thigh[var4] = this.Q[var4];
         this.A.shin[var4] = this.w[var4];
         this.A.foot[var4] = this.D[var4];
         var4++;
         if (false) {
            break;
         }
      }

      this.A.hips = this.L;
      this.A.chest = this.t;
      this.A.neck = var3;
      this.A.head = this.z;
   }

   private void b(ModelHelper7 var1) {
      var1.on(this.t)
         .m$b(
            k(
               new ModelRecord(0.0F, 13.5F, 0.15F),
               new ModelRecord(0.0F, 18.6F, 0.0F),
               new ModelRecord(0.0F, 22.6F, 0.0F),
               new ModelRecord(0.0F, 24.7F, 0.05F)
            ),
            ModelHelper6.CallbackLB.squircle(
               ModelHelper6.CallbackLA.curve(1.75F, 1.84F, 2.03F, 1.85F, 1.1F),
               ModelHelper6.CallbackLA.curve(3.1F, 3.18F, 3.6F, 4.0F, 1.8F),
               2.5F
            ),
            36,
            32,
            true,
            true,
            var0 -> {
               ModelRecord var1x = var0.p;
               if (var1x.z() < -0.7F && var1x.y() > 23.0F && Math.abs(var1x.x()) < (var1x.y() - 23.0F) * 0.28F) {
                  return 0;
               } else {
                  int var2x = I.color(var0);
                  return var1x.y() < 13.85F ? ModelHelper13.m$9(var2x, 0.8F) : var2x;
               }
            }
         );
      boolean var2 = false;
      var1.on(this.z)
         .m$b(
            ModelHelper6.CallbackLC.line(new ModelRecord(0.0F, 22.9F, 0.15F), new ModelRecord(0.0F, 27.2F, 0.1F)),
            ModelHelper6.CallbackLB.ellipse(
               ModelHelper6.CallbackLA.curve(1.09F, 1.12F, 1.23F), ModelHelper6.CallbackLA.curve(1.28F, 1.22F, 1.3F)
            ),
            24,
            18,
            true,
            true,
            y
         );
      var1.on(this.t);
      int var3 = 0;

      while (true) {
         if (var3 < 2) {
            if (var2) {
               break;
            }

            float var4 = var3 == 0 ? -1.0F : 1.0F;
            var1.m$b(
               k(
                  new ModelRecord(1.05F * var4, 24.8F, -0.7F),
                  new ModelRecord(1.4F * var4, 24.25F, -1.4F),
                  new ModelRecord(0.8F * var4, 23.1F, -1.94F)
               ),
               ModelHelper6.CallbackLB.ellipse(
                  ModelHelper6.CallbackLA.of(0.09F), ModelHelper6.CallbackLA.curve(0.5F, 0.58F, 0.06F)
               ),
               12,
               10,
               true,
               true,
               k(ModelHelper13.m$8(2829619), 0.04F, 125)
            );
            var1.m$i(
               new ModelRecord[]{
                  new ModelRecord(3.08F * var4, 13.85F, -0.35F), new ModelRecord(3.1F * var4, 14.6F, -0.35F)
               },
               ModelHelper6.CallbackLA.of(0.024F),
               ModelInterface.solid(ModelHelper13.m$8(3618876))
            );
            var3++;
            if (!var2) {
               continue;
            }
         }

         var1.m$i(
            new ModelRecord[]{new ModelRecord(0.0F, 23.05F, -2.02F), new ModelRecord(0.0F, 21.65F, -2.08F)},
            ModelHelper6.CallbackLA.of(0.13F),
            I
         );
         break;
      }

      float[] var7 = new float[]{22.0F, 22.65F};
      int var8 = var7.length;
      int var5 = 0;

      while (true) {
         if (var5 < var8) {
            float var6 = var7[var5];
            var1.m$8(
               new ModelRecord(0.0F, var6, -2.2F),
               0.07F,
               0.07F,
               0.035F,
               ModelInterface.solid(ModelHelper13.m$8(7829627))
            );
            if (var2) {
               break;
            }

            var5++;
            if (!var2) {
               continue;
            }
         }

         var1.on(this.L)
            .m$b(
               ModelHelper6.CallbackLC.line(new ModelRecord(0.0F, 12.6F, 0.15F), new ModelRecord(0.0F, 14.0F, 0.15F)),
               ModelHelper6.CallbackLB.squircle(
                  ModelHelper6.CallbackLA.of(1.68F), ModelHelper6.CallbackLA.curve(2.9F, 3.08F), 2.7F
               ),
               28,
               6,
               true,
               true,
               f
            );
         break;
      }
   }

   private void l(ModelHelper7 var1) {
      var1.on(this.z).m$7(15.0F);
      ModelHelper6.CallbackLA var3 = ModelHelper6.CallbackLA.curve(
         0.55F, 1.75F, 2.1F, 2.22F, 2.2F, 2.14F, 1.85F, 1.1F, 0.0F
      );
      ModelHelper6.CallbackLA var4 = ModelHelper6.CallbackLA.curve(
         0.7F, 1.58F, 1.87F, 1.96F, 1.96F, 1.88F, 1.66F, 1.0F, 0.0F
      );
      var1.m$b(
         ModelHelper6.CallbackLC.line(new ModelRecord(0.0F, 25.95F, -0.2F), new ModelRecord(0.0F, 31.8F, 0.13F)),
         ModelHelper6.CallbackLB.squircle(var4, var3, 2.45F),
         64,
         56,
         true,
         false,
         m
      );
      int var5 = 0;

      while (var5 < 2) {
         float var6 = var5 == 0 ? -1.0F : 1.0F;
         var1.on(this.z)
            .m$8(new ModelRecord(2.17F * var6, 28.6F, 0.02F), 0.37F, 0.69F, 0.4F, y)
            .m$8(
               new ModelRecord(2.36F * var6, 28.6F, -0.18F),
               0.16F,
               0.43F,
               0.19F,
               ModelInterface.solid(ModelHelper13.m$8(11171935))
            );
         ModelRecord var7 = new ModelRecord(0.94F * var6, 29.16F, -1.87F);
         var1.on(this.E[var5])
            .m$8(
               var7,
               0.5F,
               0.21F,
               0.23F,
               var1x -> {
                  float var2 = (var1x.p.x() - var7.x()) / 0.18F;
                  float var3x = (var1x.p.y() - var7.y()) / 0.18F;
                  float var4x = var2 * var2 + var3x * var3x;
                  if (!(var1x.p.z() < -2.025F) || !(var4x < 1.0F)) {
                     return ModelHelper13.m$8(13156270);
                  } else if (var2 < -0.16F && var2 > -0.42F && var3x > 0.2F && var3x < 0.5F) {
                     return ModelHelper13.m$8(15657179);
                  } else {
                     return var4x < 0.23F
                        ? ModelHelper13.m$8(1315859)
                        : ModelHelper13.m$5(ModelHelper13.m$8(5389351), ModelHelper13.m$8(2696990), k(var4x));
                  }
               }
            );
         var1.on(this.q[var5])
            .m$i(
               new ModelRecord[]{
                  new ModelRecord(0.44F * var6, 29.16F, -1.96F),
                  new ModelRecord(0.77F * var6, 29.35F, -2.04F),
                  new ModelRecord(1.12F * var6, 29.35F, -2.02F),
                  new ModelRecord(1.44F * var6, 29.17F, -1.93F)
               },
               ModelHelper6.CallbackLA.of(0.065F),
               y
            );
         var1.on(this.z)
            .m$i(
               new ModelRecord[]{
                  new ModelRecord(0.46F * var6, 29.12F, -1.96F),
                  new ModelRecord(0.93F * var6, 28.98F, -2.04F),
                  new ModelRecord(1.43F * var6, 29.13F, -1.93F)
               },
               ModelHelper6.CallbackLA.of(0.037F),
               y
            );
         var1.m$i(
            new ModelRecord[]{
               new ModelRecord(0.33F * var6, 29.69F, -2.0F),
               new ModelRecord(0.9F * var6, 29.82F, -1.99F),
               new ModelRecord(1.67F * var6, 29.65F, -1.72F)
            },
            ModelHelper6.CallbackLA.curve(0.1F, 0.15F, 0.075F),
            v
         );
         var5++;
         if (false) {
            break;
         }
      }

      var1.on(this.z)
         .m$b(
            k(
               new ModelRecord(0.0F, 29.62F, -1.88F),
               new ModelRecord(0.0F, 28.75F, -2.16F),
               new ModelRecord(0.0F, 28.13F, -2.43F)
            ),
            ModelHelper6.CallbackLB.ellipse(
               ModelHelper6.CallbackLA.curve(0.13F, 0.21F, 0.25F), ModelHelper6.CallbackLA.curve(0.23F, 0.25F, 0.33F)
            ),
            24,
            18,
            true,
            true,
            y
         );
      var1.m$8(new ModelRecord(0.0F, 28.1F, -2.43F), 0.36F, 0.25F, 0.29F, y);
      var5 = 0;

      while (var5 < 2) {
         float var9 = var5 == 0 ? -1.0F : 1.0F;
         var1.m$8(new ModelRecord(0.32F * var9, 28.0F, -2.25F), 0.22F, 0.18F, 0.23F, y)
            .m$8(
               new ModelRecord(0.27F * var9, 27.9F, -2.4F),
               0.105F,
               0.045F,
               0.07F,
               ModelInterface.solid(ModelHelper13.m$8(7951425))
            );
         var5++;
         if (false) {
            break;
         }
      }

      var1.on(this.V)
         .m$i(
            new ModelRecord[]{
               new ModelRecord(-0.79F, 27.27F, -1.94F),
               new ModelRecord(-0.32F, 27.29F, -2.04F),
               new ModelRecord(0.0F, 27.23F, -2.06F),
               new ModelRecord(0.34F, 27.29F, -2.04F),
               new ModelRecord(0.79F, 27.27F, -1.94F)
            },
            ModelHelper6.CallbackLA.of(0.038F),
            ModelInterface.solid(ModelHelper13.m$8(7950407))
         );
      var1.m$i(
         new ModelRecord[]{
            new ModelRecord(-0.69F, 27.22F, -1.98F),
            new ModelRecord(0.0F, 27.08F, -2.12F),
            new ModelRecord(0.69F, 27.22F, -1.98F)
         },
         ModelHelper6.CallbackLA.curve(0.02F, 0.055F, 0.02F),
         ModelInterface.solid(ModelHelper13.m$8(11368804))
      );
      var1.m$7(6.0F);
   }

   private void a(ModelHelper7 var1) {
      var1.on(this.z).m$7(9.0F);
      var1.m$b(
         k(
            new ModelRecord(0.0F, 27.7F, 0.16F),
            new ModelRecord(0.0F, 30.1F, 0.16F),
            new ModelRecord(0.16F, 31.6F, 0.04F),
            new ModelRecord(0.24F, 32.32F, 0.16F)
         ),
         ModelHelper6.CallbackLB.ellipse(
            ModelHelper6.CallbackLA.curve(1.3F, 1.73F, 1.99F, 1.94F, 1.7F, 1.1F, 0.0F),
            ModelHelper6.CallbackLA.curve(1.65F, 2.12F, 2.24F, 2.17F, 1.96F, 1.4F, 0.0F)
         ),
         64,
         44,
         true,
         false,
         var0 -> {
            ModelRecord var1x = var0.p;
            float var2 = k(-var1x.z() / 1.4F);
            float var3x = 28.1F + var2 * 2.65F + 0.2F * k(Math.abs(var1x.x()) / 2.1F);
            return var1x.y() < var3x + 0.05F * (float)Math.sin(var1x.x() * 12.0F) ? 0 : v.color(var0);
         }
      );
      int var3 = 0;

      while (true) {
         if (var3 < 7) {
            float var4 = -1.32F + var3 * 0.42F;
            float var5 = Math.abs(var4) / 2.0F;
            float var6 = 32.26F - var5 * 0.32F + 0.1F * (float)Math.sin(var3 * 1.7F);
            if (false) {
               break;
            }

            var1.m$b(
               k(
                  new ModelRecord(var4, 31.4F, -0.9F),
                  new ModelRecord(var4 + 0.15F, var6, -0.43F),
                  new ModelRecord(var4 + 0.3F, var6 - 0.13F, 0.04F)
               ),
               ModelHelper6.CallbackLB.ellipse(
                  ModelHelper6.CallbackLA.curve(0.18F, 0.15F, 0.0F), ModelHelper6.CallbackLA.curve(0.21F, 0.15F, 0.0F)
               ),
               10,
               12,
               true,
               false,
               v
            );
            var3++;
            if (true) {
               continue;
            }
         }

         var1.m$7(6.0F);
         break;
      }
   }

   private void X(ModelHelper7 var1) {
      int var3 = var1.m$5("glasses", this.z, 0.0F, 29.25F, -2.35F);
      var1.on(var3).m$7(12.0F);
      int var4 = 0;

      while (var4 < 2) {
         float var5 = var4 == 0 ? -1.0F : 1.0F;
         var1.m$b(
            k(
               new ModelRecord(0.25F * var5, 29.68F, -2.36F),
               new ModelRecord(0.65F * var5, 29.83F, -2.4F),
               new ModelRecord(1.87F * var5, 29.8F, -2.24F),
               new ModelRecord(2.12F * var5, 29.58F, -2.1F),
               new ModelRecord(2.02F * var5, 28.67F, -2.15F),
               new ModelRecord(1.8F * var5, 28.5F, -2.29F),
               new ModelRecord(0.67F * var5, 28.5F, -2.43F),
               new ModelRecord(0.38F * var5, 28.73F, -2.44F),
               new ModelRecord(0.25F * var5, 29.68F, -2.36F)
            ),
            ModelHelper6.CallbackLB.round(ModelHelper6.CallbackLA.of(0.095F)),
            12,
            72,
            false,
            false,
            R
         );
         var1.m$i(
            new ModelRecord[]{
               new ModelRecord(2.04F * var5, 29.5F, -2.12F),
               new ModelRecord(2.26F * var5, 29.43F, -1.0F),
               new ModelRecord(2.31F * var5, 29.28F, 0.45F),
               new ModelRecord(2.22F * var5, 28.92F, 0.74F)
            },
            ModelHelper6.CallbackLA.curve(0.105F, 0.09F, 0.07F),
            R
         );
         var1.m$8(
            new ModelRecord(2.07F * var5, 29.48F, -2.14F),
            0.065F,
            0.035F,
            0.025F,
            ModelInterface.solid(ModelHelper13.m$8(8816518))
         );
         var1.m$a(ModelHelper9.EnumLA.GLASS)
            .m$b(
               ModelHelper6.CallbackLC.line(
                  new ModelRecord(1.19F * var5, 28.6F, -2.31F),
                  new ModelRecord(1.19F * var5, 29.73F, -2.31F),
                  new ModelRecord(0.14F * var5, 0.0F, -1.0F)
               ),
               ModelHelper6.CallbackLB.squircle(
                  ModelHelper6.CallbackLA.of(0.023F), ModelHelper6.CallbackLA.of(0.79F).soft(0.12F, 0.12F), 5.0F
               ),
               20,
               8,
               true,
               true,
               var0 -> var0.n.z() > -0.3F ? 0 : ModelHelper13.m$1(27, 15197406)
            );
         var1.m$a(ModelHelper9.EnumLA.SOLID);
         var4++;
         if (false) {
            break;
         }
      }

      var1.m$i(
         new ModelRecord[]{
            new ModelRecord(-0.29F, 29.44F, -2.4F),
            new ModelRecord(0.0F, 29.49F, -2.49F),
            new ModelRecord(0.29F, 29.44F, -2.4F)
         },
         ModelHelper6.CallbackLA.of(0.08F),
         R
      );
      var1.m$7(6.0F);
   }

   private void k(ModelHelper7 var1, int var2) {
      float var3 = var2 == 0 ? -1.0F : 1.0F;
      var1.m$3(this.o[var2], this.p[var2], (var0, var1x) -> ModelHelper15.m$9((var1x.y() - 17.9F) / 1.4F))
         .m$b(
            k(
               new ModelRecord(4.05F * var3, 22.8F, 0.0F),
               new ModelRecord(4.8F * var3, 21.2F, 0.0F),
               new ModelRecord(4.95F * var3, 18.6F, 0.12F),
               new ModelRecord(5.1F * var3, 13.8F, -0.1F)
            ),
            ModelHelper6.CallbackLB.ellipse(
               ModelHelper6.CallbackLA.curve(1.0F, 1.03F, 0.9F, 0.79F, 0.58F),
               ModelHelper6.CallbackLA.curve(1.05F, 1.12F, 0.9F, 0.9F, 0.58F)
            ),
            24,
            28,
            true,
            true,
            y
         );
      var1.on(this.o[var2]).m$8(new ModelRecord(3.9F * var3, 23.12F, 0.0F), 1.25F, 1.13F, 1.15F, I);
      var1.m$b(
         k(
            new ModelRecord(4.0F * var3, 23.15F, 0.0F),
            new ModelRecord(4.55F * var3, 22.4F, 0.0F),
            new ModelRecord(4.85F * var3, 20.5F, 0.02F)
         ),
         ModelHelper6.CallbackLB.squircle(
            ModelHelper6.CallbackLA.curve(1.08F, 1.2F, 1.05F), ModelHelper6.CallbackLA.curve(1.15F, 1.27F, 1.08F), 2.4F
         ),
         24,
         14,
         true,
         true,
         var0 -> var0.p.y() < 20.68F ? ModelHelper13.m$9(I.color(var0), 0.78F) : I.color(var0)
      );
   }

   private void X(ModelHelper7 var1, int var2) {
      float var4 = var2 == 0 ? -1.0F : 1.0F;
      float var5 = 5.1F * var4;
      var1.on(this.Z[var2]).m$7(9.0F).m$8(new ModelRecord(var5, 13.25F, -0.14F), 0.57F, 0.89F, 0.4F, y);
      int var6 = 0;

      while (var6 < 4) {
         float var7 = -0.48F + var6 * 0.25F;
         float var8 = var6 == 0 ? 0.8F : (var6 == 1 ? 1.04F : (var6 == 2 ? 0.96F : 0.72F));
         String var10 = var2 == 0 ? "R" : "L";
         int var9 = var1.m$5("finger" + var6 + var10, this.Z[var2], var5, 12.9F, var7);
         this.J[var2][var6] = var9;
         var1.on(var9)
            .m$6(
               new ModelRecord(var5 + 0.08F * var4, 12.9F, var7),
               new ModelRecord(var5 + 0.12F * var4, 12.9F - var8, var7 - 0.03F),
               0.15F,
               0.13F,
               y
            );
         var6++;
         if (false) {
            break;
         }
      }

      var6 = var1.m$5("thumb" + (var2 == 0 ? "R" : "L"), this.Z[var2], var5 - 0.4F * var4, 13.5F, -0.3F);
      this.J[var2][4] = var6;
      var1.on(var6)
         .m$6(
            new ModelRecord(var5 - 0.4F * var4, 13.5F, -0.3F),
            new ModelRecord(var5 - 0.62F * var4, 12.8F, -0.56F),
            0.22F,
            0.18F,
            y
         );
      var1.m$7(6.0F);
   }

   private void l(ModelHelper7 var1, int var2) {
      float var3 = var2 == 0 ? -1.0F : 1.0F;
      var1.m$3(this.Q[var2], this.w[var2], (var0, var1x) -> ModelHelper15.m$9((var1x.y() - 6.3F) / 1.4F))
         .m$b(
            k(
               new ModelRecord(1.65F * var3, 13.7F, 0.15F),
               new ModelRecord(1.75F * var3, 7.0F, 0.05F),
               new ModelRecord(1.8F * var3, 1.55F, 0.1F)
            ),
            ModelHelper6.CallbackLB.squircle(
               ModelHelper6.CallbackLA.curve(1.57F, 1.45F, 1.15F, 1.06F, 0.9F),
               ModelHelper6.CallbackLA.curve(1.46F, 1.35F, 1.07F, 0.93F, 0.84F),
               2.5F
            ),
            26,
            30,
            true,
            true,
            f
         );
      var1.on(this.Q[var2])
         .m$i(
            new ModelRecord[]{
               new ModelRecord(2.7F * var3, 13.4F, -1.18F),
               new ModelRecord(2.45F * var3, 12.55F, -1.39F),
               new ModelRecord(2.15F * var3, 12.25F, -1.48F)
            },
            ModelHelper6.CallbackLA.of(0.032F),
            ModelInterface.solid(ModelHelper13.m$8(5263450))
         );
      var1.m$i(
         new ModelRecord[]{
            new ModelRecord(1.0F * var3, 13.15F, 1.64F),
            new ModelRecord(1.04F * var3, 11.9F, 1.61F),
            new ModelRecord(1.7F * var3, 11.65F, 1.62F),
            new ModelRecord(2.42F * var3, 11.9F, 1.47F),
            new ModelRecord(2.45F * var3, 13.15F, 1.48F)
         },
         ModelHelper6.CallbackLA.of(0.027F),
         ModelInterface.solid(ModelHelper13.m$8(6052953))
      );
   }

   private void b(ModelHelper7 var1, int var2) {
      float var4 = (var2 == 0 ? -1 : 1) * 1.8F;
      var1.on(this.D[var2])
         .m$b(
            ModelHelper6.CallbackLC.line(
               new ModelRecord(var4, 0.26F, 1.25F), new ModelRecord(var4, 0.26F, -2.35F), ModelRecord.UP
            ),
            ModelHelper6.CallbackLB.squircle(
               ModelHelper6.CallbackLA.of(0.25F),
               ModelHelper6.CallbackLA.curve(0.7F, 0.97F, 1.02F, 0.85F).soft(0.06F, 0.08F),
               4.0F
            ),
            24,
            18,
            true,
            true,
            x
         );
      ModelHelper6.CallbackLB var5 = ModelHelper6.CallbackLB.squircle(
         ModelHelper6.CallbackLA.curve(0.66F, 0.8F, 0.56F, 0.3F).soft(0.05F, 0.14F),
         ModelHelper6.CallbackLA.curve(0.69F, 0.91F, 0.96F, 0.77F).soft(0.05F, 0.1F),
         2.8F
      );
      var1.m$b(
         ModelHelper6.CallbackLC.line(
            new ModelRecord(var4, 0.65F, 1.19F), new ModelRecord(var4, 0.65F, -2.32F), ModelRecord.UP
         ),
         (var1x, var2x, var3) -> {
            var5.at(var1x, var2x, var3);
            var3[0] = Math.max(-0.13F, var3[0]);
         },
         24,
         20,
         true,
         true,
         k(ModelHelper13.m$8(2698030), 0.05F, 137)
      );
      var1.m$8(new ModelRecord(var4, 1.12F, -0.45F), 0.43F, 0.12F, 0.88F, k(ModelHelper13.m$8(3684666), 0.04F, 138));
      int var6 = 0;

      while (var6 < 4) {
         float var7 = 0.1F - var6 * 0.31F;
         float var8 = 1.39F - var6 * 0.07F;
         var1.m$i(
            new ModelRecord[]{
               new ModelRecord(var4 - 0.4F, var8 - 0.06F, var7),
               new ModelRecord(var4, var8, var7 - 0.13F),
               new ModelRecord(var4 + 0.4F, var8 - 0.06F, var7 - 0.2F)
            },
            ModelHelper6.CallbackLA.of(0.038F),
            ModelInterface.solid(ModelHelper13.m$8(12894648))
         );
         var6++;
         if (false) {
            break;
         }
      }
   }

   @Override
   protected void m$c(NoBone var1, ModelHelper8 var2) {
      this.A.m$d(var1);
      this.k(var1, var2);
      if (var2.emote) {
         this.A.m$k(var1, var2, this.A.m$j(var2, this.K));
      } else if (!var2.picture || var2.firstPerson) {
         k(var1, var2, this.t, 1);
         k(var1, var2, this.z, 0);
         int var4 = 0;

         while (var4 < 2) {
            k(var1, var2, this.o[var4], var4 == 0 ? 2 : 3);
            k(var1, var2, this.Q[var4], var4 == 0 ? 4 : 5);
            var4++;
            if (false) {
               break;
            }
         }
      }
   }

   private void k(NoBone var1, ModelHelper8 var2) {
      for (int var4 = 0; var4 < 2; var4++) {
         if (var4 == 0 ? var2.rightBusy : var2.leftBusy) {
            float var5 = var4 == 0 ? 1.0F : -1.0F;
            int var6 = 0;

            while (var6 < 4) {
               var1.m$c(this.J[var4][var6], 0.0F, 0.0F, var5 * 72.0F);
               var6++;
               if (false) {
                  break;
               }
            }

            var1.m$c(this.J[var4][4], 0.0F, -var5 * 18.0F, var5 * 38.0F);
         }
      }
   }

   private static void k(NoBone var0, ModelHelper8 var1, int var2, int var3) {
      var0.m$c(var2, var1.m$g(var3), var1.m$h(var3), var1.m$i(var3));
      var0.m$9(var2, var1.m$b(var3), var1.m$c(var3), var1.m$d(var3));
   }

   @Override
   public int m$1(boolean var1) {
      return this.o[var1 ? 0 : 1];
   }
}
