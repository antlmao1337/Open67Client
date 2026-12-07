package com.sixtyseven.social;

import com.sixtyseven.config.ConfigHelper;
import com.sixtyseven.ui.components.ComponentsHelper5;
import java.util.Collection;
import java.util.List;
import net.fabricmc.fabric.api.event.client.player.ClientPreAttackCallback;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PiercingWeaponComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.world.RaycastContext.ShapeType;

public final class SocialHelper {
   private SocialHelper() {
   }

   public static void m$0() {
      AttackEntityCallback.EVENT.register((var0, var1, var2, var3, var4) -> {
         if (!var1.isClient() || var0.isSpectator()) {
            return ActionResult.PASS;
         } else if (Singleplayer.m$9(var3)) {
            k(var3);
            return ActionResult.FAIL;
         } else {
            if (var3 instanceof LivingEntity) {
               ConfigHelper.m$8().m$f();
            }

            return ActionResult.PASS;
         }
      });
      ClientPreAttackCallback.EVENT.register(SocialHelper::k);
   }

   private static void k(Entity var0) {
      ComponentsHelper5.m$1(
         ComponentsHelper5.EnumLB.INFO,
         57855,
         "That's a friend",
         var0.getName().getString() + " is protected from your hits"
      );
   }

   private static boolean k(MinecraftClient var0, ClientPlayerEntity var1, int var2) {
      ItemStack var4 = var1.getMainHandStack();
      if (var2 > 0
         && var0.attackCooldown <= 0
         && !var1.isUsingItem()
         && !var1.isSpectator()
         && !var1.isRiding()
         && var4.contains(DataComponentTypes.PIERCING_WEAPON)
         && !var1.isBelowMinimumAttackCharge(var4, 0)) {
         Collection<EntityHitResult> var5 = ProjectileUtil.collectPiercingCollisions(
               var1, var1.getAttackRange(), var1x -> PiercingWeaponComponent.canHit(var1, var1x), ShapeType.COLLIDER
            )
            .map(var0x -> List.<EntityHitResult>of(), var0x -> (Collection<EntityHitResult>)var0x);
         boolean var6 = false;

         for (EntityHitResult var8 : var5) {
            if (Singleplayer.m$9(var8.getEntity())) {
               k(var8.getEntity());
               return true;
            }

            var6 |= var8.getEntity() instanceof LivingEntity;
         }

         if (var6) {
            ConfigHelper.m$8().m$f();
         }

         return false;
      } else {
         return false;
      }
   }
}
