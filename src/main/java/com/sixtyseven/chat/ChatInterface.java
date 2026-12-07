package com.sixtyseven.chat;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.jspecify.annotations.Nullable;

public interface ChatInterface {
   String a = "Can't reach the chat server. Trying again\u2026";

   ChatInterface.EnumLB state();

   default boolean preview() {
      return false;
   }

   default String offlineReason() {
      return a;
   }

   int online();

   default List<ChatInterface.NameData> people() {
      return List.of();
   }

   void send(ChatHelper var1);

   CompletableFuture<String> link(String var1);

   public static enum EnumLB {
      OFFLINE,
      CONNECTING,
      ONLINE;
   }

   public record NameData(String name, @Nullable String role) {
   }
}
