package com.sixtyseven.ui.settings;

import com.sixtyseven.module.setting.SettingHelper3;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsInterface2;
import net.minecraft.client.gui.cursor.StandardCursors;

public abstract class ResetToDefault<S extends SettingHelper3<?>> extends ComponentsHelper {
   protected static final float LABEL = 11.8F;
   protected final S setting;
   protected final ComponentsInterface2 host;
   protected final ComponentsHelper2 hover = new ComponentsHelper2(20.0F, 12.0F);
   protected final ComponentsHelper2 resetHover = new ComponentsHelper2(24.0F, 16.0F);
   protected final ComponentsHelper2 changed = new ComponentsHelper2(10.0F, 10.0F);
   private final Object B = new Object();
   private float q;
   private float O;

   protected ResetToDefault(S var1, ComponentsInterface2 var2) {
      this.setting = (S)var1;
      this.host = var2;
      this.changed.snap(var1.m$e() ? 0.0F : 1.0F);
   }

   public S m$u() {
      return this.setting;
   }

   protected float m$g(ComponentsHelper4 var1, String var2, float var3, float var4, boolean var5) {
      RenderHelper2 var6 = var1.ui;
      float var7 = this.hover.m$0(var5, var6.dt);
      float var8 = this.changed.m$0(!this.setting.m$e(), var6.dt);
      String var9 = var6.m$7(InterRegular.REGULAR, var2, 11.8F, var4 - this.x - (var8 > 0.01F ? 22 : 4));
      float var10 = var6.m$15(
         InterRegular.REGULAR, var9, this.x, var3, 11.8F, RenderHelper.m$6(-5791816, -790792, var7)
      );
      if (var8 > 0.01F) {
         this.q = this.x + var10 + 4.0F;
         this.O = var3 - 8.0F;
         boolean var11 = var5 && var1.m$6(this.q, this.O, 16.0F, 16.0F);
         float var12 = this.resetHover.m$0(var11, var6.dt);
         float var13 = var8 * (0.55F + 0.45F * var7) * (0.7F + 0.3F * var12);
         if (var12 > 0.01F) {
            var6.m$p(this.q, this.O, 16.0F, 16.0F, 5.0F, RenderHelper.m$e(-1, 0.07F * var12));
         }

         var6.icon(
            57672,
            this.q + 8.0F,
            var3,
            11.0F,
            RenderHelper.m$3(RenderHelper.m$6(-11646887, UiHelper2.m$0(), var12), var13),
            -0.8F * var12
         );
         if (var11) {
            var1.m$2(StandardCursors.POINTING_HAND);
            this.host.tooltip().m$1(this.B, "Reset to default", null);
         }
      }

      if (var5 && !this.setting.description.isEmpty() && var1.m$6(this.x, var3 - 10.0F, var10, 20.0F)) {
         this.host.tooltip().m$1(this.setting, this.setting.name, this.setting.description);
      }

      return this.x + var10;
   }

   protected boolean m$3(ComponentsHelper4 var1) {
      if (this.changed.value > 0.3F && var1.m$6(this.q, this.O, 16.0F, 16.0F)) {
         this.setting.m$j();
         this.m$o();
         UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.3F, 0.8F);
         return true;
      } else {
         return false;
      }
   }

   protected void m$o() {
   }
}
