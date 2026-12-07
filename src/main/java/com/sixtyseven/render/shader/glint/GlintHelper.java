package com.sixtyseven.render.shader.glint;

public final class GlintHelper {
   private static final ThreadLocal<Boolean> k = ThreadLocal.withInitial(() -> false);

   private GlintHelper() {
   }

   public static boolean active() {
      return k.get();
   }

   public static boolean m$0(boolean var0) {
      boolean var1 = k.get();
      k.set(var0);
      return var1;
   }
}
