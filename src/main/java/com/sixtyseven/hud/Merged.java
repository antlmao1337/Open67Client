package com.sixtyseven.hud;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sixtyseven.config.Pink;
import com.sixtyseven.hud.widgets.ShowIconWidget;
import com.sixtyseven.module.setting.SettingHelper3;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.RenderHelper2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public final class Merged extends Background {
   public final List<ShowIconWidget> parts = new ArrayList<>();
   public final SettingHelper8 layout;
   public final SettingHelper7 icons;
   public final SettingHelper7 labels;
   public final SettingHelper7 dividers;
   public final HudHelper4 strip = new HudHelper4();

   public Merged(List<ShowIconWidget> var1, boolean var2) {
      super("Merged", 58444, "Readouts merged into one element.", true, 0, 0, 16.0F, 16.0F);
      this.parts.addAll(var1);
      this.layout = this.m$3p("Layout", var2 ? "Column" : "Row", "Row", "Column");
      this.icons = this.m$o("Icons", true);
      this.labels = this.m$o("Labels", true);
      this.dividers = this.m$o("Dividers", true);
      this.settings.remove(this.background);
      this.settings.add(1, this.background);
   }

   public boolean column() {
      return this.layout.is("Column");
   }

   @Override
   public String label() {
      StringBuilder var2 = new StringBuilder();

      for (ShowIconWidget var4 : this.parts) {
         if (!var2.isEmpty()) {
            var2.append(" + ");
         }

         var2.append(var4.name);
      }

      return var2.toString();
   }

   @Override
   public boolean isEnabled() {
      for (ShowIconWidget var3 : this.parts) {
         if (var3.isEnabled()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void m$6j() {
      boolean var2 = !this.isEnabled();

      for (ShowIconWidget var4 : this.parts) {
         var4.m$5w(var2);
         if (false) {
            break;
         }
      }
   }

   @Override
   public void render(RenderHelper2 var1, boolean var2) {
      this.strip
         .m$0(var1, this, this.parts, this.column(), this.icons.on(), this.labels.on(), this.dividers.on(), var2);
   }

   @Override
   public void m$5e() {
      ShowIconWidget var1 = this.parts.get(0);
      var1.m$5e();
      this.m$1d(var1);
      this.scale = 1.0F;
      Pink.m$1();
   }

   @Override
   public boolean m$e() {
      return this.scale == 1.0F && this.parts.get(0).m$2x(this);
   }

   public JsonObject m$6i() {
      JsonObject var2 = this.m$3g();
      JsonArray var3 = new JsonArray();
      Iterator var4 = this.parts.iterator();

      while (true) {
         if (var4.hasNext()) {
            ShowIconWidget var5 = (ShowIconWidget)var4.next();
            var3.add(var5.name);
            if (true) {
               continue;
            }
            break;
         }

         var2.add("parts", var3);
         break;
      }

      JsonObject var7 = new JsonObject();

      for (SettingHelper3 var6 : this.settings) {
         if (var6.m$h()) {
            var7.add(var6.name, var6.m$n());
         }
      }

      var2.add("settings", var7);
      return var2;
   }

   public static @Nullable Merged m$22(
      JsonObject var0, Function<String, @Nullable ShowIconWidget> var1, List<ShowIconWidget> var2
   ) {
      ArrayList var4 = new ArrayList();
      if (var0.has("parts") && var0.get("parts").isJsonArray()) {
         for (JsonElement var6 : var0.getAsJsonArray("parts")) {
            ShowIconWidget var7 = var6.isJsonPrimitive() ? (ShowIconWidget)var1.apply(var6.getAsString()) : null;
            if (var7 != null && !var2.contains(var7) && !var4.contains(var7)) {
               var4.add(var7);
            }
         }
      }

      if (var4.size() < 2) {
         return null;
      } else {
         Merged var12 = new Merged(var4, false);
         JsonObject var13 = var0.has("settings") && var0.get("settings").isJsonObject()
            ? var0.getAsJsonObject("settings")
            : new JsonObject();

         for (SettingHelper3 var8 : var12.settings) {
            JsonElement var9 = var13.get(var8.name);

            try {
               if (var9 != null && !var9.isJsonNull()) {
                  var8.m$c(var9);
               }
            } catch (RuntimeException var11) {
               var8.m$j();
            }
         }

         var12.m$57(var0);
         return var12;
      }
   }
}
