package com.sixtyseven.legacy.module.impl;

import com.sixtyseven.legacy.module.Keybind;
import com.sixtyseven.legacy.module.LegacyCategory;
import com.sixtyseven.legacy.setting.SettingHelper;
import com.sixtyseven.legacy.setting.SettingHelper3;
import com.sixtyseven.legacy.setting.SettingHelper8;
import com.sixtyseven.social.Singleplayer;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class HitBoxModule extends Keybind {
   public final SettingHelper3 expand = this.m$5(
      new SettingHelper3(
         "Expand", "Extra width on each horizontal side of the selection box", 0.5, 0.0, 2.0, 0.05, " blocks"
      )
   );
   public final SettingHelper8 enableRender = this.m$5(
      new SettingHelper8("Enable Render", "Draw the expanded selection boxes", true)
   );
   public final SettingHelper3 verticalExpand = this.m$5(
      new SettingHelper3(
         "Vertical Expand", "Extra height above and below the selection box", 0.0, 0.0, 2.0, 0.05, " blocks"
      )
   );
   public final SettingHelper8 players = this.m$5(new SettingHelper8("Players", "Expand other players", true));
   public final SettingHelper8 mobs = this.m$5(new SettingHelper8("Mobs", "Expand living mobs", false));
   public final SettingHelper8 invisible = this.m$5(new SettingHelper8("Invisible", "Include invisible targets", false));
   public final SettingHelper8 teammates = this.m$5(
      new SettingHelper8("Teammates", "Include players on your scoreboard team", false)
   );
   public final SettingHelper8 showOriginal = this.m$5(
      new SettingHelper8("Show Original", "Also draw the original box with a faint white outline", false)
   );
   public final SettingHelper3 renderRange = this.m$5(
      new SettingHelper3(
         "Render Range", "Maximum display distance; does not change interaction reach", 16.0, 4.0, 64.0, 1.0, " blocks"
      )
   );
   public final SettingHelper3 lineWidth = this.m$5(
      new SettingHelper3("Line Width", "Outline thickness", 1.5, 1.0, 4.0, 0.25)
   );
   public final SettingHelper color = this.m$5(new SettingHelper("Color", "Expanded box color", -861043201).m$1e());
   public final SettingHelper targetColor = this.m$5(
      new SettingHelper("Target Color", "Color of the selected entity", -9112146)
   );

   public HitBoxModule() {
      this("Expands client selection boxes. Servers and anticheats can reject expanded hits.");
   }

   protected HitBoxModule(String var1) {
      super("HitBox", var1, LegacyCategory.COMBAT);
      this.showOriginal.m$1i(this.enableRender::get);
      this.renderRange.m$1i(this.enableRender::get);
      this.lineWidth.m$1i(this.enableRender::get);
      this.color.m$1i(this.enableRender::get);
      this.targetColor.m$1i(this.enableRender::get);
      this.teammates.m$1i(this.players::get);
   }

   public boolean m$32(MinecraftClient var1) {
      if (this.isEnabled()
         && var1.world != null
         && var1.player != null
         && var1.player.isAlive()
         && !var1.player.isSpectator()
         && var1.getCameraEntity() == var1.player) {
         FreecamModule var2 = FreecamModule.m$25();
         return (var2 == null || !var2.m$32()) && !this.m$4i();
      } else {
         return false;
      }
   }

   protected boolean m$4i() {
      return false;
   }

   public boolean m$0(MinecraftClient var1, Entity var2) {
      if (Singleplayer.m$4(var2)) {
         return false;
      } else if (var1.player != null
         && var2 != var1.player
         && var2.getEntityWorld() == var1.world
         && !var2.isRemoved()
         && var2.isAlive()
         && var2.canHit()
         && !var2.isSpectator()
         && var2.getRootVehicle() != var1.player.getRootVehicle()
         && (this.invisible.get() || !var2.isInvisible())) {
         return var2 instanceof PlayerEntity
            ? this.players.get() && (this.teammates.get() || !var1.player.isTeammate(var2))
            : this.mobs.get() && var2 instanceof MobEntity;
      } else {
         return false;
      }
   }

   public Box m$5t(Entity var1) {
      return var1.getBoundingBox()
         .expand(var1.getTargetingMargin())
         .expand(this.expand.get(), this.verticalExpand.get(), this.expand.get());
   }

   public EntityHitResult m$1w(
      EntityHitResult var1, Entity var2, Vec3d var3, Vec3d var4, Box var5, Predicate<Entity> var6, double var7
   ) {
      MinecraftClient var10 = MinecraftClient.getInstance();
      if (this.m$32(var10)
         && var2 == var10.player
         && var10.currentScreen == null
         && (this.expand.get() != 0.0 || this.verticalExpand.get() != 0.0)) {
         EntityHitResult var11 = var1;
         double var12 = var1 == null ? var7 : Math.min(var7, var3.squaredDistanceTo(var1.getPos()));
         double var14 = var10.player.getEntityInteractionRange() * var10.player.getEntityInteractionRange();
         Box var16 = var5.expand(this.expand.get(), this.verticalExpand.get(), this.expand.get());

         for (Entity var18 : var10.world.getOtherEntities(var2, var16, var6)) {
            if (this.m$0(var10, var18)
               && !(var18.getBoundingBox().squaredMagnitude(var3) > var14)
               && var10.player.canSee(var18)) {
               Box var19 = this.m$5t(var18);
               Vec3d var20 = var19.contains(var3) ? var3 : var19.raycast(var3, var4).orElse(null);
               if (var20 != null) {
                  double var21 = var3.squaredDistanceTo(var20);
                  if (var21 < var12) {
                     var12 = var21;
                     var11 = new EntityHitResult(var18, var20);
                  }
               }
            }
         }

         return var11;
      } else {
         return var1;
      }
   }

   @Override
   protected void m$41() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.world != null && var1.player != null && var1.gameRenderer != null) {
         var1.gameRenderer.updateCrosshairTarget(1.0F);
      }
   }
}
