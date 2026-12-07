package com.sixtyseven.hud.widgets;

import com.sixtyseven.media.MediaHelper2;
import com.sixtyseven.media.MediaHelper3;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.render.font.InvalidFont;
import com.sixtyseven.ui.components.ComponentsHelper7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import org.jspecify.annotations.Nullable;

final class WidgetsHelper {
   static final float SIZE = 14.5F;
   static final float ROW = 20.0F;
   private static final float r = 6.0F;
   private static final float a = 22.0F;
   private static final int k = 1392508927;
   private static final int B = 1811939327;
   private @Nullable MediaHelper3 X;
   private float O;
   private @Nullable MediaHelper2 b;
   private List<WidgetsHelper.EntryData> l = List.of();

   static float height(int var0) {
      return var0 * 20.0F + (var0 - 1) * 6.0F;
   }

   void render(
      RenderHelper2 var1,
      MediaHelper3 var2,
      double var3,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      boolean var10
   ) {
      this.k(var1, var2, var7);
      if (!this.l.isEmpty() && this.b != null) {
         double var12 = this.b.m$1(var3);
         float var14 = this.k(var12, var9 * 26.0F, var8);
         var1.m$o(var5 - 4.0F, var6 - 3.0F, var7 + 8.0F, var8 + 6.0F);

         for (int var15 = 0; var15 < this.l.size(); var15++) {
            WidgetsHelper.EntryData var16 = this.l.get(var15);
            float var17 = var6 + var16.y - var14;
            if (!(var17 + var16.h < var6 - 20.0F) && !(var17 > var6 + var8 + 20.0F)) {
               float var18 = MediaHelper2.m$0(var12, var15);
               if (var16.entry.isBreak()) {
                  this.k(var1, var16.entry, var3, var5, var17, var18, k(var17 + var16.h / 2.0F, var6, var8));
               } else {
                  int var19 = var15 < var12 ? 1392508927 : 1811939327;
                  int var20 = RenderHelper.m$6(var19, -790792, var18);

                  for (int var21 = 0; var21 < var16.rows.size(); var21++) {
                     float var22 = var17 + var21 * 20.0F;
                     float var23 = k(var22 + 10.0F, var6, var8);
                     if (!(var23 <= 0.01F)) {
                        var1.m$n(var23);
                        var1.m$m();
                        boolean var24 = var18 > 0.001F && var18 < 0.999F;
                        if (var24) {
                           var1.m$3();
                        }

                        var1.scale(0.955F + 0.045F * var18, var5, var22 + 10.0F);
                        String var25 = var16.rows.get(var21);
                        MediaHelper3.StartData2 var26 = var16.entry.line();
                        if (var16.fallback) {
                           X(var1, var25, var5, var22 + 10.0F, var20, var10);
                        } else if (var26 != null && !var26.words().isEmpty() && var18 > 0.001F) {
                           this.k(var1, var16, var26, var21, var25, var3, var5, var22 + 10.0F, var19, var10);
                        } else {
                           k(var1, var25, var5, var22 + 10.0F, var20, var10);
                        }

                        if (var24) {
                           var1.m$9();
                        }

                        var1.m$j();
                        var1.m$k();
                     }
                  }
               }
            }
         }

         var1.m$l();
      }
   }

   private float k(int var1, float var2, float var3) {
      WidgetsHelper.EntryData var4 = this.l.get(var1);
      return var4.y - Math.min(var2, Math.max(0.0F, var3 - var4.h));
   }

   private float k(double var1, float var3, float var4) {
      if (var1 <= 0.0) {
         return this.k(0, var3, var4);
      } else {
         int var5 = (int)Math.floor(var1);
         int var6 = Math.min(this.l.size() - 1, var5 + 1);
         float var7 = (float)(var1 - var5);
         float var8 = this.k(var5, var3, var4);
         return var8 + (this.k(var6, var3, var4) - var8) * var7;
      }
   }

   private static float k(float var0, float var1, float var2) {
      float var3 = (var0 - var1 + 2.0F) / 10.0F;
      float var4 = (var1 + var2 - var0 + 2.0F) / 10.0F;
      return Math.max(0.0F, Math.min(1.0F, Math.min(var3, var4)));
   }

