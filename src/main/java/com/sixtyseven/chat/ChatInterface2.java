package com.sixtyseven.chat;

import java.util.Locale;

public sealed interface ChatInterface2
   permits ChatInterface2.NameData,
   ChatInterface2.TitleData,
   ChatInterface2.NameData2,
   ChatInterface2.ScoreData,
   ChatInterface2.AccentData {
   int MAX_TEXT = 80;
   int MAX_CONFIG = 65536;
   int MAX_ICON = 16384;
   float MAX_CPS = 30.0F;

   String key();

   boolean valid();

   default ChatInterface2 cleaned() {
      return (ChatInterface2)(switch (this) {
         case ChatInterface2.NameData var3 -> new ChatInterface2.NameData(
            PickANameFirst.m$3(var3.name()), var3.enabled(), var3.total(), var3.json()
         );
         case ChatInterface2.TitleData var4 -> new ChatInterface2.TitleData(
            PickANameFirst.m$3(var4.title()),
            PickANameFirst.m$3(var4.artist()),
            PickANameFirst.m$3(var4.app()),
            var4.playing()
         );
         case ChatInterface2.NameData2 var5 -> new ChatInterface2.NameData2(
            PickANameFirst.m$3(var5.name()), var5.address().trim(), var5.online(), var5.max(), var5.icon()
         );
         case ChatInterface2.ScoreData var6 -> var6;
         case ChatInterface2.AccentData var7 -> var7;
         default -> throw new MatchException(null, null);
      });
   }

   private static boolean k(String var0) {
      return var0 != null && var0.length() <= 80;
   }

   public record AccentData(String accent, String banner) implements ChatInterface2 {
      @Override
      public String key() {
         return "look:" + this.accent + ":" + this.banner;
      }

      @Override
      public boolean valid() {
         return ChatInterface2.k(this.accent) && ChatInterface2.k(this.banner);
      }
   }

   public record NameData(String name, int enabled, int total, String json) implements ChatInterface2 {
      @Override
      public String key() {
         return "config:" + this.name.toLowerCase(Locale.ROOT) + ":" + this.json.hashCode();
      }

      @Override
      public boolean valid() {
         return ChatInterface2.k(this.name)
            && !this.name.isBlank()
            && this.json != null
            && this.json.length() <= 65536
            && this.enabled >= 0
            && this.total >= this.enabled;
      }
   }

   public record NameData2(String name, String address, int online, int max, String icon) implements ChatInterface2 {
      @Override
      public String key() {
         return "server:" + this.address.toLowerCase(Locale.ROOT);
      }

      @Override
      public boolean valid() {
         return ChatInterface2.k(this.name)
            && !this.name.isBlank()
            && ChatInterface2.k(this.address)
            && !this.address.isBlank()
            && this.address.indexOf(32) < 0
            && (this.icon == null || this.icon.length() <= 16384);
      }
   }

   public record ScoreData(float score) implements ChatInterface2 {
      public static final float SECONDS = 5.0F;

      @Override
      public String key() {
         return "cps:" + Math.round(this.score * 10.0F);
      }

      @Override
      public boolean valid() {
         return this.score > 0.0F && this.score <= 30.0F;
      }
   }

   public record TitleData(String title, String artist, String app, boolean playing) implements ChatInterface2 {
      @Override
      public String key() {
         return "song:" + this.title.toLowerCase(Locale.ROOT) + ":" + this.artist.toLowerCase(Locale.ROOT);
      }

      @Override
      public boolean valid() {
         return ChatInterface2.k(this.title)
            && !this.title.isBlank()
            && ChatInterface2.k(this.artist)
            && ChatInterface2.k(this.app);
      }
   }
}
