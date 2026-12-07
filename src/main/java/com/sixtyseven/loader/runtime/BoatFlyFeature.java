package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.BoatFlyContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.util.PlayerInput;

final class BoatFlyFeature extends Keybind {
   private final SettingHelper4 n = this.number("Speed", 10.0, 1.0, 30.0, 1.0, " b/s");
   private final SettingHelper4 K = this.number("Vertical Speed", 6.0, 1.0, 20.0, 1.0, " b/s");
   private final SettingHelper4 h = this.number("Fall Speed", 0.0, 0.0, 10.0, 0.5, " b/s");

   BoatFlyFeature() {
      super(
         "BoatFly",
         ModuleCategory.ANTI_CHEAT_OFF,
         "Fly your boat in singleplayer and multiplayer. Look down to descend and jump to ascend."
      );
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.currentScreen == null
         && var2.player != null
         && var2.player.getVehicle() instanceof AbstractBoatEntity var3
         && var3.getControllingPassenger() == var2.player
         && SixtySevenClientMod.effect(ModuleKey.BOAT_FLY) instanceof BoatFlyContract var4) {
         PlayerInput var21 = var2.player.input.playerInput;
         double var6 = Boolean.compare(var21.forward(), var21.backward());
         double var8 = Boolean.compare(var21.left(), var21.right());
         double var10 = Math.max(1.0, Math.hypot(var6, var8));
         double var12 = Math.toRadians(var2.player.getYaw());
         double var14 = (-Math.sin(var12) * var6 + Math.cos(var12) * var8) / var10;
         double var16 = (Math.cos(var12) * var6 + Math.sin(var12) * var8) / var10;
         double var18 = var21.jump() ? this.K.m$p() : (var2.player.getPitch() > 55.0F ? -this.K.m$p() : -this.h.m$p());
         var3.setYaw(var2.player.getYaw());
         var3.setVelocity(
            var4.velocity(var14, this.n.m$p()), var4.velocity(1.0, var18), var4.velocity(var16, this.n.m$p())
         );
      }
   }
}
