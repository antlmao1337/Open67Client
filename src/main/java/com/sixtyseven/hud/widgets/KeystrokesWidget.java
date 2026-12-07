package com.sixtyseven.hud.widgets;

import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.HudHelper;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.loader.contracts.KeystrokesContract;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;

public abstract class KeystrokesWidget extends Background implements KeystrokesContract.CallbackLA {
   private RenderHelper2 A;
   private final SettingHelper7 u;
   private final SettingHelper7 t;
   private final SettingHelper7 m;
   private final ComponentsHelper2[] E = new ComponentsHelper2[7];

   protected KeystrokesWidget() {
      super("Keystrokes", 57988, "Shows your movement keys and clicks.", true, 0, 1, 16.0F, 0.0F);
      this.width = 84.0F;
      this.height = 102.6F;
      this.u = this.m$o("Show mouse", true);
      this.t = this.m$o("Show CPS", true);
      this.m = this.m$o("Show space bar", true);
      int var2 = 0;

      while (var2 < this.E.length) {
         this.E[var2] = new ComponentsHelper2(40.0F, 12.0F);
         var2++;
         if (false) {
            break;
         }
      }
   }

   protected abstract KeystrokesContract m$4p();

   @Override
   public void render(RenderHelper2 var1, boolean var2) {
      KeystrokesContract var3 = this.m$4p();
      if (var3 == null) {
         var1.m$14(InterRegular.MEDIUM, this.name, this.width / 2.0F, 14.0F, 11.5F, -6515539);
      } else {
         this.A = var1;

         try {
            boolean var4 = this.u.on() && this.t.on();
            this.height = var3.draw(
               this, this.u.on(), this.t.on(), this.m.on(), var4 ? HudHelper.m$1() : 0, var4 ? HudHelper.m$3() : 0
            );
         } finally {
            this.A = null;
         }
      }
   }

   @Override
   public void drawKey(int var1, String var2, float var3, float var4, float var5, float var6) {
      GameOptions var7 = MinecraftClient.getInstance().options;

      boolean var8 = switch (var1) {
         case 0 -> var7.forwardKey.isPressed();
         case 1 -> var7.leftKey.isPressed();
         case 2 -> var7.backKey.isPressed();
         case 3 -> var7.rightKey.isPressed();
         case 4, 5 -> HudHelper.m$0(var1 - 4);
         case 6 -> var7.jumpKey.isPressed();
         default -> false;
      };
      float var9 = this.k(this.A, var1, var2, var3, var4, var5, var6, var8);
      if (var1 == 6) {
         this.A
            .m$p(
               var5 * 0.25F, var4 + var6 / 2.0F - 1.25F, var5 * 0.5F, 2.5F, 1.25F, RenderHelper.m$6(this.k(), -1, var9)
            );
      }
   }

   private int k() {
      return HudHelper3.m$0(this) ? -9344641 : -790792;
   }

   private float k(
      RenderHelper2 var1, int var2, String var3, float var4, float var5, float var6, float var7, boolean var8
   ) {
      float var9 = this.E[var2].m$0(var8, var1.dt);
      var1.m$m();
      if (var9 > 0.01F) {
         var1.m$3();
         var1.scale(1.0F - 0.06F * var9, var4 + var6 / 2.0F, var5 + var7 / 2.0F);
      }

      if (HudHelper3.m$0(this) || var9 > 0.01F) {
         HudHelper3.m$3(var1, var4, var5, var6, var7, 6.0F, UiHelper2.accent(0.85F), var9);
      }

      if (!var3.isEmpty()) {
         var1.m$14(
            InterRegular.SEMIBOLD,
            var3,
            var4 + var6 / 2.0F,
            var5 + var7 / 2.0F,
            13.5F,
            RenderHelper.m$6(this.k(), -1, var9)
         );
      }

      if (var9 > 0.01F) {
         var1.m$9();
      }

      var1.m$j();
      return var9;
   }
}
