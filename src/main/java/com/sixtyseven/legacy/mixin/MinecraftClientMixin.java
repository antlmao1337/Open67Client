package com.sixtyseven.legacy.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MinecraftClient.class)
public interface MinecraftClientMixin {
   @Accessor("itemUseCooldown")
   int sixsevenclient$getRightClickDelay();

   @Accessor("itemUseCooldown")
   void sixsevenclient$setRightClickDelay(int var1);

   @Invoker("doAttack")
   boolean sixsevenclient$startAttack();

   @Invoker("doItemUse")
   void sixsevenclient$startUseItem();
}
