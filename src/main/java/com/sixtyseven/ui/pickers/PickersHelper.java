package com.sixtyseven.ui.pickers;

import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.ui.UiHelper2;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public final class PickersHelper {
   private PickersHelper() {
   }

   public static ItemStack m$0(Block var0) {
      Item var1 = var0.asItem();
      if (var1 == Items.AIR) {
         var1 = k(var0);
      }

      return var1 == Items.AIR ? ItemStack.EMPTY : new ItemStack(var1);
   }

   private static Item k(Block var0) {
      Identifier var2 = Registries.BLOCK.getId(var0);
      String var3 = var2.getPath();

      Item var4 = switch (var3) {
         case "water", "bubble_column" -> Items.WATER_BUCKET;
         case "lava" -> Items.LAVA_BUCKET;
         case "powder_snow" -> Items.POWDER_SNOW_BUCKET;
         case "fire", "soul_fire" -> Items.FLINT_AND_STEEL;
         case "nether_portal" -> Items.OBSIDIAN;
         case "end_portal" -> Items.END_PORTAL_FRAME;
         case "end_gateway" -> Items.ENDER_PEARL;
         case "moving_piston", "piston_head" -> Items.PISTON;
         case "frosted_ice" -> Items.ICE;
         case "tall_seagrass" -> Items.SEAGRASS;
         case "cave_vines", "cave_vines_plant" -> Items.GLOW_BERRIES;
         case "bamboo_sapling" -> Items.BAMBOO;
         case "big_dripleaf_stem" -> Items.BIG_DRIPLEAF;
         case "torchflower_crop" -> Items.TORCHFLOWER_SEEDS;
         case "pitcher_crop" -> Items.PITCHER_POD;
         case "candle_cake" -> Items.CANDLE;
         default -> null;
      };
      if (var4 != null) {
         return var4;
      } else {
         String var5 = var3;
         if (var3.startsWith("wall_")) {
            var5 = var3.substring("wall_".length());
         }

         var5 = var5.replace("_wall_", "_");
         if (var5.startsWith("potted_")) {
            var5 = var5.substring("potted_".length());
         }

         if (var5.startsWith("attached_")) {
            var5 = var5.substring("attached_".length());
         }

         if (var5.endsWith("_plant")) {
            var5 = var5.substring(0, var5.length() - "_plant".length());
         }

         if (var5.endsWith("_stem")) {
            var5 = var5.substring(0, var5.length() - "_stem".length()) + "_seeds";
         }

         if (var5.endsWith("_candle_cake")) {
            var5 = var5.substring(0, var5.length() - "_cake".length());
         }

         Item var8 = Registries.ITEM.getOptionalValue(Identifier.of(var2.getNamespace(), var5)).orElse(Items.AIR);
         return var8 == Items.AIR && var3.startsWith("potted_") ? Items.FLOWER_POT : var8;
      }
   }

   public static int m$1(Block var0) {
      int var1 = var0.getDefaultMapColor().color;
      if (var1 == 0) {
         return UiHelper2.accent() | 0xFF000000;
      } else {
         float[] var2 = RenderHelper.m$d(0xFF000000 | var1);
         return RenderHelper.m$4(var2[0], var2[1], Math.max(var2[2], 0.78F), 255);
      }
   }

   public static String initials(String var0) {
      StringBuilder var2 = new StringBuilder(2);

      for (String var6 : var0.split("\\s+")) {
         if (!var6.isEmpty() && var2.length() < 2) {
            var2.append(Character.toUpperCase(var6.charAt(0)));
         }
      }

      return var2.isEmpty() ? "?" : var2.toString();
   }
}
