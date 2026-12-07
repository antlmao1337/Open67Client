package com.sixtyseven.ui.clickgui.pages;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.config.Pink;
import com.sixtyseven.emotes.EmoteType;
import com.sixtyseven.emotes.EmotesHelper2;
import com.sixtyseven.emotes.EmotesHelper3;
import com.sixtyseven.emotes.EmotesHelper4;
import com.sixtyseven.emotes.EmotesHelper5;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper6;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.components.ComponentsInterface2;
import com.sixtyseven.ui.settings.ClickToTypeAValue;
import com.sixtyseven.ui.settings.PressAKey;
import com.sixtyseven.ui.settings.SettingsHelper;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.util.InputUtil;

public final class WheelKey extends ClickguiHelper2<ComponentsInterface2> {
   private static final float r = 62.0F;
   private static final float K = 160.0F;
   private static final float l = 150.0F;
   private static final float E = 10.0F;
   private static final float F = 90.0F;
   private static final float X = 104.0F;
   private int L = -1;
   private final EmotesHelper4 h = new EmotesHelper4(62.0F, 160.0F, 68.0F, 4.0F, 184549375, 620756991);
   private final EmotesHelper3 O = EmotesHelper3.m$2();
   private final Map<EmoteType, Float> t = new EnumMap<>(EmoteType.class);
   private final Map<EmoteType, ComponentsHelper2> o = new EnumMap<>(EmoteType.class);
   private final Map<EmoteType, ComponentsHelper2> D = new EnumMap<>(EmoteType.class);
   private final AnimationHelper2 A = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private final PressAKey u;
   private final SettingsHelper q;
   private final ClickToTypeAValue w;
   private float I;
   private float f;
   private float s;
   private float a;
   private float b;
   private float x;
   private float m;
   private int n = -1;
   private float B;

   public WheelKey(ComponentsInterface2 var1) {
      super(var1);
      Pink var2 = Pink.m$0();
      SettingHelper6 var3 = new SettingHelper6("Wheel key", InputUtil.fromTranslationKey(var2.emoteKey));
      var3.m$g(var1x -> var2.emoteKey = var1x.getTranslationKey());
      this.u = new PressAKey(var3, var1, "Wheel key (hold in game)");
      SettingHelper7 var4 = new SettingHelper7("Third person while emoting", var2.emoteThirdPerson);
      var4.m$g(var1x -> var2.emoteThirdPerson = var1x);
      this.q = new SettingsHelper(var4, var1);
      SettingHelper4 var5 = new SettingHelper4("Music volume", var2.emoteMusicVolume, 0.0, 100.0, 5.0, "%");
      var5.m$5("Volume of the song that plays with a music emote");
      var5.m$g(var1x -> var2.emoteMusicVolume = (int)Math.round(var1x));
      this.w = new ClickToTypeAValue(var5, var1);
   }

   @Override
   public String title() {
      return "Emotes";
   }

   @Override
   public String m$13() {
      return "Every emote fits on the wheel, hold the key to play one";
   }

   @Override
   public void m$j() {
      this.B = 0.0F;
   }

   @Override
   public void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      this.B = Math.min(1.0F, this.B + var8.dt * 2.2F);
      float var9 = 340.0F;
      var8.m$p(var2, var3, var9, var5, 16.0F, 134217727);
      var8.m$12(var2, var3, var9, var5, 16.0F, 1.0F, 251658239);
      this.I = var2 + var9 / 2.0F;
      this.f = var3 + 14.0F + 160.0F;
      EmoteType[] var10 = EmotesHelper5.wheel();
      this.n = -1;
      float var11 = var1.mouseX - this.I;
      float var12 = var1.mouseY - this.f;
      float var13 = (float)Math.sqrt(var11 * var11 + var12 * var12);
      if (var6 && var13 >= 62.0F && var13 <= 160.0F) {
         this.n = EmotesHelper4.m$1(var11, var12);
      }

      this.h.render(var8, var10, this.I, this.f, this.n, this.L);
      if (this.n >= 0) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      String var15;
      String var16;
      label115: {
         int var14 = this.n >= 0 ? this.n : this.L;
         if (var14 < 0) {
            var15 = "Emote wheel";
            var16 = "Pick a slot";
            if (true) {
               break label115;
            }
         }

         if (var10[var14] == null) {
            var15 = "Empty slot";
            var16 = "Choose an emote";
            if (true) {
               break label115;
            }
         }

         var15 = var10[var14].label;
         var16 = var10[var14].lengthLabel();
      }

