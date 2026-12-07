package com.sixtyseven.chat;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.config.Config;
import com.sixtyseven.profile.ChooseAProfilePicture;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.components.ComponentsHelper5;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import org.jspecify.annotations.Nullable;

public final class ChatHelper3 {
   public static final int HISTORY = 150;
   private static final int b = 6;
   private static final long h = 10000L;
   private static final Gson n = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   private static final Deque<ChatHelper> q = new ArrayDeque<>();
   private static final Map<String, Deque<Long>> l = new HashMap<>();
   private static final PickANameFirst O = new PickANameFirst();
   private static ChatInterface a = new ChatHelper2();
   private static ChatHelper3.@Nullable NestedLA B;
   private static int X;
   private static int r;
   private static long k;
   private static int K;

   private ChatHelper3() {
   }

   public static void m$h(ChatInterface var0) {
      a = var0;
      K++;
   }

   public static ChatInterface.EnumLB state() {
      return a.state();
   }

   public static boolean m$c() {
      return a.preview();
   }

   public static String m$b() {
      return a.offlineReason();
   }

   public static int online() {
      return a.online();
   }

   public static int version() {
      return K;
   }

   public static List<ChatHelper> m$8() {
      return new ArrayList<>(q);
   }

   public static PickANameFirst m$4() {
      return O;
   }

   public static PickANameFirst.ReasonData send(String var0, @Nullable ChatInterface2 var1) {
      long var2 = System.currentTimeMillis();
      ChatInterface2 var4 = k(var1);
      String var5 = var4 == null ? null : var4.key();
      PickANameFirst.ReasonData var6 = O.m$1(var0, var5, var2);
      if (!var6.ok()) {
         return var6;
      } else {
         O.m$0(var6, var5, var2);
         ChatHelper var7 = new ChatHelper(
            UUID.randomUUID().toString(),
            ChooseAProfilePicture.name(),
            null,
            var6.text(),
            var2,
            var4,
            true,
            ChatHelper.EnumLA.SENDING
         );
         k(var7);
         a.send(var7);
         return var6;
      }
   }

   public static CompletableFuture<String> link(String var0) {
      return a.link(var0);
   }

   public static List<ChatInterface.NameData> people() {
      return a.people();
   }

   public static void m$d(List<ChatInterface.NameData> var0) {
      if (a instanceof ChatHelper2 var1) {
         var1.m$0(var0);
         K++;
      }
   }

