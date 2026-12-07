package com.sixtyseven.fakeloot;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.tooltip.TooltipSubmenuHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class FakelootHelper2 extends HandledScreen<FakelootHelper5> {
   private static final Identifier k = Identifier.ofVanilla("textures/gui/container/dispenser.png");
   private final boolean X;

   public FakelootHelper2(Manual var1, Manual.NestedLA var2) {
      super(
         new FakelootHelper5(var1, var2),
         MinecraftClient.getInstance().player.getInventory(),
         (Text)(var2 == null ? Text.translatable("container.crafting") : var2.title)
      );
      this.X = var2 != null;
      if (!this.X) {
         this.titleX = 97;
      }
   }

   @Override
   protected void init() {
      super.init();
      if (this.X) {
         this.titleX = (this.backgroundWidth - this.textRenderer.getWidth(this.title)) / 2;
      }
   }

   @Override
   protected void addTooltipSubmenuHandler(TooltipSubmenuHandler handler) {
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      super.render(context, mouseX, mouseY, deltaTicks);
      this.drawMouseoverTooltip(context, mouseX, mouseY);
   }

   @Override
   protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) {
      if (this.X) {
         context.drawTexture(
            RenderPipelines.GUI_TEXTURED,
            k,
            this.x,
            this.y,
            0.0F,
            0.0F,
            this.backgroundWidth,
            this.backgroundHeight,
            256,
            256
         );
      } else {
         context.drawTexture(
            RenderPipelines.GUI_TEXTURED,
            BACKGROUND_TEXTURE,
            this.x,
            this.y,
            0.0F,
            0.0F,
            this.backgroundWidth,
            this.backgroundHeight,
            256,
            256
         );
         InventoryScreen.drawEntity(
            context, this.x + 26, this.y + 8, this.x + 75, this.y + 78, 30, 0.0625F, mouseX, mouseY, this.client.player
         );
      }
   }

   @Override
   protected void drawForeground(DrawContext context, int mouseX, int mouseY) {
      if (this.X) {
         super.drawForeground(context, mouseX, mouseY);
      } else {
         context.drawText(this.textRenderer, this.title, this.titleX, this.titleY, -12566464, false);
      }
   }

   @Override
   protected void onMouseClick(Slot slot, int slotId, int button, SlotActionType actionType) {
      this.handler.onSlotClick(slot == null ? slotId : slot.id, button, actionType, this.client.player);
   }

   @Override
   protected void handledScreenTick() {
      if (!this.handler.canUse(this.client.player)) {
         this.close();
      }
   }

   @Override
   public void close() {
      this.client.setScreen(null);
   }
}
