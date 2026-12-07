package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.FakeLootDropFeature;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemModelManager.class)
public class ItemModelManagerMixin {
   @ModifyVariable(method = "clearAndUpdate", at = @At("HEAD"), argsOnly = true)
   private ItemStack h0(ItemStack var1, ItemRenderState var2, ItemStack var3, ItemDisplayContext var4) {
      return FakeLootDropFeature.m$1k(var1);
   }
}
