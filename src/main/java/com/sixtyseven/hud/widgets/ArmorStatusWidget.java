package com.sixtyseven.hud.widgets;

import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.loader.contracts.ArmorStatusContract;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public abstract class ArmorStatusWidget extends Background {
   private static final float t = 24.0F;
   private final SettingHelper8 m = this.m$3p("Layout", "Row", "Row", "Column");
   private final SettingHelper8 u = this.m$3p("Durability", "Bar", "Bar + percent", "Percent", "Remaining", "Bar");
   private final SettingHelper7 A = this.m$o("Held items", false);
   private final SettingHelper7 I = this.m$o("Item counts", true);
   private final SettingHelper7 E = this.m$o("Warn when low", true);

   protected abstract ArmorStatusContract m$1s();

   protected ArmorStatusWidget() {
      super("Armor Status", 57688, "Your armour and held items with their durability.", true, 1, 2, 490.0F, 16.0F);
   }

   public void m$13() {
      this.u.set("Bar");
      this.A.set(false);
   }

   private List<ArmorStatusWidget.StackData> k(boolean var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      ArrayList var4 = new ArrayList();
      if (var3.player != null) {
         for (EquipmentSlot var8 : new EquipmentSlot[]{
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
         }) {
            ItemStack var9 = var3.player.getEquippedStack(var8);
            if (!var9.isEmpty()) {
               var4.add(new ArmorStatusWidget.StackData(var9, false));
            }
         }

         if (this.A.on()) {
            for (ItemStack var13 : new ItemStack[]{var3.player.getMainHandStack(), var3.player.getOffHandStack()}) {
               if (!var13.isEmpty()) {
                  var4.add(new ArmorStatusWidget.StackData(var13, true));
               }
            }
         }
      }

      if (var4.isEmpty() && var1) {
         var4.add(new ArmorStatusWidget.StackData(k(new ItemStack(Items.NETHERITE_HELMET), 0.92F), false));
         var4.add(new ArmorStatusWidget.StackData(k(new ItemStack(Items.DIAMOND_CHESTPLATE), 0.61F), false));
         var4.add(new ArmorStatusWidget.StackData(k(new ItemStack(Items.DIAMOND_LEGGINGS), 0.34F), false));
         var4.add(new ArmorStatusWidget.StackData(k(new ItemStack(Items.IRON_BOOTS), 0.08F), false));
         var4.add(new ArmorStatusWidget.StackData(k(new ItemStack(Items.DIAMOND_SWORD), 0.87F), true));
         var4.add(new ArmorStatusWidget.StackData(new ItemStack(Items.ENDER_PEARL, 14), true));
      }

      return var4;
   }

   private static ItemStack k(ItemStack var0, float var1) {
      var0.setDamage(Math.round(var0.getMaxDamage() * (1.0F - var1)));
      return var0;
   }

   @Override
   public void render(RenderHelper2 var1, boolean var2) {
      ArmorStatusContract var4 = this.m$1s();
      if (var4 == null) {
         this.width = 120.0F;
         this.height = 24.0F;
         var1.m$14(InterRegular.MEDIUM, this.name, this.width / 2.0F, 12.0F, 11.5F, -6515539);
      } else {
         var var5 = this.k(var2);
         String var6 = this.u.get();
         boolean var7 = this.m.is("Column");
         boolean var8 = var5.stream().anyMatch(ArmorStatusWidget.StackData::held)
            && var5.stream().anyMatch(var0 -> !var0.held());
         float var9 = 0.0F;
         if (var7 && !var6.equals("Bar")) {
            for (ArmorStatusWidget.StackData var11 : var5) {
               ItemStack var12 = var11.stack();
               String var13 = var12.isDamageable()
                  ? var4.label(var6, var12.getMaxDamage(), var12.getDamage())
                  : (var12.getCount() > 1 ? "×" + var12.getCount() : "");
               var9 = Math.max(var9, var1.width(InterRegular.SEMIBOLD, var13, 13.5F, true));
               if (false) {
                  break;
               }
            }
         }

         float var14 = var1.m$g(24.0F);
         ArmorStatusContract.WidthData var15 = var4.layout(var7, var6, var14, var5.size(), var8, var9);
         this.width = var15.width();
         this.height = var15.height();
         if (!var5.isEmpty()) {
            if (var7) {
               this.k(var1, var5, var15, var4);
            } else {
               this.k(var1, var5, var15, var4, var14);
            }
         }
      }
   }

   private void k(
      RenderHelper2 var1,
      List<ArmorStatusWidget.StackData> var2,
      ArmorStatusContract.WidthData var3,
      ArmorStatusContract var4,
      float var5
   ) {
      boolean var7 = var3.bar();
      boolean var8 = var3.text();
      float var9 = var3.columnWidth();
      float var10 = 11.0F;
      HudHelper3.m$1(var1, this, 0.0F, 0.0F, this.width, this.height, 10.0F);
      float var11 = 7.0F;
      boolean var12 = false;

      for (ArmorStatusWidget.StackData var14 : var2) {
         if (var14.held() && var12) {
            var1.m$p(var11 + var10 / 2.0F - 0.5F, 10.0F, 1.0F, this.height - 20.0F, 0.0F, 352321535);
            var11 += var10;
            var12 = false;
         }

         var12 |= !var14.held();
         float var15 = var11 + var9 / 2.0F;
         float var16 = 5.0F + var5 / 2.0F;
         ItemStack var17 = var14.stack();
         boolean var18 = var17.isDamageable();
         float var19 = var18 ? var4.fraction(var17.getMaxDamage(), var17.getDamage()) : 1.0F;
         this.k(var1, var15, var16, var18 && var19 < 0.15F);
         var1.m$f(var17, var15, var16, 24.0F);
         if (this.I.on() && var17.getCount() > 1) {
            HudHelper3.m$8(
               var1,
               InterRegular.BOLD,
               String.valueOf(var17.getCount()),
               var15 + var5 / 2.0F + 2.0F,
               var16 + var5 / 2.0F - 3.0F,
               11.5F,
               -1
            );
         }

         float var20 = 5.0F + var5 + 3.0F;
         if (var18) {
            int var21 = HudHelper3.m$2(var19);
            if (var7) {
               var1.m$p(var15 - 11.0F, var20, 22.0F, 3.0F, 1.5F, 1929379840);
               var1.m$p(var15 - 11.0F, var20, Math.max(3.0F, 22.0F * var19), 3.0F, 1.5F, var21);
               var20 += 3.0F;
            }

            if (var8) {
               var1.m$14(
                  InterRegular.SEMIBOLD,
                  var4.label(this.u.get(), var17.getMaxDamage(), var17.getDamage()),
                  var15,
                  var20 + 9.0F,
                  11.5F,
                  var19 < 0.15F ? -219739 : -790792
               );
            }
         } else if (var8 && var17.getCount() > 1 && !this.I.on()) {
            var1.m$14(
               InterRegular.SEMIBOLD, "×" + var17.getCount(), var15, var20 + (var7 ? 3 : 0) + 9.0F, 11.5F, -6515539
            );
         }

         var11 += var9;
      }
   }

   private void k(
      RenderHelper2 var1,
      List<ArmorStatusWidget.StackData> var2,
      ArmorStatusContract.WidthData var3,
      ArmorStatusContract var4
   ) {
      boolean var6 = var3.bar();
      boolean var7 = var3.text();
      float var8 = 36.0F;
      HudHelper3.m$1(var1, this, 0.0F, 0.0F, this.width, this.height, 10.0F);
      float var9 = 6.0F;
      boolean var10 = false;

      for (ArmorStatusWidget.StackData var12 : var2) {
         if (var12.held() && var10) {
            var1.m$p(10.0F, var9 + 1.0F, this.width - 20.0F, 1.0F, 0.0F, 352321535);
            var10 = false;
         }

         var10 |= !var12.held();
         ItemStack var13 = var12.stack();
         float var14 = 20.0F;
         float var15 = var9 + var8 / 2.0F;
         boolean var16 = var13.isDamageable();
         float var17 = var16 ? var4.fraction(var13.getMaxDamage(), var13.getDamage()) : 1.0F;
         this.k(var1, var14, var15, var16 && var17 < 0.15F);
         var1.m$f(var13, var14, var15, 24.0F);
         float var18 = 42.0F;
         if (var16) {
            int var19 = HudHelper3.m$2(var17);
            if (var7) {
               var1.m$15(
                  InterRegular.SEMIBOLD,
                  var4.label(this.u.get(), var13.getMaxDamage(), var13.getDamage()),
                  var18,
                  var6 ? var15 - 4.0F : var15,
                  13.5F,
                  var19,
                  true
               );
            }

            if (var6) {
               float var20 = var7 ? var15 + 6.0F : var15 - 2.0F;
               var1.m$p(var18, var20, 46.0F, 4.0F, 2.0F, 1929379840);
               var1.m$p(var18, var20, Math.max(2.0F, 46.0F * var17), 4.0F, 2.0F, var19);
            }
         } else if (var13.getCount() > 1) {
            var1.m$15(InterRegular.SEMIBOLD, "×" + var13.getCount(), var18, var15, 13.5F, -790792, true);
         }

         var9 += var8;
      }
   }

   private void k(RenderHelper2 var1, float var2, float var3, boolean var4) {
      if (var4 && this.E.on()) {
         float var5 = 0.55F + 0.45F * (float)Math.sin(var1.time * 6.5);
         var1.m$y(var2 - 14.0F, var3 - 14.0F, 28.0F, 28.0F, 14.0F, 8.0F, RenderHelper.m$e(-495247, 0.55F * var5));
      }
   }

   private record StackData(ItemStack stack, boolean held) {
   }
}
