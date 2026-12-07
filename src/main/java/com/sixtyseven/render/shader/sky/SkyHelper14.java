package com.sixtyseven.render.shader.sky;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.MinecraftClient;

final class SkyHelper14 {
   private static GpuTexture X;
   private static GpuTextureView b;
   private static boolean k;

   private SkyHelper14() {
   }

   static GpuTextureView m$0() {
      if (!k) {
         ClientLifecycleEvents.CLIENT_STOPPING.register(var0x -> k());
         k = true;
      }

      GpuTextureView var0 = RenderSystem.outputColorTextureOverride;
      if (var0 == null) {
         var0 = MinecraftClient.getInstance().getFramebuffer().getColorAttachmentView();
      }

      int var1 = var0.getWidth(0);
      int var2 = var0.getHeight(0);
      if (X == null || X.getWidth(0) != var1 || X.getHeight(0) != var2) {
         k();
         X = RenderSystem.getDevice()
            .createTexture("67 rocket object depth", 8, TextureFormat.DEPTH32, var1, var2, 1, 1);
         b = RenderSystem.getDevice().createTextureView(X);
      }

      RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(X, 1.0);
      GpuTextureView var3 = RenderSystem.outputDepthTextureOverride;
      RenderSystem.outputDepthTextureOverride = b;
      return var3;
   }

   private static void k() {
      if (b != null) {
         b.close();
      }

      if (X != null) {
         X.close();
      }

      b = null;
      X = null;
   }
}
