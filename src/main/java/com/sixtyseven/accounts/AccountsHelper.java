package com.sixtyseven.accounts;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.sixtyseven.SixtysevenHelper;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import org.jspecify.annotations.Nullable;

public final class AccountsHelper {
   private static final Path a = FabricLoader.getInstance().getConfigDir().resolve("67client");
   private final AccountsHelper2 b = new AccountsHelper2(a.resolve("accounts.json"));
   private static @Nullable AccountsHelper k;
   private volatile List<TokenExpiredOrInvalid> l = List.of();
   private @Nullable TokenExpiredOrInvalid B;
   private @Nullable TokenExpiredOrInvalid X;

   private AccountsHelper() {
      this.k();
   }

   public static void m$4() {
      for (String var2 : List.of("accounts.json", "accounts.json.tmp")) {
         try {
            new AccountsHelper2(a.resolve(var2)).m$0();
         } catch (RuntimeException | LinkageError | IOException var4) {
            SixtysevenHelper.LOG.error("Couldn't protect {} ({})", var2, var4.getClass().getSimpleName());
         }
      }
   }

   public static synchronized AccountsHelper m$1() {
      if (k == null) {
         k = new AccountsHelper();
      }

      k.X();
      return k;
   }

   private void X() {
      if (this.B == null) {
         Session var1 = MinecraftClient.getInstance().getSession();
         if (var1 != null) {
            this.B = TokenExpiredOrInvalid.m$5(var1);
            if (this.X == null) {
               this.X = this.B;
            }
         }
      }
   }

   public @Nullable TokenExpiredOrInvalid m$2() {
      return this.B;
   }

   public List<TokenExpiredOrInvalid> m$9() {
      return this.l;
   }

   public List<TokenExpiredOrInvalid> m$0() {
      ArrayList<TokenExpiredOrInvalid> var1 = new ArrayList<>();
      if (this.B != null) {
         var1.add(this.B);
      }

      var1.addAll(this.l);
      return var1;
   }

   public @Nullable TokenExpiredOrInvalid active() {
      return this.X;
   }

   public boolean m$3(TokenExpiredOrInvalid var1) {
      return this.X == var1;
   }

   public int m$8() {
      return this.l.size();
   }

   public synchronized void add(TokenExpiredOrInvalid var1) {
      if (var1 != null && !var1.m$6() && var1.m$3()) {
         var var2 = new ArrayList<>(this.l);
         var2.removeIf(var1x -> var1x.uuid().equalsIgnoreCase(var1.uuid()));
         var2.add(var1);
         this.k(var2);
         this.l = List.copyOf(var2);
      }
   }

   public synchronized void m$5(TokenExpiredOrInvalid var1) {
      if (var1 != null && !var1.m$6()) {
         var var2 = new ArrayList<>(this.l);
         if (var2.removeIf(var1x -> var1x == var1)) {
            this.k(var2);
            this.l = List.copyOf(var2);
            if (this.X == var1) {
               this.X = this.B;
            }
         }
      }
   }

   public void m$7(TokenExpiredOrInvalid var1) {
      this.X = var1;
   }

   private void k() {
      try {
         JsonArray var2 = this.b.m$1().getAsJsonArray("accounts");
         ArrayList var3 = new ArrayList();

         for (int var4 = 0; var4 < var2.size(); var4++) {
            try {
               TokenExpiredOrInvalid var5 = TokenExpiredOrInvalid.m$2(var2.get(var4).getAsJsonObject());
               if (var5.m$3()) {
                  var3.add(var5);
               }
            } catch (RuntimeException var6) {
               SixtysevenHelper.LOG.warn("Skipping unreadable account {}", var4);
            }
         }

         this.l = List.copyOf(var3);
         SixtysevenHelper.LOG.info("Loaded {} token accounts", this.l.size());
      } catch (RuntimeException | LinkageError | IOException var7) {
         SixtysevenHelper.LOG.error("Couldn't read accounts.json ({})", var7.getClass().getSimpleName());
      }
   }

   public synchronized void m$6() {
      this.k(this.l);
   }

   private void k(List<TokenExpiredOrInvalid> var1) {
      try {
         JsonObject var3 = new JsonObject();
         JsonArray var4 = new JsonArray();

         for (TokenExpiredOrInvalid var6 : var1) {
            var4.add(var6.m$b());
         }

         var3.add("accounts", var4);
         this.b.m$2(var3);
      } catch (RuntimeException | LinkageError | IOException var7) {
         SixtysevenHelper.LOG.error("Couldn't save accounts.json ({})", var7.getClass().getSimpleName());
         throw new IllegalStateException("Couldn't save the accounts on this device. Reopen the client and try again.");
      }
   }
}
