package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.KnockbackDelayContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.server.network.ServerPlayerEntity;

public final class KnockbackDelayFeature extends Keybind {
   private static volatile KnockbackDelayFeature.ServerData m;
   private static final List<KnockbackDelayFeature.PlayerData> D = new ArrayList<>();
   private static boolean A;
   private final SettingHelper4 x = this.number("Chance (%)", 40.0, 0.0, 100.0, 5.0, "%");
   private final SettingHelper4 h = this.number("Air Delay Min (ms)", 50.0, 0.0, 500.0, 10.0, " ms");
   private final SettingHelper4 u = this.number("Air Delay Max (ms)", 100.0, 0.0, 500.0, 10.0, " ms");
   private final SettingHelper4 n = this.number("Ground Delay Min (ms)", 200.0, 0.0, 1000.0, 10.0, " ms");
   private final SettingHelper4 E = this.number("Ground Delay Max (ms)", 250.0, 0.0, 1000.0, 10.0, " ms");
   private final SettingHelper7 K = this.m$o("Not In Water", false);
   private final SettingHelper7 F = this.m$o("Only Near Enemies", true);

   KnockbackDelayFeature() {
      super("Knockback Delay", ModuleCategory.COMBAT, "Practise delayed melee knockback in a singleplayer world.");
      ServerTickEvents.END_SERVER_TICK.register(var0 -> {
         if (var0 instanceof IntegratedServer var2) {
            KnockbackDelayFeature.ServerData var3 = m;
            Iterator var4 = D.iterator();

            while (var4.hasNext()) {
               KnockbackDelayFeature.PlayerData var5 = (KnockbackDelayFeature.PlayerData)var4.next();
               ServerPlayerEntity var6 = var5.player();
               if (var6.isRemoved() || var6.getEntityWorld() != var5.level() || !var6.isAlive()) {
                  var4.remove();
               } else if (var3 == null || var3.server() != var2 || var2.isRemote() || var5.tick() <= var0.getTicks()) {
                  var4.remove();
                  A = true;

                  try {
                     var6.takeKnockback(var5.strength(), var5.x(), var5.z());
                  } finally {
                     A = false;
                  }
               }
            }
         }
      });
      ServerLifecycleEvents.SERVER_STOPPED.register(var0 -> {
         if (var0 instanceof IntegratedServer) {
            D.clear();
         }
      });
   }

   @Override
   public void m$4f() {
      IntegratedServer var1 = MinecraftClient.getInstance().getServer();
      m = var1 != null
            && !var1.isRemote()
            && SixtySevenClientMod.effect(ModuleKey.KNOCKBACK_DELAY) instanceof KnockbackDelayContract var2
         ? new KnockbackDelayFeature.ServerData(
            var1, var2, this.x.m$p(), this.h.m$p(), this.u.m$p(), this.n.m$p(), this.E.m$p(), this.K.on(), this.F.on()
         )
         : null;
   }

   @Override
   protected void m$41() {
      m = null;
   }

   public static boolean m$1h(ServerPlayerEntity var0, double var1, double var3, double var5) {
      KnockbackDelayFeature.ServerData var7 = m;
      if (var7 != null
         && var0.getEntityWorld().getServer() == var7.server()
         && !var7.server().isRemote()
         && var7.server().isOnThread()
         && !A
         && D.size() < 64
         && (!var7.dry() || !var0.isTouchingWater())
         && (!var7.combat() || var0.getAttacker() != null && !(var0.squaredDistanceTo(var0.getAttacker()) > 64.0))
         && !(var0.getRandom().nextDouble() * 100.0 >= var7.chance())) {
         int var8 = var7.timing()
            .ticks(
               var0.isOnGround() ? var7.groundMin() : var7.airMin(),
               var0.isOnGround() ? var7.groundMax() : var7.airMax(),
               var0.getRandom().nextDouble()
            );
         if (var8 == 0) {
            return false;
         } else {
            D.add(
               new KnockbackDelayFeature.PlayerData(
                  var0, var0.getEntityWorld(), var7.server().getTicks() + var8, var1, var3, var5
               )
            );
            return true;
         }
      } else {
         return false;
      }
   }

   private record PlayerData(ServerPlayerEntity player, Object level, int tick, double strength, double x, double z) {
   }

   private record ServerData(
      IntegratedServer server,
      KnockbackDelayContract timing,
      double chance,
      double airMin,
      double airMax,
      double groundMin,
      double groundMax,
      boolean dry,
      boolean combat
   ) {
   }
}
