package com.sixtyseven.ui.settings;

import com.sixtyseven.module.setting.SettingHelper6;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsInterface2;
import java.util.function.Supplier;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;

public final class PressAKey extends ResetToDefault<SettingHelper6> implements ComponentsInterface2.CallbackLA {
   private final Supplier<String> u;
   private final ComponentsHelper2 F = new ComponentsHelper2();
   private final ComponentsHelper2 n = new ComponentsHelper2(16.0F, 10.0F);
   private final ComponentsHelper2 D = new ComponentsHelper2(30.0F, 4.0F);
   private float E;
   private float K;

   public PressAKey(SettingHelper6 var1, ComponentsInterface2 var2, String var3) {
      this(var1, var2, () -> var3);
   }

   public PressAKey(SettingHelper6 var1, ComponentsInterface2 var2, Supplier<String> var3) {
      super(var1, var2);
      this.u = var3;
   }

   public PressAKey(SettingHelper6 var1, ComponentsInterface2 var2) {
      this(var1, var2, var1.name);
   }

   private boolean k() {
      return this.host.listening() == this;
   }

   @Override
   public float height(float var1) {
      return 28.0F;
   }

   @Override
   protected void m$7(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4;
      boolean var5;
      float var6;
      boolean var7;
      float var8;
      String var9;
      label68: {
         var4 = var1.ui;
         var5 = var2 && this.m$d(var1);
         var6 = this.y + 14.0F;
         var7 = this.k();
         var8 = this.n.m$0(var7, var4.dt);
         if (var7) {
            int var10 = (int)(var4.time * 3.0F) % 4;
            var9 = "Press a key" + ".".repeat(var10);
            if (true) {
               break label68;
            }
         }

         var9 = this.setting.m$6();
      }

      float var18 = var4.width(InterRegular.SEMIBOLD, var7 ? "Press a key..." : var9, 11.0F);
      this.K = Math.max(38.0F, var18 + 16.0F);
      this.E = this.x + this.w - this.K;
      this.m$g(var1, this.u.get(), var6, this.E - 6.0F, var5);
      boolean var11 = var5 && var1.m$6(this.E, var6 - 11.0F, this.K, 22.0F);
      float var12 = this.F.m$0(var11, var4.dt);
      float var13 = this.D.m$0(false, var4.dt);
      float var14 = var8 > 0.01F ? (float)(0.5 + 0.5 * Math.sin(var4.time * 5.5)) : 0.0F;
      int var15 = RenderHelper.m$6(
         RenderHelper.m$e(-1, 0.05F + 0.035F * var12), UiHelper2.accent(0.08F + 0.08F * var14), var8
      );
      var4.m$p(this.E, var6 - 11.0F, this.K, 22.0F, 7.0F, var15);
      var4.m$12(
         this.E,
         var6 - 11.0F,
         this.K,
         22.0F,
         7.0F,
         1.0F,
         RenderHelper.m$6(318767103, UiHelper2.accent(0.55F), Math.max(var8, var13))
      );
      var4.m$p(this.E + 2.0F, var6 + 9.5F, this.K - 4.0F, 1.0F, 0.5F, RenderHelper.m$e(-1, 0.06F * (1.0F - var8)));
      boolean var16 = !this.setting.m$1() && !var7;
      int var17 = var7 ? UiHelper2.m$0() : (var16 ? -9344641 : RenderHelper.m$6(-790792, UiHelper2.m$0(), var13));
      var4.m$15(
         var16 ? InterRegular.MEDIUM : InterRegular.SEMIBOLD,
         var9,
         this.E + (this.K - var18) / 2.0F,
         var6,
         11.0F,
         var17
      );
      if (var11) {
         var1.m$2(StandardCursors.POINTING_HAND);
         if (!var7) {
            this.host
               .tooltip()
               .m$1(
                  this,
                  this.setting.m$1() ? "Change keybind" : "Set a keybind",
                  "Click, then press a key or mouse button. Esc cancels, Backspace removes the bind."
               );
         }
      }
   }

   @Override
   public boolean m$j(ComponentsHelper4 var1, int var2) {
      if (!this.m$d(var1)) {
         return false;
      } else if (var2 == 0 && this.m$3(var1)) {
         return true;
      } else {
         float var4 = this.y + 14.0F;
         if (var1.m$6(this.E, var4 - 11.0F, this.K, 22.0F) && var2 == 0) {
            if (this.k()) {
               this.cancel();
            } else {
               this.host.setListening(this);
               UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.25F);
            }

            return true;
         } else {
            return true;
         }
      }
   }

   @Override
   public void accept(Key var1) {
      this.setting.set(var1);
      this.host.setListening(null);
      this.D.snap(1.0F);
      UiHelper.m$0(UiHelper.EnumLA.SUCCESS, 1.4F, 0.6F);
   }

   @Override
   public void clear() {
      this.setting.set(InputUtil.UNKNOWN_KEY);
      this.host.setListening(null);
      UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.1F);
   }

   @Override
   public void cancel() {
      this.host.setListening(null);
      UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.3F, 0.6F);
   }

   public void m$h() {
      this.host.setListening(this);
   }
}
