package com.sixtyseven.mixin;

import com.sixtyseven.roles.RolesHelper2;
import com.sixtyseven.social.Singleplayer;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAttachmentType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderManager.class)
public abstract class EntityRenderManagerMixin {
   @Inject(method = "getAndUpdateRenderState", at = @At("RETURN"))
   private void h0(Entity var1, float var2, CallbackInfoReturnable<EntityRenderState> var3) {
      EntityRenderState var4 = (EntityRenderState)var3.getReturnValue();
      if (var4.displayName == null && RolesHelper2.m$2(var1)) {
         EntityRendererMixin2 var5 = (EntityRendererMixin2)((EntityRenderManager)(Object)this).<Entity>getRenderer(var1);
         var4.displayName = var5.sixtyseven$getNameTag(var1);
         var4.nameLabelPos = var1.getAttachments()
            .getPointNullable(EntityAttachmentType.NAME_TAG, 0, var1.getLerpedYaw(var2));
      }

      if (var4.displayName != null && var1 instanceof PlayerEntity var7) {
         Text var6 = RolesHelper2.name(var7, var4.displayName);
         var4.displayName = Singleplayer.highlight(var7.getGameProfile(), var6);
      }
   }
}
