package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.AnchorMacroContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult.Success;
import net.minecraft.util.ActionResult.SwingSource;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.attribute.EnvironmentAttributes;

public final class AnchorMacroFeature extends Keybind {
   public static AnchorMacroFeature instance;
   public final SettingHelper7 twoClick = this.m$o("Two Click", false)
      .m$5(
         "With an anchor in hand, the first click places and charges it; the next click detonates. Selects an available hotbar totem. Blocks lethal explosions without a hotbar or offhand totem."
      );
   public final SettingHelper4 switchDelay = this.number("Switch Delay", 0.0, 0.0, 20.0, 1.0, " ticks")
      .m$5(
         "Ticks before selecting glowstone or the detonation slot. After charging, slot changes wait at least one tick."
      );
   public final SettingHelper4 glowstoneDelay = this.number("Glowstone Delay", 0.0, 0.0, 20.0, 1.0, " ticks")
      .m$5("Ticks after selecting glowstone before charging the anchor.");
   public final SettingHelper4 explodeDelay = this.number("Explode Delay", 0.0, 0.0, 20.0, 1.0, " ticks")
      .m$5("Ticks after selecting the detonation slot before detonating. At most one block use per tick.");
   public final SettingHelper4 totemSlot = this.number("Totem Slot", 1.0, 1.0, 9.0, 1.0, "")
      .m$5(
         "Preferred hotbar totem slot (1-9). Falls back to another actual totem; without one, keeps your current non-glowstone item."
      );
   public final SettingHelper7 disallowWithoutTotem = this.m$o("Disallow Without Totem", true)
      .m$5("Require a hotbar or offhand totem for a survival detonation.");
   public final SettingHelper7 autoSwitchBack = this.m$o("Auto Switch Back", true)
      .m$5(
         "Restore your original hotbar slot after the sequence, unless you manually changed slots. Disabling restores next tick."
      );
   public final SettingHelper4 switchBackDelay = this.number("Switch Back Delay", 2.0, 0.0, 20.0, 1.0, " ticks")
      .m$5("Minimum ticks after detonation before restoring your slot; also waits for the anchor to disappear.");
   private static final int m = 40;
   private AnchorMacroFeature.EnumLB K = AnchorMacroFeature.EnumLB.IDLE;
   private ClientPlayerEntity u;
   private ClientWorld h;
   private BlockPos D;
   private BlockPos x;
   private int w = -1;
   private int t = -1;
   private int s;
   private int y;
   private int E;
   private int n = -1;
   private int L;
   private int f;
   private boolean I;
   private boolean Z;
   private boolean o;
   private boolean F;
   private AnchorMacroFeature.PlayerData A;

   AnchorMacroFeature() {
      super(
         "Anchor Macro",
         ModuleCategory.COMBAT,
         "Charge and detonate the anchor under your crosshair. Two Click requires a hotbar or offhand totem in survival"
      );
      instance = this;
      this.switchBackDelay.m$r(this.autoSwitchBack::get);
      this.disallowWithoutTotem.m$r(() -> !this.twoClick.get());
   }

   @Override
   protected void m$42() {
      this.k_void3();
      this.x = null;
      this.y = 0;
      this.n = -1;
      this.o = this.F = false;
   }

   @Override
   protected void m$41() {
      this.k_void(MinecraftClient.getInstance());
      this.k_void3();
      this.x = null;
      this.o = this.F = false;
   }

