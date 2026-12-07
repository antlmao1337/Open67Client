package com.sixtyseven.loader.mixin;

import com.sixtyseven.loader.runtime.FakeStatsFeature;
import com.sixtyseven.module.impl.NameProtectModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
   private static final String WIDTH = "Lnet/minecraft/client/gui/Font;width(Lnet/minecraft/network/chat/FormattedText;)I";
   private static final String DRAW = "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)V";

   @Inject(
      method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V",
      at = @At("HEAD")
   )
   private void h0(CallbackInfo var1) {
      if (FakeStatsFeature.instance != null) {
         FakeStatsFeature.instance.m$i();
      }
   }

   @ModifyArgs(
      method = "method_55439",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/hud/InGameHud$SidebarEntry;<init>(Lnet/minecraft/text/Text;Lnet/minecraft/text/Text;I)V"
      )
   )
   private void h1(Args var1) {
      FakeStatsFeature var2 = FakeStatsFeature.instance;
      if (var2 != null) {
         Text var3 = var1.get(1);
         FakeStatsFeature.NameData var4 = var2.m$51(var1.get(0), var3);
         if (var4 != null) {
            var1.set(0, var4.name());
            if (var4.score() != var3) {
               var1.set(1, var4.score());
               var1.set(2, MinecraftClient.getInstance().textRenderer.getWidth(var4.score()));
            }
         }
      }
   }

   @ModifyArg(
      method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/font/TextRenderer;getWidth(Lnet/minecraft/text/StringVisitable;)I",
         ordinal = 0
      ),
      index = 0
   )
   private StringVisitable h2(StringVisitable var1) {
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
   private StringVisitable h3(StringVisitable var1) {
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
   private Text h4(Text var1) {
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
   private Text h5(Text var1) {
      return (Text)protect(var1);
   }

   private static StringVisitable protect(StringVisitable var0) {
      NameProtectModule var1 = NameProtectModule.active();
      return (StringVisitable)(var1 != null && var0 instanceof Text var2 ? var1.m$z(var2) : var0);
   }
}