   private void k(
      RenderHelper2 var1, MediaHelper2.StartData2 var2, double var3, float var5, float var6, float var7, float var8
   ) {
      double var10 = Math.max(1L, var2.end() - var2.start());
      double var12 = Math.max(0.0, Math.min(1.0, (var3 - var2.start()) / var10));
      float var14 = (float)Math.max(0.0, Math.min(1.0, (var2.end() - var3) / 350.0));
      boolean var9 = false;
      float var15 = 1.0F + 0.07F * (float)Math.sin(var3 / 1000.0 * Math.PI * 1.25) * var7;
      float var16 = var6 + 11.0F;
      var1.m$n(var8 * (0.35F + 0.65F * var7) * (var7 > 0.5F ? 0.25F + 0.75F * var14 : 1.0F));
      var1.m$m();
      var1.m$3();
      var1.scale(var15 * (var7 > 0.5F ? 0.7F + 0.3F * var14 : 1.0F), var5 + 15.0F, var16);
      int var17 = 0;

      while (true) {
         if (var17 < 3) {
            float var18 = (float)Math.max(0.0, Math.min(1.0, var12 * 3.0 - var17));
            float var19 = var5 + 4.0F + var17 * 11;
            if (var9) {
               break;
            }

            var1.m$5(var19, var16, 3.4F, 1090519039);
            if (var18 > 0.0F && var7 > 0.01F) {
               var1.m$n(var18 * var7);
               var1.m$5(var19, var16, 3.4F, -790792);
               var1.m$k();
            }

            var17++;
            if (!var9) {
               continue;
            }
         }

         var1.m$9();
         var1.m$j();
         var1.m$k();
         break;
      }
   }

   private void k(
      RenderHelper2 var1,
      WidgetsHelper.EntryData var2,
      MediaHelper3.StartData2 var3,
      int var4,
      String var5,
      double var6,
      float var8,
      float var9,
      int var10,
      boolean var11
   ) {
      k(var1, var5, var8, var9, var10, var11);
      float var13 = 0.0F;
      var var14 = var3.words();

      for (int var15 = 0; var15 < var14.size() && var15 < var2.wordSpans.size(); var15++) {
         float[] var16 = var2.wordSpans.get(var15);
         if ((int)var16[0] == var4) {
            MediaHelper3.StartData3 var17 = (MediaHelper3.StartData3)var14.get(var15);
            if (var6 >= var17.end()) {
               var13 = Math.max(var13, var16[2]);
            } else if (var6 > var17.start()) {
               float var18 = (float)((var6 - var17.start()) / Math.max(1L, var17.end() - var17.start()));
               var13 = Math.max(var13, var16[1] + (var16[2] - var16[1]) * var18);
            }
         }
      }

      if (var13 > 0.0F) {
         var1.m$o(var8 - 2.0F, var9 - 20.0F, var13 + 2.0F, 40.0F);
         k(var1, var5, var8, var9, -790792, false);
         var1.m$l();
      }
   }

   private static void k(RenderHelper2 var0, String var1, float var2, float var3, int var4, boolean var5) {
      if (var5) {
         var0.m$15(
            InterRegular.SEMIBOLD,
            var1,
            var2 + 1.0F,
            var3 + 1.0F,
            14.5F,
            RenderHelper.m$e(-16777216, 0.55F * RenderHelper.m$0(var4) / 255.0F)
         );
      }

      var0.m$15(InterRegular.SEMIBOLD, var1, var2, var3, 14.5F, var4);
   }

