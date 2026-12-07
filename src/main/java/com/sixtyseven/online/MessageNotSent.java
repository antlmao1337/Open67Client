package com.sixtyseven.online;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.chat.ChatHelper;
import com.sixtyseven.chat.ChatHelper3;
import com.sixtyseven.chat.ChatInterface;
import com.sixtyseven.chat.PickANameFirst;
import com.sixtyseven.ui.components.ComponentsHelper5;
import java.net.http.WebSocket;
import java.net.http.WebSocketHandshakeException;
import java.net.http.WebSocket.Listener;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import org.jspecify.annotations.Nullable;

public final class MessageNotSent implements ChatInterface {
   private static final int CLOSE_BANNED = 4003;
   private static final long PING_MS = 25000L;
   private static final long SILENCE_MS = 70000L;
   private static final long ACK_MS = 12000L;
   private static final long RETRY_MIN_MS = 2000L;
   private static final long RETRY_MAX_MS = 60000L;
   private final UserAgent client;
   private final Map<String, Long> waiting = new HashMap<>();
   private volatile ChatInterface.EnumLB state = ChatInterface.EnumLB.CONNECTING;
   private volatile int online = -1;
   private volatile int generation;
   private volatile @Nullable WebSocket socket;
   private volatile long lastHeard;
   private CompletableFuture<?> sending = CompletableFuture.completedFuture(null);
   private @Nullable ScheduledFuture<?> retry;
   private @Nullable ScheduledFuture<?> watchdog;
   private int attempts;
   private boolean stopped;
   private final Map<String, ChatInterface.NameData> people = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
   private final Consumer<String> linked;
   private final BiConsumer<String, Boolean> updateName;

   public MessageNotSent(UserAgent var1, Consumer<String> var2, BiConsumer<String, Boolean> var3) {
      this.linked = var2;
      this.updateName = var3;
      this.client = var1;
   }

   @Override
   public ChatInterface.EnumLB state() {
      return this.state;
   }

   @Override
   public int online() {
      return this.state == ChatInterface.EnumLB.ONLINE ? this.online : -1;
   }

   @Override
   public String offlineReason() {
      return switch (this.client.status()) {
         case NO_ACCOUNT -> "The chat needs a Minecraft account Mojang knows. Sign in through the launcher.";
         case BANNED -> "This account was removed from the 67client chat.";
         default -> "Can't reach the chat server. Trying again…";
      };
   }

   public synchronized void m$0() {
   }

   public synchronized void m$1() {
      this.stopped = true;
      this.X();
      this.k();
   }

   private void X() {
      if (this.retry != null) {
         this.retry.cancel(false);
         this.retry = null;
      }

      if (this.watchdog != null) {
         this.watchdog.cancel(false);
         this.watchdog = null;
      }
   }

   private void k() {
      this.generation++;
      WebSocket var1 = this.socket;
      this.socket = null;
      if (var1 != null) {
         var1.abort();
      }
   }

   private synchronized void a() {
      int var1 = ++this.generation;
      this.client
         .m$5()
         .thenCompose(
            var2 -> this.client
               .http()
               .newWebSocketBuilder()
               .connectTimeout(Duration.ofSeconds(15L))
               .header("Authorization", "Bearer " + var2.token())
               .header("User-Agent", this.client.m$8())
               .buildAsync(this.client.m$1(), new MessageNotSent.NestedLB(var1))
               .whenComplete(
                  (var2x, var3) -> {
                     if ((var3 instanceof CompletionException && var3.getCause() != null ? var3.getCause() : var3) instanceof WebSocketHandshakeException var5
                        && var5.getResponse().statusCode() == 401) {
                        this.client.m$2(var2);
                     }
                  }
               )
         )
         .whenComplete((var2, var3) -> this.k(var1, var2, var3));
   }

   private synchronized void k(int var1, @Nullable WebSocket var2, @Nullable Throwable var3) {
      if (var1 != this.generation) {
         if (var2 != null) {
            var2.abort();
         }
      } else if (var2 == null) {
         this.X(var1);
      } else {
         this.socket = var2;
         this.lastHeard = System.currentTimeMillis();
         this.watchdog = this.client
            .m$3()
            .scheduleAtFixedRate(() -> this.k(var1), 25000L, 25000L, TimeUnit.MILLISECONDS);
      }
   }

