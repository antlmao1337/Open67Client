package com.sixtyseven.legacy;

import com.sixtyseven.config.Imported;
import com.sixtyseven.legacy.setting.SettingHelper4;
import com.sixtyseven.legacy.setting.SettingHelper6;
import com.sixtyseven.legacy.setting.SettingHelper9;
import com.sixtyseven.module.setting.SettingHelper2;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsInterface2;
import com.sixtyseven.ui.pickers.PickersHelper;
import com.sixtyseven.ui.pickers.PickersInterface;
import com.sixtyseven.ui.pickers.PickersInterface2;
import com.sixtyseven.ui.pickers.PickersListRecord;
import com.sixtyseven.ui.pickers.SearchItems;
import com.sixtyseven.ui.settings.NoWidgetFor;
import com.sixtyseven.ui.settings.SettingsHelper3;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;

final class LegacyHelper2 {
   private LegacyHelper2() {
   }

   static PickersInterface m$0(final String var0, final SettingHelper4 var1) {
      return new PickersInterface() {
         @Override
         public String title() {
            return var0;
         }

         @Override
         public String searchHint() {
            return "Search blocks";
         }

         @Override
         public List<LegacyHelper2.NestedLD> cells() {
            ArrayList var2 = new ArrayList();

            for (Block var4 : Registries.BLOCK) {
               if (var4 != Blocks.AIR && var4 != Blocks.CAVE_AIR && var4 != Blocks.VOID_AIR) {
                  var2.add(new LegacyHelper2.NestedLD(var1, var4));
               }
            }

            return var2;
         }
      };
   }

   static PickersInterface icons(final String var0, final SettingHelper6 var1) {
      return new PickersInterface() {
         @Override
         public String title() {
            return var0;
         }

         @Override
         public List<LegacyHelper2.NestedLE> cells() {
            ArrayList var2 = new ArrayList();

            for (SettingHelper6.NestedLA var4 : var1.m$8()) {
               var2.add(new LegacyHelper2.NestedLE(var4));
            }

            return var2;
         }
      };
   }

   static PickersInterface m$1(final String var0, final SettingHelper9 var1) {
      return new PickersInterface() {
         @Override
         public String title() {
            return var0;
         }

         @Override
         public String searchHint() {
            return "Search items";
         }

         @Override
         public List<LegacyHelper2.NestedLF> cells() {
            ArrayList var2 = new ArrayList();

            for (Item var4 : Registries.ITEM) {
               if (var4 != Items.AIR) {
                  var2.add(new LegacyHelper2.NestedLF(var1, var4));
               }
            }

            return var2;
         }
      };
   }

   private static final class NestedLD implements PickersInterface2 {
      private final SettingHelper4 b;
      private final Block X;
      private final String l;
      private ItemStack k;

      NestedLD(SettingHelper4 var1, Block var2) {
         this.b = var1;
         this.X = var2;
         this.l = Registries.BLOCK.getId(var2).toString();
      }

      private SettingHelper4.NestedLA k() {
         SettingHelper4.NestedLA var1 = this.b.m$9(this.X);
         return var1 != null ? var1 : this.b.add(this.X, false, this.defaultColor());
      }

      @Override
      public String id() {
         return this.l;
      }

      @Override
      public String defaultName() {
         return SettingHelper4.m$6(this.X);
      }

      @Override
      public String customName() {
         SettingHelper4.NestedLA var1 = this.b.m$9(this.X);
         return var1 == null ? "" : var1.m$0();
      }

      @Override
      public void rename(String var1) {
         if (!var1.isBlank() || this.b.m$9(this.X) != null) {
            this.k().m$2(var1);
         }
      }

      @Override
      public ItemStack icon() {
         if (this.k == null) {
            this.k = PickersHelper.m$0(this.X);
         }

         return this.k;
      }

      @Override
      public boolean selected() {
         return this.b.m$s(this.X);
      }

      @Override
      public void select(boolean var1) {
         SettingHelper4.NestedLA var3 = this.b.m$9(this.X);
         if (var1) {
            this.k().enabled.set(true);
         } else if (var3 != null) {
            if (var3.m$0().isEmpty() && var3.color.get() == this.defaultColor() && !this.b.m$15(this.X)) {
               this.b.m$z(var3);
            } else {
               var3.enabled.set(false);
            }
         }
      }

      @Override
      public boolean tracked() {
         return this.b.m$9(this.X) != null;
      }

      @Override
      public int color() {
         SettingHelper4.NestedLA var1 = this.b.m$9(this.X);
         return var1 != null ? var1.color.get() : this.defaultColor();
      }

