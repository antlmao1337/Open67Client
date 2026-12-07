package com.sixtyseven.legacy.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class SettingHelper8 extends SettingHelper5<Boolean> {
   public SettingHelper8(String var1, String var2, boolean var3) {
      super(var1, var2, var3);
   }

   public void m$1g() {
      this.set(!this.get());
   }

   @Override
   public JsonElement m$1f() {
      return new JsonPrimitive(this.value);
   }

   @Override
   public void m$d(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isBoolean()) {
         this.value = var1.getAsBoolean();
      }
   }
}
