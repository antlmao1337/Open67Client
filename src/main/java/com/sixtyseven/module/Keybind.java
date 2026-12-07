package com.sixtyseven.module;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.module.setting.SettingHelper;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper2;
import com.sixtyseven.module.setting.SettingHelper3;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.module.setting.SettingHelper6;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.ui.UiHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;

public abstract class Keybind {
   public final String name;
   public final String description;
   public final ModuleCategory category;
   public final List<SettingHelper3<?>> settings = new ArrayList<>();
   public final SettingHelper6 keybind;
   public final SettingHelper7 showInList;
   private static Consumer<Keybind> a = var0 -> {};
   private BooleanSupplier q;
   private Consumer<Boolean> l;
   private Runnable b;
   private boolean O;
   private final boolean B;
   private final Key X;
   private BooleanSupplier k;
   public static int r;

   public static void m$4e(Consumer<Keybind> var0) {
      a = var0;
   }

   public final void m$j(BooleanSupplier var1, Consumer<Boolean> var2, Runnable var3) {
      this.b = var3;
      this.q = var1;
      this.l = var2;
   }

   public final void m$3(boolean var1) {
      if (var1) {
         this.m$42();
      } else {
         this.m$41();
      }
   }

   protected Keybind(String var1, ModuleCategory var2, String var3, boolean var4, Key var5) {
      this.name = var1;
      this.category = var2;
      this.description = var3;
      this.O = var4;
      this.B = var4;
      this.X = var5;
      this.keybind = new SettingHelper6("Keybind", var5);
      this.showInList = new SettingHelper7("Show in module list", true);
   }

   protected Keybind(String var1, ModuleCategory var2, String var3) {
      this(var1, var2, var3, false, InputUtil.UNKNOWN_KEY);
   }

   public boolean isEnabled() {
      return this.q == null ? this.O : this.q.getAsBoolean();
   }

   public void m$k(BooleanSupplier var1) {
      this.k = var1;
   }

   public boolean m$35() {
      return this.k == null ? this.isEnabled() : this.k.getAsBoolean();
   }

   public void m$50() {
      UiHelper.m$0(this.m$35() ? UiHelper.EnumLA.TOGGLE_ON : UiHelper.EnumLA.TOGGLE_OFF);
   }

   public void m$5w(boolean var1) {
      if (this.l != null) {
         this.l.accept(var1);
      } else if (this.O != var1) {
         this.O = var1;
         if (var1) {
            this.m$42();
         } else {
            this.m$41();
         }

         a.accept(this);
      }
   }

   public void m$6j() {
      if (this.b != null) {
         this.b.run();
      } else {
         this.m$5w(!this.isEnabled());
      }
   }

   public String m$20() {
      return null;
   }

   public void m$5d() {
      this.m$5w(this.B);
      this.keybind.set(this.X);
      this.showInList.set(true);

      for (SettingHelper3 var3 : this.settings) {
         var3.m$j();
         if (false) {
            break;
         }
      }
   }

   public void m$5f(boolean var1) {
      if (this.O != var1) {
         this.O = var1;
         if (MinecraftClient.getInstance().options != null) {
            try {
               if (var1) {
                  this.m$42();
               } else {
                  this.m$41();
               }
            } catch (RuntimeException var4) {
               SixtysevenHelper.LOG.error("Module {} failed to switch state", this.name, var4);
            }
         }
      }
   }

   public void m$3i() {
      this.m$5f(this.B);
      this.keybind.set(this.X);
      this.showInList.set(true);

      for (SettingHelper3 var3 : this.settings) {
         if (!var3.m$f()) {
            var3.m$j();
         }
      }
   }

   public boolean m$2q() {
      return true;
   }

   public boolean m$2w() {
      return false;
   }

   public void m$4h() {
   }

   public String m$3c() {
      return this.m$2w() ? "Hold to use" : "Keybind";
   }

   public String m$31() {
      return null;
   }

   protected void m$42() {
   }

   protected void m$41() {
   }

   public void m$4f() {
   }

   public void m$46(Key var1) {
   }

   protected <S extends SettingHelper3<?>> S add(S var1) {
      this.settings.add(var1);
      return (S)var1;
   }

   protected SettingHelper7 m$o(String var1, boolean var2) {
      return this.add(new SettingHelper7(var1, var2));
   }

   protected SettingHelper4 number(String var1, double var2, double var4, double var6, double var8, String var10) {
      return this.add(new SettingHelper4(var1, var2, var4, var6, var8, var10));
   }

   protected SettingHelper8 m$3p(String var1, String var2, String... var3) {
      return this.add(new SettingHelper8(var1, var2, var3));
   }

   protected SettingHelper10 color(String var1, int var2) {
      return this.add(new SettingHelper10(var1, var2));
   }

   protected SettingHelper5 text(String var1, String var2, String var3) {
      return this.add(new SettingHelper5(var1, var2, var3));
   }

   protected SettingHelper6 key(String var1, Key var2) {
      return this.add(new SettingHelper6(var1, var2));
   }

   protected SettingHelper m$2n(String var1) {
      return this.add(new SettingHelper(var1));
   }

   protected SettingHelper2 m$2(String var1, String var2, boolean var3, Runnable var4) {
      return this.add(new SettingHelper2(var1, var2, var3, var4));
   }

   protected static Key m$3d(int var0) {
      return Type.KEYSYM.createFromCode(var0);
   }
}
