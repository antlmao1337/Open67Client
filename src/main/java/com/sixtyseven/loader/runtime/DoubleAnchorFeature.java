package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.DoubleAnchorContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper6;
import com.sixtyseven.module.setting.SettingHelper7;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult.Success;
import net.minecraft.util.ActionResult.SwingSource;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.attribute.EnvironmentAttributes;
import org.lwjgl.glfw.GLFW;

public final class DoubleAnchorFeature extends Keybind {
   public static DoubleAnchorFeature instance;
   public final SettingHelper6 activateKey = this.key("Activate Key", m$3d(72)).m$5("Hold to run the combo");
   public final SettingHelper4 timing = this.number("Timing", 120.0, 40.0, 400.0, 10.0, "ms")
      .m$5("Delay between the two blows");
   public final SettingHelper4 detonateSlot = this.number("Detonate Slot", 1.0, 1.0, 9.0, 1.0, "")
      .m$5("Hotbar slot to hold while detonating (anything but glowstone)");
   public final SettingHelper7 rePlace = this.m$o("Re-Place", true)
      .m$5("Place a fresh anchor for the second blow if the first is consumed");
   public final SettingHelper7 switchBack = this.m$o("Switch Back", true)
      .m$5("Return to the previous hotbar slot when done");
   private DoubleAnchorFeature.EnumLB K = DoubleAnchorFeature.EnumLB.IDLE;
   private ClientPlayerEntity x;
   private ClientWorld u;
   private BlockPos D;
   private int n = -1;
   private int t = -1;
   private int h;
   private int E;
   private int A;
   private int F;
   private boolean I;
   private DoubleAnchorFeature.PlayerData m;

   DoubleAnchorFeature() {
      super("Double Anchor", ModuleCategory.COMBAT, "Two rapid anchor charge→detonate cycles");
      instance = this;
   }

   @Override
   protected void m$42() {
      this.clear();
   }

   @Override
   protected void m$41() {
      this.k_void();
      this.I = false;
   }

   public int m$1a() {
      return this.F;
   }

   public void clear() {
      this.K = DoubleAnchorFeature.EnumLB.IDLE;
      this.x = null;
      this.u = null;
      this.D = null;
      this.n = this.t = -1;
      this.m = null;
      this.I = false;
      this.F = 0;
   }

