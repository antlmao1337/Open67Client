package com.sixtyseven.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.sixtyseven.module.impl.ArmorTrimHiderModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.equipment.EquipmentRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.equipment.trim.ArmorTrim;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EquipmentRenderer.class)
public abstract class EquipmentRendererMixin2 {
   @ModifyExpressionValue(
      method = "render(Lnet/minecraft/client/render/entity/equipment/EquipmentModel$LayerType;Lnet/minecraft/registry/RegistryKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/util/Identifier;II)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/item/ItemStack;get(Lnet/minecraft/component/ComponentType;)Ljava/lang/Object;"
      )
   )
   private Object sixtyseven$armorTrim(
      Object var1, @Local(argsOnly = true) ItemStack var2, @Local(argsOnly = true) Object var3
   ) {
      ArmorTrimHiderModule var4 = ArmorTrimHiderModule.m$25();
      if (var4 != null && var4.isEnabled() && (var1 == null || var1 instanceof ArmorTrim)) {
         if (!var4.ownArmor.on() && var3 instanceof PlayerEntityRenderState var5) {
            MinecraftClient var6 = MinecraftClient.getInstance();
            if (var6.player != null && var5.id == var6.player.getId()) {
               return var1;
            }
         }

         return var4.m$3j(var2, (ArmorTrim)var1);
      } else {
         return var1;
      }
   }
}
