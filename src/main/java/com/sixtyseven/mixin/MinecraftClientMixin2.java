package com.sixtyseven.mixin;

import com.sixtyseven.config.Pink;
import com.sixtyseven.social.Singleplayer;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.components.ComponentsHelper5;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin2 {
   @Inject(method = "doItemPick", at = @At("HEAD"), cancellable = true)
   private void h0(CallbackInfo var1) {
      MinecraftClient var2 = (MinecraftClient)(Object)this;
      if (Pink.m$0().friendMiddleClick
         && var2.crosshairTarget instanceof EntityHitResult var3
         && var3.getEntity() instanceof PlayerEntity var4) {
         boolean var8 = Singleplayer.m$e(var4);
         String var6 = var4.getGameProfile().name();
         UiHelper.m$0(var8 ? UiHelper.EnumLA.SUCCESS : UiHelper.EnumLA.COLLAPSE, 1.1F, 0.8F);
         ComponentsHelper5.m$1(
            var8 ? ComponentsHelper5.EnumLB.GOOD : ComponentsHelper5.EnumLB.OFF,
            var8 ? '\ue1a0' : '\ue1a1',
            var8 ? "Added " + var6 : "Removed " + var6,
            var8 ? "They're on your friends list now" : "They're no longer on your friends list"
         );
         var1.cancel();
      }
   }
}
