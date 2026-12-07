package com.sixtyseven.loader.runtime;

import com.sixtyseven.legacy.module.impl.FreecamModule;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.FreecamContract;
import com.sixtyseven.render.shader.ShaderHelper2;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

final class RuntimeHelper5 extends FreecamModule {
   static RuntimeHelper5 m$1e() {
      RuntimeHelper5 var0 = new RuntimeHelper5();
      var0.m$f();
      ClientTickEvents.START_CLIENT_TICK.register(var1 -> {
         if (var0.m$32()) {
            FreecamModule.m$58(var1);
         }
      });
      ShaderHelper2.m$0(() -> {
         if (var0.m$32()) {
            var0.m$5w(false);
         }
      });
      return var0;
   }

   @Override
   protected void m$42() {
      super.m$42();
      this.m$6o(MinecraftClient.getInstance());
   }

   @Override
   protected float m$3v(boolean var1) {
      return SixtySevenClientMod.effect(ModuleKey.FREECAM) instanceof FreecamContract var2 ? var2.scale(var1) : 0.0F;
   }
}
