package com.sixtyseven.ui.pickers;

import com.sixtyseven.ui.components.ComponentsInterface2;
import net.minecraft.item.ItemStack;

public interface PickersInterface2 {
   String id();

   String defaultName();

   String customName();

   void rename(String var1);

   default String name() {
      String var1 = this.customName();
      return var1.isEmpty() ? this.defaultName() : var1;
   }

   ItemStack icon();

   boolean selected();

   void select(boolean var1);

   default boolean selectable() {
      return true;
   }

   boolean tracked();

   default String subline() {
      return this.customName().isEmpty() ? "" : this.defaultName();
   }

   default ItemStack trailIcon() {
      return ItemStack.EMPTY;
   }

   default PickersListRecord editor(ComponentsInterface2 var1) {
      return PickersListRecord.nameAndColor(this, var1);
   }

   int color();

   void setColor(int var1);

   int defaultColor();

   default boolean usesAlpha() {
      return false;
   }

   default String keywords() {
      return "";
   }

   default boolean hasTracer() {
      return false;
   }

   default boolean tracer() {
      return false;
   }

   default void setTracer(boolean var1) {
   }

   default boolean defaultTracer() {
      return false;
   }

   default boolean hasTracerColor() {
      return this.hasTracer();
   }

   default int tracerColor() {
      return this.color();
   }

   default void setTracerColor(int var1) {
   }

   default int defaultTracerColor() {
      return this.defaultColor();
   }
}
