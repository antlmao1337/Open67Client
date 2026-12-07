package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.BlockEntityEspContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.render.shader.ShaderHelper2;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;

final class SpawnerProtectFeature extends Keybind {
   private final SettingHelper4 F = this.number("Trigger Range", 64.0, 4.0, 128.0, 1.0, " blocks");
   private final SettingHelper5 h = this.text("Whitelist", "", "Comma-separated player names");
   private final Set<UUID> D = new HashSet<>();
   private BlockPos K;
   private ClientWorld n;

   SpawnerProtectFeature() {
      super(
         "SpawnerProtect",
         ModuleCategory.UTILITY,
         "Watch a selected spawner and warn when a visible player approaches."
      );
      this.m$2("Guard spawner", "Select aimed spawner", false, this::X);
      ShaderHelper2.m$0(this::k);
   }

   private void X() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.isEnabled() && var2.world != null && var2.player != null) {
         if (var2.crosshairTarget instanceof BlockHitResult var3
            && var3.getType() == Type.BLOCK
            && var2.world.getBlockState(var3.getBlockPos()).isOf(Blocks.SPAWNER)) {
            this.n = var2.world;
            this.K = var3.getBlockPos().toImmutable();
            this.D.clear();
            var2.player.sendMessage(Text.literal("Watching spawner at " + this.K.toShortString()), true);
            if (true) {
               return;
            }
         }

         var2.player.sendMessage(Text.literal("Aim at a spawner to guard it."), true);
      }
   }

   private void k() {
      this.K = null;
      this.n = null;
      this.D.clear();
   }

   @Override
   protected void m$41() {
      this.k();
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.K != null
         && var2.world == this.n
         && var2.player != null
         && var2.player.age % 10 == 0
         && SixtySevenClientMod.effect(ModuleKey.SPAWNER_PROTECT) instanceof BlockEntityEspContract var3) {
         if (this.n.isChunkLoaded(this.K)) {
            if (!this.n.getBlockState(this.K).isOf(Blocks.SPAWNER)) {
               this.k();
            } else {
               HashSet var8 = new HashSet();

               for (AbstractClientPlayerEntity var6 : this.n.getPlayers()) {
                  if (var6 != var2.player
                     && !var6.isInvisibleTo(var2.player)
                     && var2.player.canSee(var6)
                     && var3.includes(this.K.getSquaredDistance(var6.getEntityPos()), this.F.m$p())) {
                     String var7 = var6.getGameProfile().name();
                     if (!Arrays.stream(this.h.get().split(",")).anyMatch(var1 -> var1.trim().equalsIgnoreCase(var7))) {
                        var8.add(var6.getUuid());
                        if (!this.D.contains(var6.getUuid())) {
                           var2.player.sendMessage(Text.literal(var7 + " is near the guarded spawner."), false);
                        }
                     }
                  }
               }

               this.D.clear();
               this.D.addAll(var8);
            }
         }
      }
   }
}
