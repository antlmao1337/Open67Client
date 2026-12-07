package com.sixtyseven.hud.widgets;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.legacy.staff.StaffNameRecord;
import com.sixtyseven.live.UserAgent;
import com.sixtyseven.module.impl.StaffLiveModule;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class StaffPanelWidget extends Background {
   private static final float t = 8.0F;
   private static final float m = 15.0F;
   private static final float E = 5.0F;
   private static final float p = 18.0F;
   private static final float o = 16.0F;
   private static final float Y = 13.0F;
   private static final float N = 15.0F;
   private static final float C = 4.2F;
   private static final float S = 14.0F;
   private static final float w = 92.0F;
   private static final float G = 128.0F;
   private static final float U = 11.0F;
   private static final float V = 6.0F;
   private static final float i = 8.0F;
   private static final float s = 12.5F;
   private static final float Q = 6.0F;
   private static final float Z = 9.0F;
   private static final float e = 10.0F;
   private static final float J = 13.5F;
   private static final float L = 10.0F;
   private static final float u = 9.25F;
   private static final float z = 12.0F;
   private static final int M = -11870592;
   private static final int v = -340971;
   private static final int W = -495247;
   private static final int R = -1756610;
   private final SettingHelper7 I;
   private final Map<String, StaffPanelWidget.NestedLA> P = new LinkedHashMap<>();
   private final AnimationHelper2 f = new AnimationHelper2(0.0F, 300.0F, 30.0F);
   private boolean A;

   protected StaffPanelWidget() {
      super(
         "Staff Panel", 57855, "Online staff from your tab list, and who of them is live.", true, 2, 0, 196.0F, 16.0F
      );
      this.I = this.m$o("Live status", true)
         .m$5("Show a LIVE tag next to staff who are streaming (channels are in Staff Live)");
   }

   public boolean m$74() {
      return this.I.on();
   }

   @Override
   public void render(RenderHelper2 var1, boolean var2) {
      var var4 = this.m$5k();
      StaffLiveModule var5 = StaffLiveModule.m$25();
      var var6 = this.k(var4, this.I.on() && var5 != null ? var5.live() : List.of());
      int var7 = Math.min(var4.size(), Math.max(1, this.m$3l()));
      var var8 = this.k(var4, var7, var6);
      boolean var9 = this.m$55();
      boolean var10 = this.m$4w();
      String var11 = String.valueOf(var4.size());
      float var12 = Math.max(92.0F, var1.width(InterRegular.BOLD, "STAFF", 10.0F) + 10.0F + k(var1, var11));
      float var13 = 0.0F;

      for (StaffPanelWidget.NestedLA var15 : var8) {
         var15.shown.m$0(var15.wanted, var1.dt);
         var15.live.m$0(var15.wanted && var6.contains(var15.entry.name()), var1.dt);
         var13 += 18.0F * var15.shown.value;
         var12 = Math.max(var12, k(var1, var15.entry, var6.contains(var15.entry.name()), var9, var10));
         if (false) {
            break;
         }
      }

      if (var4.isEmpty()) {
         var12 = Math.max(var12, 14.0F + var1.width(InterRegular.MEDIUM, "No staff online", 12.0F));
      }

      float var21 = 16.0F + var12;
      if (!this.A) {
         this.f.snap(var21);
         this.A = true;
      }

      this.f.m$0(var21);
      float var22 = this.f.m$2(var1.dt);
      boolean var16 = var4.size() > var7;
      this.width = var22;
      this.height = 28.0F + Math.max(var13, 16.0F) + (var16 ? 13.0F : 0.0F) + 8.0F;
      HudHelper3.m$1(var1, this, 0.0F, 0.0F, var22, this.height, 10.0F);
      k(var1, var22, var11, !var4.isEmpty());
      float var17 = 28.0F;
      float var18 = 1.0F - Math.min(1.0F, var13 / 18.0F);
      if (var18 > 0.01F) {
         float var19 = var17 + 8.0F;
         var1.m$n(var18);
         var1.icon(57452, 12.0F, var19, 11.0F, -11870592);
         var1.m$15(InterRegular.MEDIUM, "No staff online", 22.0F, var19, 12.0F, -6515539);
         var1.m$k();
      }

      for (StaffPanelWidget.NestedLA var20 : var8) {
         if (var20.shown.value > 0.01F) {
            k(var1, var20, var17, var22, var9, var10);
         }

         var17 += 18.0F * var20.shown.value;
      }

      if (var16) {
         var1.m$15(InterRegular.MEDIUM, "+" + (var4.size() - var7) + " more", 23.0F, var17 + 6.5F, 10.0F, -9344641);
      }
   }

   private static float k(RenderHelper2 var0, StaffNameRecord var1, boolean var2, boolean var3, boolean var4) {
      float var5 = 15.0F + Math.min(var0.width(InterRegular.SEMIBOLD, var1.name(), 13.5F), 128.0F);
      if (var3 && !var1.rankLabel().isEmpty()) {
         var5 += 6.0F + var0.width(InterRegular.MEDIUM, var1.rankLabel(), 10.0F);
      }

      if (var2) {
         var5 += 8.0F + k(var0, "LIVE");
      }

      if (var4) {
         var5 += 19.0F;
      }

      return var5;
   }

   private static void k(RenderHelper2 var0, float var1, String var2, boolean var3) {
      float var4 = 15.5F;
      var0.m$15(InterRegular.BOLD, "STAFF", 8.0F, var4, 10.0F, -790792);
      float var5 = k(var0, var2);
      float var6 = var1 - 8.0F - var5;
      float var7 = var4 - 6.25F;
      var0.m$p(var6, var7, var5, 12.5F, 6.0F, UiHelper2.accent(var3 ? 0.2F : 0.1F));
      var0.m$12(var6, var7, var5, 12.5F, 6.0F, 1.0F, UiHelper2.accent(var3 ? 0.5F : 0.22F));
      var0.m$14(InterRegular.BOLD, var2, var6 + var5 / 2.0F, var4, 9.25F, var3 ? UiHelper2.m$0() : -6515539);
   }

   private static void k(
      RenderHelper2 var0, StaffPanelWidget.NestedLA var1, float var2, float var3, boolean var4, boolean var5
   ) {
      StaffNameRecord var6 = var1.entry;
      float var7 = var1.shown.value;
      boolean var8 = var7 < 0.999F;
      var0.m$n(var7);
      var0.m$m();
      if (var8) {
         var0.m$3();
         var0.m$1a((var7 - 1.0F) * 10.0F, 0.0F);
      }

      float var9 = var2 + 9.0F;
      int var10 = var6.hasColor() ? var6.color() : UiHelper2.accent();
      k(var0, 13.5F, var9, var10, var6.vanished());
      float var11 = 23.0F;
      String var12 = var0.m$7(InterRegular.SEMIBOLD, var6.name(), 13.5F, 128.0F);
      float var13 = var0.m$15(InterRegular.SEMIBOLD, var12, var11, var9, 13.5F, var6.vanished() ? -6515539 : -790792);
      if (var4 && !var6.rankLabel().isEmpty()) {
         int var14 = var6.hasColor() ? RenderHelper.m$b(var10, 0.25F) : UiHelper2.accent();
         var0.m$15(
            InterRegular.MEDIUM,
            var6.rankLabel(),
            var11 + var13 + 6.0F,
            var9 + 0.5F,
            10.0F,
            RenderHelper.m$e(var14, var6.vanished() ? 0.6F : 0.95F)
         );
      }

      float var15 = var3 - 8.0F;
      if (var5) {
         k(var0, var15 - 11.0F, var9, var6.latency());
         var15 -= 19.0F;
      }

      if (var1.live.value > 0.01F) {
         var0.m$n(var1.live.value);
         k(var0, var15, var9);
         var0.m$k();
      }

      if (var8) {
         var0.m$9();
      }

      var0.m$j();
      var0.m$k();
   }

   private static void k(RenderHelper2 var0, float var1, float var2, int var3, boolean var4) {
      float var5 = 0.5F / var0.m$i();
      float var6 = var0.m$z(var1) + var5;
      float var7 = var0.m$10(var2) + var5;
      float var8 = 4.2F;
      float var9 = (float) (Math.PI / 4);
      if (var4) {
         float var13 = var8 * 0.55F;
         var0.m$m();
         var0.m$w(var9, var6, var7);
         var0.m$12(
            var6 - var13, var7 - var13, var13 * 2.0F, var13 * 2.0F, var8 * 0.25F, 1.2F, RenderHelper.m$e(var3, 0.55F)
         );
         var0.m$j();
      } else {
         float var10 = var8 * 0.9F;
         var0.m$11(
            var6 - var10, var7 - var10, var10 * 2.0F, var10 * 2.0F, var10, var8 * 0.8F, RenderHelper.m$e(var3, 0.5F)
         );
         int var11 = RenderHelper.m$e(RenderHelper.m$b(var3, 0.4F), 0.9F);
         var0.m$h(var6, var7 - var8, var6, var7 + var8, 1.2F, var11);
         var0.m$h(var6 - var8, var7, var6 + var8, var7, 1.2F, var11);
         float var12 = var8 * 0.5F;
         var0.m$m();
         var0.m$w(var9, var6, var7);
         var0.m$p(var6 - var12, var7 - var12, var12 * 2.0F, var12 * 2.0F, var8 * 0.22F, var3);
         var0.m$j();
      }
   }

   private static float k(RenderHelper2 var0, String var1) {
      return var0.width(InterRegular.BOLD, var1, 9.25F) + 9.0F;
   }

   private static void k(RenderHelper2 var0, float var1, float var2) {
      float var3 = k(var0, "LIVE");
      var0.m$p(var1 - var3, var2 - 6.25F, var3, 12.5F, 6.0F, -1756610);
      var0.m$14(InterRegular.BOLD, "LIVE", var1 - var3 / 2.0F, var2, 9.25F, -1);
   }

   private static void k(RenderHelper2 var0, float var1, float var2, int var3) {
      int var5 = var3 < 0 ? 0 : (var3 <= 80 ? 4 : (var3 <= 150 ? 3 : (var3 <= 300 ? 2 : (var3 <= 600 ? 1 : 0))));
      int var6 = var5 >= 3 ? -11870592 : (var5 == 2 ? -340971 : -495247);
      int var7 = 0;

      while (var7 < 4) {
         float var8 = 2 + var7 * 2;
         var0.m$p(
            var1 + var7 * 3,
            var2 + 4.0F - var8,
            2.0F,
            var8,
            0.5F,
            var7 < var5 ? var6 : RenderHelper.m$e(-11646887, 0.45F)
         );
         var7++;
         if (false) {
            break;
         }
      }
   }

   private List<StaffPanelWidget.NestedLA> k(List<StaffNameRecord> var1, int var2, Set<String> var3) {
      for (StaffPanelWidget.NestedLA var6 : this.P.values()) {
         var6.wanted = false;
         if (false) {
            break;
         }
      }

      ArrayList var9 = new ArrayList();
      int var10 = 0;

      while (var10 < var2) {
         StaffNameRecord var7 = (StaffNameRecord)var1.get(var10);
         StaffPanelWidget.NestedLA var8 = this.P.get(var7.name());
         if (var8 == null) {
            var8 = new StaffPanelWidget.NestedLA(var7);
            this.P.put(var7.name(), var8);
            if (!this.A) {
               var8.shown.snap(1.0F);
               var8.live.snap(var3.contains(var7.name()) ? 1.0F : 0.0F);
            }
         }

         var8.entry = var7;
         var8.wanted = true;
         var9.add(var8);
         var10++;
         if (false) {
            break;
         }
      }

      Iterator var11 = this.P.values().iterator();

      while (var11.hasNext()) {
         StaffPanelWidget.NestedLA var12 = (StaffPanelWidget.NestedLA)var11.next();
         if (!var12.wanted) {
            if (var12.shown.value <= 0.01F) {
               var11.remove();
            } else {
               var9.add(var12);
            }
         }
      }

      return var9;
   }

   private Set<String> k(List<StaffNameRecord> var1, List<UserAgent.KeyData> var2) {
      if (var2.isEmpty()) {
         return Set.of();
      } else {
         HashSet<String> var4 = new HashSet<>();

         for (UserAgent.KeyData var6 : var2) {
            var4.add(k(var6.handle()));
         }

         HashSet var9 = new HashSet();

         for (StaffNameRecord var7 : var1) {
            String var8 = k(var7.name());
            if (var4.removeIf(var2x -> this.m$5m(var8, var2x))) {
               var9.add(var7.name());
            }
         }

         return var9;
      }
   }

   protected abstract boolean m$5m(String var1, String var2);

   protected abstract List<StaffNameRecord> m$5k();

   protected abstract int m$3l();

   protected abstract boolean m$55();

   protected abstract boolean m$4w();

   private static String k(String var0) {
      StringBuilder var2 = new StringBuilder(var0.length());

      for (int var3 = 0; var3 < var0.length(); var3++) {
         char var4 = Character.toLowerCase(var0.charAt(var3));
         if (var4 >= 'a' && var4 <= 'z' || var4 >= '0' && var4 <= '9') {
            var2.append(var4);
         }
      }

      return var2.toString();
   }

   private static final class NestedLA {
      final ComponentsHelper2 shown = new ComponentsHelper2(0.0F, 12.0F, 12.0F);
      final ComponentsHelper2 live = new ComponentsHelper2(0.0F, 12.0F, 12.0F);
      StaffNameRecord entry;
      boolean wanted;

      NestedLA(StaffNameRecord var1) {
         this.entry = var1;
      }
   }
}
