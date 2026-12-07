package com.sixtyseven.mixin;

import com.sixtyseven.ui.accounts.AccountsScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.session.Session;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {
   protected TitleScreenMixin(Text var1) {
      super(var1);
   }

   @Inject(method = "init", at = @At("TAIL"))
   private void h0(CallbackInfo var1) {
      Session var2 = this.client != null ? this.client.getSession() : null;
      String var3 = var2 != null ? var2.getUsername() : "Accounts";
      MutableText var4 = Text.literal("◉ " + var3);
      int var5 = Math.max(96, this.textRenderer.getWidth(var4) + 22);
      this.addDrawableChild(
         ButtonWidget.builder(var4, var0 -> AccountsScreen.open())
            .dimensions(6, 6, var5, 20)
            .tooltip(Tooltip.of(Text.literal("67client — play as your main account or switch with a token")))
            .build()
      );
   }
}
