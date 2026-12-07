package com.sixtyseven.loader.runtime;

import com.sixtyseven.chat.ChatHelper3;
import com.sixtyseven.cloud.SharedConfig;
import com.sixtyseven.config.Config;
import com.sixtyseven.config.ConfigHelper;
import com.sixtyseven.online.Delete;
import com.sixtyseven.online.MessageNotSent;
import com.sixtyseven.online.Put;
import com.sixtyseven.online.UserAgent;
import com.sixtyseven.social.Singleplayer;
import java.util.UUID;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.Version;
import net.minecraft.client.MinecraftClient;

final class RuntimeHelper4 {
   private static UUID l;
   private static UserAgent k;
   private static Put a;
   private static MessageNotSent b;
   private static boolean X;

   static UserAgent m$0() {
      UUID var0 = MinecraftClient.getInstance().getSession().getUuidOrNull();
      if (var0.equals(l)) {
         return k;
      } else {
         if (b != null) {
            b.m$1();
            ChatHelper3.clear();
            X = false;
         }

         if (k != null) {
            k.m$7();
         }

         l = var0;
         ConfigHelper.m$8().displayName = "";
         Version var1 = FabricLoader.getInstance()
            .getModContainer("sixtyseven_loader")
            .orElseThrow()
            .getMetadata()
            .getVersion();
         k = new UserAgent(PreLaunchBootstrap.trust.socialOrigin().toString(), var1.getFriendlyString(), var1x -> {
            if (var0.equals(l) && var0.equals(MinecraftClient.getInstance().getSession().getUuidOrNull())) {
               k(var0, var1x.name());
               if (var1x.name() != null) {
                  a.m$0();
               }
            }
         });
         SharedConfig.m$m(new Delete(k));
         a = new Put(k);
         Singleplayer.m$c(a);
         b = new MessageNotSent(k, var1x -> {
            if (k(var0, var1x)) {
               a.m$0();
            }
         }, (var1x, var2) -> k(var0, var1x));
         ChatHelper3.m$h(b);
         return k;
      }
   }

   private static boolean k(UUID var0, String var1) {
      if (var0.equals(l) && var0.equals(MinecraftClient.getInstance().getSession().getUuidOrNull())) {
         String var2 = var1 == null ? "" : var1;
         if (!var2.equals(ConfigHelper.m$8().displayName)) {
            ConfigHelper.m$8().displayName = var2;
            Config.m$n();
            ChatHelper3.m$0();
         }

         return true;
      } else {
         return false;
      }
   }

   static void m$1() {
      m$0();
      if (!X) {
         X = true;
         b.m$0();
      }
   }

   static void m$2() {
      if (l != null && !l.equals(MinecraftClient.getInstance().getSession().getUuidOrNull())) {
         m$0();
      }
   }

   static void close() {
      if (b != null) {
         b.m$1();
      }
   }
}
