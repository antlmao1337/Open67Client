package com.sixtyseven.emotes.choreography;

import com.sixtyseven.mixin.ModelPartMixin;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.ModelPart.Cuboid;
import net.minecraft.client.model.ModelPart.Quad;
import net.minecraft.client.model.ModelPart.Vertex;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.Direction;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class ChoreographyHelper12 {
   private final BipedEntityModel<?> k;
   private final List<ChoreographyHelper12.NestedLA> r = new ArrayList<>();
   private final Quaternionf[] b = new Quaternionf[10];
   private final Quaternionf X = new Quaternionf();
   private final Quaternionf B = new Quaternionf();
   private final Quaternionf l = new Quaternionf();
   private final Vector3f O = new Vector3f();
   private final Vector3f q = new Vector3f();
   private boolean a;

   public ChoreographyHelper12(BipedEntityModel<?> var1) {
      this.k = var1;
      int var3 = 0;

      while (var3 < this.b.length) {
         this.b[var3] = new Quaternionf();
         var3++;
         if (false) {
            break;
         }
      }

      this.k(var1.rightArm, 4.0F, 2);
      this.k(var1.leftArm, 4.0F, 4);
      this.k(var1.rightLeg, 6.0F, 6);
      this.k(var1.leftLeg, 6.0F, 8);
   }

   private void k(ModelPart var1, float var2, int var3) {
      ModelPartMixin var5 = (ModelPartMixin)(Object)var1;

      for (String var9 : new String[]{"right_sleeve", "left_sleeve", "right_pants", "left_pants"}) {
         if (var1.hasChild(var9)) {
            this.k(var1.getChild(var9), var2, var3);
         }
      }

      if (!var5.sixtyseven$emoteCubes().isEmpty()) {
         ArrayList var11 = new ArrayList();
         ArrayList var12 = new ArrayList();

         for (Cuboid var15 : var5.sixtyseven$emoteCubes()) {
            var11.add(k(var15, var2, false));
            var12.add(k(var15, var2, true));
            if (false) {
               break;
            }
         }

         ModelPart var14 = new ModelPart(var11, new HashMap<>());
         ModelPart var16 = new ModelPart(var12, new HashMap<>());
         var16.setDefaultTransform(ModelTransform.origin(0.0F, var2, 0.0F));
         var16.resetTransform();
         var14.visible = var16.visible = false;
         HashMap var10 = new HashMap<>(var5.sixtyseven$emoteChildren());
         var10.put("sixtyseven_upper", var14);
         var10.put("sixtyseven_lower", var16);
         var5.sixtyseven$emoteChildren(var10);
         this.r.add(new ChoreographyHelper12.NestedLA(var1, var14, var16, var3));
      }
   }

   public void m$2() {
      if (this.a) {
         Iterator var2 = this.r.iterator();

         while (true) {
            if (!var2.hasNext()) {
               this.a = false;
               break;
            }

            ChoreographyHelper12.NestedLA var3 = (ChoreographyHelper12.NestedLA)var2.next();
            var3.parent.hidden = var3.previousSkipDraw;
            if (false) {
               break;
            }

            var3.upper.visible = var3.lower.visible = false;
         }
      }
   }

   public void m$0(float[] var1, float[] var2, float var3, float var4) {
      int var6 = 0;

      while (var6 < this.b.length) {
         int var7 = 3 + var6 * 4;
         this.b[var6].set(var1[var7], var1[var7 + 1], var1[var7 + 2], var1[var7 + 3]);
         this.X.set(var2[var7], var2[var7 + 1], var2[var7 + 2], var2[var7 + 3]);
         this.b[var6].slerp(this.X, var3);
         var6++;
         if (false) {
            break;
         }
      }

      ModelPart var10000 = this.k.getRootPart();
      var10000.originX = var10000.originX + k(var1[0], var2[0], var3) * var4;
      var10000 = this.k.getRootPart();
      var10000.originY = var10000.originY + k(var1[1], var2[1], var3) * var4;
      var10000 = this.k.getRootPart();
      var10000.originZ = var10000.originZ + k(var1[2], var2[2], var3) * var4;
      this.k(this.k.body, this.b[0], var4);
      this.q.set(0.0F, -12.0F, 0.0F).rotate(this.b[0]);
      this.k.body.originX = this.k.body.originX + this.q.x * var4;
      this.k.body.originY = this.k.body.originY + (12.0F + this.q.y) * var4;
      this.k.body.originZ = this.k.body.originZ + this.q.z * var4;
      this.k.head.originX = this.k.head.originX + this.q.x * var4;
      this.k.head.originY = this.k.head.originY + (12.0F + this.q.y) * var4;
      this.k.head.originZ = this.k.head.originZ + this.q.z * var4;
      this.k(this.k.head, this.b[1], var4);
      this.k(this.k.rightArm, -5.0F, var4);
      this.k(this.k.leftArm, 5.0F, var4);
      this.k(this.k.rightArm, this.b[2], var4);
      this.k(this.k.leftArm, this.b[4], var4);
      this.k(this.k.rightLeg, this.b[6], var4);
      this.k(this.k.leftLeg, this.b[8], var4);

      for (ChoreographyHelper12.NestedLA var9 : this.r) {
         if (!this.a) {
            var9.previousSkipDraw = var9.parent.hidden;
         }

         var9.parent.hidden = true;
         var9.upper.visible = var9.lower.visible = true;
         var9.lower.resetTransform();
         this.l.set(this.b[var9.rotation]).conjugate().mul(this.b[var9.rotation + 1]);
         this.k(var9.lower, this.l, var4);
         if (false) {
            break;
         }
      }

      this.a = true;
   }

   private void k(ModelPart var1, float var2, float var3) {
      this.q.set(var2, -10.0F, 0.0F).rotate(this.b[0]);
      var1.originX = var1.originX + (this.q.x - var2) * var3;
      var1.originY = var1.originY + (12.0F + this.q.y - 2.0F) * var3;
      var1.originZ = var1.originZ + this.q.z * var3;
   }

   private void k(ModelPart var1, Quaternionf var2, float var3) {
      this.B.rotationZYX(var1.roll, var1.yaw, var1.pitch).slerp(var2, var3);
      this.B.getEulerAnglesZYX(this.O);
      var1.setAngles(this.O.x, this.O.y, this.O.z);
   }

   private static float k(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public void m$1(float[] var1) {
      if (this.a) {
         for (ChoreographyHelper12.NestedLA var4 : this.r) {
            int var5 = (var4.rotation - 2) / 2 * 3;
            var1[var5] = var4.lower.pitch;
            var1[var5 + 1] = var4.lower.yaw;
            var1[var5 + 2] = var4.lower.roll;
            if (false) {
               break;
            }
         }
      }
   }

   public void m$3(Arm var1, MatrixStack var2) {
      if (this.a) {
         ModelPart var3 = var1 == Arm.RIGHT ? this.k.rightArm : this.k.leftArm;

         for (ChoreographyHelper12.NestedLA var5 : this.r) {
            if (var5.parent == var3) {
               var2.translate(0.0F, var5.lower.originY / 16.0F, 0.0F);
               var2.multiply(this.B.rotationZYX(var5.lower.roll, var5.lower.yaw, var5.lower.pitch));
               var2.translate(0.0F, -var5.lower.originY / 16.0F, 0.0F);
               break;
            }
         }
      }
   }

   private static Cuboid k(Cuboid var0, float var1, boolean var2) {
      ChoreographyHelper15 var4 = new ChoreographyHelper15(
         0,
         0,
         var0.minX,
         var2 ? 0.0F : var0.minY,
         var0.minZ,
         var0.maxX - var0.minX,
         var2 ? var0.maxY - var1 : var1 - var0.minY,
         var0.maxZ - var0.minZ,
         0.0F,
         0.0F,
         0.0F,
         false,
         64.0F,
         64.0F,
         Set.of(Direction.values())
      );

      for (int var5 = 0; var5 < var0.sides.length; var5++) {
         Quad var6 = var0.sides[var5];
         if (var6 == null) {
            var4.sides[var5] = null;
         } else {
            Vertex[] var7 = var6.vertices();
            Vertex[] var8 = new Vertex[var7.length];
            int var9 = 0;

            while (var9 < var7.length) {
               Vertex var10 = var7[var9];
               float var11 = var2 ? Math.max(var10.y(), var1) : Math.min(var10.y(), var1);
               float var12 = var10.u();
               float var13 = var10.v();
               if (var11 != var10.y()) {
                  for (Vertex var17 : var7) {
                     if (Math.abs(var17.y() - var10.y()) > 1.0E-4F
                        && Math.abs(var17.x() - var10.x()) < 1.0E-4F
                        && Math.abs(var17.z() - var10.z()) < 1.0E-4F) {
                        float var18 = (var11 - var10.y()) / (var17.y() - var10.y());
                        var12 = k(var10.u(), var17.u(), var18);
                        var13 = k(var10.v(), var17.v(), var18);
                        break;
                     }
                  }
               }

               var8[var9] = new Vertex(var10.x(), var11 - (var2 ? var1 : 0.0F), var10.z(), var12, var13);
               var9++;
               if (false) {
                  break;
               }
            }

            var4.sides[var5] = new Quad(var8, var6.direction());
         }
      }

      return var4;
   }

   private static final class NestedLA {
      final ModelPart parent;
      final ModelPart upper;
      final ModelPart lower;
      final int rotation;
      boolean previousSkipDraw;

      NestedLA(ModelPart var1, ModelPart var2, ModelPart var3, int var4) {
         this.parent = var1;
         this.upper = var2;
         this.lower = var3;
         this.rotation = var4;
      }
   }
}
