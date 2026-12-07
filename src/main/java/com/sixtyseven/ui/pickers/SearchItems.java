package com.sixtyseven.ui.pickers;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.config.Imported;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper8;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import org.jspecify.annotations.Nullable;

public final class SearchItems extends ComponentsHelper {
   private static final int A = 6;
   private static final int D = 6;
   private static final float E = 24.0F;
   private static final float o = 30.0F;
   private static final float L = 60.0F;
   private static final float t = 6.0F;
   private final List<SearchItems.ItemData> B = new ArrayList<>();
   private final List<SearchItems.ItemData> m = new ArrayList<>();
   private final ComponentsHelper8 u = new ComponentsHelper8();
   private final Supplier<@Nullable Item> K;
   private final Consumer<Item> F;
   private final AnimationHelper2 O = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private boolean I;
   private float q;
   private float r;
   private float s;
   private float n;

   public SearchItems(Item var1, Supplier<@Nullable Item> var2, Consumer<Item> var3) {
      this.K = var2;
      this.F = var3;

      for (Item var6 : Registries.ITEM) {
         if (var6 != Items.AIR && var6 != var1) {
            String var7 = var6.getName().getString();
            String var8 = Registries.ITEM.getId(var6).getPath().replace('_', ' ');
            this.B
               .add(
                  new SearchItems.ItemData(
                     var6, new ItemStack(var6), var7, (var7 + " " + var8).toLowerCase(Locale.ROOT)
                  )
               );
         }
      }

      this.u.maxLength = 48;
      this.u.placeholder = "Search items";
      this.u.onChange = var1x -> this.k();
      this.u.onEnter = () -> {
         if (!this.u.text().isBlank() && !this.m.isEmpty()) {
            this.k(this.m.getFirst());
         }
      };
      this.k();
   }

   private void k() {
      this.m.clear();
      String[] var2 = this.u.text().trim().toLowerCase(Locale.ROOT).split("\\s+");
      ArrayList var3 = new ArrayList();

      for (SearchItems.ItemData var5 : this.B) {
         int var6 = All.m$6(var5.text, var2);
         if (var6 == 2) {
            this.m.add(var5);
         } else if (var6 == 1) {
            var3.add(var5);
         }
      }

      this.m.addAll(var3);
      this.O.snap(0.0F);
   }

   public void m$b(ComponentsHelper4 var1) {
      var1.focus = this;
      this.u.m$7();
   }

