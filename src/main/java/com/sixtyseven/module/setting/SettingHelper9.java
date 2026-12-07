package com.sixtyseven.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.sixtyseven.config.Pink;
import com.sixtyseven.radio.RadioListenerFailed;
import com.sixtyseven.radio.RadioRecord;

public final class SettingHelper9 extends SettingHelper3<String> {
   public SettingHelper9(String var1) {
      super(var1, "");
      this.local();
   }

   public String get() {
      return Pink.m$0().radioStation;
   }

   public void set(String var1) {
   }

   public RadioRecord m$m() {
      RadioRecord var1 = RadioListenerFailed.m$6();
      if (var1 != null) {
         return var1;
      } else {
         RadioRecord var2 = RadioListenerFailed.m$0();
         return var2 != null ? var2 : RadioRecord.ALL.get(0);
      }
   }

   @Override
   public boolean m$e() {
      return true;
   }

   @Override
   public void m$j() {
   }

   @Override
   public JsonElement m$n() {
      return JsonNull.INSTANCE;
   }

   @Override
   public void m$c(JsonElement var1) {
   }
}
