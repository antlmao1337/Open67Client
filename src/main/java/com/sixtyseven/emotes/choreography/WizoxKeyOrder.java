package com.sixtyseven.emotes.choreography;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;

public final class WizoxKeyOrder {
   public static final float BPM = 136.6F;
   public static final long DURATION_MILLIS = 32000L;
   private static final float b = (float) (Math.PI / 180.0);
   private static final float[][] X = new float[][]{
      {0.0F, 0.303F},
      {5.0F, 2.498F},
      {13.0F, 6.015F},
      {21.0F, 9.537F},
      {29.0F, 13.064F},
      {33.0F, 14.825F},
      {41.0F, 18.347F},
      {46.0F, 20.596F},
      {53.0F, 23.605F},
      {61.0F, 27.117F},
      {69.0F, 30.624F},
      {73.0F, 32.38F}
   };
   private static final WizoxKeyOrder.SecondsData[] k = k();

   private WizoxKeyOrder() {
   }

   private static WizoxKeyOrder.SecondsData[] k() {
      ArrayList<WizoxKeyOrder.SecondsData> var0 = new ArrayList<>();
      WizoxKeyOrder.NestedLA var1 = new WizoxKeyOrder.NestedLA();
      WizoxKeyOrder.NestedLA var2 = new WizoxKeyOrder.NestedLA()
         .m$3(-88.0F, -18.0F, 9.0F, -8.0F)
         .m$1(-12.0F, 8.0F, -35.0F, -72.0F)
         .m$7(8.0F, -12.0F, -6.0F, -5.0F, -12.0F, 5.0F)
         .m$5(-0.7F, 0.0F, 0.0F);
      WizoxKeyOrder.NestedLA var3 = new WizoxKeyOrder.NestedLA()
         .m$3(-60.0F, -52.0F, -12.0F, -78.0F)
         .m$1(-66.0F, 52.0F, 12.0F, -82.0F)
         .m$2(-28.0F, 8.0F, 48.0F, -28.0F, -8.0F, 48.0F)
         .m$7(14.0F, 0.0F, 0.0F, -10.0F, 0.0F, 0.0F);
      WizoxKeyOrder.NestedLA var4 = new WizoxKeyOrder.NestedLA()
         .m$3(-42.0F, -15.0F, 92.0F, -18.0F)
         .m$1(-48.0F, 15.0F, -92.0F, -15.0F)
         .m$2(-12.0F, 18.0F, 16.0F, -12.0F, -18.0F, 16.0F)
         .m$7(-9.0F, 0.0F, 0.0F, 7.0F, 0.0F, 0.0F);
      WizoxKeyOrder.NestedLA var5 = new WizoxKeyOrder.NestedLA()
         .m$3(-30.0F, -15.0F, 28.0F, -65.0F)
         .m$1(-30.0F, 15.0F, -28.0F, -65.0F)
         .m$2(-48.0F, 16.0F, 86.0F, -48.0F, -16.0F, 86.0F)
         .m$7(22.0F, 0.0F, 0.0F, -12.0F, 0.0F, 0.0F);
      k(var0, -1.0F, var1);
      k(var0, 0.0F, var1.m$0().m$7(4.0F, -9.0F, -5.0F, -6.0F, -28.0F, 7.0F));
      k(var0, 0.75F, var1.m$0().m$3(-22.0F, -12.0F, 25.0F, -110.0F).m$7(7.0F, 12.0F, 7.0F, -8.0F, 24.0F, -7.0F));
      k(var0, 1.75F, var2.m$0().m$3(-35.0F, -10.0F, 18.0F, -100.0F));
      k(var0, 2.0F, var2);
      k(var0, 2.6F, var2);
      k(var0, 2.8F, var1.m$0().m$3(-26.0F, 0.0F, 22.0F, -95.0F));
      k(var0, 3.0F, var2.m$0().m$7(10.0F, -19.0F, -9.0F, -8.0F, -18.0F, 8.0F));
      k(var0, 3.65F, var2.m$0().m$3(-75.0F, 24.0F, 44.0F, -15.0F));
      k(var0, 4.4F, var5.m$0().m$3(-20.0F, 0.0F, 50.0F, -105.0F).m$1(-20.0F, 0.0F, -50.0F, -105.0F));
      k(var0, 5.0F, var3);
      k(var0, 5.5F, var4.m$0().m$5(0.0F, 0.0F, 1.3F));
      k(var0, 6.0F, var4.m$0().m$7(5.0F, -18.0F, -15.0F, -8.0F, -12.0F, 10.0F).m$5(-1.5F, 0.0F, 0.0F));
      k(var0, 6.75F, var5.m$0().m$7(16.0F, 16.0F, 12.0F, -10.0F, 10.0F, -8.0F));
      k(
         var0,
         7.0F,
         var2.m$0().m$1(-95.0F, 12.0F, -38.0F, -12.0F).m$3(-20.0F, 0.0F, 38.0F, -95.0F).m$5(1.4F, 0.0F, 0.0F)
      );
      k(var0, 7.5F, var4.m$0().m$3(-120.0F, -10.0F, 45.0F, -25.0F));
      k(var0, 8.0F, var3.m$0().m$7(10.0F, -20.0F, -8.0F, -8.0F, 12.0F, 7.0F));
      k(var0, 8.75F, var3.m$0().m$7(10.0F, 20.0F, 8.0F, -8.0F, -12.0F, -7.0F));
      k(var0, 9.0F, var4.m$0().m$3(-150.0F, 0.0F, 20.0F, -12.0F).m$1(-12.0F, 0.0F, -40.0F, -90.0F));
      k(var0, 9.5F, var4.m$0().m$1(-150.0F, 0.0F, -20.0F, -12.0F).m$3(-12.0F, 0.0F, 40.0F, -90.0F));
      k(var0, 10.0F, var5.m$0().m$5(0.0F, 0.0F, 0.0F));
      k(var0, 10.5F, var4.m$0().m$5(0.0F, 0.0F, 1.8F));
      k(var0, 11.0F, var3.m$0().m$7(8.0F, -24.0F, -10.0F, -7.0F, 20.0F, 8.0F));
      k(var0, 12.5F, var3.m$0().m$7(8.0F, -24.0F, -10.0F, -7.0F, 20.0F, 8.0F));
      k(var0, 12.75F, var5);
      k(var0, 13.0F, k(false, 1.0F).m$3(-75.0F, -10.0F, 50.0F, -28.0F).m$1(24.0F, 0.0F, -18.0F, -70.0F));
      k(var0, 13.5F, k(true, 0.35F).m$5(-1.5F, 0.3F, 0.6F));
      k(var0, 14.0F, k(true, 1.0F).m$3(15.0F, 0.0F, 24.0F, -60.0F).m$1(-72.0F, 15.0F, -45.0F, -24.0F));
      k(var0, 14.75F, var5.m$0().m$5(1.2F, 0.0F, 0.0F));
      k(var0, 15.0F, k(false, 1.25F).m$3(-100.0F, -24.0F, 25.0F, -16.0F).m$5(2.1F, -0.5F, 0.5F));
      k(var0, 15.5F, k(true, 0.6F).m$1(-105.0F, 20.0F, -20.0F, -20.0F).m$5(1.0F, -0.3F, 0.4F));
      k(var0, 16.0F, k(false, 0.65F).m$3(-35.0F, 0.0F, 60.0F, -110.0F).m$5(-0.5F, 0.0F, 0.5F));
      k(var0, 17.0F, k(true, 1.3F).m$1(-35.0F, 0.0F, -60.0F, -110.0F).m$5(-2.0F, 0.0F, 0.7F));
      k(var0, 17.75F, var3.m$0().m$5(-1.2F, 0.0F, 0.0F));
      k(var0, 18.0F, k(false, 0.75F).m$3(-55.0F, -30.0F, 65.0F, -35.0F));
      k(var0, 18.5F, k(true, 0.9F).m$1(-60.0F, 30.0F, -70.0F, -30.0F));
      k(var0, 19.0F, k(false, 1.0F).m$3(-115.0F, 0.0F, 30.0F, -30.0F));
      k(var0, 19.5F, k(true, 0.55F).m$1(-100.0F, 0.0F, -35.0F, -20.0F));
      k(var0, 20.0F, k(false, 0.7F).m$3(-55.0F, -25.0F, 42.0F, -75.0F));
      k(var0, 20.5F, k(true, 0.6F).m$1(-65.0F, 20.0F, -38.0F, -70.0F));
      k(var0, 20.75F, var5);
      k(var0, 21.0F, k(false));
      k(var0, 21.6F, k(false));
      k(var0, 22.0F, var5.m$0().m$7(20.0F, -10.0F, 10.0F, -10.0F, 8.0F, -8.0F));
      k(var0, 22.5F, k(true).m$5(1.8F, 0.0F, 0.8F));
      k(var0, 23.0F, k(true).m$5(1.8F, 0.0F, 0.0F));
      k(var0, 23.75F, var3.m$0().m$7(12.0F, 20.0F, 0.0F, -8.0F, -15.0F, 0.0F));
      k(
         var0,
         24.0F,
         var4.m$0().m$3(-160.0F, -10.0F, 28.0F, -25.0F).m$1(-145.0F, 10.0F, -36.0F, -30.0F).m$5(0.0F, 0.0F, 1.5F)
      );
      k(var0, 24.5F, var5.m$0().m$3(-15.0F, -15.0F, 50.0F, -115.0F).m$1(-15.0F, 15.0F, -50.0F, -115.0F));
      k(var0, 25.0F, k(false).m$2(-58.0F, 14.0F, 75.0F, -12.0F, -15.0F, 22.0F));
      k(var0, 25.5F, k(true).m$2(-12.0F, 15.0F, 22.0F, -58.0F, -14.0F, 75.0F));
      k(var0, 26.0F, var3.m$0().m$7(18.0F, -18.0F, -12.0F, -8.0F, 8.0F, 10.0F));
      k(var0, 26.75F, var5.m$0().m$7(25.0F, 18.0F, 12.0F, -15.0F, -8.0F, -10.0F));
      k(var0, 27.0F, var4.m$0().m$3(-80.0F, 0.0F, 100.0F, -5.0F).m$1(-80.0F, 0.0F, -100.0F, -5.0F));
      k(var0, 27.5F, var2.m$0().m$5(-1.0F, 0.0F, 0.0F));
      k(var0, 28.0F, var3);
      k(var0, 28.65F, var3);
      WizoxKeyOrder.NestedLA var6 = var2.m$0()
         .m$1(-145.0F, 10.0F, -32.0F, -18.0F)
         .m$7(-8.0F, -25.0F, -16.0F, 5.0F, 20.0F, 12.0F);
      k(var0, 29.0F, var6);
      k(var0, 29.8F, var6);
      k(var0, 30.0F, var6.m$0().m$7(-3.0F, -25.0F, -12.0F, -9.0F, 20.0F, 12.0F));
      k(var0, 30.5F, var6);
      k(var0, 32.0F, var6);
      k(var0, 32.75F, var5);
      k(
         var0,
         33.0F,
         var4.m$0()
            .m$3(-20.0F, 0.0F, 55.0F, -60.0F)
            .m$1(-20.0F, 0.0F, -55.0F, -60.0F)
            .m$7(-16.0F, 0.0F, 0.0F, 8.0F, 0.0F, 0.0F)
      );
      k(
         var0,
         34.0F,
         var1.m$0()
            .m$3(-40.0F, -20.0F, 35.0F, -90.0F)
            .m$1(-40.0F, 20.0F, -35.0F, -90.0F)
            .m$7(6.0F, 0.0F, -8.0F, -18.0F, 0.0F, 8.0F)
      );
      k(var0, 35.0F, var5.m$0().m$7(28.0F, 0.0F, 0.0F, -12.0F, 0.0F, 0.0F));
      k(var0, 36.0F, var1.m$0().m$7(-8.0F, 12.0F, 10.0F, 8.0F, -10.0F, -8.0F).m$5(1.2F, 0.7F, 0.0F));
      k(
         var0,
         37.0F,
         var4.m$0()
            .m$3(-25.0F, 0.0F, 115.0F, -75.0F)
            .m$1(-10.0F, 0.0F, -70.0F, -8.0F)
            .m$7(4.0F, -10.0F, -12.0F, -5.0F, -20.0F, 8.0F)
      );
      k(
         var0,
         37.75F,
         var4.m$0()
            .m$3(-20.0F, 0.0F, 85.0F, -20.0F)
            .m$1(-20.0F, 0.0F, -85.0F, -30.0F)
            .m$7(-10.0F, 0.0F, 0.0F, 6.0F, 0.0F, 0.0F)
      );
      k(
         var0,
         38.5F,
         var4.m$0()
            .m$3(-10.0F, 0.0F, 70.0F, -8.0F)
            .m$1(-25.0F, 0.0F, -115.0F, -75.0F)
            .m$7(4.0F, 10.0F, 12.0F, -5.0F, 20.0F, -8.0F)
      );
      k(var0, 39.5F, var5.m$0().m$7(23.0F, 18.0F, 12.0F, -10.0F, -12.0F, -8.0F));
      k(var0, 40.0F, var2.m$0().m$1(-80.0F, 20.0F, -45.0F, -10.0F).m$3(-15.0F, 0.0F, 35.0F, -85.0F));
      k(var0, 40.75F, var5);
      WizoxKeyOrder.NestedLA var7 = var3.m$0()
         .m$3(-95.0F, -15.0F, 45.0F, -85.0F)
         .m$1(-15.0F, 20.0F, -65.0F, -90.0F)
         .m$7(10.0F, 22.0F, 10.0F, -8.0F, -28.0F, -8.0F);
      k(var0, 41.0F, var7);
      k(var0, 42.25F, var7);
      k(
         var0,
         42.75F,
         var7.m$0()
            .m$3(-20.0F, -20.0F, 65.0F, -90.0F)
            .m$1(-95.0F, 15.0F, -45.0F, -85.0F)
            .m$7(10.0F, -22.0F, -10.0F, -8.0F, 28.0F, 8.0F)
      );
      k(
         var0,
         43.75F,
         var7.m$0()
            .m$3(-20.0F, -20.0F, 65.0F, -90.0F)
            .m$1(-95.0F, 15.0F, -45.0F, -85.0F)
            .m$7(10.0F, -22.0F, -10.0F, -8.0F, 28.0F, 8.0F)
      );
      k(var0, 44.25F, var3.m$0().m$7(20.0F, 0.0F, 0.0F, -18.0F, 0.0F, 0.0F));
      k(var0, 45.5F, var3.m$0().m$7(20.0F, 0.0F, 0.0F, -18.0F, 0.0F, 0.0F));
      k(var0, 45.75F, var5);
      k(var0, 46.0F, k(false, 1.3F).m$3(-90.0F, -15.0F, 20.0F, -70.0F).m$1(30.0F, 0.0F, -25.0F, -30.0F));
      k(var0, 46.5F, var5.m$0().m$5(-1.0F, 0.0F, 0.5F));
      k(var0, 47.0F, k(true, 1.2F).m$3(30.0F, 0.0F, 25.0F, -30.0F).m$1(-90.0F, 15.0F, -20.0F, -70.0F));
      k(var0, 47.5F, var5.m$0().m$5(1.0F, 0.0F, 0.5F));
      k(var0, 48.0F, k(false, 1.1F).m$3(-110.0F, -15.0F, 38.0F, -30.0F));
      k(var0, 48.5F, k(true, 0.65F).m$1(-100.0F, 15.0F, -38.0F, -30.0F));
      k(var0, 49.0F, k(false, 0.75F).m$3(-60.0F, 0.0F, 65.0F, -85.0F));
      k(var0, 49.5F, k(true, 0.75F).m$1(-60.0F, 0.0F, -65.0F, -85.0F));
      k(var0, 50.0F, k(false).m$5(-2.0F, -0.5F, 0.8F));
      k(var0, 50.75F, var5.m$0().m$5(-0.8F, 0.0F, 0.0F));
      k(var0, 51.0F, k(true).m$5(2.0F, -0.5F, 0.9F));
      k(var0, 51.5F, var3.m$0().m$5(0.8F, 0.0F, 0.4F));
      k(var0, 52.0F, var2.m$0().m$2(-52.0F, 12.0F, 68.0F, -12.0F, -10.0F, 18.0F));
      k(var0, 52.75F, var5);
      k(var0, 53.0F, var3.m$0().m$7(15.0F, 24.0F, 8.0F, -10.0F, -15.0F, -6.0F));
      k(var0, 53.5F, var4.m$0().m$2(-62.0F, 28.0F, 15.0F, -14.0F, -14.0F, 24.0F).m$5(-1.7F, 0.0F, 0.5F));
      k(var0, 54.0F, var5.m$0().m$7(22.0F, -16.0F, -12.0F, -12.0F, 10.0F, 8.0F));
      k(var0, 54.5F, var2.m$0().m$1(-105.0F, 22.0F, -30.0F, -12.0F).m$3(-20.0F, -5.0F, 42.0F, -80.0F));
      k(var0, 55.0F, var4.m$0().m$2(-14.0F, 14.0F, 24.0F, -60.0F, -28.0F, 15.0F).m$5(1.7F, 0.0F, 0.5F));
      k(var0, 55.75F, var5);
      k(var0, 56.0F, var3.m$0().m$5(0.0F, 0.0F, 0.6F));
      k(var0, 56.5F, var4.m$0().m$3(-145.0F, -15.0F, 48.0F, -20.0F).m$1(-35.0F, 10.0F, -75.0F, -40.0F));
      k(var0, 57.0F, k(true).m$7(-10.0F, 22.0F, 12.0F, 6.0F, -16.0F, -8.0F));
      k(var0, 57.5F, k(false).m$7(-10.0F, -22.0F, -12.0F, 6.0F, 16.0F, 8.0F));
      k(var0, 58.0F, var2.m$0().m$5(-1.5F, 0.0F, 0.0F));
      k(var0, 59.0F, var2.m$0().m$5(-1.5F, 0.0F, 0.0F));
      k(var0, 59.5F, var3);
      k(var0, 60.0F, var4.m$0().m$5(0.0F, 0.0F, 1.7F));
      k(var0, 60.75F, var5.m$0().m$7(20.0F, -25.0F, -5.0F, -10.0F, -25.0F, 5.0F));
      k(var0, 61.0F, k(false, 0.65F).m$3(-45.0F, 0.0F, 45.0F, -95.0F).m$1(-45.0F, 0.0F, -45.0F, -95.0F).m$6(0.0F));
      k(var0, 62.0F, k(true, 0.65F).m$3(-45.0F, 0.0F, 32.0F, -105.0F).m$1(-45.0F, 0.0F, -32.0F, -105.0F).m$6(85.0F));
      k(var0, 63.0F, k(false, 0.6F).m$3(-40.0F, 0.0F, 28.0F, -110.0F).m$1(-40.0F, 0.0F, -28.0F, -110.0F).m$6(180.0F));
      k(var0, 64.0F, k(true, 0.65F).m$3(-45.0F, 0.0F, 48.0F, -70.0F).m$1(-45.0F, 0.0F, -48.0F, -70.0F).m$6(280.0F));
      k(var0, 65.0F, var4.m$0().m$5(0.0F, 0.0F, 0.5F).m$6(360.0F));
      k(var0, 65.5F, var5.m$0().m$6(360.0F));
      k(var0, 66.0F, k(false).m$6(360.0F));
      k(var0, 66.5F, k(true).m$6(360.0F));
      k(var0, 67.0F, var3.m$0().m$6(360.0F));
      k(var0, 67.75F, var3.m$0().m$6(360.0F));
      k(var0, 68.0F, var4.m$0().m$5(0.0F, 0.0F, 2.0F).m$6(360.0F));
      k(var0, 68.75F, var5.m$0().m$6(360.0F));
      k(var0, 69.0F, var3.m$0().m$6(360.0F));
      k(var0, 69.5F, var4.m$0().m$6(360.0F));
      k(var0, 70.0F, var2.m$0().m$1(-25.0F, 0.0F, -70.0F, -80.0F).m$6(360.0F));
      k(var0, 71.25F, var2.m$0().m$1(-25.0F, 0.0F, -70.0F, -80.0F).m$6(360.0F));
      k(var0, 72.2F, var1.m$0().m$6(360.0F));
      return var0.toArray(WizoxKeyOrder.SecondsData[]::new);
   }

