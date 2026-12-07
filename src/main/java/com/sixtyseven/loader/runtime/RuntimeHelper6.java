package com.sixtyseven.loader.runtime;

import com.sixtyseven.hud.widgets.StaffPanelWidget;
import com.sixtyseven.legacy.staff.StaffNameRecord;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.StaffPanelContract;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;

final class RuntimeHelper6 extends StaffPanelWidget {
   private List<StaffNameRecord> g = List.of();
   private int T;
   private ClientPlayNetworkHandler c;

   @Override
   public void m$4f() {
      ClientPlayNetworkHandler var1 = MinecraftClient.getInstance().getNetworkHandler();
      if (this.c != var1) {
         this.T = 0;
         this.c = var1;
      }

      if (this.T++ % 20 == 0) {
         this.g = StaffListFeature.m$1u();
      }
   }

   @Override
   protected void m$41() {
      this.g = List.of();
      this.T = 0;
      this.c = null;
   }

   @Override
   protected List<StaffNameRecord> m$5k() {
      return this.g;
   }

   @Override
   protected boolean m$5m(String var1, String var2) {
      StaffPanelContract var3 = (StaffPanelContract)SixtySevenClientMod.effect(ModuleKey.STAFF_PANEL);
      return var3 != null && var3.sameOwner(var1, var2);
   }

   @Override
   protected int m$3l() {
      return StaffListFeature.options.rows.m$d();
   }

   @Override
   protected boolean m$4w() {
      return StaffListFeature.options.pings.on();
   }

   @Override
   protected boolean m$55() {
      return StaffListFeature.options.ranks.on();
   }
}
