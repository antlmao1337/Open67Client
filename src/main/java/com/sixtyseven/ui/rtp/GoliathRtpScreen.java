package com.sixtyseven.ui.rtp;

import com.sixtyseven.animation.AnimationHelper;
import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.config.Pink;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.region.RegionHelper;
import com.sixtyseven.region.RegionHelper2;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.components.ComponentsHelper7;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public final class GoliathRtpScreen extends Screen {
   private static final float a = 22.0F;
   private static final float h = 72.0F;
   private static final float K = 1.2F;
   private static final float Z = 26.0F;
   private static final float i = 34.0F;
   private final @Nullable Screen o;
   private final Consumer<Set<RegionHelper2.RegionData>> k;
   private final Set<RegionHelper2.RegionData> m;
   private final ComponentsHelper4 w = new ComponentsHelper4();
   private final AnimationHelper f = new AnimationHelper(
      0.42F, 0.2F, AnimationInterface.OUT_QUART, AnimationInterface.IN_CUBIC
   );
   private final Map<Object, ComponentsHelper2> E = new HashMap<>();
   private boolean D;
   private boolean F;
   private @Nullable Set<RegionHelper2.RegionData> X;
   private boolean V;
   private boolean s;
   private RegionHelper2.@Nullable RegionData L;
   private RegionHelper2.@Nullable RegionData l;
   private float A;
   private float n;
   private float x;
   private float R;
   private float z;
   private float u;
   private float B;
   private float r;
   private float O;
   private final float[][] y = new float[RegionHelper2.EnumLC.values().length][];
   private float Q;
   private float b;
   private float q;
   private float t;
   private float C;

   public GoliathRtpScreen(
      @Nullable Screen var1, Set<RegionHelper2.RegionData> var2, Consumer<Set<RegionHelper2.RegionData>> var3
   ) {
      super(Text.literal("Goliath RTP"));
      this.o = var1;
      this.k = var3;
      this.m = new LinkedHashSet<>(var2);
      this.f.m$4(true);
      UiHelper.m$0(UiHelper.EnumLA.OPEN);
   }

   @Override
   protected void init() {
      this.w.layout();
   }

   private ComponentsHelper2 k(Object var1) {
      return this.E.computeIfAbsent(var1, var0 -> new ComponentsHelper2(20.0F, 12.0F));
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      if (this.client.world == null) {
         this.renderPanoramaBackground(context, deltaTicks);
      }

      if (Pink.m$0().blur && Pink.m$0().blurStrength > 0) {
         context.applyBlur();
      }
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      ComponentsHelper4 var7 = this.w;
      var7.layout();
      Window var8 = this.client.getWindow();
      var7.m$a(this.client.mouse.getScaledX(var8), this.client.mouse.getScaledY(var8));
      RenderHelper2 var9 = var7.ui;
      var9.m$2(context, var7.base);
      var7.m$9();
      Pink var10 = Pink.m$0();
      AnimationHelper3.m$1(var10.animations, var10.animationSpeed);
      UiHelper2.m$f(var9.dt);
      UiHelper2.m$a(var10.panelOpacity);
      this.f.m$7(var9.dt);
      float var11 = this.f.m$8();
      boolean var12 = !this.D;
      var9.m$p(0.0F, 0.0F, var7.width, var7.height, 0.0F, RenderHelper.m$e(-16317174, 0.4F * var11));
      float var13 = Math.min(var7.height - 72.0F - 52.0F - 34.0F - 150.0F, 468.0F);
      this.B = Math.max(216.0F, (float)Math.floor(var13 / 36.0F) * 36.0F);
      this.x = this.B + 44.0F;
      this.R = 86.0F + this.B + 12.0F + 18.0F + 12.0F + 52.0F + 8.0F + 18.0F + 34.0F + 22.0F;
      this.A = (float)Math.floor((var7.width - this.x) / 2.0F);
      this.n = (float)Math.floor((var7.height - this.R) / 2.0F);
      var9.m$m();
      boolean var14 = var11 < 0.999F;
      if (var14) {
         var9.m$3();
         var9.scale(0.95F + 0.05F * var11, var7.width / 2.0F, var7.height / 2.0F);
         var9.m$1a(0.0F, (1.0F - var11) * 10.0F);
      }

      var9.m$n(var11);
      this.k(var7, var12);
      var9.m$k();
      if (var14) {
         var9.m$9();
      }

      var9.m$j();
      var9.m$n(var11);
      ComponentsHelper5.render(var9, var7.width - 22.0F, var7.height - 22.0F, var7.mouseX, var7.mouseY, var12);
      var9.m$k();
      var9.m$8();
      context.setCursor(var7.m$c());
      if (this.D && this.f.m$2()) {
         this.b();
      }
   }

   private void k(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      float var5 = this.A;
      float var6 = this.n;
      float var7 = this.x;
      ComponentsHelper7.m$b(var4, var5, var6, var7, this.R, 16.0F, 7.0F);
      var4.m$p(var5 + 22.0F, var6 + 22.0F, 34.0F, 34.0F, 11.0F, UiHelper2.accent(0.14F));
      var4.icon(57635, var5 + 22.0F + 17.0F, var6 + 22.0F + 17.0F, 17.0F, UiHelper2.m$0());
      var4.text(InterRegular.BOLD, "Goliath RTP", var5 + 22.0F + 46.0F, var6 + 20.0F, 19.0F, -790792);
      var4.text(
         InterRegular.REGULAR,
         "Pick where to land. /rtp repeats until you're on one.",
         var5 + 22.0F + 46.0F,
         var6 + 43.0F,
         11.5F,
         -9344641
      );
      this.r = var5 + var7 - 22.0F - 28.0F;
      this.O = var6 + 22.0F;
      boolean var8 = var2 && var1.m$6(this.r, this.O, 28.0F, 28.0F);
      float var9 = this.k("close").m$0(var8, var4.dt);
      var4.m$p(this.r, this.O, 28.0F, 28.0F, 9.0F, RenderHelper.m$e(-1, 0.05F * var9));
      var4.icon(57778, this.r + 14.0F, this.O + 14.0F, 14.0F, RenderHelper.m$6(-9344641, -790792, var9));
      if (var8) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      var4.m$p(var5, var6 + 72.0F, var7, 1.0F, 0.0F, 318767103);
      this.z = var5 + 22.0F;
      this.u = var6 + 72.0F + 14.0F;
      float var10 = this.B;
      float var11 = RegionHelper.m$9(var10);
      boolean var12 = var2 && var1.m$6(this.z, this.u, var10, var10);
      RegionHelper2.RegionData var13 = var12
         ? RegionHelper.at(var1.mouseX - this.z, var1.mouseY - this.u, var10)
         : null;
      this.l = var13;
      if (var13 != null && var13.region().hasRtp()) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      boolean var14 = !this.m.isEmpty();
      float var15 = Math.min(2.0F, var11 * 0.22F);
      HudHelper3.m$9(var4, this.z - 4.0F, this.u - 4.0F, var10 + 8.0F, var10 + 8.0F, 9.0F);
      RegionHelper.m$b(var4, this.z, this.u, var10, 1.2F, var15, 5.0F, var4x -> {
         if (!var4x.region().hasRtp()) {
            return 0.16F;
         } else {
            float var5x = this.k((Object)var4x).m$0(var4x.equals(var13), var4.dt);
            float var6x = this.m.contains(var4x) ? 1.0F : (var14 ? 0.34F : 0.62F);
            return Math.min(1.0F, var6x + (1.0F - var6x) * 0.45F * var5x);
         }
      });

      for (RegionHelper2.RegionData var17 : this.m) {
         RegionHelper.m$6(var4, var17, this.z, this.u, var10, 1.2F, var15, 1.5F, -218103809);
      }

      if (var13 != null && var13.region().hasRtp() && !this.m.contains(var13)) {
         RegionHelper.m$6(var4, var13, this.z, this.u, var10, 1.2F, var15, 1.0F, -2130706433);
      }

      RegionHelper.m$5(var4, this.z, this.u, var10, 1.2F, 0.95F, 5.5F, var3 -> {
         if (!var3.region().hasRtp()) {
            return 1090519039;
         } else {
            return !this.m.contains(var3) && !var3.equals(var13) ? (var14 ? -1930170120 : -856428296) : -790280;
         }
      }, -1946157056);
      var4.m$12(this.z - 0.5F, this.u - 0.5F, var10 + 1.0F, var10 + 1.0F, 5.5F, 1.0F, UiHelper2.accent(0.5F));
      double[] var23 = RegionHelper2.m$2(this.client, 1.0F);
      if (var23 != null) {
         float[] var24 = RegionHelper.m$7(var23[0], var23[1], this.z, this.u, var10);
         if (var24 != null) {
            RegionHelper.m$2(var4, var24[0], var24[1], Math.max(3.0F, var11 * 0.42F), UiHelper2.m$0());
         }
      }

      float var25 = this.u + var10 + 12.0F + 9.0F;
      this.k(var4, var5 + 22.0F, var25, var10, var13);
      float var18 = var25 + 9.0F + 12.0F;
      this.k(var1, var5 + 22.0F, var18, var10, var2);
      this.q = var18 + 52.0F + 8.0F + 18.0F;
      this.t = 104.0F;
      this.C = 132.0F;
      this.Q = var5 + 22.0F;
      this.b = var5 + var7 - 22.0F - this.C;
      boolean var19 = var2 && var14 && var1.m$6(this.Q, this.q, this.t, 34.0F);
      boolean var20 = var2 && var14 && var1.m$6(this.b, this.q, this.C, 34.0F);
      float var21 = this.k("clear").m$0(var19, var4.dt);
      float var22 = this.k("go").m$0(var20, var4.dt);
      var4.m$n(var14 ? 1.0F : 0.45F);
      ComponentsHelper7.m$1(var1, this.Q, this.q, this.t, 34.0F, 10.0F, 57778, "Clear", 3, var21, 0.0F);
      ComponentsHelper7.m$1(
         var1, this.b, this.q, this.C, 34.0F, 10.0F, 57635, var14 ? "Go  ·  " + this.m.size() : "Go", 1, var22, 0.0F
      );
      var4.m$k();
      if (var19 || var20) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }
   }

   private void k(RenderHelper2 var1, float var2, float var3, float var4, RegionHelper2.@Nullable RegionData var5) {
      RegionHelper2.RegionData var7 = RegionHelper2.here(this.client);
      if (var5 != null) {
         var1.m$5(var2 + 4.0F, var3, 4.0F, var5.region().color);
         float var17 = var2 + 13.0F;
         var17 += var1.m$15(InterRegular.SEMIBOLD, var5.label(), var17, var3, 12.5F, -790792);
         String var19 = !var5.region().hasRtp() ? "no /rtp, can't be picked" : "/rtp " + var5.region().rtp;
         if (var5.equals(var7)) {
            var19 = var19 + "  ·  you are here";
         }

         var1.m$15(
            InterRegular.MEDIUM, "   " + var19, var17, var3, 11.5F, var5.region().hasRtp() ? -9344641 : -11646887
         );
      } else if (this.m.isEmpty()) {
         String var16 = var7 != null
            ? "You're on " + var7.label() + ". Click or drag to pick goliaths."
            : "Click or drag to pick goliaths.";
         var1.m$15(InterRegular.MEDIUM, var16, var2, var3, 12.0F, -9344641);
      } else {
         int var8 = this.m.size();
         float var9 = var2
            + var1.m$15(InterRegular.SEMIBOLD, var8 == 1 ? "1 goliath" : var8 + " goliaths", var2, var3, 12.5F, -790792);
         StringBuilder var10 = new StringBuilder();
         RegionHelper2.EnumLC[] var11 = RegionHelper2.EnumLC.values();
         int var12 = var11.length;
         int var13 = 0;

         while (true) {
            if (var13 >= var12) {
               var1.m$15(
                  InterRegular.MEDIUM,
                  var1.m$7(InterRegular.MEDIUM, "   " + var10, 11.5F, var4 - (var9 - var2)),
                  var9,
                  var3,
                  11.5F,
                  -9344641
               );
               break;
            }

            RegionHelper2.EnumLC var14 = var11[var13];
            int var15 = this.k(var14);
            if (false) {
               break;
            }

            if (var15 > 0) {
               var10.append(var10.isEmpty() ? "" : ",  ").append(var14.label).append(' ').append(var15);
            }

            var13++;
         }
      }
   }

   private int k(RegionHelper2.EnumLC var1) {
      int var3 = 0;

      for (RegionHelper2.RegionData var5 : this.m) {
         if (var5.region() == var1) {
            var3++;
         }
      }

      return var3;
   }

   private void k(ComponentsHelper4 var1, float var2, float var3, float var4, boolean var5) {
      RenderHelper2 var7 = var1.ui;
      RegionHelper2.EnumLC[] var8 = RegionHelper2.EnumLC.values();
      int[] var9 = new int[]{0, 1, 2, 4, 3, 5, 6};
      float var10 = 6.0F;
      int[][] var11 = new int[][]{{0, 1, 2}, {3, 4, 5, 6}};
      float var12 = var3;

      label77:
      for (int[] var16 : var11) {
         float var17 = (var4 - var10 * (var16.length - 1)) / var16.length;
         float var18 = var2;

         for (int var22 : var16) {
            RegionHelper2.EnumLC var23 = var8[var9[var22]];
            if (false) {
               continue label77;
            }

            int var24 = this.k(var23);
            boolean var25 = var23.hasRtp();
            boolean var26 = var5 && var25 && var1.m$6(var18, var12, var17, 26.0F);
            float var27 = Math.max(
               this.k("chip" + var23).m$0(var26, var7.dt), var24 == var23.size() ? 1.0F : (var24 > 0 ? 0.55F : 0.0F)
            );
            var7.m$n(var25 ? 1.0F : 0.5F);
            ComponentsHelper7.m$5(var7, var18, var12, var17, 26.0F, var27);
            float var28 = var12 + 13.0F;
            var7.m$5(var18 + 13.0F, var28, 3.5F, var23.color);
            int var29 = RenderHelper.m$6(-790792, UiHelper2.m$0(), var27);
            var7.m$15(InterRegular.SEMIBOLD, var23.label, var18 + 22.0F, var28, 11.0F, var25 ? var29 : -9344641);
            String var30 = var25
               ? (var24 > 0 ? var24 + " / " + var23.size() : String.valueOf(var23.size()))
               : "no /rtp";
            var7.m$17(
               InterRegular.MEDIUM,
               var30,
               var18 + var17 - 11.0F,
               var28,
               10.0F,
               var24 > 0 ? UiHelper2.m$0() : -9344641,
               true
            );
            var7.m$k();
            this.y[var23.ordinal()] = var25 ? new float[]{var18, var12, var17, 26.0F} : null;
            if (var26) {
               var1.m$2(StandardCursors.POINTING_HAND);
            }

            var18 += var17 + var10;
            if (false) {
               break;
            }
         }

         var12 += 34.0F;
      }
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      ComponentsHelper4 var4 = this.w;
      var4.m$a(click.x(), click.y());
      if (!this.D && click.button() == 0) {
         if (var4.m$6(this.r, this.O, 28.0F, 28.0F)) {
            this.k();
            return true;
         } else if (var4.m$6(this.z, this.u, this.B, this.B)) {
            RegionHelper2.RegionData var13 = RegionHelper.at(var4.mouseX - this.z, var4.mouseY - this.u, this.B);
            if (var13 != null && var13.region().hasRtp()) {
               this.s = !this.m.contains(var13);
               this.k(var13);
               this.V = true;
               this.L = var13;
               UiHelper.m$0(UiHelper.EnumLA.CLICK, this.s ? 1.1F : 0.9F);
            }

            return true;
         } else {
            for (RegionHelper2.EnumLC var8 : RegionHelper2.EnumLC.values()) {
               float[] var9 = this.y[var8.ordinal()];
               if (var9 != null && var4.m$6(var9[0], var9[1], var9[2], var9[3])) {
                  boolean var10 = this.k(var8) == var8.size();

                  for (RegionHelper2.RegionData var12 : RegionHelper2.m$0()) {
                     if (var12.region() == var8) {
                        if (var10) {
                           this.m.remove(var12);
                        } else {
                           this.m.add(var12);
                        }
                     }
                  }

                  UiHelper.m$0(var10 ? UiHelper.EnumLA.TOGGLE_OFF : UiHelper.EnumLA.TOGGLE_ON);
                  return true;
               }
            }

            if (!this.m.isEmpty() && var4.m$6(this.Q, this.q, this.t, 34.0F)) {
               this.m.clear();
               UiHelper.m$0(UiHelper.EnumLA.TOGGLE_OFF);
               return true;
            } else if (!this.m.isEmpty() && var4.m$6(this.b, this.q, this.C, 34.0F)) {
               this.X();
               return true;
            } else {
               return true;
            }
         }
      } else {
         return true;
      }
   }

   @Override
   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      ComponentsHelper4 var6 = this.w;
      var6.m$a(click.x(), click.y());
      if (this.V && !this.D) {
         RegionHelper2.RegionData var7 = RegionHelper.at(var6.mouseX - this.z, var6.mouseY - this.u, this.B);
         if (var7 != null && var7.region().hasRtp() && !var7.equals(this.L)) {
            boolean var8 = this.s != this.m.contains(var7);
            this.k(var7);
            this.L = var7;
            if (var8) {
               UiHelper.m$0(UiHelper.EnumLA.SNAP, this.s ? 1.1F : 0.9F);
            }
         }
      }

      return true;
   }

   @Override
   public boolean mouseReleased(Click click) {
      this.w.m$a(click.x(), click.y());
      this.V = false;
      this.L = null;
      return true;
   }

   private void k(RegionHelper2.RegionData var1) {
      if (this.s) {
         this.m.add(var1);
      } else {
         this.m.remove(var1);
      }
   }

   @Override
   public boolean keyPressed(KeyInput input) {
      int var3 = input.key();
      if (this.D) {
         return true;
      } else {
         if (var3 == 256) {
            this.k();
         } else if (var3 == 257 || var3 == 335) {
            this.X();
         }

         return true;
      }
   }

   private void X() {
      if (!this.m.isEmpty() && !this.D) {
         this.X = Set.copyOf(this.m);
         this.D = true;
         this.f.m$4(false);
         UiHelper.m$0(UiHelper.EnumLA.SUCCESS);
      }
   }

   private void k() {
      if (!this.D) {
         this.X = null;
         this.D = true;
         this.f.m$4(false);
         UiHelper.m$0(UiHelper.EnumLA.CLOSE);
      }
   }

   private void b() {
      if (!this.F) {
         this.F = true;
         Set var1 = this.X;
         this.client.setScreen(var1 != null ? null : this.o);
         this.k.accept(var1);
      }
   }

   public Set<RegionHelper2.RegionData> picked() {
      return Set.copyOf(this.m);
   }

   public float[] pointOf(RegionHelper2.RegionData var1) {
      float[] var2 = RegionHelper.m$a(var1, this.z, this.u, this.B, 1.2F);
      float var3 = this.w.uiScale;
      return new float[]{(var2[0] + var2[2] / 2.0F) * var3, (var2[1] + var2[3] / 2.0F) * var3};
   }

   public float[] pointOf(RegionHelper2.EnumLC var1) {
      float[] var2 = this.y[var1.ordinal()];
      float var3 = this.w.uiScale;
      return var2 == null ? null : new float[]{(var2[0] + var2[2] / 2.0F) * var3, (var2[1] + var2[3] / 2.0F) * var3};
   }

   public float[] clearPoint() {
      float var1 = this.w.uiScale;
      return new float[]{(this.Q + this.t / 2.0F) * var1, (this.q + 17.0F) * var1};
   }

   @Override
   public void close() {
      this.k();
   }

   @Override
   public void removed() {
      if (!this.F) {
         this.F = true;
         this.k.accept(null);
      }
   }

   @Override
   public boolean shouldPause() {
      return false;
   }

   @Override
   public boolean shouldCloseOnEsc() {
      return false;
   }
}
