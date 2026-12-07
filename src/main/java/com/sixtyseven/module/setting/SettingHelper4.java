package com.sixtyseven.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.sixtyseven.module.Keybind;
import java.util.Locale;

public final class SettingHelper4 extends SettingHelper3<Double> {
   public final double min;
   public final double max;
   public final double step;
   public final String unit;

   public SettingHelper4(String var1, double var2, double var4, double var6, double var8, String var10) {
      super(var1, var2);
      this.min = var4;
      this.max = var6;
      this.step = var8;
      this.unit = var10 == null ? "" : var10;
   }

   public SettingHelper4(String var1, double var2, double var4, double var6, double var8) {
      this(var1, var2, var4, var6, var8, "");
   }

   protected Double sanitize(Double var1) {
      double var4 = Math.max(this.min, Math.min(this.max, var1));
      double var6 = Math.round((var4 - this.min) / this.step) * this.step + this.min;
      boolean var2 = false;
      Double var10000 = Math.max(
         this.min, Math.min(this.max, Double.parseDouble(String.format(Locale.ROOT, "%.6f", var6)))
      );
      if (var2) {
         int var3 = 0;
         Keybind.r = ++var3;
      }

      return var10000;
   }

   public double m$p() {
      return this.get();
   }

   public float m$7() {
      return this.get().floatValue();
   }

   public int m$d() {
      return (int)Math.round(this.get());
   }

   public float m$a() {
      return (float)((this.get() - this.min) / (this.max - this.min));
   }

   public float m$a(double var1) {
      return (float)((var1 - this.min) / (this.max - this.min));
   }

   public double m$b(double var1) {
      return this.min + Math.max(0.0, Math.min(1.0, var1)) * (this.max - this.min);
   }

   public int m$3() {
      if (this.step >= 1.0) {
         return 0;
      } else {
         String var1 = String.format(Locale.ROOT, "%.6f", this.step).replaceAll("0+$", "");
         int var2 = var1.indexOf(46);
         return var2 < 0 ? 0 : Math.min(3, var1.length() - var2 - 1);
      }
   }

   public String m$8(double var1) {
      return String.format(Locale.ROOT, "%." + this.m$3() + "f", var1);
   }

   public String m$9() {
      return this.m$8(this.get());
   }

   @Override
   public JsonElement m$n() {
      return new JsonPrimitive(this.get());
   }

   @Override
   public void m$c(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         this.m$k(this.sanitize(var1.getAsDouble()));
      }
   }
}
