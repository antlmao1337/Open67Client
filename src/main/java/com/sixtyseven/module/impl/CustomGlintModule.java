package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.CustomGlintContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.shader.glint.GlintHelper2;
import com.sixtyseven.render.shader.glint.GlintPreset;
import com.sixtyseven.ui.UiHelper2;
import java.util.EnumMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.ItemDisplayContext;

public abstract class CustomGlintModule extends Keybind {
   private static CustomGlintModule h;
   public final SettingHelper8 style;
   public final SettingHelper8 mode;
   public final SettingHelper10 color;
   public final SettingHelper8 finish;
   public final SettingHelper4 textureVisibility;
   public final SettingHelper4 strength;
   public final SettingHelper4 scale;
   public final SettingHelper4 glow;
   public final SettingHelper4 speed;
   public final SettingHelper7 reverse;
   public final SettingHelper8 applyTo;
   public final SettingHelper7 inventory;
   public final SettingHelper7 heldItems;
   public final SettingHelper7 droppedItems;
   public final SettingHelper7 itemFrames;
   public final SettingHelper7 wornArmor;
   private final EnumMap<GlintPreset, SettingHelper4[]> F = new EnumMap<>(GlintPreset.class);
   private long n = System.nanoTime();
   private double K;

   public abstract CustomGlintContract m$3k();

   protected CustomGlintModule() {
      super(
         "Custom Glint",
         ModuleCategory.VISUAL,
         "Living item effects, from a subtle overlay to a complete animated finish.",
         false,
         InputUtil.UNKNOWN_KEY
      );
      this.m$2n("Appearance");
      this.style = this.m$3p("Style", "Galaxy", GlintPreset.names()).m$5("Choose an animated glint");
      this.mode = this.m$3p("Mode", "Theme", "Solid", "Rainbow", "Theme")
         .m$5("Where the classic foil colour comes from");
      this.color = this.color("Color", UiHelper2.EnumLA.PINK.base).m$5("Classic foil colour");
      this.finish = this.m$3p("Finish", "Overlay", "Overlay", "Full effect", "Blend")
         .m$5("Overlay keeps item detail; Full effect fills the item silhouette");
      this.textureVisibility = this.number("Texture visibility", 45.0, 0.0, 100.0, 5.0, "%")
         .m$5("Original texture visible through the effect: 0% is pure effect");
      this.strength = this.number("Strength", 85.0, 0.0, 100.0, 5.0, "%")
         .m$5("Effect intensity; 0% shows the original item");
      this.scale = this.number("Pattern size", 100.0, 50.0, 200.0, 5.0, "%")
         .m$5("Larger values reveal larger clouds, flames and details");
      this.glow = this.number("Glow", 85.0, 0.0, 100.0, 5.0, "%").m$5("How brightly the effect shines in dark places");
      this.m$2n("Effect");
      this.speed = this.number("Speed", 100.0, 0.0, 300.0, 5.0, "%").m$5("Animation speed; 0% freezes the effect");
      this.reverse = this.m$o("Reverse motion", false).m$5("Reverse the flow of the animation");
      this.k(
         GlintPreset.GALAXY,
         "Nebula depth",
         "Layered violet and blue dust clouds",
         80.0,
         "Star density",
         "Number of scattered, twinkling stars",
         65.0
      );
      this.k(
         GlintPreset.ENDER,
         "Portal ripples",
         "Strength of swirling portal rings",
         75.0,
         "Ender sparks",
         "Turquoise motes drifting through the portal",
         70.0
      );
      this.k(
         GlintPreset.VOID,
         "Rift width",
         "Width of luminous tears in the dark void",
         45.0,
         "Void pulse",
         "Energy surging through the rifts",
         70.0
      );
      this.k(
         GlintPreset.TOXIC,
         "Acid pools",
         "Size and depth of bubbling acid cells",
         70.0,
         "Bubbles",
         "Bright rings and floating toxic specks",
         75.0
      );
      this.k(
         GlintPreset.AMETHYST,
         "Crystal facets",
         "Contrast between polished crystal faces",
         80.0,
         "Crystal shimmer",
         "Travelling highlights along crystal edges",
         75.0
      );
      this.k(
         GlintPreset.CYBER,
         "Circuit density",
         "Number of neon circuit traces",
         60.0,
         "Signal energy",
         "Brightness of travelling data pulses",
         85.0
      );
      this.k(
         GlintPreset.SOLAR,
         "Plasma turbulence",
         "Fine convection cells on the solar surface",
         75.0,
         "Solar flares",
         "White-hot seams and bursts of plasma",
         80.0
      );
      this.k(
         GlintPreset.PRISMATIC,
         "Ribbon width",
         "Width of flowing bands of colour",
         65.0,
         "Iridescence",
         "Pearlescent highlights between rainbow ribbons",
         75.0
      );
      this.k(
         GlintPreset.ABYSS,
         "Current depth",
         "Layered deep-blue ocean currents",
         80.0,
         "Bioluminescence",
         "Cyan caustics and drifting luminous plankton",
         70.0
      );
      this.k(
         GlintPreset.AURORA,
         "Curtain folds",
         "Layers of flowing northern-light curtains",
         75.0,
         "Aurora rays",
         "Fine vertical rays inside the curtains",
         80.0
      );
      this.k(
         GlintPreset.INFERNO,
         "Flame height",
         "Stretch and turbulence of rising flame tongues",
         80.0,
         "Embers",
         "Hot sparks rising through the flames",
         75.0
      );
      this.m$2n("Items");
      this.applyTo = this.m$3p("Apply to", "Enchanted items", "Enchanted items", "All items")
         .m$5("Choose enchanted items or give every item an effect");
      this.inventory = this.m$o("Inventory & hotbar", true).m$5("Show effects in inventory slots and the hotbar");
      this.heldItems = this.m$o("Held items", true).m$5("Show effects in first and third person, in either hand");
      this.droppedItems = this.m$o("Dropped items", true).m$5("Show effects on items falling or lying on the ground");
      this.itemFrames = this.m$o("Item frames", true).m$5("Show effects on framed items and other fixed item displays");
      this.wornArmor = this.m$o("Worn armor", true).m$5("Show effects on worn equipment, including elytra");
      this.mode.m$r(() -> this.style.is("Default"));
      this.color.m$r(() -> this.style.is("Default") && this.mode.is("Solid"));
      this.textureVisibility.m$r(() -> this.finish.is("Blend"));
      h = this;
      ClientLifecycleEvents.CLIENT_STOPPING.register(var0 -> GlintHelper2.close());
   }