   private synchronized void X(int var1) {
      if (var1 == this.generation && !this.stopped) {
         this.X();
         this.socket = null;
         this.attempts++;
         this.k(this.attempts >= 2 ? ChatInterface.EnumLB.OFFLINE : ChatInterface.EnumLB.CONNECTING);
         MinecraftClient.getInstance().execute(this::l);
         if (this.client.status() != UserAgent.EnumLF.BANNED) {
            long var2 = Math.min(60000L, 2000L << Math.min(this.attempts - 1, 8));
            this.retry = this.client
               .m$3()
               .schedule(this::a, var2 + (long)(Math.random() * var2 * 0.3), TimeUnit.MILLISECONDS);
         }
      }
   }

   private void k(ChatInterface.EnumLB var1) {
      if (this.state != var1) {
         this.state = var1;
         MinecraftClient.getInstance().execute(ChatHelper3::m$0);
      }
   }

   private void k(int var1) {
      if (var1 == this.generation) {
         WebSocket var2 = this.socket;
         if (var2 != null) {
            if (System.currentTimeMillis() - this.lastHeard > 70000L) {
               var2.abort();
               this.X(var1);
            } else {
               this.k("{\"t\":\"ping\"}");
               MinecraftClient.getInstance().execute(this::b);
            }
         }
      }
   }

   private synchronized void k(String var1) {
      WebSocket var2 = this.socket;
      if (var2 != null) {
         this.sending = this.sending
            .<Object>handle((var0, var1x) -> null)
            .thenCompose(var2x -> var2.sendText(var1, true));
      }
   }

   @Override
   public void send(ChatHelper var1) {
      if (this.socket != null && this.state == ChatInterface.EnumLB.ONLINE) {
         JsonObject var2 = new JsonObject();
         var2.addProperty("t", "send");
         var2.addProperty("id", var1.id);
         var2.addProperty("text", var1.text);
         if (var1.attachment != null) {
            var2.add("attachment", OnlineHelper.m$1(var1.attachment));
         }

         this.waiting.put(var1.id, System.currentTimeMillis());
         this.k(var2.toString());
      } else {
         ChatHelper3.m$2(var1.id);
      }
   }

   private void l() {
      var var1 = new ArrayList<>(this.waiting.keySet());
      this.waiting.clear();
      var1.forEach(ChatHelper3::m$2);
   }

   private void b() {
      long var2 = System.currentTimeMillis();

      for (String var5 : new ArrayList<>(this.waiting.keySet())) {
         if (var2 - this.waiting.get(var5) > 12000L) {
            this.waiting.remove(var5);
            ChatHelper3.m$2(var5);
         }
      }
   }

   @Override
   public CompletableFuture<String> link(String var1) {
      CompletableFuture var2 = new CompletableFuture();
      JsonObject var3 = new JsonObject();
      var3.addProperty("code", var1);
      this.client
         .m$0("POST", "/v1/me/link", var3)
         .whenComplete(
            (var2x, var3x) -> MinecraftClient.getInstance()
               .execute(
                  () -> {
                     String var4 = var2x == null ? null : UserAgent.text(var2x.object(), "name");
                     if (var4 != null) {
                        this.linked.accept(var4);
                        var2.complete(var4);
                     } else {
                        Throwable var5 = var3x instanceof CompletionException && var3x.getCause() != null
                           ? var3x.getCause()
                           : var3x;
                        String var6 = var5 instanceof UserAgent.NestedLD var8 && var8.message() != null
                           ? var8.message()
                           : (
                              var5 instanceof UserAgent.NestedLD var7 && var7.status == 429
                                 ? "Too many tries. Wait a few minutes"
                                 : "Can't reach the 67client servers. Try again in a moment"
                           );
                        var2.completeExceptionally(new IllegalStateException(var6));
                     }
                  }
               )
         );
      return var2;
   }

   @Override
   public List<ChatInterface.NameData> people() {
      return new ArrayList<>(this.people.values());
   }

   private void X(String var1) {
      JsonObject var2;
      try {
         JsonElement var3 = JsonParser.parseString(var1);
         if (!var3.isJsonObject()) {
            return;
         }

         var2 = var3.getAsJsonObject();
      } catch (RuntimeException var4) {
         SixtysevenHelper.LOG.debug("Unreadable chat message: {}", var4.toString());
         return;
      }

      String var5 = UserAgent.text(var2, "t");
      if (var5 != null) {
         MinecraftClient.getInstance().execute(() -> {
            try {
               this.k(var5, var2);
            } catch (RuntimeException var4x) {
               SixtysevenHelper.LOG.warn("Bad \"{}\" from the chat server: {}", var5, var4x.toString());
            }
         });
      }
   }

