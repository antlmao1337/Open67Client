package com.sixtyseven.emotes.choreography;

import com.sixtyseven.mixin.ModelPartMixin;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPart.Cuboid;
import net.minecraft.client.model.ModelPart.Quad;
import net.minecraft.client.model.ModelPart.Vertex;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;

public final class ChoreographyHelper3 {
   public static final String UPPER = "sixseven_emote_upper";
   public static final String LOWER = "sixseven_emote_lower";
   private static final Map<BipedEntityModel<?>, ChoreographyHelper3> k = new WeakHashMap<>();
   private final ChoreographyHelper3.NestedLA X;
   private final ChoreographyHelper3.NestedLA l;
   private final ChoreographyHelper3.NestedLA B;
   private final ChoreographyHelper3.NestedLA a;

   private ChoreographyHelper3(BipedEntityModel<?> var1) {
      this.X = new ChoreographyHelper3.NestedLA(var1.rightArm, 4.0F);
      this.l = new ChoreographyHelper3.NestedLA(var1.leftArm, 4.0F);
      this.B = new ChoreographyHelper3.NestedLA(var1.rightLeg, 6.0F);
      this.a = new ChoreographyHelper3.NestedLA(var1.leftLeg, 6.0F);
   }

   public static void m$0(BipedEntityModel<?> var0, float var1, float var2, float var3, float var4) {
      m$0(var0, var1, var2, var3, var4, 0.0F, 0.0F);
   }

   public static void m$0(
      BipedEntityModel<?> var0, float var1, float var2, float var3, float var4, float var5, float var6
   ) {
      ChoreographyHelper3 var7 = k.computeIfAbsent(var0, ChoreographyHelper3::new);
      var7.X.m$0(var1, var5);
      var7.l.m$0(var2, var6);
      var7.B.m$0(var3, 0.0F);
      var7.a.m$0(var4, 0.0F);
   }

   public static void m$3(BipedEntityModel<?> var0, boolean var1) {
      if (var0 instanceof PlayerEntityModel) {
         ChoreographyHelper3 var2 = k.get(var0);
         if (var2 != null) {
            var2.X.m$3(var1);
         }
      }
   }

   public static void m$2(BipedEntityModel<?> var0) {
      ChoreographyHelper3 var1 = k.get(var0);
      if (var1 != null) {
         var1.X.m$2();
         var1.l.m$2();
         var1.B.m$2();
         var1.a.m$2();
      }
   }

   public static void m$1(BipedEntityModel<?> var0, float[] var1) {
      ChoreographyHelper3 var2 = k.get(var0);
      if (var2 != null) {
         var2.X.m$1(var1, 0);
         var2.l.m$1(var1, 3);
         var2.B.m$1(var1, 6);
         var2.a.m$1(var1, 9);
      }
   }

   public static void m$4(BipedEntityModel<?> var0, Arm var1, MatrixStack var2) {
      ChoreographyHelper3 var3 = k.get(var0);
      if (var3 != null) {
         ChoreographyHelper3.NestedLA var4 = var1 == Arm.RIGHT ? var3.X : var3.l;
         if (var4.O) {
            var2.translate(0.0F, var4.k / 16.0F, 0.0F);
            var2.multiply(RotationAxis.POSITIVE_Z.rotation(var4.b));
            var2.multiply(RotationAxis.POSITIVE_X.rotation(var4.r));
            var2.translate(0.0F, -var4.k / 16.0F, 0.0F);
         }
      }
   }

   private static Cuboid k(Cuboid var0) {
      for (int var2 = 0; var2 < var0.sides.length; var2++) {
         Quad var3 = var0.sides[var2];
         Vertex[] var4 = new Vertex[var3.vertices().length];
         int var5 = 0;

         while (var5 < var4.length) {
            Vertex var6 = var3.vertices()[var5];
            var4[var5] = new Vertex(
               var6.x(),
               var6.y(),
               var6.z(),
               (44.0F + (var6.u() * 64.0F - 44.0F) * 0.35F) / 64.0F,
               (28.0F + (var6.v() * 64.0F - 28.0F) * 0.55F) / 64.0F
            );
            var5++;
            if (false) {
               break;
            }
         }

         var0.sides[var2] = new Quad(var4, var3.direction());
      }

      return var0;
   }

