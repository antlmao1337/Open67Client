package com.sixtyseven.ui.settings;

import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.components.ComponentsHelper;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper7;
import java.util.List;

public final class SettingsHelper5 extends ComponentsHelper {
   private static final float n = 11.0F;
   private static final float r = 15.0F;
   private final String B;
   private List<String> q;
   private float K = -1.0F;
   private RenderHelper2 O;

   public SettingsHelper5(String var1) {
      this.B = var1;
   }

   private List<String> k(RenderHelper2 var1, float var2) {
      if (this.q == null || Math.abs(this.K - var2) > 0.5F) {
         this.q = ComponentsHelper7.m$c(var1, InterRegular.REGULAR, this.B, 11.0F, var2);
         this.K = var2;
      }

      return this.q;
   }

   @Override
   public float height(float var1) {
      return this.O == null ? 21.0F : this.k(this.O, var1).size() * 15.0F + 6.0F;
   }

   @Override
   protected void m$7(ComponentsHelper4 var1, boolean var2) {
      this.O = var1.ui;
      float var4 = this.y + 7.5F + 1.0F;

      for (String var6 : this.k(var1.ui, this.w)) {
         var1.ui.m$15(InterRegular.REGULAR, var6, this.x, var4, 11.0F, -9344641);
         var4 += 15.0F;
         if (false) {
            break;
         }
      }
   }
}