   @Override
   public void m$4f() {
      this.h++;
      MinecraftClient var2 = MinecraftClient.getInstance();
      boolean var3 = this.k() != null && this.k_bool(var2);
      boolean var4 = var3 && !this.I;
      this.I = var3;
      if (var3 && X(var2)) {
         if (this.K == DoubleAnchorFeature.EnumLB.IDLE) {
            if (!var4) {
               return;
            }

            BlockHitResult var5 = k(var2);
            if (var5 == null
               || !var2.world.getBlockState(var5.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR)
               || var2.world
                  .getEnvironmentAttributes()
                  .getAttributeValue(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS_GAMEPLAY, var5.getBlockPos())) {
               return;
            }

            this.x = var2.player;
            this.u = var2.world;
            this.D = var5.getBlockPos().toImmutable();
            this.n = this.t = this.x.getInventory().getSelectedSlot();
            this.F = 0;
            this.k(DoubleAnchorFeature.EnumLB.CHARGE, 0);
         }

         if (this.x != var2.player || this.u != var2.world || this.x.getInventory().getSelectedSlot() != this.t) {
            this.k_void();
         } else if (this.h >= this.E) {
            BlockState var11 = this.u.getBlockState(this.D);
            boolean var6 = var11.isOf(Blocks.RESPAWN_ANCHOR);
            int var7 = var6 ? var11.get(RespawnAnchorBlock.CHARGES) : 0;
            if (this.K == DoubleAnchorFeature.EnumLB.WAIT_REMOVAL) {
               if (var6) {
                  if (this.h > this.A) {
                     this.k_void();
                  }
               } else {
                  this.F++;
                  if (!this.k().repeat(this.F, this.rePlace.get())) {
                     this.k_void();
                  } else {
                     this.k(DoubleAnchorFeature.EnumLB.PLACE, this.k_int());
                  }
               }
            } else if (this.K == DoubleAnchorFeature.EnumLB.WAIT_PLACE) {
               if (var6) {
                  this.k(DoubleAnchorFeature.EnumLB.CHARGE, 0);
               } else if (this.h > this.A) {
                  this.k_void();
               }
            } else if (this.K == DoubleAnchorFeature.EnumLB.WAIT_CHARGE) {
               if (var6 && var7 > 0) {
                  this.k(DoubleAnchorFeature.EnumLB.DETONATE, 0);
               } else if (!var6 || this.h > this.A) {
                  this.k_void();
               }
            } else {
               BlockHitResult var8 = k(var2);
               if (var8 == null) {
                  this.k_void();
               } else if (this.K == DoubleAnchorFeature.EnumLB.PLACE) {
                  int var13 = k(var2, Items.RESPAWN_ANCHOR);
                  if (var13 < 0) {
                     this.k_void();
                  } else {
                     ItemPlacementContext var14 = new ItemPlacementContext(
                        this.x, Hand.MAIN_HAND, new ItemStack(Items.RESPAWN_ANCHOR), var8
                     );
                     if (!var14.getBlockPos().equals(this.D)) {
                        this.k_void();
                     } else {
                        this.k(var2, var13);
                        if (!k(var2, var8)) {
                           this.k_void();
                        } else {
                           this.k(DoubleAnchorFeature.EnumLB.WAIT_PLACE, 1);
                        }
                     }
                  }
               } else if (var6 && var8.getBlockPos().equals(this.D)) {
                  if (this.K == DoubleAnchorFeature.EnumLB.CHARGE) {
                     if (var7 > 0) {
                        this.k(DoubleAnchorFeature.EnumLB.DETONATE, 0);
                        return;
                     }

                     int var9 = k(var2, Items.GLOWSTONE);
                     if (var9 < 0) {
                        this.k_void();
                        return;
                     }

                     this.k(var2, var9);
                     if (!k(var2, var8)) {
                        this.k_void();
                        return;
                     }

                     this.k(DoubleAnchorFeature.EnumLB.WAIT_CHARGE, this.k_int());
                  } else if (this.K == DoubleAnchorFeature.EnumLB.DETONATE) {
                     if (var7 <= 0
                        || this.x.getOffHandStack().isOf(Items.GLOWSTONE)
                        || this.u
                           .getEnvironmentAttributes()
                           .getAttributeValue(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS_GAMEPLAY, this.D)) {
                        this.k_void();
                        return;
                     }

                     int var12 = this.detonateSlot.m$d() - 1;
                     if (this.x.getInventory().getStack(var12).isOf(Items.GLOWSTONE)) {
                        var12 = -1;

                        for (int var10 = 0; var10 < 9; var10++) {
                           if (!this.x.getInventory().getStack(var10).isOf(Items.GLOWSTONE)) {
                              var12 = var10;
                              break;
                           }
                        }
                     }

                     if (var12 < 0) {
                        this.k_void();
                        return;
                     }

                     this.k(var2, var12);
                     if (!k(var2, var8)) {
                        this.k_void();
                        return;
                     }

                     this.k(DoubleAnchorFeature.EnumLB.WAIT_REMOVAL, 1);
                  }
               } else {
                  this.k_void();
               }
            }
         }
      } else {
         this.k_void();
      }
   }

   private DoubleAnchorContract k() {
      return (DoubleAnchorContract)SixtySevenClientMod.effect(ModuleKey.DOUBLE_ANCHOR);
   }

   private int k_int() {
      return this.k().delay(this.timing.get());
   }

   private void k(DoubleAnchorFeature.EnumLB var1, int var2) {
      this.K = var1;
      this.E = this.h + var2;
      this.A = this.h + 60;
   }

   private static int k(MinecraftClient var0, Item var1) {
      for (int var3 = 0; var3 < 9; var3++) {
         if (var0.player.getInventory().getStack(var3).isOf(var1)) {
            return var3;
         }
      }

      return -1;
   }

