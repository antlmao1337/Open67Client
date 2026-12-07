package com.sixtyseven.loader.runtime;

import com.sixtyseven.fakeloot.FakelootHelper4;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.GambleRiggerContract;
import com.sixtyseven.module.impl.GambleRiggerModule;
import java.util.random.RandomGenerator;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil.Key;

final class RuntimeHelper2 extends GambleRiggerModule {
   private boolean K;

   @Override
   public boolean m$61() {
      return this.isEnabled() && MinecraftClient.getInstance().isInSingleplayer();
   }

   @Override
   public void m$46(Key var1) {
      this.m$45(var1);
   }

   @Override
   public void m$4f() {
      boolean var2 = this.m$61();
      if (var2) {
         super.m$4f();
      } else if (this.K) {
         this.m$5v().m$f();
      }

      this.K = var2;
   }

   @Override
   public FakelootHelper4.HostSlotData m$10(
      int[] var1, boolean[] var2, boolean[] var3, boolean var4, double var5, Boolean var7, RandomGenerator var8
   ) {
      GambleRiggerContract var9 = (GambleRiggerContract)SixtySevenClientMod.effect(ModuleKey.GAMBLE_RIGGER);
      if (var9 != null && this.m$61()) {
         int var10 = var9.select(var1, var2, var3, var4, var5, var7, var8);
         return var10 < 0
            ? null
            : new FakelootHelper4.HostSlotData(var10 / 9, var10 % 9, var1[var10 / 9], var1[var10 % 9]);
      } else {
         return null;
      }
   }
}
