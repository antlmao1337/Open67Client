package com.sixtyseven.mixin;

import com.sixtyseven.module.impl.NameProtectModule;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
   private static final String WIDTH = "Lnet/minecraft/client/gui/Font;width(Lnet/minecraft/network/chat/FormattedText;)I";
   private static final String DRAW = "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)V";

   @ModifyArg(
      method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/font/TextRenderer;getWidth(Lnet/minecraft/text/StringVisitable;)I",
         ordinal = 0
      ),
      index = 0
   )
   private StringVisitable h0(StringVisitable var1) {
      return protect(var1);
   }

   @ModifyArg(
      method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/font/TextRenderer;getWidth(Lnet/minecraft/text/StringVisitable;)I",
         ordinal = 1
      ),
      index = 0
   )
   private StringVisitable h1(StringVisitable var1) {
      return protect(var1);
   }

   @ModifyArg(
      method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)V",
         ordinal = 0
      ),
      index = 1
   )
   private Text h2(Text var1) {
      return (Text)protect(var1);
   }

   @ModifyArg(
      method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)V",
         ordinal = 1
      ),
      index = 1
   )
   private Text h3(Text var1) {
      return (Text)protect(var1);
   }

   private static StringVisitable protect(StringVisitable var0) {
      NameProtectModule var1 = NameProtectModule.active();
      return (StringVisitable)(var1 != null && var0 instanceof Text var2 ? var1.m$z(var2) : var0);
   }
}
