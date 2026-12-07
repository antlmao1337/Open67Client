package com.sixtyseven.ui.components;

import com.sixtyseven.config.Pink;
import com.sixtyseven.render.RenderHelper2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.cursor.Cursor;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;

public final class ComponentsHelper4 {
   public final RenderHelper2 ui = new RenderHelper2();
   public float mouseX;
   public float mouseY;
   public float width;
   public float height;
   public float uiScale;
   public float base;
   public Object focus;
   public Object dragging;
   private Cursor B = Cursor.DEFAULT;
   private final float[] O = new float[256];
   private int l;
   private float b = -1.0E9F;
   private float X = -1.0E9F;
   private float a = 1.0E9F;
   private float k = 1.0E9F;

   public void layout() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      Window var2 = var1.getWindow();
      float var3 = Pink.m$0().uiScale;
      this.uiScale = Math.max(0.5F, Math.min(3.0F, var2.getFramebufferHeight() / 1080.0F * var3));
      this.base = this.uiScale / var2.getScaleFactor();
      this.width = var2.getFramebufferWidth() / this.uiScale;
      this.height = var2.getFramebufferHeight() / this.uiScale;
   }

   public float m$d(double var1) {
      return (float)(var1 / this.base);
   }

   public void m$a(double var1, double var3) {
      this.mouseX = this.m$d(var1);
      this.mouseY = this.m$d(var3);
   }

   public boolean m$6(float var1, float var2, float var3, float var4) {
      return this.mouseX >= var1 && this.mouseX < var1 + var3 && this.mouseY >= var2 && this.mouseY < var2 + var4;
   }

   public void m$9() {
      this.l = 0;
      this.b = this.X = -1.0E9F;
      this.a = this.k = 1.0E9F;
   }

   public void m$8(float var1, float var2, float var3, float var4) {
      int var5 = this.l++ * 4;
      this.O[var5] = this.b;
      this.O[var5 + 1] = this.X;
      this.O[var5 + 2] = this.a;
      this.O[var5 + 3] = this.k;
      this.b = Math.max(this.b, var1);
      this.X = Math.max(this.X, var2);
      this.a = Math.min(this.a, var1 + var3);
      this.k = Math.min(this.k, var2 + var4);
      this.ui.m$o(var1, var2, var3, var4);
   }

   public void m$7() {
      int var1 = --this.l * 4;
      this.b = this.O[var1];
      this.X = this.O[var1 + 1];
      this.a = this.O[var1 + 2];
      this.k = this.O[var1 + 3];
      this.ui.m$l();
   }

   public float[] m$0() {
      return new float[]{this.b, this.X, this.a, this.k};
   }

   public boolean m$5() {
      return this.mouseX >= this.b && this.mouseX < this.a && this.mouseY >= this.X && this.mouseY < this.k;
   }

   public void m$2(Cursor var1) {
      this.B = var1;
   }

   public Cursor m$c() {
      Cursor var1 = this.B;
      this.B = Cursor.DEFAULT;
      return var1;
   }

   public boolean m$3(Object var1) {
      return this.focus == var1;
   }

   public static boolean m$b() {
      Window var0 = MinecraftClient.getInstance().getWindow();
      return InputUtil.isKeyPressed(var0, 340) || InputUtil.isKeyPressed(var0, 344);
   }

   public static boolean m$1() {
      Window var0 = MinecraftClient.getInstance().getWindow();
      return InputUtil.isKeyPressed(var0, 341)
         || InputUtil.isKeyPressed(var0, 345)
         || InputUtil.isKeyPressed(var0, 343)
         || InputUtil.isKeyPressed(var0, 347);
   }

   public static int m$4(int var0) {
      int var1 = var0;
      if (m$1()) {
         var1 = var0 | 2;
      }

      if (m$b()) {
         var1 |= 1;
      }

      return var1;
   }
}
