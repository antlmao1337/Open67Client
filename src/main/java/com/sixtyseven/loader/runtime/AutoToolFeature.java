package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.AutoToolContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry.Reference;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;

final class AutoToolFeature extends Keybind {
   private final SettingHelper8 x = this.m$3p("Priority", "Fastest", "Fastest", "Fortune", "Silk Touch", "Durability");
   private final SettingHelper7 K = this.m$o("Require Correct Tool", true);
   private final SettingHelper4 s = this.number("Switch Delay", 0.0, 0.0, 10.0, 1.0, " ticks");
   private final SettingHelper7 D = this.m$o("Switch Back", true);
   private final SettingHelper4 F = this.number("Switch Back Delay", 2.0, 0.0, 20.0, 1.0, " ticks");
   private final SettingHelper7 h = this.m$o("Anti Break", true);
   private final SettingHelper4 A = this.number("Min Durability", 5.0, 1.0, 50.0, 1.0, "%");
   private final SettingHelper7 L = this.m$o("Use Swords", false);
   private final SettingHelper7 m = this.m$o("While Sneaking", true);
   private ClientPlayerEntity E;
   private int I = -1;
   private int t = -1;
   private int u;
   private int n;
   private BlockPos o;

   AutoToolFeature() {
      super("Auto Tool", ModuleCategory.UTILITY, "Select a suitable tool from the hotbar while mining.");
   }

   @Override
   protected void m$42() {
      this.k();
   }

   @Override
   protected void m$41() {
      this.k(MinecraftClient.getInstance(), true);
      this.k();
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != this.E) {
         this.k();
         this.E = var2.player;
      }

      if (!this.k(var2)) {
         this.k_void(var2);
      } else {
         BlockHitResult var3;
         label43: {
            var3 = (BlockHitResult)var2.crosshairTarget;
            if (!var3.getBlockPos().equals(this.o)) {
               this.o = var3.getBlockPos().toImmutable();
               this.u = 0;
               if (true) {
                  break label43;
               }
            }

            this.u++;
         }

         this.n = 0;
         if (this.u >= this.s.m$d()) {
            BlockState var4 = var2.world.getBlockState(var3.getBlockPos());
            if (var4.isAir()) {
               this.k_void(var2);
            } else {
               int var5 = var2.player.getInventory().getSelectedSlot();
               if (this.I >= 0 && var5 != this.t) {
                  this.X();
               }

               int var6 = this.k(var2, var4, var5);
               if (var6 >= 0 && var6 != var5) {
                  if (this.I < 0) {
                     this.I = var5;
                  }

                  var2.player.getInventory().setSelectedSlot(var6);
                  this.t = var6;
               }
            }
         }
      }
   }

   private boolean k(MinecraftClient var1) {
      return var1.player != null
         && var1.world != null
         && var1.interactionManager != null
         && var1.currentScreen == null
         && !var1.player.isSpectator()
         && var1.options.attackKey.isPressed()
         && (this.m.get() || !var1.player.isSneaking())
         && var1.crosshairTarget instanceof BlockHitResult
         && var1.crosshairTarget.getType() == Type.BLOCK;
   }

   private int k(MinecraftClient var1, BlockState var2, int var3) {
      boolean var5 = this.K.get() && var2.isToolRequired();
      int var6 = -1;
      AutoToolContract var7 = (AutoToolContract)SixtySevenClientMod.effect(ModuleKey.AUTO_TOOL);
      if (var7 == null) {
         return var3;
      } else {
         AutoToolContract.SpeedData var8 = null;

         for (int var9 = 0; var9 < 9; var9++) {
            int var10 = Math.floorMod(var3 + var9, 9);
            ItemStack var11 = var1.player.getInventory().getStack(var10);
            AutoToolContract.SpeedData var12 = this.k(var1, var11, var2, var5);
            if (var12 != null && (var8 == null || var7.better(var12, var8, this.x.get()))) {
               var8 = var12;
               var6 = var10;
            }
         }

         return var6;
      }
   }

   private AutoToolContract.SpeedData k(MinecraftClient var1, ItemStack var2, BlockState var3, boolean var4) {
      if (!var2.isEmpty() && (this.L.get() || !var2.isIn(ItemTags.SWORDS))) {
         boolean var5 = var2.isSuitableFor(var3);
         if (var4 && !var5) {
            return null;
         } else {
            float var6 = var2.getMiningSpeedMultiplier(var3);
            if (var6 <= 1.0F && !var5) {
               return null;
            } else {
               double var7 = k(var2);
               if (this.h.get() && var2.isDamageable() && var7 <= this.A.get()) {
                  return null;
               } else {
                  int var9 = k(var1, var2, Enchantments.EFFICIENCY);
                  if (var6 > 1.0F && var9 > 0) {
                     var6 += var9 * var9 + 1.0F;
                  }

                  return new AutoToolContract.SpeedData(
                     var6, var5, k(var1, var2, Enchantments.FORTUNE), k(var1, var2, Enchantments.SILK_TOUCH), var7
                  );
               }
            }
         }
      } else {
         return null;
      }
   }

   private static int k(MinecraftClient var0, ItemStack var1, RegistryKey<Enchantment> var2) {
      try {
         Reference var3 = var0.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(var2);
         return EnchantmentHelper.getLevel(var3, var1);
      } catch (RuntimeException var4) {
         return 0;
      }
   }

   private static double k(ItemStack var0) {
      return var0.isDamageable() && var0.getMaxDamage() > 0
         ? 100.0 * (var0.getMaxDamage() - var0.getDamage()) / var0.getMaxDamage()
         : 100.0;
   }

   private void k_void(MinecraftClient var1) {
      this.o = null;
      this.u = 0;
      if (this.I >= 0) {
         if (!this.D.get()) {
            this.X();
         } else {
            if (++this.n > this.F.m$d()) {
               this.k(var1, false);
            }
         }
      }
   }

   private void k(MinecraftClient var1, boolean var2) {
      if (this.I >= 0
         && var1.player == this.E
         && var1.player != null
         && var1.player.getInventory().getSelectedSlot() == this.t) {
         var1.player.getInventory().setSelectedSlot(this.I);
      }

      this.X();
      if (var2) {
         this.o = null;
         this.u = 0;
      }
   }

   private void X() {
      this.I = -1;
      this.t = -1;
      this.n = 0;
   }

   private void k() {
      this.X();
      this.o = null;
      this.u = 0;
   }

   public void clear() {
      this.k();
   }
}
