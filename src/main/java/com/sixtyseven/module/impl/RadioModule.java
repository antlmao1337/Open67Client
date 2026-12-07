package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.RadioContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper6;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper9;
import com.sixtyseven.radio.RadioListenerFailed;
import com.sixtyseven.radio.RadioRecord;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.settings.StopRadio;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;

public abstract class RadioModule extends Keybind {
   public final SettingHelper9 station = this.add(new SettingHelper9("Station"))
      .m$5("One station per country; picking one plays it");
   public final SettingHelper4 volume = this.number("Volume", 60.0, 0.0, 100.0, 1.0, "%")
      .m$5("The game's master volume applies too");
   public final SettingHelper6 nextKey;
   public final SettingHelper6 previousKey;
   public final SettingHelper7 songInList;

   protected abstract RadioContract m$1s();

   protected RadioModule() {
      super(
         "Radio",
         ModuleCategory.UTILITY,
         "Internet radio while you play: the same stations and player as the Gamble tab."
      );
      this.volume
         .m$0(
            () -> (double)Math.round(RadioListenerFailed.volume() * 100.0F),
            var0 -> RadioListenerFailed.m$5(var0.floatValue() / 100.0F),
            () -> RadioListenerFailed.m$5(0.6F)
         );
      this.volume.local();
      this.nextKey = this.key("Next station", InputUtil.UNKNOWN_KEY)
         .m$5("Press in game while the radio plays to tune to the next station");
      this.previousKey = this.key("Previous station", InputUtil.UNKNOWN_KEY)
         .m$5("Press in game while the radio plays to tune to the station before");
      this.songInList = this.m$o("Song in module list", true)
         .m$5("Show the song next to Radio in the module list, else the station");
      RadioListenerFailed.m$2(this::m$1z);
   }

   protected void m$1z() {
      boolean var1 = RadioListenerFailed.on();
      if (var1 != this.isEnabled()) {
         super.m$5f(var1);
      }
   }

   @Override
   public void m$5f(boolean var1) {
   }

   @Override
   protected void m$42() {
      if (!RadioListenerFailed.on()) {
         RadioListenerFailed.m$3(this.station.m$m());
      }
   }

   @Override
   protected void m$41() {
      if (RadioListenerFailed.state() != RadioListenerFailed.EnumLC.OFF) {
         RadioListenerFailed.m$7();
      }
   }

   @Override
   public void m$46(Key var1) {
      RadioContract var2 = this.m$1s();
      if (var2 != null) {
         int var3 = var2.step(
            this.nextKey.m$1() && var1.equals(this.nextKey.get()),
            this.previousKey.m$1() && var1.equals(this.previousKey.get())
         );
         if (var3 != 0) {
            RadioListenerFailed.step(var3);
            RadioRecord var4 = RadioListenerFailed.m$6();
            if (var4 != null) {
               ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.INFO, 57666, var4.name(), var4.country());
            }
         }
      }
   }

   @Override
   public String m$31() {
      RadioRecord var1 = RadioListenerFailed.m$6();
      if (var1 == null) {
         return null;
      } else {
         RadioContract var2 = this.m$1s();
         return var2 == null
            ? null
            : var2.label(RadioListenerFailed.state().name(), var1.name(), this.songInList.on() ? StopRadio.song() : "");
      }
   }
}
