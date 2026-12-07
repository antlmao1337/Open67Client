package com.sixtyseven.skins;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.skins.model.ModelHelper16;
import com.sixtyseven.skins.model.ModelHelper4;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;

public final class SkinsHelper6 {
   private static final Map<String, SkinsHelper6.NestedLA> k = new HashMap<>();

   private SkinsHelper6() {
   }

   public static Identifier m$1(ModelHelper16 var0, float var1) {
      SkinsHelper6.NestedLA var3 = k.get(var0.id);
      long var4 = var0.m$3(var1);
      if (var3 != null && var3.atlas != var0.m$2()) {
         m$0(var0);
         var3 = null;
      }

      if (var3 == null) {
         if (var4 != 0L) {
            var0.m$e(var0.m$2(), var1);
         }

         ModelHelper4 var6 = var0.m$2();
         NativeImage var7 = new NativeImage(var6.w, var6.h, false);
         k(var6, var7);
         Identifier var8 = SixtysevenHelper.id("skins3d/" + var0.id);
         NativeImageBackedTexture var9 = new NativeImageBackedTexture(() -> "67client skin " + var0.id, var7);
         MinecraftClient.getInstance().getTextureManager().registerTexture(var8, var9);
         var3 = new SkinsHelper6.NestedLA(var8, var9, var6, var4);
         k.put(var0.id, var3);
         if (true) {
            return var3.id;
         }
      }

      if (var4 != var3.frame) {
         var0.m$e(var0.m$2(), var1);
         k(var0.m$2(), var3.texture.getImage());
         var3.texture.upload();
         var3.frame = var4;
      }

      return var3.id;
   }

   public static void m$0(ModelHelper16 var0) {
      SkinsHelper6.NestedLA var1 = k.remove(var0.id);
      if (var1 != null) {
         MinecraftClient.getInstance().getTextureManager().destroyTexture(var1.id);
      }
   }

   private static void k(ModelHelper4 var0, NativeImage var1) {
      for (int var3 = 0; var3 < var0.h; var3++) {
         int var4 = 0;

         while (var4 < var0.w) {
            var1.setColorArgb(var4, var3, var0.m$6(var4, var3));
            var4++;
            if (false) {
               break;
            }
         }
      }
   }

   private static final class NestedLA {
      final Identifier id;
      final NativeImageBackedTexture texture;
      final ModelHelper4 atlas;
      long frame;

      NestedLA(Identifier var1, NativeImageBackedTexture var2, ModelHelper4 var3, long var4) {
         this.id = var1;
         this.texture = var2;
         this.atlas = var3;
         this.frame = var4;
      }
   }
}
