package com.sixtyseven.legacy;

import com.google.gson.JsonElement;
import com.sixtyseven.config.Imported;
import com.sixtyseven.legacy.setting.SettingHelper4;
import com.sixtyseven.legacy.setting.SettingHelper5;
import com.sixtyseven.legacy.setting.SettingHelper6;
import com.sixtyseven.legacy.setting.SettingHelper9;
import com.sixtyseven.module.setting.SettingHelper3;
import com.sixtyseven.ui.pickers.PickersInterface;

public final class LegacyHelper extends SettingHelper3<JsonElement> {
   public final SettingHelper5<?> backing;
   private PickersInterface a;

   public LegacyHelper(SettingHelper5<?> var1) {
      super(var1.m$l(), var1.m$1f().deepCopy());
      this.backing = var1;
      this.description = var1.m$e();
      this.m$r(var1::m$u);
   }

   public JsonElement get() {
      return this.backing.m$1f();
   }

   public void set(JsonElement var1) {
      this.backing.m$d(var1);
      Imported.m$d();
   }

   @Override
   public void m$j() {
      this.backing.m$d(this.defaultValue.deepCopy());
      Imported.m$d();
   }

   @Override
   public JsonElement m$n() {
      return this.backing.m$1f();
   }

   @Override
   public void m$c(JsonElement var1) {
      this.backing.m$d(var1);
   }

   public PickersInterface m$i() {
      if (this.a == null) {
         if (this.backing instanceof SettingHelper4 var2) {
            this.a = LegacyHelper2.m$0(this.name, var2);
            if (true) {
               return this.a;
            }
         }

         if (this.backing instanceof SettingHelper6 var3) {
            this.a = LegacyHelper2.icons(this.name, var3);
            if (true) {
               return this.a;
            }
         }

         if (this.backing instanceof SettingHelper9 var4) {
            this.a = LegacyHelper2.m$1(this.name, var4);
         }
      }

      return this.a;
   }
}