   @Override
   public void m$4f() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      this.y++;
      this.o = false;
      this.m$5g();
      if (this.isEnabled()) {
         if (this.u != null && (this.u != var1.player || this.h != var1.world)) {
            this.k_void3();
            this.x = null;
         }

         if (!var1.options.useKey.isPressed() && this.K == AnchorMacroFeature.EnumLB.IDLE) {
            this.x = null;
         }

         if (!b(var1)) {
            this.b_void(var1);
            this.k_void3();
         } else if (this.K != AnchorMacroFeature.EnumLB.IDLE && var1.player.getInventory().getSelectedSlot() != this.t) {
            this.k_void3();
         } else if (DoubleAnchorFeature.instance == null || !DoubleAnchorFeature.instance.m$6b()) {
            if (this.K == AnchorMacroFeature.EnumLB.IDLE && !this.twoClick.get() && var1.options.useKey.isPressed()) {
               this.k(var1);
            }

            this.l_void(var1);
         }
      }
   }

   public void m$4g() {
      this.o = this.isEnabled() && this.twoClick.get() && b(MinecraftClient.getInstance());
   }

   public boolean m$2p() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      boolean var2 = this.o;
      this.o = false;
      if (!this.isEnabled()) {
         return false;
      } else if (!b(var1)) {
         boolean var5 = this.twoClick.get()
            && var1.player != null
            && var1.world != null
            && var1.currentScreen == null
            && X(var1) != null;
         if (var5) {
            this.F = true;
         }

         return var5;
      } else if (this.K == AnchorMacroFeature.EnumLB.IDLE) {
         if (this.twoClick.get()) {
            if (!var2) {
               if (X(var1) != null) {
                  this.F = true;
               }

               return this.F;
            } else {
               this.F = this.l(var1);
               return this.F;
            }
         } else {
            if (var1.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR) && X(var1) == null) {
               BlockHitResult var4 = k_blockhitresult(var1);
               if (var4 != null && this.X(var1, k_itemplacementc(var1, var4).getBlockPos())) {
                  return true;
               }
            }

            return this.k(var1);
         }
      } else {
         if (var2 && this.I && this.k()) {
            BlockHitResult var3 = k_blockhitresult(var1);
            if (var3 != null
               && (
                  this.D.equals(var3.getBlockPos())
                     || this.K == AnchorMacroFeature.EnumLB.PLACE
                        && this.D.equals(k_itemplacementc(var1, var3).getBlockPos())
               )) {
               this.Z = true;
            }
         }

         return true;
      }
   }

   private boolean l(MinecraftClient var1) {
      BlockHitResult var2 = k_blockhitresult(var1);
      if (var2 == null) {
         return false;
      } else if (var1.world.getBlockState(var2.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR)) {
         this.x = null;
         return this.k(var1);
      } else if (b_int(var1) < 0) {
         return false;
      } else {
         ItemPlacementContext var3 = k_itemplacementc(var1, var2);
         BlockPos var4 = var3.getBlockPos();
         if (!var3.canPlace() || !var1.world.getWorldBorder().contains(var4)) {
            return false;
         } else if (!this.k(var1, var4)) {
            return true;
         } else if (X_int(var1) < 0) {
            k(var1, "Put glowstone in your hotbar to charge the anchor.");
            return true;
         } else {
            this.k_void2(var1, var4);
            this.k(AnchorMacroFeature.EnumLB.PLACE, this.switchDelay.m$d());
            return true;
         }
      }
   }

   private boolean k(MinecraftClient var1) {
      BlockHitResult var2 = X(var1);
      if (var2 == null) {
         this.x = null;
         return false;
      } else {
         BlockPos var3 = var2.getBlockPos();
         if (var3.equals(this.x)) {
            return true;
         } else {
            this.x = var3.toImmutable();
            if (!this.k(var1, var3)) {
               return true;
            } else {
               boolean var4 = var1.world.getBlockState(var3).get(RespawnAnchorBlock.CHARGES) > 0;
               if (!var4 && X_int(var1) < 0) {
                  k(var1, "Put glowstone in your hotbar to charge the anchor.");
                  return true;
               } else {
                  this.k_void2(var1, var3);
                  this.Z = var4;
                  this.k(
                     var4 ? AnchorMacroFeature.EnumLB.SELECT_TOTEM : AnchorMacroFeature.EnumLB.SELECT_GLOWSTONE,
                     this.switchDelay.m$d()
                  );
                  return true;
               }
            }
         }
      }
   }

   private boolean k(MinecraftClient var1, BlockPos var2) {
      if (var1.world
         .getEnvironmentAttributes()
         .getAttributeValue(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS_GAMEPLAY, var2)) {
         k(var1, "Anchors set spawn here; the macro cannot detonate them.");
         return false;
      } else if (this.X(var1, var2)) {
         k(var1, "Equip a hotbar or offhand totem before detonating.");
         return false;
      } else {
         this.s = this.k_int(var1);
         if (this.s < 0) {
            k(var1, "Keep an empty slot or a non-glowstone item in your hotbar to detonate.");
            return false;
         } else if (var1.player.getOffHandStack().isOf(Items.GLOWSTONE)) {
            k(var1, "Move glowstone out of your offhand before detonating.");
            return false;
         } else {
            return true;
         }
      }
   }

   private void k_void2(MinecraftClient var1, BlockPos var2) {
      this.u = var1.player;
      this.h = var1.world;
      this.D = var2.toImmutable();
      this.w = this.t = var1.player.getInventory().getSelectedSlot();
      this.I = this.twoClick.get();
      this.Z = false;
   }

   private boolean k() {
      return this.K == AnchorMacroFeature.EnumLB.PLACE
         || this.K == AnchorMacroFeature.EnumLB.WAIT_PLACE
         || this.K == AnchorMacroFeature.EnumLB.SELECT_GLOWSTONE
         || this.K == AnchorMacroFeature.EnumLB.CHARGE
         || this.K == AnchorMacroFeature.EnumLB.WAIT_CHARGE;
   }

   private void l_void(MinecraftClient var1) {
      for (int var3 = 0; var3 < 6 && this.K != AnchorMacroFeature.EnumLB.IDLE; var3++) {
         if (this.K == AnchorMacroFeature.EnumLB.WAIT_REMOVAL) {
            if (var1.world.getBlockState(this.D).isOf(Blocks.RESPAWN_ANCHOR)) {
               if (this.y < this.L) {
                  return;
               }

               k(var1, "The anchor did not disappear; release use before retrying.");
            } else {
               this.x = null;
            }

            this.K = AnchorMacroFeature.EnumLB.RESTORE;
         }

         if (this.K == AnchorMacroFeature.EnumLB.RESTORE) {
            if (this.autoSwitchBack.get() && this.y < this.E) {
               return;
            }

            this.b_void(var1);
            this.k_void3();
            return;
         }

         if (this.I != this.twoClick.get()) {
            this.X_void(var1);
            return;
         }

         if (this.K != AnchorMacroFeature.EnumLB.PLACE && this.K != AnchorMacroFeature.EnumLB.WAIT_PLACE) {
            BlockHitResult var6 = X(var1);
            if (var6 == null
               || !this.D.equals(var6.getBlockPos())
               || var1.world
                  .getEnvironmentAttributes()
                  .getAttributeValue(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS_GAMEPLAY, this.D)
               || this.X(var1, this.D)
               || !this.k(var1, this.s)
               || var1.player.getOffHandStack().isOf(Items.GLOWSTONE)) {
               this.X_void(var1);
               return;
            }

            if (this.y < this.E) {
               return;
            }

            switch (this.K) {
               case SELECT_GLOWSTONE:
                  if (this.a(var1) > 0) {
                     this.k(this.I ? AnchorMacroFeature.EnumLB.WAIT_CHARGE : AnchorMacroFeature.EnumLB.SELECT_TOTEM, 0);
                     break;
                  } else {
                     int var8 = X_int(var1);
                     if (var8 < 0) {
                        this.X_void(var1);
                        return;
                     }

                     this.k_void4(var1, var8);
                     this.k(AnchorMacroFeature.EnumLB.CHARGE, this.glowstoneDelay.m$d());
                     break;
                  }
               case CHARGE:
                  if (this.a(var1) == 0) {
                     if (!var1.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
                        this.X_void(var1);
                        return;
                     }

                     if (this.n == this.y) {
                        return;
                     }

                     if (!this.k(var1, var6)) {
                        this.X_void(var1);
                        return;
                     }
                  }

                  this.k(
                     this.I ? AnchorMacroFeature.EnumLB.WAIT_CHARGE : AnchorMacroFeature.EnumLB.SELECT_TOTEM,
                     Math.max(1, this.switchDelay.m$d())
                  );
                  this.f = this.y + 40;
                  return;
               case WAIT_CHARGE:
                  if (this.a(var1) <= 0) {
                     if (this.y >= this.f) {
                        this.X_void(var1);
                     }

                     return;
                  }

                  this.k(this.Z ? AnchorMacroFeature.EnumLB.SELECT_TOTEM : AnchorMacroFeature.EnumLB.RESTORE, 0);
                  break;
               case SELECT_TOTEM:
                  if (this.a(var1) <= 0) {
                     this.X_void(var1);
                     return;
                  }

                  this.s = this.k_int(var1);
                  if (this.s < 0) {
                     this.X_void(var1);
                     return;
                  }

                  this.k_void4(var1, this.s);
                  this.k(AnchorMacroFeature.EnumLB.DETONATE, this.explodeDelay.m$d());
                  break;
               case DETONATE:
                  if (this.a(var1) > 0 && this.k(var1, var1.player.getInventory().getSelectedSlot())) {
                     boolean var7 = var1.player.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)
                        || var1.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING);
                     if (!var7 && this.l_int(var1) >= 0) {
                        this.k(AnchorMacroFeature.EnumLB.SELECT_TOTEM, this.switchDelay.m$d());
                        return;
                     }

                     if (this.n == this.y) {
                        return;
                     }

                     if (!this.k(var1, var6)) {
                        this.X_void(var1);
                        return;
                     }

                     this.k(
                        AnchorMacroFeature.EnumLB.WAIT_REMOVAL,
                        this.autoSwitchBack.get() ? this.switchBackDelay.m$d() : 0
                     );
                     this.L = this.y + 40;
                     return;
                  }

                  this.X_void(var1);
                  return;
               default:
                  return;
            }
         } else {
            if (this.y < this.E) {
               return;
            }

            if (this.K != AnchorMacroFeature.EnumLB.WAIT_PLACE) {
               BlockHitResult var4 = k_blockhitresult(var1);
               int var5 = b_int(var1);
               if (var4 != null
                  && var5 >= 0
                  && !this.X(var1, this.D)
                  && X_int(var1) >= 0
                  && this.D.equals(k_itemplacementc(var1, var4).getBlockPos())) {
                  if (this.n == this.y) {
                     return;
                  }

                  this.k_void4(var1, var5);
                  if (!this.k(var1, var4)) {
                     this.X_void(var1);
                     return;
                  }

                  this.k(AnchorMacroFeature.EnumLB.WAIT_PLACE, 1);
                  this.f = this.y + 40;
                  return;
               }

               this.X_void(var1);
               return;
            }

            if (!var1.world.getBlockState(this.D).isOf(Blocks.RESPAWN_ANCHOR)) {
               if (this.y >= this.f) {
                  this.X_void(var1);
               }

               return;
            }

            this.k(AnchorMacroFeature.EnumLB.SELECT_GLOWSTONE, this.switchDelay.m$d());
         }
      }
   }

   private boolean k(MinecraftClient var1, BlockHitResult var2) {
      if (var1.player.getItemCooldownManager().isCoolingDown(var1.player.getMainHandStack())) {
         return false;
      } else {
         this.n = this.y;
         ActionResult var3 = var1.interactionManager.interactBlock(var1.player, Hand.MAIN_HAND, var2);
         if (var3 instanceof Success var4 && var4.swingSource() == SwingSource.CLIENT) {
            var1.player.swingHand(Hand.MAIN_HAND);
         }

         return var3.isAccepted();
      }
   }

   private static boolean b(MinecraftClient var0) {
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
         && !var0.options.sneakKey.isPressed()
         && !var0.options.attackKey.isPressed()
         && !var0.interactionManager.isBreakingBlock()
         && var0.player.currentScreenHandler == var0.player.playerScreenHandler
         && var0.getCameraEntity() == var0.player
         && (FakeLootDropFeature.m$25() == null || !FakeLootDropFeature.m$25().preview.m$5());
   }

   private static BlockHitResult X(MinecraftClient var0) {
      BlockHitResult var1 = k_blockhitresult(var0);
      return var1 != null && var0.world.getBlockState(var1.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR) ? var1 : null;
   }

   private static BlockHitResult k_blockhitresult(MinecraftClient var0) {
      HitResult var1 = var0.player.raycast(var0.player.getBlockInteractionRange(), 1.0F, false);
      return var1 instanceof BlockHitResult var2
            && var1.getType() == Type.BLOCK
            && var0.world.getWorldBorder().contains(var2.getBlockPos())
            && (var0.crosshairTarget == null || var0.crosshairTarget.getType() != Type.ENTITY)
         ? var2
         : null;
   }

   private static ItemPlacementContext k_itemplacementc(MinecraftClient var0, BlockHitResult var1) {
      return new ItemPlacementContext(var0.player, Hand.MAIN_HAND, new ItemStack(Items.RESPAWN_ANCHOR), var1);
   }

   private static int b_int(MinecraftClient var0) {
      int var1 = var0.player.getInventory().getSelectedSlot();
      return var0.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR) ? var1 : -1;
   }

   private int a(MinecraftClient var1) {
      BlockState var2 = var1.world.getBlockState(this.D);
      return var2.isOf(Blocks.RESPAWN_ANCHOR) ? var2.get(RespawnAnchorBlock.CHARGES) : -1;
   }

   private static int X_int(MinecraftClient var0) {
      int var2 = var0.player.getInventory().getSelectedSlot();

      for (int var3 = 0; var3 < 9; var3++) {
         int var4 = (var2 + var3) % 9;
         if (var0.player.getInventory().getStack(var4).isOf(Items.GLOWSTONE)) {
            return var4;
         }
      }

      return -1;
   }

   private boolean k(MinecraftClient var1, int var2) {
      return var2 >= 0 && var2 < 9 ? !var1.player.getInventory().getStack(var2).isOf(Items.GLOWSTONE) : false;
   }

   private boolean X(MinecraftClient var1, BlockPos var2) {
      return (this.twoClick.get() || this.I || this.disallowWithoutTotem.get())
         && !var1.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)
         && this.l_int(var1) < 0
         && !var1.player.isCreative()
         && !var1.player.isInvulnerable()
         && !var1.player.getAbilities().invulnerable;
   }

   private int l_int(MinecraftClient var1) {
      AnchorMacroContract var3 = (AnchorMacroContract)SixtySevenClientMod.effect(ModuleKey.ANCHOR_MACRO);
      if (var3 == null) {
         return -1;
      } else {
         boolean[] var4 = new boolean[9];
         int var5 = 0;

         while (var5 < var4.length) {
            var4[var5] = var1.player.getInventory().getStack(var5).isOf(Items.TOTEM_OF_UNDYING);
            var5++;
            if (false) {
               break;
            }
         }

         return var3.slot(var4, this.totemSlot.m$d() - 1);
      }
   }

   private int k_int(MinecraftClient var1) {
      int var3 = this.l_int(var1);
      if (var3 >= 0) {
         return var3;
      } else {
         int var4 = var1.player.getInventory().getSelectedSlot();
         if (this.k(var1, var4)) {
            return var4;
         } else if (this.k(var1, this.w)) {
            return this.w;
         } else {
            for (int var5 = 0; var5 < 9; var5++) {
               int var6 = (var4 + var5) % 9;
               if (this.k(var1, var6)) {
                  return var6;
               }
            }

            return -1;
         }
      }
   }

   private void k_void4(MinecraftClient var1, int var2) {
      var1.player.getInventory().setSelectedSlot(var2);
      this.t = var2;
   }

   private void b_void(MinecraftClient var1) {
      if (this.X_bool(var1)) {
         if (this.n == this.y) {
            this.k_void(var1);
         } else {
            this.k_void4(var1, this.w);
         }
      }
   }

   private boolean X_bool(MinecraftClient var1) {
      return this.autoSwitchBack.get()
         && this.u != null
         && this.u == var1.player
         && this.h == var1.world
         && var1.interactionManager != null
         && var1.getNetworkHandler() != null
         && var1.player.isAlive()
         && this.w >= 0
         && var1.player.getInventory().getSelectedSlot() == this.t;
   }

   private void k_void(MinecraftClient var1) {
      if (this.X_bool(var1)) {
         this.A = new AnchorMacroFeature.PlayerData(this.u, this.h, this.t, this.w);
      }
   }

   public void m$5g() {
      if (this.A != null) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         AnchorMacroFeature.PlayerData var2 = this.A;
         this.A = null;
         if (this.autoSwitchBack.get()
            && var1.player == var2.player()
            && var1.world == var2.level()
            && var1.interactionManager != null
            && var1.getNetworkHandler() != null
            && var1.player.isAlive()
            && var1.player.getInventory().getSelectedSlot() == var2.fromSlot()) {
            var1.player.getInventory().setSelectedSlot(var2.toSlot());
         }
      }
   }

   private void X_void(MinecraftClient var1) {
      this.k(AnchorMacroFeature.EnumLB.RESTORE, this.autoSwitchBack.get() ? this.switchBackDelay.m$d() : 0);
      if (this.y >= this.E) {
         this.b_void(var1);
         this.k_void3();
      }
   }

   private void k(AnchorMacroFeature.EnumLB var1, int var2) {
      this.K = var1;
      AnchorMacroContract var3 = (AnchorMacroContract)SixtySevenClientMod.effect(ModuleKey.ANCHOR_MACRO);
      this.E = var3 == null ? this.y : var3.readyAt(this.y, var2);
   }

   public void clear() {
      this.A = null;
      this.k_void3();
      this.x = null;
      this.o = this.F = false;
   }

   private void k_void3() {
      this.K = AnchorMacroFeature.EnumLB.IDLE;
      this.u = null;
      this.h = null;
      this.D = null;
      this.w = this.t = -1;
      this.I = this.Z = false;
   }

   private static void k(MinecraftClient var0, String var1) {
      var0.player.sendMessage(Text.literal("Anchor Macro: " + var1), true);
   }

   private static enum EnumLB {
      IDLE,
      PLACE,
      WAIT_PLACE,
      SELECT_GLOWSTONE,
      CHARGE,
      WAIT_CHARGE,
      SELECT_TOTEM,
      DETONATE,
      WAIT_REMOVAL,
      RESTORE;
   }

   private record PlayerData(ClientPlayerEntity player, ClientWorld level, int fromSlot, int toSlot) {
   }
}
