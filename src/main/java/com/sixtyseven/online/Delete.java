package com.sixtyseven.online;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.cloud.CloudHelper;
import com.sixtyseven.cloud.CloudInterface;
import com.sixtyseven.cloud.VarIntTooLong;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import net.minecraft.client.MinecraftClient;
import org.jspecify.annotations.Nullable;

public final class Delete implements CloudInterface {
   private final UserAgent client;
   private @Nullable String etag;
   private List<CloudHelper> last = List.of();

   public Delete(UserAgent var1) {
      this.client = var1;
   }

   @Override
   public boolean online() {
      return this.client.status() == UserAgent.EnumLF.SIGNED_IN;
   }

   @Override
   public int publishLimit() {
      return this.client.publishLimit();
   }

   @Override
   public CompletableFuture<List<CloudHelper>> fetch() {
      return this.client.m$0("GET", "/v1/community/listings", null, this.etag).thenApply(var1 -> {
         if (var1.status() == 304) {
            return k(this.last);
         } else {
            JsonObject var3 = var1.object();
            ArrayList var4 = new ArrayList();

            for (JsonElement var6 : var3.getAsJsonArray("listings")) {
               var4.add(k(var6.getAsJsonObject(), new CloudHelper()));
            }

            if (var3.has("icons") && var3.get("icons").isJsonObject()) {
               JsonObject var7 = var3.getAsJsonObject("icons");
               MinecraftClient.getInstance().execute(() -> var7.entrySet().forEach(var0x -> {
                  if (var0x.getValue().isJsonPrimitive()) {
                     VarIntTooLong.m$1(var0x.getKey(), var0x.getValue().getAsString());
                  }
               }));
            }

            this.last = var4;
            this.etag = var1.etag();
            return k(var4);
         }
      });
   }

   private static List<CloudHelper> k(List<CloudHelper> var0) {
      ArrayList var1 = new ArrayList(var0.size());
      var0.forEach(var1x -> var1.add(var1x.m$0()));
      return var1;
   }

   private static CloudHelper k(JsonObject var0, CloudHelper var1) {
      var1.id = var0.get("id").getAsString();
      var1.code = k(var0, "code");
      var1.name = k(var0, "name");
      var1.description = k(var0, "description");
      var1.author = k(var0, "author");
      var1.server = k(var0, "server");
      var1.likes = var0.has("likes") ? var0.get("likes").getAsInt() : 0;
      var1.uses = var0.has("uses") ? var0.get("uses").getAsInt() : 0;
      var1.updated = var0.has("updated") ? var0.get("updated").getAsLong() : 0L;
      JsonObject var3 = new JsonObject();
      if (var0.has("modules") && var0.get("modules").isJsonArray()) {
         for (JsonElement var5 : var0.getAsJsonArray("modules")) {
            JsonObject var6 = new JsonObject();
            var6.addProperty("enabled", true);
            var3.add(var5.getAsString(), var6);
            if (false) {
               break;
            }
         }
      }

      JsonObject var7 = new JsonObject();
      var7.add("modules", var3);
      var1.config = var7;
      var1.partial = true;
      return var1;
   }

   private static String k(JsonObject var0, String var1) {
      String var2 = UserAgent.text(var0, var1);
      return var2 == null ? "" : var2;
   }

   private static @Nullable Throwable k(@Nullable Throwable var0) {
      return var0 instanceof CompletionException && var0.getCause() != null ? var0.getCause() : var0;
   }

   @Override
   public CompletableFuture<CloudHelper> publish(CloudHelper var1) {
      return this.k(var1, var1.id)
         .handle(
            (var2, var3) -> {
               if (var2 != null) {
                  return CompletableFuture.completedFuture(var2);
               } else {
                  return k(var3) instanceof UserAgent.NestedLD var4 && var4.status == 404
                     ? this.k(var1, "")
                     : CompletableFuture.failedFuture(k(var3));
               }
            }
         )
         .thenCompose(var0 -> (CompletionStage<UserAgent.StatusData>)var0)
         .handle(
            (var1x, var2) -> {
               if (var1x == null) {
                  if (k(var2) instanceof UserAgent.NestedLD var5
                     && var5.status == 409
                     && var5.body != null
                     && "limit".equals(UserAgent.text(var5.body, "error"))) {
                     throw new CloudInterface.NestedLD();
                  } else {
                     throw new CompletionException(k(var2));
                  }
               } else {
                  CloudHelper var3 = var1.m$0();
                  k(var1x.object(), var3);
                  var3.config = var1.config;
                  var3.partial = false;
                  String var4 = UserAgent.text(var1x.object(), "serverIcon");
                  if (var4 != null) {
                     MinecraftClient.getInstance().execute(() -> VarIntTooLong.m$1(var3.server, var4));
                  }

                  return var3;
               }
            }
         );
   }

