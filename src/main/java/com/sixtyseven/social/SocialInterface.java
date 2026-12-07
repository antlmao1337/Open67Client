package com.sixtyseven.social;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public interface SocialInterface {
   SocialInterface OFFLINE = new SocialInterface() {
      @Override
      public boolean online() {
         return false;
      }

      @Override
      public CompletableFuture<Optional<String>> lookup(String var1) {
         return CompletableFuture.completedFuture(Optional.empty());
      }

      @Override
      public void friendAdded(SocialHelper2 var1) {
      }

      @Override
      public void friendRemoved(SocialHelper2 var1) {
      }
   };

   boolean online();

   CompletableFuture<Optional<String>> lookup(String var1);

   void friendAdded(SocialHelper2 var1);

   void friendRemoved(SocialHelper2 var1);
}
