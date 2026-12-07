package com.sixtyseven.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;

public final class SettingHelper2 extends SettingHelper3<Boolean> {
   public final String label;
   public final Runnable action;
   public final boolean danger;

   public SettingHelper2(String var1, String var2, boolean var3, Runnable var4) {
      super(var1, true);
      this.label = var2;
      this.action = var4;
      this.danger = var3;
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
