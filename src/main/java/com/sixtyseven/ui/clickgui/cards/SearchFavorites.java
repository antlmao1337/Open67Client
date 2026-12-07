package com.sixtyseven.ui.clickgui.cards;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.cloud.CloudHelper;
import com.sixtyseven.cloud.SharedConfig;
import com.sixtyseven.cloud.VarIntTooLong;
import com.sixtyseven.config.Pink;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.ResetArrangementScreen;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.components.ComponentsHelper6;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsHelper8;
import com.sixtyseven.ui.components.ComponentsHelper9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.gui.cursor.StandardCursors;

public final class SearchFavorites {
   static final float ROW = 64.0F;
   private static final float b = 6.0F;
   private static final float X = 230.0F;
   private static final Map<String, Long> I = new HashMap<>();
   private final ResetArrangementScreen O;
   private final ComponentsHelper8 w = new ComponentsHelper8();
   private boolean Z;
   private boolean F;
   private boolean A;
   private final AnimationHelper2 q = new AnimationHelper2(0.0F, 300.0F, 34.0F);
   private final ComponentsHelper2 f = new ComponentsHelper2(20.0F, 12.0F);
   private final ComponentsHelper2 L = new ComponentsHelper2();
   private final ComponentsHelper2 K = new ComponentsHelper2();
   private final ComponentsHelper2 E = new ComponentsHelper2();
   private final Map<String, ComponentsHelper2> B = new HashMap<>();
   private final List<String> x = new ArrayList<>();
   private final Set<String> n = new HashSet<>();
   private long s;
   private float t;
   private float r;
   private float k;
   private float D;
   private float V;
   private float m;
   private float o;
   private float u;
   private float a;
   private float y;
   private float h;
   private final List<SearchFavorites.ListingData> l = new ArrayList<>();

