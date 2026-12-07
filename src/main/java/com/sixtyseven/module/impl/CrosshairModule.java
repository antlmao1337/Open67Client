package com.sixtyseven.module.impl;

import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.hud.Fps;
import com.sixtyseven.loader.contracts.CrosshairContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.render.font.InvalidFont;
import com.sixtyseven.ui.UiHelper2;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.Window;
import net.minecraft.util.hit.EntityHitResult;

public abstract class CrosshairModule extends Keybind implements CrosshairContract.CallbackLA {
   private static final String F = "67";
   private static final float h = 1.0869565F;
   private static final int n = 5;
   private static final float K = 1.5F;
   private static final float u = 0.6F;
   private static final float[] D = k();
   private static final RenderHelper2 x = new RenderHelper2();
   public final SettingHelper8 style = this.m$3p(
         "Style", "Cross", "Dot", "Cross", "Circle", "T-Shape", "Brackets", "Chevron", "67"
      )
      .m$5("Crosshair shape");
   public final SettingHelper4 size = this.number("Size", 7.0, 2.0, 24.0, 1.0, "px").m$5("Overall crosshair size");
   public final SettingHelper4 thickness = this.number("Thickness", 2.0, 1.0, 6.0, 0.5, "px")
      .m$5("Line and dot thickness");
   public final SettingHelper4 gap = this.number("Gap", 3.0, 0.0, 12.0, 1.0, "px")
      .m$5("Centre gap for the line styles");
   public final SettingHelper10 color;
   public final SettingHelper7 rainbow;
   public final SettingHelper7 react;
   public final SettingHelper10 targetColor;
   public final SettingHelper7 centerDot;
   public final SettingHelper7 outline;
   public final SettingHelper7 glow;
   public final SettingHelper7 hideVanilla;
   public final SettingHelper7 thirdPerson;
   private float E;

   protected abstract CrosshairContract m$5y();

   protected CrosshairModule(ModuleCategory var1) {
      super("Crosshair", var1, "A crisp, fully customisable crosshair that reacts to targets.");
      this.m$2n("Colours");
      this.color = this.color("Color", -40008).m$5("Crosshair colour; follows your accent until you change it");
      this.rainbow = this.m$o("Rainbow", false).m$5("Cycle through the rainbow");
      this.react = this.m$o("React to targets", true).m$5("Ease to the target colour while you aim at an entity");
      this.targetColor = this.color("Target color", -1)
         .m$5("Colour while an entity is under the crosshair")
         .m$r(this.react::on);
      this.m$2n("Details");
      this.centerDot = this.m$o("Center dot", false).m$5("Add a filled dot at the very centre");
      this.outline = this.m$o("Outline", true).m$5("Dark border for contrast on any background");
      this.glow = this.m$o("Glow", false).m$5("Soft glow behind the crosshair");
      this.hideVanilla = this.m$o("Hide vanilla", true).m$5("Hide Minecraft's default crosshair");
      this.thirdPerson = this.m$o("Show in third person", false).m$5("Keep the crosshair in the F5 views");
      HudElementRegistry.replaceElement(
         VanillaHudElements.CROSSHAIR, var1x -> (var2, var3) -> this.k(var2, var3, var1x)
      );
   }

   private void k(DrawContext var1, RenderTickCounter var2, HudElement var3) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      CrosshairContract var5 = this.isEnabled() ? this.m$5y() : null;
      boolean var6 = var5 != null && this.k(var4);
      if (!var6 || !this.hideVanilla.on()) {
         var3.render(var1, var2);
      }

      if (var6) {
         Window var7 = var4.getWindow();
         float var8 = Fps.uiScale();
         x.m$2(var1, var8 / var7.getScaleFactor());
         this.k(
            x,
            x.m$z(var7.getFramebufferWidth() / var8 / 2.0F),
            x.m$10(var7.getFramebufferHeight() / var8 / 2.0F),
            var4,
            var5
         );
         x.m$8();
      }
   }

   private boolean k(MinecraftClient var1) {
      if (var1.options.hudHidden || var1.getDebugHud().shouldShowDebugHud()) {
         return false;
      } else {
         return !var1.options.getPerspective().isFirstPerson() && !this.thirdPerson.on()
            ? false
            : var1.player == null || !var1.player.isSpectator() || var1.crosshairTarget instanceof EntityHitResult;
      }
   }

   private int k(float var1, MinecraftClient var2) {
      int var4;
      label28: {
         if (this.rainbow.on()) {
            float var5 = (float)(System.nanoTime() % 3000000000L) / 3.0E9F * 360.0F;
            var4 = RenderHelper.m$4(var5, 0.85F, 1.0F, 255);
            if (true) {
               break label28;
            }
         }

         var4 = this.color.m$e() ? UiHelper2.accent() : this.color.color();
      }

      float var6 = this.react.on() && var2.targetedEntity != null ? 1.0F : 0.0F;
      this.E = AnimationHelper3.m$0(this.E, var6, 18.0F, var1);
      return RenderHelper.m$6(var4, this.targetColor.color(), this.E);
   }

   private void k(RenderHelper2 var1, float var2, float var3, MinecraftClient var4, CrosshairContract var5) {
      int var6 = this.k(var1.dt, var4);
      int var7 = this.outline.on() ? -1342177280 : 0;
      float var8 = this.thickness.m$7();
      float var9 = this.size.m$7();
      float var10 = this.gap.m$7();
      if (this.glow.on()) {
         float var11 = var9 + 2.0F;
         var1.m$y(var2 - var11, var3 - var11, var11 * 2.0F, var11 * 2.0F, var11, 6.0F, RenderHelper.m$e(var6, 0.45F));
      }

      var5.draw(this, this.style.get(), var2, var3, var9, var8, var10, var6, var7, this.centerDot.on());
   }

   @Override
   public void line(float var1, float var2, float var3, float var4, float var5, int var6) {
      x.m$h(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void circle(float var1, float var2, float var3, int var4) {
      x.m$5(var1, var2, var3, var4);
   }

   @Override
   public void ring(float var1, float var2, float var3, float var4, int var5) {
      x.m$t(var1, var2, var3, var4, var5);
   }

   @Override
   public void chevron(float var1, float var2, float var3, float var4, float var5, int var6) {
      x.m$4(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void digits(float var1, float var2, float var3, int var4) {
      k(x, var1, var2, var3, var4);
   }

   private static void k(RenderHelper2 var0, float var1, float var2, float var3, int var4) {
      InvalidFont var6 = InterRegular.EnumLA.XUONG.regular();
      float var7 = var3 * 2.4F * 1.0869565F;
      int var8 = 0;

      while (true) {
         if (var8 >= D.length) {
            var0.m$14(var6, "67", var1, var2, var7, var4);
            break;
         }

         float var9 = (var8 % 5 - 2) * 1.5F;
         float var10 = (var8 / 5 - 2) * 1.5F;
         var0.m$14(var6, "67", var1 + var9, var2 + var10, var7, RenderHelper.m$e(var4, 0.6F * D[var8]));
         if (false) {
            break;
         }

         var8++;
      }
   }

   private static float[] k() {
      float[] var0 = new float[25];
      float var1 = 0.0F;

      for (int var2 = 0; var2 < var0.length; var2++) {
         float var3 = (var2 % 5 - 2) * 1.5F;
         float var4 = (var2 / 5 - 2) * 1.5F;
         var0[var2] = (float)Math.exp(-(var3 * var3 + var4 * var4) / 10.58F);
         var1 += var0[var2];
      }

      for (int var5 = 0; var5 < var0.length; var5++) {
         var0[var5] /= var1;
      }

      return var0;
   }
}
