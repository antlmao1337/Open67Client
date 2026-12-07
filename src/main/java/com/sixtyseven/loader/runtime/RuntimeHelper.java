package com.sixtyseven.loader.runtime;

import com.sixtyseven.legacy.module.impl.AimAssistModule;
import com.sixtyseven.legacy.module.impl.HitBoxModule;
import com.sixtyseven.legacy.module.impl.TriggerbotModule;
import com.sixtyseven.legacy.render.RenderHelper8;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.HitboxContract;
import com.sixtyseven.loader.contracts.TriggerbotContract;
import com.sixtyseven.module.impl.FreelookModule;
import com.sixtyseven.render.shader.ShaderHelper2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.math.Box;

public final class RuntimeHelper {
   private static AimAssistModule k;
   public static HitBoxModule boxes;

   static AimAssistModule m$0() {
      k = new AimAssistModule() {
         @Override
         protected boolean m$q() {
            MinecraftClient var1 = MinecraftClient.getInstance();
            FreelookModule var2 = FreelookModule.m$25();
            FakeLootDropFeature var3 = FakeLootDropFeature.m$25();
            return var1.player == null
               || var1.player.isSpectator()
               || !var1.player.isAlive()
               || var1.getCameraEntity() != var1.player
               || SixtySevenClientMod.active(ModuleKey.FREECAM)
               || var2 != null && var2.active()
               || var3 != null && var3.preview.m$5();
         }
      };
      k.m$f();
      return k;
   }

   public static double[] m$1(double var0, double var2, double var4) {
      return k != null && SixtySevenClientMod.active(ModuleKey.AIM_ASSIST) ? k.m$1b(var0, var2, var4) : null;
   }

   static boolean m$3(MinecraftClient var0) {
      IntegratedServer var1 = var0.getServer();
      return var1 != null && !var1.isRemote();
   }

   public static boolean m$2() {
      return m$3(MinecraftClient.getInstance());
   }

   static HitBoxModule hitbox() {
      boxes = new HitBoxModule("Draw selection boxes. Multiplayer uses the normal targeting ray.") {
         @Override
         public Box m$5t(Entity var1) {
            Box var3 = var1.getBoundingBox().expand(var1.getTargetingMargin());
            return SixtySevenClientMod.effect(ModuleKey.HITBOX) instanceof HitboxContract var4
               ? var3.expand(
                  var4.margin(this.expand.get()),
                  var4.margin(this.verticalExpand.get()),
                  var4.margin(this.expand.get())
               )
               : var3;
         }
      };
      boxes.m$f();
      ShaderHelper2.m$1((var0, var1, var2, var3) -> RenderHelper8.render(var0, var1, var2, boxes));
      return boxes;
   }

   static TriggerbotModule m$4() {
      TriggerbotModule var0 = new TriggerbotModule() {
         @Override
         protected double m$56(double var1, double var3) {
            return SixtySevenClientMod.effect(ModuleKey.TRIGGERBOT) instanceof TriggerbotContract var5
               ? var5.limit(var1, var3)
               : 0.0;
         }
      };
      var0.m$f();
      return var0;
   }
}