   private static Cuboid k(Cuboid var0, float var1, boolean var2) {
      float var4 = Float.POSITIVE_INFINITY;
      float var5 = Float.NEGATIVE_INFINITY;
      Quad[] var6 = var0.sides;
      int var7 = var6.length;
      int var8 = 0;

      label93:
      while (true) {
         if (var8 < var7) {
            Quad var9 = var6[var8];
            Vertex[] var10 = var9.vertices();
            int var11 = var10.length;
            if (true) {
               int var12 = 0;

               while (true) {
                  if (var12 < var11) {
                     Vertex var13 = var10[var12];
                     var4 = Math.min(var4, var13.y());
                     var5 = Math.max(var5, var13.y());
                     var12++;
                     if (true) {
                        continue;
                     }
                  }

                  var8++;
                  continue label93;
               }
            }
         } else if (var2) {
            if (var5 <= var1) {
               return null;
            }
            break;
         }

         if (var4 >= var1) {
            return null;
         }
         break;
      }

      float var23 = var2 ? Math.max(var4, var1) : var4;
      float var24 = var2 ? var5 : Math.min(var5, var1);
      float var25 = var2 ? var1 : 0.0F;
      ChoreographyHelper15 var26 = new ChoreographyHelper15(
         0,
         0,
         var0.minX,
         var23 - var25,
         var0.minZ,
         var0.maxX - var0.minX,
         var24 - var23,
         var0.maxZ - var0.minZ,
         0.0F,
         0.0F,
         0.0F,
         false,
         64.0F,
         64.0F,
         EnumSet.allOf(Direction.class)
      );
      int var27 = 0;

      label76:
      while (var27 < var0.sides.length) {
         Quad var28 = var0.sides[var27];
         Vertex[] var29 = new Vertex[var28.vertices().length];
         int var30 = 0;

         while (var30 < var29.length) {
            Vertex var14 = var28.vertices()[var30];
            float var15 = Math.clamp(var14.y(), var23, var24);
            float var16 = var14.u();
            if (false) {
               continue label76;
            }

            float var17 = var14.v();
            if (Math.abs(var15 - var14.y()) > 1.0E-4F && Math.abs(var28.direction().y()) < 0.5F) {
               for (Vertex var21 : var28.vertices()) {
                  if (Math.abs(var21.x() - var14.x()) < 1.0E-4F
                     && Math.abs(var21.z() - var14.z()) < 1.0E-4F
                     && Math.abs(var21.y() - var14.y()) > 1.0E-4F) {
                     float var22 = (var15 - var14.y()) / (var21.y() - var14.y());
                     var16 += (var21.u() - var14.u()) * var22;
                     var17 += (var21.v() - var14.v()) * var22;
                     break;
                  }
               }
            }

            var29[var30] = new Vertex(var14.x(), var15 - var25, var14.z(), var16, var17);
            var30++;
            if (false) {
               break;
            }
         }

         var26.sides[var27] = new Quad(var29, var28.direction());
         var27++;
      }

      return var26;
   }

   private static final class NestedLA {
      private final ModelPart q;
      private final ModelPart a;
      private final ModelPart h;
      private final List<ChoreographyHelper3.NestedLA> B = new ArrayList<>();
      private final float k;
      private boolean O;
      private boolean X;
      private float r;
      private float b;
      private ModelPart l;

