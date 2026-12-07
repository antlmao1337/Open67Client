package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.AimAssistContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.social.Singleplayer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

final class FightRangeFeature extends Keybind {
   private final SettingHelper4 u = this.number("Fight Range", 16.0, 1.0, 32.0, 0.5, " blocks");
   private final SettingHelper4 n = this.number("Turn Speed", 1.0, 0.5, 10.0, 0.05, "");
   private final SettingHelper4 h = this.number("FOV", 90.0, 10.0, 180.0, 5.0, "°");
   private final SettingHelper7 K = this.m$o("Players", true);
   private final SettingHelper7 D = this.m$o("Hostiles", true);
   private final SettingHelper7 E = this.m$o("Passive", false);
   private final SettingHelper7 x = this.m$o("Vertical", true);
   private boolean F;

   FightRangeFeature() {
      super(
         ModuleKey.SWORD_PVP_BOT.label,
         ModuleCategory.COMBAT,
         "Approach visible opponents and attack within melee reach with a sword or axe."
      );
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      ClientPlayerEntity var3 = var2.player;
      if (var2.world != null
         && var3 != null
         && var2.interactionManager != null
         && var2.currentScreen == null
         && var2.getCameraEntity() == var3
         && !var3.isSpectator()
         && var3.isAlive()
         && !SixtySevenClientMod.active(ModuleKey.FREECAM)
         && !var3.isUsingItem()
         && SixtySevenClientMod.effect(ModuleKey.SWORD_PVP_BOT) instanceof AimAssistContract var4) {
         double var15 = this.u.m$p() * this.u.m$p();
         LivingEntity var7 = null;

         for (LivingEntity var9 : var2.world
            .getNonSpectatingEntities(LivingEntity.class, var3.getBoundingBox().expand(this.u.m$p()))) {
            if (var9 != var3
               && var9.isAlive()
               && !var9.isSpectator()
               && !var9.isInvisibleTo(var3)
               && !(
                  var9 instanceof PlayerEntity var10
                     ? !this.K.on()
                        || var10.getAbilities().invulnerable
                        || Singleplayer.m$4(var10)
                        || !var3.shouldDamagePlayer(var10)
                     : !(var9 instanceof MobEntity)
                        || (var9.getType().getSpawnGroup() == SpawnGroup.MONSTER ? !this.D.on() : !this.E.on())
               )) {
               Vec3d var20 = var9.getEyePos().subtract(var3.getEyePos());
               float var11 = (float)Math.toDegrees(Math.atan2(-var20.x, var20.z));
               if (!(var20.lengthSquared() > var15)
                  && !(Math.abs(MathHelper.wrapDegrees(var11 - var3.getYaw())) > this.h.m$p())
                  && var3.canSee(var9)) {
                  var15 = var20.lengthSquared();
                  var7 = var9;
                  if (false) {
                     break;
                  }
               }
            }
         }

         if (var7 == null) {
            this.k();
         } else {
            if (!var3.getMainHandStack().isIn(ItemTags.SWORDS) && !var3.getMainHandStack().isIn(ItemTags.AXES)) {
               PlayerInventory var16 = var3.getInventory();
               int var18 = 0;

               while (
                  var18 < 9
                     && !var16.getStack(var18).isIn(ItemTags.SWORDS)
                     && !var16.getStack(var18).isIn(ItemTags.AXES)
               ) {
                  var18++;
               }

               if (var18 == 9) {
                  this.k();
                  return;
               }

               var16.setSelectedSlot(var18);
            }

            Vec3d var17 = var7.getEyePos().subtract(var3.getEyePos());
            float var19 = (float)Math.toDegrees(Math.atan2(-var17.x, var17.z));
            float var21 = (float)(-Math.toDegrees(Math.atan2(var17.y, var17.horizontalLength())));
            double var22 = this.n.m$p() * 22.0;
            var3.setYaw(var3.getYaw() + var4.advance(MathHelper.wrapDegrees(var19 - var3.getYaw()), var22));
            if (this.x.on()) {
               var3.setPitch(
                  MathHelper.clamp(var3.getPitch() + var4.advance(var21 - var3.getPitch(), var22), -90.0F, 90.0F)
               );
            }

            label82: {
               if (var7.getBoundingBox().squaredMagnitude(var3.getEyePos())
                     > Math.pow(var3.getEntityInteractionRange() - 0.15, 2.0)
                  && Math.abs(MathHelper.wrapDegrees(var19 - var3.getYaw())) < 45.0F
                  && !var2.options.backKey.isPressed()) {
                  if (var2.options.forwardKey.isPressed()) {
                     break label82;
                  }

                  var2.options.forwardKey.setPressed(true);
                  this.F = true;
                  if (true) {
                     break label82;
                  }
               }

               this.k();
            }

            if (var3.getAttackCooldownProgress(0.0F) >= 1.0F) {
               var2.gameRenderer.updateCrosshairTarget(1.0F);
               if (var2.crosshairTarget instanceof EntityHitResult var13
                  && var13.getEntity() == var7
                  && var3.getEyePos().distanceTo(var13.getPos()) <= var3.getEntityInteractionRange()) {
                  var2.interactionManager.attackEntity(var3, var7);
                  var3.swingHand(Hand.MAIN_HAND);
               }
            }
         }
      } else {
         this.k();
      }
   }

   @Override
   protected void m$41() {
      this.k();
   }

   private void k() {
      if (this.F) {
         this.F = false;
         MinecraftClient var1 = MinecraftClient.getInstance();
         Key var2 = KeyBindingHelper.getBoundKeyOf(var1.options.forwardKey);
         boolean var3 = var2.getCategory() == Type.MOUSE
            ? GLFW.glfwGetMouseButton(var1.getWindow().getHandle(), var2.getCode()) == 1
            : var2.getCategory() == Type.KEYSYM
               && var2.getCode() >= 0
               && InputUtil.isKeyPressed(var1.getWindow(), var2.getCode());
         var1.options.forwardKey.setPressed(var3);
      }
   }
}
