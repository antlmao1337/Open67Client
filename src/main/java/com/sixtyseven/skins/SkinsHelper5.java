package com.sixtyseven.skins;

import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.util.UtilHelper;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.SpecialGuiElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.special.SpecialGuiElementRenderState;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.entity.player.SkinTextures;
import org.jspecify.annotations.Nullable;

public final class SkinsHelper5 {
   private final boolean X;
   private final List<SkinsHelper7.CharacterData> b = new ArrayList<>();

   private SkinsHelper5(boolean var1) {
      this.X = var1;
   }

   public static SkinsHelper5 m$0() {
      return new SkinsHelper5(true);
   }

   public static SkinsHelper5 m$1() {
      return new SkinsHelper5(false);
   }

   public static void m$2() {
      SpecialGuiElementRegistry.register(var0 -> new SkinsHelper<>(SkinsHelper7.NestedLA.class, var0.vertexConsumers()));
      SpecialGuiElementRegistry.register(var0 -> new SkinsHelper<>(SkinsHelper7.NestedLB.class, var0.vertexConsumers()));
   }

   public void add(
      RenderHelper2 var1,
      @Nullable ModelHelper16 var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      SkinsHelper5.EnumLA var8,
      float var9,
      float var10,
      float var11
   ) {
      float var12 = var1.m$0();
      if (!(var12 <= 0.01F)) {
         float var13 = var1.m$c(1.0F, 0.0F) - var1.m$c(0.0F, 0.0F);
         this.b
            .add(
               new SkinsHelper7.CharacterData(
                  var2,
                  var1.m$c(var3, var4),
                  var1.m$d(var3, var4),
                  var5 / 2.0F * var13,
                  var6,
                  var7,
                  var8,
                  var9,
                  var10,
                  var11 * (0.35F + 0.65F * var12)
               )
            );
      }
   }

   public void m$3(RenderHelper2 var1, float var2, float var3, float var4, float var5) {
      if (!this.b.isEmpty()) {
         float var6 = var1.m$c(1.0F, 0.0F) - var1.m$c(0.0F, 0.0F);
         int var7 = Math.round(var4 * var1.m$v());
         int var8 = Math.round(var5 * var1.m$v());
         if (var7 >= 4 && var8 >= 4 && !(var6 <= 0.0F)) {
            int var9 = Math.round(var1.m$c(var2 + var4 / 2.0F, var3 + var5 / 2.0F) - var7 / 2.0F);
            int var10 = Math.round(var1.m$d(var2 + var4 / 2.0F, var3 + var5 / 2.0F) - var8 / 2.0F);
            DrawContext var11 = var1.m$b();
            MinecraftClient var12 = MinecraftClient.getInstance();
            SkinTextures var13 = var12.player != null
               ? var12.player.getSkin()
               : UtilHelper.skin(var12.getGameProfile());
            boolean var14 = var13.model() == PlayerSkinType.SLIM;
            ScreenRect var15 = var11.scissorStack.peekLast();
            List var16 = List.copyOf(this.b);
            this.b.clear();
            var11.state
               .addSpecialElement(
                  (SpecialGuiElementRenderState)(this.X
                     ? new SkinsHelper7.NestedLA(var13, var14, var16, var9, var10, var9 + var7, var10 + var8, var15)
                     : new SkinsHelper7.NestedLB(var13, var14, var16, var9, var10, var9 + var7, var10 + var8, var15))
               );
         } else {
            this.b.clear();
         }
      }
   }

   public static enum EnumLA {
      IDLE,
      WALK,
      RUN,
      SNEAK,
      JUMP,
      SHOW_OFF;
   }
}