   private void k(SearchItems.ItemData var1) {
      this.F.accept(var1.item);
      Imported.m$d();
      UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.2F);
   }

   @Override
   public float height(float var1) {
      return 60.0F + 6.0F * (var1 - 6.0F) / 6.0F + 6.0F;
   }

   @Override
   protected void m$7(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      this.s = (this.w - 6.0F) / 6.0F;
      this.q = All.m$2(var1, this.y + 60.0F);
      this.r = All.m$2(var1, this.y + 60.0F + 6.0F * this.s) - this.q;
      Item var5 = this.K.get();
      if (!this.I) {
         this.I = true;
         this.k(var5);
      }

      boolean var6 = var2 && this.m$d(var1);
      float var7 = this.y + 24.0F;
      boolean var8 = var6 && var1.m$6(this.x, var7, this.w, 30.0F);
      boolean var9 = var1.focus == this;
      var4.m$p(this.x, var7, this.w, 30.0F, 8.0F, 1157627904);
      var4.m$12(
         this.x, var7, this.w, 30.0F, 8.0F, 1.0F, var9 ? UiHelper2.accent(0.62F) : (var8 ? 520093695 : 318767103)
      );
      var4.icon(57681, this.x + 14.0F, var7 + 15.0F, 12.0F, -9344641);
      this.u
         .render(var1, InterRegular.REGULAR, 11.8F, this.x + 26.0F, var7 + 15.0F, this.w - 34.0F, 30.0F, var9, -790792);
      if (var8) {
         var1.m$2(StandardCursors.IBEAM);
      }

      int var10 = (this.m.size() + 6 - 1) / 6;
      float var11 = Math.max(0.0F, var10 * this.s - this.r);
      this.O.target = Math.max(0.0F, Math.min(var11, this.O.target));
      float var12 = Math.max(0.0F, Math.min(var11, this.O.m$2(var4.dt)));
      this.n = var12;
      var1.m$8(this.x, this.q, this.w, this.r);
      if (this.m.isEmpty()) {
         var4.m$14(InterRegular.REGULAR, "No matches", this.x + this.w / 2.0F, this.q + this.r / 2.0F, 11.0F, -9344641);
      }

      boolean var13 = var6 && var1.m$6(this.x, this.q, this.w - 6.0F, this.r);
      SearchItems.ItemData var14 = null;
      int var15 = Math.max(0, (int)(var12 / this.s)) * 6;
      int var16 = Math.min(this.m.size(), var15 + 48);
      int var17 = var15;

      while (var17 < var16) {
         SearchItems.ItemData var18 = this.m.get(var17);
         float var19 = this.x + var17 % 6 * this.s;
         float var20 = this.q + var17 / 6 * this.s - var12;
         boolean var21 = var13 && var1.m$6(var19, var20, this.s, this.s);
         if (var21) {
            var14 = var18;
         }

         label84: {
            if (var18.item == var5) {
               var4.m$p(var19 + 1.0F, var20 + 1.0F, this.s - 2.0F, this.s - 2.0F, 8.0F, UiHelper2.accent(0.26F));
               var4.m$12(var19 + 1.0F, var20 + 1.0F, this.s - 2.0F, this.s - 2.0F, 8.0F, 1.0F, UiHelper2.accent(0.7F));
               if (true) {
                  break label84;
               }
            }

            if (var21) {
               var4.m$p(var19 + 1.0F, var20 + 1.0F, this.s - 2.0F, this.s - 2.0F, 8.0F, 402653183);
            }
         }

         var4.m$f(var18.stack, var19 + this.s / 2.0F, var20 + this.s / 2.0F, 32.0F);
         var17++;
         if (false) {
            break;
         }
      }

      var1.m$7();
      if (var14 != null) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      if (var11 > 0.5F) {
         float var22 = Math.max(20.0F, this.r * this.r / (var10 * this.s));
         float var24 = this.q + (this.r - var22) * (var12 / var11);
         var4.m$p(this.x + this.w - 3.0F, var24, 3.0F, var22, 1.5F, 704643071);
      }

      float var23 = this.y + 12.0F;
      float var25 = var4.m$15(InterRegular.REGULAR, "Shows as", this.x, var23, 11.8F, -5791816);
      String var26 = var14 != null ? var14.name : (var5 != null ? var5.getName().getString() : "");
      if (!var26.isEmpty()) {
         String var27 = var4.m$7(InterRegular.MEDIUM, var26, 11.0F, this.w - var25 - 12.0F);
         var4.m$17(
            InterRegular.MEDIUM,
            var27,
            this.x + this.w,
            var23,
            11.0F,
            var14 != null ? -790792 : RenderHelper.m$6(-5791816, UiHelper2.m$0(), 0.6F),
            false
         );
      }
   }

   private void k(@Nullable Item var1) {
      for (int var3 = 0; var3 < this.m.size(); var3++) {
         if (this.m.get(var3).item == var1) {
            this.O.snap(Math.max(0.0F, (var3 / 6 - 3) * this.s));
            return;
         }
      }
   }

   @Override
   public boolean m$j(ComponentsHelper4 var1, int var2) {
      if (!this.m$d(var1)) {
         return false;
      } else {
         if (var1.m$6(this.x, this.y + 24.0F, this.w, 30.0F)) {
            this.m$b(var1);
            this.u.m$4(var1.mouseX, ComponentsHelper4.m$b());
            if (true) {
               return true;
            }
         }

         if (var2 == 0) {
            int var4 = this.k(var1);
            if (var4 >= 0) {
               this.k(this.m.get(var4));
            }
         }

         return true;
      }
   }

   private int k(ComponentsHelper4 var1) {
      if (!var1.m$6(this.x, this.q, this.w - 6.0F, this.r)) {
         return -1;
      } else {
         int var2 = (int)((var1.mouseX - this.x) / this.s);
         int var3 = (int)((var1.mouseY - this.q + this.n) / this.s);
         int var4 = var3 * 6 + var2;
         return var2 < 6 && var4 < this.m.size() ? var4 : -1;
      }
   }

   @Override
   public void m$k(ComponentsHelper4 var1) {
      this.u.m$5(var1.mouseX);
   }

   @Override
   public void m$l(ComponentsHelper4 var1, int var2) {
      this.u.m$6();
   }

   @Override
   public boolean m$m(ComponentsHelper4 var1, double var2) {
      if (!var1.m$6(this.x, this.q, this.w, this.r)) {
         return false;
      } else {
         this.O.m$0(this.O.target - (float)var2 * this.s * 2.0F);
         return true;
      }
   }

   @Override
   public boolean m$f(ComponentsHelper4 var1, int var2, int var3) {
      this.u.m$3(var2, var3);
      return true;
   }

   @Override
   public boolean m$2(ComponentsHelper4 var1, int var2) {
      return this.u.m$0(var2);
   }

   public int m$w() {
      return this.m.size();
   }

   public float[] m$a() {
      return new float[]{this.x + this.s / 2.0F, this.q + this.s / 2.0F - this.n};
   }

   private record ItemData(Item item, ItemStack stack, String name, String text) {
   }
}
