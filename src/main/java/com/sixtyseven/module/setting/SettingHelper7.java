package com.sixtyseven.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public final class SettingHelper7 extends SettingHelper3<Boolean> {
   public SettingHelper7(String var1, boolean var2) {
      super(var1, var2);
   }

   public boolean on() {
      return this.get();
   }

   public void m$o() {
      this.set(!this.get());
   }

   @Override
   public JsonElement m$n() {
      return new JsonPrimitive(this.get());
   }

   @Override
   public void m$c(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         this.m$k(var1.getAsBoolean());
      }
   }
}
