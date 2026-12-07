package com.sixtyseven.loader.runtime;

import com.sixtyseven.build.litematica.LitematicaHelper;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.EasyPlaceContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class PlacementFeature extends Keybind {
   private static PlacementFeature D;
   private final ModuleKey K;
   private ClientWorld h;
   private BlockPos F;
   private BlockState x;
   private long n;

   PlacementFeature(ModuleKey var1) {
      super(
         var1.label,
         ModuleCategory.WORLD,
         var1 == ModuleKey.EASY_PLACE
            ? "With Litematica, hold Use to place matching schematic blocks under your crosshair."
            : "With Litematica, place matching held blocks along the blueprint as you aim."
      );
      this.K = var1;
      this.m$2("Placement", "Start placing", false, this::k);
   }

   @Override
   public String m$31() {
      if (D != this) {
         return null;
      } else {
         return this.F == null ? "Placing" : "Awaiting block update";
      }
   }

   private void k() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.isEnabled() && var1.player != null && var1.world != null) {
         if (LitematicaHelper.m$0() && LitematicaHelper.m$5() != null) {
            if (D != null) {
               D.m$41();
            }

            D = this;
            this.h = var1.world;
         } else {
            var1.player.sendMessage(Text.literal("Load a Litematica placement first."), false);
         }
      }
   }

   @Override
   protected void m$41() {
      if (D == this) {
         D = null;
      }

      this.F = null;
      this.x = null;
      this.h = null;
   }

   public static void m$6y(ClientWorld var0, BlockPos var1, BlockState var2) {
      PlacementFeature var4 = D;
      if (var4 != null && var4.h == var0 && var1.equals(var4.F)) {
         if (!var2.equals(var4.x)) {
            var4.k("Placement differs from the schematic. Check the block before restarting.");
         } else {
            var4.F = null;
            var4.x = null;
         }
      }
   }

   private void k(String var1) {
      ClientPlayerEntity var2 = MinecraftClient.getInstance().player;
      if (var2 != null) {
         var2.sendMessage(Text.literal(var1), false);
      }

      this.m$41();
   }

   @Override
   public void m$4f() {
      if (D == this) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2.world != this.h || var2.player == null || var2.interactionManager == null) {
            this.m$41();
         } else if (this.F != null) {
            if (this.h.getTime() - this.n >= 80L) {
               this.k("Placement was not confirmed. Check the block before restarting.");
            }
         } else if (this.K == ModuleKey.SCHEMATIC_BUILDER
            && !var2.options.useKey.isPressed()
            && var2.currentScreen == null
            && var2.crosshairTarget instanceof BlockHitResult var3
            && var3.getType() == Type.BLOCK
            && this.k(var2, var3)) {
            if (var2.interactionManager.interactBlock(var2.player, Hand.MAIN_HAND, var3).isAccepted()) {
               var2.player.swingHand(Hand.MAIN_HAND);
            } else {
               this.k("The placement was declined.");
            }
         }
      }
   }

   public static boolean m$a(MinecraftClient var0, Hand var1, BlockHitResult var2) {
      PlacementFeature var3 = D;
      if (var3 == null || var3.h != var0.world || var1 != Hand.MAIN_HAND) {
         return true;
      } else if (var3.F == null && var3.k(var0, var2)) {
         var3.F = var2.getBlockPos().offset(var2.getSide()).toImmutable();
         var3.x = LitematicaHelper.m$5().getBlockState(var3.F);
         var3.n = var3.h.getTime();
         return true;
      } else {
         return false;
      }
   }

   private boolean k(MinecraftClient var1, BlockHitResult var2) {
      BlockPos var3 = var2.getBlockPos().offset(var2.getSide());
      World var4 = LitematicaHelper.m$5();
      if (var4 == null) {
         this.k("The schematic was unloaded.");
         return false;
      } else if (var4.isChunkLoaded(var3)
         && LitematicaHelper.m$2(var3)
         && !(var1.player.getEyePos().distanceTo(var2.getPos()) > var1.player.getBlockInteractionRange())) {
         BlockState var5 = var4.getBlockState(var3);
         ItemStack var6 = var1.player.getMainHandStack();
         if (var5.isAir()
            || !(var6.getItem() instanceof BlockItem var7 && var7.getBlock() == var5.getBlock() && this.h.isAir(var3))) {
            return false;
         } else if (var1.player.canModifyBlocks() && this.h.getWorldBorder().contains(var3)) {
            boolean[] var10 = new boolean[]{false};
            LitematicaHelper.m$1((var2x, var3x) -> {
               BlockBox var4x = BlockBox.create(var2x, var3x);
               if (var4x.contains(var3)) {
                  var10[0] = true;
               }
            });
            EasyPlaceContract var9 = (EasyPlaceContract)SixtySevenClientMod.effect(this.K);
            return var9 != null && var9.ready(true, true, var10[0], true, false);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
