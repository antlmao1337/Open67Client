package com.sixtyseven.loader.runtime;

import com.google.gson.JsonObject;
import com.sixtyseven.accounts.AccountsHelper;
import com.sixtyseven.config.Config;
import com.sixtyseven.config.ConfigHelper;
import com.sixtyseven.config.Pink;
import com.sixtyseven.config.World;
import com.sixtyseven.emotes.EmoteWheelScreen;
import com.sixtyseven.emotes.EmotesHelper3;
import com.sixtyseven.emotes.EmotesHelper5;
import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.Fps;
import com.sixtyseven.hud.Split;
import com.sixtyseven.legacy.LegacyHelper;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.SessionClient;
import com.sixtyseven.loader.contracts.ClockContract;
import com.sixtyseven.loader.contracts.CustomFovContract;
import com.sixtyseven.loader.contracts.DirectionContract;
import com.sixtyseven.loader.contracts.KeystrokesContract;
import com.sixtyseven.loader.contracts.ZoomContract;
import com.sixtyseven.module.CustomFov;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.impl.FreelookModule;
import com.sixtyseven.module.setting.SettingHelper9;
import com.sixtyseven.radio.RadioListenerFailed;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.render.shader.glint.GlintHelper2;
import com.sixtyseven.skins.SkinsHelper2;
import com.sixtyseven.skins.SkinsHelper5;
import com.sixtyseven.social.Singleplayer;
import com.sixtyseven.social.SocialHelper;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.pickers.Choose;
import com.sixtyseven.ui.settings.NoWidgetFor;
import com.sixtyseven.ui.settings.PickAnotherStation;
import com.sixtyseven.web.CookieFlushFailed;
import java.io.IOException;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.fabricmc.fabric.api.event.client.player.ClientPlayerBlockBreakEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.option.KeyBinding.Category;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.slf4j.LoggerFactory;

public final class SixtySevenClientMod implements ClientModInitializer {
   private static final EnumMap<ModuleKey, JumpHeightFeature2> O = new EnumMap<>(ModuleKey.class);
   private static List<Keybind> n = List.of();
   private static boolean b;
   private static final EnumMap<ModuleKey, Boolean> u = new EnumMap<>(ModuleKey.class);
   private static long K;
   private static final EnumMap<ModuleKey, SixtySevenClientMod.NestedLA> k = new EnumMap<>(ModuleKey.class);
   private static final ExecutorService o = Executors.newFixedThreadPool(
      3, Thread.ofPlatform().daemon().name("67client-access-", 0L).factory()
   );
   private static int q;
   private static KeyBinding B;
   private static KeyBinding A;
   private static InvalidConfigNameFeature s;
   private static boolean F;
   private static boolean m;
   private static boolean x;
   private static boolean r;
   private static volatile boolean L;
   private static long t;
   private static boolean w = true;
   private static boolean I = true;
   private static boolean l = true;
   private static boolean X;
   private static double D = 4.0;
   private static final ModuleKey[] E = Arrays.stream(ModuleKey.values())
      .filter(ModuleKey::isReadout)
      .toArray(ModuleKey[]::new);
   private static ClockContract.FpsData h;
   private static ClientWorld a;

