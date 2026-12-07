package com.sixtyseven.ui.clickgui;

import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsHelper8;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.texture.TextureSetup;

public final class PanelGui {
   public static final float H = 34.0F;
   private static final float a = 320.0F;
   private static final float B = 120.0F;
   private static final float q = 32.0F;
   private static final float h = 24.0F;
   private final BackToModules.CallbackLA O;
   public final ComponentsHelper8 search = new ComponentsHelper8();
   public boolean focused;
   public int resultCount;
   private final ComponentsHelper2 b = new ComponentsHelper2(14.0F, 10.0F);
   private final ComponentsHelper2 l = new ComponentsHelper2(14.0F, 10.0F);
   private final ComponentsHelper2 k = new ComponentsHelper2(14.0F, 10.0F);
   private final ComponentsHelper2 r = new ComponentsHelper2();
   public float x;
   public float y;
   public float w;
   private float X;
   private static final String[] c = new String[]{"Search modules...", "Panel GUI", "Layout", "1 result", " results"};

   public PanelGui(BackToModules.CallbackLA var1) {
      this.O = var1;
      this.search.placeholder = "Search modules...";
      this.search.maxLength = 40;
      this.search.onChange = var1::searchChanged;
      this.search.onEnter = var1::searchSubmitted;
   }

   public void render(ComponentsHelper4 var1, boolean var2, TextureSetup var3) {
      RenderHelper2 var4 = var1.ui;
      float var5 = var4.dt;
      this.X = var1.width;
      this.w = 320.0F;
      this.x = (var1.width - this.w) / 2.0F;
      float var6 = this.y + 17.0F;
      float var7 = this.y + 1.0F;
      boolean var8 = var2 && var1.m$6(24.0F, var7, 120.0F, 32.0F);
      boolean var9 = var2 && var1.m$6(var1.width - 24.0F - 120.0F, var7, 120.0F, 32.0F);
      float var10 = this.l.m$0(var8, var5);
      float var11 = this.k.m$0(var9 || this.O.layoutMenuOpen(), var5);
      ComponentsHelper7.m$5(var4, 24.0F, var7, 120.0F, 32.0F, var10);
      var4.m$14(
         InterRegular.SEMIBOLD,
         "Panel GUI",
         84.0F,
         var7 + 16.0F,
         12.0F,
         RenderHelper.m$6(-790792, UiHelper2.m$0(), var10)
      );
      ComponentsHelper7.m$5(var4, var1.width - 24.0F - 120.0F, var7, 120.0F, 32.0F, var11);
      var4.m$14(
         InterRegular.SEMIBOLD,
         "Layout",
         var1.width - 24.0F - 60.0F,
         var7 + 16.0F,
         12.0F,
         RenderHelper.m$6(-790792, UiHelper2.m$0(), var11)
      );
      if (var8 || var9) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      boolean var12 = var2 && var1.m$6(this.x, this.y, this.w, 34.0F);
      float var13 = this.b.m$0(this.focused || var12, var5);
      ComponentsHelper7.m$5(var4, this.x, this.y, this.w, 34.0F, var13);
      var4.icon(57681, this.x + 18.0F, var6, 13.0F, RenderHelper.m$6(-9344641, UiHelper2.m$0(), var13));
      boolean var14 = !this.search.text().isEmpty();
      float var15 = 14.0F;
      if (var14) {
         String var16 = this.resultCount == 1 ? "1 result" : this.resultCount + " results";
         float var17 = var4.width(InterRegular.REGULAR, var16, 10.5F);
         float var18 = this.x + this.w - 28.0F;
         boolean var19 = var2 && var1.m$6(var18, var6 - 10.0F, 20.0F, 20.0F);
         float var20 = this.r.m$0(var19, var5);
         var4.m$p(var18, var6 - 10.0F, 20.0F, 20.0F, 10.0F, RenderHelper.m$e(-1, 0.08F * var20));
         var4.icon(57778, var18 + 10.0F, var6, 11.0F, RenderHelper.m$6(-9344641, -790792, var20));
         var4.m$15(
            InterRegular.REGULAR, var16, var18 - 6.0F - var17, var6, 10.5F, this.resultCount == 0 ? -219739 : -9344641
         );
         var15 = var17 + 40.0F;
         if (var19) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }
      }

      this.search
         .render(
            var1,
            InterRegular.MEDIUM,
            12.5F,
            this.x + 34.0F,
            var6,
            this.w - 34.0F - var15,
            34.0F,
            this.focused,
            -790792
         );
      if (var12 && !var14) {
         var1.m$2(StandardCursors.IBEAM);
      }
   }

   public boolean m$0(ComponentsHelper4 var1) {
      float var2 = this.y + 1.0F;
      return var1.m$6(this.x, this.y, this.w, 34.0F)
         || var1.m$6(24.0F, var2, 120.0F, 32.0F)
         || var1.m$6(this.X - 24.0F - 120.0F, var2, 120.0F, 32.0F);
   }

   public boolean m$1(ComponentsHelper4 var1, int var2) {
      float var3 = this.y + 17.0F;
      float var4 = this.y + 1.0F;
      if (var2 == 0 && var1.m$6(24.0F, var4, 120.0F, 32.0F)) {
         this.m$3(false);
         this.O.switchStyle();
         return true;
      } else if (var2 == 0 && var1.m$6(this.X - 24.0F - 120.0F, var4, 120.0F, 32.0F)) {
         this.m$3(false);
         this.O.openLayoutMenu(this.X - 24.0F, var4 + 32.0F + 6.0F);
         UiHelper.m$0(UiHelper.EnumLA.CLICK, 0.9F);
         return true;
      } else if (!var1.m$6(this.x, this.y, this.w, 34.0F)) {
         if (this.focused) {
            this.m$3(false);
         }

         return false;
      } else if (!this.search.text().isEmpty() && var1.m$6(this.x + this.w - 28.0F, var3 - 10.0F, 20.0F, 20.0F)) {
         this.search.m$9("");
         this.O.searchChanged("");
         UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.3F, 0.7F);
         return true;
      } else {
         this.m$3(true);
         this.search.m$4(var1.mouseX, ComponentsHelper4.m$b());
         return true;
      }
   }

   public void m$2() {
      this.search.m$6();
   }

   public void m$3(boolean var1) {
      if (this.focused != var1) {
         this.focused = var1;
         this.search.m$7();
         if (var1) {
            UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.3F, 0.6F);
         }
      }
   }
}
