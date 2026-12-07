package com.sixtyseven.hud.widgets;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.loader.contracts.WatermarkContract;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.ui.UiHelper2;
import net.minecraft.client.texture.TextureSetup;

public abstract class WatermarkWidget extends ShowIconWidget {
   private TextureSetup o;

   protected abstract WatermarkContract m$1s();

   protected WatermarkWidget() {
      super(
         "Watermark",
         58494,
         "The 67 logo. Drag it onto other readouts to merge it with them.",
         true,
         0,
         0,
         16.0F,
         16.0F,
         "",
         () -> ""
      );
      this.m$1m();
   }

   @Override
   public float m$4q(RenderHelper2 var1, boolean var2, boolean var3) {
      WatermarkContract var4 = this.m$1s();
      return var4 == null ? 0.0F : var4.width();
   }

   @Override
   public void m$1l(RenderHelper2 var1, float var2, float var3, float var4, boolean var5, boolean var6) {
      WatermarkContract var7 = this.m$1s();
      if (var7 != null) {
         if (this.o == null) {
            this.o = var1.m$18(SixtysevenHelper.id("textures/gui/logo_sdf.png"), true);
         }

         var7.draw(
            (var2x, var3x, var4x, var5x, var6x, var7x, var8) -> var1.m$x(
               this.o, var2x, var3x, var4x, var5x, var6x, var7x, var8
            ),
            var2,
            var3,
            var4,
            UiHelper2.m$0(),
            UiHelper2.accent()
         );
      }
   }
}
