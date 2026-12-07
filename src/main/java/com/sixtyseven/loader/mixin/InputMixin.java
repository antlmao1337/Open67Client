package com.sixtyseven.loader.mixin;

import net.minecraft.client.input.Input;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Input.class)
public interface InputMixin {
   @Accessor("playerInput")
   void sixsevenclient$setKeyPresses(PlayerInput var1);

   @Accessor("movementVector")
   void sixsevenclient$setMoveVector(Vec2f var1);
}
