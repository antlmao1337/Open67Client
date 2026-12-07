package com.sixtyseven.emotes.choreography;

import com.google.gson.Gson;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import net.minecraft.client.render.entity.model.BipedEntityModel;

public final class ChoreographyHelper13 {
   public static final long DURATION_MILLIS = 29433L;
   public static final float BPM = 121.6F;

   private ChoreographyHelper13() {
   }

   public static void m$1() {
      Objects.requireNonNull(ChoreographyHelper13.NestedLA.k);
   }

   public static void m$0(BipedEntityModel<?> var0, float var1, float var2) {
      ChoreographyHelper13.FormatData var3 = ChoreographyHelper13.NestedLA.k;
      float var4 = Math.clamp(var1 * var3.fps, 0.0F, var3.frames.length - 1.0F);
      int var5 = (int)var4;
      ((ChoreographyInterface)var0)
         .sixtyseven$orangeJusticeRig()
         .m$0(var3.frames[var5], var3.frames[Math.min(var5 + 1, var3.frames.length - 1)], var4 - var5, var2);
   }

   private static ChoreographyHelper13.FormatData k() {
      try {
         ChoreographyHelper13.FormatData var16;
         try (
            InputStream var0 = Objects.requireNonNull(
               ChoreographyHelper13.class.getResourceAsStream("/assets/sixtyseven/emotes/orange_justice.json")
            );
            InputStreamReader var1 = new InputStreamReader(var0, StandardCharsets.UTF_8);
         ) {
            ChoreographyHelper13.FormatData var2 = new Gson().fromJson(var1, ChoreographyHelper13.FormatData.class);
            if (var2.format != 1 || var2.fps != 30 || var2.frames.length != 883) {
               throw new IllegalStateException("Invalid Orange justice reference timeline");
            }

            for (float[] var6 : var2.frames) {
               if (var6.length != 43) {
                  throw new IllegalStateException("Invalid Orange justice pose");
               }

               for (float var10 : var6) {
                  if (!Float.isFinite(var10)) {
                     throw new IllegalStateException("Non-finite Orange justice pose");
                  }
               }
            }

            var16 = var2;
         }

         return var16;
      } catch (Exception var15) {
         throw new IllegalStateException("Could not load Orange justice choreography", var15);
      }
   }

   private record FormatData(int format, int fps, float[][] frames) {
   }

   private static final class NestedLA {
      private static final ChoreographyHelper13.FormatData k = ChoreographyHelper13.k();
   }
}
