package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.SessionClient;
import com.sixtyseven.loader.TrustConfig;
import com.sixtyseven.loader.device.DeviceIdentityClosed;
import com.sixtyseven.loader.device.MachineGuid;
import com.sun.jna.Native;
import com.sun.jna.WString;
import com.sun.jna.platform.win32.Shell32;
import com.sun.jna.platform.win32.WinDef.HWND;
import com.sun.jna.win32.StdCallLibrary;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

public final class PreLaunchBootstrap implements PreLaunchEntrypoint {
   static SessionClient session;
   static TrustConfig trust;
   static volatile long deadline;

   @Override
   public void onPreLaunch() {
      try {
         FabricLoader var2 = FabricLoader.getInstance();
         Path var3 = var2.getModContainer("sixtyseven_loader").orElseThrow().getOrigin().getPaths().getFirst();
         if (!Files.isRegularFile(var3)) {
            throw new IllegalStateException("Install the release JAR in your Fabric profile");
         } else {
            Path var4 = var2.getConfigDir().resolve("67client/loader/device.dpapi");
            trust = TrustConfig.read();
            SessionClient var5 = new SessionClient(trust, new DeviceIdentityClosed(var4), MachineGuid.m$0(), var3);

            try {
               deadline = var5.m$0("start").deadline();
            } catch (SessionClient.NestedLE var15) {
               label59: {
                  if (var15.status == 409 && var15.reason.equals("unlinked")) {
                     String var7 = var5.m$1().toASCIIString();
                     String var8 = var5.pair();
                     long var9 = System.nanoTime() + TimeUnit.MINUTES.toNanos(10L);
                     PreLaunchBootstrap.CallbackLA var11 = Native.load("user32", PreLaunchBootstrap.CallbackLA.class);
                     Shell32.INSTANCE.ShellExecute(null, "open", var7, null, null, 1);

                     while (true) {
                        String var12 = "Open "
                           + var7
                           + "\n\nEnter device code "
                           + var8
                           + " and confirm it on the website.\nThen select OK to start Minecraft.";
                        if (var11.MessageBoxW(null, new WString(var12), new WString("Connect 67client"), 65) != 1) {
                           throw new IllegalStateException("Device pairing was cancelled");
                        }

                        try {
                           deadline = var5.m$0("start").deadline();
                           break label59;
                        } catch (SessionClient.NestedLE var14) {
                           if (var14.status != 409 || !var14.reason.equals("unlinked")) {
                              throw var14;
                           }

                           if (System.nanoTime() - var9 >= 0L) {
                              var8 = var5.pair();
                              var9 = System.nanoTime() + TimeUnit.MINUTES.toNanos(10L);
                           }
                        }
                     }
                  }

                  throw var15;
               }
            }

            session = var5;
         }
      } catch (Exception var16) {
         throw new IllegalStateException("67client admission failed. " + var16.getMessage(), var16);
      }
   }

   private interface CallbackLA extends StdCallLibrary {
      int MessageBoxW(HWND var1, WString var2, WString var3, int var4);
   }
}