   private static WizoxKeyOrder.NestedLA k(boolean var0, float var1) {
      float var2 = var0 ? 1.0F : -1.0F;
      return new WizoxKeyOrder.NestedLA()
         .m$2(
            var0 ? -12.0F : -58.0F * var1,
            12.0F,
            var0 ? 24.0F : 68.0F * var1,
            var0 ? -58.0F * var1 : -12.0F,
            -12.0F,
            var0 ? 68.0F * var1 : 24.0F
         )
         .m$3(var0 ? -65.0F : 18.0F, -10.0F, 28.0F, -55.0F)
         .m$1(var0 ? 18.0F : -65.0F, 10.0F, -28.0F, -55.0F)
         .m$7(9.0F, -12.0F * var2, 8.0F * var2, -6.0F, 8.0F * var2, -6.0F * var2)
         .m$5(var2 * 1.3F, 0.0F, 0.35F);
   }

   private static WizoxKeyOrder.NestedLA k(boolean var0) {
      float var1 = var0 ? 1.0F : -1.0F;
      return new WizoxKeyOrder.NestedLA()
         .m$3(var0 ? -18.0F : -148.0F, -12.0F, var0 ? 38.0F : 32.0F, var0 ? -95.0F : -12.0F)
         .m$1(var0 ? -148.0F : -18.0F, 12.0F, var0 ? -32.0F : -38.0F, var0 ? -12.0F : -95.0F)
         .m$2(-22.0F, 22.0F, 35.0F, -22.0F, -22.0F, 35.0F)
         .m$7(-6.0F, 18.0F * var1, 15.0F * var1, 4.0F, -10.0F * var1, -10.0F * var1)
         .m$5(var1 * 1.7F, 0.0F, 0.0F);
   }

