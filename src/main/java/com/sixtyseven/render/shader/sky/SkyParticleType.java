package com.sixtyseven.render.shader.sky;

public enum SkyParticleType {
   MOTES("mote", 0.14F, 0.2F, 1.0F, 0.0F),
   SPARKS("spark", 0.05F, 0.32F, 0.85F, 0.0F),
   PETALS("petal", -0.55F, 0.45F, 2.4F, 1.7F);

   private final String k;
   private final float l;
   private final float X;
   private final float a;
   private final float B;

   private SkyParticleType(String var3, float var4, float var5, float var6, float var7) {
      this.k = var3;
      this.l = var4;
      this.X = var5;
      this.a = var6;
      this.B = var7;
   }

   public String sprite() {
      return this.k;
   }

   public float drift() {
      return this.l;
   }

   public float sway() {
      return this.X;
   }

   public float scale() {
      return this.a;
   }

   public float spin() {
      return this.B;
   }
}
