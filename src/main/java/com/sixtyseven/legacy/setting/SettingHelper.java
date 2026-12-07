package com.sixtyseven.legacy.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.sixtyseven.legacy.state.StateHelper;
import java.util.function.IntSupplier;

public class SettingHelper extends SettingHelper5<Integer> {
   private boolean r;
   private boolean a;
   private boolean q;
   private IntSupplier O;
   private SettingHelper B;

   public SettingHelper(String var1, String var2, int var3) {
      super(var1, var2, var3);
   }

   public SettingHelper m$1e() {
      return this.m$1e(false);
   }

   public SettingHelper m$1e(boolean var1) {
      this.r = this.a = true;
      this.q = var1;
      return this;
   }

   public Integer get() {
      return this.O == null ? this.m$2() : this.O.getAsInt();
   }

   public void m$10(IntSupplier var1) {
      this.O = var1;
   }

   public SettingHelper m$a(SettingHelper var1) {
      this.B = var1;
      this.r = this.a = true;
      return this;
   }

   public boolean m$b() {
      return this.a;
   }

   private int k() {
      if (this.B != null) {
         return this.B.get();
      } else {
         int var1 = this.q ? StateHelper.m$1().m$0() : StateHelper.m$1().accent();
         return this.defaultValue & 0xFF000000 | var1 & 16777215;
      }
   }

   public Integer m$2() {
      return this.a ? this.k() : this.value;
   }

   public int m$5() {
      return this.r ? this.k() : this.defaultValue;
   }

   public void set(Integer var1) {
      super.set(var1);
      this.a = false;
   }

   @Override
   public void m$11() {
      super.m$11();
      this.a = this.r;
   }

   public int m$y() {
      return this.get() >> 16 & 0xFF;
   }

   public int m$q() {
      return this.get() >> 8 & 0xFF;
   }

   public int m$3() {
      return this.get() & 0xFF;
   }

   public int m$1() {
      return this.get() >>> 24 & 0xFF;
   }

   public void m$1a(int var1) {
      this.set(this.get() & -16711681 | (var1 & 0xFF) << 16);
   }

   public void m$18(int var1) {
      this.set(this.get() & -65281 | (var1 & 0xFF) << 8);
   }

   public void m$17(int var1) {
      this.set(this.get() & -256 | var1 & 0xFF);
   }

   public String m$r() {
      return String.format("#%06X", this.get() & 16777215);
   }

   @Override
   public JsonElement m$1f() {
      if (this.r) {
         JsonObject var1 = new JsonObject();
         var1.addProperty("color", this.value);
         var1.addProperty("followTheme", this.a);
         return var1;
      } else {
         return new JsonPrimitive(this.value);
      }
   }

   @Override
   public void m$d(JsonElement var1) {
      if (var1 != null && var1.isJsonObject()) {
         JsonObject var2 = var1.getAsJsonObject();
         if (var2.has("color") && var2.get("color").isJsonPrimitive() && var2.getAsJsonPrimitive("color").isNumber()) {
            this.value = var2.get("color").getAsInt();
            this.a = this.r && var2.has("followTheme") && var2.get("followTheme").getAsBoolean();
         }
      } else {
         if (var1 != null && var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isNumber()) {
            this.value = var1.getAsInt();
            this.a = this.r && this.value.equals(this.defaultValue);
         }
      }
   }
}
