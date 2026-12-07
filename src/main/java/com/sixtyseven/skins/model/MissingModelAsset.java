package com.sixtyseven.skins.model;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;

public final class MissingModelAsset {
   public static final int MAGIC = 1396062029;

   private MissingModelAsset() {
   }

   public static Map<String, ModelHelper5> m$0(ModelHelper7 var0, String var1) {
      InputStream var3 = MissingModelAsset.class.getResourceAsStream(var1);
      if (var3 == null) {
         throw new IllegalStateException("Missing model asset " + var1);
      } else {
         try (DataInputStream var4 = new DataInputStream(new BufferedInputStream(new GZIPInputStream(var3)))) {
            if (var4.readInt() != 1396062029) {
               throw new IOException("Not a model asset");
            } else {
               int var5 = var4.readUnsignedShort();
               if (var5 != 1 && var5 != 2) {
                  throw new IOException("Unsupported model version " + var5);
               } else {
                  int var6 = var4.readUnsignedShort();
                  int var7 = var4.readUnsignedShort();
                  int var8 = var4.readInt();
                  int var9 = var5 == 1 ? var4.readInt() : 0;
                  if (var6 == var0.m$0().w
                     && var6 == var0.m$0().h
                     && var7 >= (var5 == 1 ? 1 : 0)
                     && var7 <= 512
                     && var8 >= 1
                     && var8 <= 400000
                     && var9 >= 0
                     && var9 <= 800000) {
                     for (int var10 = 1; var10 <= var7; var10++) {
                        String var11 = var4.readUTF();
                        short var12 = var4.readShort();
                        if (var12 < 0 || var12 >= var10) {
                           throw new IOException("Invalid bone parent");
                        }

                        var0.m$5(var11, var12, k(var4), k(var4), k(var4));
                        if (false) {
                           break;
                        }
                     }

                     int[] var34 = var0.m$0().m$b();
                     int var35 = 0;

                     while (var35 < var34.length) {
                        var34[var35] = var4.readInt();
                        var35++;
                        if (false) {
                           break;
                        }
                     }

                     float[] var36 = new float[var8 * 3];
                     float[] var37 = new float[var8 * 3];
                     float[] var13 = new float[var8 * 2];
                     int[] var14 = new int[var8 * 2];
                     float[] var15 = new float[var8];

                     for (int var16 = 0; var16 < var8; var16++) {
                        for (int var17 = 0; var17 < 3; var17++) {
                           var36[var16 * 3 + var17] = k(var4);
                        }

                        int var39 = 0;

                        while (var39 < 3) {
                           var37[var16 * 3 + var39] = k(var4);
                           var39++;
                           if (false) {
                              break;
                           }
                        }

                        var39 = 0;

                        while (var39 < 2) {
                           var13[var16 * 2 + var39] = k(var4);
                           var39++;
                           if (false) {
                              break;
                           }
                        }

                        var39 = 0;

                        while (var39 < 2) {
                           int var18 = var4.readUnsignedShort();
                           if (var18 > var7) {
                              throw new IOException("Invalid vertex bone");
                           }

                           var14[var16 * 2 + var39] = var18;
                           var39++;
                           if (false) {
                              break;
                           }
                        }

                        var15[var16] = k(var4);
                        if (var15[var16] < 0.0F || var15[var16] > 1.0F) {
                           throw new IOException("Invalid vertex weight");
                        }
                     }

                     int var38 = ModelHelper9.EnumLA.values().length;
                     int[][] var42 = new int[var38][];
                     byte[][] var43 = new byte[var38][];
                     int var19 = 0;

                     label219:
                     while (var19 < var38) {
                        int var46 = var5 == 1
                           ? (var19 == ModelHelper9.EnumLA.SOLID.ordinal() ? var9 : 0)
                           : var4.readInt();
                        if (var46 >= 0 && var46 <= 800000) {
                           var42[var19] = new int[var46 * 3];
                           var43[var19] = new byte[var46];
                           int var47 = 0;

                           while (true) {
                              if (var47 < var42[var19].length) {
                                 int var48 = var4.readInt();
                                 if (var48 < 0 || var48 >= var8) {
                                    throw new IOException("Invalid triangle index");
                                 }

                                 var42[var19][var47] = var48;
                                 var47++;
                                 if (true) {
                                    continue;
                                 }
                              }

                              if (var5 == 2) {
                                 var4.readFully(var43[var19]);
                              }

                              var19++;
                              continue label219;
                           }
                        }

                        throw new IOException("Invalid triangle count");
                     }

                     LinkedHashMap var44 = new LinkedHashMap();
                     if (var5 == 2) {
                        int var20 = var4.readInt();
                        if (var20 < 0 || var20 > 256) {
                           throw new IOException("Invalid clip count");
                        }

                        int var21 = 0;

                        while (var21 < var20) {
                           String var22 = var4.readUTF();
                           float var23 = k(var4);
                           int var24 = var4.readInt();
                           int var25 = var4.readInt();
                           if (false) {
                              return var44;
                           }

                           if (!(var23 > 0.0F) || var24 < 1 || var24 > 100000 || var25 < 0 || var25 > var7 + 1) {
                              throw new IOException("Invalid clip");
                           }

                           float[][] var26 = new float[var7 + 1][];
                           int var27 = 0;

                           while (var27 < var25) {
                              int var28 = var4.readUnsignedShort();
                              if (var28 > var7) {
                                 throw new IOException("Invalid clip bone");
                              }

                              float[] var29 = new float[var24 * 6];
                              int var30 = 0;

                              while (var30 < var29.length) {
                                 var29[var30] = k(var4);
                                 var30++;
                                 if (false) {
                                    break;
                                 }
                              }

                              var26[var28] = var29;
                              var27++;
                              if (false) {
                                 break;
                              }
                           }

                           var44.put(var22, new ModelHelper5(var22, var23, var24, var26));
                           var21++;
                           if (false) {
                              break;
                           }
                        }
                     }

                     if (var4.read() != -1) {
                        throw new IOException("Unexpected trailing model data");
                     } else {
                        var0.add(new ModelHelper9(var8, var36, var37, var13, var14, var15, var42, var43));
                        return var44;
                     }
                  } else {
                     throw new IOException("Invalid model dimensions");
                  }
               }
            }
         } catch (IOException var33) {
            throw new IllegalStateException("Could not load model asset " + var1, var33);
         }
      }
   }

   private static float k(DataInputStream var0) throws IOException {
      float var1 = var0.readFloat();
      if (!Float.isFinite(var1)) {
         throw new IOException("Non-finite model value");
      } else {
         return var1;
      }
   }
}
