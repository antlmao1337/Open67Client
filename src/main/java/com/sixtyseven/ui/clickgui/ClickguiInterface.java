package com.sixtyseven.ui.clickgui;

import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.ui.components.ComponentsInterface2;
import java.util.List;
import java.util.Locale;

public interface ClickguiInterface extends ComponentsInterface2 {
   List<ModuleCategory> categories();

   List<Keybind> modules();

   static boolean matches(Keybind var0, String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      String var3 = var0.name.toLowerCase(Locale.ROOT);
      return !var3.contains(var2) && !var3.replace(" ", "").contains(var2.replace(" ", ""))
         ? var0.settings.stream().anyMatch(var1x -> var1x.name.toLowerCase(Locale.ROOT).contains(var2))
         : true;
   }

   default List<Keybind> modules(ModuleCategory var1) {
      return this.modules().stream().filter(var1x -> var1x.category == var1).toList();
   }

   default boolean antiCheatOpen() {
      return false;
   }

   default void openAntiCheat() {
   }
}