   private static void k(List<WizoxKeyOrder.SecondsData> var0, float var1, WizoxKeyOrder.NestedLA var2) {
      float var3 = b(var1);
      if (!var0.isEmpty() && var3 <= ((WizoxKeyOrder.SecondsData)var0.getLast()).seconds) {
         throw new IllegalArgumentException("Wizox key order");
      } else {
         var0.add(new WizoxKeyOrder.SecondsData(var3, (float[])var2.values.clone()));
      }
   }

   private static float b(float var0) {
      int var1 = 0;

      while (var1 < X.length - 2 && var0 > X[var1 + 1][0]) {
         var1++;
      }

      float[] var2 = X[var1];
      float[] var3 = X[var1 + 1];
      return var2[1] + (var3[1] - var2[1]) * (var0 - var2[0]) / (var3[0] - var2[0]);
   }

   public static void m$0(BipedEntityModel<?> var0, float var1, float var2) {
      if (Float.isFinite(var1) && Float.isFinite(var2) && !(var2 <= 0.0F)) {
         float var4 = Math.clamp(var2, 0.0F, 1.0F);
         float var5 = Math.clamp(var1, 0.0F, 32.0F);
         int var6 = 0;
         int var7 = k.length - 1;

         while (var7 - var6 > 1) {
            int var8 = var7 + var6 >>> 1;
            if (k[var8].seconds <= var5) {
               var6 = var8;
            } else {
               var7 = var8;
            }
         }

         WizoxKeyOrder.SecondsData var20 = k[var6];
         WizoxKeyOrder.SecondsData var9 = k[var7];
         float var10 = Math.clamp((var5 - var20.seconds) / (var9.seconds - var20.seconds), 0.0F, 1.0F);
         var10 = var10 * var10 * (3.0F - 2.0F * var10);
         k(var0.rightArm, var20, var9, var10, 0, var4);
         k(var0.leftArm, var20, var9, var10, 3, var4);
         k(var0.body, var20, var9, var10, 6, var4);
         k(var0.head, var20, var9, var10, 9, var4);
         k(var0.rightLeg, var20, var9, var10, 12, var4);
         k(var0.leftLeg, var20, var9, var10, 15, var4);
         float var11 = k(var20, var9, var10, 18) * (float) (Math.PI / 180.0) * var4;
         float var12 = k(var20, var9, var10, 19) * (float) (Math.PI / 180.0) * var4;
         float var13 = k(var20, var9, var10, 20) * (float) (Math.PI / 180.0) * var4;
         float var14 = k(var20, var9, var10, 21) * (float) (Math.PI / 180.0) * var4;
         ChoreographyHelper3.m$0(var0, var11, var12, var13, var14);
         float var15 = k(var20, var9, var10, 6) * (float) (Math.PI / 180.0) * var4;
         float var16 = k(var20, var9, var10, 7) * (float) (Math.PI / 180.0) * var4;
         float var17 = k(var20, var9, var10, 8) * (float) (Math.PI / 180.0) * var4;
         k(var0.body, var15, var16, var17);
         k(var0.head, var15, var16, var17);
         k(var0.rightArm, var15, var16, var17);
         k(var0.leftArm, var15, var16, var17);
         ModelPart var10000 = var0.getRootPart();
         var10000.originX = var10000.originX + k(var20, var9, var10, 22) * var4;
         var10000 = var0.getRootPart();
         var10000.originZ = var10000.originZ + k(var20, var9, var10, 23) * var4;
         float var18 = k(var20, var9, var10, 25);
         if (var5 >= b(65.0F)) {
            var18 -= 360.0F;
         }

         var0.getRootPart().yaw += var18 * (float) (Math.PI / 180.0) * var4;
         float var19 = Math.max(k(var0.rightLeg, var13), k(var0.leftLeg, var14));
         var10000 = var0.getRootPart();
         var10000.originY = var10000.originY + (24.0F - var19 - k(var20, var9, var10, 24) * var4);
      }
   }

