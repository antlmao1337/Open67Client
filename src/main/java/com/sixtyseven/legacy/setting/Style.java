package com.sixtyseven.legacy.setting;

import com.sixtyseven.legacy.render.glint.GlintPreset;

public final class Style extends SettingHelper7 {
   public Style() {
      super("Style", "Choose an animated glint in the preview gallery", "Galaxy", GlintPreset.names());
   }

   public void set(String var1) {
      if (var1 != null && this.m$k().contains(var1)) {
         super.set(var1);
      }
   }

   public GlintPreset m$16() {
      return GlintPreset.byName(this.get());
   }
}
