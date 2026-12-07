package com.sixtyseven.hud;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sixtyseven.config.Pink;
import com.sixtyseven.hud.widgets.ShowIconWidget;
import com.sixtyseven.module.setting.SettingHelper3;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.Window;
import org.jspecify.annotations.Nullable;

public class Fps {
   private static final List<Background> k = new ArrayList<>();
   private static final List<Merged> r = new ArrayList<>();
   private static final List<List<String>> b = List.of(List.of("FPS", "CPS"));
   private static final float X = 10.0F;
   private static final RenderHelper2 B = new RenderHelper2();
   private static final ComponentsHelper2 l = new ComponentsHelper2(18.0F, 12.0F);
   private static Split O;
   private static Fps.CallbackLA q = (var0, var1, var2) -> {};
   private static Fps.CallbackLA a = (var0, var1, var2) -> {};

   protected Fps() {
   }

   public static void m$g(Fps.CallbackLA var0, Fps.CallbackLA var1) {
      q = var0;
      a = var1;
   }

   public static List<Background> m$4() {
      return Collections.unmodifiableList(k);
   }

   public static void m$1(Background var0) {
      k.add(var0);
   }

   public static float uiScale() {
      Window var0 = MinecraftClient.getInstance().getWindow();
      return Math.max(0.5F, var0.getFramebufferHeight() / 1080.0F * Pink.m$0().hudScale);
   }

   public static float m$f() {
      return MinecraftClient.getInstance().getWindow().getFramebufferWidth() / uiScale();
   }

   public static float m$e() {
      return MinecraftClient.getInstance().getWindow().getFramebufferHeight() / uiScale();
   }

   public static Split m$3() {
      if (O == null) {
         O = new Split();
      }

      return O;
   }

   public static @Nullable Split m$0() {
      return O != null && O.active() ? O : null;
   }

   public static List<Merged> groups() {
      return Collections.unmodifiableList(r);
   }

   public static @Nullable Merged m$5(Background var0) {
      for (Merged var3 : r) {
         for (ShowIconWidget var5 : var3.parts) {
            if (var5 == var0) {
               return var3;
            }
         }
      }

      return null;
   }

   public static List<Background> m$6() {
      ArrayList var1 = new ArrayList();

      for (Background var3 : k) {
         Merged var4 = m$5(var3);
         if (var4 == null) {
            var1.add(var3);
         } else if (!var1.contains(var4)) {
            var1.add(var4);
         }
      }

      return var1;
   }

   public static boolean m$8(Background var0) {
      return var0 instanceof ShowIconWidget || var0 instanceof Merged;
   }

   public static List<ShowIconWidget> m$9(Background var0) {
      return var0 instanceof Merged var2
         ? var2.parts
         : (var0 instanceof ShowIconWidget var1 ? List.of(var1) : List.of());
   }

   public static HudHelper4 m$i(Background var0) {
      return var0 instanceof Merged var1 ? var1.strip : ((ShowIconWidget)var0).strip;
   }

   public static Merged merge(RenderHelper2 var0, Background var1, Background var2, int var3, boolean var4) {
      float var6;
      float var7;
      IdentityHashMap var8;
      float[] var9;
      float var10;
      float var11;
      Merged var12;
      label29: {
         var6 = m$f();
         var7 = m$e();
         var8 = new IdentityHashMap();
         k(var1, var8, var6, var7);
         k(var2, var8, var6, var7);
         var9 = k(var2, var6, var7);
         var10 = var2.m$3h(var6);
         var11 = var2.m$6k(var7);
         if (var2 instanceof Merged var13) {
            var12 = var13;
            if (true) {
               break label29;
            }
         }

         var12 = new Merged(new ArrayList<>(m$9(var2)), var4);
         var12.m$1d(var2);
         var12.background.set(var2.background.on() || var1.background.on());
         r.add(var12);
      }

      var var15 = new ArrayList<>(m$9(var1));
      if (var1 instanceof Merged var14) {
         r.remove(var14);
      }

      var12.parts.addAll(Math.max(0, Math.min(var12.parts.size(), var3)), var15);
      k(var0, var12, var12.scale, var10, var11, var9, var8, var6, var7);
      var12.strip.m$4();
      Pink.m$1();
      return var12;
   }

