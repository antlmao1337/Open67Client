package com.sixtyseven.ui.clickgui;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.chat.ChatHelper3;
import com.sixtyseven.radio.RadioListenerFailed;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper3;
import com.sixtyseven.ui.components.ComponentsHelper4;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class BackToModules {
   public static final List<BackToModules.EnumLB> BAR = List.of(
      BackToModules.EnumLB.CONFIGS,
      BackToModules.EnumLB.PROFILE,
      BackToModules.EnumLB.HUD,
      BackToModules.EnumLB.EMOTES,
      BackToModules.EnumLB.WARDROBE,
      BackToModules.EnumLB.CHAT,
      BackToModules.EnumLB.GAMBLE,
      BackToModules.EnumLB.SETTINGS
   );
   public static final float H = 32.0F;
   private static final float K = 12.5F;
   private static final float h = 20.0F;
   private static final float n = 4.0F;
   private static final float b = 3.0F;
   private final BackToModules.CallbackLA m;
   private final ComponentsHelper2[] D = new ComponentsHelper2[BackToModules.EnumLB.values().length];
   private final ComponentsHelper2[] q = new ComponentsHelper2[BackToModules.EnumLB.values().length];
   private final ComponentsHelper2[] k = new ComponentsHelper2[BackToModules.EnumLB.values().length];
   private final float[] O = new float[BackToModules.EnumLB.values().length];
   private final float[] A = new float[BackToModules.EnumLB.values().length];
   private final ComponentsHelper2 a = new ComponentsHelper2(14.0F, 10.0F);
   private final AnimationHelper2 F = new AnimationHelper2(0.0F, 330.0F, 30.0F);
   private final AnimationHelper2 E = new AnimationHelper2(0.0F, 330.0F, 30.0F);
   private final ComponentsHelper2 r = new ComponentsHelper2(14.0F, 10.0F);
   private float X = 20.0F;
   private int l = -1;
   private int u = -1;
   private BackToModules.EnumLB B;
   public float x;
   public float y;
   public float w;

   public BackToModules(BackToModules.CallbackLA var1) {
      boolean var2 = false;
      this.B = BackToModules.EnumLB.MODULES;
      this.m = var1;
      int var3 = 0;

      while (var3 < this.D.length) {
         this.D[var3] = new ComponentsHelper2(14.0F, 10.0F);
         this.q[var3] = new ComponentsHelper2(14.0F, 10.0F);
         this.k[var3] = new ComponentsHelper2(30.0F, 10.0F);
         var3++;
         if (var2) {
            break;
         }
      }
   }

   public void render(ComponentsHelper4 var1, BackToModules.EnumLB var2, boolean var3, ComponentsHelper3 var4) {
      RenderHelper2 var6 = var1.ui;
      float var7 = var6.dt;
      this.B = var2;
      this.k(var6, var1.width);
      float var8 = this.y + 16.0F;
      float var9 = this.r.m$0(var3 && ComponentsHelper4.m$1(), var7);
      var6.m$y(this.x, this.y + 3.0F, this.w, 32.0F, 16.0F, 9.0F, 1795162112);
      var6.m$s(this.x, this.y, this.w, 32.0F, 16.0F, UiHelper2.m$6(-14870745, 1.03F), UiHelper2.m$6(-15462628, 1.03F));
      this.k(var6, var2, var7);
      boolean var10 = false;

      for (int var11 = 0; var11 < BAR.size(); var11++) {
         BackToModules.EnumLB var12 = BAR.get(var11);
         int var13 = var12.ordinal();
         float var14 = this.O[var13];
         float var15 = this.A[var13];
         boolean var16 = var12 == var2;
         boolean var17 = var3 && var1.m$6(var14, this.y, var15, 32.0F);
         var10 |= var17;
         if (var17 && this.u != var13) {
            this.u = var13;
            if (!var16) {
               UiHelper.m$0(UiHelper.EnumLA.HOVER, 1.0F + var11 * 0.04F);
            }
         }

         float var18 = this.D[var13].m$0(var16 || var17, var7);
         float var19 = this.q[var13].m$0(var17 && !var16, var7);
         float var20 = this.k[var13].m$0(this.l == var13 && var17, var7);
         if (var11 > 0) {
            float var21 = 1.0F - Math.max(var18, this.D[BAR.get(var11 - 1).ordinal()].value);
            if (var21 > 0.01F) {
               var6.m$p(var14 - 0.5F, this.y + 9.0F, 1.0F, 14.0F, 0.0F, RenderHelper.m$e(-1, 0.09F * var21));
            }
         }

         var6.m$m();
         if (var20 > 0.01F) {
            var6.m$3();
            var6.scale(1.0F - 0.04F * var20, var14 + var15 / 2.0F, var8);
         }

         if (var19 > 0.01F) {
            var6.m$p(var14 + 3.0F, this.y + 3.0F, var15 - 6.0F, 26.0F, 13.0F, UiHelper2.accent(0.09F * var19));
         }

         var6.m$14(
            InterRegular.SEMIBOLD,
            var12.label,
            var14 + var15 / 2.0F,
            var8,
            12.5F,
            RenderHelper.m$6(-790792, UiHelper2.m$0(), var18)
         );
         if (var12 == BackToModules.EnumLB.CHAT && !var16 && ChatHelper3.m$j() > 0) {
            String var23 = ChatHelper3.m$j() > 9 ? "9+" : String.valueOf(ChatHelper3.m$j());
            float var22 = Math.max(14.0F, var6.width(InterRegular.BOLD, var23, 8.5F) + 8.0F);
            var6.m$p(var14 + var15 - var22 - 1.0F, this.y - 5.0F, var22, 14.0F, 7.0F, UiHelper2.accent());
            var6.m$14(
               InterRegular.BOLD, var23, var14 + var15 - var22 / 2.0F - 1.0F, this.y + 2.0F, 8.5F, UiHelper2.m$7()
            );
         }

         if (var12 == BackToModules.EnumLB.GAMBLE && RadioListenerFailed.on()) {
            float var24 = (float)(0.6 + 0.4 * Math.sin(var6.time * 6.0F));
            var6.m$5(var14 + var15 - this.X * 0.55F, var8, 2.6F, UiHelper2.m$0(var24));
         }

         if (var20 > 0.01F) {
            var6.m$9();
         }

         var6.m$j();
         if (var9 > 0.01F) {
            var6.m$n(var9);
            var6.m$15(InterRegular.SEMIBOLD, String.valueOf(var11 + 1), var14 + this.X * 0.35F, var8, 9.0F, -11646887);
            var6.m$k();
         }

         if (var17) {
            var1.m$2(StandardCursors.POINTING_HAND);
            if (var16) {
               var4.m$1(this.D[var13], "Back to modules", null, "Esc");
            } else if (var12 == BackToModules.EnumLB.CHAT && ChatHelper3.m$j() > 0) {
               var4.m$1(
                  this.D[var13], "Chat", ChatHelper3.m$j() == 1 ? "1 new message" : ChatHelper3.m$j() + " new messages"
               );
            }
         }
      }

      if (!var10) {
         this.u = -1;
      }
   }

   private void k(RenderHelper2 var1, float var2) {
      float var4 = 0.0F;

      for (BackToModules.EnumLB var6 : BAR) {
         var4 += var1.width(InterRegular.SEMIBOLD, var6.label, 12.5F);
      }

      this.X = Math.max(4.0F, Math.min(20.0F, (var2 - 40.0F - var4) / (BAR.size() * 2)));
      this.w = 0.0F;
      Iterator var8 = BAR.iterator();

      while (true) {
         if (!var8.hasNext()) {
            this.x = Math.round((var2 - this.w) / 2.0F);
            break;
         }

         BackToModules.EnumLB var10 = (BackToModules.EnumLB)var8.next();
         this.A[var10.ordinal()] = Math.round(var1.width(InterRegular.SEMIBOLD, var10.label, 12.5F) + this.X * 2.0F);
         if (false) {
            break;
         }

         this.w = this.w + this.A[var10.ordinal()];
      }

      float var9 = this.x;

      for (BackToModules.EnumLB var7 : BAR) {
         this.O[var7.ordinal()] = var9;
         var9 += this.A[var7.ordinal()];
         if (false) {
            break;
         }
      }
   }

   private void k(RenderHelper2 var1, BackToModules.EnumLB var2, float var3) {
      boolean var5;
      var5 = var2 != BackToModules.EnumLB.MODULES;
      label38:
      if (var5) {
         float var6 = this.O[var2.ordinal()] + 3.0F;
         float var7 = this.A[var2.ordinal()] - 6.0F;
         if (this.a.value <= 0.01F) {
            this.F.snap(var6);
            this.E.snap(var7);
            if (true) {
               break label38;
            }
         }

         this.F.m$0(var6);
         this.E.m$0(var7);
      }

      float var12 = this.a.m$0(var5, var3);
      float var13 = this.F.m$2(var3);
      float var8 = this.E.m$2(var3);
      if (!(var12 <= 0.01F)) {
         boolean var9 = !this.F.m$1() || !this.E.m$1();
         if (var9) {
            var1.m$3();
         }

         float var10 = Math.max(this.x + 3.0F, var13);
         float var11 = Math.min(this.x + this.w - 3.0F, var13 + var8);
         var1.m$p(var10, this.y + 3.0F, var11 - var10, 26.0F, 13.0F, UiHelper2.accent(0.18F * var12));
         if (var9) {
            var1.m$9();
         }
      }
   }

   public boolean m$1(ComponentsHelper4 var1) {
      return var1.m$6(this.x, this.y, this.w, 32.0F);
   }

   public float m$0(BackToModules.EnumLB var1) {
      return this.O[var1.ordinal()] + this.A[var1.ordinal()] / 2.0F;
   }

   public boolean m$2(ComponentsHelper4 var1, int var2) {
      if (!this.m$1(var1)) {
         return false;
      } else {
         for (BackToModules.EnumLB var5 : BAR) {
            int var6 = var5.ordinal();
            if (var1.m$6(this.O[var6], this.y, this.A[var6], 32.0F)) {
               this.l = var6;
               this.m.selectTab(var5 == this.B ? BackToModules.EnumLB.MODULES : var5);
               return true;
            }
         }

         return true;
      }
   }

   public void m$3() {
      this.l = -1;
   }

   public interface CallbackLA {
      void selectTab(BackToModules.EnumLB var1);

      void searchChanged(String var1);

      void searchSubmitted();

      default void switchStyle() {
      }

      default void openLayoutMenu(float var1, float var2) {
      }

      default boolean layoutMenuOpen() {
         return false;
      }
   }

   public static enum EnumLB {
      MODULES("Modules", 57599),
      HUD("HUD", 57793),
      EMOTES("Emotes", 57700),
      WARDROBE("Wardrobe", 57802),
      CHAT("Chat", 57622),
      PROFILE("Profile", 58465),
      GAMBLE("Gamble", 58053),
      CONFIGS("Configs", 57559),
      SETTINGS("Settings", 57684);

      public final String label;
      public final int icon;

      private EnumLB(String var3, int var4) {
         this.label = var3;
         this.icon = var4;
      }
   }
}
