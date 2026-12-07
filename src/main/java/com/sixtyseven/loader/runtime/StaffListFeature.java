package com.sixtyseven.loader.runtime;

import com.sixtyseven.legacy.staff.StaffNameRecord;
import com.sixtyseven.legacy.staff.StarOnly;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.StafflistContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper7;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;

final class StaffListFeature extends Keybind {
   static StaffListFeature options;
   final SettingHelper7 ranks = this.m$o("Show Rank", true);
   final SettingHelper7 pings = this.m$o("Show Ping", false);
   final SettingHelper4 rows = this.number("Max Rows", 8.0, 1.0, 24.0, 1.0, "");
   private final SettingHelper7 K = this.m$o("Announce joins", true);
   private static final StarOnly.ModeData h = new StarOnly.ModeData(
      "Star + Rank", Set.of(), StarOnly.DEFAULT_RANK_KEYWORDS, "★☆✦✧✪✩✫✬✭✮✯⭐✰❂⚝✴✵✶✷✸✹⍟", true, false
   );
   private ClientPlayNetworkHandler F;
   private Set<String> D;
   private int n;

   StaffListFeature() {
      super("StaffList", ModuleCategory.UTILITY, "Show ranks advertised in the public tab list.");
      options = this;
   }

   static List<StaffNameRecord> m$1u() {
      ClientPlayNetworkHandler var1 = MinecraftClient.getInstance().getNetworkHandler();
      if (var1 == null) {
         return List.of();
      } else {
         ArrayList var2 = new ArrayList();

         for (PlayerListEntry var4 : var1.getListedPlayerListEntries()) {
            Team var5 = var4.getScoreboardTeam();
            StaffNameRecord var6 = StarOnly.m$0(
               var4.getProfile().name(),
               var4.getDisplayName(),
               var5 == null ? null : var5.getPrefix(),
               var5 == null ? null : var5.getSuffix(),
               var5 == null ? "" : var5.getName(),
               false,
               var4.getLatency(),
               h
            );
            if (var6 != null) {
               var2.add(var6);
            }
         }

         var2.sort(Comparator.comparing(StaffNameRecord::name, String.CASE_INSENSITIVE_ORDER));
         return var2;
      }
   }

   @Override
   public void m$4f() {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.F != var2.getNetworkHandler()) {
         this.D = null;
         this.n = 0;
         this.F = var2.getNetworkHandler();
      }

      if (this.F != null && var2.player != null && this.n++ % 20 == 0) {
         StafflistContract var3 = (StafflistContract)SixtySevenClientMod.effect(ModuleKey.STAFFLIST);
         if (var3 != null) {
            HashSet var4 = new HashSet();
            Iterator var5 = m$1u().iterator();

            while (true) {
               if (!var5.hasNext()) {
                  this.D = var4;
                  break;
               }

               StaffNameRecord var6 = (StaffNameRecord)var5.next();
               String var7 = var6.name();
               var4.add(var7);
               if (false) {
                  break;
               }

               if (this.K.on() && var3.joined(this.D != null, this.D != null && this.D.contains(var7))) {
                  var2.player.sendMessage(Text.literal(var7 + " appeared in the public staff list."), false);
               }
            }
         }
      }
   }

   @Override
   protected void m$41() {
      this.D = null;
      this.F = null;
      this.n = 0;
   }
}
