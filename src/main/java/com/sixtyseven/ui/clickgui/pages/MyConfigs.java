package com.sixtyseven.ui.clickgui.pages;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.cloud.CloudHelper;
import com.sixtyseven.cloud.SharedConfig;
import com.sixtyseven.config.Imported;
import com.sixtyseven.config.Pink;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiHelper3;
import com.sixtyseven.ui.clickgui.ResetArrangementScreen;
import com.sixtyseven.ui.clickgui.cards.Name;
import com.sixtyseven.ui.clickgui.cards.SearchFavorites;
import com.sixtyseven.ui.clickgui.cards.You;
import com.sixtyseven.ui.clickgui.stats.StatsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.components.ComponentsHelper6;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsHelper9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.util.Util;

public final class MyConfigs extends ClickguiHelper2<ResetArrangementScreen> {
   private static final float o = 62.0F;
   private static final float q = 46.0F;
   private static final String[] h = new String[]{
      "Save, share and switch between setups in one click",
      "Setups shared by other players, most loved first",
      "Community configs you starred"
   };
   private static int F;
   private final StatsHelper2 u = new StatsHelper2("My configs", "Community", "Favorites");
   private final SearchFavorites B;
   private final ClickguiHelper3 b;
   private final ClickguiHelper3 K;
   private final ClickguiHelper3 n;
   private final ClickguiHelper3 D;
   private final ClickguiHelper3 a;
   private List<Imported.NameData> t = new ArrayList<>();
   private final Map<String, ComponentsHelper2> L = new HashMap<>();
   private final Map<String, ComponentsHelper2> E = new HashMap<>();
   private final Map<String, ComponentsHelper2> m = new HashMap<>();
   private final Map<String, ComponentsHelper2> r = new HashMap<>();
   private final AnimationHelper2 y = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private final ComponentsHelper2 l = new ComponentsHelper2(14.0F, 14.0F);
   private float X;
   private float O;
   private float s;
   private float A;
   private float w;
   private long Z;
   private long I;
   private final ComponentsHelper2 f = new ComponentsHelper2();
   private float x = -1000.0F;

