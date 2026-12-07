package com.sixtyseven.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.List;

public final class SettingHelper8 extends SettingHelper3<String> {
   public final List<String> options;

   public SettingHelper8(String var1, String var2, String... var3) {
      super(var1, var2);
      this.options = List.of(var3);
   }

   public boolean is(String var1) {
      return this.get().equals(var1);
   }

   public int index() {
      return Math.max(0, this.options.indexOf(this.get()));
   }

   public void m$2(int var1) {
      int var2 = Math.floorMod(this.index() + var1, this.options.size());
      this.set(this.options.get(var2));
   }

   protected String sanitize(String var1) {
      return this.options.contains(var1) ? var1 : this.defaultValue;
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
