package com.sixtyseven.mixin;

import com.sixtyseven.roles.RolesHelper2;
import com.sixtyseven.social.Singleplayer;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerListHud.class)
public abstract class PlayerListHudMixin {
   @Inject(method = "getPlayerName", at = @At("RETURN"), cancellable = true)
   private void h0(PlayerListEntry var1, CallbackInfoReturnable<Text> var2) {
      Text var3 = (Text)var2.getReturnValue();
      Text var4 = Singleplayer.highlight(var1.getProfile(), RolesHelper2.tab(var1, var3));
      if (var4 != var3) {
         var2.setReturnValue(var4);
      }
   }
}
