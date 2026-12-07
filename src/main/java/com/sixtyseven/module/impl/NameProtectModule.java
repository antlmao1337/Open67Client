package com.sixtyseven.module.impl;

import com.mojang.authlib.GameProfile;
import com.sixtyseven.loader.contracts.NameProtectContract;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.setting.SettingHelper5;
import com.sixtyseven.module.setting.SettingHelper7;
import com.sixtyseven.module.setting.SettingHelper8;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.MutableText;
import net.minecraft.text.PlainTextContent;
import net.minecraft.text.Text;
import net.minecraft.text.TextContent;
import net.minecraft.text.TranslatableTextContent;
import org.jspecify.annotations.Nullable;

public abstract class NameProtectModule extends Keybind {
   private static final int u = 256;
   private static NameProtectModule F;
   public final SettingHelper5 ownName;
   public final SettingHelper8 style;
   public final SettingHelper7 selfOnly;
   private final LinkedHashMap<String, String> D = new LinkedHashMap<String, String>(16, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<String, String> var1) {
         return this.size() > 256;
      }
   };
   private @Nullable String h;
   private Map<String, String> x = Map.of();
   private @Nullable Pattern n;
   private @Nullable ClientPlayNetworkHandler K;

   protected abstract NameProtectContract m$1s();

   protected NameProtectModule() {
      super("Name Protect", ModuleCategory.PLAYER, "Hides player names on your screen, for clips and streams.");
      this.ownName = this.add(new SettingHelper5("Your alias", "You", "You", 16))
         .m$5("What your own name is replaced with");
      this.style = this.m$3p("Others", "Aliases", "Aliases", "Blank", "Player #")
         .m$5("How other players' names are replaced");
      this.selfOnly = this.m$o("Self only", false).m$5("Only hide your own name and leave others alone");
      F = this;
   }

   public static @Nullable NameProtectModule active() {
      return F != null && F.isEnabled() ? F : null;
   }

   public String m$69(String var1) {
      NameProtectContract var2 = this.m$1s();
      return var2 == null ? var1 : var2.alias(var1, this.style.get(), this.k(var1), this.ownName.get());
   }

   public @Nullable String m$5c(@Nullable String var1) {
      if (var1 != null && !var1.isEmpty()) {
         this.k_void();
         String var2 = this.k_str(var1);
         return var2.equals(var1) ? null : var2;
      } else {
         return null;
      }
   }

   public Text m$z(Text var1) {
      this.k_void();
      return this.n == null ? var1 : this.k(var1);
   }

   private @Nullable String k() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      return var1.player == null ? null : var1.player.getGameProfile().name();
   }

   private boolean k(String var1) {
      String var2 = this.k();
      return var2 != null && var2.equalsIgnoreCase(var1);
   }

   private void k_void() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      int var2 = var1.player == null ? -1 : var1.player.age;
      String var3 = var2 + "|" + this.selfOnly.on() + "|" + this.style.get() + "|" + this.ownName.get();
      if (!var3.equals(this.h)) {
         this.h = var3;
         this.x = this.k(var1);
         this.n = k(this.x);
      }
   }

   private Map<String, String> k(MinecraftClient var1) {
      LinkedHashMap<String, String> var3 = new LinkedHashMap<>();
      ClientPlayNetworkHandler var4 = var1.getNetworkHandler();
      if (var4 != this.K) {
         this.D.clear();
         this.K = var4;
      }

      String var5 = this.k();
      if (var5 != null && !var5.isEmpty()) {
         this.D.put(var5.toLowerCase(Locale.ROOT), var5);
         var3.put(var5, this.m$69(var5));
      }

      boolean var6 = !this.selfOnly.on();
      if (var4 != null) {
         for (PlayerListEntry var8 : var4.getPlayerList()) {
            GameProfile var9 = var8.getProfile();
            String var10 = var9 == null ? null : var9.name();
            if (var10 != null && !var10.isEmpty()) {
               this.D.put(var10.toLowerCase(Locale.ROOT), var10);
               if (var6) {
                  var3.putIfAbsent(var10, this.m$69(var10));
               }
            }
         }
      }

      if (var6) {
         for (String var12 : new ArrayList<>(this.D.values())) {
            var3.putIfAbsent(var12, this.m$69(var12));
            if (false) {
               return var3;
            }
         }
      }

      var3.entrySet().removeIf(var0 -> ((String)var0.getKey()).equalsIgnoreCase((String)var0.getValue()));
      return var3;
   }

   private static @Nullable Pattern k(Map<String, String> var0) {
      if (var0.isEmpty()) {
         return null;
      } else {
         ArrayList<String> var2 = new ArrayList<>(var0.keySet());
         var2.sort((var0x, var1) -> Integer.compare(var1.length(), var0x.length()));
         StringBuilder var3 = new StringBuilder("(?i)(?<![A-Za-z0-9_])(");
         int var4 = 0;

         while (var4 < var2.size()) {
            if (var4 > 0) {
               var3.append('|');
            }

            var3.append(Pattern.quote((String)var2.get(var4)));
            var4++;
            if (false) {
               break;
            }
         }

         return Pattern.compile(var3.append(")(?![A-Za-z0-9_])").toString());
      }
   }

   private Text k(Text var1) {
      MutableText var4;
      label47: {
         TextContent var3 = var1.getContent();
         if (var3 instanceof PlainTextContent var5) {
            var4 = MutableText.of(PlainTextContent.of(this.k_str(var5.string())));
            if (true) {
               break label47;
            }
         }

         if (var3 instanceof TranslatableTextContent var6) {
            Object[] var7 = var6.getArgs();
            Object[] var8 = new Object[var7.length];

            for (int var9 = 0; var9 < var7.length; var9++) {
               if (var7[var9] instanceof Text var10) {
                  var8[var9] = this.k(var10);
                  if (true) {
                     continue;
                  }
               }

               if (var7[var9] instanceof String var11) {
                  var8[var9] = this.k_str(var11);
                  if (true) {
                     continue;
                  }
               }

               var8[var9] = var7[var9];
            }

            var4 = MutableText.of(new TranslatableTextContent(var6.getKey(), var6.getFallback(), var8));
         } else {
            var4 = MutableText.of(var3);
         }
      }

      var4.setStyle(var1.getStyle());

      for (Text var14 : var1.getSiblings()) {
         var4.append(this.k(var14));
      }

      return var4;
   }

   private String k_str(String var1) {
      if (var1 != null && !var1.isEmpty() && this.n != null) {
         Matcher var3 = this.n.matcher(var1);
         if (!var3.find()) {
            return var1;
         } else {
            StringBuilder var4 = new StringBuilder(var1.length());
            int var5 = 0;

            do {
               String var6 = var3.group(1);
               String var7 = this.X(var6);
               var4.append(var1, var5, var3.start()).append(var7 != null ? var7 : var6);
               var5 = var3.end();
            } while (var3.find());

            return var4.append(var1, var5, var1.length()).toString();
         }
      } else {
         return var1;
      }
   }

   private @Nullable String X(String var1) {
      String var3 = this.x.get(var1);
      if (var3 != null) {
         return var3;
      } else {
         for (Entry var5 : this.x.entrySet()) {
            if (((String)var5.getKey()).equalsIgnoreCase(var1)) {
               return (String)var5.getValue();
            }
         }

         return null;
      }
   }
}
