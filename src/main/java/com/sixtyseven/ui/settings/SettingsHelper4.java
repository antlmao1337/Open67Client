package com.sixtyseven.ui.settings;

import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper8;
import com.sixtyseven.ui.components.ComponentsInterface2;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class SettingsHelper4 extends ResetToDefault<SettingHelper5> {
   private final ComponentsHelper8 F = new ComponentsHelper8();
   private final ComponentsHelper2 K = new ComponentsHelper2(18.0F, 12.0F);
   private final ComponentsHelper2 D = new ComponentsHelper2();
   private boolean n;

   public SettingsHelper4(SettingHelper5 var1, ComponentsInterface2 var2) {
      super(var1, var2);
      this.F.maxLength = var1.maxLength;
      this.F.placeholder = var1.placeholder;
      this.F.m$9(var1.get());
      this.F.onChange = var1::set;
      this.F.onEnter = this::k;
      this.F.onEscape = this::k;
   }

   private void k() {
      if (this.n) {
         this.n = false;
         UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.3F, 0.5F);
      }
   }

   @Override
   protected void m$o() {
      this.F.m$9(this.setting.get());
   }

   @Override
   public float height(float var1) {
      return 60.0F;
   }

   @Override
   protected void m$7(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var3 = var1.ui;
      if (!this.n && !this.F.text().equals(this.setting.get())) {
         this.F.m$9(this.setting.get());
      }

      if (this.n && var1.focus != this) {
         this.n = false;
      }

      boolean var4 = var2 && this.m$d(var1);
      this.m$g(var1, this.setting.name, this.y + 12.0F, this.x + this.w, var4);
      float var5 = this.y + 24.0F;
      float var6 = 30.0F;
      boolean var7 = var4 && var1.m$6(this.x, var5, this.w, var6);
      float var8 = this.K.m$0(this.n, var3.dt);
      float var9 = this.D.m$0(var7, var3.dt);
      var3.m$p(this.x, var5, this.w, var6, 8.0F, 1157627904);
      var3.m$12(
         this.x,
         var5,
         this.w,
         var6,
         8.0F,
         1.0F,
         RenderHelper.m$6(RenderHelper.m$6(318767103, 520093695, var9), UiHelper2.accent(0.62F), var8)
      );
      this.F
         .render(
            var1,
            InterRegular.REGULAR,
            11.8F,
            this.x + 10.0F,
            var5 + var6 / 2.0F,
            this.w - 20.0F,
            var6,
            this.n,
            -790792
         );
      if (var7) {
         var1.m$2(StandardCursors.IBEAM);
      }
   }

   @Override
   public boolean m$j(ComponentsHelper4 var1, int var2) {
      if (!this.m$d(var1)) {
         if (this.n) {
            this.k();
         }

         return false;
      } else if (var2 == 0 && this.m$3(var1)) {
         return true;
      } else {
         if (var1.m$6(this.x, this.y + 24.0F, this.w, 30.0F)) {
            if (!this.n) {
               UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.25F, 0.6F);
            }

            this.n = true;
            var1.focus = this;
            this.F.m$7();
            this.F.m$4(var1.mouseX, ComponentsHelper4.m$b());
         }

         return true;
      }
   }

   @Override
   public void m$k(ComponentsHelper4 var1) {
      if (this.n) {
         this.F.m$5(var1.mouseX);
      }
   }

   @Override
   public void m$l(ComponentsHelper4 var1, int var2) {
      this.F.m$6();
   }

   @Override
   public boolean m$f(ComponentsHelper4 var1, int var2, int var3) {
      if (!this.n) {
         return false;
      } else {
         this.F.m$3(var2, var3);
         if (!this.n && var1.focus == this) {
            var1.focus = null;
         }

         return true;
      }
   }

   @Override
   public boolean m$2(ComponentsHelper4 var1, int var2) {
      return this.n && this.F.m$0(var2);
   }

   public boolean m$8() {
      return this.n;
   }

   public void m$c(ComponentsHelper4 var1) {
      this.n = true;
      var1.focus = this;
      this.F.m$8();
      this.F.m$7();
   }

   @Override
   public void m$5() {
      this.n = false;
   }
}