      @Override
      public void setColor(int var1) {
         this.k().color.set(var1);
      }

      @Override
      public int defaultColor() {
         Integer var1 = this.b.m$13(this.X);
         return var1 != null ? var1 : PickersHelper.m$1(this.X);
      }
   }

   private static final class NestedLE implements PickersInterface2 {
      private final SettingHelper6.NestedLA k;
      private ItemStack X;

      NestedLE(SettingHelper6.NestedLA var1) {
         this.k = var1;
      }

      @Override
      public String id() {
         return this.k.key();
      }

      @Override
      public String defaultName() {
         return this.k.m$1();
      }

      @Override
      public String customName() {
         return this.k.m$0();
      }

      @Override
      public void rename(String var1) {
         this.k.m$5(var1);
      }

      @Override
      public ItemStack icon() {
         if (this.X == null) {
            this.X = new ItemStack(this.k.icon());
         }

         return this.X;
      }

      @Override
      public boolean selected() {
         return this.k.enabled.get();
      }

      @Override
      public void select(boolean var1) {
         this.k.enabled.set(var1);
      }

      @Override
      public boolean tracked() {
         return true;
      }

      @Override
      public int color() {
         return this.k.color.get();
      }

      @Override
      public void setColor(int var1) {
         if (var1 == this.k.color.m$5()) {
            this.k.color.m$11();
         } else {
            this.k.color.set(var1);
         }
      }

      @Override
      public int defaultColor() {
         return this.k.color.m$5();
      }

      @Override
      public String keywords() {
         return this.k.m$2();
      }
   }

   private static final class NestedLF implements PickersInterface2 {
      private final SettingHelper9 l;
      private final Item k;
      private final String a;
      private ItemStack b;
      private ItemStack X = ItemStack.EMPTY;

      NestedLF(SettingHelper9 var1, Item var2) {
         this.l = var1;
         this.k = var2;
         this.a = Registries.ITEM.getId(var2).toString();
      }

      @Override
      public String id() {
         return this.a;
      }

      @Override
      public String defaultName() {
         return this.k.getName().getString();
      }

      @Override
      public String customName() {
         return "";
      }

      @Override
      public void rename(String var1) {
      }

      @Override
      public ItemStack icon() {
         if (this.b == null) {
            this.b = new ItemStack(this.k);
         }

         return this.b;
      }

      @Override
      public boolean selected() {
         SettingHelper9.SourceData var1 = this.l.m$12(this.k);
         return var1 != null && var1.enabled();
      }

      @Override
      public boolean selectable() {
         return this.l.m$12(this.k) != null;
      }

      @Override
      public void select(boolean var1) {
         SettingHelper9.SourceData var2 = this.l.m$12(this.k);
         if (var2 != null) {
            this.l.m$1h(var2, new SettingHelper9.SourceData(var2.source(), var2.target(), var1));
         }
      }

      @Override
      public boolean tracked() {
         return this.selectable();
      }

      @Override
      public int color() {
         return UiHelper2.accent() | 0xFF000000;
      }

      @Override
      public void setColor(int var1) {
      }

      @Override
      public int defaultColor() {
         return this.color();
      }

      @Override
      public String subline() {
         SettingHelper9.SourceData var1 = this.l.m$12(this.k);
         return var1 == null ? "" : var1.target().getName().getString();
      }

      @Override
      public String keywords() {
         return this.subline();
      }

      @Override
      public ItemStack trailIcon() {
         SettingHelper9.SourceData var1 = this.l.m$12(this.k);
         if (var1 == null) {
            return ItemStack.EMPTY;
         } else {
            if (this.X.getItem() != var1.target()) {
               this.X = new ItemStack(var1.target());
            }

            return this.X;
         }
      }

      @Override
      public PickersListRecord editor(ComponentsInterface2 var1) {
         SearchItems var4 = new SearchItems(this.k, () -> {
            SettingHelper9.SourceData var1x = this.l.m$12(this.k);
            return var1x == null ? null : var1x.target();
         }, var1x -> this.l.m$x(this.k, var1x));
         NoWidgetFor var5 = new NoWidgetFor();
         var5.add(var4, null);
         SettingHelper2 var6 = new SettingHelper2("Remove", "Remove", true, () -> {
            SettingHelper9.SourceData var1x = this.l.m$12(this.k);
            if (var1x != null) {
               this.l.m$z(var1x);
               Imported.m$d();
            }
         });
         var6.m$r(this::selectable);
         var5.add(new SettingsHelper3(var6, var1), var6);
         return new PickersListRecord(var5, var4, var4::m$b);
      }
   }
}