   public static void m$e(ChatHelper var0) {
      String var2 = PickANameFirst.m$3(var0.sender);
      if (var0.mine) {
         if (!var2.isEmpty() && q.stream().noneMatch(var1 -> var1.id.equals(var0.id))) {
            String var8 = PickANameFirst.m$3(var0.text);
            ChatInterface2 var4 = k(var0.attachment);
            if (!var8.isEmpty() || var4 != null) {
               k(new ChatHelper(var0.id, var2, var0.role, var8, var0.time, var4, true, ChatHelper.EnumLA.SENT));
            }
         }
      } else if (!var2.isEmpty() && !m$5(var2)) {
         long var3 = System.currentTimeMillis();
         var var5 = l.computeIfAbsent(var2.toLowerCase(Locale.ROOT), var0x -> new ArrayDeque<>());

         while (!var5.isEmpty() && var3 - var5.peekFirst() >= 10000L) {
            var5.removeFirst();
         }

         var5.addLast(var3);
         if (var5.size() > 6) {
            r++;
            K++;
         } else {
            String var6 = PickANameFirst.m$3(var0.text);
            if (var6.codePointCount(0, var6.length()) > 200) {
               var6 = var6.substring(0, var6.offsetByCodePoints(0, 200));
            }

            ChatInterface2 var7 = k(var0.attachment);
            if (!var6.isEmpty() || var7 != null) {
               k(new ChatHelper(var0.id, var2, var0.role, var6, var0.time, var7, false, ChatHelper.EnumLA.SENT));
               if (!m$k()) {
                  X++;
                  if (m$7() && PickANameFirst.m$5(var6, ChooseAProfilePicture.name())) {
                     UiHelper.m$0(UiHelper.EnumLA.NOTIFY, 1.1F, 0.9F);
                     ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.INFO, 57422, var2 + " mentioned you", var6);
                  }
               }
            }
         }
      }
   }

   public static void history(List<ChatHelper> var0) {
      ArrayList<ChatHelper> var2 = new ArrayList<>();

      for (ChatHelper var4 : q) {
         if (var4.mine && var4.state == ChatHelper.EnumLA.FAILED) {
            var2.add(var4);
         }
      }

      q.clear();

      for (ChatHelper var8 : var0) {
         if (var8.mine || !m$5(var8.sender)) {
            String var5 = PickANameFirst.m$3(var8.text);
            ChatInterface2 var6 = k(var8.attachment);
            if (!var5.isEmpty() || var6 != null) {
               k(
                  new ChatHelper(
                     var8.id,
                     PickANameFirst.m$3(var8.sender),
                     var8.role,
                     var5,
                     var8.time,
                     var6,
                     var8.mine,
                     ChatHelper.EnumLA.SENT
                  )
               );
            }
         }
      }

      var2.forEach(ChatHelper3::k);
      K++;
   }

   public static void m$f(String var0) {
      if (q.removeIf(var1 -> var1.id.equals(var0))) {
         K++;
      }
   }

   public static void purge(String var0) {
      if (q.removeIf(var1 -> !var1.mine && var1.sender.equalsIgnoreCase(var0))) {
         K++;
      }
   }

   private static @Nullable ChatInterface2 k(@Nullable ChatInterface2 var0) {
      if (var0 != null && var0.valid()) {
         ChatInterface2 var1 = var0.cleaned();
         return var1.valid() ? var1 : null;
      } else {
         return null;
      }
   }

   public static void m$1(String var0) {
      k(var0, ChatHelper.EnumLA.SENT);
   }

   public static void m$2(String var0) {
      k(var0, ChatHelper.EnumLA.FAILED);
   }

   public static void m$0() {
      K++;
   }

   private static void k(String var0, ChatHelper.EnumLA var1) {
      for (ChatHelper var4 : q) {
         if (var4.id.equals(var0)) {
            var4.state = var1;
            K++;
            return;
         }
      }
   }

   private static void k(ChatHelper var0) {
      q.addLast(var0);

      while (q.size() > 150) {
         q.removeFirst();
      }

      K++;
   }

   public static void clear() {
      q.clear();
      l.clear();
      X = 0;
      r = 0;
      K++;
   }

   public static void m$6() {
      k = System.currentTimeMillis();
      X = 0;
   }

   public static boolean m$k() {
      return System.currentTimeMillis() - k < 400L;
   }

   public static int m$j() {
      return X;
   }

   public static int m$3() {
      return r;
   }

   public static boolean m$5(String var0) {
      return k_c0793674606409().muted.contains(var0.toLowerCase(Locale.ROOT));
   }

   public static void m$9(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT);
      if (!k_c0793674606409().muted.contains(var1)) {
         k_c0793674606409().muted.add(var1);
         k_void();
      }

      q.removeIf(var1x -> !var1x.mine && var1x.sender.equalsIgnoreCase(var0));
      K++;
   }

   public static void m$i() {
      k_c0793674606409().muted.clear();
      k_void();
      K++;
   }

   public static int m$a() {
      return k_c0793674606409().muted.size();
   }

   public static boolean m$7() {
      return k_c0793674606409().mentionSound;
   }

   public static void m$g(boolean var0) {
      k_c0793674606409().mentionSound = var0;
      k_void();
   }

   private static Path k() {
      return Config.m$3().resolve("chat.json");
   }

   private static ChatHelper3.NestedLA k_c0793674606409() {
      if (B == null) {
         B = new ChatHelper3.NestedLA();

         try {
            if (Files.exists(k())) {
               ChatHelper3.NestedLA var0 = n.fromJson(
                  Files.readString(k(), StandardCharsets.UTF_8), ChatHelper3.NestedLA.class
               );
               if (var0 != null) {
                  if (var0.muted == null) {
                     var0.muted = new ArrayList<>();
                  }

                  var0.muted.removeIf(var0x -> var0x == null || var0x.isBlank());
                  B = var0;
               }
            }
         } catch (RuntimeException | IOException var1) {
            SixtysevenHelper.LOG.warn("Could not read chat.json, starting fresh: {}", var1.toString());
         }
      }

      return B;
   }

   private static void k_void() {
      try {
         Files.createDirectories(k().getParent());
         Path var0 = k().resolveSibling("chat.json.tmp");
         Files.writeString(var0, n.toJson(k_c0793674606409()), StandardCharsets.UTF_8);
         Files.move(var0, k(), StandardCopyOption.REPLACE_EXISTING);
      } catch (IOException var1) {
         SixtysevenHelper.LOG.error("Could not save chat.json", (Throwable)var1);
      }
   }

   private static final class NestedLA {
      List<String> muted = new ArrayList<>();
      boolean mentionSound = true;
   }
}
