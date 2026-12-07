package com.sixtyseven.util;

import java.util.Locale;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import org.lwjgl.glfw.GLFW;

public final class Lmb {
   private Lmb() {
   }

   public static String m$0(Key var0) {
      if (var0 != null && var0 != InputUtil.UNKNOWN_KEY) {
         int var1 = var0.getCode();
         if (var0.getCategory() == Type.MOUSE) {
            return switch (var1) {
               case 0 -> "LMB";
               case 1 -> "RMB";
               case 2 -> "MMB";
               default -> "Mouse " + (var1 + 1);
            };
         } else {
            if (var0.getCategory() == Type.KEYSYM) {
               String var2 = switch (var1) {
                  case 32 -> "Space";
                  case 96 -> "`";
                  case 257 -> "Enter";
                  case 258 -> "Tab";
                  case 259 -> "Back";
                  case 260 -> "Ins";
                  case 261 -> "Del";
                  case 262 -> "Right";
                  case 263 -> "Left";
                  case 264 -> "Down";
                  case 265 -> "Up";
                  case 266 -> "PgUp";
                  case 267 -> "PgDn";
                  case 268 -> "Home";
                  case 269 -> "End";
                  case 280 -> "Caps";
                  case 340 -> "L Shift";
                  case 341 -> "L Ctrl";
                  case 342 -> "L Alt";
                  case 344 -> "R Shift";
                  case 345 -> "R Ctrl";
                  case 346 -> "R Alt";
                  default -> null;
               };
               if (var2 != null) {
                  return var2;
               }

               if (var1 >= 290 && var1 <= 314) {
                  return "F" + (var1 - 290 + 1);
               }

               if (var1 >= 320 && var1 <= 329) {
                  return "Num " + (var1 - 320);
               }

               String var3 = GLFW.glfwGetKeyName(var1, -1);
               if (var3 != null && !var3.isBlank()) {
                  return var3.toUpperCase(Locale.ROOT);
               }
            }

            String var4 = var0.getLocalizedText().getString();
            return var4.length() > 10 ? var4.substring(0, 10) : var4;
         }
      } else {
         return "None";
      }
   }
}
