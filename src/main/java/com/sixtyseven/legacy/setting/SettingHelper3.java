package com.sixtyseven.legacy.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.DoubleFunction;

public class SettingHelper3 extends SettingHelper5<Double> {
   private final double r;
   private final double a;
   private final double q;
   private final String O;
   private DoubleFunction<String> B;

   public SettingHelper3(String var1, String var2, double var3, double var5, double var7, double var9) {
      this(var1, var2, var3, var5, var7, var9, "");
   }

   public SettingHelper3(String var1, String var2, double var3, double var5, double var7, double var9, String var11) {
      super(var1, var2, var3);
      this.r = var5;
      this.a = var7;
      this.q = var9;
      this.O = var11;
   }

   public double m$j() {
      return this.r;
   }

   public double m$h() {
      return this.a;
   }

   public double m$o() {
      return this.q;
   }

   public String m$p() {
      return this.O;
   }

   public float m$f() {
      return this.get().floatValue();
   }

   public int m$g() {
      return (int)Math.round(this.get());
   }

   public double m$m() {
      return (this.get() - this.r) / (this.a - this.r);
   }

   public void m$19(double var1) {
      this.set(this.r + (this.a - this.r) * Math.clamp(var1, 0.0, 1.0));
   }

   public void set(Double var1) {
      double var2 = Math.round(var1 / this.q) * this.q;
      var2 = Math.round(var2 * 1000000.0) / 1000000.0;
      super.set(Math.clamp(var2, this.r, this.a));
   }

   public SettingHelper3 m$1j(DoubleFunction<String> var1) {
      this.B = var1;
      return this;
   }

   public String m$c() {
      if (this.B != null) {
         return this.B.apply(this.get());
      } else {
         double var2 = this.get();
         String var4;
         if (this.q >= 1.0 && var2 == Math.floor(var2)) {
            var4 = Long.toString((long)var2);
         } else {
            var4 = String.valueOf(Math.round(var2 * 100.0) / 100.0);
            if (var4.endsWith(".0")) {
               var4 = var4.substring(0, var4.length() - 2);
            }
         }

         return var4 + this.O;
      }
   }

   @Override
   public JsonElement m$1f() {
      return new JsonPrimitive(this.value);
   }

   @Override
   public void m$d(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isNumber()) {
         this.set(var1.getAsDouble());
      }
   }
}
