package com.sixtyseven.ui.clickgui.stats;

import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsInterface2;

public abstract class StatsHelper {
   protected final ComponentsInterface2 screen;
   protected float shown;

   protected StatsHelper(ComponentsInterface2 var1) {
      this.screen = var1;
   }

   public void m$b() {
      this.shown = 0.0F;
   }

   public abstract void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6);

   protected float m$1(float var1) {
      float var2 = Math.max(0.0F, Math.min(1.0F, (this.shown - var1) / 0.45F));
      return 1.0F - (1.0F - var2) * (1.0F - var2) * (1.0F - var2);
   }

   public boolean m$7(ComponentsHelper4 var1, int var2) {
      return false;
   }

   public void m$9(ComponentsHelper4 var1, int var2) {
   }

   public void m$8(ComponentsHelper4 var1) {
   }

   public boolean m$a(ComponentsHelper4 var1, double var2) {
      return false;
   }

   public boolean m$6(ComponentsHelper4 var1, int var2, int var3) {
      return false;
   }

   public boolean m$3(ComponentsHelper4 var1, int var2) {
      return false;
   }

   public boolean m$4() {
      return false;
   }
}
