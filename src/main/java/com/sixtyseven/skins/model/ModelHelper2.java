package com.sixtyseven.skins.model;

public final class ModelHelper2 {
   public static final int RIGHT = 0;
   public static final int LEFT = 1;
   public int hips = -1;
   public int spine = -1;
   public int chest = -1;
   public int neck = -1;
   public int head = -1;
   public final int[] thigh = new int[]{-1, -1};
   public final int[] shin = new int[]{-1, -1};
   public final int[] foot = new int[]{-1, -1};
   public final int[] arm = new int[]{-1, -1};
   public final int[] fore = new int[]{-1, -1};
   public final int[] hand = new int[]{-1, -1};
   public final ModelHelper2.NestedLE style = new ModelHelper2.NestedLE();
   private boolean l;
   private ModelRecord u = ModelRecord.ZERO;
   private final ModelRecord[] q = new ModelRecord[2];
   private final ModelRecord[] n = new ModelRecord[2];
   private final ModelRecord[] h = new ModelRecord[2];
   private final float[] K = new float[2];
   private final float[] b = new float[2];
   private final ModelRecord[] F = new ModelRecord[2];
   private final ModelRecord[] D = new ModelRecord[2];
   private final ModelRecord[] B;
   private final ModelRecord[] O;
   private final ModelRecord[] E;
   private final ModelRecord[] x;
   private final ModelRecord[] X;
   private final ModelHelper2.NestedLC a;
   private static final float r = 0.35F;
   private static final ModelRecord k = new ModelRecord(0.0F, -1.0F, 0.0F);

   public ModelHelper2() {
      this.B = new ModelRecord[]{k, k};
      this.O = new ModelRecord[]{k, k};
      this.E = new ModelRecord[2];
      this.x = new ModelRecord[2];
      this.X = new ModelRecord[2];
      this.a = new ModelHelper2.NestedLC();
   }

   public ModelHelper2.NestedLC m$5(NoBone var1, ModelHelper8 var2, ModelHelper2.NestedLC var3) {
      this.m$d(var1);
      var3.clear();
      this.m$6(var2, var3);
      this.m$8(var2, var3);
      this.m$g(var3);
      this.m$h(var2, var3);
      this.m$7(var2, var3);
      return var3;
   }

   public ModelHelper2.NestedLC m$h(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      this.m$i(var1, var2);
      this.ride(var1, var2);
      this.swim(var1, var2);
      this.fly(var1, var2);
      this.m$f(var1, var2);
      this.m$4(var1, var2);
      return var2;
   }

   public ModelHelper2.NestedLC m$6(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      ModelHelper2.NestedLE var5 = this.style;
      float var6 = var1.phase();
      float var7 = var1.crouch;
      float var8 = var1.sprint * (1.0F - var7);
      float var9 = m$3(var1.move / m$c(0.8F, 0.24F, var7));
      float var10 = var9 * (1.0F - var1.airborne);
      float var11 = var1.time;
      float var12 = 1.0F - Math.min(1.0F, var9 * 3.0F);
      float var13 = (float)Math.sin(var11 * 1.55F);
      var2.breath = (0.5F + 0.5F * var13) * var5.breath;
      var2.chestX = var2.chestX + var13 * 0.9F * var5.breath * var12;
      float var14 = (float)Math.sin(var11 * 0.55F + 0.4F * (float)Math.sin(var11 * 0.21F))
         * var5.weightShift
         * var12
         * (1.0F - var7 * 0.5F);
      var2.hipX += var14 * 0.32F;
      var2.hipRoll += var14 * 1.6F;
      var2.chestZ -= var14 * 1.1F;
      float var15 = m$c(var5.stride, var5.runStride, var8) * var10 * m$c(1.0F, 0.75F, var7);
      float var16 = m$c(var5.lift, var5.runLift, var8) * var10 * m$c(1.0F, 1.25F, var7);
      float var17 = (float)Math.cos(var6);
      float var18 = (float)Math.sin(var6);
      float var19 = m$c(-((float)Math.cos(2.0F * var6)), 2.0F * Math.abs(var18) - 1.0F, var5.bounce);
      float var20 = (float)Math.cos(2.0F * var6);
      var2.hipY = var2.hipY
         + (m$c(var5.bob * var19, var5.runBob * var20, var8) - m$c(var5.bob, 0.0F, var8) * 0.6F) * var10;
      var2.hipX = var2.hipX + var5.sway * var18 * var10 * (1.0F - var8 * 0.6F);
      var2.hipRoll = var2.hipRoll + var5.roll * var18 * var10;
      float var21 = m$c(var5.twist, var5.runTwist, var8) * var10;
      var2.hipYaw += var21 * var17;
      var2.chestY -= var21 * 1.7F * var17;
      var2.chestX = var2.chestX - m$c(var5.lean, var5.runLean, var8) * var10;
      var2.chestZ = var2.chestZ - var5.roll * 0.6F * var18 * var10;
      int var22 = 0;

      while (var22 < 2) {
         ModelHelper2.NestedLD var23 = var2.legs[var22];
         float var24 = var6 + (var22 == 0 ? 0.0F : (float) Math.PI);
         float var25 = -((float)Math.cos(var24));
         float var26 = (float)Math.sin(var24);
         float var27 = var26 > 0.0F ? (float)Math.pow(var26, m$c(1.4F, 0.8F, var8)) : 0.0F;
         float var28 = var26 > 0.0F ? Math.max(0.0F, (float)Math.sin(var24 * 1.0F - 0.6F)) * var8 : 0.0F;
         var23.forward = var25 * var15 / 2.0F - var28 * 1.2F;
         var23.up = var27 * var16 + var28 * var16 * 0.35F;
         float var29 = var26 > 0.0F ? (float)Math.max(0.0, Math.cos(var24)) : 0.0F;
         float var30 = var26 > 0.0F ? ModelHelper15.m$9(var24 % (float) (Math.PI * 2) / (float) Math.PI) : 0.0F;
         var23.footPitch = (-var5.heelToe * var29 * 1.2F + var5.heelToe * 0.8F * var30 * var26) * var10;
         var23.out = var5.stance;
         var22++;
         if (false) {
            int var4 = 0;
            ModelHelper16.k = ++var4;
            break;
         }
      }

      float var32 = m$c(var5.armSwing, var5.runArmSwing, var8) * var10;
      int var33 = 0;

      while (var33 < 2) {
         ModelHelper2.NestedLA var35 = var2.arms[var33];
         float var36 = var33 == 0 ? var17 : -var17;
         var35.x = var36 * var32;
         var35.out = var5.armOut + (1.0F - var10) * 0.5F * (float)Math.sin(var11 * 1.55F) * var5.breath;
         var35.elbow = var5.elbow
            + m$c(var5.elbowSwing * Math.max(0.0F, var36), var5.runElbow - var5.elbow + 12.0F * var36, var8) * var10;
         var35.twist = 4.0F * var8;
         var33++;
         if (false) {
            break;
         }
      }

      var2.steady = var5.steady;
      if (var7 > 0.0F) {
         var2.hipY = var2.hipY - var5.crouchDrop * var7;
         var2.hipZ += 0.9F * var7;
         var2.chestX = var2.chestX - var5.crouchLean * var7;
         var33 = 0;

         while (var33 < 2) {
            var2.legs[var33].kneeOut = var2.legs[var33].kneeOut + var5.crouchKneeOut * var7;
            var2.arms[var33].x += 22.0F * var7;
            var2.arms[var33].elbow += 26.0F * var7;
            var2.arms[var33].out += 3.0F * var7;
            var33++;
            if (false) {
               break;
            }
         }
      }

      this.m$0(var1, var2);
      this.m$a(var1, var2);
      return var2;
   }

