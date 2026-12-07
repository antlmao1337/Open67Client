package com.sixtyseven.emotes.choreography;

import java.util.function.DoubleSupplier;
import net.minecraft.client.sound.MovingSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundInstance.AttenuationType;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;

public final class ChoreographyHelper7 extends MovingSoundInstance {
   private final DoubleSupplier k;

   public ChoreographyHelper7(SoundEvent var1, DoubleSupplier var2) {
      super(var1, SoundCategory.MASTER, SoundInstance.createRandom());
      this.k = var2;
      this.volume = (float)var2.getAsDouble();
      this.pitch = 1.0F;
      this.relative = true;
      this.attenuationType = AttenuationType.NONE;
      this.repeat = false;
   }

   public void cancel() {
      this.setDone();
   }

   @Override
   public boolean canPlay() {
      return !this.isDone();
   }

   @Override
   public void tick() {
      this.volume = (float)this.k.getAsDouble();
   }
}
