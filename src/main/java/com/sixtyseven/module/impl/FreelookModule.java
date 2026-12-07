package com.sixtyseven.module.impl;

import com.sixtyseven.animation.AnimationHelper3;
import com.sixtyseven.loader.contracts.FreelookContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import java.lang.StackWalker.Option;
import java.lang.StackWalker.StackFrame;
import java.util.Locale;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

public abstract class FreelookModule extends Keybind {
   private static final float w = 0.22F;
   private static final StackWalker o = StackWalker.getInstance(Option.RETAIN_CLASS_REFERENCE);
   private static FreelookModule f;
   public final SettingHelper8 mode;
   public final SettingHelper7 hold;
   public final SettingHelper7 togglePerspective;
   public final SettingHelper7 smoothReturn;
   public final SettingHelper4 cameraDistance;
   public final SettingHelper7 scrollDistance;
   public final SettingHelper7 throughWalls;
   public final SettingHelper4 sensitivity;
   public final SettingHelper7 invertPitch;
   public final SettingHelper7 arrows;
   public final SettingHelper4 arrowSpeed;
   private boolean F;
   private boolean y;
   private float m;
   private float t;
   private float A;
   private float I = 4.0F;
   private float K = 4.0F;
   private Perspective s;
   private Object L;
   private long x;
   private long u;
   private long V;
   private Perspective Z;
   private long n;
   private Perspective D;
   private Perspective E;
   private long h;

   protected abstract FreelookContract m$1s();

   protected FreelookModule() {
      super("Freelook", ModuleCategory.MOVEMENT, "Look around without turning your player.", true, m$3d(342));
      this.mode = this.m$3p("Mode", "Camera", "Camera", "Player")
         .m$5("Camera: the mouse orbits the camera. Player: the mouse turns your body under a fixed camera");
      this.hold = this.m$o("Hold", true).m$5("Only while the key is held; off makes the key a toggle");
      this.togglePerspective = this.m$o("Toggle perspective", true).m$5("Switch to third person while freelooking");
      this.smoothReturn = this.m$o("Smooth return", true)
         .m$5("Ease the camera back when you let go, if you were already in third person");
      this.cameraDistance = this.number("Camera distance", 4.0, 1.0, 20.0, 0.5, "b")
         .m$5("Third-person freelook distance");
      this.scrollDistance = this.m$o("Scroll to adjust distance", true)
         .m$5("Use the mouse wheel to move the camera closer or farther away");
      this.throughWalls = this.m$o("Through walls", false)
         .m$5("Let the freelook camera pass through walls; scroll to move closer or farther away");
      this.sensitivity = this.number("Sensitivity", 100.0, 25.0, 200.0, 5.0, "%")
         .m$5("How fast the camera turns in Camera mode")
         .m$r(() -> this.mode.is("Camera"));
      this.invertPitch = this.m$o("Invert pitch", false)
         .m$5("Move the mouse up to look down in Camera mode")
         .m$r(() -> this.mode.is("Camera"));
      this.arrows = this.m$o("Arrows control opposite", true).m$5("The arrow keys turn whatever the mouse does not");
      this.arrowSpeed = this.number("Arrow speed", 4.0, 0.0, 10.0, 0.5, "")
         .m$5("Rotation speed with the arrow keys")
         .m$r(this.arrows::on);
      f = this;
      ClientTickEvents.START_CLIENT_TICK.register(this::b);
   }

   private void b(MinecraftClient var1) {
      this.u++;
      boolean var2 = false;
      if (this.Z != null) {
         if (this.k_bool(var1)) {
            this.n = this.u + 1L;
            if (!var2) {
               return;
            }
         }

         if (this.u > this.n) {
            this.Z = null;
         }
      }
   }

   public static FreelookModule m$25() {
      return f;
   }

   @Override
   public boolean m$2w() {
      return this.hold.on();
   }

