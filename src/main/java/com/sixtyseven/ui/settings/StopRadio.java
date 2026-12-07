package com.sixtyseven.ui.settings;

import com.sixtyseven.radio.RadioListenerFailed;
import com.sixtyseven.radio.RadioRecord;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.components.ComponentsHelper9;
import com.sixtyseven.ui.components.ComponentsInterface2;
import java.util.ArrayList;

public final class StopRadio {
   private StopRadio() {
   }

   public static void open(ComponentsInterface2 var0, float var1, float var2, boolean var3) {
      ArrayList var5 = new ArrayList();
      RadioRecord var6 = RadioListenerFailed.on() ? RadioListenerFailed.m$6() : null;
      if (RadioListenerFailed.on()) {
         var5.add(new ComponentsHelper9.IconData(57475, "Stop radio", null, false, StopRadio::m$1));
         var5.add(ComponentsHelper9.IconData.SEPARATOR);
      }

      int var7 = -1;

      for (RadioRecord var9 : RadioRecord.ALL) {
         if (var9.equals(var6)) {
            var7 = var5.size();
         }

         var5.add(
            new ComponentsHelper9.IconData(
               var9.equals(var6) ? '\ue55a' : '\ue142', var9.country(), var9.name(), false, () -> m$0(var9)
            )
         );
      }

      ComponentsHelper9 var10 = new ComponentsHelper9(var1, var2, var3, var5);
      var0.openMenu(var7 >= 0 ? var10.m$5(var7) : var10);
   }

   public static void m$0(RadioRecord var0) {
      RadioListenerFailed.m$3(var0);
      UiHelper.m$0(UiHelper.EnumLA.TOGGLE_ON);
   }

   public static void m$1() {
      RadioListenerFailed.m$7();
      UiHelper.m$0(UiHelper.EnumLA.TOGGLE_OFF);
   }

   public static String song() {
      String var0 = RadioListenerFailed.song();
      boolean var1 = var0.codePoints()
         .allMatch(var0x -> InterRegular.REGULAR.m$1(var0x).m$3(var0x) || Character.isWhitespace(var0x));
      return var1 ? var0 : "";
   }
}
