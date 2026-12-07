package com.sixtyseven.mixin;

import java.util.Map;
import net.minecraft.client.render.LayeringTransform;
import net.minecraft.client.render.OutputTarget;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.RenderSetup.OutlineMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(RenderSetup.class)
public interface RenderSetupMixin {
   @Accessor("textures")
   Map<String, ?> sixtyseven$textures();

   @Accessor("useLightmap")
   boolean sixtyseven$lightmap();

   @Accessor("useOverlay")
   boolean sixtyseven$overlay();

   @Accessor("layeringTransform")
   LayeringTransform sixtyseven$layering();

   @Accessor("outputTarget")
   OutputTarget sixtyseven$output();

   @Accessor("outlineMode")
   OutlineMode sixtyseven$outline();
}
