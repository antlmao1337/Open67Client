package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.AirJumpContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec3d;

final class JumpHeightFeature extends Keybind {
   private final ModuleKey u;
   private final SettingHelper4 n;
   private final SettingHelper4 h;
   private final double[] K = new double[3];
   private ClientPlayerEntity D;
   private boolean E;
   private ClientPlayerEntity x;
   private boolean F;

   JumpHeightFeature(ModuleKey var1, String var2, double var3, double var5, double var7) {
      super(
         var1.label,
         ModuleCategory.ANTI_CHEAT_OFF,
         var1.label + " adjusts your movement in singleplayer and multiplayer."
      );
      this.u = var1;
      this.n = this.number(var2, var3, var5, var7, 0.05, " b/t");

      this.h = switch (var1) {
         case LONG_JUMP -> this.number("Jump Height", 0.55, 0.2, 1.5, 0.05, " b/t");
         case ELYTRA_FLY -> this.number("Vertical Speed", 0.6, 0.1, 2.0, 0.05, " b/t");
         case FLIGHT -> this.number("Vertical Speed", 0.42, 0.1, 1.5, 0.05, " b/t");
         default -> null;
      };
   }

   @Override
   protected void m$41() {
      ClientPlayerEntity var1 = MinecraftClient.getInstance().player;
      if (var1 != null && var1 == this.D && !var1.isSpectator() && var1.getAbilities().allowFlying) {
         var1.getAbilities().flying = false;
         var1.sendAbilitiesUpdate();
      }

      this.D = null;
      this.E = false;
      this.x = null;
      this.F = false;
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      ClientPlayerEntity var3 = var2.player;
      if (var2.getServer() == null) {
         if (var3 != this.D || var3 == null || !var3.getAbilities().allowFlying) {
            this.D = null;
         }

         if (this.u == ModuleKey.FLIGHT
            && var3 != null
            && var2.currentScreen == null
            && !var3.isSpectator()
            && !var3.hasVehicle()
            && var3.getAbilities().allowFlying
            && !var3.getAbilities().flying
            && SixtySevenClientMod.effect(this.u) instanceof AirJumpContract) {
            var3.getAbilities().flying = true;
            var3.sendAbilitiesUpdate();
            this.D = var3;
         }
      }

      if (var2.currentScreen == null && var3 != null && !var3.hasVehicle() && !var3.isSpectator()) {
         if (this.x != var3) {
            this.F = false;
            this.E = false;
            this.x = var3;
         }

         boolean var4 = var3.isOnGround() || this.F;
         this.F = var3.isOnGround();
         PlayerInput var5 = var3.input.playerInput;
         boolean var6 = var5.jump() && !this.E;
         this.E = var5.jump();
         int var7 = Boolean.compare(var5.forward(), var5.backward());
         int var8 = Boolean.compare(var5.left(), var5.right());
         boolean var9 = var7 != 0 || var8 != 0;

         boolean var10 = switch (this.u) {
            case LONG_JUMP, HIGH_JUMP -> var6 && var4;
            case ELYTRA_FLY -> var3.isGliding();
            case FLIGHT -> true;
            case AIR_JUMP -> var6 && !var3.isOnGround();
            case FAST_CLIMB -> var3.isClimbing() && (var9 || var5.sneak() || var5.jump());
            case SPIDER -> var3.horizontalCollision && var9;
            case WATER_SPEED -> var3.isTouchingWater() && var9;
            case MOVEMENT_SPEED -> !var3.isTouchingWater()
               && !var3.isInLava()
               && !var3.isClimbing()
               && !var3.isGliding();
            case JESUS -> var3.isTouchingWater() && !var3.isSubmergedInWater() && !var5.sneak();
            default -> false;
         };
         if (var10 && SixtySevenClientMod.effect(this.u) instanceof AirJumpContract var11) {
            double var24 = Math.toRadians(var3.getYaw());
            double var14 = Math.max(1.0, Math.hypot(var7, var8));
            double var16 = (-Math.sin(var24) * var7 + Math.cos(var24) * var8) / var14;
            double var18 = (Math.cos(var24) * var7 + Math.sin(var24) * var8) / var14;
            Vec3d var20 = var3.getVelocity();
            this.K[0] = var20.x;
            this.K[1] = var20.y;
            this.K[2] = var20.z;
            int var21 = Boolean.compare(var5.jump(), var5.sneak());
            double var22 = this.h == null
               ? var21
               : (
                  this.u == ModuleKey.LONG_JUMP
                     ? this.h.m$p()
                     : (this.u == ModuleKey.ELYTRA_FLY && var21 == 0 ? var20.y : var21 * this.h.m$p())
               );
            var11.apply(this.K, var16, var18, this.n.m$p(), var22);
            var3.setVelocity(this.K[0], this.K[1], this.K[2]);
         }
      } else {
         this.m$41();
      }
   }
}
