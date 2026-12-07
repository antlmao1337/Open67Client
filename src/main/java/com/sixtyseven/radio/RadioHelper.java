package com.sixtyseven.radio;

import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.function.Consumer;

final class RadioHelper extends FilterInputStream {
   private final int X;
   private final Consumer<String> b;
   private int k;

   RadioHelper(InputStream var1, int var2, Consumer<String> var3) {
      super(var1);
      this.X = var2;
      this.k = var2;
      this.b = var3;
   }

   @Override
   public int read() throws IOException {
      if (this.k == 0) {
         this.k();
      }

      int var1 = this.in.read();
      if (var1 >= 0) {
         this.k--;
      }

      return var1;
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      if (var3 == 0) {
         return 0;
      } else {
         if (this.k == 0) {
            this.k();
         }

         int var4 = this.in.read(var1, var2, Math.min(var3, this.k));
         if (var4 > 0) {
            this.k -= var4;
         }

         return var4;
      }
   }

   @Override
   public long skip(long var1) throws IOException {
      long var4 = 0L;

      while (var4 < var1 && this.read() >= 0) {
         var4++;
      }

      return var4;
   }

   @Override
   public int available() throws IOException {
      return Math.min(this.in.available(), this.k);
   }

   @Override
   public boolean markSupported() {
      return false;
   }

   private void k() throws IOException {
      int var1 = this.in.read();
      if (var1 < 0) {
         throw new EOFException();
      } else {
         this.k = this.X;
         if (var1 != 0) {
            byte[] var2 = this.in.readNBytes(var1 * 16);
            if (var2.length < var1 * 16) {
               throw new EOFException();
            } else {
               String var3 = title(var2);
               if (var3 != null) {
                  this.b.accept(var3);
               }
            }
         }
      }
   }

   static String title(byte[] var0) {
      String var1 = new String(var0, StandardCharsets.UTF_8);
      if (var1.indexOf(65533) >= 0) {
         var1 = new String(var0, StandardCharsets.ISO_8859_1);
      }

      int var2 = var1.indexOf("StreamTitle='");
      if (var2 < 0) {
         return null;
      } else {
         var2 += "StreamTitle='".length();
         int var3 = var1.indexOf("';", var2);
         if (var3 < 0) {
            var3 = var1.lastIndexOf(39);
         }

         return var3 < var2 ? null : clean(var1.substring(var2, var3));
      }
   }

   static String clean(String var0) {
      String var2 = var0.replace("&amp;", "&").trim();

      while (var2.startsWith("-")) {
         var2 = var2.substring(1).trim();
      }

      boolean var3 = var2.codePoints().anyMatch(Character::isLetterOrDigit);
      String var4 = var2.toLowerCase(Locale.ROOT);
      boolean var5 = var2.startsWith("<")
         || var4.equals("live")
         || var4.startsWith("now playing info")
         || var4.contains("azuracast")
         || var4.contains("url_get_listener");
      return var3 && !var5 ? var2 : "";
   }
}