   public ModelHelper2.NestedLC m$0(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      ModelHelper2.NestedLE var4 = this.style;
      float var5 = var1.airborne;
      if (var5 <= 0.001F) {
         return var2;
      } else {
         float var6 = m$3(var1.verticalSpeed / 0.25F);
         float var7 = m$3(-var1.verticalSpeed / 0.35F);
         float var8 = var4.tuck * var5;
         ModelHelper2.NestedLD var9 = var2.legs[0];
         ModelHelper2.NestedLD var10 = var2.legs[1];
         var9.up = m$c(var9.up, (2.8F * var6 + 1.2F * (1.0F - var7)) * var8, var5);
         var9.forward = m$c(var9.forward, (1.6F * var6 + 0.4F) * var8, var5);
         var10.up = m$c(var10.up, (1.6F * var6 + 0.6F * (1.0F - var7)) * var8, var5);
         var10.forward = m$c(var10.forward, (-1.2F * var6 - 0.2F) * var8, var5);
         var9.footPitch = m$c(var9.footPitch, -18.0F * var8, var5);
         var10.footPitch = m$c(var10.footPitch, -26.0F * var8, var5);
         var2.hipY = m$c(var2.hipY, var2.hipY + 0.8F * var7, var5);
         var2.chestX += (-6.0F * var6 + 4.0F * var7) * var5;
         var2.headX += 4.0F * var6 * var5;
         int var11 = 0;

         while (var11 < 2) {
            ModelHelper2.NestedLA var12 = var2.arms[var11];
            float var13 = var11 == 0 ? 1.0F : -1.0F;
            var12.x = m$c(var12.x, (28.0F * var6 - 8.0F * var7) * var13 * 0.4F + 18.0F * var6 + 10.0F * var7, var5);
            var12.out = m$c(var12.out, 14.0F + 26.0F * var7, var5);
            var12.elbow = m$c(var12.elbow, 22.0F + 22.0F * var7, var5);
            var11++;
            if (false) {
               break;
            }
         }

         float var17 = ModelHelper15.m$9((var1.air - 0.7F) / 0.5F) * var7 * var4.flail * var5;
         if (var17 > 0.0F) {
            float var18 = var1.time * 11.0F;
            int var19 = 0;

            while (var19 < 2) {
               float var14 = var18 + (var19 == 0 ? 0.0F : (float) Math.PI);
               ModelHelper2.NestedLA var15 = var2.arms[var19];
               var15.x = var15.x + (float)Math.sin(var14) * 70.0F * var17;
               var15.out = var15.out + (25.0F + (float)Math.cos(var14) * 25.0F) * var17;
               var15.elbow += 15.0F * var17;
               ModelHelper2.NestedLD var16 = var2.legs[var19];
               var16.forward = var16.forward + (float)Math.sin(var14 * 0.8F) * 1.6F * var17;
               var16.up = var16.up + (0.8F + (float)Math.cos(var14 * 0.8F) * 0.8F) * var17;
               var19++;
               if (false) {
                  break;
               }
            }

            var2.headX += 10.0F * var17;
         }

         return var2;
      }
   }

   public ModelHelper2.NestedLC m$a(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      float var4 = m$9(var1) * (0.35F + 0.65F * var1.impact);
      if (var4 <= 0.001F) {
         return var2;
      } else {
         ModelHelper2.NestedLE var5 = this.style;
         var2.hipY = var2.hipY - var5.squash * var4;
         var2.hipZ += 0.6F * var4;
         var2.chestX -= 12.0F * var4;
         var2.headX -= 4.0F * var4;
         int var6 = 0;

         while (var6 < 2) {
            var2.legs[var6].kneeOut += 8.0F * var4;
            var2.arms[var6].out += 16.0F * var4;
            var2.arms[var6].x += 10.0F * var4;
            var2.arms[var6].elbow += 12.0F * var4;
            var6++;
            if (false) {
               break;
            }
         }

         return var2;
      }
   }

   public static float m$9(ModelHelper8 var0) {
      float var1 = var0.landed;
      if (var1 > 0.9F) {
         return 0.0F;
      } else {
         float var2 = 1.0F - (float)Math.exp(-var1 * 45.0F);
         float var3 = (float)Math.exp(-var1 * 7.5F);
         float var4 = (float)Math.sin(Math.min(1.0F, var1 / 0.75F) * Math.PI * 2.0) * 0.12F * (1.0F - var1 / 0.9F);
         return Math.max(0.0F, var2 * var3 * 1.15F - Math.max(0.0F, var4));
      }
   }

   public ModelHelper2.NestedLC m$i(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      float var4 = (var1.inWater && !var1.onGround && var1.swim < 0.5F ? 1 : 0)
         * (1.0F - var1.ride)
         * (1.0F - var1.fly);
      var4 = var1.memory.m$1(this, 0, var4, var1.time, 2.2F, 1.0F);
      if (var4 <= 0.01F) {
         return var2;
      } else {
         ModelHelper2.NestedLC var5 = this.a.clear();
         float var6 = var1.time * 4.2F;
         int var7 = 0;

         while (var7 < 2) {
            float var8 = var6 + (var7 == 0 ? 0.0F : (float) Math.PI);
            var5.arms[var7].x = 35.0F + (float)Math.sin(var8) * 22.0F;
            var5.arms[var7].out = 34.0F + (float)Math.cos(var8) * 14.0F;
            var5.arms[var7].elbow = 40.0F + (float)Math.cos(var8) * 15.0F;
            var5.legs[var7].thighX = 22.0F + (float)Math.sin(var8 * 0.8F) * 18.0F;
            var5.legs[var7].knee = 40.0F + (float)Math.cos(var8 * 0.8F) * 22.0F;
            var5.legs[var7].footX = -18.0F;
            var7++;
            if (false) {
               break;
            }
         }

         var5.chestX = -6.0F;
         var5.look = 1.0F;
         var5.breath = var2.breath;
         var2.m$1(var5, var4);
         return var2;
      }
   }