   private static void k(
      ModelPart var0, WizoxKeyOrder.SecondsData var1, WizoxKeyOrder.SecondsData var2, float var3, int var4, float var5
   ) {
      var0.pitch = var0.pitch + (k(var1, var2, var3, var4) * (float) (Math.PI / 180.0) - var0.pitch) * var5;
      var0.yaw = var0.yaw + (k(var1, var2, var3, var4 + 1) * (float) (Math.PI / 180.0) - var0.yaw) * var5;
      var0.roll = var0.roll + (k(var1, var2, var3, var4 + 2) * (float) (Math.PI / 180.0) - var0.roll) * var5;
   }

   private static float k(WizoxKeyOrder.SecondsData var0, WizoxKeyOrder.SecondsData var1, float var2, int var3) {
      return var0.pose[var3] + (var1.pose[var3] - var0.pose[var3]) * var2;
   }

   private static void k(ModelPart var0, float var1, float var2, float var3) {
      float var4 = var0.originX;
      float var5 = var0.originY - 12.0F;
      float var6 = var0.originZ;
      float var7 = var5 * X(var1) - var6 * k(var1);
      float var8 = var5 * k(var1) + var6 * X(var1);
      float var9 = var4 * X(var2) + var8 * k(var2);
      var0.originX = var9 * X(var3) - var7 * k(var3);
      var0.originY = 12.0F + var9 * k(var3) + var7 * X(var3);
      var0.originZ = -var4 * k(var2) + var8 * X(var2);
   }

