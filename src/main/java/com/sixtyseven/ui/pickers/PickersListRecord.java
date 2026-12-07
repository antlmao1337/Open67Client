package com.sixtyseven.ui.pickers;

import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.ui.components.ComponentsHelper;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsInterface2;
import com.sixtyseven.ui.settings.CopyHex;
import com.sixtyseven.ui.settings.NoWidgetFor;
import com.sixtyseven.ui.settings.SettingsHelper;
import com.sixtyseven.ui.settings.SettingsHelper4;
import java.util.function.Consumer;

public record PickersListRecord(NoWidgetFor list, ComponentsHelper first, Consumer<ComponentsHelper4> focus) {
   public static PickersListRecord nameAndColor(PickersInterface2 var0, ComponentsInterface2 var1) {
      NoWidgetFor var2 = new NoWidgetFor();
      SettingHelper5 var3 = new SettingHelper5("Name", "", var0.defaultName(), 32);
      var3.m$0(var0::customName, var0::rename, () -> var0.rename(""));
      SettingsHelper4 var4 = new SettingsHelper4(var3, var1);
      var2.add(var4, var3);
      SettingHelper10 var5 = new SettingHelper10("Color", var0.defaultColor(), var0.usesAlpha());
      var5.m$0(var0::color, var0::setColor, () -> var0.setColor(var0.defaultColor()));
      var2.add(new CopyHex(var5, var1).m$z().m$q(), var5);
      SettingHelper7 var6 = new SettingHelper7("Tracer", var0.defaultTracer());
      var6.m$0(var0::tracer, var0::setTracer, () -> var0.setTracer(var0.defaultTracer()));
      var6.m$r(var0::hasTracer);
      var2.add(new SettingsHelper(var6, var1), var6);
      SettingHelper10 var7 = new SettingHelper10("Tracer color", var0.defaultTracerColor(), var0.usesAlpha());
      var7.m$0(var0::tracerColor, var0::setTracerColor, () -> var0.setTracerColor(var0.defaultTracerColor()));
      var7.m$r(() -> var0.hasTracerColor() && var0.tracer());
      var2.add(new CopyHex(var7, var1).m$z(), var7);
      return new PickersListRecord(var2, var4, var4::m$c);
   }
}
