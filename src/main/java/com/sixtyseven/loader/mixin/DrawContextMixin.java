package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.FakeLootDropFeature;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(DrawContext.class)
public class DrawContextMixin {
   @ModifyVariable(
      method = "drawItemTooltip(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;II)V",
      at = @At("HEAD"),
      argsOnly = true
   )
   private ItemStack h0(ItemStack var1) {
      return FakeLootDropFeature.m$1k(var1);
   }

   @ModifyVariable(
      method = "drawStackOverlay(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V",
      at = @At("HEAD"),
      argsOnly = true
   )
   private ItemStack h1(ItemStack var1) {
      return FakeLootDropFeature.m$1k(var1);
   }
}
