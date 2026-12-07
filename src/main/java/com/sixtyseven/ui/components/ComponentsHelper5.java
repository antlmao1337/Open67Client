package com.sixtyseven.ui.components;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import java.util.ArrayList;
import java.util.List;

public final class ComponentsHelper5 {
   private static final float b = 290.0F;
   private static final float X = 58.0F;
   private static final float l = 8.0F;
   private static final List<ComponentsHelper5.NestedLA> k = new ArrayList<>();

   private ComponentsHelper5() {
   }

   public static void m$1(ComponentsHelper5.EnumLB var0, int var1, String var2, String var3) {
      for (ComponentsHelper5.NestedLA var6 : k) {
         if (var6.title.equals(var2) && var6.time < var6.life) {
            var6.time = var6.life;
         }
      }

      k.add(0, new ComponentsHelper5.NestedLA(var0, var1, var2, var3, 2.8F));
      if (k.size() > 5) {
         k.get(k.size() - 1).time = 99.0F;
      }

      if (var0 == ComponentsHelper5.EnumLB.GOOD) {
         UiHelper.m$0(UiHelper.EnumLA.NOTIFY, 1.0F, 0.8F);
      }
   }

   public static boolean active() {
      return !k.isEmpty();
   }

   public static void m$0(String var0, boolean var1) {
      m$1(var1 ? ComponentsHelper5.EnumLB.ON : ComponentsHelper5.EnumLB.OFF, 57664, var0, var1 ? "Enabled" : "Disabled");
   }

   public static void render(RenderHelper2 var0, float var1, float var2, float var3, float var4, boolean var5) {
      float var7 = var0.dt;
      int var8 = 0;
      int var9 = 0;

      while (var9 < k.size()) {
         ComponentsHelper5.NestedLA var10 = k.get(var9);
         boolean var11 = var10.time >= var10.life;
         if (!var10.placed) {
            var10.stack.snap(var8 * 66.0F);
            var10.placed = true;
         }

         var10.stack.m$0(var8 * 66.0F);
         var10.slide.m$0(var11 ? 350.0F : 0.0F);
         float var12 = var10.slide.m$2(var7);
         float var13 = var10.stack.m$2(var7);
         float var14 = var1 - 290.0F + var12;
         float var15 = var2 - 58.0F - var13;
         var10.hovered = var5 && var3 >= var14 && var3 < var14 + 290.0F && var4 >= var15 && var4 < var15 + 58.0F;
         if (!var10.hovered) {
            var10.time += var7;
         }

         if (!var11) {
            var8++;
         }

         k(var0, var10, var14, var15);
         var9++;
         if (false) {
            break;
         }
      }

      k.removeIf(var0x -> var0x.time >= var0x.life && var0x.slide.value > 330.0F);
   }

   public static boolean click(float var0, float var1, float var2, float var3) {
      int var5 = 0;

      for (ComponentsHelper5.NestedLA var7 : k) {
         if (!(var7.time >= var7.life)) {
            float var8 = var2 - 290.0F + var7.slide.value;
            float var9 = var3 - 58.0F - var7.stack.value;
            if (var0 >= var8 && var0 < var8 + 290.0F && var1 >= var9 && var1 < var9 + 58.0F) {
               var7.time = var7.life;
               UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.2F, 0.6F);
               return true;
            }

            var5++;
         }
      }

      return false;
   }

   private static void k(RenderHelper2 var0, ComponentsHelper5.NestedLA var1, float var2, float var3) {
      float var4 = Math.max(0.0F, Math.min(1.0F, 1.0F - (var1.slide.value - 174.0F) / 116.0F));
      var0.m$n(var4);
      var0.m$3();
      HudHelper3.m$7(var0, var2, var3, 290.0F, 58.0F, 10.0F);
      if (var1.hovered) {
         var0.m$12(var2, var3, 290.0F, 58.0F, 10.0F, 1.0F, 654311423);
      }

      boolean var5 = var1.kind == ComponentsHelper5.EnumLB.OFF || var1.kind == ComponentsHelper5.EnumLB.INFO;

      int var6 = switch (var1.kind) {
         case ON -> UiHelper2.m$0();
         default -> -9344641;
         case GOOD -> -11870592;
         case BAD -> -495247;
      };
      var0.m$p(var2 + 5.0F, var3 + 10.0F, 3.0F, 38.0F, 1.5F, var6);
      var0.icon(var1.icon, var2 + 28.0F, var3 + 29.0F, 16.0F, var5 ? -5791816 : var6);
      String var7 = var0.m$7(InterRegular.SEMIBOLD, var1.title, 13.0F, 228.0F);
      var0.m$15(
         InterRegular.SEMIBOLD,
         var7,
         var2 + 48.0F,
         var3 + 22.0F,
         13.0F,
         var1.kind == ComponentsHelper5.EnumLB.ON
            ? UiHelper2.m$0()
            : (var1.kind == ComponentsHelper5.EnumLB.OFF ? -5791816 : -790792)
      );
      var0.m$15(
         InterRegular.REGULAR,
         var0.m$7(InterRegular.REGULAR, var1.subtitle, 11.0F, 228.0F),
         var2 + 48.0F,
         var3 + 39.0F,
         11.0F,
         -9344641
      );
      float var8 = Math.max(0.0F, 1.0F - var1.time / var1.life);
      var0.m$p(var2 + 14.0F, var3 + 58.0F - 4.0F, 262.0F, 2.0F, 1.0F, 234881023);
      if (var8 > 0.005F) {
         var0.m$p(var2 + 14.0F, var3 + 58.0F - 4.0F, 262.0F * var8, 2.0F, 1.0F, var5 ? 1090519039 : var6);
      }

      var0.m$9();
      var0.m$k();
   }

   public static enum EnumLB {
      ON,
      OFF,
      GOOD,
      INFO,
      BAD;
   }

   private static final class NestedLA {
      final ComponentsHelper5.EnumLB kind;
      final int icon;
      final String title;
      final String subtitle;
      final float life;
      float time;
      boolean hovered;
      final AnimationHelper2 slide = new AnimationHelper2(330.0F, 260.0F, 24.0F);
      final AnimationHelper2 stack = new AnimationHelper2(0.0F, 300.0F, 28.0F);
      boolean placed;

      NestedLA(ComponentsHelper5.EnumLB var1, int var2, String var3, String var4, float var5) {
         this.kind = var1;
         this.icon = var2;
         this.title = var3;
         this.subtitle = var4;
         this.life = var5;
      }
   }
}
