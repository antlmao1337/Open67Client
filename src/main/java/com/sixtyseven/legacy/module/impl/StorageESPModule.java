package com.sixtyseven.legacy.module.impl;

import com.sixtyseven.legacy.module.Keybind;
import com.sixtyseven.legacy.module.LegacyCategory;
import com.sixtyseven.legacy.render.Full3;
import com.sixtyseven.legacy.setting.SettingHelper3;
import com.sixtyseven.legacy.setting.SettingHelper6;
import com.sixtyseven.legacy.setting.SettingHelper7;
import com.sixtyseven.legacy.setting.SettingHelper8;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class StorageESPModule extends Keybind {
   public final SettingHelper7 mode = this.m$5(
      new SettingHelper7("Mode", "Box style — hollow outline or translucent fill", "Outline", "Outline", "Full")
   );
   public final SettingHelper3 range = this.m$5(
      new SettingHelper3("Range", "Max distance a container is highlighted", 128.0, 16.0, 256.0, 8.0)
   );
   public final SettingHelper3 maxYLevel = this.m$5(
      new SettingHelper3("Max Y Level", "Only scan containers at or below this Y level", 319.0, -64.0, 319.0, 1.0)
   );
   public final SettingHelper3 highlightAlpha = this.m$5(
      new SettingHelper3("Highlight Alpha", "Box opacity (0-255)", 200.0, 0.0, 255.0, 1.0)
   );
   public final SettingHelper8 tracers = this.m$5(
      new SettingHelper8("Tracers", "Thin lines from the crosshair to nearby containers", false)
   );
   public final SettingHelper6 containers = this.m$5(
      new SettingHelper6("Containers", "Which container types to highlight")
   );
   public final SettingHelper8 hideOpened;
   private final Set<Long> D = new HashSet<>();

   public StorageESPModule() {
      super("StorageESP", "Highlights chests, barrels, shulkers", LegacyCategory.RENDER);

      for (StorageESPModule.EnumLA var5 : StorageESPModule.EnumLA.values()) {
         this.containers.add(var5.key, var5.label, var5.icon, var5.defaultEnabled, var5.defaultColor);
         if (false) {
            break;
         }
      }

      this.hideOpened = this.m$5(
         new SettingHelper8("Hide Opened", "Don't highlight containers you've already opened", false)
      );
   }

   public boolean m$39(StorageESPModule.EnumLA var1) {
      return this.containers.isEnabled(var1.key);
   }

   public int m$17(StorageESPModule.EnumLA var1) {
      return this.containers.color(var1.key);
   }

   public boolean m$2s() {
      return this.hideOpened.get();
   }

   public boolean m$34(int var1, int var2, int var3) {
      return !this.D.isEmpty() && this.D.contains(BlockPos.asLong(var1, var2, var3));
   }

   public void m$6l(BlockPos var1) {
      if (var1 != null) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2.world != null) {
            this.D.add(var1.asLong());
            BlockEntity var3 = var2.world.getBlockEntity(var1);
            if (var3 instanceof ChestBlockEntity) {
               BlockState var4 = var2.world.getBlockState(var1);
               if (var4.getBlock() instanceof ChestBlock) {
                  ChestType var5 = var4.get(ChestBlock.CHEST_TYPE);
                  if (var5 != ChestType.SINGLE) {
                     Direction var6 = var4.get(ChestBlock.FACING);
                     BlockPos var7 = var1.offset(
                        var5 == ChestType.LEFT ? var6.rotateYClockwise() : var6.rotateYCounterclockwise()
                     );
                     this.D.add(var7.asLong());
                  }
               }
            }
         }
      }
   }

   @Override
   protected void m$42() {
      this.m$14();
   }

   public void m$14() {
      this.D.clear();
      Full3.clear();
   }

   @Override
   public void m$4f() {
      Full3.m$2(this);
   }

   @Override
   protected void m$41() {
      Full3.clear();
   }

   public static enum EnumLA {
      CHEST("chest", "Chest", Items.CHEST, -22016, true),
      TRAPPED("trapped", "Trapped Chest", Items.TRAPPED_CHEST, -65536, true),
      ENDER("ender", "Ender Chest", Items.ENDER_CHEST, -8912641, true),
      SHULKER("shulker", "Shulker Box", Items.SHULKER_BOX, -47873, true),
      BARREL("barrel", "Barrel", Items.BARREL, -7842560, true),
      SPAWNER("spawner", "Spawner", Items.SPAWNER, -16711936, true),
      HOPPER("hopper", "Hopper", Items.HOPPER, -7829368, false),
      FURNACE("furnace", "Furnace", Items.FURNACE, -7566196, false);

      final String key;
      final String label;
      final Item icon;
      final int defaultColor;
      final boolean defaultEnabled;

      private EnumLA(String var3, String var4, Item var5, int var6, boolean var7) {
         this.key = var3;
         this.label = var4;
         this.icon = var5;
         this.defaultColor = var6;
         this.defaultEnabled = var7;
      }
   }
}
