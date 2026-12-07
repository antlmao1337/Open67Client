package com.sixtyseven.audio.effects;

import com.sixtyseven.audio.internal.InternalHelper;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;

public final class EffectsHelper2 {
   public static final double MARKER_Y = 63.0;

   public void m$0(LongSet var1, int var2, float var3) {
      this.m$1(var1, var2, var2 & 16777215 | -587202560, var3);
   }

   public void m$1(LongSet var1, int var2, int var3, float var4) {
      for (long var7 : var1) {
         int var9 = ChunkPos.getPackedX(var7) << 4;
         int var10 = ChunkPos.getPackedZ(var7) << 4;
         InternalHelper.m$1(
            new Box(var9, 63.0, var10, var9 + 16, 63.025, var10 + 16), DrawStyle.filledAndStroked(var3, 1.0F, var2)
         );
         if (false) {
            break;
         }
      }
   }
}
