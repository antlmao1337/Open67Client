package com.sixtyseven.ui.components;

public interface ComponentsInterface {
   void render(ComponentsHelper4 var1);

   boolean finished();

   boolean closing();

   boolean mouseClicked(ComponentsHelper4 var1, int var2);

   void mouseDragged(ComponentsHelper4 var1);

   void mouseReleased();

   default boolean mouseScrolled(ComponentsHelper4 var1, double var2) {
      return true;
   }

   boolean keyPressed(int var1, int var2);

   boolean charTyped(int var1);

   default void dispose() {
   }
}
