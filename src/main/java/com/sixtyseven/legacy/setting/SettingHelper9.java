package com.sixtyseven.legacy.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public final class SettingHelper9 extends SettingHelper5<List<SettingHelper9.SourceData>> {
   private volatile Map<Item, Item> a = Map.of();
   private Map<Item, SettingHelper9.SourceData> B = Map.of();

   public SettingHelper9(String var1, String var2) {
      super(var1, var2, List.of(new SettingHelper9.SourceData(Items.GRASS_BLOCK, Items.ANCIENT_DEBRIS, true)));
      this.set(this.defaultValue);
   }

   public void set(List<SettingHelper9.SourceData> var1) {
      if (var1 != null) {
         LinkedHashMap var3 = new LinkedHashMap();

         for (SettingHelper9.SourceData var5 : var1) {
            if (var5 != null && k(var5.source()) && k(var5.target())) {
               var3.put(var5.source(), var5);
            }
         }

         this.value = List.copyOf(var3.values());
         this.B = Map.copyOf(var3);
         LinkedHashMap var7 = new LinkedHashMap();

         for (SettingHelper9.SourceData var6 : this.value) {
            if (var6.enabled() && var6.source() != var6.target()) {
               var7.put(var6.source(), var6.target());
            }
         }

         this.a = Map.copyOf(var7);
      }
   }

   public Item m$1c(Item var1) {
      return this.a.get(var1);
   }

   public int m$0() {
      return this.a.size();
   }

   public SettingHelper9.SourceData m$12(Item var1) {
      return this.B.get(var1);
   }

   public void m$x(Item var1, Item var2) {
      var var3 = new ArrayList<>(this.value);
      var3.removeIf(var1x -> var1x.source() == var1);
      var3.add(new SettingHelper9.SourceData(var1, var2, true));
      this.set(var3);
   }

   public void m$1h(SettingHelper9.SourceData var1, SettingHelper9.SourceData var2) {
      var var3 = new ArrayList<>(this.value);
      int var4 = var3.indexOf(var1);
      if (var4 >= 0) {
         var3.set(var4, var2);
         var3.removeIf(var1x -> var1x != var2 && var1x.source() == var2.source());
         this.set(var3);
      }
   }

   public void m$z(SettingHelper9.SourceData var1) {
      var var2 = new ArrayList<>(this.value);
      var2.remove(var1);
      this.set(var2);
   }

   @Override
   public void m$11() {
      this.set(this.defaultValue);
   }

   @Override
   public JsonElement m$1f() {
      JsonArray var2 = new JsonArray();

      for (SettingHelper9.SourceData var4 : this.value) {
         JsonObject var5 = new JsonObject();
         var5.addProperty("source", Registries.ITEM.getId(var4.source()).toString());
         var5.addProperty("target", Registries.ITEM.getId(var4.target()).toString());
         var5.addProperty("enabled", var4.enabled());
         var2.add(var5);
      }

      return var2;
   }

   @Override
   public void m$d(JsonElement var1) {
      if (var1 != null && var1.isJsonArray()) {
         ArrayList var3 = new ArrayList();

         for (JsonElement var5 : var1.getAsJsonArray()) {
            try {
               JsonObject var6 = var5.getAsJsonObject();
               Item var7 = Registries.ITEM.get(Identifier.of(var6.get("source").getAsString()));
               Item var8 = Registries.ITEM.get(Identifier.of(var6.get("target").getAsString()));
               if (k(var7) && k(var8)) {
                  var3.add(
                     new SettingHelper9.SourceData(
                        var7, var8, !var6.has("enabled") || var6.get("enabled").getAsBoolean()
                     )
                  );
               }
            } catch (RuntimeException var9) {
            }
         }

         this.set(var3);
      }
   }

   private static boolean k(Item var0) {
      return var0 != null && var0 != Items.AIR;
   }

   public record SourceData(Item source, Item target, boolean enabled) {
   }
}
