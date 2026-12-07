package com.sixtyseven.emotes.choreography;

import java.util.Set;
import net.minecraft.client.model.ModelPart.Cuboid;
import net.minecraft.client.model.ModelPart.Quad;
import net.minecraft.client.model.ModelPart.Vertex;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.Direction;
import org.joml.Vector3f;

final class ChoreographyHelper15 extends Cuboid {
   ChoreographyHelper15(
      int var1,
      int var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      boolean var12,
      float var13,
      float var14,
      Set<Direction> var15
   ) {
      super(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   @Override
   public void renderCuboid(Entry entry, VertexConsumer vertexConsumer, int light, int overlay, int color) {
      Vector3f var7 = new Vector3f();

      for (Quad var11 : this.sides) {
         if (var11 != null) {
            entry.transformNormal(var11.direction(), var7);
            float var12 = var7.x;
            float var13 = var7.y;
            float var14 = var7.z;

            for (Vertex var18 : var11.vertices()) {
               entry.getPositionMatrix().transformPosition(var18.worldX(), var18.worldY(), var18.worldZ(), var7);
               vertexConsumer.vertex(
                  var7.x, var7.y, var7.z, color, var18.u(), var18.v(), overlay, light, var12, var13, var14
               );
               if (false) {
                  break;
               }
            }
         }
      }
   }
}
