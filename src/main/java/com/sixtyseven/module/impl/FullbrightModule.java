package com.sixtyseven.module.impl;

import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.loader.contracts.FullbrightContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import java.util.Locale;

public abstract class FullbrightModule extends Keybind {
   private static final float K = 0.35F;
   private static FullbrightModule n;
   public final SettingHelper4 gamma = this.number("Gamma", 12.0, 1.0, 15.0, 1.0, "").m$5("Brightness boost");
   public final SettingHelper7 fade = this.m$o("Fade in", true)
      .m$5("Brighten and darken smoothly instead of instantly");
   private float F;
   private long h;

   protected abstract FullbrightContract m$1s();

   protected FullbrightModule() {
      super("Fullbright", ModuleCategory.VISUAL, "See clearly in the dark: maximum brightness everywhere.");
      n = this;
   }

   public static FullbrightModule m$25() {
      return n;
   }

   public double m$24(double var1) {
      long var4 = System.nanoTime();
      float var6 = this.h == 0L ? 0.0F : Math.min(0.25F, (float)(var4 - this.h) / 1.0E9F);
      this.h = var4;
      float var7 = this.isEnabled() ? 1.0F : 0.0F;
      if (!this.fade.on() || AnimationHelper3.m$2()) {
         this.F = var7;
      } else if (this.F < var7) {
         this.F = Math.min(var7, this.F + var6 / 0.35F);
      } else if (this.F > var7) {
         this.F = Math.max(var7, this.F - var6 / 0.35F);
      }

      if (this.F <= 0.0F) {
         return var1;
      } else {
         FullbrightContract var8 = this.m$1s();
         return var8 != null
            ? var8.blend(var1, this.gamma.m$p(), this.F)
            : var1 + (this.gamma.m$p() - var1) * this.F * this.F * (3.0F - 2.0F * this.F);
      }
   }

   @Override
   public String m$31() {
      return String.format(Locale.ROOT, "%.0f", this.gamma.m$p());
   }
}
