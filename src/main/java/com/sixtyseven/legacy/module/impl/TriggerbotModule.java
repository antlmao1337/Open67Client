package com.sixtyseven.legacy.module.impl;

import com.sixtyseven.legacy.mixin.MinecraftClientMixin;
import com.sixtyseven.legacy.module.Keybind;
import com.sixtyseven.legacy.module.LegacyCategory;
import com.sixtyseven.legacy.setting.SettingHelper3;
import com.sixtyseven.legacy.setting.SettingHelper7;
import com.sixtyseven.legacy.setting.SettingHelper8;
import com.sixtyseven.social.Singleplayer;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.hit.EntityHitResult;

public class TriggerbotModule extends Keybind {
   public final SettingHelper7 timing = this.m$5(
      new SettingHelper7(
         "Timing",
         "Cooldown attacks when charged; CPS sets speed; Delay uses tick intervals.",
         "Cooldown",
         "Cooldown",
         "CPS",
         "Delay"
      )
   );
   public final SettingHelper3 minCps = this.m$5(
      new SettingHelper3(
         "Min CPS",
         "Minimum attack rate. Actual speed is limited by ticks and enabled checks.",
         8.0,
         1.0,
         20.0,
         1.0,
         " CPS"
      )
   );
   public final SettingHelper3 maxCps = this.m$5(
      new SettingHelper3(
         "Max CPS",
         "Maximum attack rate; 20 allows one attack per tick at normal tick speed.",
         12.0,
         1.0,
         20.0,
         1.0,
         " CPS"
      )
   );
   public final SettingHelper3 minDelay = this.m$5(
      new SettingHelper3(
         "Min Delay",
         "Minimum ticks between attacks in Delay mode. Zero attacks each tick.",
         9.0,
         0.0,
         20.0,
         1.0,
         " ticks"
      )
   );
   public final SettingHelper3 maxDelay = this.m$5(
      new SettingHelper3("Max Delay", "Maximum ticks between attacks in Delay mode.", 11.0, 0.0, 20.0, 1.0, " ticks")
   );
   public final SettingHelper8 respectCooldown = this.m$5(
      new SettingHelper8(
         "Respect Cooldown", "Also wait for weapon charge in CPS and Delay modes. Off allows weaker rapid hits.", true
      )
   );
   public final SettingHelper3 cooldown = this.m$5(
      new SettingHelper3("Min Cooldown", "Required weapon charge before attacking.", 100.0, 0.0, 100.0, 1.0, "%")
   );
   public final SettingHelper3 reactionDelay = this.m$5(
      new SettingHelper3(
         "Reaction Delay",
         "Ticks to keep aiming at a new target before attacking. Zero reacts immediately.",
         0.0,
         0.0,
         20.0,
         1.0,
         " ticks"
      )
   );
   public final SettingHelper3 range = this.m$5(
      new SettingHelper3(
         "Range", "Maximum crosshair hit distance, also limited by vanilla reach.", 3.0, 1.0, 3.0, 0.1, " blocks"
      )
   );
   public final SettingHelper8 players = this.m$5(new SettingHelper8("Players", "Attack players.", true));
   public final SettingHelper8 hostileMobs = this.m$5(
      new SettingHelper8("Hostile Mobs", "Attack monster-category mobs.", true)
   );
   public final SettingHelper8 passiveMobs = this.m$5(
      new SettingHelper8("Passive Mobs", "Attack other mobs, including animals and villagers.", false)
   );
   public final SettingHelper8 ignoreInvisible = this.m$5(
      new SettingHelper8("Ignore Invisible", "Skip invisible targets.", true)
   );
   public final SettingHelper8 ignoreTeammates = this.m$5(
      new SettingHelper8("Ignore Teammates", "Skip scoreboard teammates and allied entities.", true)
   );
   public final SettingHelper8 onlyItem = this.m$5(
      new SettingHelper8("Only Item", "Require the selected type of item in your main hand.", false)
   );
   public final SettingHelper7 itemFilter = this.m$5(
      new SettingHelper7(
         "Item Filter",
         "Allowed main-hand item when Only Item is enabled.",
         "Sword",
         "Sword",
         "Axe",
         "Hand",
         "Sword or Axe"
      )
   );
   public final SettingHelper8 onlyCrit = this.m$5(
      new SettingHelper8(
         "Only Crit",
         "Wait for a charged, natural falling critical. Sprinting and grounded attacks are skipped.",
         false
      )
   );
   public final SettingHelper8 checkShield = this.m$5(
      new SettingHelper8("Check Shield", "Skip targets actively blocking with a shield.", false)
   );
   public final SettingHelper8 requireAttack;
   private ClientPlayerEntity m;
   private LivingEntity x;
   private int u;
   private int D;
   private double E;

   public TriggerbotModule() {
      super("Triggerbot", "Automatically attacks valid targets under your crosshair", LegacyCategory.COMBAT);
      boolean var1 = false;
      this.requireAttack = this.m$5(
         new SettingHelper8("Require Attack Key", "Only trigger while your attack key is held.", false)
      );
      this.u = Integer.MIN_VALUE;
      this.minCps.m$1i(() -> this.timing.is("CPS"));
      this.maxCps.m$1i(() -> this.timing.is("CPS"));
      this.minDelay.m$1i(() -> this.timing.is("Delay"));
      this.maxDelay.m$1i(() -> this.timing.is("Delay"));
      this.respectCooldown.m$1i(() -> !this.timing.is("Cooldown"));
      this.cooldown.m$1i(() -> this.timing.is("Cooldown") || this.respectCooldown.get());
      this.itemFilter.m$1i(this.onlyItem::get);
      if (var1) {
         int var2 = 0;
         com.sixtyseven.module.Keybind.r = ++var2;
      }
   }