   private static float k(ModelPart var0, float var1) {
      float var3 = -Float.MAX_VALUE;
      int var4 = 0;

      while (var4 < 8) {
         float var5 = (var4 & 1) == 0 ? -2.0F : 2.0F;
         float var6 = (var4 & 2) == 0 ? 0.0F : 6.0F;
         float var7 = (var4 & 4) == 0 ? -2.0F : 2.0F;
         float var8 = 6.0F + var6 * X(var1) - var7 * k(var1);
         float var9 = var6 * k(var1) + var7 * X(var1);
         float var10 = var8 * X(var0.pitch) - var9 * k(var0.pitch);
         float var11 = var8 * k(var0.pitch) + var9 * X(var0.pitch);
         float var12 = var5 * X(var0.yaw) + var11 * k(var0.yaw);
         var3 = Math.max(var3, var0.originY + var12 * k(var0.roll) + var10 * X(var0.roll));
         var4++;
         if (false) {
            break;
         }
      }

      return var3;
   }

   private static float k(float var0) {
      return (float)Math.sin(var0);
   }

   private static float X(float var0) {
      return (float)Math.cos(var0);
   }

   private static final class NestedLA {
      final float[] values;

      NestedLA() {
         this.values = new float[26];
         this.m$3(-12.0F, 0.0F, 12.0F, -30.0F);
         this.m$1(-12.0F, 0.0F, -12.0F, -30.0F);
         this.m$7(5.0F, 0.0F, 0.0F, -5.0F, 0.0F, 0.0F);
         this.m$2(-8.0F, 6.0F, 16.0F, -8.0F, -6.0F, 16.0F);
      }

