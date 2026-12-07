package com.sixtyseven.legacy.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public final class UnknownItem extends SettingHelper5<Item> {
   public UnknownItem(String var1, String var2, Item var3) {
      super(var1, var2, var3 != null && var3 != Items.AIR ? var3 : Items.STONE);
   }

   public String m$6() {
      try {
         return this.value.getName().getString();
      } catch (Throwable var3) {
         Identifier var2 = Registries.ITEM.getId(this.value);
         return var2 == null ? "Unknown item" : var2.getPath();
      }
   }

   public void set(Item var1) {
      if (var1 != null && var1 != Items.AIR) {
         super.set(var1);
      }
   }

   @Override
   public JsonElement m$1f() {
      Identifier var1 = Registries.ITEM.getId(this.value);
      return new JsonPrimitive(var1 == null ? "minecraft:stone" : var1.toString());
   }

   @Override
   public void m$d(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         try {
            Identifier var2 = Identifier.of(var1.getAsString());
            Item var3 = Registries.ITEM.get(var2);
            if (var3 != Items.AIR) {
               this.set(var3);
            }
         } catch (RuntimeException var4) {
         }
      }
   }
}
