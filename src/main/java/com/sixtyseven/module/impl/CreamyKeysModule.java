package com.sixtyseven.module.impl;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.config.Pink;
import com.sixtyseven.loader.contracts.CreamyKeysContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;

public abstract class CreamyKeysModule extends Keybind {
   private static final String[] o = new String[]{"creamy", "clacky", "thocky", "honey_creamy"};
   private static final int F = 12;
   private static final SoundEvent[][] D = new SoundEvent[o.length][12];
   private static final SoundEvent[][] E = new SoundEvent[o.length][12];
   private static final SoundEvent t = k("creamy_keys.mouse_left");
   private static final SoundEvent K = k("creamy_keys.mouse_right");
   private static final SoundEvent h = k("creamy_keys.mouse_middle");
   private static final SoundEvent u = k("creamy_keys.mouse_left_release");
   private static final SoundEvent x = k("creamy_keys.mouse_right_release");
   private static final SoundEvent m = k("creamy_keys.mouse_middle_release");
   private static final SoundEvent n = k("creamy_keys.scroll_up");
   private static final SoundEvent I = k("creamy_keys.scroll_down");
   private static CreamyKeysModule L;
   public final SettingHelper8 soundStyle;
   public final SettingHelper7 keyboard;
   public final SettingHelper4 keyboardVolume;
   public final SettingHelper4 releaseVolume;
   public final SettingHelper7 mouse;
   public final SettingHelper4 mouseVolume;
   public final SettingHelper7 scrollWheel;
   public final SettingHelper4 scrollVolume;
   public final SettingHelper4 pitch;
   public final SettingHelper4 variation;
   private final Map<Integer, CreamyKeysModule.ReleaseData> f = new HashMap<>();
   private final Map<Integer, CreamyKeysModule.ReleaseData> s = new HashMap<>();
   private double w;
   private long A;

   protected abstract CreamyKeysContract m$1s();

   protected CreamyKeysModule() {
      super("Creamy Keys", ModuleCategory.UTILITY, "Creamy, Clacky, Thocky and Honey Creamy press and release sounds.");
      this.soundStyle = this.m$3p("Sound style", "Creamy", "Creamy", "Clacky", "Thocky", "Honey Creamy")
         .m$5("Choose the keyboard recording");
      this.keyboard = this.m$o("Keyboard", true).m$5("Play keyboard sounds when pressing and releasing keys");
      this.keyboardVolume = this.number("Keyboard volume", 70.0, 0.0, 100.0, 5.0, "%")
         .m$5("Volume of keyboard presses and releases")
         .m$r(this.keyboard::on);
      this.releaseVolume = this.number("Release volume", 85.0, 0.0, 100.0, 5.0, "%")
         .m$5("How loudly the keyboard returns when you let go")
         .m$r(this.keyboard::on);
      this.mouse = this.m$o("Mouse", true).m$5("Play distinct left, right and middle mouse clicks");
      this.mouseVolume = this.number("Mouse volume", 65.0, 0.0, 100.0, 5.0, "%")
         .m$5("Volume of mouse button clicks")
         .m$r(this.mouse::on);
      this.scrollWheel = this.m$o("Scroll wheel", true).m$5("Play a soft notch while scrolling up or down");
      this.scrollVolume = this.number("Scroll volume", 50.0, 0.0, 100.0, 5.0, "%")
         .m$5("Volume of scroll wheel notches")
         .m$r(this.scrollWheel::on);
      this.pitch = this.number("Pitch", 100.0, 88.0, 112.0, 1.0, "%")
         .m$5("Lower for a deeper board, higher for a brighter one");
      this.variation = this.number("Natural variation", 2.0, 0.0, 8.0, 1.0, "%")
         .m$5("Tiny pitch differences without losing each key's identity");
      L = this;
   }

   public static CreamyKeysModule m$25() {
      return L;
   }

   public void m$49(int var1, int var2, int var3) {
      if (this.isEnabled() && this.keyboard.on() && MinecraftClient.getInstance().isWindowFocused()) {
         int var4 = var1 == -1 ? -var2 - 2 : var1;
         if (var3 == 0) {
            CreamyKeysModule.ReleaseData var8 = this.f.remove(var4);
            if (var8 != null) {
               this.k(var8.release(), this.keyboardVolume, var8.pitch(), this.releaseVolume.m$7() / 100.0F);
            }
         } else if (var3 == 1 && !this.f.containsKey(var4)) {
            int var5 = this.soundStyle.index();
            int var6 = this.k(var1 == -1 ? var4 : var1);
            float var7 = this.k(k_float(var1) * this.X(var4), true);
            this.f.put(var4, new CreamyKeysModule.ReleaseData(E[var5][var6], var7));
            this.k(D[var5][var6], this.keyboardVolume, var7, 1.0F);
         }
      } else {
         this.f.clear();
      }
   }

