package com.sixtyseven.legacy.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.item.Item;

public class SettingHelper6 extends SettingHelper5<List<SettingHelper6.NestedLA>> {
   private final Map<String, SettingHelper6.NestedLA> a = new LinkedHashMap<>();

   public SettingHelper6(String var1, String var2) {
      super(var1, var2, new ArrayList<>());
   }

   public SettingHelper6.NestedLA add(String var1, String var2, Item var3, boolean var4, int var5) {
      return this.add(var1, () -> var2, var3, var4, var5, "");
   }

   public SettingHelper6.NestedLA add(
      String var1, Supplier<String> var2, Item var3, boolean var4, int var5, String var6
   ) {
      SettingHelper6.NestedLA var7 = new SettingHelper6.NestedLA(var1, var2, var3, var4, var5, var6);
      this.value.add(var7);
      this.a.put(var1, var7);
      return var7;
   }

   public List<SettingHelper6.NestedLA> m$8() {
      return this.value;
   }

   public SettingHelper6.NestedLA get(String var1) {
      return this.a.get(var1);
   }

   public boolean isEnabled(String var1) {
      SettingHelper6.NestedLA var2 = this.a.get(var1);
      return var2 != null && var2.enabled.get();
   }

   public int color(String var1) {
      SettingHelper6.NestedLA var2 = this.a.get(var1);
      return var2 != null ? var2.color.get() : -1;
   }

   public int m$1b() {
      return this.value.size();
   }

   public long m$7() {
      return this.value.stream().filter(var0 -> var0.enabled.get()).count();
   }

   @Override
   public JsonElement m$1f() {
      JsonArray var2 = new JsonArray();

      for (SettingHelper6.NestedLA var4 : this.value) {
         JsonObject var5 = new JsonObject();
         var5.addProperty("key", var4.a);
         var5.addProperty("enabled", var4.enabled.get());
         if (!var4.color.m$b()) {
            var5.addProperty("color", var4.color.get());
         }

         if (!var4.k.isEmpty()) {
            var5.addProperty("name", var4.k);
         }

         var2.add(var5);
      }

      return var2;
   }

   @Override
   public void m$d(JsonElement var1) {
      if (var1 != null && var1.isJsonArray()) {
         for (JsonElement var4 : var1.getAsJsonArray()) {
            if (var4.isJsonObject()) {
               JsonObject var5 = var4.getAsJsonObject();
               if (var5.has("key")) {
                  SettingHelper6.NestedLA var6 = this.a.get(var5.get("key").getAsString());
                  if (var6 != null) {
                     if (var5.has("enabled")) {
                        var6.enabled.set(var5.get("enabled").getAsBoolean());
                     }

                     if (var5.has("color")) {
                        var6.color.set(var5.get("color").getAsInt());
                     } else {
                        var6.color.m$11();
                     }

                     var6.k = var5.has("name") ? var5.get("name").getAsString() : "";
                  }
               }
            }
         }
      }
   }

   public static final class NestedLA {
      private final String a;
      private final Supplier<String> b;
      private final Item X;
      private final String l;
      private String k = "";
      public final SettingHelper8 enabled;
      public final SettingHelper color;

      NestedLA(String var1, Supplier<String> var2, Item var3, boolean var4, int var5, String var6) {
         this.a = var1;
         this.b = var2;
         this.X = var3;
         this.l = var6;
         this.enabled = new SettingHelper8("Enabled", "Highlight this type", var4);
         this.color = new SettingHelper(var1, "Highlight color", var5);
      }

      public String key() {
         return this.a;
      }

      public String m$3() {
         return this.k.isEmpty() ? this.b.get() : this.k;
      }

      public String m$1() {
         return this.b.get();
      }

      public String m$0() {
         return this.k;
      }

      public void m$5(String var1) {
         this.k = var1 == null ? "" : var1.trim();
      }

      public Item icon() {
         return this.X;
      }

      public String m$2() {
         return this.l;
      }

      public boolean m$4(String var1) {
         return this.m$3().toLowerCase(Locale.ROOT).contains(var1) || this.a.contains(var1);
      }
   }
}
