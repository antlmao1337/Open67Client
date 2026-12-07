package com.sixtyseven.fakeloot;

import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;

public final class FakelootHelper3 extends ItemEntity {
   public FakelootHelper3(ClientWorld var1, double var2, double var4, double var6, ItemStack var8) {
      super(var1, var2, var4, var6, var8);
   }

   @Override
   public boolean canMoveVoluntarily() {
      return true;
   }
}
