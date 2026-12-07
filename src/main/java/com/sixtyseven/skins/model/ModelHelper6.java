package com.sixtyseven.skins.model;

public final class ModelHelper6 {
   private ModelHelper6() {
   }

   @FunctionalInterface
   public interface CallbackLA {
      float at(float var1);

      static ModelHelper6.CallbackLA of(float var0) {
         return var1 -> var0;
      }

      static ModelHelper6.CallbackLA lerp(float var0, float var1) {
         return var2 -> var0 + (var1 - var0) * var2;
      }

      static ModelHelper6.CallbackLA dome(float var0) {
         return var1 -> {
            float var2 = 2.0F * var1 - 1.0F;
            return var0 * (float)Math.sqrt(Math.max(0.0F, 1.0F - var2 * var2));
         };
      }

      static ModelHelper6.CallbackLA capsule(float var0, float var1, float var2) {
         return var3 -> {
            float var4 = var3 * var2;
            if (var4 < var0) {
               float var7 = (var0 - var4) / var0;
               return var0 * (float)Math.sqrt(Math.max(0.0F, 1.0F - var7 * var7));
            } else {
               float var5 = (1.0F - var3) * var2;
               if (var5 < var1) {
                  float var8 = (var1 - var5) / var1;
                  return var1 * (float)Math.sqrt(Math.max(0.0F, 1.0F - var8 * var8));
               } else {
                  float var6 = (var4 - var0) / Math.max(1.0E-4F, var2 - var0 - var1);
                  return var0 + (var1 - var0) * var6;
               }
            }
         };
      }

      static ModelHelper6.CallbackLA curve(float... var0) {
         return var1 -> {
            if (var0.length == 1) {
               return var0[0];
            } else {
               float var2 = Math.max(0.0F, Math.min(1.0F, var1)) * (var0.length - 1);
               int var3 = Math.min(var0.length - 2, (int)Math.floor(var2));
               float var4 = var2 - var3;
               float var5 = var0[Math.max(0, var3 - 1)];
               float var6 = var0[var3];
               float var7 = var0[var3 + 1];
               float var8 = var0[Math.min(var0.length - 1, var3 + 2)];
               float var9 = 0.5F
                  * (
                     2.0F * var6
                        + (-var5 + var7) * var4
                        + (2.0F * var5 - 5.0F * var6 + 4.0F * var7 - var8) * var4 * var4
                        + (-var5 + 3.0F * var6 - 3.0F * var7 + var8) * var4 * var4 * var4
                  );
               return Math.max(0.0F, var9);
            }
         };
      }

      default ModelHelper6.CallbackLA times(float var1) {
         return var2 -> this.at(var2) * var1;
      }

      default ModelHelper6.CallbackLA soft(float var1, float var2) {
         return var3 -> {
            float var4 = this.at(var3);
            if (var1 > 0.0F && var3 < var1) {
               float var5 = 1.0F - var3 / var1;
               var4 *= (float)Math.sqrt(Math.max(0.0F, 1.0F - var5 * var5));
            }

            if (var2 > 0.0F && var3 > 1.0F - var2) {
               float var6 = 1.0F - (1.0F - var3) / var2;
               var4 *= (float)Math.sqrt(Math.max(0.0F, 1.0F - var6 * var6));
            }

            return var4;
         };
      }
   }

   @FunctionalInterface
   public interface CallbackLB {
      void at(float var1, float var2, float[] var3);

      static ModelHelper6.CallbackLB round(ModelHelper6.CallbackLA var0) {
         return (var1, var2, var3) -> {
            float var4 = var0.at(var1);
            var3[0] = var4 * (float)Math.cos(var2);
            var3[1] = var4 * (float)Math.sin(var2);
         };
      }

      static ModelHelper6.CallbackLB ellipse(ModelHelper6.CallbackLA var0, ModelHelper6.CallbackLA var1) {
         return (var2, var3, var4) -> {
            var4[0] = var0.at(var2) * (float)Math.cos(var3);
            var4[1] = var1.at(var2) * (float)Math.sin(var3);
         };
      }

      static ModelHelper6.CallbackLB squircle(ModelHelper6.CallbackLA var0, ModelHelper6.CallbackLA var1, float var2) {
         float var3 = 2.0F / var2;
         return (var3x, var4, var5) -> {
            float var6 = (float)Math.cos(var4);
            float var7 = (float)Math.sin(var4);
            var5[0] = var0.at(var3x) * Math.signum(var6) * (float)Math.pow(Math.abs(var6), var3);
            var5[1] = var1.at(var3x) * Math.signum(var7) * (float)Math.pow(Math.abs(var7), var3);
         };
      }
   }

   public interface CallbackLC {
      ModelRecord at(float var1);

      default ModelRecord ref() {
         return ModelRecord.FRONT;
      }

      static ModelHelper6.CallbackLC line(ModelRecord var0, ModelRecord var1) {
         return var2 -> var0.lerp(var1, var2);
      }

      static ModelHelper6.CallbackLC line(final ModelRecord var0, final ModelRecord var1, final ModelRecord var2) {
         return new ModelHelper6.CallbackLC() {
            @Override
            public ModelRecord at(float var1x) {
               return var0.lerp(var1, var1x);
            }

            @Override
            public ModelRecord ref() {
               return var2;
            }
         };
      }

      static ModelHelper6.CallbackLC through(ModelRecord... var0) {
         return var1 -> ModelRecord.through(var0, var1);
      }

      static ModelHelper6.CallbackLC through(final ModelRecord var0, final ModelRecord[] var1) {
         return new ModelHelper6.CallbackLC() {
            @Override
            public ModelRecord at(float var1x) {
               return ModelRecord.through(var1, var1x);
            }

            @Override
            public ModelRecord ref() {
               return var0;
            }
         };
      }

      static ModelHelper6.CallbackLC bezier(
         final ModelRecord var0,
         final ModelRecord var1,
         final ModelRecord var2,
         final ModelRecord var3,
         final ModelRecord var4
      ) {
         return new ModelHelper6.CallbackLC() {
            @Override
            public ModelRecord at(float var1x) {
               return ModelRecord.bezier(var0, var1, var2, var3, var1x);
            }

            @Override
            public ModelRecord ref() {
               return var4;
            }
         };
      }
   }
}
