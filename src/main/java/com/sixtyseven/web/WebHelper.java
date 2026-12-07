package com.sixtyseven.web;

final class WebHelper {
   private WebHelper() {
   }

   static int m$1(int var0) {
      if (var0 >= 65 && var0 <= 90) {
         return 65 + (var0 - 65);
      } else if (var0 >= 48 && var0 <= 57) {
         return 48 + (var0 - 48);
      } else if (var0 >= 290 && var0 <= 301) {
         return 112 + (var0 - 290);
      } else if (var0 >= 320 && var0 <= 329) {
         return 96 + (var0 - 320);
      } else {
         return switch (var0) {
            case 32 -> 32;
            case 39 -> 222;
            case 44 -> 44;
            case 45 -> 45;
            case 46 -> 46;
            case 47 -> 47;
            case 59 -> 59;
            case 61 -> 61;
            case 91 -> 91;
            case 92 -> 92;
            case 93 -> 93;
            case 96 -> 192;
            case 256 -> 27;
            case 257, 335 -> 10;
            case 258 -> 9;
            case 259 -> 8;
            case 260 -> 155;
            case 261 -> 127;
            case 262 -> 39;
            case 263 -> 37;
            case 264 -> 40;
            case 265 -> 38;
            case 266 -> 33;
            case 267 -> 34;
            case 268 -> 36;
            case 269 -> 35;
            case 280 -> 20;
            case 281 -> 145;
            case 282 -> 144;
            case 283 -> 154;
            case 284 -> 19;
            case 330 -> 110;
            case 331 -> 111;
            case 332 -> 106;
            case 333 -> 109;
            case 334 -> 107;
            case 336 -> 61;
            case 340, 344 -> 16;
            case 341, 345 -> 17;
            case 342, 346 -> 18;
            case 343, 347 -> 157;
            case 348 -> 525;
            default -> 0;
         };
      }
   }

   static int m$0(int var0, int var1) {
      int var2 = var1;
      if ((var0 & 1) != 0) {
         var2 = var1 | 64;
      }

      if ((var0 & 2) != 0) {
         var2 |= 128;
      }

      if ((var0 & 4) != 0) {
         var2 |= 512;
      }

      if ((var0 & 8) != 0) {
         var2 |= 256;
      }

      return var2;
   }
}
