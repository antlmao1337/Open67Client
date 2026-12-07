package com.sixtyseven.skins.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class ModelHelper7 {
   private final List<String> O = new ArrayList<>();
   private final List<Integer> a = new ArrayList<>();
   private final List<ModelRecord> x = new ArrayList<>();
   private float[] F = new float[6144];
   private float[] D = new float[6144];
   private float[] b = new float[4096];
   private int[] I = new int[4096];
   private float[] E = new float[2048];
   private int K;
   private final ModelHelper7.NestedLD[] k = new ModelHelper7.NestedLD[ModelHelper9.EnumLA.values().length];
   private final ModelHelper7.NestedLA[] h = new ModelHelper7.NestedLA[ModelHelper9.EnumLA.values().length];
   private int o;
   private final ModelHelper4 r;
   private final int u;
   private int t = 1;
   private int n = 1;
   private int X;
   private int l;
   private int m;
   private ModelHelper7.CallbackLF q;
   private ModelHelper9.EnumLA A = ModelHelper9.EnumLA.SOLID;
   private float s = 4.0F;
   private int B = 256;

   public ModelHelper7(int var1) {
      this.u = var1;
      this.r = new ModelHelper4(var1, var1);
      int var3 = 0;

      while (var3 < this.k.length) {
         this.k[var3] = new ModelHelper7.NestedLD();
         this.h[var3] = new ModelHelper7.NestedLA();
         var3++;
         if (false) {
            break;
         }
      }

      this.m$5("root", -1, ModelRecord.ZERO);
   }

   public int m$5(String var1, int var2, ModelRecord var3) {
      this.O.add(var1);
      this.a.add(var2);
      this.x.add(var3);
      return this.O.size() - 1;
   }

   public int m$5(String var1, int var2, float var3, float var4, float var5) {
      return this.m$5(var1, var2, new ModelRecord(var3, var4, var5));
   }

   public ModelRecord m$d(int var1) {
      return this.x.get(var1);
   }

   public ModelHelper7 on(int var1) {
      this.l = var1;
      this.m = var1;
      this.q = null;
      return this;
   }

   public ModelHelper7 m$3(int var1, int var2, ModelHelper7.CallbackLF var3) {
      this.l = var1;
      this.m = var2;
      this.q = var3;
      return this;
   }

   public ModelHelper7 m$2(int var1, int var2, float var3, float var4) {
      return this.m$3(
         var1, var2, (var2x, var3x) -> 1.0F - ModelHelper15.m$9((var2x - var3) / Math.max(1.0E-4F, var4 - var3))
      );
   }

   public ModelHelper7 m$a(ModelHelper9.EnumLA var1) {
      this.A = var1;
      return this;
   }

   public ModelHelper7 m$7(float var1) {
      this.s = var1;
      return this;
   }

   public ModelHelper7 m$h(int var1) {
      this.B = k_int(var1, 4, this.u - 8);
      return this;
   }

   public ModelHelper7 m$b(
      ModelHelper6.CallbackLC var1,
      ModelHelper6.CallbackLB var2,
      int var3,
      int var4,
      boolean var5,
      boolean var6,
      ModelInterface var7
   ) {
      ModelHelper7.NestedLB var9 = new ModelHelper7.NestedLB(var1);
      float[] var10 = new float[2];
      float var11 = 0.0F;

      for (int var12 = 0; var12 <= 12; var12++) {
         float var13 = var12 / 12.0F;
         float var14 = 0.0F;
         ModelRecord var15 = null;
         int var16 = 0;

         while (var16 <= 24) {
            ModelRecord var17 = var9.m$3(var13, (float)(Math.PI + (Math.PI * 2) * var16 / 24.0), var2, var10);
            if (var15 != null) {
               var14 += var17.dist(var15);
            }

            var15 = var17;
            var16++;
            if (false) {
               break;
            }
         }

         var11 = Math.max(var11, var14);
      }

      int var34 = k_int(Math.round(var11 * this.s), 4, this.B);
      int var35 = k_int(Math.round(var9.length * this.s), 2, this.B);
      ModelRecord2 var36 = this.k(var34 + 2, var35 + 2);
      int var37 = var36.x() + 1;
      int var38 = var36.y() + 1;
      ModelHelper12 var39 = new ModelHelper12();

      for (int var18 = -1; var18 <= var35; var18++) {
         int var19 = -1;

         while (var19 <= var34) {
            float var20 = k((var19 + 0.5F) / var34);
            float var21 = k((var18 + 0.5F) / var35);
            this.k(var9, var2, var20, var21, var39, var10);
            this.r.m$d(var37 + var19, var38 + var18, var7.color(var39));
            var19++;
            if (false) {
               break;
            }
         }
      }

      int var40 = var3 + 1;
      int var41 = this.K;
      ModelRecord[] var42 = new ModelRecord[var40 * (var4 + 1)];
      int var43 = 0;

      label125:
      while (var43 <= var4) {
         float var22 = (float)var43 / var4;

         for (int var23 = 0; var23 <= var3; var23++) {
            float var24 = (float)(Math.PI + (Math.PI * 2) * var23 / var3);
            var42[var43 * var40 + var23] = var9.m$3(var22, var24, var2, var10);
            if (false) {
               continue label125;
            }
         }

         var43++;
      }

      var43 = 0;

      while (true) {
         if (var43 > var4) {
            var43 = 0;
            break;
         }

         float var45 = (float)var43 / var4;
         ModelRecord var47 = var9.m$1(var45);
         if (false) {
            break;
         }

         ModelRecord var49 = var9.m$4(var45);
         int var25 = 0;

         while (true) {
            if (var25 <= var3) {
               ModelRecord var26 = var42[var43 * var40 + var25];
               int var27 = var25 == 0 ? var3 - 1 : var25 - 1;
               int var28 = var25 == var3 ? 1 : var25 + 1;
               ModelRecord var29 = var42[var43 * var40 + var28].sub(var42[var43 * var40 + var27]);
               ModelRecord var30 = var42[Math.min(var4, var43 + 1) * var40 + var25]
                  .sub(var42[Math.max(0, var43 - 1) * var40 + var25]);
               ModelRecord var31 = var29.cross(var30);
               ModelRecord var32 = var26.sub(var47);
               if (var31.len() < 1.0E-5F || var32.len() < 0.001F) {
                  var31 = var43 == 0 ? var49.mul(-1.0F) : (var43 == var4 ? var49 : var32);
               }

               var31 = var31.norm();
               if (var32.len() >= 0.001F && var31.dot(var32) < 0.0F) {
                  var31 = var31.mul(-1.0F);
               }

               float var33 = this.q == null ? 1.0F : this.q.of(var45, var26);
               this.k(
                  var26,
                  var31,
                  (var37 + (float)(var34 * var25) / var3) / this.u,
                  (var38 + var35 * var45) / this.u,
                  var33
               );
               var25++;
               if (true) {
                  continue;
               }
            }

            var43++;
            break;
         }
      }

      for (; var43 < var4; var43++) {
         int var46 = 0;

         while (var46 < var3) {
            int var48 = var41 + var43 * var40 + var46;
            int var50 = var48 + 1;
            int var51 = var48 + var40;
            int var52 = var51 + 1;
            this.k(var48, var50, var52);
            this.k(var48, var52, var51);
            var46++;
            if (false) {
               break;
            }
         }
      }

      if (var5) {
         this.k(var9, var2, 0.0F, var3, var7, var10);
      }

      if (var6) {
         this.k(var9, var2, 1.0F, var3, var7, var10);
      }

      return this;
   }

   private void k(
      ModelHelper7.NestedLB var1, ModelHelper6.CallbackLB var2, float var3, int var4, ModelInterface var5, float[] var6
   ) {
      ModelRecord var8 = var1.m$1(var3);
      ModelRecord var9 = var3 == 0.0F ? var1.m$4(0.0F).mul(-1.0F) : var1.m$4(1.0F);
      float var10 = 0.0F;

      for (int var11 = 0; var11 < var4; var11++) {
         var10 = Math.max(var10, var1.m$3(var3, (float)((Math.PI * 2) * var11 / var4), var2, var6).dist(var8));
      }

      if (!(var10 < 0.001F)) {
         int var28 = k_int(Math.round(var10 * 2.0F * this.s), 2, 128);
         ModelRecord2 var12 = this.k(var28 + 2, var28 + 2);
         int var13 = var12.x() + 1;
         int var14 = var12.y() + 1;
         ModelRecord var15 = var1.m$2(var3);
         ModelRecord var16 = var1.m$0(var3);
         ModelHelper12 var17 = new ModelHelper12();
         int var18 = -1;

         label72:
         while (var18 <= var28) {
            int var19 = -1;

            while (var19 <= var28) {
               float var20 = (k((var19 + 0.5F) / var28) * 2.0F - 1.0F) * var10;
               float var21 = (k((var18 + 0.5F) / var28) * 2.0F - 1.0F) * var10;
               var17.p = var8.add(var15.mul(var20)).add(var16.mul(var21));
               var17.n = var9;
               var17.t = var3;
               var17.a = (float)Math.atan2(var21, var20);
               if (false) {
                  continue label72;
               }

               var17.u = (float)((var17.a + Math.PI) / (Math.PI * 2));
               var17.along = var1.m$4(var3);
               this.r.m$d(var13 + var19, var14 + var18, var5.color(var17));
               var19++;
               if (false) {
                  break;
               }
            }

            var18++;
         }

         float var29 = this.q == null ? 1.0F : this.q.of(var3, var8);
         int var30 = this.K;
         this.k(var8, var9, (var13 + var28 / 2.0F) / this.u, (var14 + var28 / 2.0F) / this.u, var29);
         int var31 = this.K;
         int var32 = 0;

         while (true) {
            if (var32 <= var4) {
               float var22 = (float)(Math.PI + (Math.PI * 2) * var32 / var4);
               ModelRecord var23 = var1.m$3(var3, var22, var2, var6);
               ModelRecord var24 = var23.sub(var8);
               float var25 = var24.dot(var15) / var10;
               float var26 = var24.dot(var16) / var10;
               if (false) {
                  break;
               }

               float var27 = this.q == null ? 1.0F : this.q.of(var3, var23);
               this.k(
                  var23,
                  var9,
                  (var13 + (var25 * 0.5F + 0.5F) * var28) / this.u,
                  (var14 + (var26 * 0.5F + 0.5F) * var28) / this.u,
                  var27
               );
               var32++;
               if (true) {
                  continue;
               }
            }

            var32 = 0;
            break;
         }

         while (var32 < var4) {
            this.k(var30, var31 + var32, var31 + var32 + 1);
            var32++;
            if (false) {
               break;
            }
         }
      }
   }

   private void k(
      ModelHelper7.NestedLB var1,
      ModelHelper6.CallbackLB var2,
      float var3,
      float var4,
      ModelHelper12 var5,
      float[] var6
   ) {
      float var7 = (float)(Math.PI + (Math.PI * 2) * var3);
      ModelRecord var8 = var1.m$3(var4, var7, var2, var6);
      float var9 = 0.002F;
      ModelRecord var10 = var1.m$3(var4, var7 + 0.02F, var2, var6).sub(var1.m$3(var4, var7 - 0.02F, var2, var6));
      ModelRecord var11 = var1.m$3(Math.min(1.0F, var4 + var9), var7, var2, var6)
         .sub(var1.m$3(Math.max(0.0F, var4 - var9), var7, var2, var6));
      ModelRecord var12 = var10.cross(var11);
      ModelRecord var13 = var8.sub(var1.m$1(var4));
      if (var12.len() < 1.0E-6F) {
         var12 = var13.len() > 1.0E-4F ? var13 : var1.m$4(var4);
      }

      var12 = var12.norm();
      if (var13.len() > 1.0E-4F && var12.dot(var13) < 0.0F) {
         var12 = var12.mul(-1.0F);
      }

      var5.p = var8;
      var5.n = var12;
      var5.u = var3;
      var5.t = var4;
      var5.a = var7 - (float) (Math.PI * 2) * (float)Math.floor(var7 / (Math.PI * 2));
      var5.along = var1.m$4(var4);
   }

   public ModelHelper7 m$e(ModelRecord var1, ModelRecord var2, ModelRecord var3, ModelRecord var4, ModelInterface var5) {
      ModelRecord var7 = var2.sub(var1).cross(var4.sub(var1)).norm();
      int var8 = k_int(Math.round(Math.max(var1.dist(var2), var4.dist(var3)) * this.s), 2, 256);
      int var9 = k_int(Math.round(Math.max(var1.dist(var4), var2.dist(var3)) * this.s), 2, 256);
      ModelRecord2 var10 = this.k(var8 + 2, var9 + 2);
      int var11 = var10.x() + 1;
      int var12 = var10.y() + 1;
      ModelHelper12 var13 = new ModelHelper12();
      var13.n = var7;
      var13.a = 0.0F;
      var13.along = var4.sub(var1).norm();
      int var14 = -1;

      label54:
      while (var14 <= var9) {
         for (int var15 = -1; var15 <= var8; var15++) {
            var13.u = k((var15 + 0.5F) / var8);
            var13.t = k((var14 + 0.5F) / var9);
            var13.p = var1.lerp(var2, var13.u).lerp(var4.lerp(var3, var13.u), var13.t);
            this.r.m$d(var11 + var15, var12 + var14, var5.color(var13));
            if (false) {
               continue label54;
            }
         }

         var14++;
      }

      var14 = this.K;
      ModelRecord[] var21 = new ModelRecord[]{var1, var2, var3, var4};
      int var16 = 0;

      while (var16 < 4) {
         ModelRecord var17 = var21[var16];
         float var18 = var16 < 2 ? 0.0F : 1.0F;
         float var19 = this.q == null ? 1.0F : this.q.of(var18, var17);
         this.k(
            var17,
            var7,
            (float)(var11 + (var16 != 1 && var16 != 2 ? 0 : var8)) / this.u,
            (var12 + var9 * var18) / this.u,
            var19
         );
         var16++;
         if (false) {
            break;
         }
      }

      this.k(var14, var14 + 1, var14 + 2);
      this.k(var14, var14 + 2, var14 + 3);
      return this;
   }

   public ModelHelper7 m$1(ModelRecord var1, float var2, ModelInterface var3) {
      return this.m$8(var1, var2, var2, var2, var3);
   }

   public ModelHelper7 m$8(ModelRecord var1, float var2, float var3, float var4, ModelInterface var5) {
      int var6 = k_int(Math.round(Math.max(var2, var4) * 7.0F), 12, 28);
      int var7 = k_int(Math.round(var3 * 4.0F), 8, 18);
      return this.m$b(
         ModelHelper6.CallbackLC.line(var1.add(0.0F, -var3, 0.0F), var1.add(0.0F, var3, 0.0F)),
         ModelHelper6.CallbackLB.ellipse(ModelHelper6.CallbackLA.dome(var4), ModelHelper6.CallbackLA.dome(var2)),
         var6,
         var7,
         false,
         false,
         var5
      );
   }

   public ModelHelper7 m$4(
      ModelRecord var1, ModelRecord var2, float var3, float var4, ModelRecord var5, ModelInterface var6
   ) {
      float var7 = var1.dist(var2);
      int var8 = k_int(Math.round(Math.max(var3, var4) * 7.0F), 12, 28);
      int var9 = k_int(Math.round(var7 * 1.6F), 8, 20);
      return this.m$b(
         ModelHelper6.CallbackLC.line(var1, var2, var5),
         ModelHelper6.CallbackLB.ellipse(ModelHelper6.CallbackLA.dome(var4), ModelHelper6.CallbackLA.dome(var3)),
         var8,
         var9,
         false,
         false,
         var6
      );
   }

   public ModelHelper7 m$6(ModelRecord var1, ModelRecord var2, float var3, float var4, ModelInterface var5) {
      ModelRecord var6 = var2.sub(var1).norm();
      ModelRecord var7 = var1.sub(var6.mul(var3));
      ModelRecord var8 = var2.add(var6.mul(var4));
      float var9 = var7.dist(var8);
      int var10 = k_int(Math.round(Math.max(var3, var4) * 9.0F), 10, 24);
      int var11 = k_int(Math.round(var9 * 1.5F), 8, 28);
      return this.m$b(
         ModelHelper6.CallbackLC.line(var7, var8),
         ModelHelper6.CallbackLB.round(ModelHelper6.CallbackLA.capsule(var3, var4, var9)),
         var10,
         var11,
         false,
         false,
         var5
      );
   }

   public ModelHelper7 m$i(ModelRecord[] var1, ModelHelper6.CallbackLA var2, ModelInterface var3) {
      float var5 = 0.0F;
      int var6 = 1;

      while (var6 < var1.length) {
         var5 += var1[var6].dist(var1[var6 - 1]);
         var6++;
         if (false) {
            break;
         }
      }

      float var12 = var2.at(0.0F);
      float var7 = var2.at(1.0F);
      int var8 = k_int(Math.round(Math.max(var12, var7) * 9.0F), 8, 20);
      int var9 = k_int(Math.round(var5 * 1.4F), 8, 40);
      float var10 = Math.min(0.45F, var12 / Math.max(0.001F, var5));
      float var11 = Math.min(0.45F, var7 / Math.max(0.001F, var5));
      return this.m$b(
         ModelHelper6.CallbackLC.through(var1),
         ModelHelper6.CallbackLB.round(var2.soft(var10, var11)),
         var8,
         var9,
         false,
         false,
         var3
      );
   }

   public ModelHelper7 m$c(float[] var1, float[] var2, float[] var3, int[] var4, float[] var5, int[] var6) {
      int var8 = var5.length;
      if (var1.length == var8 * 3
         && var2.length == var8 * 3
         && var3.length == var8 * 2
         && var4.length == var8 * 2
         && var6.length % 3 == 0) {
         for (int var12 : var4) {
            if (var12 < 0 || var12 >= this.O.size()) {
               throw new IllegalArgumentException("Unknown imported mesh bone: " + var12);
            }
         }

         for (int var19 : var6) {
            if (var19 < 0 || var19 >= var8) {
               throw new IllegalArgumentException("Invalid imported mesh index: " + var19);
            }
         }

         int var14 = this.K;
         int var16 = this.l;
         int var18 = this.m;
         int var20 = 0;

         while (true) {
            if (var20 < var8) {
               this.l = var4[var20 * 2];
               this.m = var4[var20 * 2 + 1];
               if (false) {
                  break;
               }

               this.k(
                  new ModelRecord(var1[var20 * 3], var1[var20 * 3 + 1], var1[var20 * 3 + 2]),
                  new ModelRecord(var2[var20 * 3], var2[var20 * 3 + 1], var2[var20 * 3 + 2]),
                  var3[var20 * 2],
                  var3[var20 * 2 + 1],
                  var5[var20]
               );
               var20++;
               if (true) {
                  continue;
               }
            }

            this.l = var16;
            this.m = var18;
            break;
         }

         byte var21 = 0;

         while (var21 < var6.length) {
            this.k(var14 + var6[var21], var14 + var6[var21 + 1], var14 + var6[var21 + 2]);
            var21 += 3;
            if (false) {
               break;
            }
         }

         return this;
      } else {
         throw new IllegalArgumentException("Inconsistent imported mesh arrays");
      }
   }

   public ModelHelper7 m$g(ModelHelper7.CallbackLE var1, int var2, int var3, int var4, int var5, ModelInterface var6) {
      if (var2 >= 1 && var3 >= 1 && var4 >= 1 && var5 >= 1) {
         ModelRecord2 var8 = this.k(var4 + 2, var5 + 2);
         int var9 = var8.x() + 1;
         int var10 = var8.y() + 1;
         ModelHelper12 var11 = new ModelHelper12();

         for (int var12 = -1; var12 <= var5; var12++) {
            int var13 = -1;

            while (var13 <= var4) {
               float var14 = k((var13 + 0.5F) / var4);
               float var15 = k((var12 + 0.5F) / var5);
               k(var1, var14, var15, var11);
               this.r.m$d(var9 + var13, var10 + var12, var6.color(var11));
               var13++;
               if (false) {
                  break;
               }
            }
         }

         int var18 = this.K;
         int var19 = 0;

         label66:
         while (var19 <= var3) {
            int var21 = 0;

            while (var21 <= var2) {
               float var23 = (float)var21 / var2;
               float var16 = (float)var19 / var3;
               if (false) {
                  continue label66;
               }

               k(var1, var23, var16, var11);
               float var17 = this.q == null ? 1.0F : this.q.of(var16, var11.p);
               this.k(var11.p, var11.n, (var9 + var4 * var23) / this.u, (var10 + var5 * var16) / this.u, var17);
               var21++;
               if (false) {
                  break;
               }
            }

            var19++;
         }

         var19 = 0;

         label51:
         while (var19 < var3) {
            for (int var22 = 0; var22 < var2; var22++) {
               int var24 = var18 + var19 * (var2 + 1) + var22;
               int var25 = var24 + var2 + 1;
               this.k(var24, var24 + 1, var25 + 1);
               this.k(var24, var25 + 1, var25);
               if (false) {
                  continue label51;
               }
            }

            var19++;
         }

         return this;
      } else {
         throw new IllegalArgumentException("A surface needs positive mesh and texture dimensions");
      }
   }

   private static void k(ModelHelper7.CallbackLE var0, float var1, float var2, ModelHelper12 var3) {
      float var4 = Math.max(1.0E-4F, Math.min(0.9999F, var1));
      float var5 = Math.max(1.0E-4F, Math.min(0.9999F, var2));
      ModelRecord var6 = var0.at(Math.min(1.0F, var4 + 0.001F), var5).sub(var0.at(Math.max(0.0F, var4 - 0.001F), var5));
      ModelRecord var7 = var0.at(var4, Math.min(1.0F, var5 + 0.001F)).sub(var0.at(var4, Math.max(0.0F, var5 - 0.001F)));
      var3.p = var0.at(var1, var2);
      ModelRecord var8 = var6.cross(var7);
      float var9 = var8.len();
      var3.n = var9 > 1.0E-15F ? var8.mul(1.0F / var9) : ModelRecord.FRONT;
      var3.u = var1;
      var3.t = var2;
      var3.a = var1 * (float) (Math.PI * 2);
      var3.along = var7.norm();
   }

   private void k(ModelRecord var1, ModelRecord var2, float var3, float var4, float var5) {
      if (this.K >= this.E.length) {
         int var6 = this.E.length * 2;
         this.F = Arrays.copyOf(this.F, var6 * 3);
         this.D = Arrays.copyOf(this.D, var6 * 3);
         this.b = Arrays.copyOf(this.b, var6 * 2);
         this.I = Arrays.copyOf(this.I, var6 * 2);
         this.E = Arrays.copyOf(this.E, var6);
      }

      int var7 = this.K;
      this.F[var7 * 3] = var1.x();
      this.F[var7 * 3 + 1] = var1.y();
      this.F[var7 * 3 + 2] = var1.z();
      this.D[var7 * 3] = var2.x();
      this.D[var7 * 3 + 1] = var2.y();
      this.D[var7 * 3 + 2] = var2.z();
      this.b[var7 * 2] = var3;
      this.b[var7 * 2 + 1] = var4;
      this.I[var7 * 2] = this.l;
      this.I[var7 * 2 + 1] = this.m;
      this.E[var7] = this.l == this.m ? 1.0F : k(var5);
      this.K++;
   }

   private void k(int var1, int var2, int var3) {
      float var5 = this.F[var1 * 3];
      float var6 = this.F[var1 * 3 + 1];
      float var7 = this.F[var1 * 3 + 2];
      float var8 = this.F[var2 * 3] - var5;
      float var9 = this.F[var2 * 3 + 1] - var6;
      float var10 = this.F[var2 * 3 + 2] - var7;
      float var11 = this.F[var3 * 3] - var5;
      float var12 = this.F[var3 * 3 + 1] - var6;
      boolean var4 = false;
      float var13 = this.F[var3 * 3 + 2] - var7;
      float var14 = var9 * var13 - var10 * var12;
      float var15 = var10 * var11 - var8 * var13;
      float var16 = var8 * var12 - var9 * var11;
      float var17 = (float)Math.sqrt(var14 * var14 + var15 * var15 + var16 * var16);
      if (!(var17 < 1.0E-7F)) {
         label15: {
            float var18 = this.D[var1 * 3] + this.D[var2 * 3] + this.D[var3 * 3];
            float var19 = this.D[var1 * 3 + 1] + this.D[var2 * 3 + 1] + this.D[var3 * 3 + 1];
            float var20 = this.D[var1 * 3 + 2] + this.D[var2 * 3 + 2] + this.D[var3 * 3 + 2];
            ModelHelper7.NestedLD var21 = this.k[this.A.ordinal()];
            if (var14 * var18 + var15 * var19 + var16 * var20 >= 0.0F) {
               var21.add(var1, var2, var3);
               if (!var4) {
                  break label15;
               }
            }

            var21.add(var1, var3, var2);
         }

         this.h[this.A.ordinal()].add(this.o);
      }
   }

   public ModelHelper7 m$9(int var1) {
      if (var1 >= 0 && var1 <= 63) {
         this.o = var1;
         return this;
      } else {
         throw new IllegalArgumentException("group " + var1);
      }
   }

   private ModelRecord2 k(int var1, int var2) {
      if (this.t + var1 + 1 > this.u) {
         this.t = 1;
         this.n = this.n + this.X + 1;
         this.X = 0;
      }

      if (this.n + var2 + 1 > this.u) {
         throw new IllegalStateException("The atlas is full: make it bigger or lower the density");
      } else {
         ModelRecord2 var3 = new ModelRecord2(this.t, this.n, var1, var2);
         this.t += var1 + 1;
         this.X = Math.max(this.X, var2);
         return var3;
      }
   }

   public ModelHelper7 add(ModelHelper9 var1) {
      int var3 = this.K;
      int var4 = this.l;
      int var5 = this.m;
      ModelHelper9.EnumLA var6 = this.A;
      int var7 = this.o;
      int var8 = 0;

      while (var8 < var1.vertices) {
         this.l = var1.bones[var8 * 2];
         this.m = var1.bones[var8 * 2 + 1];
         this.k(
            new ModelRecord(var1.pos[var8 * 3], var1.pos[var8 * 3 + 1], var1.pos[var8 * 3 + 2]),
            new ModelRecord(var1.normal[var8 * 3], var1.normal[var8 * 3 + 1], var1.normal[var8 * 3 + 2]),
            var1.uv[var8 * 2],
            var1.uv[var8 * 2 + 1],
            var1.weight[var8]
         );
         var8++;
         if (false) {
            break;
         }
      }

      ModelHelper9.EnumLA[] var14 = ModelHelper9.EnumLA.values();
      int var9 = var14.length;
      int var10 = 0;

      label29:
      while (true) {
         if (var10 >= var9) {
            this.l = var4;
            this.m = var5;
            this.A = var6;
            this.o = var7;
            break;
         }

         ModelHelper9.EnumLA var11 = var14[var10];
         this.A = var11;
         if (false) {
            break;
         }

         int[] var12 = var1.tris[var11.ordinal()];

         for (byte var13 = 0; var13 < var12.length; var13 += 3) {
            this.o = var1.groups[var11.ordinal()][var13 / 3];
            this.k(var3 + var12[var13], var3 + var12[var13 + 1], var3 + var12[var13 + 2]);
            if (false) {
               continue label29;
            }
         }

         var10++;
      }

      return this;
   }

   public ModelHelper9 m$c() {
      int[][] var2 = new int[this.k.length][];
      byte[][] var3 = new byte[this.k.length][];
      int var4 = 0;

      while (var4 < var2.length) {
         var2[var4] = this.k[var4].m$0();
         var3[var4] = this.h[var4].m$0();
         var4++;
         if (false) {
            break;
         }
      }

      return new ModelHelper9(
         this.K,
         Arrays.copyOf(this.F, this.K * 3),
         Arrays.copyOf(this.D, this.K * 3),
         Arrays.copyOf(this.b, this.K * 2),
         Arrays.copyOf(this.I, this.K * 2),
         Arrays.copyOf(this.E, this.K),
         var2,
         var3
      );
   }

   public ModelHelper4 m$0() {
      return this.r;
   }

   public NoBone m$f() {
      int var2 = this.O.size();
      int[] var3 = new int[var2];
      float[] var4 = new float[var2 * 3];
      int var5 = 0;

      while (var5 < var2) {
         var3[var5] = this.a.get(var5);
         ModelRecord var6 = this.x.get(var5);
         var4[var5 * 3] = var6.x();
         var4[var5 * 3 + 1] = var6.y();
         var4[var5 * 3 + 2] = var6.z();
         var5++;
         if (false) {
            break;
         }
      }

      return new NoBone(this.O.toArray(new String[0]), var3, var4);
   }

   private static int k_int(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static float k(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   @FunctionalInterface
   public interface CallbackLE {
      ModelRecord at(float var1, float var2);
   }

   @FunctionalInterface
   public interface CallbackLF {
      float of(float var1, ModelRecord var2);
   }

   private static final class NestedLA {
      private byte[] k = new byte[1024];
      private int X;

      void add(int var1) {
         if (this.X >= this.k.length) {
            this.k = Arrays.copyOf(this.k, this.k.length * 2);
         }

         this.k[this.X++] = (byte)var1;
      }

      byte[] m$0() {
         return Arrays.copyOf(this.k, this.X);
      }
   }

   private static final class NestedLB {
      private static final int k = 96;
      final ModelRecord[] centre = new ModelRecord[97];
      final ModelRecord[] tangent = new ModelRecord[97];
      final ModelRecord[] normal = new ModelRecord[97];
      final ModelRecord[] binormal = new ModelRecord[97];
      final float length;

      NestedLB(ModelHelper6.CallbackLC var1) {
         int var3 = 0;

         while (var3 <= 96) {
            this.centre[var3] = var1.at(var3 / 96.0F);
            var3++;
            if (false) {
               break;
            }
         }

         float var11 = 0.0F;
         int var4 = 0;

         while (true) {
            if (var4 > 96) {
               this.length = var11;
               break;
            }

            ModelRecord var5 = this.centre[Math.max(0, var4 - 1)];
            ModelRecord var6 = this.centre[Math.min(96, var4 + 1)];
            if (false) {
               break;
            }

            ModelRecord var7 = var6.sub(var5);
            this.tangent[var4] = var7.len() < 1.0E-6F
               ? (var4 > 0 ? this.tangent[var4 - 1] : ModelRecord.UP)
               : var7.norm();
            if (var4 > 0) {
               var11 += this.centre[var4].dist(this.centre[var4 - 1]);
            }

            var4++;
         }

         ModelRecord var12 = var1.ref();
         ModelRecord var13 = this.tangent[0];
         ModelRecord var14 = var12.sub(var13.mul(var12.dot(var13)));
         if (var14.len() < 1.0E-4F) {
            ModelRecord var15 = Math.abs(var13.y()) < 0.9F ? ModelRecord.UP : ModelRecord.FRONT;
            var14 = var15.sub(var13.mul(var15.dot(var13)));
         }

         this.normal[0] = var14.norm();
         this.binormal[0] = var13.cross(this.normal[0]).norm();
         int var16 = 1;

         while (var16 <= 96) {
            ModelRecord var8 = this.tangent[var16];
            ModelRecord var9 = this.normal[var16 - 1];
            ModelRecord var10 = var9.sub(var8.mul(var9.dot(var8)));
            if (var10.len() < 1.0E-5F) {
               var10 = var9;
            }

            this.normal[var16] = var10.norm();
            this.binormal[var16] = var8.cross(this.normal[var16]).norm();
            var16++;
            if (false) {
               break;
            }
         }
      }

      private int k(float var1, float[] var2) {
         float var3 = Math.max(0.0F, Math.min(1.0F, var1)) * 96.0F;
         int var4 = Math.min(95, (int)Math.floor(var3));
         var2[0] = var3 - var4;
         return var4;
      }

      ModelRecord m$1(float var1) {
         float[] var2 = new float[1];
         int var3 = this.k(var1, var2);
         return this.centre[var3].lerp(this.centre[var3 + 1], var2[0]);
      }

      ModelRecord m$4(float var1) {
         float[] var2 = new float[1];
         int var3 = this.k(var1, var2);
         return this.tangent[var3].lerp(this.tangent[var3 + 1], var2[0]).norm();
      }

      ModelRecord m$2(float var1) {
         float[] var2 = new float[1];
         int var3 = this.k(var1, var2);
         return this.normal[var3].lerp(this.normal[var3 + 1], var2[0]).norm();
      }

      ModelRecord m$0(float var1) {
         float[] var2 = new float[1];
         int var3 = this.k(var1, var2);
         return this.binormal[var3].lerp(this.binormal[var3 + 1], var2[0]).norm();
      }

      ModelRecord m$3(float var1, float var2, ModelHelper6.CallbackLB var3, float[] var4) {
         var3.at(var1, var2, var4);
         return this.m$1(var1).add(this.m$2(var1).mul(var4[0])).add(this.m$0(var1).mul(var4[1]));
      }
   }

   private static final class NestedLD {
      private int[] k = new int[3072];
      private int X;

      void add(int var1, int var2, int var3) {
         if (this.X + 3 > this.k.length) {
            this.k = Arrays.copyOf(this.k, this.k.length * 2);
         }

         this.k[this.X++] = var1;
         this.k[this.X++] = var2;
         this.k[this.X++] = var3;
      }

      int[] m$0() {
         return Arrays.copyOf(this.k, this.X);
      }
   }
}
