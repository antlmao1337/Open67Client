package com.sixtyseven.hud;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.hud.widgets.ShowIconWidget;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.jspecify.annotations.Nullable;

public final class HudHelper4 {
   public static final float ROW_H = 22.0F;
   public static final float LINE_H = 22.0F;
   private static final float n = 3.0F;
   private final AnimationHelper2 l = k();
   private final AnimationHelper2 b = k();
   private final AnimationHelper2 k = k();
   private final AnimationHelper2 r = k();
   private final Map<ShowIconWidget, HudHelper4.NestedLA> F = new IdentityHashMap<>();
   private final ComponentsHelper2 O = new ComponentsHelper2(16.0F, 12.0F);
   private final ComponentsHelper2 B = new ComponentsHelper2(20.0F, 12.0F);
   private int h = -1;
   private boolean q;
   private float a = Float.NaN;
   private float X = Float.NaN;
   private float K;

   private static AnimationHelper2 k() {
      return new AnimationHelper2(0.0F, 330.0F, 27.0F);
   }

   public static float[] m$2(RenderHelper2 var0, List<ShowIconWidget> var1, boolean var2, boolean var3, boolean var4) {
      float var6 = var2 ? 3.0F : 0.0F;
      float var7 = 0.0F;

      for (ShowIconWidget var9 : var1) {
         float var10 = var9.m$4q(var0, var3, var4);
         var6 += var2 ? 22.0F : var10;
         var7 = Math.max(var7, var10);
         if (false) {
            break;
         }
      }

      return var2 ? new float[]{var7, var6 + 3.0F} : new float[]{var6, 22.0F};
   }

