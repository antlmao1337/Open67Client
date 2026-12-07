package com.sixtyseven.hud.widgets;

import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.loader.contracts.RegionMapContract;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.region.RegionHelper;
import com.sixtyseven.region.RegionHelper2;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper2;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.world.World;

public abstract class RegionMapWidget extends Background {
   private static final float s = 10.0F;
   private static final float L = 25.0F;
   private static final float t = 13.0F;
   private static final int[] u = new int[]{0, 1, 2, 4, 3, 5, 6};
   private static final int Z = 57616;
   private final SettingHelper4 I;
   private final SettingHelper8 m = this.m$3p("Zoom", "Normal", "Close", "Normal", "Far", "World");
   private final SettingHelper4 A;
   private final SettingHelper7 w;
   private final SettingHelper7 o;
   private final SettingHelper7 f;
   private final SettingHelper7 E;

   protected abstract RegionMapContract m$1s();

   protected RegionMapWidget() {
      super(
         "Region Map",
         57616,
         "DonutSMP's goliaths around you: which server you're on and where the next one starts.",
         false,
         0,
         0,
         134.0F,
         106.0F
      );
      this.I = this.number("Map size", 180.0, 144.0, 252.0, 36.0, "");
      this.A = this.number("Region colour", 70.0, 25.0, 100.0, 5.0, "%");
      this.w = this.m$o("Goliath numbers", true);
      this.o = this.m$o("Coordinates", true);
      this.f = this.m$o("Legend", true).m$r(() -> this.m.is("World"));
      this.E = this.m$o("Only on DonutSMP", false);
   }

   private static boolean k(MinecraftClient var0) {
      return var0.getCurrentServerEntry() != null
         && var0.getCurrentServerEntry().address.toLowerCase(Locale.ROOT).contains("donutsmp");
   }

   @Override
   public void render(RenderHelper2 var1, boolean var2) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      RegionMapContract var5 = this.m$1s();
      if (var5 == null) {
         this.width = this.height = 0.0F;
      } else {
         boolean var6 = var4.player != null && var4.world != null;
         if (var2 || var6 && (!this.E.on() || k(var4))) {
            float var7 = this.I.m$7();
            boolean var8 = this.m.is("World");
            boolean var9 = var8 && this.f.on();
            float var10 = var9 ? 39.0F : 0.0F;
            float var11 = this.o.on() ? 15.0F : 0.0F;
            float var12 = var11 + var10;
            this.width = var7 + 20.0F;
            this.height = 35.0F + var7 + (var12 > 0.0F ? 8.0F + var12 : 0.0F) + 10.0F;
            float var13 = var4.getRenderTickCounter().getTickProgress(true);
            boolean var14 = var6 && var4.world.getRegistryKey() == World.END;
            boolean var15 = var6 && var4.world.getRegistryKey() == World.NETHER;
            double[] var16 = var6 ? RegionHelper2.m$2(var4, var13) : new double[]{38400.0, -161200.0};
            float var17 = var6 ? var4.player.getYaw(var13) : 210.0F + var1.time * 24.0F;
            RegionHelper2.RegionData var18 = var16 == null ? null : RegionHelper2.at(var16[0], var16[1]);
            HudHelper3.m$1(var1, this, 0.0F, 0.0F, this.width, this.height, 10.0F);
            this.k(var1, var18, var14, var15);
            float var19 = 10.0F;
            float var20 = 35.0F;
            float var21 = 18.0F;
            boolean var22 = var16 != null && !var8;
            float var23 = var16 == null ? 36.0F : var5.across(this.m.get(), 36);
            double var24 = var16 == null ? var21 : (var16[0] + 225000.0) / 12500.0;
            double var26 = var16 == null ? var21 : (var16[1] + 225000.0) / 12500.0;
            double var28 = var22 ? RegionHelper.m$4(var24, var23) : var21;
            double var30 = var22 ? RegionHelper.m$4(var26, var23) : var21;
            float var32 = var7 / var23;
            float var33 = var5.arrow(var19, var7, var24, var28, var32);
            float var34 = var5.arrow(var20, var7, var26, var30, var32);
            var1.m$p(var19, var20, var7, var7, 4.0F, -788068852);
            RegionHelper.m$c(
               var1,
               new RegionHelper.CenterUData(
                  var28,
                  var30,
                  var23,
                  var18,
                  this.A.m$7() / 100.0F,
                  this.w.on(),
                  var16 == null ? -9999.0F : var33,
                  var34
               ),
               var19,
               var20,
               var7,
               4.0F
            );
            var1.m$12(var19 - 0.5F, var20 - 0.5F, var7 + 1.0F, var7 + 1.0F, 4.5F, 1.0F, UiHelper2.accent(0.5F));
            if (var16 != null) {
               RegionHelper.m$0(var1, var33, var34, Math.min(7.0F, Math.max(3.8F, var32 * 0.82F)), var17, -1, 0);
            }

            float var35 = var20 + var7 + 8.0F;
            if (this.o.on()) {
               float var36 = var35 + 6.5F;
               HudHelper3.m$6(var1, InterRegular.SEMIBOLD, "XZ", var19, var36, 11.5F);
               String var37 = var6
                  ? k(var4.player.getBlockX()) + ",  " + k(var4.player.getBlockZ())
                  : "38 400,  −161 200";
               var1.m$17(InterRegular.SEMIBOLD, var37, var19 + var7, var36, 11.5F, -790792, true);
               var35 += var11;
            }

            if (var9) {
               float var42 = var7 / 3.0F;
               int var43 = 0;

               while (var43 < u.length) {
                  RegionHelper2.EnumLC var38 = RegionHelper2.EnumLC.values()[u[var43]];
                  float var39 = var19 + var43 % 3 * var42;
                  float var40 = var35 + var43 / 3 * 13.0F + 6.5F;
                  boolean var41 = var18 != null && var18.region() == var38;
                  var1.m$p(var39, var40 - 3.0F, 6.0F, 6.0F, 1.5F, var38.color);
                  var1.m$15(
                     var41 ? InterRegular.BOLD : InterRegular.MEDIUM,
                     var38.label,
                     var39 + 10.0F,
                     var40,
                     10.0F,
                     var41 ? UiHelper2.m$0() : -6515539
                  );
                  var43++;
                  if (false) {
                     break;
                  }
               }
            }
         } else {
            this.width = 0.0F;
            this.height = 0.0F;
         }
      }
   }

   private void k(RenderHelper2 var1, RegionHelper2.RegionData var2, boolean var3, boolean var4) {
      float var5 = 18.0F;
      if (var2 == null) {
         var1.m$15(InterRegular.BOLD, var3 ? "No goliaths here" : "Outside the map", 10.0F, var5, 14.0F, -6515539);
      } else {
         var1.m$p(10.0F, var5 - 6.0F, 12.0F, 12.0F, 3.0F, var2.region().color);
         float var6 = 29.0F;
         var6 += var1.m$15(InterRegular.BOLD, var2.region().label, var6, var5, 15.0F, -790792) + 6.0F;
         var1.m$16(
            InterRegular.BOLD,
            String.valueOf(var2.number()),
            var6,
            var5,
            17.0F,
            UiHelper2.m$0(),
            UiHelper2.accent(),
            true
         );
         if (var4) {
            var1.m$17(InterRegular.MEDIUM, "Nether x8", this.width - 10.0F, var5, 10.0F, -6515539, false);
         }
      }
   }

   private static String k(int var0) {
      String var1 = String.format(Locale.ROOT, "%,d", Math.abs(var0)).replace(',', ' ');
      return var0 < 0 ? "−" + var1 : var1;
   }
}
