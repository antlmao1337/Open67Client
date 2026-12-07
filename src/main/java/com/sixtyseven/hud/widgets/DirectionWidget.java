package com.sixtyseven.hud.widgets;

import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.loader.contracts.DirectionContract;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public abstract class DirectionWidget extends Background implements DirectionContract.CallbackLA {
   private RenderHelper2 u;

   protected DirectionWidget() {
      super("Direction", 57499, "A compass band with your heading.", false, 1, 0, 0.0F, 16.0F);
      this.width = 200.0F;
      this.height = 42.0F;
   }

   protected abstract DirectionContract m$19();

   @Override
   public void render(RenderHelper2 var1, boolean var2) {
      HudHelper3.m$1(var1, this, 0.0F, 0.0F, this.width, this.height, 10.0F);
      DirectionContract var3 = this.m$19();
      if (var3 == null) {
         var1.m$14(InterRegular.MEDIUM, this.name, this.width / 2.0F, 21.0F, 11.5F, -6515539);
      } else {
         ClientPlayerEntity var4 = MinecraftClient.getInstance().player;
         float var5 = var4 == null ? var1.time * 20.0F : var4.getYaw();
         var1.m$o(6.0F, 0.0F, this.width - 12.0F, this.height);
         this.u = var1;

         int var6;
         try {
            var6 = var3.draw(var5, this);
         } finally {
            this.u = null;
            var1.m$l();
         }

         var1.m$p(this.width / 2.0F - 1.0F, 21.0F, 2.0F, 4.0F, 1.0F, UiHelper2.accent());
         var1.m$14(InterRegular.MEDIUM, var6 + "°", this.width / 2.0F, 33.0F, 11.5F, -6515539);
      }
   }

   @Override
   public void label(String var1, float var2, float var3) {
      int var4 = var1.equals("N") ? UiHelper2.m$0() : -790792;
      this.u
         .m$14(
            InterRegular.SEMIBOLD,
            var1,
            var2,
            13.0F,
            var1.length() > 1 ? 11.5F : 13.5F,
            RenderHelper.m$3(var4, 0.25F + 0.75F * var3)
         );
   }

   @Override
   public void tick(float var1, float var2) {
      this.u.m$p(var1 - 0.5F, 9.0F, 1.0F, 8.0F, 0.5F, RenderHelper.m$e(-1, 0.12F + 0.3F * var2));
   }
}
