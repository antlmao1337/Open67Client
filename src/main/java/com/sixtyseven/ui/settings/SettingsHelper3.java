package com.sixtyseven.ui.settings;

import com.sixtyseven.module.setting.SettingHelper2;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsInterface2;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class SettingsHelper3 extends ResetToDefault<SettingHelper2> {
   private final ComponentsHelper2 K = new ComponentsHelper2();
   private final ComponentsHelper2 F = new ComponentsHelper2(30.0F, 12.0F);
   private boolean n;

   public SettingsHelper3(SettingHelper2 var1, ComponentsInterface2 var2) {
      super(var1, var2);
   }

   @Override
   public float height(float var1) {
      return 36.0F;
   }

   @Override
   protected void m$7(ComponentsHelper4 var1, boolean var2) {
      boolean var3 = var2 && this.m$d(var1, this.x, this.y + 4.0F, this.w, 28.0F);
      float var4 = this.K.m$0(var3, var1.ui.dt);
      float var5 = this.F.m$0(this.n && var3, var1.ui.dt);
      ComponentsHelper7.m$1(
         var1,
         this.x,
         this.y + 4.0F,
         this.w,
         28.0F,
         8.0F,
         0,
         this.setting.label,
         this.setting.danger ? 2 : 0,
         var4,
         var5
      );
      if (var3) {
         var1.m$2(StandardCursors.POINTING_HAND);
         if (!this.setting.description.isEmpty()) {
            this.host.tooltip().m$1(this.setting, this.setting.name, this.setting.description);
         }
      }
   }

   @Override
   public boolean m$j(ComponentsHelper4 var1, int var2) {
      if (var2 == 0 && this.m$d(var1, this.x, this.y + 4.0F, this.w, 28.0F)) {
         this.n = true;
         return true;
      } else {
         return this.m$d(var1);
      }
   }

   @Override
   public void m$l(ComponentsHelper4 var1, int var2) {
      if (this.n && this.m$d(var1, this.x, this.y + 4.0F, this.w, 28.0F)) {
         UiHelper.m$0(UiHelper.EnumLA.CLICK);
         this.setting.action.run();
      }

      this.n = false;
   }
}
