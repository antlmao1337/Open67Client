package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.AutoClickerContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper8;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;

final class AutoClickerFeature extends Keybind {
   private final SettingHelper8 D = this.m$3p("Left Click Mode", "Press", "Disabled", "Hold", "Press");
   private final SettingHelper8 K = this.m$3p("Right Click Mode", "Press", "Disabled", "Hold", "Press");
   private final SettingHelper4 h = this.number("Left Click Delay", 2.0, 0.0, 60.0, 1.0, " ticks");
   private final SettingHelper4 F = this.number("Right Click Delay", 2.0, 0.0, 60.0, 1.0, " ticks");
   private int x;
   private int n;

   AutoClickerFeature() {
      super(
         "AutoClicker",
         ModuleCategory.UTILITY,
         "Repeat normal clicks on targeted blocks. Hold mode repeats while the control is held."
      );
   }

   @Override
   protected void m$41() {
      this.x = this.n = 0;
   }

   @Override
   public void m$4f() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      AutoClickerContract var2 = (AutoClickerContract)SixtySevenClientMod.effect(ModuleKey.AUTO_CLICKER);
      if (var2 != null
         && var1.player != null
         && var1.currentScreen == null
         && var1.isWindowFocused()
         && var1.crosshairTarget instanceof BlockHitResult var3
         && var3.getType() == Type.BLOCK) {
         this.x = k(var2, var1.options.attackKey, this.D.get(), this.h.m$d(), this.x);
         this.n = k(var2, var1.options.useKey, this.K.get(), this.F.m$d(), this.n);
      } else {
         this.m$41();
      }
   }

   private static int k(AutoClickerContract var0, KeyBinding var1, String var2, int var3, int var4) {
      if (!var2.equals("Disabled") && (!var2.equals("Hold") || var1.isPressed())) {
         int var5 = var0.next(var4, var3);
         if (var5 == 0) {
            KeyBinding.onKeyPressed(KeyBindingHelper.getBoundKeyOf(var1));
         }

         return var5;
      } else {
         return 0;
      }
   }
}