   public static void split(RenderHelper2 var0, Merged var1, int var2) {
      if (var2 > 0 && var2 < var1.parts.size()) {
         float var3 = m$f();
         float var4 = m$e();
         IdentityHashMap var5 = new IdentityHashMap();
         k(var1, var5, var3, var4);
         float[] var6 = k(var1, var3, var4);
         boolean var7 = var1.column();
         float var8 = var1.m$3h(var3);
         float var9 = var1.m$6k(var4);
         var var10 = new ArrayList<>(var1.parts.subList(0, var2));
         var var11 = new ArrayList<>(var1.parts.subList(var2, var1.parts.size()));
         float[] var12 = (float[])var5.get(var11.get(0));
         float var13 = var12 == null
            ? (var7 ? var6[1] + var6[3] / 2.0F : var6[0] + var6[2] / 2.0F)
            : (var7 ? var12[1] : var12[0]);
         float[] var14 = var7
            ? new float[]{var6[0], var6[1], var6[2], var13 - var6[1]}
            : new float[]{var6[0], var6[1], var13 - var6[0], var6[3]};
         float[] var15 = var7
            ? new float[]{var6[0], var13, var6[2], var6[1] + var6[3] - var13}
            : new float[]{var13, var6[1], var6[0] + var6[2] - var13, var6[3]};
         r.remove(var1);
         Background var16 = k(var10, var1, var1, var7);
         Background var17 = k(var11, null, var1, var7);
         k(var0, var16, var1.scale, var8, var9, var14, var5, var3, var4);
         k(var0, var17, var1.scale, var7 ? var8 : var13 + 10.0F, var7 ? var13 + 10.0F : var9, var15, var5, var3, var4);
         Pink.m$1();
      }
   }

   public static void m$2(RenderHelper2 var0, Merged var1, ShowIconWidget var2) {
      if (var1.parts.contains(var2)) {
         float var4 = m$f();
         float var5 = m$e();
         IdentityHashMap var6 = new IdentityHashMap();
         k(var1, var6, var4, var5);
         float[] var7 = k(var1, var4, var5);
         boolean var8 = var1.column();
         float var9 = var1.scale;
         float var10 = var1.m$3h(var4);
         float var11 = var1.m$6k(var5);
         float[] var12 = HudHelper4.m$2(var0, List.of(var2), false, true, true);
         float var13 = var10;
         float var14 = var11;
         if (var8) {
            var14 = var7[1] + var7[3] + 10.0F;
            if (var14 + var12[1] * var9 > var5) {
               var14 = var7[1] - var12[1] * var9 - 10.0F;
            }
         } else {
            var13 = var7[0] + var7[2] + 10.0F;
            if (var13 + var12[0] * var9 > var4) {
               var13 = var7[0] - var12[0] * var9 - 10.0F;
            }
         }

         float[] var15 = (float[])var6.get(var2);
         float var16 = var8 ? var7[2] / var9 : var2.m$4q(var0, var1.icons.on(), var1.labels.on());
         float[] var17 = var15 == null
            ? var7
            : new float[]{var15[0], var15[1], var16 * var9, (var8 ? 22.0F : 22.0F) * var9};
         var var18 = new ArrayList<>(var1.parts);
         var18.remove(var2);
         r.remove(var1);
         Background var19 = k(var18, var1, var1, var8);
         k(var0, var19, var9, var10, var11, var7, var6, var4, var5);
         k(var0, var2, var9, var13, var14, var17, var6, var4, var5);
         Pink.m$1();
      }
   }

