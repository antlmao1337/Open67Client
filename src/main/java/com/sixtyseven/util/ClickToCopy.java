package com.sixtyseven.util;

import com.sixtyseven.ui.UiHelper2;
import java.net.URI;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.text.ClickEvent.CopyToClipboard;
import net.minecraft.text.ClickEvent.OpenUrl;
import net.minecraft.text.HoverEvent.ShowText;

public final class ClickToCopy {
   private final MutableText k = Text.empty();

   private ClickToCopy() {
   }

   public static ClickToCopy m$6(String var0) {
      ClickToCopy var1 = new ClickToCopy();
      var1.k.append(k("67 ", UiHelper2.m$0()));
      if (var0 != null && !var0.isEmpty()) {
         var1.k.append(k(var0 + "  ", -9344641));
      }

      return var1;
   }

   private static MutableText k(String var0, int var1) {
      return Text.literal(var0).withColor(var1 & 16777215);
   }

   public ClickToCopy text(String var1) {
      this.k.append(k(var1, -5791816));
      return this;
   }

   public ClickToCopy name(String var1) {
      this.k.append(k(var1, -790792));
      return this;
   }

   public ClickToCopy m$8(String var1) {
      this.k.append(k(var1, -9344641));
      return this;
   }

   public ClickToCopy m$7(String var1) {
      this.k.append(k(var1, -11870592));
      return this;
   }

   public ClickToCopy m$9(String var1) {
      this.k.append(k(var1, -2055622));
      return this;
   }

   public ClickToCopy m$2(String var1) {
      this.k.append(k(var1, -219739));
      return this;
   }

   public ClickToCopy m$4(int var1, int var2, int var3) {
      return this.m$5(String.format(Locale.ROOT, "%d %d %d", var1, var2, var3));
   }

   public ClickToCopy m$4(int var1, int var2) {
      return this.m$5(String.format(Locale.ROOT, "%d %d", var1, var2));
   }

   public ClickToCopy m$5(String var1) {
      this.k
         .append(
            Text.literal(var1)
               .styled(
                  var1x -> var1x.withColor(15986424)
                     .withClickEvent(new CopyToClipboard(var1))
                     .withHoverEvent(new ShowText(Text.literal("Click to copy")))
               )
         );
      return this;
   }

   public ClickToCopy link(String var1, String var2) {
      URI var3;
      try {
         var3 = URI.create(var2);
      } catch (IllegalArgumentException var5) {
         return this.text(var1);
      }

      this.k
         .append(
            Text.literal(var1)
               .styled(
                  var2x -> var2x.withColor(UiHelper2.m$0() & 16777215)
                     .withUnderline(true)
                     .withClickEvent(new OpenUrl(var3))
                     .withHoverEvent(new ShowText(Text.literal(var2)))
               )
         );
      return this;
   }

   public ClickToCopy m$1(Text var1) {
      this.k.append(var1);
      return this;
   }

   public Text m$3() {
      return this.k;
   }

   public void send() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      var1.execute(() -> {
         if (var1.player != null) {
            var1.inGameHud.getChatHud().addMessage(this.k);
         }
      });
   }

   public void m$0() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      var1.execute(() -> {
         if (var1.player != null) {
            var1.player.sendMessage(this.k, true);
         }
      });
   }
}
