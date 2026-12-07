package com.sixtyseven.ui;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.config.Pink;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;

public final class UiHelper {
   private static final Map<UiHelper.EnumLA, Long> k = new EnumMap<>(UiHelper.EnumLA.class);

   private UiHelper() {
   }

   public static void m$0(UiHelper.EnumLA var0) {
      m$0(var0, 1.0F, 1.0F);
   }

   public static void m$0(UiHelper.EnumLA var0, float var1) {
      m$0(var0, var1, 1.0F);
   }

   public static void m$0(UiHelper.EnumLA var0, float var1, float var2) {
      Pink var3 = Pink.m$0();
      if (var3.sounds) {
         if (var0 != UiHelper.EnumLA.HOVER || var3.hoverSounds) {
            if (var0 != UiHelper.EnumLA.TYPE || var3.typingSounds) {
               long var4 = System.currentTimeMillis();
               if (var0.throttleMs > 0L) {
                  Long var6 = k.get(var0);
                  if (var6 != null && var4 - var6 < var0.throttleMs) {
                     return;
                  }
               }

               k.put(var0, var4);
               float var7 = var0.volume * var2 * var3.volume;
               if (!(var7 <= 0.001F)) {
                  MinecraftClient.getInstance()
                     .getSoundManager()
                     .play(
                        PositionedSoundInstance.ui(
                           var0.event, Math.max(0.5F, Math.min(2.0F, var1)), Math.min(1.0F, var7)
                        )
                     );
               }
            }
         }
      }
   }

   public static enum EnumLA {
      CLICK("click", 0.55F, 0L),
      HOVER("hover", 0.35F, 45L),
      TOGGLE_ON("toggle_on", 0.6F, 0L),
      TOGGLE_OFF("toggle_off", 0.55F, 0L),
      OPEN("open", 0.6F, 0L),
      CLOSE("close", 0.5F, 0L),
      EXPAND("expand", 0.5F, 0L),
      COLLAPSE("collapse", 0.45F, 0L),
      SLIDER("slider", 0.45F, 38L),
      TAB("tab", 0.5F, 0L),
      TYPE("type", 0.4F, 28L),
      PICKUP("pickup", 0.5F, 0L),
      DROP("drop", 0.5F, 0L),
      NOTIFY("notify", 0.5F, 0L),
      SUCCESS("success", 0.55F, 0L),
      ERROR("error", 0.55F, 0L),
      SNAP("snap", 0.5F, 30L),
      WHEEL("wheel", 0.5F, 0L),
      LINK("link", 0.5F, 60L),
      MERGE("merge", 0.6F, 0L),
      SPLIT("split", 0.55F, 0L);

      final SoundEvent event;
      final float volume;
      final long throttleMs;

      private EnumLA(String var3, float var4, long var5) {
         this.event = SoundEvent.of(SixtysevenHelper.id("ui." + var3));
         this.volume = var4;
         this.throttleMs = var5;
      }
   }
}
