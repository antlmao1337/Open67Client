package com.sixtyseven.loader;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.http.HttpResponse.BodyHandler;
import java.net.http.HttpResponse.BodySubscriber;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Flow.Subscription;

public final class BoundedBodySubscriber implements BodySubscriber<byte[]> {
   private final int b;
   private final ByteArrayOutputStream X = new ByteArrayOutputStream();
   private final CompletableFuture<byte[]> l = new CompletableFuture<>();
   private Subscription k;

   private BoundedBodySubscriber(int var1) {
      this.b = var1;
   }

   public static BodyHandler<byte[]> handler(int var0) {
      if (var0 < 1) {
         throw new IllegalArgumentException("Body limit");
      } else {
         return var1 -> new BoundedBodySubscriber(var0);
      }
   }

   @Override
   public CompletionStage<byte[]> getBody() {
      return this.l;
   }

   @Override
   public void onSubscribe(Subscription var1) {
      this.k = var1;
      var1.request(1L);
   }

   public void onNext(List<ByteBuffer> var1) {
      for (ByteBuffer var4 : var1) {
         if (var4.remaining() > this.b - this.X.size()) {
            this.k.cancel();
            this.l.completeExceptionally(new IOException("HTTP response limit"));
            return;
         }

         byte[] var5 = new byte[var4.remaining()];
         var4.get(var5);
         this.X.writeBytes(var5);
         if (false) {
            break;
         }
      }

      this.k.request(1L);
   }

   @Override
   public void onError(Throwable var1) {
      this.l.completeExceptionally(var1);
   }

   @Override
   public void onComplete() {
      this.l.complete(this.X.toByteArray());
   }
}
