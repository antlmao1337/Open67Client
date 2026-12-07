package com.sixtyseven.emotes;

import com.sixtyseven.SixtysevenHelper;
import java.util.Locale;
import net.minecraft.sound.SoundEvent;

public enum EmoteType {
   TAKE_THE_L(
      "Take the L", 58227, com.sixtyseven.emotes.choreography.EmoteType.TAKE_THE_L, 150.0F, 25267L, "take_the_l", false
   ),
   HOPPIN_DIH(
      "Hoppin dih", 57990, com.sixtyseven.emotes.choreography.EmoteType.HOPPIN_DIH, 146.0F, 15045L, "hoppin_dih", true
   ),
   WIZOX_BAN(
      "Wizox ban this guy",
      57688,
      com.sixtyseven.emotes.choreography.EmoteType.WIZOX_BAN,
      136.6F,
      32000L,
      "sidewave",
      false
   ),
   FAREX_PEARL(
      "Farex pull my pearl",
      57922,
      com.sixtyseven.emotes.choreography.EmoteType.FAREX_PULL_MY_PEARL,
      128.4F,
      13200L,
      "pulse_pop",
      false
   ),
   TWERKING("Twerking", 57554, com.sixtyseven.emotes.choreography.EmoteType.TWERKING, 145.0F, 14371L, "twerking", false),
   JERKING_OFF(
      "Jerking off",
      58386,
      com.sixtyseven.emotes.choreography.EmoteType.JERKING_OFF,
      78.0F,
      12000L,
      "confetti_buildup",
      false
   ),
   ORANGE_JUSTICE(
      "Orange justice",
      57718,
      com.sixtyseven.emotes.choreography.EmoteType.ORANGE_JUSTICE,
      121.6F,
      29433L,
      "orange_justice",
      false
   ),
   PASSINHO(
      "Passinho do jamal",
      58297,
      com.sixtyseven.emotes.choreography.EmoteType.PASSINHO_DO_JAMAL,
      170.0F,
      11433L,
      "passinho_do_jamal",
      false
   ),
   LUSH_LIFE(
      "Lush life", 57586, com.sixtyseven.emotes.choreography.EmoteType.LUSH_LIFE, 98.0F, 14419L, "lush_life", false
   ),
   WHOLESOME_MOMENT(
      "Drdonutt wholesome moment",
      57700,
      com.sixtyseven.emotes.choreography.EmoteType.SHUFFLE,
      124.0F,
      38900L,
      "neon_shuffle",
      true
   );

   public final String label;
   public final int icon;
   public final float duration;
   public final boolean loop = false;
   public final com.sixtyseven.emotes.choreography.EmoteType dance;
   public final float bpm;
   public final SoundEvent music;
   public final boolean walkable;

   private EmoteType(
      String var3,
      int var4,
      com.sixtyseven.emotes.choreography.EmoteType var5,
      float var6,
      long var7,
      String var9,
      boolean var10
   ) {
      this.label = var3;
      this.icon = var4;
      this.duration = (float)var7 / 1000.0F;
      this.dance = var5;
      this.bpm = var6;
      this.music = SoundEvent.of(SixtysevenHelper.id("emote." + var9));
      this.walkable = var10;
   }

   public String lengthLabel() {
      int var1 = Math.round(this.duration);
      return String.format(Locale.ROOT, "%d:%02d", var1 / 60, var1 % 60);
   }
}
