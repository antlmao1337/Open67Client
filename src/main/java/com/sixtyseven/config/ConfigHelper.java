package com.sixtyseven.config;

import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Supplier;

public final class ConfigHelper {
   private static Supplier<? extends Iterable<Keybind>> trackedModules = List::of;
   private static ConfigHelper instance = new ConfigHelper();
   public long firstSeenDay = LocalDate.now().toEpochDay();
   public long totalSeconds;
   public int sessions;
   public Map<Long, Double> daily = new HashMap<>();
   public Map<Long, Integer> dailySessions = new HashMap<>();
   public double[] hours = new double[24];
   public double[] weekHours = new double[168];
   public Map<String, ConfigHelper.NestedLA> places = new HashMap<>();
   public Map<String, Integer> toggles = new HashMap<>();
   public Map<String, Double> moduleSeconds = new HashMap<>();
   public Map<String, Integer> emotes = new HashMap<>();
   public Map<String, Double> travel = new HashMap<>();
   public long hits;
   public long blocksBroken;
   public long deaths;
   public int bestCps;
   public long bestCpsDay;
   public long longestSession;
   public String displayName = "";
   public String avatar = "skin";
   public int avatarVersion;
   public String banner = "accent";
   private transient double pending;
   private transient long sessionSeconds;

   public static Iterable<Keybind> modules() {
      return (Iterable<Keybind>)trackedModules.get();
   }

   static void m$m(Supplier<? extends Iterable<Keybind>> var0) {
      trackedModules = var0;
   }

   public static ConfigHelper m$8() {
      return instance;
   }

   static void m$j(ConfigHelper var0) {
      var0.k();
      instance = var0;
   }

   private void k() {
      if (this.daily == null) {
         this.daily = new HashMap<>();
      }

      if (this.dailySessions == null) {
         this.dailySessions = new HashMap<>();
      }

      if (this.hours == null || this.hours.length != 24) {
         this.hours = new double[24];
      }

      if (this.weekHours == null || this.weekHours.length != 168) {
         this.weekHours = new double[168];
      }

      if (this.places == null) {
         this.places = new HashMap<>();
      }

      this.places.values().removeIf(var0 -> var0 == null);
      if (this.toggles == null) {
         this.toggles = new HashMap<>();
      }

      if (this.moduleSeconds == null) {
         this.moduleSeconds = new HashMap<>();
      }

      if (this.emotes == null) {
         this.emotes = new HashMap<>();
      }

      if (this.travel == null) {
         this.travel = new HashMap<>();
      }

      if (this.avatar == null) {
         this.avatar = "skin";
      }

      if (this.banner == null) {
         this.banner = "accent";
      }

      long var2 = LocalDate.now().toEpochDay();
      if (this.firstSeenDay <= 0L || this.firstSeenDay > var2) {
         this.firstSeenDay = var2;
      }

      for (Long var5 : this.daily.keySet()) {
         if (var5 != null && var5 > 0L && var5 < this.firstSeenDay) {
            this.firstSeenDay = var5;
         }
      }
   }

   public void m$k() {
      this.sessions++;
      this.sessionSeconds = 0L;
      this.dailySessions.merge(LocalDate.now().toEpochDay(), 1, Integer::sum);
      Config.m$f();
   }

   public void m$0(String var1) {
      this.pending += 0.05;
      boolean var2 = false;
      if (!(this.pending < 1.0)) {
         long var3 = (long)this.pending;
         this.pending -= var3;
         this.totalSeconds += var3;
         LocalDateTime var5 = LocalDateTime.now();
         long var6 = var5.toLocalDate().toEpochDay();
         this.daily.merge(var6, (double)var3, Double::sum);
         this.hours[var5.getHour()] += var3;
         this.weekHours[(var5.getDayOfWeek().getValue() - 1) * 24 + var5.getHour()] += var3;
         this.sessionSeconds += var3;
         this.longestSession = Math.max(this.longestSession, this.sessionSeconds);
         if (var1 != null) {
            ConfigHelper.NestedLA var8 = this.places.get(var1);
            if (var8 != null) {
               var8.seconds += var3;
               var8.lastPlayed = System.currentTimeMillis();
            }
         }

         Iterator var10 = trackedModules.get().iterator();

         while (true) {
            if (var10.hasNext()) {
               Keybind var9 = (Keybind)var10.next();
               if (var2) {
                  break;
               }

               if (var9.isEnabled() && var9.category != ModuleCategory.HUD) {
                  this.moduleSeconds.merge(var9.name, (double)var3, Double::sum);
               }

               if (!var2) {
                  continue;
               }
            }

            Config.m$f();
            break;
         }
      }
   }

