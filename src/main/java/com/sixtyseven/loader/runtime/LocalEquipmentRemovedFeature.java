package com.sixtyseven.loader.runtime;

import com.sixtyseven.loader.mixin.InputMixin;
import java.util.EnumMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public final class LocalEquipmentRemovedFeature {
   private final FakeLootDropFeature O;
   private final EnumMap<EquipmentSlot, LocalEquipmentRemovedFeature.InventorySlotData> q = new EnumMap<>(
      EquipmentSlot.class
   );
   private ClientPlayerEntity a;
   private ClientWorld k;
   private Vec3d K;
   private Vec3d B;
   private float b;
   private float l;
   private boolean h;
   private boolean r;
   private int n = -100;
   private int X;

   public LocalEquipmentRemovedFeature(FakeLootDropFeature var1) {
      this.O = var1;
   }

   public boolean m$3(int var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (this.O.isEnabled() && var3.player != null && var1 >= 0 && var1 < 36) {
         this.k(var3);
         ItemStack var4 = var3.player.getInventory().getStack(var1);
         ItemStack var5 = FakeLootDropFeature.m$1k(var4);
         if (var5 == var4) {
            return false;
         } else {
            EquippableComponent var6 = var5.get(DataComponentTypes.EQUIPPABLE);
            if (var6 != null && k(var6.slot()) && var6.allows(var3.player.getType())) {
               LocalEquipmentRemovedFeature.InventorySlotData var7 = this.q.get(var6.slot());
               if (var7 != null && var7.inventorySlot() == var1 && var7.target() == var5.getItem()) {
                  this.q.remove(var6.slot());
                  this.m$a();
                  this.k("Local equipment removed");
                  if (true) {
                     return true;
                  }
               }

               this.q
                  .put(
                     var6.slot(),
                     new LocalEquipmentRemovedFeature.InventorySlotData(var1, var4.copyWithCount(1), var5.getItem())
                  );
               this.k(
                  var5.isOf(Items.ELYTRA)
                     ? "Local Elytra equipped - double Space in singleplayer to preview flight, Shift to return"
                     : "Local " + var5.getName().getString() + " equipped - click its armor slot to remove"
               );
               return true;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public boolean m$d() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.m$5()) {
         return true;
      } else if (var1.crosshairTarget != null && var1.crosshairTarget.getType() != Type.MISS) {
         return false;
      } else if (this.r) {
         return true;
      } else if (var1.player != null && this.m$3(var1.player.getInventory().getSelectedSlot())) {
         this.r = true;
         return true;
      } else {
         return false;
      }
   }

   public ItemStack m$4(EquipmentSlot var1) {
      LocalEquipmentRemovedFeature.InventorySlotData var2 = this.q.get(var1);
      return var2 == null ? ItemStack.EMPTY : new ItemStack(var2.target());
   }

   private EquipmentSlot k(Slot var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var1 != null
         && var2.player != null
         && var2.player.currentScreenHandler == var2.player.playerScreenHandler
         && var1.inventory == var2.player.getInventory()) {
         return switch (var1.getIndex()) {
            case 36 -> EquipmentSlot.FEET;
            case 37 -> EquipmentSlot.LEGS;
            case 38 -> EquipmentSlot.CHEST;
            case 39 -> EquipmentSlot.HEAD;
            default -> null;
         };
      } else {
         return null;
      }
   }

   public ItemStack m$7(Slot var1) {
      EquipmentSlot var2 = this.k(var1);
      return var2 == null ? ItemStack.EMPTY : this.m$4(var2);
   }

   public ItemStack m$8(Slot var1) {
      EquipmentSlot var2 = this.k(var1);
      LocalEquipmentRemovedFeature.InventorySlotData var3 = var2 == null ? null : this.q.get(var2);
      return var3 == null ? ItemStack.EMPTY : var3.source();
   }

   public boolean m$2(Slot var1, SlotActionType var2) {
      if (var1 == null) {
         return false;
      } else {
         EquipmentSlot var3 = this.k(var1);
         if (var3 != null && this.q.containsKey(var3)) {
            this.q.remove(var3);
            this.m$a();
            return true;
         } else {
            MinecraftClient var4 = MinecraftClient.getInstance();
            return var2 == SlotActionType.QUICK_MOVE
               && var4.player != null
               && var1.inventory == var4.player.getInventory()
               && this.m$3(var1.getIndex());
         }
      }
   }

   private static boolean k(EquipmentSlot var0) {
      return var0 == EquipmentSlot.HEAD
         || var0 == EquipmentSlot.CHEST
         || var0 == EquipmentSlot.LEGS
         || var0 == EquipmentSlot.FEET;
   }

   private void k(MinecraftClient var1) {
      if (this.a != var1.player || this.k != var1.world) {
         this.clear();
         this.a = var1.player;
         this.k = var1.world;
      }
   }

   public void m$b() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      this.k(var1);
      this.X++;
      if (!var1.options.useKey.isPressed()) {
         this.r = false;
      }

      if (this.a != null && this.a.isAlive()) {
         this.q
            .entrySet()
            .removeIf(
               var1x -> {
                  LocalEquipmentRemovedFeature.InventorySlotData var2x = var1x.getValue();
                  ItemStack var3 = this.a.getInventory().getStack(var2x.inventorySlot());
                  return !ItemStack.areItemsAndComponentsEqual(var3, var2x.source())
                     || FakeLootDropFeature.m$1k(var3).getItem() != var2x.target();
               }
            );
         if (!this.m$4(EquipmentSlot.CHEST).isOf(Items.ELYTRA)
            || var1.currentScreen != null
            || !var1.isInSingleplayer()) {
            this.m$a();
         }

         if (this.m$5()) {
            if (!this.m$0(this.K)) {
               this.m$a();
            } else {
               this.B = this.K;
               if (var1.options.sneakKey.isPressed()) {
                  this.m$a();
               } else {
                  double var2 = (var1.options.forwardKey.isPressed() ? 1 : 0)
                     - (var1.options.backKey.isPressed() ? 1 : 0);
                  double var4 = (var1.options.rightKey.isPressed() ? 1 : 0)
                     - (var1.options.leftKey.isPressed() ? 1 : 0);
                  Vec3d var6 = Vec3d.fromPolar(this.l, this.b);
                  Vec3d var7 = Vec3d.fromPolar(0.0F, this.b + 90.0F);
                  Vec3d var8 = var6.multiply(var2 == 0.0 ? 0.65 : var2)
                     .add(var7.multiply(var4 * 0.6))
                     .add(0.0, var1.options.jumpKey.isPressed() ? 0.5 : -0.025, 0.0);
                  double var9 = var1.options.sprintKey.isPressed() ? 1.4 : 0.7;
                  Vec3d var11 = this.K.add(var8.multiply(var9));
                  if (this.m$0(var11)) {
                     this.K = var11;
                  }
               }
            }
         }
      } else {
         this.clear();
      }
   }

   public boolean m$0(Vec3d var1) {
      if (this.a != null && this.k != null) {
         int var3 = Math.max(8, (MinecraftClient.getInstance().options.getClampedViewDistance() - 2) * 16);
         Vec3d var4 = var1.subtract(this.a.getEntityPos());
         if (!(var4.horizontalLengthSquared() > (double)var3 * var3)
            && !(var1.y < this.k.getBottomY())
            && !(var1.y >= this.k.getTopYInclusive())) {
            Vec3d var5 = this.K == null ? this.a.getEntityPos() : this.K;
            int var6 = Math.max(1, (int)Math.ceil(4.0 * var5.distanceTo(var1)));

            for (int var7 = 1; var7 <= var6; var7++) {
               Vec3d var8 = var5.lerp(var1, (double)var7 / var6);
               BlockPos var9 = BlockPos.ofFloored(var8);
               if (!this.k.isChunkLoaded(var9.getX() >> 4, var9.getZ() >> 4)
                  || !this.k.isSpaceEmpty(this.a, this.a.getBoundingBox().offset(var8.subtract(this.a.getEntityPos())))
                  )
                {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void m$1() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.O.isEnabled() && var2.player != null && var2.currentScreen == null) {
         boolean var3 = var2.options.jumpKey.isPressed();
         if (var3 && !this.h && this.m$4(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
            if (this.X - this.n <= 7) {
               if (this.m$5()) {
                  this.m$a();
               } else {
                  this.m$9();
               }

               this.n = -100;
            } else {
               this.n = this.X;
            }
         }

         this.h = var3;
         if (this.m$5()) {
            InputMixin var4 = (InputMixin)var2.player.input;
            var4.sixsevenclient$setKeyPresses(PlayerInput.DEFAULT);
            var4.sixsevenclient$setMoveVector(Vec2f.ZERO);
         }
      }
   }

   public boolean m$9() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.O.isEnabled()
         && var1.player != null
         && var1.currentScreen == null
         && this.m$4(EquipmentSlot.CHEST).isOf(Items.ELYTRA)
         && var1.isInSingleplayer()) {
         this.K = this.B = var1.player.getEntityPos();
         this.b = var1.player.getYaw();
         this.l = var1.player.getPitch();
         this.k("Local flight preview - Shift to return");
         return true;
      } else {
         return false;
      }
   }

   public void m$a() {
      this.K = this.B = null;
   }

   public boolean m$5() {
      return this.O.isEnabled() && this.K != null;
   }

   public Vec3d m$6(float var1) {
      return this.B.lerp(this.K, var1);
   }

   public float yaw() {
      return this.b;
   }

   public float pitch() {
      return this.l;
   }

   public void m$c(double var1, double var3) {
      this.b += (float)var1 * 0.15F;
      this.l = MathHelper.clamp(this.l + (float)var3 * 0.15F, -90.0F, 90.0F);
   }

   public void clear() {
      this.q.clear();
      this.m$a();
      this.a = null;
      this.k = null;
      this.h = false;
      this.r = false;
      this.n = -100;
   }

   private void k(String var1) {
      ClientPlayerEntity var2 = MinecraftClient.getInstance().player;
      if (var2 != null) {
         var2.sendMessage(Text.literal(var1), true);
      }
   }

   private record InventorySlotData(int inventorySlot, ItemStack source, Item target) {
   }
}
