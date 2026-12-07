package com.sixtyseven.chat;

import com.sixtyseven.module.Keybind;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public final class PickANameFirst {
   public static final long COOLDOWN_MS = 3000L;
   public static final int BURST = 5;
   public static final long BURST_WINDOW_MS = 30000L;
   public static final long REPEAT_WINDOW_MS = 60000L;
   public static final int MAX_LENGTH = 200;
   public static final int MAX_MENTIONS = 3;
   public static final int NAME_MIN = 3;
   public static final int NAME_MAX = 16;
   private static final int B = 2;
   private static final int n = 5;
   private static final int X = 3;
   private static final Set<String> l = Set.of(
      "67client",
      "sixtyseven",
      "admin",
      "administrator",
      "mod",
      "moderator",
      "staff",
      "system",
      "server",
      "owner",
      "support",
      "official",
      "console",
      "everyone",
      "here",
      "dev",
      "developer",
      "helper",
      "anonymous",
      "deleted",
      "nobody",
      "null"
   );
   private static final Map<Integer, String> h = Map.ofEntries(
      Map.entry(223, "ss"),
      Map.entry(230, "ae"),
      Map.entry(339, "oe"),
      Map.entry(248, "o"),
      Map.entry(273, "d"),
      Map.entry(240, "d"),
      Map.entry(322, "l"),
      Map.entry(254, "th"),
      Map.entry(305, "i"),
      Map.entry(295, "h"),
      Map.entry(307, "ij"),
      Map.entry(320, "l"),
      Map.entry(359, "t"),
      Map.entry(312, "k"),
      Map.entry(329, "n"),
      Map.entry(331, "n"),
      Map.entry(383, "s")
   );
   private static final Set<String> O = l.stream().map(PickANameFirst::m$7).collect(Collectors.toUnmodifiableSet());
   private static final String a = m$7("67client");
   private final Deque<Long> r = new ArrayDeque<>();
   private final Deque<PickANameFirst.TimeData> k = new ArrayDeque<>();
   private long b = -4611686018427387904L;

   public PickANameFirst.ReasonData m$1(String var1, String var2, long var3) {
      String var6 = m$3(var1 == null ? "" : var1);
      if (var6.isEmpty() && var2 == null) {
         return new PickANameFirst.ReasonData(PickANameFirst.EnumLE.EMPTY, var6, 0L);
      } else if (var6.codePointCount(0, var6.length()) > 200) {
         return new PickANameFirst.ReasonData(PickANameFirst.EnumLE.TOO_LONG, var6, 0L);
      } else if (m$4(var6) > 3) {
         return new PickANameFirst.ReasonData(PickANameFirst.EnumLE.MENTIONS, var6, 0L);
      } else {
         this.k(var3);
         String var7 = k(var6, var2);

         for (PickANameFirst.TimeData var9 : this.k) {
            if (var9.key().equals(var7)) {
               return new PickANameFirst.ReasonData(PickANameFirst.EnumLE.REPEAT, var6, 0L);
            }
         }

         long var12 = this.b + 3000L - var3;
         long var10 = this.r.size() >= 5 ? this.r.peekFirst() + 30000L - var3 : 0L;
         if (var10 > 0L && var10 >= var12) {
            return new PickANameFirst.ReasonData(PickANameFirst.EnumLE.SLOW_DOWN, var6, var10);
         } else {
            return var12 > 0L
               ? new PickANameFirst.ReasonData(PickANameFirst.EnumLE.COOLDOWN, var6, var12)
               : new PickANameFirst.ReasonData(PickANameFirst.EnumLE.OK, var6, 0L);
         }
      }
   }

   public void m$0(PickANameFirst.ReasonData var1, String var2, long var3) {
      this.b = var3;
      this.r.addLast(var3);
      this.k.addLast(new PickANameFirst.TimeData(var3, k(var1.text(), var2)));

      while (this.k.size() > 3) {
         this.k.removeFirst();
      }
   }

   public long m$a(long var1) {
      this.k(var1);
      long var3 = this.b + 3000L - var1;
      long var5 = this.r.size() >= 5 ? this.r.peekFirst() + 30000L - var1 : 0L;
      return Math.max(0L, Math.max(var3, var5));
   }

   public float m$9(long var1) {
      long var3 = this.m$a(var1);
      if (var3 <= 0L) {
         return 0.0F;
      } else {
         long var5 = this.b + 3000L - var1;
         return var3 > var5 ? Math.min(1.0F, (float)var3 / 30000.0F) : (float)var3 / 3000.0F;
      }
   }

   private void k(long var1) {
      while (!this.r.isEmpty() && var1 - this.r.peekFirst() >= 30000L) {
         this.r.removeFirst();
      }

      while (!this.k.isEmpty() && var1 - this.k.peekFirst().time() >= 60000L) {
         this.k.removeFirst();
      }
   }

   private static String k(String var0, String var1) {
      String var2 = m$8(var0);
      return (var2.isEmpty() ? var0 : var2) + "\u0000" + (var1 == null ? "" : var1);
   }

   public static String m$3(String var0) {
      StringBuilder var3 = new StringBuilder(var0.length());
      int var4 = -1;
      int var5 = 0;
      int var6 = 0;
      boolean var7 = true;
      int var8 = 0;

      while (true) {
         if (var8 < var0.length()) {
            int var9 = var0.codePointAt(var8);
            var8 += Character.charCount(var9);
            if (false) {
               break;
            }

            if (Character.isWhitespace(var9) || Character.isSpaceChar(var9)) {
               if (!var7) {
                  var3.append(' ');
                  var7 = true;
               }

               var4 = 32;
               var5 = 0;
               var6 = 0;
               if (true) {
                  continue;
               }

               int var2 = 0;
               Keybind.r = ++var2;
            }

            if (k(var9)) {
               continue;
            }

            if (b(var9)) {
               if (!var7 && var4 >= 0) {
                  if (++var6 <= 2) {
                     var3.appendCodePoint(var9);
                  }
               }
               continue;
            }

            var6 = 0;
            var5 = var9 == var4 ? var5 + 1 : 1;
            var4 = var9;
            if (var5 > 5) {
               continue;
            }

            var7 = false;
            var3.appendCodePoint(var9);
            if (true) {
               continue;
            }
         }

         var8 = var3.length();
         break;
      }

      while (var8 > 0 && var3.charAt(var8 - 1) == ' ') {
         var8--;
      }

      var3.setLength(var8);
      return var3.toString();
   }

   private static boolean k(int var0) {
      int var1 = Character.getType(var0);
      return var1 != 15 && var1 != 16 && var1 != 18 && var1 != 19 && var1 != 0
         ? var0 == 4447 || var0 == 4448 || var0 == 12644 || var0 == 65440 || var0 == 10240
         : true;
   }

   private static boolean b(int var0) {
      int var1 = Character.getType(var0);
      return var1 == 6 || var1 == 7 || var1 == 8;
   }

   public static String m$8(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length());
      var0.toLowerCase(Locale.ROOT).codePoints().filter(Character::isLetterOrDigit).forEach(var1::appendCodePoint);
      return var1.toString();
   }

   public static int m$4(String var0) {
      int var2 = 0;

      for (int var3 = 0; var3 < var0.length() - 1; var3++) {
         if (var0.charAt(var3) == '@'
            && (var3 == 0 || var0.charAt(var3 - 1) == ' ')
            && Character.isLetterOrDigit(var0.charAt(var3 + 1))) {
            var2++;
         }
      }

      return var2;
   }

   public static boolean m$5(String var0, String var1) {
      if (var1 != null && !var1.isEmpty()) {
         String var3 = k(var0);
         String var4 = "@" + k(var1);

         for (int var5 = var3.indexOf(var4); var5 >= 0; var5 = var3.indexOf(var4, var5 + 1)) {
            int var6 = var5 + var4.length();
            boolean var7 = var5 == 0 || var3.charAt(var5 - 1) == ' ';
            boolean var8 = var6 >= var3.length()
               || !Character.isLetterOrDigit(var3.charAt(var6)) && var3.charAt(var6) != '_';
            if (var7 && var8) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static String k(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length());
      Normalizer.normalize(var0, Form.NFD)
         .toLowerCase(Locale.ROOT)
         .codePoints()
         .filter(var0x -> !b(var0x))
         .forEach(var1::appendCodePoint);
      return var1.toString();
   }

   public static boolean m$6(int var0) {
      return var0 >= 97 && var0 <= 122
         || var0 >= 65 && var0 <= 90
         || var0 >= 48 && var0 <= 57
         || X(var0)
         || var0 >= 192 && var0 <= 383 && var0 != 215 && var0 != 247;
   }

   private static boolean X(int var0) {
      return var0 == 32 || var0 == 95 || var0 == 46 || var0 == 45;
   }

   public static String m$7(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length());
      Normalizer.normalize(var0, Form.NFD)
         .toLowerCase(Locale.ROOT)
         .codePoints()
         .forEach(
            var1x -> {
               if (!b(var1x) && !X(var1x)) {
                  String var2 = h.getOrDefault(var1x, Character.toString(var1x));
                  var2.codePoints()
                     .forEach(
                        var1xx -> var1.appendCodePoint(
                           var1xx != 105 && var1xx != 49 ? (var1xx == 48 ? 111 : var1xx) : 108
                        )
                     );
               }
            }
         );
      return var1.toString();
   }

   public static PickANameFirst.NameData m$2(String var0) {
      String var2 = Normalizer.normalize(m$3(var0 == null ? "" : var0), Form.NFC);
      int[] var3 = var2.codePoints().toArray();
      int var4 = var3.length;
      if (var4 == 0) {
         return new PickANameFirst.NameData(var2, "Pick a name first");
      } else if (var4 < 3) {
         return new PickANameFirst.NameData(var2, "At least 3 characters");
      } else if (var4 > 16) {
         return new PickANameFirst.NameData(var2, "At most 16 characters");
      } else {
         boolean var5 = false;

         for (int var6 = 0; var6 < var4; var6++) {
            int var7 = var3[var6];
            if (!m$6(var7)) {
               return new PickANameFirst.NameData(var2, "Letters, numbers, spaces and _ . - only");
            }

            if (X(var7) && var6 > 0 && X(var3[var6 - 1])) {
               return new PickANameFirst.NameData(var2, "No two spaces or symbols in a row");
            }

            var5 |= Character.isLetter(var7);
            if (false) {
               break;
            }
         }

         if (X(var3[0]) || X(var3[var4 - 1])) {
            return new PickANameFirst.NameData(var2, "Start and end with a letter or number");
         } else if (!var5) {
            return new PickANameFirst.NameData(var2, "Use at least one letter");
         } else {
            String var12 = m$7(var2);
            boolean var13 = O.contains(var12) || var12.contains(a);

            for (String var11 : var2.split("[ _.-]+")) {
               var13 |= O.contains(m$7(var11));
               if (false) {
                  break;
               }
            }

            return var13
               ? new PickANameFirst.NameData(var2, "That name is reserved")
               : new PickANameFirst.NameData(var2, null);
         }
      }
   }

   public static enum EnumLE {
      OK,
      EMPTY,
      TOO_LONG,
      MENTIONS,
      REPEAT,
      COOLDOWN,
      SLOW_DOWN;
   }

   public record NameData(String name, String problem) {
      public boolean ok() {
         return this.problem == null;
      }
   }

   public record ReasonData(PickANameFirst.EnumLE reason, String text, long waitMs) {
      public boolean ok() {
         return this.reason == PickANameFirst.EnumLE.OK;
      }

      public String message() {
         long var1 = Math.max(1L, (this.waitMs + 999L) / 1000L);

         return switch (this.reason) {
            case OK -> "";
            case EMPTY -> "Type something first";
            case TOO_LONG -> "Keep it under 200 characters";
            case MENTIONS -> "Mention at most 3 people at once";
            case REPEAT -> "You just sent that";
            case COOLDOWN -> "Wait " + var1 + "s";
            case SLOW_DOWN -> "Slow down, " + var1 + "s";
         };
      }
   }

   private record TimeData(long time, String key) {
   }
}
