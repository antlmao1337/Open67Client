package com.sixtyseven.fakeloot;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Identifier;

public final class FakelootHelper5 extends ScreenHandler {
   private final Manual b;
   private final int X;
   private final int l;
   private final boolean k;

   public FakelootHelper5(final Manual var1, final Manual.NestedLA var2) {
      super(ScreenHandlerType.GENERIC_3X3, -67);
      this.b = var1;
      this.X = var1.m$b();
      this.l = 9;
      this.k = var2 != null;
      if (var2 != null) {
         int var4 = 0;

         while (var4 < 9) {
            final int slot = var4;
            this.addSlot(new Slot(var2.items, slot, 62 + slot % 3 * 18, 17 + slot / 3 * 18) {
               @Override
               public boolean canTakeItems(PlayerEntity playerEntity) {
                  return var1.m$g(var2, slot) > 0;
               }

               @Override
               public boolean canInsert(ItemStack stack) {
                  return var1.m$3(var2, slot, stack);
               }

               @Override
               public int getMaxItemCount(ItemStack stack) {
                  return Math.min(super.getMaxItemCount(stack), var1.m$g(var2, slot));
               }
            });
            var4++;
            if (false) {
               break;
            }
         }
      } else {
         this.X(0, 154, 28);
         int var7 = 0;

         while (var7 < 4) {
            this.X(var7 + 1, 98 + var7 % 2 * 18, 18 + var7 / 2 * 18);
            var7++;
            if (false) {
               break;
            }
         }

         for (int var8 = 0; var8 < 4; var8++) {
            this.X(var8 + 5, 8, 8 + var8 * 18);
         }
      }

      byte var9 = 84;

      for (int var5 = 0; var5 < 3; var5++) {
         int var6 = 0;

         while (var6 < 9) {
            this.k(var6 + (var5 + 1) * 9, 8 + var6 * 18, var9 + var5 * 18);
            var6++;
            if (false) {
               break;
            }
         }
      }

      int var10 = 0;

      while (var10 < 9) {
         this.k(var10, 8 + var10 * 18, var9 + 58);
         var10++;
         if (false) {
            break;
         }
      }

      if (var2 == null) {
         this.X(45, 77, 62);
      }

      this.setCursorStack(var1.m$6());
   }

   private void X(int var1, int var2, int var3) {
      final Slot var4 = MinecraftClient.getInstance().player.playerScreenHandler.getSlot(var1);
      this.addSlot(new Slot(new SimpleInventory(1), 0, var2, var3) {
         @Override
         public ItemStack getStack() {
            return var4.getStack().copy();
         }

         @Override
         public Identifier getBackgroundSprite() {
            return var4.getBackgroundSprite();
         }

         @Override
         public boolean canTakeItems(PlayerEntity playerEntity) {
            return false;
         }

         @Override
         public boolean canInsert(ItemStack stack) {
            return false;
         }
      });
   }

   private void k(final int var1, int var2, int var3) {
      this.addSlot(
         new Slot(this.b.bag, var1, var2, var3) {
            @Override
            public ItemStack getStack() {
               ItemStack var1x = super.getStack();
               return var1x.isEmpty()
                  ? MinecraftClient.getInstance().player.getInventory().getStack(var1).copy()
                  : var1x;
            }

            @Override
            public boolean canTakeItems(PlayerEntity playerEntity) {
               return !FakelootHelper5.this.b.bag.getStack(var1).isEmpty();
            }

            @Override
            public boolean canInsert(ItemStack stack) {
               return MinecraftClient.getInstance().player.getInventory().getStack(var1).isEmpty()
                  || !FakelootHelper5.this.b.bag.getStack(var1).isEmpty();
            }
         }
      );
   }

   @Override
   public boolean canUse(PlayerEntity player) {
      return this.X == this.b.m$b();
   }

   @Override
   public void onSlotClick(int slotIndex, int button, SlotActionType actionType, PlayerEntity player) {
      if (this.canUse(player)
         && actionType != SlotActionType.THROW
         && actionType != SlotActionType.CLONE
         && (slotIndex >= 0 || actionType == SlotActionType.QUICK_CRAFT)
         && slotIndex < this.slots.size()) {
         if (actionType == SlotActionType.SWAP) {
            this.k(slotIndex, button, player);
            this.b.m$e(this.getCursorStack(), this.X);
         } else if (slotIndex < 0
            || actionType != SlotActionType.PICKUP
            || this.slots.get(slotIndex).canTakeItems(player)
            || this.slots.get(slotIndex).canInsert(this.getCursorStack())) {
            super.onSlotClick(slotIndex, button, actionType, player);
            this.b.m$e(this.getCursorStack(), this.X);
         }
      }
   }

   private void k(int var1, int var2, PlayerEntity var3) {
      if (var1 >= 0 && var2 >= 0 && var2 < 9 && this.getCursorStack().isEmpty()) {
         Slot var4 = this.slots.get(var1);
         if (var4.inventory != this.b.bag || var4.getIndex() != var2) {
            ItemStack var5 = this.b.bag.getStack(var2);
            ItemStack var6 = var4.getStack();
            if ((var6.isEmpty() || var4.canTakeItems(var3) && var3.getInventory().getStack(var2).isEmpty())
               && (var5.isEmpty() || var4.canInsert(var5) && var5.getCount() <= var4.getMaxItemCount(var5))) {
               var4.setStackNoCallbacks(var5.copy());
               this.b.bag.setStack(var2, var6.copy());
            }
         }
      }
   }

   @Override
   public ItemStack quickMove(PlayerEntity player, int slot) {
      if (slot >= this.l && slot < 45) {
         Slot var4 = this.slots.get(slot);
         if (!var4.canTakeItems(player)) {
            return ItemStack.EMPTY;
         } else {
            ItemStack var5 = var4.getStack();
            ItemStack var6 = var5.copy();
            int var7 = this.k ? 0 : (slot < 36 ? 36 : 9);
            int var8 = this.k ? 9 : (slot < 36 ? 45 : 36);
            if (!this.k(var5, var7, var8)) {
               return ItemStack.EMPTY;
            } else {
               if (var5.isEmpty()) {
                  var4.setStackNoCallbacks(ItemStack.EMPTY);
               } else {
                  var4.markDirty();
               }

               return var6;
            }
         }
      } else {
         return ItemStack.EMPTY;
      }
   }

   private boolean k(ItemStack var1, int var2, int var3) {
      int var5 = var1.getCount();

      for (int var6 = var2; var6 < var3 && !var1.isEmpty(); var6++) {
         Slot var7 = this.slots.get(var6);
         ItemStack var8 = var7.getStack();
         if (var7.canInsert(var1) && !var8.isEmpty() && ItemStack.areItemsAndComponentsEqual(var8, var1)) {
            int var9 = Math.min(var1.getCount(), Math.max(0, var7.getMaxItemCount(var1) - var8.getCount()));
            var8.increment(var9);
            var1.decrement(var9);
            var7.markDirty();
         }
      }

      for (int var10 = var2; var10 < var3 && !var1.isEmpty(); var10++) {
         Slot var11 = this.slots.get(var10);
         if (!var11.hasStack() && var11.canInsert(var1)) {
            var11.setStackNoCallbacks(var1.split(Math.min(var1.getCount(), var11.getMaxItemCount(var1))));
         }
      }

      return var1.getCount() < var5;
   }

   @Override
   public void onClosed(PlayerEntity player) {
      this.b.m$e(this.getCursorStack(), this.X);
   }
}
