package com.sixtyseven.emotes;

import com.sixtyseven.config.Pink;
import com.sixtyseven.emotes.choreography.ChoreographyHelper10;
import com.sixtyseven.emotes.choreography.ChoreographyHelper13;
import com.sixtyseven.emotes.choreography.ChoreographyHelper2;
import com.sixtyseven.emotes.choreography.ChoreographyHelper4;
import com.sixtyseven.emotes.choreography.ChoreographyHelper7;
import com.sixtyseven.render.shader.ShaderHelper2;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.jspecify.annotations.Nullable;

public final class EmotesHelper5 {
   public static final int SLOTS = EmoteType.values().length;
   private static final float k = 0.25F;
   private static final ChoreographyHelper10 b = new ChoreographyHelper10();
   private static @Nullable EmoteType O;
   private static long B;
   private static long q;
   private static @Nullable Perspective h;
   private static @Nullable ChoreographyHelper7 a;
   private static boolean l;
   private static Supplier<Perspective> X = () -> null;
   private static Consumer<EmoteType> r = var0 -> {};

   public static void m$4(Supplier<Perspective> var0, Consumer<EmoteType> var1) {
      X = var0;
      r = var1;
   }

   private EmotesHelper5() {
   }

   public static EmoteType[] wheel() {
      EmoteType[] var1 = new EmoteType[SLOTS];
      String[] var2 = Pink.m$0().emoteWheel;
      if (var2 == null || var2.length != SLOTS) {
         var2 = m$1();
         Pink.m$0().emoteWheel = var2;
         Pink.m$1();
      }

      for (int var3 = 0; var3 < SLOTS && var3 < var2.length; var3++) {
         try {
            var1[var3] = var2[var3] != null && !var2[var3].isEmpty() ? EmoteType.valueOf(var2[var3]) : null;
         } catch (IllegalArgumentException var5) {
            var1[var3] = null;
         }
      }

      return var1;
   }

   public static String[] m$1() {
      EmoteType[] var1 = EmoteType.values();
      String[] var2 = new String[var1.length];
      int var3 = 0;

      while (var3 < var1.length) {
         var2[var3] = var1[var3].name();
         var3++;
         if (false) {
            break;
         }
      }

      return var2;
   }

   public static void m$6(int var0, @Nullable EmoteType var1) {
      String[] var2 = Arrays.copyOf(Pink.m$0().emoteWheel, SLOTS);
      var2[var0] = var1 == null ? "" : var1.name();
      Pink.m$0().emoteWheel = var2;
      Pink.m$1();
   }

   public static boolean m$2(EmoteType var0) {
      for (EmoteType var5 : wheel()) {
         if (var5 == var0) {
            return true;
         }
      }

      return false;
   }

   public static void m$5(EmoteType var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      stop();
      if (var0.dance == com.sixtyseven.emotes.choreography.EmoteType.ORANGE_JUSTICE) {
         ChoreographyHelper13.m$1();
      }

      O = var0;
      B = System.nanoTime();
      q = 0L;
      if (var1.player != null && Pink.m$0().emoteThirdPerson && h == null) {
         Perspective var2 = X.get();
         h = var2 != null ? var2 : var1.options.getPerspective();
         var1.options.setPerspective(var0.walkable ? Perspective.THIRD_PERSON_BACK : Perspective.THIRD_PERSON_FRONT);
      }

      a = new ChoreographyHelper7(var0.music, () -> Pink.m$0().emoteMusicVolume / 100.0);
      var1.getSoundManager().play(a);
      r.accept(var0);
   }

   public static void stop() {
      k(false);
   }

   private static void k(boolean var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (!var0) {
         b.clear();
      }

      l = false;
      if (a != null) {
         a.cancel();
         var1.getSoundManager().stop(a);
         a = null;
      }

      O = null;
      if (h != null) {
         var1.options.setPerspective(h);
         h = null;
      }
   }

   public static @Nullable EmoteType playing() {
      return O;
   }

   public static float time() {
      if (O == null) {
         return 0.0F;
      } else {
         float var0 = k();
         Objects.requireNonNull(O);
         return var0;
      }
   }

   private static float k() {
      long var1 = System.nanoTime();
      if (MinecraftClient.getInstance().isPaused()) {
         if (q == 0L) {
            q = var1;
         }

         var1 = q;
      } else if (q != 0L) {
         B = B + (var1 - q);
         q = 0L;
      }

      return (float)(var1 - B) / 1.0E9F;
   }

   public static void m$7() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      b.m$2(var0);
      EmoteType var1 = O;
      if (var1 != null) {
         if (var0.player != null && var0.player.isAlive()) {
            float var2 = k();
            if (var1.dance == com.sixtyseven.emotes.choreography.EmoteType.JERKING_OFF
               && !l
               && !var0.isPaused()
               && var2 >= 11.2F) {
               b.m$0(var0);
               l = true;
            }

            Objects.requireNonNull(var1);
            if (var2 >= var1.duration) {
               k(true);
            } else if (!(var2 <= 0.25F)) {
               boolean var3 = var0.options.forwardKey.isPressed()
                  || var0.options.backKey.isPressed()
                  || var0.options.leftKey.isPressed()
                  || var0.options.rightKey.isPressed()
                  || var0.options.jumpKey.isPressed();
               boolean var4 = var0.options.sneakKey.isPressed()
                  || var0.options.attackKey.isPressed()
                  || var0.options.useKey.isPressed()
                  || var0.player.hurtTime > 0
                  || var0.player.hasVehicle();
               if (var3 && !var1.walkable || var4) {
                  stop();
               }
            }
         } else {
            stop();
         }
      }
   }

   public static void m$0(BipedEntityModel<?> var0, PlayerEntityRenderState var1) {
      EmoteType var2 = O;
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var2 != null && var3.player != null && var1.id == var3.player.getId()) {
         float var4 = time();
         float var5 = var2.duration - var4;
         boolean var6 = var2.dance == com.sixtyseven.emotes.choreography.EmoteType.LUSH_LIFE
            || var2.dance == com.sixtyseven.emotes.choreography.EmoteType.TWERKING;
         float var7 = var2.dance == com.sixtyseven.emotes.choreography.EmoteType.HOPPIN_DIH
            ? 0.08F
            : (var6 ? 0.1F : 0.24F);
         float var8 = k(Math.clamp(var4 / var7, 0.0F, 1.0F));
         float var9 = k(Math.clamp(var5 / (var6 ? 0.08F : 0.34F), 0.0F, 1.0F));
         ChoreographyHelper2.m$0(var0, var2.dance, var4, var2.bpm, Math.min(var8, var9));
      }
   }

   public static boolean m$3(int var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      return O != null
         && O.dance == com.sixtyseven.emotes.choreography.EmoteType.JERKING_OFF
         && var1.player != null
         && var1.player.getId() == var0;
   }

   private static float k(float var0) {
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   static {
      ShaderHelper2.m$1((var0, var1, var2, var3) -> ChoreographyHelper4.render(var0, var1, var2, b));
      ShaderHelper2.m$0(() -> {
         stop();
         b.clear();
      });
   }
}
