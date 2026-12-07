package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.ArmorTrimHiderContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.equipment.trim.ArmorTrim;
import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
import net.minecraft.item.equipment.trim.ArmorTrimPattern;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import org.jspecify.annotations.Nullable;

public abstract class ArmorTrimHiderModule extends Keybind {
   private static ArmorTrimHiderModule K;
   public final SettingHelper8 mode;
   public final SettingHelper7 ownArmor;
   private DynamicRegistryManager n;
   private final List<RegistryEntry<ArmorTrimMaterial>> F = new ArrayList<>();
   private final List<RegistryEntry<ArmorTrimPattern>> h = new ArrayList<>();

   protected abstract ArmorTrimHiderContract m$1s();

   protected ArmorTrimHiderModule() {
      super("Armor Trim Hider", ModuleCategory.PLAYER, "Hides or randomises the trims on worn armor.");
      this.mode = this.m$3p("Mode", "Hide", "Hide", "Random")
         .m$5("Hide removes worn trims; Random gives every piece a random one");
      this.ownArmor = this.m$o("Own armor", true).m$5("Also change your own worn armor (F5 and inventory)");
      K = this;
   }

   public static ArmorTrimHiderModule m$25() {
      return K;
   }

   public @Nullable ArmorTrim m$3j(ItemStack var1, @Nullable ArmorTrim var2) {
      if (this.mode.is("Random")) {
         ArmorTrim var3 = this.k(var1);
         return var3 != null ? var3 : var2;
      } else {
         return null;
      }
   }

   private @Nullable ArmorTrim k(ItemStack var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.world == null) {
         return null;
      } else {
         DynamicRegistryManager var3 = var2.world.getRegistryManager();
         if (var3 != this.n) {
            this.k(var3);
         }

         if (!this.F.isEmpty() && !this.h.isEmpty()) {
            ArmorTrimHiderContract var4 = this.m$1s();
            if (var4 == null) {
               return null;
            } else {
               ArmorTrimHiderContract.MaterialData var5 = var4.select(
                  var1.getItem().getTranslationKey(), this.F.size(), this.h.size()
               );
               return new ArmorTrim(this.F.get(var5.material()), this.h.get(var5.pattern()));
            }
         } else {
            return null;
         }
      }
   }

   private void k(DynamicRegistryManager var1) {
      this.n = var1;
      this.F.clear();
      this.h.clear();

      try {
         var1.getOrThrow(RegistryKeys.TRIM_MATERIAL).streamEntries().forEach(this.F::add);
         var1.getOrThrow(RegistryKeys.TRIM_PATTERN).streamEntries().forEach(this.h::add);
      } catch (RuntimeException var3) {
         this.F.clear();
         this.h.clear();
      }
   }

   @Override
   protected void m$41() {
      this.n = null;
      this.F.clear();
      this.h.clear();
   }

   @Override
   public String m$31() {
      return this.mode.get();
   }
}
