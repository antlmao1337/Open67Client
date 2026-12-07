package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.ItemOutlinerContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.shader.OutlineConfig;
import com.sixtyseven.ui.UiHelper2;
import java.lang.reflect.Method;
import java.util.function.Supplier;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.util.InputUtil;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public final class ItemOutlinerModule extends Keybind {
   private static ItemOutlinerModule K;
   public final SettingHelper8 style;
   public final SettingHelper10 color;
   public final SettingHelper10 secondColor;
   public final SettingHelper4 width;
   public final SettingHelper4 glow;
   public final SettingHelper4 glowSize;
   public final SettingHelper4 fill;
   public final SettingHelper4 opacity;
   public final SettingHelper7 shimmer;
   public final SettingHelper4 speed;
   public final SettingHelper7 mainHand;
   public final SettingHelper7 offHand;
   public final SettingHelper8 items;
   private long h;
   private double F;
   private final Supplier<ItemOutlinerContract> n;

   public ItemOutlinerModule(Supplier<ItemOutlinerContract> var1) {
      super(
         "Item Outliner",
         ModuleCategory.VISUAL,
         "A clean glowing outline around the items in your hands.",
         false,
         InputUtil.UNKNOWN_KEY
      );
      this.m$2n("Outline");
      this.style = this.m$3p("Style", "Solid", "Solid", "Gradient", "Rainbow")
         .m$5("One colour, two flowing colours or a soft rainbow");
      this.color = this.color("Color", UiHelper2.EnumLA.PINK.base)
         .m$5("Outline colour; follows the theme until edited");
      this.secondColor = this.color("Second color", UiHelper2.EnumLA.LAVENDER.base)
         .m$5("The colour the gradient flows into");
      this.width = this.number("Width", 2.0, 0.5, 4.0, 0.25, "px").m$5("Thickness of the line around the item");
      this.glow = this.number("Glow", 55.0, 0.0, 100.0, 5.0, "%")
         .m$5("Soft light around the line; 0% is a crisp line only");
      this.glowSize = this.number("Glow size", 8.0, 2.0, 16.0, 1.0, "px").m$5("How far the glow reaches");
      this.fill = this.number("Fill", 0.0, 0.0, 60.0, 5.0, "%").m$5("Tints the item itself in the outline colour");
      this.opacity = this.number("Opacity", 100.0, 10.0, 100.0, 5.0, "%")
         .m$5("Overall strength of the outline and glow");
      this.m$2n("Motion");
      this.shimmer = this.m$o("Shimmer", false).m$5("A soft light now and then sweeps along the outline");
      this.speed = this.number("Speed", 100.0, 0.0, 300.0, 10.0, "%").m$5("Speed of the gradient, rainbow and shimmer");
      this.m$2n("Items");
      this.mainHand = this.m$o("Main hand", true).m$5("Outline the item in your main hand");
      this.offHand = this.m$o("Off hand", true).m$5("Outline the item in your off hand");
      this.items = this.m$3p("Items", "All items", "All items", "Totems only")
         .m$5("Outline every item, or only totems");
      this.secondColor.m$r(() -> this.style.is("Gradient"));
      this.color.m$r(() -> !this.style.is("Rainbow"));
      this.glowSize.m$r(() -> this.glow.m$p() > 0.0);
      this.speed.m$r(() -> !this.style.is("Solid") || this.shimmer.on());
      this.n = var1;
      K = this;
   }

   public static ItemOutlinerModule m$25() {
      return K;
   }

   public static boolean active() {
      return K != null && K.isEnabled() && !ItemOutlinerModule.NestedLA.m$0();
   }

   public boolean m$4k(ItemStack var1, Hand var2) {
      ItemOutlinerContract var3 = this.n.get();
      return var3 != null
         && var3.includes(
            var1.isEmpty(),
            var1.contains(DataComponentTypes.MAP_ID),
            var2 == Hand.MAIN_HAND ? this.mainHand.on() : this.offHand.on(),
            this.items.is("Totems only"),
            var1.isOf(Items.TOTEM_OF_UNDYING)
         );
   }

   public boolean m$4l(PlayerEntity var1) {
      return this.m$4k(var1.getMainHandStack(), Hand.MAIN_HAND) || this.m$4k(var1.getOffHandStack(), Hand.OFF_HAND);
   }

   public int m$52() {
      return this.color.m$e() ? UiHelper2.accent() : this.color.color();
   }

   public int m$5r() {
      return this.secondColor.color();
   }

   public int m$68() {
      return this.style.index();
   }

   public double phase() {
      long var1 = System.nanoTime();
      double var3 = this.h == 0L ? 0.0 : Math.min(0.1, Math.max(0L, var1 - this.h) / 1.0E9);
      this.h = var1;
      this.F = this.F + var3 * this.speed.m$p() / 100.0;
      if (this.F > 3600.0) {
         this.F -= 3600.0;
      }

      return this.F;
   }

   @Override
   protected void m$41() {
      OutlineConfig.m$5();
   }

   private static final class NestedLA {
      private static Object X;
      private static Method b;
      private static boolean k;

      static boolean m$0() {
         if (!k) {
            k = true;
            if (FabricLoader.getInstance().isModLoaded("iris")) {
               try {
                  Class var0 = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
                  X = var0.getMethod("getInstance").invoke(null);
                  b = var0.getMethod("isShaderPackInUse");
               } catch (LinkageError | ReflectiveOperationException var2) {
                  X = null;
               }
            }
         }

         if (X == null) {
            return false;
         } else {
            try {
               return (Boolean)b.invoke(X);
            } catch (RuntimeException | ReflectiveOperationException var1) {
               return false;
            }
         }
      }
   }
}
