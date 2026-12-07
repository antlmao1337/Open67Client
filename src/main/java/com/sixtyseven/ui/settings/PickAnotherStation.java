package com.sixtyseven.ui.settings;

import com.sixtyseven.module.setting.SettingHelper9;
import com.sixtyseven.radio.RadioListenerFailed;
import com.sixtyseven.radio.RadioRecord;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.pages.Back;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsInterface2;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class PickAnotherStation extends ResetToDefault<SettingHelper9> {
   private static final float m = 28.0F;
   private static final float K = 16.0F;
   private final ComponentsHelper2 n = new ComponentsHelper2();
   private final ComponentsHelper2 F = new ComponentsHelper2(14.0F, 14.0F);
   private final Object u = new Object();
   private float A;
   private float E;
   private static float[] D = new float[4];

   public static float[] m$p() {
      return (float[])D.clone();
   }

   public PickAnotherStation(SettingHelper9 var1, ComponentsInterface2 var2) {
      super(var1, var2);
      this.F.snap(k().isEmpty() ? 0.0F : 1.0F);
   }

   private static String k() {
      RadioListenerFailed.EnumLC var0 = RadioListenerFailed.state();
      RadioRecord var1 = RadioListenerFailed.m$6();
      if (var0 == RadioListenerFailed.EnumLC.FAILED) {
         return RadioListenerFailed.m$4();
      } else if (var1 == null) {
         return "";
      } else if (var0 == RadioListenerFailed.EnumLC.CONNECTING) {
         return "Connecting…";
      } else {
         String var2 = StopRadio.song();
         return var2.isEmpty() ? var1.country() : var2;
      }
   }

   @Override
   public float height(float var1) {
      return 28.0F + 16.0F * this.F.value;
   }

   @Override
   protected void m$7(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      boolean var5 = var2 && this.m$d(var1);
      float var6 = this.y + 14.0F;
      RadioRecord var7 = this.setting.m$m();
      RadioListenerFailed.EnumLC var8 = RadioListenerFailed.state();
      boolean var9 = RadioListenerFailed.on();
      float var10 = Math.max(40.0F, this.w * 0.64F - 52.0F);
      String var11 = var4.m$7(InterRegular.MEDIUM, var7.name(), 11.4F, var10);
      this.E = 28.0F + var4.width(InterRegular.MEDIUM, var11, 11.4F) + 24.0F;
      this.A = this.x + this.w - this.E;
      this.m$g(var1, this.setting.name, var6, this.A - 6.0F, var5);
      D = new float[]{this.A, var6 - 11.0F, this.E, 22.0F};
      boolean var12 = var5 && var1.m$6(this.A, var6 - 11.0F, this.E, 22.0F);
      float var13 = this.n.m$0(var12, var4.dt);
      if (var9) {
         var4.m$p(this.A, var6 - 11.0F, this.E, 22.0F, 7.0F, UiHelper2.accent(0.13F + 0.05F * var13));
      } else {
         var4.m$p(this.A, var6 - 11.0F, this.E, 22.0F, 7.0F, RenderHelper.m$e(-1, 0.05F + 0.035F * var13));
         var4.m$12(this.A, var6 - 11.0F, this.E, 22.0F, 7.0F, 1.0F, 285212671);
      }

      float var14 = this.A + 8.0F + 7.0F;
      if (var8 == RadioListenerFailed.EnumLC.PLAYING) {
         Back.m$1(var4, var14, var6, 12.0F, UiHelper2.m$0());
      } else if (var8 == RadioListenerFailed.EnumLC.CONNECTING) {
         var4.m$1(var14, var6, 5.5F, 2.0F, var4.time * 6.0F, 4.2F, -5791816);
      } else {
         var4.icon(
            57666,
            var14,
            var6,
            12.5F,
            var8 == RadioListenerFailed.EnumLC.FAILED ? -2055622 : RenderHelper.m$6(-5791816, -790792, var13)
         );
      }

      var4.m$15(InterRegular.MEDIUM, var11, this.A + 28.0F, var6, 11.4F, -790792);
      var4.icon(57453, this.A + this.E - 12.0F, var6, 11.0F, var9 ? -5791816 : -9344641);
      if (var12) {
         var1.m$2(StandardCursors.POINTING_HAND);
         String var15 = StopRadio.song();
         this.host
            .tooltip()
            .m$1(
               this.u,
               var7.name() + " · " + var7.country(),
               var9 ? (var15.isEmpty() ? "Pick another station" : var15) : "Pick a station; it starts playing"
            );
      }

      String var19 = k();
      float var16 = this.F.m$0(!var19.isEmpty(), var4.dt);
      if (var16 > 0.01F && !var19.isEmpty()) {
         float var17 = this.y + 28.0F + 8.0F - 3.0F;
         var4.m$n(var16);
         int var18 = var8 == RadioListenerFailed.EnumLC.FAILED ? -2055622 : -9344641;
         var4.icon(var8 == RadioListenerFailed.EnumLC.FAILED ? '\ue1af' : '\ue55a', this.x + 6.0F, var17, 11.0F, var18);
         var4.m$15(
            InterRegular.REGULAR,
            var4.m$7(InterRegular.REGULAR, var19, 10.8F, this.w - 18.0F),
            this.x + 16.0F,
            var17,
            10.8F,
            var18
         );
         var4.m$k();
      }
   }

   @Override
   public boolean m$j(ComponentsHelper4 var1, int var2) {
      if (!this.m$d(var1)) {
         return false;
      } else {
         float var3 = this.y + 14.0F;
         if (var2 == 0 && var1.m$6(this.A, var3 - 11.0F, this.E, 22.0F)) {
            StopRadio.open(this.host, this.A + this.E, var3 + 11.0F + 6.0F, true);
         }

         return true;
      }
   }
}