   public void m$4a(int var1, int var2) {
      if (!this.isEnabled() || !this.mouse.on() || !MinecraftClient.getInstance().isWindowFocused()) {
         this.s.clear();
      } else if (var2 == 0) {
         CreamyKeysModule.ReleaseData var6 = this.s.remove(var1);
         if (var6 != null) {
            this.k(var6.release(), this.mouseVolume, var6.pitch(), 1.0F);
         }
      } else if (var2 == 1 && !this.s.containsKey(var1)) {
         SoundEvent var3 = switch (var1) {
            case 1 -> K;
            case 2 -> h;
            default -> t;
         };

         SoundEvent var4 = switch (var1) {
            case 1 -> x;
            case 2 -> m;
            default -> u;
         };
         float var5 = this.k(this.X(var1 + 700), false);
         this.s.put(var1, new CreamyKeysModule.ReleaseData(var4, var5));
         this.k(var3, this.mouseVolume, var5, 1.0F);
      }
   }

   public void m$4b(double var1) {
      if (this.isEnabled() && this.scrollWheel.on() && Double.isFinite(var1) && var1 != 0.0) {
         this.w += var1;
         if (!(Math.abs(this.w) < 0.75)) {
            boolean var3 = this.w > 0.0;
            this.w = this.w - Math.copySign(Math.max(1.0, Math.floor(Math.abs(this.w))), this.w);
            long var4 = System.nanoTime();
            if (var4 - this.A >= 9000000L) {
               this.A = var4;
               this.k(var3 ? n : I, this.scrollVolume, this.k(1.0F, false), 1.0F);
            }
         }
      }
   }

   @Override
   protected void m$41() {
      this.f.clear();
      this.s.clear();
      this.w = 0.0;
      this.A = 0L;
   }

   @Override
   public void m$4f() {
      boolean var1 = MinecraftClient.getInstance().isWindowFocused();
      if (!var1 || !this.keyboard.on()) {
         this.f.clear();
      }

      if (!var1 || !this.mouse.on()) {
         this.s.clear();
      }

      if (!var1 || !this.scrollWheel.on()) {
         this.w = 0.0;
         this.A = 0L;
      }
   }

   @Override
   public String m$31() {
      return this.soundStyle.get();
   }

   private void k(SoundEvent var1, SettingHelper4 var2, float var3, float var4) {
      float var5 = var2.m$7() / 100.0F * Pink.m$0().volume * var4;
      if (var5 > 0.001F) {
         MinecraftClient.getInstance()
            .getSoundManager()
            .play(PositionedSoundInstance.ui(var1, var3, Math.min(1.0F, var5)));
      }
   }

   private float k(float var1, boolean var2) {
      float var3 = 1.0F;
      float var4 = this.variation.m$7() / 100.0F;
      if (var2 && var4 > 0.0F) {
         var3 += ThreadLocalRandom.current().nextFloat(-var4, var4);
      }

      return Math.clamp(this.pitch.m$7() / 100.0F * var1 * var3, 0.5F, 2.0F);
   }

   private int k(int var1) {
      CreamyKeysContract var2 = this.m$1s();
      return var2 == null ? 0 : var2.sample(var1);
   }

   private static float k_float(int var0) {
      if (var0 == 32) {
         return 0.86F;
      } else if (var0 == 257 || var0 == 335) {
         return 0.93F;
      } else if (var0 != 259 && var0 != 261) {
         return k_bool(var0) ? 0.97F : 1.0F;
      } else {
         return 0.92F;
      }
   }

   private float X(int var1) {
      CreamyKeysContract var2 = this.m$1s();
      return var2 == null ? 1.0F : var2.stablePitch(var1);
   }

   private static boolean k_bool(int var0) {
      return var0 == 340
         || var0 == 344
         || var0 == 341
         || var0 == 345
         || var0 == 342
         || var0 == 346
         || var0 == 343
         || var0 == 347
         || var0 == 280
         || var0 == 258
         || var0 == 256;
   }

   private static SoundEvent k(String var0) {
      return SoundEvent.of(SixtysevenHelper.id(var0));
   }

   static {
      for (int var6 = 0; var6 < o.length; var6++) {
         for (int var7 = 0; var7 < 12; var7++) {
            String var8 = String.format(Locale.ROOT, "%02d", var7 + 1);
            D[var6][var7] = k("creamy_keys." + o[var6] + ".press_" + var8);
            E[var6][var7] = k("creamy_keys." + o[var6] + ".release_" + var8);
         }
      }
   }

   private record ReleaseData(SoundEvent release, float pitch) {
   }
}
