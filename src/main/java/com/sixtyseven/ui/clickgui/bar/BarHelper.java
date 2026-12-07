package com.sixtyseven.ui.clickgui.bar;

import com.sixtyseven.ui.UiHelper;

public final class BarHelper {
   private static final long B = 12000000L;
   private BarHelper.EnumLA b = BarHelper.EnumLA.IDLE;
   private float X;
   private int a;
   private float k;
   private long l;
   public float flash;

   public BarHelper.EnumLA phase() {
      return this.b;
   }

   public float score() {
      return this.k;
   }

   public int m$0() {
      return this.a;
   }

   public float m$3() {
      return Math.max(0.0F, 5.0F - this.X);
   }

   public float m$1() {
      return this.X / 5.0F;
   }

   public float live() {
      return this.a / Math.max(1.0F, this.X);
   }

   public void click() {
      long var2 = System.nanoTime();
      if (this.b == BarHelper.EnumLA.RUNNING) {
         if (var2 - this.l < 12000000L) {
            return;
         }

         this.a++;
      } else {
         this.b = BarHelper.EnumLA.RUNNING;
         this.X = 0.0F;
         this.a = 1;
      }

      this.l = var2;
      this.flash = 1.0F;
      UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.25F + Math.min(0.35F, this.a * 0.006F), 0.45F);
   }

   public boolean m$4(float var1) {
      this.flash = Math.max(0.0F, this.flash - var1 * 7.0F);
      if (this.b != BarHelper.EnumLA.RUNNING) {
         return false;
      } else {
         this.X += var1;
         if (this.X < 5.0F) {
            return false;
         } else {
            this.X = 5.0F;
            this.b = BarHelper.EnumLA.DONE;
            this.k = Math.min(30.0F, Math.round(this.a / 5.0F * 10.0F) / 10.0F);
            UiHelper.m$0(UiHelper.EnumLA.SUCCESS, 1.15F, 0.8F);
            return true;
         }
      }
   }

   public void m$2() {
      this.b = BarHelper.EnumLA.IDLE;
      this.X = 0.0F;
      this.a = 0;
      this.k = 0.0F;
   }

   public static enum EnumLA {
      IDLE,
      RUNNING,
      DONE;
   }
}