   public ModelHelper2.NestedLC ride(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      if (var1.ride <= 0.001F) {
         return var2;
      } else {
         ModelHelper2.NestedLC var4 = this.a.clear();
         var4.breath = var2.breath;
         var4.chestX = 3.0F;
         int var5 = 0;

         while (true) {
            if (var5 < 2) {
               ModelHelper2.NestedLD var6 = var4.legs[var5];
               var6.thighX = 78.0F;
               var6.thighZ = 14.0F;
               var6.knee = 82.0F;
               if (false) {
                  break;
               }

               var6.footX = -8.0F;
               ModelHelper2.NestedLA var7 = var4.arms[var5];
               var7.x = 34.0F;
               var7.out = 6.0F;
               var7.elbow = 38.0F;
               var5++;
               if (true) {
                  continue;
               }
            }

            var2.m$1(var4, var1.ride);
            break;
         }

         return var2;
      }
   }

   public ModelHelper2.NestedLC swim(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      if (var1.swim <= 0.001F) {
         return var2;
      } else {
         ModelHelper2.NestedLC var4 = this.a.clear();
         float var5 = var1.time * 9.0F;
         int var6 = 0;

         while (var6 < 2) {
            float var7 = var5 + (var6 == 0 ? 0.0F : (float) Math.PI);
            var4.legs[var6].thighX = (float)Math.sin(var7) * 16.0F - 4.0F;
            var4.legs[var6].knee = 12.0F + (float)Math.max(0.0, Math.cos(var7)) * 18.0F;
            var4.legs[var6].footX = -30.0F;
            var4.arms[var6].vanilla = 1.0F;
            var4.arms[var6].elbow = 12.0F;
            var6++;
            if (false) {
               break;
            }
         }

         var4.chestX = 4.0F;
         var4.breath = var2.breath * 0.4F;
         var2.m$1(var4, var1.swim);
         return var2;
      }
   }

   public ModelHelper2.NestedLC fly(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      if (var1.fly <= 0.001F) {
         return var2;
      } else {
         ModelHelper2.NestedLC var4 = this.a.clear();
         float var5 = (float)Math.sin(var1.time * 13.0F) * 2.0F;
         int var6 = 0;

         while (true) {
            if (var6 < 2) {
               var4.arms[var6].x = -28.0F;
               var4.arms[var6].out = 26.0F + var5;
               var4.arms[var6].elbow = 8.0F;
               var4.legs[var6].thighX = -6.0F;
               var4.legs[var6].thighZ = -2.0F;
               if (false) {
                  break;
               }

               var4.legs[var6].knee = 10.0F;
               var4.legs[var6].footX = -28.0F;
               var6++;
               if (true) {
                  continue;
               }
            }

            var4.chestX = 6.0F;
            var4.headX = 6.0F;
            var2.m$1(var4, var1.fly);
            break;
         }

         return var2;
      }
   }

   public ModelHelper2.NestedLC m$f(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      if (var1.sleep <= 0.001F) {
         return var2;
      } else {
         ModelHelper2.NestedLC var4 = this.a.clear();
         float var5 = (float)Math.sin(var1.time * 0.9F);
         var4.breath = 0.5F + 0.5F * var5;
         var4.chestX = var5 * 1.2F;
         var4.headZ = 8.0F;
         var4.look = 0.0F;
         int var6 = 0;

         while (true) {
            if (var6 < 2) {
               var4.arms[var6].out = 10.0F;
               var4.arms[var6].elbow = 24 + var6 * 12;
               var4.arms[var6].x = 6.0F;
               if (false) {
                  break;
               }

               var4.legs[var6].thighX = 8 + var6 * 6;
               var4.legs[var6].knee = 16 + var6 * 10;
               var4.legs[var6].footX = -20.0F;
               var6++;
               if (true) {
                  continue;
               }
            }

            var2.m$1(var4, var1.sleep);
            break;
         }

         return var2;
      }
   }

   public ModelHelper2.NestedLC m$8(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      float var4 = var1.hurt;
      if (var4 <= 0.001F) {
         return var2;
      } else {
         float var5 = var4 * var4;
         var2.chestX += 11.0F * var5;
         var2.headX += 12.0F * var5;
         var2.hipZ += 0.5F * var5;
         var2.hipY -= 0.4F * var5;
         int var6 = 0;

         while (var6 < 2) {
            var2.arms[var6].out += 22.0F * var5;
            var2.arms[var6].x += 18.0F * var5;
            var2.arms[var6].elbow += 30.0F * var5;
            var6++;
            if (false) {
               break;
            }
         }

         return var2;
      }
   }

   public ModelHelper2.NestedLC m$4(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      if (var1.dying <= 0.0F) {
         return var2;
      } else {
         float var4 = ModelHelper15.m$9(var1.dying / 0.6F);
         ModelHelper2.NestedLC var5 = this.a.clear();
         var5.headX = -25.0F;
         var5.chestX = -10.0F;
         var5.look = 0.0F;
         int var6 = 0;

         while (var6 < 2) {
            var5.arms[var6].out = 18 + var6 * 10;
            var5.arms[var6].x = 12.0F;
            var5.arms[var6].elbow = 30.0F;
            var5.legs[var6].thighX = 10.0F;
            var5.legs[var6].knee = 25 + var6 * 12;
            var6++;
            if (false) {
               break;
            }
         }

         var2.m$1(var5, var4);
         return var2;
      }
   }

   public ModelHelper2.NestedLC m$7(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      for (int var4 = 0; var4 < 2; var4++) {
         boolean var5 = var4 == 0;
         ModelHelper2.NestedLA var6 = var2.arms[var4];
         float var7 = var1.m$0(var5) ? 1.0F : 0.0F;
         float var8 = var1.m$e(var5);
         var6.vanilla = Math.max(var6.vanilla, Math.max(var7, var8));
         if (var1.m$7(var5) && var7 == 0.0F) {
            var6.x += 12.0F;
            var6.elbow += 24.0F * (1.0F - var8);
         }
      }

      if (var1.attack > 0.0F) {
         var2.chestY = var2.chestY + var1.m$h(1);
      }

      return var2;
   }