   public void m$n(String var1, String var2, String var3, String var4) {
      ConfigHelper.NestedLA var7 = this.places.computeIfAbsent(var1, var0 -> new ConfigHelper.NestedLA());
      var7.name = var2;
      var7.address = var3;
      var7.sessions++;
      var7.lastPlayed = System.currentTimeMillis();
      if (var4 != null) {
         var7.icon = var4;
      }

      Config.m$f();
   }

   public void m$1(String var1, double var2) {
      this.travel.merge(var1, var2, Double::sum);
   }

   public void m$g(String var1) {
      this.toggles.merge(var1, 1, Integer::sum);
      Config.m$f();
   }

   public void m$e(String var1) {
      this.emotes.merge(var1, 1, Integer::sum);
      Config.m$f();
   }

   public void m$f() {
      this.hits++;
      Config.m$f();
   }

   public void m$b() {
      this.blocksBroken++;
      Config.m$f();
   }

   public void m$d() {
      this.deaths++;
      Config.m$f();
   }

   public void m$c(int var1) {
      if (var1 > this.bestCps && var1 <= 40) {
         this.bestCps = var1;
         this.bestCpsDay = LocalDate.now().toEpochDay();
         Config.m$f();
      }
   }

   public double m$h(LocalDate var1) {
      return this.daily.getOrDefault(var1.toEpochDay(), 0.0);
   }

   public double m$9(LocalDate var1) {
      return this.m$h(var1) / 3600.0;
   }

   public int m$i(LocalDate var1) {
      return this.dailySessions.getOrDefault(var1.toEpochDay(), 0);
   }

   public int streak() {
      LocalDate var2 = LocalDate.now();
      if (this.m$h(var2) < 60.0) {
         var2 = var2.minusDays(1L);
      }

      int var3 = 0;

      while (this.m$h(var2) >= 60.0) {
         var3++;
         var2 = var2.minusDays(1L);
         if (false) {
            break;
         }
      }

      return var3;
   }

   public int m$2() {
      int var2 = 0;
      int var3 = 0;
      long var4 = this.daily.keySet().stream().mapToLong(Long::longValue).min().orElse(LocalDate.now().toEpochDay());
      long var6 = var4;

      while (var6 <= LocalDate.now().toEpochDay()) {
         var3 = this.daily.getOrDefault(var6, 0.0) >= 60.0 ? var3 + 1 : 0;
         var2 = Math.max(var2, var3);
         var6++;
         if (false) {
            break;
         }
      }

      return var2;
   }

   public double m$l() {
      return this.travel.values().stream().mapToDouble(Double::doubleValue).sum();
   }

   public String m$a() {
      return this.travel.entrySet().stream().max(Entry.comparingByValue()).map(Entry::getKey).orElse(null);
   }

   public long m$4() {
      return this.emotes.values().stream().mapToLong(Integer::longValue).sum();
   }

   public String m$6() {
      String var1 = this.moduleSeconds
         .entrySet()
         .stream()
         .max(Entry.comparingByValue())
         .map(Entry::getKey)
         .orElse(null);
      return var1 != null
         ? var1
         : this.toggles.entrySet().stream().max(Entry.comparingByValue()).map(Entry::getKey).orElse(null);
   }

   public int m$5() {
      String var1 = this.m$6();
      return var1 == null ? 0 : this.toggles.getOrDefault(var1, 0);
   }

   public ConfigHelper.NestedLA m$7() {
      return this.places.values().stream().max((var0, var1) -> Double.compare(var0.seconds, var1.seconds)).orElse(null);
   }

   public int m$3() {
      int var2 = -1;
      double var3 = 0.0;

      for (int var5 = 0; var5 < 168; var5++) {
         if (this.weekHours[var5] > var3) {
            var3 = this.weekHours[var5];
            var2 = var5;
         }
      }

      return var2;
   }

   public static DayOfWeek m$o(int var0) {
      return DayOfWeek.of(var0 / 24 + 1);
   }

   public static final class NestedLA {
      public String name = "";
      public String address = "";
      public double seconds;
      public int sessions;
      public long lastPlayed;
      public String icon;
   }
}