   @Override
   public void onInitializeClient() {
      if (!k_bool()) {
         throw new IllegalStateException("67client startup permission expired or missing");
      } else {
         AccountsHelper.m$4();
         ClientSendMessageEvents.ALLOW_COMMAND
            .register(
               var0 -> (FakePayFeature.instance == null || !FakePayFeature.instance.m$6p(var0))
                  && (FakeStatsFeature.instance == null || !FakeStatsFeature.instance.m$6q(var0))
            );

         try {
            s = new InvalidConfigNameFeature(FabricLoader.getInstance().getConfigDir().resolve("67client"));
         } catch (IOException var9) {
            LoggerFactory.getLogger("67client-loader").warn("Could not read module preferences", (Throwable)var9);
         }

         Pink.m$2(SixtySevenClientMod::savePreferences, SixtySevenClientMod::settingsChanged);
         Config.m$c(SixtySevenClientMod::menuModules);
         RuntimeHelper7.m$1();
         RuntimeHelper3.m$8();
         NoWidgetFor.m$n((var0, var1) -> {
            if (var0 instanceof LegacyHelper var2x && var2x.m$i() != null) {
               return new Choose(var2x, var2x.m$i(), var1);
            } else {
               return var0 instanceof SettingHelper9 var3x ? new PickAnotherStation(var3x, var1) : null;
            }
         });
         EmotesHelper5.m$4(() -> {
            FreelookModule var0 = FreelookModule.m$25();
            Perspective var1 = var0 == null ? null : var0.m$6d();
            return var1 == null ? MinecraftClient.getInstance().options.getPerspective() : var1;
         }, var0 -> ConfigHelper.m$8().m$e(var0.name()));
         InterRegular.m$1();
         ChatFeature.applyAppearance();
         EmotesHelper3.m$1();
         SkinsHelper5.m$2();
         SkinsHelper2.m$5();
         ModuleKey[] var2 = ModuleKey.values();
         int var3 = var2.length;
         int var4 = 0;

         while (true) {
            if (var4 < var3) {
               ModuleKey var5 = var2[var4];
               SixtySevenClientMod.NestedLA var6 = new SixtySevenClientMod.NestedLA();
               if (false) {
                  break;
               }

               var6.wanted = s != null && s.enabled(var5);
               k.put(var5, var6);
               var4++;
               if (true) {
                  continue;
               }
            }

            var2 = ModuleKey.values();
            var3 = var2.length;
            break;
         }

         var4 = 0;

         while (var4 < var3) {
            ModuleKey var14 = var2[var4];
            JsonObject var16 = s == null ? new JsonObject() : s.m$2(var14);
            JumpHeightFeature2 var7 = new JumpHeightFeature2(var14, var16);
            var7.module.m$k(() -> k.get(var14).wanted);
            O.put(var14, var7);
            var4++;
            if (false) {
               break;
            }
         }

         n = O.values().stream().map(var0 -> var0.module).toList();
         if (s != null) {
            s.m$7();
         }

         if (s == null) {
            Fps.m$c();
         } else {
            s.m$8();
         }

         Category var10 = Category.create(Identifier.of("sixtyseven_loader", "controls"));
         B = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.sixtyseven_loader.menu", Type.KEYSYM, 344, var10));
         if (s != null && s.hasMenuKey) {
            try {
               B.setBoundKey(InputUtil.fromTranslationKey(Pink.m$0().menuKey));
               KeyBinding.updateKeysByCode();
            } catch (IllegalArgumentException var8) {
            }
         }

         A = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.sixtyseven_loader.zoom", Type.KEYSYM, 67, var10));
         b();
         if (s != null && s.m$2(ModuleKey.ZOOM).has("key")) {
            X();
         }

         CookieFlushFailed.m$1(
            (var0, var1) -> {
               MinecraftClient var2x = MinecraftClient.getInstance();
               var2x.getToastManager()
                  .add(
                     SystemToast.create(
                        var2x,
                        net.minecraft.client.toast.SystemToast.Type.PERIODIC_NOTIFICATION,
                        Text.literal(var0),
                        Text.literal(var1)
                     )
                  );
            }
         );
         ScreenEvents.AFTER_INIT
            .register(
               (var0, var1, var2x, var3x) -> {
                  if (var1 instanceof ChatScreen) {
                     Split var5x = Fps.m$3();
                     var5x.open(false);
                     ScreenEvents.afterRender(var1)
                        .register((var1x, var2xx, var3xx, var4x, var5xx) -> var5x.render(var2xx, true));
                     ScreenMouseEvents.allowMouseClick(var1)
                        .register((var1x, var2xx) -> !var5x.m$7(var2xx.x(), var2xx.y(), var2xx.button()));
                     ScreenMouseEvents.allowMouseDrag(var1)
                        .register((var1x, var2xx, var3xx, var5xx) -> !var5x.m$8(var2xx.x(), var2xx.y()));
                     ScreenMouseEvents.allowMouseRelease(var1)
                        .register((var1x, var2xx) -> !var5x.m$a(var2xx.x(), var2xx.y(), var2xx.button()));
                     ScreenMouseEvents.allowMouseScroll(var1)
                        .register((var1x, var2xx, var4x, var6x, var8x) -> !var5x.m$b(var2xx, var4x, var8x));
                     ScreenKeyboardEvents.allowKeyPress(var1)
                        .register(
                           (var1x, var2xx) -> !var5x.m$c()
                              || !var5x.m$2(var2xx.key(), ComponentsHelper4.m$4(var2xx.modifiers()))
                        );
                     ScreenEvents.remove(var1).register(var1x -> {
                        var5x.close();
                        flushSettings();
                     });
                     if (true) {
                        return;
                     }
                  }

                  if (var1 instanceof TitleScreen) {
                     ScreenKeyboardEvents.afterKeyPress(var1).register((var2xx, var3xx) -> {
                        if (B.matchesKey(var3xx)) {
                           var0.setScreen(new ChatFeature(var1));
                        }
                     });
                  }
               }
            );
         ClientTickEvents.START_CLIENT_TICK.register(var0 -> {
            if (AnchorMacroFeature.instance != null) {
               AnchorMacroFeature.instance.m$5g();
            }

            if (DoubleAnchorFeature.instance != null) {
               DoubleAnchorFeature.instance.m$5g();
            }
         });
         ClientTickEvents.END_CLIENT_TICK.register(SixtySevenClientMod::k);
         ClientPlayConnectionEvents.JOIN.register((var0, var1, var2x) -> World.m$1());
         ClientReceiveMessageEvents.GAME.register(SixtySevenClientMod::serverNotice);
         ClientPlayConnectionEvents.DISCONNECT.register((var0, var1) -> {
            AntiCheatIsOnFeature.m$1();
            World.m$0();
         });
         SocialHelper.m$0();
         ClientPlayerBlockBreakEvents.AFTER.register((var0, var1, var2x, var3x) -> ConfigHelper.m$8().m$b());
         t = System.nanoTime() + TimeUnit.SECONDS.toNanos(60L);
         k(MinecraftClient.getInstance(), ModuleKey.FREECAM, System.nanoTime());

         for (ModuleKey var17 : ModuleKey.values()) {
            if (k.get(var17).wanted || k(var17)) {
               k(MinecraftClient.getInstance(), var17, System.nanoTime());
            }
         }

         ClientLifecycleEvents.CLIENT_STOPPING.register(var0 -> {
            L = true;
            flushSettings();
            Config.m$n();
            Config.m$m();
            RuntimeHelper4.close();
            k();
            EmotesHelper5.stop();
            RadioListenerFailed.m$7();
            o.shutdownNow();
         });
      }
   }