   public void m$0(
      RenderHelper2 var1,
      Background var2,
      List<ShowIconWidget> var3,
      boolean var4,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8
   ) {
      Split var10 = Fps.m$0();
      boolean var11 = var8 && (var10 == null || var10.m$f(var2));
      List<ShowIconWidget> var12 = var10 != null && var10.m$6() == var2 ? var10.m$4() : List.of();
      int var13 = var10 == null ? 0 : Math.max(0, Math.min(var3.size(), var10.m$5()));
      float var14 = var1.dt;
      if (this.q && (var2.width != this.a || var2.height != this.X)) {
         this.k(var2.anchorX * 0.5F * (var2.width - this.a), var2.anchorY * 0.5F * (var2.height - this.X));
      }

      this.a = var2.width;
      this.X = var2.height;
      ArrayList<ShowIconWidget> var15 = new ArrayList<>(var3.size() + var12.size());

      for (int var16 = 0; var16 <= var3.size(); var16++) {
         if (var16 == var13) {
            var15.addAll(var12);
         }

         if (var16 < var3.size() && !k(var12, (ShowIconWidget)var3.get(var16))) {
            var15.add((ShowIconWidget)var3.get(var16));
         }
      }

      float var36 = var4 ? 3.0F : 0.0F;
      float var17 = 0.0F;
      Iterator var18 = var15.iterator();

      while (true) {
         if (!var18.hasNext()) {
            this.F.keySet().removeIf(var1x -> !k(var15, var1x));
            break;
         }

         ShowIconWidget var19 = (ShowIconWidget)var18.next();
         HudHelper4.NestedLA var20 = this.F.computeIfAbsent(var19, var0 -> new HudHelper4.NestedLA());
         if (false) {
            break;
         }

         var20.incoming = k(var12, var19);
         var20.on = var20.incoming || var19.isEnabled() || var11;
         var20.w = var19.m$4q(var1, var5, var6);
         float var21 = var4 ? 0.0F : var36;
         float var22 = var4 ? var36 : 0.0F;
         var20.x.m$0(var21);
         var20.y.m$0(var22);
         if (!var20.placed || !this.q) {
            var20.x.snap(var21);
            var20.y.snap(var22);
            var20.shown.snap(!this.q && var20.on ? 1.0F : 0.0F);
            var20.placed = true;
         }

         if (var20.on) {
            var36 += var4 ? 22.0F : var20.w;
            var17 = Math.max(var17, var20.w);
         }
      }

      float var37 = var4 ? var17 : var36;
      float var38 = var37 <= 0.0F ? 0.0F : (var4 ? var36 + 3.0F : 22.0F);
      this.l.m$0(0.0F);
      this.b.m$0(0.0F);
      this.k.m$0(var37);
      this.r.m$0(var38);
      if (!this.q) {
         this.l.snap(0.0F);
         this.b.snap(0.0F);
         this.k.snap(var37);
         this.r.snap(var38);
         this.q = true;
      }

      float var39 = this.l.m$2(var14);
      float var40 = this.b.m$2(var14);
      float var41 = this.k.m$2(var14);
      float var23 = this.r.m$2(var14);
      var2.width = var37;
      var2.height = var38;
      float var24 = var4 ? 10.0F : 11.0F;
      boolean var25 = !this.k.m$1() || !this.r.m$1() || !this.l.m$1() || !this.b.m$1();
      if (var25) {
         var1.m$3();
      }

      if (var41 >= 1.0F && var23 >= 1.0F && HudHelper3.m$0(var2)) {
         HudHelper3.m$7(var1, var39, var40, var41, var23, var24);
      }

      float var26 = this.O.m$0(!var12.isEmpty(), var14);
      if (var26 > 0.01F) {
         var1.m$12(
            var39 - 3.0F, var40 - 3.0F, var41 + 6.0F, var23 + 6.0F, var24 + 3.0F, 1.5F, UiHelper2.accent(0.8F * var26)
         );
      }

      if (this.K > 0.001F) {
         float var27 = 3.0F + (1.0F - this.K) * 9.0F;
         var1.m$12(
            var39 - var27,
            var40 - var27,
            var41 + var27 * 2.0F,
            var23 + var27 * 2.0F,
            var24 + var27,
            1.5F,
            UiHelper2.accent(0.75F * this.K * this.K)
         );
         var1.m$p(var39, var40, var41, var23, var24, UiHelper2.accent(0.1F * this.K));
         this.K = Math.max(0.0F, this.K - var14 * 2.2F);
      }

      if (var25) {
         var1.m$9();
      }

      if (!var12.isEmpty()) {
         this.k(var1, var15, var4, var41, var26);
      }

      HudHelper4.NestedLA var42 = null;

      for (ShowIconWidget var29 : var15) {
         HudHelper4.NestedLA var30 = this.F.get(var29);
         float var31 = var30.shown.m$0(var30.on, var14);
         float var32 = var30.x.m$2(var14);
         float var33 = var30.y.m$2(var14);
         if (var30.incoming) {
            var42 = null;
         } else if (!(var31 <= 0.01F)) {
            boolean var34 = !var30.x.m$1() || !var30.y.m$1();
            if (var34) {
               var1.m$3();
            }

            var1.m$n(var31 * (!var29.isEnabled() && var29 != var2 ? 0.35F : 1.0F));
            var29.m$1l(var1, var32, var33, var4 ? 22.0F : 22.0F, var5, var6);
            var1.m$k();
            if (var7 && var42 != null) {
               float var35 = Math.min(var31, var42.shown.value);
               if (var4) {
                  var1.m$p(var39 + 10.0F, var33 - 0.5F, var41 - 20.0F, 1.0F, 0.0F, RenderHelper.m$e(-1, 0.07F * var35));
               } else {
                  var1.m$p(var32 - 0.5F, var33 + 6.0F, 1.0F, 10.0F, 0.0F, RenderHelper.m$e(-1, 0.09F * var35));
               }
            }

            if (var34) {
               var1.m$9();
            }

            var42 = var30;
         }
      }

      this.k(var1, var2, var3, var4, var39, var41, var10);
   }

   private void k(RenderHelper2 var1, List<ShowIconWidget> var2, boolean var3, float var4, float var5) {
      float var7 = Float.MAX_VALUE;
      float var8 = -Float.MAX_VALUE;

      for (ShowIconWidget var10 : var2) {
         HudHelper4.NestedLA var11 = this.F.get(var10);
         if (var11.incoming) {
            float var12 = var3 ? var11.y.value : var11.x.value;
            var7 = Math.min(var7, var12);
            var8 = Math.max(var8, var12 + (var3 ? 22.0F : var11.w));
         }
      }

      if (!(var8 <= var7)) {
         label30: {
            var1.m$3();
            if (var3) {
               var1.m$p(4.0F, var7 + 2.0F, var4 - 8.0F, var8 - var7 - 4.0F, 6.0F, UiHelper2.accent(0.12F * var5));
               var1.m$12(4.0F, var7 + 2.0F, var4 - 8.0F, var8 - var7 - 4.0F, 6.0F, 1.0F, UiHelper2.accent(0.45F * var5));
               if (true) {
                  break label30;
               }
            }

            var1.m$p(var7 + 3.0F, 3.0F, var8 - var7 - 6.0F, 16.0F, 6.0F, UiHelper2.accent(0.12F * var5));
            var1.m$12(var7 + 3.0F, 3.0F, var8 - var7 - 6.0F, 16.0F, 6.0F, 1.0F, UiHelper2.accent(0.45F * var5));
         }

         var1.m$9();
      }
   }

