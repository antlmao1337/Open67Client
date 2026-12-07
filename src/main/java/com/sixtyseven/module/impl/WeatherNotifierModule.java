package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.WeatherNotifierContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.shader.ShaderHelper2;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper5;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public abstract class WeatherNotifierModule extends Keybind {
   public final SettingHelper7 rain = this.m$o("Rain", true).m$5("Announce when rain starts and stops");
   public final SettingHelper7 thunder = this.m$o("Thunder", true).m$5("Announce when a thunderstorm starts and stops");
   public final SettingHelper7 sound = this.m$o("Sound", true).m$5("Play a bell on each change");
   public final SettingHelper8 output = this.m$3p("Output", "Notification", "Notification", "Chat", "Action Bar")
      .m$5("How the change is shown");

   protected abstract WeatherNotifierContract m$1s();

   protected WeatherNotifierModule() {
      super("Weather Notifier", ModuleCategory.WORLD, "A notification when the weather changes.");
      ShaderHelper2.m$0(this::k);
   }

   @Override
   protected void m$42() {
      this.k();
   }

   private void k() {
      WeatherNotifierContract var1 = this.m$1s();
      if (var1 != null) {
         var1.reset();
      }
   }

   @Override
   public void m$4f() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      ClientWorld var2 = var1.world;
      if (var2 != null && var1.player != null) {
         WeatherNotifierContract var3 = this.m$1s();
         if (var3 != null) {
            var3.update(var2.isRaining(), var2.isThundering(), this.rain.on(), this.thunder.on(), var2x -> {
               switch (var2x) {
                  case "storm":
                     this.k(var1, 57780, "Thunderstorm", "A storm rolls in", true);
                     break;
                  case "calm":
                     this.k(var1, 57720, "Storm cleared", "The thunder has passed", false);
                     break;
                  case "rain":
                     this.k(var1, 57486, "Rain", "Rain starts to fall", true);
                     break;
                  case "dry":
                     this.k(var1, 57720, "Skies cleared", "The rain has stopped", false);
               }
            });
         }
      }
   }

   private void k(MinecraftClient var1, int var2, String var3, String var4, boolean var5) {
      if (this.output.is("Notification")) {
         ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.INFO, var2, var3, var4);
      } else {
         MutableText var7 = Text.literal("[67] ")
            .withColor(UiHelper2.m$0() & 16777215)
            .append(Text.literal(var3 + " - " + var4).withColor(16118776));
         var1.player.sendMessage(var7, this.output.is("Action Bar"));
      }

      if (this.sound.on()) {
         var1.getSoundManager()
            .play(PositionedSoundInstance.ui(SoundEvents.BLOCK_NOTE_BLOCK_BELL.value(), var5 ? 1.2F : 0.8F, 0.6F));
      }
   }
}
