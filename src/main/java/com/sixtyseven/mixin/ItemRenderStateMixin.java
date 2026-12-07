package com.sixtyseven.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.sixtyseven.module.impl.CustomGlintModule;
import com.sixtyseven.render.shader.glint.GlintHelper;
import com.sixtyseven.render.shader.glint.GlintInterface;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemRenderState.class)
public abstract class ItemRenderStateMixin implements GlintInterface {
   @Shadow
   ItemDisplayContext displayContext;
   @Unique
   private boolean sixtyseven$enchanted;

   @Override
   public void sixtyseven$setEnchanted(boolean var1) {
      this.sixtyseven$enchanted = var1;
   }

   @Inject(method = "clear", at = @At("HEAD"))
   private void h0(CallbackInfo var1) {
      this.sixtyseven$enchanted = false;
   }

   @WrapMethod(method = "render")
   private void sixtyseven$submit(
      MatrixStack var1, OrderedRenderCommandQueue var2, int var3, int var4, int var5, Operation<Void> var6
   ) {
      CustomGlintModule var7 = CustomGlintModule.m$25();
      boolean var8 = GlintHelper.m$0(var7 != null && var7.m$7(this.displayContext, this.sixtyseven$enchanted));

      try {
         var6.call(var1, var2, var3, var4, var5);
      } finally {
         GlintHelper.m$0(var8);
      }
   }
}
