package com.sixtyseven.skins.model.impl;

import com.sixtyseven.skins.model.ModelHelper10;
import com.sixtyseven.skins.model.ModelHelper12;
import com.sixtyseven.skins.model.ModelHelper13;
import com.sixtyseven.skins.model.ModelHelper17;
import com.sixtyseven.skins.model.ModelHelper2;
import com.sixtyseven.skins.model.ModelHelper6;
import com.sixtyseven.skins.model.ModelHelper7;
import com.sixtyseven.skins.model.ModelHelper9;
import com.sixtyseven.skins.model.ModelInterface;
import com.sixtyseven.skins.model.ModelRecord;

final class ChestSkinModel {
   final ModelHelper17 gait = new ModelHelper17();
   final ModelHelper2 biped = new ModelHelper2();
   int head;
   int eyeR;
   int eyeL;
   int lidR;
   int lidL;
   int browR;
   int browL;
   int hips;
   int chest;
   final ChestSkinModel.NestedLA look;
   final ModelRecord eyeRight;
   final ModelRecord eyeLeft;
   static final float CHIN = 23.3F;
   static final float CROWN = 32.3F;

   ChestSkinModel(ChestSkinModel.NestedLA var1) {
      this.look = var1;
      this.eyeRight = new ModelRecord(-var1.eyeGap, 28.2F, -2.62F);
      this.eyeLeft = this.eyeRight.mirror();
   }

   void m$2(ModelHelper7 var1) {
      ChestSkinModel.NestedLA var3 = this.look;
      this.hips = var1.m$5("hips", 0, 0.0F, 12.0F, 0.0F);
      this.chest = var1.m$5("chest", this.hips, 0.0F, 12.6F, 0.0F);
      int var4 = var1.m$5("neck", this.chest, 0.0F, 23.0F, 0.0F);
      this.head = var1.m$5("head", var4, 0.0F, 24.2F, -0.2F);
      this.eyeR = var1.m$5("eyeR", this.head, this.eyeRight);
      this.eyeL = var1.m$5("eyeL", this.head, this.eyeLeft);
      this.lidR = var1.m$5("lidR", this.head, this.eyeRight);
      this.lidL = var1.m$5("lidL", this.head, this.eyeLeft);
      this.browR = var1.m$5("browR", this.head, -1.3F, 29.4F, -3.2F);
      this.browL = var1.m$5("browL", this.head, 1.3F, 29.4F, -3.2F);
      this.gait.hips = this.hips;
      this.gait.chest = this.chest;
      this.gait.head = this.head;
      this.biped.hips = this.hips;
      this.biped.chest = this.chest;
      boolean var2 = false;
      this.biped.neck = var4;
      this.biped.head = this.head;
      int var5 = 0;

      while (var5 < 2) {
         label52: {
            float var6 = var5 == 0 ? -1.0F : 1.0F;
            int var7 = var1.m$5(var5 == 0 ? "armR" : "armL", this.chest, var3.shoulderX * var6, 22.4F, 0.0F);
            int var8 = var1.m$5(var5 == 0 ? "foreR" : "foreL", var7, (var3.shoulderX + 0.5F) * var6, 17.4F, 0.15F);
            int var9 = var1.m$5(var5 == 0 ? "handR" : "handL", var8, (var3.shoulderX + 0.85F) * var6, 12.95F, -0.1F);
            int var10 = var1.m$5(var5 == 0 ? "thighR" : "thighL", this.hips, 1.95F * var6, 12.6F, 0.0F);
            int var11 = var1.m$5(var5 == 0 ? "shinR" : "shinL", var10, 2.0F * var6, 6.7F, 0.0F);
            int var12 = var1.m$5(var5 == 0 ? "footR" : "footL", var11, 2.05F * var6, 1.3F, 0.1F);
            this.biped.arm[var5] = var7;
            this.biped.fore[var5] = var8;
            this.biped.hand[var5] = var9;
            this.biped.thigh[var5] = var10;
            this.biped.shin[var5] = var11;
            this.biped.foot[var5] = var12;
            if (var5 == 0) {
               this.gait.rightArm = var7;
               this.gait.rightForearm = var8;
               this.gait.rightHand = var9;
               this.gait.rightThigh = var10;
               this.gait.rightShin = var11;
               this.gait.rightFoot = var12;
               if (!var2) {
                  break label52;
               }
            }

            this.gait.leftArm = var7;
            this.gait.leftForearm = var8;
            this.gait.leftHand = var9;
            this.gait.leftThigh = var10;
            this.gait.leftShin = var11;
            this.gait.leftFoot = var12;
         }

         var5++;
         if (var2) {
            break;
         }
      }
   }

