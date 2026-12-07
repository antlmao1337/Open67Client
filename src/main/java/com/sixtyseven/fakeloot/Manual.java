package com.sixtyseven.fakeloot;

import com.sixtyseven.module.impl.GambleRiggerModule;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.LeverBlock;
import net.minecraft.block.RedstoneLampBlock;
import net.minecraft.block.enums.BlockFace;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.screen.Generic3x3ContainerScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public final class Manual {
   private final GambleRiggerModule q;
   private final Random m = new Random();
   private final Map<BlockPos, Manual.NestedLA> I = new LinkedHashMap<>();
   private final List<Manual.DispenserData2> u = new ArrayList<>();
   private final List<ItemEntity> o = new ArrayList<>();
   private final Map<BlockPos, Manual.OriginalData> x = new HashMap<>();
   private final ArrayDeque<Manual.PosData> s = new ArrayDeque<>();
   private final Map<Integer, Manual.DispenserData> a = new LinkedHashMap<>();
   public final SimpleInventory bag = new SimpleInventory(36);
   private ClientWorld r;
   private BlockPos n;
   private BlockPos A;
   private BlockPos l;
   private int F;
   private int O;
   private int B = -6700000;
   private Manual.HostData D;
   private long E = -1L;
   private Boolean K;
   private boolean t;
   private boolean X;
   private ItemStack b = ItemStack.EMPTY;
   private FakelootHelper4.HostSlotData k;

   public Manual(GambleRiggerModule var1) {
      this.q = var1;
   }

   public int m$b() {
      return this.O;
   }

   public boolean m$a() {
      this.b();
      return Boolean.TRUE.equals(this.K);
   }

   public boolean m$9() {
      this.b();
      return Boolean.FALSE.equals(this.K);
   }

   public FakelootHelper4.HostSlotData m$d() {
      return this.k;
   }

   public boolean m$2() {
      return this.D != null || !this.u.isEmpty();
   }

   public Manual.NestedLA m$8(BlockPos var1) {
      return this.I.get(var1);
   }

   public void m$1() {
      this.l();
      this.b();
      this.K = Boolean.TRUE;
   }

   public void m$0() {
      this.l();
      this.b();
      if (this.t) {
         this.K = Boolean.FALSE;
      }
   }

   public void m$7() {
      this.K = null;
      this.X = false;
      this.t = this.q.rollControl.is("Manual");
   }

   private void b() {
      if (this.t != this.q.rollControl.is("Manual")) {
         this.m$7();
      }
   }

   public void m$i() {
      if (this.m$h(this.F)) {
         this.F = (this.F + 1) % 3;
      }
   }

   public boolean m$h(int var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (this.q.m$61()
         && var3.player != null
         && var3.world != null
         && var3.crosshairTarget instanceof BlockHitResult var4) {
         this.l();
         if (this.m$2()) {
            return false;
         } else {
            BlockPos var7 = var4.getBlockPos();
            BlockState var6 = var3.world.getBlockState(var7);
            if (var1 == 2 ? !var6.isOf(Blocks.LEVER) : !k(var6)) {
               return false;
            } else if (var1 != 2 && var7.equals(var1 == 0 ? this.A : this.n)) {
               return false;
            } else {
               this.k_void2();
               if (var1 == 0) {
                  this.n = var7.toImmutable();
               } else if (var1 == 1) {
                  this.A = var7.toImmutable();
               } else {
                  this.l = var7.toImmutable();
               }

               return true;
            }
         }
      } else {
         return false;
      }
   }

   public boolean use() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.q.m$61()
         && var2.player != null
         && var2.world != null
         && var2.currentScreen == null
         && !var2.player.isSpectator()
         && var2.crosshairTarget instanceof BlockHitResult var3) {
         this.l();
         BlockPos var7 = var3.getBlockPos();
         BlockState var5 = var2.world.getBlockState(var7);
         if (var5.isOf(Blocks.LEVER)) {
            if (this.l == null && this.n == null && this.A == null) {
               this.k_void(var7);
            }

            if (var7.equals(this.l)) {
               this.b();
               if (this.t) {
                  if (this.K == null) {
                     return true;
                  }

                  this.X = false;
                  if (this.k()) {
                     this.X(!var5.get(LeverBlock.POWERED));
                  }

                  return true;
               }

               boolean var6 = !var5.get(LeverBlock.POWERED);
               this.X(var6);
               this.X = false;
               if (var6) {
                  this.k();
               }

               return true;
            }
         } else if (k(var5)) {
            Manual.NestedLA var8 = this.I.get(var7);
            if ((var7.equals(this.n) || var7.equals(this.A)) && var8 != null) {
               if (this.k(var8)) {
                  var2.player.swingHand(Hand.MAIN_HAND, false);
                  var2.setScreen(new FakelootHelper2(this, var8));
               }

               return true;
            }

            if (!var2.player.shouldCancelInteraction()
               || var2.player.getMainHandStack().isEmpty() && var2.player.getOffHandStack().isEmpty()) {
               this.B();
               if (this.s.size() >= 32) {
                  this.s.removeFirst();
               }

               this.s.addLast(new Manual.PosData(var7.toImmutable(), var2.world.getTime() + 100L));
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public void m$5(OpenScreenS2CPacket var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.q.m$61() && var2.player != null && this.r != null && var2.world == this.r) {
         this.B();
         Manual.PosData var3 = this.s.pollFirst();
         if (var3 != null && var1.getScreenHandlerType() == ScreenHandlerType.GENERIC_3X3) {
            BlockState var4 = this.r.getBlockState(var3.pos);
            if (k(var4)) {
               Manual.NestedLA var5 = new Manual.NestedLA(var3.pos, var4, var1.getName());
               this.a.put(var1.getSyncId(), new Manual.DispenserData(var5, var3.deadline));
               if (this.a.size() > 32) {
                  this.a.remove(this.a.keySet().iterator().next());
               }
            }
         }
      }
   }

   public void m$4(InventoryS2CPacket var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.q.m$61() && var2.player != null && this.r != null && var2.world == this.r) {
         this.B();
         Manual.DispenserData var3 = this.a.get(var1.syncId());
         if (var3 != null && var1.contents().size() >= 9) {
            this.k(var3.dispenser, var1.contents());
            if (!(
               var2.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler var4
                  && var4.syncId == var1.syncId()
            )) {
               this.a.remove(var1.syncId());
            }
         }
      }
   }

   private void k(Manual.NestedLA var1, List<ItemStack> var2) {
      int var4 = 0;

      while (var4 < 9) {
         var1.items.setStack(var4, ((ItemStack)var2.get(var4)).copy());
         var4++;
         if (false) {
            break;
         }
      }

      this.I.put(var1.pos, var1);
      if (this.I.size() > 32) {
         this.I
            .keySet()
            .stream()
            .filter(var2x -> !var2x.equals(this.n) && !var2x.equals(this.A) && !var2x.equals(var1.pos))
            .findFirst()
            .ifPresent(this.I::remove);
      }

      this.a();
   }

   private boolean k(BlockPos var1) {
      return var1 != null
         && (
            this.s.stream().anyMatch(var1x -> var1x.pos.equals(var1))
               || this.a.values().stream().anyMatch(var1x -> var1x.dispenser.pos.equals(var1))
         );
   }

   private void a() {
      this.b();
      if (this.X && MinecraftClient.getInstance().currentScreen == null) {
         BlockState var1 = this.r.getBlockState(this.l);
         if (var1.isOf(Blocks.LEVER) && (this.t || var1.get(LeverBlock.POWERED))) {
            if ((this.I.get(this.n) != null || !this.k(this.n)) && (this.I.get(this.A) != null || !this.k(this.A))) {
               this.X = false;
               this.k();
            }
         } else {
            this.X = false;
         }
      }
   }

   private void B() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      long var2 = this.r.getTime();
      this.s.removeIf(var2x -> var2 > var2x.deadline);
      int var4 = var1.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler
            && !(var1.currentScreen instanceof FakelootHelper2)
         ? var1.player.currentScreenHandler.syncId
         : -1;
      this.a
         .entrySet()
         .removeIf(
            var4x -> var4x.getKey() != var4
               && (
                  var2 > var4x.getValue().deadline
                     || this.I.get(var4x.getValue().dispenser.pos) == var4x.getValue().dispenser
               )
         );
   }

   public void m$j() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      this.l();
      this.b();
      if (var2.player != null && this.r != null) {
         if (!var2.player.isAlive()) {
            this.m$f();
         } else {
            for (int var3 = 0; var3 < this.bag.size(); var3++) {
               ItemStack var4 = this.bag.getStack(var3);
               if (var4.getBobbingAnimationTime() > 0) {
                  var4.setBobbingAnimationTime(var4.getBobbingAnimationTime() - 1);
               }
            }

            if (this.D != null && this.r.getTime() >= this.D.due) {
               Manual.HostData var8 = this.D;
               this.D = null;
               this.k(var8.host, var8.roll.hostSlot(), var8.wholeSlot);
               this.k(var8.player, var8.roll.playerSlot(), var8.wholeSlot);
            }

            if (this.E >= 0L && this.r.getTime() >= this.E) {
               this.k(false);
               this.E = -1L;
            }

            this.B();
            if (var2.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler var9
               && !(var2.currentScreen instanceof FakelootHelper2)) {
               Manual.DispenserData var12 = this.a.get(var9.syncId);
               if (var12 != null && this.I.get(var12.dispenser.pos) == var12.dispenser) {
                  this.k(var12.dispenser, var9.getStacks());
               }
            }

            this.a();
            ArrayList var10 = new ArrayList();
            Iterator var13 = this.o.iterator();

            while (var13.hasNext()) {
               ItemEntity var5 = (ItemEntity)var13.next();
               boolean var6 = var5.isRemoved() || var5.getY() < this.r.getBottomY();
               if ((
                     var6
                        || !var5.cannotPickup()
                           && var5.getBoundingBox().intersects(var2.player.getBoundingBox().expand(1.0, 0.5, 1.0))
                  )
                  && this.k(var5.getStack())) {
                  if (!var6) {
                     FakelootHelper.pickup(this.r, var5);
                  }

                  this.r.removeEntity(var5.getId(), RemovalReason.DISCARDED);
                  var13.remove();
                  if (true) {
                     continue;
                  }
               }

               if (var6) {
                  ItemEntity var7 = this.k(var2.player.getEntityPos().add(0.0, 0.3, 0.0), var5.getStack(), Vec3d.ZERO);
                  var13.remove();
                  var10.add(var7);
               }
            }

            this.o.addAll(var10);
            this.X();
         }
      }
   }

   private void l() {
      ClientWorld var1 = MinecraftClient.getInstance().world;
      if (var1 != this.r) {
         this.m$f();
         this.r = var1;
      }
   }

   private boolean k(Manual.NestedLA var1) {
      BlockState var2 = this.r.getBlockState(var1.pos);
      return var2.getBlock() == var1.state.getBlock()
         && var2.get(DispenserBlock.FACING) == var1.state.get(DispenserBlock.FACING);
   }

   private static boolean k(BlockState var0) {
      return var0.isOf(Blocks.DROPPER) || var0.isOf(Blocks.DISPENSER);
   }

   private void k_void(BlockPos var1) {
      BlockPos var3 = null;
      BlockPos var4 = null;
      double var5 = Double.MAX_VALUE;

      for (BlockPos var8 : BlockPos.iterate(var1.add(-3, -1, -3), var1.add(3, 1, 3))) {
         BlockState var9 = this.r.getBlockState(var8);
         if (k(var9)) {
            Direction var10 = var9.get(DispenserBlock.FACING);
            if (var10.getAxis().isHorizontal()) {
               Direction var11 = var10.rotateYCounterclockwise();
               BlockPos var12 = var8.offset(var11, 2);
               BlockState var13 = this.r.getBlockState(var12);
               double var14 = var8.offset(var11).getSquaredDistance(var1);
               if (var14 <= 2.0 && var14 < var5 && k(var13) && var13.get(DispenserBlock.FACING) == var10) {
                  var3 = var8.toImmutable();
                  var4 = var12;
                  var5 = var14;
               }
            }
         }
      }

      if (var3 != null) {
         this.n = var3;
         this.A = var4;
         this.l = var1.toImmutable();
      }
   }

   private boolean k() {
      this.b();
      if (this.t && this.K == null) {
         return false;
      } else {
         this.X();
         if (this.m$2()) {
            return false;
         } else {
            Manual.NestedLA var2 = this.I.get(this.n);
            Manual.NestedLA var3 = this.I.get(this.A);
            if (var2 == null || var3 == null) {
               if (var2 == null && !this.k(this.n) || var3 == null && !this.k(this.A)) {
                  return false;
               } else {
                  this.X = true;
                  return true;
               }
            } else if (this.k(var2) && this.k(var3)) {
               boolean var4 = this.q.hostSide.is("Left");
               Manual.NestedLA var5 = var4 ? var2 : var3;
               Manual.NestedLA var6 = var4 ? var3 : var2;
               int[] var7 = new int[9];
               boolean[] var8 = new boolean[9];
               boolean[] var9 = new boolean[9];
               int var10 = 0;

               while (var10 < 9) {
                  var7[var10] = this.q.slotValues[var10].m$d();
                  var8[var10] = !var5.items.getStack(var10).isEmpty();
                  var9[var10] = !var6.items.getStack(var10).isEmpty();
                  var10++;
                  if (false) {
                     break;
                  }
               }

               FakelootHelper4.HostSlotData var11 = this.q
                  .m$10(var7, var8, var9, this.q.mode.is("Random"), this.q.winChance.m$p(), this.K, this.m);
               if (var11 == null) {
                  return false;
               } else {
                  this.D = new Manual.HostData(
                     var5, var6, var11, this.q.dispenseAmount.is("Whole slot"), this.r.getTime() + 4L
                  );
                  this.k = var11;
                  this.K = null;
                  return true;
               }
            } else {
               return false;
            }
         }
      }
   }

   private void X(boolean var1) {
      MinecraftClient.getInstance().player.swingHand(Hand.MAIN_HAND, false);
      BlockState var3 = this.r.getBlockState(this.l);
      if (var3.isOf(Blocks.LEVER)) {
         label27: {
            this.k(this.l, var3.with(LeverBlock.POWERED, var1));
            if (var1) {
               this.E = -1L;
               this.k(true);
               Direction var4 = var3.get(LeverBlock.FACING).getOpposite();
               BlockFace var5 = var3.get(Properties.BLOCK_FACE);
               Direction var6 = var5 == BlockFace.FLOOR
                  ? Direction.DOWN
                  : (var5 == BlockFace.CEILING ? Direction.UP : var4);
               Vec3d var7 = Vec3d.ofCenter(this.l).offset(var4, 0.1).offset(var6, 0.2);
               this.r.addParticleClient(new DustParticleEffect(16711680, 1.0F), var7.x, var7.y, var7.z, 0.0, 0.0, 0.0);
               if (true) {
                  break label27;
               }
            }

            this.E = this.r.getTime() + 4L;
         }

         this.r
            .playSoundAtBlockCenterClient(
               this.l, SoundEvents.BLOCK_LEVER_CLICK, SoundCategory.BLOCKS, 0.3F, var1 ? 0.6F : 0.5F, false
            );
      }
   }

   private void k(boolean var1) {
      if (this.l != null) {
         for (Direction var6 : Direction.values()) {
            BlockPos var7 = this.l.offset(var6);
            BlockState var8 = this.r.getBlockState(var7);
            if (var8.isOf(Blocks.REDSTONE_LAMP)) {
               this.k(var7, var8.with(RedstoneLampBlock.LIT, var1));
            }
         }
      }
   }

   private void k(Manual.NestedLA var1, int var2, boolean var3) {
      ItemStack var4 = var1.items.getStack(var2).copy();
      ItemStack var5 = var1.items.removeStack(var2, var3 ? var4.getCount() : 1);
      this.u.add(new Manual.DispenserData2(var1, var2, var4));
      Direction var6 = var1.state.get(DispenserBlock.FACING);
      this.o.add(this.k(FakelootHelper.m$0(this.r, var1.pos, var6, var5)));
      FakelootHelper.m$1(this.r, var1.pos, var6);
   }

   private ItemEntity k(Vec3d var1, ItemStack var2, Vec3d var3) {
      FakelootHelper3 var4 = new FakelootHelper3(this.r, var1.x, var1.y, var1.z, var2.copy());
      var4.setVelocity(var3);
      return this.k(var4);
   }

   private ItemEntity k(ItemEntity var1) {
      while (this.r.getEntityById(this.B) != null) {
         this.B--;
      }

      var1.setId(this.B--);
      this.r.addEntity(var1);
      return var1;
   }

   private boolean k(ItemStack var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();

      for (int var4 = 0; var4 < 36; var4++) {
         ItemStack var5 = this.bag.getStack(var4);
         if (!var5.isEmpty()
            && ItemStack.areItemsAndComponentsEqual(var5, var1)
            && var5.getCount() + var1.getCount() <= var5.getMaxCount()) {
            var5.increment(var1.getCount());
            var5.setBobbingAnimationTime(5);
            return true;
         }
      }

      for (int var6 = 0; var6 < 36; var6++) {
         if (this.bag.getStack(var6).isEmpty() && var3.player.getInventory().getStack(var6).isEmpty()) {
            this.bag.setStack(var6, var1.copy());
            this.bag.getStack(var6).setBobbingAnimationTime(5);
            return true;
         }
      }

      return false;
   }

   public boolean m$3(Manual.NestedLA var1, int var2, ItemStack var3) {
      return this.u
         .stream()
         .anyMatch(
            var3x -> var3x.dispenser == var1
               && var3x.slot == var2
               && ItemStack.areItemsAndComponentsEqual(var3x.stack, var3)
         );
   }

   public int m$g(Manual.NestedLA var1, int var2) {
      return this.u
         .stream()
         .filter(var2x -> var2x.dispenser == var1 && var2x.slot == var2)
         .mapToInt(var0 -> var0.stack.getCount())
         .findFirst()
         .orElse(0);
   }

   public ItemStack m$6() {
      return this.b.copy();
   }

   public void m$e(ItemStack var1, int var2) {
      if (var2 == this.O) {
         this.b = var1.copy();
         this.X();
      }
   }

   private void X() {
      if (this.D == null && !this.u.isEmpty() && this.o.isEmpty() && this.bag.isEmpty() && this.b.isEmpty()) {
         if (this.u.stream().allMatch(var0 -> ItemStack.areEqual(var0.stack, var0.dispenser.items.getStack(var0.slot)))
            )
          {
            this.u.clear();
         }
      }
   }

   public boolean m$c() {
      return this.q.m$61()
         && this.r == MinecraftClient.getInstance().world
         && (!this.bag.isEmpty() || !this.b.isEmpty());
   }

   public ItemStack m$k(int var1, ItemStack var2) {
      return this.m$c() && var2.isEmpty() && var1 >= 0 && var1 < this.bag.size() ? this.bag.getStack(var1) : var2;
   }

   private void k(BlockPos var1, BlockState var2) {
      Manual.OriginalData var3 = this.x.get(var1);
      this.x
         .put(
            var1.toImmutable(),
            new Manual.OriginalData(var3 == null ? this.r.getBlockState(var1) : var3.original, var2)
         );
      this.r.setBlockState(var1, var2, 18);
   }

   private void k_void2() {
      if (this.r != null && this.r == MinecraftClient.getInstance().world) {
         this.x.forEach((var1, var2) -> {
            if (this.r.getBlockState(var1) == var2.shown) {
               this.r.setBlockState(var1, var2.original, 18);
            }
         });
      }

      this.x.clear();
   }

   public void m$f() {
      this.O++;
      this.k_void2();
      if (this.r != null) {
         this.o.forEach(var1 -> this.r.removeEntity(var1.getId(), RemovalReason.DISCARDED));
      }

      this.o.clear();
      this.u.clear();
      this.D = null;
      this.E = -1L;
      this.I.clear();
      this.bag.clear();
      this.b = ItemStack.EMPTY;
      this.n = null;
      this.A = null;
      this.l = null;
      this.s.clear();
      this.a.clear();
      this.F = 0;
      this.m$7();
      this.k = null;
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3.currentScreen instanceof FakelootHelper2) {
         var3.setScreen(null);
      }
   }

   private record DispenserData(Manual.NestedLA dispenser, long deadline) {
   }

   private record DispenserData2(Manual.NestedLA dispenser, int slot, ItemStack stack) {
   }

   private record HostData(
      Manual.NestedLA host, Manual.NestedLA player, FakelootHelper4.HostSlotData roll, boolean wholeSlot, long due
   ) {
   }

   public static final class NestedLA {
      public final BlockPos pos;
      public final SimpleInventory items = new SimpleInventory(9);
      public final BlockState state;
      public final Text title;

      private NestedLA(BlockPos var1, BlockState var2, Text var3) {
         this.pos = var1.toImmutable();
         this.state = var2;
         this.title = var3.copy();
      }
   }

   private record OriginalData(BlockState original, BlockState shown) {
   }

   private record PosData(BlockPos pos, long deadline) {
   }
}
