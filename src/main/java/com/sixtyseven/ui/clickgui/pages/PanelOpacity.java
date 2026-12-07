package com.sixtyseven.ui.clickgui.pages;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.config.Pink;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper6;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiHelper3;
import com.sixtyseven.ui.clickgui.ClickguiInterface;
import com.sixtyseven.ui.components.ComponentsHelper;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.components.ComponentsHelper6;
import com.sixtyseven.ui.settings.ClickToTypeAValue;
import com.sixtyseven.ui.settings.CopyHex;
import com.sixtyseven.ui.settings.PressAKey;
import com.sixtyseven.ui.settings.SettingsHelper;
import com.sixtyseven.ui.settings.SettingsHelper2;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;

public abstract class PanelOpacity<H extends ClickguiInterface> extends ClickguiHelper2<H> {
   private final List<PanelOpacity.EnumLB> a;
   private PanelOpacity.EnumLB b;
   private final AnimationHelper2 F = new AnimationHelper2(0.0F, 420.0F, 34.0F);
   private boolean n;
   private final ComponentsHelper2[] K = new ComponentsHelper2[PanelOpacity.EnumLB.values().length];
   private final ComponentsHelper2[] X = new ComponentsHelper2[UiHelper2.EnumLA.values().length + 1];
   private final ComponentsHelper2[] m = new ComponentsHelper2[InterRegular.EnumLA.values().length];
   protected final List<PanelOpacity.TitleData> rows = new ArrayList<>();
   private final AnimationHelper2 h = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private float paneX;
   private float r;
   private float paneW;
   private float B;
   private float D;
   private float E;
   private float q;
   private float accentY;
   private float fontY;
   private float x;
   private boolean O;
   private final ClickguiHelper3 u;
   private final ClickguiHelper3 A;
   private TextureSetup l;

   protected abstract void m$y(boolean var1);

   protected abstract void m$v();

   protected abstract KeyBinding menuKey();

   protected abstract String version();

   protected void m$b(Pink var1) {
      this.rows
         .add(
            new PanelOpacity.TitleData(
               "Panel opacity",
               "How much of the game shows through the panels",
               this.slider(
                  "",
                  Math.round(var1.panelOpacity * 100.0F),
                  60.0,
                  100.0,
                  1.0,
                  "%",
                  var1x -> var1.panelOpacity = (float)(var1x / 100.0)
               ),
               230.0F
            )
         );
      this.rows
         .add(
            new PanelOpacity.TitleData(
               "Background blur",
               "Blur the world behind the menu",
               this.m$14(var1.blur, var1x -> var1.blur = var1x),
               230.0F
            )
         );
      this.rows
         .add(
            new PanelOpacity.TitleData(
               "Blur strength",
               "Radius of the background blur",
               this.slider("", var1.blurStrength, 1.0, 12.0, 1.0, "", var1x -> var1.blurStrength = (int)var1x),
               230.0F
            )
         );
      this.rows
         .add(
            new PanelOpacity.TitleData(
               "Background dim",
               "Darken the world behind the menu",
               this.slider(
                  "", Math.round(var1.dim * 100.0F), 0.0, 100.0, 5.0, "%", var1x -> var1.dim = (float)(var1x / 100.0)
               ),
               230.0F
            )
         );
      this.rows
         .add(
            new PanelOpacity.TitleData(
               "Film grain",
               "Fine noise over the backdrop, so dark gradients don't band",
               this.m$14(var1.filmGrain, var1x -> var1.filmGrain = var1x),
               230.0F
            )
         );
   }

   protected void m$c(Pink var1) {
      this.rows
         .add(
            new PanelOpacity.TitleData(
               "Remember last page",
               "Reopen where you left off",
               this.m$14(var1.rememberTab, var1x -> var1.rememberTab = var1x),
               230.0F
            )
         );
      this.rows
         .add(
            new PanelOpacity.TitleData(
               "Tooltips",
               "Describe modules and settings on hover",
               this.m$14(var1.tooltips, var1x -> var1.tooltips = var1x),
               230.0F
            )
         );
      this.rows
         .add(
            new PanelOpacity.TitleData(
               "Toggle notifications",
               "Show a notification when a keybind toggles a module",
               this.m$14(var1.toggleNotifications, var1x -> var1.toggleNotifications = var1x),
               230.0F
            )
         );
   }