   void head(ModelHelper7 var1, ModelInterface var2) {
      ChestSkinModel.NestedLA var3 = this.look;
      ModelHelper6.CallbackLA var4 = ModelHelper6.CallbackLA.curve(var3.headWidth).soft(0.09F, 0.2F);
      ModelHelper6.CallbackLA var5 = ModelHelper6.CallbackLA.curve(var3.headDepth).soft(0.09F, 0.2F);
      ModelHelper6.CallbackLB var6 = (var3x, var4x, var5x) -> {
         float var6x = var3.jaw + (2.0F - var3.jaw) * Math.min(1.0F, var3x * 1.8F);
         float var7x = (float)Math.cos(var4x);
         float var8 = (float)Math.sin(var4x);
         float var9 = 2.0F / var6x;
         var5x[0] = var5.at(var3x) * Math.signum(var7x) * (float)Math.pow(Math.abs(var7x), var9);
         var5x[1] = var4.at(var3x) * Math.signum(var8) * (float)Math.pow(Math.abs(var8), var9);
      };
      var1.on(this.head)
         .m$7(6.0F)
         .m$b(
            ModelHelper6.CallbackLC.through(
               new ModelRecord(0.0F, 23.3F, -1.25F),
               new ModelRecord(0.0F, 24.6F, -0.6F),
               new ModelRecord(0.0F, 26.6F, -0.15F),
               new ModelRecord(0.0F, 29.2F, 0.05F),
               new ModelRecord(0.0F, 32.3F, 0.35F)
            ),
            var6,
            36,
            30,
            false,
            false,
            var2
         );
      if (var3.ears) {
         var1.m$8(new ModelRecord(-3.15F, 27.6F, 0.45F), 0.45F, 1.05F, 0.75F, var2)
            .m$8(new ModelRecord(3.15F, 27.6F, 0.45F), 0.45F, 1.05F, 0.75F, var2);
      }

      float var7 = var3.nose;
      if (!(var7 <= 0.0F)) {
         var1.m$i(
               new ModelRecord[]{
                  new ModelRecord(0.0F, 28.35F, -3.2F),
                  new ModelRecord(0.0F, 27.35F, -3.2F - 0.52F * var7),
                  new ModelRecord(0.0F, 26.78F, -3.2F - 0.82F * var7)
               },
               ModelHelper6.CallbackLA.curve(0.3F * var7, 0.42F * var7, 0.5F * var7),
               var2
            )
            .m$1(new ModelRecord(-0.43F * var7, 26.78F, -3.62F), 0.32F * var7, var2)
            .m$1(new ModelRecord(0.43F * var7, 26.78F, -3.62F), 0.32F * var7, var2);
      }
   }

   void eyes(ModelHelper7 var1, ModelInterface var2, ModelInterface var3) {
      ChestSkinModel.NestedLA var5 = this.look;
      var1.m$7(14.0F);
      var1.on(this.eyeR)
         .m$1(this.eyeRight, var5.eyeSize, m$3(this.eyeRight, new ModelRecord(0.12F, 0.0F, -1.0F), var5));
      var1.on(this.eyeL).m$1(this.eyeLeft, var5.eyeSize, m$3(this.eyeLeft, new ModelRecord(-0.12F, 0.0F, -1.0F), var5));
      var1.m$7(9.0F).m$a(ModelHelper9.EnumLA.DOUBLE);
      boolean var4 = false;
      int var6 = 0;

      while (true) {
         if (var6 < 2) {
            if (var4) {
               break;
            }

            ModelRecord var7 = var6 == 0 ? this.eyeRight : this.eyeLeft;
            float var8 = var5.eyeSize + 0.07F;
            var1.on(var6 == 0 ? this.lidR : this.lidL)
               .m$b(
                  ModelHelper6.CallbackLC.line(var7, var7.add(0.0F, var8, 0.0F)),
                  ModelHelper6.CallbackLB.round(var1x -> var8 * (float)Math.sqrt(Math.max(0.0F, 1.0F - var1x * var1x))),
                  22,
                  7,
                  false,
                  false,
                  var2
               );
            var6++;
            if (!var4) {
               continue;
            }
         }

         var1.m$a(ModelHelper9.EnumLA.SOLID).m$7(7.0F);
         break;
      }

      float var9 = var5.browThickness;
      int var10 = 0;

      while (true) {
         if (var10 < 2) {
            if (var4) {
               break;
            }

            float var11 = var10 == 0 ? -1.0F : 1.0F;
            var1.on(var10 == 0 ? this.browR : this.browL)
               .m$i(
                  new ModelRecord[]{
                     new ModelRecord(0.42F * var11, 29.25F, -3.28F),
                     new ModelRecord(1.3F * var11, 29.52F, -3.24F),
                     new ModelRecord(2.2F * var11, 29.36F, -2.86F)
                  },
                  ModelHelper6.CallbackLA.curve(var9 * 0.85F, var9, var9 * 0.7F),
                  var3
               );
            var10++;
            if (!var4) {
               continue;
            }
         }

         var1.m$7(5.0F);
         break;
      }
   }

