package com.sixtyseven.hud.widgets;

import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.loader.contracts.InventoryContract;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public abstract class InventoryWidget extends Background {
   private static final float E = 36.0F;
   private final SettingHelper7 m = this.m$o("Hide when empty", true);
   private final SettingHelper7 u = this.m$o("Item counts", true);

   protected abstract InventoryContract m$1s();

   protected InventoryWidget() {
      super(
         "Inventory",
         58056,
         "The 27 slots above your hotbar, without opening the inventory.",
         false,
         2,
         2,
         16.0F,
         96.0F
      );
   }

   @Override
   public void render(RenderHelper2 var1, boolean var2) {
      InventoryContract var4 = this.m$1s();
      if (var4 == null) {
         this.width = this.height = 0.0F;
      } else {
         MinecraftClient var5 = MinecraftClient.getInstance();
         ItemStack[] var6 = new ItemStack[27];
         boolean var7 = false;
         int var8 = 0;

         while (var8 < 27) {
            var6[var8] = var5.player != null
               ? var5.player.getInventory().getStack(var4.sourceSlot(var8))
               : ItemStack.EMPTY;
            var7 |= !var6[var8].isEmpty();
            var8++;
            if (false) {
               break;
            }
         }

         if (!var7 && var2) {
            var6[0] = new ItemStack(Items.GRASS_BLOCK, 64);
            var6[2] = new ItemStack(Items.ENDER_PEARL, 16);
            var6[3] = new ItemStack(Items.GOLDEN_APPLE, 3);
            var6[5] = new ItemStack(Items.ARROW, 37);
            var6[6] = new ItemStack(Items.COBBLESTONE, 48);
            var6[8] = new ItemStack(Items.COOKED_BEEF, 22);
            var6[10] = new ItemStack(Items.OAK_PLANKS, 64);
            var6[13] = new ItemStack(Items.TORCH, 52);
            var6[15] = new ItemStack(Items.BOW);
            var6[19] = new ItemStack(Items.IRON_PICKAXE);
            var6[22] = new ItemStack(Items.WATER_BUCKET);
            var6[25] = new ItemStack(Items.GOLDEN_APPLE, 1);
            var7 = true;
         }

         this.width = var4.width();
         this.height = var4.height(!var7, this.m.on());
         if (this.height != 0.0F) {
            HudHelper3.m$1(var1, this, 0.0F, 0.0F, this.width, this.height, 10.0F);

            for (int var13 = 0; var13 < 27; var13++) {
               float var9 = var4.x(var13);
               float var10 = var4.y(var13);
               HudHelper3.m$9(var1, var9, var10, 36.0F, 36.0F, 6.0F);
               ItemStack var11 = var6[var13];
               if (!var11.isEmpty()) {
                  var1.m$f(var11, var9 + 18.0F, var10 + 18.0F, 32.0F);
                  if (this.u.on() && var11.getCount() > 1) {
                     HudHelper3.m$8(
                        var1,
                        InterRegular.BOLD,
                        String.valueOf(var11.getCount()),
                        var9 + 36.0F - 3.0F,
                        var10 + 36.0F - 7.0F,
                        11.5F,
                        -1
                     );
                  }

                  if (var11.isDamageable() && var11.isDamaged()) {
                     float var12 = var4.durability(var11.getDamage(), var11.getMaxDamage());
                     var1.m$p(var9 + 6.0F, var10 + 36.0F - 5.0F, 24.0F, 2.5F, 1.25F, 1073741824);
                     var1.m$p(var9 + 6.0F, var10 + 36.0F - 5.0F, 24.0F * var12, 2.5F, 1.25F, HudHelper3.m$2(var12));
                  }
               }
            }
         }
      }
   }
}
