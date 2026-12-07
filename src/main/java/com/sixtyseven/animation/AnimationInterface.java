package com.sixtyseven.animation;

@FunctionalInterface
public interface AnimationInterface {
   AnimationInterface LINEAR = var0 -> var0;
   AnimationInterface OUT_CUBIC = var0 -> 1.0F - (float)Math.pow(1.0F - var0, 3.0);
   AnimationInterface OUT_QUART = var0 -> 1.0F - (float)Math.pow(1.0F - var0, 4.0);
   AnimationInterface OUT_QUINT = var0 -> 1.0F - (float)Math.pow(1.0F - var0, 5.0);
   AnimationInterface OUT_EXPO = var0 -> var0 >= 1.0F ? 1.0F : 1.0F - (float)Math.pow(2.0, -10.0F * var0);
   AnimationInterface IN_CUBIC = var0 -> var0 * var0 * var0;
   AnimationInterface IN_OUT_CUBIC = var0 -> var0 < 0.5F
      ? 4.0F * var0 * var0 * var0
      : 1.0F - (float)Math.pow(-2.0F * var0 + 2.0F, 3.0) / 2.0F;
   AnimationInterface OUT_BACK = var0 -> {
      float var1 = 1.45F;
      float var2 = var1 + 1.0F;
      return 1.0F + var2 * (float)Math.pow(var0 - 1.0F, 3.0) + var1 * (float)Math.pow(var0 - 1.0F, 2.0);
   };

   float apply(float var1);
}