      private NestedLA(float[] var1) {
         this.values = (float[])var1.clone();
      }

      WizoxKeyOrder.NestedLA m$0() {
         return new WizoxKeyOrder.NestedLA(this.values);
      }

      WizoxKeyOrder.NestedLA m$3(float var1, float var2, float var3, float var4) {
         this.m$4(0, var1, var2, var3);
         this.values[18] = var4;
         return this;
      }

      WizoxKeyOrder.NestedLA m$1(float var1, float var2, float var3, float var4) {
         this.m$4(3, var1, var2, var3);
         this.values[19] = var4;
         return this;
      }

      WizoxKeyOrder.NestedLA m$7(float var1, float var2, float var3, float var4, float var5, float var6) {
         this.m$4(6, var1, var2, var3);
         this.m$4(9, var4, var5, var6);
         return this;
      }

      WizoxKeyOrder.NestedLA m$2(float var1, float var2, float var3, float var4, float var5, float var6) {
         this.m$4(12, var1, -4.0F, var2);
         this.m$4(15, var4, 4.0F, var5);
         this.values[20] = var3;
         this.values[21] = var6;
         return this;
      }

      WizoxKeyOrder.NestedLA m$5(float var1, float var2, float var3) {
         this.m$4(22, var1, var2, var3);
         return this;
      }

      WizoxKeyOrder.NestedLA m$6(float var1) {
         this.values[25] = var1;
         return this;
      }

      void m$4(int var1, float var2, float var3, float var4) {
         this.values[var1] = var2;
         this.values[var1 + 1] = var3;
         this.values[var1 + 2] = var4;
      }
   }

   private record SecondsData(float seconds, float[] pose) {
   }
}
