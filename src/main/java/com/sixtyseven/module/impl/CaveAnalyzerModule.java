package com.sixtyseven.module.impl;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.cave.CaveHelper;
import com.sixtyseven.cave.CaveHelper10;
import com.sixtyseven.cave.CaveHelper11;
import com.sixtyseven.cave.CaveHelper2;
import com.sixtyseven.cave.CaveHelper3;
import com.sixtyseven.cave.CaveHelper6;
import com.sixtyseven.cave.CaveHelper8;
import com.sixtyseven.cave.CaveWallMeshFailed;
import com.sixtyseven.hud.Fps;
import com.sixtyseven.hud.HudHelper3;
import com.sixtyseven.loader.contracts.CaveAnalyzerContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.render.shader.ShaderHelper;
import com.sixtyseven.render.shader.ShaderHelper2;
import com.sixtyseven.render.shader.luma.LumaHelper;
import com.sixtyseven.render.shader.luma.SceneDepth;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.util.ClickToCopy;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class CaveAnalyzerModule extends Keybind {
   private static final int N = 48;
   private static final int y = 40;
   private static final double u = 6.0;
   private static final int V = 15;
   private static final int S = 60;
   private static final double n = 64.0;
   private static final int K = 10;
   private static final int x = 3;
   private static final int Q = -40008;
   private static final int L = -790792;
   private static final int s = -20406;
   private static final int i = -11548417;
   private static final int f = -40008;
   private static final RenderHelper2 J = new RenderHelper2();
   private static CaveAnalyzerModule t;
   private final Supplier<CaveAnalyzerContract> D;
   public final SettingHelper7 walls;
   public final SettingHelper8 wallSource;
   public final SettingHelper5 wallSeed;
   public final SettingHelper7 wallBehindRock;
   public final SettingHelper4 wallsFrom;
   public final SettingHelper4 wallsDownTo;
   public final SettingHelper4 wallAlpha;
   public final SettingHelper4 wallRange;
   public final SettingHelper10 wallTop;
   public final SettingHelper10 wallBottom;
   public final SettingHelper7 wallFluids;
   public final SettingHelper4 radius;
   public final SettingHelper4 belowY;
   public final SettingHelper4 smallest;
   public final SettingHelper4 closestFrom;
   public final SettingHelper4 most;
   public final SettingHelper7 tunnels;
   public final SettingHelper4 shortest;
   public final SettingHelper7 tunnelChat;
   public final SettingHelper7 tunnelPath;
   public final SettingHelper7 beams;
   public final SettingHelper4 beamRange;
   public final SettingHelper10 closest;
   public final SettingHelper10 cave;
   public final SettingHelper10 tunnel;
   public final SettingHelper7 labels;
   public final SettingHelper4 labelRange;
   public final SettingHelper4 scale;
   public final SettingHelper4 opacity;
   private final CaveHelper10 A = new CaveHelper10();
   private final CaveHelper3 h = new CaveHelper3();
   private final CaveWallMeshFailed w = new CaveWallMeshFailed();
   private int U;
   private CaveHelper11 C;
   private ExecutorService Z;
   private Future<CaveHelper11.CavesData> Y;
   private ClientWorld v;
   private boolean F;
   private boolean R;
   private double z;
   private double p;
   private double E;
   private int I;
   private long e;
   private long G;
   private long o;
   private long m;
   private int W;

   public CaveAnalyzerModule(Supplier<CaveAnalyzerContract> var1) {
      super(
         "Cave Analyzer",
         ModuleCategory.WORLD,
         "Lights up the walls of the caves around you through the rock, beams on big caves rated 1-7, and on 3x3 tunnels dug by players."
      );
      this.D = var1;
      this.m$2n("Walls");
      this.walls = this.m$o("Cave walls", true)
         .m$5("Lights up the walls of every cave around you, through the rock, as deep as the world goes");
      this.wallSource = this.m$3p("Walls from", "Seed", "Seed", "Loaded chunks")
         .m$5("Preview vanilla overworld terrain from a known seed, or show the chunks received by the game.")
         .m$r(this.walls::on);
      this.wallSeed = this.text("World seed", "6608149111735331168", "World seed")
         .m$5("For a vanilla overworld. Leave blank for the current singleplayer seed or loaded chunks on a server.")
         .m$r(() -> this.walls.on() && this.wallSource.is("Seed"));
      this.wallBehindRock = this.m$o("Only behind rock", true)
         .m$5(
            "Walls you can see straight away, like the cave you're in, stay as they are; only caves behind rock light up"
         )
         .m$r(this.walls::on);
      this.wallsFrom = this.number("From Y", 40.0, -64.0, 320.0, 1.0, "")
         .m$5("Walls show from this height down")
         .m$r(this.walls::on);
      this.wallsDownTo = this.number("Down to Y", -64.0, -64.0, 320.0, 1.0, "")
         .m$5("The lowest height that gets walls; -64 is the bottom of the world")
         .m$r(this.walls::on);
      this.wallAlpha = this.number("Alpha", 30.0, 5.0, 100.0, 5.0, "%")
         .m$5("How strongly the walls are lit; lower lets you see more of them behind each other")
         .m$r(this.walls::on);
      this.wallRange = this.number("Wall range", 12.0, 2.0, 32.0, 1.0, " chunks")
         .m$5("How far away walls show in loaded chunks")
         .m$r(this.walls::on);
      this.wallTop = this.color("Top color", -11548417)
         .m$5("Colour of the walls at the From Y height")
         .m$r(this.walls::on);
      this.wallBottom = this.color("Bottom color", -40008)
         .m$5("Colour of the walls at the Down to Y height; in between it blends, so you see how deep a wall is")
         .m$r(this.walls::on);
      this.wallFluids = this.m$o("Water and lava", true)
         .m$5("Flooded caves get blue walls, lava lakes orange ones")
         .m$r(this.walls::on);
      this.m$2n("Scan");
      this.radius = this.number("Radius", 64.0, 32.0, 96.0, 4.0, "m")
         .m$5("How far around you caves and tunnels are looked for");
      this.belowY = this.number("Below Y", 2.0, -60.0, 64.0, 1.0, "")
         .m$5("Beams and labels only work while you're below this height; the walls always show");
      this.m$2n("Caves");
      this.smallest = this.number("Smallest cave", 2.0, 1.0, 7.0, 1.0, "")
         .m$5("Smallest rating that gets a beam and a label");
      this.closestFrom = this.number("Closest from", 5.0, 1.0, 7.0, 1.0, "")
         .m$5("The closest cave with this rating or higher gets the accent colour");
      this.most = this.number("Most at once", 8.0, 1.0, 16.0, 1.0, "")
         .m$5("How many caves show at the same time, nearest first");
      this.m$2n("Drill tunnels");
      this.tunnels = this.m$o("Drill tunnels", true).m$5("Flags 3x3 tunnels dug by players, also when dug at an angle");
      this.shortest = this.number("Shortest tunnel", 12.0, 8.0, 40.0, 1.0, "m")
         .m$5("Shorter tunnels aren't flagged")
         .m$r(this.tunnels::on);
      this.tunnelChat = this.m$o("Chat message", true)
         .m$5("A line in the chat for every new tunnel, with its coordinates")
         .m$r(this.tunnels::on);
      this.tunnelPath = this.m$o("Tunnel line", true)
         .m$5("A thin line along the floor of the tunnel, through the rock")
         .m$r(this.tunnels::on);
      this.m$2n("Beams");
      this.beams = this.m$o("Beams", true).m$5("A beam through the rock at each cave and tunnel");
      this.beamRange = this.number("Beam range", 256.0, 32.0, 512.0, 16.0, "m")
         .m$5("Beams fade out towards this distance")
         .m$r(this.beams::on);
      this.closest = this.color("Closest color", -40008)
         .m$5("Beam and rating of the closest big cave; follows your theme until you change it");
      this.cave = this.color("Cave color", -790792).m$5("Beam and rating of the other caves");
      this.tunnel = this.color("Tunnel color", -20406).m$5("Beam, line and label of drill tunnels");
      this.m$2n("Labels");
      this.labels = this.m$o("Labels", true).m$5("A tag with rating and distance; look at it to see the size");
      this.labelRange = this.number("Label range", 128.0, 16.0, 256.0, 8.0, "m")
         .m$5("Labels fade out towards this distance")
         .m$r(this.labels::on);
      this.scale = this.number("Scale", 1.0, 0.5, 2.0, 0.1, "x").m$5("Label size").m$r(this.labels::on);
      this.opacity = this.number("Opacity", 100.0, 10.0, 100.0, 5.0, "%")
         .m$5("Label transparency")
         .m$r(this.labels::on);
      t = this;
      ShaderHelper2.m$1((var1x, var2, var3, var4) -> this.k(var2, var3));
      ShaderHelper2.m$1((var1x, var2, var3, var4) -> this.k(var1x, var2, var3));
      ShaderHelper2.m$0(this::X);
      HudElementRegistry.attachElementAfter(
         VanillaHudElements.MISC_OVERLAYS, SixtysevenHelper.id("cave_analyzer"), (var1x, var2) -> this.k(var1x)
      );
   }

   public static CaveAnalyzerModule m$25() {
      return t;
   }

   public CaveHelper10 m$6n() {
      return this.A;
   }

   public CaveHelper3 m$6s() {
      return this.h;
   }

   public CaveWallMeshFailed m$73() {
      return this.w;
   }

   public int m$16() {
      return this.closest.m$e() ? UiHelper2.accent() : this.closest.color();
   }

   public int m$y() {
      return this.cave.color();
   }

   public int m$6r() {
      return this.tunnel.color();
   }

   public int m$6t() {
      return this.U;
   }

   public long m$x() {
      return this.o;
   }

   public long m$5p() {
      return this.m;
   }

   public int m$5q() {
      return this.W;
   }

   @Override
   protected void m$41() {
      this.X();
   }

   private void X() {
      SceneDepth.m$1();
      if (this.Y != null) {
         this.Y.cancel(true);
         this.Y = null;
      }

      if (this.Z != null) {
         this.Z.shutdownNow();
         this.Z = null;
      }

      this.C = null;
      this.A.clear();
      this.h.clear();
      this.w.clear();
      this.v = null;
      this.F = false;
      this.R = false;
      this.I = 0;
      this.W = 0;
      this.U = 0;
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      ClientPlayerEntity var3 = var2.player;
      ClientWorld var4 = var2.world;
      if (var3 != null && var4 != null) {
         if (var4 != this.v) {
            this.X();
            this.v = var4;
         }

         this.k();
         if (!this.tunnels.on()) {
            this.h.clear();
         }

         if (this.walls.on()) {
            this.w
               .m$1(
                  var4,
                  var3.getChunkPos().x,
                  var3.getChunkPos().z,
                  this.wallsDownTo.m$d(),
                  this.wallsFrom.m$d(),
                  this.wallRange.m$d(),
                  this.wallFluids.on(),
                  this.wallTop.color(),
                  this.wallBottom.color(),
                  this.wallSource.is("Seed"),
                  this.wallSeed.get()
               );
         } else {
            this.w.clear();
         }

         this.R = var3.getY() < this.belowY.m$p();
         if (this.R) {
            this.I++;
            if (this.Y == null && this.I >= 15) {
               double var5 = var3.getX() - this.z;
               double var7 = var3.getY() - this.p;
               double var9 = var3.getZ() - this.E;
               if (!this.F || var5 * var5 + var7 * var7 + var9 * var9 >= 36.0 || this.I >= 60) {
                  this.k(var4, var3);
               }
            }

            double var11 = Math.max(this.beamRange.m$p(), this.labelRange.m$p()) + 64.0;
            this.A
               .m$5(
                  var3.getX(),
                  var3.getEyeY(),
                  var3.getZ(),
                  this.smallest.m$d(),
                  this.closestFrom.m$d(),
                  this.most.m$d(),
                  var11
               );
            this.h.m$3(var3.getX(), var3.getEyeY(), var3.getZ(), 10, var11);
         }
      } else {
         if (this.v != null) {
            this.X();
         }
      }
   }

   private void k(ClientWorld var1, ClientPlayerEntity var2) {
      this.F = true;
      this.I = 0;
      this.z = var2.getX();
      this.p = var2.getY();
      this.E = var2.getZ();
      long var3 = System.nanoTime();
      CaveHelper6 var5 = CaveHelper6.m$0(
         var1,
         var2.getBlockX(),
         var2.getBlockY(),
         var2.getBlockZ(),
         this.radius.m$d(),
         48,
         40,
         this.A.m$2(),
         this.tunnels.on() ? this.shortest.m$d() : 0
      );
      this.o = System.nanoTime() - var3;
      if (this.Z == null) {
         this.Z = Executors.newSingleThreadExecutor(var0 -> {
            Thread var1x = new Thread(var0, "67client cave scan");
            var1x.setDaemon(true);
            return var1x;
         });
         this.C = new CaveHelper11();
      }

      CaveHelper11 var6 = this.C;
      this.Y = this.Z.submit(() -> var6.m$1(var5));
   }

   private void k() {
      if (this.Y != null && this.Y.isDone()) {
         Future var1 = this.Y;
         this.Y = null;

         try {
            CaveHelper11.CavesData var2 = (CaveHelper11.CavesData)var1.get();
            this.A.m$1(var2);
            ClientPlayerEntity var3 = MinecraftClient.getInstance().player;
            if (this.tunnels.on() && var3 != null) {
               this.h.m$1(var2, var3.getX(), var3.getZ());
               this.k(this.h.m$4());
            }

            this.m = var2.nanos();
            this.W++;
         } catch (InterruptedException var4) {
            Thread.currentThread().interrupt();
         } catch (CancellationException var5) {
         } catch (ExecutionException var6) {
            SixtysevenHelper.LOG.error("Cave Analyzer scan failed", var6.getCause());
         }
      }
   }

   private void k(List<CaveHelper8> var1) {
      if (!var1.isEmpty() && this.tunnelChat.on()) {
         int var3 = 0;

         for (CaveHelper8 var5 : var1) {
            if (var3 == 3) {
               int var6 = var1.size() - var3;
               ClickToCopy var10000 = ClickToCopy.m$6(this.name);
               String var7 = var6 == 1 ? " more drill tunnel" : " more drill tunnels";
               var10000.m$8("And " + var6 + var7 + " around you.").send();
               break;
            }

            ClickToCopy.m$6(this.name)
               .text("Drill tunnel ")
               .name(Math.round(var5.m$e()) + (var5.m$7() ? "+" : "") + " long")
               .text(", heading " + var5.m$d() + ", at ")
               .m$4(var5.m$k(), var5.m$b(), var5.m$l())
               .send();
            var3++;
            if (false) {
               break;
            }
         }

         this.U = this.U + var1.size();
      }
   }

   private void k(MatrixStack var1, Vec3d var2) {
      var var3 = this.w.m$0();
      if (this.isEnabled() && this.walls.on() && !var3.isEmpty()) {
         float var4 = MinecraftClient.getInstance().options.hudHidden ? 0.0F : this.wallAlpha.m$7() / 100.0F;
         SceneDepth.render(var1, var2, var3, var4, this.wallRange.m$7() * 16.0F, this.wallBehindRock.on());
      } else {
         if (SceneDepth.m$2() > 0) {
            SceneDepth.m$1();
         }
      }
   }

   private void k(Immediate var1, MatrixStack var2, Vec3d var3) {
      if (this.isEnabled()) {
         long var4 = System.nanoTime();
         float var6 = Math.min(0.1F, (float)(var4 - this.e) / 1.0E9F);
         this.e = var4;
         this.A.m$0(var6, this.R);
         this.h.m$0(var6, this.R && this.tunnels.on());
         if (this.beams.on() && !MinecraftClient.getInstance().options.hudHidden) {
            LumaHelper.render(var1, var2, var3, this);
         }
      }
   }

   private void k(DrawContext var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (this.isEnabled()
         && this.labels.on()
         && !var3.options.hudHidden
         && var3.world != null
         && var3.player != null
         && ShaderHelper.valid()) {
         long var4 = System.nanoTime();
         float var6 = Math.min(0.1F, (float)(var4 - this.G) / 1.0E9F);
         this.G = var4;
         var var7 = this.k_list();
         if (!var7.isEmpty()) {
            float var8 = Fps.uiScale();
            J.m$2(var1, var8 / var3.getWindow().getScaleFactor());
            J.m$n(this.opacity.m$7() / 100.0F);
            float var9 = var3.getFramebuffer().textureWidth / var8 / 2.0F;
            float var10 = var3.getFramebuffer().textureHeight / var8 / 2.0F;
            this.k(J, var7, var9, var10, var6);
            int var11 = var7.size() - 1;

            while (var11 >= 0) {
               this.k(J, (CaveAnalyzerModule.NestedLB)var7.get(var11));
               var11--;
               if (false) {
                  break;
               }
            }

            J.m$k();
            J.m$8();
         }
      }
   }

   private List<CaveAnalyzerModule.NestedLB> k_list() {
      ArrayList<CaveAnalyzerModule.NestedLB> var2 = new ArrayList<>();
      Vec3d var3 = ShaderHelper.m$0();
      float var4 = this.labelRange.m$7();

      for (CaveHelper var6 : this.A.m$4()) {
         double var7 = k(var6, var3);
         float var9 = this.k(var6, var7, var4);
         float[] var10 = var9 > 0.0F ? ShaderHelper.m$3(var6.x, var6.y, var6.z) : null;
         if (var10 != null) {
            var2.add(new CaveAnalyzerModule.NestedLB(var6, var10[0], var10[1], var9, var6 == this.A.m$3(), var7));
         }
      }

      for (CaveHelper8 var12 : this.h.m$2()) {
         double var13 = k(var12, var3);
         float var14 = this.k(var12, var13, var4);
         float[] var15 = var14 > 0.0F ? ShaderHelper.m$3(var12.x, var12.y, var12.z) : null;
         if (var15 != null) {
            var2.add(new CaveAnalyzerModule.NestedLB(var12, var15[0], var15[1], var14, var13));
         }
      }

      var2.sort(Comparator.comparingDouble(var0 -> var0.distanceTo));
      return var2;
   }

   private static double k(CaveHelper2 var0, Vec3d var1) {
      double var2 = var0.x - var1.x;
      double var4 = var0.y - var1.y;
      double var6 = var0.z - var1.z;
      return Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
   }

   private float k(CaveHelper2 var1, double var2, float var4) {
      CaveAnalyzerContract var5 = this.D.get();
      float var6 = var5 == null ? 0.0F : var1.fade * var5.opacityAt(var2, var4);
      if (var6 < 0.01F) {
         var1.focus = 0.0F;
         return 0.0F;
      } else {
         return var6;
      }
   }

   private void k(RenderHelper2 var1, List<CaveAnalyzerModule.NestedLB> var2, float var3, float var4, float var5) {
      float var7 = this.scale.m$7();
      float var8 = 1.0F - (float)Math.exp(-var5 * 12.0F);
      boolean var6 = false;
      CaveAnalyzerModule.NestedLB var9 = null;
      float var10 = Float.MAX_VALUE;
      Iterator var11 = var2.iterator();

      int var10000;
      while (true) {
         if (var11.hasNext()) {
            CaveAnalyzerModule.NestedLB var12 = (CaveAnalyzerModule.NestedLB)var11.next();
            this.k(var1, var12, var7);
            float var13 = Math.abs(var12.sx - var3);
            float var14 = Math.max(0.0F, var13 - var12.w / 2.0F)
               + Math.max(0.0F, Math.abs(var12.sy - var12.h / 2.0F - var4) - 34.0F * var7);
            float var29;
            var10000 = (var29 = var14 - 14.0F * var7) == 0.0F ? 0 : (var29 < 0.0F ? -1 : 1);
            if (var6) {
               break;
            }

            if (var10000 < 0 && var13 < var10) {
               var10 = var13;
               var9 = var12;
            }

            if (!var6) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      int var24 = var10000;

      while (var24 < var2.size()) {
         CaveAnalyzerModule.NestedLB var25 = (CaveAnalyzerModule.NestedLB)var2.get(var24);
         var25.marker.focus = var25.marker.focus + ((var25 == var9 ? 1 : 0) - var25.marker.focus) * var8;
         this.k(var1, var25, var7);
         float var26 = var25.sy - var25.h;
         float var27 = var25.sx - var25.w / 2.0F;
         float var15 = var25.sx + var25.w / 2.0F;
         float var16 = 0.0F;
         int var17 = 0;
         CaveAnalyzerModule.NestedLB var28 = var25;

         label78: {
            label77:
            while (true) {
               if (var17 <= var24) {
                  boolean var18 = true;
                  if (var6) {
                     break label78;
                  }

                  int var19 = 0;

                  while (var19 < var24) {
                     CaveAnalyzerModule.NestedLB var20 = (CaveAnalyzerModule.NestedLB)var2.get(var19);
                     var28 = var20;
                     if (var6) {
                        break label77;
                     }

                     float var21 = var20.sx - var20.w / 2.0F;
                     float var22 = var20.sx + var20.w / 2.0F;
                     float var23 = var20.top + var20.h;
                     if (var15 > var21
                        && var27 < var22
                        && var26 - var16 + var25.h + 2.0F * var7 > var20.top
                        && var26 - var16 < var23 + 2.0F * var7) {
                        var16 = var26 + var25.h + 2.0F * var7 - var20.top;
                        var18 = false;
                     }

                     var19++;
                     if (var6) {
                        break;
                     }
                  }

                  if (!var18 || var6) {
                     var17++;
                     if (!var6) {
                        continue;
                     }
                  }
               }

               var25.marker.lift = var25.marker.lift + (var16 - var25.marker.lift) * var8;
               var28 = var25;
               break;
            }

            var28.top = var26 - var16;
            var24++;
         }

         if (var6) {
            break;
         }
      }
   }

   private void k(RenderHelper2 var1, CaveAnalyzerModule.NestedLB var2, float var3) {
      float var4 = 12.5F * var3;
      float var5 = 10.0F * var3;
      float var6 = 7.0F * var3;
      float var7 = 4.0F * var3;
      float var8 = 5.0F * var3;
      float var9 = 3.0F * var3;
      float var10 = var2.marker.focus;
      float var11 = var1.width(InterRegular.SEMIBOLD, var2.title, var4)
         + var8
         + var1.width(InterRegular.SEMIBOLD, var2.value, var4, true)
         + var8 * 2.0F
         + var1.width(InterRegular.MEDIUM, var2.distance, var5, true);
      float var12 = var1.width(InterRegular.MEDIUM, var2.detail, var5, true);
      var2.w = var6 * 2.0F + MathHelper.lerp(var10, var11, Math.max(var11, var12));
      var2.h = var4 + var7 * 2.0F + (var2.cave != null ? var9 + var7 : 0.0F) + var10 * (var5 + var7);
   }

   private void k(RenderHelper2 var1, CaveAnalyzerModule.NestedLB var2) {
      float var4 = this.scale.m$7();
      float var5 = 12.5F * var4;
      float var6 = 10.0F * var4;
      float var7 = 7.0F * var4;
      float var8 = 4.0F * var4;
      float var9 = 5.0F * var4;
      float var10 = 3.0F * var4;
      CaveHelper2 var11 = var2.marker;
      CaveHelper var12 = var2.cave;
      float var13 = var2.sx - var2.w / 2.0F;
      float var14 = var2.sy - var2.h - var11.lift;
      var1.m$n(var2.alpha);
      HudHelper3.m$3(var1, var13, var14, var2.w, var2.h, Math.min(6.0F * var4, var2.h / 2.0F));
      float var15 = var14 + var8 + var5 / 2.0F;
      float var16 = var13 + var7;
      if (var12 == null) {
         var16 += var1.m$15(InterRegular.SEMIBOLD, var2.title, var16, var15, var5, this.m$6r());
      } else if (var12 == this.A.m$3()) {
         var16 += HudHelper3.m$6(var1, InterRegular.SEMIBOLD, var2.title, var16, var15, var5);
      } else {
         var16 += var1.m$15(InterRegular.SEMIBOLD, var2.title, var16, var15, var5, -6515539);
      }

      var1.m$15(InterRegular.SEMIBOLD, var2.value, var16 + var9, var15, var5, -790792, true);
      var1.m$17(InterRegular.MEDIUM, var2.distance, var13 + var2.w - var7, var15, var6, -6515539, true);
      float var17 = var14 + var5 + var8 * 2.0F + var6 / 2.0F;
      if (var12 != null) {
         this.k(var1, var13 + var7, var14 + var5 + var8 * 2.0F, var2.w - var7 * 2.0F, var10, var4, var12);
         var17 += var10 + var8 * 1.25F;
      }

      if (var11.focus > 0.5F) {
         var1.m$n((var11.focus - 0.5F) * 2.0F);
         var1.m$15(InterRegular.MEDIUM, var2.detail, var13 + var7, var17, var6, -6515539, true);
         var1.m$k();
      }

      var1.m$k();
   }

   private void k(RenderHelper2 var1, float var2, float var3, float var4, float var5, float var6, CaveHelper var7) {
      float var9 = 2.0F * var6;
      float var10 = (var4 - var9 * 6.0F) / 7.0F;
      int var11 = var7.m$f();
      int var12 = RenderHelper.m$6(this.m$y(), this.m$16(), var7.highlight);
      int var13 = 0;

      while (var13 < 7) {
         int var14 = var13 < var11
            ? var12
            : (var13 == var11 && var7.m$7() ? RenderHelper.m$e(var12, 0.28F) : 1493172224);
         var1.m$p(var2 + var13 * (var10 + var9), var3, var10, var5, var5 / 2.0F, var14);
         var13++;
         if (false) {
            break;
         }
      }
   }

   private static final class NestedLB {
      final CaveHelper2 marker;
      final CaveHelper cave;
      final float sx;
      final float sy;
      final float alpha;
      final double distanceTo;
      final String title;
      final String value;
      final String distance;
      final String detail;
      float w;
      float h;
      float top;

      NestedLB(CaveHelper var1, float var2, float var3, float var4, boolean var5, double var6) {
         this.marker = var1;
         this.cave = var1;
         this.sx = var2;
         this.sy = var3;
         this.alpha = var4;
         this.distanceTo = var6;
         this.title = var5 ? "Closest" : "Cave";
         int var8 = var1.m$f();
         this.value = var8 + (var1.m$7() && var8 < 7 ? "+" : "") + "/7";
         this.distance = Math.round(var6) + "m";
         this.detail = String.format(Locale.ROOT, "%d × %d × %d", var1.m$h(), var1.m$j(), var1.m$i())
            + "   Y "
            + var1.m$b();
      }

      NestedLB(CaveHelper8 var1, float var2, float var3, float var4, double var5) {
         this.marker = var1;
         this.cave = null;
         this.sx = var2;
         this.sy = var3;
         this.alpha = var4;
         this.distanceTo = var5;
         this.title = "Drill tunnel";
         this.value = Math.round(var1.m$e()) + (var1.m$7() ? "+" : "") + " long";
         this.distance = Math.round(var5) + "m";

         String var7 = switch (var1.m$a()) {
            case DEAD -> "   dead end";
            case OPEN -> "   opens up";
            case EDGE -> "";
         };
         int var9 = var1.m$b();
         String var10 = var1.m$d();
         this.detail = "Heading " + var10 + "   Y " + var9 + var7;
      }
   }
}
