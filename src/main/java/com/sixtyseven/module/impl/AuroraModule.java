package com.sixtyseven.module.impl;

import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.loader.contracts.AuroraContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.shader.ShaderHelper2;
import com.sixtyseven.render.shader.luma.Bloom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public abstract class AuroraModule extends Keybind {
   private static final int s = 68;
   private static AuroraModule K;
   public final SettingHelper8 palette;
   public final SettingHelper8 shape;
   public final SettingHelper4 ribbons;
   public final SettingHelper4 width;
   public final SettingHelper4 brightness;
   public final SettingHelper4 radius;
   public final SettingHelper4 length;
   public final SettingHelper4 speed;
   public final SettingHelper7 reactive;
   public final SettingHelper7 sparkles;
   public final SettingHelper7 jumpBloom;
   public final SettingHelper7 firstPerson;
   private final Vec3d[] A = new Vec3d[68];
   private final List<AuroraModule.PositionData> F = new ArrayList<>(3);
   private ClientWorld o;
   private int t;
   private int I;
   private int E;
   private double f;
   private double D;
   private double L;
   private double h;
   private float w;
   private float m;
   private float n;
   private float u;
   private boolean x;

   public abstract AuroraContract m$1s();

   protected AuroraModule() {
      super(
         "Aurora",
         ModuleCategory.WORLD,
         "Living ribbons of light, drifting stardust & a bloom with every jump",
         false,
         InputUtil.UNKNOWN_KEY
      );
      this.m$2n("Appearance");
      this.palette = this.m$3p("Tone", "Borealis", "Borealis", "Candy", "Sunset", "Glacier", "Amethyst")
         .m$5("Hand-picked gradients for your ribbons of light");
      this.shape = this.m$3p("Shape", "Silk", "Silk", "Helix", "Halo")
         .m$5("Silk flows around you; Helix spirals upwards; Halo floats above your shoulders");
      this.ribbons = this.number("Ribbons", 3.0, 1.0, 4.0, 1.0, "").m$5("Number of intertwined light ribbons");
      this.width = this.number("Ribbon Width", 75.0, 25.0, 150.0, 5.0, "%")
         .m$5("From fine strands to soft flowing silk");
      this.brightness = this.number("Brightness", 80.0, 15.0, 100.0, 5.0, "%")
         .m$5("Strength of the luminous silk and its soft bloom");
      this.m$2n("Flow");
      this.radius = this.number("Orbit Size", 1.45, 0.8, 2.5, 0.05, "m")
         .m$5("Space around you for the ribbons to dance");
      this.length = this.number("Trail Length", 1.8, 0.6, 3.0, 0.1, "s")
         .m$5("How long your movement stays written in light");
      this.speed = this.number("Flow Speed", 85.0, 0.0, 160.0, 5.0, "%")
         .m$5("Speed of the dance; zero holds the light still");
      this.reactive = this.m$o("Movement Reactivity", true).m$5("Ribbons open gently as you move faster");
      this.m$2n("Details");
      this.sparkles = this.m$o("Stardust", true).m$5("Tiny four-point stars drift from the ribbons");
      this.jumpBloom = this.m$o("Jump Bloom", true).m$5("A spreading flower of light blooms beneath each jump");
      this.firstPerson = this.m$o("First Person", true).m$5("Also show the effect in first person, with a softer glow");
      K = this;
      Bloom.m$0();
      ShaderHelper2.m$2(Bloom::m$1);
      ShaderHelper2.m$0(this::clear);
   }

   public static AuroraModule m$25() {
      return K;
   }

   public boolean m$23() {
      return AnimationHelper3.m$2() || this.speed.m$p() == 0.0;
   }

   public boolean m$w(MinecraftClient var1) {
      return var1.world != null
         && var1.player != null
         && var1.player.isAlive()
         && !var1.player.isSpectator()
         && !var1.player.isInvisible()
         && !var1.player.isSleeping();
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.world != this.o) {
         this.clear();
         this.o = var2.world;
      }

      if (!this.m$w(var2)) {
         this.clear();
      } else if (!var2.isPaused()) {
         ClientPlayerEntity var3;
         boolean var5;
         label79: {
            var3 = var2.player;
            Vec3d var4 = var3.getEntityPos();
            var5 = this.I == 0 || var4.squaredDistanceTo(this.A[this.t]) > 64.0;
            if (var5) {
               Arrays.fill(this.A, var4);
               this.t = 0;
               this.I = 1;
               this.F.clear();
               this.x = var3.isOnGround();
               this.w = this.m = this.n = this.u = 0.0F;
               if (true) {
                  break label79;
               }
            }

            this.t = (this.t + 1) % 68;
            this.A[this.t] = var4;
            this.I = Math.min(68, this.I + 1);
         }

         this.D = this.f;
         this.h = this.L;
         this.m = this.w;
         this.u = this.n;
         if (!this.m$23()) {
            this.f = this.f + 0.05 * this.speed.m$p() / 100.0;
            this.L += 0.05;
         }

         this.w = AnimationHelper3.m$2() ? 1.0F : Math.min(1.0F, this.w + 0.075F);
         float var6 = this.reactive.on() && !this.m$23()
            ? Math.clamp((float)var3.getVelocity().horizontalLength() * 2.5F, 0.0F, 1.0F)
            : 0.0F;
         this.n = this.n + (var6 - this.n) * 0.18F;
         if (this.E > 0) {
            this.E--;
         }

         boolean var7 = var3.isOnGround();
         if (this.jumpBloom.on()
            && !this.m$23()
            && !var5
            && this.x
            && !var7
            && this.E == 0
            && var3.getVelocity().y > 0.08
            && !var3.isTouchingWater()
            && !var3.isInLava()
            && !var3.getAbilities().flying) {
            if (this.F.size() == 3) {
               this.F.removeFirst();
            }

            this.F
               .add(new AuroraModule.PositionData(this.A[Math.floorMod(this.t - 1, 68)].add(0.0, 0.035, 0.0), this.L));
            this.E = 7;
         }

         this.x = var7;
         this.F.removeIf(var1 -> this.L - var1.born() > 1.35);
         if (!this.jumpBloom.on() || this.m$23()) {
            this.F.clear();
         }
      }
   }

   public Vec3d origin(double var1, float var3) {
      if (this.I == 0) {
         return null;
      } else {
         double var4 = Math.clamp(var1 * 20.0 + 1.0 - var3, 0.0, 66.999);
         int var6 = (int)var4;
         Vec3d var7 = this.k(var6 - 1);
         Vec3d var8 = this.k(var6);
         Vec3d var9 = this.k(var6 + 1);
         Vec3d var10 = this.k(var6 + 2);
         double var11 = var4 - var6;
         double var13 = var11 * var11;
         double var15 = var13 * var11;
         return var8.multiply(2.0 * var15 - 3.0 * var13 + 1.0)
            .add(var9.multiply(-2.0 * var15 + 3.0 * var13))
            .add(var9.subtract(var7).multiply((var15 - 2.0 * var13 + var11) * 0.5))
            .add(var10.subtract(var8).multiply((var15 - var13) * 0.5));
      }
   }

   private Vec3d k(int var1) {
      return this.A[Math.floorMod(this.t - Math.clamp((long)var1, 0, 67), 68)];
   }

   public double m$c(float var1) {
      return this.m$23() ? this.f : MathHelper.lerp((double)var1, this.D, this.f);
   }

   public double m$1t(float var1) {
      return this.m$23() ? this.L : MathHelper.lerp((double)var1, this.h, this.L);
   }

   public float m$d(float var1) {
      return MathHelper.lerp(var1, this.m, this.w);
   }

   public float activity(float var1) {
      return this.reactive.on() && !this.m$23() ? MathHelper.lerp(var1, this.u, this.n) : 0.0F;
   }

   public List<AuroraModule.PositionData> m$n() {
      return List.copyOf(this.F);
   }

   public int m$2u() {
      return this.I;
   }

   @Override
   protected void m$41() {
      this.clear();
   }

   public void clear() {
      Arrays.fill(this.A, null);
      this.F.clear();
      this.o = null;
      this.t = this.I = this.E = 0;
      this.f = this.D = this.L = this.h = 0.0;
      this.w = this.m = this.n = this.u = 0.0F;
      this.x = false;
   }

   public record PositionData(Vec3d position, double born) {
   }
}
