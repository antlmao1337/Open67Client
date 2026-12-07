package com.sixtyseven.module.impl;

import com.sixtyseven.loader.contracts.AutoWalkContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import org.lwjgl.glfw.GLFW;

public abstract class AutoWalkModule extends Keybind {
   public final SettingHelper8 mode = this.m$3p("Mode", "Simple", "Simple", "Smart")
      .m$5("Simple holds a direction; Smart walks where you look, sprints and hops over obstacles");
   public final SettingHelper8 direction = this.m$3p("Direction", "Forwards", "Forwards", "Backwards", "Left", "Right")
      .m$5("The direction to walk in Simple mode")
      .m$r(() -> this.mode.is("Simple"));
   public final SettingHelper7 disableOnInput = this.m$o("Disable on input", false)
      .m$5("Switch off as soon as you press a movement key yourself");
   public final SettingHelper7 disableOnY = this.m$o("Disable on Y change", false)
      .m$5("Switch off when you move up or down")
      .m$r(() -> this.mode.is("Simple"));
   public final SettingHelper7 waitForChunks = this.m$o("No unloaded chunks", true)
      .m$5("Stop at the edge of loaded terrain")
      .m$r(() -> this.mode.is("Simple"));
   private KeyBinding K;
   private boolean n;
   private boolean h;

   protected abstract AutoWalkContract m$1s();

   protected AutoWalkModule() {
      super("Auto Walk", ModuleCategory.MOVEMENT, "Automatically walks forward.");
   }

   @Override
   protected void m$41() {
      this.k();
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.world != null) {
         GameOptions var3 = var2.options;
         if (!this.mode.is("Smart")) {
            if (this.n) {
               X(var3.sprintKey);
               this.n = false;
            }

            if (this.h) {
               X(var3.jumpKey);
               this.h = false;
            }

            if (this.disableOnY.on() && var2.player.lastY != var2.player.getY()) {
               this.m$6j();
            } else if (this.waitForChunks.on() && !this.k(var2)) {
               this.k((KeyBinding)null);
            } else {
               String var6 = this.direction.get();

               this.k(switch (var6) {
                  case "Backwards" -> var3.backKey;
                  case "Left" -> var3.leftKey;
                  case "Right" -> var3.rightKey;
                  default -> var3.forwardKey;
               });
            }
         } else {
            this.k(var3.forwardKey);
            var3.sprintKey.setPressed(true);
            this.n = true;
            boolean var4 = var2.player.horizontalCollision && var2.player.isOnGround();
            if (var4) {
               var3.jumpKey.setPressed(true);
               this.h = true;
               if (true) {
                  return;
               }
            }

            if (this.h) {
               X(var3.jumpKey);
               this.h = false;
            }
         }
      } else {
         this.k();
      }
   }

   @Override
   public void m$46(Key var1) {
      GameOptions var3 = MinecraftClient.getInstance().options;
      if (this.disableOnInput.on()) {
         for (KeyBinding var7 : new KeyBinding[]{
            var3.forwardKey, var3.backKey, var3.leftKey, var3.rightKey, var3.jumpKey, var3.sneakKey
         }) {
            if (var1.getTranslationKey().equals(var7.getBoundKeyTranslationKey())) {
               this.m$6j();
               return;
            }
         }
      }
   }

   @Override
   public String m$31() {
      return this.mode.is("Smart") ? "Smart" : this.direction.get();
   }

   private void k(KeyBinding var1) {
      if (this.K != null && this.K != var1) {
         X(this.K);
      }

      this.K = var1;
      if (var1 != null) {
         var1.setPressed(true);
      }
   }

   private void k() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.options != null) {
         this.k((KeyBinding)null);
         if (this.n) {
            X(var1.options.sprintKey);
            this.n = false;
         }

         if (this.h) {
            X(var1.options.jumpKey);
            this.h = false;
         }
      }
   }

   private static void X(KeyBinding var0) {
      var0.setPressed(k_bool(var0));
   }

   private static boolean k_bool(KeyBinding var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();

      Key var2;
      try {
         var2 = InputUtil.fromTranslationKey(var0.getBoundKeyTranslationKey());
      } catch (IllegalArgumentException var4) {
         return false;
      }

      return var2.getCategory() == Type.MOUSE
         ? GLFW.glfwGetMouseButton(var1.getWindow().getHandle(), var2.getCode()) == 1
         : var2.getCategory() == Type.KEYSYM
            && var2 != InputUtil.UNKNOWN_KEY
            && InputUtil.isKeyPressed(var1.getWindow(), var2.getCode());
   }

   private boolean k(MinecraftClient var1) {
      AutoWalkContract var2 = this.m$1s();
      if (var2 == null) {
         return false;
      } else {
         AutoWalkContract.DataLA var3 = var2.ahead(
            var1.player.getX(), var1.player.getZ(), var1.player.getYaw(), this.direction.get()
         );
         return var1.world.getChunkManager().isChunkLoaded(var3.x(), var3.z());
      }
   }
}
