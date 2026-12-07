package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.AnimationsContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public abstract class AnimationsModule extends Keybind {
   private static AnimationsModule h;
   public final SettingHelper4 speed = this.number("Swing speed", 0.3, 0.1, 3.0, 0.1, "x")
      .m$5("Swing tempo (below 1 is slower and smoother)");
   public final SettingHelper8 swingStyle = this.m$3p("Swing style", "Vanilla", "Vanilla", "Smooth", "Snappy", "Heavy")
      .m$5("Timing curve used during a swing");
   public final SettingHelper4 swingForce = this.number("Swing force", 1.0, 0.0, 3.0, 0.1, "x")
      .m$5("Strength of the visible swing");
   public final SettingHelper8 swingMotion = this.m$3p(
         "Swing motion", "Vanilla", "Vanilla", "Compact", "Rotate", "Static"
      )
      .m$5("Shape of the first-person swing");
   public final SettingHelper4 swingArc = this.number("Swing arc", 100.0, 0.0, 100.0, 5.0, "%")
      .m$5("How much of the selected swing arc is used");
   public final SettingHelper4 pitchMovement = this.number("Pitch movement", 35.0, -90.0, 90.0, 5.0, "°")
      .m$5("Peak pitch movement used by Rotate")
      .m$r(this::m$36);
   public final SettingHelper7 noReequip = this.m$o("No re-equip", true)
      .m$5("Keep the held item raised after attacks and item updates");
   public final SettingHelper4 centerPull;
   public final SettingHelper4 liftY;
   public final SettingHelper4 liftZ;
   public final SettingHelper4 handPitch;
   public final SettingHelper4 handYaw;
   public final SettingHelper4 handRoll;

   protected abstract AnimationsContract m$1s();

   protected AnimationsModule() {
      super("Animations", ModuleCategory.VISUAL, "Smooth, consistent first-person hand and item motion.");
      this.m$2n("Hand position");
      this.centerPull = this.number("Center pull", 0.0, -0.15, 0.38, 0.01, "")
         .m$5("Pull the hand towards the centre of the screen");
      this.liftY = this.number("Lift", 0.0, -0.15, 0.25, 0.01, "").m$5("Extra vertical hand position");
      this.liftZ = this.number("Depth", 0.0, -0.25, 0.15, 0.01, "").m$5("Extra hand depth");
      this.handPitch = this.number("Hand pitch", 0.0, -180.0, 180.0, 5.0, "°").m$5("Base first-person hand pitch");
      this.handYaw = this.number("Hand yaw", 0.0, -180.0, 180.0, 5.0, "°").m$5("Base first-person hand yaw");
      this.handRoll = this.number("Hand roll", 0.0, -180.0, 180.0, 5.0, "°").m$5("Base first-person hand roll");
      h = this;
   }

   public static AnimationsModule active() {
      return h != null && h.isEnabled() && MinecraftClient.getInstance().player instanceof ClientPlayerEntity
         ? h
         : null;
   }

   public float m$3w() {
      return this.speed.m$7();
   }

   public float m$59(float var1) {
      float var2 = this.m$1s().curve(this.swingStyle.get(), Math.clamp(var1, 0.0F, 1.0F));
      return Math.min(1.0F, var2 * this.swingForce.m$7());
   }

   public float m$4x(float var1) {
      float var2 = this.m$1s().curve(this.swingStyle.get(), Math.clamp(var1, 0.0F, 1.0F));
      return this.pitchMovement.m$7() * this.m$6c() * this.swingForce.m$7() * (float)Math.sin(Math.PI * var2);
   }

   public boolean m$36() {
      return this.swingMotion.is("Rotate");
   }

   public float m$6c() {
      return this.swingArc.m$7() / 100.0F;
   }

   public boolean m$3b() {
      return this.m$36() || this.noReequip.on();
   }

   @Override
   public String m$31() {
      return String.format(Locale.ROOT, "%.1fx", this.speed.m$p());
   }
}
