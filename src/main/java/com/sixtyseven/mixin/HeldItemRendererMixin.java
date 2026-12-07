package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.GambleRiggerModule;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {
   @Redirect(
      method = "updateHeldItems",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/ClientPlayerEntity;getMainHandStack()Lnet/minecraft/item/ItemStack;"
      )
   )
   private ItemStack h0(ClientPlayerEntity var1) {
      GambleRiggerModule var2 = GambleRiggerModule.m$1f();
      ItemStack var3 = var1.getMainHandStack();
      return var2 == null ? var3 : var2.m$5v().m$k(var1.getInventory().getSelectedSlot(), var3);
   }
}
