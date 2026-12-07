package com.sixtyseven.module.setting;

import com.google.gson.JsonElement;
import com.sixtyseven.config.Pink;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;

public abstract class SettingHelper3<T> {
   public final String name;
   public String description = "";
   protected T value;
   protected final T defaultValue;
   private BooleanSupplier l = () -> true;
   private final List<Consumer<T>> O = new ArrayList<>();
   private Supplier<T> r;
   private Consumer<T> b;
   private Runnable X;
   private boolean k;

   protected SettingHelper3(String var1, T var2) {
      this.name = var1;
      this.value = (T)var2;
      this.defaultValue = (T)var2;
   }

   public T get() {
      if (this.r != null) {
         this.value = this.r.get();
      }

      return this.value;
   }

   public SettingHelper3<T> m$0(Supplier<T> var1, Consumer<T> var2, Runnable var3) {
      this.r = var1;
      this.b = var2;
      this.X = var3;
      this.value = (T)var1.get();
      return this;
   }

   public void set(T var1) {
      Object var3 = this.sanitize((T)var1);
      if (!Objects.equals(var3, this.get())) {
         if (this.b != null) {
            this.b.accept((T)var3);
         }

         this.value = (T)var3;

         for (Consumer var5 : this.O) {
            var5.accept(var3);
         }

         Pink.m$1();
      }
   }

   protected T sanitize(T var1) {
      return (T)var1;
   }

   protected void m$k(T var1) {
      if (this.b != null) {
         this.set((T)var1);
      } else {
         this.value = (T)var1;
      }
   }

   public T m$4() {
      return this.defaultValue;
   }

   public void m$j() {
      if (this.X != null) {
         this.X.run();
         this.value = this.r.get();
         Pink.m$1();
      } else {
         this.set(this.defaultValue);
      }
   }

   public boolean m$e() {
      return Objects.equals(this.get(), this.defaultValue);
   }

   public boolean m$q() {
      return this.l.getAsBoolean();
   }

   public boolean m$h() {
      return !this.k;
   }

   public <S extends SettingHelper3<T>> S local() {
      this.k = true;
      return (S)this;
   }

   public boolean m$f() {
      return this.k;
   }

   public <S extends SettingHelper3<T>> S m$5(String var1) {
      this.description = var1;
      return (S)this;
   }

   public <S extends SettingHelper3<T>> S m$r(BooleanSupplier var1) {
      this.l = var1;
      return (S)this;
   }

   public <S extends SettingHelper3<T>> S m$g(Consumer<T> var1) {
      this.O.add(var1);
      return (S)this;
   }

   public abstract JsonElement m$n();

   public abstract void m$c(JsonElement var1);
}
