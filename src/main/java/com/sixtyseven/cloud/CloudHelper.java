package com.sixtyseven.cloud;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sixtyseven.config.ConfigHelper;
import com.sixtyseven.config.Imported;
import com.sixtyseven.module.Keybind;
import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;

public final class CloudHelper {
   public String id = "";
   public String code = "";
   public String name = "";
   public String description = "";
   public String author = "";
   public String server = "";
   public int likes;
   public int uses;
   public long updated;
   public JsonObject config = new JsonObject();
   public @Nullable String serverIcon;
   public @Nullable String source;
   public transient boolean partial;

   public boolean mine() {
      return this.source != null;
   }

   public boolean m$2() {
      return this.server != null && !this.server.isBlank();
   }

   public List<String> m$1() {
      ArrayList var2 = new ArrayList();
      JsonObject var3 = this.config != null && this.config.has("modules") && this.config.get("modules").isJsonObject()
         ? this.config.getAsJsonObject("modules")
         : null;
      if (var3 == null) {
         return var2;
      } else {
         for (Keybind var5 : ConfigHelper.modules()) {
            JsonElement var6 = Imported.m$g(var3, var5);
            if (var6 != null && var6.isJsonObject() && var6.getAsJsonObject().has("enabled")) {
               JsonElement var7 = var6.getAsJsonObject().get("enabled");
               if (var7.isJsonPrimitive() && var7.getAsJsonPrimitive().isBoolean() && var7.getAsBoolean()) {
                  var2.add(var5.name);
               }
            }
         }

         return var2;
      }
   }

   public CloudHelper m$0() {
      CloudHelper var3 = new CloudHelper();
      var3.id = this.id;
      var3.code = this.code;
      var3.partial = this.partial;
      var3.name = this.name;
      var3.description = this.description;
      var3.author = this.author;
      var3.server = this.server;
      var3.likes = this.likes;
      var3.uses = this.uses;
      var3.updated = this.updated;
      var3.config = this.config == null ? new JsonObject() : this.config.deepCopy();
      var3.serverIcon = this.serverIcon;
      var3.source = this.source;
      return var3;
   }
}
