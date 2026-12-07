package com.sixtyseven.legacy.module;

import com.sixtyseven.legacy.LegacyHelper3;
import com.sixtyseven.legacy.setting.Lmb;
import com.sixtyseven.legacy.setting.SettingHelper5;
import com.sixtyseven.module.ModuleCategory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.util.InputUtil.Key;

public abstract class Keybind extends com.sixtyseven.module.Keybind {
   private final LegacyCategory K;
   private final List<SettingHelper5<?>> n = new ArrayList<>();
   private final Lmb F = new Lmb("Keybind", "Toggle module", -1) {
      public Integer get() {
         return LegacyHelper3.code(Keybind.this.keybind.get());
      }

      public void set(Integer var1) {
         Keybind.this.keybind.set(LegacyHelper3.key(var1));
      }
   };

   protected Keybind(String var1, String var2, LegacyCategory var3) {
      super(var1, k(var1, var3), var2);
      this.K = var3;
   }

   private static ModuleCategory k(String var0, LegacyCategory var1) {
      if (var0.equals("Freecam")) {
         return ModuleCategory.MOVEMENT;
      } else {
         return switch (var1) {
            case COMBAT -> ModuleCategory.COMBAT;
            case RENDER -> ModuleCategory.WORLD;
            case VISUALS -> ModuleCategory.VISUAL;
            default -> ModuleCategory.UTILITY;
         };
      }
   }

   protected <S extends SettingHelper5<?>> S m$5(S var1) {
      this.n.add(var1);
      return (S)var1;
   }

   public void m$f() {
      for (SettingHelper5 var3 : this.n) {
         this.settings.add(LegacyHelper3.m$0(var3));
         if (false) {
            break;
         }
      }
   }

   public String m$2j() {
      return this.name;
   }

   public String m$29() {
      return this.description;
   }

   public LegacyCategory m$26() {
      return this.K;
   }

   public Lmb m$2g() {
      return this.F;
   }

   public List<SettingHelper5<?>> m$2k() {
      return Collections.unmodifiableList(this.n);
   }

   public boolean m$6g() {
      return this.K == LegacyCategory.COMBAT;
   }

   public void m$47() {
      this.m$6j();
   }

   public boolean m$48() {
      return false;
   }

   public boolean m$46(int var1) {
      return false;
   }

   @Override
   public void m$46(Key var1) {
      this.m$46(LegacyHelper3.code(var1));
   }
}
