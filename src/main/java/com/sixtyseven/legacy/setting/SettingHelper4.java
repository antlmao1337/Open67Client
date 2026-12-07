package com.sixtyseven.legacy.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sixtyseven.module.Keybind;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class SettingHelper4 extends SettingHelper5<List<SettingHelper4.NestedLA>> {
   public static final int DEFAULT_COLOR = -16711736;
   private final Map<Block, SettingHelper4.NestedLA> B = new IdentityHashMap<>();
   private final Map<Block, Integer> a = new HashMap<>();

   public SettingHelper4(String var1, String var2) {
      super(var1, var2, new ArrayList<>());
   }

   public List<SettingHelper4.NestedLA> m$1d() {
      return this.value;
   }

   public int m$1b() {
      return this.value.size();
   }

   public long m$7() {
      return this.value.stream().filter(var0 -> var0.enabled.get()).count();
   }

   public SettingHelper4.NestedLA m$9(Block var1) {
      return var1 == null ? null : this.B.get(var1);
   }

   public boolean m$s(Block var1) {
      SettingHelper4.NestedLA var2 = this.m$9(var1);
      return var2 != null && var2.enabled.get();
   }

   public SettingHelper4.NestedLA add(Block var1, boolean var2, int var3) {
      if (var1 != null && var1 != Blocks.AIR && !this.B.containsKey(var1)) {
         Identifier var4 = Registries.BLOCK.getId(var1);
         if (var4 == null) {
            return null;
         } else {
            SettingHelper4.NestedLA var5 = new SettingHelper4.NestedLA(var4, var1, var2, var3);
            this.value.add(var5);
            this.B.put(var1, var5);
            return var5;
         }
      } else {
         return null;
      }
   }

   public void m$z(SettingHelper4.NestedLA var1) {
      if (this.value.remove(var1)) {
         this.B.remove(var1.block());
      }
   }

   public void clear() {
      this.value.clear();
      this.B.clear();
   }

   public static String m$6(Block var0) {
      try {
         return var0.getName().getString();
      } catch (Throwable var3) {
         Identifier var2 = Registries.BLOCK.getId(var0);
         return var2 != null ? var2.getPath() : "block";
      }
   }

   public boolean m$15(Block var1) {
      return this.a.containsKey(var1);
   }

   public Integer m$13(Block var1) {
      return this.a.get(var1);
   }

   private void k(Block var1, boolean var2, int var3) {
      this.a.put(var1, var3);
      this.add(var1, var2, var3);
   }

   public void m$14() {
      this.clear();
      this.k(Blocks.DIAMOND_ORE, true, -16711736);
      this.k(Blocks.DEEPSLATE_DIAMOND_ORE, true, -16711736);
      this.k(Blocks.EMERALD_ORE, false, -16711868);
      this.k(Blocks.DEEPSLATE_EMERALD_ORE, false, -16711868);
      this.k(Blocks.ANCIENT_DEBRIS, true, -39356);
      this.k(Blocks.NETHER_GOLD_ORE, false, -10496);
      this.k(Blocks.GOLD_ORE, false, -10496);
      this.k(Blocks.DEEPSLATE_GOLD_ORE, false, -10496);
      this.k(Blocks.IRON_ORE, false, -3618616);
      this.k(Blocks.DEEPSLATE_IRON_ORE, false, -3618616);
      this.k(Blocks.COAL_ORE, false, -12303292);
      this.k(Blocks.DEEPSLATE_COAL_ORE, false, -12303292);
      this.k(Blocks.COPPER_ORE, false, -4689101);
      boolean var1 = false;
      this.k(Blocks.DEEPSLATE_COPPER_ORE, false, -4689101);
      this.k(Blocks.LAPIS_ORE, false, -12490271);
      this.k(Blocks.DEEPSLATE_LAPIS_ORE, false, -12490271);
      this.k(Blocks.REDSTONE_ORE, false, -65536);
      this.k(Blocks.DEEPSLATE_REDSTONE_ORE, false, -65536);
      this.k(Blocks.SPAWNER, false, -7846657);
      this.k(Blocks.END_PORTAL_FRAME, false, -12255250);
      this.k(Blocks.CHEST, true, -22016);
      if (var1) {
         int var2 = 0;
         Keybind.r = ++var2;
      }
   }

   @Override
   public JsonElement m$1f() {
      JsonArray var2 = new JsonArray();

      for (SettingHelper4.NestedLA var4 : this.value) {
         JsonObject var5 = new JsonObject();
         var5.addProperty("id", var4.id().toString());
         var5.addProperty("enabled", var4.enabled.get());
         var5.addProperty("color", var4.color.get());
         if (!var4.b.isEmpty()) {
            var5.addProperty("name", var4.b);
         }

         var2.add(var5);
      }

      return var2;
   }

   @Override
   public void m$d(JsonElement var1) {
      if (var1 != null && var1.isJsonArray()) {
         this.clear();
         Iterator var3 = var1.getAsJsonArray().iterator();

         while (true) {
            JsonObject var5;
            Identifier var6;
            while (true) {
               if (!var3.hasNext()) {
                  return;
               }

               JsonElement var4 = (JsonElement)var3.next();
               if (var4.isJsonObject()) {
                  var5 = var4.getAsJsonObject();
                  if (var5.has("id")) {
                     try {
                        var6 = Identifier.of(var5.get("id").getAsString());
                        break;
                     } catch (Exception var11) {
                     }
                  }
               }
            }

            Block var7 = Registries.BLOCK.get(var6);
            if (var7 != null && var7 != Blocks.AIR) {
               boolean var8 = !var5.has("enabled") || var5.get("enabled").getAsBoolean();
               int var9 = var5.has("color") ? var5.get("color").getAsInt() : -16711736;
               SettingHelper4.NestedLA var10 = this.add(var7, var8, var9);
               if (var10 != null && var5.has("name")) {
                  var10.m$2(var5.get("name").getAsString());
               }
            }
         }
      }
   }

   public static final class NestedLA {
      private final Identifier X;
      private final Block k;
      private String b = "";
      public final SettingHelper8 enabled;
      public final SettingHelper color;

      NestedLA(Identifier var1, Block var2, boolean var3, int var4) {
         this.X = var1;
         this.k = var2;
         this.enabled = new SettingHelper8("Enabled", "Highlight this block", var3);
         this.color = new SettingHelper(var1.getPath(), "Highlight color", var4);
      }

      public Identifier id() {
         return this.X;
      }

      public Block block() {
         return this.k;
      }

      public String m$1() {
         return this.b.isEmpty() ? SettingHelper4.m$6(this.k) : this.b;
      }

      public String m$0() {
         return this.b;
      }

      public void m$2(String var1) {
         this.b = var1 == null ? "" : var1.trim();
      }
   }
}
