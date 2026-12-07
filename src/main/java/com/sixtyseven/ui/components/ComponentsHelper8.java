package com.sixtyseven.ui.components;

import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InvalidFont;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import java.util.function.Consumer;
import java.util.function.IntPredicate;
import net.minecraft.client.MinecraftClient;

public final class ComponentsHelper8 {
   private final StringBuilder q = new StringBuilder();
   private int b;
   private int k;
   private float r;
   private float B;
   private float l = 1.0F;
   private float h;
   private boolean F;
   private long O;
   private boolean K;
   public String placeholder = "";
   public int maxLength = 64;
   public IntPredicate filter = var0 -> var0 >= 32 && var0 != 127;
   public Consumer<String> onChange = var0 -> {};
   public Runnable onEnter = () -> {};
   public Runnable onEscape = () -> {};
   private float X;
   private float a;
   private InvalidFont n;

   public String text() {
      return this.q.toString();
   }

   public void m$9(String var1) {
      this.q.setLength(0);
      this.q.append(m$1(var1, this.maxLength));
      this.b = this.k = this.q.length();
   }

   public static String m$1(String var0, int var1) {
      if (var0.length() <= var1) {
         return var0;
      } else {
         int var2 = var1;
         if (var1 > 0 && Character.isHighSurrogate(var0.charAt(var1 - 1))) {
            var2 = var1 - 1;
         }

         return var0.substring(0, Math.max(0, var2));
      }
   }

   public void m$8() {
      this.k = 0;
      this.b = this.q.length();
   }

   public boolean m$2() {
      return this.b != this.k;
   }

   private int X() {
      return Math.min(this.b, this.k);
   }

   private int k() {
      return Math.max(this.b, this.k);
   }

   private void k_void() {
      this.B = 0.0F;
      this.onChange.accept(this.q.toString());
   }

   private void k(String var1) {
      StringBuilder var2 = new StringBuilder();
      var1.codePoints().filter(this.filter).forEach(var2::appendCodePoint);
      int var3 = this.X();
      this.q.delete(var3, this.k());
      int var4 = this.maxLength - this.q.length();
      String var5 = m$1(var2.toString(), Math.max(0, var4));
      this.q.insert(var3, var5);
      this.b = this.k = var3 + var5.length();
      this.k_void();
   }

   private int k(int var1) {
      int var3 = var1;

      while (var3 > 0 && Character.isWhitespace(this.q.charAt(var3 - 1))) {
         var3--;
      }

      while (var3 > 0 && !Character.isWhitespace(this.q.charAt(var3 - 1))) {
         var3--;
      }

      return var3;
   }

   private int X(int var1) {
      int var3 = var1;
      int var4 = this.q.length();

      while (var3 < var4 && Character.isWhitespace(this.q.charAt(var3))) {
         var3++;
      }

      while (var3 < var4 && !Character.isWhitespace(this.q.charAt(var3))) {
         var3++;
      }

      return var3;
   }

   public boolean m$3(int var1, int var2) {
      boolean var4 = (var2 & 2) != 0 || (var2 & 8) != 0;
      boolean var5 = (var2 & 1) != 0;
      MinecraftClient var6 = MinecraftClient.getInstance();
      switch (var1) {
         case 256:
            this.onEscape.run();
            return true;
         case 257:
         case 335:
            this.onEnter.run();
            return true;
         case 259:
            if (this.m$2()) {
               this.k("");
            } else if (this.b > 0) {
               int var8 = var4 ? this.k(this.b) : this.q.offsetByCodePoints(this.b, -1);
               this.q.delete(var8, this.b);
               this.b = this.k = var8;
               this.k_void();
            }

            UiHelper.m$0(UiHelper.EnumLA.TYPE, 0.85F);
            return true;
         case 261:
            if (this.m$2()) {
               this.k("");
            } else if (this.b < this.q.length()) {
               int var7 = var4 ? this.X(this.b) : this.q.offsetByCodePoints(this.b, 1);
               this.q.delete(this.b, var7);
               this.k_void();
            }

            return true;
         case 262:
            if (this.m$2() && !var5) {
               this.b = this.k = this.k();
            } else {
               this.b = var4
                  ? this.X(this.b)
                  : Math.min(this.q.length(), this.b < this.q.length() ? this.q.offsetByCodePoints(this.b, 1) : this.b);
               if (!var5) {
                  this.k = this.b;
               }
            }

            this.B = 0.0F;
            return true;
         case 263:
            if (this.m$2() && !var5) {
               this.b = this.k = this.X();
            } else {
               this.b = var4 ? this.k(this.b) : Math.max(0, this.b > 0 ? this.q.offsetByCodePoints(this.b, -1) : 0);
               if (!var5) {
                  this.k = this.b;
               }
            }

            this.B = 0.0F;
            return true;
         case 268:
            this.b = 0;
            if (!var5) {
               this.k = 0;
            }

            return true;
         case 269:
            this.b = this.q.length();
            if (!var5) {
               this.k = this.b;
            }

            return true;
         default:
            if (var4) {
               switch (var1) {
                  case 65:
                     this.m$8();
                     return true;
                  case 67:
                     if (this.m$2()) {
                        var6.keyboard.setClipboard(this.q.substring(this.X(), this.k()));
                     }

                     return true;
                  case 86:
                     this.k(var6.keyboard.getClipboard().replace("\n", " ").replace("\r", ""));
                     return true;
                  case 88:
                     if (this.m$2()) {
                        var6.keyboard.setClipboard(this.q.substring(this.X(), this.k()));
                        this.k("");
                     }

                     return true;
               }
            }

            return false;
      }
   }