      NestedLA(ModelPart var1, float var2) {
         this.q = var1;
         this.k = var2;
         ModelPartMixin var4 = (ModelPartMixin)(Object)var1;
         var var5 = new LinkedHashMap<>(var4.sixtyseven$emoteChildren());

         for (Entry var7 : var5.entrySet()) {
            if (((String)var7.getKey()).endsWith("_sleeve") || ((String)var7.getKey()).endsWith("_pants")) {
               this.B
                  .add(
                     new ChoreographyHelper3.NestedLA(
                        (ModelPart)var7.getValue(), var2 - ((ModelPart)var7.getValue()).originY
                     )
                  );
            }
         }

         ArrayList var12 = new ArrayList();
         ArrayList var13 = new ArrayList();

         for (Cuboid var9 : var4.sixtyseven$emoteCubes()) {
            if (var9.sides.length != 6) {
               var12.add(var9);
            } else {
               Cuboid var10 = ChoreographyHelper3.k(var9, var2, false);
               Cuboid var11 = ChoreographyHelper3.k(var9, var2, true);
               if (var10 != null) {
                  var12.add(var10);
               }

               if (var11 != null) {
                  var13.add(var11);
               }
            }
         }

         this.a = new ModelPart(var12, Map.of());
         this.h = new ModelPart(var13, Map.of());
         this.h.originY = var2;
         this.a.visible = this.h.visible = false;
         var5.put("sixseven_emote_upper", this.a);
         var5.put("sixseven_emote_lower", this.h);
         var4.sixtyseven$emoteChildren(var5);
      }

      void m$0(float var1, float var2) {
         if (!this.O) {
            this.X = this.q.hidden;
         }

         this.O = true;
         this.r = var1;
         this.b = var2;
         this.q.hidden = true;
         this.a.visible = this.h.visible = !this.X;
         this.h.originY = this.k;
         this.h.pitch = var1;
         this.h.roll = var2;
         this.B.forEach(var2x -> var2x.m$0(var1, var2));
      }

      void m$1(float[] var1, int var2) {
         if (this.O) {
            var1[var2] = this.r;
            var1[var2 + 1] = 0.0F;
            var1[var2 + 2] = this.b;
         }
      }

      void m$2() {
         if (this.O) {
            this.q.hidden = this.X;
         }

         this.O = false;
         this.r = this.b = 0.0F;
         this.a.visible = this.h.visible = false;
         this.h.pitch = this.h.roll = 0.0F;
         if (this.l != null) {
            this.l.visible = false;
         }

         this.B.forEach(ChoreographyHelper3.NestedLA::m$2);
      }

      void m$3(boolean var1) {
         if (this.l == null) {
            var var2 = ((ModelPartMixin)(Object)this.q).sixtyseven$emoteCubes();
            if (var2.isEmpty()) {
               return;
            }

            float var3 = ((Cuboid)var2.getFirst()).maxX - 1.0F;
            this.l = new ModelPart(
               List.of(
                  ChoreographyHelper3.k(
                     new ChoreographyHelper15(
                        44,
                        28,
                        -0.5F,
                        0.0F,
                        -0.7F,
                        1.0F,
                        4.0F,
                        1.4F,
                        0.0F,
                        0.0F,
                        0.0F,
                        false,
                        64.0F,
                        64.0F,
                        EnumSet.allOf(Direction.class)
                     )
                  ),
                  ChoreographyHelper3.k(
                     new ChoreographyHelper15(
                        44,
                        28,
                        -2.5F,
                        0.0F,
                        -0.7F,
                        3.0F,
                        1.0F,
                        1.4F,
                        0.0F,
                        0.0F,
                        0.0F,
                        false,
                        64.0F,
                        64.0F,
                        EnumSet.allOf(Direction.class)
                     )
                  )
               ),
               Map.of()
            );
            this.l.setOrigin(var3, 6.1F, 0.0F);
            this.l.pitch = 0.786F;
            this.l.roll = -0.76F;
            ModelPartMixin var4 = (ModelPartMixin)(Object)this.h;
            var var5 = new LinkedHashMap<>(var4.sixtyseven$emoteChildren());
            var5.put("sixseven_l_gesture", this.l);
            var4.sixtyseven$emoteChildren(var5);
         }

         this.l.visible = var1;
      }
   }
}
