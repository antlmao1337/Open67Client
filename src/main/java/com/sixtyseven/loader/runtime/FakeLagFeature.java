package com.sixtyseven.loader.runtime;

import com.sixtyseven.legacy.render.RenderHelper3;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.FakeLagContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.render.shader.ShaderHelper2;
import java.util.ArrayDeque;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Box;

final class FakeLagFeature extends Keybind {
   private final SettingHelper4 n = this.number("Delay (ms)", 100.0, 50.0, 1000.0, 10.0, " ms");
   private final ArrayDeque<Box> K = new ArrayDeque<>();
   private ClientPlayerEntity h;

   FakeLagFeature() {
      super(
         "Fake Lag",
         ModuleCategory.COMBAT,
         "Visual preview of your own position a few ticks ago. Network timing stays under vanilla control."
      );
      ShaderHelper2.m$0(this::k);
      ShaderHelper2.m$1(
         (var1, var2, var3, var4) -> {
            if (SixtySevenClientMod.active(ModuleKey.FAKE_LAG)
               && MinecraftClient.getInstance().player == this.h
               && this.K.size() >= 2) {
               Box var5 = this.K.getFirst();
               RenderHelper3.m$4(
                  var1, var2, var3, var5.minX, var5.minY, var5.minZ, var5.maxX, var5.maxY, var5.maxZ, -4879617, 1.5F
               );
               RenderHelper3.m$1(var1);
            }
         }
      );
   }

   private void k() {
      this.h = null;
      this.K.clear();
   }

   @Override
   protected void m$41() {
      this.k();
   }

   @Override
   public void m$4f() {
      ClientPlayerEntity var2 = MinecraftClient.getInstance().player;
      if (this.h != var2) {
         this.k();
         this.h = var2;
      }

      if (var2 != null && SixtySevenClientMod.effect(ModuleKey.FAKE_LAG) instanceof FakeLagContract var3) {
         this.K.addLast(var2.getBoundingBox());
         int var5 = var3.ticks(this.n.m$d()) + 1;

         while (this.K.size() > var5) {
            this.K.removeFirst();
         }
      }
   }
}