   public ModelHelper2.NestedLC m$j(ModelHelper8 var1, ModelHelper2.NestedLC var2) {
      var2.clear();
      var2.dance = true;
      var2.steady = 1.0F;
      var2.chestX = var1.m$g(1);
      var2.chestY = var1.m$h(1);
      var2.chestZ = var1.m$i(1);
      return var2;
   }

   private void X(NoBone var1, ModelHelper8 var2, ModelHelper2.NestedLC var3) {
      float var5 = var2.m$g(1);
      float var6 = var2.m$h(1);
      float var7 = var2.m$i(1);
      float[] var8 = k(var5, var6, var7);
      float var9 = 0.0F;
      int var10 = 0;

      while (var10 < 2) {
         ModelRecord var11 = X(X(var2, var10 == 0 ? 4 : 5), k);
         var9 += (float)Math.toDegrees(Math.atan2(-var11.z(), -var11.y())) * 0.5F;
         var10++;
         if (false) {
            break;
         }
      }

      var9 = Math.max(-30.0F, Math.min(30.0F, var9 * this.style.pelvisTuck));
      if (this.hips >= 0) {
         var1.m$c(this.hips, var5 * 0.35F + var9, var6 * 0.35F, var7 * 0.35F);
      }

      if (this.spine >= 0) {
         var1.m$a();
         float var18 = 0.675F;
         k(var1, this.spine, k(var5 * var18 + var9 * 0.5F, var6 * var18, var7 * var18));
      }

      if (this.chest >= 0) {
         var1.m$a();
         k(var1, this.chest, var8);
      }

      float[] var19 = k(var8, X(var2, 0), m$3(var3.look));
      if (this.neck >= 0 && this.head >= 0) {
         var1.m$a();
         k(var1, this.neck, k(var8, var19, 0.35F));
      }

      if (this.head >= 0) {
         var1.m$a();
         k(var1, this.head, var19);
      }

      var1.m$a();
      float[][] var20 = new float[4][];

      for (int var12 = 0; var12 < 2; var12++) {
         int var13 = var12 == 0 ? 2 : 3;
         int var14 = var12 == 0 ? 4 : 5;
         float[] var15 = X(var2, var13);
         float[] var16 = X(var2, var14);
         var20[var12 * 2] = k(var15, k(var2, var13));
         var20[var12 * 2 + 1] = k(var16, k(var2, var14));
         if (this.arm[var12] >= 0) {
            k(var1, this.arm[var12], k_arr(var15, this.F[var12]));
         }

         if (this.thigh[var12] >= 0) {
            var1.m$9(this.thigh[var12], var2.m$b(var14), var2.m$c(var14), var2.m$d(var14));
            k(var1, this.thigh[var12], k_arr(var16, this.B[var12]));
         }
      }

      var1.m$a();

      for (int var21 = 0; var21 < 2; var21++) {
         if (this.fore[var21] >= 0) {
            k(var1, this.fore[var21], k_arr(var20[var21 * 2], this.D[var21]));
         }

         if (this.shin[var21] >= 0) {
            k(var1, this.shin[var21], k_arr(var20[var21 * 2 + 1], this.O[var21]));
         }
      }

      var1.m$a();
      this.k(var1, var20);
      this.k(var1, var2, var3);
   }

   private void k(NoBone var1, float[][] var2) {
      float var4 = Float.MAX_VALUE;

      for (int var5 = 0; var5 < 2; var5++) {
         if (this.foot[var5] >= 0) {
            var4 = Math.min(var4, var1.m$e(this.foot[var5]).m[7]);
         }
      }

      for (int var11 = 0; var11 < 2; var11++) {
         if (this.foot[var11] >= 0) {
            float[] var6 = var2[var11 * 2 + 1];
            float var7 = 1.0F - ModelHelper15.m$9((var1.m$e(this.foot[var11]).m[7] - var4) / 4.0F);
            float var8 = ModelHelper15.m$9((X(var6, k).dot(k) - 0.3F) / 0.45F);
            ModelRecord var9 = X(var6, ModelRecord.FRONT);
            float var10 = (float)Math.toDegrees(Math.atan2(-var9.x(), -var9.z()));
            k(var1, this.foot[var11], k(var6, k(0.0F, var10, 0.0F), var7 * var8));
         }
      }

      var1.m$a();
   }

   private void k(NoBone var1, ModelHelper8 var2, ModelHelper2.NestedLC var3) {
      if (this.hips >= 0) {
         float[] var5 = k(
            new ModelHelper14()
               .m$9(
                  -var2.root[3] / (float) (Math.PI / 180.0),
                  var2.root[4] / (float) (Math.PI / 180.0),
                  -var2.root[5] / (float) (Math.PI / 180.0)
               )
         );
         float var6 = Float.MAX_VALUE;

         for (int var7 = 0; var7 < 2; var7++) {
            label33: {
               if (this.foot[var7] >= 0) {
                  ModelHelper14 var8 = var1.m$e(this.foot[var7]);
                  var6 = Math.min(var6, k(var5, var8.m$3(this.E[var7])));
                  var6 = Math.min(var6, k(var5, var8.m$3(this.x[var7])));
                  if (true) {
                     break label33;
                  }
               }

               if (this.shin[var7] >= 0) {
                  var6 = Math.min(var6, k(var5, var1.m$e(this.shin[var7]).m$3(this.h[var7].sub(this.n[var7]))));
               }
            }

            if (this.X[var7] != null && var6 != Float.MAX_VALUE) {
               var6 = Math.min(var6, k(var5, var1.m$e(this.hips).m$3(this.X[var7])));
            }
         }

         float var10 = var2.m$5();
         float var11 = var6 == Float.MAX_VALUE ? var10 : (var10 - var6) / Math.max(0.2F, var5[4]);
         var1.m$9(this.hips, 0.0F, var11, 0.0F);
         var3.hipY = var11;
      }
   }

   private static float k(float[] var0, ModelRecord var1) {
      return 24.0F + var0[3] * var1.x() + var0[4] * (var1.y() - 24.0F) + var0[5] * var1.z();
   }

   private static float[] k_arr(float[] var0, ModelRecord var1) {
      ModelRecord var2 = X(var0, k);
      float var3 = m$3(var2.dot(k));
      ModelRecord var4 = var2.add(var1.sub(k).mul(var3)).norm();
      return k(var0, m$2(var1, k_c0236954595087(var0, var4)));
   }

   private static void k(NoBone var0, int var1, float[] var2) {
      int var3 = var0.m$3(var1);
      float[] var4 = k(var3 < 0 ? var2 : k(X(k(var0.m$e(var3))), var2));
      var0.m$c(var1, var4[0], var4[1], var4[2]);
   }

   private static float[] k(float var0, float var1, float var2) {
      return k(new ModelHelper14().m$9(var0, var1, var2));
   }