   static ModelInterface m$3(ModelRecord var0, ModelRecord var1, ChestSkinModel.NestedLA var2) {
      ModelRecord var3 = var1.norm();
      ModelRecord var4 = var3.cross(ModelRecord.UP).norm();
      ModelRecord var5 = var3.cross(var4).norm();
      ModelRecord var6 = var3.add(new ModelRecord(-0.3F, 0.4F, 0.0F)).norm();
      float var7 = (float)Math.cos(Math.toRadians(13.0));
      float var8 = (float)Math.cos(Math.toRadians(33.0));
      float var9 = (float)Math.cos(Math.toRadians(29.0));
      return var9x -> {
         ModelRecord var10 = var9x.p.sub(var0).norm();
         float var11 = var10.dot(var3);
         if (var10.dot(var6) > 0.984F) {
            return ModelHelper13.m$8(16777215);
         } else if (var11 > var7) {
            return ModelHelper13.m$8(920330);
         } else if (var11 > var8) {
            float var12 = (float)Math.atan2(var10.dot(var5), var10.dot(var4));
            int var13 = ModelHelper13.m$5(
               var2.iris, var2.irisDark, ModelHelper10.m$1(var12 * 7.0F + 20.0F, var11 * 30.0F, 73) * 0.7F
            );
            return var11 < var9 ? ModelHelper13.m$5(var13, var2.irisDark, 0.6F) : var13;
         } else {
            return ModelHelper13.m$5(
               ModelHelper13.m$8(16184046),
               ModelHelper13.m$8(14208712),
               Math.max(0.0F, Math.min(1.0F, (0.3F - var11) * 0.9F))
            );
         }
      };
   }

   void m$8(ModelHelper7 var1, ModelInterface var2) {
      ChestSkinModel.NestedLA var3 = this.look;
      var1.on(this.chest)
         .m$b(
            ModelHelper6.CallbackLC.line(new ModelRecord(0.0F, 12.2F, 0.1F), new ModelRecord(0.0F, 23.5F, 0.0F)),
            ModelHelper6.CallbackLB.squircle(
               ModelHelper6.CallbackLA.curve(var3.torsoDepth).soft(0.0F, 0.12F),
               ModelHelper6.CallbackLA.curve(var3.torsoWidth).soft(0.0F, 0.12F),
               2.6F
            ),
            32,
            22,
            true,
            false,
            var2
         );
   }

   void neck(ModelHelper7 var1, ModelInterface var2, float var3) {
      var1.on(this.head)
         .m$3(this.head, this.chest, (var0, var1x) -> var0)
         .m$i(
            new ModelRecord[]{
               new ModelRecord(0.0F, 22.4F, 0.15F),
               new ModelRecord(0.0F, 23.6F, 0.05F),
               new ModelRecord(0.0F, 24.8F, -0.1F)
            },
            ModelHelper6.CallbackLA.of(var3),
            var2
         );
   }

   void m$0(ModelHelper7 var1, int var2, ModelInterface var3) {
      ChestSkinModel.NestedLA var4 = this.look;
      float var5 = var2 == 0 ? -1.0F : 1.0F;
      int var6 = var2 == 0 ? this.gait.rightArm : this.gait.leftArm;
      int var7 = var2 == 0 ? this.gait.rightForearm : this.gait.leftForearm;
      var1.m$2(var6, var7, 0.42F, 0.58F)
         .m$i(
            new ModelRecord[]{
               new ModelRecord((var4.shoulderX - 0.55F) * var5, 22.75F, 0.0F),
               new ModelRecord((var4.shoulderX + 0.5F) * var5, 17.4F, 0.15F),
               new ModelRecord((var4.shoulderX + 0.85F) * var5, 13.25F, -0.1F)
            },
            ModelHelper6.CallbackLA.curve(var4.upperArm, var4.upperArm * 0.92F, var4.forearm, var4.wrist),
            var3
         );
   }

   void m$4(ModelHelper7 var1, int var2, ModelInterface var3) {
      ChestSkinModel.NestedLA var4 = this.look;
      float var5 = var2 == 0 ? -1.0F : 1.0F;
      int var6 = var2 == 0 ? this.gait.rightHand : this.gait.leftHand;
      float var7 = (var4.shoulderX + 0.88F) * var5;
      var1.on(var6)
         .m$8(new ModelRecord(var7, 12.15F, -0.15F), 0.62F, 0.95F, 0.78F, var3)
         .m$6(
            new ModelRecord(var7 - 0.35F * var5, 12.65F, -0.75F),
            new ModelRecord(var7 - 0.4F * var5, 12.05F, -1.05F),
            0.26F,
            0.22F,
            var3
         );
   }

