package com.sixtyseven.util;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.render.RenderHelper2;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public final class UtilHelper {
   private static final Map<UtilHelper.DataLA, Supplier<SkinTextures>> k = new HashMap<>();

   private UtilHelper() {
   }

   public static SkinTextures skin(GameProfile var0) {
      Property var2 = MinecraftClient.getInstance().getApiServices().sessionService().getPackedTextures(var0);
      UtilHelper.DataLA var3 = new UtilHelper.DataLA(var0.id(), var2 == null ? null : var2.value());
      return k.computeIfAbsent(
            var3, var1 -> MinecraftClient.getInstance().getSkinProvider().supplySkinTextures(var0, false)
         )
         .get();
   }

   public static Identifier m$1(GameProfile var0) {
      return skin(var0).body().texturePath();
   }

   public static void m$0(RenderHelper2 var0, GameProfile var1, float var2, float var3, float var4, float var5) {
      TextureSetup var8 = var0.m$18(m$1(var1), false);
      float var9 = 0.015625F;
      var0.m$p(var2, var3, var4, var4, var5, -14211287);
      var0.image(var8, var2, var3, var4, var4, var5, 8.0F * var9, 8.0F * var9, 16.0F * var9, 16.0F * var9, -1);
      var0.image(var8, var2, var3, var4, var4, var5, 40.0F * var9, 8.0F * var9, 48.0F * var9, 16.0F * var9, -1);
      var0.m$12(var2, var3, var4, var4, var5, 1.0F, 452984831);
      boolean var6 = false;
      if (var6) {
         int var7 = 0;
         Keybind.r = ++var7;
      }
   }

   private record DataLA(UUID id, @Nullable String textures) {
   }
}
