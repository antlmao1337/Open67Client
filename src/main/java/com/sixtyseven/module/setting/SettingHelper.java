package com.sixtyseven.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;

public final class SettingHelper extends SettingHelper3<Boolean> {
   public SettingHelper(String var1) {
      super(var1, true);
   }

   @Override
   public boolean m$h() {
      return false;
   }

   @Override
   public JsonElement m$n() {
      return JsonNull.INSTANCE;
   }

   @Override
   public void m$c(JsonElement var1) {
   }
}
