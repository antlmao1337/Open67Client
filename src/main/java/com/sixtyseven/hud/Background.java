package com.sixtyseven.hud;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sixtyseven.config.Pink;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.render.RenderHelper2;
import net.minecraft.client.util.InputUtil;

public abstract class Background extends Keybind implements HudHelper3.CallbackLA {
   public final int icon;
   public final SettingHelper7 background;
   public float x;
   public float y;
   public int anchorX;
   public int anchorY;
   public float scale = 1.0F;
   protected float width = 40.0F;
   protected float height = 20.0F;
   private final float n;
   private final float D;
   private final int K;
   private final int F;

   @Override
   public boolean backgroundEnabled() {
      return this.background.on();
   }

   protected Background(String var1, int var2, String var3, boolean var4, int var5, int var6, float var7, float var8) {
      super(var1, ModuleCategory.HUD, var3, var4, InputUtil.UNKNOWN_KEY);
      this.icon = var2;
      this.anchorX = this.K = var5;
      this.anchorY = this.F = var6;
      this.x = this.n = var7;
      this.y = this.D = var8;
      this.background = this.m$o("Background", true);
   }

   public abstract void render(RenderHelper2 var1, boolean var2);

   public void m$5b(RenderHelper2 var1, float var2, float var3, float var4, int var5) {
      var1.icon(this.icon, var2, var3, var4, var5);
   }

   public String label() {
      return this.name;
   }

   public void m$1d(Background var1) {
      this.x = var1.x;
      this.y = var1.y;
      this.anchorX = var1.anchorX;
      this.anchorY = var1.anchorY;
      this.scale = var1.scale;
   }

   public void m$6f() {
   }

   public boolean m$1o(float var1, float var2, int var3) {
      return false;
   }

   public void m$1p(float var1, float var2) {
   }

   public void m$1q() {
   }

   public boolean m$1r(float var1, float var2, double var3) {
      return false;
   }

   public float width() {
      return this.width;
   }

   public float height() {
      return this.height;
   }

   public float m$5o() {
      return this.width * this.scale;
   }

   public float m$5n() {
      return this.height * this.scale;
   }

   public float m$3h(float var1) {
      float var2 = this.m$5o();

      return switch (this.anchorX) {
         case 0 -> this.x;
         case 1 -> var1 / 2.0F + this.x - var2 / 2.0F;
         default -> var1 - this.x - var2;
      };
   }

   public float m$6k(float var1) {
      float var2 = this.m$5n();

      return switch (this.anchorY) {
         case 0 -> this.y;
         case 1 -> var1 / 2.0F + this.y - var2 / 2.0F;
         default -> var1 - this.y - var2;
      };
   }

   public void m$4y(float var1, float var2, float var3, float var4) {
      float var5 = this.m$5o();
      float var6 = this.m$5n();
      float var7 = var1 + var5 / 2.0F;
      float var8 = var2 + var6 / 2.0F;
      this.anchorX = var7 < var3 / 3.0F ? 0 : (var7 > var3 * 2.0F / 3.0F ? 2 : 1);
      this.anchorY = var8 < var4 / 3.0F ? 0 : (var8 > var4 * 2.0F / 3.0F ? 2 : 1);

      this.x = switch (this.anchorX) {
         case 0 -> var1;
         case 1 -> var7 - var3 / 2.0F;
         default -> var3 - var1 - var5;
      };

      this.y = switch (this.anchorY) {
         case 0 -> var2;
         case 1 -> var8 - var4 / 2.0F;
         default -> var4 - var2 - var6;
      };
      Pink.m$1();
   }

   public boolean m$33(float var1, float var2) {
      return this.scale == 1.0F && this.anchorX == this.K && this.anchorY == this.F && this.x == var1 && this.y == var2;
   }

   public boolean m$9() {
      return this.anchorX == 2;
   }

   public void m$5e() {
      this.x = this.n;
      this.y = this.D;
      this.anchorX = this.K;
      this.anchorY = this.F;
      this.scale = 1.0F;
      Pink.m$1();
   }

   public boolean m$2x(Background var1) {
      return var1.x == this.n && var1.y == this.D && var1.anchorX == this.K && var1.anchorY == this.F;
   }

   public boolean m$e() {
      return this.scale == 1.0F && this.m$2x(this);
   }

   public JsonObject m$3g() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("x", this.x);
      var1.addProperty("y", this.y);
      var1.addProperty("anchorX", this.anchorX);
      var1.addProperty("anchorY", this.anchorY);
      var1.addProperty("scale", this.scale);
      return var1;
   }

   public void m$57(JsonObject var1) {
      this.x = k(var1, "x", this.x);
      this.y = k(var1, "y", this.y);
      this.anchorX = Math.clamp((long)((int)k(var1, "anchorX", this.anchorX)), 0, 2);
      this.anchorY = Math.clamp((long)((int)k(var1, "anchorY", this.anchorY)), 0, 2);
      this.scale = Math.clamp(k(var1, "scale", this.scale), 0.5F, 2.5F);
   }

   private static float k(JsonObject var0, String var1, float var2) {
      JsonElement var3 = var0.get(var1);
      if (var3 != null && var3.isJsonPrimitive()) {
         try {
            float var4 = var3.getAsFloat();
            return Float.isFinite(var4) ? var4 : var2;
         } catch (NumberFormatException var5) {
            return var2;
         }
      } else {
         return var2;
      }
   }
}
