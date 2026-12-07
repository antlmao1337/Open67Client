package com.sixtyseven.ui.pickers;

import com.sixtyseven.module.setting.SettingHelper3;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsInterface2;
import com.sixtyseven.ui.settings.ResetToDefault;
import java.util.List;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.item.ItemStack;

public final class Choose extends ResetToDefault<SettingHelper3<?>> {
   private static final float D = 22.0F;
   private static final float n = 3.0F;
   private static final float u = 60.0F;
   private final PickersInterface F;
   private List<? extends PickersInterface2> K;

   public Choose(SettingHelper3<?> var1, PickersInterface var2, ComponentsInterface2 var3) {
      super(var1, var3);
      this.F = var2;
   }

   @Override
   public float height(float var1) {
      return 60.0F;
   }

   @Override
   protected void m$7(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var3 = var1.ui;
      if (this.K == null) {
         this.K = this.F.cells();
      }

      boolean var4 = var2 && this.m$d(var1);
      this.m$g(var1, this.setting.name, this.y + 12.0F, this.x + this.w, var4);
      float var5 = this.y + 40.0F;
      this.k(var3, var5);
      ComponentsHelper7.m$1(
         var1, this.x + this.w - 60.0F, var5 - 12.0F, 60.0F, 24.0F, 7.0F, 0, "Choose", 0, this.hover.value, 0.0F
      );
      if (var4) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }
   }

   private void k(RenderHelper2 var1, float var2) {
      int var4 = 0;

      for (PickersInterface2 var6 : this.K) {
         if (var6.selected()) {
            var4++;
         }
      }

      if (var4 == 0) {
         var1.m$15(InterRegular.REGULAR, "Nothing selected", this.x, var2, 10.5F, -9344641);
      } else {
         int var13 = Math.max(1, (int)((this.w - 60.0F - 8.0F + 3.0F) / 25.0F));
         int var14 = var4 > var13 ? Math.max(1, var13 - 1) : var4;
         float var7 = this.x;
         int var8 = 0;

         for (PickersInterface2 var10 : this.K) {
            if (var10.selected()) {
               int var11 = 0xFF000000 | var10.color();
               var1.m$p(var7, var2 - 11.0F, 22.0F, 22.0F, 6.0F, RenderHelper.m$e(var11, 0.2F));
               ItemStack var12 = var10.icon();
               if (var12.isEmpty()) {
                  var1.m$14(
                     InterRegular.BOLD, PickersHelper.initials(var10.defaultName()), var7 + 11.0F, var2, 8.5F, -5791816
                  );
               } else {
                  var1.m$f(var12, var7 + 11.0F, var2, 16.0F);
               }

               var7 += 25.0F;
               if (++var8 == var14) {
                  break;
               }
            }
         }

         if (var4 > var14) {
            var1.m$15(InterRegular.MEDIUM, "+" + (var4 - var14), var7 + 2.0F, var2, 10.5F, -9344641);
         }
      }
   }

   @Override
   public boolean m$j(ComponentsHelper4 var1, int var2) {
      if (!this.m$d(var1)) {
         return false;
      } else {
         if (var2 == 0 && !this.m$3(var1)) {
            this.host.openModal(new All(this.F, this.host));
         }

         return true;
      }
   }
}
