package com.sixtyseven.legacy.render;

import com.sixtyseven.legacy.module.impl.ChunkFinderModule;
import com.sixtyseven.legacy.util.UtilHelper;
import com.sixtyseven.ui.UiHelper2;
import java.util.Iterator;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;

public final class RenderHelper4 {
   private static final float k = 55.0F;
   private static final int X = 190;

   private RenderHelper4() {
   }

   public static void render(Immediate var0, MatrixStack var1, Vec3d var2, ChunkFinderModule var3) {
      if (!var3.m$1x().isEmpty()) {
         int var5 = UiHelper2.accent();
         int var6 = UtilHelper.m$d(UtilHelper.m$3(var5, 0.58F), 190);
         int var7 = UtilHelper.m$d(var5, 255);
         boolean var8 = var3.tracers.get();
         Iterator var9 = var3.m$1x().iterator();

         while (true) {
            if (!var9.hasNext()) {
               RenderHelper2.m$2(var0);
               break;
            }

            long var10 = (Long)var9.next();
            double var12 = ChunkPos.getPackedX(var10) * 16.0;
            double var14 = ChunkPos.getPackedZ(var10) * 16.0;
            double var16 = var12 + 16.0;
            double var18 = var14 + 16.0;
            RenderHelper2.m$1(var0, var1, var2, var12, var14, var16, var18, 55.0, var6);
            if (false) {
               break;
            }

            RenderHelper2.m$0(var0, var1, var2, var12, var14, var16, var14, 55.0, var7, 2.0F);
            RenderHelper2.m$0(var0, var1, var2, var16, var14, var16, var18, 55.0, var7, 2.0F);
            RenderHelper2.m$0(var0, var1, var2, var16, var18, var12, var18, 55.0, var7, 2.0F);
            RenderHelper2.m$0(var0, var1, var2, var12, var18, var12, var14, 55.0, var7, 2.0F);
            if (var8) {
               RenderHelper10.m$0(var12 + 8.0, 55.0, var14 + 8.0, UtilHelper.m$d(var5, 220), 1.0F, 0.0F);
            }
         }
      }
   }
}
