package com.sixtyseven.render.shader.glint;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.Sprite;

public final class GlintHelper3 implements VertexConsumer {
   private final VertexConsumer b;
   private final Sprite X;
   private int l;
   private int k;

   public GlintHelper3(VertexConsumer var1, Sprite var2) {
      this.b = var1;
      this.X = var2;
   }

   @Override
   public VertexConsumer vertex(float x, float y, float z) {
      this.b.vertex(x, y, z);
      return this;
   }

   @Override
   public VertexConsumer color(int red, int green, int blue, int alpha) {
      this.b.color(red, green, blue, alpha);
      return this;
   }

   @Override
   public VertexConsumer color(int argb) {
      this.b.color(argb);
      return this;
   }

   @Override
   public VertexConsumer texture(float u, float v) {
      this.b.texture(u, v);
      this.l = Math.round(
         Math.clamp((u - this.X.getMinU()) / (this.X.getMaxU() - this.X.getMinU()), 0.0F, 1.0F) * 32767.0F
      );
      this.k = Math.round(
         Math.clamp((v - this.X.getMinV()) / (this.X.getMaxV() - this.X.getMinV()), 0.0F, 1.0F) * 32767.0F
      );
      return this;
   }

   @Override
   public VertexConsumer overlay(int u, int v) {
      this.b.overlay(this.l, this.k);
      return this;
   }

   @Override
   public VertexConsumer light(int u, int v) {
      this.b.light(u, v);
      return this;
   }

   @Override
   public VertexConsumer normal(float x, float y, float z) {
      this.b.normal(x, y, z);
      return this;
   }

   @Override
   public VertexConsumer lineWidth(float width) {
      this.b.lineWidth(width);
      return this;
   }
}
