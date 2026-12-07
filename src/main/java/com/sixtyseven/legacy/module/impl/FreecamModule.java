package com.sixtyseven.legacy.module.impl;

import com.sixtyseven.legacy.mixin.InputMixin;
import com.sixtyseven.legacy.module.Keybind;
import com.sixtyseven.legacy.module.LegacyCategory;
import com.sixtyseven.legacy.setting.SettingHelper3;
import com.sixtyseven.legacy.setting.SettingHelper8;
import com.sixtyseven.module.impl.FreelookModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.text.Text;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public class FreecamModule extends Keybind {
   private static FreecamModule I;
   public final SettingHelper3 speed = this.m$5(
      new SettingHelper3("Speed", "Camera fly speed", 1.0, 0.1, 50.0, 0.1, "x")
   );
   public final SettingHelper3 verticalMultiplier = this.m$5(
      new SettingHelper3("Vertical speed", "Up/down speed multiplier", 1.0, 0.2, 5.0, 0.05, "x")
   );
   public final SettingHelper8 scrollAdjustsSpeed = this.m$5(
      new SettingHelper8(
         "Scroll to adjust speed", "Use the mouse wheel to change fly speed while Freecam is active", true
      )
   );
   public final SettingHelper8 smoothing = this.m$5(new SettingHelper8("Smoothing", "Ease camera movement", true));
   public final SettingHelper8 showPlayerModel = this.m$5(
      new SettingHelper8("Show own body", "Render your body while detached", true)
   );
   public final SettingHelper8 showHands = this.m$5(
      new SettingHelper8("Show hands", "Keep first-person hands visible", true)
   );
   public final SettingHelper3 lookSensitivity = this.m$5(
      new SettingHelper3("Look Sensitivity", "Camera look sensitivity", 0.5, 0.1, 2.0, 0.05)
   );
   public final SettingHelper3 freecamChunkDistance = this.m$5(
      new SettingHelper3("Chunk distance", "Chunks to load around the camera", 12.0, 2.0, 32.0, 1.0)
   );
   private double L;
   private double u;
   private double e;
   private double P;
   private double z;
   private double f;
   private float x;
   private float w;
   private float o;
   private float t;
   private double Z;
   private double E;
   private double U;
   private float i;
   private float Q;
   private boolean C;
   private boolean y;
   private Perspective G;
   private boolean Y;
   private ChunkPos J;
   private int p = Integer.MIN_VALUE;
   private boolean W;
   private boolean m = false;
   private ClientPlayerEntity S;
   private boolean D;
   private boolean v;
   private boolean V;
   private boolean N;
   private boolean R;
   private boolean s;
   private boolean A;

   protected float m$3v(boolean var1) {
      return var1 ? 0.5F : 1.0F;
   }

   public FreecamModule() {
      super(
         "Freecam", "Detached camera. Hold a movement key while enabling to keep the body moving.", LegacyCategory.MISC
      );
      I = this;
   }

   public static FreecamModule m$25() {
      return I;
   }

   @Override
   protected void m$42() {
      this.W = true;
      this.m = false;
   }

   @Override
   protected void m$41() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      this.k();
      this.W = false;
      this.m = false;
      if (this.Y) {
         var1.options.setPerspective(this.G);
         this.Y = false;
      }

      if (this.S != null) {
         this.X(var1);
         this.k(var1);
      }

      if (var1.player != null && var1.player == this.S) {
         var1.player.getAbilities().flying = this.C;
      }

      this.S = null;
   }

   public void m$6o(MinecraftClient var1) {
      if (this.isEnabled() && this.W) {
         if (var1.player != null && var1.world != null) {
            this.S = var1.player;
            this.Z = var1.player.getX();
            this.E = var1.player.getY();
            this.U = var1.player.getZ();
            this.i = var1.player.getYaw();
            this.Q = var1.player.getPitch();
            this.L = this.P = this.Z;
            this.u = this.z = this.E + var1.player.getStandingEyeHeight();
            this.e = this.f = this.U;
            this.x = this.o = this.i;
            this.w = this.t = this.Q;
            this.C = var1.player.getAbilities().flying;
            this.Y = false;
            if (this.showPlayerModel.get()) {
               FreelookModule var2 = FreelookModule.m$25();
               Perspective var3 = var2 != null ? var2.m$6d() : null;
               if (var3 != null) {
                  var1.options.setPerspective(var3);
               }

               this.G = var1.options.getPerspective();
               if (this.G.isFirstPerson()) {
                  var1.options.setPerspective(Perspective.THIRD_PERSON_BACK);
                  this.Y = true;
               }
            }

            this.W = false;
            this.m = true;
            this.k(var1.options);
            this.J = null;
            this.p = Integer.MIN_VALUE;
            this.l(var1);
            this.b(var1);
            m$58(var1);
         }
      }
   }

   private void k(GameOptions var1) {
      this.D = var1.forwardKey.isPressed();
      this.v = var1.backKey.isPressed();
      this.V = var1.leftKey.isPressed();
      this.N = var1.rightKey.isPressed();
      this.R = var1.jumpKey.isPressed();
      this.s = var1.sneakKey.isPressed();
      this.A = var1.sprintKey.isPressed();
   }

   private void k() {
      this.D = false;
      this.v = false;
      this.V = false;
      this.N = false;
      this.R = false;
      this.s = false;
      this.A = false;
   }

   @Override
   public void m$4f() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.isEnabled()) {
         this.m$6o(var1);
         if (this.m && var1.player != null) {
            this.P = this.L;
            this.z = this.u;
            this.f = this.e;
            this.o = this.x;
            this.t = this.w;
            float var2 = this.speed.m$f();
            float var3 = this.verticalMultiplier.m$f();
            float var4 = this.m$3v(this.smoothing.get());
            GameOptions var5 = var1.options;
            double var6 = 0.0;
            double var8 = 0.0;
            double var10 = 0.0;
            if (var5.forwardKey.isPressed()) {
               var6++;
            }

            if (var5.backKey.isPressed()) {
               var6--;
            }

            if (var5.leftKey.isPressed()) {
               var8++;
            }

            if (var5.rightKey.isPressed()) {
               var8--;
            }

            if (var5.jumpKey.isPressed()) {
               var10++;
            }

            if (var5.sneakKey.isPressed()) {
               var10--;
            }

            ClientPlayerEntity var12 = var1.player;
            if (var12.getAbilities().creativeMode) {
               var12.getAbilities().flying = false;
            }

            double var13 = Math.toRadians(this.x);
            double var15 = -Math.sin(var13) * var6 * var2 + Math.cos(var13) * var8 * var2;
            double var17 = Math.cos(var13) * var6 * var2 + Math.sin(var13) * var8 * var2;
            double var19 = var10 * var2 * var3;
            this.L += var15 * var4;
            this.u += var19 * var4;
            this.e += var17 * var4;
            this.b(var1);
         }
      }
   }

   public static void m$58(MinecraftClient var0) {
      FreecamModule var1 = I;
      if (var1 != null && var1.m$32() && var0.player != null) {
         ClientPlayerEntity var2 = var0.player;
         boolean var3 = var1.D;
         boolean var4 = var1.v;
         boolean var5 = var1.V;
         boolean var6 = var1.N;
         boolean var7 = var1.R;
         boolean var8 = var1.s;
         boolean var9 = var1.A;
         var2.input.playerInput = new PlayerInput(var3, var4, var5, var6, var7, var8, var9);
         float var10 = (var5 ? 1.0F : 0.0F) - (var6 ? 1.0F : 0.0F);
         float var11 = (var3 ? 1.0F : 0.0F) - (var4 ? 1.0F : 0.0F);
         Vec2f var12 = new Vec2f(var10, var11).normalize();
         ((InputMixin)var2.input).sixsevenclient$setMoveVector(var12);
         var2.setSneaking(var8);
      }
   }

   private void b(MinecraftClient var1) {
      if (this.m && var1.world != null && var1.player != null) {
         ClientChunkManager var2 = var1.world.getChunkManager();
         ChunkPos var3 = new ChunkPos((int)Math.floor(this.L) >> 4, (int)Math.floor(this.e) >> 4);
         ChunkPos var4 = var1.player.getChunkPos();
         ChunkPos var5 = var3;
         int var6 = Math.max(Math.abs(var3.x - var4.x), Math.abs(var3.z - var4.z));
         if (var6 + 4 > 32) {
            int var7 = (var3.x + var4.x) / 2;
            int var8 = (var3.z + var4.z) / 2;
            var5 = new ChunkPos(var7, var8);
         }

         int var10 = Math.max(
            Math.max(Math.abs(var5.x - var3.x), Math.abs(var5.z - var3.z)),
            Math.max(Math.abs(var5.x - var4.x), Math.abs(var5.z - var4.z))
         );
         int var11 = Math.min(32, Math.max(2, Math.round(this.freecamChunkDistance.m$f())));
         int var9 = Math.min(32, Math.max(var11, var10 + 4));
         if (var9 != this.p) {
            var2.updateLoadDistance(var9);
            this.p = var9;
         }

         if (this.J == null || var5.x != this.J.x || var5.z != this.J.z) {
            var2.setChunkMapCenter(var5.x, var5.z);
            this.J = var5;
            if (var1.worldRenderer != null) {
               var1.worldRenderer.scheduleTerrainUpdate();
            }
         }
      }
   }

   private void k(MinecraftClient var1) {
      this.J = null;
      this.p = Integer.MIN_VALUE;
      if (var1.world != null) {
         ClientChunkManager var2 = var1.world.getChunkManager();
         if (var1.player != null) {
            ChunkPos var3 = var1.player.getChunkPos();
            var2.setChunkMapCenter(var3.x, var3.z);
         }

         var2.updateLoadDistance(var1.options.getClampedViewDistance());
         if (var1.worldRenderer != null) {
            var1.worldRenderer.scheduleTerrainUpdate();
         }
      }
   }

   private void l(MinecraftClient var1) {
      this.y = var1.chunkCullingEnabled;
      var1.chunkCullingEnabled = false;
   }

   private void X(MinecraftClient var1) {
      var1.chunkCullingEnabled = this.y;
      if (var1.interactionManager != null) {
         var1.interactionManager.cancelBlockBreaking();
      }
   }

   public boolean m$32() {
      return this.isEnabled() && this.m;
   }

   public boolean m$4b(double var1) {
      if (this.m$32() && this.scrollAdjustsSpeed.get() && var1 != 0.0) {
         double var3 = this.speed.get();
         double var5 = var3 * Math.pow(1.15, var1);
         if (Math.abs(var5 - var3) < 0.1) {
            var5 = var3 + Math.signum(var1) * 0.1;
         }

         this.speed.set(var5);
         MinecraftClient var7 = MinecraftClient.getInstance();
         if (var7.player != null) {
            var7.player.sendMessage(Text.literal("Freecam speed " + this.speed.m$c()), true);
         }

         return true;
      } else {
         return false;
      }
   }

   public boolean m$38() {
      return this.showPlayerModel.get();
   }

   public boolean m$37() {
      return this.showHands.get();
   }

   public boolean m$5a() {
      return !this.m$32() || this.m$37();
   }

   public double m$2c(float var1) {
      return MathHelper.lerp((double)var1, this.P, this.L);
   }

   public double m$2d(float var1) {
      return MathHelper.lerp((double)var1, this.z, this.u);
   }

   public double m$2f(float var1) {
      return MathHelper.lerp((double)var1, this.f, this.e);
   }

   public float m$2e(float var1) {
      return MathHelper.lerp(var1, this.o, this.x);
   }

   public float m$2a(float var1) {
      return MathHelper.lerp(var1, this.t, this.w);
   }

   public Vec3d m$2b(float var1) {
      return new Vec3d(this.m$2c(var1), this.m$2d(var1), this.m$2f(var1));
   }

   public void m$5x(float var1, float var2) {
      this.x = var1;
      this.w = MathHelper.clamp(var2, -90.0F, 90.0F);
   }

   public float m$28() {
      return this.x;
   }

   public float m$27() {
      return this.w;
   }

   public float m$2i() {
      return this.lookSensitivity.m$f();
   }
}
