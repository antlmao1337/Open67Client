package com.sixtyseven.loader.runtime;

import com.sixtyseven.config.Pink;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.BackToModules;
import com.sixtyseven.ui.clickgui.ClickguiHelper2;
import com.sixtyseven.ui.clickgui.ResetArrangementScreen;
import com.sixtyseven.ui.clickgui.pages.MyConfigs;
import com.sixtyseven.ui.clickgui.panels.SearchModules;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.util.Util;

public final class ChatFeature extends ResetArrangementScreen {
   private static final List<String> z = List.of(
      "Crosshair",
      "Hit Particles",
      "Target ESP",
      "Crystal Pulse",
      "Auto Totem",
      "Anchor Macro",
      "Double Anchor",
      "Inv Totem",
      "Toggle Sprint",
      "Freelook",
      "Auto Walk",
      "Elytra Autopilot",
      "Zoom",
      "Fullbright",
      "Motion Blur",
      "Block Outline",
      "Custom FOV",
      "Animations",
      "Jump Circles",
      "Custom Glint",
      "Nametags",
      "Roles",
      "Skin Protect",
      "Name Protect",
      "Armor Trim Hider",
      "Anti Instant Break",
      "Gamble Rigger",
      "Weather Notifier",
      "Sky",
      "Aurora",
      "Luma",
      "Anti Ghost Block",
      "Easy Place",
      "Schematic Builder",
      "Discord Presence",
      "Radio",
      "Coord Snapper",
      "Chat Macro",
      "Creamy Keys",
      "Goliath RTP",
      "Staff Live",
      "AutoClicker",
      "Auto Tool",
      "FakePay",
      "FakeStats",
      "Fake Loot Drop",
      "StaffList",
      "Panic Order",
      "Relog Method"
   );
   private final List<Keybind> Q = SixtySevenClientMod.menuModules().stream().sorted(Comparator.comparingInt(var0 -> {
      int var1x = z.indexOf(var0.name);
      return var1x < 0 ? Integer.MAX_VALUE : var1x;
   })).toList();

   ChatFeature(Screen var1) {
      super(var1, "67client");
      this.initializePages(new MyConfigs(this), new OpenCategoryFeature(this));
   }

   static void applyAppearance() {
      Pink var1 = Pink.m$0();
      InterRegular.use(InterRegular.EnumLA.of(var1.font));
      if (var1.customAccent) {
         UiHelper2.m$9(var1.customAccentColor);
      } else {
         try {
            UiHelper2.m$8(UiHelper2.EnumLA.valueOf(var1.accent));
         } catch (IllegalArgumentException var3) {
            UiHelper2.m$8(UiHelper2.EnumLA.PINK);
         }
      }
   }

   @Override
   public List<Keybind> modules() {
      return this.Q;
   }

   public SearchModules modulesView() {
      return this.panel().modules;
   }

   public ClickguiHelper2<?> page() {
      return this.page(this.tab());
   }

   public float pixelScale() {
      return this.gui().uiScale;
   }

   public float[] windowBounds() {
      return this.panel().m$0();
   }

   public float[] tabCenter(BackToModules.EnumLB var1) {
      return this.menuStyle() == ResetArrangementScreen.EnumLA.PANEL
         ? this.panel().m$6(var1)
         : new float[]{this.dock().m$0(var1), this.dock().y + 16.0F};
   }

   void setDropdown(boolean var1) {
      this.setMenuStyle(var1 ? ResetArrangementScreen.EnumLA.DROPDOWN : ResetArrangementScreen.EnumLA.PANEL);
   }

   @Override
   protected void pageShown(BackToModules.EnumLB var1) {
      if (var1 == BackToModules.EnumLB.CONFIGS) {
         RuntimeHelper4.m$0();
      }

      if (var1 == BackToModules.EnumLB.PROFILE) {
         RuntimeHelper4.m$0().m$5();
      }

      if (var1 == BackToModules.EnumLB.CHAT) {
         RuntimeHelper4.m$1();
      }
   }

   @Override
   public String accountSite() {
      return PreLaunchBootstrap.trust.origin().getHost();
   }

   @Override
   public String accountLinkTab() {
      return "Chat";
   }

   @Override
   public void openAccountSite() {
      Util.getOperatingSystem().open(PreLaunchBootstrap.trust.origin().resolve("/dashboard#account"));
   }

   @Override
   public void openAccountLink() {
      this.selectTab(BackToModules.EnumLB.CHAT);
   }

   @Override
   protected boolean matchesMenuKey(KeyInput var1) {
      return SixtySevenClientMod.menuKey().matchesKey(var1);
   }

   @Override
   protected void notifySearchToggle(Keybind var1) {
   }

   @Override
   protected void saveActiveConfig() {
      this.saveMenuState();
   }

   @Override
   protected void saveMenuState() {
      SixtySevenClientMod.flushSettings();
      SixtySevenClientMod.savePreferences();
   }
}
