package com.sixtyseven.hud;

import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public final class HudEditorScreen extends Screen {
   private final @Nullable Screen k;
   private final ComponentsHelper4 X = new ComponentsHelper4();

   public HudEditorScreen(@Nullable Screen var1) {
      super(Text.literal("HUD editor"));
      this.k = var1;
   }

   @Override
   protected void init() {
      Fps.m$3().open(true);
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      if (this.client.world == null) {
         this.renderPanoramaBackground(context, deltaTicks);
      }
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      ComponentsHelper4 var6 = this.X;
      var6.layout();
      var6.uiScale = Fps.uiScale();
      var6.base = var6.uiScale / this.client.getWindow().getScaleFactor();
      var6.width = Fps.m$f();
      var6.height = Fps.m$e();
      RenderHelper2 var7 = var6.ui;
      var7.m$2(context, var6.base);
      var7.m$p(0.0F, 0.0F, var6.width, var6.height, 0.0F, 855638016);
      float var8 = 40.0F;

      while (var8 < var6.width) {
         var7.m$p(var8, 0.0F, 1.0F, var6.height, 0.0F, 150994943);
         var8 += 40.0F;
         if (false) {
            break;
         }
      }

      var8 = 40.0F;

      while (var8 < var6.height) {
         var7.m$p(0.0F, var8, var6.width, 1.0F, 0.0F, 150994943);
         var8 += 40.0F;
         if (false) {
            break;
         }
      }

      var7.m$p(var6.width / 2.0F - 0.5F, 0.0F, 1.0F, var6.height, 0.0F, UiHelper2.accent(0.1F));
      var7.m$p(0.0F, var6.height / 2.0F - 0.5F, var6.width, 1.0F, 0.0F, UiHelper2.accent(0.1F));
      var7.m$8();
      if (this.client.world == null) {
         Fps.m$b(context);
      }

      Fps.m$3().render(context, false);
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      return Fps.m$3().m$7(click.x(), click.y(), click.button());
   }

   @Override
   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      return Fps.m$3().m$8(click.x(), click.y());
   }

   @Override
   public boolean mouseReleased(Click click) {
      return Fps.m$3().m$a(click.x(), click.y(), click.button());
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      return Fps.m$3().m$b(mouseX, mouseY, verticalAmount);
   }

   @Override
   public boolean keyPressed(KeyInput input) {
      if (Fps.m$3().m$2(input.key(), ComponentsHelper4.m$4(input.modifiers()))) {
         return true;
      } else if (input.key() != 256 && input.key() != 257) {
         return super.keyPressed(input);
      } else {
         this.close();
         return true;
      }
   }

   @Override
   public boolean charTyped(CharInput input) {
      return Fps.m$3().m$0(input.codepoint());
   }

   @Override
   public void close() {
      Fps.m$3().close();
      UiHelper.m$0(UiHelper.EnumLA.SUCCESS, 1.2F, 0.6F);
      MinecraftClient.getInstance().setScreen(this.k);
   }

   @Override
   public void removed() {
      Fps.m$3().close();
   }

   @Override
   public boolean shouldPause() {
      return false;
   }
}
