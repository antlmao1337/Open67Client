package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.CustomGlintModule;
import com.sixtyseven.render.shader.glint.GlintInterface;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.HeldItemContext;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemModelManager.class)
public abstract class ItemModelManagerMixin {
   @Inject(method = "clearAndUpdate", at = @At("RETURN"))
   private void h0(
      ItemRenderState var1,
      ItemStack var2,
      ItemDisplayContext var3,
      World var4,
      HeldItemContext var5,
      int var6,
      CallbackInfo var7
   ) {
      ((GlintInterface)var1).sixtyseven$setEnchanted(var2.hasGlint());
      CustomGlintModule var8 = CustomGlintModule.m$25();
      if (var8 != null && var8.m$7(var3, var2.hasGlint())) {
         var1.markAnimated();
      }
   }
}
