package com.sixtyseven.region;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class RegionHelper2 {
   public static final int GRID = 36;
   public static final int SQUARE = 12500;
   public static final int HALF = 225000;
   static final int[][][] CELLS = new int[][][]{
      {
            {12, 20, 14, 24},
            {14, 20, 16, 24},
            {16, 20, 18, 24},
            {18, 20, 20, 24},
            {20, 20, 22, 24},
            {22, 20, 24, 22},
            {26, 20, 28, 24},
            {28, 20, 30, 24},
            {30, 20, 32, 22},
            {22, 22, 24, 24},
            {24, 22, 25, 24},
            {25, 22, 26, 24},
            {12, 24, 14, 28},
            {14, 24, 16, 28},
            {16, 24, 18, 28},
            {18, 24, 20, 28},
            {20, 24, 22, 28},
            {22, 24, 24, 28},
            {24, 24, 26, 28},
            {26, 24, 28, 26},
            {28, 24, 30, 26},
            {30, 24, 32, 28},
            {26, 26, 28, 28},
            {0, 28, 4, 29},
            {8, 28, 10, 30},
            {10, 28, 12, 32},
            {12, 28, 14, 30},
            {14, 28, 16, 30},
            {16, 28, 18, 30},
            {18, 28, 20, 30},
            {20, 28, 22, 30},
            {22, 28, 24, 30},
            {24, 28, 26, 30},
            {26, 28, 28, 32},
            {28, 28, 30, 30},
            {30, 28, 32, 30},
            {32, 28, 34, 30},
            {0, 29, 4, 30},
            {0, 30, 2, 32},
            {2, 30, 4, 32},
            {16, 30, 18, 32},
            {18, 30, 20, 32},
            {22, 30, 24, 32},
            {24, 30, 26, 32},
            {32, 30, 34, 32},
            {34, 30, 36, 32},
            {0, 32, 2, 34},
            {28, 32, 30, 36},
            {32, 32, 34, 36},
            {0, 34, 4, 36},
            {30, 34, 32, 36},
            {34, 34, 36, 36}
      },
      {
            {4, 20, 6, 24},
            {6, 20, 8, 24},
            {8, 20, 10, 24},
            {10, 20, 12, 24},
            {4, 24, 6, 28},
            {6, 24, 8, 28},
            {8, 24, 10, 28},
            {10, 24, 12, 28},
            {4, 28, 6, 32},
            {6, 28, 8, 32},
            {4, 32, 6, 36},
            {6, 32, 8, 34},
            {8, 32, 10, 34},
            {10, 32, 12, 34},
            {12, 32, 14, 34},
            {14, 32, 16, 36},
            {16, 32, 18, 36},
            {18, 32, 20, 34},
            {20, 32, 22, 36},
            {22, 32, 24, 36},
            {24, 32, 26, 36},
            {26, 32, 28, 36},
            {6, 34, 8, 36},
            {8, 34, 10, 36},
            {10, 34, 12, 36},
            {12, 34, 14, 36},
            {18, 34, 20, 36}
      },
      {
            {24, 20, 26, 22},
            {30, 22, 32, 24},
            {28, 26, 30, 28},
            {34, 28, 36, 30},
            {8, 30, 10, 32},
            {12, 30, 14, 32},
            {14, 30, 16, 32},
            {20, 30, 22, 32},
            {28, 30, 30, 32},
            {30, 30, 32, 32},
            {2, 32, 4, 34},
            {30, 32, 32, 34},
            {34, 32, 36, 34}
      },
      {
            {4, 0, 6, 4},
            {6, 0, 8, 4},
            {8, 0, 10, 4},
            {10, 0, 12, 4},
            {12, 0, 14, 4},
            {14, 0, 16, 4},
            {4, 4, 6, 8},
            {6, 4, 8, 8},
            {8, 4, 10, 8},
            {10, 4, 12, 8},
            {12, 4, 14, 8},
            {14, 4, 16, 8},
            {4, 8, 6, 12},
            {6, 8, 8, 12},
            {8, 8, 10, 12},
            {10, 8, 12, 12},
            {12, 8, 14, 12},
            {14, 8, 16, 12},
            {12, 12, 14, 16},
            {14, 12, 16, 16}
      },
      {
            {16, 0, 18, 4},
            {18, 0, 20, 4},
            {20, 0, 22, 4},
            {22, 0, 24, 4},
            {24, 0, 28, 4},
            {28, 0, 30, 4},
            {30, 0, 32, 4},
            {32, 0, 34, 4},
            {34, 0, 36, 4},
            {16, 4, 18, 6},
            {18, 4, 20, 6},
            {20, 4, 22, 6},
            {22, 4, 24, 6},
            {24, 4, 26, 6},
            {26, 4, 28, 8},
            {28, 4, 30, 6},
            {30, 4, 32, 6},
            {32, 4, 34, 8},
            {34, 4, 36, 8},
            {16, 6, 18, 8},
            {18, 6, 20, 8},
            {20, 6, 22, 8},
            {22, 6, 24, 8},
            {24, 6, 26, 8},
            {28, 6, 30, 8},
            {30, 6, 32, 8},
            {16, 8, 18, 12},
            {18, 8, 20, 12},
            {20, 8, 24, 12},
            {24, 8, 26, 12},
            {26, 8, 28, 12},
            {28, 8, 30, 12},
            {30, 8, 32, 12},
            {32, 8, 34, 12},
            {34, 8, 36, 12},
            {16, 12, 18, 16},
            {18, 12, 20, 16},
            {20, 12, 24, 16},
            {24, 12, 26, 16},
            {26, 12, 28, 16},
            {28, 12, 30, 16},
            {30, 12, 32, 16},
            {32, 12, 34, 16},
            {34, 12, 36, 16},
            {16, 16, 20, 20},
            {20, 16, 22, 20},
            {22, 16, 24, 18},
            {24, 16, 28, 20},
            {28, 16, 30, 20},
            {30, 16, 32, 20},
            {32, 16, 34, 20},
            {34, 16, 36, 20},
            {22, 18, 24, 20},
            {32, 20, 34, 24},
            {34, 20, 36, 24},
            {32, 24, 34, 28},
            {34, 24, 36, 28}
      },
      {
            {0, 16, 2, 20},
            {2, 16, 4, 20},
            {4, 16, 6, 20},
            {6, 16, 8, 20},
            {8, 16, 10, 18},
            {10, 16, 12, 18},
            {12, 16, 14, 18},
            {14, 16, 16, 18},
            {8, 18, 10, 20},
            {10, 18, 12, 20},
            {12, 18, 14, 20},
            {14, 18, 16, 20},
            {0, 20, 2, 24},
            {2, 20, 4, 24},
            {0, 24, 2, 28},
            {2, 24, 4, 28}
      },
      {
            {0, 0, 2, 2},
            {2, 0, 4, 4},
            {0, 2, 2, 4},
            {0, 4, 2, 6},
            {2, 4, 4, 8},
            {0, 6, 2, 8},
            {0, 8, 2, 10},
            {2, 8, 4, 12},
            {0, 10, 2, 12},
            {0, 12, 2, 14},
            {2, 12, 4, 16},
            {4, 12, 6, 16},
            {6, 12, 8, 16},
            {8, 12, 10, 16},
            {10, 12, 12, 16},
            {0, 14, 2, 16}
      }
   };
   private static final int[] k = new int[1296];
   private static final List<RegionHelper2.RegionData> b;

   private RegionHelper2() {
   }

   public static List<RegionHelper2.RegionData> m$0() {
      return b;
   }

   public static RegionHelper2.RegionData at(double var0, double var2) {
      int var4 = (int)Math.floor((var0 + 225000.0) / 12500.0);
      int var5 = (int)Math.floor((var2 + 225000.0) / 12500.0);
      return m$3(var4, var5);
   }

   public static RegionHelper2.RegionData m$3(int var0, int var1) {
      if (var0 >= 0 && var1 >= 0 && var0 < 36 && var1 < 36) {
         int var2 = k[var1 * 36 + var0];
         return var2 < 0
            ? null
            : new RegionHelper2.RegionData(RegionHelper2.EnumLC.values()[var2 / 1000], var2 % 1000 + 1);
      } else {
         return null;
      }
   }

   public static int id(int var0, int var1) {
      return var0 >= 0 && var1 >= 0 && var0 < 36 && var1 < 36 ? k[var1 * 36 + var0] : -1;
   }

   public static RegionHelper2.RegionData m$1(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String var2 = var0.trim();
         int var3 = var2.lastIndexOf(32);
         if (var3 <= 0) {
            return null;
         } else {
            try {
               int var4 = Integer.parseInt(var2.substring(var3 + 1));
               String var5 = var2.substring(0, var3).trim();

               for (RegionHelper2.EnumLC var9 : RegionHelper2.EnumLC.values()) {
                  if (var9.label.equalsIgnoreCase(var5) && var4 >= 1 && var4 <= var9.size()) {
                     return new RegionHelper2.RegionData(var9, var4);
                  }
               }
            } catch (NumberFormatException var10) {
            }

            return null;
         }
      }
   }

   public static double[] m$2(MinecraftClient var0, float var1) {
      if (var0.player != null && var0.world != null && var0.world.getRegistryKey() != World.END) {
         double var2 = var0.world.getRegistryKey() == World.NETHER ? 8.0 : 1.0;
         Vec3d var4 = var0.player.getLerpedPos(var1);
         return new double[]{var4.x * var2, var4.z * var2};
      } else {
         return null;
      }
   }

   public static RegionHelper2.RegionData here(MinecraftClient var0) {
      double[] var1 = m$2(var0, 1.0F);
      return var1 == null ? null : at(var1[0], var1[1]);
   }

   static {
      Arrays.fill(k, -1);
      ArrayList var0 = new ArrayList();
      RegionHelper2.EnumLC[] var1 = RegionHelper2.EnumLC.values();

      for (int var2 = 0; var2 < CELLS.length; var2++) {
         for (int var3 = 0; var3 < CELLS[var2].length; var3++) {
            int[] var4 = CELLS[var2][var3];

            for (int var5 = var4[1]; var5 < var4[3]; var5++) {
               for (int var6 = var4[0]; var6 < var4[2]; var6++) {
                  k[var5 * 36 + var6] = var2 * 1000 + var3;
               }
            }

            var0.add(new RegionHelper2.RegionData(var1[var2], var3 + 1));
         }
      }

      b = Collections.unmodifiableList(var0);
   }

   public static enum EnumLC {
      EU_CENTRAL("EU Central", "EU-C", "eu central", -6304157),
      EU_WEST("EU West", "EU-W", "eu west", -16734621),
      EUROPE("Europe", "EUR", null, -3633936),
      NA_WEST("NA West", "NA-W", "west", -13668678),
      NA_EAST("NA East", "NA-E", "east", -11555350),
      ASIA("Asia", "Asia", "asia", -671166),
      OCEANIA("Oceania", "Oce", "oceania", -227325);

      public final String label;
      public final String tag;
      public final String rtp;
      public final int color;

      private EnumLC(String var3, String var4, String var5, int var6) {
         this.label = var3;
         this.tag = var4;
         this.rtp = var5;
         this.color = var6;
      }

      public boolean hasRtp() {
         return this.rtp != null;
      }

      public int size() {
         return RegionHelper2.CELLS[this.ordinal()].length;
      }
   }

   public record RegionData(RegionHelper2.EnumLC region, int number) {
      public String label() {
         return this.region.label + " " + this.number;
      }

      public int[] cells() {
         return RegionHelper2.CELLS[this.region.ordinal()][this.number - 1];
      }

      public double centerX() {
         int[] var1 = this.cells();
         return (var1[0] + var1[2]) / 2.0 * 12500.0 - 225000.0;
      }

      public double centerZ() {
         int[] var1 = this.cells();
         return (var1[1] + var1[3]) / 2.0 * 12500.0 - 225000.0;
      }
   }
}
