package com.sixtyseven.legacy.setting;

import com.google.gson.JsonElement;
import java.util.function.BooleanSupplier;

public abstract class SettingHelper5<T> {
   private final String b;
   private final String X;
   protected T value;
   protected final T defaultValue;
   private BooleanSupplier l = () -> true;

   protected SettingHelper5(String var1, String var2, T var3) {
      this.b = var1;
      this.X = var2;
      this.value = (T)var3;
      this.defaultValue = (T)var3;
   }

   public String m$l() {
      return this.b;
   }

   public String m$e() {
      return this.X;
   }

   public T get() {
      return this.value;
   }

   public void set(T var1) {
      this.value = (T)var1;
   }

   public void m$11() {
      this.value = this.defaultValue;
   }

   public void m$1i(BooleanSupplier var1) {
      this.l = var1;
   }

   public boolean m$u() {
      return this.l.getAsBoolean();
   }

   public abstract JsonElement m$1f();

   public abstract void m$d(JsonElement var1);
}