   public static void m$h(RenderHelper2 var0, Merged var1) {
      float var3 = m$f();
      float var4 = m$e();
      IdentityHashMap var5 = new IdentityHashMap();
      k(var1, var5, var3, var4);
      float[] var6 = k(var1, var3, var4);
      boolean var7 = var1.column();
      float var8 = var1.scale;
      r.remove(var1);
      var var9 = new ArrayList<>(var1.parts);
      int var10 = 0;

      while (var10 < var9.size()) {
         ShowIconWidget var11 = (ShowIconWidget)var9.get(var10);
         float[] var12 = (float[])var5.get(var11);
         if (var12 == null) {
            var12 = new float[]{var6[0], var6[1]};
         }

         float var13 = var7 ? var6[2] / var8 : var11.m$4q(var0, var1.icons.on(), var1.labels.on());
         float[] var14 = new float[]{var12[0], var12[1], var13 * var8, (var7 ? 22.0F : 22.0F) * var8};
         k(
            var0,
            var11,
            var8,
            var12[0] + (var7 ? 0.0F : var10 * 10.0F),
            var12[1] + (var7 ? var10 * 10.0F : 0.0F),
            var14,
            var5,
            var3,
            var4
         );
         var10++;
         if (false) {
            break;
         }
      }

      Pink.m$1();
   }

   private static Background k(List<ShowIconWidget> var0, @Nullable Merged var1, Merged var2, boolean var3) {
      if (var0.size() == 1) {
         return (Background)var0.get(0);
      } else {
         Merged var5 = var1;
         if (var1 == null) {
            var5 = new Merged(new ArrayList<>(), var3);

            for (int var6 = 0; var6 < var5.settings.size() && var6 < var2.settings.size(); var6++) {
               SettingHelper3 var7 = var2.settings.get(var6);
               if (var7.m$h() && var7.name.equals(var5.settings.get(var6).name)) {
                  var5.settings.get(var6).m$c(var7.m$n());
               }
            }
         }

         var5.parts.clear();
         var5.parts.addAll(var0);
         r.add(var5);
         return var5;
      }
   }

   private static void k(
      RenderHelper2 var0,
      Background var1,
      float var2,
      float var3,
      float var4,
      float[] var5,
      Map<ShowIconWidget, float[]> var6,
      float var7,
      float var8
   ) {
      float[] var10 = var1 instanceof Merged var11
         ? HudHelper4.m$2(var0, var11.parts, var11.column(), var11.icons.on(), var11.labels.on())
         : HudHelper4.m$2(var0, m$9(var1), false, true, true);
      var1.scale = var2;
      var1.width = var10[0];
      var1.height = var10[1];
      var1.m$4y(k(var3, var7 - var10[0] * var2), k(var4, var8 - var10[1] * var2), var7, var8);
      float var17 = var1.m$3h(var7);
      float var12 = var1.m$6k(var8);
      IdentityHashMap var13 = new IdentityHashMap();

      for (ShowIconWidget var15 : m$9(var1)) {
         float[] var16 = (float[])var6.get(var15);
         if (var16 != null) {
            var13.put(var15, new float[]{(var16[0] - var17) / var2, (var16[1] - var12) / var2});
         }
      }

      m$i(var1)
         .m$6(
            var1,
            new float[]{(var5[0] - var17) / var2, (var5[1] - var12) / var2, var5[2] / var2, var5[3] / var2},
            var13
         );
   }

   private static float k(float var0, float var1) {
      return Math.max(0.0F, Math.min(Math.max(0.0F, var1), var0));
   }

   private static void k(Background var0, Map<ShowIconWidget, float[]> var1, float var2, float var3) {
      HudHelper4 var5 = m$i(var0);
      float var6 = var0.m$3h(var2);
      float var7 = var0.m$6k(var3);

      for (ShowIconWidget var9 : m$9(var0)) {
         float[] var10 = var5.m$3(var9);
         if (var10 != null) {
            var1.put(var9, new float[]{var6 + var10[0] * var0.scale, var7 + var10[1] * var0.scale});
         }
      }
   }

