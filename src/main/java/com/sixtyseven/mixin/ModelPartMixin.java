package com.sixtyseven.mixin;

import java.util.List;
import java.util.Map;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPart.Cuboid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ModelPart.class)
public interface ModelPartMixin {
   @Accessor("cuboids")
   List<Cuboid> sixtyseven$emoteCubes();

   @Accessor("children")
   Map<String, ModelPart> sixtyseven$emoteChildren();

   @Mutable
   @Accessor("children")
   void sixtyseven$emoteChildren(Map<String, ModelPart> var1);
}