   protected void m$0(Pink var1) {
   }

   protected PanelOpacity(H var1, List<PanelOpacity.EnumLB> var2) {
      super((H)var1);
      this.a = List.copyOf(var2);
      int var4 = 0;

      while (var4 < this.K.length) {
         this.K[var4] = new ComponentsHelper2();
         var4++;
         if (false) {
            break;
         }
      }

      for (int var6 = 0; var6 < this.X.length; var6++) {
         this.X[var6] = new ComponentsHelper2(22.0F, 12.0F);
      }

      var4 = 0;

      while (var4 < this.m.length) {
         this.m[var4] = new ComponentsHelper2(22.0F, 12.0F);
         var4++;
         if (false) {
            break;
         }
      }

      try {
         this.b = PanelOpacity.EnumLB.valueOf(Pink.m$0().settingsSection.toUpperCase(Locale.ROOT));
         if (!var2.contains(this.b)) {
            this.b = PanelOpacity.EnumLB.APPEARANCE;
         }
      } catch (IllegalArgumentException var5) {
         this.b = PanelOpacity.EnumLB.APPEARANCE;
      }

      this.u = new ClickguiHelper3(
         57599,
         "Reset panel layout",
         0,
         () -> {
            this.m$v();
            ComponentsHelper5.m$1(
               ComponentsHelper5.EnumLB.INFO, 57599, "Panels reset", "Every category is back in its row"
            );
         }
      );
      this.A = new ClickguiHelper3(
         57672,
         "Reset all modules",
         2,
         () -> var1.openModal(
            ComponentsHelper6.confirm(
               "Reset every module?",
               "Restore the default settings and keybinds for the modules in this edition?",
               "Reset",
               57672,
               () -> {
                  for (Keybind var3 : var1.modules()) {
                     var3.m$5d();
                  }

                  ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.INFO, 57672, "Modules reset", "Defaults restored");
               }
            )
         )
      );
   }

   @Override
   public void m$j() {
      this.k();
   }

   @Override
   public String title() {
      return "Settings";
   }

   @Override
   public String m$13() {
      return "Make 67client look, sound and feel the way you like";
   }

   protected ClickToTypeAValue slider(
      String var1, double var2, double var4, double var6, double var8, String var10, DoubleConsumer var11
   ) {
      SettingHelper4 var12 = new SettingHelper4("", var2, var4, var6, var8, var10);
      var12.m$g(var11::accept);
      return new ClickToTypeAValue(var12, this.screen);
   }

   protected SettingsHelper m$14(boolean var1, Consumer<Boolean> var2) {
      SettingHelper7 var3 = new SettingHelper7("", var1);
      var3.m$g(var2);
      return new SettingsHelper(var3, this.screen, "");
   }

   private void k() {
      this.O = true;
      this.rows.clear();
      Pink var2 = Pink.m$0();
      switch (this.b) {
         case APPEARANCE:
            SettingHelper10 var3 = new SettingHelper10("", var2.customAccentColor, false);
            var3.m$g(var1 -> {
               var2.customAccent = true;
               var2.customAccentColor = var1;
               UiHelper2.m$9(var1);
            });
            this.rows
               .add(
                  new PanelOpacity.TitleData(
                     "Custom accent",
                     "Pick any colour; the whole interface follows it",
                     new CopyHex(var3, this.screen),
                     230.0F
                  )
               );
            this.rows
               .add(
                  new PanelOpacity.TitleData(
                     "Interface scale",
                     "Size of the menus, independent of Minecraft's GUI scale",
                     this.slider(
                        "",
                        Math.round(var2.uiScale * 100.0F),
                        70.0,
                        140.0,
                        5.0,
                        "%",
                        var1 -> var2.uiScale = (float)(var1 / 100.0)
                     ),
                     230.0F
                  )
               );
            this.m$b(var2);
            break;
         case INTERFACE:
            SettingHelper8 var5 = new SettingHelper8("", "Panel", "Panel", "Dropdown");
            var5.m$0(
               () -> "DROPDOWN".equals(Pink.m$0().guiStyle) ? "Dropdown" : "Panel",
               var1 -> this.m$y("Dropdown".equals(var1)),
               () -> this.m$y(false)
            );
            this.rows
               .add(
                  new PanelOpacity.TitleData(
                     "GUI style",
                     "One window with tabs, or draggable category panels",
                     new SettingsHelper2(var5, this.screen),
                     230.0F
                  )
               );
            SettingHelper6 var4 = new SettingHelper6("", KeyBindingHelper.getBoundKeyOf(this.menuKey()));
            var4.m$g(var2x -> {
               Key var3x = var2x == InputUtil.UNKNOWN_KEY ? Type.KEYSYM.createFromCode(344) : var2x;
               this.menuKey().setBoundKey(var3x);
               KeyBinding.updateKeysByCode();
               MinecraftClient.getInstance().options.write();
               var2.menuKey = var3x.getTranslationKey();
            });
            this.rows
               .add(
                  new PanelOpacity.TitleData(
                     "Menu key", "Opens and closes this menu", new PressAKey(var4, this.screen, ""), 230.0F
                  )
               );
            this.m$c(var2);
            this.rows
               .add(
                  new PanelOpacity.TitleData(
                     "Pause singleplayer",
                     "Pause the game while the menu is open",
                     this.m$14(var2.pauseSingleplayer, var1 -> var2.pauseSingleplayer = var1),
                     230.0F
                  )
               );
            break;
         case MOTION:
            this.rows
               .add(
                  new PanelOpacity.TitleData(
                     "Animations",
                     "Smooth transitions everywhere (off = instant)",
                     this.m$14(var2.animations, var1 -> var2.animations = var1),
                     230.0F
                  )
               );
            this.rows
               .add(
                  new PanelOpacity.TitleData(
                     "Animation speed",
                     "Slower or snappier transitions",
                     this.slider(
                        "",
                        Math.round(var2.animationSpeed * 100.0F),
                        50.0,
                        200.0,
                        10.0,
                        "%",
                        var1 -> var2.animationSpeed = (float)(var1 / 100.0)
                     ),
                     230.0F
                  )
               );
            break;
         case SOUND:
            this.rows
               .add(
                  new PanelOpacity.TitleData(
                     "Interface sounds",
                     "Clicks, toggles and transitions",
                     this.m$14(var2.sounds, var1 -> var2.sounds = var1),
                     230.0F
                  )
               );
            this.rows
               .add(
                  new PanelOpacity.TitleData(
                     "Volume",
                     "Relative to Minecraft's interface volume",
                     this.slider("", Math.round(var2.volume * 100.0F), 0.0, 100.0, 5.0, "%", var1 -> {
                        var2.volume = (float)(var1 / 100.0);
                        UiHelper.m$0(UiHelper.EnumLA.CLICK);
                     }),
                     230.0F
                  )
               );
            this.rows
               .add(
                  new PanelOpacity.TitleData(
                     "Hover sounds",
                     "A barely-there tick on tabs and menus",
                     this.m$14(var2.hoverSounds, var1 -> var2.hoverSounds = var1),
                     230.0F
                  )
               );
            this.rows
               .add(
                  new PanelOpacity.TitleData(
                     "Typing sounds",
                     "Soft key ticks in text fields",
                     this.m$14(var2.typingSounds, var1 -> var2.typingSounds = var1),
                     230.0F
                  )
               );
            break;
         case ALERTS:
            this.m$0(var2);
         case ABOUT:
      }

      this.h.snap(0.0F);
      this.x = 0.0F;
   }

   @Override
   public void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      if (!this.O) {
         this.k();
      }

      RenderHelper2 var8 = var1.ui;
      this.x = Math.min(1.0F, this.x + var8.dt * 3.0F);
      float var9 = 196.0F;
      this.E = var2;
      this.q = var3;
      int var10 = this.a.indexOf(this.b);
      float var11 = var3 + var10 * 38;
      if (!this.n) {
         this.F.snap(var11);
         this.n = true;
      }

      this.F.m$0(var11);
      float var12 = this.F.m$2(var8.dt);
      var8.m$p(var2, var12, var9 - 14.0F, 34.0F, 10.0F, 251658239);
      var8.m$12(var2, var12, var9 - 14.0F, 34.0F, 10.0F, 1.0F, 268435455);

      for (PanelOpacity.EnumLB var14 : this.a) {
         float var15 = var3 + this.a.indexOf(var14) * 38;
         boolean var16 = var6 && var1.m$6(var2, var15, var9 - 14.0F, 34.0F);
         float var17 = this.K[var14.ordinal()].m$0(var16 && var14 != this.b, var8.dt);
         boolean var18 = var14 == this.b;
         var8.icon(
            var14.icon,
            var2 + 20.0F,
            var15 + 17.0F,
            15.0F,
            var18 ? UiHelper2.m$0() : RenderHelper.m$6(-9344641, -5791816, var17)
         );
         var8.m$15(
            InterRegular.MEDIUM,
            var14.label,
            var2 + 38.0F,
            var15 + 17.0F,
            12.5F,
            var18 ? -790792 : RenderHelper.m$6(-5791816, -790792, var17)
         );
         if (var16) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }
      }

      var8.m$p(var2 + var9, var3, 1.0F, var5, 0.0F, 318767103);
      this.paneX = var2 + var9 + 26.0F;
      this.r = var3;
      this.paneW = var4 - var9 - 26.0F;
      this.B = var5;
      float var24 = this.x;
      float var25 = 1.0F - (1.0F - var24) * (1.0F - var24) * (1.0F - var24);
      var8.m$m();
      boolean var26 = var25 < 0.999F;
      if (var26) {
         var8.m$3();
         var8.m$1a(0.0F, (1.0F - var25) * 8.0F);
      }

      var8.m$n(var25);
      var1.m$8(this.paneX - 8.0F, var3, this.paneW + 16.0F, var5);
      this.h.target = Math.max(0.0F, Math.min(Math.max(0.0F, this.D - var5), this.h.target));
      float var27 = var3 - this.h.m$2(var8.dt);
      var8.text(InterRegular.BOLD, this.b.label, this.paneX, var27, 15.0F, -790792);
      var8.text(InterRegular.REGULAR, this.b.description, this.paneX, var27 + 22.0F, 11.5F, -9344641);
      var27 += 50.0F;
      if (this.b == PanelOpacity.EnumLB.APPEARANCE) {
         var27 = this.k(var1, var27, var6 && !var26);
         var27 = this.X(var1, var27, var6 && !var26);
      }

      if (this.b == PanelOpacity.EnumLB.ABOUT) {
         var27 = this.b(var1, var27, var6 && !var26);
      }

      for (PanelOpacity.TitleData var19 : this.rows) {
         float var20 = var19.control.height(var19.controlWidth);
         float var21 = Math.max(56.0F, var20 + 16.0F);
         var8.text(InterRegular.MEDIUM, var19.title, this.paneX, var27 + 12.0F, 12.8F, -790792);
         var8.text(InterRegular.REGULAR, var19.description, this.paneX, var27 + 30.0F, 11.2F, -9344641);
         float var22 = this.paneX + this.paneW - var19.controlWidth;
         float var23 = var27 + Math.max(8.0F, (Math.min(var21, 56.0F) - Math.min(var20, 44.0F)) / 2.0F);
         var19.control.render(var1, var22, var23, var19.controlWidth, var6 && !var26);
         var8.m$p(this.paneX, var27 + var21 - 1.0F, this.paneW, 1.0F, 0.0F, 201326591);
         var27 += var21;
         if (false) {
            break;
         }
      }

      this.D = var27 - var27 + 20.0F;
      var1.m$7();
      var8.m$k();
      if (var26) {
         var8.m$9();
      }

      var8.m$j();
   }

   private float k(ComponentsHelper4 var1, float var2, boolean var3) {
      RenderHelper2 var5 = var1.ui;
      this.accentY = var2;
      UiHelper2.EnumLA[] var6 = UiHelper2.EnumLA.values();
      int var7 = var6.length;
      float var8 = 10.0F;
      float var9 = (this.paneW - var8 * (var7 - 1)) / var7;

      for (int var10 = 0; var10 < var7; var10++) {
         UiHelper2.EnumLA var11 = var6[var10];
         float var12 = this.paneX + var10 * (var9 + var8);
         boolean var13 = !UiHelper2.m$5() && UiHelper2.m$2() == var11;
         boolean var14 = var3 && var1.m$6(var12, var2, var9, 64.0F);
         float var15 = this.X[var10].m$0(var14, var5.dt);
         float var16 = 2.0F * var15;
         var5.m$p(var12, var2 - var16, var9, 64.0F, 12.0F, RenderHelper.m$e(-1, 0.03F + 0.02F * var15));
         var5.m$12(var12, var2 - var16, var9, 64.0F, 12.0F, var13 ? 1.5F : 1.0F, var13 ? var11.base : 285212671);
         var5.m$p(var12 + 8.0F, var2 - var16 + 8.0F, var9 - 16.0F, 30.0F, 8.0F, var11.base);
         if (this.l == null) {
            this.l = var5.m$18(SixtysevenHelper.id("textures/gui/logo_sdf.png"), true);
         }

         int var17 = RenderHelper.m$6(-15331043, var11.base, 0.12F);
         var5.m$x(this.l, var12 + var9 / 2.0F - 12.0F, var2 - var16 + 23.0F - 6.5F, 24.0F, 13.0F, var17, var17, 0.0F);
         var5.m$15(
            InterRegular.SEMIBOLD, var11.label, var12 + 9.0F, var2 - var16 + 51.0F, 10.5F, var13 ? -790792 : -5791816
         );
         if (var14) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }
      }

      return var2 + 64.0F + 14.0F;
   }

   private float X(ComponentsHelper4 var1, float var2, boolean var3) {
      RenderHelper2 var5 = var1.ui;
      var5.text(InterRegular.MEDIUM, "Font", this.paneX, var2 + 4.0F, 12.8F, -790792);
      var5.text(
         InterRegular.REGULAR,
         "Used everywhere: menus, HUD and notifications",
         this.paneX,
         var2 + 22.0F,
         11.2F,
         -9344641
      );
      var2 += 48.0F;
      this.fontY = var2;
      InterRegular.EnumLA[] var6 = InterRegular.EnumLA.values();
      int var7 = var6.length;
      float var8 = 10.0F;
      float var9 = (this.paneW - var8 * (var7 - 1)) / var7;

      for (int var10 = 0; var10 < var7; var10++) {
         InterRegular.EnumLA var11 = var6[var10];
         float var12 = this.paneX + var10 * (var9 + var8);
         boolean var13 = InterRegular.m$0() == var11;
         boolean var14 = var3 && var1.m$6(var12, var2, var9, 58.0F);
         float var15 = this.m[var10].m$0(var14, var5.dt);
         float var16 = var2 - 2.0F * var15;
         var5.m$p(var12, var16, var9, 58.0F, 12.0F, RenderHelper.m$e(-1, 0.03F + 0.02F * var15));
         var5.m$12(var12, var16, var9, 58.0F, 12.0F, var13 ? 1.5F : 1.0F, var13 ? UiHelper2.accent() : 285212671);
         float var17 = var5.m$15(
            var11.semibold(), "Aa", var12 + 14.0F, var16 + 29.0F, 24.0F, var13 ? UiHelper2.m$0() : -790792
         );
         float var18 = var12 + 14.0F + var17 + 12.0F;
         float var19 = var12 + var9 - 12.0F - var18;
         var5.m$15(
            var11.semibold(),
            var5.m$7(var11.semibold(), var11.label, 13.0F, var19),
            var18,
            var16 + 21.0F,
            13.0F,
            -790792
         );
         var5.m$15(
            InterRegular.REGULAR,
            var5.m$7(InterRegular.REGULAR, var11.description, 10.5F, var19),
            var18,
            var16 + 38.0F,
            10.5F,
            -9344641
         );
         if (var14) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }
      }

      return var2 + 58.0F + 14.0F;
   }

   protected String m$p() {
      return "";
   }

   private float b(ComponentsHelper4 var1, float var2, boolean var3) {
      RenderHelper2 var5 = var1.ui;
      if (this.l == null) {
         this.l = var5.m$18(SixtysevenHelper.id("textures/gui/logo_sdf.png"), true);
      }

      var5.m$p(this.paneX, var2, this.paneW, 96.0F, 14.0F, 134217727);
      var5.m$12(this.paneX, var2, this.paneW, 96.0F, 14.0F, 1.0F, 251658239);
      var5.m$x(this.l, this.paneX + 24.0F, var2 + 27.0F, 74.0F, 42.0F, UiHelper2.accent(), UiHelper2.accent(), 0.0F);
      var5.text(InterRegular.BOLD, "67client", this.paneX + 118.0F, var2 + 28.0F, 18.0F, -790792);
      var5.text(
         InterRegular.REGULAR,
         "Version " + this.version() + " · Minecraft 1.21.11 · Fabric",
         this.paneX + 118.0F,
         var2 + 54.0F,
         11.5F,
         -9344641
      );
      String var6 = this.m$p();
      if (!var6.isEmpty()) {
         var5.text(InterRegular.REGULAR, var6, this.paneX + 118.0F, var2 + 73.0F, 11.5F, -5791816);
      }

      var2 += 112.0F;
      String[][] var7 = new String[][]{
         {"Inter typeface", "SIL Open Font License 1.1 · rsms.me/inter"},
         {"Xuong typeface", "SIL Open Font License 1.1 · Truong Nguyen Huy"},
         {"Monocraft typeface", "SIL Open Font License 1.1 · Idrees Hassan"},
         {"Lucide icons", "ISC License · lucide.dev"},
         {"Interface sounds", "Synthesised for 67client"}
      };

      for (String[] var11 : var7) {
         var5.text(InterRegular.MEDIUM, var11[0], this.paneX, var2 + 10.0F, 12.8F, -790792);
         var5.text(InterRegular.REGULAR, var11[1], this.paneX, var2 + 28.0F, 11.2F, -9344641);
         var5.m$p(this.paneX, var2 + 53.0F, this.paneW, 1.0F, 0.0F, 201326591);
         var2 += 54.0F;
         if (false) {
            break;
         }
      }

      var2 += 14.0F;
      float var14 = this.paneX;
      float var15 = this.u.width(var5, 30.0F);
      this.u.render(var1, this.screen, var14, var2, var15, 30.0F, var3);
      float var16 = this.A.width(var5, 30.0F);
      this.A.render(var1, this.screen, var14 + var15 + 10.0F, var2, var16, 30.0F, var3);
      return var2 + 50.0F;
   }

   @Override
   public boolean m$e(ComponentsHelper4 var1, int var2) {
      for (PanelOpacity.EnumLB var5 : this.a) {
         if (var1.m$6(this.E, this.q + this.a.indexOf(var5) * 38, 182.0F, 34.0F)) {
            if (var5 != this.b) {
               this.b = var5;
               Pink.m$0().settingsSection = var5.name().toLowerCase(Locale.ROOT);
               UiHelper.m$0(UiHelper.EnumLA.TAB, 1.1F);
               this.k();
            }

            return true;
         }
      }

      if (!var1.m$6(this.paneX - 8.0F, this.r, this.paneW + 16.0F, this.B)) {
         return false;
      } else {
         if (this.b == PanelOpacity.EnumLB.APPEARANCE) {
            UiHelper2.EnumLA[] var10 = UiHelper2.EnumLA.values();
            float var12 = 10.0F;
            float var6 = (this.paneW - var12 * (var10.length - 1)) / var10.length;

            for (int var7 = 0; var7 < var10.length; var7++) {
               float var8 = this.paneX + var7 * (var6 + var12);
               if (var1.m$6(var8, this.accentY, var6, 64.0F)) {
                  UiHelper2.m$8(var10[var7]);
                  Pink.m$0().accent = var10[var7].name();
                  Pink.m$0().customAccent = false;
                  Pink.m$4();
                  UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.15F);
                  return true;
               }
            }

            InterRegular.EnumLA[] var14 = InterRegular.EnumLA.values();
            float var15 = (this.paneW - var12 * (var14.length - 1)) / var14.length;

            for (int var9 = 0; var9 < var14.length; var9++) {
               if (var1.m$6(this.paneX + var9 * (var15 + var12), this.fontY, var15, 58.0F)) {
                  if (InterRegular.m$0() != var14[var9]) {
                     InterRegular.use(var14[var9]);
                     Pink.m$0().font = var14[var9].name();
                     Pink.m$4();
                     this.x = Math.min(this.x, 0.55F);
                  }

                  UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.15F);
                  return true;
               }
            }
         }

         if (this.b != PanelOpacity.EnumLB.ABOUT || !this.u.m$0(var1) && !this.A.m$0(var1)) {
            for (PanelOpacity.TitleData var13 : this.rows) {
               if (var13.control.m$j(var1, var2)) {
                  return true;
               }
            }

            return true;
         } else {
            return true;
         }
      }
   }

   @Override
   public void m$g(ComponentsHelper4 var1, int var2) {
      this.u.m$1(var1);
      this.A.m$1(var1);

      for (PanelOpacity.TitleData var5 : this.rows) {
         var5.control.m$l(var1, var2);
         if (false) {
            break;
         }
      }
   }

   @Override
   public void m$f(ComponentsHelper4 var1) {
      for (PanelOpacity.TitleData var4 : this.rows) {
         var4.control.m$k(var1);
         if (false) {
            break;
         }
      }
   }

   @Override
   public boolean m$h(ComponentsHelper4 var1, double var2) {
      for (PanelOpacity.TitleData var6 : this.rows) {
         if (var6.control.m$m(var1, var2)) {
            return true;
         }
      }

      if (var1.m$6(this.paneX, this.r, this.paneW, this.B)) {
         this.h.m$0(Math.max(0.0F, Math.min(Math.max(0.0F, this.D - this.B), this.h.target - (float)var2 * 50.0F)));
         return true;
      } else {
         return false;
      }
   }

   protected static enum EnumLB {
      APPEARANCE("Appearance", 57821, "How 67client looks. Pink is the signature accent."),
      INTERFACE("Interface", 58406, "How the menu behaves."),
      MOTION("Motion", 58386, "Animations and transitions."),
      SOUND("Sound", 57771, "Soft interface sounds, made for 67client."),
      ALERTS("Alerts", 57433, "Heads-ups from the servers you play on. Off until you turn them on."),
      ABOUT("About", 57593, "Version, credits and resets.");

      final String label;
      final int icon;
      final String description;

      private EnumLB(String var3, int var4, String var5) {
         this.label = var3;
         this.icon = var4;
         this.description = var5;
      }
   }

   public record TitleData(String title, String description, ComponentsHelper control, float controlWidth) {
   }
}
