package com.sixtyseven.ui.pickers;

import java.util.List;

public interface PickersInterface {
   String a = "Search";

   String title();

   List<? extends PickersInterface2> cells();

   default String searchHint() {
      return a;
   }

   default void selectAll(List<? extends PickersInterface2> var1, boolean var2) {
      for (PickersInterface2 var5 : var1) {
         if (var5.selected() != var2) {
            var5.select(var2);
         }
      }
   }
}
