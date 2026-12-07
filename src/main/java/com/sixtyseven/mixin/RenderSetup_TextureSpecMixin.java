package com.sixtyseven.mixin;

import java.util.function.Supplier;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(targets = "net/minecraft/client/render/RenderSetup$TextureSpec")
public interface RenderSetup_TextureSpecMixin {
   @Accessor("location")
   Identifier sixtyseven$location();

   @Accessor("sampler")
   Supplier<GpuSampler> sixtyseven$sampler();
}
