package com.sixtyseven.emotes;

import com.sixtyseven.emotes.choreography.ChoreographyHelper13;
import com.sixtyseven.render.RenderHelper2;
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
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

public final class EmotesHelper3 {
   private static final float X = 2.0F;
   private final boolean b;
   private final List<EmotesHelper.EmoteData> k = new ArrayList<>();

   private EmotesHelper3(boolean var1) {
      this.b = var1;
   }

   public static EmotesHelper3 wheel() {
      return new EmotesHelper3(false);
   }

   public static EmotesHelper3 m$2() {
      return new EmotesHelper3(true);
   }

   public static void m$1() {
      SpecialGuiElementRegistry.register(
         var0 -> new EmotesHelper6<>(EmotesHelper.NestedLB.class, var0.vertexConsumers())
      );
      SpecialGuiElementRegistry.register(
         var0 -> new EmotesHelper6<>(EmotesHelper.NestedLA.class, var0.vertexConsumers())
      );
      Util.getMainWorkerExecutor().execute(ChoreographyHelper13::m$1);
   }

   public void add(
      RenderHelper2 var1,
      EmoteType var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9
   ) {
      this.m$0(
         var1, var2, EmotesHelper2.m$3(var2, var3), EmotesHelper2.m$1(var2, var3), var4, var5, var6, var7, var8, var9
      );
   }

   public void m$0(
      RenderHelper2 var1,
      EmoteType var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10
   ) {
      float var11 = var1.m$0();
      if (!(var11 <= 0.01F)) {
         float var12 = var1.m$c(1.0F, 0.0F) - var1.m$c(0.0F, 0.0F);
         int var13 = Math.round(Math.max(0.0F, Math.min(1.0F, var10)) * 255.0F);
         int var14 = Math.round(var11 * 255.0F) << 24 | var13 << 16 | var13 << 8 | var13;
         this.k
            .add(
               new EmotesHelper.EmoteData(
                  var2, var3, var4, var1.m$c(var5, var6), var1.m$d(var5, var6), var7 / 2.0F * var12, var8, var9, var14
               )
            );
      }
   }

   public void m$3(RenderHelper2 var1, float var2, float var3, float var4, float var5) {
      if (!this.k.isEmpty()) {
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
            Identifier var14 = var13.body().texturePath();
            boolean var15 = var13.model() == PlayerSkinType.SLIM;
            ScreenRect var16 = var11.scissorStack.peekLast();
            List var17 = List.copyOf(this.k);
            this.k.clear();
            var11.state
               .addSpecialElement(
                  (SpecialGuiElementRenderState)(this.b
                     ? new EmotesHelper.NestedLA(var14, var15, var17, var9, var10, var9 + var7, var10 + var8, var16)
                     : new EmotesHelper.NestedLB(var14, var15, var17, var9, var10, var9 + var7, var10 + var8, var16))
               );
         } else {
            this.k.clear();
         }
      }
   }
}
