package com.sixtyseven.hud.widgets;

import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.HudHelper2;
import com.sixtyseven.hud.HudHelper4;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.render.RenderHelper2;
import java.util.List;
import java.util.function.Supplier;

public class ShowIconWidget extends Background {
   private final Supplier<String> I;
   private final Supplier<String> E;
   private final SettingHelper7 u;
   private final SettingHelper7 m;
   private final SettingHelper10 t;
   private final List<ShowIconWidget> s = List.of(this);
   public final HudHelper4 strip = new HudHelper4();

   public ShowIconWidget(
      String var1,
      int var2,
      String var3,
      boolean var4,
      int var5,
      int var6,
      float var7,
      float var8,
      String var9,
      Supplier<String> var10
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, () -> var9, var10);
   }

   public ShowIconWidget(
      String var1,
      int var2,
      String var3,
      boolean var4,
      int var5,
      int var6,
      float var7,
      float var8,
      Supplier<String> var9,
      Supplier<String> var10
   ) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
      this.I = var10;
      this.E = var9;
      this.u = this.m$o("Show icon", false);
      this.m = this.m$o("Show label", true);
      this.t = this.color("Text color", -790792);
   }

   protected final void m$1m() {
      this.settings.remove(this.u);
      this.settings.remove(this.m);
      this.settings.remove(this.t);
   }

   public void m$13() {
      this.u.set(false);
      if (this.t.get() == -723722) {
         this.t.set(-790792);
      }
   }

   @Override
   public void render(RenderHelper2 var1, boolean var2) {
      this.strip.m$0(var1, this, this.s, false, true, true, true, var2);
   }

   public float m$4q(RenderHelper2 var1, boolean var2, boolean var3) {
      return HudHelper2.width(var1, this.I.get(), var3 && this.m.on() ? this.E.get() : "", var2 && this.u.on());
   }

   public void m$1l(RenderHelper2 var1, float var2, float var3, float var4, boolean var5, boolean var6) {
      HudHelper2.m$0(
         var1,
         var2,
         var3,
         var4,
         var5 && this.u.on(),
         this.icon,
         this.I.get(),
         var6 && this.m.on() ? this.E.get() : "",
         this.t.color()
      );
   }
}
