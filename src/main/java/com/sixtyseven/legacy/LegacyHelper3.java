package com.sixtyseven.legacy;

import com.sixtyseven.legacy.gui.widgets.WidgetsInterface;
import com.sixtyseven.legacy.setting.Lmb;
import com.sixtyseven.legacy.setting.SettingHelper;
import com.sixtyseven.legacy.setting.SettingHelper2;
import com.sixtyseven.legacy.setting.SettingHelper5;
import com.sixtyseven.legacy.setting.SettingHelper8;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper3;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper6;
import com.sixtyseven.module.setting.SettingHelper7;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;

public final class LegacyHelper3 {
   private LegacyHelper3() {
   }

   public static Key key(int var0) {
      return var0 < 0 ? InputUtil.UNKNOWN_KEY : (var0 <= 7 ? Type.MOUSE : Type.KEYSYM).createFromCode(var0);
   }

   public static int code(Key var0) {
      return var0 == InputUtil.UNKNOWN_KEY ? -1 : var0.getCode();
   }

   private static <T, S extends SettingHelper3<T>> S k(
      S var0, Supplier<T> var1, Consumer<T> var2, Runnable var3, String var4, BooleanSupplier var5
   ) {
      var0.m$0(var1, var2, var3);
      var0.description = var4;
      var0.m$r(var5);
      return (S)var0;
   }

   public static SettingHelper3<?> m$0(SettingHelper5<?> var0) {
      String var1 = var0.m$l();
      String var2 = var0.m$e();
      BooleanSupplier var3 = var0::m$u;
      if (var0 instanceof SettingHelper8 var10) {
         return k(new SettingHelper7(var1, var10.get()), var10::get, var10::set, var10::m$11, var2, var3);
      } else if (var0 instanceof com.sixtyseven.legacy.setting.SettingHelper3 var9) {
         return k(
            new SettingHelper4(var1, var9.get(), var9.m$j(), var9.m$h(), var9.m$o(), var9.m$p()),
            var9::get,
            var9::set,
            var9::m$11,
            var2,
            var3
         );
      } else if (var0 instanceof com.sixtyseven.legacy.setting.SettingHelper7 var8) {
         return k(
            new com.sixtyseven.module.setting.SettingHelper8(var1, var8.get(), var8.m$k().toArray(String[]::new)),
            var8::get,
            var8::set,
            var8::m$11,
            var2,
            var3
         );
      } else if (var0 instanceof SettingHelper2 var7) {
         return k(
            new com.sixtyseven.module.setting.SettingHelper5(var1, var7.get(), var7.m$n(), var7.m$i()),
            var7::get,
            var7::set,
            var7::m$11,
            var2,
            var3
         );
      } else if (var0 instanceof SettingHelper var6) {
         SettingHelper10 var5 = k(new SettingHelper10(var1, var6.m$2()), var6::m$2, var6::set, var6::m$11, var2, var3);
         var6.m$10(var5::color);
         return var5;
      } else {
         return (SettingHelper3<?>)(var0 instanceof Lmb var4
            ? k(
               new SettingHelper6(var1, key(var4.get())),
               () -> key(var4.get()),
               var1x -> var4.set(code(var1x)),
               var4::m$11,
               var2,
               var3
            )
            : new LegacyHelper(var0));
      }
   }

   public static SettingHelper3<?> m$0(WidgetsInterface var0) {
      String var2 = var0.name();
      String var3 = var0.description();
      BooleanSupplier var4 = var0::isRelevant;
      if (var0 instanceof WidgetsInterface.NestedLM var10) {
         boolean var13 = var10.m$k();
         return k(new SettingHelper7(var2, var13), var10::m$k, var10::m$f, () -> var10.m$f(var13), var3, var4);
      } else if (var0 instanceof WidgetsInterface.NestedLK var9) {
         double var12 = var9.m$k();
         return k(
            new SettingHelper4(var2, var12, var9.m$7(), var9.max(), var9.step(), var9.m$i()),
            () -> (double)var9.m$k(),
            var1 -> var9.m$h(var1.floatValue()),
            () -> var9.m$h((float)var12),
            var3,
            var4
         );
      } else if (var0 instanceof WidgetsInterface.NestedLJ var8) {
         int var11 = var8.index();
         return k(
            new com.sixtyseven.module.setting.SettingHelper8(var2, var8.m$k(), var8.m$9().toArray(String[]::new)),
            var8::m$k,
            var1 -> var8.m$e(var8.m$9().indexOf(var1)),
            () -> var8.m$e(var11),
            var3,
            var4
         );
      } else if (var0 instanceof WidgetsInterface.NestedLL var5) {
         String var6 = var5.m$k();
         return k(
            new com.sixtyseven.module.setting.SettingHelper5(var2, var6, var5.m$a(), var5.m$6()),
            var5::m$k,
            var5::m$f,
            () -> var5.m$f(var6),
            var3,
            var4
         );
      } else {
         throw new IllegalArgumentException("Unsupported action setting: " + var2);
      }
   }
}
