package com.sixtyseven.module.impl;

import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.loader.contracts.LumaContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.shader.ShaderHelper2;
import com.sixtyseven.render.shader.luma.Sakura;
import java.util.Arrays;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public abstract class LumaModule extends Keybind {
   public static final int MAX_BUTTERFLIES = 28;
   public static final int HISTORY = 34;
   private static LumaModule s;
   public final SettingHelper8 palette;
   public final SettingHelper4 count;
   public final SettingHelper4 size;
   public final SettingHelper4 radius;
   public final SettingHelper4 glow;
   public final SettingHelper7 trails;
   public final SettingHelper4 trailLength;
   public final SettingHelper7 stardust;
   public final SettingHelper8 motion;
   public final SettingHelper4 speed;
   public final SettingHelper7 jumpBloom;
   public final SettingHelper7 crouchVortex;
   public final SettingHelper7 swingBurst;
   private final LumaModule.NestedLA[] A = new LumaModule.NestedLA[28];
   private ClientWorld t;
   private Vec3d w;
   private double E;
   private double F;
   private float f;
   private float L;
   private float I;
   private float o;
   private float u;
   private float m;
   private float D;
   private boolean h;
   private boolean x;
   private int n;
   private int K;

   public abstract LumaContract m$1s();

   protected LumaModule() {
      super(
         "Luma",
         ModuleCategory.WORLD,
         "Iridescent butterflies, silk trails & a little everyday magic",
         false,
         InputUtil.UNKNOWN_KEY
      );
      this.m$2n("Swarm");
      this.palette = this.m$3p("Palette", "Aurora", "Aurora", "Sakura", "Sunset", "Glacier")
         .m$5("Aurora mint, Sakura blush, Sunset gold or Glacier blue");
      this.count = this.number("Butterflies", 16.0, 6.0, 28.0, 1.0, "").m$5("How many little lights keep you company");
      this.size = this.number("Wing Size", 100.0, 60.0, 160.0, 5.0, "%").m$5("Size of the iridescent wings");
      this.radius = this.number("Flight Radius", 2.8, 1.8, 5.0, 0.1, "m")
         .m$5("Space around you for the swarm to explore");
      this.m$2n("Light");
      this.glow = this.number("Glow", 65.0, 0.0, 100.0, 5.0, "%").m$5("Soft light around each butterfly");
      this.trails = this.m$o("Silk Trails", true).m$5("Fine, fading ribbons follow each flight path");
      this.trailLength = this.number("Trail Length", 1.2, 0.3, 1.6, 0.1, "s")
         .m$5("How long each ribbon lingers")
         .m$r(this.trails::on);
      this.stardust = this.m$o("Stardust", true).m$5("Tiny lights sparkle along the ribbons").m$r(this.trails::on);
      this.m$2n("Motion");
      this.motion = this.m$3p("Motion", "Reactive", "Reactive", "Gentle", "Still")
         .m$5("Reactive plays with you; Gentle drifts; Still holds the wings open");
      this.speed = this.number("Flight Speed", 85.0, 0.0, 150.0, 5.0, "%")
         .m$5("Pace of the drifting and wingbeats")
         .m$r(() -> !this.motion.is("Still"));
      this.jumpBloom = this.m$o("Jump Bloom", true)
         .m$5("Jump to open the swarm like a flower")
         .m$r(() -> this.motion.is("Reactive"));
      this.crouchVortex = this.m$o("Crouch Vortex", true)
         .m$5("Hold sneak to gather a dancing halo in front of you")
         .m$r(() -> this.motion.is("Reactive"));
      this.swingBurst = this.m$o("Swing Burst", true)
         .m$5("Swing your hand to scatter the butterflies")
         .m$r(() -> this.motion.is("Reactive"));
      int var2 = 0;

      while (var2 < this.A.length) {
         this.A[var2] = new LumaModule.NestedLA();
         var2++;
         if (false) {
            break;
         }
      }

      s = this;
      Sakura.m$0();
      ShaderHelper2.m$2(Sakura::m$1);
      ShaderHelper2.m$0(this::clear);
   }

   public static LumaModule m$25() {
      return s;
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.world != this.t || var2.player == null) {
         this.clear();
         this.t = var2.world;
      }

      if (var2.player != null && var2.world != null && !var2.isPaused()) {
         ClientPlayerEntity var3 = var2.player;
         Vec3d var4 = var3.getEntityPos();
         boolean var5 = this.w == null || var4.squaredDistanceTo(this.w) > 64.0;
         Vec3d var6 = var5 ? Vec3d.ZERO : var4.subtract(this.w);
         if (var5) {
            this.f = this.L = this.I = this.o = this.u = this.m = 0.0F;
            this.D = var3.getYaw();
            this.h = var3.isOnGround();
            this.x = var3.handSwinging;
            this.n = 0;
         }

         this.F = this.E;
         this.L = this.f;
         this.o = this.I;
         this.m = this.u;
         boolean var7 = this.m$23();
         if (!var7) {
            this.E = this.E + this.speed.m$p() / 2000.0;
         }

         this.u = AnimationHelper3.m$2() ? 1.0F : this.u + (1.0F - this.u) * 0.13F;
         if (this.n > 0) {
            this.n--;
         }

         boolean var8;
         label120: {
            var8 = !var7 && this.motion.is("Reactive") && var3.isAlive() && !var3.isSpectator();
            boolean var9 = this.h && !var3.isOnGround() && var3.getVelocity().y > 0.08 && !var3.isTouchingWater();
            boolean var10 = var3.handSwinging && !this.x && var2.currentScreen == null;
            if (!var5 && var8 && this.n == 0 && (this.jumpBloom.on() && var9 || this.swingBurst.on() && var10)) {
               this.f = 1.0F;
               this.n = 10;
               if (true) {
                  break label120;
               }
            }

            this.f *= 0.86F;
         }

         this.I = this.I + ((var8 && this.crouchVortex.on() && var3.isSneaking() ? 1 : 0) - this.I) * 0.18F;
         this.D = this.D + MathHelper.wrapDegrees(var3.getYaw() - this.D) * 0.18F;
         int var11 = this.count.m$d();

         for (int var12 = 0; var12 < var11; var12++) {
            LumaModule.NestedLA var13 = this.A[var12];
            Vec3d var14 = this.k(var12, var11, var4, var3.getStandingEyeHeight());
            if (!var5 && var12 < this.K && var13.O != null) {
               var13.l = var13.O;
               var13.B = var13.X;
               Vec3d var15 = var13.O.add(var6);
               if (!var7) {
                  var15 = var15.lerp(var14, 0.24 + this.I * 0.13);
                  Vec3d var16 = var15.subtract(var13.O.add(var6));
                  if (var16.horizontalLengthSquared() > 5.0E-6) {
                     float var17 = (float)Math.atan2(var16.x, var16.z);
                     var13.X = var13.X
                        + MathHelper.wrapDegrees((var17 - var13.X) * (180.0F / (float)Math.PI))
                           * (float) (Math.PI / 180.0)
                           * 0.28F;
                  }
               }

               var13.O = var15;
               var13.k(var15);
            } else {
               var13.X(var14);
            }
         }

         int var18 = var11;

         while (var18 < this.K) {
            this.A[var18].k();
            var18++;
            if (false) {
               break;
            }
         }

         this.K = var11;
         this.w = var4;
         this.h = var3.isOnGround();
         this.x = var3.handSwinging;
      }
   }

   private Vec3d k(int var1, int var2, Vec3d var3, float var4) {
      double var5 = var1 * 2.39996322973;
      double var7 = var5 + this.E * (0.22 + var1 % 4 * 0.038);
      double var9 = this.radius.m$p() * (0.7 + 0.22 * Math.sin(var5 * 1.7 + this.E * 0.33))
         + this.f * (0.8 + var1 % 3 * 0.2);
      double var11 = Math.cos(var7) * var9 + Math.sin(this.E * 0.7 + var5) * 0.25;
      double var13 = Math.sin(var7) * var9;
      double var15 = 0.9 + var1 % 5 * 0.31 + Math.sin(this.E * 0.85 + var5 * 1.4) * 0.3 + this.f * 0.55;
      double var17 = (Math.PI * 2) * var1 / var2 + this.E * 0.95;
      double var19 = Math.cos(var17) * 1.18;
      double var21 = var4 + Math.sin(var17) * 0.76;
      double var23 = 3.05 + Math.sin(var17 * 2.0 + this.E) * 0.12;
      double var25 = this.D * (float) (Math.PI / 180.0);
      double var27 = var19 * Math.cos(var25) - var23 * Math.sin(var25);
      double var29 = var19 * Math.sin(var25) + var23 * Math.cos(var25);
      return var3.add(
         MathHelper.lerp((double)this.I, var11, var27),
         MathHelper.lerp((double)this.I, var15, var21),
         MathHelper.lerp((double)this.I, var13, var29)
      );
   }

   public boolean m$23() {
      return AnimationHelper3.m$2() || this.motion.is("Still") || this.speed.m$p() == 0.0;
   }

   public double m$c(float var1) {
      return this.m$23() ? this.E : MathHelper.lerp((double)var1, this.F, this.E);
   }

   public float m$m(float var1) {
      return this.m$23() ? 0.0F : MathHelper.lerp(var1, this.L, this.f);
   }

   public float m$71(float var1) {
      return MathHelper.lerp(var1, this.o, this.I);
   }

   public float m$d(float var1) {
      return MathHelper.lerp(var1, this.m, this.u);
   }

   public int m$4() {
      return this.K;
   }

   public LumaModule.NestedLA m$p(int var1) {
      return this.A[var1];
   }

   @Override
   protected void m$41() {
      this.clear();
   }

   public void clear() {
      this.t = null;
      this.w = null;
      this.E = this.F = 0.0;
      this.f = this.L = this.I = this.o = this.u = this.m = 0.0F;
      this.K = this.n = 0;
      boolean var1 = false;
      this.h = this.x = false;

      for (LumaModule.NestedLA var5 : this.A) {
         var5.k();
         if (var1) {
            break;
         }
      }
   }

   public static final class NestedLA {
      private Vec3d O;
      private Vec3d l;
      private float X;
      private float B;
      private final Vec3d[] k = new Vec3d[34];
      private int a;
      private int b;

      private void X(Vec3d var1) {
         this.O = this.l = var1;
         this.X = this.B = 0.0F;
         this.a = this.b = 0;
         Arrays.fill(this.k, null);
         this.k(var1);
      }

      private void k(Vec3d var1) {
         this.a = (this.a + 1) % 34;
         this.k[this.a] = var1;
         this.b = Math.min(34, this.b + 1);
      }

      private void k() {
         this.O = this.l = null;
         Arrays.fill(this.k, null);
         this.a = this.b = 0;
         this.X = this.B = 0.0F;
      }

      public Vec3d m$2(float var1) {
         return this.O == null ? null : this.l.lerp(this.O, var1);
      }

      public float m$0(float var1) {
         return MathHelper.lerp(var1, this.B, this.X);
      }

      public int m$1() {
         return this.b;
      }

      public Vec3d history(int var1) {
         return this.k[Math.floorMod(this.a - var1, 34)];
      }
   }
}
