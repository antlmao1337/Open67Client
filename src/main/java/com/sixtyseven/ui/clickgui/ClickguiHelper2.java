package com.sixtyseven.ui.clickgui;

import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsInterface2;
import net.minecraft.client.input.KeyInput;

public abstract class ClickguiHelper2<H extends ComponentsInterface2> {
   protected final H screen;

   protected ClickguiHelper2(H var1) {
      this.screen = (H)var1;
   }

   public abstract String title();

   public abstract String m$13();

   public void m$u(ComponentsHelper4 var1, float var2, float var3, boolean var4) {
   }

   public abstract void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6);

   public boolean m$4() {
      return false;
   }

   public boolean m$9() {
      return !this.m$4();
   }

   public boolean m$17() {
      return false;
   }

   public void m$j() {
   }

   public void m$s() {
   }

   public boolean m$e(ComponentsHelper4 var1, int var2) {
      return false;
   }

   public void m$g(ComponentsHelper4 var1, int var2) {
   }

   public void m$f(ComponentsHelper4 var1) {
   }

   public boolean m$h(ComponentsHelper4 var1, double var2) {
      return false;
   }

   public boolean m$d(ComponentsHelper4 var1, int var2, int var3) {
      return false;
   }

   public boolean m$a() {
      return false;
   }

   public boolean m$r(ComponentsHelper4 var1, KeyInput var2, boolean var3) {
      return false;
   }

   public boolean m$3(ComponentsHelper4 var1, int var2) {
      return false;
   }

   public boolean m$8() {
      return false;
   }
}