   private void k(String var1, JsonObject var2) {
      switch (var1) {
         case "hello":
            this.attempts = 0;
            this.online = var2.get("online").getAsInt();
            this.updateName.accept(UserAgent.text(var2, "name"), false);
            this.people.clear();
            if (var2.has("people") && var2.get("people").isJsonArray()) {
               this.k(var2.getAsJsonArray("people"));
            }

            ArrayList var15 = new ArrayList();

            for (JsonElement var9 : var2.getAsJsonArray("history")) {
               ChatHelper var10 = k(var9.getAsJsonObject());
               if (var10 != null) {
                  var15.add(var10);
               }
            }

            ChatHelper3.history(var15);
            this.k(ChatInterface.EnumLB.ONLINE);
            break;
         case "msg":
            ChatHelper var14 = k(var2);
            if (var14 != null) {
               ChatHelper3.m$e(var14);
            }
            break;
         case "ack":
            String var12 = var2.get("id").getAsString();
            this.waiting.remove(var12);
            ChatHelper3.m$1(var12);
            break;
         case "nack":
            String var13 = var2.get("id").getAsString();
            this.waiting.remove(var13);
            ChatHelper3.m$2(var13);
            String var16 = UserAgent.text(var2, "message");
            if (var16 != null) {
               ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.BAD, 57747, "Message not sent", var16);
            }
            break;
         case "online":
            this.online = var2.get("n").getAsInt();
            if (var2.has("gone") && var2.get("gone").isJsonArray()) {
               for (JsonElement var7 : var2.getAsJsonArray("gone")) {
                  this.people.remove(var7.getAsString());
               }
            }

            if (var2.has("add") && var2.get("add").isJsonArray()) {
               this.k(var2.getAsJsonArray("add"));
            }

            ChatHelper3.m$0();
            break;
         case "delete":
            ChatHelper3.m$f(var2.get("id").getAsString());
            break;
         case "purge":
            String var6 = UserAgent.text(var2, "sender");
            if (var6 != null) {
               ChatHelper3.purge(var6);
            }
            break;
         case "you":
            this.updateName.accept(UserAgent.text(var2, "name"), true);
      }
   }

   private void k(JsonArray var1) {
      for (JsonElement var4 : var1) {
         if (var4.isJsonObject()) {
            JsonObject var5 = var4.getAsJsonObject();
            String var6 = UserAgent.text(var5, "name");
            if (var6 != null
               && PickANameFirst.m$2(var6).name().equals(var6)
               && var6.codePointCount(0, var6.length()) <= 16) {
               this.people.put(var6, new ChatInterface.NameData(var6, UserAgent.text(var5, "role")));
            }
         }
      }
   }

   private static @Nullable ChatHelper k(JsonObject var0) {
      String var1 = UserAgent.text(var0, "id");
      String var2 = UserAgent.text(var0, "sender");
      if (var1 != null && var2 != null) {
         String var3 = UserAgent.text(var0, "text");
         boolean var4 = var0.has("mine") && var0.get("mine").getAsBoolean();
         return new ChatHelper(
            var1,
            var2,
            UserAgent.text(var0, "role"),
            var3 == null ? "" : var3,
            var0.get("time").getAsLong(),
            OnlineHelper.m$0(var0.get("attachment")),
            var4,
            ChatHelper.EnumLA.SENT
         );
      } else {
         return null;
      }
   }

   private final class NestedLB implements Listener {
      private final int mine;
      private final StringBuilder buffer = new StringBuilder();

      NestedLB(int var2) {
         this.mine = var2;
      }

      @Override
      public void onOpen(WebSocket var1) {
         var1.request(1L);
      }

      @Override
      public @Nullable CompletionStage<?> onText(WebSocket var1, CharSequence var2, boolean var3) {
         if (this.mine == MessageNotSent.this.generation) {
            MessageNotSent.this.lastHeard = System.currentTimeMillis();
            this.buffer.append(var2);
            if (var3) {
               String var4 = this.buffer.toString();
               this.buffer.setLength(0);
               MessageNotSent.this.X(var4);
            }
         }

         var1.request(1L);
         return null;
      }

      @Override
      public @Nullable CompletionStage<?> onPing(WebSocket var1, ByteBuffer var2) {
         MessageNotSent.this.lastHeard = System.currentTimeMillis();
         var1.request(1L);
         return null;
      }

      @Override
      public @Nullable CompletionStage<?> onClose(WebSocket var1, int var2, String var3) {
         if (var2 == 4003) {
            MessageNotSent.this.client.m$7();
         }

         MessageNotSent.this.X(this.mine);
         return null;
      }

      @Override
      public void onError(WebSocket var1, Throwable var2) {
         SixtysevenHelper.LOG.debug("Chat connection dropped: {}", var2.toString());
         MessageNotSent.this.X(this.mine);
      }
   }
}
