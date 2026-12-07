package com.sixtyseven.loader.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.sixtyseven.loader.runtime.FakeLootDropFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {
   @Shadow
   protected Slot focusedSlot;

   @ModifyExpressionValue(
      method = "drawMouseoverTooltip",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/screen/slot/Slot;getStack()Lnet/minecraft/item/ItemStack;")
   )
   private ItemStack sixsevenclient$tooltip(ItemStack var1) {
      return FakeLootDropFeature.m$1k(var1);
   }

   @Inject(method = "drawMouseoverTooltip", at = @At("HEAD"), cancellable = true)
   private void h0(DrawContext var1, int var2, int var3, CallbackInfo var4) {
      FakeLootDropFeature var5 = FakeLootDropFeature.m$25();
      if (var5 != null && var5.isEnabled()) {
         ItemStack var6 = var5.preview.m$7(this.focusedSlot);
         if (!var6.isEmpty()) {
            MinecraftClient var7 = MinecraftClient.getInstance();
            var1.drawTooltip(
               var7.textRenderer,
               Screen.getTooltipFromItem(var7, var6),
               var6.getTooltipData(),
               var2,
               var3,
               var6.get(DataComponentTypes.TOOLTIP_STYLE)
            );
            var4.cancel();
         }
      }
   }

   @Inject(method = "drawSlot", at = @At("HEAD"), cancellable = true)
   private void h1(DrawContext var1, Slot var2, int var3, int var4, CallbackInfo var5) {
      FakeLootDropFeature var6 = FakeLootDropFeature.m$25();
      if (var6 != null && var6.isEnabled()) {
         ItemStack var7 = var6.preview.m$8(var2);
         if (!var7.isEmpty()) {
            var1.drawItem(var7, var2.x, var2.y);
            var5.cancel();
         }
      }
   }

   @Inject(
      method = "onMouseClick(Lnet/minecraft/screen/slot/Slot;IILnet/minecraft/screen/slot/SlotActionType;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void h2(Slot var1, int var2, int var3, SlotActionType var4, CallbackInfo var5) {
      FakeLootDropFeature var6 = FakeLootDropFeature.m$25();
      if (var6 != null && var6.isEnabled() && var6.preview.m$2(var1, var4)) {
         var5.cancel();
      }
   }
}
