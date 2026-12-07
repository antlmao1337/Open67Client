package com.sixtyseven.module.impl;

import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.loader.contracts.CrystalPulseContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.shader.ShaderHelper2;
import com.sixtyseven.render.shader.luma.Shard;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public abstract class CrystalPulseModule extends Keybind {
   public static final int MAX_TRACKED = 64;
   public static final int MAX_HALOS = 12;
   public static final int MAX_PULSES = 12;
   private static CrystalPulseModule u;
   public final SettingHelper8 palette;
   public final SettingHelper8 style;
   public final SettingHelper4 intensity;
   public final SettingHelper4 size;
   public final SettingHelper7 impacts;
   public final SettingHelper7 cleanExplosions;
   public final SettingHelper4 lifetime;
   public final SettingHelper4 spread;
   public final SettingHelper7 shards;
   public final SettingHelper7 halos;
   public final SettingHelper7 focus;
   public final SettingHelper4 range;
   private final Map<Integer, CrystalPulseModule.NestedLA> x = new LinkedHashMap<>();
   private final List<CrystalPulseModule.PositionData2> E = new ArrayList<>();
   private ClientWorld D;
   private Vec3d m;
   private double n;
   private double K;
   private double h;
   private double F;

   public abstract CrystalPulseContract m$1s();

   protected CrystalPulseModule() {
      super(
         "Crystal Pulse",
         ModuleCategory.COMBAT,
         "Pearlescent crystal halos & crisp, fading impact waves for Crystal PvP",
         false,
         InputUtil.UNKNOWN_KEY
      );
      this.m$2n("Appearance");
      this.palette = this.m$3p("Tone", "Opal", "Opal", "Amethyst", "Glacier", "Rose", "Ember")
         .m$5("Curated two-tone light with a pearl-white core");
      this.style = this.m$3p("Style", "Halo", "Halo", "Orbit", "Minimal")
         .m$5("Halo adds fine arcs; Orbit wraps the crystal; Minimal keeps one clean ring");
      this.intensity = this.number("Intensity", 75.0, 15.0, 100.0, 5.0, "%")
         .m$5("Brightness of the light without covering your fight");
      this.size = this.number("Size", 100.0, 70.0, 140.0, 5.0, "%").m$5("Scale of the crystal's light rings");
      this.m$2n("Impact");
      this.impacts = this.m$o("Impact Waves", true).m$5("A short double ripple on a confirmed crystal explosion");
      this.cleanExplosions = this.m$o("Clean Explosions", true)
         .m$5("Replace matched crystal explosion clouds with the light ripple");
      this.lifetime = this.number("Fade Time", 0.65, 0.25, 1.2, 0.05, "s").m$5("How quickly each impact dissolves");
      this.spread = this.number("Wave Size", 2.2, 1.0, 3.5, 0.1, "m")
         .m$5("Visual ripple radius; this is not an explosion damage indicator");
      this.shards = this.m$o("Crystal Shards", true).m$5("A few tiny diamond sparks drift from each impact");
      this.m$2n("Visibility");
      this.halos = this.m$o("Crystal Halos", true).m$5("Soft rings mark nearby end crystals");
      this.focus = this.m$o("Crosshair Focus", true).m$5("Gently brighten the crystal under your crosshair");
      this.range = this.number("Render Distance", 24.0, 8.0, 48.0, 2.0, "m").m$5("Only nearby crystals create effects");
      this.style.m$r(this.halos::on);
      this.size.m$r(this.halos::on);
      this.focus.m$r(this.halos::on);
      this.cleanExplosions.m$r(this.impacts::on);
      this.lifetime.m$r(this.impacts::on);
      this.spread.m$r(this.impacts::on);
      this.shards.m$r(this.impacts::on);
      u = this;
      Shard.m$0();
      ShaderHelper2.m$2(Shard::m$1);
      ShaderHelper2.m$0(this::clear);
      ClientEntityEvents.ENTITY_LOAD.register((var1, var2) -> this.m$3z(var1));
      ClientEntityEvents.ENTITY_UNLOAD.register((var1, var2) -> this.m$40(var1));
   }

   public static CrystalPulseModule m$25() {
      return u;
   }

   private boolean k() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (!this.isEnabled()) {
         return false;
      } else {
         if (this.D != var1.world) {
            this.clear();
            this.D = var1.world;
         }

         if (var1.player != null && this.D != null) {
            if (this.m != null && var1.player.getEntityPos().squaredDistanceTo(this.m) > 64.0) {
               this.clear();
               this.D = var1.world;
            }

            this.m = var1.player.getEntityPos();
            return true;
         } else {
            return false;
         }
      }
   }

   public void m$3z(Entity var1) {
      if (var1 instanceof EndCrystalEntity var2 && this.k() && var1.getEntityWorld() == this.D) {
         this.k(var2);
      }
   }

   public void m$40(Entity var1) {
      if (var1 instanceof EndCrystalEntity var2 && this.k() && var1.getEntityWorld() == this.D) {
         this.k(var2);
         CrystalPulseModule.NestedLA var3 = this.x.get(var2.getId());
         if (var3 != null) {
            var3.removedAt = this.n;
         }
      }
   }

   private void k(EndCrystalEntity var1) {
      ClientPlayerEntity var2 = MinecraftClient.getInstance().player;
      if (var2 != null && !(var1.squaredDistanceTo(var2) > this.range.m$p() * this.range.m$p())) {
         CrystalPulseModule.NestedLA var3 = this.x.get(var1.getId());
         if (var3 == null || var3.entity != var1) {
            if (this.x.size() >= 64) {
               this.x.remove(this.x.keySet().iterator().next());
            }

            this.x.put(var1.getId(), new CrystalPulseModule.NestedLA(var1, this.n));
         }
      }
   }

   public boolean m$43(Vec3d var1) {
      if (this.k() && this.impacts.on()) {
         MinecraftClient var3 = MinecraftClient.getInstance();
         if (var1.squaredDistanceTo(var3.player.getEntityPos()) > this.range.m$p() * this.range.m$p()) {
            return false;
         } else {
            CrystalPulseModule.NestedLA var4 = null;

            for (CrystalPulseModule.NestedLA var6 : this.x.values()) {
               if (!(this.n - var6.removedAt > 0.3)
                  && !(var6.position.squaredDistanceTo(var1) > 0.36)
                  && (var4 == null || var6.born >= var4.born)) {
                  var4 = var6;
               }
            }

            if (var4 == null) {
               return false;
            } else if (var4.detonated) {
               return true;
            } else {
               var4.detonated = true;
               if (this.E.size() >= 12) {
                  this.E.removeFirst();
               }

               this.E
                  .add(
                     new CrystalPulseModule.PositionData2(
                        var1.add(0.0, 0.055, 0.0), this.n, this.lifetime.m$p(), var4.entity.getId()
                     )
                  );
               return true;
            }
         }
      } else {
         return false;
      }
   }

   @Override
   public void m$4f() {
      if (this.k()) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (!var2.isPaused()) {
            this.K = this.n;
            this.F = this.h;
            this.n += 0.05;
            if (!AnimationHelper3.m$2()) {
               this.h += 0.05;
            }

            double var3 = this.range.m$p();
            ClientPlayerEntity var5 = var2.player;
            this.D
               .getNonSpectatingEntities(EndCrystalEntity.class, var5.getBoundingBox().expand(var3))
               .stream()
               .filter(var3x -> var3x.squaredDistanceTo(var5) <= var3 * var3)
               .sorted(Comparator.comparingDouble(var1 -> var1.squaredDistanceTo(var5)))
               .limit(64L)
               .forEach(this::k);
            Iterator var6 = this.x.values().iterator();

            while (true) {
               if (!var6.hasNext()) {
                  this.E
                     .removeIf(
                        var4 -> this.n - var4.born() > var4.duration()
                           || var4.position().squaredDistanceTo(var5.getEntityPos()) > var3 * var3
                     );
                  break;
               }

               CrystalPulseModule.NestedLA var7 = (CrystalPulseModule.NestedLA)var6.next();
               var7.previousPosition = var7.position;
               if (false) {
                  break;
               }

               var7.position = var7.entity.getEntityPos();
               if (var7.entity.isRemoved() && Double.isInfinite(var7.removedAt)) {
                  var7.removedAt = this.n;
               }

               if (this.n - var7.removedAt > 0.3 || var7.position.squaredDistanceTo(var5.getEntityPos()) > var3 * var3) {
                  var6.remove();
               }
            }

            if (!this.impacts.on()) {
               this.E.clear();
            }
         }
      }
   }

   public List<CrystalPulseModule.PositionData> m$2o(float var1) {
      if (!this.halos.on()) {
         return List.of();
      } else {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2.player != null && this.D == var2.world) {
            Vec3d var3 = var2.player.getEntityPos();
            double var4 = this.m$1t(var1);
            return this.x
               .values()
               .stream()
               .filter(var0 -> !var0.entity.isRemoved() && Double.isInfinite(var0.removedAt) && !var0.detonated)
               .sorted(Comparator.comparingDouble(var1x -> var1x.position.squaredDistanceTo(var3)))
               .limit(12L)
               .map(
                  var3x -> new CrystalPulseModule.PositionData(
                     var3x.previousPosition.lerp(var3x.position, var1),
                     Math.clamp((var4 - var3x.born) / 0.18, 0.0, 1.0),
                     var3x.entity.getId()
                  )
               )
               .toList();
         } else {
            return List.of();
         }
      }
   }

   public double m$1t(float var1) {
      return MathHelper.lerp((double)var1, this.K, this.n);
   }

   public double m$c(float var1) {
      return AnimationHelper3.m$2() ? this.h : MathHelper.lerp((double)var1, this.F, this.h);
   }

   public List<CrystalPulseModule.PositionData2> m$53() {
      return List.copyOf(this.E);
   }

   public int m$6m() {
      return this.x.size();
   }

   public boolean m$30(ClientWorld var1) {
      return this.D == var1;
   }

   @Override
   protected void m$42() {
      this.clear();
      this.m$4f();
   }

   @Override
   protected void m$41() {
      this.clear();
   }

   public void clear() {
      this.x.clear();
      this.E.clear();
      this.D = null;
      this.m = null;
      this.n = this.K = this.h = this.F = 0.0;
   }

   private static final class NestedLA {
      final EndCrystalEntity entity;
      final double born;
      Vec3d position;
      Vec3d previousPosition;
      double removedAt = Double.POSITIVE_INFINITY;
      boolean detonated;

      NestedLA(EndCrystalEntity var1, double var2) {
         this.entity = var1;
         this.born = var2;
         this.position = this.previousPosition = var1.getEntityPos();
      }
   }

   public record PositionData(Vec3d position, double arrival, int id) {
   }

   public record PositionData2(Vec3d position, double born, double duration, int seed) {
   }
}