   private void k(RenderHelper2 var1, MediaHelper3 var2, float var3) {
      if (var2 != this.X || var3 != this.O) {
         this.X = var2;
         this.O = var3;
         this.b = new MediaHelper2(var2);
         ArrayList var5 = new ArrayList();
         float var6 = 0.0F;
         Iterator var7 = this.b.entries.iterator();

         while (true) {
            if (var7.hasNext()) {
               MediaHelper2.StartData2 var8 = (MediaHelper2.StartData2)var7.next();
               MediaHelper3.StartData2 var9 = var8.line();
               if (false) {
                  break;
               }

               if (var9 == null) {
                  var5.add(new WidgetsHelper.EntryData(var8, List.of(), List.of(), false, var6, 22.0F));
                  var6 += 28.0F;
                  if (true) {
                     continue;
                  }
               }

               boolean var10 = !k(InterRegular.SEMIBOLD, var9.text());
               ArrayList var11 = new ArrayList();
               var var12 = var10
                  ? k(var9.text(), var3)
                  : (
                     var9.words().isEmpty()
                        ? ComponentsHelper7.m$c(var1, InterRegular.SEMIBOLD, var9.text(), 14.5F, var3)
                        : k(var1, var9.words(), var3, var11)
                  );
               float var13 = var12.size() * 20.0F;
               var5.add(new WidgetsHelper.EntryData(var8, var12, var11, var10, var6, var13));
               var6 += var13 + 6.0F;
               if (true) {
                  continue;
               }
            }

            this.l = var5;
            break;
         }
      }
   }

   private static List<String> k(RenderHelper2 var0, List<MediaHelper3.StartData3> var1, float var2, List<float[]> var3) {
      ArrayList var5 = new ArrayList();
      StringBuilder var6 = new StringBuilder();

      for (MediaHelper3.StartData3 var8 : var1) {
         String var9 = var8.text();
         if (!var6.isEmpty() && var0.width(InterRegular.SEMIBOLD, (var6 + var9).stripTrailing(), 14.5F) > var2) {
            var5.add(var6.toString().stripTrailing());
            var6.setLength(0);
            var9 = var9.stripLeading();
         }

         float var10 = var0.width(InterRegular.SEMIBOLD, var6.toString(), 14.5F);
         var6.append((String)var9);
         float var11 = var0.width(InterRegular.SEMIBOLD, var6.toString().stripTrailing(), 14.5F);
         var3.add(new float[]{var5.size(), var10, Math.max(var10, var11)});
         if (false) {
            break;
         }
      }

      var5.add(var6.toString().stripTrailing());
      return var5;
   }

   private static boolean k(InvalidFont var0, String var1) {
      int var3 = 0;

      while (var3 < var1.length()) {
         int var4 = var1.codePointAt(var3);
         var3 += Character.charCount(var4);
         if (var4 > 32 && !var0.m$3(var4)) {
            return false;
         }
      }

      return true;
   }

   private static float k() {
      return 14.5F * InterRegular.SEMIBOLD.capHeight / 7.0F;
   }

   private static List<String> k(String var0, float var1) {
      TextRenderer var3 = MinecraftClient.getInstance().textRenderer;
      float var4 = k();
      ArrayList var5 = new ArrayList();
      StringBuilder var6 = new StringBuilder();
      int var7 = 0;

      while (true) {
         if (var7 >= var0.length()) {
            var5.add(var6.toString().strip());
            break;
         }

         int var8 = var0.codePointAt(var7);
         var7 += Character.charCount(var8);
         if (false) {
            break;
         }

         String var9 = var6 + new String(Character.toChars(var8));
         if (!var6.isEmpty() && var3.getWidth(var9) * var4 > var1) {
            var5.add(var6.toString().strip());
            var6.setLength(0);
         }

         var6.appendCodePoint(var8);
      }

      return var5;
   }

   private static void X(RenderHelper2 var0, String var1, float var2, float var3, int var4, boolean var5) {
      TextRenderer var6 = MinecraftClient.getInstance().textRenderer;
      float var7 = k();
      int var8 = RenderHelper.m$3(var4, var0.m$0());
      if (RenderHelper.m$0(var8) >= 8) {
         var0.m$m();
         var0.m$1a(var2, var3 - 3.5F * var7);
         var0.scale(var7);
         var0.m$b().drawText(var6, var1, 0, 0, var8, var5);
         var0.m$j();
      }
   }

   private record EntryData(
      MediaHelper2.StartData2 entry, List<String> rows, List<float[]> wordSpans, boolean fallback, float y, float h
   ) {
   }
}
