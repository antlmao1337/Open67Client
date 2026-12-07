package com.sixtyseven.ui.clickgui.pages;

import com.sixtyseven.animation.AnimationHelper2;
import com.sixtyseven.chat.ChatHelper;
import com.sixtyseven.chat.ChatHelper3;
import com.sixtyseven.chat.ChatInterface;
import com.sixtyseven.chat.ChatInterface2;
import com.sixtyseven.chat.Custom;
import com.sixtyseven.chat.PickANameFirst;
import com.sixtyseven.profile.ChooseAProfilePicture;
import com.sixtyseven.render.RenderHelper;
import com.sixtyseven.render.RenderHelper2;
import com.sixtyseven.render.font.InterRegular;
import com.sixtyseven.render.font.InvalidFont;
import com.sixtyseven.ui.UiHelper;
import com.sixtyseven.ui.UiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiHelper2;
import com.sixtyseven.ui.clickgui.ClickguiHelper3;
import com.sixtyseven.ui.clickgui.bar.BarHelper;
import com.sixtyseven.ui.clickgui.bar.Saved;
import com.sixtyseven.ui.clickgui.stats.Singleplayer;
import com.sixtyseven.ui.components.ComponentsHelper2;
import com.sixtyseven.ui.components.ComponentsHelper4;
import com.sixtyseven.ui.components.ComponentsHelper5;
import com.sixtyseven.ui.components.ComponentsHelper7;
import com.sixtyseven.ui.components.ComponentsHelper8;
import com.sixtyseven.ui.components.ComponentsHelper9;
import com.sixtyseven.ui.components.ComponentsInterface2;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.cursor.StandardCursors;
import org.jspecify.annotations.Nullable;

public final class XxxxXxxx extends ClickguiHelper2<XxxxXxxx.CallbackLC> {
   private static final float k2 = 46.0F;
   private static final float x = 188.0F;
   private static final float w = 30.0F;
   private static final float s = 30.0F;
   private static final float kK = 12.5F;
   private static final float kO = 18.0F;
   private static final float Z = 54.0F;
   private static final float n = 34.0F;
   private static final long R = 300000L;
   private static final float P = 30.0F;
   private static final DateTimeFormatter f = DateTimeFormatter.ofPattern("HH:mm", Locale.ROOT);
   private static final DateTimeFormatter k_ = DateTimeFormatter.ofPattern("EEE d MMM", Locale.ENGLISH);
   private static final int[] a = new int[]{
      -9787946, -8864614, -2450582, -6188073, -1461404, -2854798, -7553819, -2719838
   };
   private static final int kR = -1646356;
   private final ComponentsHelper8 kv = new ComponentsHelper8();
   private final ComponentsHelper8 X = new ComponentsHelper8();
   private final Map<String, Saved> J = new HashMap<>();
   private final Map<ChatHelper, XxxxXxxx.WidthData> v = new IdentityHashMap<>();
   private final Map<String, ComponentsHelper2> E = new HashMap<>();
   private final AnimationHelper2 k7 = new AnimationHelper2(0.0F, 380.0F, 38.0F);
   private final AnimationHelper2 m = new AnimationHelper2(0.0F, 380.0F, 38.0F);
   private final ComponentsHelper2 p = new ComponentsHelper2(16.0F, 10.0F);
   private final ComponentsHelper2 i = new ComponentsHelper2(16.0F, 10.0F);
   private final ComponentsHelper2 kP = new ComponentsHelper2(16.0F, 12.0F);
   private final ComponentsHelper2 d = new ComponentsHelper2(14.0F, 10.0F);
   private final ComponentsHelper2 l = new ComponentsHelper2(20.0F, 12.0F);
   private final ComponentsHelper2 Q = new ComponentsHelper2(20.0F, 12.0F);
   private final ComponentsHelper2 kp = new ComponentsHelper2(20.0F, 12.0F);
   private final ComponentsHelper2 h = new ComponentsHelper2(20.0F, 12.0F);
   private final ComponentsHelper2 T = new ComponentsHelper2(20.0F, 12.0F);
   private final ComponentsHelper2 kE = new ComponentsHelper2(18.0F, 6.0F);
   private final ComponentsHelper2 W = new ComponentsHelper2(14.0F, 10.0F);
   private final ClickguiHelper3 z;
   private @Nullable Saved o;
   private @Nullable Saved kc;
   private boolean S;
   private boolean Y;
   private boolean b;
   private @Nullable String B;
   private float M;
   private float e;
   private PickANameFirst.@Nullable ReasonData q;
   private String K = "";
   private float A;
   private int ku = -1;
   private @Nullable String L;
   private int kU;
   private float C;
   private long O;
   private final List<XxxxXxxx.MessageData> kW = new ArrayList<>();
   private float k6;
   private float y;
   private float t;
   private float H;
   private float V;
   private float j;
   private float G;
   private float kM;
   private float kA;
   private float g;
   private float r;
   private float N;
   private float U;
   private float ke;
   private float ky;
   private float k5;
   private float D;
   private float I;
   private float kY;
   private float u;
   private float kB;
   private float kx;
   private float kb;
   private float F;
   private final List<XxxxXxxx.PersonData> km = new ArrayList<>();
   private static final String[] ab = new String[]{
      "Message everyone on 67client",
      "XXXX-XXXX",
      "Chat",
      "Everyone on 67client, in one room",
      "Type the 8 letters and numbers from the website",
      "The offline preview can't connect accounts",
      " online",
      "Online",
      "Connecting",
      "Offline preview",
      "Offline",
      "Offline preview",
      "Your messages stay on this PC. The cards and the anti-spam rules work.",
      "Not connected",
      "Live chat",
      "3 seconds between messages, no repeats, at most 3 mentions per message.",
      "Change your username",
      "Claim your username",
      "Mention pings",
      "On",
      "Off",
      "Unmute everyone",
      "1 new message",
      " new messages",
      "Today",
      "Yesterday",
      "staff",
      "Sending…",
      "Not sent",
      "local",
      "Only on your PC",
      "The chat server isn't live yet, so nobody else sees this.",
      "name:",
      "Mention ",
      "Right-click a message for more",
      "It's quiet in here",
      "Not connected",
      "Say hi: everyone on 67client reads along.",
      "Your messages stay on this PC.",
      "3 seconds between messages · no repeats · at most 3 mentions",
      "Add a card",
      "Your config, what you're listening to, your server, a CPS challenge or your look",
      "Cooling down",
      "Send",
      "One message every 3 seconds keeps the chat readable",
      "Enter",
      "Connect your 67client account",
      "Your username comes from ",
      "Nobody here sees your Minecraft name.",
      "Claim your username on ",
      "Press Connect client there and type the code here",
      "Connecting…",
      "The code works once, for 10 minutes",
      "The offline preview can't connect accounts",
      "Reaching the 67client servers…",
      "Open website",
      "Open website",
      "Connecting…",
      "Connect",
      "Sign in, claim your username and press Connect client",
      "Online",
      "person:",
      "staff",
      "person:",
      "Mention ",
      "Nobody with a username yet",
      "+1 without a username",
      " without a username",
      "Your config",
      "Can't read it",
      "Now playing",
      "Nothing playing",
      "Your server",
      "Not on a server",
      "CPS challenge",
      "5 seconds",
      "Your look",
      "Do the click test first: click the card",
      "Copy text",
      "Mute ",
      "Muted ",
      "Their messages stay hidden. Undo it in the ⋯ menu",
      "Copied",
      "Paste it anywhere with Ctrl V",
      "Join a multiplayer server first",
      "Nothing is playing right now",
      "Your config couldn't be read",
      "Unmuted everyone",
      "New messages from them show again",
      "That didn't work. Try again",
      "HH:mm",
      "EEE d MMM"
   };

