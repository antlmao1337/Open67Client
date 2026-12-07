package com.sixtyseven.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.sixtyseven.module.impl.CustomGlintModule;
import com.sixtyseven.render.shader.glint.GlintHelper;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.equipment.EquipmentRenderer;
import net.minecraft.client.render.entity.equipment.EquipmentModel.LayerType;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(EquipmentRenderer.class)
public abstract class EquipmentRendererMixin {
   @WrapMethod(
      method = "render(Lnet/minecraft/client/render/entity/equipment/EquipmentModel$LayerType;Lnet/minecraft/registry/RegistryKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/util/Identifier;II)V"
   )
   private <S> void sixtyseven$equipment(
      LayerType var1,
      RegistryKey<EquipmentAsset> var2,
      Model<? super S> var3,
      S var4,
      ItemStack var5,
      MatrixStack var6,
      OrderedRenderCommandQueue var7,
      int var8,
      Identifier var9,
      int var10,
      int var11,
      Operation<Void> var12
   ) {
      CustomGlintModule var13 = CustomGlintModule.m$25();
      boolean var14 = GlintHelper.m$0(var13 != null && var13.m$8(var5.hasGlint()));

      try {
         var12.call(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
      } finally {
         GlintHelper.m$0(var14);
      }
   }
}