   private void k(MinecraftClient var1, int var2) {
      if (this.x.getInventory().getSelectedSlot() != var2) {
         this.x.getInventory().setSelectedSlot(var2);
      }

      this.t = var2;
   }

   private static boolean k(MinecraftClient var0, BlockHitResult var1) {
      if (var0.player.getItemCooldownManager().isCoolingDown(var0.player.getMainHandStack())) {
         return false;
      } else {
         ActionResult var2 = var0.interactionManager.interactBlock(var0.player, Hand.MAIN_HAND, var1);
         if (var2 instanceof Success var3 && var3.swingSource() == SwingSource.CLIENT) {
            var0.player.swingHand(Hand.MAIN_HAND);
         }

         return var2.isAccepted();
      }
   }

   private static BlockHitResult k(MinecraftClient var0) {
      HitResult var1 = var0.player.raycast(var0.player.getBlockInteractionRange(), 1.0F, false);
      return var1 instanceof BlockHitResult var2
            && var1.getType() == Type.BLOCK
            && var0.world.getWorldBorder().contains(var2.getBlockPos())
         ? var2
         : null;
   }

   private static boolean X(MinecraftClient var0) {
      return var0.player != null
         && var0.world != null
         && var0.interactionManager != null
         && var0.getNetworkHandler() != null
         && var0.currentScreen == null
         && !var0.isPaused()
         && var0.player.isAlive()
         && !var0.player.isSpectator()
         && !var0.player.isUsingItem()
         && !var0.player.isSneaking()
         && !var0.options.attackKey.isPressed()
         && !var0.interactionManager.isBreakingBlock()
         && var0.getCameraEntity() == var0.player
         && (FakeLootDropFeature.m$25() == null || !FakeLootDropFeature.m$25().preview.m$5());
   }

   private boolean k_bool(MinecraftClient var1) {
      if (this.activateKey.m$1() && var1.options != null) {
         Key var2 = this.activateKey.get();
         if (var2.equals(KeyBindingHelper.getBoundKeyOf(var1.options.useKey))) {
            return var1.options.useKey.isPressed();
         } else {
            return var2.getCategory() == net.minecraft.client.util.InputUtil.Type.MOUSE
               ? GLFW.glfwGetMouseButton(var1.getWindow().getHandle(), var2.getCode()) == 1
               : var2.getCategory() == net.minecraft.client.util.InputUtil.Type.KEYSYM
                  && InputUtil.isKeyPressed(var1.getWindow(), var2.getCode());
         }
      } else {
         return false;
      }
   }

   public boolean m$6b() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      return this.isEnabled()
         && this.K != DoubleAnchorFeature.EnumLB.IDLE
         && this.x == var1.player
         && X(var1)
         && this.k_bool(var1);
   }

   private void k_void() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.switchBack.get()
         && this.x != null
         && this.x == var1.player
         && this.u == var1.world
         && this.n >= 0
         && this.x.getInventory().getSelectedSlot() == this.t
         && this.t != this.n) {
         this.m = new DoubleAnchorFeature.PlayerData(this.x, this.u, this.t, this.n);
      }

      this.K = DoubleAnchorFeature.EnumLB.IDLE;
      this.x = null;
      this.u = null;
      this.D = null;
      this.n = this.t = -1;
   }

   public void m$5g() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.m != null) {
         DoubleAnchorFeature.PlayerData var2 = this.m;
         this.m = null;
         if (var2.player() == var1.player
            && var2.level() == var1.world
            && var1.player != null
            && var1.player.isAlive()
            && var1.interactionManager != null
            && var1.getNetworkHandler() != null
            && var1.player.getInventory().getSelectedSlot() == var2.from()) {
            var1.player.getInventory().setSelectedSlot(var2.to());
         }
      }
   }

   private static enum EnumLB {
      IDLE,
      CHARGE,
      WAIT_CHARGE,
      DETONATE,
      WAIT_REMOVAL,
      PLACE,
      WAIT_PLACE;
   }

   private record PlayerData(ClientPlayerEntity player, ClientWorld level, int from, int to) {
   }
}
