package com.sixtyseven.fakeloot;

import java.util.ArrayList;
import java.util.random.RandomGenerator;

public final class FakelootHelper4 {
   private FakelootHelper4() {
   }

   public static FakelootHelper4.HostSlotData m$0(
      int[] var0, boolean[] var1, boolean[] var2, boolean var3, double var4, boolean var6, RandomGenerator var7
   ) {
      return m$0(var0, var1, var2, var3, var4, var6 ? Boolean.TRUE : null, var7);
   }

   public static FakelootHelper4.HostSlotData m$0(
      int[] var0, boolean[] var1, boolean[] var2, boolean var3, double var4, Boolean var6, RandomGenerator var7
   ) {
      Boolean var9 = var6 != null ? var6 : (var3 ? null : var7.nextDouble() * 100.0 < var4);
      ArrayList var10 = new ArrayList();

      for (int var11 = 0; var11 < 9; var11++) {
         for (int var12 = 0; var12 < 9; var12++) {
            if (var1[var11] && var2[var12]) {
               FakelootHelper4.HostSlotData var13 = new FakelootHelper4.HostSlotData(
                  var11, var12, var0[var11], var0[var12]
               );
               if (var9 == null || var13.hostWins() == var9) {
                  var10.add(var13);
               }
            }
         }
      }

      return var10.isEmpty() ? null : (FakelootHelper4.HostSlotData)var10.get(var7.nextInt(var10.size()));
   }

   public record HostSlotData(int hostSlot, int playerSlot, int hostValue, int playerValue) {
      public boolean hostWins() {
         return this.hostValue >= this.playerValue;
      }
   }
}
