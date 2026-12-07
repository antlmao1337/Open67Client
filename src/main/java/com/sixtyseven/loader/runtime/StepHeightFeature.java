package com.sixtyseven.loader.runtime;

import com.mojang.authlib.GameProfile;
import com.sixtyseven.legacy.mixin.LivingEntityMixin;
import com.sixtyseven.legacy.mixin.MinecraftClientMixin;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.StepContract;
import com.sixtyseven.loader.mixin.ClientPlayerInteractionManagerMixin;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper8;
import java.util.UUID;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.attribute.EntityAttributeModifier.Operation;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.consume.UseAction;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.PlayerInput;

final class StepHeightFeature extends Keybind {
   private volatile StepHeightFeature.ServerData u;
   private int F;
   private final ModuleKey n;
   private final SettingHelper4 x;
   private final SettingHelper8 h;
   private final RegistryEntry<EntityAttribute> D;
   private final Identifier K;

   StepHeightFeature(ModuleKey var1) {
      super(
         var1.label,
         var1 == ModuleKey.FAST_USE ? ModuleCategory.UTILITY : ModuleCategory.ANTI_CHEAT_OFF,
         var1 == ModuleKey.FAST_USE
            ? "Adjust the local Use key repeat interval. Item cooldowns and consumption follow server rules."
            : var1.label + " applies to you in your own world and on multiplayer servers."
      );
      this.n = var1;

      this.x = switch (var1) {
         case STEP -> this.number("Step Height", 1.0, 0.5, 4.0, 0.5, " blocks");
         case SPEED_MINE -> this.number("Progress Bonus", 0.1, 0.01, 0.5, 0.01, "/tick");
         case NO_FALL -> this.number("Fall Threshold", 2.5, 0.5, 10.0, 0.5, " blocks");
         case FAST_EAT -> this.number("Finish At", 1.0, 1.0, 8.0, 1.0, " ticks");
         case FAST_USE -> this.number("Cooldown", 0.0, 0.0, 4.0, 1.0, " ticks");
         default -> null;
      };
      this.h = var1 == ModuleKey.FAST_USE ? this.m$3p("Items", "All", "All", "Pearls", "XP Bottles") : null;
      this.K = Identifier.of("sixtyseven", var1.id);

      this.D = switch (var1) {
         case STEP -> EntityAttributes.STEP_HEIGHT;
         case SPEED_MINE, INSTANT_BREAK -> EntityAttributes.BLOCK_BREAK_SPEED;
         default -> null;
      };
      if (this.D != null || var1 == ModuleKey.FAST_EAT) {
         ServerTickEvents.END_SERVER_TICK.register(var1x -> {
            if (var1x instanceof IntegratedServer var3) {
               GameProfile var4 = var3.getHostProfile();
               if (var4 != null) {
                  ServerPlayerEntity var5 = var3.getPlayerManager().getPlayer(var4.id());
                  if (var5 != null) {
                     StepHeightFeature.ServerData var6 = this.u;
                     boolean var7 = var6 != null && var6.server == var3 && var6.player.equals(var5.getUuid());
                     if (this.D != null) {
                        EntityAttributeInstance var8 = var5.getAttributeInstance(this.D);
                        if (var8 == null) {
                           return;
                        }

                        EntityAttributeModifier var9 = var8.getModifier(this.K);
                        double var10 = var7 ? var6.rule.apply(var8.getBaseValue(), var6.setting) : 0.0;
                        if (var9 != null && var9.value() == var10) {
                           return;
                        }

                        if (var9 != null) {
                           var8.removeModifier(this.K);
                        }

                        if (var10 != 0.0) {
                           var8.addTemporaryModifier(new EntityAttributeModifier(this.K, var10, Operation.ADD_VALUE));
                        }
                     } else if (var7) {
                        k(var5, var6.rule, var6.setting);
                     }
                  }
               }
            }
         });
      }

      if (var1 == ModuleKey.NO_FALL) {
         ServerLivingEntityEvents.ALLOW_DAMAGE
            .register(
               (var1x, var2, var3) -> {
                  StepHeightFeature.ServerData var4 = this.u;
                  return var4 == null
                     || var1x.getEntityWorld().getServer() != var4.server
                     || !var1x.getUuid().equals(var4.player)
                     || !var2.isIn(DamageTypeTags.IS_FALL)
                     || var4.rule.apply(var1x.fallDistance, var4.setting) == 0.0;
               }
            );
      }
   }

