package com.sixtyseven.loader.runtime;

import com.sixtyseven.legacy.util.Short;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.FakePayContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper10;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public class FakePayFeature extends Keybind {
   public static FakePayFeature instance;
   private static final int n = 16777215;
   private static final int h = 16733525;
   public final SettingHelper5 command = this.text("Command", "pay", "pay");
   public final SettingHelper8 feedback = this.m$3p("Feedback", "Both", "Both", "Action Bar", "Chat");
   public final SettingHelper5 currency = this.text("Currency", "$", "$");
   public final SettingHelper10 currencyColor = this.color("Currency Colour", -16711936);
   public final SettingHelper7 checkBalance = this.m$o("Check Balance", true);
   public final SettingHelper7 selfGuard = this.m$o("Self-Pay Guard", true);

   public FakePayFeature() {
      super("FakePay", ModuleCategory.UTILITY, "Preview the configured economy information locally.");
      instance = this;
   }

   public boolean m$6p(String var1) {
      if (!this.m$12(var1)) {
         return false;
      } else {
         String[] var2 = var1.trim().split("\\s+");
         this.k(var2);
         return true;
      }
   }

   public boolean m$12(String var1) {
      FakePayContract var2 = (FakePayContract)SixtySevenClientMod.effect(ModuleKey.FAKE_PAY);
      return var2 != null && var2.claims(var1, this.command.get());
   }

   private void k(String[] var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null) {
         if (var1.length < 3) {
            this.k(var2, Text.literal("Usage: /" + var1[0] + " <player> <amount>").withColor(16733525));
         } else {
            String var3 = var1[1];
            double var4 = Short.m$3(var1[2]);
            if (!Double.isFinite(var4) || var4 <= 0.0) {
               this.k(var2, Text.literal("Invalid amount: " + var1[2]).withColor(16733525));
            } else if (this.selfGuard.get() && var3.equalsIgnoreCase(var2.player.getGameProfile().name())) {
               this.k(var2, Text.literal("You can't pay yourself!").withColor(16733525));
            } else {
               FakeStatsFeature var6 = this.k();
               boolean var7 = var6 != null && var6.isEnabled() && var6.deductOnPay.get();
               if (var7 && this.checkBalance.get() && var6.m$2h() < var4) {
                  this.k(var2, Text.literal("You don't have enough money!").withColor(16733525));
               } else {
                  if (var7) {
                     var6.m$1g(var4);
                  }

                  MutableText var8 = Text.empty()
                     .append(Text.literal("[Local preview] You paid " + var3).withColor(16777215));
                  String var9 = this.currency.get();
                  if (!var9.isEmpty()) {
                     var8.append(Text.literal(" " + var9).withColor(this.currencyColor.get() & 16777215));
                  }

                  var8.append(Text.literal(" " + Short.m$7(var4)).withColor(16777215));
                  this.k(var2, var8);
               }
            }
         }
      }
   }

   private void k(MinecraftClient var1, Text var2) {
      if (var1.player != null) {
         String var3 = this.feedback.get();
         if (var3.equals("Action Bar") || var3.equals("Both")) {
            var1.player.sendMessage(var2, true);
         }

         if (var3.equals("Chat") || var3.equals("Both")) {
            var1.player.sendMessage(var2, false);
         }
      }
   }

   private FakeStatsFeature k() {
      return FakeStatsFeature.instance;
   }
}
