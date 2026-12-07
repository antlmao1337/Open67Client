package com.sixtyseven.ui.components;

public abstract class ComponentsHelper {
   public float x;
   public float y;
   public float w;
   public float h;
   private float b = -1.0E9F;
   private float k = -1.0E9F;
   private float l = 1.0E9F;
   private float a = 1.0E9F;

   public abstract float height(float var1);

   public final void render(ComponentsHelper4 var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.h = this.height(var4);
      float[] var6 = var1.m$0();
      this.b = var6[0];
      this.k = var6[1];
      this.l = var6[2];
      this.a = var6[3];
      this.m$7(var1, var5);
   }

   protected abstract void m$7(ComponentsHelper4 var1, boolean var2);

   public boolean m$d(ComponentsHelper4 var1) {
      return this.m$d(var1, this.x, this.y, this.w, this.h);
   }

   public boolean m$d(ComponentsHelper4 var1, float var2, float var3, float var4, float var5) {
      return var1.mouseX >= Math.max(var2, this.b)
         && var1.mouseX < Math.min(var2 + var4, this.l)
         && var1.mouseY >= Math.max(var3, this.k)
         && var1.mouseY < Math.min(var3 + var5, this.a);
   }

   public boolean m$j(ComponentsHelper4 var1, int var2) {
      return false;
   }

   public void m$l(ComponentsHelper4 var1, int var2) {
   }

   public void m$k(ComponentsHelper4 var1) {
   }

   public boolean m$m(ComponentsHelper4 var1, double var2) {
      return false;
   }

   public boolean m$f(ComponentsHelper4 var1, int var2, int var3) {
      return false;
   }

   public boolean m$2(ComponentsHelper4 var1, int var2) {
      return false;
   }

   public void m$5() {
   }
}
