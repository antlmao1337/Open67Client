package com.sixtyseven.legacy.gui.widgets;

import com.sixtyseven.legacy.setting.SettingHelper4;
import com.sixtyseven.legacy.setting.SettingHelper6;
import com.sixtyseven.legacy.setting.SettingHelper9;
import com.sixtyseven.legacy.setting.Style;
import com.sixtyseven.legacy.setting.UnknownItem;
import java.util.List;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.DoubleSupplier;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public sealed interface WidgetsInterface permits WidgetsInterface.NestedLB {
   String name();

   String description();

   default boolean isBound() {
      return false;
   }

   default boolean isRelevant() {
      return true;
   }

   public abstract static sealed class NestedLB
      implements WidgetsInterface
      permits WidgetsInterface.NestedLH,
      WidgetsInterface.NestedLL,
      WidgetsInterface.NestedLM,
      WidgetsInterface.NestedLK,
      WidgetsInterface.NestedLD,
      WidgetsInterface.NestedLJ,
      WidgetsInterface.NestedLI,
      WidgetsInterface.NestedLC,
      WidgetsInterface.NestedLF,
      WidgetsInterface.NestedLE,
      WidgetsInterface.NestedLG {
      private final String b;
      private final String X;
      private BooleanSupplier l;

      NestedLB(String var1, String var2) {
         this.b = var1;
         this.X = var2;
      }

      @Override
      public final String name() {
         return this.b;
      }

      @Override
      public final String description() {
         return this.X;
      }

      public final <T extends WidgetsInterface.NestedLB> T m$b(BooleanSupplier var1) {
         this.l = var1;
         return (T)this;
      }

      @Override
      public final boolean isRelevant() {
         return this.l == null || this.l.getAsBoolean();
      }
   }

   public static final class NestedLC extends WidgetsInterface.NestedLB {
      private final SettingHelper4 a;
      private final IntSupplier B;

      public NestedLC(SettingHelper4 var1, IntSupplier var2) {
         super(var1.m$l(), var1.m$e());
         this.a = var1;
         this.B = var2;
      }

      @Override
      public boolean isBound() {
         return true;
      }

      public SettingHelper4 m$0() {
         return this.a;
      }

      public IntSupplier m$1() {
         return this.B;
      }

      public String m$j() {
         long var1 = this.a.m$7();
         int var3 = this.a.m$1b();
         if (var3 == 0) {
            return "None chosen";
         } else {
            String var4 = var3 == 1 ? " block" : " blocks";
            return var1 + " of " + var3 + var4;
         }
      }
   }

   public static final class NestedLD extends WidgetsInterface.NestedLB {
      private final IntSupplier r;
      private final IntConsumer a;
      private Runnable q;
      private final int O;
      private int B;

      public NestedLD(String var1, String var2, int var3) {
         this(var1, var2, var3, null, null);
      }

      NestedLD(String var1, String var2, int var3, IntSupplier var4, IntConsumer var5) {
         super(var1, var2);
         this.O = var3;
         this.B = var3;
         this.r = var4;
         this.a = var5;
      }

      @Override
      public boolean isBound() {
         return this.r != null;
      }

      public int m$k() {
         return this.r != null ? this.r.getAsInt() : this.B;
      }

      public void m$f(int var1) {
         int var3 = 0xFF000000 | var1 & 16777215;
         boolean var2 = false;
         if (this.a != null) {
            this.a.accept(var3);
            if (!var2) {
               return;
            }
         }

         this.B = var3;
      }

      public int m$4() {
         return this.O;
      }

      public WidgetsInterface.NestedLD m$d(Runnable var1) {
         this.q = var1;
         return this;
      }

      public void m$c() {
         if (this.q != null) {
            this.q.run();
         } else {
            this.m$f(this.O);
         }
      }
   }

   public static final class NestedLE extends WidgetsInterface.NestedLB {
      private final Style a;

      public NestedLE(Style var1) {
         super(var1.m$l(), var1.m$e());
         this.a = var1;
      }

      @Override
      public boolean isBound() {
         return true;
      }

      public Style m$0() {
         return this.a;
      }

      public String m$j() {
         return this.a.get();
      }
   }

   public static final class NestedLF extends WidgetsInterface.NestedLB {
      private final SettingHelper6 a;

      public NestedLF(SettingHelper6 var1) {
         super(var1.m$l(), var1.m$e());
         this.a = var1;
      }

      @Override
      public boolean isBound() {
         return true;
      }

      public SettingHelper6 m$0() {
         return this.a;
      }

      public String m$j() {
         long var1 = this.a.m$7();
         int var3 = this.a.m$1b();
         return var3 == 0 ? "Nothing to choose" : var1 + " of " + var3 + " on";
      }
   }

   public static final class NestedLG extends WidgetsInterface.NestedLB {
      private final UnknownItem a;

      public NestedLG(UnknownItem var1) {
         super(var1.m$l(), var1.m$e());
         this.a = var1;
      }

      @Override
      public boolean isBound() {
         return true;
      }

      public UnknownItem m$0() {
         return this.a;
      }

      public String m$j() {
         return this.a.m$6();
      }
   }

   public static final class NestedLH extends WidgetsInterface.NestedLB {
      private final SettingHelper9 a;

      public NestedLH(SettingHelper9 var1) {
         super(var1.m$l(), var1.m$e());
         this.a = var1;
      }

      @Override
      public boolean isBound() {
         return true;
      }

      public SettingHelper9 m$0() {
         return this.a;
      }

      public String m$j() {
         return this.a.m$0() + " active / " + this.a.get().size() + " rules";
      }
   }

   public static final class NestedLI extends WidgetsInterface.NestedLB {
      private final IntSupplier B;
      private final IntConsumer O;
      private int a;

      public NestedLI(String var1, String var2, int var3) {
         this(var1, var2, var3, null, null);
      }

      NestedLI(String var1, String var2, int var3, IntSupplier var4, IntConsumer var5) {
         super(var1, var2);
         this.a = var3;
         this.B = var4;
         this.O = var5;
      }

      @Override
      public boolean isBound() {
         return this.B != null;
      }

      public int m$k() {
         return this.B != null ? this.B.getAsInt() : this.a;
      }

      public void m$f(int var1) {
         if (this.O != null) {
            this.O.accept(var1);
         } else {
            this.a = var1;
         }
      }

      public boolean m$5() {
         return this.m$k() >= 0;
      }
   }

   public static final class NestedLJ extends WidgetsInterface.NestedLB {
      private final Supplier<String> O;
      private final Consumer<String> B;
      private final List<String> r;
      private int a;

      public NestedLJ(String var1, String var2, int var3, String... var4) {
         this(var1, var2, var3, List.of(var4));
      }

      public NestedLJ(String var1, String var2, int var3, List<String> var4) {
         this(var1, var2, var3, var4, null, null);
      }

      NestedLJ(String var1, String var2, int var3, List<String> var4, Supplier<String> var5, Consumer<String> var6) {
         super(var1, var2);
         this.r = var4.isEmpty() ? List.of("Default") : List.copyOf(var4);
         this.a = Math.clamp((long)var3, 0, this.r.size() - 1);
         this.O = var5;
         this.B = var6;
      }

      @Override
      public boolean isBound() {
         return this.O != null;
      }

      public List<String> m$9() {
         return this.r;
      }

      public int index() {
         if (this.O == null) {
            return this.a;
         } else {
            int var1 = this.r.indexOf(this.O.get());
            return var1 < 0 ? 0 : var1;
         }
      }

      public String m$k() {
         return this.r.get(this.index());
      }

      public void m$e(int var1) {
         int var3 = Math.clamp((long)var1, 0, this.r.size() - 1);
         if (this.B != null) {
            this.B.accept(this.r.get(var3));
         } else {
            this.a = var3;
         }
      }
   }

   public static final class NestedLK extends WidgetsInterface.NestedLB {
      private final DoubleSupplier n;
      private final DoubleConsumer B;
      private final DoubleFunction<String> a;
      private final float O;
      private final String q;
      private final float K;
      private final float h;
      private float r;

      public NestedLK(String var1, String var2, float var3, float var4, float var5, float var6, String var7) {
         this(var1, var2, var3, var4, var5, var6, var7, null, null, null);
      }

      NestedLK(
         String var1,
         String var2,
         float var3,
         float var4,
         float var5,
         float var6,
         String var7,
         DoubleSupplier var8,
         DoubleConsumer var9,
         DoubleFunction<String> var10
      ) {
         super(var1, var2);
         this.O = var4;
         this.K = var5;
         this.h = var6 <= 0.0F ? 1.0F : var6;
         this.q = var7;
         this.n = var8;
         this.B = var9;
         this.a = var10;
         this.r = var3;
      }

      @Override
      public boolean isBound() {
         return this.n != null;
      }

      public float m$k() {
         return this.n != null ? (float)this.n.getAsDouble() : this.r;
      }

      public float m$7() {
         return this.O;
      }

      public float max() {
         return this.K;
      }

      public float step() {
         return this.h;
      }

      public String m$i() {
         return this.q;
      }

      public float m$8() {
         return this.K <= this.O ? 0.0F : (this.m$k() - this.O) / (this.K - this.O);
      }

      public void m$h(float var1) {
         float var3 = Math.clamp(Math.round(var1 / this.h) * this.h, this.O, this.K);
         if (this.B != null) {
            this.B.accept(var3);
         } else {
            this.r = var3;
         }
      }

      public void m$g(float var1) {
         this.m$h(this.O + Math.clamp(var1, 0.0F, 1.0F) * (this.K - this.O));
      }

      public String m$2() {
         float var1 = this.m$k();
         if (this.a != null) {
            return this.a.apply(var1);
         } else {
            String var2 = this.h >= 1.0F && var1 == Math.floor(var1)
               ? String.valueOf((int)var1)
               : String.format(Locale.ROOT, "%.2f", var1);
            return var2 + this.q;
         }
      }
   }

   public static final class NestedLL extends WidgetsInterface.NestedLB {
      private final Supplier<String> r;
      private final Consumer<String> a;
      private final String q;
      private final int O;
      private String B;

      public NestedLL(String var1, String var2, String var3, String var4, int var5) {
         this(var1, var2, var3, var4, var5, null, null);
      }

      NestedLL(
         String var1, String var2, String var3, String var4, int var5, Supplier<String> var6, Consumer<String> var7
      ) {
         super(var1, var2);
         this.q = var4;
         this.O = Math.max(1, var5);
         this.r = var6;
         this.a = var7;
         if (var6 == null) {
            this.m$f(var3);
         }
      }

      @Override
      public boolean isBound() {
         return this.r != null;
      }

      public String m$k() {
         return this.r != null ? this.r.get() : this.B;
      }

      public String m$a() {
         return this.q;
      }

      public int m$6() {
         return this.O;
      }

      public void m$f(String var1) {
         String var3 = var1 == null ? "" : var1;
         int var4 = var3.codePointCount(0, var3.length());
         if (var4 > this.O) {
            var3 = var3.substring(0, var3.offsetByCodePoints(0, this.O));
         }

         if (this.a != null) {
            this.a.accept(var3);
         } else {
            this.B = var3;
         }
      }
   }

   public static final class NestedLM extends WidgetsInterface.NestedLB {
      private final BooleanSupplier B;
      private final Consumer<Boolean> O;
      private boolean a;

      public NestedLM(String var1, String var2, boolean var3) {
         this(var1, var2, var3, null, null);
      }

      NestedLM(String var1, String var2, boolean var3, BooleanSupplier var4, Consumer<Boolean> var5) {
         super(var1, var2);
         this.B = var4;
         this.O = var5;
         this.a = var3;
      }

      @Override
      public boolean isBound() {
         return this.B != null;
      }

      public boolean m$k() {
         return this.B != null ? this.B.getAsBoolean() : this.a;
      }

      public void m$f(boolean var1) {
         if (this.O != null) {
            this.O.accept(var1);
         } else {
            this.a = var1;
         }
      }

      public boolean m$3() {
         this.m$f(!this.m$k());
         return this.m$k();
      }
   }
}
