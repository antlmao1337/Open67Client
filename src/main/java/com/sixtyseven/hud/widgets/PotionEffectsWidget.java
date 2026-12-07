package com.sixtyseven.hud.widgets;

import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.loader.contracts.PotionEffectsContract;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public abstract class PotionEffectsWidget extends Background {
   private final SettingHelper8 A = this.m$3p("Style", "Classic", "Classic", "Rings");
   private final SettingHelper7 u = this.m$o("Time ring", true).m$r(() -> this.A.is("Rings"));
   private final SettingHelper7 t = this.m$o("Effect colours", true).m$r(() -> this.A.is("Rings"));
   private final SettingHelper7 m = this.m$o("Blink when ending", true);
   private final SettingHelper8 E = this.m$3p("Sort", "Time left", "Time left", "Name");

   protected abstract PotionEffectsContract m$1s();

   protected PotionEffectsWidget() {
      super("Potion Effects", 57524, "Your active effects and how long they last.", false, 2, 1, 16.0F, 150.0F);
   }

   @Override
   public void render(RenderHelper2 var1, boolean var2) {
      PotionEffectsContract var4 = this.m$1s();
      if (var4 == null) {
         this.width = 150.0F;
         this.height = 24.0F;
         var1.m$14(InterRegular.MEDIUM, this.name, this.width / 2.0F, 12.0F, 11.5F, -6515539);
      } else {
         MinecraftClient var5 = MinecraftClient.getInstance();
         ArrayList<StatusEffectInstance> var6 = new ArrayList<>();
         if (var5.player != null) {
            var6.addAll(var5.player.getStatusEffects());
         }

         if (var6.isEmpty() && var2) {
            var6.add(new StatusEffectInstance(StatusEffects.SPEED, 3220, 1));
            var6.add(new StatusEffectInstance(StatusEffects.STRENGTH, 1480, 0));
            var6.add(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 160, 0));
         }

         if (var6.isEmpty()) {
            this.width = 150.0F;
            this.height = 0.0F;
         } else {
            if (this.E.get().equals("Name")) {
               var6.sort(Comparator.comparing(var1x -> k(var4, var1x)));
            } else {
               var6.sort(
                  Comparator.<StatusEffectInstance>comparingInt(
                        var1x -> var4.durationOrder(var1x.getDuration(), var1x.isInfinite())
                     )
                     .reversed()
               );
            }

            if (this.A.is("Classic")) {
               this.k(var1, var6, var4);
            } else {
               float var7 = 38.0F;
               float var8 = 120.0F;

               for (StatusEffectInstance var10 : var6) {
                  var8 = Math.max(var8, 50.0F + var1.width(InterRegular.SEMIBOLD, k(var4, var10), 13.5F) + 16.0F);
               }

               this.width = var8;
               this.height = var6.size() * var7 + 8.0F;
               HudHelper3.m$1(var1, this, 0.0F, 0.0F, this.width, this.height, 10.0F);
               float var18 = 4.0F;

               for (StatusEffectInstance var11 : var6) {
                  float var12 = 23.0F;
                  float var13 = var18 + var7 / 2.0F;
                  boolean var14 = var4.ending(var11.getDuration(), var11.isInfinite());
                  int var15 = 0xFF000000 | var11.getEffectType().value().getColor();
                  var1.m$5(var12, var13, 17.0F, 184549375);
                  if (this.u.on() && !var11.isInfinite()) {
                     float var16 = var4.ringFraction(var11.getDuration());
                     var1.m$t(var12, var13, 16.0F, 2.5F, 352321535);
                     int var17 = var14
                        ? -2055622
                        : (this.t.on() ? RenderHelper.m$6(var15, -1, 0.15F) : UiHelper2.accent());
                     var1.m$1(var12, var13, 16.0F, 2.5F, 0.0F, (float)((Math.PI * 2) * var16), var17);
                  }

                  float var20 = var4.blink(var14, this.m.on(), var1.time);
                  var1.m$n(var20);
                  var1.m$m();
                  var1.m$1a(var1.m$z(var12 - 9.0F), var1.m$10(var13 - 9.0F));
                  var1.m$b()
                     .drawGuiTexture(
                        RenderPipelines.GUI_TEXTURED,
                        InGameHud.getEffectTexture(var11.getEffectType()),
                        0,
                        0,
                        18,
                        18,
                        RenderHelper.m$e(-1, var1.m$0())
                     );
                  var1.m$j();
                  var1.m$k();
                  var1.m$15(InterRegular.SEMIBOLD, k(var4, var11), 50.0F, var13 - 6.5F, 13.5F, -790792);
                  var1.m$15(
                     InterRegular.MEDIUM,
                     var4.time(var11.getDuration(), var11.isInfinite()),
                     50.0F,
                     var13 + 8.0F,
                     11.5F,
                     var14 ? -2055622 : -6515539,
                     true
                  );
                  var18 += var7;
                  if (false) {
                     break;
                  }
               }
            }
         }
      }
   }

   private void k(RenderHelper2 var1, List<StatusEffectInstance> var2, PotionEffectsContract var3) {
      float var5 = 24.0F;
      float var6 = 7.0F;
      float var7 = 18.0F;
      float var8 = 13.5F;
      float var9 = 110.0F;

      for (StatusEffectInstance var11 : var2) {
         var9 = Math.max(
            var9,
            var6
               + var7
               + 6.0F
               + var1.width(InterRegular.SEMIBOLD, k(var3, var11), var8)
               + 10.0F
               + var1.width(InterRegular.SEMIBOLD, var3.time(var11.getDuration(), var11.isInfinite()), var8, true)
               + var6
         );
      }

      this.width = var9;
      this.height = var2.size() * var5;
      boolean var23 = this.m$9();
      boolean var24 = HudHelper3.m$0(this);
      float var12 = 0.0F;

      for (StatusEffectInstance var14 : var2) {
         String var15 = k(var3, var14);
         String var16 = var3.time(var14.getDuration(), var14.isInfinite());
         float var17 = var1.width(InterRegular.SEMIBOLD, var16, var8, true);
         float var18 = var6 + var7 + 6.0F + var1.width(InterRegular.SEMIBOLD, var15, var8) + 10.0F + var17 + var6;
         float var19 = var23 ? var9 - var18 : 0.0F;
         float var20 = var12 + var5 / 2.0F;
         boolean var21 = var3.ending(var14.getDuration(), var14.isInfinite());
         if (var24) {
            HudHelper3.m$3(var1, var19, var12 + 1.0F, var18, var5 - 2.0F, 6.0F);
         }

         float var22 = var3.blink(var21, this.m.on(), var1.time);
         var1.m$n(var22);
         var1.m$m();
         var1.m$1a(var1.m$z(var19 + var6), var1.m$10(var20 - var7 / 2.0F));
         var1.m$b()
            .drawGuiTexture(
               RenderPipelines.GUI_TEXTURED,
               InGameHud.getEffectTexture(var14.getEffectType()),
               0,
               0,
               (int)var7,
               (int)var7,
               RenderHelper.m$e(-1, var1.m$0())
            );
         var1.m$j();
         var1.m$k();
         var1.m$15(InterRegular.SEMIBOLD, var15, var19 + var6 + var7 + 6.0F, var20, var8, -790792);
         if (var21) {
            var1.m$15(InterRegular.SEMIBOLD, var16, var19 + var18 - var6 - var17, var20, var8, -2055622, true);
         } else {
            HudHelper3.m$5(var1, InterRegular.SEMIBOLD, var16, var19 + var18 - var6 - var17, var20, var8);
         }

         var12 += var5;
      }
   }

   private static String k(PotionEffectsContract var0, StatusEffectInstance var1) {
      return var0.name(var1.getEffectType().value().getName().getString(), var1.getAmplifier());
   }
}