   private void k(
      RenderHelper2 var1,
      Background var2,
      List<ShowIconWidget> var3,
      boolean var4,
      float var5,
      float var6,
      @Nullable Split var7
   ) {
      int var9 = var7 != null && var7.m$e() == var2 ? var7.m$d() : -1;
      if (var9 > 0) {
         this.h = var9;
      }

      float var10 = this.B.m$0(var9 > 0, var1.dt);
      if (!(var10 <= 0.01F)) {
         float[] var11 = this.m$5(var3, this.h, var4);
         if (var11 != null) {
            var1.m$n(var10);
            var1.m$3();
            if (var4) {
               var1.m$p(var5 + 6.0F, var11[1] - 0.75F, var6 - 12.0F, 1.5F, 0.75F, UiHelper2.accent(0.9F));
            } else {
               var1.m$p(var11[0] - 0.75F, 3.0F, 1.5F, 16.0F, 0.75F, UiHelper2.accent(0.9F));
            }

            var1.m$m();
            var1.scale(0.7F + 0.3F * var10, var11[0], var11[1]);
            var1.m$5(var11[0], var11[1], 8.5F, -182642905);
            var1.m$t(var11[0], var11[1], 8.5F, 1.25F, UiHelper2.accent(0.9F));
            var1.icon(57678, var11[0], var11[1], 9.5F, UiHelper2.m$0());
            var1.m$j();
            var1.m$9();
            var1.m$k();
         }
      }
   }

   public float @Nullable [] m$5(List<ShowIconWidget> var1, int var2, boolean var3) {
      if (var2 > 0 && var2 < var1.size()) {
         HudHelper4.NestedLA var4 = this.F.get(var1.get(var2));
         if (var4 != null && var4.placed) {
            return var3
               ? new float[]{this.l.value + this.k.value - 18.0F, var4.y.value}
               : new float[]{var4.x.value, 11.0F};
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean k(List<ShowIconWidget> var0, ShowIconWidget var1) {
      for (ShowIconWidget var4 : var0) {
         if (var4 == var1) {
            return true;
         }
      }

      return false;
   }

   private void k(float var1, float var2) {
      if (var1 != 0.0F || var2 != 0.0F) {
         this.l.value += var1;
         this.b.value += var2;

         for (HudHelper4.NestedLA var5 : this.F.values()) {
            var5.x.value += var1;
            var5.y.value += var2;
            if (false) {
               break;
            }
         }
      }
   }

   public float @Nullable [] m$3(ShowIconWidget var1) {
      HudHelper4.NestedLA var2 = this.F.get(var1);
      return var2 != null && var2.placed ? new float[]{var2.x.value, var2.y.value} : null;
   }

   public float[] m$1() {
      return new float[]{this.l.value, this.b.value, this.k.value, this.r.value};
   }

   public void m$6(Background var1, float[] var2, Map<ShowIconWidget, float[]> var3) {
      this.l.value = var2[0];
      this.b.value = var2[1];
      this.k.value = var2[2];
      this.r.value = var2[3];
      this.l.velocity = 0.0F;
      this.b.velocity = 0.0F;
      this.k.velocity = 0.0F;
      this.r.velocity = 0.0F;
      this.q = true;
      this.a = var1.width;
      this.X = var1.height;

      for (Entry var6 : var3.entrySet()) {
         HudHelper4.NestedLA var7 = this.F
            .computeIfAbsent((ShowIconWidget)var6.getKey(), var0 -> new HudHelper4.NestedLA());
         var7.x.value = ((float[])var6.getValue())[0];
         var7.y.value = ((float[])var6.getValue())[1];
         var7.x.velocity = 0.0F;
         var7.y.velocity = 0.0F;
         var7.shown.snap(1.0F);
         var7.placed = true;
         if (false) {
            break;
         }
      }
   }

   public void m$4() {
      this.K = 1.0F;
   }

   private static final class NestedLA {
      final AnimationHelper2 x = HudHelper4.k();
      final AnimationHelper2 y = HudHelper4.k();
      final ComponentsHelper2 shown = new ComponentsHelper2(0.0F, 16.0F, 14.0F);
      boolean placed;
      boolean on;
      boolean incoming;
      float w;
   }
}
