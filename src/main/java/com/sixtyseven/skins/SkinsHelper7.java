package com.sixtyseven.skins;

import com.sixtyseven.skins.model.ModelHelper16;
import java.util.List;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.special.SpecialGuiElementRenderState;
import net.minecraft.entity.player.SkinTextures;
import org.jspecify.annotations.Nullable;

abstract class SkinsHelper7 implements SpecialGuiElementRenderState {
   final SkinTextures skin;
   final boolean slim;
   final List<SkinsHelper7.CharacterData> figures;
   private final int k;
   private final int l;
   private final int X;
   private final int a;
   private final @Nullable ScreenRect B;
   private final @Nullable ScreenRect b;

   SkinsHelper7(
      SkinTextures var1,
      boolean var2,
      List<SkinsHelper7.CharacterData> var3,
      int var4,
      int var5,
      int var6,
      int var7,
      @Nullable ScreenRect var8
   ) {
      this.skin = var1;
      this.slim = var2;
      this.figures = var3;
      this.k = var4;
      this.l = var5;
      this.X = var6;
      this.a = var7;
      this.B = var8;
      this.b = SpecialGuiElementRenderState.createBounds(var4, var5, var6, var7, var8);
   }

   @Override
   public int x1() {
      return this.k;
   }

   @Override
   public int y1() {
      return this.l;
   }

   @Override
   public int x2() {
      return this.X;
   }

   @Override
   public int y2() {
      return this.a;
   }

   @Override
   public float scale() {
      return 1.0F;
   }

   @Override
   public @Nullable ScreenRect scissorArea() {
      return this.B;
   }

   @Override
   public @Nullable ScreenRect bounds() {
      return this.b;
   }

   record CharacterData(
      @Nullable ModelHelper16 character,
      float x,
      float y,
      float block,
      float yaw,
      float tilt,
      SkinsHelper5.EnumLA act,
      float time,
      float actTime,
      float shade
   ) {
   }

   static final class NestedLA extends SkinsHelper7 {
      NestedLA(
         SkinTextures var1,
         boolean var2,
         List<SkinsHelper7.CharacterData> var3,
         int var4,
         int var5,
         int var6,
         int var7,
         @Nullable ScreenRect var8
      ) {
         super(var1, var2, var3, var4, var5, var6, var7, var8);
      }
   }

   static final class NestedLB extends SkinsHelper7 {
      NestedLB(
         SkinTextures var1,
         boolean var2,
         List<SkinsHelper7.CharacterData> var3,
         int var4,
         int var5,
         int var6,
         int var7,
         @Nullable ScreenRect var8
      ) {
         super(var1, var2, var3, var4, var5, var6, var7, var8);
      }
   }
}
