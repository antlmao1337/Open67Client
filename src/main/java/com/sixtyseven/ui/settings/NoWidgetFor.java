package com.sixtyseven.ui.settings;

import com.sixtyseven.module.setting.SettingHelper;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper2;
import com.sixtyseven.module.setting.SettingHelper3;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.module.setting.SettingHelper6;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.ui.components.ComponentsHelper;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsInterface2;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

public final class NoWidgetFor extends ComponentsHelper {
   private final List<NoWidgetFor.WidgetData> B = new ArrayList<>();
   private static BiFunction<SettingHelper3<?>, ComponentsInterface2, ComponentsHelper> O = (var0, var1) -> null;

   public static void m$n(BiFunction<SettingHelper3<?>, ComponentsInterface2, ComponentsHelper> var0) {
      O = var0;
   }

   public static ComponentsHelper m$4(SettingHelper3<?> var0, ComponentsInterface2 var1) {
      ComponentsHelper var2 = O.apply(var0, var1);
      if (var2 != null) {
         return var2;
      } else if (var0 instanceof SettingHelper7 var10) {
         return new SettingsHelper(var10, var1);
      } else if (var0 instanceof SettingHelper4 var9) {
         return new ClickToTypeAValue(var9, var1);
      } else if (var0 instanceof SettingHelper8 var8) {
         return new SettingsHelper2(var8, var1);
      } else if (var0 instanceof SettingHelper10 var7) {
         return new CopyHex(var7, var1);
      } else if (var0 instanceof SettingHelper5 var6) {
         return new SettingsHelper4(var6, var1);
      } else if (var0 instanceof SettingHelper6 var5) {
         return new PressAKey(var5, var1);
      } else if (var0 instanceof SettingHelper var4) {
         return new SettingsHelper6(var4, var1);
      } else if (var0 instanceof SettingHelper2 var3) {
         return new SettingsHelper3(var3, var1);
      } else {
         throw new IllegalArgumentException("No widget for " + var0.getClass());
      }
   }

   public NoWidgetFor add(ComponentsHelper var1, SettingHelper3<?> var2) {
      this.B
         .add(
            new NoWidgetFor.WidgetData(
               var1, var2, new ComponentsHelper2(var2 != null && !var2.m$q() ? 0.0F : 1.0F, 12.0F, 14.0F)
            )
         );
      return this;
   }

   public NoWidgetFor m$0(List<SettingHelper3<?>> var1, ComponentsInterface2 var2) {
      for (SettingHelper3 var5 : var1) {
         this.add(m$4(var5, var2), var5);
      }

      return this;
   }

   public List<ComponentsHelper> m$y() {
      ArrayList var2 = new ArrayList();

      for (NoWidgetFor.WidgetData var4 : this.B) {
         var2.add(var4.widget);
      }

      return var2;
   }

   @Override
   public float height(float var1) {
      float var3 = 0.0F;

      for (NoWidgetFor.WidgetData var5 : this.B) {
         var3 += var5.widget.height(var1) * var5.visible.value;
      }

      return var3;
   }

   @Override
   protected void m$7(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      float var5 = this.y;

      for (NoWidgetFor.WidgetData var7 : this.B) {
         boolean var8 = var7.setting == null || var7.setting.m$q();
         float var9 = var7.visible.m$0(var8, var4.dt);
         if (!(var9 <= 0.005F)) {
            float var10;
            label25: {
               var10 = var7.widget.height(this.w);
               if (var9 < 0.999F) {
                  var1.m$8(this.x - 6.0F, var5, this.w + 12.0F, var10 * var9);
                  var4.m$n(var9);
                  var7.widget.render(var1, this.x, var5, this.w, false);
                  var4.m$k();
                  var1.m$7();
                  if (true) {
                     break label25;
                  }
               }

               var7.widget.render(var1, this.x, var5, this.w, var2);
            }

            var5 += var10 * var9;
         }
      }
   }

   private boolean k(NoWidgetFor.WidgetData var1) {
      return var1.visible.value > 0.9F;
   }

   @Override
   public boolean m$j(ComponentsHelper4 var1, int var2) {
      boolean var4 = false;

      for (NoWidgetFor.WidgetData var6 : this.B) {
         if (this.k(var6) && var6.widget.m$j(var1, var2)) {
            var4 = true;
         }
      }

      return var4;
   }

   @Override
   public void m$l(ComponentsHelper4 var1, int var2) {
      for (NoWidgetFor.WidgetData var5 : this.B) {
         var5.widget.m$l(var1, var2);
         if (false) {
            break;
         }
      }
   }

   @Override
   public void m$k(ComponentsHelper4 var1) {
      for (NoWidgetFor.WidgetData var4 : this.B) {
         if (this.k(var4)) {
            var4.widget.m$k(var1);
         }
      }
   }

   @Override
   public boolean m$m(ComponentsHelper4 var1, double var2) {
      for (NoWidgetFor.WidgetData var6 : this.B) {
         if (this.k(var6) && var6.widget.m$m(var1, var2)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void m$5() {
      for (NoWidgetFor.WidgetData var3 : this.B) {
         var3.widget.m$5();
         if (false) {
            break;
         }
      }
   }

   public boolean m$r() {
      for (NoWidgetFor.WidgetData var3 : this.B) {
         if (var3.widget instanceof SettingsHelper2 var4 && var4.m$e()
            || var3.widget instanceof CopyHex var5 && var5.m$e()) {
            return true;
         }
      }

      return false;
   }

   public boolean m$8() {
      for (NoWidgetFor.WidgetData var3 : this.B) {
         if (var3.widget instanceof SettingsHelper4 var4 && var4.m$8()
            || var3.widget instanceof CopyHex var5 && var5.m$8()
            || var3.widget instanceof ClickToTypeAValue var6 && var6.m$8()) {
            return true;
         }
      }

      return false;
   }

   private record WidgetData(ComponentsHelper widget, SettingHelper3<?> setting, ComponentsHelper2 visible) {
   }
}
