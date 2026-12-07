package com.sixtyseven.skins;

import com.sixtyseven.config.Pink;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper3;
import org.jspecify.annotations.Nullable;

public final class SkinsHelper3 {
   private SkinsHelper3() {
   }

   public static @Nullable ModelHelper16 m$4() {
      String var0 = Pink.m$0().wardrobeSkin;
      return var0 != null && !var0.isEmpty() ? ModelHelper3.m$0(var0) : null;
   }

   public static boolean m$1() {
      return Pink.m$0().wardrobeShow;
   }

   public static @Nullable ModelHelper16 active() {
      ModelHelper16 var0 = m$4();
      return var0 != null && m$1() && var0.ready() ? var0 : null;
   }

   public static boolean m$3(String var0) {
      return var0.equals(Pink.m$0().wardrobeSkin);
   }

   public static void m$2(@Nullable String var0) {
      Pink.m$0().wardrobeSkin = var0 == null ? "" : var0;
      Pink.m$4();
   }

   public static void m$0(boolean var0) {
      Pink.m$0().wardrobeShow = var0;
      Pink.m$4();
   }
}
