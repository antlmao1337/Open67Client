package com.sixtyseven.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.sixtyseven.util.Lmb;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;

public final class SettingHelper6 extends SettingHelper3<Key> {
   public SettingHelper6(String var1, Key var2) {
      super(var1, var2);
   }

   public boolean m$1() {
      return this.get() != InputUtil.UNKNOWN_KEY;
   }

   public String m$6() {
      return Lmb.m$0(this.get());
   }

   @Override
   public JsonElement m$n() {
      return new JsonPrimitive(this.get().getTranslationKey());
   }

   @Override
   public void m$c(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         try {
            this.m$k(InputUtil.fromTranslationKey(var1.getAsString()));
         } catch (IllegalArgumentException var3) {
            this.m$k(InputUtil.UNKNOWN_KEY);
         }
      }
   }
}
