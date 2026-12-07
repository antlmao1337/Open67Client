package com.sixtyseven.discord;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DiscordConnectionEnded {
   private static final Logger D = LoggerFactory.getLogger("67client");
   private static final long h = 100L;
   private static final long b = 10000L;
   private static final long a = 60000L;
   private static final long k = 10000L;
   private static final long r = 5000L;
   private static final long K = 30000L;
   private final String B;
   private final int l;
   private volatile DiscordDetailsRecord O;
   private volatile DiscordConnectionEnded.EnumLC F = DiscordConnectionEnded.EnumLC.OFF;
   private Thread q;
   private String n;

   public DiscordConnectionEnded(String var1) {
      this(var1, 0);
   }

   public DiscordConnectionEnded(String var1, int var2) {
      this.B = var1;
      this.l = var2;
   }

   public DiscordConnectionEnded.EnumLC status() {
      return this.F;
   }

   public synchronized void m$0(DiscordDetailsRecord var1) {
      this.O = var1;
      if (this.q == null) {
         this.q = new Thread(this::k, "67client-discord");
         this.q.setDaemon(true);
         this.q.start();
      }
   }

   public synchronized void m$1() {
      this.O = null;
   }

   private void k() {
      while (true) {
         this.k(this.k_long());
         synchronized (this) {
            if (this.O == null) {
               this.F = DiscordConnectionEnded.EnumLC.OFF;
               this.q = null;
               return;
            }
         }
      }
   }

   private long k_long() {
      try {
         long var2;
         try (DiscordSentAFrameOf var1 = DiscordSentAFrameOf.open(this.l)) {
            if (var1 == null) {
               this.F = DiscordConnectionEnded.EnumLC.WAITING;
               return 10000L;
            }

            this.X(var1);
            this.F = DiscordConnectionEnded.EnumLC.CONNECTED;
            this.n = null;
            this.k(var1);
            var2 = 0L;
         }

         return var2;
      } catch (DiscordConnectionEnded.NestedLA var6) {
         this.F = DiscordConnectionEnded.EnumLC.REJECTED;
         this.k("Discord refused application ID " + this.B + ": " + var6.getMessage());
         return 60000L;
      } catch (RuntimeException | IOException var7) {
         this.F = DiscordConnectionEnded.EnumLC.WAITING;
         D.debug("Discord connection ended", (Throwable)var7);
         return 10000L;
      }
   }

   private void X(DiscordSentAFrameOf var1) throws IOException {
      JsonObject var3 = new JsonObject();
      var3.addProperty("v", 1);
      var3.addProperty("client_id", this.B);
      var1.write(0, var3.toString());
      long var4 = System.currentTimeMillis() + 10000L;

      while (System.currentTimeMillis() < var4) {
         DiscordSentAFrameOf.DataLE var6 = var1.poll();
         if (var6 == null) {
            X(100L);
         } else {
            if (var6.op() == 2) {
               throw new DiscordConnectionEnded.NestedLA(k(var6));
            }

            if (var6.op() == 3) {
               var1.write(4, var6.json());
            } else if (var6.op() == 1 && "READY".equals(k(var6, "evt"))) {
               return;
            }
         }
      }

      throw new IOException("Discord did not answer the handshake");
   }

   private void k(DiscordSentAFrameOf var1) throws IOException {
      DiscordDetailsRecord var3 = null;
      long var4 = 0L;

      while (true) {
         DiscordSentAFrameOf.DataLE var6 = var1.poll();

         while (var6 != null) {
            this.k(var1, var6);
            var6 = var1.poll();
            if (false) {
               break;
            }
         }

         DiscordDetailsRecord var9 = this.O;
         if (var9 == null) {
            this.k(var1, (DiscordDetailsRecord)null);
            return;
         }

         long var7 = System.currentTimeMillis();
         if (var4 == 0L || var7 - var4 >= 30000L || !var9.equals(var3) && var7 - var4 >= 5000L) {
            this.k(var1, var9);
            var3 = var9;
            var4 = var7;
         }

         X(100L);
      }
   }

   private void k(DiscordSentAFrameOf var1, DiscordSentAFrameOf.DataLE var2) throws IOException {
      switch (var2.op()) {
         case 1:
            if ("ERROR".equals(k(var2, "evt"))) {
               this.k("Discord refused the card: " + var2.json());
            }
            break;
         case 2:
            throw new IOException("Discord closed the connection: " + k(var2));
         case 3:
            var1.write(4, var2.json());
      }
   }

   private void k(DiscordSentAFrameOf var1, DiscordDetailsRecord var2) throws IOException {
      JsonObject var3 = new JsonObject();
      var3.addProperty("pid", ProcessHandle.current().pid());
      if (var2 != null) {
         var3.add("activity", var2.toJson());
      }

      JsonObject var4 = new JsonObject();
      var4.addProperty("cmd", "SET_ACTIVITY");
      var4.add("args", var3);
      var4.addProperty("nonce", UUID.randomUUID().toString());
      var1.write(1, var4.toString());
   }

   private void k(String var1) {
      if (!var1.equals(this.n)) {
         this.n = var1;
         D.warn(var1);
      }
   }

   private void k(long var1) {
      long var4 = System.currentTimeMillis() + var1;
      boolean var3 = false;

      while (this.O != null && System.currentTimeMillis() < var4) {
         X(100L);
         if (var3) {
            break;
         }
      }
   }

   private static void X(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var3) {
         Thread.currentThread().interrupt();
      }
   }

   private static String k(DiscordSentAFrameOf.DataLE var0, String var1) {
      JsonElement var2 = JsonParser.parseString(var0.json()).getAsJsonObject().get(var1);
      return var2 != null && var2.isJsonPrimitive() ? var2.getAsString() : null;
   }

   private static String k(DiscordSentAFrameOf.DataLE var0) {
      try {
         return k(var0, "code") + " " + k(var0, "message");
      } catch (RuntimeException var2) {
         return var0.json();
      }
   }

   public static enum EnumLC {
      OFF,
      WAITING,
      CONNECTED,
      REJECTED;
   }

   private static final class NestedLA extends IOException {
      NestedLA(String var1) {
         super(var1);
      }
   }
}
