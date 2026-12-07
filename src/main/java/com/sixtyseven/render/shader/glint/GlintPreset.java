package com.sixtyseven.render.shader.glint;

import java.util.Arrays;

public enum GlintPreset {
   DEFAULT("Default", "Classic foil in your own colour"),
   GALAXY("Galaxy", "Drifting nebulae and twinkling stars"),
   ENDER("Ender", "Violet ripples with turquoise sparks"),
   VOID("Void", "Dark purple waves and spectral seams"),
   TOXIC("Toxic", "Pulsing pools of acid green"),
   AMETHYST("Amethyst", "Shifting crystalline facets"),
   CYBER("Cyber", "Neon circuits and travelling signals"),
   SOLAR("Solar", "Golden flares across a molten surface"),
   PRISMATIC("Prismatic", "Flowing ribbons of the rainbow"),
   ABYSS("Abyss", "Deep ocean currents and luminous crests"),
   AURORA("Aurora", "Undulating curtains of mint and violet"),
   INFERNO("Inferno", "Rising flame tongues and glowing embers");

   public final String label;
   public final String description;

   private GlintPreset(String var3, String var4) {
      this.label = var3;
      this.description = var4;
   }

   public static GlintPreset byName(String var0) {
      return Arrays.stream(values()).filter(var1 -> var1.label.equals(var0)).findFirst().orElse(DEFAULT);
   }

   public static String[] names() {
      return Arrays.stream(values()).map(var0 -> var0.label).toArray(String[]::new);
   }
}
