package com.sixtyseven.legacy.module.impl;

import com.sixtyseven.legacy.module.Keybind;
import com.sixtyseven.legacy.module.LegacyCategory;
import com.sixtyseven.legacy.module.ModuleInterface;
import com.sixtyseven.legacy.rotation.Head;
import com.sixtyseven.legacy.setting.SettingHelper3;
import com.sixtyseven.legacy.setting.SettingHelper7;
import com.sixtyseven.legacy.setting.SettingHelper8;

public abstract class AimAssistModule extends Keybind {
   private final ModuleInterface D = new Head();
   public final SettingHelper3 range = this.m$5(
      new SettingHelper3("Range", "Assist any target within this distance", 4.0, 1.0, 8.0, 0.5, "m")
   );
   public final SettingHelper3 speed = this.m$5(
      new SettingHelper3("Speed", "How fast the aim is pulled (higher = snappier)", 4.0, 1.0, 10.0, 1.0)
   );
   public final SettingHelper3 smoothness = this.m$5(
      new SettingHelper3("Smoothness", "How eased / human the pull is (higher = smoother)", 6.0, 1.0, 10.0, 1.0)
   );
   public final SettingHelper7 targetPart = this.m$5(
      new SettingHelper7("Target", "Which part of the target to aim at", "Body", "Head", "Body", "Feet", "Nearest")
   );
   public final SettingHelper3 fov = this.m$5(
      new SettingHelper3("FOV", "Only assist within this facing cone (180 = all around)", 180.0, 10.0, 180.0, 5.0, "°")
   );
   public final SettingHelper8 vertical = this.m$5(
      new SettingHelper8("Vertical", "Also correct pitch (up/down), not just yaw", true)
   );
   public final SettingHelper8 players = this.m$5(new SettingHelper8("Players", "Target other players", true));
   public final SettingHelper8 hostiles = this.m$5(new SettingHelper8("Hostiles", "Target hostile mobs", false));
   public final SettingHelper8 passive = this.m$5(new SettingHelper8("Passive", "Target passive mobs", false));
   public final SettingHelper8 invisibles = this.m$5(
      new SettingHelper8("Invisibles", "Also target invisible entities", false)
   );
   public final SettingHelper8 wallCheck = this.m$5(
      new SettingHelper8("Wall Check", "Only assist targets you can actually see", false)
   );
   public final SettingHelper8 alwaysActive = this.m$5(
      new SettingHelper8("Always Active", "Assist all the time — off = only while attacking (holding left-click)", true)
   );
   public final SettingHelper8 sticky = this.m$5(
      new SettingHelper8("Sticky Target", "Keep one target until it leaves range", true)
   );

   protected AimAssistModule() {
      super("AimAssist", "Legit aim assist — smoothly pulls toward targets in range", LegacyCategory.COMBAT);
   }

   @Override
   protected void m$41() {
      this.D.reset();
   }

   public double[] m$1b(double var1, double var3, double var5) {
      if (this.isEnabled()
         && !this.m$q()
         && Double.isFinite(var1)
         && !(var1 <= 0.0)
         && Double.isFinite(var3)
         && Double.isFinite(var5)) {
         return this.D.computePixels(this, var1, var3, var5);
      } else {
         this.D.reset();
         return null;
      }
   }

   protected abstract boolean m$q();
}