   public SearchFavorites(ResetArrangementScreen var1) {
      this.O = var1;
      this.w.maxLength = 40;
      this.w.onEscape = () -> {
         if (!this.w.text().isEmpty()) {
            this.w.m$9("");
            UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.3F, 0.7F);
            if (true) {
               return;
            }
         }

         this.Z = false;
      };
      this.w.onChange = var1x -> this.q.m$0(0.0F);
   }

   public void m$b(boolean var1) {
      this.F = var1;
      this.w.placeholder = var1 ? "Search favorites" : "Search configs or servers";
      this.m$7();
   }

   public void m$7() {
      SharedConfig.m$h();
      this.s = System.currentTimeMillis();
      this.q.snap(0.0F);
      this.x.clear();
      this.n.clear();
   }

   public void m$c(String var1) {
      this.w.m$9(var1);
      this.Z = false;
      this.q.m$0(0.0F);
   }

   public boolean m$1() {
      return this.Z;
   }

   private ComponentsHelper2 k(String var1) {
      return this.B.computeIfAbsent(var1, var0 -> new ComponentsHelper2(20.0F, 12.0F));
   }

   static float m$8(String var0) {
      Long var1 = I.get(var0);
      return var1 == null ? 0.0F : You.m$8(var1);
   }

   private List<CloudHelper> k() {
      var var2 = SharedConfig.listings();
      HashMap var3 = new HashMap();

      for (CloudHelper var5 : var2) {
         var3.put(var5.id, var5);
      }

      if (!var3.keySet().equals(this.n)) {
         ArrayList<CloudHelper> var9 = new ArrayList<>(var2);
         var9.sort(this.A ? SharedConfig.NEWEST : SharedConfig.MOST_LIKED);
         this.x.clear();
         this.n.clear();

         for (CloudHelper var6 : var9) {
            this.x.add(var6.id);
            this.n.add(var6.id);
            if (false) {
               break;
            }
         }
      }

      String var10 = this.w.text();
      ArrayList var12 = new ArrayList();

      for (String var7 : this.x) {
         CloudHelper var8 = (CloudHelper)var3.get(var7);
         if (var8 != null && (!this.F || SharedConfig.m$4(var8)) && SharedConfig.m$c(var8, var10)) {
            var12.add(var8);
         }
      }

      return var12;
   }

   public void m$9(ComponentsHelper4 var1, float var2, float var3, boolean var4) {
      RenderHelper2 var6 = var1.ui;
      this.V = var3;
      float var7 = var2;
      if (!this.F) {
         String var8 = this.A ? "Newest" : "Most liked";
         this.u = 30.0F + var6.width(InterRegular.MEDIUM, var8, 12.0F) + 7.0F + 12.0F + 9.0F;
         var7 = var2 - this.u;
         this.o = var7;
         boolean var9 = var4 && var1.m$6(var7, var3, this.u, 32.0F);
         float var10 = this.L.m$0(var9, var6.dt);
         var6.m$p(var7, var3, this.u, 32.0F, 9.0F, RenderHelper.m$e(-1, 0.045F * var10));
         var6.icon(this.A ? '\ue412' : '\ue0f2', var7 + 16.5F, var3 + 16.0F, 13.0F, -9344641);
         var6.m$15(
            InterRegular.MEDIUM, var8, var7 + 30.0F, var3 + 16.0F, 12.0F, RenderHelper.m$6(-5791816, -790792, var10)
         );
         var6.icon(57453, var7 + this.u - 15.0F, var3 + 16.0F, 12.0F, -9344641);
         if (var9) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }

         var7 -= 6.0F;
      }

      var7 -= 230.0F;
      this.m = var7;
      float var14 = this.f.m$0(this.Z, var6.dt);
      var6.m$p(var7, var3, 230.0F, 32.0F, 9.0F, 939524096);
      var6.m$12(var7, var3, 230.0F, 32.0F, 9.0F, 1.0F, RenderHelper.m$6(318767103, UiHelper2.accent(0.6F), var14));
      var6.icon(57681, var7 + 16.5F, var3 + 16.0F, 13.0F, RenderHelper.m$6(-9344641, UiHelper2.m$0(), var14));
      boolean var15 = !this.w.text().isEmpty();
      this.w
         .render(
            var1,
            InterRegular.REGULAR,
            12.0F,
            var7 + 31.0F,
            var3 + 16.0F,
            199.0F - (var15 ? 30 : 10),
            32.0F,
            this.Z,
            -790792
         );
      boolean var16 = var4 && var15 && var1.m$6(var7 + 230.0F - 26.0F, var3 + 7.0F, 18.0F, 18.0F);
      if (var15) {
         float var11 = this.K.m$0(var16, var6.dt);
         var6.m$p(var7 + 230.0F - 26.0F, var3 + 7.0F, 18.0F, 18.0F, 5.0F, RenderHelper.m$e(-1, 0.06F * var11));
         var6.icon(57778, var7 + 230.0F - 17.0F, var3 + 16.0F, 11.0F, RenderHelper.m$6(-9344641, -790792, var11));
      }

      if (var16) {
         var1.m$2(StandardCursors.POINTING_HAND);
      } else if (var4 && var1.m$6(var7, var3, 230.0F, 32.0F)) {
         var1.m$2(StandardCursors.IBEAM);
      }
   }

   private void k_void() {
      ArrayList var1 = new ArrayList();
      var1.add(
         new ComponentsHelper9.IconData(this.A ? '\ue0f2' : '\ue06c', "Most liked", null, false, () -> this.k(false))
      );
      var1.add(new ComponentsHelper9.IconData(this.A ? '\ue06c' : '\ue412', "Newest", null, false, () -> this.k(true)));
      this.O.openMenu(new ComponentsHelper9(this.o + this.u, this.V + 36.0F, true, var1));
   }

   private void k(boolean var1) {
      if (this.A != var1) {
         this.A = var1;
         this.x.clear();
         this.n.clear();
         this.q.m$0(0.0F);
         this.s = System.currentTimeMillis();
      }
   }

   public void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      this.t = var2;
      this.r = var3;
      this.k = var4;
      this.D = var5;
      var var9 = this.k();
      this.l.clear();
      float var10 = var9.size() * 70.0F - 6.0F;
      this.q.target = Math.max(0.0F, Math.min(Math.max(0.0F, var10 - var5 + 8.0F), this.q.target));
      float var11 = this.q.m$2(var8.dt);
      if (var9.isEmpty()) {
         this.k(var8, var2, var3, var4, var5);
      } else {
         var1.m$8(var2 - 4.0F, var3 - 2.0F, var4 + 8.0F, var5 + 4.0F);
         float var12 = (float)(System.currentTimeMillis() - this.s) / 1000.0F;
         float var13 = var3 - var11;
         int var14 = 0;

         while (var14 < var9.size()) {
            if (var13 + 64.0F >= var3 - 2.0F && var13 <= var3 + var5 + 2.0F) {
               float var15 = Math.max(0.0F, Math.min(1.0F, (var12 - Math.min(var14, 10) * 0.035F) / 0.35F));
               this.k(
                  var1,
                  (CloudHelper)var9.get(var14),
                  var2,
                  var13,
                  var4,
                  1.0F - (1.0F - var15) * (1.0F - var15) * (1.0F - var15),
                  var6
               );
            }

            var13 += 70.0F;
            var14++;
            if (false) {
               break;
            }
         }

         var1.m$7();
         You.m$2(var8, var2 - 4.0F, var3 - 2.0F, var4 + 8.0F, var5 + 4.0F, var11 > 1.0F, var10 - var11 > var5 + 2.0F);
      }
   }

   private void k(
      ComponentsHelper4 var1, CloudHelper var2, float var3, float var4, float var5, float var6, boolean var7
   ) {
      RenderHelper2 var9 = var1.ui;
      boolean var10 = var7 && var1.m$5();
      boolean var11 = var10 && var1.m$6(var3, var4, var5, 64.0F);
      float var12 = this.k(var2.id).m$0(var11, var9.dt);
      boolean var13 = var6 < 0.999F;
      var9.m$m();
      if (var13) {
         var9.m$3();
         var9.m$1a(0.0F, (1.0F - var6) * 10.0F);
      }

      var9.m$n(var6);
      var9.m$p(var3, var4, var5, 64.0F, 13.0F, RenderHelper.m$e(-1, 0.025F + 0.02F * var12));
      var9.m$12(var3, var4, var5, 64.0F, 13.0F, 1.0F, 234881023);
      float var14 = var3 + 12.0F;
      float var15 = var4 + 12.0F;
      VarIntTooLong.m$0(var9, var2.server, var14, var15, 40.0F, 11.0F, SharedConfig.m$d());
      boolean var16 = var10 && var1.m$6(var14, var15, 40.0F, 40.0F);
      if (var16) {
         if (var2.m$2()) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }

         this.O
            .tooltip()
            .m$1(
               this.k(var2.id + ":logo"),
               var2.m$2() ? var2.server : "Any server",
               var2.m$2() ? "Show every config for this server" : "Not tied to one server"
            );
      }

      float var17;
      float var18;
      boolean var19;
      float var20;
      float var21;
      label169: {
         var17 = var4 + 18.0F;
         var18 = var3 + var5 - 12.0F;
         var19 = SharedConfig.m$9(var2);
         if (var19) {
            var20 = var9.width(InterRegular.BOLD, "IN USE", 9.5F) + 12.0F;
            var21 = var18 - var20;
            ComponentsHelper7.m$0(var9, "IN USE", var21, var4 + 32.0F, UiHelper2.m$0());
            if (true) {
               break label169;
            }
         }

         var20 = Math.max(52.0F, ComponentsHelper7.m$2(var9, 0, "Use", 28.0F));
         var21 = var18 - var20;
         boolean var22 = var10 && var1.m$6(var21, var17, var20, 28.0F);
         ComponentsHelper7.m$1(
            var1, var21, var17, var20, 28.0F, 9.0F, 0, "Use", 0, this.k(var2.id + ":use").m$0(var22, var9.dt), 0.0F
         );
         if (var22) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }
      }

      float var34 = var21 - 8.0F - 28.0F;
      boolean var23 = SharedConfig.m$4(var2);
      boolean var24 = var10 && var1.m$6(var34, var17, 28.0F, 28.0F);
      You.m$3(var9, var34, var17, 28.0F, var23, this.k(var2.id + ":fav").m$0(var24, var9.dt), m$8(var2.id + ":star"));
      if (var24) {
         var1.m$2(StandardCursors.POINTING_HAND);
         this.O.tooltip().m$1(this.k(var2.id + ":fav"), var23 ? "In your favorites" : "Add to favorites", null);
      }

      float var25 = var34;
      float var26 = 0.0F;
      if (!var2.mine()) {
         String var27 = You.m$1(var2.likes);
         var26 = You.m$7(var9, var27, 28.0F);
         var25 = var34 - 4.0F - var26;
         boolean var28 = SharedConfig.liked(var2);
         boolean var29 = var10 && var1.m$6(var25, var17, var26, 28.0F);
         You.m$6(
            var9,
            var25,
            var17,
            28.0F,
            var27,
            var28,
            this.k(var2.id + ":like").m$0(var29, var9.dt),
            m$8(var2.id + ":heart")
         );
         if (var29) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }
      }

      float var35 = var3 + 65.0F;
      float var36 = var25 - 16.0F - var35;
      String var37 = var9.m$7(InterRegular.SEMIBOLD, var2.name, 13.5F, var36);
      float var30 = var35 + var9.m$15(InterRegular.SEMIBOLD, var37, var35, var4 + 23.0F, 13.5F, -790792);
      String var31 = var2.author != null && !var2.author.isBlank() ? "by " + var2.author : "";
      if (!var31.isEmpty() && var30 + 7.0F + var9.width(InterRegular.REGULAR, var31, 11.5F) <= var35 + var36) {
         var30 += 7.0F + var9.m$15(InterRegular.REGULAR, var31, var30 + 7.0F, var4 + 23.5F, 11.5F, -11646887);
      }

      if (var2.mine() && var30 + 7.0F + 30.0F <= var35 + var36) {
         You.you(var9, var30 + 7.0F, var4 + 23.0F);
      }

      float var32 = var35;
      if (var2.m$2()) {
         String var33 = var9.m$7(InterRegular.MEDIUM, var2.server.trim(), 11.5F, var36 * 0.6F);
         var32 = var35 + var9.m$15(InterRegular.MEDIUM, var33, var35, var4 + 42.0F, 11.5F, -5791816);
         var32 += var9.m$15(InterRegular.REGULAR, " · ", var32, var4 + 42.0F, 11.5F, -9344641);
      }

      var9.m$15(
         InterRegular.REGULAR,
         var9.m$7(InterRegular.REGULAR, var2.description, 11.5F, var35 + var36 - var32),
         var32,
         var4 + 42.0F,
         11.5F,
         -9344641
      );
      if (var11 && !var16 && !var1.m$6(var25, var17, var18 - var25, 28.0F)) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      var9.m$k();
      if (var13) {
         var9.m$9();
      }

      var9.m$j();
      this.l.add(new SearchFavorites.ListingData(var2, var4, var25, var26, var34, var19 ? -1.0F : var21, var20));
   }

   private void k(RenderHelper2 var1, float var2, float var3, float var4, float var5) {
      boolean var8;
      String var9;
      String var10;
      label55: {
         String var7 = this.w.text().trim();
         var8 = this.F && var7.isEmpty();
         if (SharedConfig.m$b()) {
            var9 = "Loading configs";
            var10 = "One moment…";
            if (true) {
               break label55;
            }
         }

         if (var8) {
            var9 = "No favorites yet";
            var10 = "Star a community config to keep it here.";
            if (true) {
               break label55;
            }
         }

         if (var7.isEmpty() && !SharedConfig.online() && !SharedConfig.m$d()) {
            var9 = "Can't reach the 67client servers";
            var10 = "Trying again in a moment. You can still use your own configs.";
            if (true) {
               break label55;
            }
         }

         if (var7.isEmpty()) {
            var9 = "No community configs yet";
            var10 = "Publish one of yours to be the first.";
            if (true) {
               break label55;
            }
         }

         var9 = "Nothing found";
         var10 = "No configs match \"" + var1.m$7(InterRegular.REGULAR, var7, 12.0F, 220.0F) + "\".";
      }

      float var11 = var3 + var5 / 2.0F - 30.0F;
      var1.m$p(var2 + var4 / 2.0F - 32.0F, var11 - 32.0F, 64.0F, 64.0F, 20.0F, 234881023);
      if (var8) {
         var1.icon(57718, var2 + var4 / 2.0F, var11, 28.0F, -9344641);
      } else {
         var1.icon(SharedConfig.m$b() ? '\ue087' : '\ue151', var2 + var4 / 2.0F, var11, 28.0F, -9344641);
      }

      var1.m$14(InterRegular.SEMIBOLD, var9, var2 + var4 / 2.0F, var11 + 52.0F, 14.0F, -790792);
      var1.m$14(InterRegular.REGULAR, var10, var2 + var4 / 2.0F, var11 + 72.0F, 12.0F, -9344641);
   }

   public void m$a(ComponentsHelper4 var1, float var2, float var3, float var4, boolean var5) {
      RenderHelper2 var6 = var1.ui;
      this.h = var3;
      String var7 = SharedConfig.m$f() + " of " + SharedConfig.limit() + " published";
      this.y = You.m$a(var6, SharedConfig.limit(), var7);
      this.a = var2 + var4 - this.y;
      You.m$9(var6, this.a, var3, SharedConfig.m$f(), SharedConfig.limit(), var7);
      boolean var8 = var5 && var1.m$6(this.a, var3 - 10.0F, this.y, 20.0F);
      this.E.m$0(var8, var6.dt);
      if (var8) {
         this.O
            .tooltip()
            .m$1(
               this.E,
               "Publishing",
               "Each account can have "
                  + SharedConfig.limit()
                  + " configs on the Community at a time. Unpublish one to share another."
            );
      }

      String var9 = SharedConfig.m$d()
         ? "Offline preview: hearts and uploads stay on this PC"
         : (
            SharedConfig.online()
               ? "Using a config saves a copy of it in My configs"
               : "Can't reach the 67client servers right now"
         );
      var6.icon(57593, var2 + 6.0F, var3, 12.0F, -11646887);
      var6.m$15(
         InterRegular.REGULAR,
         var6.m$7(InterRegular.REGULAR, var9, 11.5F, var4 - this.y - 48.0F),
         var2 + 19.0F,
         var3,
         11.5F,
         -9344641
      );
   }

   public boolean m$3(ComponentsHelper4 var1, int var2) {
      if (var1.m$6(this.m, this.V, 230.0F, 32.0F)) {
         if (!this.w.text().isEmpty() && var1.m$6(this.m + 230.0F - 26.0F, this.V + 7.0F, 18.0F, 18.0F)) {
            this.w.m$9("");
            UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.3F, 0.7F);
            if (true) {
               return true;
            }
         }

         this.Z = true;
         this.w.m$7();
         this.w.m$4(var1.mouseX, ComponentsHelper4.m$b());
         return true;
      } else {
         this.Z = false;
         if (!this.F && var1.m$6(this.o, this.V, this.u, 32.0F)) {
            this.k_void();
            return true;
         } else if (!var1.m$6(this.t, this.r, this.k, this.D)) {
            return false;
         } else {
            for (SearchFavorites.ListingData var5 : this.l) {
               if (var1.m$6(this.t, var5.y(), this.k, 64.0F)) {
                  CloudHelper var6 = var5.listing();
                  float var7 = var5.y() + 18.0F;
                  if (var2 == 1) {
                     this.k(var6, var1.mouseX + 200.0F, var1.mouseY + 4.0F);
                  } else if (!var6.mine() && var1.m$6(var5.likeX(), var7, var5.likeW(), 28.0F)) {
                     m$e(var6);
                  } else if (var1.m$6(var5.favX(), var7, 28.0F, 28.0F)) {
                     m$d(var6);
                  } else if (var5.useX() >= 0.0F && var1.m$6(var5.useX(), var7, var5.useW(), 28.0F)) {
                     use(var6);
                  } else {
                     if (var6.m$2() && var1.m$6(this.t + 12.0F, var5.y() + 12.0F, 40.0F, 40.0F)) {
                        UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.15F);
                        this.m$c(var6.server.trim());
                        if (true) {
                           return true;
                        }
                     }

                     this.O.openModal(new ShowEveryConfigFor(this.O, var6, this::m$c));
                  }

                  return true;
               }
            }

            return true;
         }
      }
   }

   private void k(CloudHelper var1, float var2, float var3) {
      ArrayList var4 = new ArrayList();
      if (!SharedConfig.m$9(var1)) {
         var4.add(
            new ComponentsHelper9.IconData(
               57522, SharedConfig.m$a(var1) != null ? "Switch to it" : "Use config", null, false, () -> use(var1)
            )
         );
      }

      var4.add(
         new ComponentsHelper9.IconData(
            57593, "Details", null, false, () -> this.O.openModal(new ShowEveryConfigFor(this.O, var1, this::m$c))
         )
      );
      if (!var1.mine()) {
         var4.add(
            new ComponentsHelper9.IconData(
               57586, SharedConfig.liked(var1) ? "Take back heart" : "Give a heart", null, false, () -> m$e(var1)
            )
         );
      }

      var4.add(
         new ComponentsHelper9.IconData(
            57718, SharedConfig.m$4(var1) ? "Remove from favorites" : "Add to favorites", null, false, () -> m$d(var1)
         )
      );
      if (var1.m$2()) {
         var4.add(
            new ComponentsHelper9.IconData(
               57683, "More for " + var1.server.trim(), null, false, () -> this.m$c(var1.server.trim())
            )
         );
      }

      if (var1.mine() && var1.source != null) {
         String var5 = var1.source;
         var4.add(ComponentsHelper9.IconData.SEPARATOR);
         var4.add(
            new ComponentsHelper9.IconData(
               57849, "Edit listing", null, false, () -> this.O.openModal(new Name(this.O, var5))
            )
         );
         var4.add(new ComponentsHelper9.IconData(57531, "Unpublish", null, true, () -> m$f(this.O, var5)));
      }

      this.O.openMenu(new ComponentsHelper9(var2, var3, true, var4));
   }

   public boolean m$6(ComponentsHelper4 var1, double var2) {
      if (var1.m$6(this.t, this.r, this.k, this.D)) {
         this.q.m$0(Math.max(0.0F, this.q.target - (float)var2 * 50.0F));
         return true;
      } else {
         return false;
      }
   }

   public void m$4(ComponentsHelper4 var1) {
      if (this.Z) {
         this.w.m$5(var1.mouseX);
      }
   }

   public void m$5() {
      this.w.m$6();
   }

   public boolean m$2(int var1, int var2) {
      if (!this.Z) {
         return false;
      } else {
         this.w.m$3(var1, var2);
         return true;
      }
   }

   public boolean m$0(int var1) {
      if (!this.Z) {
         if (!Character.isLetter(var1)) {
            return false;
         }

         this.Z = true;
      }

      return this.w.m$0(var1);
   }

   static void m$e(CloudHelper var0) {
      boolean var1 = !SharedConfig.liked(var0);
      SharedConfig.m$l(var0, var1);
      if (var1) {
         I.put(var0.id + ":heart", System.currentTimeMillis());
      }

      UiHelper.m$0(var1 ? UiHelper.EnumLA.TOGGLE_ON : UiHelper.EnumLA.TOGGLE_OFF, var1 ? 1.25F : 1.1F, 0.8F);
   }

   static void m$d(CloudHelper var0) {
      boolean var1 = !SharedConfig.m$4(var0);
      SharedConfig.m$k(var0, var1);
      if (var1) {
         I.put(var0.id + ":star", System.currentTimeMillis());
      }

      UiHelper.m$0(var1 ? UiHelper.EnumLA.TOGGLE_ON : UiHelper.EnumLA.TOGGLE_OFF, var1 ? 1.35F : 1.15F, 0.8F);
      ComponentsHelper5.m$1(
         var1 ? ComponentsHelper5.EnumLB.ON : ComponentsHelper5.EnumLB.OFF,
         57718,
         var1 ? "Added to favorites" : "Removed from favorites",
         var1 ? "\"" + var0.name + "\" is under Favorites now" : var0.name
      );
   }

   static void use(CloudHelper var0) {
      boolean var1 = SharedConfig.m$a(var0) != null;
      if (var1) {
         k(var0, true);
      } else {
         SharedConfig.m$7(var0)
            .whenComplete(
               (var1x, var2) -> {
                  if (var1x != null) {
                     k(var1x, false);
                  } else {
                     UiHelper.m$0(UiHelper.EnumLA.ERROR);
                     ComponentsHelper5.m$1(
                        ComponentsHelper5.EnumLB.BAD,
                        57747,
                        "Could not use \"" + var0.name + "\"",
                        "Can't get it from the 67client servers right now"
                     );
                  }
               }
            );
      }
   }

   private static void k(CloudHelper var0, boolean var1) {
      String var2 = SharedConfig.use(var0);
      if (var2 == null) {
         UiHelper.m$0(UiHelper.EnumLA.ERROR);
         ComponentsHelper5.m$1(
            ComponentsHelper5.EnumLB.BAD,
            57747,
            "Could not use \"" + var0.name + "\"",
            "The config could not be saved or loaded"
         );
      } else {
         UiHelper.m$0(UiHelper.EnumLA.SUCCESS);
         ComponentsHelper5.m$1(
            ComponentsHelper5.EnumLB.GOOD,
            57894,
            "Using \"" + var0.name + "\"",
            var1
               ? "Loaded from My configs"
               : (
                  Pink.m$0().autoSave
                     ? "Saved to My configs · your old setup was saved"
                     : "Saved to My configs as \"" + var2 + "\""
               )
         );
      }
   }

   public static void m$f(ResetArrangementScreen var0, String var1) {
      CloudHelper var2 = SharedConfig.m$g(var1);
      if (var2 != null) {
         var0.openModal(
            ComponentsHelper6.confirm(
               "Unpublish \"" + var2.name + "\"?",
               "It leaves the Community and loses its hearts. Your config stays in My configs.",
               "Unpublish",
               57531,
               () -> {
                  SharedConfig.m$o(var1);
                  ComponentsHelper5.m$1(
                     ComponentsHelper5.EnumLB.OFF,
                     57531,
                     "Unpublished",
                     "\"" + var2.name + "\" is no longer on the Community"
                  );
               }
            )
         );
      }
   }

   private record ListingData(
      CloudHelper listing, float y, float likeX, float likeW, float favX, float useX, float useW
   ) {
   }
}
