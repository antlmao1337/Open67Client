package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.CoordSnapperContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper6;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.ui.components.ComponentsHelper5;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;

public abstract class CoordSnapperModule extends Keybind {
   public final SettingHelper8 format = this.m$3p("Format", "X Y Z", "X Y Z", "JSON", "Command")
      .m$5("Clipboard format");
   public final SettingHelper8 target = this.m$3p("Target", "Looked-at Block", "Looked-at Block", "Player")
      .m$5("Which coordinates to copy");
   public final SettingHelper6 copyKey = this.key("Copy key", InputUtil.UNKNOWN_KEY)
      .m$5("Press to copy the coordinates");
   public final SettingHelper7 notify = this.m$o("Notify", true).m$5("Show a confirmation when copied");

   protected abstract CoordSnapperContract m$1s();

   protected CoordSnapperModule() {
      super("Coord Snapper", ModuleCategory.UTILITY, "Copies the coordinates you look at with one key.");
   }

   @Override
   public void m$46(Key var1) {
      if (this.copyKey.m$1() && var1.equals(this.copyKey.get())) {
         this.k();
      }
   }

   private void k() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null) {
         BlockPos var2 = this.target.is("Player") ? var1.player.getBlockPos() : k(var1);
         if (var2 == null) {
            if (this.notify.on()) {
               ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.INFO, 57516, "Coord Snapper", "No block in view");
            }
         } else {
            CoordSnapperContract var3 = this.m$1s();
            if (var3 != null) {
               String var4 = var3.format(this.format.get(), var2.getX(), var2.getY(), var2.getZ());
               var1.keyboard.setClipboard(var4);
               if (this.notify.on()) {
                  ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.GOOD, 57502, "Coordinates copied", var4);
               }
            }
         }
      }
   }

   private static BlockPos k(MinecraftClient var0) {
      HitResult var1 = var0.crosshairTarget;
      return var1 instanceof BlockHitResult var2 && var1.getType() == Type.BLOCK ? var2.getBlockPos() : null;
   }

   @Override
   public String m$31() {
      return this.format.get();
   }
}
