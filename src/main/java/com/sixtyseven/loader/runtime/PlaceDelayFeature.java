package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.AnchorAuraContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.attribute.EnvironmentAttributes;

final class PlaceDelayFeature extends Keybind {
   private final ModuleKey K;
   private final SettingHelper4 n;
   private final SettingHelper4 F;
   private int h;

   PlaceDelayFeature(ModuleKey var1) {
      super(
         var1.label,
         ModuleCategory.COMBAT,
         switch (var1) {
            case AUTO_CRYSTAL, CRYSTAL_MACRO -> "Hold Use in creative mode to place crystals on the aimed base and break the aimed crystal.";
            case ANCHOR_AURA -> "In creative mode, aim near a hostile mob to place, charge or use an anchor with the held item.";
            case AUTO_TRAP -> "In creative mode, aim obsidian at the sides or top of a hostile mob to build a trap.";
            default -> "In creative mode, aim near a hostile mob to place or break a crystal.";
         }
      );
      this.K = var1;
      this.n = this.number("Place Delay", 2.0, 0.0, 20.0, 1.0, " ticks");
      this.F = var1 == ModuleKey.AUTO_TRAP ? null : this.number("Break Delay", 2.0, 0.0, 20.0, 1.0, " ticks");
   }

   @Override
   protected void m$41() {
      this.h = 0;
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      ClientPlayerEntity var3 = var2.player;
      if (var2.world != null
         && var2.currentScreen == null
         && var3 != null
         && var2.interactionManager != null
         && var3.isCreative()
         && var2.getCameraEntity() == var3
         && !SixtySevenClientMod.active(ModuleKey.FREECAM)
         && SixtySevenClientMod.effect(this.K) instanceof AnchorAuraContract var4) {
         boolean var17 = this.K == ModuleKey.AUTO_CRYSTAL || this.K == ModuleKey.CRYSTAL_MACRO;
         if (var17 && !var2.options.useKey.isPressed()) {
            this.h = 0;
         } else {
            this.h = Math.min(100, this.h + 1);
            HitResult var6 = var2.crosshairTarget;
            if (var6 != null && var6.getType() != Type.MISS) {
               MobEntity var7 = null;
               if (!var17) {
                  double var8 = 16.0;

                  for (MobEntity var11 : var2.world
                     .getNonSpectatingEntities(MobEntity.class, var3.getBoundingBox().expand(9.0))) {
                     double var12 = var11.squaredDistanceTo(var6.getPos());
                     if (var12 < var8
                        && var11.isAlive()
                        && var11.getType().getSpawnGroup() == SpawnGroup.MONSTER
                        && !var11.isInvisibleTo(var3)
                        && var3.canSee(var11)) {
                        var8 = var12;
                        var7 = var11;
                     }
                  }

                  if (var7 == null) {
                     return;
                  }
               }

               if (var6 instanceof EntityHitResult var18 && var18.getEntity() instanceof EndCrystalEntity var20) {
                  if (this.K != ModuleKey.ANCHOR_AURA
                     && this.K != ModuleKey.AUTO_TRAP
                     && var4.ready(this.h, this.F.m$d())
                     && !(var3.getEyePos().distanceTo(var6.getPos()) > var3.getEntityInteractionRange())) {
                     var2.interactionManager.attackEntity(var3, var20);
                     var3.swingHand(Hand.MAIN_HAND);
                     this.h = 0;
                  }
               } else if (var6 instanceof BlockHitResult var19 && var3.canInteractWithBlockAt(var19.getBlockPos(), 0.0)
                  )
                {
                  BlockPos var9 = var19.getBlockPos();
                  BlockState var22 = var2.world.getBlockState(var9);
                  ItemStack var23 = var3.getMainHandStack();
                  ItemPlacementContext var24 = new ItemPlacementContext(var3, Hand.MAIN_HAND, var23, var19);
                  int var14 = this.n.m$d();
                  boolean var13;
                  if (this.K == ModuleKey.AUTO_TRAP) {
                     if (!var23.isOf(Items.OBSIDIAN)) {
                        return;
                     }

                     BlockPos var15 = var24.getBlockPos().subtract(var7.getBlockPos());
                     int var16 = Math.abs(var15.getX()) + Math.abs(var15.getZ());
                     var13 = var16 == 1 && (var15.getY() == 0 || var15.getY() == 1) || var16 == 0 && var15.getY() == 2;
                  } else if (this.K == ModuleKey.ANCHOR_AURA) {
                     if (var2.world
                        .getEnvironmentAttributes()
                        .getAttributeValue(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS_GAMEPLAY, var9)) {
                        return;
                     }

                     if (var22.isOf(Blocks.RESPAWN_ANCHOR)) {
                        boolean var25 = var22.get(RespawnAnchorBlock.CHARGES) > 0;
                        var13 = var25
                           ? !var23.isOf(Items.GLOWSTONE) && !var3.getOffHandStack().isOf(Items.GLOWSTONE)
                           : var23.isOf(Items.GLOWSTONE);
                        if (var25) {
                           var14 = this.F.m$d();
                        }
                     } else {
                        var13 = var23.isOf(Items.RESPAWN_ANCHOR);
                     }
                  } else {
                     var13 = (var22.isOf(Blocks.OBSIDIAN) || var22.isOf(Blocks.BEDROCK))
                        && var23.isOf(Items.END_CRYSTAL);
                     if (this.K == ModuleKey.AUTO_CRYSTAL && var23.isOf(Items.OBSIDIAN)) {
                        var13 = var19.getSide() == Direction.UP;
                     }
                  }

                  if (var13 && var4.ready(this.h, var14)) {
                     ActionResult var26 = var2.interactionManager.interactBlock(var3, Hand.MAIN_HAND, var19);
                     if (var26.isAccepted()) {
                        var3.swingHand(Hand.MAIN_HAND);
                     }

                     this.h = 0;
                  }
               }
            }
         }
      } else {
         this.h = 0;
      }
   }
}
