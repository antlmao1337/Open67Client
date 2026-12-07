package com.sixtyseven.radio;

import com.sixtyseven.SixtysevenHelper;
import com.sixtyseven.config.Pink;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import javazoom.jl.decoder.Bitstream;
import javazoom.jl.decoder.BitstreamException;
import javazoom.jl.decoder.Decoder;
import javazoom.jl.decoder.DecoderException;
import javazoom.jl.decoder.Header;
import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.decoder.SampleBuffer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundCategory;
import org.jspecify.annotations.Nullable;

public final class RadioListenerFailed {
   private static final int k = 4;
   private static volatile RadioListenerFailed.@Nullable NestedLA q;
   private static volatile RadioListenerFailed.EnumLC b = RadioListenerFailed.EnumLC.OFF;
   private static volatile @Nullable RadioRecord X;
   private static volatile String O = "";
   private static volatile float l;
   private static volatile String r = "";
   private static final List<Runnable> h = new CopyOnWriteArrayList<>();

   private RadioListenerFailed() {
   }

   public static RadioListenerFailed.EnumLC state() {
      return b;
   }

   public static boolean on() {
      return b == RadioListenerFailed.EnumLC.CONNECTING || b == RadioListenerFailed.EnumLC.PLAYING;
   }

   public static @Nullable RadioRecord m$6() {
      return b == RadioListenerFailed.EnumLC.OFF ? null : X;
   }

   public static @Nullable RadioRecord m$0() {
      String var0 = Pink.m$0().radioStation;
      return var0 != null && !var0.isEmpty() ? RadioRecord.byId(var0) : null;
   }

   public static String song() {
      return O;
   }

   public static float m$1() {
      return b == RadioListenerFailed.EnumLC.PLAYING ? l : 0.0F;
   }

   public static String m$4() {
      return r;
   }

   public static float volume() {
      return Pink.m$0().radioVolume;
   }

   public static void m$5(float var0) {
      Pink.m$0().radioVolume = Math.max(0.0F, Math.min(1.0F, var0));
   }

   public static void m$2(Runnable var0) {
      h.add(var0);
   }

   public static void m$3(RadioRecord var0) {
      synchronized (RadioListenerFailed.class) {
         k();
         Pink.m$0().radioStation = var0.id();
         X = var0;
         O = "";
         l = 0.0F;
         r = "";
         b = RadioListenerFailed.EnumLC.CONNECTING;
         RadioListenerFailed.NestedLA var4 = new RadioListenerFailed.NestedLA(var0);
         q = var4;
         var4.start();
      }

      X();
   }

   public static void m$7() {
      synchronized (RadioListenerFailed.class) {
         k();
         b = RadioListenerFailed.EnumLC.OFF;
         O = "";
         l = 0.0F;
      }

      X();
   }

   public static void step(int var0) {
      RadioRecord var1 = m$6();
      if (var1 == null) {
         var1 = m$0();
      }

      int var2 = RadioRecord.ALL.size();
      int var3 = var1 == null ? -1 : RadioRecord.ALL.indexOf(var1);
      m$3(RadioRecord.ALL.get(var3 < 0 ? (var0 > 0 ? 0 : var2 - 1) : Math.floorMod(var3 + var0, var2)));
   }

   private static void X() {
      for (Runnable var2 : h) {
         try {
            var2.run();
         } catch (RuntimeException var4) {
            SixtysevenHelper.LOG.error("Radio listener failed", (Throwable)var4);
         }
      }
   }

   private static void k() {
      RadioListenerFailed.NestedLA var0 = q;
      q = null;
      if (var0 != null) {
         var0.halt();
      }
   }

   private static float k_float() {
      float var0 = Pink.m$0().radioVolume;
      return var0 * var0 * MinecraftClient.getInstance().options.getCategorySoundVolume(SoundCategory.MASTER);
   }

   public static enum EnumLC {
      OFF,
      CONNECTING,
      PLAYING,
      FAILED;
   }

   private static final class NestedLA extends Thread {
      private final RadioRecord l;
      private volatile boolean k;
      private volatile @Nullable InputStream a;
      private volatile @Nullable SourceDataLine b;
      private byte[] X = new byte[4608];

      NestedLA(RadioRecord var1) {
         super("67client radio");
         this.setDaemon(true);
         this.l = var1;
      }

      private boolean k() {
         return !this.k && RadioListenerFailed.q == this;
      }

      void halt() {
         this.k = true;
         InputStream var1 = this.a;
         if (var1 != null) {
            try {
               var1.close();
            } catch (IOException var3) {
            }
         }

         SourceDataLine var2 = this.b;
         if (var2 != null) {
            var2.stop();
            var2.flush();
         }

         this.interrupt();
      }

