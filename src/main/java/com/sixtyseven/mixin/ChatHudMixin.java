package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.NameProtectModule;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ChatHud.class)
public abstract class ChatHudMixin {
   @ModifyVariable(
      method = "addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private Text h0(Text var1) {
      NameProtectModule var2 = NameProtectModule.active();
      return var2 == null ? var1 : var2.m$z(var1);
   }
}
