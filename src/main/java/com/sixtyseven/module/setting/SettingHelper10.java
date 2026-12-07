package com.sixtyseven.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.sixtyseven.config.Pink;
import com.sixtyseven.render.RenderHelper;

public final class SettingHelper10 extends SettingHelper3<Integer> {
   public final boolean allowAlpha;
   private boolean a;

   public SettingHelper10(String var1, int var2, boolean var3) {
      super(var1, var2);
      this.allowAlpha = var3;
   }

   public SettingHelper10(String var1, int var2) {
      this(var1, var2, true);
   }

   public boolean chroma() {
      return this.a;
   }

   public void m$l(boolean var1) {
      if (this.a != var1) {
         this.a = var1;
         Pink.m$1();
      }
   }

   public int color() {
      if (!this.a) {
         return this.get();
      } else {
         float[] var1 = RenderHelper.m$d(this.get());
         float var2 = (float)(System.currentTimeMillis() % 6000L) / 6000.0F * 360.0F;
         return RenderHelper.m$4(var2, Math.max(0.55F, var1[1]), Math.max(0.85F, var1[2]), RenderHelper.m$0(this.get()));
      }
   }

   protected Integer sanitize(Integer var1) {
      return this.allowAlpha ? var1 : var1 | 0xFF000000;
   }

   @Override
   public boolean m$e() {
      return super.m$e() && !this.a;
   }

   @Override
   public void m$j() {
      this.a = false;
      super.m$j();
   }

   @Override
   public JsonElement m$n() {
      JsonObject var2 = new JsonObject();
      var2.add("color", new JsonPrimitive("#" + RenderHelper.m$c(this.get(), true)));
      var2.add("chroma", new JsonPrimitive(this.a));
      return var2;
   }

   @Override
   public void m$c(JsonElement var1) {
      if (var1 != null) {
         if (var1.isJsonObject()) {
            JsonObject var3 = var1.getAsJsonObject();
            Integer var4 = var3.has("color") ? RenderHelper.m$8(var3.get("color").getAsString()) : null;
            if (var4 != null) {
               this.m$k(this.sanitize(var4));
            }

            this.a = var3.has("chroma") && var3.get("chroma").getAsBoolean();
         } else if (var1.isJsonPrimitive()) {
            Integer var5 = RenderHelper.m$8(var1.getAsString());
            if (var5 != null) {
               this.m$k(this.sanitize(var5));
            }
         }
      }
   }
}