      @Override
      public void run() {
         int var2 = 0;

         try {
            while (this.k()) {
               long var3 = System.currentTimeMillis();

               try {
                  this.k_void();
               } catch (LineUnavailableException var13) {
                  this.k("No sound device to play on");
                  return;
               } catch (JavaLayerException | RuntimeException | IOException var14) {
                  if (!this.k()) {
                     return;
                  }

                  SixtysevenHelper.LOG.debug("Radio stream {} dropped", this.l.name(), var14);
               }

               if (!this.k()) {
                  return;
               }

               var2 = System.currentTimeMillis() - var3 > 30000L ? 1 : var2 + 1;
               if (var2 > 4) {
                  this.k(this.l.name() + " isn't reachable right now");
                  return;
               }

               RadioListenerFailed.b = RadioListenerFailed.EnumLC.CONNECTING;
               Thread.sleep(800L * var2);
               if (false) {
                  return;
               }
            }
         } catch (InterruptedException var15) {
         } finally {
            SourceDataLine var8 = this.b;
            if (var8 != null) {
               var8.close();
            }
         }
      }

      private void k(String var1) {
         if (this.k()) {
            RadioListenerFailed.r = var1;
            RadioListenerFailed.b = RadioListenerFailed.EnumLC.FAILED;
            RadioListenerFailed.l = 0.0F;
         }
      }

      private void k_void() throws IOException, JavaLayerException, LineUnavailableException {
         HttpURLConnection var2 = (HttpURLConnection)URI.create(this.l.url()).toURL().openConnection();
         var2.setRequestProperty("Icy-MetaData", "1");
         var2.setRequestProperty("User-Agent", "Mozilla/5.0 (67client radio)");
         var2.setConnectTimeout(8000);
         var2.setReadTimeout(12000);
         int var3 = var2.getResponseCode();
         if (var3 / 100 != 2) {
            var2.disconnect();
            throw new IOException("HTTP " + var3);
         } else {
            int var4 = var2.getHeaderFieldInt("icy-metaint", 0);
            BufferedInputStream var5 = new BufferedInputStream(var2.getInputStream(), 65536);
            Object var6 = var4 > 0 ? new RadioHelper(var5, var4, var1 -> {
               if (this.k()) {
                  RadioListenerFailed.O = var1;
               }
            }) : var5;
            this.a = (InputStream)var6;
            Bitstream var7 = new Bitstream((InputStream)var6);

            try {
               Decoder var8 = new Decoder();
               int var9 = 0;

               while (this.k()) {
                  Header var10 = var7.readFrame();
                  if (var10 == null) {
                     return;
                  }

                  SampleBuffer var11;
                  try {
                     var11 = (SampleBuffer)var8.decodeFrame(var10, var7);
                     var9 = 0;
                  } catch (DecoderException var27) {
                     if (++var9 <= 20) {
                        continue;
                     }

                     throw var27;
                  } finally {
                     var7.closeFrame();
                  }

                  this.k(var11);
               }
            } finally {
               try {
                  var7.close();
               } catch (BitstreamException var26) {
               }

               var2.disconnect();
            }
         }
      }

      private void k(SampleBuffer var1) throws LineUnavailableException {
         SourceDataLine var3 = this.k(var1.getSampleFrequency(), var1.getChannelCount());
         short[] var4 = var1.getBuffer();
         int var5 = var1.getBufferLength();
         if (this.X.length < var5 * 2) {
            this.X = new byte[var5 * 2];
         }

         float var6 = RadioListenerFailed.k_float();
         double var7 = 0.0;
         int var9 = 0;

         while (var9 < var5) {
            short var10 = var4[var9];
            var7 += (double)var10 * var10;
            int var11 = Math.max(-32768, Math.min(32767, Math.round(var10 * var6)));
            this.X[var9 * 2] = (byte)var11;
            this.X[var9 * 2 + 1] = (byte)(var11 >> 8);
            var9++;
            if (false) {
               break;
            }
         }

         float var12 = (float)Math.min(1.0, Math.sqrt(var7 / Math.max(1, var5)) / 9000.0);
         RadioListenerFailed.l = RadioListenerFailed.l * 0.55F + var12 * 0.45F;
         if (RadioListenerFailed.b != RadioListenerFailed.EnumLC.PLAYING && this.k()) {
            RadioListenerFailed.b = RadioListenerFailed.EnumLC.PLAYING;
         }

         var3.write(this.X, 0, var5 * 2);
      }

      private SourceDataLine k(int var1, int var2) throws LineUnavailableException {
         SourceDataLine var3 = this.b;
         if (var3 != null && (int)var3.getFormat().getSampleRate() == var1 && var3.getFormat().getChannels() == var2) {
            return var3;
         } else {
            if (var3 != null) {
               var3.close();
            }

            AudioFormat var4 = new AudioFormat(var1, 16, var2, true, false);
            var3 = AudioSystem.getSourceDataLine(var4);
            var3.open(var4, var1 * var2 * 2 * 3 / 10);
            var3.start();
            this.b = var3;
            if (this.k) {
               var3.stop();
            }

            return var3;
         }
      }
   }
}
