package com.sixtyseven.online;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.social.Singleplayer;
import com.sixtyseven.social.SocialHelper2;
import com.sixtyseven.social.SocialInterface;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.components.ComponentsHelper5;
import java.util.ArrayList;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import net.minecraft.client.MinecraftClient;

public final class Put implements SocialInterface {
   private final UserAgent client;

   public Put(UserAgent var1) {
      this.client = var1;
   }

   @Override
   public boolean online() {
      return this.client.status() == UserAgent.EnumLF.SIGNED_IN;
   }

   @Override
   public CompletableFuture<Optional<String>> lookup(String var1) {
      return this.client
         .m$0("GET", "/v1/names/" + UserAgent.m$4(var1), null)
         .handle(
            (var0, var1x) -> var0 == null
               ? Optional.empty()
               : Optional.ofNullable(UserAgent.text(var0.object(), "name"))
         );
   }

   @Override
   public void friendAdded(SocialHelper2 var1) {
      if (var1.account()) {
         this.client
            .m$0("PUT", "/v1/friends/" + UserAgent.m$4(var1.name), null)
            .whenComplete(
               (var2, var3) -> MinecraftClient.getInstance()
                  .execute(
                     () -> {
                        if (Singleplayer.accounts() == this) {
                           if (var2 != null) {
                              String var6 = UserAgent.text(var2.object(), "name");
                              Singleplayer.m$2(var1, var6 == null ? var1.name : var6);
                           } else {
                              if ((
                                    var3 instanceof CompletionException && var3.getCause() != null
                                       ? var3.getCause()
                                       : var3
                                 ) instanceof UserAgent.NestedLD var5
                                 && var5.status == 404) {
                                 Singleplayer.m$a(var1);
                                 UiHelper.m$0(UiHelper.EnumLA.ERROR);
                                 ComponentsHelper5.m$1(
                                    ComponentsHelper5.EnumLB.BAD,
                                    57747,
                                    "Nobody is called " + var1.name,
                                    "Check the spelling of their 67client name"
                                 );
                              }
                           }
                        }
                     }
                  )
            );
      }
   }

   @Override
   public void friendRemoved(SocialHelper2 var1) {
      if (var1.account()) {
         this.client.m$0("DELETE", "/v1/friends/" + UserAgent.m$4(var1.name), null).exceptionally(var0 -> {
            SixtysevenHelper.LOG.debug("Could not remove a friend on the server: {}", var0.toString());
            return null;
         });
      }
   }

   public void m$0() {
      JsonArray var2 = new JsonArray();

      for (SocialHelper2 var4 : Singleplayer.m$1()) {
         if (var4.account() && !var4.synced) {
            var2.add(var4.name);
         }
      }

      JsonObject var5 = new JsonObject();
      var5.add("names", var2);
      this.client.m$0("POST", "/v1/friends/sync", var5).whenComplete((var1, var2x) -> {
         if (var1 == null) {
            SixtysevenHelper.LOG.debug("Could not sync friends: {}", var2x == null ? "no answer" : var2x.toString());
         } else {
            ArrayList var4x = new ArrayList();

            for (JsonElement var6 : var1.object().getAsJsonArray("friends")) {
               var4x.add(var6.getAsString());
            }

            MinecraftClient.getInstance().execute(() -> {
               if (Singleplayer.accounts() == this) {
                  Singleplayer.m$6(var4x);
               }
            });
         }
      });
   }
}
