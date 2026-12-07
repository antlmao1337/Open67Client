package com.sixtyseven.module.impl;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.hud.Fps;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.loader.contracts.PearlNameTagsContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.playtime.PlaytimeHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.render.shader.ShaderHelper;
import com.sixtyseven.social.Singleplayer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.jspecify.annotations.Nullable;

public final class PearlNameTagsModule extends Keybind {
   private static final int L = 64;
   private static final int F = 30;
   private static final double D = 0.6;
   private static final double E = 0.75;
   private static final double t = 2.5;
   private static final float K = 0.18F;
   private static final float h = 0.3F;
   private static final float u = 12.5F;
   private static final float x = 10.0F;
   private static final String m = "?";
   private static final RenderHelper2 n = new RenderHelper2();
   private static PearlNameTagsModule s;
   private static ItemStack w;
   public final SettingHelper7 own;
   public final SettingHelper7 unknown;
   public final SettingHelper7 stasis;
   public final SettingHelper7 distance;
   public final SettingHelper7 throughWalls;
   public final SettingHelper4 scale;
   public final SettingHelper4 opacity;
   public final SettingHelper4 range;
   private final Map<Integer, PearlNameTagsModule.NestedLB> I = new HashMap<>();
   private final List<String> f = new ArrayList<>();
   private final List<float[]> y = new ArrayList<>();
   private @Nullable ClientWorld o;
   private long Z;
   private final Supplier<PearlNameTagsContract> A;

   public PearlNameTagsModule(Supplier<PearlNameTagsContract> var1) {
      super("Pearl Name Tags", ModuleCategory.PLAYER, "Shows who threw each ender pearl, also in stasis chambers.");
      this.own = this.m$o("Own pearls", true).m$5("Also tag the pearls you threw yourself");
      this.unknown = this.m$o("Unknown pearls", true)
         .m$5("Tag pearls whose thrower you haven't seen yet as Unknown; the name fills in once they come into view");
      this.m$2n("Details");
      this.stasis = this.m$o("Stasis", true).m$5("Mark pearls that are held still in a stasis chamber");
      this.distance = this.m$o("Distance", true).m$5("Add the distance in blocks");
      this.throughWalls = this.m$o("Through walls", true)
         .m$5("Also show tags behind blocks, like a stasis chamber behind its trapdoor");
      this.scale = this.number("Scale", 1.0, 0.5, 2.0, 0.1, "x").m$5("Tag size");
      this.opacity = this.number("Opacity", 100.0, 10.0, 100.0, 5.0, "%").m$5("Tag transparency");
      this.range = this.number("Range", 64.0, 8.0, 128.0, 4.0, "m").m$5("Only tag pearls within this distance");
      this.A = var1;
      s = this;
      PlaytimeHelper.m$0();
      HudElementRegistry.attachElementAfter(
         VanillaHudElements.MISC_OVERLAYS, SixtysevenHelper.id("pearl_tags"), (var1x, var2) -> this.k(var1x)
      );
   }

   public static PearlNameTagsModule m$25() {
      return s;
   }

