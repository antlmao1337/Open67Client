package com.sixtyseven.ui.clickgui.pages;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.config.Pink;
import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.Fps;
import com.sixtyseven.hud.HudEditorScreen;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiHelper3;
import com.sixtyseven.ui.components.ComponentsHelper;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsInterface2;
import com.sixtyseven.ui.settings.ClickToTypeAValue;
import com.sixtyseven.ui.settings.SettingsHelper;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.cursor.StandardCursors;
import org.jspecify.annotations.Nullable;

public final class ResetLayout extends ClickguiHelper2<ResetLayout.CallbackLA> {
   private static final float X = 64.0F;
   private static final float q = 12.0F;
   private static final float E = 12.0F;
   private static final int B = 3;
   private static final float K = 50.0F;
   private static final float h = 10.0F;
   private final ClickguiHelper3 A;
   private final ClickguiHelper3 b;
   private final Map<Background, ComponentsHelper2> D = new IdentityHashMap<>();
   private final Map<Background, ComponentsHelper2> a = new IdentityHashMap<>();
   private final Map<Background, AnimationHelper2> m = new IdentityHashMap<>();
   private final AnimationHelper2 F = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private final ClickToTypeAValue I;
   private final SettingsHelper x;
   private final Merged l;
   private float O;
   private float t;
   private float u;
   private float r;
   private float n;

   public float[] m$6() {
      return new float[]{this.b.x + this.b.w / 2.0F, this.b.y + this.b.h / 2.0F};
   }

   public ResetLayout(ResetLayout.CallbackLA var1) {
      super(var1);
      this.A = new ClickguiHelper3(
         57672,
         "Reset layout",
         0,
         () -> {
            Fps.m$d();
            UiHelper.m$0(UiHelper.EnumLA.COLLAPSE);
            ComponentsHelper5.m$1(
               ComponentsHelper5.EnumLB.INFO, 57672, "Layout reset", "Every element is back in its default spot"
            );
         }
      );
      this.b = new ClickguiHelper3(57633, "Edit layout", 1, () -> {
         MinecraftClient var0 = MinecraftClient.getInstance();
         UiHelper.m$0(UiHelper.EnumLA.EXPAND);
         var0.setScreen(new HudEditorScreen(var0.currentScreen));
      }).m$3("In game the editor also opens with the chat (T).");
      Pink var2 = Pink.m$0();
      SettingHelper4 var3 = new SettingHelper4("HUD scale", Math.round(var2.hudScale * 100.0F), 50.0, 200.0, 5.0, "%");
      var3.m$g(var1x -> var2.hudScale = (float)(var1x / 100.0));
      this.I = new ClickToTypeAValue(var3, var1);
      SettingHelper7 var4 = new SettingHelper7("Element backgrounds", var2.hudBackgrounds);
      var4.m$g(var1x -> var2.hudBackgrounds = var1x);
      this.x = new SettingsHelper(var4, var1);
      this.l = new Merged(var1);
   }

   @Override
   public String title() {
      return "HUD";
   }

   @Override
   public String m$13() {
      return "Choose what stays on screen while you play";
   }

   @Override
   public void m$u(ComponentsHelper4 var1, float var2, float var3, boolean var4) {
      float var5 = this.b.m$2(var1, this.screen, var2, var3 - 15.0F, 30.0F, var4);
      this.A.m$2(var1, this.screen, var5 - 8.0F, var3 - 15.0F, 30.0F, var4);
   }

   @Override
   public boolean m$9() {
      return false;
   }

   private float k() {
      return (this.u - 20.0F) / 3.0F;
   }

   @Override
   public void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      float var9 = var2 + var4;
      var4 = Math.max(200.0F, var4 - this.l.m$b(var8.dt));
      boolean var10 = this.l.m$8();
      if (var10) {
         var8.m$3();
      }

