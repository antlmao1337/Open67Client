package com.sixtyseven.skins.model;

import com.sixtyseven.skins.model.impl.ArchivePedroSkinModel;
import com.sixtyseven.skins.model.impl.BallerinaCappuccinaSkinModel;
import com.sixtyseven.skins.model.impl.BatmanSkinModel;
import com.sixtyseven.skins.model.impl.BonnieSkinModel;
import com.sixtyseven.skins.model.impl.BreckieHillSkinModel;
import com.sixtyseven.skins.model.impl.CharizardSkinModel;
import com.sixtyseven.skins.model.impl.CharlieKirkSkinModel;
import com.sixtyseven.skins.model.impl.DancingBananaSkinModel;
import com.sixtyseven.skins.model.impl.GhostAzraelSkinModel;
import com.sixtyseven.skins.model.impl.HitlerSkinModel;
import com.sixtyseven.skins.model.impl.JohnnySinsSkinModel;
import com.sixtyseven.skins.model.impl.JuriHanSkinModel;
import com.sixtyseven.skins.model.impl.RicoSkinModel;
import com.sixtyseven.skins.model.impl.SixSevenKidSkinModel;
import com.sixtyseven.skins.model.impl.SixSevenSkinModel;
import com.sixtyseven.skins.model.impl.SkibidiToiletSkinModel;
import com.sixtyseven.skins.model.impl.SpongebobSkinModel;
import com.sixtyseven.skins.model.impl.TungTungSahurSkinModel;
import com.sixtyseven.skins.model.impl.VeritySkinModel;
import java.util.List;

public final class ModelHelper3 {
   public static final List<ModelHelper16> ALL = List.of(
      new TungTungSahurSkinModel(),
      new SkibidiToiletSkinModel(),
      new JohnnySinsSkinModel(),
      new BreckieHillSkinModel(),
      new ArchivePedroSkinModel(),
      new CharlieKirkSkinModel(),
      new HitlerSkinModel(),
      new SpongebobSkinModel(),
      new VeritySkinModel(),
      new BatmanSkinModel(),
      new CharizardSkinModel(),
      new BonnieSkinModel(),
      new GhostAzraelSkinModel(),
      new JuriHanSkinModel(),
      new RicoSkinModel(),
      new DancingBananaSkinModel(),
      new BallerinaCappuccinaSkinModel(),
      new SixSevenSkinModel(),
      new SixSevenKidSkinModel()
   );

   private ModelHelper3() {
   }

   public static ModelHelper16 m$0(String var0) {
      for (ModelHelper16 var3 : ALL) {
         if (var3.id.equals(var0)) {
            return var3;
         }
      }

      return null;
   }
}
