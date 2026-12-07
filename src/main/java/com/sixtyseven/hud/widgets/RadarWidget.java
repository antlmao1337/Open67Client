package com.sixtyseven.hud.widgets;

import com.mojang.authlib.GameProfile;
import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.loader.contracts.RadarContract;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.social.Singleplayer;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.util.UtilHelper;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

public abstract class RadarWidget extends Background {
   private static final float A = 110.0F;
   private static final String[] u = new String[]{"N", "E", "S", "W"};
   private static final float[][] t = new float[][]{{0.0F, -1.0F}, {1.0F, 0.0F}, {0.0F, 1.0F}, {-1.0F, 0.0F}};
   private final SettingHelper4 m = this.number("Radar range", 48.0, 16.0, 128.0, 4.0, " m");
   private final SettingHelper7 E = this.m$o("Radar heads", true);

   protected abstract RadarContract m$1s();

   protected RadarWidget() {
      super("Radar", 58519, "Nearby players on a circular sweep.", true, 0, 0, 16.0F, 106.0F);
   }

   @Override
   public void render(RenderHelper2 var1, boolean var2) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      this.width = 110.0F;
      this.height = 110.0F;
      boolean var5 = var4.player != null && var4.world != null;
      if (var5 || var2) {
         RadarContract var6 = this.m$1s();
         if (var6 != null) {
            float var7 = 55.0F;
            float var8 = var7;
            float var9 = var7;
            float var10 = var4.getRenderTickCounter().getTickProgress(true);
            HudHelper3.m$1(var1, this, 0.0F, 0.0F, 110.0F, 110.0F, var7);
            var1.m$t(var7, var7, var7 * 0.5F, 1.0F, UiHelper2.accent(0.22F));
            int var11 = UiHelper2.accent(0.18F);
            var1.m$p(var7 - var7, var7 - 0.5F, 110.0F, 1.0F, 0.0F, var11);
            var1.m$p(var7 - 0.5F, var7 - var7, 1.0F, 110.0F, 0.0F, var11);
            var1.m$3();
            float var12 = var5 ? var4.player.getYaw(var10) : var1.time * 12.0F;
            float var13 = (float)Math.toRadians(var12 + 90.0F);
            int var14 = 0;

            while (var14 < u.length) {
               float var15 = var8 + var6.screenX(t[var14][0], t[var14][1], var13) * (var7 - 9.0F);
               float var16 = var9 + var6.screenY(t[var14][0], t[var14][1], var13) * (var7 - 9.0F);
               var1.m$14(InterRegular.SEMIBOLD, u[var14], var15, var16, 11.5F, var14 == 0 ? UiHelper2.m$0() : -6515539);
               var14++;
               if (false) {
                  break;
               }
            }

            var1.m$y(var8 - 3.0F, var9 - 3.0F, 6.0F, 6.0F, 3.0F, 4.0F, UiHelper2.accent(0.6F));
            var1.m$5(var8, var9, 3.0F, UiHelper2.m$0());
            float var26 = this.m.m$7();
            float var27 = Math.max(10.0F, var7 * 0.17F);
            float var28 = var7 - var27 / 2.0F - 3.0F;
            Iterator var17 = (var5 ? this.k(var4, var10, var26) : k()).iterator();

            while (true) {
               if (!var17.hasNext()) {
                  var1.m$9();
                  break;
               }

               RadarWidget.DataLA var18 = (RadarWidget.DataLA)var17.next();
               float var19 = (float)Math.sqrt(var18.dx * var18.dx + var18.dz * var18.dz);
               float var20 = Math.min(1.0F, var19 / var26);
               if (false) {
                  break;
               }

               float var21 = Math.max(var19, 0.001F);
               float var22 = var8 + var6.screenX(var18.dx, var18.dz, var13) / var21 * var20 * var28;
               float var23 = var9 + var6.screenY(var18.dx, var18.dz, var13) / var21 * var20 * var28;
               if (this.E.on()) {
                  float var24 = var22 - var27 / 2.0F;
                  float var25 = var23 - var27 / 2.0F;
                  UtilHelper.m$0(var1, var18.profile, var24, var25, var27, 2.0F);
                  var1.m$12(
                     var24 - 1.0F,
                     var25 - 1.0F,
                     var27 + 2.0F,
                     var27 + 2.0F,
                     3.0F,
                     1.0F,
                     var18.friend ? Singleplayer.color() : RenderHelper.m$e(-1, 0.35F)
                  );
               } else {
                  int var29 = var18.friend ? Singleplayer.color() : -1;
                  var1.m$y(var22 - 2.5F, var23 - 2.5F, 5.0F, 5.0F, 2.5F, 3.0F, RenderHelper.m$e(var29, 0.4F));
                  var1.m$5(var22, var23, 2.5F, var29);
               }
            }
         }
      }
   }

   protected boolean m$6z(MinecraftClient var1, PlayerEntity var2) {
      return true;
   }

   private List<RadarWidget.DataLA> k(MinecraftClient var1, float var2, float var3) {
      Vec3d var5 = var1.player.getLerpedPos(var2);
      ArrayList var6 = new ArrayList();

      for (PlayerEntity var8 : var1.world.getPlayers()) {
         if (var8 != var1.player && !var8.isInvisible() && var8.isAlive() && this.m$6z(var1, var8)) {
            Vec3d var9 = var8.getLerpedPos(var2);
            float var10 = (float)(var9.x - var5.x);
            float var11 = (float)(var9.z - var5.z);
            boolean var12 = Singleplayer.m$4(var8);
            if (var12 || var10 * var10 + var11 * var11 <= var3 * var3) {
               var6.add(new RadarWidget.DataLA(var10, var11, var8.getGameProfile(), var12));
            }
         }
      }

      return var6;
   }

   private static List<RadarWidget.DataLA> k() {
      return List.of(
         new RadarWidget.DataLA(-12.0F, -26.0F, k("Dani"), true),
         new RadarWidget.DataLA(20.0F, 8.0F, k("Mika_"), false),
         new RadarWidget.DataLA(-28.0F, 18.0F, k("Sven"), false)
      );
   }

   private static GameProfile k(String var0) {
      return new GameProfile(UUID.nameUUIDFromBytes(("OfflinePlayer:" + var0).getBytes(StandardCharsets.UTF_8)), var0);
   }

   private record DataLA(float dx, float dz, GameProfile profile, boolean friend) {
   }
}
