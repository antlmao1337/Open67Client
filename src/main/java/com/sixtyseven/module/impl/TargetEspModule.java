package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.TargetEspContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.shader.ShaderHelper2;
import com.sixtyseven.render.shader.luma.Helix;
import com.sixtyseven.ui.UiHelper2;
import java.util.Iterator;
import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public abstract class TargetEspModule extends Keybind {
   private static TargetEspModule n;
   public final SettingHelper8 style = this.m$3p("Style", "Orbit", "Orbit", "Helix", "Scan")
      .m$5("3D shape around the targeted player");
   public final SettingHelper4 range = this.number("Range", 6.0, 1.0, 16.0, 0.5, " blocks")
      .m$5("Maximum targeting distance in blocks; does not change attack reach");
   public final SettingHelper4 holdTime = this.number("Hold Time", 0.6, 0.0, 3.0, 0.1, "s")
      .m$5("Keep the last target briefly after looking away");
   public final SettingHelper4 fadeTime = this.number("Fade Time", 0.35, 0.1, 1.0, 0.05, "s")
      .m$5("How long the effect takes to fade out");
   public final SettingHelper8 colorMode = this.m$3p("Color Mode", "Theme", "Theme", "Gradient", "Health", "Rainbow")
      .m$5("Use the client theme, two custom colors, target health or a rainbow");
   public final SettingHelper10 primaryColor = this.color("Primary Color", UiHelper2.EnumLA.PINK.base)
      .m$5("Main ring and crystal color")
      .m$r(() -> this.colorMode.is("Gradient"));
   public final SettingHelper10 accentColor = this.color("Accent Color", UiHelper2.EnumLA.PINK.hi)
      .m$5("Second color flowing through the 3D shape")
      .m$r(() -> this.colorMode.is("Gradient"));
   public final SettingHelper4 scale = this.number("Scale", 1.0, 0.75, 1.75, 0.05, "x")
      .m$5("Size of the shape around the player's body");
   public final SettingHelper4 animationSpeed = this.number("Animation Speed", 1.0, 0.0, 3.0, 0.1, "x")
      .m$5("Rotation and scan speed; zero freezes the shape");
   public final SettingHelper4 opacity = this.number("Opacity", 85.0, 10.0, 100.0, 5.0, "%")
      .m$5("Overall effect visibility");
   public final SettingHelper4 glow = this.number("Glow", 60.0, 0.0, 100.0, 5.0, "%")
      .m$5("Soft light around the crisp 3D edges");
   public final SettingHelper7 pulse = this.m$o("Pulse", true).m$5("Gently breathe the shape's size and brightness");
   public final SettingHelper7 crystals = this.m$o("Show Crystals", true)
      .m$5("Small faceted crystals orbit along the rings")
      .m$r(() -> this.style.is("Orbit"));
   public final SettingHelper7 throughWalls = this.m$o("Through Walls", false)
      .m$5("Keep an acquired target visible behind blocks during hold and fade");
   public final SettingHelper7 invisiblePlayers = this.m$o("Invisible Players", false)
      .m$5("Allow targeting invisible players");
   private ClientWorld D;
   private TargetEspModule.NestedLA K;
   private TargetEspModule.NestedLA h;
   private long F;
   private double x;

   protected abstract TargetEspContract m$1s();

   protected TargetEspModule() {
      super(
         "Target ESP",
         ModuleCategory.COMBAT,
         "Animated 3D rings around the player under your crosshair.",
         false,
         InputUtil.UNKNOWN_KEY
      );
      n = this;
      ShaderHelper2.m$1((var1, var2, var3, var4) -> {
         if (this.isEnabled()) {
            Helix.render(var1, var2, var3, this);
         }
      });
      ShaderHelper2.m$0(this::clear);
   }

   public static TargetEspModule m$25() {
      return n;
   }

   @Override
   protected void m$41() {
      this.clear();
   }

   @Override
   public void m$4f() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.world != this.D || var1.player == null || !var1.player.isAlive()) {
         this.clear();
      }
   }

   public void clear() {
      this.D = null;
      this.K = null;
      this.h = null;
      this.F = 0L;
      this.x = 0.0;
   }

   public TargetEspModule.NestedLA m$1f() {
      return this.K;
   }

   public TargetEspModule.NestedLA m$4j() {
      return this.h;
   }

   public float m$c() {
      return (float)this.x;
   }

   public void m$6w(MinecraftClient var1, float var2, long var3) {
      if (this.isEnabled() && var1.world != null && var1.player != null && var1.player.isAlive()) {
         if (this.D != var1.world) {
            this.clear();
            this.D = var1.world;
         }

         float var6 = this.F == 0L ? 0.0F : Math.clamp((float)(var3 - this.F) / 1.0E9F, 0.0F, 0.1F);
         this.F = var3;
         if (!var1.isPaused()) {
            this.x = this.x + var6 * this.animationSpeed.m$7();
            if (this.K != null && !this.k(var1, this.K.player)) {
               this.K = null;
            }

            if (this.h != null && !this.k(var1, this.h.player)) {
               this.h = null;
            }

            PlayerEntity var7 = var1.currentScreen == null ? this.k(var1, var2) : null;
            if (var7 != null && (this.K == null || this.K.player != var7)) {
               TargetEspModule.NestedLA var8 = this.h != null && this.h.player == var7
                  ? this.h
                  : new TargetEspModule.NestedLA(var7);
               this.h = this.K;
               this.K = var8;
            }

            if (this.h != null) {
               this.h.X = Math.max(0.0F, this.h.X - var6 / this.fadeTime.m$7());
               if (this.h.X == 0.0F) {
                  this.h = null;
               }
            }

            if (this.K != null) {
               this.K.k = var7 == this.K.player ? 0.0F : this.K.k + var6;
               if (var7 != this.K.player && !(this.K.k < this.holdTime.m$7())) {
                  this.K.X = Math.max(0.0F, this.K.X - var6 / this.fadeTime.m$7());
                  if (this.K.X == 0.0F) {
                     this.K = null;
                  }
               } else {
                  this.K.X = Math.min(1.0F, this.K.X + var6 / 0.18F);
               }
            }
         }
      } else {
         this.clear();
      }
   }

   private boolean k(MinecraftClient var1, PlayerEntity var2) {
      return var2 != var1.player
         && var2 != var1.getCameraEntity()
         && var2.getEntityWorld() == var1.world
         && !var2.isRemoved()
         && var2.isAlive()
         && !var2.isSpectator()
         && (this.invisiblePlayers.on() || !var2.isInvisible())
         && var2.getBoundingBox().squaredMagnitude(var1.player.getEyePos()) <= this.range.m$p() * this.range.m$p();
   }

   private PlayerEntity k(MinecraftClient var1, float var2) {
      Entity var4 = var1.getCameraEntity();
      if (var4 == null) {
         return null;
      } else {
         Camera var5 = var1.gameRenderer.getCamera();
         Vec3d var6 = var5.getCameraPos();
         Vec3d var7 = new Vec3d(var5.getHorizontalPlane());
         double var8 = this.range.m$p() + var6.distanceTo(var1.player.getCameraPosVec(var2));
         Vec3d var10 = var6.add(var7.multiply(var8));
         BlockHitResult var11 = var1.world
            .raycast(new RaycastContext(var6, var10, ShapeType.OUTLINE, FluidHandling.NONE, var4));
         double var12 = var11.getType() == Type.MISS ? var8 * var8 : var6.squaredDistanceTo(var11.getPos());
         Entity var14 = null;
         Iterator var15 = var1.world
            .getOtherEntities(
               var4,
               new Box(var6, var10).expand(1.0),
               var1x -> var1x != var1.player && !var1x.isSpectator() && var1x.canHit()
            )
            .iterator();

         PlayerEntity var10000;
         while (true) {
            if (var15.hasNext()) {
               Entity var16 = (Entity)var15.next();
               Vec3d var17 = var16.getLerpedPos(var2);
               if (true) {
                  Box var18 = var16.getBoundingBox()
                     .offset(var17.subtract(var16.getEntityPos()))
                     .expand(var16.getTargetingMargin());
                  Optional var19 = var18.raycast(var6, var10);
                  if (!var18.contains(var6) && var19.isEmpty()) {
                     continue;
                  }

                  double var20 = var18.contains(var6) ? 0.0 : var6.squaredDistanceTo((Vec3d)var19.orElseThrow());
                  if (var20 < var12) {
                     var12 = var20;
                     var14 = var16;
                  }
                  continue;
               }
            } else if (var14 instanceof PlayerEntity var22 && this.k(var1, var22)) {
               var10000 = var22;
               break;
            }

            var10000 = null;
            break;
         }

         return var10000;
      }
   }

   public int m$4o(PlayerEntity var1, float var2) {
      TargetEspContract var3 = this.m$1s();
      float var4 = var3 == null ? 0.0F : var3.paletteMix(var2, this.m$c());
      if (this.colorMode.is("Theme")) {
         return RenderHelper.m$6(UiHelper2.accent(), UiHelper2.m$0(), var4);
      } else if (this.colorMode.is("Health")) {
         float var7 = Math.clamp(var1.getHealth() / Math.max(1.0F, var1.getMaxHealth()), 0.0F, 1.0F);
         int var8 = var7 < 0.5F
            ? RenderHelper.m$6(-495247, -2055622, var7 * 2.0F)
            : RenderHelper.m$6(-2055622, -11870592, var7 * 2.0F - 1.0F);
         return RenderHelper.m$b(var8, var4 * 0.2F);
      } else if (this.colorMode.is("Rainbow")) {
         return RenderHelper.m$4(this.m$c() * 35.0F + var2 * 110.0F, 0.55F, 1.0F, 255);
      } else {
         int var5 = this.primaryColor.m$e() ? UiHelper2.accent() : this.primaryColor.color();
         int var6 = this.accentColor.m$e() ? UiHelper2.m$0() : this.accentColor.color();
         return RenderHelper.m$6(var5, var6, var4);
      }
   }

   public static final class NestedLA {
      public final PlayerEntity player;
      private float X;
      private float k;

      private NestedLA(PlayerEntity var1) {
         this.player = var1;
      }

      public float m$0() {
         TargetEspContract var1 = TargetEspModule.m$25().m$1s();
         return var1 == null ? 0.0F : var1.visibility(this.X);
      }
   }
}
