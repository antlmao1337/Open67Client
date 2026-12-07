package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.JumpCirclesContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.render.shader.ShaderHelper2;
import com.sixtyseven.render.shader.luma.LumaHelper3;
import com.sixtyseven.ui.UiHelper2;
import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.InputUtil;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.util.math.random.Random;

public abstract class JumpCirclesModule extends Keybind {
   private static JumpCirclesModule K;
   public final SettingHelper4 size;
   public final SettingHelper10 color;
   public final SettingHelper4 lifetime;
   public final SettingHelper7 rainbow;
   public final SettingHelper7 shockwave;
   public final SettingHelper7 particles;
   public final SettingHelper4 maxCircles;
   private final Deque<JumpCirclesModule.NestedLA> h = new ArrayDeque<>();
   private int n;

   public abstract JumpCirclesContract m$1s();

   protected JumpCirclesModule() {
      super(
         "Jump Circles",
         ModuleCategory.VISUAL,
         "Stamps a glowing 67 on the ground when you jump.",
         false,
         InputUtil.UNKNOWN_KEY
      );
      this.size = this.number("Size", 1.0, 0.5, 3.0, 0.1, "x").m$5("Decal scale (1.0 = one block wide)");
      this.color = this.color("Color", UiHelper2.EnumLA.PINK.base).m$5("Decal color; follows the theme until edited");
      this.lifetime = this.number("Lifetime", 1.5, 0.5, 4.0, 0.1, "s").m$5("How long a 67 stays visible");
      this.rainbow = this.m$o("Rainbow", false).m$5("Cycle the color through the rainbow");
      this.shockwave = this.m$o("Shockwave", true).m$5("Expanding ring on spawn");
      this.particles = this.m$o("Particles", true).m$5("Drifting dust motes on jump");
      this.maxCircles = this.number("Max", 10.0, 1.0, 30.0, 1.0, "")
         .m$5("Max simultaneous decals (oldest drops first)");
      K = this;
      ShaderHelper2.m$1((var1, var2, var3, var4) -> {
         if (this.isEnabled()) {
            LumaHelper3.render(var1, var2, var3, this);
         }
      });
      ShaderHelper2.m$0(this::clear);
   }

   public static JumpCirclesModule m$25() {
      return K;
   }

   public Deque<JumpCirclesModule.NestedLA> m$11() {
      return this.h;
   }

   @Override
   protected void m$41() {
      this.clear();
   }

   public void clear() {
      this.h.clear();
   }

   public int m$h() {
      return (this.color.m$e() ? UiHelper2.accent() : this.color.color()) & 16777215;
   }

   public void m$4c(ClientPlayerEntity var1) {
      if (this.isEnabled()) {
         double var3 = var1.getX();
         double var5 = var1.getY();
         double var7 = var1.getZ();
         float var9 = 0.01F + this.n % 8 * 0.001F;
         this.n++;
         this.h.addLast(new JumpCirclesModule.NestedLA(var3, var5, var7, var1.getYaw(), var9, System.nanoTime()));
         int var10 = Math.max(1, this.maxCircles.m$d());

         while (this.h.size() > var10) {
            this.h.removeFirst();
         }

         if (this.particles.on()) {
            this.k(var1);
         }
      }
   }

   private void k(ClientPlayerEntity var1) {
      Random var3 = var1.getRandom();
      int var4 = this.m$h();
      int var5 = 0;

      while (var5 < 10) {
         double var6 = var3.nextDouble() * Math.PI * 2.0;
         double var8 = 0.15 + var3.nextDouble() * 0.45;
         var1.getEntityWorld()
            .addParticleClient(
               new DustParticleEffect(var4, 0.9F),
               var1.getX() + Math.cos(var6) * var8,
               var1.getY() + 0.05,
               var1.getZ() + Math.sin(var6) * var8,
               0.0,
               0.6 + var3.nextDouble() * 0.4,
               0.0
            );
         var5++;
         if (false) {
            break;
         }
      }
   }

   public static final class NestedLA {
      public final double x;
      public final double y;
      public final double z;
      public final float yawDegrees;
      public final float yLift;
      public final long spawnNanos;

      NestedLA(double var1, double var3, double var5, float var7, float var8, long var9) {
         this.x = var1;
         this.y = var3;
         this.z = var5;
         this.yawDegrees = var7;
         this.yLift = var8;
         this.spawnNanos = var9;
      }

      public float m$0(long var1) {
         return (float)(var1 - this.spawnNanos) / 1.0E9F;
      }
   }
}
