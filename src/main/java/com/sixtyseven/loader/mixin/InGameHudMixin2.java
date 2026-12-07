package com.sixtyseven.loader.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.sixtyseven.loader.runtime.FakeLootDropFeature;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(InGameHud.class)
public class InGameHudMixin2 {
   @ModifyExpressionValue(
      method = "renderHeldItemTooltip",
      at = @At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/hud/InGameHud;currentStack:Lnet/minecraft/item/ItemStack;"
      )
   )
   private ItemStack sixsevenclient$fakeSelectedName(ItemStack var1) {
      return FakeLootDropFeature.m$1k(var1);
   }
}
