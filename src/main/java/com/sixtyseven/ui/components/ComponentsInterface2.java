package com.sixtyseven.ui.components;

import net.minecraft.client.util.InputUtil.Key;

public interface ComponentsInterface2 {
   ComponentsHelper3 tooltip();

   void openMenu(ComponentsHelper9 var1);

   void openModal(ComponentsInterface var1);

   ComponentsInterface2.CallbackLA listening();

   void setListening(ComponentsInterface2.CallbackLA var1);

   public interface CallbackLA {
      void accept(Key var1);

      void clear();

      void cancel();
   }
}
