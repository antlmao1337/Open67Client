package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.BlockOutlineContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.shader.ShaderHelper2;
import com.sixtyseven.render.shader.outline.Pulse;
import com.sixtyseven.render.shader.outline.Static;
import com.sixtyseven.ui.UiHelper2;
import net.minecraft.client.util.InputUtil;

public abstract class BlockOutlineModule extends Keybind {
   private static BlockOutlineModule h;
   public final SettingHelper8 style;
   public final SettingHelper4 thickness;
   public final SettingHelper4 scale;
   public final SettingHelper4 spacing;
   public final SettingHelper7 faceMarker;
   public final SettingHelper7 orbitRings;
   public final SettingHelper7 sparkles;
   public final SettingHelper10 color;
   public final SettingHelper10 accentColor;
   public final SettingHelper7 rainbow;
   public final SettingHelper4 glow;
   public final SettingHelper4 opacity;
   public final SettingHelper8 animation;
   public final SettingHelper4 animationSpeed;
   public final SettingHelper7 transitions;
   public final Static selector = new Static();

   public abstract BlockOutlineContract m$1s();

   protected BlockOutlineModule() {
      super(
         "Block Outline",
         ModuleCategory.VISUAL,
         "3D block selector with sculpted corners, orbital rings and animated light.",
         true,
         InputUtil.UNKNOWN_KEY
      );
      this.m$2n("Sculpture");
      this.style = this.m$3p("Style", "Prism", "Prism", "Orbit", "Focus")
         .m$5("Sculpted corners, orbital gyroscope or compact targeting brackets");
      this.thickness = this.number("Thickness", 2.5, 1.0, 6.0, 0.5, "").m$5("Thickness of the sculpted 3D material");
      this.scale = this.number("Detail Scale", 100.0, 60.0, 150.0, 5.0, "%")
         .m$5("Size of the details; anchors stay aligned to the selected block");
      this.spacing = this.number("Spacing", 4.0, 1.0, 12.0, 1.0, " cm")
         .m$5("Distance between the block surface and floating details");
      this.faceMarker = this.m$o("Face Marker", true)
         .m$5("A layered reticle on the actual block face under your crosshair");
      this.orbitRings = this.m$o("Orbit Rings", true)
         .m$5("Segmented 3D bands around the selected shape")
         .m$r(() -> !this.style.is("Focus"));
      this.sparkles = this.m$o("Sparkles", true)
         .m$5("Small faceted satellites travelling along the bands")
         .m$r(() -> !this.style.is("Focus") && this.orbitRings.on());
      this.m$2n("Colors");
      this.color = this.color("Color", UiHelper2.EnumLA.PINK.base)
         .m$5("Primary material color; follows the theme until edited");
      this.accentColor = this.color("Accent Color", UiHelper2.EnumLA.OCEAN.hi)
         .m$5("Second color for crystal tips, rings and light inlays");
      this.rainbow = this.m$o("Rainbow", false).m$5("Flow a rainbow through the 3D elements");
      this.glow = this.number("Glow", 55.0, 0.0, 100.0, 5.0, "%").m$5("Soft light around rings and crystal tips");
      this.opacity = this.number("Opacity", 95.0, 20.0, 100.0, 5.0, "%").m$5("Visibility of the selector");
      this.color.m$r(() -> !this.rainbow.on());
      this.accentColor.m$r(() -> !this.rainbow.on());
      this.m$2n("Motion");
      this.animation = this.m$3p("Animation", "Orbit", "Orbit", "Pulse", "Gradient Flow", "Static")
         .m$5("Orbit, breathe, flow between colors, or freeze the sculpture");
      this.animationSpeed = this.number("Animation Speed", 1.0, 0.0, 3.0, 0.1, "x")
         .m$5("Speed of movement and color flow; zero freezes everything")
         .m$r(() -> !this.animation.is("Static"));
      this.transitions = this.m$o("Transitions", true)
         .m$5("Corner pieces assemble and dissolve when changing targets")
         .m$r(() -> !this.animation.is("Static") && this.animationSpeed.m$p() > 0.0);
      h = this;
      ShaderHelper2.m$1((var1, var2, var3, var4) -> Pulse.render(var1, var2, var4, this));
      ShaderHelper2.m$0(this.selector::clear);
   }

   public static BlockOutlineModule m$25() {
      return h;
   }

   @Override
   protected void m$41() {
      this.selector.clear();
   }
}
