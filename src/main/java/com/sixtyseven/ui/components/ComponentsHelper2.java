package com.sixtyseven.ui.components;

import com.sixtyseven.animation.AnimationHelper3;

public final class ComponentsHelper2 {
   public float value;
   private final float X;
   private final float k;

   public ComponentsHelper2() {
      this(18.0F, 14.0F);
   }

   public ComponentsHelper2(float var1, float var2) {
      this.X = var1;
      this.k = var2;
   }

   public ComponentsHelper2(float var1, float var2, float var3) {
      this(var2, var3);
      this.value = var1;
   }

   public float m$0(boolean var1, float var2) {
      this.value = AnimationHelper3.m$0(this.value, var1 ? 1.0F : 0.0F, var1 ? this.X : this.k, var2);
      return this.value;
   }

   public float to(float var1, float var2) {
      this.value = AnimationHelper3.m$0(this.value, var1, var1 > this.value ? this.X : this.k, var2);
      return this.value;
   }

   public ComponentsHelper2 snap(float var1) {
      this.value = var1;
      return this;
   }
}