   private static void b() {
      if (s != null) {
         JsonObject var0 = s.settings(ModuleKey.ZOOM);
         w = InvalidConfigNameFeature.m$4(var0, "Hold", true);
         I = InvalidConfigNameFeature.m$4(var0, "Smooth zoom", true);
         l = InvalidConfigNameFeature.m$4(var0, "Scroll to adjust", true);
         X = InvalidConfigNameFeature.m$4(var0, "Cinematic camera", false);
         D = InvalidConfigNameFeature.m$6(var0, "Zoom factor", 4.0, 1.5, 10.0);
      }
   }

   private static void X() {
      A.setBoundKey(O.get(ModuleKey.ZOOM).module.keybind.get());
      KeyBinding.updateKeysByCode();
   }

   static List<Keybind> menuModules() {
      return n;
   }

   static JumpHeightFeature2 control(ModuleKey var0) {
      return O.get(var0);
   }

   static KeyBinding menuKey() {
      return B;
   }

   public static boolean active(ModuleKey var0) {
      return effect(var0) != null;
   }

   static void settingsChanged() {
      b = true;
      K = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(180L);
   }

   static void flushSettings() {
      if (s != null) {
         try {
            if (!u.isEmpty()) {
               s.m$e(u);
               u.clear();
            }

            if (!b) {
               return;
            }

            Iterator var1 = O.values().iterator();

            while (true) {
               if (!var1.hasNext()) {
                  s.m$f();
                  b();
                  savePreferences();
                  b = false;
                  break;
               }

               JumpHeightFeature2 var2 = (JumpHeightFeature2)var1.next();
               JsonObject var3 = var2.m$1();
               if (false) {
                  break;
               }

               if (!var3.equals(var2.saved)) {
                  boolean var4 = var2.id == ModuleKey.ZOOM && !var3.get("key").equals(var2.saved.get("key"));
                  s.m$d(var2, var3);
                  if (var4) {
                     X();
                  }
               }
            }
         } catch (IOException var5) {
            K = System.nanoTime() + TimeUnit.SECONDS.toNanos(3L);
            LoggerFactory.getLogger("67client-loader").warn("Could not save visual module settings", (Throwable)var5);
         }
      }
   }

