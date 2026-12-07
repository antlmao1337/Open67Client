package com.sixtyseven.hud;

import java.util.ArrayDeque;
import java.util.Deque;

public final class HudHelper {
   private static final Deque<Long> X = new ArrayDeque<>();
   private static final Deque<Long> b = new ArrayDeque<>();
   private static final boolean[] k = new boolean[8];

   private HudHelper() {
   }

   public static void m$2(int var0, boolean var1) {
      if (var0 >= 0 && var0 < k.length) {
         k[var0] = var1;
      }

      if (var1) {
         long var2 = System.currentTimeMillis();
         if (var0 == 0 || var0 == 1) {
            Deque var4 = var0 == 0 ? X : b;
            k(var4, var2);
            var4.addLast(var2);
         }
      }
   }

   public static boolean m$0(int var0) {
      return var0 >= 0 && var0 < k.length && k[var0];
   }

   public static int m$1() {
      return k(X);
   }

   public static int m$3() {
      return k(b);
   }

   private static int k(Deque<Long> var0) {
      k(var0, System.currentTimeMillis());
      return var0.size();
   }

   private static void k(Deque<Long> var0, long var1) {
      long var4 = var1 - 1000L;
      boolean var3 = false;

      while (!var0.isEmpty() && var0.peekFirst() < var4) {
         var0.pollFirst();
         if (var3) {
            break;
         }
      }
   }
}