   private static float[] X(ModelHelper8 var0, int var1) {
      return k(var0.m$g(var1), var0.m$h(var1), var0.m$i(var1));
   }

   private static float[] k(ModelHelper8 var0, int var1) {
      return k(var0.m$1(var1), var0.m$2(var1), var0.m$3(var1));
   }

   private static float[] k(float[] var0, float[] var1, float var2) {
      if (var2 <= 0.0F) {
         return var0;
      } else if (var2 >= 1.0F) {
         return var1;
      } else {
         float[] var3 = k(k(X(var0), var1));
         return k(var0, k(var3[0] * var2, var3[1] * var2, var3[2] * var2));
      }
   }

   private static ModelRecord X(float[] var0, ModelRecord var1) {
      return new ModelRecord(
         var0[0] * var1.x() + var0[1] * var1.y() + var0[2] * var1.z(),
         var0[3] * var1.x() + var0[4] * var1.y() + var0[5] * var1.z(),
         var0[6] * var1.x() + var0[7] * var1.y() + var0[8] * var1.z()
      );
   }

   private static ModelRecord k_c0236954595087(float[] var0, ModelRecord var1) {
      return new ModelRecord(
         var0[0] * var1.x() + var0[3] * var1.y() + var0[6] * var1.z(),
         var0[1] * var1.x() + var0[4] * var1.y() + var0[7] * var1.z(),
         var0[2] * var1.x() + var0[5] * var1.y() + var0[8] * var1.z()
      );
   }

   static float[] m$2(ModelRecord var0, ModelRecord var1) {
      float var2 = var0.dot(var1);
      if (var2 < -0.9999F) {
         ModelRecord var8 = (Math.abs(var0.x()) < 0.8F
               ? new ModelRecord(1.0F, 0.0F, 0.0F)
               : new ModelRecord(0.0F, 1.0F, 0.0F))
            .cross(var0)
            .norm();
         float var9 = var8.x();
         float var10 = var8.y();
         float var11 = var8.z();
         return new float[]{
            2.0F * var9 * var9 - 1.0F,
            2.0F * var9 * var10,
            2.0F * var9 * var11,
            2.0F * var9 * var10,
            2.0F * var10 * var10 - 1.0F,
            2.0F * var10 * var11,
            2.0F * var9 * var11,
            2.0F * var10 * var11,
            2.0F * var11 * var11 - 1.0F
         };
      } else {
         ModelRecord var3 = var0.cross(var1);
         float var4 = 1.0F / (1.0F + var2);
         float var5 = var3.x();
         float var6 = var3.y();
         float var7 = var3.z();
         return new float[]{
            1.0F - var4 * (var6 * var6 + var7 * var7),
            var4 * var5 * var6 - var7,
            var4 * var5 * var7 + var6,
            var4 * var5 * var6 + var7,
            1.0F - var4 * (var5 * var5 + var7 * var7),
            var4 * var6 * var7 - var5,
            var4 * var5 * var7 - var6,
            var4 * var6 * var7 + var5,
            1.0F - var4 * (var5 * var5 + var6 * var6)
         };
      }
   }

   public ModelHelper2.NestedLC m$g(ModelHelper2.NestedLC var1) {
      int var3 = 0;

      while (var3 < 2) {
         this.k(var1, var3);
         var3++;
         if (false) {
            break;
         }
      }

      return var1;
   }

   private void k(ModelHelper2.NestedLC var1, int var2) {
      ModelHelper2.NestedLD var3 = var1.legs[var2];
      if (this.thigh[var2] >= 0 && this.shin[var2] >= 0 && this.l) {
         float var4 = var2 == 0 ? -1.0F : 1.0F;
         ModelHelper14 var5 = new ModelHelper14().m$9(var1.hipPitch, var1.hipYaw, var1.hipRoll);
         ModelRecord var6 = this.q[var2].sub(this.u);
         ModelRecord var7 = this.u.add(var1.hipX, var1.hipY, var1.hipZ).add(var5.m$3(var6));
         ModelRecord var8 = this.h[var2].add(var4 * var3.out, var3.up, -var3.forward);
         ModelRecord var9 = k(var5, var8.sub(var7));
         float var10 = this.K[var2];
         float var11 = this.b[var2];
         float var12 = var9.len();
         if (!(var12 < 1.0E-4F)) {
            float var13 = Math.max(Math.abs(var10 - var11) + 0.02F, Math.min(var10 + var11 - 0.002F, var12));
            ModelRecord var14 = var9.mul(1.0F / var12);
            float var15 = var3.kneeOut * (float) (Math.PI / 180.0);
            ModelRecord var16 = new ModelRecord(var4 * (float)Math.sin(var15), 0.0F, -((float)Math.cos(var15)));
            ModelRecord var17 = var16.sub(var14.mul(var16.dot(var14)));
            if (var17.len() < 1.0E-4F) {
               var17 = ModelRecord.FRONT;
            }

            var17 = var17.norm();
            float var18 = (var10 * var10 + var13 * var13 - var11 * var11) / (2.0F * var10 * var13);
            float var19 = (float)Math.acos(Math.max(-1.0F, Math.min(1.0F, var18)));
            float var20 = (float)Math.cos(var19);
            float var21 = (float)Math.sin(var19);
            ModelRecord var22 = var14.mul(var20).add(var17.mul(var21));
            ModelRecord var23 = var14.mul(-var21).add(var17.mul(var20)).norm();
            ModelRecord var24 = var14.mul(var13).sub(var22.mul(var10)).norm();
            ModelRecord var25 = this.n[var2].sub(this.q[var2]).norm();
            ModelRecord var26 = this.h[var2].sub(this.n[var2]).norm();
            ModelRecord var27 = ModelRecord.FRONT.sub(var25.mul(ModelRecord.FRONT.dot(var25))).norm();
            float[] var28 = k(var25, var27, var22, var23);
            float[] var29 = k(var28);
            float var30 = (float)Math.toDegrees(k(var22, var24) - k(var25, var26));
            float[] var31 = k(new ModelHelper14().m$9(var1.hipPitch, var1.hipYaw, var1.hipRoll));
            float[] var32 = k(var31, k(var28, k(new ModelHelper14().m$9(-var30, 0.0F, 0.0F))));
            float[] var33 = k(new ModelHelper14().m$9(var3.footPitch, var1.hipYaw, 0.0F));
            float[] var34 = k(k(X(var32), var33));
            var3.thighX = var29[0];
            var3.thighY = var29[1];
            var3.thighZ = var29[2] * var4;
            var3.knee = var30;
            var3.footX = var34[0];
            var3.footY = var34[1];
            var3.footZ = var34[2] * var4;
         }
      }
   }

