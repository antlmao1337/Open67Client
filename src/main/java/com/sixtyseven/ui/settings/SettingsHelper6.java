package com.sixtyseven.ui.settings;

import com.sixtyseven.module.setting.SettingHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsInterface2;
import java.util.Locale;

public final class SettingsHelper6 extends ResetToDefault<SettingHelper> {
   public SettingsHelper6(SettingHelper var1, ComponentsInterface2 var2) {
      super(var1, var2);
   }

   @Override
   public float height(float var1) {
      return 26.0F;
   }

   @Override
   protected void m$7(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var3 = var1.ui;
      float var4 = this.y + 16.0F;
      String var5 = this.setting.name.toUpperCase(Locale.ROOT);
      float var6 = ComponentsHelper7.m$9(var3, InterRegular.BOLD, var5, this.x, var4, 9.6F, 0.09F, -11646887);
      float var7 = this.x + var6 + 8.0F;
      if (var7 < this.x + this.w) {
         var3.m$p(var7, var4 - 0.5F, this.x + this.w - var7, 1.0F, 0.0F, 318767103);
      }
   }
}