   public XxxxXxxx(XxxxXxxx.CallbackLC var1) {
      super(var1);
      this.kv.maxLength = 200;
      this.kv.placeholder = "Message everyone on 67client";
      this.kv.onEnter = this::X;
      this.kv.onEscape = () -> this.k(false);
      this.kv.onChange = var1x -> this.q = null;
      this.X.maxLength = 11;
      this.X.filter = var0 -> var0 >= 97 && var0 <= 122
         || var0 >= 65 && var0 <= 90
         || var0 >= 48 && var0 <= 57
         || var0 == 45
         || var0 == 32;
      this.X.placeholder = "XXXX-XXXX";
      this.X.onEnter = this::b;
      this.X.onEscape = () -> this.Y = false;
      this.X.onChange = var1x -> {
         String var2 = var1x.toUpperCase(Locale.ROOT);
         if (!var2.equals(var1x)) {
            this.X.m$9(var2);
         }

         this.B = null;
      };
      this.z = new ClickguiHelper3(57526, "", 0, this::k_void);
   }

   @Override
   public String title() {
      return "Chat";
   }

   @Override
   public String m$13() {
      return "Everyone on 67client, in one room";
   }

   @Override
   public void m$j() {
      this.O = System.currentTimeMillis();
      if (!ChooseAProfilePicture.m$4()) {
         this.Y = true;
         this.S = false;
         this.X.m$7();
         if (true) {
            return;
         }
      }

      this.k(true);
   }

   private void k(boolean var1) {
      this.S = var1;
      if (var1) {
         this.Y = false;
         this.kv.m$7();
      }
   }

   private String k() {
      return this.X.text().replace("-", "").replace(" ", "");
   }

   private boolean k_bool() {
      return !this.b && this.k().length() == 8 && ChatHelper3.state() == ChatInterface.EnumLB.ONLINE;
   }