   private CompletableFuture<UserAgent.StatusData> k(CloudHelper var1, String var2) {
      JsonObject var3 = new JsonObject();
      if (var2 != null && !var2.isEmpty()) {
         var3.addProperty("id", var2);
      }

      var3.addProperty("name", var1.name);
      var3.addProperty("description", var1.description);
      var3.addProperty("server", var1.server);
      var3.add("config", var1.config);
      return this.client.m$0("POST", "/v1/community/listings", var3);
   }

   @Override
   public CompletableFuture<Boolean> unpublish(String var1) {
      return this.client
         .m$0("DELETE", "/v1/community/listings/" + UserAgent.m$4(var1), null)
         .handle((var0, var1x) -> var0 != null);
   }

   @Override
   public void like(String var1, boolean var2) {
      JsonObject var3 = new JsonObject();
      var3.addProperty("on", var2);
      this.k(this.client.m$0("PUT", "/v1/community/listings/" + UserAgent.m$4(var1) + "/like", var3), "heart");
   }

   @Override
   public void used(String var1) {
      this.k(
         this.client.m$0("POST", "/v1/community/listings/" + UserAgent.m$4(var1) + "/used", new JsonObject()), "use"
      );
   }

   private void k(CompletableFuture<?> var1, String var2) {
      var1.exceptionally(var1x -> {
         SixtysevenHelper.LOG.debug("Could not send {}: {}", var2, var1x.toString());
         return null;
      });
   }

   @Override
   public CompletableFuture<JsonObject> config(String var1) {
      return this.client
         .m$0("GET", "/v1/community/listings/" + UserAgent.m$4(var1) + "/config", null)
         .thenApply(var0 -> var0.object().getAsJsonObject("config"));
   }

   @Override
   public CompletableFuture<CloudInterface.@Nullable LikedData> mine() {
      return this.client
         .m$0("GET", "/v1/community/me", null)
         .thenApply(
            var0 -> {
               JsonObject var1 = var0.object();
               return new CloudInterface.LikedData(
                  k(var1.getAsJsonArray("liked")), k(var1.getAsJsonArray("published")), UserAgent.text(var1, "author")
               );
            }
         );
   }

   private static List<String> k(JsonArray var0) {
      ArrayList var1 = new ArrayList(var0.size());
      var0.forEach(var1x -> var1.add(var1x.getAsString()));
      return var1;
   }

   @Override
   public CompletableFuture<String> share(@Nullable String var1, String var2, JsonObject var3) {
      JsonObject var4 = new JsonObject();
      if (var1 != null) {
         var4.addProperty("code", var1);
      }

      var4.addProperty("name", var2);
      var4.add("config", var3);
      return this.client.m$0("POST", "/v1/codes", var4).thenApply(var0 -> var0.object().get("code").getAsString());
   }

   @Override
   public CompletableFuture<CloudInterface.@Nullable CodeData> byCode(String var1) {
      return this.client
         .m$0("GET", "/v1/codes/" + UserAgent.m$4(var1), null)
         .handle(
            (var0, var1x) -> {
               if (var0 == null) {
                  if (k(var1x) instanceof UserAgent.NestedLD var4 && var4.status == 404) {
                     return null;
                  } else {
                     throw new CompletionException(k(var1x));
                  }
               } else {
                  JsonObject var2 = var0.object();
                  return new CloudInterface.CodeData(
                     var2.get("code").getAsString(),
                     k(var2, "name"),
                     k(var2, "author"),
                     var2.getAsJsonObject("config"),
                     UserAgent.text(var2, "listing")
                  );
               }
            }
         );
   }

   @Override
   public void revoke(String var1) {
      this.k(this.client.m$0("DELETE", "/v1/codes/" + UserAgent.m$4(var1), null), "code removal");
   }
}
