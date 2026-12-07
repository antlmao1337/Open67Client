package com.sixtyseven.ui.settings;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsInterface2;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class SettingsHelper extends ResetToDefault<SettingHelper7> {
   private final AnimationHelper2 D;
   private final ComponentsHelper2 n;
   private final ComponentsHelper2 u = new ComponentsHelper2(30.0F, 12.0F);
   private boolean F;
   private final String K;

   public SettingsHelper(SettingHelper7 var1, ComponentsInterface2 var2) {
      this(var1, var2, var1.name);
   }

   public SettingsHelper(SettingHelper7 var1, ComponentsInterface2 var2, String var3) {
      super(var1, var2);
      this.K = var3;
      this.D = new AnimationHelper2(var1.on() ? 1.0F : 0.0F, 520.0F, 28.0F);
      this.n = new ComponentsHelper2(var1.on() ? 1.0F : 0.0F, 14.0F, 14.0F);
   }

   @Override
   public float height(float var1) {
      return 28.0F;
   }

   @Override
   protected void m$7(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var3 = var1.ui;
      boolean var4 = var2 && this.m$d(var1);
      float var5 = this.y + 14.0F;
      this.m$g(var1, this.K, var5, this.x + this.w - 38.0F, var4);
      this.D.m$0(this.setting.on() ? 1.0F : 0.0F);
      float var6 = this.D.m$2(var3.dt);
      float var7 = this.n.m$0(this.setting.on(), var3.dt);
      float var8 = this.u.m$0(this.F, var3.dt);
      ComponentsHelper7.m$8(var3, this.x + this.w - 30.0F, var5 - 8.5F, var6, var7, this.hover.value, var8);
      if (var4) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }
   }

   @Override
   public boolean m$j(ComponentsHelper4 var1, int var2) {
      if (!this.m$d(var1) || var2 != 0) {
         return false;
      } else if (this.m$3(var1)) {
         return true;
      } else {
         this.F = true;
         this.setting.m$o();
         UiHelper.m$0(this.setting.on() ? UiHelper.EnumLA.TOGGLE_ON : UiHelper.EnumLA.TOGGLE_OFF, 1.12F, 0.8F);
         return true;
      }
   }

   @Override
   public void m$l(ComponentsHelper4 var1, int var2) {
      this.F = false;
   }
}
