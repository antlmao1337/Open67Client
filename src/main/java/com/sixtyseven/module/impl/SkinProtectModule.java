package com.sixtyseven.module.impl;

import com.mojang.authlib.GameProfile;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.loader.contracts.SkinProtectContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.util.UtilHelper;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;

public abstract class SkinProtectModule extends Keybind {
   private static SkinProtectModule F;
   public final SettingHelper5 ign;
   public final SettingHelper8 applyTo;
   public final SettingHelper7 hideCapes;
   private volatile @Nullable GameProfile h;
   private volatile String K = "";
   private volatile boolean n;

   protected abstract SkinProtectContract m$1s();

   protected SkinProtectModule() {
      super("Skin Protect", ModuleCategory.PLAYER, "Replaces skins so clips can't give away whose skin it is.");
      this.ign = this.add(new SettingHelper5("Skin username", "67skibidi", "Type a username", 16))
         .m$5("Username whose skin is shown instead");
      this.applyTo = this.m$3p("Apply to", "Everyone", "Everyone", "Others", "Self").m$5("Whose skin gets replaced");
      this.hideCapes = this.m$o("Hide capes", true).m$5("Capes give people away too: drop them on replaced players");
      F = this;
   }

   public static SkinProtectModule m$25() {
      return F;
   }

   @Override
   protected void m$42() {
      if (this.h == null) {
         this.K = "";
      }

      this.k();
   }

   @Override
   public void m$4f() {
      this.k();
   }

   public SkinTextures m$62(UUID var1, SkinTextures var2) {
      GameProfile var3 = this.h;
      if (this.isEnabled() && this.k(var1)) {
         SkinTextures var4 = var3 != null ? UtilHelper.skin(var3) : var2;
         return this.hideCapes.on() && var4.cape() != null
            ? new SkinTextures(var4.body(), null, null, var4.model(), var4.secure())
            : var4;
      } else {
         return var2;
      }
   }

   private boolean k(@Nullable UUID var1) {
      if (var1 == null) {
         return false;
      } else {
         MinecraftClient var2 = MinecraftClient.getInstance();
         UUID var3 = var2.player == null ? var2.getSession().getUuidOrNull() : var2.player.getUuid();
         boolean var4 = var3 != null && var3.equals(var1);
         SkinProtectContract var5 = this.m$1s();
         return var5 != null && var5.applies(this.applyTo.get(), var4);
      }
   }

   private void k() {
      String var1 = this.ign.get().trim();
      if (!var1.isEmpty() && !this.n && !var1.equalsIgnoreCase(this.K)) {
         this.n = true;
         this.K = var1;
         MinecraftClient var2 = MinecraftClient.getInstance();
         CompletableFuture.<GameProfile>supplyAsync(() -> {
            try {
               Optional var2x = var2.getApiServices().profileResolver().getProfileByName(var1);
               return (GameProfile)var2x.orElse(null);
            } catch (RuntimeException var3) {
               SixtysevenHelper.LOG.warn("Skin Protect could not look up {}: {}", var1, var3.toString());
               return null;
            }
         }, Util.getDownloadWorkerExecutor()).whenComplete((var3, var4) -> var2.execute(() -> {
            this.n = false;
            if (var3 == null) {
               SixtysevenHelper.LOG.warn("Skin Protect: no skin found for {}", var1);
            } else {
               if (var1.toLowerCase(Locale.ROOT).equals(this.ign.get().trim().toLowerCase(Locale.ROOT))) {
                  this.h = var3;
               }
            }
         }));
      }
   }
}
