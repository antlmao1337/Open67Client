package com.sixtyseven.skins;

import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper8;
import com.sixtyseven.skins.model.ModelHelper9;
import com.sixtyseven.skins.model.NoBone;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public final class SkinsHelper4 {
   private float[] l = new float[0];
   private float[] k = new float[0];
   private @Nullable ModelHelper16 a;
   private @Nullable boolean[] b;
   private long X = -1L;

   public SkinsHelper4 m$3(ModelHelper16 var1, ModelHelper8 var2) {
      var1.m$5();
      ModelHelper9 var4 = var1.m$a();
      if (this.l.length < var4.vertices * 3) {
         this.l = new float[var4.vertices * 3];
         this.k = new float[var4.vertices * 3];
      }

      NoBone var5 = var1.m$0(var2);
      var5.skin(var4, this.l, this.k);
      this.a = var1;
      this.b = null;
      this.X = var1.groups(var2);
      return this;
   }

   public SkinsHelper4 m$2(@Nullable boolean[] var1) {
      this.b = var1;
      return this;
   }

   public void m$1(float var1, float var2, float var3, float var4) {
      ModelHelper9 var6 = this.a.m$a();
      float var7 = (float)Math.cos(var4);
      float var8 = (float)Math.sin(var4);
      int var9 = 0;

      while (var9 < var6.vertices) {
         float var10 = this.l[var9 * 3];
         float var11 = this.l[var9 * 3 + 1];
         this.l[var9 * 3] = var10 * var7 - var11 * var8 + var1;
         this.l[var9 * 3 + 1] = var10 * var8 + var11 * var7 + var2;
         this.l[var9 * 3 + 2] = this.l[var9 * 3 + 2] + var3;
         float var12 = this.k[var9 * 3];
         float var13 = this.k[var9 * 3 + 1];
         this.k[var9 * 3] = var12 * var7 - var13 * var8;
         this.k[var9 * 3 + 1] = var12 * var8 + var13 * var7;
         var9++;
         if (false) {
            break;
         }
      }
   }

   public float[] m$4() {
      return this.l;
   }

   public void m$6(
      OrderedRenderCommandQueue var1, MatrixStack var2, Identifier var3, int var4, int var5, int var6, boolean var7
   ) {
      ModelHelper16 var9 = this.a;
      if (var9 != null) {
         ModelHelper9 var10 = var9.m$a();

         for (ModelHelper9.EnumLA var14 : ModelHelper9.EnumLA.values()) {
            if (var10.tris[var14.ordinal()].length != 0) {
               var1.submitCustom(
                  var2, m$5(var14, var3, var7), (var5x, var6x) -> this.k(var5x, var6x, var14, var4, var5, var6)
               );
            }
         }
      }
   }

   public void m$0(VertexConsumerProvider var1, Entry var2, Identifier var3, int var4, int var5, int var6) {
      ModelHelper16 var8 = this.a;
      if (var8 != null) {
         ModelHelper9 var9 = var8.m$a();

         for (ModelHelper9.EnumLA var13 : ModelHelper9.EnumLA.values()) {
            if (var9.tris[var13.ordinal()].length > 0) {
               this.k(var2, var1.getBuffer(m$5(var13, var3, false)), var13, var4, var5, var6);
            }
         }
      }
   }

   static RenderLayer m$5(ModelHelper9.EnumLA var0, Identifier var1, boolean var2) {
      return switch (var0) {
         case SOLID -> var2 ? RenderLayers.entityCutout(var1) : RenderLayers.entityCutoutNoCull(var1);
         case DOUBLE -> RenderLayers.entityCutoutNoCull(var1);
         case GLASS -> RenderLayers.entityTranslucent(var1);
      };
   }

   private void k(Entry var1, VertexConsumer var2, ModelHelper9.EnumLA var3, int var4, int var5, int var6) {
      ModelHelper16 var8 = this.a;
      if (var8 != null) {
         ModelHelper9 var9 = var8.m$a();
         int[] var10 = var9.tris[var3.ordinal()];
         byte[] var11 = var9.groups[var3.ordinal()];
         long var12 = this.X;
         boolean[] var14 = this.b;
         float[] var15 = var9.uv;
         int[] var16 = var9.bones;

         for (byte var17 = 0; var17 < var10.length; var17 += 3) {
            if ((var12 >>> var11[var17 / 3] & 1L) != 0L) {
               int var18 = var10[var17];
               int var19 = var10[var17 + 1];
               int var20 = var10[var17 + 2];
               if (var14 == null || var14[var16[var18 * 2]] && var14[var16[var19 * 2]] && var14[var16[var20 * 2]]) {
                  this.k(var1, var2, var18, var15, var4, var5, var6);
                  this.k(var1, var2, var20, var15, var4, var5, var6);
                  this.k(var1, var2, var19, var15, var4, var5, var6);
                  this.k(var1, var2, var19, var15, var4, var5, var6);
               }
            }
         }
      }
   }

   private void k(Entry var1, VertexConsumer var2, int var3, float[] var4, int var5, int var6, int var7) {
      var2.vertex(var1, this.l[var3 * 3] / 16.0F, (24.0F - this.l[var3 * 3 + 1]) / 16.0F, this.l[var3 * 3 + 2] / 16.0F)
         .color(var7)
         .texture(var4[var3 * 2], var4[var3 * 2 + 1])
         .overlay(var6)
         .light(var5)
         .normal(var1, this.k[var3 * 3], -this.k[var3 * 3 + 1], this.k[var3 * 3 + 2]);
   }
}
