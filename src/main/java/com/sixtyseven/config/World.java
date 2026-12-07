package com.sixtyseven.config;

import com.sixtyseven.hud.HudHelper;
import java.nio.file.Path;
import java.util.Base64;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.WorldSavePath;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public final class World {
   private static @Nullable String placeKey;
   private static long sessionStart = System.currentTimeMillis();
   private static boolean visitPending;
   private static boolean wasDead;
   private static boolean inSession;
   private static @Nullable Vec3d last;

   private World() {
   }

   public static void m$1() {
      if (!inSession) {
         inSession = true;
         ConfigHelper.m$8().m$k();
         sessionStart = System.currentTimeMillis();
         visitPending = true;
         placeKey = null;
      }

      last = null;
      wasDead = false;
   }

   public static void m$0() {
      inSession = false;
      placeKey = null;
      last = null;
      visitPending = false;
   }

   public static @Nullable String m$2() {
      return placeKey;
   }

   public static long m$3() {
      return sessionStart;
   }

   public static void m$4(MinecraftClient var0) {
      ClientPlayerEntity var2 = var0.player;
      if (var0.world != null && var2 != null) {
         ConfigHelper var3 = ConfigHelper.m$8();
         if (visitPending) {
            visitPending = false;
            k(var0, var3);
         }

         boolean var4 = var2.isDead();
         if (var4 && !wasDead) {
            var3.m$d();
         }

         wasDead = var4;
         if (var0.currentScreen == null) {
            var3.m$c(HudHelper.m$1());
         }

         if (var0.isPaused()) {
            last = null;
         } else {
            Vec3d var5 = var2.getEntityPos();
            Vec3d var6 = last;
            if (var6 != null && !var4) {
               double var7 = var5.x - var6.x;
               double var9 = var5.y - var6.y;
               double var11 = var5.z - var6.z;
               double var13 = Math.sqrt(var7 * var7 + var11 * var11);
               if (var13 < 10.0 && Math.abs(var9) < 10.0) {
                  double var16 = var13;
                  String var15;
                  if (var2.hasVehicle()) {
                     var15 = "ride";
                  } else {
                     label71: {
                        if (var2.isGliding() || var2.getAbilities().flying) {
                           var15 = "fly";
                           var16 = Math.sqrt(var13 * var13 + var9 * var9);
                           if (true) {
                              break label71;
                           }
                        }

                        if (var2.isTouchingWater() || var2.isSwimming()) {
                           var15 = "swim";
                        } else if (var2.isSprinting()) {
                           var15 = "sprint";
                        } else {
                           var15 = "walk";
                        }
                     }
                  }

                  if (var16 > 0.001) {
                     var3.m$1(var15, var16);
                  }
               }
            }

            last = var5;
            var3.m$0(placeKey);
         }
      }
   }

   private static void k(MinecraftClient var0, ConfigHelper var1) {
      String var3;
      String var4;
      String var5;
      String var6;
      label73: {
         var6 = null;
         ServerInfo var7 = var0.getCurrentServerEntry();
         IntegratedServer var8 = var0.getServer();
         if (var0.isInSingleplayer() || var7 == null) {
            String var9 = var8 != null ? var8.getSaveProperties().getLevelName() : "World";
            Path var10 = var8 != null ? var8.getSavePath(WorldSavePath.ROOT).normalize().getFileName() : null;
            var3 = "sp:" + (var10 != null ? var10.toString() : var9);
            String var11 = "sp:" + var9;
            if (!var3.equals(var11) && !var1.places.containsKey(var3) && var1.places.containsKey(var11)) {
               var1.places.put(var3, var1.places.remove(var11));
            }

            var4 = var9;
            var5 = "Singleplayer";
            if (true) {
               break label73;
            }
         }

         var3 = var7.address.toLowerCase(Locale.ROOT);
         var5 = var7.address;
         boolean var12 = var7.name == null
            || var7.name.isBlank()
            || var7.name.equals("Minecraft Server")
            || var7.name.equals(I18n.translate("selectServer.defaultName"));
         var4 = var12 ? var7.address : var7.name;
         byte[] var13 = var7.getFavicon();
         if (var13 != null && var13.length > 0 && var13.length < 65536) {
            var6 = Base64.getEncoder().encodeToString(var13);
         }
      }

      placeKey = var3;
      var1.m$n(var3, var4, var5, var6);
   }
}
