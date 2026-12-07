package com.sixtyseven.roles;

import com.sixtyseven.render.RenderHelper2;

public final class RolesHelper3 {
   private static final String[] X = new String[]{
      "...#...", "..###..", "#######", "#######", ".#####.", ".#####.", ".##.##."
   };
   private static final String[] b = new String[]{
      "...#...", "..#.#..", "##...##", "#.....#", ".#...#.", ".#.#.#.", ".##.##."
   };
   private static final String[] k = new String[]{
      ".............#",
      "...........##.",
      "...##########.",
      "#..###....##.#",
      "######....##..",
      "############..",
      "############..",
      "############..",
      "#..#########..",
      "...#########.."
   };

   private RolesHelper3() {
   }

   public static void m$2(RenderHelper2 var0, float var1, float var2, float var3, int var4) {
      k(var0, X, 1.0F, var1, var2, var3, var4);
   }

   public static void m$1(RenderHelper2 var0, float var1, float var2, float var3, int var4) {
      k(var0, b, 1.0F, var1, var2, var3, var4);
   }

   public static void m$0(RenderHelper2 var0, float var1, float var2, float var3, int var4) {
      k(var0, k, 0.5F, var1, var2, var3, var4);
   }

   private static void k(RenderHelper2 var0, String[] var1, float var2, float var3, float var4, float var5, int var6) {
      float var10;
      boolean var11;
      float var13;
      float var14;
      label54: {
         float var8 = var0.m$i();
         float var9 = Math.max(1, Math.round(var5 * var8)) * var2;
         var10 = var9 / var8;
         var11 = var9 == Math.floor(var9);
         float var12 = var1.length * var10;
         var13 = var3;
         var14 = var4 - var12 / 2.0F;
         if (var11) {
            var13 = var0.m$z(var3);
            var14 = var0.m$10(var14);
            if (true) {
               break label54;
            }
         }

         var0.m$3();
      }

      int var15 = var1[0].length();

      for (int var16 = 0; var16 < var1.length; var16++) {
         String var17 = var1[var16];

         for (int var18 = 0; var18 < var15; var18++) {
            if (var17.charAt(var18) == '#') {
               int var19 = var18;

               while (var18 + 1 < var15 && var17.charAt(var18 + 1) == '#') {
                  var18++;
               }

               var0.m$p(var13 + var19 * var10, var14 + var16 * var10, (var18 - var19 + 1) * var10, var10, 0.0F, var6);
            }
         }
      }

      if (!var11) {
         var0.m$9();
      }
   }
}
