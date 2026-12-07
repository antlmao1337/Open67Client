package com.sixtyseven.hud.widgets;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.loader.contracts.ModuleListContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public abstract class ModuleListWidget extends Background {
   private static final float s = 20.0F;
   private static final float E = 8.0F;
   private static final float u = 2.5F;
   private static final float m = 14.5F;
   private final SettingHelper8 t;
   private final SettingHelper7 o;
   private final SettingHelper7 I;
   private final Map<Keybind, ModuleListWidget.NestedLA> A = new HashMap<>();

   protected abstract ModuleListContract m$1s();

   protected abstract List<Keybind> modules();

   protected ModuleListWidget() {
      super("Module List", 57606, "Your enabled modules, sorted and animated.", true, 2, 0, 0.0F, 8.0F);
      this.t = this.m$3p("Sort", "Length", "Length", "Alphabetical", "Category");
      this.o = this.m$o("Show info", false);
      this.I = this.m$o("Accent bar", true);
   }

   public void m$13() {
      this.o.set(false);
   }

   @Override
   public void render(RenderHelper2 var1, boolean var2) {
      ModuleListContract var4 = this.m$1s();
      if (var4 == null) {
         this.A.clear();
         this.width = this.height = 0.0F;
      } else {
         ArrayList<Keybind> var5 = new ArrayList<>();

         for (Keybind var7 : this.modules()) {
            if (var7.category != ModuleCategory.HUD && var7.isEnabled() && var7.showInList.on()) {
               var5.add(var7);
            }
         }

         String var27 = this.t.get();
         boolean var28 = var27.equals("Length");
         var5.sort(
            (var5x, var6) -> var4.compare(
               var27,
               var5x.name,
               var5x.category.ordinal(),
               var28 ? this.k(var1, var5x) : 0.0F,
               var6.name,
               var6.category.ordinal(),
               var28 ? this.k(var1, var6) : 0.0F
            )
         );
         boolean var8 = this.m$9();
         float var9 = 60.0F;

         for (Keybind var11 : var5) {
            var9 = Math.max(var9, this.X(var1, var11));
         }

         for (Entry var31 : this.A.entrySet()) {
            if (!var5.contains(var31.getKey())) {
               ((ModuleListWidget.NestedLA)var31.getValue()).slide.m$0(1.2F);
            }
         }

         this.A.entrySet().removeIf(var1x -> !var5.contains(var1x.getKey()) && var1x.getValue().slide.value > 1.15F);
         float var30 = var1.dt;
         int var32 = 0;

         while (var32 < var5.size()) {
            Keybind var12 = (Keybind)var5.get(var32);
            ModuleListWidget.NestedLA var13 = this.A.computeIfAbsent(var12, var0 -> new ModuleListWidget.NestedLA());
            if (!var13.placed) {
               var13.y.snap(var32 * 20.0F);
               var13.placed = true;
            }

            var13.slide.m$0(0.0F);
            var13.y.m$0(var32 * 20.0F);
            var32++;
            if (false) {
               break;
            }
         }

         float var33 = 0.0F;
         boolean var34 = HudHelper3.m$0(this);
         Iterator var35 = this.A.entrySet().iterator();

         while (true) {
            if (var35.hasNext()) {
               Entry var14 = (Entry)var35.next();
               Keybind var15 = (Keybind)var14.getKey();
               ModuleListWidget.NestedLA var16 = (ModuleListWidget.NestedLA)var14.getValue();
               if (false) {
                  break;
               }

               float var17 = var16.slide.m$2(var30);
               float var18 = var16.y.m$2(var30);
               boolean var19 = !var16.slide.m$1() || !var16.y.m$1();
               float var20 = this.X(var1, var15);
               float var21 = var8 ? var9 - var20 : 0.0F;
               float var22 = Math.max(0.0F, Math.min(1.0F, 1.0F - var17));
               var1.m$n(var22);
               var1.m$m();
               if (var19) {
                  var1.m$3();
                  var1.m$1a(var17 * (var20 + 12.0F) * (var8 ? 1 : -1), 0.0F);
               }

               if (var34) {
                  HudHelper3.m$3(var1, var21, var18, var20, 20.0F, 6.0F);
               }

               if (this.I.on()) {
                  float var23 = var8 ? var21 + var20 - 2.5F : var21;
                  var1.m$p(var23, var18 + 2.0F, 2.5F, 16.0F, 1.25F, UiHelper2.accent());
               }

               float var36 = var8 ? var21 + 8.0F : var21 + 2.5F + 8.0F;
               float var24 = var18 + 10.0F;
               float var25 = HudHelper3.m$6(var1, InterRegular.SEMIBOLD, var15.name, var36, var24, 14.5F);
               String var26 = this.o.on() ? var15.m$31() : null;
               if (var26 != null) {
                  var1.m$15(InterRegular.MEDIUM, var26, var36 + var25 + 6.0F, var24, 11.5F, -6515539);
               }

               if (var19) {
                  var1.m$9();
               }

               var1.m$j();
               var1.m$k();
               var33 = Math.max(var33, var18 + 20.0F);
               if (true) {
                  continue;
               }
            }

            if (var5.isEmpty() && var2) {
               var1.m$15(
                  InterRegular.MEDIUM,
                  "No modules enabled",
                  var8 ? var9 - var1.width(InterRegular.MEDIUM, "No modules enabled", 11.5F) : 0.0F,
                  10.0F,
                  11.5F,
                  RenderHelper.m$e(-790792, 0.5F)
               );
               var33 = 20.0F;
            }

            this.width = var9;
            this.height = Math.max(20.0F, var33);
            break;
         }
      }
   }

   private float X(RenderHelper2 var1, Keybind var2) {
      return this.k(var1, var2) + 16.0F + 2.5F + 2.0F;
   }

   private float k(RenderHelper2 var1, Keybind var2) {
      float var3 = var1.width(InterRegular.SEMIBOLD, var2.name, 14.5F);
      String var4 = this.o.on() ? var2.m$31() : null;
      if (var4 != null) {
         var3 += 6.0F + var1.width(InterRegular.MEDIUM, var4, 11.5F);
      }

      return var3;
   }

   private static final class NestedLA {
      final AnimationHelper2 slide = new AnimationHelper2(1.0F, 260.0F, 24.0F);
      final AnimationHelper2 y = new AnimationHelper2(0.0F, 320.0F, 30.0F);
      boolean placed;
   }
}
