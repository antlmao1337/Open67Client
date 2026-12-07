package com.sixtyseven.emotes;

import com.sixtyseven.emotes.choreography.ChoreographyHelper13;
import com.sixtyseven.emotes.choreography.ChoreographyHelper2;
import com.sixtyseven.emotes.choreography.ChoreographyHelper3;
import com.sixtyseven.emotes.choreography.ChoreographyInterface;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.render.entity.model.BipedEntityModel;

public final class EmotesHelper2 {
   private static final Map<EmoteType, EmotesHelper2.StartData> k = new EnumMap<>(EmoteType.class);

   private EmotesHelper2() {
   }

   public static float m$4(EmoteType var0) {
      EmotesHelper2.StartData var1 = k.get(var0);
      return var1.still - var1.start;
   }

   public static float m$0(EmoteType var0) {
      return k.get(var0).length;
   }

   public static float m$3(EmoteType var0, float var1) {
      EmotesHelper2.StartData var2 = k.get(var0);
      return var2.start + (var1 % var2.length + var2.length) % var2.length;
   }

   public static float m$1(EmoteType var0, float var1) {
      EmotesHelper2.StartData var2 = k.get(var0);
      if (var2.breath <= 0.0F) {
         return 1.0F;
      } else {
         float var3 = m$3(var0, var1) - var2.start;
         float var4 = Math.min(1.0F, Math.min(var3, var2.length - var3) / var2.breath);
         return var4 * var4 * (3.0F - 2.0F * var4);
      }
   }

   public static float m$5(EmoteType var0) {
      return var0 == EmoteType.TWERKING ? 180.0F : 0.0F;
   }

   public static void m$2(BipedEntityModel<?> var0, EmoteType var1, float var2, float var3) {
      if (var1.dance == com.sixtyseven.emotes.choreography.EmoteType.ORANGE_JUSTICE) {
         ChoreographyHelper13.m$1();
      }

      var0.resetTransforms();
      ((ChoreographyInterface)var0).sixtyseven$orangeJusticeRig().m$2();
      ChoreographyHelper3.m$2(var0);
      ChoreographyHelper2.m$0(var0, var1.dance, var2, var1.bpm, var3);
   }

   static {
      k.put(EmoteType.TAKE_THE_L, new EmotesHelper2.StartData(0.0F, 1.6F, 0.12F));
      k.put(EmoteType.HOPPIN_DIH, new EmotesHelper2.StartData(11.4F, 3.3000002F, 11.47F));
      k.put(EmoteType.WIZOX_BAN, new EmotesHelper2.StartData(2.73F, 2.17F, 2.89F));
      k.put(EmoteType.FAREX_PEARL, new EmotesHelper2.StartData(9.61F, 1.86F, 10.27F, 0.2F));
      k.put(EmoteType.TWERKING, new EmotesHelper2.StartData(5.73F, 1.57F, 6.13F));
      k.put(EmoteType.JERKING_OFF, new EmotesHelper2.StartData(8.87F, 2.0F, 9.0F));
      k.put(EmoteType.ORANGE_JUSTICE, new EmotesHelper2.StartData(4.5F, 2.85F, 4.97F, 0.18F));
      k.put(EmoteType.PASSINHO, new EmotesHelper2.StartData(4.8F, 3.53F, 4.8F));
      k.put(EmoteType.LUSH_LIFE, new EmotesHelper2.StartData(4.27F, 1.9F, 4.81F, 0.18F));
      k.put(
         EmoteType.WHOLESOME_MOMENT, new EmotesHelper2.StartData(0.0F, 480.0F / EmoteType.WHOLESOME_MOMENT.bpm, 0.6F)
      );
   }

   private record StartData(float start, float length, float still, float breath) {
      StartData(float var1, float var2, float var3) {
         this(var1, var2, var3, 0.0F);
      }
   }
}
