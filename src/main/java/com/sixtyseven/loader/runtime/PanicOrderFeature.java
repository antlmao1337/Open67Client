package com.sixtyseven.loader.runtime;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.PanicOrderContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.module.setting.SettingHelper6;
import com.sixtyseven.module.setting.SettingHelper7;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

public final class PanicOrderFeature extends Keybind {
   private static final int h = 240;
   private static final int E = 2;
   private final SettingHelper5 w = this.text("Player", "", "Player name").local();
   private final SettingHelper5 D = this.text("Item", "elytra", "Item id").local();
   private final SettingHelper7 t = this.m$o("Chat Feedback", true);
   private final SettingHelper6 m = this.key("Place order", InputUtil.UNKNOWN_KEY).local();
   private PanicOrderFeature.EnumLB Z = PanicOrderFeature.EnumLB.IDLE;
   private int n;
   private int s;
   private String F;
   private ScreenHandler f;
   private Screen I;
   private ScreenHandler V;
   private String o;
   private Screen K;
   private ScreenHandler x;
   private int y;
   private int L;
   private Screen u;
   private ScreenHandler A;

   PanicOrderFeature() {
      super("Panic Order", ModuleCategory.UTILITY, "Open and fulfil an order using the configured action key.");
   }

   @Override
   public void m$46(Key var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var1.equals(this.m.get()) && var2.currentScreen == null && var2.player != null) {
         this.b(var2);
      }
   }

   @Override
   public void m$4f() {
      this.k(MinecraftClient.getInstance());
   }

   @Override
   protected void m$41() {
      this.k_void();
   }

   private void b(MinecraftClient var1) {
      if (this.Z != PanicOrderFeature.EnumLB.IDLE) {
         this.k(var1.player, "Panic Order is already running.", Formatting.YELLOW);
      } else {
         String var2 = this.D.get().trim();
         PanicOrderContract var3 = (PanicOrderContract)SixtySevenClientMod.effect(ModuleKey.PANIC_ORDER);
         String var4 = var3 == null ? null : var3.command(this.w.get().trim(), var2);
         if (var4 == null) {
            this.k(var1.player, "Set a valid player and item first.", Formatting.RED);
         } else if (!this.k(var1.player.getInventory(), var2)) {
            this.k(var1.player, "You do not have " + var2 + " in your inventory.", Formatting.RED);
         } else {
            this.F = var2;
            this.f = var1.player.currentScreenHandler;
            this.I = null;
            this.V = null;
            this.K = null;
            this.x = null;
            this.u = null;
            this.A = null;
            this.k(PanicOrderFeature.EnumLB.WAIT_ORDER_MENU);
            var1.player.networkHandler.sendChatCommand(var4);
            this.k(var1.player, "Running /" + var4, Formatting.LIGHT_PURPLE);
         }
      }
   }

   private void k(MinecraftClient var1) {
      if (this.Z != PanicOrderFeature.EnumLB.IDLE) {
         if (var1.player != null && var1.world != null && var1.interactionManager != null) {
            if (++this.n > 240) {
               this.k(var1, this.k());
            } else {
               switch (this.Z) {
                  case IDLE:
                  default:
                     break;
                  case WAIT_ORDER_MENU:
                     this.O(var1);
                     break;
                  case WAIT_ITEM_MENU:
                     this.B(var1);
                     break;
                  case WAIT_TRANSFER:
                     this.X(var1);
                     break;
                  case WAIT_CONFIRM:
                     this.a(var1);
                     break;
                  case WAIT_FINISH:
                     this.l(var1);
               }
            }
         } else {
            this.k(var1, "Panic Order stopped because you left the server.");
         }
      }
   }

   private void O(MinecraftClient var1) {
      PanicOrderFeature.ScreenData var2 = this.k_c0210618516791(var1);
      if (var2 != null && var2.menu() != this.f) {
         if (var2.screen() != this.I || var2.menu() != this.V) {
            this.I = var2.screen();
            this.V = var2.menu();
            this.s = 0;
         } else if (++this.s >= 2) {
            if (this.I.getTitle().getString().toLowerCase(Locale.ROOT).contains("order")
               && !this.V.slots.isEmpty()
               && this.k(this.V.getSlot(0).getStack(), this.F)) {
               this.k(var1, this.V, 0, SlotActionType.PICKUP);
               this.o = this.k(this.I, this.V);
               this.k(PanicOrderFeature.EnumLB.WAIT_ITEM_MENU);
            } else {
               this.k(var1, "The orders GUI has no first slot.");
            }
         }
      }
   }

   private void B(MinecraftClient var1) {
      PanicOrderFeature.ScreenData var2 = this.k_c0210618516791(var1);
      if (var2 != null) {
         boolean var3 = var2.screen() != this.I
            || var2.menu() != this.V
            || !this.k(var2.screen(), var2.menu()).equals(this.o);
         if (var3) {
            if (var2.screen() != this.K || var2.menu() != this.x) {
               this.K = var2.screen();
               this.x = var2.menu();
               this.s = 0;
            } else if (++this.s >= 2) {
               String var4 = this.K.getTitle().getString().toLowerCase(Locale.ROOT);
               if (!var4.contains("deliver") && !var4.contains("fulfil") && !var4.contains("order")) {
                  this.k(var1, "Unexpected delivery screen.");
               } else {
                  int var5 = this.k(var1.player, this.x, this.F);
                  if (var5 < 0) {
                     this.k(var1, "Could not find " + this.F + " in the open GUI inventory.");
                  } else {
                     this.y = this.k_int(var1.player.getInventory(), this.F);
                     this.L = this.X(var1.player, this.x, this.F);
                     this.k(var1, this.x, var5, SlotActionType.QUICK_MOVE);
                     this.k(PanicOrderFeature.EnumLB.WAIT_TRANSFER);
                  }
               }
            }
         }
      }
   }

   private void X(MinecraftClient var1) {
      PanicOrderFeature.ScreenData var2 = this.k_c0210618516791(var1);
      if (var2 != null && var2.menu() == this.x) {
         if (this.n >= 2) {
            int var3 = this.k_int(var1.player.getInventory(), this.F);
            int var4 = this.X(var1.player, this.x, this.F);
            if (var3 < this.y || var4 > this.L) {
               this.K.close();
               this.k(PanicOrderFeature.EnumLB.WAIT_CONFIRM);
            }
         }
      }
   }

   private void a(MinecraftClient var1) {
      PanicOrderFeature.ScreenData var2 = this.k_c0210618516791(var1);
      if (var2 != null && var2.screen() != this.K && var2.menu() != this.x) {
         if (var2.screen() != this.u || var2.menu() != this.A) {
            this.u = var2.screen();
            this.A = var2.menu();
            this.s = 0;
         } else if (++this.s >= 2) {
            if (this.u.getTitle().getString().toLowerCase(Locale.ROOT).contains("confirm")
               && this.A.slots.size() > 15
               && this.A.getSlot(15).getStack().getName().getString().toLowerCase(Locale.ROOT).contains("confirm")) {
               this.k(var1, this.A, 15, SlotActionType.PICKUP);
               this.k(PanicOrderFeature.EnumLB.WAIT_FINISH);
            } else {
               this.k(var1, "The confirm GUI has no slot 15.");
            }
         }
      }
   }

   private void l(MinecraftClient var1) {
      if (this.n >= 2) {
         this.k(var1.player, "Panic Order confirmed.", Formatting.GREEN);
         this.k_void();
      }
   }

   private PanicOrderFeature.ScreenData k_c0210618516791(MinecraftClient var1) {
      return var1.currentScreen instanceof HandledScreen var3
         ? new PanicOrderFeature.ScreenData(var3, var3.getScreenHandler())
         : null;
   }

   private void k(MinecraftClient var1, ScreenHandler var2, int var3, SlotActionType var4) {
      var1.interactionManager.clickSlot(var2.syncId, var3, 0, var4, var1.player);
   }

   private int k(ClientPlayerEntity var1, ScreenHandler var2, String var3) {
      PlayerInventory var5 = var1.getInventory();

      for (int var6 = 0; var6 < var2.slots.size(); var6++) {
         Slot var7 = var2.slots.get(var6);
         if (var7.inventory == var5 && this.k(var7.getStack(), var3)) {
            return var6;
         }
      }

      return -1;
   }

   private boolean k(PlayerInventory var1, String var2) {
      return this.k_int(var1, var2) > 0;
   }

   private int k_int(PlayerInventory var1, String var2) {
      int var4 = 0;

      for (int var5 = 0; var5 < var1.size(); var5++) {
         ItemStack var6 = var1.getStack(var5);
         if (this.k(var6, var2)) {
            var4 += var6.getCount();
         }
      }

      return var4;
   }

   private int X(ClientPlayerEntity var1, ScreenHandler var2, String var3) {
      int var5 = 0;

      for (Slot var7 : var2.slots) {
         if (var7.inventory != var1.getInventory() && this.k(var7.getStack(), var3)) {
            var5 += var7.getStack().getCount();
         }
      }

      return var5;
   }

   private boolean k(ItemStack var1, String var2) {
      if (var1.isEmpty()) {
         return false;
      } else {
         String var3 = var2.trim().toLowerCase(Locale.ROOT);
         Identifier var4 = Registries.ITEM.getId(var1.getItem());
         return var4 == null || !var4.toString().equals(var3) && !var4.getPath().equals(var3)
            ? var1.getName().getString().equalsIgnoreCase(var2.trim())
            : true;
      }
   }

   private String k(Screen var1, ScreenHandler var2) {
      StringBuilder var4 = new StringBuilder(var1.getTitle().getString())
         .append('|')
         .append(var2.slots.size())
         .append('|');
      int var5 = Math.min(var2.slots.size(), 27);

      for (int var6 = 0; var6 < var5; var6++) {
         ItemStack var7 = var2.slots.get(var6).getStack();
         if (var7.isEmpty()) {
            var4.append(';');
         } else {
            var4.append(Registries.ITEM.getId(var7.getItem()))
               .append(':')
               .append(var7.getCount())
               .append(':')
               .append(var7.getName().getString())
               .append(';');
         }
      }

      ItemStack var8 = var2.getCursorStack();
      if (!var8.isEmpty()) {
         var4.append("held=").append(Registries.ITEM.getId(var8.getItem())).append(':').append(var8.getCount());
      }

      return var4.toString();
   }

   private String k() {
      return switch (this.Z) {
         case IDLE, WAIT_FINISH -> "Panic Order timed out.";
         case WAIT_ORDER_MENU -> "Timed out waiting for the orders GUI.";
         case WAIT_ITEM_MENU -> "Timed out waiting for the item GUI.";
         case WAIT_TRANSFER -> "The item was not accepted by the order GUI.";
         case WAIT_CONFIRM -> "Timed out waiting for the confirm GUI.";
      };
   }

   private void k(MinecraftClient var1, String var2) {
      SixtysevenHelper.LOG.warn("Panic Order failed: {}", var2);
      this.k(var1.player, var2, Formatting.RED);
      this.k_void();
   }

   private void k(ClientPlayerEntity var1, String var2, Formatting var3) {
      if (var1 != null && this.t.get()) {
         var1.sendMessage(
            Text.literal("[Panic Order] ")
               .formatted(Formatting.LIGHT_PURPLE)
               .append(Text.literal(var2).formatted(var3)),
            false
         );
      }
   }

   private void k(PanicOrderFeature.EnumLB var1) {
      this.Z = var1;
      this.n = 0;
      this.s = 0;
   }

   private void k_void() {
      this.Z = PanicOrderFeature.EnumLB.IDLE;
      this.n = 0;
      this.s = 0;
      this.F = null;
      this.f = null;
      this.I = null;
      this.V = null;
      this.o = null;
      this.K = null;
      this.x = null;
      this.u = null;
      this.A = null;
   }

   private static enum EnumLB {
      IDLE,
      WAIT_ORDER_MENU,
      WAIT_ITEM_MENU,
      WAIT_TRANSFER,
      WAIT_CONFIRM,
      WAIT_FINISH;
   }

   private record ScreenData(Screen screen, ScreenHandler menu) {
   }
}
