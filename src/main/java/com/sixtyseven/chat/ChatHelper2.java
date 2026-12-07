package com.sixtyseven.chat;

import com.sixtyseven.profile.ChooseAProfilePicture;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public final class ChatHelper2 implements ChatInterface {
   private List<ChatInterface.NameData> k = List.of();

   @Override
   public ChatInterface.EnumLB state() {
      return ChatInterface.EnumLB.OFFLINE;
   }

   @Override
   public boolean preview() {
      return true;
   }

   @Override
   public int online() {
      return -1;
   }

   @Override
   public List<ChatInterface.NameData> people() {
      var var1 = new ArrayList<>(this.k);
      if (ChooseAProfilePicture.m$4()
         && var1.stream().noneMatch(var0 -> var0.name().equalsIgnoreCase(ChooseAProfilePicture.name()))) {
         var1.add(new ChatInterface.NameData(ChooseAProfilePicture.name(), null));
      }

      var1.sort(Comparator.comparing(ChatInterface.NameData::name, String.CASE_INSENSITIVE_ORDER));
      return var1;
   }

   void m$0(List<ChatInterface.NameData> var1) {
      this.k = List.copyOf(var1);
   }

   @Override
   public void send(ChatHelper var1) {
      var1.state = ChatHelper.EnumLA.LOCAL;
   }

   @Override
   public CompletableFuture<String> link(String var1) {
      return CompletableFuture.failedFuture(new IllegalStateException("The offline preview can't connect accounts"));
   }
}
