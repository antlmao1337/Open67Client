package com.sixtyseven.loader.mixin;

import com.sixtyseven.hud.Fps;
import com.sixtyseven.hud.Split;
import com.sixtyseven.loader.runtime.SixtySevenClientMod;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.InputUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
abstract class KeyboardMixin {
   @Inject(method = "onKey", at = @At("HEAD"))
   private void h0(long var1, int var3, KeyInput var4, CallbackInfo var5) {
      if (var3 == 1 && var1 == MinecraftClient.getInstance().getWindow().getHandle()) {
         SixtySevenClientMod.boundKey(InputUtil.fromKeyCode(var4));
      }
   }

   @Inject(method = "onChar", at = @At("HEAD"), cancellable = true)
   private void h1(long var1, CharInput var3, CallbackInfo var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      if (var1 == var5.getWindow().getHandle() && var5.currentScreen instanceof ChatScreen) {
         Split var6 = Fps.m$3();
         if (var6.m$c()) {
            var6.m$0(var3.codepoint());
            var4.cancel();
         }
      }
   }
}