      this.h.m$0(var8, this.I, this.f, 54.0F, var15, var16, InterRegular.SEMIBOLD, 12.5F);
      float var17 = this.f + 160.0F + 12.0F;
      var8.icon(57593, var2 + 26.0F, var17 + 6.0F, 12.0F, -11646887);
      var8.m$15(
         InterRegular.REGULAR,
         "Select a slot, then pick an emote · right-click clears",
         var2 + 38.0F,
         var17 + 6.0F,
         11.0F,
         -9344641
      );
      this.u.render(var1, var2 + 20.0F, var17 + 20.0F, var9 - 40.0F, var6);
      this.q.render(var1, var2 + 20.0F, var17 + 48.0F, var9 - 40.0F, var6);
      this.w.render(var1, var2 + 20.0F, var17 + 80.0F, var9 - 40.0F, var6);
      float var18 = var2 + var9 + 22.0F;
      float var19 = var4 - var9 - 22.0F;
      this.s = var18;
      this.a = var3;
      this.b = var19;
      this.x = var5;
      byte var20 = 4;
      float var21 = 10.0F;
      float var22 = (var19 - var21 * (var20 - 1)) / var20;
      float var23 = 150.0F;
      List var24 = List.of(EmoteType.values());
      int var25 = (var24.size() + var20 - 1) / var20;
      this.m = var25 * (var23 + var21) - var21;
      float var26 = Math.max(0.0F, this.m - this.x);
      this.A.target = Math.max(0.0F, Math.min(var26, this.A.target));
      float var27 = this.A.m$2(var8.dt);
      var1.m$8(var18 - 6.0F, this.a - 4.0F, var19 + 12.0F, this.x + 4.0F);
      EmoteType var28 = EmotesHelper5.playing();
      int var29 = 0;