   private static float[] k(ModelRecord var0, ModelRecord var1, ModelRecord var2, ModelRecord var3) {
      ModelRecord var5 = var0.cross(var1);
      ModelRecord var6 = var2.cross(var3);
      float[] var7 = new float[9];
      ModelRecord[] var8 = new ModelRecord[]{var0, var1, var5};
      ModelRecord[] var9 = new ModelRecord[]{var2, var3, var6};

      for (int var10 = 0; var10 < 3; var10++) {
         for (int var11 = 0; var11 < 3; var11++) {
            float var12 = 0.0F;

            for (int var13 = 0; var13 < 3; var13++) {
               var12 += k(var9[var13], var10) * k(var8[var13], var11);
            }

            var7[var10 * 3 + var11] = var12;
         }
      }

      return var7;
   }

   private static float[] k(float[] var0) {
      float var2 = var0[6];
      float var3 = (float)Math.asin(Math.max(-1.0F, Math.min(1.0F, -var2)));
      if (Math.abs(var2) < 0.9999F) {
         float var4 = (float)Math.atan2(var0[7], var0[8]);
         float var5 = (float)Math.atan2(var0[3], var0[0]);
         if (true) {
            return new float[]{(float)Math.toDegrees(var4), (float)Math.toDegrees(var3), (float)Math.toDegrees(var5)};
         }
      }

      float var6 = (float)Math.atan2(-var0[5], var0[4]);
      float var7 = 0.0F;
      return new float[]{(float)Math.toDegrees(var6), (float)Math.toDegrees(var3), (float)Math.toDegrees(var7)};
   }

   private static float[] k(ModelHelper14 var0) {
      float[] var1 = var0.m;
      return new float[]{var1[0], var1[1], var1[2], var1[4], var1[5], var1[6], var1[8], var1[9], var1[10]};
   }

   private static float[] k(float[] var0, float[] var1) {
      float[] var3 = new float[9];

      for (int var4 = 0; var4 < 3; var4++) {
         int var5 = 0;

         while (var5 < 3) {
            var3[var4 * 3 + var5] = var0[var4 * 3] * var1[var5]
               + var0[var4 * 3 + 1] * var1[3 + var5]
               + var0[var4 * 3 + 2] * var1[6 + var5];
            var5++;
            if (false) {
               break;
            }
         }
      }

      return var3;
   }

   private static float[] X(float[] var0) {
      return new float[]{var0[0], var0[3], var0[6], var0[1], var0[4], var0[7], var0[2], var0[5], var0[8]};
   }

   private static float k(ModelRecord var0, int var1) {
      return var1 == 0 ? var0.x() : (var1 == 1 ? var0.y() : var0.z());
   }

   private static float k(ModelRecord var0, ModelRecord var1) {
      return (float)Math.acos(Math.max(-1.0F, Math.min(1.0F, var0.dot(var1))));
   }

   public void m$k(NoBone var1, ModelHelper8 var2, ModelHelper2.NestedLC var3) {
      this.m$d(var1);
      if (var3.dance) {
         this.X(var1, var2, var3);
      } else {
         if (this.hips >= 0) {
            var1.m$9(this.hips, var3.hipX, var3.hipY, var3.hipZ);
            var1.m$c(this.hips, var3.hipPitch, var3.hipYaw, var3.hipRoll);
         }

         float var5 = var3.spineX;
         float var6 = var3.spineY;
         float var7 = var3.spineZ;
         if (this.spine >= 0) {
            var1.m$c(this.spine, var5, var6, var7);
            var7 = 0.0F;
            var6 = 0.0F;
            var5 = 0.0F;
         }

         float var8 = var3.chestX + var5;
         float var9 = var3.chestY + var6;
         float var10 = var3.chestZ + var7;
         if (this.chest >= 0) {
            var1.m$c(this.chest, var8, var9, var10);
            if (var3.breath != 0.0F) {
               float var11 = 1.0F + 0.012F * var3.breath;
               var1.scale(this.chest, var11, 1.0F + 0.004F * var3.breath, var11);
            }

            var10 = 0.0F;
            var9 = 0.0F;
            var8 = 0.0F;
         }

         float var14;
         float var15;
         float var16;
         label70: {
            float var31 = var3.neckX + var8;
            float var12 = var3.neckY + var9;
            float var13 = var3.neckZ + var10;
            var14 = var3.hipPitch + var3.spineX + var3.chestX;
            var15 = var3.hipYaw + var3.spineY + var3.chestY;
            var16 = var3.hipRoll + var3.spineZ + var3.chestZ;
            float var17 = var3.look;
            float var18 = var3.steady;
            float var19 = var3.headX + var2.m$g(0) * var17 - (var14 + var3.neckX) * var18;
            float var20 = var3.headY + var2.m$h(0) * var17 - (var15 + var3.neckY) * var18;
            float var21 = var3.headZ + var2.m$i(0) * var17 - (var16 + var3.neckZ) * var18;
            if (this.neck >= 0 && this.head >= 0) {
               var1.m$c(this.neck, var31 + var19 * 0.3F, var12 + var20 * 0.35F, var13);
               var1.m$c(this.head, var19 * 0.7F, var20 * 0.65F, var21);
               if (true) {
                  break label70;
               }
            }

            if (this.head >= 0) {
               var1.m$c(this.head, var31 + var19, var12 + var20, var13 + var21);
            }
         }

         for (int var22 = 0; var22 < 2; var22++) {
            float var23 = var22 == 0 ? -1.0F : 1.0F;
            ModelHelper2.NestedLD var24 = var3.legs[var22];
            if (this.thigh[var22] >= 0) {
               var1.m$c(this.thigh[var22], var24.thighX, var24.thighY - var23 * var24.turnOut, var23 * var24.thighZ);
            }

            if (this.shin[var22] >= 0) {
               var1.m$c(this.shin[var22], -var24.knee, 0.0F, 0.0F);
            }

            if (this.foot[var22] >= 0) {
               var1.m$c(this.foot[var22], var24.footX, var24.footY, var23 * var24.footZ);
            }

            ModelHelper2.NestedLA var25 = var3.arms[var22];
            if (this.arm[var22] >= 0) {
               int var26 = var22 == 0 ? 2 : 3;
               float var27 = m$3(var25.vanilla);
               float var28 = m$c(var25.x, var2.m$g(var26) - var14, var27);
               float var29 = m$c(var23 * var25.twist, var2.m$h(var26) - var15, var27);
               float var30 = m$c(var23 * var25.out, var2.m$i(var26) - var16, var27);
               var1.m$c(this.arm[var22], var28, var29, var30);
            }

            if (this.fore[var22] >= 0) {
               var1.m$c(
                  this.fore[var22], m$c(var25.elbow, Math.min(var25.elbow, 10.0F), m$3(var25.vanilla)), 0.0F, 0.0F
               );
            }

            if (this.hand[var22] >= 0) {
               var1.m$c(this.hand[var22], var25.wristX, 0.0F, var23 * var25.wristZ);
            }
         }
      }
   }

