package com.sixtyseven.emotes;

import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.render.font.InvalidFont;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import java.util.ArrayList;
import java.util.List;

public final class EmotesHelper4 {
   private static final float F = 14.0F;
   private static final float l = 14.0F;
   private static final float k = 8.0F;
   private static final float h = 10.0F;
   private static final float q = 0.5F;
   private static final float a = 0.62F;
   private static final float D = 0.54F;
   private static final float u = 0.22F;
   public final float inner;
   public final float outer;
   private final float b;
   private final float O;
   private final int x;
   private final int n;
   private final EmotesHelper3 r = EmotesHelper3.wheel();
   private final ComponentsHelper2[] K = new ComponentsHelper2[EmotesHelper5.SLOTS];
   private final ComponentsHelper2 X = new ComponentsHelper2(0.0F, 14.0F, 9.0F);
   private final long B = System.nanoTime();
   public static float frozenClock = Float.NaN;

   public EmotesHelper4(float var1, float var2, float var3, float var4, int var5, int var6) {
      this.inner = var1;
      this.outer = var2;
      this.b = var3;
      this.O = var4;
      this.x = var5;
      this.n = var6;
      int var8 = 0;

      while (var8 < this.K.length) {
         this.K[var8] = new ComponentsHelper2(20.0F, 10.0F);
         var8++;
         if (false) {
            break;
         }
      }
   }

   public float clock() {
      return Float.isNaN(frozenClock) ? (float)(System.nanoTime() - this.B) / 1.0E9F : frozenClock;
   }

   public static int m$1(float var0, float var1) {
      double var2 = Math.atan2(var0, -var1);
      if (var2 < 0.0) {
         var2 += Math.PI * 2;
      }

      double var4 = (Math.PI * 2) / EmotesHelper5.SLOTS;
      return (int)Math.floor((var2 + var4 / 2.0) / var4) % EmotesHelper5.SLOTS;
   }

   public void render(RenderHelper2 var1, EmoteType[] var2, float var3, float var4, int var5, int var6) {
      float var8 = (float)((Math.PI * 2) / EmotesHelper5.SLOTS);
      boolean var7 = false;
      float var9 = this.clock();
      float var10 = this.X.m$0(var5 >= 0, var1.dt);
      float var11 = this.inner + (this.outer - this.inner) * 0.54F;
      int var12 = RenderHelper.m$6(
         this.n, RenderHelper.m$e(UiHelper2.accent(), RenderHelper.m$0(this.n) / 255.0F), 0.22F
      );
      int var13 = 0;

      EmotesHelper4 var10000;
      while (true) {
         if (var13 < EmotesHelper5.SLOTS) {
            var10000 = this;
            if (var7) {
               break;
            }

            float var14 = this.K[var13].m$0(var13 == var5, var1.dt);
            float var15 = var13 == var6 ? 1.0F : 0.0F;
            float var16 = Math.max(var14, var15);
            float var17 = var13 * var8 - var8 / 2.0F;
            float var18 = this.outer + this.O * var14;
            if (var16 > 0.01F) {
               var1.m$u(
                  var3, var4, this.inner - 1.0F, var18 + 1.0F, var17, var8, 6.0F, 11.0F, UiHelper2.accent(0.6F * var16)
               );
            }

            label53: {
               var1.m$u(var3, var4, this.inner, var18, var17, var8, 8.0F, 10.0F, RenderHelper.m$6(this.x, var12, var16));
               double var19 = var13 * var8;
               float var21 = (float)Math.sin(var19);
               float var22 = (float)Math.cos(var19);
               float var23 = var11 + this.O * 0.5F * var14;
               float var24 = var3 + var21 * var23;
               float var25 = var4 - var22 * var23;
               EmoteType var26 = var2[var13];
               if (var26 == null) {
                  var1.icon(57628, var24, var25, 14.0F, -11646887);
                  if (!var7) {
                     break label53;
                  }
               }

               float var27 = this.b * (1.0F + 0.14F * var14);
               float var28 = var25 + var27 * 0.5F;
               float var29 = var27 * 0.44F;
               var1.m$y(var24 - var29 / 2.0F, var28 - 2.5F, var29, 5.0F, 2.5F, 6.0F, RenderHelper.m$e(-16777216, 0.5F));
               float var30 = 1.0F - 0.38F * var10 * (1.0F - var16);
               float var31 = Math.abs(var21) < 0.01F ? -Math.signum(var22) : Math.signum(var21);
               float var32 = -var31 * (14.0F + 14.0F * Math.abs(var21));
               this.r.add(var1, var26, var9, var24, var28, var27, var32, var14 * 6.0F, var30);
            }

            var13++;
            if (!var7) {
               continue;
            }
         }

         var10000 = this;
         break;
      }

      float var33 = var10000.outer + this.O + this.b * 0.5F;
      this.r.m$3(var1, var3 - var33, var4 - var33, var33 * 2.0F, var33 * 2.0F);
   }

   public void m$0(
      RenderHelper2 var1, float var2, float var3, float var4, String var5, String var6, InvalidFont var7, float var8
   ) {
      var1.m$5(var2, var3, var4, -434761443);
      var1.m$t(var2, var3, var4, 1.0F, 452984831);
      var var10 = k(var1, var5, var7, var8, (var4 - 8.0F) * 1.72F);
      float var11 = var8 * 1.2F;
      float var12 = var6.isEmpty() ? 0.0F : var8;
      float var13 = var3 - (var10.size() * var11 + var12) / 2.0F + var11 / 2.0F;

      for (String var15 : var10) {
         var1.m$14(var7, var15, var2, var13, var8, -790792);
         var13 += var11;
         if (false) {
            break;
         }
      }

      if (!var6.isEmpty()) {
         var1.m$14(InterRegular.REGULAR, var6, var2, var13 + var8 * 0.1F, var8 * 0.78F, -9344641);
      }
   }

   private static List<String> k(RenderHelper2 var0, String var1, InvalidFont var2, float var3, float var4) {
      ArrayList<String> var6 = new ArrayList<>();
      StringBuilder var7 = new StringBuilder();

      for (String var11 : var1.split(" ")) {
         String var12 = var7.isEmpty() ? var11 : var7 + " " + var11;
         if (!var7.isEmpty() && var0.width(var2, var12, var3) > var4) {
            var6.add(var7.toString());
            var7.setLength(0);
            var7.append(var11);
            if (true) {
               continue;
            }
         }

         var7.setLength(0);
         var7.append(var12);
      }

      var6.add(var7.toString());
      if (var6.size() > 3) {
         var6 = new ArrayList<>(var6.subList(0, 3));
         var6.set(2, (String)var6.get(2) + "...");
      }

      var6.replaceAll(var4x -> var0.m$7(var2, var4x, var3, var4));
      return var6;
   }
}