      while (true) {
         if (var29 >= var24.size()) {
            var1.m$7();
            this.O.m$3(var8, var18 - 6.0F, this.a - 4.0F, var19 + 12.0F, this.x + 4.0F);
            break;
         }

         EmoteType var30 = (EmoteType)var24.get(var29);
         int var31 = var29 % var20;
         int var32 = var29 / var20;
         float var33 = var18 + var31 * (var22 + var21);
         float var34 = this.a + var32 * (var23 + var21) - var27;
         float var35 = Math.max(0.0F, Math.min(1.0F, (this.B * 1.6F - var29 * 0.04F) * 1.4F));
         if (false) {
            break;
         }

         boolean var36 = var6 && var1.m$6(var33, var34, var22, var23) && var1.m$5();
         float var37 = this.o.computeIfAbsent(var30, var0 -> new ComponentsHelper2(22.0F, 12.0F)).m$0(var36, var8.dt);
         boolean var38 = EmotesHelper5.m$2(var30);
         float var39 = this.D
            .computeIfAbsent(var30, var1x -> new ComponentsHelper2(var38 ? 1.0F : 0.0F, 12.0F, 12.0F))
            .m$0(var38, var8.dt);
         float var40 = 3.0F * var37;
         var8.m$m();
         boolean var41 = var35 < 0.999F;
         if (var41) {
            var8.m$3();
            var8.m$1a(0.0F, (1.0F - var35) * 10.0F);
         }

         var8.m$n(var35);
         if (var37 > 0.01F) {
            var8.m$y(var33, var34 - var40 + 8.0F, var22, var23, 14.0F, 12.0F, RenderHelper.m$e(-16777216, 0.3F * var37));
         }

         var8.m$p(var33, var34 - var40, var22, var23, 14.0F, RenderHelper.m$e(-1, 0.028F + 0.024F * var37));
         int var42 = var30 == var28 ? UiHelper2.accent(0.55F) : RenderHelper.m$e(-1, 0.055F + 0.04F * var37);
         var8.m$12(var33, var34 - var40, var22, var23, 14.0F, 1.0F, var42);
         boolean var43 = var36 || var30 == var28;
         float var44 = this.t.getOrDefault(var30, EmotesHelper2.m$4(var30));
         if (var43) {
            var44 += var8.dt;
            this.t.put(var30, var44);
         }

         float var45 = var33 + var22 / 2.0F;
         float var46 = var34 - var40 + 104.0F;
         float var47 = 39.6F;
         var8.m$y(var45 - var47 / 2.0F, var46 - 2.5F, var47, 5.0F, 2.5F, 6.0F, Integer.MIN_VALUE);
         this.O.add(var8, var30, var44, var45, var46, 90.0F, -24.0F, 0.0F, var43 ? 1.0F : 0.86F);
         if (var39 > 0.01F) {
            var8.icon(57452, var33 + var22 - 16.0F, var34 - var40 + 16.0F, 12.0F, UiHelper2.accent(var39));
         }

         float var48 = var33 + 12.0F;
         var8.m$15(
            InterRegular.SEMIBOLD,
            var8.m$7(InterRegular.SEMIBOLD, var30.label, 12.5F, var22 - 24.0F),
            var48,
            var34 - var40 + var23 - 29.0F,
            12.5F,
            -790792
         );
         var8.m$15(
            InterRegular.REGULAR,
            "With music · " + var30.lengthLabel(),
            var48,
            var34 - var40 + var23 - 14.0F,
            10.5F,
            -9344641
         );
         var8.m$k();
         if (var41) {
            var8.m$9();
         }

         var8.m$j();
         if (var36) {
            var1.m$2(StandardCursors.POINTING_HAND);
            this.screen
               .tooltip()
               .m$1(
                  var30,
                  var30.label,
                  this.L >= 0
                     ? "Click to put it in slot " + (this.L + 1)
                     : "Click to preview · select a wheel slot first to equip"
               );
         }

         var29++;
      }
   }

   public float[] m$2(EmoteType var1) {
      float var2 = (this.b - 30.0F) / 4.0F;
      int var3 = var1.ordinal();
      return new float[]{
         this.s + var3 % 4 * (var2 + 10.0F) + var2 / 2.0F, this.a + var3 / 4 * 160.0F - this.A.value + 75.0F
      };
   }

   @Override
   public boolean m$e(ComponentsHelper4 var1, int var2) {
      if (this.u.m$j(var1, var2) || this.q.m$j(var1, var2) || this.w.m$j(var1, var2)) {
         return true;
      } else if (this.n >= 0) {
         if (var2 == 1) {
            EmotesHelper5.m$6(this.n, null);
            UiHelper.m$0(UiHelper.EnumLA.COLLAPSE);
            if (true) {
               return true;
            }
         }

         this.L = this.L == this.n ? -1 : this.n;
         UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.1F);
         return true;
      } else {
         if (var1.m$6(this.s, this.a, this.b, this.x)) {
            byte var4 = 4;
            float var5 = 10.0F;
            float var6 = (this.b - var5 * (var4 - 1)) / var4;
            float var7 = 150.0F;
            List var8 = List.of(EmoteType.values());

            for (int var9 = 0; var9 < var8.size(); var9++) {
               float var10 = this.s + var9 % var4 * (var6 + var5);
               float var11 = this.a + var9 / var4 * (var7 + var5) - this.A.value;
               if (var1.m$6(var10, var11, var6, var7)) {
                  this.k((EmoteType)var8.get(var9));
                  return true;
               }
            }
         }

         return false;
      }
   }

   private void k(EmoteType var1) {
      if (this.L >= 0) {
         EmotesHelper5.m$6(this.L, var1);
         UiHelper.m$0(UiHelper.EnumLA.SUCCESS, 1.3F, 0.7F);
         this.L = (this.L + 1) % EmotesHelper5.SLOTS;
         if (true) {
            return;
         }
      }

      if (MinecraftClient.getInstance().player != null) {
         EmotesHelper5.m$5(var1);
         ComponentsHelper5.m$1(
            ComponentsHelper5.EnumLB.ON, var1.icon, "Playing " + var1.label, "Close the menu to watch it"
         );
         if (true) {
            return;
         }
      }

      UiHelper.m$0(UiHelper.EnumLA.WHEEL);
      ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.INFO, var1.icon, var1.label, "Join a world to play emotes");
   }

   @Override
   public void m$g(ComponentsHelper4 var1, int var2) {
      this.q.m$l(var1, var2);
      this.w.m$l(var1, var2);
   }

   @Override
   public void m$f(ComponentsHelper4 var1) {
      this.w.m$k(var1);
   }

   @Override
   public boolean m$d(ComponentsHelper4 var1, int var2, int var3) {
      return this.w.m$f(var1, var2, var3);
   }

   @Override
   public boolean m$3(ComponentsHelper4 var1, int var2) {
      return this.w.m$2(var1, var2);
   }

   @Override
   public boolean m$8() {
      return this.w.m$8();
   }

   @Override
   public boolean m$h(ComponentsHelper4 var1, double var2) {
      if (this.w.m$m(var1, var2)) {
         return true;
      } else if (var1.m$6(this.s, this.a, this.b, this.x)) {
         float var4 = Math.max(0.0F, this.m - this.x);
         this.A.m$0(Math.max(0.0F, Math.min(var4, this.A.target - (float)var2 * 60.0F)));
         return true;
      } else {
         return false;
      }
   }
}
