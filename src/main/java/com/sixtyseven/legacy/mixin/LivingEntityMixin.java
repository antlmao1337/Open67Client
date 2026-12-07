package com.sixtyseven.legacy.mixin;

import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LivingEntity.class)
public interface LivingEntityMixin {
   @Accessor("itemUseTimeLeft")
   void sixsevenclient$setUseItemRemaining(int var1);
}