   @Override
   protected void m$41() {
      this.I.clear();
      this.f.clear();
      this.y.clear();
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.world != null) {
         this.k(var2.world);

         for (Entity var4 : var2.world.getEntities()) {
            if (var4 instanceof EnderPearlEntity var5 && !var5.isRemoved()) {
               PearlNameTagsModule.NestedLB var6;
               label45: {
                  var6 = this.I.computeIfAbsent(var5.getId(), var0 -> new PearlNameTagsModule.NestedLB());
                  Vec3d var7 = var5.getEntityPos();
                  if (var6.anchor == null || var6.anchor.squaredDistanceTo(var7) > 0.36) {
                     var6.anchor = var7;
                     var6.still = 0;
                     if (true) {
                        break label45;
                     }
                  }

                  if (var6.still < 30) {
                     var6.still++;
                  }
               }

               var6.held = var6.still >= 30;
            }
         }
      }
   }

   private void k(ClientWorld var1) {
      if (var1 != this.o) {
         this.I.clear();
         this.o = var1;
      }
   }

   public boolean m$2r(EnderPearlEntity var1) {
      PearlNameTagsModule.NestedLB var2 = this.I.get(var1.getId());
      return var2 != null && var2.held;
   }

   public List<String> m$3f() {
      return List.copyOf(this.f);
   }

   public List<float[]> m$3e() {
      return List.copyOf(this.y);
   }

   private void k(DrawContext var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      long var4 = System.nanoTime();
      float var6 = this.Z == 0L ? 0.0F : Math.min(0.1F, (float)(var4 - this.Z) / 1.0E9F);
      this.Z = var4;
      this.f.clear();
      this.y.clear();
      if (this.isEnabled()
         && !var3.options.hudHidden
         && var3.world != null
         && var3.player != null
         && ShaderHelper.valid()) {
         this.k(var3.world);
         var var7 = this.k(var3, var6);
         if (!var7.isEmpty()) {
            var7.sort(Comparator.comparingDouble(var0 -> var0.dist));
            if (var7.size() > 64) {
               var7.subList(64, var7.size()).clear();
            }

            float var8 = this.scale.m$7();
            ArrayList var9 = new ArrayList();

            for (PearlNameTagsModule.NestedLA var11 : var7) {
               float[] var12 = ShaderHelper.m$3(var11.x, var11.y, var11.z);
               if (var12 != null) {
                  var11.sx = var12[0];
                  var11.sy = var12[1];
                  this.k(n, var11, var8);
                  var11.wantLift = k(var11, var9, 3.0F * var8);
                  var9.add(var11);
                  if (false) {
                     break;
                  }
               }
            }

            float var14 = 1.0F - (float)Math.exp(-var6 * 16.0F);
            Iterator var15 = var9.iterator();

            while (true) {
               if (var15.hasNext()) {
                  PearlNameTagsModule.NestedLA var17 = (PearlNameTagsModule.NestedLA)var15.next();
                  PearlNameTagsModule.NestedLB var13 = var17.lead;
                  if (false) {
                     break;
                  }

                  var13.lift = var13.fresh ? var17.wantLift : var13.lift + (var17.wantLift - var13.lift) * var14;
                  this.f.add(var17.name + "|" + (var17.suffix == null ? "" : var17.suffix));
                  this.y
                     .add(
                        new float[]{
                           var17.sx - var17.w / 2.0F, var17.sy - var17.h - var13.lift, var17.w, var17.h, var17.alpha
                        }
                     );
                  if (true) {
                     continue;
                  }
               }

               n.m$2(var1, Fps.uiScale() / var3.getWindow().getScaleFactor());
               n.m$n(this.opacity.m$7() / 100.0F);
               break;
            }

            for (int var16 = var9.size() - 1; var16 >= 0; var16--) {
               PearlNameTagsModule.NestedLA var18 = (PearlNameTagsModule.NestedLA)var9.get(var16);
               if (var18.alpha > 0.01F) {
                  n.m$n(var18.alpha);
                  X(n, var18, var8);
                  n.m$k();
               }
            }

            n.m$k();
            n.m$8();
         }
      }
   }

   private List<PearlNameTagsModule.NestedLA> k(MinecraftClient var1, float var2) {
      float var4 = ShaderHelper.m$2();
      Vec3d var5 = ShaderHelper.m$0();
      double var6 = this.range.m$p() * this.range.m$p();
      NameProtectModule var8 = NameProtectModule.active();

      for (PearlNameTagsModule.NestedLB var10 : this.I.values()) {
         var10.present = false;
         if (false) {
            break;
         }
      }

      ArrayList var17 = new ArrayList();

      for (Entity var11 : var1.world.getEntities()) {
         if (var11 instanceof EnderPearlEntity var12 && !var12.isRemoved()) {
            PearlNameTagsModule.NestedLB var13 = this.I
               .computeIfAbsent(var12.getId(), var0 -> new PearlNameTagsModule.NestedLB());
            var13.present = true;
            var13.gone = -1.0F;
            var13.x = MathHelper.lerp((double)var4, var12.lastRenderX, var12.getX());
            var13.y = MathHelper.lerp((double)var4, var12.lastRenderY, var12.getY()) + var12.getHeight() + 0.3;
            var13.z = MathHelper.lerp((double)var4, var12.lastRenderZ, var12.getZ());
            PlaytimeHelper.UuidData var14 = PlaytimeHelper.m$1(var12);
            boolean var15 = var14 != null ? this.own.on() || !var14.self() : this.unknown.on();
            if (var15 && var1.player.squaredDistanceTo(var13.x, var13.y, var13.z) > var6) {
               var15 = false;
            }

            if (var15 && !this.throughWalls.on() && !k(var1, var5, new Vec3d(var13.x, var13.y - 0.3, var13.z))) {
               var15 = false;
            }

            if (!var15) {
               var13.shown = 0.0F;
               var13.ownerKey = null;
               if (true) {
                  continue;
               }
            }

            PearlNameTagsModule.NestedLA var16;
            label89: {
               var13.fresh = var13.shown <= 0.0F;
               var13.shown = Math.min(1.0F, var13.shown + (var2 <= 0.0F ? 1.0F : var2 / 0.18F));
               this.k(var13, var14, var8);
               var16 = k(var17, var13.ownerKey, var13);
               if (var16 == null) {
                  var16 = new PearlNameTagsModule.NestedLA(var13, var13.ownerKey, var13.name, var13.known, var13.friend);
                  var17.add(var16);
                  if (true) {
                     break label89;
                  }
               }

               var16.count++;
               if (var13.y > var16.y) {
                  var16.x = var13.x;
                  var16.y = var13.y;
                  var16.z = var13.z;
               }
            }

            var16.held = var16.held | var13.held;
            var16.alpha = Math.max(var16.alpha, var13.shown * this.k(var5, var13));
            var16.dist = Math.sqrt(var1.player.squaredDistanceTo(var16.x, var16.y, var16.z));
            if (false) {
               break;
            }
         }
      }

      Iterator var19 = this.I.values().iterator();

      while (var19.hasNext()) {
         PearlNameTagsModule.NestedLB var20 = (PearlNameTagsModule.NestedLB)var19.next();
         if (!var20.present) {
            if (var20.ownerKey != null && !(var20.shown <= 0.0F)) {
               var20.gone = var20.gone < 0.0F ? 0.0F : var20.gone + var2;
               if (!(var20.gone >= 0.3F) && k(var17, var20.ownerKey, var20) == null) {
                  var20.fresh = false;
                  PearlNameTagsModule.NestedLA var21 = new PearlNameTagsModule.NestedLA(
                     var20, var20.ownerKey, var20.name, var20.known, var20.friend
                  );
                  var21.held = var20.held;
                  var21.alpha = var20.shown * (1.0F - var20.gone / 0.3F) * this.k(var5, var20);
                  var21.dist = Math.sqrt(var1.player.squaredDistanceTo(var20.x, var20.y, var20.z));
                  var17.add(var21);
                  if (false) {
                     break;
                  }
               } else {
                  var19.remove();
               }
            } else {
               var19.remove();
            }
         }
      }

      return var17;
   }

   private void k(
      PearlNameTagsModule.NestedLB var1, PlaytimeHelper.@Nullable UuidData var2, @Nullable NameProtectModule var3
   ) {
      if (var2 == null) {
         var1.ownerKey = "?";
         var1.name = "Unknown";
         var1.known = false;
         var1.friend = false;
      } else {
         String var4 = var2.name();
         if (var3 != null) {
            String var5 = var3.m$5c(var4);
            var4 = var5 != null ? var5 : var4;
         }

         var1.ownerKey = var2.uuid().toString();
         var1.name = var4;
         var1.known = true;
         var1.friend = !var2.self() && (Singleplayer.m$4(var2.uuid()) || Singleplayer.m$4(var2.name()));
      }
   }

   private static PearlNameTagsModule.@Nullable NestedLA k(
      List<PearlNameTagsModule.NestedLA> var0, String var1, PearlNameTagsModule.NestedLB var2
   ) {
      for (PearlNameTagsModule.NestedLA var5 : var0) {
         if (var5.lead != var2
            && var5.ownerKey.equals(var1)
            && Math.abs(var5.x - var2.x) < 0.75
            && Math.abs(var5.z - var2.z) < 0.75
            && Math.abs(var5.y - var2.y) < 2.5) {
            return var5;
         }
      }

      return null;
   }

   private float k(Vec3d var1, PearlNameTagsModule.NestedLB var2) {
      double var3 = Math.sqrt(var1.squaredDistanceTo(var2.x, var2.y, var2.z));
      PearlNameTagsContract var5 = this.A.get();
      return var5 == null ? 0.0F : var5.opacityAt(var3);
   }

   private static boolean k(MinecraftClient var0, Vec3d var1, Vec3d var2) {
      return var0.world
            .raycast(new RaycastContext(var1, var2, ShapeType.VISUAL, FluidHandling.NONE, var0.player))
            .getType()
         == Type.MISS;
   }

   private static float k(PearlNameTagsModule.NestedLA var0, List<PearlNameTagsModule.NestedLA> var1, float var2) {
      float var4 = 0.0F;
      float var5 = var0.sx - var0.w / 2.0F;
      int var6 = 0;

      label50:
      while (var6 < 6) {
         boolean var7 = false;

         for (PearlNameTagsModule.NestedLA var9 : var1) {
            float var10 = var0.sy - var0.h - var4;
            float var11 = var9.sy - var9.h - var9.wantLift;
            float var12 = var9.sx - var9.w / 2.0F;
            if (false) {
               continue label50;
            }

            boolean var13 = var5 < var12 + var9.w + var2 && var5 + var0.w + var2 > var12;
            boolean var14 = var10 < var11 + var9.h + var2 && var10 + var0.h + var2 > var11;
            if (var13 && var14) {
               var4 = var0.sy - var11 + var2;
               var7 = true;
            }
         }

         if (!var7) {
            break;
         }

         var6++;
      }

      return var4;
   }

   private @Nullable String k(PearlNameTagsModule.NestedLA var1) {
      String var2 = var1.count > 1 ? "x" + var1.count : null;
      var2 = k(var2, this.stasis.on() && var1.held ? "Stasis" : null);
      return k(var2, this.distance.on() ? (int)var1.dist + "m" : null);
   }

   private static @Nullable String k(@Nullable String var0, @Nullable String var1) {
      return var0 == null ? var1 : (var1 == null ? var0 : var0 + "  " + var1);
   }

   private void k(RenderHelper2 var1, PearlNameTagsModule.NestedLA var2, float var3) {
      var2.suffix = this.k(var2);
      float var4 = 6.0F * var3
         + 13.0F * var3
         + 4.0F * var3
         + var1.width(InterRegular.SEMIBOLD, k_str(var1, var2, var3), 12.5F * var3)
         + 7.0F * var3;
      if (var2.friend) {
         var4 += var1.width(InterRegular.SEMIBOLD, "★ ", 12.5F * var3);
      }

      if (var2.suffix != null) {
         var4 += 5.0F * var3 + var1.width(InterRegular.MEDIUM, var2.suffix, 10.0F * var3, true);
      }

      var2.w = var4;
      var2.h = 12.5F * var3 + 8.0F * var3;
   }

   private static String k_str(RenderHelper2 var0, PearlNameTagsModule.NestedLA var1, float var2) {
      return var0.m$7(InterRegular.SEMIBOLD, var1.name, 12.5F * var2, 200.0F * var2);
   }

   private static void X(RenderHelper2 var0, PearlNameTagsModule.NestedLA var1, float var2) {
      float var3 = 13.0F * var2;
      float var4 = var1.sx - var1.w / 2.0F;
      float var5 = var1.sy - var1.h - var1.lead.lift;
      HudHelper3.m$3(var0, var4, var5, var1.w, var1.h, Math.min(6.0F * var2, var1.h / 2.0F));
      float var6 = var5 + var1.h / 2.0F;
      float var7 = var4 + 6.0F * var2;
      var0.m$f(k(), var7 + var3 / 2.0F, var6, var3);
      var7 += var3 + 4.0F * var2;
      if (var1.friend) {
         var7 += var0.m$15(InterRegular.SEMIBOLD, "★ ", var7, var6, 12.5F * var2, Singleplayer.color());
      }

      var7 += var0.m$15(
         InterRegular.SEMIBOLD, k_str(var0, var1, var2), var7, var6, 12.5F * var2, var1.known ? -790792 : -6515539
      );
      if (var1.suffix != null) {
         var0.m$15(InterRegular.MEDIUM, var1.suffix, var7 + 5.0F * var2, var6, 10.0F * var2, -6515539, true);
      }
   }

   private static ItemStack k() {
      if (w == null) {
         w = new ItemStack(Items.ENDER_PEARL);
      }

      return w;
   }

   private static final class NestedLA {
      final PearlNameTagsModule.NestedLB lead;
      final String ownerKey;
      final String name;
      final boolean known;
      final boolean friend;
      double x;
      double y;
      double z;
      double dist;
      int count = 1;
      boolean held;
      float alpha;
      @Nullable String suffix;
      float sx;
      float sy;
      float w;
      float h;
      float wantLift;

      NestedLA(PearlNameTagsModule.NestedLB var1, String var2, String var3, boolean var4, boolean var5) {
         this.lead = var1;
         this.ownerKey = var2;
         this.name = var3;
         this.known = var4;
         this.friend = var5;
         this.x = var1.x;
         this.y = var1.y;
         this.z = var1.z;
      }
   }

   private static final class NestedLB {
      @Nullable Vec3d anchor;
      int still;
      boolean held;
      double x;
      double y;
      double z;
      @Nullable String ownerKey;
      String name = "";
      boolean known;
      boolean friend;
      float shown;
      boolean fresh;
      float gone = -1.0F;
      float lift;
      boolean present;
   }
}
