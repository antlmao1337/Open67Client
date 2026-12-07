package com.sixtyseven.ui.clickgui.stats;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class StatsHelper2 {
   private final String[] r;
   private final ComponentsHelper2[] l;
   private final AnimationHelper2 q = new AnimationHelper2(0.0F, 520.0F, 38.0F);
   private final AnimationHelper2 a = new AnimationHelper2(0.0F, 520.0F, 38.0F);
   private final float[] k;
   private final float[] B;
   private boolean X;
   private float O;
   private float b;
   public int selected;

   public StatsHelper2(String... var1) {
      this.r = var1;
      this.l = new ComponentsHelper2[var1.length];
      this.k = new float[var1.length];
      this.B = new float[var1.length];
      int var3 = 0;

      while (var3 < var1.length) {
         this.l[var3] = new ComponentsHelper2(20.0F, 12.0F);
         var3++;
         if (false) {
            break;
         }
      }
   }

   public float m$0(RenderHelper2 var1, float var2) {
      float var4 = 6.0F;

      for (String var8 : this.r) {
         var4 += var1.width(InterRegular.MEDIUM, var8, var2) + 24.0F;
         if (false) {
            break;
         }
      }

      return var4;
   }

   public void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
      RenderHelper2 var9 = var1.ui;
      this.O = var3;
      this.b = var5;
      float var10 = var4 > 0.0F ? var4 : this.m$0(var9, var6);
      float var11 = var2 + 3.0F;
      int var12 = 0;

      while (var12 < this.r.length) {
         float var13 = var4 > 0.0F
            ? (var10 - 6.0F) / this.r.length
            : var9.width(InterRegular.MEDIUM, this.r[var12], var6) + 24.0F;
         this.k[var12] = var11;
         this.B[var12] = var13;
         var11 += var13;
         var12++;
         if (false) {
            break;
         }
      }

      this.q.m$0(this.k[this.selected]);
      this.a.m$0(this.B[this.selected]);
      if (!this.X) {
         this.q.snap(this.k[this.selected]);
         this.a.snap(this.B[this.selected]);
         this.X = true;
      }

      float var18 = this.q.m$2(var9.dt);
      float var19 = this.a.m$2(var9.dt);
      var9.m$p(var2, var3, var10, var5, 10.0F, 939524096);
      var9.m$12(var2, var3, var10, var5, 10.0F, 1.0F, 318767103);
      var9.m$y(var18, var3 + 4.0F, var19, var5 - 6.0F, 8.0F, 3.0F, 1073741824);
      var9.m$p(var18, var3 + 3.0F, var19, var5 - 6.0F, 8.0F, 402653183);
      var9.m$12(var18, var3 + 3.0F, var19, var5 - 6.0F, 8.0F, 1.0F, 352321535);
      int var14 = 0;

      while (var14 < this.r.length) {
         boolean var15 = var7 && var1.m$6(this.k[var14], var3, this.B[var14], var5);
         float var16 = this.l[var14].m$0(var15, var9.dt);
         if (var15 && var14 != this.selected) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }

         int var17 = var14 == this.selected ? -790792 : RenderHelper.m$6(-9344641, -790792, var16);
         var9.m$14(
            InterRegular.MEDIUM, this.r[var14], this.k[var14] + this.B[var14] / 2.0F, var3 + var5 / 2.0F, var6, var17
         );
         var14++;
         if (false) {
            break;
         }
      }
   }

   public int click(ComponentsHelper4 var1) {
      for (int var3 = 0; var3 < this.r.length; var3++) {
         if (var1.m$6(this.k[var3], this.O, this.B[var3], this.b)) {
            if (var3 != this.selected) {
               this.selected = var3;
               return var3;
            }

            return -2;
         }
      }

      return -1;
   }
}