   private static float[] k(Background var0, float var1, float var2) {
      float[] var3 = m$i(var0).m$1();
      float var4 = var0.scale;
      return new float[]{
         var0.m$3h(var1) + var3[0] * var4, var0.m$6k(var2) + var3[1] * var4, var3[2] * var4, var3[3] * var4
      };
   }

   public static void m$c() {
      r.clear();

      for (List<String> var2 : b) {
         ArrayList<ShowIconWidget> var3 = new ArrayList<>();

         for (String var5 : var2) {
            ShowIconWidget var6 = k(var5);
            if (var6 != null) {
               var3.add(var6);
            }
         }

         if (var3.size() >= 2) {
            Merged var7 = new Merged(var3, false);
            var7.m$5e();
            r.add(var7);
         }
      }
   }

   public static void m$d() {
      for (Background var2 : k) {
         var2.m$5e();
      }

      m$c();
      Pink.m$1();
   }

   private static @Nullable ShowIconWidget k(String var0) {
      for (Background var3 : k) {
         if (var3 instanceof ShowIconWidget var4 && var3.name.equals(var0)) {
            return var4;
         }
      }

      return null;
   }

   public static JsonObject m$7() {
      JsonObject var1 = new JsonObject();
      JsonArray var2 = new JsonArray();

      for (Merged var4 : r) {
         var2.add(var4.m$6i());
      }

      var1.add("groups", var2);
      return var1;
   }

   public static void m$a(@Nullable JsonObject var0) {
      r.clear();
      if (var0 != null && var0.has("groups") && var0.get("groups").isJsonArray()) {
         ArrayList<ShowIconWidget> var2 = new ArrayList<>();

         for (JsonElement var4 : var0.getAsJsonArray("groups")) {
            if (var4.isJsonObject()) {
               Merged var5 = Merged.m$22(var4.getAsJsonObject(), Fps::k, var2);
               if (var5 != null) {
                  var2.addAll(var5.parts);
                  r.add(var5);
               }
            }
         }
      }
   }

   public static void m$b(DrawContext var0) {
      k(var0);
   }

   private static void k(DrawContext var0) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      Window var3 = var2.getWindow();
      float var4 = uiScale();
      float var5 = var4 / var3.getScaleFactor();
      RenderHelper2 var6 = B;
      var6.m$2(var0, var5);
      UiHelper2.m$f(var6.dt);
      float var7 = m$f();
      float var8 = m$e();
      boolean var9 = O != null && O.active();
      var var10 = m$6();
      Background var11 = var9 ? O.m$3() : null;
      if (var11 != null && var10.remove(var11)) {
         var10.add(var11);
      }

      float var12 = l.m$0(var11 != null && O.m$6() != null, var6.dt);
      q.render(var6, var7, var8);

      for (Background var14 : var10) {
         if (var14.isEnabled() || var9 && O.m$f(var14)) {
            float var15 = var14.m$3h(var7);
            float var16 = var14.m$6k(var8);
            var6.m$m();
            var6.m$1a(var15, var16);
            var6.scale(var14.scale);
            float var17 = var14.isEnabled() ? 1.0F : 0.35F;
            boolean var18 = var14 == var11 && var12 > 0.001F;
            if (var18) {
               var17 *= 1.0F - 0.4F * var12;
               var6.m$3();
               var6.scale(1.0F - 0.05F * var12, var14.width() / 2.0F, var14.height() / 2.0F);
            }

            var6.m$n(var17);
            var14.render(var6, var9);
            var6.m$k();
            if (var18) {
               var6.m$9();
            }

            var6.m$j();
         }
      }

      a.render(var6, var7, var8);
      ComponentsHelper5.render(var6, var7 - 16.0F, var8 - 16.0F, -1.0F, -1.0F, false);
      var6.m$8();
   }

   @FunctionalInterface
   public interface CallbackLA {
      void render(RenderHelper2 var1, float var2, float var3);
   }
}
