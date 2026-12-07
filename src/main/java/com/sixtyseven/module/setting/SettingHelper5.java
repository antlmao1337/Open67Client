package com.sixtyseven.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.sixtyseven.ui.components.ComponentsHelper8;

public final class SettingHelper5 extends SettingHelper3<String> {
   public final String placeholder;
   public final int maxLength;

   public SettingHelper5(String var1, String var2, String var3, int var4) {
      super(var1, var2);
      this.placeholder = var3;
      this.maxLength = var4;
   }

   public SettingHelper5(String var1, String var2, String var3) {
      this(var1, var2, var3, 64);
   }

   protected String sanitize(String var1) {
      return var1 == null ? "" : ComponentsHelper8.m$1(var1, this.maxLength);
   }

   @Override
   public JsonElement m$n() {
      return new JsonPrimitive(this.get());
   }

   @Override
   public void m$c(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         this.m$k(this.sanitize(var1.getAsString()));
      }
   }
}
