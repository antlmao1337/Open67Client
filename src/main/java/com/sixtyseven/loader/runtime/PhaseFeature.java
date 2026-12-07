package com.sixtyseven.loader.runtime;

import com.mojang.brigadier.tree.RootCommandNode;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.PhaseContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper6;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

final class PhaseFeature extends Keybind {
   private final SettingHelper6 h = this.key("Pass through", InputUtil.UNKNOWN_KEY);
   private final SettingHelper4 n = this.number("Max passage", 4.0, 2.0, 8.0, 1.0, " blocks");

   PhaseFeature() {
      super(
         "Phase",
         ModuleCategory.ANTI_CHEAT_OFF,
         "Use the passage key to cross an aimed wall in any game mode. Remote servers must grant the teleport command."
      );
   }

   @Override
   public void m$46(Key var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (this.h.get().equals(var1)
         && var3.currentScreen == null
         && var3.player != null
         && SixtySevenClientMod.effect(ModuleKey.PHASE) instanceof PhaseContract var4) {
         IntegratedServer var13 = var3.getServer();
         UUID var6 = var3.player.getUuid();
         int var7 = var4.steps(this.n.m$p());
         if (var13 != null) {
            var13.execute(() -> {
               ServerPlayerEntity var3x = var13.getPlayerManager().getPlayer(var6);
               if (var3x != null && !var3x.hasVehicle()) {
                  Vec3d var4x = k(var3x, var7);
                  if (var4x != null) {
                     var3x.requestTeleport(var4x.x, var4x.y, var4x.z);
                  }
               }
            });
         } else {
            ClientPlayNetworkHandler var8 = var3.getNetworkHandler();
            if (var8 != null) {
               RootCommandNode var9 = var8.getCommandDispatcher().getRoot();
               String var10 = null;

               for (String var12 : List.of("minecraft:teleport", "teleport", "minecraft:tp", "tp")) {
                  if (var9.getChild(var12) != null) {
                     var10 = var12;
                     break;
                  }
               }

               if (var10 == null) {
                  var3.player.sendMessage(Text.literal("Phase requires the server teleport command."), true);
               } else {
                  Vec3d var14 = k(var3.player, var7);
                  if (var14 != null) {
                     var8.sendChatCommand(var10 + " " + var14.x + " " + var14.y + " " + var14.z);
                  }
               }
            }
         }
      }
   }

   private static Vec3d k(PlayerEntity var0, int var1) {
      if (var0.hasVehicle()) {
         return null;
      } else {
         World var3 = var0.getEntityWorld();
         Direction var4 = var0.getHorizontalFacing();
         BlockHitResult var5 = var3.raycast(
            new RaycastContext(
               var0.getEyePos(),
               var0.getEyePos().add(var0.getRotationVector().multiply(2.0)),
               ShapeType.COLLIDER,
               FluidHandling.NONE,
               var0
            )
         );
         if (var5.getType() == Type.BLOCK && var5.getSide() == var4.getOpposite()) {
            Box var6 = var0.getBoundingBox();

            for (int var7 = 1; var7 <= var1; var7++) {
               int var8 = var4.getOffsetX() * var7;
               int var9 = var4.getOffsetZ() * var7;
               Vec3d var10 = var0.getEntityPos().add(var8, 0.0, var9);
               if (!var3.isChunkLoaded(BlockPos.ofFloored(var10))
                  || !var3.getWorldBorder().contains(BlockPos.ofFloored(var10))) {
                  return null;
               }

               if (var3.isSpaceEmpty(var0, var6.offset(var8, 0.0, var9))
                  && var7 > var0.getEyePos().distanceTo(var5.getPos())) {
                  return var10;
               }
            }

            return null;
         } else {
            return null;
         }
      }
   }
}
