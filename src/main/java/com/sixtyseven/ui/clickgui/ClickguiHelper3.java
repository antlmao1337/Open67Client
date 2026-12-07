package com.sixtyseven.ui.clickgui;

import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsInterface2;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class ClickguiHelper3 {
   public int icon;
   public String label;
   public int style;
   public String tooltip;
   private final Runnable l;
   private final ComponentsHelper2 b = new ComponentsHelper2(20.0F, 12.0F);
   private final ComponentsHelper2 k = new ComponentsHelper2(30.0F, 12.0F);
   private boolean X;
   public float x;
   public float y;
   public float w;
   public float h;

   public ClickguiHelper3(int var1, String var2, int var3, Runnable var4) {
      this.icon = var1;
      this.label = var2;
      this.style = var3;
      this.l = var4;
   }

   public ClickguiHelper3 m$3(String var1) {
      this.tooltip = var1;
      return this;
   }

   public float width(RenderHelper2 var1, float var2) {
      return ComponentsHelper7.m$2(var1, this.icon, this.label, var2);
   }

   public void render(
      ComponentsHelper4 var1, ComponentsInterface2 var2, float var3, float var4, float var5, float var6, boolean var7
   ) {
      this.x = var3;
      this.y = var4;
      this.w = var5;
      this.h = var6;
      boolean var8 = var7 && var1.m$6(var3, var4, var5, var6);
      float var9 = this.b.m$0(var8, var1.ui.dt);
      float var10 = this.k.m$0(this.X && var8, var1.ui.dt);
      ComponentsHelper7.m$1(
         var1, var3, var4, var5, var6, var6 <= 26.0F ? 8.0F : 9.0F, this.icon, this.label, this.style, var9, var10
      );
      if (var8) {
         var1.m$2(StandardCursors.POINTING_HAND);
         if (this.tooltip != null) {
            var2.tooltip()
               .m$1(
                  this,
                  this.label != null && !this.label.isEmpty() ? this.label : this.tooltip,
                  this.label != null && !this.label.isEmpty() ? this.tooltip : null
               );
         }
      }
   }

   public float m$2(ComponentsHelper4 var1, ComponentsInterface2 var2, float var3, float var4, float var5, boolean var6) {
      float var7 = this.width(var1.ui, var5);
      this.render(var1, var2, var3 - var7, var4, var7, var5, var6);
      return var3 - var7;
   }

   public void fire() {
      this.l.run();
   }

   public boolean m$0(ComponentsHelper4 var1) {
      if (var1.m$6(this.x, this.y, this.w, this.h)) {
         this.X = true;
         return true;
      } else {
         return false;
      }
   }

   public boolean m$1(ComponentsHelper4 var1) {
      boolean var2 = this.X && var1.m$6(this.x, this.y, this.w, this.h);
      this.X = false;
      if (var2) {
         this.l.run();
      }

      return var2;
   }
}
