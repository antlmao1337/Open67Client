package com.sixtyseven.loader.runtime;

import com.sixtyseven.legacy.util.Short;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.FakeStatsContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.module.setting.SettingHelper7;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public class FakeStatsFeature extends Keybind {
   public static FakeStatsFeature instance;
   private static final int u = 11184810;
   private static final int E = 5635925;
   private static final String[] x = new String[]{"money", "balance", "coins", "cash"};
   private static final String[] A = new String[]{"shard"};
   private static final String[] D = new String[]{"kill"};
   private static final String[] m = new String[]{"death"};
   private static final String[] K = new String[]{"playtime", "play time", "time played", "played"};
   public final SettingHelper5 money = this.text("Money", "1m", "e.g. 1m, 250k");
   public final SettingHelper4 moneyLine = this.number("Money Line", 1.0, 0.0, 15.0, 1.0, "");
   public final SettingHelper5 shards = this.text("Shards", "", "e.g. 9,999");
   public final SettingHelper4 shardsLine = this.number("Shards Line", 2.0, 0.0, 15.0, 1.0, "");
   public final SettingHelper5 kills = this.text("Kills", "", "e.g. 1,000");
   public final SettingHelper4 killsLine = this.number("Kills Line", 3.0, 0.0, 15.0, 1.0, "");
   public final SettingHelper5 deaths = this.text("Deaths", "", "e.g. 0");
   public final SettingHelper4 deathsLine = this.number("Deaths Line", 4.0, 0.0, 15.0, 1.0, "");
   public final SettingHelper5 playtime = this.text("Playtime", "", "e.g. 365d 12h");
   public final SettingHelper4 playtimeLine = this.number("Playtime Line", 5.0, 0.0, 15.0, 1.0, "");
   public final SettingHelper7 sidebar = this.m$o("Sidebar", true);
   public final SettingHelper7 balanceCommand = this.m$o("Balance Command", true);
   public final SettingHelper7 deductOnPay = this.m$o("Deduct On Pay", true);
   private String n;
   private double h;
   private int F;

   public FakeStatsFeature() {
      super("FakeStats", ModuleCategory.UTILITY, "Preview the configured economy information locally.");
      instance = this;
      this.moneyLine.m$r(() -> this.sidebar.get() && !this.money.get().isBlank());
      this.shardsLine.m$r(() -> this.sidebar.get() && !this.shards.get().isBlank());
      this.killsLine.m$r(() -> this.sidebar.get() && !this.kills.get().isBlank());
      this.deathsLine.m$r(() -> this.sidebar.get() && !this.deaths.get().isBlank());
      this.playtimeLine.m$r(() -> this.sidebar.get() && !this.playtime.get().isBlank());
   }

   @Override
   protected void m$42() {
      this.n = null;
      this.k();
   }

   private static String k(double var0) {
      return (int)var0 == 0 ? "Auto" : "Line " + (int)var0;
   }

   private void k() {
      String var1 = this.money.get();
      if (!Objects.equals(var1, this.n)) {
         this.n = var1;
         double var2 = Short.m$3(var1);
         this.h = Double.isNaN(var2) ? 0.0 : Math.max(0.0, var2);
      }
   }

   public double m$2h() {
      this.k();
      return this.h;
   }

   public void m$1g(double var1) {
      this.k();
      this.h = Math.max(0.0, this.h - Math.max(0.0, var1));
   }

   public void m$i() {
      this.F = 0;
   }

   public FakeStatsFeature.NameData m$51(Text var1, Text var2) {
      if (this.isEnabled() && this.sidebar.get()) {
         String var3 = k(var1.getString());
         if (var3.isBlank()) {
            return null;
         } else {
            int var4 = this.F++;
            boolean var5 = Short.m$2(var3) != null;
            Text var6 = var5 ? var1 : var2;
            Text var7 = this.k(var4, var3.toLowerCase(Locale.ROOT), var6);
            if (var7 == var6) {
               return null;
            } else {
               MutableText var8 = Text.literal("[Preview] ").append(var5 ? var7 : var1);
               return new FakeStatsFeature.NameData(var8, var5 ? var2 : var7);
            }
         }
      } else {
         return null;
      }
   }

   private Text k(int var1, String var2, Text var3) {
      if (!this.money.get().isBlank() && this.k(this.moneyLine, var1, var2, x)) {
         return Short.m$5(var3, Short.m$7(this.m$2h()));
      } else if (!this.shards.get().isBlank() && this.k(this.shardsLine, var1, var2, A)) {
         return Short.m$5(var3, this.shards.get().trim());
      } else if (!this.kills.get().isBlank() && this.k(this.killsLine, var1, var2, D)) {
         return Short.m$5(var3, this.kills.get().trim());
      } else if (!this.deaths.get().isBlank() && this.k(this.deathsLine, var1, var2, m)) {
         return Short.m$5(var3, this.deaths.get().trim());
      } else {
         return !this.playtime.get().isBlank() && this.k(this.playtimeLine, var1, var2, K)
            ? Short.m$6(var3, this.playtime.get().trim())
            : var3;
      }
   }

   private boolean k(SettingHelper4 var1, int var2, String var3, String[] var4) {
      FakeStatsContract var5 = (FakeStatsContract)SixtySevenClientMod.effect(ModuleKey.FAKE_STATS);
      return var5 != null && var5.matches(var1.m$d(), var2, var3, var4);
   }

   public boolean m$6q(String var1) {
      if (this.isEnabled() && this.balanceCommand.get()) {
         String[] var2 = var1.trim().split("\\s+");
         if (var2.length == 0) {
            return false;
         } else {
            String var3 = var2[0];
            if (var3.startsWith("/")) {
               var3 = var3.substring(1);
            }

            if (!var3.equalsIgnoreCase("bal") && !var3.equalsIgnoreCase("balance")) {
               return false;
            } else {
               MinecraftClient var4 = MinecraftClient.getInstance();
               if (var4.player == null) {
                  return false;
               } else if (var2.length >= 2 && !var2[1].equalsIgnoreCase(var4.player.getGameProfile().name())) {
                  return false;
               } else {
                  String var5 = Short.m$7(this.m$2h());
                  MutableText var6 = Text.empty()
                     .append(Text.literal("[Local preview] You have ").withColor(11184810))
                     .append(Text.literal(var5).withColor(5635925));
                  var4.player.sendMessage(var6, false);
                  var4.player.sendMessage(var6, true);
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   private static String k(String var0) {
      return var0 == null ? "" : var0.replaceAll("(?i)§[0-9A-FK-OR]", "");
   }

   public record NameData(Text name, Text score) {
   }
}