   @Override
   protected void m$42() {
      this.k();
   }

   @Override
   protected void m$41() {
      this.k();
   }

   private void k() {
      this.m = null;
      this.u = Integer.MIN_VALUE;
      this.x = null;
      this.D = 0;
      this.E = 0.0;
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.isEnabled() && var2.player != null && var2.world != null && var2.interactionManager != null) {
         if (this.m != var2.player || this.u != var2.player.age && this.u != var2.player.age - 1) {
            this.k();
         }

         if (this.u != var2.player.age) {
            this.m = var2.player;
            this.u = var2.player.age;
            this.E = Math.max(-1.0, this.E - 1.0);
            if (!this.k(var2)) {
               this.X();
            } else {
               var2.gameRenderer.updateCrosshairTarget(1.0F);
               if (var2.crosshairTarget instanceof EntityHitResult var3
                  && var3.getEntity() instanceof LivingEntity var4
                  && this.k(var2, var3, var4)) {
                  label39: {
                     if (this.x != var4) {
                        this.x = var4;
                        this.D = 0;
                        this.E = Math.max(0.0, this.E);
                        if (true) {
                           break label39;
                        }
                     }

                     this.D++;
                  }

                  if (this.D < this.reactionDelay.m$g() || !this.k(var2.player, var4)) {
                     this.E = Math.max(0.0, this.E);
                  } else if (!(this.E > 1.0E-6)) {
                     ((MinecraftClientMixin)var2).sixsevenclient$startAttack();
                     this.E = this.E + this.k_double();
                  }
               } else {
                  this.X();
               }
            }
         }
      } else {
         this.k();
      }
   }

   private void X() {
      this.x = null;
      this.D = 0;
      this.E = Math.max(0.0, this.E);
   }

   private boolean k(MinecraftClient var1) {
      ClientPlayerEntity var2 = var1.player;
      return var1.currentScreen == null
         && var1.getOverlay() == null
         && !var1.isPaused()
         && var1.getCameraEntity() == var2
         && (FreecamModule.m$25() == null || !FreecamModule.m$25().m$32())
         && var2.isAlive()
         && !var2.isSpectator()
         && !var1.interactionManager.isFlyingLocked()
         && !var2.isSleeping()
         && !var2.isUsingItem()
         && !var2.isRiding()
         && !var1.interactionManager.isBreakingBlock()
         && var1.attackCooldown <= 0
         && (!this.requireAttack.get() || var1.options.attackKey.isPressed())
         && this.k(var2);
   }

   private boolean k(ClientPlayerEntity var1) {
      if (!this.onlyItem.get()) {
         return true;
      } else {
         ItemStack var3 = var1.getMainHandStack();
         String var4 = this.itemFilter.get();

         return switch (var4) {
            case "Sword" -> var3.isIn(ItemTags.SWORDS);
            case "Axe" -> var3.isIn(ItemTags.AXES);
            case "Hand" -> var3.isEmpty();
            case "Sword or Axe" -> var3.isIn(ItemTags.SWORDS) || var3.isIn(ItemTags.AXES);
            default -> false;
         };
      }
   }

   private boolean k(MinecraftClient var1, EntityHitResult var2, LivingEntity var3) {
      if (Singleplayer.m$4(var3)) {
         return false;
      } else if (var3 == var1.player
         || !var3.isAlive()
         || var3.isRemoved()
         || !var3.isAttackable()
         || var3.isSpectator()
         || var3 instanceof ArmorStandEntity
         || var3.getEntityWorld() != var1.world) {
         return false;
      } else if (this.ignoreInvisible.get() && var3.isInvisible()) {
         return false;
      } else if (this.ignoreTeammates.get() && var1.player.isTeammate(var3)) {
         return false;
      } else {
         boolean var4 = var3 instanceof PlayerEntity
            ? this.players.get()
            : var3 instanceof MobEntity
               && var3.getType().getSpawnGroup() == SpawnGroup.MONSTER
                  ? this.hostileMobs.get()
                  : this.passiveMobs.get();
         double var5 = this.m$56(this.range.get(), var1.player.getEntityInteractionRange());
         return var4
            && var1.player.getEyePos().squaredDistanceTo(var2.getPos()) <= var5 * var5
            && var1.player.canSee(var3);
      }
   }

   protected double m$56(double var1, double var3) {
      return Math.min(var1, var3);
   }

   private boolean k(ClientPlayerEntity var1, LivingEntity var2) {
      float var3 = var1.getAttackCooldownProgress(0.0F);
      if ((this.timing.is("Cooldown") || this.respectCooldown.get()) && var3 < this.cooldown.get() / 100.0) {
         return false;
      } else {
         return this.checkShield.get() && var2.isBlocking()
            ? false
            : !this.onlyCrit.get()
               || var3 > 0.9F
                  && var1.fallDistance > 0.0
                  && !var1.isOnGround()
                  && !var1.isClimbing()
                  && !var1.isTouchingWater()
                  && !var1.hasBlindnessEffect()
                  && !var1.hasVehicle()
                  && !var1.isSprinting();
      }
   }

   private double k_double() {
      if (this.timing.is("CPS")) {
         double var5 = Math.min(this.minCps.get(), this.maxCps.get());
         double var3 = Math.max(this.minCps.get(), this.maxCps.get());
         return 20.0 / (var5 == var3 ? var5 : ThreadLocalRandom.current().nextDouble(var5, var3));
      } else if (this.timing.is("Delay")) {
         int var1 = Math.min(this.minDelay.m$g(), this.maxDelay.m$g());
         int var2 = Math.max(this.minDelay.m$g(), this.maxDelay.m$g());
         return Math.max(1, ThreadLocalRandom.current().nextInt(var1, var2 + 1));
      } else {
         return 1.0;
      }
   }
}
