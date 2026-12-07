package com.sixtyseven.legacy.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class SettingHelper2 extends SettingHelper5<String> {
   private final int a;
   private final String B;

   public SettingHelper2(String var1, String var2, String var3) {
      this(var1, var2, var3, 32, "");
   }

   public SettingHelper2(String var1, String var2, String var3, int var4, String var5) {
      super(var1, var2, var3);
      this.a = var4;
      this.B = var5;
   }

   public int m$i() {
      return this.a;
   }

   public String m$n() {
      return this.B;
   }

   @Override
   public JsonElement m$1f() {
      return new JsonPrimitive(this.value);
   }

   @Override
   public void m$d(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         String var2 = var1.getAsString();
         this.value = var2.length() > this.a ? var2.substring(0, this.a) : var2;
      }
   }
}
