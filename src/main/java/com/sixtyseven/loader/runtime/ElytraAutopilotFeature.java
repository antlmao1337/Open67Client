package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.ElytraAutopilotContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper5;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

final class ElytraAutopilotFeature extends Keybind {
   private final SettingHelper5 n = this.text("Target", "", "x z, e.g. 12k -3.5k");
   private ClientPlayerEntity K;
   private double[] h;

   ElytraAutopilotFeature() {
      super(
         "Elytra Autopilot",
         ModuleCategory.MOVEMENT,
         "Steer an active glide towards coordinates. You control pitch and rockets."
      );
      this.m$2("Navigation", "Start course", false, this::k);
   }

   private void k() {
      ElytraAutopilotContract var1 = (ElytraAutopilotContract)SixtySevenClientMod.effect(ModuleKey.ELYTRA_AUTOPILOT);
      ClientPlayerEntity var2 = MinecraftClient.getInstance().player;
      if (var1 != null && var2 != null) {
         this.h = var1.target(this.n.get());
         this.K = this.h != null && var2.isGliding() ? var2 : null;
         if (this.K == null) {
            var2.sendMessage(Text.literal("Enter X and Z, then start the course while gliding."), false);
         }
      }
   }

   @Override
   protected void m$41() {
      this.K = null;
      this.h = null;
   }

   @Override
   public void m$4f() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.K != null) {
         if (var1.player != this.K || var1.world == null || !this.K.isGliding()) {
            this.m$41();
         } else if (var1.currentScreen == null) {
            ElytraAutopilotContract var2 = (ElytraAutopilotContract)SixtySevenClientMod.effect(
               ModuleKey.ELYTRA_AUTOPILOT
            );
            if (var2 == null) {
               this.m$41();
            } else {
               double var3 = this.h[0] - this.K.getX();
               double var5 = this.h[1] - this.K.getZ();
               float var7 = var2.heading(var3, var5, this.K.getYaw());
               Vec3d var8 = this.K.getEyePos();
               Vec3d var9 = Vec3d.fromPolar(this.K.getPitch(), var7);
               BlockHitResult var10 = var1.world
                  .raycast(
                     new RaycastContext(
                        var8, var8.add(var9.multiply(16.0)), ShapeType.COLLIDER, FluidHandling.ANY, this.K
                     )
                  );
               if (!(Math.hypot(var3, var5) <= 16.0) && var10.getType() == Type.MISS) {
                  this.K.setYaw(var7);
               } else {
                  this.K.sendMessage(Text.literal("Course ended. Manual flight."), true);
                  this.m$41();
               }
            }
         }
      }
   }
}
