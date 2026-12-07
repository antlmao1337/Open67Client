package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.MotionBlurContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.render.shader.DynamicTransforms;
import com.sixtyseven.render.shader.ShaderHelper2;
import java.util.Locale;

public abstract class MotionBlurModule extends Keybind {
   private static MotionBlurModule h;
   public final SettingHelper4 strength = this.number("Strength", 30.0, 5.0, 100.0, 5.0, "%")
      .m$5("How long the trails linger");
   public final SettingHelper7 accentTrails = this.m$o("Accent trails", false)
      .m$5("Tint the trails with your accent colour");
   public final SettingHelper4 tint = this.number("Tint", 30.0, 0.0, 100.0, 5.0, "%")
      .m$5("How strongly the trails take the accent colour")
      .m$r(this.accentTrails::on);
   public final SettingHelper7 fpsCompensated = this.m$o("FPS compensated", true)
      .m$5("Keep the blur the same at any frame rate");

   protected abstract MotionBlurContract m$1s();

   protected MotionBlurModule() {
      super("Motion Blur", ModuleCategory.VISUAL, "Cinematic frame blending; the HUD stays sharp.");
      h = this;
      ShaderHelper2.m$0(DynamicTransforms::m$1);
   }

   public static MotionBlurModule m$25() {
      return h;
   }

   @Override
   protected void m$41() {
      DynamicTransforms.m$1();
   }

   public float m$5h(double var1, double var3) {
      MotionBlurContract var5 = this.m$1s();
      return var5 == null ? 0.0F : var5.retention(this.strength.m$p(), this.fpsCompensated.on(), var1, var3);
   }

   public float m$6h() {
      return this.accentTrails.on() ? (float)Math.clamp(this.tint.m$p() / 100.0, 0.0, 1.0) : 0.0F;
   }

   @Override
   public String m$31() {
      return String.format(Locale.ROOT, "%.0f%%", this.strength.m$p());
   }
}
