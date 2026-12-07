package com.sixtyseven.media;

import java.util.Locale;

public record MediaActiveRecord(
   boolean active,
   String app,
   String title,
   String artist,
   String album,
   long durationMs,
   boolean playing,
   boolean canSeek,
   int volume,
   int artVersion,
   long reportedMs
) {
   public static final MediaActiveRecord NONE = new MediaActiveRecord(
      false, "", "", "", "", 0L, false, false, -1, 0, 0L
   );

   public MediaActiveRecord(
      boolean var1,
      String var2,
      String var3,
      String var4,
      String var5,
      long var6,
      boolean var8,
      boolean var9,
      int var10,
      int var11
   ) {
      this(var1, var2, var3, var4, var5, var6, var8, var9, var10, var11, var6);
   }

   public String key() {
      return (this.title + this.artist + this.album).toLowerCase(Locale.ROOT);
   }

   public boolean sameSong(MediaActiveRecord var1) {
      return this.active && var1.active && this.key().equals(var1.key());
   }

   public boolean isSpotify() {
      return this.app.toLowerCase(Locale.ROOT).contains("spotify");
   }

   MediaActiveRecord withPlaying(boolean var1) {
      return new MediaActiveRecord(
         this.active,
         this.app,
         this.title,
         this.artist,
         this.album,
         this.durationMs,
         var1,
         this.canSeek,
         this.volume,
         this.artVersion,
         this.reportedMs
      );
   }

   MediaActiveRecord withVolume(int var1) {
      return new MediaActiveRecord(
         this.active,
         this.app,
         this.title,
         this.artist,
         this.album,
         this.durationMs,
         this.playing,
         this.canSeek,
         var1,
         this.artVersion,
         this.reportedMs
      );
   }
}
