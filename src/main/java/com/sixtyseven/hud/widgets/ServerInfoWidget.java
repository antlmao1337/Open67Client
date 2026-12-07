package com.sixtyseven.hud.widgets;

import com.sixtyseven.config.ConfigHelper;
import com.sixtyseven.config.World;
import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.loader.contracts.ServerInfoContract;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.clickgui.stats.Singleplayer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;

public abstract class ServerInfoWidget extends Background {
   private final SettingHelper7 m = this.m$o("Show icon", true);
   private final SettingHelper7 E = this.m$o("Show ping", true);
   private final SettingHelper7 A = this.m$o("Show players", true);
   private final SettingHelper7 u = this.m$o("Session time", true);

   protected abstract ServerInfoContract m$1s();

   protected ServerInfoWidget() {
      super(
         "Server Info",
         57683,
         "Server name and icon, ping, players online and session time.",
         false,
         0,
         0,
         16.0F,
         364.0F
      );
   }

   @Override
   public void render(RenderHelper2 var1, boolean var2) {
      ServerInfoContract var4 = this.m$1s();
      if (var4 == null) {
         this.width = this.height = 0.0F;
      } else {
         MinecraftClient var5 = MinecraftClient.getInstance();
         boolean var6 = var5.world != null && var5.getNetworkHandler() != null;
         if (!var6 && !var2) {
            this.width = 200.0F;
            this.height = 0.0F;
         } else {
            String var7;
            ConfigHelper.NestedLA var8;
            String var9;
            String var10;
            int var11;
            int var12;
            long var13;
            label181: {
               var7 = World.m$2();
               var8 = var7 == null ? null : ConfigHelper.m$8().places.get(var7);
               var11 = 34;
               var12 = 128;
               var13 = 4320L;
               if (var6) {
                  boolean var15 = var5.isInSingleplayer() || var5.getCurrentServerEntry() == null;
                  var9 = var8 != null ? var8.name : (var15 ? "Singleplayer" : var5.getCurrentServerEntry().name);
                  var10 = var15 ? "Singleplayer" : var5.getCurrentServerEntry().address;
                  PlayerListEntry var16 = var5.player == null
                     ? null
                     : var5.getNetworkHandler().getPlayerListEntry(var5.player.getUuid());
                  var11 = var16 == null ? 0 : var16.getLatency();
                  var12 = var5.getNetworkHandler().getListedPlayerListEntries().size();
                  var13 = Math.max(0L, (System.currentTimeMillis() - World.m$3()) / 1000L);
                  if (true) {
                     break label181;
                  }
               }

               var9 = "67client Lobby";
               var10 = "play.67client.net";
            }

            boolean var28 = var6 && (var5.isInSingleplayer() || var5.getCurrentServerEntry() == null);
            float var29 = this.m.on() ? 38.0F : 0.0F;
            float var17 = 8.0F + (var29 > 0.0F ? var29 + 11.0F : 6.0F);
            float var18 = Math.max(
               var1.width(InterRegular.SEMIBOLD, var9, 13.5F), var1.width(InterRegular.REGULAR, var10, 11.5F)
            );
            var18 = Math.min(var18, 170.0F);
            boolean var19 = this.E.on() && !var28 || this.A.on() || this.u.on();
            float var20 = var19 ? 90.0F : 0.0F;
            this.width = var17 + var18 + (var19 ? 14.0F + var20 : 14.0F);
            this.height = 54.0F;
            HudHelper3.m$1(var1, this, 0.0F, 0.0F, this.width, this.height, 10.0F);
            if (var29 > 0.0F) {
               Singleplayer.m$a(var1, var7 == null ? "" : var7, var8 != null ? var8 : k(var9, var10), 8.0F, 8.0F, var29);
            }

            var1.m$15(
               InterRegular.SEMIBOLD, var1.m$7(InterRegular.SEMIBOLD, var9, 13.5F, var18), var17, 21.0F, 13.5F, -790792
            );
            var1.m$15(
               InterRegular.REGULAR, var1.m$7(InterRegular.REGULAR, var10, 11.5F, var18), var17, 36.0F, 11.5F, -6515539
            );
            if (var19) {
               float var21 = var17 + var18 + 14.0F;
               var1.m$p(var21, 10.0F, 1.0F, this.height - 20.0F, 0.0F, 318767103);
               var21 += 12.0F;
               int var22 = (this.E.on() && !var28 ? 1 : 0) + (this.A.on() ? 1 : 0) + (this.u.on() ? 1 : 0);
               float var23 = this.height / 2.0F - (var22 - 1) * 7;
               if (this.E.on() && !var28) {
                  int var24 = var4.bars(var11);
                  int var25 = var24 >= 3 ? -11870592 : (var24 == 2 ? -2055622 : -495247);
                  int var26 = 0;

                  while (var26 < 4) {
                     float var27 = 3 + var26 * 2;
                     var1.m$p(
                        var21 + var26 * 3.5F,
                        var23 + 4.5F - var27,
                        2.0F,
                        var27,
                        1.0F,
                        var26 < var24 ? var25 : 654311423
                     );
                     var26++;
                     if (false) {
                        break;
                     }
                  }

                  float var33 = var21
                     + 20.0F
                     + var1.m$15(
                        InterRegular.SEMIBOLD, String.valueOf(var11), var21 + 20.0F, var23, 11.5F, -790792, true
                     );
                  var1.m$15(InterRegular.REGULAR, "ms", var33 + 3.0F, var23, 10.0F, -6515539);
                  var23 += 14.0F;
               }

               if (this.A.on()) {
                  var1.icon(57764, var21 + 6.0F, var23, 11.0F, -6515539);
                  var1.m$15(InterRegular.SEMIBOLD, String.valueOf(var12), var21 + 20.0F, var23, 11.5F, -790792, true);
                  var23 += 14.0F;
               }

               if (this.u.on()) {
                  var1.icon(57479, var21 + 6.0F, var23, 11.0F, -6515539);
                  String var32 = var4.duration(var13);
                  var1.m$15(InterRegular.SEMIBOLD, var32, var21 + 20.0F, var23, 11.5F, -790792, true);
               }
            }
         }
      }
   }

   private static ConfigHelper.NestedLA k(String var0, String var1) {
      ConfigHelper.NestedLA var2 = new ConfigHelper.NestedLA();
      var2.name = var0;
      var2.address = var1;
      return var2;
   }
}
