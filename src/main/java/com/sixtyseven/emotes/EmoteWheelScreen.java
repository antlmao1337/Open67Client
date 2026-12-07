package com.sixtyseven.emotes;

import com.sixtyseven.animation.AnimationHelper;
import com.sixtyseven.animation.AnimationInterface;
import com.sixtyseven.config.Pink;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.components.ComponentsHelper4;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class EmoteWheelScreen extends Screen {
   private static final float k = 88.0F;
   private static final float r = 240.0F;
   private static final float b = 96.0F;
   private final ComponentsHelper4 X = new ComponentsHelper4();
   private final AnimationHelper B = new AnimationHelper(
         0.26F, 0.14F, AnimationInterface.OUT_BACK, AnimationInterface.IN_CUBIC
      )
      .m$4(true);
   private final EmotesHelper4 l = new EmotesHelper4(88.0F, 240.0F, 96.0F, 8.0F, -434761443, -265674954);
   private int O = -1;
   private int q = -1;
   private boolean a;

   public EmoteWheelScreen() {
      super(Text.literal("Emote wheel"));
      UiHelper.m$0(UiHelper.EnumLA.WHEEL);
   }

   @Override
   protected void init() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      GLFW.glfwSetCursorPos(
         var1.getWindow().getHandle(), var1.getWindow().getWidth() / 2.0, var1.getWindow().getHeight() / 2.0
      );
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      MinecraftClient var7 = MinecraftClient.getInstance();
      ComponentsHelper4 var8 = this.X;
      var8.layout();
      var8.m$a(var7.mouse.getScaledX(var7.getWindow()), var7.mouse.getScaledY(var7.getWindow()));
      RenderHelper2 var9 = var8.ui;
      var9.m$2(context, var8.base);
      this.B.m$7(var9.dt);
      float var10 = this.B.m$8();
      float var11 = Math.min(1.0F, this.B.m$5() * 1.6F);
      float var12 = var8.width / 2.0F;
      boolean var5 = false;
      float var13 = var8.height / 2.0F;
      if (!this.a && !keyHeld(var7)) {
         this.k(true);
      }

      float var14 = var8.mouseX - var12;
      float var15 = var8.mouseY - var13;
      float var16 = (float)Math.sqrt(var14 * var14 + var15 * var15);
      this.O = var16 > 48.4F && !this.a ? EmotesHelper4.m$1(var14, var15) : -1;
      if (this.O != this.q && this.O >= 0) {
         UiHelper.m$0(UiHelper.EnumLA.HOVER, 0.9F + this.O * 0.05F);
      }

      this.q = this.O;
      var9.m$n(var11);
      var9.m$p(0.0F, 0.0F, var8.width, var8.height, 0.0F, RenderHelper.m$e(-16251636, 0.3F));
      var9.m$y(var12 - 240.0F, var13 - 240.0F + 10.0F, 480.0F, 480.0F, 240.0F, 34.0F, -1946157056);
      var9.m$m();
      var9.m$3();
      var9.scale(0.86F + 0.14F * var10, var12, var13);
      EmoteType[] var17 = EmotesHelper5.wheel();
      this.l.render(var9, var17, var12, var13, this.O, -1);
      EmoteType var18 = this.O >= 0 ? var17[this.O] : null;
      String var19 = var18 != null ? var18.label : (this.O >= 0 ? "Empty" : "Emotes");
      String var20 = var18 != null ? var18.lengthLabel() : "Release to play";
      this.l.m$0(var9, var12, var13, 78.0F, var19, var20, InterRegular.SEMIBOLD, 15.0F);
      var9.m$9();
      var9.m$j();
      var9.m$k();
      var9.m$8();
      if (this.a && this.B.m$2()) {
         var7.setScreen(null);
      }

      if (var5) {
         int var6 = 0;
         Keybind.r = ++var6;
      }
   }

   private void k(boolean var1) {
      if (!this.a) {
         this.a = true;
         this.B.m$4(false);
         EmoteType[] var2 = EmotesHelper5.wheel();
         if (var1 && this.O >= 0 && var2[this.O] != null) {
            EmotesHelper5.m$5(var2[this.O]);
         }
      }
   }

   private static Key k() {
      try {
         return InputUtil.fromTranslationKey(Pink.m$0().emoteKey);
      } catch (IllegalArgumentException var1) {
         return InputUtil.UNKNOWN_KEY;
      }
   }

   public static boolean keyHeld(MinecraftClient var0) {
      Key var1 = k();
      return var1.getCategory() == Type.MOUSE
         ? GLFW.glfwGetMouseButton(var0.getWindow().getHandle(), var1.getCode()) == 1
         : var1.getCategory() == Type.KEYSYM && InputUtil.isKeyPressed(var0.getWindow(), var1.getCode());
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      Key var3 = k();
      if (var3.getCategory() == Type.MOUSE && var3.getCode() == click.button()) {
         return true;
      } else {
         this.k(click.button() == 0);
         return true;
      }
   }

   @Override
   public boolean keyPressed(KeyInput input) {
      if (input.key() == 256) {
         this.k(false);
         return true;
      } else {
         return true;
      }
   }

   @Override
   public boolean shouldPause() {
      return false;
   }
}
