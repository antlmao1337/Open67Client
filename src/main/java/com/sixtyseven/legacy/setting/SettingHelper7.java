package com.sixtyseven.legacy.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.List;

public class SettingHelper7 extends SettingHelper5<String> {
   private final List<String> a;

   public SettingHelper7(String var1, String var2, String var3, String... var4) {
      super(var1, var2, var3);
      this.a = List.of(var4);
      if (!this.a.contains(var3)) {
         throw new IllegalArgumentException("Default mode '" + var3 + "' not in modes for " + var1);
      }
   }

   public List<String> m$k() {
      return this.a;
   }

   public boolean is(String var1) {
      return this.get().equals(var1);
   }

   public void m$4() {
      int var1 = (this.a.indexOf(this.get()) + 1) % this.a.size();
      this.set(this.a.get(var1));
   }

   @Override
   public JsonElement m$1f() {
      return new JsonPrimitive(this.value);
   }

   @Override
   public void m$d(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive() && this.a.contains(var1.getAsString())) {
         this.value = var1.getAsString();
      }
   }
}
