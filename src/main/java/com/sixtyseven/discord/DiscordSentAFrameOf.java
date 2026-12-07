package com.sixtyseven.discord;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.locks.LockSupport;

final class DiscordSentAFrameOf implements Closeable {
   static final int HANDSHAKE = 0;
   static final int FRAME = 1;
   static final int CLOSE = 2;
   static final int PING = 3;
   static final int PONG = 4;
   private static final int a = 10;
   private static final int B = 8;
   private static final int b = 1048576;
   private final DiscordSentAFrameOf.CallbackLB X;
   private byte[] k = new byte[4096];
   private int l;

   DiscordSentAFrameOf(DiscordSentAFrameOf.CallbackLB var1) {
      this.X = var1;
   }

   static DiscordSentAFrameOf open(int var0) {
      boolean var2 = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("windows");

      for (int var3 = var0; var3 < 10; var3++) {
         DiscordSentAFrameOf.CallbackLB var4 = var2
            ? DiscordSentAFrameOf.NestedLD.tryOpen(var3)
            : DiscordSentAFrameOf.NestedLC.tryOpen(var3);
         if (var4 != null) {
            return new DiscordSentAFrameOf(var4);
         }
      }

      return null;
   }

   void write(int var1, String var2) throws IOException {
      byte[] var4 = var2.getBytes(StandardCharsets.UTF_8);
      ByteBuffer var5 = ByteBuffer.allocate(8 + var4.length).order(ByteOrder.LITTLE_ENDIAN);
      var5.putInt(var1).putInt(var4.length).put(var4);
      this.X.write(var5.array());
   }

   DiscordSentAFrameOf.DataLE poll() throws IOException {
      while (true) {
         DiscordSentAFrameOf.DataLE var1 = this.k();
         if (var1 != null) {
            return var1;
         }

         int var2 = this.X.read(this.k, this.l, this.k.length - this.l);
         if (var2 <= 0) {
            return null;
         }

         this.l += var2;
      }
   }

   private DiscordSentAFrameOf.DataLE k() throws IOException {
      if (this.l < 8) {
         return null;
      } else {
         ByteBuffer var1 = ByteBuffer.wrap(this.k, 0, 8).order(ByteOrder.LITTLE_ENDIAN);
         int var2 = var1.getInt();
         int var3 = var1.getInt();
         if (var3 >= 0 && var3 <= 1048576) {
            int var4 = 8 + var3;
            if (var4 > this.k.length) {
               this.k = Arrays.copyOf(this.k, var4);
            }

            if (this.l < var4) {
               return null;
            } else {
               String var5 = new String(this.k, 8, var3, StandardCharsets.UTF_8);
               System.arraycopy(this.k, var4, this.k, 0, this.l - var4);
               this.l -= var4;
               return new DiscordSentAFrameOf.DataLE(var2, var5);
            }
         } else {
            throw new IOException("Discord sent a frame of " + var3 + " bytes");
         }
      }
   }

   @Override
   public void close() throws IOException {
      this.X.close();
   }

   interface CallbackLB extends Closeable {
      int read(byte[] var1, int var2, int var3) throws IOException;

      void write(byte[] var1) throws IOException;
   }

   record DataLE(int op, String json) {
   }

   static final class NestedLC implements DiscordSentAFrameOf.CallbackLB {
      private final SocketChannel k;

      NestedLC(Path var1) throws IOException {
         this.k = SocketChannel.open(UnixDomainSocketAddress.of(var1));
         this.k.configureBlocking(false);
      }

      static DiscordSentAFrameOf.CallbackLB tryOpen(int var0) {
         for (String var3 : k()) {
            Path var4 = Path.of(var3, "discord-ipc-" + var0);
            if (Files.exists(var4)) {
               try {
                  return new DiscordSentAFrameOf.NestedLC(var4);
               } catch (IOException var6) {
               }
            }
         }

         return null;
      }

      private static List<String> k() {
         ArrayList var1 = new ArrayList();
         String var2 = System.getenv("XDG_RUNTIME_DIR");
         if (var2 != null) {
            var1.add(var2);
            var1.add(var2 + "/app/com.discordapp.Discord");
            var1.add(var2 + "/snap.discord");
         }

         Iterator var3 = List.of("TMPDIR", "TMP", "TEMP").iterator();

         while (true) {
            if (!var3.hasNext()) {
               var1.add("/tmp");
               break;
            }

            String var4 = (String)var3.next();
            String var5 = System.getenv(var4);
            if (false) {
               break;
            }

            if (var5 != null) {
               var1.add(var5);
            }
         }

         return var1;
      }

      @Override
      public int read(byte[] var1, int var2, int var3) throws IOException {
         int var4 = this.k.read(ByteBuffer.wrap(var1, var2, var3));
         if (var4 < 0) {
            throw new EOFException("Discord closed the socket");
         } else {
            return var4;
         }
      }

      @Override
      public void write(byte[] var1) throws IOException {
         ByteBuffer var3 = ByteBuffer.wrap(var1);

         while (var3.hasRemaining()) {
            if (this.k.write(var3) == 0) {
               LockSupport.parkNanos(10000000L);
            }
         }
      }

      @Override
      public void close() throws IOException {
         this.k.close();
      }
   }

   private static final class NestedLD implements DiscordSentAFrameOf.CallbackLB {
      private final RandomAccessFile k;
      private final FileInputStream X;

      private NestedLD(RandomAccessFile var1) throws IOException {
         this.k = var1;
         this.X = new FileInputStream(var1.getFD());
      }

      static DiscordSentAFrameOf.CallbackLB tryOpen(int var0) {
         try {
            return new DiscordSentAFrameOf.NestedLD(new RandomAccessFile("\\\\.\\pipe\\discord-ipc-" + var0, "rw"));
         } catch (IOException var2) {
            return null;
         }
      }

      @Override
      public int read(byte[] var1, int var2, int var3) throws IOException {
         int var4 = this.X.available();
         return var4 <= 0 ? 0 : this.k.read(var1, var2, Math.min(var4, var3));
      }

      @Override
      public void write(byte[] var1) throws IOException {
         this.k.write(var1);
      }

      @Override
      public void close() throws IOException {
         this.k.close();
      }
   }
}
