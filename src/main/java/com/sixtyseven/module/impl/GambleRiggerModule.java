package com.sixtyseven.module.impl;

import com.sixtyseven.fakeloot.FakelootHelper4;
import com.sixtyseven.fakeloot.Manual;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper4;
import com.sixtyseven.module.setting.SettingHelper6;
import com.sixtyseven.module.setting.SettingHelper8;
import java.util.random.RandomGenerator;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;

public abstract class GambleRiggerModule extends Keybind {
   private static GambleRiggerModule h;
   public final SettingHelper8 mode;
   public final SettingHelper8 rollControl;
   public final SettingHelper8 hostSide;
   public final SettingHelper8 dispenseAmount;
   public final SettingHelper4 winChance;
   public final SettingHelper6 nextWin;
   public final SettingHelper6 nextLoss;
   public final SettingHelper6 selectSetup;
   public final SettingHelper4[] slotValues = new SettingHelper4[9];
   private final Manual n = new Manual(this);

   public GambleRiggerModule() {
      super(
         "Gamble Rigger",
         ModuleCategory.WORLD,
         "Two-dispenser gambling on your screen only. Server inventories and other players are unaffected."
      );
      this.mode = this.m$3p("Mode", "Gamble Rigger", "Gamble Rigger", "Random");
      this.hostSide = this.m$3p("Host side", "Left", "Left", "Right")
         .m$5("Left and right as you face the dispenser fronts");
      this.dispenseAmount = this.m$3p("Dispense amount", "One item", "One item", "Whole slot")
         .m$5("One item matches Minecraft. Whole slot empties the chosen slot even when it contains a stack");
      this.winChance = this.number("Host win chance", 75.0, 0.0, 100.0, 1.0, "%")
         .m$5("Chance per roll; equal values count as a host win")
         .m$r(() -> this.mode.is("Gamble Rigger") && !this.k());
      this.nextWin = this.key("Win next roll", InputUtil.UNKNOWN_KEY)
         .m$5("Arms one host win, in either mode; consumed only after a successful roll");
      this.rollControl = this.m$3p("Roll control", "Automatic", "Automatic", "Manual")
         .m$5(
            "Automatic keeps the current behaviour. Manual requires Win next roll or Lose next roll before every lever click"
         )
         .m$g(var1 -> this.n.m$7());
      this.nextLoss = this.key("Lose next roll", InputUtil.UNKNOWN_KEY)
         .m$5("Choose one host loss before clicking the lever; only used in Manual control")
         .m$r(() -> this.rollControl.is("Manual"));
      this.m$2n("Setup");
      this.selectSetup = this.key("Select setup", InputUtil.UNKNOWN_KEY)
         .m$5(
            "Aim and press in order: left dispenser, right dispenser, lever. Optional: a centered pair is detected automatically"
         );
      this.m$2("Select left dispenser", "Set left dispenser", false, () -> this.n.m$h(0));
      this.m$2("Select right dispenser", "Set right dispenser", false, () -> this.n.m$h(1));
      this.m$2("Select lever", "Set lever", false, () -> this.n.m$h(2));
      this.m$2("Reset setup", "Reset local session", false, this.n::m$f)
         .m$5("Clears the selected blocks, cached inventories, local items and armed win");
      this.m$2n("Slot values (1-9)");

      for (int var2 = 0; var2 < 9; var2++) {
         this.slotValues[var2] = this.number("Slot " + (var2 + 1) + " value", var2 + 1, 0.0, 999.0, 1.0, "")
            .m$5(
               "Row " + (var2 / 3 + 1) + ", column " + (var2 % 3 + 1) + "; left to right, top to bottom, on both sides"
            );
      }

      h = this;
   }

   public static GambleRiggerModule m$1f() {
      return h;
   }

   public boolean m$61() {
      return this.isEnabled();
   }

   public abstract FakelootHelper4.HostSlotData m$10(
      int[] var1, boolean[] var2, boolean[] var3, boolean var4, double var5, Boolean var7, RandomGenerator var8
   );

   public Manual m$5v() {
      return this.n;
   }

   private boolean k() {
      return this.rollControl.is("Manual");
   }

   @Override
   public void m$4f() {
      this.n.m$j();
   }

   @Override
   protected void m$41() {
      this.n.m$f();
   }

   @Override
   public String m$31() {
      return this.n.m$a()
         ? "Next: win"
         : (this.n.m$9() ? "Next: loss" : (this.rollControl.is("Manual") ? "Choose win / loss" : this.mode.get()));
   }

   public boolean m$45(Key var1) {
      if (!this.m$61()) {
         return false;
      } else if (this.nextWin.m$1() && this.nextWin.get().equals(var1)) {
         this.n.m$1();
         return true;
      } else if (this.rollControl.is("Manual") && this.nextLoss.m$1() && this.nextLoss.get().equals(var1)) {
         this.n.m$0();
         return true;
      } else if (this.selectSetup.m$1() && this.selectSetup.get().equals(var1)) {
         this.n.m$i();
         return true;
      } else {
         return false;
      }
   }
}
