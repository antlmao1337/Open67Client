package com.sixtyseven.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.sixtyseven.render.font.FontHelper;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.render.font.InvalidFont;
import java.util.Arrays;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;

public final class RenderHelper2 {
   private static final int f = 10;
   private static final int K = 16;
   private DrawContext L;
   private Matrix3x2fStack s;
   private float E = 1.0F;
   private float l = 1.0F;
   private final float[] O = new float[256];
   private int I;
   private boolean X;
   private float F;
   private float a;
   private float h;
   private float k;
   private final float[] r = new float[64];
   private int q;
   private float t = 1.0F;
   private int x;
   private final float[] u = new float[160];
   private final float[] w = new float[160];
   private final float[] n = new float[40];
   private final Map<TextureSetup, RenderHelper2.NestedLA> b = new IdentityHashMap<>();
   private int A;
   public float time;
   public float dt;
   private long o;
   private final Map<Identifier, TextureSetup> m = new HashMap<>();
   private GpuSampler B;
   private GpuSampler D;

   public void m$2(DrawContext var1, float var2) {
      this.L = var1;
      this.s = var1.getMatrices();
      this.E = MinecraftClient.getInstance().getWindow().getScaleFactor();
      this.l = var2;
      this.s.pushMatrix();
      this.s.scale(var2);
      this.I = 0;
      this.X = false;
      this.q = 0;
      this.t = 1.0F;
      this.x = 0;
      long var3 = System.nanoTime();
      this.dt = this.o == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.o) / 1.0E9F);
      this.o = var3;
      this.time = this.time + this.dt;
   }

   public void m$8() {
      this.s.popMatrix();
      this.L = null;
   }

   public DrawContext m$b() {
      return this.L;
   }

   public float m$i() {
      return (float)Math.sqrt(this.s.m00() * this.s.m00() + this.s.m01() * this.s.m01()) * this.E;
   }

   public float m$v() {
      return this.l;
   }

   public void m$m() {
      this.s.pushMatrix();
   }

   public void m$j() {
      this.s.popMatrix();
   }

   public void m$1a(float var1, float var2) {
      this.s.translate(var1, var2);
   }

   public void scale(float var1) {
      this.s.scale(var1);
   }

   public void scale(float var1, float var2, float var3) {
      this.s.translate(var2, var3);
      this.s.scale(var1);
      this.s.translate(-var2, -var3);
   }

   public void m$w(float var1, float var2, float var3) {
      this.s.translate(var2, var3);
      this.s.rotate(var1);
      this.s.translate(-var2, -var3);
   }

   public void m$3() {
      this.x++;
   }

   public void m$9() {
      this.x = Math.max(0, this.x - 1);
   }

   public void m$n(float var1) {
      this.r[this.q++] = this.t;
      this.t = this.t * Math.max(0.0F, Math.min(1.0F, var1));
   }

   public void m$k() {
      this.t = this.r[--this.q];
   }

   public float m$0() {
      return this.t;
   }

   public void m$o(float var1, float var2, float var3, float var4) {
      int var7 = this.I * 4;
      this.O[var7] = this.F;
      this.O[var7 + 1] = this.a;
      this.O[var7 + 2] = this.h;
      this.O[var7 + 3] = this.X ? this.k : Float.NaN;
      this.I++;
      float var8 = this.X(var1, var2);
      float var9 = this.k(var1, var2);
      float var10 = this.X(var1 + var3, var2 + var4);
      float var11 = this.k(var1 + var3, var2 + var4);
      float var12 = Math.min(var8, var10);
      float var13 = Math.min(var9, var11);
      float var14 = Math.max(var8, var10);
      float var15 = Math.max(var9, var11);
      if (this.X) {
         var12 = Math.max(var12, this.F);
         var13 = Math.max(var13, this.a);
         var14 = Math.min(var14, this.h);
         var15 = Math.min(var15, this.k);
      }

      this.F = var12;
      this.a = var13;
      this.h = Math.max(var12, var14);
      this.k = Math.max(var13, var15);
      this.X = true;
   }

   public void m$l() {
      this.I--;
      int var1 = this.I * 4;
      this.F = this.O[var1];
      this.a = this.O[var1 + 1];
      this.h = this.O[var1 + 2];
      float var2 = this.O[var1 + 3];
      this.X = !Float.isNaN(var2);
      this.k = this.X ? var2 : 0.0F;
   }

   public float m$c(float var1, float var2) {
      return this.X(var1, var2);
   }

   public float m$d(float var1, float var2) {
      return this.k(var1, var2);
   }

   public boolean m$e(float var1, float var2) {
      if (!this.X) {
         return true;
      } else {
         float var3 = this.X(var1, var2);
         float var4 = this.k(var1, var2);
         return var3 >= this.F && var3 <= this.h && var4 >= this.a && var4 <= this.k;
      }
   }

   private float X(float var1, float var2) {
      return this.s.m00() * var1 + this.s.m10() * var2 + this.s.m20();
   }

   private float k(float var1, float var2) {
      return this.s.m01() * var1 + this.s.m11() * var2 + this.s.m21();
   }

   private boolean k() {
      return this.x == 0 && this.s.m01() == 0.0F && this.s.m10() == 0.0F;
   }

   public float m$z(float var1) {
      if (!this.k()) {
         return var1;
      } else {
         float var2 = (this.s.m00() * var1 + this.s.m20()) * this.E;
         return (Math.round(var2) / this.E - this.s.m20()) / this.s.m00();
      }
   }

   public float m$10(float var1) {
      if (!this.k()) {
         return var1;
      } else {
         float var2 = (this.s.m11() * var1 + this.s.m21()) * this.E;
         return (Math.round(var2) / this.E - this.s.m21()) / this.s.m11();
      }
   }

   public void m$p(float var1, float var2, float var3, float var4, float var5, int var6) {
      this.k(var1, var2, var3, var4, var5, var5, var5, var5, var6, var6, var6, var6, 0.0F, 0.0F);
   }

   public void m$p(
      float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9
   ) {
      this.k(var1, var2, var3, var4, var5, var6, var7, var8, var9, var9, var9, var9, 0.0F, 0.0F);
   }

   public void m$r(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10
   ) {
      this.k(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var10, var9, 0.0F, 0.0F);
   }

   public void m$s(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10
   ) {
      this.k(var1, var2, var3, var4, var5, var6, var7, var8, var9, var9, var10, var10, 0.0F, 0.0F);
   }

   public void m$s(float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      this.k(var1, var2, var3, var4, var5, var5, var5, var5, var6, var6, var7, var7, 0.0F, 0.0F);
   }

   public void m$r(float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      this.k(var1, var2, var3, var4, var5, var5, var5, var5, var6, var7, var7, var6, 0.0F, 0.0F);
   }

   public void m$q(float var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8, int var9) {
      this.k(var1, var2, var3, var4, var5, var5, var5, var5, var6, var7, var8, var9, 0.0F, 0.0F);
   }

   public void m$12(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      this.k(var1, var2, var3, var4, var5, var5, var5, var5, var7, var7, var7, var7, var6, 0.0F);
   }

   public void m$13(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      this.k(var1, var2, var3, var4, var5, var5, var5, var5, var7, var7, var8, var8, var6, 0.0F);
   }

   public void m$11(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      this.k(var1, var2, var3, var4, var5, var5, var5, var5, var7, var7, var7, var7, 0.0F, var6);
   }

   public void m$5(float var1, float var2, float var3, int var4) {
      this.k(
         var1 - var3, var2 - var3, var3 * 2.0F, var3 * 2.0F, var3, var3, var3, var3, var4, var4, var4, var4, 0.0F, 0.0F
      );
   }

   public void m$t(float var1, float var2, float var3, float var4, int var5) {
      this.k(
         var1 - var3, var2 - var3, var3 * 2.0F, var3 * 2.0F, var3, var3, var3, var3, var5, var5, var5, var5, var4, 0.0F
      );
   }

   private void k(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10,
      int var11,
      int var12,
      float var13,
      float var14
   ) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F) && !(this.t <= 0.002F)) {
         if (this.k()) {
            float var15 = this.m$z(var1 + var3);
            float var16 = this.m$10(var2 + var4);
            var1 = this.m$z(var1);
            var2 = this.m$10(var2);
            var3 = Math.max(var15 - var1, 0.5F / this.m$i());
            var4 = Math.max(var16 - var2, 0.5F / this.m$i());
         }

         float var18 = var3 * 0.5F;
         float var19 = var4 * 0.5F;
         float var17 = 2.0F / this.m$i() + var14;
         this.k(
            Position.ROUND_RECT,
            var1 + var18,
            var2 + var19,
            var18 + var17,
            var19 + var17,
            var9,
            var10,
            var11,
            var12,
            k_int(var18, var19),
            k(var5, var6, var7, var8),
            var13,
            var14
         );
      }
   }

   public void m$y(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F) && !(this.t <= 0.002F) && RenderHelper.m$0(var7) != 0) {
         float var8 = var3 * 0.5F;
         float var9 = var4 * 0.5F;
         float var10 = var6 * 3.0F + 2.0F / this.m$i();
         this.k(
            Position.SHADOW,
            var1 + var8,
            var2 + var9,
            var8 + var10,
            var9 + var10,
            var7,
            var7,
            var7,
            var7,
            k_int(var8, var9),
            k(var5, var5, var5, var5),
            0.0F,
            var6
         );
      }
   }

   public void m$1(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      if (!(var6 <= 1.0E-4F) && !(this.t <= 0.002F)) {
         var6 = Math.min(var6, (float) (Math.PI * 2));
         float var8 = var3 - var4 * 0.5F;
         float var9 = var4 * 0.5F;
         float var10 = var5 + var6 * 0.5F;
         var10 = (float)(var10 % (Math.PI * 2));
         float var11 = 2.0F / this.m$i();
         int var12 = k_int(var8, var9);
         int var13 = Math.round(var10 * 1000.0F) & 65535 | Math.round(var6 * 0.5F * 1000.0F) << 16;
         this.k(Position.ARC, var1, var2, var3 + var11, var3 + var11, var7, var7, var7, var7, var12, var13, 0.0F, 0.0F);
      }
   }

   public void m$u(
      float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9
   ) {
      if (!(var6 <= 1.0E-4F) && !(this.t <= 0.002F)) {
         float var10 = (var3 + var4) * 0.5F;
         float var11 = (var4 - var3) * 0.5F;
         float var12 = (float)((var5 + var6 * 0.5F) % (Math.PI * 2));
         float var13 = 2.0F / this.m$i();
         int var14 = k_int(var10, var11);
         int var15 = Math.round(var12 * 1000.0F) & 65535 | Math.round(var6 * 0.5F * 1000.0F) << 16;
         this.k(
            Position.RING_SEGMENT,
            var1,
            var2,
            var4 + var13,
            var4 + var13,
            var9,
            var9,
            var9,
            var9,
            var14,
            var15,
            var8,
            var7 * 0.5F
         );
      }
   }

   public void m$h(float var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = var3 - var1;
      float var8 = var4 - var2;
      float var9 = (float)Math.sqrt(var7 * var7 + var8 * var8);
      if (!(var9 < 1.0E-4F) && !(this.t <= 0.002F)) {
         var7 /= var9;
         var8 /= var9;
         float var10 = var9 * 0.5F + var5 * 0.5F;
         float var11 = var5 * 0.5F;
         float var12 = 2.0F / this.m$i();
         float var13 = (var1 + var3) * 0.5F;
         float var14 = (var2 + var4) * 0.5F;
         float var15 = var10 + var12;
         float var16 = var11 + var12;
         k(
            this.n,
            0,
            var13 - var7 * var15 + var8 * var16,
            var14 - var8 * var15 - var7 * var16,
            -var15,
            -var16,
            0.0F,
            0.0F,
            var6
         );
         k(
            this.n,
            1,
            var13 + var7 * var15 + var8 * var16,
            var14 + var8 * var15 - var7 * var16,
            var15,
            -var16,
            0.0F,
            0.0F,
            var6
         );
         k(
            this.n,
            2,
            var13 + var7 * var15 - var8 * var16,
            var14 + var8 * var15 + var7 * var16,
            var15,
            var16,
            0.0F,
            0.0F,
            var6
         );
         k(
            this.n,
            3,
            var13 - var7 * var15 - var8 * var16,
            var14 - var8 * var15 + var7 * var16,
            -var15,
            var16,
            0.0F,
            0.0F,
            var6
         );
         this.k(
            Position.ROUND_RECT,
            TextureSetup.empty(),
            true,
            false,
            this.n,
            4,
            k_int(var10, var11),
            k(var11, var11, var11, var11),
            0.0F,
            0.0F
         );
      }
   }

   public void m$4(float var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = var3 * 0.5F;
      this.m$m();
      this.m$w(var5, var1, var2);
      this.m$h(var1 - var7, var2 - var7 * 0.5F, var1, var2 + var7 * 0.5F, var4, var6);
      this.m$h(var1, var2 + var7 * 0.5F, var1 + var7, var2 - var7 * 0.5F, var4, var6);
      this.m$j();
   }

   private void k(
      RenderPipeline var1,
      float var2,
      float var3,
      float var4,
      float var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      float var12,
      float var13
   ) {
      k(this.n, 0, var2 - var4, var3 - var5, -var4, -var5, 0.0F, 0.0F, var6);
      k(this.n, 1, var2 + var4, var3 - var5, var4, -var5, 0.0F, 0.0F, var7);
      k(this.n, 2, var2 + var4, var3 + var5, var4, var5, 0.0F, 0.0F, var8);
      k(this.n, 3, var2 - var4, var3 + var5, -var4, var5, 0.0F, 0.0F, var9);
      this.k(var1, TextureSetup.empty(), true, false, this.n, 4, var10, var11, var12, var13);
   }

   private static int k_int(float var0, float var1) {
      int var2 = Math.max(-32768, Math.min(32767, Math.round(var0 * 8.0F)));
      int var3 = Math.max(-32768, Math.min(32767, Math.round(var1 * 8.0F)));
      return var2 & 65535 | var3 << 16;
   }

   private static int k(float var0, float var1, float var2, float var3) {
      return k(var0) | k(var1) << 8 | k(var2) << 16 | k(var3) << 24;
   }

   private static int k(float var0) {
      return Math.max(0, Math.min(255, (int)Math.ceil(var0 - 0.01F)));
   }

   private static void k(
      float[] var0, int var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8
   ) {
      int var9 = var1 * 10;
      var0[var9] = var2;
      var0[var9 + 1] = var3;
      var0[var9 + 2] = var4;
      var0[var9 + 3] = var5;
      var0[var9 + 4] = var6;
      var0[var9 + 5] = var7;
      var0[var9 + 6] = var8 >> 16 & 0xFF;
      var0[var9 + 7] = var8 >> 8 & 0xFF;
      var0[var9 + 8] = var8 & 0xFF;
      var0[var9 + 9] = var8 >>> 24;
   }

   public TextureSetup m$18(Identifier var1, boolean var2) {
      AbstractTexture var3 = MinecraftClient.getInstance().getTextureManager().getTexture(var1);
      GpuTextureView var4 = var3.getGlTextureView();
      if (this.B == null) {
         this.B = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
         this.D = RenderSystem.getSamplerCache().get(FilterMode.NEAREST);
      }

      return TextureSetup.of(var4, var2 ? this.B : this.D);
   }

   public void image(
      TextureSetup var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11
   ) {
      this.k(Position.ROUND_TEXTURE, var1, var2, var3, var4, var5, var7, var8, var9, var10, var11, var11, var6, 0.0F);
   }

   public void image(
      TextureSetup var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8
   ) {
      this.k(
         Position.ROUND_TEXTURE,
         var1,
         var2,
         var3,
         var4,
         var5,
         0.0F,
         0.0F,
         1.0F,
         1.0F,
         var8,
         var8,
         var7,
         Math.max(0.001F, var6)
      );
   }

   public void m$x(TextureSetup var1, float var2, float var3, float var4, float var5, int var6, int var7, float var8) {
      this.k(Position.SDF_MASK, var1, var2, var3, var4, var5, 0.0F, 0.0F, 1.0F, 1.0F, var6, var7, var8, 0.0F);
   }

   public float m$f(ItemStack var1, float var2, float var3, float var4) {
      if (!var1.isEmpty() && !(this.t < 0.3F)) {
         float var5 = this.k() ? this.m$g(var4) : var4;
         float var6 = var2 - var5 / 2.0F;
         float var7 = var3 - var5 / 2.0F;
         if (this.k()) {
            var6 = this.m$z(var6);
            var7 = this.m$10(var7);
         }

         boolean var8 = false;
         if (this.X) {
            float var9 = this.X(var6, var7);
            float var10 = this.k(var6, var7);
            float var11 = this.X(var6 + var5, var7 + var5);
            float var12 = this.k(var6 + var5, var7 + var5);
            if (var11 <= this.F || var9 >= this.h || var12 <= this.a || var10 >= this.k) {
               return var5;
            }

            if (var9 < this.F || var11 > this.h || var10 < this.a || var12 > this.k) {
               this.s.pushMatrix();
               this.s.identity();
               this.L
                  .enableScissor(
                     (int)Math.floor(this.F), (int)Math.floor(this.a), (int)Math.ceil(this.h), (int)Math.ceil(this.k)
                  );
               this.s.popMatrix();
               var8 = true;
            }
         }

         this.s.pushMatrix();
         this.s.translate(var6, var7);
         this.s.scale(var5 / 16.0F);
         this.L.drawItem(var1, 0, 0);
         this.s.popMatrix();
         if (var8) {
            this.L.disableScissor();
         }

         return var5;
      } else {
         return var4;
      }
   }

   public float m$g(float var1) {
      float var2 = this.m$i();
      float var3 = var1 * var2;
      return var3 < 12.0F ? var1 : Math.max(16, Math.round(var3 / 16.0F) * 16) / var2;
   }

   public void m$a(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10,
      int var11,
      int var12
   ) {
      if (!(this.t <= 0.002F)) {
         k(this.n, 0, var1, var2, 0.0F, 0.0F, 0.0F, 0.0F, var9);
         k(this.n, 1, var3, var4, 0.0F, 0.0F, 0.0F, 0.0F, var10);
         k(this.n, 2, var5, var6, 0.0F, 0.0F, 0.0F, 0.0F, var11);
         k(this.n, 3, var7, var8, 0.0F, 0.0F, 0.0F, 0.0F, var12);
         this.k(
            Position.ROUND_RECT, TextureSetup.empty(), true, false, this.n, 4, k_int(2000.0F, 2000.0F), 0, 0.0F, 0.0F
         );
      }
   }

   private void k(
      RenderPipeline var1,
      TextureSetup var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11,
      int var12,
      float var13,
      float var14
   ) {
      if (!(var5 <= 0.0F) && !(var6 <= 0.0F) && !(this.t <= 0.002F)) {
         if (this.k() && var1 == Position.ROUND_TEXTURE) {
            float var15 = this.m$z(var3 + var5);
            float var16 = this.m$10(var4 + var6);
            var3 = this.m$z(var3);
            var4 = this.m$10(var4);
            var5 = var15 - var3;
            var6 = var16 - var4;
         }

         float var17 = var5 * 0.5F;
         float var18 = var6 * 0.5F;
         k(this.n, 0, var3, var4, var7, var8, -var17, -var18, var11);
         k(this.n, 1, var3 + var5, var4, var9, var8, var17, -var18, var12);
         k(this.n, 2, var3 + var5, var4 + var6, var9, var10, var17, var18, var12);
         k(this.n, 3, var3, var4 + var6, var7, var10, -var17, var18, var11);
         this.k(var1, var2, true, true, this.n, 4, 0, k_int(var17, var18), var13, var14);
      }
   }

   private void k(
      RenderPipeline var1,
      TextureSetup var2,
      boolean var3,
      boolean var4,
      float[] var5,
      int var6,
      int var7,
      int var8,
      float var9,
      float var10
   ) {
      float[] var12 = this.u;
      int var13 = 0;

      while (true) {
         if (var13 < var6) {
            int var14 = var13 * 10;
            System.arraycopy(var5, var14, var12, var14, 10);
            float var15 = var5[var14];
            float var16 = var5[var14 + 1];
            var12[var14] = this.X(var15, var16);
            if (false) {
               break;
            }

            var12[var14 + 1] = this.k(var15, var16);
            var13++;
            if (true) {
               continue;
            }
         }

         var13 = var6;
         break;
      }

      float[] var25 = var12;
      if (this.X) {
         float var26 = Float.MAX_VALUE;
         float var28 = Float.MAX_VALUE;
         float var17 = -Float.MAX_VALUE;
         float var18 = -Float.MAX_VALUE;
         int var19 = 0;

         while (true) {
            if (var19 < var6) {
               var26 = Math.min(var26, var12[var19 * 10]);
               var17 = Math.max(var17, var12[var19 * 10]);
               if (false) {
                  return;
               }

               var28 = Math.min(var28, var12[var19 * 10 + 1]);
               var18 = Math.max(var18, var12[var19 * 10 + 1]);
               var19++;
               if (true) {
                  continue;
               }
            }

            if (var17 <= this.F || var26 >= this.h || var18 <= this.a || var28 >= this.k) {
               return;
            }

            if (!(var26 < this.F) && !(var17 > this.h) && !(var28 < this.a) && !(var18 > this.k)) {
               break;
            }

            var13 = k(var12, var13, this.w, 0, this.F, true);
            var13 = k(this.w, var13, var12, 0, this.h, false);
            var13 = k(var12, var13, this.w, 1, this.a, true);
            var13 = k(this.w, var13, var12, 1, this.k, false);
            if (var13 < 3) {
               return;
            }
            break;
         }
      }

      int var27 = var13 == 4 ? 1 : var13 - 2;
      int var29 = var27 * 4;
      float[] var30 = new float[var29 * 4];
      int[] var31 = new int[var29];
      int[] var32 = var4 ? new int[var29] : null;
      int var20 = 0;
      if (var13 == 4) {
         for (int var21 = 0; var21 < 4; var21++) {
            var20 = this.k(var25, var21, var30, var31, var32, var20);
         }
      } else {
         int var36 = 1;

         while (var36 < var13 - 1) {
            var20 = this.k(var25, 0, var30, var31, var32, var20);
            var20 = this.k(var25, var36, var30, var31, var32, var20);
            var20 = this.k(var25, var36 + 1, var30, var31, var32, var20);
            var20 = this.k(var25, var36 + 1, var30, var31, var32, var20);
            var36++;
            if (false) {
               break;
            }
         }
      }

      RenderHelper4 var37 = new RenderHelper4(
         var1, var2, this.L.scissorStack.peekLast(), var3, var30, var31, var32, var29, var7, var8, var9, var10
      );
      if (var37.visible()) {
         this.L.state.addSimpleElement(var37);
      }
   }

   private int k(float[] var1, int var2, float[] var3, int[] var4, int[] var5, int var6) {
      int var7 = var2 * 10;
      var3[var6 * 4] = var1[var7];
      var3[var6 * 4 + 1] = var1[var7 + 1];
      var3[var6 * 4 + 2] = var1[var7 + 2];
      var3[var6 * 4 + 3] = var1[var7 + 3];
      int var8 = Math.round(var1[var7 + 9] * this.t);
      var4[var6] = Math.max(0, Math.min(255, var8)) << 24
         | Math.round(var1[var7 + 6]) << 16
         | Math.round(var1[var7 + 7]) << 8
         | Math.round(var1[var7 + 8]);
      if (var5 != null) {
         var5[var6] = k_int(var1[var7 + 4], var1[var7 + 5]);
      }

      return var6 + 1;
   }

   private static int k(float[] var0, int var1, float[] var2, int var3, float var4, boolean var5) {
      int var7 = 0;

      for (int var8 = 0; var8 < var1; var8++) {
         int var9 = (var8 + 1) % var1;
         int var10 = var8 * 10;
         int var11 = var9 * 10;
         float var12 = var0[var10 + var3];
         float var13 = var0[var11 + var3];
         boolean var14 = var5 ? var12 >= var4 : var12 <= var4;
         boolean var15 = var5 ? var13 >= var4 : var13 <= var4;
         if (var14 && var7 < 16) {
            System.arraycopy(var0, var10, var2, var7 * 10, 10);
            var7++;
         }

         if (var14 != var15 && var7 < 16) {
            float var16 = (var4 - var12) / (var13 - var12);
            int var17 = var7 * 10;
            int var18 = 0;

            while (var18 < 10) {
               var2[var17 + var18] = var0[var10 + var18] + (var0[var11 + var18] - var0[var10 + var18]) * var16;
               var18++;
               if (false) {
                  break;
               }
            }

            var2[var17 + var3] = var4;
            var7++;
         }
      }

      return var7;
   }

   public float width(InvalidFont var1, String var2, float var3) {
      return this.width(var1, var2, var3, false);
   }

   public float width(InvalidFont var1, String var2, float var3, boolean var4) {
      float var6 = 0.0F;
      int var7 = -1;
      InvalidFont var8 = null;
      int var9 = 0;

      while (var9 < var2.length()) {
         int var10 = var2.codePointAt(var9);
         var9 += Character.charCount(var10);
         InvalidFont var11 = var1.m$1(var10);
         if (var7 >= 0 && var11 == var8) {
            var6 += var11.m$4(var7, var10);
         }

         var6 += var4 && var10 >= 48 && var10 <= 57 ? var11.m$7() : var11.m$0(var10);
         var7 = var10;
         var8 = var11;
         if (false) {
            break;
         }
      }

      return var6 * var3;
   }

   public String m$7(InvalidFont var1, String var2, float var3, float var4) {
      if (this.width(var1, var2, var3) <= var4) {
         return var2;
      } else {
         float var6 = this.width(var1, "…", var3);
         int var7 = var2.length();

         while (var7 > 0 && this.width(var1, var2.substring(0, var7), var3) + var6 > var4) {
            var7--;
         }

         return var2.substring(0, var7).stripTrailing() + "…";
      }
   }

   public float text(InvalidFont var1, String var2, float var3, float var4, float var5, int var6) {
      return this.m$6(var1, var2, var3, var4 + var1.ascent * var5, var5, var6, false);
   }

   public float m$15(InvalidFont var1, String var2, float var3, float var4, float var5, int var6) {
      return this.m$6(var1, var2, var3, var4 + var1.capHeight * var5 * 0.5F, var5, var6, false);
   }

   public float m$15(InvalidFont var1, String var2, float var3, float var4, float var5, int var6, boolean var7) {
      return this.m$6(var1, var2, var3, var4 + var1.capHeight * var5 * 0.5F, var5, var6, var7);
   }

   public float m$16(
      InvalidFont var1, String var2, float var3, float var4, float var5, int var6, int var7, boolean var8
   ) {
      this.A = RenderHelper.m$3(var7, this.t);
      float var9 = this.m$6(var1, var2, var3, var4 + var1.capHeight * var5 * 0.5F, var5, var6, var8);
      this.A = 0;
      return var9;
   }

   public float m$14(InvalidFont var1, String var2, float var3, float var4, float var5, int var6) {
      float var7 = this.width(var1, var2, var5);
      return this.m$6(var1, var2, var3 - var7 * 0.5F, var4 + var1.capHeight * var5 * 0.5F, var5, var6, false);
   }

   public float m$17(InvalidFont var1, String var2, float var3, float var4, float var5, int var6, boolean var7) {
      float var8 = this.width(var1, var2, var5, var7);
      return this.m$6(var1, var2, var3 - var8, var4 + var1.capHeight * var5 * 0.5F, var5, var6, var7);
   }

   public void icon(int var1, float var2, float var3, float var4, int var5) {
      this.m$6(
         InterRegular.ICONS,
         new String(Character.toChars(var1)),
         var2 - var4 * 0.5F,
         var3 + var4 * 0.5F,
         var4,
         var5,
         false
      );
   }

   public void icon(int var1, float var2, float var3, float var4, int var5, float var6) {
      if (Math.abs(var6) < 1.0E-4F) {
         this.icon(var1, var2, var3, var4, var5);
      } else {
         this.m$m();
         this.m$w(var6, var2, var3);
         this.m$3();
         this.icon(var1, var2, var3, var4, var5);
         this.m$9();
         this.m$j();
      }
   }

   public float m$6(InvalidFont var1, String var2, float var3, float var4, float var5, int var6, boolean var7) {
      if (!var2.isEmpty() && !(this.t <= 0.002F) && RenderHelper.m$0(var6) != 0) {
         boolean var9 = this.k();
         float var10 = this.m$i();
         float var11 = var5 * var10;
         float var12 = var9 ? Math.round(var11 * 4.0F) / 4.0F : Math.max(4.0F, (float)Math.round(var11));
         float var13 = var11 / var12;
         float var14 = var11;
         boolean var15 = this.s.m01() != 0.0F || this.s.m10() != 0.0F;
         float var16 = this.X(var3, var4) * this.E;
         float var17 = this.k(var3, var4) * this.E;
         if (var9) {
            var17 = Math.round(var17);
            var16 = Math.round(var16 * 4.0F) / 4.0F;
         }

         float var18 = 1.0F / this.E;
         int var19 = RenderHelper.m$3(var6, this.t);
         float var20 = 0.0F;
         int var21 = -1;
         InvalidFont var22 = null;
         float var23 = 1.0F;
         float var24 = 0.0F;
         if (var15) {
            float var25 = (float)Math.sqrt(this.s.m00() * this.s.m00() + this.s.m01() * this.s.m01());
            var23 = this.s.m00() / var25;
            var24 = this.s.m01() / var25;
         }

         int var42 = 0;

         while (var42 < var2.length()) {
            int var26 = var2.codePointAt(var42);
            var42 += Character.charCount(var26);
            InvalidFont var27 = var1.m$1(var26);
            if (var21 >= 0 && var27 == var22) {
               var20 += var27.m$4(var21, var26) * var14;
            }

            var21 = var26;
            var22 = var27;
            boolean var28 = var7 && var26 >= 48 && var26 <= 57;
            float var29 = var27.m$0(var26);
            float var30 = var28 ? var27.m$7() : var29;
            float var31 = var28 ? (var30 - var29) * 0.5F * var14 : 0.0F;
            if (var26 != 32) {
               float var32 = var16 + (var20 + var31) * (var15 ? 1 : 1);
               int var33 = 0;
               float var34 = var32;
               if (var9) {
                  float var35 = (float)Math.floor(var32);
                  var33 = Math.min(3, (int)((var32 - var35) * 4.0F));
                  var34 = var35;
               }

               FontHelper.PageData var43 = InterRegular.ATLAS.m$0(var27, var12, var26, var33);
               label85:
               if (!var43.empty()) {
                  float var36;
                  float var37;
                  label83: {
                     if (var9) {
                        var36 = var34 + var43.left();
                        var37 = var17 - var43.top();
                        if (true) {
                           break label83;
                        }
                     }

                     var36 = var32 + var43.left() * var13;
                     var37 = var17 - var43.top() * var13;
                  }

                  float var38 = var43.width() * (var9 ? 1.0F : var13);
                  float var39 = var43.height() * (var9 ? 1.0F : var13);
                  if (var15) {
                     float var40 = var20 + var31 + var43.left() * var13;
                     float var41 = -var43.top() * var13;
                     this.k(var43, var16, var17, var40, var41, var38, var39, var23, var24, var18, var19);
                     if (true) {
                        break label85;
                     }
                  }

                  this.k(var43, var36 * var18, var37 * var18, (var36 + var38) * var18, (var37 + var39) * var18, var19);
               }
            }

            var20 += var30 * var14;
         }

         this.k_void();
         return var20 / var10;
      } else {
         return this.width(var1, var2, var5, var7);
      }
   }

   private void k(FontHelper.PageData var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = var1.u0();
      float var8 = var1.v0();
      float var9 = var1.u1();
      float var10 = var1.v1();
      if (this.X) {
         if (var4 <= this.F || var2 >= this.h || var5 <= this.a || var3 >= this.k) {
            return;
         }

         if (var2 < this.F) {
            var7 += (var9 - var7) * (this.F - var2) / (var4 - var2);
            var2 = this.F;
         }

         if (var4 > this.h) {
            var9 -= (var9 - var7) * (var4 - this.h) / (var4 - var2);
            var4 = this.h;
         }

         if (var3 < this.a) {
            var8 += (var10 - var8) * (this.a - var3) / (var5 - var3);
            var3 = this.a;
         }

         if (var5 > this.k) {
            var10 -= (var10 - var8) * (var5 - this.k) / (var5 - var3);
            var5 = this.k;
         }
      }

      RenderHelper2.NestedLA var11 = this.b.computeIfAbsent(var1.page(), var0 -> new RenderHelper2.NestedLA());
      int var12 = this.A != 0 ? this.A : var6;
      var11.add(var2, var3, var7, var8, var6);
      var11.add(var4, var3, var9, var8, var6);
      var11.add(var4, var5, var9, var10, var12);
      var11.add(var2, var5, var7, var10, var12);
   }

   private void k(
      FontHelper.PageData var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11
   ) {
      RenderHelper2.NestedLA var13 = this.b.computeIfAbsent(var1.page(), var0 -> new RenderHelper2.NestedLA());
      float[][] var14 = new float[][]{
         {var4, var5, var1.u0(), var1.v0()},
         {var4 + var6, var5, var1.u1(), var1.v0()},
         {var4 + var6, var5 + var7, var1.u1(), var1.v1()},
         {var4, var5 + var7, var1.u0(), var1.v1()}
      };

      for (float[] var18 : var14) {
         float var19 = var2 + var18[0] * var8 - var18[1] * var9;
         float var20 = var3 + var18[0] * var9 + var18[1] * var8;
         var13.add(var19 * var10, var20 * var10, var18[2], var18[3], var11);
         if (false) {
            break;
         }
      }
   }

   private void k_void() {
      if (!this.b.isEmpty()) {
         for (Entry var3 : this.b.entrySet()) {
            RenderHelper2.NestedLA var4 = (RenderHelper2.NestedLA)var3.getValue();
            if (var4.count != 0) {
               float[] var5 = Arrays.copyOf(var4.xyuv, var4.count * 4);
               int[] var6 = Arrays.copyOf(var4.colors, var4.count);
               RenderHelper4 var7 = new RenderHelper4(
                  Position.TEXT,
                  (TextureSetup)var3.getKey(),
                  this.L.scissorStack.peekLast(),
                  false,
                  var5,
                  var6,
                  null,
                  var4.count,
                  0,
                  0,
                  0.0F,
                  0.0F
               );
               if (var7.visible()) {
                  this.L.state.addSimpleElement(var7);
               }

               var4.count = 0;
            }
         }
      }
   }

   public Matrix3x2f m$19() {
      return new Matrix3x2f(this.s);
   }

   private static final class NestedLA {
      float[] xyuv = new float[1024];
      int[] colors = new int[256];
      int count;

      void add(float var1, float var2, float var3, float var4, int var5) {
         if (this.count >= this.colors.length) {
            this.xyuv = Arrays.copyOf(this.xyuv, this.xyuv.length * 2);
            this.colors = Arrays.copyOf(this.colors, this.colors.length * 2);
         }

         int var6 = this.count * 4;
         this.xyuv[var6] = var1;
         this.xyuv[var6 + 1] = var2;
         this.xyuv[var6 + 2] = var3;
         this.xyuv[var6 + 3] = var4;
         this.colors[this.count++] = var5;
      }
   }
}
