package com.sixtyseven.mixin;

import com.mojang.authlib.minecraft.UserApiService;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.SocialInteractionsManager;
import net.minecraft.client.session.ProfileKeys;
import net.minecraft.client.session.Session;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MinecraftClient.class)
public interface MinecraftClientMixin {
   @Mutable
   @Accessor("session")
   void sixtyseven$setUser(Session var1);

   @Mutable
   @Accessor("userApiService")
   void sixtyseven$setUserApiService(UserApiService var1);

   @Mutable
   @Accessor("profileKeys")
   void sixtyseven$setProfileKeyPairManager(ProfileKeys var1);

   @Mutable
   @Accessor("socialInteractionsManager")
   void sixtyseven$setPlayerSocialManager(SocialInteractionsManager var1);
}
