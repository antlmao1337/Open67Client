package com.sixtyseven.legacy.render.util;

import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;

public final class UtilHelper {
   private final RenderHelper2 k;

   public UtilHelper(RenderHelper2 var1) {
      this.k = var1;
   }

   public void text(String var1, float var2, float var3, float var4, int var5) {
      this.k.text(InterRegular.REGULAR, var1, var2, var3, var4, var5);
   }

   public float m$5(String var1, float var2) {
      return this.k.width(InterRegular.REGULAR, var1, var2);
   }

   public void m$3(float var1, float var2, float var3, float var4, float var5, int var6) {
      this.k.m$h(var1, var2, var3, var4, var5, var6);
   }

   public void m$1(float var1, float var2, float var3, int var4) {
      this.k.m$5(var1, var2, var3, var4);
   }

   public float m$4() {
      return this.k.m$i();
   }

   public void m$0() {
      this.k.m$3();
   }

   public void m$2() {
      this.k.m$9();
   }
}