   public static void boundKey(Key var0) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.currentScreen == null && !InputUtil.UNKNOWN_KEY.equals(var0)) {
         for (JumpHeightFeature2 var4 : O.values()) {
            if (var4.id != ModuleKey.ZOOM && !var4.module.m$2w() && var0.equals(var4.module.keybind.get())) {
               toggle(var4.id);
               var4.module.m$50();
               if (true) {
                  continue;
               }
            }

            if (active(var4.id)) {
               var4.module.m$46(var0);
            }
         }
      }
   }

   static void savePreferences() {
      try {
         if (s != null) {
            s.m$a();
         }
      } catch (IOException var1) {
         LoggerFactory.getLogger("67client-loader").warn("Could not save client preferences", (Throwable)var1);
      }
   }

   static DirectionContract direction() {
      return (DirectionContract)effect(ModuleKey.DIRECTION);
   }

   static KeystrokesContract keystrokes() {
      return (KeystrokesContract)effect(ModuleKey.KEYSTROKES);
   }

   static InvalidConfigNameFeature preferences() {
      return s;
   }

   public static void saveConfig(String var0) throws IOException {
      if (s == null) {
         throw new IOException("Could not read the active config");
      } else {
         flushSettings();
         if (!b && u.isEmpty()) {
            s.m$9(var0);
         } else {
            throw new IOException("Could not save active settings");
         }
      }
   }

   public static void selectConfig(String var0) throws IOException {
      if (s == null) {
         throw new IOException("Could not read the active config");
      } else if (!var0.equals(s.m$0())) {
         flushSettings();
         if (!b && u.isEmpty()) {
            s = s.m$b(var0);
            Iterator var2 = O.values().iterator();

            while (true) {
               if (!var2.hasNext()) {
                  s.m$8();
                  b();
                  X();
                  break;
               }

               JumpHeightFeature2 var3 = (JumpHeightFeature2)var2.next();
               var3.m$0(s.m$2(var3.id));
               if (false) {
                  break;
               }

               SixtySevenClientMod.NestedLA var4 = k.get(var3.id);
               boolean var5 = s.enabled(var3.id);
               if (var5 != var4.wanted || var4.failed) {
                  k_void(var3.id);
                  var4.wanted = var5;
               }
            }
         } else {
            throw new IOException("Could not save changes to the current config");
         }
      }
   }

   public static String state(ModuleKey var0) {
      SixtySevenClientMod.NestedLA var1 = k.get(var0);
      if (var1.failed) {
         return "Unavailable · retry";
      } else if (active(var0)) {
         return "On";
      } else {
         return var1.wanted ? "Loading…" : "Off";
      }
   }

   static void toggle(ModuleKey var0) {
      SixtySevenClientMod.NestedLA var1 = k.get(var0);
      boolean var2 = !var1.wanted;
      var1.notifyWhenActive = var2 && Pink.m$0().toggleNotifications;
      setWanted(var0, var2);
      if (!var2 && Pink.m$0().toggleNotifications) {
         ComponentsHelper5.m$0(var0.label, false);
      }
   }

   static void setWanted(ModuleKey var0, boolean var1) {
      SixtySevenClientMod.NestedLA var3 = k.get(var0);
      if (var3.wanted != var1) {
         if (s != null && var0 != ModuleKey.RADIO) {
            u.put(var0, var1);
            K = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(180L);
         }

         var3.wanted = var1;
         var3.failed = false;
         if (!var1 && var3.activated) {
            b(var0);

            try {
               var3.instance = var3.instance.getClass().getConstructor().newInstance();
               return;
            } catch (ReflectiveOperationException var5) {
               k_void(var0);
               if (true) {
                  return;
               }
            }
         }

         if (var1 && var3.instance != null && System.nanoTime() - var3.deadline < 0L && k_bool()) {
            X(var0);
         } else if (var1) {
            var3.nextUpdate = 0L;
            k(MinecraftClient.getInstance(), var0, System.nanoTime());
         }
      }
   }

   private static boolean k(ModuleKey var0) {
      Keybind var1 = O.get(var0).module;
      return !var1.m$2w() && var1.keybind.m$1();
   }

   private static void X(ModuleKey var0) {
      SixtySevenClientMod.NestedLA var1 = k.get(var0);
      if (!var1.activated) {
         var1.activated = true;
         O.get(var0).module.m$3(true);
         if (var1.activated && var1.notifyWhenActive && Pink.m$0().toggleNotifications) {
            ComponentsHelper5.m$0(var0.label, true);
         }

         var1.notifyWhenActive = false;
         if (var1.activated) {
            ConfigHelper.m$8().m$g(var0.label);
         }
      }
   }

   private static void b(ModuleKey var0) {
      SixtySevenClientMod.NestedLA var1 = k.get(var0);
      if (var1.activated) {
         var1.activated = false;
         O.get(var0).module.m$3(false);
         if (var0 == ModuleKey.CUSTOM_GLINT) {
            GlintHelper2.close();
         }

         if (var0 == ModuleKey.ZOOM) {
            k(false);
         }
      }
   }

   private static void k_void(ModuleKey var0) {
      b(var0);
      k.get(var0).clear();
   }

   private static void k() {
      k.keySet().forEach(SixtySevenClientMod::k_void);
   }

   private static boolean k_bool() {
      return true;
   }

   public static void serverNotice(Text var0, boolean var1) {
      if (k_bool()) {
         AntiCheatIsOnFeature.m$0(var0, var1);
      }
   }

   private static void X(MinecraftClient var0) {
      if (!L) {
         L = true;

         try {
            k();
         } finally {
            var0.scheduleStop();
         }
      }
   }

   private static void k(MinecraftClient var0) {
      if (!k_bool()) {
         X(var0);
      } else {
         RuntimeHelper4.m$2();
         World.m$4(var0);
         Singleplayer.m$d(var0);
         Config.m$q();
         long var2 = System.nanoTime();
         if ((b || !u.isEmpty()) && var2 - K >= 0L) {
            flushSettings();
         }

         if (var2 - t >= 0L && !m) {
            m = true;
            t = var2 + TimeUnit.SECONDS.toNanos(15L);
            k(var0, "start", (var1, var2x) -> {
               m = false;
               if (k_bool() && !k(var2x)) {
                  if (var1 != null && var1.deadline() - System.nanoTime() > 0L) {
                     PreLaunchBootstrap.deadline = var1.deadline();
                     t = System.nanoTime() + TimeUnit.SECONDS.toNanos(60L);
                  }
               } else {
                  X(var0);
               }
            });
         }

         boolean var4 = EmoteWheelScreen.keyHeld(var0);
         if (var4 && !F && var0.player != null && var0.currentScreen == null) {
            var0.setScreen(new EmoteWheelScreen());
         }

         F = var4;
         EmotesHelper5.m$7();
         if (a != var0.world) {
            a = var0.world;

            for (ModuleKey var8 : E) {
               if (effect(var8) instanceof ClockContract var9) {
                  var9.resetWorld();
               }
            }
         }

         if (var0.player != null && effect(ModuleKey.SPEED) instanceof ClockContract var11) {
            var11.tickPosition(var0.player.getX(), var0.player.getZ());
         }

         while (B.wasPressed()) {
            if (var0.currentScreen == null) {
               var0.setScreen(new ChatFeature(null));
            }
         }

         while (A.wasPressed()) {
            if (effect(ModuleKey.ZOOM) instanceof ZoomContract var12 && var0.currentScreen == null) {
               var12.press(w);
            }
         }

         for (ModuleKey var18 : ModuleKey.values()) {
            k(var0, var18, var2);
            if (active(var18)) {
               Keybind var19 = O.get(var18).module;
               var19.m$4f();
               if (var19 instanceof Background var20) {
                  var20.m$6f();
               }
            }
         }
      }
   }

   private static void k(MinecraftClient var0, ModuleKey var1, long var2) {
      SixtySevenClientMod.NestedLA var4 = k.get(var1);
      if (var4.instance != null && var2 - var4.deadline >= 0L) {
         boolean var5 = var4.wanted;
         k_void(var1);
         var4.wanted = var5;
      }

      if (!var4.requesting && var2 - var4.nextUpdate >= 0L) {
         boolean var9 = !var4.wanted && !k(var1);
         if (!var9 || q < 2) {
            if (var9) {
               q++;
            }

            long var6 = var4.generation;
            boolean var8 = var4.instance == null;
            var4.requesting = true;
            k(
               var0,
               var8 ? var1.id : "renew-" + var1.id,
               (var7, var8x) -> {
                  if (var9) {
                     q--;
                  }

                  if (!k_bool() || k(var8x)) {
                     X(var0);
                  } else if (var4.generation == var6) {
                     var4.requesting = false;
                     long var10 = System.nanoTime();
                     if (var8x != null || var10 - var7.deadline() >= 0L || !var8 && var10 - var4.deadline >= 0L) {
                        if (var8 || var10 - var4.deadline >= 0L) {
                           if (var4.notifyWhenActive && Pink.m$0().toggleNotifications) {
                              ComponentsHelper5.m$1(
                                 ComponentsHelper5.EnumLB.BAD, 57476, var1.label, "Could not enable module"
                              );
                           }

                           boolean var12 = var4.wanted;
                           k_void(var1);
                           var4.failed = var12;
                           var4.nextUpdate = var10 + TimeUnit.SECONDS.toNanos(10L);
                           if (true) {
                              return;
                           }
                        }

                        var4.nextUpdate = System.nanoTime() + TimeUnit.SECONDS.toNanos(10L);
                     } else {
                        var4.deadline = var7.deadline();
                        var4.failed = false;
                        if (var8) {
                           var4.instance = var7.effect();
                           if (var4.wanted) {
                              X(var1);
                           }

                           if (var4.generation != var6) {
                              return;
                           }
                        }

                        var4.nextUpdate = var4.deadline - TimeUnit.SECONDS.toNanos(60L);
                        var4.nextUpdate = Math.max(var4.nextUpdate, System.nanoTime() + TimeUnit.SECONDS.toNanos(1L));
                     }
                  }
               }
            );
         }
      }
   }

   private static boolean k(Exception var0) {
      return var0 instanceof SessionClient.NestedLE var1
         && (var1.status == 403 || var1.status == 409 || var1.status == 401 && !var1.reason.equals("challenge_expired"));
   }

   private static void k(MinecraftClient var0, String var1, BiConsumer<SessionClient.EffectData, Exception> var2) {
      o.execute(() -> {
         try {
            SessionClient.EffectData var3 = PreLaunchBootstrap.session.m$0(var1);
            var0.execute(() -> var2.accept(var3, null));
         } catch (Exception var4) {
            LoggerFactory.getLogger("67client-loader").warn("{} failed: {}", var1, var4.toString());
            var0.execute(() -> var2.accept(null, var4));
         }
      });
   }

   static Object effect(ModuleKey var0) {
      SixtySevenClientMod.NestedLA var1 = k.get(var0);
      long var2 = System.nanoTime();
      return var1 != null && var1.activated && var2 - var1.deadline < 0L && k_bool() ? var1.instance : null;
   }

   private static boolean k(ZoomContract var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      return var0.zooming(!A.isUnbound(), w, var1.currentScreen == null && A.isPressed(), var1.player != null);
   }

   private static void k(boolean var0) {
      if (var0 != r) {
         label15: {
            GameOptions var2 = MinecraftClient.getInstance().options;
            if (var0) {
               x = var2.smoothCameraEnabled;
               var2.smoothCameraEnabled = true;
               if (true) {
                  break label15;
               }
            }

            var2.smoothCameraEnabled = x;
         }

         r = var0;
      }
   }

   public static float sprintFov(float var0) {
      if (!(effect(ModuleKey.CUSTOM_FOV) instanceof CustomFovContract var2)) {
         return var0;
      } else {
         MinecraftClient var7 = MinecraftClient.getInstance();
         CustomFov var4 = (CustomFov)O.get(ModuleKey.CUSTOM_FOV).module;
         double var5 = var4.speedFov.on() && var7.player != null ? var7.player.getVelocity().horizontalLength() : 0.0;
         return var2.multiplier(
            var0,
            var7.options.getFov().getValue(),
            var4.fov.m$p(),
            var4.smooth.on(),
            var4.noSprintZoom.on(),
            var5,
            var4.speedStrength.m$p(),
            System.nanoTime()
         );
      }
   }

   public static float fov(float var0) {
      if (!(effect(ModuleKey.ZOOM) instanceof ZoomContract var2)) {
         return var0;
      } else {
         boolean var4 = k(var2);
         k(X && var4);
         return var0 * var2.frame(var4, D, I, System.nanoTime());
      }
   }

   public static boolean scroll(double var0) {
      return effect(ModuleKey.ZOOM) instanceof ZoomContract var2 && var2.scroll(k(var2), l, var0);
   }

   public static void leftClick() {
      if (effect(ModuleKey.CPS) instanceof ClockContract var0) {
         var0.click(System.nanoTime());
      }
   }

   public static void timeUpdate() {
      if (effect(ModuleKey.TPS) instanceof ClockContract var0) {
         var0.timeUpdate(System.nanoTime());
      }
   }

   static String readoutText(ModuleKey var0, boolean var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3.player != null && effect(var0) instanceof ClockContract var4) {
         if (h == null) {
            ClientPlayerEntity var7 = var3.player;
            PlayerListEntry var6 = var3.getNetworkHandler() == null
               ? null
               : var3.getNetworkHandler().getPlayerListEntry(var7.getUuid());
            h = new ClockContract.FpsData(
               var3.getCurrentFps(),
               LocalTime.now(),
               var7.getBlockX(),
               var7.getBlockY(),
               var7.getBlockZ(),
               var7.getYaw(),
               var6 == null ? 0 : var6.getLatency(),
               System.nanoTime()
            );
         }

         SixtySevenClientMod.NestedLA var8 = k.get(var0);
         if (var8.displayedFrame != h) {
            var8.value = var4.text(h);
            var8.unit = var4.unit(h);
            var8.displayedFrame = h;
         }

         return var1 ? var8.unit : var8.value;
      } else {
         return var1 ? var0.label : "—";
      }
   }

   public static void drawHud(DrawContext var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null && !var1.options.hudHidden) {
         var0.createNewRootLayer();
         h = null;
         Fps.m$b(var0);
      }
   }

   private static final class NestedLA {
      Object instance;
      ClockContract.FpsData displayedFrame;
      String value;
      String unit;
      long generation;
      long deadline;
      long nextUpdate;
      boolean wanted;
      boolean requesting;
      boolean failed;
      boolean notifyWhenActive;
      boolean activated;

      void clear() {
         this.instance = null;
         this.displayedFrame = null;
         this.value = this.unit = null;
         this.generation++;
         this.deadline = 0L;
         this.nextUpdate = 0L;
         this.requesting = false;
         this.wanted = false;
         this.failed = false;
         this.activated = false;
         this.notifyWhenActive = false;
      }
   }
}