      var8.m$p(var2, var3, var4, 64.0F, 12.0F, 134217727);
      var8.m$12(var2, var3, var4, 64.0F, 12.0F, 1.0F, 251658239);
      float var11 = var4 / 2.0F;
      var8.m$p(var2 + var11 - 0.5F, var3 + 14.0F, 1.0F, 36.0F, 0.0F, 234881023);
      this.I.render(var1, var2 + 12.0F, var3 + 10.0F + 1.0F, var11 - 24.0F, var6);
      this.x.render(var1, var2 + var11 + 12.0F, var3 + 18.0F, var11 - 24.0F, var6);
      this.O = var2;
      this.t = var3 + 64.0F + 12.0F;
      this.u = var4;
      this.r = var5 - 64.0F - 12.0F;
      List var12 = Fps.m$4();
      int var13 = (var12.size() + 3 - 1) / 3;
      this.n = var13 * 60.0F - 10.0F;
      float var14 = Math.max(0.0F, this.n - this.r);
      this.F.target = Math.max(0.0F, Math.min(var14, this.F.target));
      float var15 = this.F.m$2(var8.dt);
      float var16 = this.k();
      boolean var17 = this.l.m$0(var1);
      var1.m$8(this.O, this.t, this.u, this.r);

      for (int var18 = 0; var18 < var12.size(); var18++) {
         Background var19 = (Background)var12.get(var18);
         float var20 = this.O + var18 % 3 * (var16 + 10.0F);
         float var21 = this.t - var15 + var18 / 3 * 60.0F;
         boolean var22 = var6 && !var17 && var1.m$6(var20, var21, var16, 50.0F) && var1.m$5();
         float var23 = this.D.computeIfAbsent(var19, var0 -> new ComponentsHelper2()).m$0(var22, var8.dt);
         float var24 = this.a
            .computeIfAbsent(var19, var0 -> new ComponentsHelper2(14.0F, 10.0F))
            .m$0(this.l.m$a() == var19, var8.dt);
         boolean var25 = var19.m$35();
         AnimationHelper2 var26 = this.m
            .computeIfAbsent(var19, var1x -> new AnimationHelper2(var25 ? 1.0F : 0.0F, 520.0F, 28.0F));
         var26.m$0(var25 ? 1.0F : 0.0F);
         float var27 = var26.m$2(var8.dt);
         var8.m$p(
            var20,
            var21,
            var16,
            50.0F,
            12.0F,
            RenderHelper.m$6(RenderHelper.m$e(-1, 0.025F + 0.025F * var23), UiHelper2.m$e(), var24)
         );
         var8.m$12(var20, var21, var16, 50.0F, 12.0F, 1.0F, RenderHelper.m$6(234881023, UiHelper2.accent(0.75F), var24));
         ComponentsHelper7.m$3(
            var8,
            var20 + 11.0F,
            var21 + 11.0F,
            28.0F,
            9.0F,
            Math.max(0.0F, Math.min(1.0F, var27)),
            var4x -> var19.m$5b(var8, var20 + 25.0F, var21 + 25.0F, 14.0F, var4x)
         );
         float var28 = var20 + 49.0F;
         float var29 = var20 + var16 - 12.0F - 30.0F;
         com.sixtyseven.hud.Merged var30 = Fps.m$5(var19);
         float var31 = var29 - var28 - (var30 != null ? 28 : 8);
         float var32 = var8.m$15(
            InterRegular.MEDIUM,
            var8.m$7(InterRegular.MEDIUM, var19.name, 12.5F, var31),
            var28,
            var21 + 25.0F,
            12.5F,
            -790792
         );
         if (var30 != null) {
            var8.icon(57602, var28 + var32 + 10.0F, var21 + 25.0F, 11.5F, -9344641);
         }

         ComponentsHelper7.m$8(var8, var29, var21 + 25.0F - 8.5F, var27, var27, var23, 0.0F);
         if (var22) {
            var1.m$2(StandardCursors.POINTING_HAND);
            this.screen
               .tooltip()
               .m$1(
                  var19,
                  var19.name,
                  var30 == null ? var19.description : var19.description + " Merged: " + var30.label() + "."
               );
         }
      }

