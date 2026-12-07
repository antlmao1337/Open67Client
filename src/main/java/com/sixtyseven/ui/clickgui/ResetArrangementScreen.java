package com.sixtyseven.ui.clickgui;

import com.sixtyseven.animation.AnimationHelper;
import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.config.Pink;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.profile.ChooseAProfilePicture;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.pages.AddFriend;
import com.sixtyseven.ui.clickgui.pages.Back;
import com.sixtyseven.ui.clickgui.pages.ResetLayout;
import com.sixtyseven.ui.clickgui.pages.Wardrobe;
import com.sixtyseven.ui.clickgui.pages.WheelKey;
import com.sixtyseven.ui.clickgui.pages.XxxxXxxx;
import com.sixtyseven.ui.clickgui.panels.Chat;
import com.sixtyseven.ui.components.ComponentsHelper;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper3;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.components.ComponentsHelper9;
import com.sixtyseven.ui.components.ComponentsInterface;
import com.sixtyseven.ui.components.ComponentsInterface2;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public abstract class ResetArrangementScreen
   extends Screen
   implements Chat.CallbackLA,
   ResetLayout.CallbackLA,
   BackToModules.CallbackLA,
   AddFriend.CallbackLA,
   XxxxXxxx.CallbackLC {
   private final @Nullable Screen o;
   final ComponentsHelper4 g = new ComponentsHelper4();
   private final PanelGui w = new PanelGui(this);
   private final BackToModules y = new BackToModules(this);
   private final Chat s = new Chat(this);
   private ResetArrangementScreen.EnumLA q = ResetArrangementScreen.EnumLA.of(Pink.m$0().guiStyle);
   private ResetArrangementScreen.@Nullable EnumLA k;
   private float A = 1.0F;
   private boolean F;
   private final List<EnterSection> f = new ArrayList<>();
   private final AnimationHelper D = new AnimationHelper(
      0.52F, 0.2F, AnimationInterface.OUT_QUART, AnimationInterface.IN_CUBIC
   );
   private final Map<BackToModules.EnumLB, AnimationHelper> X = new EnumMap<>(BackToModules.EnumLB.class);
   private final Map<BackToModules.EnumLB, ClickguiHelper2> B = new EnumMap<>(BackToModules.EnumLB.class);
   private BackToModules.EnumLB L;
   private final ComponentsHelper3 O = new ComponentsHelper3();
   private @Nullable ComponentsHelper9 V;
   private @Nullable ComponentsInterface x;
   private ComponentsInterface2.@Nullable CallbackLA E;
   private @Nullable EnterSection u;
   private boolean m;
   private String a = "";
   private boolean t;
   private long I;
   private TextureSetup h;
   private @Nullable ComponentsHelper9 n;
   private final ComponentsHelper2 C = new ComponentsHelper2(30.0F, 10.0F);
   private final ComponentsHelper2 Z = new ComponentsHelper2(30.0F, 10.0F);
   private final float[] l = new float[]{Float.NaN, 0.0F, 0.0F};
   private final float[] r = new float[]{Float.NaN, 0.0F, 0.0F};
   private static final float K = 46.0F;
   private final ComponentsHelper2 b = new ComponentsHelper2();

   protected ResetArrangementScreen(@Nullable Screen var1, String var2) {
      super(Text.literal(var2));
      this.o = var1;
   }

   protected final void initializePages(ClickguiHelper2<?> var1, ClickguiHelper2<?> var2) {
      Pink var4 = Pink.m$0();
      BackToModules.EnumLB var5 = BackToModules.EnumLB.MODULES;
      if (var4.rememberTab) {
         try {
            var5 = BackToModules.EnumLB.valueOf(var4.lastTab.toUpperCase(Locale.ROOT));
         } catch (NullPointerException | IllegalArgumentException var10) {
         }
      }

      this.L = var5;

      for (BackToModules.EnumLB var9 : BackToModules.EnumLB.values()) {
         this.X
            .put(
               var9,
               new AnimationHelper(0.42F, 0.18F, AnimationInterface.OUT_QUART, AnimationInterface.IN_CUBIC)
                  .m$3(var9 == this.L)
            );
         if (false) {
            break;
         }
      }

      for (ModuleCategory var15 : ModuleCategory.values()) {
         if (var15 != ModuleCategory.HUD) {
            this.f.add(new EnterSection(var15, this));
         }
      }

      this.B.put(BackToModules.EnumLB.HUD, new ResetLayout(this));
      this.B.put(BackToModules.EnumLB.EMOTES, new WheelKey(this));
      this.B.put(BackToModules.EnumLB.WARDROBE, new Wardrobe(this));
      this.B.put(BackToModules.EnumLB.CHAT, new XxxxXxxx(this));
      this.B.put(BackToModules.EnumLB.PROFILE, new AddFriend(this));
      this.B.put(BackToModules.EnumLB.GAMBLE, new Back(this));
      this.B.put(BackToModules.EnumLB.CONFIGS, var1);
      this.B.put(BackToModules.EnumLB.SETTINGS, var2);
      this.D.m$4(true);
      UiHelper.m$0(UiHelper.EnumLA.OPEN);
      ClickguiHelper2 var12 = this.B.get(this.L);
      if (var12 != null) {
         this.pageShown(this.L);
         var12.m$j();
      }
   }

   @Override
   public List<ModuleCategory> categories() {
      return Arrays.stream(ModuleCategory.values()).filter(var0 -> var0 != ModuleCategory.HUD).toList();
   }

   public static int blurRadius(int var0) {
      if (MinecraftClient.getInstance().currentScreen instanceof ResetArrangementScreen var2) {
         Pink var4 = Pink.m$0();
         return var4.blur ? Math.round(var4.blurStrength * var2.D.m$8()) : 0;
      } else {
         return var0;
      }
   }

   protected void notifySearchToggle(Keybind var1) {
      if (Pink.m$0().toggleNotifications) {
         ComponentsHelper5.m$0(var1.name, var1.isEnabled());
      }
   }

   protected abstract void saveActiveConfig();

   protected abstract void saveMenuState();

   protected abstract boolean matchesMenuKey(KeyInput var1);

   protected void pageShown(BackToModules.EnumLB var1) {
   }

   public float[] pageWindowBounds() {
      return this.q == ResetArrangementScreen.EnumLA.PANEL ? this.s.m$0() : this.window();
   }

   @Override
   public ComponentsHelper4 gui() {
      return this.g;
   }

   public @Nullable ComponentsInterface modal() {
      return this.x;
   }

   public List<EnterSection> panels() {
      return this.f;
   }

   @Override
   public BackToModules.EnumLB tab() {
      return this.L;
   }

   public BackToModules dock() {
      return this.y;
   }

   @Override
   public @Nullable ClickguiHelper2 page(BackToModules.EnumLB var1) {
      return this.B.get(var1);
   }

   @Override
   public boolean profileInPanel() {
      return this.menuStyle() == ResetArrangementScreen.EnumLA.PANEL;
   }

   public ResetArrangementScreen.EnumLA menuStyle() {
      return this.q;
   }

   @Override
   public boolean antiCheatOpen() {
      return this.F;
   }

   @Override
   public void openAntiCheat() {
      if (!this.F) {
         this.F = true;
         UiHelper.m$0(UiHelper.EnumLA.EXPAND);
      }
   }

   public Chat panel() {
      return this.s;
   }

   public void setMenuStyle(ResetArrangementScreen.EnumLA var1) {
      if (var1 != this.q) {
         this.k = this.q;
         this.q = var1;
         this.A = 0.0F;
         Pink.m$0().guiStyle = var1.name();
         Pink.m$4();
         if (this.E != null) {
            this.E.cancel();
         }

         if (this.V != null) {
            this.V.close();
         }

         this.O.m$0();
         this.g.focus = null;
         this.w.m$3(false);
         this.s.modules.m$h(false);

         for (EnterSection var4 : this.f) {
            var4.m$1();
         }

         if (var1 == ResetArrangementScreen.EnumLA.DROPDOWN && this.L != BackToModules.EnumLB.MODULES) {
            this.selectTab(BackToModules.EnumLB.MODULES);
         }

         UiHelper.m$0(UiHelper.EnumLA.TAB, var1 == ResetArrangementScreen.EnumLA.PANEL ? 0.92F : 1.08F);
      }
   }

   @Override
   protected void init() {
      this.g.layout();
      if (!this.t) {
         this.layoutPanels(false);
         this.t = true;
      }

      this.k();
   }

   public void layoutPanels(boolean var1) {
      float var3 = 14.0F;
      int var4 = this.f.size();
      int var5 = Math.max(1, Math.min(var4, (int)((this.g.width - 80.0F + var3) / (214.0F + var3))));
      int var6 = (var4 + var5 - 1) / var5;
      var var7 = new ArrayList<>(this.f);
      var7.sort(Comparator.comparingInt(var0 -> var0.category.ordinal()));

      for (int var8 = 0; var8 < var4; var8++) {
         EnterSection var9 = (EnterSection)var7.get(var8);
         Pink.NestedLA var10 = Pink.m$0().m$3(var9.category.name());
         int var11 = var8 / var5;
         int var12 = var8 % var5;
         int var13 = var11 == var6 - 1 ? var4 - var11 * var5 : var5;
         float var14 = var13 * 214.0F + (var13 - 1) * var3;
         float var15 = (this.g.width - var14) / 2.0F + var12 * (214.0F + var3);
         float var16 = 100 + var11 * 330;
         if (var1 || Float.isNaN(var10.x) || Float.isNaN(var10.y)) {
            var9.x = var15;
            var9.y = var16;
            if (!var1) {
               continue;
            }

            var10.x = Float.NaN;
            var10.y = Float.NaN;
            if (true) {
               continue;
            }
         }

         var9.x = var10.x;
         var9.y = var10.y;
      }
   }

   private void k() {
      for (EnterSection var3 : this.f) {
         var3.x = Math.max(-154.0F, Math.min(this.g.width - 60.0F, var3.x));
         var3.y = Math.max(0.0F, Math.min(this.g.height - 40.0F, var3.y));
         if (false) {
            break;
         }
      }
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      if (this.client.world == null) {
         this.renderPanoramaBackground(context, deltaTicks);
      }

      if (Pink.m$0().blur && Pink.m$0().blurStrength > 0) {
         context.applyBlur();
      }
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      ComponentsHelper4 var6 = this.g;
      var6.layout();
      Window var7 = this.client.getWindow();
      var6.m$a(this.client.mouse.getScaledX(var7), this.client.mouse.getScaledY(var7));
      RenderHelper2 var8 = var6.ui;
      var8.m$2(context, var6.base);
      var6.m$9();
      Pink var9 = Pink.m$0();
      AnimationHelper3.m$1(var9.animations, var9.animationSpeed);
      UiHelper2.m$f(var8.dt);
      UiHelper2.m$a(var9.panelOpacity);
      if (this.h == null) {
         this.h = var8.m$18(Identifier.of("sixtyseven", "textures/gui/logo_sdf.png"), true);
      }

      this.D.m$7(var8.dt);
      float var10 = this.D.m$8();
      boolean var11 = !this.m && this.x == null;
      this.A = AnimationHelper3.m$2() ? 1.0F : Math.min(1.0F, this.A + var8.dt * AnimationHelper3.speed() / 0.42F);
      if (this.k != null && this.A < 1.0F) {
         float var12 = 1.0F - Math.min(1.0F, this.A * 1.7F);
         if (var12 > 0.001F) {
            var8.m$n(var12 * var12);
            this.k(var6, this.k, var10, false);
            var8.m$k();
         }
      } else {
         this.k = null;
      }

      float var13 = this.k == null ? 1.0F : Math.max(0.0F, (this.A - 0.25F) / 0.75F);
      if (var13 > 0.001F) {
         var8.m$n(1.0F - (1.0F - var13) * (1.0F - var13));
         this.k(var6, this.q, var10, var11 && var13 > 0.98F);
         var8.m$k();
      }

      if (this.V != null) {
         this.V.render(var6);
         if (this.V.m$1()) {
            this.V = null;
         }
      }

      this.O.render(var6);
      if (this.x != null) {
         this.x.render(var6);
         if (this.x.finished()) {
            this.x = null;
         }
      }

      var8.m$n(var10);
      ComponentsHelper5.render(var8, var6.width - 22.0F, var6.height - 22.0F, var6.mouseX, var6.mouseY, var11);
      var8.m$k();
      var8.m$8();
      context.setCursor(var6.m$c());
      if (this.m && this.D.m$2()) {
         this.client.setScreen(this.o);
      }
   }

   private void k(ComponentsHelper4 var1, ResetArrangementScreen.EnumLA var2, float var3, boolean var4) {
      if (var2 == ResetArrangementScreen.EnumLA.PANEL) {
         this.s.m$3(var1, var3);
         this.k(var1, var3);
         this.s.render(var1, var3, var4 && this.k_bool(), this.h);
      } else {
         this.X(var1, var3, var4);
      }
   }

   private void k(ComponentsHelper4 var1, float var2) {
      if (this.B.get(BackToModules.EnumLB.HUD) instanceof ResetLayout var3) {
         var3.m$t(var1, this.L == BackToModules.EnumLB.HUD, var2);
      }
   }

   private void X(ComponentsHelper4 var1, float var2, boolean var3) {
      RenderHelper2 var5 = var1.ui;
      this.s.m$2(var1, var2);
      this.k(var1, var2);

      for (BackToModules.EnumLB var9 : BackToModules.EnumLB.values()) {
         AnimationHelper var10 = this.X.get(var9);
         var10.m$7(var5.dt);
         float var11 = var10.m$8();
         if (!(var11 <= 0.001F)) {
            boolean var12 = var9 == this.L && var3 && (this.V == null || this.V.m$1());
            if (var9 == BackToModules.EnumLB.MODULES) {
               this.k(var1, var11, var12);
            } else {
               this.k(var1, this.B.get(var9), var11, var12);
            }
         }
      }

      boolean var13 = var3 && this.k_bool();
      float var14 = this.D.m$6(0.0F, 0.45F);
      var5.m$m();
      boolean var15 = var14 < 0.999F;
      if (var15) {
         var5.m$3();
         var5.m$1a(0.0F, (1.0F - var14) * -16.0F);
         var5.scale(0.97F + 0.03F * var14, var1.width / 2.0F, 22.0F);
      }

      var5.m$n(var14);
      this.w.y = 22.0F;
      this.w.render(var1, var13, this.h);
      var5.m$k();
      if (var15) {
         var5.m$9();
      }

      var5.m$j();
      float var16 = this.D.m$6(0.06F, 0.45F);
      var5.m$m();
      boolean var17 = var16 < 0.999F;
      if (var17) {
         var5.m$3();
         var5.m$1a(0.0F, (1.0F - var16) * 16.0F);
         var5.scale(0.97F + 0.03F * var16, var1.width / 2.0F, var1.height - 22.0F);
      }

      var5.m$n(var16);
      this.y.y = this.k_float();
      this.y.render(var1, this.L, var13, this.O);
      var5.m$k();
      if (var17) {
         var5.m$9();
      }

      var5.m$j();
   }

   private boolean k_bool() {
      return this.V == null || this.V.m$1();
   }

   private float k_float() {
      return this.g.height - 20.0F - 32.0F;
   }

   @Override
   public void switchStyle() {
      this.setMenuStyle(
         this.q == ResetArrangementScreen.EnumLA.PANEL
            ? ResetArrangementScreen.EnumLA.DROPDOWN
            : ResetArrangementScreen.EnumLA.PANEL
      );
   }

   @Override
   public boolean layoutMenuOpen() {
      return this.n != null && this.V == this.n && !this.n.m$1();
   }

   @Override
   public void openLayoutMenu(float var1, float var2) {
      ArrayList var3 = new ArrayList();
      var3.add(new ComponentsHelper9.IconData(57599, "Reset arrangement", null, false, this::resetPanelLayout));
      var3.add(new ComponentsHelper9.IconData(57456, "Fold all", null, false, () -> {
         for (EnterSection var3x : this.f) {
            var3x.m$b(true);
         }

         UiHelper.m$0(UiHelper.EnumLA.COLLAPSE);
      }));
      var3.add(new ComponentsHelper9.IconData(57453, "Unfold all", null, false, () -> {
         Iterator var2x = this.f.iterator();

         while (true) {
            if (var2x.hasNext()) {
               EnterSection var3x = (EnterSection)var2x.next();
               var3x.m$b(false);
               if (true) {
                  continue;
               }
               break;
            }

            UiHelper.m$0(UiHelper.EnumLA.EXPAND);
            break;
         }
      }));
      this.n = new ComponentsHelper9(var1, var2, true, var3);
      this.openMenu(this.n);
   }

   private void k(ComponentsHelper4 var1, float var2, boolean var3) {
      RenderHelper2 var5 = var1.ui;
      EnterSection var6 = null;
      if (var3 && !this.w.m$0(var1) && !this.y.m$1(var1)) {
         for (int var7 = this.f.size() - 1; var7 >= 0; var7--) {
            if (this.f.get(var7).m$0(var1)) {
               var6 = this.f.get(var7);
               break;
            }
         }
      }

      if (this.u != null && this.u.m$2()) {
         var6 = this.u;
      }

      float var13 = this.k_float() - 16.0F;

      for (int var8 = 0; var8 < this.f.size(); var8++) {
         EnterSection var9 = this.f.get(var8);
         int var10 = ModuleCategory.valueOf(var9.category.name()).ordinal();
         float var11 = Math.min(var2, this.D.m$6(0.05F + var10 * 0.035F, 0.44F));
         if (!(var11 <= 0.002F)) {
            boolean var12 = var11 < 0.999F;
            var5.m$m();
            if (var12) {
               var5.m$3();
               var5.m$1a(0.0F, (1.0F - var11) * 22.0F);
               var5.scale(0.965F + 0.035F * var11, var9.x + 107.0F, var9.y);
            }

            var5.m$n(var11);
            var9.render(var1, var3 && var9 == var6 && !var12, var13);
            var5.m$k();
            if (var12) {
               var5.m$9();
            }

            var5.m$j();
         }
      }

      this.k(var5);
      if (!this.a.isEmpty()) {
         int var14 = 0;

         for (EnterSection var16 : this.f) {
            var14 += var16.m$5();
         }

         this.w.resultCount = var14;
      }
   }

   private void k(RenderHelper2 var1) {
      EnterSection var2 = this.u != null && this.u.m$2() ? this.u : null;
      float var3 = var2 == null ? Float.NaN : var2.guideX;
      float var4 = var2 == null ? Float.NaN : var2.guideY;
      if (!Float.isNaN(var3)) {
         this.l[0] = var3;
         this.l[1] = var2.guideXFrom;
         this.l[2] = var2.guideXTo;
      }

      if (!Float.isNaN(var4)) {
         this.r[0] = var4;
         this.r[1] = var2.guideYFrom;
         this.r[2] = var2.guideYTo;
      }

      float var5 = this.C.m$0(!Float.isNaN(var3), var1.dt);
      float var6 = this.Z.m$0(!Float.isNaN(var4), var1.dt);
      if (var5 > 0.01F && !Float.isNaN(this.l[0])) {
         k(var1, true, this.l, var5);
      }

      if (var6 > 0.01F && !Float.isNaN(this.r[0])) {
         k(var1, false, this.r, var6);
      }
   }

   private static void k(RenderHelper2 var0, boolean var1, float[] var2, float var3) {
      float var5 = var2[0] - 0.5F;
      float var6 = var2[1];
      float var7 = var2[2] - var2[1];
      float var8 = 16.0F;
      int var9 = UiHelper2.accent(0.75F * var3);
      int var10 = UiHelper2.accent(0.0F);
      if (var1) {
         var0.m$y(var5, var6, 1.0F, var7, 0.0F, 3.0F, UiHelper2.accent(0.35F * var3));
         var0.m$s(var5, var6 - var8, 1.0F, var8, 0.0F, var10, var9);
         var0.m$p(var5, var6, 1.0F, var7, 0.0F, var9);
         var0.m$s(var5, var6 + var7, 1.0F, var8, 0.0F, var9, var10);
         if (true) {
            return;
         }
      }

      var0.m$y(var6, var5, var7, 1.0F, 0.0F, 3.0F, UiHelper2.accent(0.35F * var3));
      var0.m$r(var6 - var8, var5, var8, 1.0F, 0.0F, var10, var9);
      var0.m$p(var6, var5, var7, 1.0F, 0.0F, var9);
      var0.m$r(var6 + var7, var5, var8, 1.0F, 0.0F, var9, var10);
   }

   float[] window() {
      return this.window(this.B.get(this.L));
   }

   float[] window(@Nullable ClickguiHelper2 var1) {
      boolean var2 = var1 != null && var1.m$17();
      float var3 = 72.0F;
      float var4 = this.k_float() - 16.0F - var3;
      float var5 = Math.min(var2 ? 1400.0F : 940.0F, this.g.width - 80.0F);
      float var6 = Math.min(var2 ? Float.MAX_VALUE : 630.0F, var4);
      return new float[]{(this.g.width - var5) / 2.0F, var3 + (var4 - var6) / 2.0F, var5, var6};
   }

   private void k(ComponentsHelper4 var1, ClickguiHelper2 var2, float var3, boolean var4) {
      RenderHelper2 var6 = var1.ui;
      float[] var7 = this.window(var2);
      float var8 = var7[0];
      float var9 = var7[1];
      float var10 = var7[2];
      float var11 = var7[3];
      float var12 = Math.min(var3, this.D.m$6(0.06F, 0.44F));
      boolean var13 = var12 < 0.999F;
      var6.m$m();
      if (var13) {
         var6.m$3();
         var6.m$1a(0.0F, (1.0F - var12) * 14.0F);
         var6.scale(0.985F + 0.015F * var12, var8 + var10 / 2.0F, var9 + var11);
      }

      var6.m$n(var12);
      var6.m$y(var8, var9 + 20.0F, var10, var11, 12.0F, 30.0F, -1946157056);
      var6.m$s(var8, var9, var10, var11, 12.0F, -15331043, -15922670);
      var6.m$13(var8 + 0.5F, var9 + 0.5F, var10 - 1.0F, var11 - 1.0F, 11.5F, 1.0F, 788529151, 318767103);
      boolean var14 = var4 && !var13;
      String var15 = var2.title();
      float var16 = var6.m$15(InterRegular.SEMIBOLD, var15, var8 + 20.0F, var9 + 23.0F, 15.0F, -790792);
      var2.m$u(var1, var8 + var10 - 52.0F, var9 + 23.0F, var14 && !var2.m$4());
      if (!var2.m$4()) {
         float var17 = var10 - 52.0F - 280.0F - var16;
         if (var17 > 60.0F) {
            var6.m$15(
               InterRegular.REGULAR,
               var6.m$7(InterRegular.REGULAR, var2.m$13(), 11.0F, var17),
               var8 + 20.0F + var16 + 12.0F,
               var9 + 23.0F,
               11.0F,
               -9344641
            );
         }
      }

      boolean var19 = var14 && var1.m$6(var8 + var10 - 40.0F, var9 + 7.0F, 32.0F, 32.0F);
      float var18 = this.b.m$0(var19, var6.dt);
      var6.m$p(var8 + var10 - 38.0F, var9 + 9.0F, 30.0F, 28.0F, 7.0F, UiHelper2.accent(0.12F * var18));
      var6.icon(57778, var8 + var10 - 23.0F, var9 + 23.0F, 13.0F, RenderHelper.m$6(-9344641, UiHelper2.m$0(), var18));
      if (var19) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      label47: {
         var6.m$p(var8 + 12.0F, var9 + 46.0F - 1.0F, var10 - 24.0F, 1.0F, 0.0F, 318767103);
         if (var2.m$4()) {
            var1.m$8(var8, var9 + 46.0F, var10, var11 - 46.0F);
            var2.render(var1, var8, var9 + 46.0F, var10, var11 - 46.0F, var14);
            var1.m$7();
            if (true) {
               break label47;
            }
         }

         var1.m$8(var8, var9 + 46.0F, var10, var11 - 46.0F);
         var2.render(var1, var8 + 24.0F, var9 + 46.0F + 16.0F, var10 - 48.0F, var11 - 46.0F - 16.0F - 18.0F, var14);
         var1.m$7();
      }

      var6.m$k();
      if (var13) {
         var6.m$9();
      }

      var6.m$j();
   }

   @Override
   public void selectTab(BackToModules.EnumLB var1) {
      if (var1 != this.L) {
         this.L = var1;
         this.g.focus = null;
         if (this.E != null) {
            this.E.cancel();
         }

         for (Entry var4 : this.X.entrySet()) {
            ((AnimationHelper)var4.getValue()).m$4(var4.getKey() == var1);
         }

         UiHelper.m$0(UiHelper.EnumLA.TAB, 1.0F + var1.ordinal() * 0.03F);
         this.O.m$0();
         if (this.V != null) {
            this.V.close();
         }

         if (var1 != BackToModules.EnumLB.MODULES && this.w.search.text().isEmpty()) {
            this.w.m$3(false);
         }

         if (var1 != BackToModules.EnumLB.MODULES) {
            this.s.modules.m$h(false);
         }

         ClickguiHelper2 var5 = this.B.get(var1);
         if (var5 != null) {
            this.pageShown(this.L);
            var5.m$j();
         }

         Pink.m$0().lastTab = var1.name().toLowerCase(Locale.ROOT);
      }
   }

   @Override
   public void searchChanged(String var1) {
      this.a = var1.trim();

      for (EnterSection var4 : this.f) {
         var4.m$c(this.a);
      }

      if (!this.a.isEmpty() && this.L != BackToModules.EnumLB.MODULES) {
         this.selectTab(BackToModules.EnumLB.MODULES);
      }
   }

   @Override
   public void searchSubmitted() {
      Iterator var2 = this.f.iterator();

      while (true) {
         if (!var2.hasNext()) {
            UiHelper.m$0(UiHelper.EnumLA.ERROR, 1.2F, 0.5F);
            break;
         }

         EnterSection var3 = (EnterSection)var2.next();
         ClickguiHelper var4 = var3.m$4();
         if (false) {
            break;
         }

         if (var4 != null && !this.a.isEmpty()) {
            var4.module.m$6j();
            var4.module.m$50();
            this.notifySearchToggle(var4.module);
            return;
         }
      }
   }

   @Override
   public ComponentsHelper3 tooltip() {
      return this.O;
   }

   @Override
   public void openMenu(ComponentsHelper9 var1) {
      if (this.V != null) {
         this.V.close();
      }

      this.V = var1;
   }

   @Override
   public void openModal(ComponentsInterface var1) {
      if (this.x != null && this.x != var1) {
         this.x.dispose();
      }

      this.x = var1;
      this.O.m$0();
      if (this.V != null) {
         this.V.close();
      }
   }

   @Override
   public void onFilesDropped(List<Path> paths) {
      if (!this.m && this.x == null) {
         for (Path var4 : paths) {
            if (ChooseAProfilePicture.m$6(var4)) {
               this.selectTab(BackToModules.EnumLB.PROFILE);
               if (this.B.get(BackToModules.EnumLB.PROFILE) instanceof AddFriend var5) {
                  var5.m$o(var4);
               }

               return;
            }
         }

         UiHelper.m$0(UiHelper.EnumLA.ERROR, 1.2F, 0.5F);
         ComponentsHelper5.m$1(
            ComponentsHelper5.EnumLB.BAD, 57590, "That's not an image", "Drop a PNG, JPG or GIF instead"
         );
      }
   }

   @Override
   public ComponentsInterface2.CallbackLA listening() {
      return this.E;
   }

   @Override
   public void setListening(ComponentsInterface2.CallbackLA var1) {
      if (this.E != null && this.E != var1 && var1 != null) {
         this.E.cancel();
      }

      this.E = var1;
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      ComponentsHelper4 var4 = this.g;
      var4.m$a(click.x(), click.y());
      int var5 = click.button();
      if (this.m) {
         return true;
      } else if (this.x != null) {
         this.x.mouseClicked(var4, var5);
         return true;
      } else if (this.E != null && var5 >= 2) {
         this.E.accept(Type.MOUSE.createFromCode(var5));
         return true;
      } else if (this.V != null && !this.V.m$1()) {
         this.V.m$3(var4);
         return true;
      } else if (ComponentsHelper5.click(var4.mouseX, var4.mouseY, var4.width - 22.0F, var4.height - 22.0F)) {
         return true;
      } else if (this.q == ResetArrangementScreen.EnumLA.PANEL) {
         ComponentsInterface2.CallbackLA var12 = this.E;
         boolean var15 = this.s.m$4(var4, var5);
         if (!var15 && this.L != BackToModules.EnumLB.MODULES) {
            ClickguiHelper2 var17 = this.B.get(this.L);
            var15 = var17 != null && var17.m$e(var4, var5);
         }

         if (var12 != null && this.E == var12) {
            var12.cancel();
         }

         if (var15) {
            this.X();
         } else {
            this.g.focus = null;
         }

         return true;
      } else if (!this.w.m$1(var4, var5) && !this.y.m$2(var4, var5)) {
         if (this.L == BackToModules.EnumLB.MODULES) {
            for (int var6 = this.f.size() - 1; var6 >= 0; var6--) {
               EnterSection var7 = this.f.get(var6);
               if (var7.m$0(var4)) {
                  for (EnterSection var9 : this.f) {
                     if (var9 != var7) {
                        var9.m$1();
                     }
                  }

                  this.f.remove(var6);
                  this.f.add(var7);
                  this.u = var7;
                  ComponentsInterface2.CallbackLA var16 = this.E;
                  var7.m$6(var4, var5);
                  if (var16 != null && this.E == var16) {
                     var16.cancel();
                  }

                  this.X();
                  return true;
               }
            }

            for (EnterSection var13 : this.f) {
               var13.m$1();
            }
         } else {
            float[] var11 = this.window();
            if (var5 == 0 && var4.m$6(var11[0] + var11[2] - 40.0F, var11[1] + 7.0F, 32.0F, 32.0F)) {
               this.selectTab(BackToModules.EnumLB.MODULES);
               return true;
            }

            ClickguiHelper2 var14 = this.B.get(this.L);
            if (var14 != null && var14.m$e(var4, var5)) {
               return true;
            }

            if (var5 == 0 && !var4.m$6(var11[0], var11[1], var11[2], var11[3])) {
               this.selectTab(BackToModules.EnumLB.MODULES);
            }
         }

         if (this.E != null) {
            this.E.cancel();
         }

         this.g.focus = null;
         return true;
      } else {
         if (this.E != null) {
            this.E.cancel();
         }

         return true;
      }
   }

   private void X() {
      if (this.g.focus != null && !(this.g.focus instanceof ComponentsHelper)) {
         this.g.focus = null;
      }
   }

   @Override
   public boolean mouseReleased(Click click) {
      ComponentsHelper4 var3 = this.g;
      var3.m$a(click.x(), click.y());
      int var4 = click.button();
      if (this.x != null) {
         this.x.mouseReleased();
         return true;
      } else {
         this.w.m$2();
         this.y.m$3();
         this.s.m$5(var3, var4);
         if (var3.dragging instanceof ComponentsHelper var5) {
            var5.m$l(var3, var4);
         }

         var3.dragging = null;
         if (this.u != null) {
            this.u.m$8(var3, var4);
            this.u = null;
         }

         for (ClickguiHelper2 var8 : this.B.values()) {
            var8.m$g(var3, var4);
            if (false) {
               break;
            }
         }

         return true;
      }
   }

   @Override
   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      ComponentsHelper4 var6 = this.g;
      var6.m$a(click.x(), click.y());
      if (this.x != null) {
         this.x.mouseDragged(var6);
         return true;
      } else if (var6.dragging instanceof ComponentsHelper var9) {
         var9.m$k(var6);
         return true;
      } else if (this.q == ResetArrangementScreen.EnumLA.PANEL && this.L == BackToModules.EnumLB.MODULES) {
         this.s.modules.m$a(var6);
         return true;
      } else if (this.u != null) {
         this.u.m$7(var6, var6.width, var6.height, this.f);
         return true;
      } else {
         this.w.search.m$5(var6.mouseX);
         ClickguiHelper2 var7 = this.B.get(this.L);
         if (var7 != null) {
            var7.m$f(var6);
         }

         return true;
      }
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      ComponentsHelper4 var10 = this.g;
      var10.m$a(mouseX, mouseY);
      if (this.x != null) {
         return this.x.mouseScrolled(var10, verticalAmount);
      } else if (this.m) {
         return true;
      } else if (this.V != null && !this.V.m$1() && this.V.m$4(var10, verticalAmount)) {
         return true;
      } else {
         if (this.V != null) {
            this.V.close();
         }

         this.O.m$0();
         if (this.q == ResetArrangementScreen.EnumLA.PANEL && this.L == BackToModules.EnumLB.MODULES) {
            this.s.modules.m$c(var10, verticalAmount);
         } else if (this.L == BackToModules.EnumLB.MODULES) {
            for (int var11 = this.f.size() - 1; var11 >= 0; var11--) {
               if (this.f.get(var11).m$9(var10, verticalAmount)) {
                  return true;
               }
            }
         } else {
            ClickguiHelper2 var12 = this.B.get(this.L);
            if (var12 != null) {
               var12.m$h(var10, verticalAmount);
            }
         }

         return true;
      }
   }

   private boolean X_bool() {
      if (this.w.focused || this.g.focus != null) {
         return true;
      } else if (this.q == ResetArrangementScreen.EnumLA.PANEL
         && this.L == BackToModules.EnumLB.MODULES
         && this.s.modules.m$5()) {
         return true;
      } else {
         ClickguiHelper2 var1 = this.B.get(this.L);
         return var1 != null && var1.m$8();
      }
   }

   @Override
   public boolean keyPressed(KeyInput input) {
      int var3 = input.key();
      int var4 = ComponentsHelper4.m$4(input.modifiers());
      boolean var5 = (var4 & 2) != 0;
      if (this.m) {
         return true;
      } else if (this.E != null) {
         if (var3 == 256) {
            this.E.cancel();
         } else if (var3 != 259 && var3 != 261) {
            this.E.accept(InputUtil.fromKeyCode(input));
         } else {
            this.E.clear();
         }

         this.I = System.currentTimeMillis() + 150L;
         return true;
      } else if (this.x != null) {
         return this.x.keyPressed(var3, var4);
      } else if (this.V != null && !this.V.m$1() && this.V.m$2(var3)) {
         return true;
      } else if (this.g.focus instanceof ComponentsHelper var6 && var6.m$f(this.g, var3, var4)) {
         return true;
      } else if (this.w.focused) {
         if (var3 != 256) {
            if (var5 && var3 == 70) {
               this.w.search.m$8();
               return true;
            } else {
               return this.w.search.m$3(var3, var4) ? true : true;
            }
         } else {
            if (!this.w.search.text().isEmpty()) {
               this.w.search.m$9("");
               this.searchChanged("");
               UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.3F, 0.7F);
               if (true) {
                  return true;
               }
            }

            this.w.m$3(false);
            return true;
         }
      } else {
         ClickguiHelper2 var9 = this.B.get(this.L);
         if (var9 == null || !var9.m$8() || !var9.m$r(this.g, input, true) && !var9.m$d(this.g, var3, var4)) {
            boolean var10 = this.q == ResetArrangementScreen.EnumLA.PANEL;
            if (var10 && this.L == BackToModules.EnumLB.MODULES && !var5 && this.s.modules.m$8(this.g, var3, var4)) {
               return true;
            } else if (var5 && var3 == 70) {
               this.selectTab(BackToModules.EnumLB.MODULES);
               if (var10) {
                  this.s.modules.m$7();
               } else {
                  this.w.m$3(true);
               }

               return true;
            } else if (var5 && var3 == 83) {
               String var11 = Pink.m$0().activeConfig;
               this.saveActiveConfig();
               UiHelper.m$0(UiHelper.EnumLA.SUCCESS, 1.1F, 0.8F);
               ComponentsHelper5.m$1(
                  ComponentsHelper5.EnumLB.GOOD, 57677, "Saved \"" + var11 + "\"", "Modules, keybinds and HUD layout"
               );
               return true;
            } else if (var3 == 256 && var9 != null && var9.m$a()) {
               return true;
            } else if (var3 == 256 && var10) {
               if (this.L != BackToModules.EnumLB.MODULES || !this.s.modules.m$6()) {
                  this.close();
               }

               return true;
            } else if (var10 && var3 >= 49 && var3 < 49 + Chat.TABS.length && !var5 && !this.X_bool()) {
               this.selectTab(Chat.TABS[var3 - 49]);
               return true;
            } else if (var3 != 256) {
               if (this.matchesMenuKey(input)) {
                  this.close();
                  return true;
               } else if (var3 >= 49 && var3 < 49 + BackToModules.BAR.size() && !var5) {
                  BackToModules.EnumLB var8 = BackToModules.BAR.get(var3 - 49);
                  this.selectTab(var8 == this.L ? BackToModules.EnumLB.MODULES : var8);
                  return true;
               } else {
                  return var9 != null && var9.m$d(this.g, var3, var4) ? true : true;
               }
            } else {
               if (!this.a.isEmpty()) {
                  this.w.search.m$9("");
                  this.searchChanged("");
                  UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.3F, 0.7F);
                  if (true) {
                     return true;
                  }
               }

               if (this.L != BackToModules.EnumLB.MODULES) {
                  this.selectTab(BackToModules.EnumLB.MODULES);
               } else {
                  this.close();
               }

               return true;
            }
         } else {
            return true;
         }
      }
   }

   @Override
   public boolean keyReleased(KeyInput input) {
      ClickguiHelper2 var2 = this.B.get(this.L);
      return !this.m && this.x == null && var2 != null && var2.m$8() && var2.m$r(this.g, input, false)
         ? true
         : super.keyReleased(input);
   }

   @Override
   public boolean charTyped(CharInput input) {
      int var2 = input.codepoint();
      if (!this.m && this.E == null) {
         if (System.currentTimeMillis() < this.I) {
            this.I = 0L;
            return true;
         } else if (this.x != null) {
            return this.x.charTyped(var2);
         } else if (this.g.focus instanceof ComponentsHelper var3 && var3.m$2(this.g, var2)) {
            return true;
         } else if (this.w.focused) {
            this.w.search.m$0(var2);
            return true;
         } else {
            ClickguiHelper2 var5 = this.B.get(this.L);
            if (var5 != null && var5.m$3(this.g, var2)) {
               return true;
            } else if (this.q != ResetArrangementScreen.EnumLA.PANEL) {
               if (this.L == BackToModules.EnumLB.MODULES && Character.isLetter(var2) && !this.X_bool()) {
                  this.w.m$3(true);
                  this.w.search.m$0(var2);
                  return true;
               } else {
                  return true;
               }
            } else {
               if (this.L == BackToModules.EnumLB.MODULES && (this.g.focus == null || this.s.modules.m$e())) {
                  this.s.modules.m$2(this.g, var2);
               }

               return true;
            }
         }
      } else {
         return true;
      }
   }

   @Override
   public void close() {
      if (!this.m) {
         if (this.E != null) {
            this.E.cancel();
         }

         this.m = true;
         this.D.m$4(false);
         this.O.m$0();
         UiHelper.m$0(UiHelper.EnumLA.CLOSE);
      }
   }

   @Override
   public void removed() {
      if (this.x != null) {
         this.x.dispose();
         this.x = null;
      }

      for (ClickguiHelper2 var3 : this.B.values()) {
         var3.m$s();
      }

      this.saveMenuState();
   }

   @Override
   public boolean shouldPause() {
      return Pink.m$0().pauseSingleplayer;
   }

   @Override
   public boolean shouldCloseOnEsc() {
      return false;
   }

   public void resetPanelLayout() {
      this.layoutPanels(true);

      for (EnterSection var3 : this.f) {
         var3.m$b(false);
      }

      UiHelper.m$0(UiHelper.EnumLA.DROP);
   }

   public static enum EnumLA {
      PANEL,
      DROPDOWN;

      static ResetArrangementScreen.EnumLA of(String var0) {
         try {
            return valueOf(var0.toUpperCase(Locale.ROOT));
         } catch (NullPointerException | IllegalArgumentException var2) {
            return PANEL;
         }
      }
   }
}
