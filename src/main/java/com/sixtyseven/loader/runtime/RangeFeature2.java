package com.sixtyseven.loader.runtime;

import com.sixtyseven.legacy.render.RenderHelper3;
import com.sixtyseven.legacy.render.RenderHelper6;
import com.sixtyseven.legacy.render.RenderHelper9;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.BlockEntityEspContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.render.shader.ShaderHelper2;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;

final class RangeFeature2 extends Keybind {
   private final ModuleKey D;
   private final SettingHelper4 K;
   private final RenderHelper6<BlockPos> h;
   private final RenderHelper9 F;
   private List<BlockPos> x;
   private BlockPos n;

   RangeFeature2(ModuleKey var1) {
      super(var1.label, ModuleCategory.WORLD, switch (var1) {
         case CLUSTER_ESP -> "Outline grown amethyst clusters. On servers, inspect the cluster under your crosshair.";
         case BLOCK_ENTITY_DEBUG -> "Inspect the block entity under your crosshair.";
         default -> "Outline block entities. On servers, inspect the block under your crosshair.";
      });
      this.h = new RenderHelper6<>(6, 8192, 12, 512);
      this.x = List.of();
      this.D = var1;
      this.K = this.number("Range", 96.0, 4.0, 128.0, 4.0, " blocks");
      this.F = var1 == ModuleKey.CLUSTER_ESP
         ? new RenderHelper9(var0 -> var0.isOf(Blocks.AMETHYST_CLUSTER), 12, 8, 512, 128.0)
         : null;
      ShaderHelper2.m$0(this::k);
      ShaderHelper2.m$1(
         (var2, var3, var4, var5) -> {
            MinecraftClient var7 = MinecraftClient.getInstance();
            ClientWorld var8 = var7.world;
            if (var7.player != null
               && var8 != null
               && SixtySevenClientMod.effect(var1) instanceof BlockEntityEspContract var9) {
               for (BlockPos var11 : this.x) {
                  if (var8.isChunkLoaded(var11)
                     && var9.includes(var11.getSquaredDistance(var7.player.getEntityPos()), this.K.m$p())
                     && (
                        this.F != null
                           ? var8.getBlockState(var11).isOf(Blocks.AMETHYST_CLUSTER)
                           : var8.getBlockEntity(var11) != null
                     )) {
                     int var12 = this.F != null ? -3829249 : -20911;
                     RenderHelper3.m$4(
                        var2,
                        var3,
                        var4,
                        var11.getX(),
                        var11.getY(),
                        var11.getZ(),
                        var11.getX() + 1,
                        var11.getY() + 1,
                        var11.getZ() + 1,
                        var12,
                        1.5F
                     );
                     if (false) {
                        break;
                     }
                  }
               }

               if (!this.x.isEmpty()) {
                  RenderHelper3.m$1(var2);
               }
            }
         }
      );
   }

   @Override
   protected void m$41() {
      this.k();
   }

   private void k() {
      this.h.clear();
      if (this.F != null) {
         this.F.clear();
      }

      this.x = List.of();
      this.n = null;
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.world != null && var2.player != null) {
         if (this.D != ModuleKey.BLOCK_ENTITY_DEBUG && RuntimeHelper.m$3(var2)) {
            if (this.F != null) {
               this.F.m$1();
               this.x = this.F.m$0();
               if (true) {
                  return;
               }
            }

            this.h
               .m$2(
                  Math.min(var2.options.getViewDistance().getValue(), (int)Math.ceil(this.K.m$p() / 16.0)),
                  (var2x, var3x, var4x) -> {
                     for (Entry var7 : var2x.getBlockEntities().entrySet()) {
                        if (var3x.size() >= var4x) {
                           break;
                        }

                        if (!((BlockEntity)var7.getValue()).isRemoved()
                           && ((BlockPos)var7.getKey()).getSquaredDistance(var2.player.getEntityPos())
                              <= this.K.m$p() * this.K.m$p()) {
                           var3x.add((BlockPos)var7.getKey());
                        }
                     }

                     return var2x.getBlockEntities().size();
                  }
               );
            this.x = this.h.m$0();
         } else {
            BlockPos var3 = !(
                  var2.crosshairTarget instanceof BlockHitResult var4
                     && var4.getType() == Type.BLOCK
                     && (
                        this.F != null
                           ? var2.world.getBlockState(var4.getBlockPos()).isOf(Blocks.AMETHYST_CLUSTER)
                           : var2.world.getBlockEntity(var4.getBlockPos()) != null
                     )
               )
               ? null
               : var4.getBlockPos();
            if (this.D == ModuleKey.BLOCK_ENTITY_DEBUG && var3 != null && !var3.equals(this.n)) {
               BlockEntityType var6 = var2.world.getBlockEntity(var3).getType();
               var2.player
                  .sendMessage(
                     Text.literal(Registries.BLOCK_ENTITY_TYPE.getId(var6) + "  " + var3.toShortString()), true
                  );
            }

            this.n = var3;
            this.x = var3 == null ? List.of() : List.of(var3);
         }
      }
   }
}