   public void m$1(NoBone var1, ModelHelper8 var2, ModelHelper2.NestedLC var3) {
      this.m$k(var1, var2, this.m$5(var1, var2, var3));
   }

   public void m$d(NoBone var1) {
      var1.m$7(this);
      if (!this.l) {
         this.u = this.hips >= 0 ? var1.m$4(this.hips) : ModelRecord.ZERO;

         for (int var3 = 0; var3 < 2; var3++) {
            this.F[var3] = this.k(var1, this.arm[var3], this.fore[var3], k);
            this.D[var3] = this.k(var1, this.fore[var3], this.hand[var3], this.F[var3]);
            this.E[var3] = this.x[var3] = ModelRecord.ZERO;
            if (this.thigh[var3] >= 0 && this.shin[var3] >= 0) {
               this.q[var3] = var1.m$4(this.thigh[var3]);
               this.n[var3] = var1.m$4(this.shin[var3]);
               this.h[var3] = this.foot[var3] >= 0
                  ? var1.m$4(this.foot[var3])
                  : this.n[var3].add(this.n[var3].sub(this.q[var3]).mul(0.9F));
               this.K[var3] = this.n[var3].dist(this.q[var3]);
               this.b[var3] = this.h[var3].dist(this.n[var3]);
               this.B[var3] = this.k(var1, this.thigh[var3], this.shin[var3], k);
               this.O[var3] = this.foot[var3] >= 0
                  ? this.k(var1, this.shin[var3], this.foot[var3], this.B[var3])
                  : this.B[var3];
               this.E[var3] = this.x[var3] = new ModelRecord(0.0F, -this.h[var3].y(), 0.0F);
            }
         }

         this.l = true;
      }
   }

   private ModelRecord k(NoBone var1, int var2, int var3, ModelRecord var4) {
      if (var2 >= 0 && var3 >= 0) {
         ModelRecord var5 = var1.m$4(var3).sub(var1.m$4(var2));
         return var5.len() < 0.05F ? var4 : var5.norm();
      } else {
         return var4;
      }
   }

   void m$e(ModelHelper9 var1, NoBone var2) {
      if (this.hips >= 0) {
         ModelRecord var4 = var2.m$4(this.hips);
         float[] var5 = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};

         for (int var6 = 0; var6 < var1.vertices; var6++) {
            int var7 = var1.weight[var6] >= 0.5F ? var1.bones[var6 * 2] : var1.bones[var6 * 2 + 1];
            if (var7 == this.hips) {
               int var8 = var1.pos[var6 * 3 + 2] < var4.z() ? 0 : 1;
               if (var1.pos[var6 * 3 + 1] < var5[var8]) {
                  var5[var8] = var1.pos[var6 * 3 + 1];
                  this.X[var8] = new ModelRecord(var1.pos[var6 * 3], var1.pos[var6 * 3 + 1], var1.pos[var6 * 3 + 2])
                     .sub(var4);
               }
            }
         }
      }