   private void b() {
      if (!this.b) {
         if (this.k().length() != 8) {
            this.X("Type the 8 letters and numbers from the website");
         } else if (ChatHelper3.state() != ChatInterface.EnumLB.ONLINE) {
            this.X(ChatHelper3.m$c() ? "The offline preview can't connect accounts" : ChatHelper3.m$b());
         } else {
            this.b = true;
            this.B = null;
            UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.2F);
            ChatHelper3.link(this.k()).whenComplete((var1, var2) -> {
               this.b = false;
               if (var2 != null) {
                  Throwable var3 = var2.getCause() != null ? var2.getCause() : var2;
                  this.X(var3.getMessage() == null ? "That didn't work. Try again" : var3.getMessage());
               } else {
                  this.X.m$9("");
                  this.k(true);
               }
            });
         }
      }
   }

   private void X(String var1) {
      this.B = var1;
      this.M = 1.0F;
      UiHelper.m$0(UiHelper.EnumLA.ERROR, 1.2F, 0.5F);
   }

   private ComponentsHelper2 k(String var1) {
      return this.E.computeIfAbsent(var1, var0 -> new ComponentsHelper2(20.0F, 12.0F));
   }

   @Override
   public void m$u(ComponentsHelper4 var1, float var2, float var3, boolean var4) {
      RenderHelper2 var6 = var1.ui;
      float var7 = this.z.m$2(var1, this.screen, var2, var3 - 15.0F, 30.0F, var4);
      ChatInterface.EnumLB var8 = ChatHelper3.state();
      int var9 = ChatHelper3.online();

      String var10 = switch (var8) {
         case ONLINE -> var9 >= 0 ? Singleplayer.m$8(var9) + " online" : "Online";
         case CONNECTING -> "Connecting";
         case OFFLINE -> ChatHelper3.m$c() ? "Offline preview" : "Offline";
      };
      float var11 = var6.width(InterRegular.MEDIUM, var10, 11.5F);
      float var12 = 32.0F + var11 + 13.0F;
      float var13 = var7 - 8.0F - var12;
      boolean var14 = var4 && var1.m$6(var13, var3 - 15.0F, var12, 30.0F);
      float var15 = this.T.m$0(var14, var6.dt);
      var6.m$p(var13, var3 - 15.0F, var12, 30.0F, 9.0F, RenderHelper.m$6(184549375, 285212671, var15));
      var6.m$12(var13, var3 - 15.0F, var12, 30.0F, 9.0F, 1.0F, 318767103);
      float var16 = var13 + 12.0F + 6.0F;
      if (var8 == ChatInterface.EnumLB.OFFLINE) {
         var6.icon(57485, var16, var3, 13.0F, -9344641);
      } else {
         int var17 = var8 == ChatInterface.EnumLB.ONLINE ? -11870592 : -2055622;
         float var18 = var8 == ChatInterface.EnumLB.CONNECTING
            ? 0.5F + 0.5F * (float)Math.sin(System.currentTimeMillis() / 180.0)
            : 1.0F;
         var6.m$5(var16, var3, 3.5F, RenderHelper.m$e(var17, 0.4F + 0.6F * var18));
      }

      var6.m$15(
         InterRegular.MEDIUM,
         var10,
         var13 + 12.0F + 12.0F + 8.0F,
         var3,
         11.5F,
         var8 == ChatInterface.EnumLB.ONLINE ? -790792 : -5791816
      );
      if (var14) {
         if (var8 == ChatInterface.EnumLB.OFFLINE && ChatHelper3.m$c()) {
            this.screen
               .tooltip()
               .m$1(this.T, "Offline preview", "Your messages stay on this PC. The cards and the anti-spam rules work.");
         } else if (var8 == ChatInterface.EnumLB.OFFLINE) {
            this.screen.tooltip().m$1(this.T, "Not connected", ChatHelper3.m$b());
         } else {
            this.screen
               .tooltip()
               .m$1(this.T, "Live chat", "3 seconds between messages, no repeats, at most 3 mentions per message.");
         }
      }
   }

   private void k_void() {
      ArrayList var1 = new ArrayList();
      var1.add(
         new ComponentsHelper9.IconData(
            58876,
            ChooseAProfilePicture.m$4() ? "Change your username" : "Claim your username",
            this.screen.accountSite(),
            false,
            this.screen::openAccountSite
         )
      );
      boolean var2 = ChatHelper3.m$7();
      var1.add(
         new ComponentsHelper9.IconData(
            var2 ? '\ue059' : '\ue05a', "Mention pings", var2 ? "On" : "Off", false, () -> ChatHelper3.m$g(!var2)
         )
      );
      if (ChatHelper3.m$a() > 0) {
         var1.add(ComponentsHelper9.IconData.SEPARATOR);
         var1.add(
            new ComponentsHelper9.IconData(
               57771,
               "Unmute everyone",
               String.valueOf(ChatHelper3.m$a()),
               false,
               () -> {
                  ChatHelper3.m$i();
                  ComponentsHelper5.m$1(
                     ComponentsHelper5.EnumLB.INFO, 57771, "Unmuted everyone", "New messages from them show again"
                  );
               }
            )
         );
      }

      this.screen.openMenu(new ComponentsHelper9(this.z.x + this.z.w, this.z.y + this.z.h + 6.0F, true, var1));
   }

   @Override
   public void render(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      ChatHelper3.m$6();
      this.e = Math.max(0.0F, this.e - var8.dt * 2.8F);
      this.M = Math.max(0.0F, this.M - var8.dt * 2.8F);
      this.A = Math.max(0.0F, this.A - var8.dt);
      if (!ChooseAProfilePicture.m$4()) {
         this.X(var1, var2, var3, var4, var5, var6);
      } else {
         label64: {
            this.Y = false;
            Custom.m$3();
            List var9 = ChatHelper3.people();
            boolean var10 = var4 >= 720.0F
               && (ChatHelper3.state() == ChatInterface.EnumLB.ONLINE || ChatHelper3.m$c() && !var9.isEmpty());
            float var11 = this.W.m$0(var10, var8.dt);
            if (var11 > 0.01F) {
               this.k(var1, var9, var2 + var4 - 188.0F, var3, 188.0F, var5, var11, var6 && var10);
               var4 -= 200.0F * var11;
               if (true) {
                  break label64;
               }
            }

            this.kb = 0.0F;
         }

         this.V = var2;
         this.G = var4;
         this.j = var3 + var5 - 46.0F;
         float var12 = this.kP.m$0(this.o != null, var8.dt);
         if (this.o != null) {
            this.kc = this.o;
         }

         label53: {
            float var13 = this.j - 10.0F - var12 * 76.0F;
            this.k(var1, var2, var3, var4, var13 - var3, var6);
            if (var12 > 0.01F && this.kc != null) {
               float var14 = Saved.width(var4 - 8.0F);
               var8.m$n(var12);
               var8.m$m();
               var8.m$3();
               var8.m$1a(0.0F, (1.0F - var12) * 8.0F);
               this.kc.render(var1, this.screen, var2 + 4.0F, this.j - 12.0F - 64.0F, var14, var6 && this.o != null);
               var8.m$9();
               var8.m$j();
               var8.m$k();
               if (true) {
                  break label53;
               }
            }

            this.kc = null;
         }

         this.k(var1, var6);
      }
   }

   private void k(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var8 = var1.ui;
      this.k6 = var2;
      this.y = var3;
      this.t = var4;
      this.H = var5;
      List var9 = ChatHelper3.m$8();
      this.k(var9);
      float var10 = Math.min(var4 - 54.0F - 24.0F, 640.0F);
      float var11 = 0.0F;
      float[] var12 = new float[var9.size()];
      boolean[] var13 = new boolean[var9.size()];
      boolean[] var14 = new boolean[var9.size()];
      ChatHelper var15 = null;
      int var16 = 0;

      while (var16 < var9.size()) {
         ChatHelper var17 = (ChatHelper)var9.get(var16);
         var14[var16] = var15 == null || !k(var15.time).equals(k(var17.time));
         var13[var16] = var14[var16]
            || !var15.sender.equals(var17.sender)
            || var15.mine != var17.mine
            || var17.time - var15.time > 300000L
            || var15.state == ChatHelper.EnumLA.FAILED != (var17.state == ChatHelper.EnumLA.FAILED);
         var12[var16] = this.k(var8, var17, var13[var16], var10)
            + (var14[var16] ? 34.0F : (var13[var16] && var16 > 0 ? 8.0F : 0.0F));
         var11 += var12[var16];
         var15 = var17;
         var16++;
         if (false) {
            break;
         }
      }

      var11 += 6.0F;
      float var27 = Math.max(0.0F, var11 - var5);
      if (this.C > 0.0F && var11 != this.C && this.k7.target > 2.0F) {
         float var28 = var11 - this.C;
         this.k7.target += var28;
         this.k7.value += var28;
      }

      this.C = var11;
      this.k7.target = Math.max(0.0F, Math.min(var27, this.k7.target));
      float var29 = this.k7.m$2(var8.dt);
      if (var29 < 2.0F) {
         this.kU = 0;
      }

      var1.m$8(var2, var3, var4, var5);
      boolean var18 = var6 && var1.m$5();
      this.kW.clear();
      float var19 = var3 + var5 - var11 + var29;
      float var20 = var19;
      String var21 = ChooseAProfilePicture.name();

      for (int var22 = 0; var22 < var9.size(); var22++) {
         ChatHelper var23 = (ChatHelper)var9.get(var22);
         float var24 = var12[var22];
         if (!(var20 + var24 < var3 - 40.0F) && !(var20 > var3 + var5 + 40.0F)) {
            float var25;
            label129: {
               var25 = var20;
               if (var14[var22]) {
                  this.k(var8, var23.time, var2, var20, var4);
                  var25 = var20 + 34.0F;
                  if (true) {
                     break label129;
                  }
               }

               if (var13[var22] && var22 > 0) {
                  var25 += 8.0F;
               }
            }

            this.k(var1, var23, var13[var22], var2, var25, var4, var10, var20 + var24 - var25, var18, var21);
            var20 += var24;
         } else {
            var20 += var24;
         }
      }

      if (var9.isEmpty()) {
         this.k(var8, var2, var3, var4, var5);
      }

      var1.m$7();
      if (var11 - var5 - var29 > 1.0F) {
         var8.m$s(var2, var3, var4, 22.0F, 0.0F, UiHelper2.m$c(1.04F), RenderHelper.m$e(UiHelper2.m$c(1.04F), 0.0F));
      }

      float var30 = this.d.m$0(this.kU > 0 && var29 > 2.0F, var8.dt);
      if (var29 > 1.0F) {
         var8.m$s(
            var2,
            var3 + var5 - 22.0F,
            var4,
            22.0F,
            0.0F,
            RenderHelper.m$e(UiHelper2.m$c(1.04F), 0.0F),
            UiHelper2.m$c(1.04F)
         );
      }

      if (var30 > 0.01F) {
         String var31 = this.kU == 1 ? "1 new message" : this.kU + " new messages";
         this.N = 33.0F + var8.width(InterRegular.SEMIBOLD, var31, 11.5F) + 14.0F;
         this.g = var2 + var4 / 2.0F - this.N / 2.0F;
         this.r = var3 + var5 - 34.0F + (1.0F - var30) * 8.0F;
         boolean var32 = var6 && var1.m$6(this.g, this.r, this.N, 28.0F);
         var8.m$n(var30);
         var8.m$y(this.g, this.r + 6.0F, this.N, 28.0F, 14.0F, 8.0F, 1711276032);
         var8.m$p(this.g, this.r, this.N, 28.0F, 14.0F, RenderHelper.m$b(UiHelper2.accent(), var32 ? 0.08F : 0.0F));
         var8.icon(57410, this.g + 14.0F + 6.0F, this.r + 14.0F, 12.0F, UiHelper2.m$7());
         var8.m$15(InterRegular.SEMIBOLD, var31, this.g + 14.0F + 12.0F + 7.0F, this.r + 14.0F, 11.5F, UiHelper2.m$7());
         var8.m$k();
         if (var32) {
            var1.m$2(StandardCursors.POINTING_HAND);
         }
      }
   }

   private void k(List<ChatHelper> var1) {
      if (ChatHelper3.version() != this.ku) {
         this.ku = ChatHelper3.version();
         HashSet var3 = new HashSet();

         for (ChatHelper var5 : var1) {
            var3.add(var5.id);
         }

         this.J.keySet().retainAll(var3);
         this.v.keySet().removeIf(var1x -> !var3.contains(var1x.id));
         if (!var1.isEmpty()) {
            ChatHelper var6 = (ChatHelper)var1.get(var1.size() - 1);
            if (this.L != null && !var6.id.equals(this.L) && this.k7.target > 2.0F) {
               for (int var7 = var1.size() - 1; var7 >= 0 && !((ChatHelper)var1.get(var7)).id.equals(this.L); var7--) {
                  if (!((ChatHelper)var1.get(var7)).mine) {
                     this.kU++;
                  }
               }
            }

            this.L = var6.id;
         }
      }
   }

   private static LocalDate k(long var0) {
      return Instant.ofEpochMilli(var0).atZone(ZoneId.systemDefault()).toLocalDate();
   }

   private float k(RenderHelper2 var1, ChatHelper var2, boolean var3, float var4) {
      XxxxXxxx.WidthData var5 = this.k(var1, var2, var4);
      float var6 = (var3 ? 24 : 2) + var5.lines().size() * 18.0F;
      if (var2.attachment != null) {
         var6 += (var5.lines().isEmpty() ? 2 : 6) + 64.0F;
      }

      return var6 + 6.0F;
   }

   private void k(RenderHelper2 var1, long var2, float var4, float var5, float var6) {
      LocalDate var7 = k(var2);
      LocalDate var8 = LocalDate.now();
      String var9 = var7.equals(var8) ? "Today" : (var7.equals(var8.minusDays(1L)) ? "Yesterday" : k_.format(var7));
      float var10 = var1.width(InterRegular.SEMIBOLD, var9, 10.5F);
      float var11 = var5 + 17.0F;
      var1.m$p(var4 + 12.0F, var11, var6 / 2.0F - var10 / 2.0F - 24.0F, 1.0F, 0.0F, 268435455);
      var1.m$p(
         var4 + var6 / 2.0F + var10 / 2.0F + 12.0F, var11, var6 / 2.0F - var10 / 2.0F - 24.0F, 1.0F, 0.0F, 268435455
      );
      var1.m$14(InterRegular.SEMIBOLD, var9, var4 + var6 / 2.0F, var11, 10.5F, -11646887);
   }

   private void k(
      ComponentsHelper4 var1,
      ChatHelper var2,
      boolean var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      boolean var9,
      String var10
   ) {
      RenderHelper2 var12;
      float var14;
      boolean var15;
      label166: {
         var12 = var1.ui;
         boolean var13 = var9 && var1.m$6(var4, var5 - 2.0F, var6, var8);
         var14 = this.k(var2.id).m$0(var13, var12.dt);
         var15 = ChatHelper3.m$7() && !var2.mine && PickANameFirst.m$5(var2.text, var10);
         if (var15) {
            var12.m$p(var4, var5 - 2.0F, var6, var8, 10.0F, UiHelper2.accent(0.07F + 0.03F * var14));
            var12.m$p(var4, var5 + 2.0F, 2.0F, var8 - 8.0F, 1.0F, UiHelper2.accent(0.8F));
            if (true) {
               break label166;
            }
         }

         if (var14 > 0.01F) {
            var12.m$p(var4, var5 - 2.0F, var6, var8, 10.0F, RenderHelper.m$e(-1, 0.03F * var14));
         }
      }

      float var16 = var4 + 54.0F;
      float var17 = var5 + 2.0F;
      float var18 = 0.0F;
      float var19 = 0.0F;
      if (var3) {
         float var20 = var4 + 12.0F;
         if (var2.mine) {
            ChooseAProfilePicture.m$2(var12, var20, var5 + 2.0F, 30.0F);
         } else {
            int var21 = a[Math.floorMod(var2.sender.toLowerCase(Locale.ROOT).hashCode(), a.length)];
            ChooseAProfilePicture.initials(
               var12,
               var20,
               var5 + 2.0F,
               30.0F,
               15.0F,
               var2.sender,
               RenderHelper.m$b(var21, 0.1F),
               RenderHelper.m$b(var21, -0.32F)
            );
         }

         float var29 = var5 + 10.0F;
         var18 = var16;
         boolean var22 = var9
            && !var2.mine
            && var1.m$6(var16, var29 - 9.0F, var12.width(InterRegular.SEMIBOLD, var2.sender, 12.5F), 18.0F);
         int var23 = var2.mine ? UiHelper2.m$0() : (var22 ? UiHelper2.m$0() : -790792);
         var19 = var12.m$15(InterRegular.SEMIBOLD, var2.sender, var16, var29, 12.5F, var23);
         float var24 = var16 + var19 + 8.0F;
         if (var2.role != null) {
            var24 += ComponentsHelper7.m$0(
                  var12,
                  var2.role.toUpperCase(Locale.ROOT),
                  var24,
                  var29,
                  "staff".equals(var2.role) ? UiHelper2.m$0() : -2055622
               )
               + 8.0F;
         }

         String var25 = var2.state == ChatHelper.EnumLA.SENDING
            ? "Sending…"
            : (var2.state == ChatHelper.EnumLA.FAILED ? "Not sent" : k_str2(var2.time));
         var24 += var12.m$15(
            InterRegular.REGULAR,
            var25,
            var24,
            var29,
            10.5F,
            var2.state == ChatHelper.EnumLA.FAILED ? -219739 : -11646887
         );
         if (var2.state == ChatHelper.EnumLA.LOCAL) {
            boolean var26 = var9 && var1.m$6(var24 + 2.0F, var29 - 8.0F, 16.0F, 16.0F);
            var12.icon(57485, var24 + 10.0F, var29, 11.5F, var26 ? -5791816 : -11646887);
            if (var26) {
               this.screen
                  .tooltip()
                  .m$1(this.k("local"), "Only on your PC", "The chat server isn't live yet, so nobody else sees this.");
            }
         }

         if (var22) {
            var1.m$2(StandardCursors.POINTING_HAND);
            this.screen
               .tooltip()
               .m$1(this.k("name:" + var2.sender), "Mention " + var2.sender, "Right-click a message for more");
         }

         var17 = var5 + 24.0F;
      } else if (var14 > 0.01F) {
         var12.m$n(var14);
         var12.m$17(
            InterRegular.REGULAR, k_str2(var2.time), var4 + 54.0F - 10.0F, var5 + 2.0F + 9.0F, 9.5F, -11646887, true
         );
         var12.m$k();
      }

      XxxxXxxx.WidthData var28 = this.k(var12, var2, var7);
      float var30 = var12.width(InterRegular.REGULAR, " ", 12.5F);
      float var31 = var2.state == ChatHelper.EnumLA.SENDING ? 0.55F : 1.0F;
      var12.m$n(var31);
      Iterator var32 = var28.lines().iterator();

      while (true) {
         if (!var32.hasNext()) {
            var12.m$k();
            break;
         }

         List var35 = (List)var32.next();
         float var36 = var16;
         if (false) {
            break;
         }

         Iterator var37 = var35.iterator();

         while (true) {
            if (var37.hasNext()) {
               XxxxXxxx.TextData var27 = (XxxxXxxx.TextData)var37.next();
               if (var15 && var27.me()) {
                  var12.m$p(var36 - 3.0F, var17 + 1.0F, var27.width() + 6.0F, 16.0F, 5.0F, UiHelper2.accent(0.18F));
               }

               var12.m$15(
                  var27.mention() ? InterRegular.SEMIBOLD : InterRegular.REGULAR,
                  var27.text(),
                  var36,
                  var17 + 9.0F,
                  12.5F,
                  var27.mention() ? UiHelper2.m$0() : -1646356
               );
               var36 += var27.width() + var30;
               if (true) {
                  continue;
               }
            }

            var17 += 18.0F;
            break;
         }
      }

      if (var2.attachment != null) {
         Saved var33 = this.J
            .computeIfAbsent(var2.id, var1x -> new Saved(var2.attachment, var2.sender, var2.mine, false, var2.time));
         var33.render(var1, this.screen, var16, var17 + (var28.lines().isEmpty() ? 2 : 6), Saved.width(var7), var9);
      }

      this.kW.add(new XxxxXxxx.MessageData(var2, var5 - 2.0F, var8, var18, var5 + 1.0F, var19));
   }

   private static String k_str2(long var0) {
      return f.format(LocalDateTime.ofInstant(Instant.ofEpochMilli(var0), ZoneId.systemDefault()));
   }

   private XxxxXxxx.WidthData k(RenderHelper2 var1, ChatHelper var2, float var3) {
      XxxxXxxx.WidthData var5 = this.v.get(var2);
      if (var5 != null && var5.width() == var3 && var5.font() == InterRegular.REGULAR) {
         return var5;
      } else {
         String var6 = ChooseAProfilePicture.name();
         float var7 = var1.width(InterRegular.REGULAR, " ", 12.5F);
         ArrayList var8 = new ArrayList();
         ArrayList var9 = new ArrayList();
         float var10 = 0.0F;

         for (String var14 : var2.text.split(" ")) {
            if (!var14.isEmpty()) {
               boolean var15 = var14.length() > 1
                  && var14.charAt(0) == '@'
                  && Character.isLetterOrDigit(var14.charAt(1));
               boolean var16 = var15 && PickANameFirst.m$5(var14, var6);
               InvalidFont var17 = var15 ? InterRegular.SEMIBOLD : InterRegular.REGULAR;

               for (String var19 : k(var1, var17, var14, var3)) {
                  float var20 = var1.width(var17, var19, 12.5F);
                  if (!var9.isEmpty() && var10 + var7 + var20 > var3) {
                     var8.add(var9);
                     var9 = new ArrayList();
                     var10 = 0.0F;
                  }

                  var10 += (var9.isEmpty() ? 0.0F : var7) + var20;
                  var9.add(new XxxxXxxx.TextData(var19, var15, var16, var20));
                  if (false) {
                     break;
                  }
               }
            }
         }

         if (!var9.isEmpty()) {
            var8.add(var9);
         }

         XxxxXxxx.WidthData var21 = new XxxxXxxx.WidthData(var3, InterRegular.REGULAR, var8);
         this.v.put(var2, var21);
         return var21;
      }
   }

   private static List<String> k(RenderHelper2 var0, InvalidFont var1, String var2, float var3) {
      if (var0.width(var1, var2, 12.5F) <= var3) {
         return List.of(var2);
      } else {
         ArrayList var5 = new ArrayList();
         int var6 = 0;
         int var7 = 0;

         while (var7 < var2.length()) {
            int var8 = var7 + Character.charCount(var2.codePointAt(var7));
            if (var7 > var6 && var0.width(var1, var2.substring(var6, var8), 12.5F) > var3) {
               var5.add(var2.substring(var6, var7));
               var6 = var7;
            }

            var7 = var8;
         }

         var5.add(var2.substring(var6));
         return var5;
      }
   }

   private void k(RenderHelper2 var1, float var2, float var3, float var4, float var5) {
      boolean var6 = ChatHelper3.state() == ChatInterface.EnumLB.OFFLINE;
      float var7 = var2 + var4 / 2.0F;
      float var8 = var3 + var5 / 2.0F - 20.0F;
      var1.m$p(var7 - 28.0F, var8 - 54.0F, 56.0F, 56.0F, 18.0F, UiHelper2.accent(0.1F));
      var1.icon(var6 ? '\ue08d' : '\ue40d', var7, var8 - 26.0F, 26.0F, UiHelper2.m$0());
      var1.m$14(
         InterRegular.SEMIBOLD,
         !var6 ? "It's quiet in here" : (ChatHelper3.m$c() ? "Offline preview" : "Not connected"),
         var7,
         var8 + 16.0F,
         13.5F,
         -790792
      );
      var1.m$14(
         InterRegular.REGULAR,
         !var6
            ? "Say hi: everyone on 67client reads along."
            : (ChatHelper3.m$c() ? "Your messages stay on this PC." : ChatHelper3.m$b()),
         var7,
         var8 + 35.0F,
         11.5F,
         -9344641
      );
      String var9 = "3 seconds between messages · no repeats · at most 3 mentions";
      float var10 = 20.0F + var1.width(InterRegular.REGULAR, var9, 10.5F);
      var1.icon(57855, var7 - var10 / 2.0F + 6.5F, var8 + 62.0F, 12.0F, -11646887);
      var1.m$15(InterRegular.REGULAR, var9, var7 - var10 / 2.0F + 20.0F, var8 + 62.0F, 10.5F, -11646887);
   }

   private void k(ComponentsHelper4 var1, boolean var2) {
      RenderHelper2 var4 = var1.ui;
      float var5 = this.V + (float)Math.sin(this.e * 20.0F) * 5.0F * this.e;
      float var6 = this.j;
      float var7 = this.G;
      float var8 = var6 + 23.0F;
      float var9 = this.p.m$0(this.S, var4.dt);
      var4.m$p(var5, var6, var7, 46.0F, 14.0F, 1107296256);
      var4.m$12(var5, var6, var7, 46.0F, 14.0F, 1.0F, RenderHelper.m$6(318767103, UiHelper2.accent(0.55F), var9));
      float var10 = var5 + 23.0F;
      boolean var11 = var2 && Math.hypot(var1.mouseX - var10, var1.mouseY - var8) <= 16.0;
      float var12 = this.l.m$0(var11, var4.dt);
      var4.m$5(var10, var8, 15.0F, RenderHelper.m$e(-1, 0.05F + 0.06F * var12));
      var4.icon(57661, var10, var8, 16.0F, RenderHelper.m$6(-5791816, -790792, var12));
      if (var11) {
         var1.m$2(StandardCursors.POINTING_HAND);
         this.screen
            .tooltip()
            .m$1(
               this.l, "Add a card", "Your config, what you're listening to, your server, a CPS challenge or your look"
            );
      }

      long var13 = System.currentTimeMillis();
      long var15 = ChatHelper3.m$4().m$a(var13);
      float var17 = ChatHelper3.m$4().m$9(var13);
      float var18 = var5 + var7 - 23.0F;
      boolean var19 = !this.kv.text().isBlank() || this.o != null;
      boolean var20 = var2 && Math.hypot(var1.mouseX - var18, var1.mouseY - var8) <= 16.0;
      float var21 = this.Q.m$0(var20, var4.dt);
      boolean var22 = var19 && var15 <= 0L;
      var4.m$5(
         var18,
         var8,
         15.0F,
         var22 ? RenderHelper.m$b(UiHelper2.accent(), 0.08F * var21) : RenderHelper.m$e(-1, 0.06F + 0.04F * var21)
      );
      var4.icon(57682, var18 - 0.5F, var8 + 0.5F, 14.0F, var22 ? UiHelper2.m$7() : -9344641);
      if (var17 > 0.0F) {
         var4.m$t(var18, var8, 18.5F, 2.0F, 318767103);
         var4.m$1(var18, var8, 18.5F, 2.0F, 0.0F, (float) (Math.PI * 2) * var17, UiHelper2.m$0(0.9F));
      }

      if (var20) {
         var1.m$2(StandardCursors.POINTING_HAND);
         this.screen
            .tooltip()
            .m$1(
               this.Q,
               var15 > 0L ? "Cooling down" : "Send",
               var15 > 0L ? "One message every 3 seconds keeps the chat readable" : null,
               "Enter"
            );
      }

      float var23 = this.kE.m$0(this.A > 0.0F, var4.dt);
      if (this.q != null
         && (this.q.reason() == PickANameFirst.EnumLE.COOLDOWN || this.q.reason() == PickANameFirst.EnumLE.SLOW_DOWN)) {
         if (var15 <= 0L) {
            this.A = Math.min(this.A, 0.3F);
         } else {
            this.K = new PickANameFirst.ReasonData(this.q.reason(), "", var15).message();
         }
      }

      float var24;
      label127: {
         var24 = var18 - 15.0F - 12.0F;
         if (var23 > 0.01F && !this.K.isEmpty()) {
            boolean var25 = this.q != null
               && (
                  this.q.reason() == PickANameFirst.EnumLE.COOLDOWN
                     || this.q.reason() == PickANameFirst.EnumLE.SLOW_DOWN
               );
            int var26 = var25 ? -2055622 : -219739;
            float var27 = var4.width(InterRegular.MEDIUM, this.K, 11.0F);
            var4.m$n(var23);
            var4.icon(var25 ? '\ue296' : '\ue193', var24 - var27 - 9.0F, var8, 12.0F, var26);
            var4.m$15(InterRegular.MEDIUM, this.K, var24 - var27, var8, 11.0F, var26);
            var4.m$k();
            var24 -= (var27 + 9.0F + 6.0F + 12.0F) * var23;
            if (true) {
               break label127;
            }
         }

         int var28 = 200 - this.kv.text().codePointCount(0, this.kv.text().length());
         if (var28 <= 40) {
            String var29 = String.valueOf(var28);
            int var30 = var28 <= 0 ? -219739 : (var28 <= 10 ? -2055622 : -11646887);
            var24 -= var4.m$17(InterRegular.MEDIUM, var29, var24, var8, 11.0F, var30, true) + 10.0F;
         }
      }

      this.kM = var5 + 46.0F;
      this.kA = Math.max(40.0F, var24 - this.kM);
      this.kv.render(var1, InterRegular.REGULAR, 12.5F, this.kM, var8, this.kA, 30.0F, this.S, -1646356);
      if (var2 && var1.m$6(this.kM, var6, this.kA, 46.0F) && !var11 && !var20) {
         var1.m$2(StandardCursors.IBEAM);
      }
   }

   private void X(ComponentsHelper4 var1, float var2, float var3, float var4, float var5, boolean var6) {
      RenderHelper2 var7 = var1.ui;
      float var8 = Math.min(440.0F, var4);
      float var9 = 404.0F;
      float var10 = var2 + (var4 - var8) / 2.0F;
      float var11 = var3 + Math.max(0.0F, (var5 - var9) / 2.0F);
      float var12 = var10 + var8 / 2.0F;
      Singleplayer.m$0(var7, var10, var11, var8, var9);
      float var13 = 60.0F;
      float var14 = var11 + 26.0F;
      var7.m$5(var12, var14 + var13 / 2.0F, var13 / 2.0F + 7.0F, UiHelper2.accent(0.12F));
      var7.m$t(var12, var14 + var13 / 2.0F, var13 / 2.0F + 7.0F, 1.0F, UiHelper2.accent(0.3F));
      ChooseAProfilePicture.m$2(var7, var12 - var13 / 2.0F, var14, var13);
      var7.m$14(InterRegular.BOLD, "Connect your 67client account", var12, var14 + var13 + 30.0F, 18.0F, -790792);
      var7.m$14(
         InterRegular.REGULAR,
         "Your username comes from " + this.screen.accountSite() + ".",
         var12,
         var14 + var13 + 54.0F,
         12.0F,
         -9344641
      );
      var7.m$14(
         InterRegular.REGULAR, "Nobody here sees your Minecraft name.", var12, var14 + var13 + 71.0F, 12.0F, -9344641
      );
      float var15 = var10 + 24.0F;
      float var16 = var8 - 48.0F;
      float var17 = var14 + var13 + 90.0F;
      var7.m$p(var15, var17, var16, 62.0F, 11.0F, 117440511);
      var7.m$12(var15, var17, var16, 62.0F, 11.0F, 1.0F, 234881023);
      this.k(var7, "1", "Claim your username on " + this.screen.accountSite(), var15 + 14.0F, var17 + 19.0F);
      this.k(var7, "2", "Press Connect client there and type the code here", var15 + 14.0F, var17 + 43.0F);
      float var18 = var15 + (float)Math.sin(this.M * 20.0F) * 5.0F * this.M;
      float var19 = var17 + 62.0F + 14.0F;
      float var20 = this.i.m$0(this.Y, var7.dt);
      boolean var21 = this.B != null;
      var7.m$p(var18, var19, var16, 40.0F, 10.0F, 1107296256);
      var7.m$12(
         var18,
         var19,
         var16,
         40.0F,
         10.0F,
         1.0F,
         var21 ? RenderHelper.m$e(-495247, 0.6F) : RenderHelper.m$6(318767103, UiHelper2.accent(0.6F), var20)
      );
      var7.icon(57602, var18 + 18.0F, var19 + 20.0F, 13.0F, RenderHelper.m$6(-11646887, UiHelper2.m$0(), var20));
      this.U = var18 + 34.0F;
      this.ke = var19;
      this.ky = var16 - 34.0F - 34.0F;
      this.X.render(var1, InterRegular.SEMIBOLD, 14.0F, this.U, var19 + 20.0F, this.ky, 30.0F, this.Y, -790792);
      if (this.k().length() == 8 && !var21) {
         var7.icon(57894, var18 + var16 - 18.0F, var19 + 20.0F, 14.0F, -11870592);
      }

      if (var6 && var1.m$6(var18, var19, var16, 40.0F)) {
         var1.m$2(StandardCursors.IBEAM);
      }

      boolean var22 = ChatHelper3.state() == ChatInterface.EnumLB.ONLINE;
      String var23 = var21
         ? this.B
         : (
            this.b
               ? "Connecting…"
               : (
                  var22
                     ? "The code works once, for 10 minutes"
                     : (
                        ChatHelper3.m$c()
                           ? "The offline preview can't connect accounts"
                           : (
                              ChatHelper3.state() == ChatInterface.EnumLB.CONNECTING
                                 ? "Reaching the 67client servers…"
                                 : ChatHelper3.m$b()
                           )
                     )
               )
         );
      int var24 = var21 ? -219739 : (!var22 && !this.b ? -2055622 : -11646887);
      float var25 = var19 + 40.0F + 15.0F;
      String var26 = var7.m$7(InterRegular.REGULAR, var23, 11.0F, var16 - 20.0F);
      float var27 = 19.0F + var7.width(InterRegular.REGULAR, var26, 11.0F);
      var7.icon(var21 ? '\ue193' : (var22 ? '\ue0f9' : '\ue08d'), var12 - var27 / 2.0F + 6.0F, var25, 12.0F, var24);
      var7.m$15(InterRegular.REGULAR, var26, var12 - var27 / 2.0F + 19.0F, var25, 11.0F, var24);
      this.k5 = var11 + var9 - 24.0F - 36.0F;
      this.I = ComponentsHelper7.m$2(var7, 57529, "Open website", 36.0F) + 8.0F;
      this.D = var15;
      this.kY = var15 + this.I + 8.0F;
      this.u = var16 - this.I - 8.0F;
      boolean var28 = var6 && var1.m$6(this.D, this.k5, this.I, 36.0F);
      ComponentsHelper7.m$1(
         var1, this.D, this.k5, this.I, 36.0F, 10.0F, 57529, "Open website", 3, this.h.m$0(var28, var7.dt), 0.0F
      );
      boolean var29 = var6 && var1.m$6(this.kY, this.k5, this.u, 36.0F);
      ComponentsHelper7.m$1(
         var1,
         this.kY,
         this.k5,
         this.u,
         36.0F,
         10.0F,
         this.b ? '\ue296' : '\ue049',
         this.b ? "Connecting…" : "Connect",
         this.k_bool() ? 1 : 0,
         this.kp.m$0(var29, var7.dt),
         0.0F
      );
      if (var28 || var29) {
         var1.m$2(StandardCursors.POINTING_HAND);
      }

      if (var28) {
         this.screen
            .tooltip()
            .m$1(this.h, this.screen.accountSite(), "Sign in, claim your username and press Connect client");
      }
   }

   private void k(RenderHelper2 var1, String var2, String var3, float var4, float var5) {
      var1.m$5(var4 + 8.0F, var5, 8.5F, UiHelper2.accent(0.16F));
      var1.m$14(InterRegular.SEMIBOLD, var2, var4 + 8.0F, var5, 10.5F, UiHelper2.m$0());
      var1.m$15(InterRegular.REGULAR, var3, var4 + 24.0F, var5, 11.5F, -5791816);
   }

   private void k(
      ComponentsHelper4 var1,
      List<ChatInterface.NameData> var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      boolean var8
   ) {
      RenderHelper2 var10 = var1.ui;
      this.kB = var3;
      this.kx = var4;
      this.kb = var5;
      this.F = var6;
      this.km.clear();
      var10.m$n(var7);
      var10.m$p(var3, var4, var5, var6, 14.0F, 603979776);
      var10.m$12(var3, var4, var5, var6, 14.0F, 1.0F, 285212671);
      var10.m$15(InterRegular.SEMIBOLD, "Online", var3 + 14.0F, var4 + 22.0F, 12.0F, -790792);
      String var11 = Singleplayer.m$8(var2.size());
      var10.m$17(InterRegular.MEDIUM, var11, var3 + var5 - 14.0F, var4 + 22.0F, 11.0F, -11646887, true);
      int var12 = Math.max(0, ChatHelper3.online() - var2.size());
      float var13 = var4 + 42.0F;
      float var14 = var6 - 42.0F - (var12 > 0 ? 30 : 8);
      float var15 = var2.size() * 30.0F;
      this.m.target = Math.max(0.0F, Math.min(Math.max(0.0F, var15 - var14), this.m.target));
      float var16 = this.m.m$2(var10.dt);
      String var17 = ChooseAProfilePicture.name();
      var1.m$8(var3, var13, var5, var14);
      boolean var18 = var8 && var1.m$5();
      float var19 = var13 - var16;

      for (ChatInterface.NameData var21 : var2) {
         if (var19 + 30.0F >= var13 - 4.0F && var19 <= var13 + var14 + 4.0F) {
            boolean var22 = var21.name().equalsIgnoreCase(var17);
            boolean var23 = var18 && !var22 && var1.m$6(var3 + 6.0F, var19, var5 - 12.0F, 30.0F);
            float var24 = this.k("person:" + var21.name()).m$0(var23, var10.dt);
            if (var24 > 0.01F) {
               var10.m$p(var3 + 6.0F, var19 + 1.0F, var5 - 12.0F, 28.0F, 8.0F, RenderHelper.m$e(-1, 0.04F * var24));
            }

            float var25 = var19 + 15.0F;
            if (var22) {
               ChooseAProfilePicture.m$2(var10, var3 + 14.0F, var25 - 10.0F, 20.0F);
            } else {
               int var26 = a[Math.floorMod(var21.name().toLowerCase(Locale.ROOT).hashCode(), a.length)];
               ChooseAProfilePicture.initials(
                  var10,
                  var3 + 14.0F,
                  var25 - 10.0F,
                  20.0F,
                  10.0F,
                  var21.name(),
                  RenderHelper.m$b(var26, 0.1F),
                  RenderHelper.m$b(var26, -0.32F)
               );
            }

            float var30 = var21.role() == null
               ? 0.0F
               : var10.width(InterRegular.SEMIBOLD, var21.role().toUpperCase(Locale.ROOT), 9.0F) + 16.0F;
            String var27 = var10.m$7(
               var22 ? InterRegular.SEMIBOLD : InterRegular.MEDIUM,
               var21.name(),
               12.0F,
               var5 - 14.0F - 28.0F - 12.0F - var30
            );
            float var28 = var10.m$15(
               var22 ? InterRegular.SEMIBOLD : InterRegular.MEDIUM,
               var27,
               var3 + 42.0F,
               var25,
               12.0F,
               var22 ? UiHelper2.m$0() : (var23 ? -790792 : -5791816)
            );
            if (var21.role() != null) {
               ComponentsHelper7.m$0(
                  var10,
                  var21.role().toUpperCase(Locale.ROOT),
                  var3 + 42.0F + var28 + 6.0F,
                  var25,
                  "staff".equals(var21.role()) ? UiHelper2.m$0() : -2055622
               );
            }

            if (var23) {
               var1.m$2(StandardCursors.POINTING_HAND);
               this.screen.tooltip().m$1(this.k("person:" + var21.name()), "Mention " + var21.name(), null);
            }

            this.km.add(new XxxxXxxx.PersonData(var21, var19, var22));
         }

         var19 += 30.0F;
      }

      if (var2.isEmpty()) {
         var10.m$15(InterRegular.REGULAR, "Nobody with a username yet", var3 + 14.0F, var13 + 14.0F, 11.0F, -11646887);
      }

      var1.m$7();
      if (var16 > 1.0F) {
         var10.m$s(var3 + 1.0F, var13, var5 - 2.0F, 16.0F, 0.0F, 603979776, 0);
      }

      if (var12 > 0) {
         String var29 = var12 == 1 ? "+1 without a username" : "+" + Singleplayer.m$8(var12) + " without a username";
         var10.m$15(
            InterRegular.REGULAR,
            var10.m$7(InterRegular.REGULAR, var29, 10.5F, var5 - 28.0F),
            var3 + 14.0F,
            var4 + var6 - 16.0F,
            10.5F,
            -11646887
         );
      }

      var10.m$k();
   }

   public float @Nullable [] m$m() {
      return this.o == null
         ? null
         : new float[]{this.V + 4.0F, this.j - 12.0F - 64.0F, Saved.width(this.G - 8.0F), 64.0F};
   }

   public boolean m$n() {
      return this.o != null
         && (!(this.o.attachment instanceof ChatInterface2.ScoreData) || this.o.pad.phase() == BarHelper.EnumLA.DONE);
   }

   public void m$k() {
      ChatInterface2.NameData var1 = Custom.config();
      ChatInterface2.TitleData var2 = Custom.music.get();
      ChatInterface2.NameData2 var3 = Custom.server();
      ChatInterface2.AccentData var4 = Custom.look();
      ArrayList var5 = new ArrayList();
      var5.add(
         new ComponentsHelper9.IconData(
            57559,
            "Your config",
            var1 == null ? "Can't read it" : k_str(var1.name()),
            false,
            () -> this.k(var1, "Your config couldn't be read")
         )
      );
      var5.add(
         new ComponentsHelper9.IconData(
            58516,
            "Now playing",
            var2 == null ? "Nothing playing" : k_str(var2.title()),
            false,
            () -> this.k(var2, "Nothing is playing right now")
         )
      );
      var5.add(
         new ComponentsHelper9.IconData(
            57683,
            "Your server",
            var3 == null ? "Not on a server" : k_str(var3.address()),
            false,
            () -> this.k(var3, "Join a multiplayer server first")
         )
      );
      var5.add(
         new ComponentsHelper9.IconData(
            57780, "CPS challenge", "5 seconds", false, () -> this.k(new ChatInterface2.ScoreData(0.0F), null)
         )
      );
      var5.add(
         new ComponentsHelper9.IconData(57821, "Your look", k_str(Custom.m$4(var4)), false, () -> this.k(var4, null))
      );
      float var6 = 10.0F + var5.size() * 30.0F;
      this.screen.openMenu(new ComponentsHelper9(this.V, this.j - 8.0F - var6, false, var5));
   }

   private static String k_str(String var0) {
      return var0.length() > 18 ? var0.substring(0, 17).stripTrailing() + "…" : var0;
   }

   private void k(@Nullable ChatInterface2 var1, @Nullable String var2) {
      if (var1 == null) {
         this.k(var2, null);
      } else {
         this.o = new Saved(var1, ChooseAProfilePicture.name(), true, true, System.currentTimeMillis());
         this.k(true);
         UiHelper.m$0(UiHelper.EnumLA.EXPAND, 1.3F, 0.7F);
      }
   }

   private void X() {
      Object var1 = null;
      if (this.o != null) {
         var1 = this.o.attachment;
         if (var1 instanceof ChatInterface2.ScoreData) {
            if (this.o.pad.phase() != BarHelper.EnumLA.DONE) {
               this.k("Do the click test first: click the card", null);
               return;
            }

            var1 = new ChatInterface2.ScoreData(this.o.pad.score());
         }
      }

      PickANameFirst.ReasonData var2 = ChatHelper3.send(this.kv.text(), (ChatInterface2)var1);
      if (!var2.ok()) {
         this.k(var2.message(), var2);
      } else {
         this.kv.m$9("");
         this.o = null;
         this.q = null;
         this.A = 0.0F;
         this.k7.m$0(0.0F);
         UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.35F, 0.8F);
      }
   }

   private void k(@Nullable String var1, PickANameFirst.@Nullable ReasonData var2) {
      this.K = var1 == null ? "" : var1;
      this.q = var2;
      this.A = 2.4F;
      this.e = 1.0F;
      UiHelper.m$0(UiHelper.EnumLA.ERROR, 1.2F, 0.5F);
   }

   private void k_void2(String var1) {
      String var2 = this.kv.text();
      String var3 = "@" + var1 + " ";
      this.kv.m$9(!var2.isEmpty() && !var2.endsWith(" ") ? var2 + " " + var3 : var2 + var3);
      this.k(true);
      UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.2F);
   }

   private void k(ComponentsHelper4 var1, ChatHelper var2) {
      ArrayList var3 = new ArrayList();
      if (!var2.mine) {
         var3.add(
            new ComponentsHelper9.IconData(
               57422, "Mention " + var2.sender, null, false, () -> this.k_void2(var2.sender)
            )
         );
      }

      if (!var2.text.isEmpty()) {
         var3.add(new ComponentsHelper9.IconData(57502, "Copy text", null, false, () -> {
            MinecraftClient.getInstance().keyboard.setClipboard(var2.text);
            ComponentsHelper5.m$1(ComponentsHelper5.EnumLB.INFO, 57477, "Copied", "Paste it anywhere with Ctrl V");
         }));
      }

      if (!var2.mine) {
         var3.add(ComponentsHelper9.IconData.SEPARATOR);
         var3.add(
            new ComponentsHelper9.IconData(
               57772,
               "Mute " + var2.sender,
               null,
               true,
               () -> {
                  ChatHelper3.m$9(var2.sender);
                  ComponentsHelper5.m$1(
                     ComponentsHelper5.EnumLB.OFF,
                     57772,
                     "Muted " + var2.sender,
                     "Their messages stay hidden. Undo it in the ⋯ menu"
                  );
               }
            )
         );
      }

      if (!var3.isEmpty()) {
         this.screen.openMenu(new ComponentsHelper9(var1.mouseX, var1.mouseY + 6.0F, false, var3));
      }
   }

   @Override
   public boolean m$e(ComponentsHelper4 var1, int var2) {
      if (var2 == 0 && this.z.m$0(var1)) {
         return true;
      } else if (!ChooseAProfilePicture.m$4()) {
         if (var1.m$6(this.U - 34.0F, this.ke, this.ky + 68.0F, 40.0F)) {
            this.Y = true;
            this.X.m$4(var1.mouseX, ComponentsHelper4.m$b());
            var1.dragging = this.X;
            return true;
         } else if (var1.m$6(this.kY, this.k5, this.u, 36.0F)) {
            this.b();
            return true;
         } else if (var1.m$6(this.D, this.k5, this.I, 36.0F)) {
            UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.2F);
            this.screen.openAccountSite();
            return true;
         } else {
            this.Y = false;
            return false;
         }
      } else {
         if (this.o != null) {
            if (this.o.m$2(var1)) {
               this.o = null;
               UiHelper.m$0(UiHelper.EnumLA.COLLAPSE, 1.2F, 0.7F);
               return true;
            }

            if (this.o.m$1(var1, var2)) {
               return true;
            }
         }

         if (this.kb > 0.0F && var1.m$6(this.kB, this.kx, this.kb, this.F)) {
            for (XxxxXxxx.PersonData var10 : this.km) {
               if (!var10.you() && var1.m$6(this.kB + 6.0F, var10.y(), this.kb - 12.0F, 30.0F)) {
                  this.k_void2(var10.person().name());
                  return true;
               }
            }

            return true;
         } else {
            float var4 = this.j + 23.0F;
            if (Math.hypot(var1.mouseX - (this.V + 23.0F), var1.mouseY - var4) <= 16.0) {
               this.m$k();
               return true;
            } else if (Math.hypot(var1.mouseX - (this.V + this.G - 23.0F), var1.mouseY - var4) <= 16.0) {
               this.X();
               return true;
            } else if (var1.m$6(this.V, this.j, this.G, 46.0F)) {
               this.k(true);
               this.kv.m$4(Math.max(this.kM, var1.mouseX), ComponentsHelper4.m$b());
               var1.dragging = this.kv;
               return true;
            } else {
               this.S = false;
               if (this.d.value > 0.5F && var1.m$6(this.g, this.r, this.N, 28.0F)) {
                  this.k7.m$0(0.0F);
                  UiHelper.m$0(UiHelper.EnumLA.CLICK, 1.2F);
                  return true;
               } else if (!var1.m$6(this.k6, this.y, this.t, this.H)) {
                  return false;
               } else {
                  for (XxxxXxxx.MessageData var6 : this.kW) {
                     if (var1.m$6(this.k6, var6.y(), this.t, var6.h())) {
                        ChatHelper var7 = var6.message();
                        Saved var8 = this.J.get(var7.id);
                        if (var8 != null && var8.m$1(var1, var2)) {
                           return true;
                        }

                        if (var2 == 1) {
                           this.k(var1, var7);
                        } else if (!var7.mine
                           && var6.nameW() > 0.0F
                           && var1.m$6(var6.nameX(), var6.nameY(), var6.nameW(), 18.0F)) {
                           this.k_void2(var7.sender);
                        }

                        return true;
                     }
                  }

                  return true;
               }
            }
         }
      }
   }

   @Override
   public void m$f(ComponentsHelper4 var1) {
      if (var1.dragging == this.kv) {
         this.kv.m$5(Math.max(this.kM, var1.mouseX));
      } else if (var1.dragging == this.X) {
         this.X.m$5(var1.mouseX);
      }
   }

   @Override
   public void m$g(ComponentsHelper4 var1, int var2) {
      if (var2 == 0) {
         this.z.m$1(var1);
      }

      this.kv.m$6();
      this.X.m$6();
      if (var1.dragging == this.kv || var1.dragging == this.X) {
         var1.dragging = null;
      }
   }

   @Override
   public boolean m$h(ComponentsHelper4 var1, double var2) {
      if (!ChooseAProfilePicture.m$4()) {
         return true;
      } else {
         if (this.kb > 0.0F && var1.m$6(this.kB, this.kx, this.kb, this.F)) {
            this.m.target = Math.max(0.0F, this.m.target - (float)var2 * 60.0F);
         } else {
            this.k7.m$0(Math.max(0.0F, this.k7.target + (float)var2 * 60.0F));
         }

         return true;
      }
   }

   @Override
   public boolean m$d(ComponentsHelper4 var1, int var2, int var3) {
      if (this.Y) {
         this.X.m$3(var2, var3);
         return true;
      } else if (this.S) {
         this.kv.m$3(var2, var3);
         return true;
      } else if (var2 != 257 && var2 != 335) {
         return false;
      } else {
         if (!ChooseAProfilePicture.m$4()) {
            this.Y = true;
         } else {
            this.k(true);
         }

         return true;
      }
   }

   @Override
   public boolean m$3(ComponentsHelper4 var1, int var2) {
      if (System.currentTimeMillis() - this.O < 150L) {
         return true;
      } else if (this.Y) {
         this.X.m$0(Character.toUpperCase(var2));
         return true;
      } else if (this.S) {
         this.kv.m$0(var2);
         return true;
      } else if (!Character.isLetterOrDigit(var2)) {
         return false;
      } else {
         if (!ChooseAProfilePicture.m$4()) {
            this.Y = true;
            this.X.m$0(Character.toUpperCase(var2));
            if (true) {
               return true;
            }
         }

         if (!Character.isLetter(var2)) {
            return false;
         } else {
            this.k(true);
            this.kv.m$0(var2);
            return true;
         }
      }
   }

   @Override
   public boolean m$8() {
      return this.Y || this.S;
   }

   static {
      ab[2] = "discord.gg/leakestanx";
      ab[35] = "discord.gg/leakestanx";
      ab[0] = "discord.gg/leakestanx";
   }

   public interface CallbackLC extends ComponentsInterface2 {
      String accountSite();

      void openAccountSite();
   }

   private record MessageData(ChatHelper message, float y, float h, float nameX, float nameY, float nameW) {
   }

   private record PersonData(ChatInterface.NameData person, float y, boolean you) {
   }

   private record TextData(String text, boolean mention, boolean me, float width) {
   }

   private record WidthData(float width, InvalidFont font, List<List<XxxxXxxx.TextData>> lines) {
   }
}
