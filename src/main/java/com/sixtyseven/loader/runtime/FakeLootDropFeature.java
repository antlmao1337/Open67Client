package com.sixtyseven.loader.runtime;

import com.google.gson.JsonElement;
import com.sixtyseven.config.Pink;
import com.sixtyseven.legacy.setting.SettingHelper9;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.FakeLootDropContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper3;
import java.util.HashMap;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public final class FakeLootDropFeature extends Keybind {
   private static FakeLootDropFeature F;
   public final LocalEquipmentRemovedFeature preview = new LocalEquipmentRemovedFeature(this);
   private static volatile FakeLootDropContract h;
   private final SettingHelper9 K = new SettingHelper9("Item Replacements", "");
   private List<SettingHelper9.SourceData> D;

   public static FakeLootDropFeature m$25() {
      return F;
   }

   FakeLootDropFeature() {
      super("Fake Loot Drop", ModuleCategory.UTILITY, "Change local item models, labels and solid block appearances.");
      F = this;
      this.<SettingHelper3<JsonElement>>add(
            new SettingHelper3<JsonElement>("Item Replacements", this.K.m$1f()) {
               @Override
               public JsonElement m$n() {
                  return FakeLootDropFeature.this.K.m$1f();
               }

               @Override
               public void m$c(JsonElement var1) {
                  FakeLootDropFeature.this.K.m$d(var1);
               }

               public JsonElement get() {
                  return FakeLootDropFeature.this.K.m$1f();
               }

               @Override
               public void m$j() {
                  FakeLootDropFeature.this.K.m$11();
                  Pink.m$1();
               }
            }
         )
         .m$r(() -> false);
      SettingHelper3 var1 = this.text("Source item", "minecraft:grass_block", "minecraft:apple").local();
      SettingHelper3 var2 = this.text("Display item", "minecraft:ancient_debris", "minecraft:diamond").local();
      this.m$2("Save replacement", "Save", false, () -> {
         Item var3 = k((String)var1.get());
         Item var4 = k((String)var2.get());
         if (var3 != Items.AIR && var4 != Items.AIR) {
            this.K.m$x(var3, var4);
            Pink.m$1();
         }
      });
      this.m$2("Remove replacement", "Remove", false, () -> {
         this.K.m$z(this.K.m$12(k((String)var1.get())));
         Pink.m$1();
      });
   }

   private static Item k(String var0) {
      Identifier var1 = Identifier.tryParse(var0.trim());
      return var1 == null ? Items.AIR : Registries.ITEM.get(var1);
   }

   private void k(FakeLootDropContract var1) {
      this.D = this.K.get();
      if (var1 != null) {
         HashMap var3 = new HashMap();

         for (SettingHelper9.SourceData var5 : this.D) {
            if (var5.enabled()) {
               var3.put(Item.getRawId(var5.source()), Item.getRawId(var5.target()));
            }
         }

         var1.configure(var3);
      }

      h = var1;
      MinecraftClient var6 = MinecraftClient.getInstance();
      if (var6.world != null) {
         var6.worldRenderer.reload();
      }
   }

   @Override
   protected void m$42() {
      this.k((FakeLootDropContract)SixtySevenClientMod.effect(ModuleKey.FAKE_LOOT_DROP));
   }

   @Override
   protected void m$41() {
      this.preview.clear();
      this.k((FakeLootDropContract)null);
   }

   @Override
   public void m$4f() {
      this.preview.m$b();
      if (this.K.get() != this.D) {
         this.k((FakeLootDropContract)SixtySevenClientMod.effect(ModuleKey.FAKE_LOOT_DROP));
      }
   }

   public static ItemStack m$1k(ItemStack var0) {
      FakeLootDropContract var1 = h;
      if (var1 != null && var0 != null && !var0.isEmpty()) {
         int var2 = Item.getRawId(var0.getItem());
         int var3 = var1.target(var2);
         return var2 == var3 ? var0 : new ItemStack(Item.byRawId(var3), var0.getCount());
      } else {
         return var0;
      }
   }

   public static BlockState m$1j(BlockState var0) {
      FakeLootDropContract var2 = h;
      if (var2 != null && var0.isOpaqueFullCube() && !var0.hasBlockEntity()) {
         int var3 = Item.getRawId(var0.getBlock().asItem());
         int var4 = var2.target(var3);
         if (var4 != var3 && Item.byRawId(var4) instanceof BlockItem var5) {
            BlockState var7 = var5.getBlock().getStateWithProperties(var0);
            return var7.isOpaqueFullCube() && !var7.hasBlockEntity() ? var7 : var0;
         } else {
            return var0;
         }
      } else {
         return var0;
      }
   }
}
