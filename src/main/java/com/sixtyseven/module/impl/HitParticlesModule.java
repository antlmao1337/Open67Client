package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.HitParticlesContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.shader.ShaderHelper2;
import com.sixtyseven.render.shader.luma.LumaHelper2;
import com.sixtyseven.social.Singleplayer;
import com.sixtyseven.ui.UiHelper2;
import java.util.ArrayDeque;
import java.util.Deque;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public abstract class HitParticlesModule extends Keybind {
   public static final int STYLE_SPARKS = 0;
   public static final int STYLE_HEARTS = 1;
   public static final int STYLE_LIGHTNING = 2;
   public static final int STYLE_67 = 3;
   private static final int F = 600;
   private static final int h = 24;
   private static HitParticlesModule n;
   public final SettingHelper8 style;
   public final SettingHelper4 amount;
   public final SettingHelper4 size;
   public final SettingHelper4 lifetime;
   public final SettingHelper4 spread;
   public final SettingHelper10 color;
   public final SettingHelper7 rainbow;
   public final SettingHelper4 glow;
   public final SettingHelper7 shockwave;
   private final Deque<HitParticlesModule.NestedLA> D = new ArrayDeque<>();
   private final Deque<HitParticlesModule.NestedLB> K = new ArrayDeque<>();

   public abstract HitParticlesContract m$1s();

   protected HitParticlesModule() {
      super(
         "Hit Particles",
         ModuleCategory.COMBAT,
         "Themed particle bursts when you hit an entity.",
         false,
         InputUtil.UNKNOWN_KEY
      );
      this.style = this.m$3p("Style", "Sparks", "Sparks", "Hearts", "Lightning", "67").m$5("Burst style");
      this.amount = this.number("Amount", 14.0, 4.0, 40.0, 1.0, "").m$5("Particles spawned per hit");
      this.size = this.number("Size", 1.0, 0.3, 3.0, 0.1, "x").m$5("Particle scale");
      this.lifetime = this.number("Lifetime", 0.7, 0.3, 2.0, 0.1, "s").m$5("How long the burst lingers");
      this.spread = this.number("Spread", 1.0, 0.3, 2.5, 0.1, "x").m$5("How far particles fly out");
      this.color = this.color("Color", UiHelper2.EnumLA.PINK.base).m$5("Particle tint; follows the theme until edited");
      this.rainbow = this.m$o("Rainbow", false).m$5("Cycle each burst through the rainbow");
      this.glow = this.number("Glow", 65.0, 0.0, 100.0, 5.0, "%").m$5("Soft outer halo intensity");
      this.shockwave = this.m$o("Shockwave", true).m$5("Expanding ring on each hit");
      n = this;
      AttackEntityCallback.EVENT
         .register(
            (var1, var2, var3, var4, var5) -> {
               if (var2.isClient()
                  && this.isEnabled()
                  && var1 == MinecraftClient.getInstance().player
                  && var4 != var1
                  && !Singleplayer.m$9(var4)) {
                  this.m$44(var4);
               }

               return ActionResult.PASS;
            }
         );
      ShaderHelper2.m$1((var1, var2, var3, var4) -> {
         if (this.isEnabled()) {
            LumaHelper2.render(var1, var2, var3, this);
         }
      });
      ShaderHelper2.m$0(this::clear);
   }

   public static HitParticlesModule m$25() {
      return n;
   }

   public Deque<HitParticlesModule.NestedLA> m$4r() {
      return this.D;
   }

   public Deque<HitParticlesModule.NestedLB> m$5z() {
      return this.K;
   }

   @Override
   protected void m$41() {
      this.clear();
   }

   public void clear() {
      this.D.clear();
      this.K.clear();
   }

   private int X() {
      if (this.rainbow.on()) {
         float var1 = (float)(System.currentTimeMillis() % 3500L) / 3500.0F * 360.0F;
         return RenderHelper.m$4(var1, 0.85F, 1.0F, 255) & 16777215;
      } else {
         return (this.color.m$e() ? UiHelper2.accent() : this.color.color()) & 16777215;
      }
   }

   public void m$44(Entity var1) {
      if (this.isEnabled() && var1 != null) {
         double var2 = var1.getX();
         double var4 = var1.getY() + var1.getHeight() * 0.6;
         double var6 = var1.getZ();
         this.m$64(var2, var4, var6);
      }
   }

   public void m$64(double var1, double var3, double var5) {
      MinecraftClient var8 = MinecraftClient.getInstance();
      if (var8.world != null) {
         Random var9 = var8.world.random;
         int var10 = this.k();
         int var11 = this.X();
         int var12 = this.amount.m$d();
         float var13 = this.lifetime.m$7();
         float var14 = this.spread.m$7();
         float var15 = this.size.m$7();
         long var16 = System.nanoTime();

         for (int var18 = 0; var18 < var12; var18++) {
            this.k(var9, var10, var11, var1, var3, var5, var13, var14, var15, var16);
         }

         if (this.shockwave.on()) {
            this.K.addLast(new HitParticlesModule.NestedLB(var1, var3, var5, var11, var10, var16));

            while (this.K.size() > 24) {
               this.K.removeFirst();
            }
         }

         while (this.D.size() > 600) {
            this.D.removeFirst();
         }
      }
   }

   private void k(
      Random var1,
      int var2,
      int var3,
      double var4,
      double var6,
      double var8,
      float var10,
      float var11,
      float var12,
      long var13
   ) {
      double var16 = var1.nextDouble() * Math.PI * 2.0;
      double var18 = 2.0 * var1.nextDouble() - 1.0;
      double var20 = Math.sqrt(Math.max(0.0, 1.0 - var18 * var18));
      float var22 = (float)(var20 * Math.cos(var16));
      float var23 = (float)var18;
      boolean var15 = false;
      float var24 = (float)(var20 * Math.sin(var16));
      float var27 = var10 * (0.75F + var1.nextFloat() * 0.25F);
      float var28 = var12 * (0.7F + var1.nextFloat() * 0.6F);
      float var25;
      float var26;
      switch (var2) {
         case 1:
            var22 *= 0.5F;
            var24 *= 0.5F;
            var23 = 0.4F + Math.abs(var23) * 0.5F;
            var25 = (1.6F + var1.nextFloat() * 1.0F) * var11;
            var26 = 1.2F;
            var27 = var10 * (1.0F + var1.nextFloat() * 0.3F);
            if (!var15) {
               break;
            }
         case 2:
            var23 *= 0.25F;
            float var29 = MathHelper.sqrt(Math.max(1.0E-4F, var22 * var22 + var24 * var24));
            var22 /= var29;
            var24 /= var29;
            var25 = (5.0F + var1.nextFloat() * 3.0F) * var11;
            var26 = 0.6F;
            var27 = var10 * (0.45F + var1.nextFloat() * 0.25F);
            if (!var15) {
               break;
            }
         case 3:
            var23 = 0.12F + var23 * 0.35F;
            var25 = (1.9F + var1.nextFloat() * 1.4F) * var11;
            var26 = 1.3F;
            var27 = var10 * (1.0F + var1.nextFloat() * 0.25F);
            if (!var15) {
               break;
            }
         default:
            var23 = var23 * 0.7F + 0.3F;
            var25 = (4.0F + var1.nextFloat() * 3.5F) * var11;
            var26 = 6.5F;
      }

      float var34 = var22 * var25;
      float var30 = var23 * var25;
      float var31 = var24 * var25;
      float var32 = var1.nextFloat() * (float) (Math.PI * 2);
      float var33 = (var1.nextFloat() - 0.5F) * 8.0F;
      this.D
         .addLast(
            new HitParticlesModule.NestedLA(
               var4, var6, var8, var34, var30, var31, var3, var2, var28, var32, var33, var26, var27, var13
            )
         );
   }

   private int k() {
      if (this.style.is("Hearts")) {
         return 1;
      } else if (this.style.is("Lightning")) {
         return 2;
      } else {
         return this.style.is("67") ? 3 : 0;
      }
   }

   public float m$2m() {
      return this.glow.m$7() / 100.0F;
   }

   public static final class NestedLA {
      public final double ox;
      public final double oy;
      public final double oz;
      public final float vx;
      public final float vy;
      public final float vz;
      public final int rgb;
      public final int styleId;
      public final float size;
      public final float rot;
      public final float rotSpeed;
      public final float gravity;
      public final float lifetime;
      public final long spawnNanos;

      NestedLA(
         double var1,
         double var3,
         double var5,
         float var7,
         float var8,
         float var9,
         int var10,
         int var11,
         float var12,
         float var13,
         float var14,
         float var15,
         float var16,
         long var17
      ) {
         this.ox = var1;
         this.oy = var3;
         this.oz = var5;
         this.vx = var7;
         this.vy = var8;
         this.vz = var9;
         this.rgb = var10;
         this.styleId = var11;
         this.size = var12;
         this.rot = var13;
         this.rotSpeed = var14;
         this.gravity = var15;
         this.lifetime = var16;
         this.spawnNanos = var17;
      }

      public float m$0(long var1) {
         return (float)(var1 - this.spawnNanos) / 1.0E9F;
      }

      public double x(float var1) {
         return this.ox + this.vx * var1;
      }

      public double y(float var1) {
         return this.oy + this.vy * var1 - 0.5 * this.gravity * var1 * var1;
      }

      public double z(float var1) {
         return this.oz + this.vz * var1;
      }
   }

   public static final class NestedLB {
      public final double x;
      public final double y;
      public final double z;
      public final int rgb;
      public final int styleId;
      public final long spawnNanos;

      NestedLB(double var1, double var3, double var5, int var7, int var8, long var9) {
         this.x = var1;
         this.y = var3;
         this.z = var5;
         this.rgb = var7;
         this.styleId = var8;
         this.spawnNanos = var9;
      }

      public float m$0(long var1) {
         return (float)(var1 - this.spawnNanos) / 1.0E9F;
      }
   }
}