   @Override
   protected void m$41() {
      this.u = null;
      this.F = 0;
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      IntegratedServer var3 = var2.getServer();
      if (var2.player != null && var2.world != null && SixtySevenClientMod.effect(this.n) instanceof StepContract var4) {
         double var8 = this.x == null ? 0.0 : this.x.m$p();
         if (this.D == null && this.n != ModuleKey.NO_FALL && this.n != ModuleKey.FAST_EAT) {
            if (var2.currentScreen == null) {
               if (this.h != null && !this.h.is("All")) {
                  Item var9 = this.h.is("Pearls") ? Items.ENDER_PEARL : Items.EXPERIENCE_BOTTLE;
                  if (!var2.player.getMainHandStack().isOf(var9) && !var2.player.getOffHandStack().isOf(var9)) {
                     return;
                  }
               }

               MinecraftClientMixin var10 = (MinecraftClientMixin)var2;
               var10.sixsevenclient$setRightClickDelay((int)var4.apply(var10.sixsevenclient$getRightClickDelay(), var8));
            }
         } else {
            if (var3 == null) {
               this.u = null;
               this.k(var2, var4, var8);
               return;
            }

            StepHeightFeature.ServerData var7 = this.u;
            if (var7 == null
               || var7.server != var3
               || !var7.player.equals(var2.player.getUuid())
               || var7.rule != var4
               || var7.setting != var8) {
               this.u = new StepHeightFeature.ServerData(var3, var2.player.getUuid(), var4, var8);
            }

            if (this.n == ModuleKey.FAST_EAT) {
               k(var2.player, var4, var8);
            }
         }
      } else {
         this.u = null;
      }
   }

   private void k(MinecraftClient var1, StepContract var2, double var3) {
      ClientPlayerEntity var6 = var1.player;
      if (!var6.isSpectator()) {
         switch (this.n) {
            case SPEED_MINE:
            case INSTANT_BREAK:
               if (var1.interactionManager == null
                  || !var1.interactionManager.isBreakingBlock()
                  || var1.currentScreen != null) {
                  return;
               }

               ClientPlayerInteractionManagerMixin var9 = (ClientPlayerInteractionManagerMixin)var1.interactionManager;
               float var10 = var9.sixtyseven$getProgress();
               if (var10 > 0.0F) {
                  var9.sixtyseven$setProgress(
                     this.n == ModuleKey.INSTANT_BREAK
                        ? 1.0F
                        : Math.min(1.0F, var10 + (float)(var2.apply(0.0, var3) / 20.0))
                  );
               }
               break;
            case NO_FALL:
               if (var6.getAbilities().creativeMode
                  || var6.isGliding()
                  || !(var6.getVelocity().y < 0.0)
                  || var2.apply(var6.fallDistance, var3) == 0.0) {
                  break;
               }

               var6.networkHandler.sendPacket(new OnGroundOnly(true, var6.horizontalCollision));
               var6.fallDistance = 0.0;
               break;
            case STEP:
               if (this.F > 0) {
                  this.F--;
               }

               PlayerInput var7 = var6.input.playerInput;
               boolean var8 = var7.forward() != var7.backward() || var7.left() != var7.right();
               if (var1.currentScreen == null && this.F == 0 && var8 && var6.isOnGround() && var6.horizontalCollision) {
                  var6.setPosition(var6.getX(), var6.getY() + var3, var6.getZ());
                  var6.setOnGround(false);
                  this.F = 4;
               }
               break;
            case FAST_EAT:
               k(var6, var2, var3);
            case FAST_USE:
         }
      }
   }

   private static void k(LivingEntity var0, StepContract var1, double var2) {
      if (var0.isUsingItem()) {
         UseAction var4 = var0.getActiveItem().getUseAction();
         if (var4 == UseAction.EAT || var4 == UseAction.DRINK) {
            ((LivingEntityMixin)var0)
               .sixsevenclient$setUseItemRemaining((int)var1.apply(var0.getItemUseTimeLeft(), var2));
         }
      }
   }

   private record ServerData(IntegratedServer server, UUID player, StepContract rule, double setting) {
   }
}
