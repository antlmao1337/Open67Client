package com.sixtyseven.render.shader;

import com.sixtyseven.SixtysevenHelper;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;

public final class ShaderHelper2 {
   private static final List<ShaderHelper2.CallbackLA> l = new ArrayList<>();
   private static final List<ShaderHelper2.CallbackLB> k = new ArrayList<>();
   private static final List<Runnable> a = new ArrayList<>();
   private static final List<Object> b = new ArrayList<>();

   private ShaderHelper2() {
   }

   public static void m$1(ShaderHelper2.CallbackLA var0) {
      l.add(var0);
   }

   public static void m$2(ShaderHelper2.CallbackLB var0) {
      k.add(var0);
   }

   public static void m$0(Runnable var0) {
      a.add(var0);
   }

   private static void k() {
      for (Runnable var2 : a) {
         try {
            var2.run();
         } catch (RuntimeException var4) {
            SixtysevenHelper.LOG.error("Clearing world state failed", (Throwable)var4);
         }
      }
   }

   private static void k(WorldRenderContext var0) {
      MatrixStack var2 = var0.matrices();
      if (var2 != null && var0.consumers() instanceof Immediate var3) {
         WorldRenderState var10 = var0.worldState();
         Vec3d var5 = var10.cameraRenderState.pos;

         for (ShaderHelper2.CallbackLA var7 : l) {
            if (!b.contains(var7)) {
               try {
                  var7.render(var3, var2, var5, var10);
               } catch (RuntimeException var9) {
                  k(var7, var9);
               }
            }
         }
      }
   }

   public static void m$3(MatrixStack var0, WorldRenderState var1, OrderedRenderCommandQueue var2) {
      for (ShaderHelper2.CallbackLB var5 : k) {
         if (!b.contains(var5)) {
            try {
               var5.submit(var0, var1, var2);
            } catch (RuntimeException var7) {
               k(var5, var7);
            }
         }
      }
   }

   private static void k(Object var0, RuntimeException var1) {
      b.add(var0);
      SixtysevenHelper.LOG.error("World renderer {} failed and was switched off for this session", var0, var1);
   }

   static {
      WorldRenderEvents.END_MAIN.register(ShaderHelper2::k);
      ClientPlayConnectionEvents.JOIN.register((var0, var1, var2) -> k());
      ClientPlayConnectionEvents.DISCONNECT.register((var0, var1) -> var1.execute(ShaderHelper2::k));
   }

   @FunctionalInterface
   public interface CallbackLA {
      void render(Immediate var1, MatrixStack var2, Vec3d var3, WorldRenderState var4);
   }

   @FunctionalInterface
   public interface CallbackLB {
      void submit(MatrixStack var1, WorldRenderState var2, OrderedRenderCommandQueue var3);
   }
}
