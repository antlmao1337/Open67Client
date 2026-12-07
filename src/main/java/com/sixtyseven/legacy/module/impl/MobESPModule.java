package com.sixtyseven.legacy.module.impl;

import com.sixtyseven.config.Imported;
import com.sixtyseven.legacy.module.Keybind;
import com.sixtyseven.legacy.module.LegacyCategory;
import com.sixtyseven.legacy.setting.SettingHelper;
import com.sixtyseven.legacy.setting.SettingHelper6;
import com.sixtyseven.legacy.setting.SettingHelper8;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;

public class MobESPModule extends Keybind {
   public final SettingHelper6 mobs = this.m$5(new SettingHelper6("Mobs", "Which mobs to highlight, and in what color"));
   public final SettingHelper hostile = this.m$5(
      new SettingHelper("Hostile", "Color of the hostile mobs without one of their own", -45715)
   );
   public final SettingHelper passive = this.m$5(
      new SettingHelper("Passive", "Color of the passive mobs without one of their own", -12654960)
   );
   public final SettingHelper8 tracers = this.m$5(
      new SettingHelper8("Tracers", "Thin lines from the crosshair to nearby mobs", false)
   );
   private final SettingHelper8 x = this.m$5(new SettingHelper8("Passive Too", "Include passive mobs", false));
   private final Map<EntityType<?>, SettingHelper6.NestedLA> D = new IdentityHashMap<>();

   public MobESPModule() {
      super("MobESP", "Highlights your chosen mobs through walls", LegacyCategory.RENDER);
      this.x.m$1i(() -> false);

      for (EntityType var3 : Registries.ENTITY_TYPE) {
         Item var4 = k(var3);
         if (var4 != null) {
            this.k(var3, var4);
         }
      }
   }

   private static Item k(EntityType<?> var0) {
      SpawnEggItem var1 = SpawnEggItem.forEntity(var0);
      if (var1 != null) {
         return var1;
      } else if (var0 == EntityType.GIANT) {
         return Items.ZOMBIE_SPAWN_EGG;
      } else {
         return var0 == EntityType.ILLUSIONER ? Items.PILLAGER_SPAWN_EGG : null;
      }
   }

   private void k(EntityType<?> var1, Item var2) {
      boolean var3 = var1.getSpawnGroup() == SpawnGroup.MONSTER;
      String var4 = Registries.ENTITY_TYPE.getId(var1).toString();
      SettingHelper6.NestedLA var5 = this.mobs
         .add(
            var4,
            () -> var1.getName().getString(),
            var2,
            var3,
            var3 ? this.hostile.get() : this.passive.get(),
            var3 ? "hostile monster" : "passive"
         );
      var5.color.m$a(var3 ? this.hostile : this.passive);
      this.D.put(var1, var5);
   }

   public SettingHelper6.NestedLA m$1v(EntityType<?> var1) {
      return this.D.get(var1);
   }

   @Override
   public void m$4f() {
      if (this.x.get()) {
         this.x.set(false);

         for (Entry var3 : this.D.entrySet()) {
            if (((EntityType)var3.getKey()).getSpawnGroup() != SpawnGroup.MONSTER) {
               ((SettingHelper6.NestedLA)var3.getValue()).enabled.set(true);
            }
         }

         Imported.m$d();
      }
   }
}
