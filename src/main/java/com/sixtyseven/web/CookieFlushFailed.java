package com.sixtyseven.web;

import com.sixtyseven.SixtysevenHelper;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import me.friwi.jcefmaven.CefAppBuilder;
import me.friwi.jcefmaven.EnumProgress;
import me.friwi.jcefmaven.UnsupportedPlatformException;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import org.cef.CefApp;
import org.cef.CefClient;
import org.cef.CefSettings;
import org.cef.CefSettings.LogSeverity;
import org.cef.network.CefCookieManager;
import org.jspecify.annotations.Nullable;

public final class CookieFlushFailed {
   private static BiConsumer<String, String> B = (var0, var1) -> {};
   private static final Path k = FabricLoader.getInstance().getGameDir().resolve("67client");
   private static final Path b = k.resolve("chromium");
   private static final Path r = k.resolve("browser");
   private static volatile CookieFlushFailed.EnumLC O = CookieFlushFailed.EnumLC.IDLE;
   private static volatile float h = -1.0F;
   private static volatile String n = "";
   private static volatile @Nullable CefApp a;
   private static volatile @Nullable CefClient l;
   private static @Nullable Windows X;
   private static boolean q;

   public static void m$1(BiConsumer<String, String> var0) {
      B = Objects.requireNonNull(var0);
   }

   static void alert(String var0, String var1) {
      B.accept(var0, var1);
   }

   private CookieFlushFailed() {
   }

   public static CookieFlushFailed.EnumLC m$2() {
      return O;
   }

   public static float progress() {
      return h;
   }

   public static String error() {
      return n;
   }

   public static synchronized void start() {
      if (O == CookieFlushFailed.EnumLC.IDLE || O == CookieFlushFailed.EnumLC.FAILED) {
         if (!q) {
            q = true;
            ClientTickEvents.END_CLIENT_TICK.register(var0x -> Windows.m$o());
            ClientLifecycleEvents.CLIENT_STOPPING.register(var0x -> k_void());
         }

         O = CookieFlushFailed.EnumLC.CHECKING;
         h = -1.0F;
         n = "";
         Thread var0 = new Thread(CookieFlushFailed::X, "67client Chromium");
         var0.setDaemon(true);
         var0.start();
      }
   }

   public static @Nullable Windows m$3(String var0, int var1, int var2, double var3) {
      CefClient var5 = l;
      if (O == CookieFlushFailed.EnumLC.READY && var5 != null) {
         if (X == null) {
            X = new Windows(var5, var0, var1, var2, var3);
         }

         return X;
      } else {
         return null;
      }
   }

   private static void X() {
      try {
         Files.createDirectories(r);
         CefAppBuilder var0 = new CefAppBuilder();
         var0.setInstallDir(b.toFile());
         var0.setProgressHandler(CookieFlushFailed::k);
         CefSettings var1 = var0.getCefSettings();
         var1.windowless_rendering_enabled = true;
         String var2 = r.toAbsolutePath().toString();
         var1.root_cache_path = var2;
         var1.cache_path = var2;
         var1.persist_session_cookies = true;
         var1.locale = k();
         var1.log_severity = LogSeverity.LOGSEVERITY_ERROR;
         var1.log_file = k.resolve("chromium.log").toAbsolutePath().toString();
         CefApp var3 = var0.build();
         CefClient var4 = var3.createClient();
         Windows.m$9(var4);
         a = var3;
         l = var4;
         O = CookieFlushFailed.EnumLC.READY;
         SixtysevenHelper.LOG.info("Chromium {} is ready for the Gamble page", CefApp.getInstance().getVersion());
      } catch (Throwable var5) {
         SixtysevenHelper.LOG.error("Couldn't start Chromium for the Gamble page", var5);
         n = k(var5);
         O = CookieFlushFailed.EnumLC.FAILED;
      }
   }

   private static void k(EnumProgress var0, float var1) {
      O = switch (var0) {
         case LOCATING -> CookieFlushFailed.EnumLC.CHECKING;
         case DOWNLOADING -> CookieFlushFailed.EnumLC.DOWNLOADING;
         case EXTRACTING, INSTALL -> CookieFlushFailed.EnumLC.UNPACKING;
         case INITIALIZING, INITIALIZED -> CookieFlushFailed.EnumLC.STARTING;
      };
      h = var0 == EnumProgress.DOWNLOADING && var1 >= 0.0F ? var1 / 100.0F : -1.0F;
   }

   private static String k() {
      try {
         String var0 = MinecraftClient.getInstance().getLanguageManager().getLanguage();
         String[] var1 = var0.split("_");
         String var2 = var1[0].toLowerCase(Locale.ROOT);
         return var1.length <= 1 || !var2.equals("en") && !var2.equals("pt") && !var2.equals("zh")
            ? var2
            : var2 + "-" + var1[1].toUpperCase(Locale.ROOT);
      } catch (RuntimeException var3) {
         return "en-US";
      }
   }

   private static String k(Throwable var0) {
      Throwable var2 = var0;

      while (
         var2.getCause() != null
            && var2.getCause() != var2
            && !(var2 instanceof UnknownHostException)
            && !(var2 instanceof ConnectException)
            && !(var2 instanceof SocketTimeoutException)
      ) {
         var2 = var2.getCause();
      }

      if (var2 instanceof UnknownHostException
         || var2 instanceof ConnectException
         || var2 instanceof SocketTimeoutException) {
         return "No connection to the download server. Check your internet and try again.";
      } else if (!(var0 instanceof UnsupportedPlatformException) && !(var2 instanceof UnsupportedPlatformException)) {
         String var3 = var2.getMessage() == null ? var2.getClass().getSimpleName() : var2.getMessage();
         return var2 instanceof IOException && var3.toLowerCase(Locale.ROOT).contains("space")
            ? "Not enough disk space: the browser needs about 600 MB."
            : var3;
      } else {
         return "Chromium isn't available for this system.";
      }
   }

   public static void m$0() {
      if (a != null) {
         try {
            CefCookieManager var0 = CefCookieManager.getGlobalManager();
            if (var0 != null) {
               var0.flushStore(() -> {});
            }
         } catch (UnsatisfiedLinkError | RuntimeException var1) {
            SixtysevenHelper.LOG.debug("Cookie flush failed", (Throwable)var1);
         }
      }
   }

   private static void k_void() {
      CefApp var0 = a;
      if (var0 != null) {
         CountDownLatch var1 = new CountDownLatch(1);

         try {
            CefCookieManager var2 = CefCookieManager.getGlobalManager();
            if (var2 != null && var2.flushStore(var1::countDown)) {
               var1.await(1L, TimeUnit.SECONDS);
            }
         } catch (UnsatisfiedLinkError | InterruptedException | RuntimeException var5) {
            SixtysevenHelper.LOG.debug("Cookie flush on exit failed", (Throwable)var5);
         }

         Windows.m$3();
         X = null;
         l = null;
         a = null;
         Thread var6 = new Thread(var0::dispose, "67client Chromium shutdown");
         var6.setDaemon(true);
         var6.start();

         try {
            var6.join(2000L);
         } catch (InterruptedException var4) {
            Thread.currentThread().interrupt();
         }
      }
   }

   public static enum EnumLC {
      IDLE,
      CHECKING,
      DOWNLOADING,
      UNPACKING,
      STARTING,
      READY,
      FAILED;
   }
}
