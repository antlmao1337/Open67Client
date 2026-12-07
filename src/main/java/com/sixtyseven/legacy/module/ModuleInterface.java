package com.sixtyseven.legacy.module;

import com.sixtyseven.legacy.module.impl.AimAssistModule;

public interface ModuleInterface {
   double[] computePixels(AimAssistModule var1, double var2, double var4, double var6);

   void reset();
}
