package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.GambleRiggerModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin2 {
   @ModifyArgs(
      method = "renderHotbar",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/hud/InGameHud;renderHotbarItem(Lnet/minecraft/client/gui/DrawContext;IILnet/minecraft/client/render/RenderTickCounter;Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/item/ItemStack;I)V"
      )
   )
   private void h0(Args var1) {
      GambleRiggerModule var2 = GambleRiggerModule.m$1f();
      MinecraftClient var3 = MinecraftClient.getInstance();
      int var4 = var1.<Integer>get(6) - 1;
      PlayerEntity var5 = var1.get(4);
      if (var2 != null && var4 >= 0 && var4 < 9 && var5 == var3.player) {
         var1.set(5, var2.m$5v().m$k(var4, var1.get(5)));
      }
   }
}