   public boolean m$0(int var1) {
      if (!this.filter.test(var1)) {
         return false;
      } else {
         this.k(new String(Character.toChars(var1)));
         UiHelper.m$0(UiHelper.EnumLA.TYPE, 0.92F + (float)Math.random() * 0.2F);
         return true;
      }
   }

   public void m$4(float var1, boolean var2) {
      long var5;
      label15: {
         int var4 = this.k(var1);
         var5 = System.currentTimeMillis();
         if (var5 - this.O < 300L && !var2) {
            this.k = this.k(var4);
            this.b = this.X(var4);
            if (true) {
               break label15;
            }
         }

         this.b = var4;
         if (!var2) {
            this.k = var4;
         }
      }

      this.O = var5;
      this.K = true;
      this.B = 0.0F;
   }

   public void m$5(float var1) {
      if (this.K) {
         this.b = this.k(var1);
      }
   }

   public void m$6() {
      this.K = false;
   }

   private int k(float var1) {
      if (this.n == null) {
         return this.q.length();
      } else {
         float var3 = var1 - this.X + this.r;
         String var4 = this.q.toString();
         float var5 = 0.0F;
         int var6 = 0;

         while (var6 < var4.length()) {
            int var7 = var4.codePointAt(var6);
            int var8 = var6 + Character.charCount(var7);
            float var9 = this.n.m$0(var7) * this.a;
            if (var3 < var5 + var9 / 2.0F) {
               return var6;
            }

            var5 += var9;
            var6 = var8;
            if (false) {
               break;
            }
         }

         return var4.length();
      }
   }

   public void render(
      ComponentsHelper4 var1,
      InvalidFont var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      boolean var8,
      int var9
   ) {
      RenderHelper2 var11 = var1.ui;
      this.B = this.B + var11.dt;
      this.X = var4;
      this.a = var3;
      this.n = var2;
      String var12 = this.q.toString();
      float var13 = var11.width(var2, var12.substring(0, Math.min(this.b, var12.length())), var3);
      float var14 = var11.width(var2, var12, var3);
      float var15 = Math.min(24.0F, var6 * 0.25F);
      if (var13 - this.r > var6 - 2.0F) {
         this.r = var13 - var6 + 2.0F;
      } else if (var13 - this.r < var15 && this.r > 0.0F) {
         this.r = Math.max(0.0F, var13 - var15);
      }

      this.r = Math.max(0.0F, Math.min(this.r, Math.max(0.0F, var14 - var6 + 2.0F)));
      this.l = AnimationHelper3.m$0(this.l, var12.isEmpty() ? 1.0F : 0.0F, 18.0F, var11.dt);
      var1.m$8(var4 - 2.0F, var5 - var7 / 2.0F, var6 + 4.0F, var7);
      if (this.l > 0.01F && !this.placeholder.isEmpty()) {
         var11.m$15(
            var2, this.placeholder, var4 + (1.0F - this.l) * 8.0F, var5, var3, RenderHelper.m$3(-9344641, this.l)
         );
      }

      if (var8 && this.m$2()) {
         float var16 = var11.width(var2, var12.substring(0, this.X()), var3) - this.r;
         float var17 = var11.width(var2, var12.substring(0, this.k()), var3) - this.r;
         var11.m$p(var4 + var16, var5 - var3 * 0.72F, var17 - var16, var3 * 1.44F, 3.0F, UiHelper2.accent(0.32F));
      }

      label48: {
         var11.m$15(var2, var12, var4 - this.r, var5, var3, var9);
         if (var8) {
            float var19 = var4 + var13 - this.r;
            if (!this.F) {
               this.h = var19;
               this.F = true;
            }

            this.h = AnimationHelper3.m$0(this.h, var19, 40.0F, var11.dt);
            float var20 = this.B % 1.06F;
            float var18 = var20 < 0.55F
               ? 1.0F
               : (var20 < 0.65F ? 1.0F - (var20 - 0.55F) / 0.1F : (var20 < 0.96F ? 0.0F : (var20 - 0.96F) / 0.1F));
            var11.m$p(
               this.h - 0.75F,
               var5 - var3 * 0.62F,
               1.5F,
               var3 * 1.24F,
               0.75F,
               UiHelper2.m$0(Math.max(0.0F, Math.min(1.0F, var18)))
            );
            if (true) {
               break label48;
            }
         }

         this.F = false;
      }

      var1.m$7();
   }

   public void m$7() {
      this.B = 0.0F;
   }
}