      var1.m$7();
      int var34 = RenderHelper.m$6(-15331043, -15922670, 0.6F);
      float var35 = Math.min(1.0F, var15 / 18.0F);
      float var36 = Math.min(1.0F, (var14 - var15) / 18.0F);
      if (var35 > 0.01F) {
         var8.m$s(this.O, this.t, this.u, 22.0F, 0.0F, RenderHelper.m$3(var34, var35), RenderHelper.m$e(var34, 0.0F));
      }

      if (var36 > 0.01F) {
         var8.m$s(
            this.O,
            this.t + this.r - 22.0F,
            this.u,
            22.0F,
            0.0F,
            RenderHelper.m$e(var34, 0.0F),
            RenderHelper.m$3(var34, var36)
         );
      }

      if (var10) {
         var8.m$9();
      }

      this.l.render(var1, var9, var3, var5, var6);
   }

   public void m$t(ComponentsHelper4 var1, boolean var2, float var3) {
      this.l.m$9(var1, var2, var3);
   }

   @Override
   public boolean m$e(ComponentsHelper4 var1, int var2) {
      if (this.l.m$0(var1)) {
         return this.l.m$4(var1, var2);
      } else {
         this.l.m$1();
         if (var2 != 0 || !this.A.m$0(var1) && !this.b.m$0(var1)) {
            if (!this.I.m$j(var1, var2) && !this.x.m$j(var1, var2)) {
               if (var1.m$6(this.O, this.t, this.u, this.r)) {
                  List var4 = Fps.m$4();
                  float var5 = this.k();

                  for (int var6 = 0; var6 < var4.size(); var6++) {
                     float var7 = this.O + var6 % 3 * (var5 + 10.0F);
                     float var8 = this.t - this.F.value + var6 / 3 * 60.0F;
                     if (var1.m$6(var7, var8, var5, 50.0F)) {
                        Background var9 = (Background)var4.get(var6);
                        if (var2 == 0) {
                           var9.m$6j();
                           var9.m$50();
                           Pink.m$1();
                           if (true) {
                              return true;
                           }
                        }

                        if (var2 == 1) {
                           this.l.open(var9);
                           this.screen.tooltip().m$0();
                        }

                        return true;
                     }
                  }
               }

               return false;
            } else {
               return true;
            }
         } else {
            return true;
         }
      }
   }

   @Override
   public void m$g(ComponentsHelper4 var1, int var2) {
      this.A.m$1(var1);
      this.b.m$1(var1);
      this.I.m$l(var1, var2);
      this.x.m$l(var1, var2);
      this.l.m$6(var1, var2);
   }

   @Override
   public void m$f(ComponentsHelper4 var1) {
      this.I.m$k(var1);
      this.l.m$5(var1);
   }

   @Override
   public boolean m$h(ComponentsHelper4 var1, double var2) {
      if (this.l.m$7(var1, var2) || this.I.m$m(var1, var2)) {
         return true;
      } else if (var1.m$6(this.O, this.t, this.u, this.r)) {
         float var4 = Math.max(0.0F, this.n - this.r);
         this.F.m$0(Math.max(0.0F, Math.min(var4, this.F.target - (float)var2 * 50.0F)));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean m$a() {
      return this.l.m$3();
   }

   @Override
   public boolean m$8() {
      return this.l.m$2();
   }

   public @Nullable Background m$x() {
      return this.l.m$a();
   }

   public List<ComponentsHelper> m$5() {
      return this.l.m$c();
   }

   public float[] m$2(Background var1) {
      int var2 = Fps.m$4().indexOf(var1);
      float var3 = this.k();
      return new float[]{
         this.O + var2 % 3 * (var3 + 10.0F) + var3 / 2.0F, this.t - this.F.value + var2 / 3 * 60.0F + 25.0F
      };
   }

   public interface CallbackLA extends ComponentsInterface2 {
      ComponentsHelper4 gui();
   }
}
