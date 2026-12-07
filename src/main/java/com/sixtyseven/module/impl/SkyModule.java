package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.SkyContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.shader.ShaderHelper2;
import com.sixtyseven.render.shader.sky.Rings2;
import com.sixtyseven.render.shader.sky.SkyHelper10;
import com.sixtyseven.render.shader.sky.SkyHelper11;
import com.sixtyseven.render.shader.sky.SkyParticleType;
import com.sixtyseven.ui.UiHelper2;
import net.minecraft.client.util.InputUtil;

public abstract class SkyModule extends Keybind {
   private static SkyModule n;
   public final SettingHelper7 sky = this.m$o("Sky", true).m$5("Replaces the sky with the client's own");
   public final SettingHelper4 glow = this.number("Glow", 85.0, 0.0, 100.0, 5.0, "%")
      .m$5("How strongly the horizon burns");
   public final SettingHelper4 depth = this.number("Depth", 80.0, 0.0, 100.0, 5.0, "%")
      .m$5("How dark the sky gets overhead");
   public final SettingHelper7 horizonGlow = this.m$o("Horizon Glow", true)
      .m$5("A wash of light that drifts round with the day");
   public final SettingHelper7 stars = this.m$o("Stars", true).m$5("Draws the client's own star field");
   public final SettingHelper4 starCount = this.number("Star Count", 1200.0, 200.0, 2500.0, 100.0, "")
      .m$5("How many stars the field holds");
   public final SettingHelper7 twinkle = this.m$o("Twinkle", true).m$5("Lets every star breathe on its own clock");
   public final SettingHelper4 fogTint = this.number("Fog Tint", 70.0, 0.0, 100.0, 5.0, "%")
      .m$5("Pulls distance fog toward the horizon colour");
   public final SettingHelper7 particles = this.m$o("Particles", true).m$5("Floats motes through the air around you");
   public final SettingHelper8 shape = this.m$3p("Shape", "Motes", "Motes", "Sparks", "Petals")
      .m$5("What the motes are, and how they move");
   public final SettingHelper8 blend = this.m$3p("Blend", "Glow", "Glow", "Soft")
      .m$5("Glow adds light to the scene; Soft lays over it");
   public final SettingHelper4 count = this.number("Count", 1000.0, 50.0, 2000.0, 50.0, "")
      .m$5("How many motes are in the air at once");
   public final SettingHelper4 radius = this.number("Radius", 12.0, 4.0, 32.0, 1.0, "m")
      .m$5("How far out the motes reach");
   public final SettingHelper4 size = this.number("Size", 0.14, 0.02, 0.4, 0.01, "")
      .m$5("How large one mote is, in blocks");
   public final SettingHelper4 speed = this.number("Speed", 100.0, 0.0, 200.0, 5.0, "%")
      .m$5("How fast they drift and sway");
   public final SettingHelper4 opacity = this.number("Opacity", 95.0, 0.0, 100.0, 5.0, "%")
      .m$5("How brightly the motes read");
   public final SettingHelper7 milkyWay = this.m$o("Milky Way", true).m$5("A galactic band, turning with the stars");
   public final SettingHelper7 nebulae = this.m$o("Nebulae", true).m$5("Slow clouds of light along the band");
   public final SettingHelper7 shootingStars = this.m$o("Shooting Stars", true).m$5("Meteors, now and then");
   public final SettingHelper4 meteorRate = this.number("Meteor Rate", 45.0, 0.0, 100.0, 5.0, "%")
      .m$5("How often one crosses the sky");
   public final SettingHelper7 rocket = this.m$o("Rocket", true)
      .m$5("A detailed orbiter with three engines, moving controls and a pilot");
   public final SettingHelper7 planet = this.m$o("Planet", true)
      .m$5("A gas giant with layered rings, storms and an orbiting moon");
   public final SettingHelper7 moon = this.m$o("Moon", true)
      .m$5("A slowly rotating moon with impact craters and dark basins");
   public final SettingHelper7 iceWorld = this.m$o("Ice World", true)
      .m$5("A glacial world with drifting clouds and a blue atmosphere");
   public final SettingHelper7 oceanWorld = this.m$o("Ocean World", true)
      .m$5("Blue oceans, rugged continents and swirling cloud systems");
   public final SettingHelper7 volcanicWorld = this.m$o("Volcanic World", true)
      .m$5("Dark basalt plates, flowing lava and a glowing ash atmosphere");
   public final SettingHelper7 supernova = this.m$o("Supernova", true).m$5("A star detonates now and then, high up");
   public final SettingHelper4 motion = this.number("Motion", 100.0, 0.0, 300.0, 10.0, "%")
      .m$5("Sky drift, planets and rocket animations; 0 freezes their motion");
   public final SettingHelper10 colour = this.color("Colour", UiHelper2.EnumLA.PINK.base)
      .m$5("Sky hue; follows the theme until edited");
   public final SettingHelper7 themeColour = this.m$o("Follow Theme", true)
      .m$5("Use the shared accent; turn off to choose your own sky colour");

   public abstract SkyContract m$1s();

