package com.sixtyseven.skins.model;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class ModelHelper16 {
   private static final ExecutorService a = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "67client 3D skins");
      var1.setDaemon(true);
      return var1;
   });
   public final String id;
   public final String name;
   public final ModelHelper16.EnumLA group;
   public final String about;
   private volatile ModelHelper9 l;
   private ModelHelper4 X;
   private NoBone b;
   private final AtomicBoolean O = new AtomicBoolean();
   private boolean B;
   private final float[][] r = new float[2][];
   public static int k;

   protected ModelHelper16(String var1, String var2, ModelHelper16.EnumLA var3, String var4) {
      this.id = var1;
      this.name = var2;
      this.group = var3;
      this.about = var4;
   }

   protected abstract void m$6(ModelHelper7 var1);

   protected abstract void m$c(NoBone var1, ModelHelper8 var2);

   public int m$4() {
      return 512;
   }

   public boolean m$8() {
      return true;
   }

   public long groups(ModelHelper8 var1) {
      return -1L;
   }

   public float m$b() {
      return 1.0F;
   }

   public boolean m$9() {
      return true;
   }

   public int m$1(boolean var1) {
      return -1;
   }

   public void m$5() {
   }

   public boolean ready() {
      if (this.l != null) {
         return true;
      } else {
         if (this.O.compareAndSet(false, true)) {
            a.execute(() -> {
               try {
                  this.k();
               } catch (Throwable var2) {
                  System.err.println("[67client] 3D skin " + this.id + " could not be built: " + var2);
               }
            });
         }

         return false;
      }
   }

   public long m$3(float var1) {
      return 0L;
   }

   public void m$e(ModelHelper4 var1, float var2) {
   }

   private synchronized void k() {
      if (this.l == null) {
         ModelHelper7 var1 = new ModelHelper7(this.m$4());
         this.m$6(var1);
         ModelHelper9 var2 = var1.m$c();
         this.X = var1.m$0();
         this.b = var1.m$f();
         this.l = var2;
      }
   }

   public ModelHelper9 m$a() {
      this.k();
      return this.l;
   }

   public ModelHelper4 m$2() {
      this.k();
      return this.X;
   }

   public NoBone m$f() {
      this.k();
      return this.b;
   }

   public NoBone m$0(ModelHelper8 var1) {
      NoBone var2 = this.m$f();
      var2.m$6();
      this.m$c(var2, var1);
      var1.memory.m$0(this, var2, var1.emote, var1.time);
      var2.m$a();
      if (!this.B && var2.m$7() != null) {
         this.B = true;
         var2.m$7().m$e(this.l, var2);
      }

      return var2;
   }

   public boolean m$7(boolean var1, ModelHelper14 var2) {
      NoBone var4 = this.m$f();
      ModelHelper2 var5 = var4.m$7();
      if (var5 == null) {
         return false;
      } else {
         int var6 = var1 ? 0 : 1;
         int var7 = var5.hand[var6];
         if (var7 < 0) {
            return false;
         } else {
            float[] var8 = this.r[var6];
            if (var8 == null) {
               var8 = this.r[var6] = this.k(var4, var7, var5.fore[var6]);
            }

            ModelHelper14 var9 = var4.m$e(var7);
            ModelRecord var10 = var9.m$3(new ModelRecord(var8[0], var8[1], var8[2]));
            var2.m$2();
            var2.m[3] = var10.x();
            var2.m[7] = var10.y();
            var2.m[11] = var10.z();
            float[] var11 = new float[]{
               var8[3], var8[4], var8[5], var8[6], var8[7], var8[8], var8[9], var8[10], var8[11]
            };
            float[] var12 = var9.m;

            for (int var13 = 0; var13 < 3; var13++) {
               for (int var14 = 0; var14 < 3; var14++) {
                  var2.m[var13 * 4 + var14] = var12[var13 * 4] * var11[var14]
                     + var12[var13 * 4 + 1] * var11[3 + var14]
                     + var12[var13 * 4 + 2] * var11[6 + var14];
               }
            }

            return true;
         }
      }
   }

   private float[] k(NoBone var1, int var2, int var3) {
      ModelHelper9 var5 = this.l;
      ModelHelper8 var6 = new ModelHelper8().m$8(0.0F);
      var6.rightBusy = true;
      var6.leftBusy = true;
      long var7 = this.groups(var6);
      boolean[] var9 = var1.m$b(var2);
      boolean[] var10 = new boolean[var5.vertices];
      float var11 = 0.0F;
      float var12 = 0.0F;
      float var13 = 0.0F;
      int var14 = 0;

      for (ModelHelper9.EnumLA var18 : ModelHelper9.EnumLA.values()) {
         int[] var19 = var5.tris[var18.ordinal()];
         byte[] var20 = var5.groups[var18.ordinal()];

         for (byte var21 = 0; var21 < var19.length; var21 += 3) {
            if ((var7 >>> var20[var21 / 3] & 1L) != 0L) {
               for (int var22 = 0; var22 < 3; var22++) {
                  int var23 = var19[var21 + var22];
                  int var24 = var5.weight[var23] >= 0.5F ? var5.bones[var23 * 2] : var5.bones[var23 * 2 + 1];
                  if (!var10[var23] && var9[var24]) {
                     var10[var23] = true;
                     var11 += var5.pos[var23 * 3];
                     var12 += var5.pos[var23 * 3 + 1];
                     var13 += var5.pos[var23 * 3 + 2];
                     var14++;
                  }
               }
            }
         }
      }

      ModelRecord var25 = var1.m$4(var2);
      ModelRecord var26 = var3 >= 0 ? var25.sub(var1.m$4(var3)) : new ModelRecord(0.0F, -1.0F, 0.0F);
      var26 = var26.len() < 0.05F ? new ModelRecord(0.0F, -1.0F, 0.0F) : var26.norm();
      ModelRecord var28 = var14 > 0 ? new ModelRecord(var11 / var14, var12 / var14, var13 / var14).sub(var25) : var26;
      float[] var29 = ModelHelper2.m$2(new ModelRecord(0.0F, -1.0F, 0.0F), var26);
      return new float[]{
         var28.x(),
         var28.y(),
         var28.z(),
         var29[0],
         var29[1],
         var29[2],
         var29[3],
         var29[4],
         var29[5],
         var29[6],
         var29[7],
         var29[8]
      };
   }

   public synchronized void m$d() {
      this.l = null;
      this.O.set(false);
   }

   public static enum EnumLA {
      BRAINROT("Brainrot"),
      PEOPLE("People"),
      CHARACTERS("Characters");

      public final String label;

      private EnumLA(String var3) {
         this.label = var3;
      }
   }
}