   public MyConfigs(ResetArrangementScreen var1) {
      super(var1);
      this.B = new SearchFavorites(var1);
      this.b = new ClickguiHelper3(57903, "Import", 0, this::b)
         .m$3("Reads a config someone shared with you from your clipboard");
      this.K = new ClickguiHelper3(57583, "Enter code", 0, this::k)
         .m$3("Get a config someone shared with you by its five digit code");
      this.n = new ClickguiHelper3(57927, "Open folder", 0, () -> {
         Util.getOperatingSystem().open(Imported.m$2());
         UiHelper.m$0(UiHelper.EnumLA.CLICK);
      });
      this.D = new ClickguiHelper3(
         57661,
         "New config",
         1,
         () -> var1.openModal(
            ComponentsHelper6.m$1(
               "New config",
               "Saves every module, setting, keybind and your HUD layout.",
               "Create",
               57545,
               Imported.m$r("My config"),
               var1xx -> {
                  String var2 = Imported.m$r(Imported.m$1(var1xx.isBlank() ? "My config" : var1xx));
                  Imported.m$l(var2);
                  Imported.m$o(var2);
                  this.X();
                  ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.GOOD, 57894, "Config created", var2);
               }
            )
         )
      );
      this.a = new ClickguiHelper3(57758, "Publish", 1, this::l)
         .m$3("Share one of your configs with every 67client player");
      this.u.selected = F;
      this.B.m$b(F == 2);
   }

   @Override
   public String title() {
      return "Configs";
   }

   @Override
   public String m$13() {
      return h[F];
   }

   @Override
   public void m$j() {
      this.X();
      this.Z = System.currentTimeMillis();
      this.I = 0L;
      if (F != 0) {
         this.B.m$7();
      } else {
         SharedConfig.m$h();
      }
   }

   public void m$11(int var1) {
      if (var1 != F) {
         F = var1;
         this.u.selected = var1;
         this.I = System.currentTimeMillis();
         this.Z = this.I;
         if (var1 != 0) {
            this.B.m$b(var1 == 2);
         } else {
            this.X();
         }

         UiHelper.m$0(UiHelper.EnumLA.TAB, 1.1F + var1 * 0.03F);
      }
   }

   private void X() {
      if (Pink.m$0().autoSave) {
         Imported.m$l(Pink.m$0().activeConfig);
      }

      this.t = Imported.list();
   }

   private void b() {
      String var1 = MinecraftClient.getInstance().keyboard.getClipboard();
      String var2 = Imported.m$9(var1);
      if (var2 == null) {
         UiHelper.m$0(UiHelper.EnumLA.ERROR);
         ComponentsHelper5.m$1(
            ComponentsHelper5.EnumLB.BAD, 57747, "Nothing to import", "Copy a 67client config to your clipboard first"
         );
      } else {
         this.X();
         ComponentsHelper5.m$1(
            ComponentsHelper5.EnumLB.GOOD,
            57903,
            "Imported \"" + var2 + "\"",
            "Load it from the list when you are ready"
         );
      }
   }

   private void k() {
      this.screen
         .openModal(
            ComponentsHelper6.m$1(
               "Enter a config code",
               "The config is saved to My configs. Nothing changes until you load it.",
               "Get config",
               57522,
               "",
               var1 -> {
                  if (!SharedConfig.m$p(var1)) {
                     UiHelper.m$0(UiHelper.EnumLA.ERROR);
                     ComponentsHelper5.m$1(
                        ComponentsHelper5.EnumLB.BAD,
                        57747,
                        "That's no config code",
                        "A code is five digits, like 48213"
                     );
                  } else {
                     SharedConfig.m$8(var1)
                        .thenAccept(
                           var2 -> {
                              if (!var2.found()) {
                                 UiHelper.m$0(UiHelper.EnumLA.ERROR);
                                 ComponentsHelper5.m$1(
                                    ComponentsHelper5.EnumLB.BAD,
                                    57747,
                                    var2.reached()
                                       ? "No config with code " + var1.trim()
                                       : "Can't reach the 67client servers",
                                    var2.reached()
                                       ? "Check the digits with whoever shared it"
                                       : "Try again in a moment"
                                 );
                              } else {
                                 this.X();
                                 UiHelper.m$0(UiHelper.EnumLA.SUCCESS);
                                 boolean var3 = var2.author() != null && !var2.author().isBlank();
                                 ComponentsHelper5.m$1(
                                    ComponentsHelper5.EnumLB.GOOD,
                                    57903,
                                    "Saved \"" + var2.name() + "\"",
                                    var3
                                       ? "From " + var2.author() + " · load it when you're ready"
                                       : "Load it when you're ready"
                                 );
                              }
                           }
                        );
                  }
               }
            )
         );
   }

   private void b(String var1) {
      if (Pink.m$0().autoSave && Imported.m$1(var1).equalsIgnoreCase(Pink.m$0().activeConfig)) {
         Imported.m$l(var1);
      }

      SharedConfig.m$n(var1)
         .thenAccept(
            var0 -> {
               if (var0 == null) {
                  UiHelper.m$0(UiHelper.EnumLA.ERROR);
                  ComponentsHelper5.m$1(
                     ComponentsHelper5.EnumLB.BAD,
                     57747,
                     "Could not get a code",
                     "Can't reach the 67client servers right now"
                  );
               } else {
                  MinecraftClient.getInstance().keyboard.setClipboard(var0);
                  UiHelper.m$0(UiHelper.EnumLA.SUCCESS);
                  ComponentsHelper5.m$1(
                     ComponentsHelper5.EnumLB.GOOD,
                     57583,
                     "Code " + var0 + " copied",
                     "Text you typed, like macros, is left out"
                  );
               }
            }
         );
   }

   private void k(String var1) {
      if (!SharedConfig.m$1(var1)) {
         UiHelper.m$0(UiHelper.EnumLA.ERROR);
         ComponentsHelper5.m$1(
            ComponentsHelper5.EnumLB.BAD,
            57747,
            SharedConfig.limit() + " of " + SharedConfig.limit() + " published",
            "Unpublish one of your configs to share another"
         );
      } else {
         if (Pink.m$0().autoSave && Imported.m$1(var1).equalsIgnoreCase(Pink.m$0().activeConfig)) {
            Imported.m$l(var1);
         }

         this.screen.openModal(new Name(this.screen, var1));
      }
   }

   private void l() {
      ArrayList var2 = new ArrayList();

      for (Imported.NameData var4 : Imported.list()) {
         boolean var5 = SharedConfig.m$g(var4.name()) != null;
         var2.add(
            new ComponentsHelper9.IconData(
               var5 ? '\ue0e8' : '\ue36b', var4.name(), var5 ? "Public" : null, false, () -> this.k(var4.name())
            )
         );
      }

      this.screen.openMenu(new ComponentsHelper9(this.a.x + this.a.w, this.a.y + this.a.h + 6.0F, true, var2));
   }

   @Override
   public void m$u(ComponentsHelper4 var1, float var2, float var3, boolean var4) {
      if (F != 0) {
         this.a.m$2(var1, this.screen, var2, var3 - 15.0F, 30.0F, var4);
      } else {
         float var5 = this.D.m$2(var1, this.screen, var2, var3 - 15.0F, 30.0F, var4);
         var5 = this.n.m$2(var1, this.screen, var5 - 8.0F, var3 - 15.0F, 30.0F, var4);
         var5 = this.b.m$2(var1, this.screen, var5 - 8.0F, var3 - 15.0F, 30.0F, var4);
         this.K.m$2(var1, this.screen, var5 - 8.0F, var3 - 15.0F, 30.0F, var4);
      }
   }

   private static String k(long var0) {
      long var2 = (System.currentTimeMillis() - var0) / 1000L;
      if (var2 < 60L) {
         return "Edited just now";
      } else if (var2 < 3600L) {
         return "Edited " + var2 / 60L + " min ago";
      } else if (var2 < 86400L) {
         return "Edited " + var2 / 3600L + " h ago";
      } else {
         long var4 = var2 / 86400L;
         return var4 == 1L ? "Edited yesterday" : "Edited " + var4 + " days ago";
      }
   }

   @Override
   public void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      this.u.selected = F;
      this.u.render(var1, var2, var3, 0.0F, 32.0F, 12.0F, var6);
      if (F != 0) {
         this.B.m$9(var1, var2 + var4, var3, var6);
      }

      this.X = var2;
      this.O = var3 + 46.0F;
      this.s = var4;
      this.A = var5 - 46.0F - 40.0F;
      this.w = var3 + var5 - 24.0F;
      float var9 = this.I == 0L ? 1.0F : Math.min(1.0F, (float)(System.currentTimeMillis() - this.I) / 220.0F);
      var9 = 1.0F - (1.0F - var9) * (1.0F - var9) * (1.0F - var9);
      boolean var10 = var9 < 0.999F;
      var8.m$m();
      if (var10) {
         var8.m$3();
         var8.m$1a(0.0F, (1.0F - var9) * 6.0F);
      }

      var8.m$n(var9);
      if (F == 0) {
         this.k(var1, var6);
      } else {
         this.B.render(var1, this.X, this.O, this.s, this.A, var6);
         this.B.m$a(var1, var2, this.w, var4, var6);
      }

      var8.m$k();
      if (var10) {
         var8.m$9();
      }

      var8.m$j();
   }

   private void k(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      float var5 = this.X;
      float var6 = this.O;
      float var7 = this.s;
      String var8 = Pink.m$0().activeConfig;
      float var9 = this.t.size() * 68.0F + 52.0F;
      float var10 = Math.max(0.0F, var9 - this.A);
      this.y.target = Math.max(0.0F, Math.min(var10, this.y.target));
      float var11 = this.y.m$2(var4.dt);
      if (this.t.isEmpty()) {
         ComponentsHelper7.m$3(
            var4, var5 + var7 / 2.0F - 32.0F, var6 + this.A / 2.0F - 60.0F, 64.0F, 20.0F, 57559, 28.0F, 1.0F
         );
         var4.m$14(
            InterRegular.SEMIBOLD, "No configs yet", var5 + var7 / 2.0F, var6 + this.A / 2.0F + 22.0F, 14.0F, -790792
         );
         var4.m$14(
            InterRegular.REGULAR,
            "Create one to save your current setup.",
            var5 + var7 / 2.0F,
            var6 + this.A / 2.0F + 42.0F,
            12.0F,
            -9344641
         );
      }

      var1.m$8(var5 - 4.0F, var6 - 2.0F, var7 + 8.0F, this.A + 4.0F);
      float var12 = var6 - var11;
      float var13 = (float)(System.currentTimeMillis() - this.Z) / 1000.0F;
      int var14 = 0;

      while (true) {
         if (var14 < this.t.size()) {
            Imported.NameData var15 = this.t.get(var14);
            boolean var16 = var15.name().equals(var8);
            float var17 = Math.max(0.0F, Math.min(1.0F, (var13 - var14 * 0.04F) / 0.35F));
            var17 = 1.0F - (1.0F - var17) * (1.0F - var17) * (1.0F - var17);
            if (false) {
               break;
            }

            boolean var18 = var2 && var1.m$6(var5, var12, var7, 62.0F) && var1.m$5();
            float var19 = this.L.computeIfAbsent(var15.name(), var0 -> new ComponentsHelper2()).m$0(var18, var4.dt);
            var4.m$m();
            boolean var20 = var17 < 0.999F;
            if (var20) {
               var4.m$3();
               var4.m$1a(0.0F, (1.0F - var17) * 10.0F);
            }

            label160: {
               var4.m$n(var17);
               if (var16) {
                  var4.m$p(var5, var12, var7, 62.0F, 13.0F, UiHelper2.accent(0.07F + 0.02F * var19));
                  var4.m$12(var5, var12, var7, 62.0F, 13.0F, 1.0F, UiHelper2.accent(0.22F));
                  if (true) {
                     break label160;
                  }
               }

               var4.m$p(var5, var12, var7, 62.0F, 13.0F, RenderHelper.m$e(-1, 0.025F + 0.02F * var19));
               var4.m$12(var5, var12, var7, 62.0F, 13.0F, 1.0F, 234881023);
            }

            var4.m$p(var5 + 12.0F, var12 + 12.0F, 38.0F, 38.0F, 11.0F, var16 ? UiHelper2.accent(0.16F) : 234881023);
            var4.m$12(
               var5 + 12.0F, var12 + 12.0F, 38.0F, 38.0F, 11.0F, 1.0F, var16 ? UiHelper2.accent(0.26F) : 268435455
            );
            var4.icon(
               var16 ? '\ue176' : '\ue36b', var5 + 31.0F, var12 + 31.0F, 17.0F, var16 ? UiHelper2.m$0() : -5791816
            );
            float var21 = var4.m$15(
               InterRegular.SEMIBOLD,
               var4.m$7(InterRegular.SEMIBOLD, var15.name(), 13.5F, var7 - 330.0F),
               var5 + 63.0F,
               var12 + 23.0F,
               13.5F,
               -790792
            );
            CloudHelper var22 = SharedConfig.m$g(var15.name());
            if (var22 != null) {
               this.k(var1, var22, var15.name(), var5 + 63.0F + var21 + 8.0F, var12 + 23.0F, var2 && var1.m$5());
            }

            String var23 = var15.enabled() + " of " + var15.total() + " modules on";
            float var24 = var4.m$15(InterRegular.REGULAR, var23, var5 + 63.0F, var12 + 41.0F, 11.2F, -9344641);
            var4.m$5(var5 + 63.0F + var24 + 7.0F, var12 + 41.0F, 1.5F, -11646887);
            var4.m$15(
               InterRegular.REGULAR,
               var16 ? "Active now" : k(var15.modified()),
               var5 + 63.0F + var24 + 14.0F,
               var12 + 41.0F,
               11.2F,
               -9344641
            );
            float var25 = var5 + var7 - 14.0F - 30.0F;
            boolean var26 = var2 && var1.m$6(var25, var12 + 16.0F, 30.0F, 30.0F);
            float var27 = this.m.computeIfAbsent(var15.name(), var0 -> new ComponentsHelper2()).m$0(var26, var4.dt);
            var4.m$p(var25, var12 + 16.0F, 30.0F, 30.0F, 9.0F, RenderHelper.m$e(-1, 0.06F * var27));
            var4.icon(
               57526,
               var25 + 15.0F,
               var12 + 31.0F,
               15.0F,
               RenderHelper.m$6(-9344641, -790792, Math.max(var27, var19 * 0.5F))
            );
            if (var16) {
               ComponentsHelper7.m$0(
                  var4,
                  "ACTIVE",
                  var25 - 8.0F - (var4.width(InterRegular.BOLD, "ACTIVE", 9.5F) + 12.0F),
                  var12 + 31.0F,
                  UiHelper2.m$0()
               );
            } else {
               float var28 = ComponentsHelper7.m$2(var4, 57522, "Load", 26.0F);
               float var29 = var25 - 8.0F - var28;
               boolean var30 = var2 && var1.m$6(var29, var12 + 18.0F, var28, 26.0F);
               float var31 = this.E.computeIfAbsent(var15.name(), var0 -> new ComponentsHelper2()).m$0(var30, var4.dt);
               ComponentsHelper7.m$1(var1, var29, var12 + 18.0F, var28, 26.0F, 8.0F, 57522, "Load", 0, var31, 0.0F);
               if (var30) {
                  var1.m$2(StandardCursors.POINTING_HAND);
               }
            }

            if (var26) {
               var1.m$2(StandardCursors.POINTING_HAND);
            }

            var4.m$k();
            if (var20) {
               var4.m$9();
            }

            var4.m$j();
            var12 += 68.0F;
            var14++;
            if (true) {
               continue;
            }
         }

         if (!this.t.isEmpty()) {
            boolean var32 = var2 && var1.m$6(var5, var12, var7, 46.0F) && var1.m$5();
            float var34 = this.f.m$0(var32, var4.dt);
            var4.m$p(var5, var12, var7, 46.0F, 13.0F, RenderHelper.m$e(-1, 0.015F + 0.025F * var34));
            var4.m$12(
               var5, var12, var7, 46.0F, 13.0F, 1.0F, RenderHelper.m$6(234881023, UiHelper2.accent(0.35F), var34)
            );
            String var36 = "Create a config for another server or playstyle";
            float var39 = var4.width(InterRegular.MEDIUM, var36, 12.0F) + 22.0F;
            var4.icon(
               57661,
               var5 + var7 / 2.0F - var39 / 2.0F + 7.0F,
               var12 + 23.0F,
               14.0F,
               RenderHelper.m$6(-9344641, UiHelper2.m$0(), var34)
            );
            var4.m$15(
               InterRegular.MEDIUM,
               var36,
               var5 + var7 / 2.0F - var39 / 2.0F + 22.0F,
               var12 + 23.0F,
               12.0F,
               RenderHelper.m$6(-9344641, -790792, var34)
            );
            if (var32) {
               var1.m$2(StandardCursors.POINTING_HAND);
            }

            this.x = var12;
         }

         var1.m$7();
         break;
      }

      You.m$2(
         var4, var5 - 4.0F, var6 - 2.0F, var7 + 8.0F, this.A + 4.0F, var11 > 1.0F, var9 - 6.0F - var11 > this.A + 2.0F
      );
      float var33 = this.l.m$0(Pink.m$0().autoSave, var4.dt);
      boolean var35 = var2 && var1.m$6(var5, this.w - 12.0F, 170.0F, 24.0F);
      ComponentsHelper7.m$8(var4, var5, this.w - 8.5F, var33, var33, var35 ? 1.0F : 0.0F, 0.0F);
      var4.m$15(InterRegular.REGULAR, "Auto-save changes", var5 + 40.0F, this.w, 11.5F, -5791816);
      if (var35) {
         var1.m$2(StandardCursors.POINTING_HAND);
         this.screen
            .tooltip()
            .m$1(
               this.l,
               "Auto-save",
               "Writes your changes into the active config every 30 seconds and when you close the menu"
            );
      }

      String var37 = "Configs include modules, settings, keybinds and HUD layout";
      float var40 = var4.width(InterRegular.REGULAR, var37, 11.5F);
      var4.icon(57593, var5 + var7 - var40 - 12.0F, this.w, 12.0F, -11646887);
      var4.m$15(InterRegular.REGULAR, var37, var5 + var7 - var40, this.w, 11.5F, -9344641);
   }

   private void k(ComponentsHelper4 var1, CloudHelper var2, String var3, float var4, float var5, boolean var6) {
      RenderHelper2 var7 = var1.ui;
      float var8 = 20.0F + var7.width(InterRegular.SEMIBOLD, "Public", 10.0F) + 6.0F;
      boolean var9 = var6 && var1.m$6(var4, var5 - 9.0F, var8, 18.0F);
      float var10 = this.r.computeIfAbsent(var3, var0 -> new ComponentsHelper2()).m$0(var9, var7.dt);
      var7.m$p(var4, var5 - 9.0F, var8, 18.0F, 6.0F, RenderHelper.m$e(-1, 0.06F + 0.03F * var10));
      var7.icon(57576, var4 + 5.0F + 5.5F, var5, 10.5F, -9344641);
      var7.m$15(InterRegular.SEMIBOLD, "Public", var4 + 20.0F, var5, 10.0F, -5791816);
      if (var9) {
         this.screen
            .tooltip()
            .m$1(
               this.r.get(var3),
               "On the Community",
               You.m$1(var2.likes)
                  + (var2.likes == 1 ? " heart · " : " hearts · ")
                  + You.uses(var2.uses)
                  + (var2.uses == 1 ? " use" : " uses")
            );
      }
   }

   @Override
   public boolean m$e(ComponentsHelper4 var1, int var2) {
      if (F != 0 || !this.b.m$0(var1) && !this.K.m$0(var1) && !this.n.m$0(var1) && !this.D.m$0(var1)) {
         if (F != 0 && this.a.m$0(var1)) {
            return true;
         } else {
            int var4 = this.u.click(var1);
            if (var4 >= 0) {
               this.u.selected = F;
               this.m$11(var4);
               return true;
            } else if (var4 == -2) {
               return true;
            } else if (F != 0) {
               return this.B.m$3(var1, var2);
            } else if (var1.m$6(this.X, this.w - 12.0F, 170.0F, 24.0F)) {
               Pink.m$0().autoSave = !Pink.m$0().autoSave;
               UiHelper.m$0(Pink.m$0().autoSave ? UiHelper.EnumLA.TOGGLE_ON : UiHelper.EnumLA.TOGGLE_OFF, 1.12F, 0.8F);
               return true;
            } else if (!var1.m$6(this.X, this.O, this.s, this.A)) {
               return false;
            } else if (!this.t.isEmpty() && var1.m$6(this.X, this.x, this.s, 46.0F)) {
               this.D.fire();
               return true;
            } else {
               float var5 = this.O - this.y.value;
               String var6 = Pink.m$0().activeConfig;

               for (Imported.NameData var8 : this.t) {
                  if (var1.m$6(this.X, var5, this.s, 62.0F)) {
                     float var9 = this.X + this.s - 14.0F - 30.0F;
                     if (!var1.m$6(var9, var5 + 16.0F, 30.0F, 30.0F) && var2 != 1) {
                        if (!var8.name().equals(var6)) {
                           float var10 = ComponentsHelper7.m$2(var1.ui, 57522, "Load", 26.0F);
                           if (var1.m$6(var9 - 8.0F - var10, var5 + 18.0F, var10, 26.0F)) {
                              this.X(var8.name());
                              return true;
                           }
                        }

                        return true;
                     }

                     this.k(
                        var8,
                        var2 == 1 ? var1.mouseX + 200.0F : var9 + 30.0F,
                        var2 == 1 ? var1.mouseY + 4.0F : var5 + 50.0F
                     );
                     return true;
                  }

                  var5 += 68.0F;
               }

               return false;
            }
         }
      } else {
         return true;
      }
   }

   private void X(String var1) {
      if (Pink.m$0().autoSave) {
         Imported.m$l(Pink.m$0().activeConfig);
      }

      if (Imported.m$b(var1)) {
         this.t = Imported.list();
         UiHelper.m$0(UiHelper.EnumLA.SUCCESS);
         ComponentsHelper5.m$1(
            ComponentsHelper5.EnumLB.GOOD, 57894, "Loaded \"" + var1 + "\"", "Modules, keybinds and HUD applied"
         );
         if (true) {
            return;
         }
      }

      this.t = Imported.list();
      UiHelper.m$0(UiHelper.EnumLA.ERROR);
      ComponentsHelper5.m$1(
         ComponentsHelper5.EnumLB.BAD,
         57747,
         "Could not load \"" + var1 + "\"",
         "The file is damaged; a backup was kept in the configs folder"
      );
   }

   private void k(Imported.NameData var1, float var2, float var3) {
      boolean var5 = var1.name().equals(Pink.m$0().activeConfig);
      CloudHelper var6 = SharedConfig.m$g(var1.name());
      ArrayList var7 = new ArrayList();
      if (!var5) {
         var7.add(new ComponentsHelper9.IconData(57522, "Load", "Enter", false, () -> this.X(var1.name())));
      }

      var7.add(
         new ComponentsHelper9.IconData(
            57677,
            "Save current setup",
            null,
            false,
            () -> {
               Imported.m$l(var1.name());
               this.t = Imported.list();
               ComponentsHelper5.m$1(
                  ComponentsHelper5.EnumLB.GOOD,
                  57677,
                  "Saved \"" + var1.name() + "\"",
                  "Your current modules were written"
               );
            }
         )
      );
      var7.add(
         new ComponentsHelper9.IconData(
            57849,
            "Rename",
            null,
            false,
            () -> this.screen
               .openModal(
                  ComponentsHelper6.m$1(
                     "Rename config",
                     "Choose a new name for this config.",
                     "Rename",
                     57849,
                     var1.name(),
                     var2x -> {
                        String var4 = Imported.m$1(var2x);
                        if (!var2x.isBlank() && !var2x.equals(var1.name()) && Imported.m$k(var1.name(), var4)) {
                           SharedConfig.m$i(var1.name(), var4);
                           this.t = Imported.list();
                           if (true) {
                              return;
                           }
                        }

                        if (!var2x.equals(var1.name())) {
                           ComponentsHelper5.m$1(
                              ComponentsHelper5.EnumLB.BAD,
                              57747,
                              "Could not rename",
                              "A config with that name already exists"
                           );
                        }
                     }
                  )
               )
         )
      );
      var7.add(new ComponentsHelper9.IconData(57502, "Duplicate", null, false, () -> {
         String var2x = Imported.m$4(var1.name());
         this.t = Imported.list();
         if (var2x != null) {
            ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.GOOD, 57502, "Duplicated", var2x);
         }
      }));
      var7.add(
         new ComponentsHelper9.IconData(
            57583, "Share by code", SharedConfig.code(var1.name()), false, () -> this.b(var1.name())
         )
      );
      var7.add(
         new ComponentsHelper9.IconData(
            57686,
            "Copy to clipboard",
            null,
            false,
            () -> {
               String var1x = Imported.m$6(var1.name());
               if (var1x != null) {
                  MinecraftClient.getInstance().keyboard.setClipboard(var1x);
                  ComponentsHelper5.m$1(
                     ComponentsHelper5.EnumLB.GOOD,
                     57477,
                     "Copied to clipboard",
                     "Share \"" + var1.name() + "\" with a friend"
                  );
               }
            }
         )
      );
      if (var6 == null) {
         var7.add(new ComponentsHelper9.IconData(57758, "Publish to Community", null, false, () -> this.k(var1.name())));
      } else {
         var7.add(new ComponentsHelper9.IconData(57576, "Edit public listing", null, false, () -> this.k(var1.name())));
         var7.add(
            new ComponentsHelper9.IconData(
               57531, "Unpublish", null, false, () -> SearchFavorites.m$f(this.screen, var1.name())
            )
         );
      }

      var7.add(ComponentsHelper9.IconData.SEPARATOR);
      var7.add(
         new ComponentsHelper9.IconData(
            57742,
            "Delete",
            null,
            true,
            () -> {
               if (var5) {
                  UiHelper.m$0(UiHelper.EnumLA.ERROR);
                  ComponentsHelper5.m$1(
                     ComponentsHelper5.EnumLB.BAD,
                     57747,
                     "Config in use",
                     "Load another config before deleting this one"
                  );
               } else {
                  this.screen
                     .openModal(
                        ComponentsHelper6.confirm(
                           "Delete \"" + var1.name() + "\"?",
                           "It moves to the .bin folder inside your configs folder, so you can still get it back."
                              + (var6 != null ? " It also leaves the Community." : ""),
                           "Delete",
                           57742,
                           () -> {
                              Imported.delete(var1.name());
                              SharedConfig.deleted(var1.name());
                              this.t = Imported.list();
                           }
                        )
                     );
               }
            }
         )
      );
      this.screen.openMenu(new ComponentsHelper9(var2, var3, true, var7));
   }

   @Override
   public void m$g(ComponentsHelper4 var1, int var2) {
      this.b.m$1(var1);
      this.K.m$1(var1);
      this.n.m$1(var1);
      this.D.m$1(var1);
      this.a.m$1(var1);
      this.B.m$5();
   }

   @Override
   public void m$f(ComponentsHelper4 var1) {
      if (F != 0) {
         this.B.m$4(var1);
      }
   }

   @Override
   public boolean m$h(ComponentsHelper4 var1, double var2) {
      if (F != 0) {
         return this.B.m$6(var1, var2);
      } else if (var1.m$6(this.X, this.O, this.s, this.A)) {
         float var4 = this.t.size() * 68.0F + 52.0F;
         float var5 = Math.max(0.0F, var4 - this.A);
         this.y.m$0(Math.max(0.0F, Math.min(var5, this.y.target - (float)var2 * 50.0F)));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean m$d(ComponentsHelper4 var1, int var2, int var3) {
      return F != 0 && this.B.m$2(var2, var3);
   }

   @Override
   public boolean m$3(ComponentsHelper4 var1, int var2) {
      return F != 0 && this.B.m$0(var2);
   }

   @Override
   public boolean m$8() {
      return F != 0 && this.B.m$1();
   }
}