   public void m$21() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      long var3 = System.nanoTime();
      float var5 = this.x == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.x) / 1.0E9F);
      this.x = var3;
      if ((this.F || this.y) && var2.player != this.L) {
         this.F = false;
         this.y = false;
         this.k(var2);
      }

      boolean var6 = this.isEnabled()
         && var2.player != null
         && (!this.hold.on() || var2.currentScreen == null && this.k_bool(var2));
      if (var6 && !this.F) {
         this.l(var2);
      } else {
         label54:
         if (!var6 && this.F) {
            this.F = false;
            if (this.smoothReturn.on() && !AnimationHelper3.m$2() && var2.player != null && this.s == null) {
               this.y = true;
               this.m = 0.0F;
               if (true) {
                  break label54;
               }
            }

            this.k(var2);
         }
      }

      if (this.y) {
         this.m = Math.min(1.0F, this.m + var5 / 0.22F);
         if (this.m >= 1.0F || var2.player == null) {
            this.y = false;
            this.k(var2);
         }
      }

      if (this.F) {
         this.I = AnimationHelper3.m$0(this.I, this.cameraDistance.m$7(), 18.0F, var5);
      }

      this.V++;
   }

   private void l(MinecraftClient var1) {
      label34: {
         this.F = true;
         this.L = var1.player;
         if (this.y) {
            float var3 = var1.player.getYaw();
            float var4 = var1.player.getPitch();
            this.t = this.m$v(var3);
            this.A = this.m$u(var4);
            this.I = this.K;
            this.y = false;
            if (true) {
               break label34;
            }
         }

         this.t = var1.player.getYaw();
         this.A = var1.player.getPitch();
         this.I = this.cameraDistance.m$7();
      }

      if (this.s == null && this.togglePerspective.on()) {
         Perspective var5 = var1.options.getPerspective();
         if (var5 == this.E && this.D != Perspective.THIRD_PERSON_BACK && this.h == this.V) {
            this.s = this.D;
         } else if (var5 != Perspective.THIRD_PERSON_BACK) {
            this.s = var5;
         }

         if (this.s != null && var5 != Perspective.THIRD_PERSON_BACK) {
            var1.options.setPerspective(Perspective.THIRD_PERSON_BACK);
         }
      }

      this.E = null;
      this.Z = null;
   }

   private void k(MinecraftClient var1) {
      if (this.s != null) {
         if (var1.options.getPerspective() == Perspective.THIRD_PERSON_BACK) {
            var1.options.setPerspective(this.s);
         }

         this.s = null;
         this.X(var1);
      }
   }

   private void X(MinecraftClient var1) {
      this.Z = var1.options.getPerspective();
      this.n = this.u + 1L;
   }

   public Perspective m$4v(Perspective var1, Perspective var2) {
      if (var2 != var1 && var2 != null && (this.isEnabled() || this.Z != null)) {
         if (!k()) {
            this.Z = null;
            return var2;
         } else if (this.Z != null && this.u <= this.n) {
            return var1;
         } else if (this.F && this.s != null) {
            return var1;
         } else {
            this.D = var1;
            this.E = var2;
            this.h = this.V;
            return var2;
         }
      } else {
         return var2;
      }
   }

   private static boolean k() {
      return o.walk(
         var0 -> var0.map(StackFrame::getDeclaringClass)
            .filter(var0x -> var0x != FreelookModule.class && var0x != GameOptions.class)
            .findFirst()
            .map(
               var0x -> {
                  String var1 = var0x.getName();
                  return !var1.startsWith("net.minecraft.")
                     && !var1.startsWith("com.mojang.")
                     && !var1.startsWith("com.sixtyseven.");
               }
            )
            .orElse(false)
      );
   }

   public Perspective m$6d() {
      Perspective var1 = this.s;
      this.s = null;
      return var1;
   }

   private boolean k_bool(MinecraftClient var1) {
      Key var2 = this.keybind.get();
      if (var2 == InputUtil.UNKNOWN_KEY) {
         return false;
      } else {
         return var2.getCategory() == Type.MOUSE
            ? GLFW.glfwGetMouseButton(var1.getWindow().getHandle(), var2.getCode()) == 1
            : var2.getCategory() == Type.KEYSYM && InputUtil.isKeyPressed(var1.getWindow(), var2.getCode());
      }
   }

   @Override
   protected void m$41() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.F || this.y) {
         this.F = false;
         this.y = false;
         this.k(var1);
      }
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.F && var2.player != null) {
         label56:
         if (this.arrows.on()) {
            long var3 = var2.getWindow().getHandle();
            boolean var5 = GLFW.glfwGetKey(var3, 263) == 1;
            boolean var6 = GLFW.glfwGetKey(var3, 262) == 1;
            boolean var7 = GLFW.glfwGetKey(var3, 265) == 1;
            boolean var8 = GLFW.glfwGetKey(var3, 264) == 1;
            float var9 = this.arrowSpeed.m$7();
            float var10 = (var6 ? var9 : 0.0F) - (var5 ? var9 : 0.0F);
            float var11 = (var8 ? var9 : 0.0F) - (var7 ? var9 : 0.0F);
            if (this.mode.is("Player")) {
               this.t += var10;
               this.A += var11;
               if (true) {
                  break label56;
               }
            }

            var2.player.setYaw(var2.player.getYaw() + var10);
            var2.player.setPitch(var2.player.getPitch() + var11);
         }

         var2.player.setPitch(MathHelper.clamp(var2.player.getPitch(), -90.0F, 90.0F));
         this.A = MathHelper.clamp(this.A, -90.0F, 90.0F);
      }
   }

   public boolean m$4n() {
      return this.F || this.y;
   }

   public boolean active() {
      return this.F;
   }

   public boolean m$t() {
      return this.F && this.mode.is("Camera");
   }

   public float m$v(float var1) {
      return this.y ? MathHelper.lerpAngleDegrees(k(this.m), this.t, var1) : this.t;
   }

   public float m$u(float var1) {
      return this.y ? MathHelper.lerp(k(this.m), this.A, var1) : this.A;
   }

   public float m$r(float var1) {
      return var1 * this.I / 4.0F;
   }

   public static boolean m$6v(Camera var0) {
      FreelookModule var1 = m$25();
      return var0.isThirdPerson() && var1 != null && var1.m$15();
   }

   public boolean m$15() {
      return this.m$4n() && this.throughWalls.on();
   }

   public float m$5i(float var1, float var2) {
      return this.y ? MathHelper.lerp(k(this.m), var1, var2) : var1;
   }

   public void m$s(float var1, float var2) {
      this.K = var2 > 0.0F ? var1 * 4.0F / var2 : this.I;
   }

   public void look(double var1, double var3) {
      FreelookContract var5 = this.m$1s();
      if (var5 != null) {
         this.t = var5.yaw(this.t, var1, this.sensitivity.m$7());
         this.A = var5.pitch(this.A, var3, this.sensitivity.m$7(), this.invertPitch.on());
      }
   }

   public boolean m$4d(double var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (this.F
         && this.scrollDistance.on()
         && !var3.options.getPerspective().isFirstPerson()
         && var1 != 0.0
         && Double.isFinite(var1)) {
         this.cameraDistance.set(this.cameraDistance.m$p() - var1 * 0.5);
         if (var3.player != null) {
            var3.player
               .sendMessage(
                  Text.literal(String.format(Locale.ROOT, "Freelook distance %.1f blocks", this.cameraDistance.m$p())),
                  true
               );
         }

         return true;
      } else {
         return false;
      }
   }

   private static float k(float var0) {
      return 1.0F - (1.0F - var0) * (1.0F - var0) * (1.0F - var0);
   }

   @Override
   public String m$31() {
      return this.mode.get();
   }
}