   protected SkyModule() {
      super("Sky", ModuleCategory.WORLD, "Replaces the sky and fills the air with light", false, InputUtil.UNKNOWN_KEY);
      this.colour.m$r(() -> !this.themeColour.on());
      this.starCount.m$r(this.stars::on);
      this.twinkle.m$r(this.stars::on);
      this.shape.m$r(this.particles::on);
      this.blend.m$r(this.particles::on);
      this.count.m$r(this.particles::on);
      this.radius.m$r(this.particles::on);
      this.size.m$r(this.particles::on);
      this.speed.m$r(this.particles::on);
      this.opacity.m$r(this.particles::on);
      this.meteorRate.m$r(this.shootingStars::on);
      n = this;
      Rings2.m$0();
      ShaderHelper2.m$1(SkyHelper10::m$9);
      ShaderHelper2.m$0(SkyHelper11::m$0);
   }

   public static SkyModule m$25() {
      return n;
   }

   public static boolean m$63() {
      SkyModule var0 = n;
      return var0 != null && var0.isEnabled() && var0.sky.on();
   }

   public static boolean m$4s() {
      SkyModule var0 = n;
      return var0 != null && var0.isEnabled() && var0.particles.on();
   }

   public static boolean m$66() {
      SkyModule var0 = n;
      return var0 != null && var0.stars.on();
   }

   public static boolean m$6u() {
      SkyModule var0 = n;
      return var0 != null && var0.twinkle.on();
   }

   public static boolean m$2y() {
      SkyModule var0 = n;
      return var0 != null && var0.horizonGlow.on();
   }

   public static float m$65() {
      SkyModule var0 = n;
      return var0 == null ? 1200.0F : var0.starCount.m$7();
   }

   public static float m$2l() {
      SkyModule var0 = n;
      return var0 == null ? 0.85F : var0.glow.m$7() / 100.0F;
   }

   public static float m$1i() {
      SkyModule var0 = n;
      return var0 == null ? 0.8F : var0.depth.m$7() / 100.0F;
   }

   public static float m$1y() {
      SkyModule var0 = n;
      return var0 == null ? 0.7F : var0.fogTint.m$7() / 100.0F;
   }

   public static SkyParticleType m$5y() {
      SkyModule var1 = n;
      if (var1 == null) {
         return SkyParticleType.MOTES;
      } else {
         String var2 = var1.shape.get();

         return switch (var2) {
            case "Sparks" -> SkyParticleType.SPARKS;
            case "Petals" -> SkyParticleType.PETALS;
            default -> SkyParticleType.MOTES;
         };
      }
   }

   public static boolean m$6() {
      SkyModule var0 = n;
      return var0 == null || var0.blend.is("Glow");
   }

   public static float m$3r() {
      SkyModule var0 = n;
      return var0 == null ? 1000.0F : var0.count.m$7();
   }

   public static float m$54() {
      SkyModule var0 = n;
      return var0 == null ? 12.0F : var0.radius.m$7();
   }

   public static float m$3t() {
      SkyModule var0 = n;
      return var0 == null ? 0.14F : var0.size.m$7();
   }

   public static float speed() {
      SkyModule var0 = n;
      return var0 == null ? 1.0F : var0.speed.m$7() / 100.0F;
   }

   public static float m$3s() {
      SkyModule var0 = n;
      return var0 == null ? 0.95F : var0.opacity.m$7() / 100.0F;
   }

   public static boolean m$3o() {
      SkyModule var0 = n;
      return var0 != null && var0.milkyWay.on();
   }

   public static boolean m$3x() {
      SkyModule var0 = n;
      return var0 != null && var0.nebulae.on();
   }

   public static boolean m$60() {
      SkyModule var0 = n;
      return var0 != null && var0.shootingStars.on();
   }

   public static float m$3m() {
      SkyModule var0 = n;
      return var0 == null ? 0.45F : var0.meteorRate.m$7() / 100.0F;
   }

   public static boolean m$5j() {
      SkyModule var0 = n;
      return var0 != null && var0.rocket.on();
   }

   public static boolean m$4z() {
      SkyModule var0 = n;
      return var0 != null && var0.planet.on();
   }

   public static boolean m$3q() {
      SkyModule var0 = n;
      return var0 != null && var0.moon.on();
   }

   public static boolean m$2z() {
      SkyModule var0 = n;
      return var0 != null && var0.iceWorld.on();
   }

   public static boolean m$3y() {
      SkyModule var0 = n;
      return var0 != null && var0.oceanWorld.on();
   }

   public static boolean m$70() {
      SkyModule var0 = n;
      return var0 != null && var0.volcanicWorld.on();
   }

   public static boolean m$6a() {
      SkyModule var0 = n;
      return var0 != null && var0.supernova.on();
   }

   public static float m$3u() {
      SkyModule var0 = n;
      return var0 == null ? 1.0F : var0.motion.m$7() / 100.0F;
   }

   public static boolean m$6x() {
      SkyModule var0 = n;
      return var0 != null && var0.themeColour.on();
   }

   public static int m$18() {
      SkyModule var0 = n;
      return var0 != null && !var0.colour.m$e() ? var0.colour.color() : UiHelper2.accent();
   }
}