   void m$5(ModelHelper7 var1, int var2, ModelInterface var3) {
      ChestSkinModel.NestedLA var4 = this.look;
      float var5 = var2 == 0 ? -1.0F : 1.0F;
      int var6 = var2 == 0 ? this.gait.rightThigh : this.gait.leftThigh;
      int var7 = var2 == 0 ? this.gait.rightShin : this.gait.leftShin;
      var1.m$2(var6, var7, 0.42F, 0.58F)
         .m$i(
            new ModelRecord[]{
               new ModelRecord(1.95F * var5, 13.4F, 0.0F),
               new ModelRecord(2.0F * var5, 6.7F, 0.0F),
               new ModelRecord(2.05F * var5, 1.45F, 0.12F)
            },
            ModelHelper6.CallbackLA.curve(var4.thigh, var4.thigh * 0.9F, var4.knee, var4.ankle),
            var3
         );
   }

   void m$6(ModelHelper7 var1, int var2, ModelInterface var3) {
      float var4 = var2 == 0 ? -1.0F : 1.0F;
      int var5 = var2 == 0 ? this.gait.rightFoot : this.gait.leftFoot;
      float var6 = 2.05F * var4;
      ModelHelper6.CallbackLA var7 = ModelHelper6.CallbackLA.curve(0.95F, 1.05F, 0.9F, 0.72F, 0.6F);
      ModelHelper6.CallbackLA var8 = ModelHelper6.CallbackLA.curve(0.85F, 1.0F, 1.1F, 1.15F, 1.05F);
      ModelHelper6.CallbackLB var9 = (var2x, var3x, var4x) -> {
         float var5x = (float)Math.cos(var3x);
         float var6x = Math.min(1.0F, var2x / 0.14F);
         float var7x = Math.min(1.0F, (1.0F - var2x) / 0.2F);
         float var8x = (float)Math.sqrt(Math.max(0.0F, 1.0F - (1.0F - var6x) * (1.0F - var6x)))
            * (float)Math.sqrt(Math.max(0.0F, 1.0F - (1.0F - var7x) * (1.0F - var7x)));
         float var9x = (var5x > 0.0F ? var7.at(var2x) : 0.55F) * (0.4F + 0.6F * var8x);
         var4x[0] = var9x * var5x;
         var4x[1] = var8.at(var2x) * (0.45F + 0.55F * var8x) * (float)Math.sin(var3x);
      };
      var1.on(var5)
         .m$b(
            ModelHelper6.CallbackLC.line(
               new ModelRecord(var6, 0.55F, 1.45F), new ModelRecord(var6, 0.55F, -3.3F), ModelRecord.UP
            ),
            var9,
            22,
            16,
            true,
            true,
            var3
         );
   }

   static int m$7(ChestSkinModel.NestedLA var0, ModelHelper12 var1) {
      float var2 = Math.max(0.0F, -var1.n.z());
      int var3 = ModelHelper13.m$5(var0.skinShade, var0.skin, 0.55F + 0.45F * var2);
      if (var1.n.y() > 0.5F) {
         var3 = ModelHelper13.m$5(var3, var0.skinLight, (var1.n.y() - 0.5F) * 0.5F);
      }

      return ModelHelper13.m$9(
         var3,
         1.0F
            + (
                  ModelHelper10.m$0(
                        Math.round(var1.p.x() * 9.0F),
                        Math.round(var1.p.y() * 9.0F) * 13 + Math.round(var1.p.z() * 9.0F),
                        3
                     )
                     - 0.5F
               )
               * 0.03F
      );
   }

   static float m$1(ModelRecord var0) {
      return (float)Math.atan2(var0.x(), -var0.z());
   }

   static final class NestedLA {
      int skin;
      int skinShade;
      int skinLight;
      int iris;
      int irisDark;
      int brow;
      int lash;
      float eyeSize = 0.86F;
      float eyeGap = 1.25F;
      float browThickness = 0.27F;
      float[] headWidth = new float[]{1.5F, 2.55F, 3.0F, 3.2F, 3.3F, 3.2F, 2.75F};
      float[] headDepth = new float[]{1.6F, 2.6F, 3.05F, 3.3F, 3.45F, 3.35F, 2.9F};
      float jaw = 2.6F;
      float[] torsoWidth = new float[]{3.5F, 3.3F, 3.6F, 4.1F, 4.4F, 3.3F};
      float[] torsoDepth = new float[]{2.05F, 1.9F, 2.2F, 2.4F, 2.25F, 1.7F};
      float upperArm = 1.25F;
      float forearm = 1.0F;
      float wrist = 0.75F;
      float thigh = 1.5F;
      float knee = 1.15F;
      float ankle = 0.82F;
      float shoulderX = 4.6F;
      float nose = 1.0F;
      boolean ears = true;
   }
}