      for (int var13 = 0; var13 < 2; var13++) {
         if (this.foot[var13] >= 0) {
            boolean[] var14 = var2.m$b(this.foot[var13]);
            float var15 = Float.MAX_VALUE;
            float var16 = Float.MAX_VALUE;
            float var17 = -Float.MAX_VALUE;
            float var9 = 0.0F;
            int var10 = 0;

            for (int var11 = 0; var11 < var1.vertices; var11++) {
               int var12 = var1.weight[var11] >= 0.5F ? var1.bones[var11 * 2] : var1.bones[var11 * 2 + 1];
               if (var14[var12]) {
                  var15 = Math.min(var15, var1.pos[var11 * 3 + 1]);
                  var16 = Math.min(var16, var1.pos[var11 * 3 + 2]);
                  var17 = Math.max(var17, var1.pos[var11 * 3 + 2]);
                  var9 += var1.pos[var11 * 3];
                  var10++;
               }
            }

            if (var10 != 0) {
               ModelRecord var18 = var2.m$4(this.foot[var13]);
               float var19 = var9 / var10 - var18.x();
               this.E[var13] = new ModelRecord(var19, var15 - var18.y(), var17 - var18.z());
               this.x[var13] = new ModelRecord(var19, var15 - var18.y(), var16 - var18.z());
            }
         }
      }
   }

   public float m$b(int var1) {
      return this.K[var1] + this.b[var1];
   }

   private static ModelRecord k(ModelHelper14 var0, ModelRecord var1) {
      float[] var2 = var0.m;
      return new ModelRecord(
         var2[0] * var1.x() + var2[4] * var1.y() + var2[8] * var1.z(),
         var2[1] * var1.x() + var2[5] * var1.y() + var2[9] * var1.z(),
         var2[2] * var1.x() + var2[6] * var1.y() + var2[10] * var1.z()
      );
   }

   public static float m$c(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public static float m$3(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   public static final class NestedLA {
      public float x;
      public float out;
      public float twist;
      public float elbow;
      public float wristX;
      public float wristZ;
      public float vanilla;

      void m$0(ModelHelper2.NestedLA var1, float var2) {
         this.x = ModelHelper2.m$c(this.x, var1.x, var2);
         this.out = ModelHelper2.m$c(this.out, var1.out, var2);
         this.twist = ModelHelper2.m$c(this.twist, var1.twist, var2);
         this.elbow = ModelHelper2.m$c(this.elbow, var1.elbow, var2);
         this.wristX = ModelHelper2.m$c(this.wristX, var1.wristX, var2);
         this.wristZ = ModelHelper2.m$c(this.wristZ, var1.wristZ, var2);
         this.vanilla = ModelHelper2.m$c(this.vanilla, var1.vanilla, var2);
      }

      void clear() {
         this.x = this.out = this.twist = this.elbow = this.wristX = this.wristZ = this.vanilla = 0.0F;
      }
   }

   public static final class NestedLC {
      public float hipX;
      public float hipY;
      public float hipZ;
      public float hipPitch;
      public float hipYaw;
      public float hipRoll;
      public float spineX;
      public float spineY;
      public float spineZ;
      public float chestX;
      public float chestY;
      public float chestZ;
      public float neckX;
      public float neckY;
      public float neckZ;
      public float headX;
      public float headY;
      public float headZ;
      public float look = 1.0F;
      public float steady = 0.7F;
      public float breath;
      public boolean dance;
      public final ModelHelper2.NestedLD[] legs = new ModelHelper2.NestedLD[]{
         new ModelHelper2.NestedLD(), new ModelHelper2.NestedLD()
      };
      public final ModelHelper2.NestedLA[] arms = new ModelHelper2.NestedLA[]{
         new ModelHelper2.NestedLA(), new ModelHelper2.NestedLA()
      };

      public ModelHelper2.NestedLC m$1(ModelHelper2.NestedLC var1, float var2) {
         if (var2 <= 0.0F) {
            return this;
         } else {
            this.hipX = ModelHelper2.m$c(this.hipX, var1.hipX, var2);
            this.hipY = ModelHelper2.m$c(this.hipY, var1.hipY, var2);
            this.hipZ = ModelHelper2.m$c(this.hipZ, var1.hipZ, var2);
            this.hipPitch = ModelHelper2.m$c(this.hipPitch, var1.hipPitch, var2);
            this.hipYaw = ModelHelper2.m$c(this.hipYaw, var1.hipYaw, var2);
            this.hipRoll = ModelHelper2.m$c(this.hipRoll, var1.hipRoll, var2);
            this.spineX = ModelHelper2.m$c(this.spineX, var1.spineX, var2);
            this.spineY = ModelHelper2.m$c(this.spineY, var1.spineY, var2);
            this.spineZ = ModelHelper2.m$c(this.spineZ, var1.spineZ, var2);
            this.chestX = ModelHelper2.m$c(this.chestX, var1.chestX, var2);
            this.chestY = ModelHelper2.m$c(this.chestY, var1.chestY, var2);
            this.chestZ = ModelHelper2.m$c(this.chestZ, var1.chestZ, var2);
            this.neckX = ModelHelper2.m$c(this.neckX, var1.neckX, var2);
            this.neckY = ModelHelper2.m$c(this.neckY, var1.neckY, var2);
            this.neckZ = ModelHelper2.m$c(this.neckZ, var1.neckZ, var2);
            this.headX = ModelHelper2.m$c(this.headX, var1.headX, var2);
            this.headY = ModelHelper2.m$c(this.headY, var1.headY, var2);
            this.headZ = ModelHelper2.m$c(this.headZ, var1.headZ, var2);
            this.look = ModelHelper2.m$c(this.look, var1.look, var2);
            this.steady = ModelHelper2.m$c(this.steady, var1.steady, var2);
            this.breath = ModelHelper2.m$c(this.breath, var1.breath, var2);
            int var4 = 0;

            while (var4 < 2) {
               this.legs[var4].m$0(var1.legs[var4], var2);
               this.arms[var4].m$0(var1.arms[var4], var2);
               var4++;
               if (false) {
                  break;
               }
            }

            return this;
         }
      }

      public ModelHelper2.NestedLC m$0(ModelHelper2.NestedLC var1) {
         return this.m$1(var1, 1.0F);
      }

      public ModelHelper2.NestedLC clear() {
         this.hipX = this.hipY = this.hipZ = this.hipPitch = this.hipYaw = this.hipRoll = 0.0F;
         this.spineX = this.spineY = this.spineZ = 0.0F;
         this.chestX = this.chestY = this.chestZ = 0.0F;
         this.neckX = this.neckY = this.neckZ = 0.0F;
         this.headX = this.headY = this.headZ = 0.0F;
         this.look = 1.0F;
         this.steady = 0.7F;
         this.breath = 0.0F;
         this.dance = false;
         int var2 = 0;

         while (var2 < 2) {
            this.legs[var2].clear();
            this.arms[var2].clear();
            var2++;
            if (false) {
               break;
            }
         }

         return this;
      }
   }

   public static final class NestedLD {
      public float out;
      public float up;
      public float forward;
      public float kneeOut;
      public float footPitch;
      public float turnOut;
      public float thighX;
      public float thighZ;
      public float knee;
      public float footX;
      public float footZ;
      public float thighY;
      public float footY;

      void m$0(ModelHelper2.NestedLD var1, float var2) {
         this.out = ModelHelper2.m$c(this.out, var1.out, var2);
         this.up = ModelHelper2.m$c(this.up, var1.up, var2);
         this.forward = ModelHelper2.m$c(this.forward, var1.forward, var2);
         this.kneeOut = ModelHelper2.m$c(this.kneeOut, var1.kneeOut, var2);
         this.footPitch = ModelHelper2.m$c(this.footPitch, var1.footPitch, var2);
         this.turnOut = ModelHelper2.m$c(this.turnOut, var1.turnOut, var2);
         this.thighX = ModelHelper2.m$c(this.thighX, var1.thighX, var2);
         this.thighZ = ModelHelper2.m$c(this.thighZ, var1.thighZ, var2);
         this.knee = ModelHelper2.m$c(this.knee, var1.knee, var2);
         this.footX = ModelHelper2.m$c(this.footX, var1.footX, var2);
         this.footZ = ModelHelper2.m$c(this.footZ, var1.footZ, var2);
         this.thighY = ModelHelper2.m$c(this.thighY, var1.thighY, var2);
         this.footY = ModelHelper2.m$c(this.footY, var1.footY, var2);
      }

      void clear() {
         this.out = this.up = this.forward = this.kneeOut = this.footPitch = this.turnOut = 0.0F;
         this.thighX = this.thighZ = this.knee = this.footX = this.footZ = this.thighY = this.footY = 0.0F;
      }
   }

   public static final class NestedLE {
      public float stride = 4.4F;
      public float lift = 1.5F;
      public float bob = 0.4F;
      public float bounce = 0.0F;
      public float sway = 0.3F;
      public float roll = 3.0F;
      public float twist = 5.0F;
      public float lean = 3.0F;
      public float armSwing = 22.0F;
      public float armOut = 4.0F;
      public float elbow = 10.0F;
      public float elbowSwing = 18.0F;
      public float steady = 0.7F;
      public float heelToe = 16.0F;
      public float stance = 0.0F;
      public float runStride = 7.5F;
      public float runLift = 3.4F;
      public float runBob = 0.8F;
      public float runLean = 13.0F;
      public float runArmSwing = 48.0F;
      public float runElbow = 80.0F;
      public float runTwist = 8.0F;
      public float crouchDrop = 2.8F;
      public float crouchLean = 22.0F;
      public float crouchKneeOut = 10.0F;
      public float tuck = 1.0F;
      public float flail = 1.0F;
      public float squash = 3.2F;
      public float breath = 1.0F;
      public float weightShift = 1.0F;
      public float pelvisTuck = 0.5F;
   }
}
