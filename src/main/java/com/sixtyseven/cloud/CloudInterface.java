package com.sixtyseven.cloud;

import com.google.gson.JsonObject;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.jspecify.annotations.Nullable;

public interface CloudInterface {
   boolean online();

   default boolean preview() {
      return false;
   }

   int publishLimit();

   CompletableFuture<List<CloudHelper>> fetch();

   CompletableFuture<CloudHelper> publish(CloudHelper var1);

   CompletableFuture<Boolean> unpublish(String var1);

   void like(String var1, boolean var2);

   void used(String var1);

   CompletableFuture<JsonObject> config(String var1);

   CompletableFuture<CloudInterface.@Nullable LikedData> mine();

   CompletableFuture<String> share(@Nullable String var1, String var2, JsonObject var3);

   CompletableFuture<CloudInterface.@Nullable CodeData> byCode(String var1);

   void revoke(String var1);

   public record CodeData(String code, String name, String author, JsonObject config, @Nullable String listing) {
   }

   public record LikedData(List<String> liked, List<String> published, @Nullable String author) {
   }

   public static final class NestedLD extends RuntimeException {
      public NestedLD() {
         super("publish limit reached");
      }
   }
}
