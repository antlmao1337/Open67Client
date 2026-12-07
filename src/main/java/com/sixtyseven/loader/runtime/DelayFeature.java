package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.AutoTotemContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

final class DelayFeature extends Keybind {
   private final ModuleKey m;
   private final SettingHelper4 D = this.number("Delay", 4.0, 0.0, 40.0, 1.0, " ticks");
   private final SettingHelper7 A = this.m$o("Force Totem", false);
   private final SettingHelper7 x = this.m$o("Hotbar Totem", false);
   private final SettingHelper4 h = this.number("Hotbar Slot", 1.0, 1.0, 9.0, 1.0, "");
   private final SettingHelper4 u = this.number("Hotbar Delay", 4.0, 0.0, 40.0, 1.0, " ticks");
   private InventoryScreen n;
   private final Set<Integer> E = new HashSet<>();
   private int K;
   private int F = -1;

   DelayFeature(ModuleKey var1) {
      super(
         var1.label, ModuleCategory.COMBAT, "Refill offhand and optional hotbar totems while your inventory is open."
      );
      this.m = var1;
   }

   @Override
   protected void m$41() {
      this.n = null;
      this.E.clear();
      this.K = 0;
      this.F = -1;
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.currentScreen instanceof InventoryScreen var3
         && var2.player != null
         && var2.interactionManager != null
         && !var2.player.isSpectator()
         && var2.player.currentScreenHandler == var2.player.playerScreenHandler
         && (this.m != ModuleKey.INV_TOTEM || !SixtySevenClientMod.active(ModuleKey.AUTO_TOTEM))) {
         if (this.n != var3) {
            this.m$41();
            this.n = var3;
         }

         long var13 = var2.getWindow().getHandle();
         PlayerScreenHandler var6 = var2.player.playerScreenHandler;
         if (var6.getCursorStack().isEmpty()
            && GLFW.glfwGetMouseButton(var13, 0) != 1
            && GLFW.glfwGetMouseButton(var13, 1) != 1) {
            int var7 = this.h.m$d() - 1;
            AutoTotemContract var8 = (AutoTotemContract)SixtySevenClientMod.effect(this.m);
            if (var8 != null) {
               ItemStack var9 = var2.player.getOffHandStack();
               int var10 = var8.destination(
                  var9.isOf(Items.TOTEM_OF_UNDYING),
                  var9.isEmpty(),
                  this.A.on(),
                  this.x.on(),
                  var2.player.getInventory().getStack(var7).isOf(Items.TOTEM_OF_UNDYING),
                  var7
               );
               if (var10 != this.F) {
                  this.F = var10;
                  this.K = 0;
               }

               if (var10 >= 0 && !this.E.contains(var10) && this.K++ >= (var10 == 40 ? this.D : this.u).m$d()) {
                  for (int var11 = 9; var11 < 45; var11++) {
                     Slot var12 = var6.getSlot(var11);
                     if (var11 != 36 + var10
                        && var12.getStack().isOf(Items.TOTEM_OF_UNDYING)
                        && var12.canTakeItems(var2.player)) {
                        this.E.add(var10);
                        var2.interactionManager.clickSlot(var6.syncId, var11, var10, SlotActionType.SWAP, var2.player);
                        return;
                     }
                  }
               }
            }
         } else {
            this.K = 0;
         }
      } else {
         this.m$41();
      }
   }
}
