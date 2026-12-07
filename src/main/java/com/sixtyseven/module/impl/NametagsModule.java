package com.sixtyseven.module.impl;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.hud.Fps;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.loader.contracts.NametagsContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.render.font.InvalidFont;
import com.sixtyseven.render.shader.ShaderHelper;
import com.sixtyseven.social.Singleplayer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public abstract class NametagsModule extends Keybind {
   private static final int n = 80;
   private static final RenderHelper2 h = new RenderHelper2();
   private static NametagsModule K;
   public final SettingHelper7 players = this.m$o("Players", true).m$5("Tag players with their name");
   public final SettingHelper7 self = this.m$o("Self", false).m$5("Also tag yourself (in third person)");
   public final SettingHelper7 items = this.m$o("Items", true).m$5("Tag dropped items you can see");
   public final SettingHelper7 hidePlayerTags;
   public final SettingHelper7 hideOwnTag;
   public final SettingHelper7 hideOtherTags;
   public final SettingHelper7 armor;
   public final SettingHelper7 heldItem;
   public final SettingHelper7 health;
   public final SettingHelper7 distance;
   public final SettingHelper7 ping;
   public final SettingHelper7 itemAmount;
   public final SettingHelper4 scale;
   public final SettingHelper4 opacity;
   public final SettingHelper4 range;

   protected abstract NametagsContract m$1s();

   protected NametagsModule() {
      super("Nametags", ModuleCategory.PLAYER, "Cleaner nametags with health, armor, distance and ping.");
      this.m$2n("Vanilla tags");
      this.hidePlayerTags = this.m$o("Hide player tags", true)
         .m$5("Remove other players' vanilla nametags, so only these show");
      this.hideOwnTag = this.m$o("Hide own tag", true).m$5("Remove your own vanilla nametag");
      this.hideOtherTags = this.m$o("Hide other tags", false)
         .m$5("Also remove the nametags of mobs, armor stands and frames");
      this.m$2n("Details");
      this.armor = this.m$o("Armor", true).m$5("Show a player's armor above their tag");
      this.heldItem = this.m$o("Held item", true).m$5("Show what a player is holding above their tag");
      this.health = this.m$o("Health", true).m$5("Health bar under player tags");
      this.distance = this.m$o("Distance", true).m$5("Add the distance in blocks");
      this.ping = this.m$o("Ping", false).m$5("Add the player's ping");
      this.itemAmount = this.m$o("Item amount", true).m$5("Show the stack size on item tags");
      this.scale = this.number("Scale", 1.0, 0.5, 2.0, 0.1, "x").m$5("Tag size");
      this.opacity = this.number("Opacity", 100.0, 10.0, 100.0, 5.0, "%").m$5("Tag transparency");
      this.range = this.number("Range", 64.0, 8.0, 64.0, 4.0, "m").m$5("Only tag within this distance");
      K = this;
      HudElementRegistry.attachElementAfter(
         VanillaHudElements.MISC_OVERLAYS, SixtysevenHelper.id("nametags"), (var1, var2) -> this.k(var1)
      );
   }

   public static NametagsModule active() {
      return K != null && K.isEnabled() ? K : null;
   }

   public static boolean m$1n(EntityRenderState var0) {
      if (var0.displayName == null) {
         return false;
      } else {
         NametagsModule var1 = active();
         if (var1 != null && var1.m$2t(var0)) {
            return true;
         } else {
            NameProtectModule var2 = NameProtectModule.active();
            if (var2 != null) {
               Text var3 = var2.m$z(var0.displayName);
               var0.displayName = var3.getString().isBlank() ? null : var3;
            }

            return false;
         }
      }
   }

   public boolean m$2t(EntityRenderState var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (!(var1 instanceof PlayerEntityRenderState var3 && var1.entityType == EntityType.PLAYER)) {
         return this.hideOtherTags.on();
      } else {
         return var2.player != null && var3.id == var2.player.getId()
            ? this.hideOwnTag.on() || this.players.on() && this.self.on()
            : this.players.on() || this.hidePlayerTags.on();
      }
   }

   private void k(DrawContext var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (this.isEnabled()
         && !var3.options.hudHidden
         && var3.world != null
         && var3.player != null
         && ShaderHelper.valid()) {
         List var4 = this.k(var3);
         if (!var4.isEmpty()) {
            var4.sort(Comparator.comparingDouble(NametagsModule.DistData::dist));
            float var5 = Fps.uiScale();
            h.m$2(var1, var5 / var3.getWindow().getScaleFactor());
            h.m$n(this.opacity.m$7() / 100.0F);

            for (int var6 = Math.min(var4.size(), 80) - 1; var6 >= 0; var6--) {
               NametagsModule.DistData var7 = (NametagsModule.DistData)var4.get(var6);
               float[] var8 = ShaderHelper.m$3(var7.x, var7.y, var7.z);
               if (var8 != null) {
                  this.k(h, var8[0], var8[1], var7);
               }
            }

            h.m$k();
            h.m$8();
         }
      }
   }

   private List<NametagsModule.DistData> k(MinecraftClient var1) {
      ArrayList var3 = new ArrayList();
      float var4 = ShaderHelper.m$2();
      Vec3d var5 = ShaderHelper.m$0();
      double var6 = this.range.m$p() * this.range.m$p();
      NameProtectModule var8 = NameProtectModule.active();
      boolean var9 = this.self.on() && !var1.options.getPerspective().isFirstPerson();
      if (this.players.on()) {
         for (AbstractClientPlayerEntity var11 : var1.world.getPlayers()) {
            boolean var12 = var11 == var1.player;
            if ((!var12 || var9)
               && !var11.isSpectator()
               && var11.isAlive()
               && (var12 || !var11.isInvisibleTo(var1.player))) {
               double var13 = var1.player.squaredDistanceTo(var11);
               if (var12 || !(var13 > var6)) {
                  Vec3d var15 = k(var11, var4);
                  if (var12 || !var11.isSneaky() || k(var1, var5, var11.getCameraPosVec(var4))) {
                     String var16 = var11.getGameProfile().name();
                     if (var8 != null) {
                        String var17 = var8.m$5c(var16);
                        var16 = var17 != null ? var17 : var16;
                     }

                     float var25 = -1.0F;
                     if (this.health.on() && var11.getMaxHealth() > 0.0F) {
                        var25 = MathHelper.clamp(var11.getHealth() / var11.getMaxHealth(), 0.0F, 1.0F);
                     }

                     String var18 = this.k(
                        !var12 && this.distance.on() ? (int)Math.sqrt(var13) + "m" : null,
                        this.ping.on() ? this.k(var1, var11) : null
                     );
                     var3.add(
                        new NametagsModule.DistData(
                           Math.sqrt(var13),
                           var15.x,
                           var15.y,
                           var15.z,
                           var16,
                           !var12 && Singleplayer.m$4(var11),
                           var18,
                           var25,
                           this.k(var11)
                        )
                     );
                  }
               }
            }
         }
      }

      if (this.items.on()) {
         for (Entity var20 : var1.world.getEntities()) {
            if (var20 instanceof ItemEntity var21 && var21.isAlive() && !var21.getStack().isEmpty()) {
               double var22 = var1.player.squaredDistanceTo(var21);
               Vec3d var23 = k(var21, var4);
               if (!(var22 > var6) && k(var1, var5, var23)) {
                  int var24 = var21.getStack().getCount();
                  String var26 = this.k(
                     this.itemAmount.on() && var24 > 1 ? "x" + var24 : null,
                     this.distance.on() ? (int)Math.sqrt(var22) + "m" : null
                  );
                  var3.add(
                     new NametagsModule.DistData(
                        Math.sqrt(var22),
                        var23.x,
                        var23.y,
                        var23.z,
                        var21.getStack().getName().getString(),
                        false,
                        var26,
                        -1.0F,
                        List.of()
                     )
                  );
                  if (false) {
                     break;
                  }
               }
            }
         }
      }

      return var3;
   }

   private List<ItemStack> k(AbstractClientPlayerEntity var1) {
      ArrayList var3 = new ArrayList();
      if (this.armor.on()) {
         for (EquipmentSlot var7 : new EquipmentSlot[]{
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
         }) {
            k(var3, var1.getEquippedStack(var7));
            if (false) {
               return var3;
            }
         }
      }

      if (this.heldItem.on()) {
         k(var3, var1.getMainHandStack());
         k(var3, var1.getOffHandStack());
      }

      return var3;
   }

   private static void k(List<ItemStack> var0, ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         var0.add(var1);
      }
   }

   private String k(String var1, String var2) {
      NametagsContract var3 = this.m$1s();
      return var3 == null ? null : var3.join(var1, var2);
   }

   private String k(MinecraftClient var1, AbstractClientPlayerEntity var2) {
      PlayerListEntry var3 = var1.getNetworkHandler() == null
         ? null
         : var1.getNetworkHandler().getPlayerListEntry(var2.getUuid());
      NametagsContract var4 = this.m$1s();
      return var3 != null && var4 != null ? var4.ping(var3.getLatency()) : null;
   }

   private static Vec3d k(Entity var0, float var1) {
      return new Vec3d(
         MathHelper.lerp((double)var1, var0.lastRenderX, var0.getX()),
         MathHelper.lerp((double)var1, var0.lastRenderY, var0.getY()) + var0.getHeight() + 0.5,
         MathHelper.lerp((double)var1, var0.lastRenderZ, var0.getZ())
      );
   }

   private static boolean k(MinecraftClient var0, Vec3d var1, Vec3d var2) {
      return var0.world
            .raycast(new RaycastContext(var1, var2, ShapeType.VISUAL, FluidHandling.NONE, var0.player))
            .getType()
         == Type.MISS;
   }

   private void k(RenderHelper2 var1, float var2, float var3, NametagsModule.DistData var4) {
      float var6 = this.scale.m$7();
      InvalidFont var7 = InterRegular.SEMIBOLD;
      InvalidFont var8 = InterRegular.MEDIUM;
      float var9 = 12.5F * var6;
      float var10 = 10.0F * var6;
      float var11 = 7.0F * var6;
      float var12 = 4.0F * var6;
      float var13 = 5.0F * var6;
      float var14 = 3.0F * var6;
      String var15 = var4.friend ? "★ " : "";
      float var16 = var15.isEmpty() ? 0.0F : var1.width(var7, var15, var9);
      String var17 = var1.m$7(var7, var4.name, var9, 220.0F * var6);
      float var18 = var4.suffix == null ? 0.0F : var13 + var1.width(var8, var4.suffix, var10, true);
      float var19 = var11 * 2.0F + var16 + var1.width(var7, var17, var9) + var18;
      float var20 = var9 + var12 * 2.0F;
      boolean var21 = var4.health >= 0.0F;
      float var22 = var20 + (var21 ? var14 + var12 : 0.0F);
      float var23 = var2 - var19 / 2.0F;
      float var24 = var3 - var22;
      float var25 = Math.min(6.0F * var6, var22 / 2.0F);
      HudHelper3.m$3(var1, var23, var24, var19, var22, var25);
      float var26 = var24 + var12 + var9 / 2.0F;
      float var27 = var23 + var11;
      if (!var15.isEmpty()) {
         var27 += var1.m$15(var7, var15, var27, var26, var9, Singleplayer.color());
      }

      var27 += var1.m$15(var7, var17, var27, var26, var9, -790792);
      if (var4.suffix != null) {
         var1.m$15(var8, var4.suffix, var27 + var13, var26, var10, -6515539, true);
      }

      if (var21) {
         float var28 = var23 + var11;
         float var29 = var19 - var11 * 2.0F;
         var1.m$p(var28, var24 + var20, var29, var14, var14 / 2.0F, 1493172224);
         var1.m$p(
            var28,
            var24 + var20,
            Math.max(var14, var29 * var4.health),
            var14,
            var14 / 2.0F,
            RenderHelper.m$6(-495247, -11870592, var4.health)
         );
      }

      if (!var4.gear.isEmpty()) {
         float var35 = 14.0F * var6;
         float var36 = var35 + 2.0F * var6;
         float var30 = var2 - (var4.gear.size() * var36 - 2.0F * var6) / 2.0F + var35 / 2.0F;
         float var31 = var24 - 3.0F * var6 - var35 / 2.0F;

         for (ItemStack var33 : var4.gear) {
            var1.m$f(var33, var30, var31, var35);
            var30 += var36;
            if (false) {
               break;
            }
         }
      }
   }

   private record DistData(
      double dist,
      double x,
      double y,
      double z,
      String name,
      boolean friend,
      String suffix,
      float health,
      List<ItemStack> gear
   ) {
   }
}