   public static CustomGlintModule m$25() {
      return h;
   }

   private void k(GlintPreset var1, String var2, String var3, double var4, String var6, String var7, double var8) {
      SettingHelper4 var10 = this.number(var2, var4, 0.0, 100.0, 5.0, "%").m$5(var3);
      SettingHelper4 var11 = this.number(var6, var8, 0.0, 100.0, 5.0, "%").m$5(var7);
      var10.m$r(() -> this.m$5s() == var1);
      var11.m$r(() -> this.m$5s() == var1);
      this.F.put(var1, new SettingHelper4[]{var10, var11});
   }

   public GlintPreset m$5s() {
      return GlintPreset.byName(this.style.get());
   }

   public CustomGlintContract.SizeData m$4t(GlintPreset var1) {
      SettingHelper4[] var2 = this.F.get(var1);
      return new CustomGlintContract.SizeData(
         this.scale.m$7() / 100.0F,
         var2 == null ? 0.75F : var2[0].m$7() / 100.0F,
         var2 == null ? 0.75F : var2[1].m$7() / 100.0F
      );
   }

   public float m$6e() {
      return this.finish.is("Full effect")
         ? 0.0F
         : (this.finish.is("Overlay") ? 1.0F : this.textureVisibility.m$7() / 100.0F);
   }

   public boolean m$7(ItemDisplayContext var1, boolean var2) {
      if (this.isEnabled() && (var2 || this.applyTo.is("All items"))) {
         return switch (var1) {
            case GUI -> this.inventory.on();
            case GROUND -> this.droppedItems.on();
            case FIXED -> this.itemFrames.on();
            case FIRST_PERSON_LEFT_HAND, FIRST_PERSON_RIGHT_HAND, THIRD_PERSON_LEFT_HAND, THIRD_PERSON_RIGHT_HAND -> this.heldItems
               .on();
            case HEAD -> this.wornArmor.on();
            default -> false;
         };
      } else {
         return false;
      }
   }

   public boolean m$8(boolean var1) {
      return this.isEnabled() && this.wornArmor.on() && (var1 || this.applyTo.is("All items"));
   }

   public float m$67() {
      return this.strength.m$7() / 100.0F;
   }

   public double m$b() {
      long var1 = System.nanoTime();
      this.K = this.K
         + Math.min(0.1, Math.max(0L, var1 - this.n) / 1.0E9) * this.speed.m$7() / 100.0 * (this.reverse.on() ? -1 : 1);
      this.n = var1;
      return this.K;
   }

   public int m$g() {
      String var2 = this.mode.get();

      return switch (var2) {
         case "Rainbow" -> RenderHelper.m$4((float)((this.m$b() * 36.0 % 360.0 + 360.0) % 360.0), 0.85F, 1.0F, 255);
         case "Theme" -> UiHelper2.accent();
         default -> this.color.m$e() ? UiHelper2.accent() : this.color.color();
      };
   }
}
