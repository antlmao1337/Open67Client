package com.sixtyseven.loader.runtime;

import com.sixtyseven.config.Pink;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.components.ComponentsHelper5;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

final class AntiCheatIsOnFeature {
   private static final Pattern k = Pattern.compile(
      "(?:\\[server]\\s*)?(?:\\[anti[- ]?cheat]|(?:the )?anti[- ]?cheat)[\\s:]+(?:is\\s+)?(off|disabled|back on|on|enabled)[.!]?",
      2
   );
   private static Boolean X;

   private AntiCheatIsOnFeature() {
   }

   static void m$1() {
      X = null;
   }

   static void m$0(Text var0, boolean var1) {
      Pink var2 = Pink.m$0();
      if (!var2.anticheatAlerts) {
         m$1();
      } else {
         String var3 = Formatting.strip(var0.getString());
         if (var3 != null) {
            Matcher var4 = k.matcher(var3.strip());
            if (var4.matches()) {
               String var5 = var4.group(1).toLowerCase(Locale.ROOT);
               boolean var6 = !var5.equals("off") && !var5.equals("disabled");
               if (X == null || X != var6) {
                  X = var6;
                  String var7 = var6 ? "Anti-cheat is on" : "Anti-cheat is off";
                  ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.INFO, 57855, var7, "Announced by the current server");
                  if (var2.anticheatSound) {
                     UiHelper.m$0(UiHelper.EnumLA.NOTIFY);
                  }

                  if (var1 && var2.anticheatChat) {
                     MinecraftClient.getInstance().inGameHud.getChatHud().addMessage(var0);
                  }
               }
            }
         }
      }
   }
}
