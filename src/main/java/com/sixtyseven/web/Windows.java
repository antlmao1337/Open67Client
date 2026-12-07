package com.sixtyseven.web;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.sixtyseven.SixtysevenHelper;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.cursor.Cursor;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.texture.TextureSetup;
import org.cef.CefBrowserSettings;
import org.cef.CefClient;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.browser.OffscreenCefBrowser;
import org.cef.callback.CefContextMenuParams;
import org.cef.callback.CefJSDialogCallback;
import org.cef.callback.CefMenuModel;
import org.cef.handler.CefContextMenuHandlerAdapter;
import org.cef.handler.CefDisplayHandlerAdapter;
import org.cef.handler.CefJSDialogHandlerAdapter;
import org.cef.handler.CefLifeSpanHandlerAdapter;
import org.cef.handler.CefLoadHandlerAdapter;
import org.cef.handler.CefRequestHandlerAdapter;
import org.cef.handler.CefJSDialogHandler.JSDialogType;
import org.cef.handler.CefRequestHandler.TerminationStatus;
import org.cef.misc.BoolRef;
import org.jspecify.annotations.Nullable;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.system.MemoryUtil;

public final class Windows implements OffscreenCefBrowser.CallbackLC {
   private static final List<Windows> v = new CopyOnWriteArrayList<>();
   private static final double[] u = new double[]{0.5, 0.67, 0.75, 0.8, 0.9, 1.0, 1.1, 1.25, 1.5, 1.75, 2.0};
   private static final int E = 5;
   private static final int K = 60;
   private static final boolean Q = System.getProperty("os.name", "").startsWith("Windows");
   private final OffscreenCefBrowser x;
   private final Windows.NestedLA z = new Windows.NestedLA("67client web page");
   private final Windows.NestedLA q = new Windows.NestedLA("67client web popup");
   private volatile Rectangle k;
   private volatile double t;
   private volatile @Nullable Rectangle R;
   private volatile boolean m;
   private volatile int i = 0;
   private volatile String L;
   private volatile String A = "";
   private volatile String h = "";
   private volatile boolean S = true;
   private volatile boolean F;
   private volatile boolean Z;
   private volatile boolean w;
   private int l;
   private int X = 0;
   private long o;
   private int C;
   private int b;
   private int B;
   private int r;
   private int a;
   private boolean D;
   private boolean y;
   private int n = 5;
   private double V;
   private long O = System.nanoTime();
   private boolean s = true;
   private boolean I;

   Windows(CefClient var1, String var2, int var3, int var4, double var5) {
      this.L = var2;
      this.k = new Rectangle(0, 0, Math.max(1, var3), Math.max(1, var4));
      this.t = var5;
      CefBrowserSettings var9 = new CefBrowserSettings();
      var9.windowless_frame_rate = 60;
      this.x = new OffscreenCefBrowser(var1, var2, var9, this);
      this.x.setCloseAllowed();
      v.add(this);
      this.x.createImmediately();
   }

   static @Nullable Windows m$g(CefBrowser var0) {
      for (Windows var3 : v) {
         if (var3.x == var0) {
            return var3;
         }
      }

      return null;
   }

   public String m$r() {
      return this.L;
   }

   public String title() {
      return this.A;
   }

   public String status() {
      return this.h;
   }

   public boolean m$b() {
      return this.S;
   }

   public boolean m$1() {
      return this.F;
   }

   public boolean m$2() {
      return this.Z;
   }

   public boolean m$4() {
      return this.w;
   }

   public boolean m$6() {
      return this.y;
   }

   public int m$s() {
      return (int)Math.round(u[this.n] * 100.0);
   }

   public static String host(String var0) {
      try {
         String var1 = URI.create(var0).getHost();
         if (var1 != null) {
            return var1.startsWith("www.") ? var1.substring(4) : var1;
         }
      } catch (IllegalArgumentException var2) {
      }

      return var0 == null ? "" : var0;
   }

   public Cursor cursor() {
      return switch (this.i) {
         case 1 -> StandardCursors.CROSSHAIR;
         case 2 -> StandardCursors.IBEAM;
         default -> Cursor.DEFAULT;
         case 8, 9 -> StandardCursors.RESIZE_NS;
         case 10, 11 -> StandardCursors.RESIZE_EW;
         case 12 -> StandardCursors.POINTING_HAND;
         case 13 -> StandardCursors.RESIZE_ALL;
      };
   }

   public void m$a(String var1) {
      this.w = false;
      this.x.loadURL(var1);
   }

   public void m$0() {
      if (this.F) {
         this.x.goBack();
      }
   }

   public void m$7() {
      if (this.Z) {
         this.x.goForward();
      }
   }

   public void m$j() {
      this.w = false;
      this.x.reload();
   }

   public void m$m() {
      this.x.stopLoad();
   }

   public void m$l(String var1) {
      this.x.executeJavaScript(var1, this.L, 0);
   }

   public void zoom(int var1) {
      this.n = var1 == 0 ? 5 : Math.max(0, Math.min(u.length - 1, this.n + var1));
      this.x.setZoomLevel(Math.log(u[this.n]) / Math.log(1.2));
   }

   public void m$k(int var1, int var2, double var3) {
      var1 = Math.max(1, var1);
      var2 = Math.max(1, var2);
      Rectangle var5 = this.k;
      if (var5.width != var1 || var5.height != var2 || Math.abs(this.t - var3) > 0.001) {
         this.k = new Rectangle(0, 0, var1, var2);
         this.t = var3;
         this.x.resized(var1, var2);
      }
   }

   public void m$q() {
      this.O = System.nanoTime();
      if (!this.s) {
         this.s = true;
         this.x.setWindowlessFrameRate(60);
      }

      this.z.m$1();
      if (this.m) {
         this.q.m$1();
      }
   }

   public @Nullable TextureSetup m$n() {
      return this.z.setup;
   }

   public @Nullable TextureSetup m$i() {
      return this.m ? this.q.setup : null;
   }

   public @Nullable Rectangle m$h() {
      return this.m ? this.R : null;
   }

   static void m$o() {
      Throwable var1 = OffscreenCefBrowser.lastError;
      if (var1 != null) {
         OffscreenCefBrowser.lastError = null;
         SixtysevenHelper.LOG.warn("Web view: a Chromium callback failed", var1);
      }

      long var2 = System.nanoTime();

      for (Windows var5 : v) {
         if (var5.s && var2 - var5.O > 400000000L) {
            var5.s = false;
            var5.x.setWindowlessFrameRate(1);
            var5.m$5(false);
            var5.m$d();
            CookieFlushFailed.m$0();
         }
      }
   }

   public void close() {
      if (!this.I) {
         this.I = true;
         v.remove(this);
         this.x.close(true);
         this.z.m$0();
         this.q.m$0();
      }
   }

   static void m$3() {
      for (Windows var2 : v) {
         var2.close();
         if (false) {
            break;
         }
      }
   }

   public void m$5(boolean var1) {
      if (this.y != var1) {
         this.y = var1;
         this.x.setFocus(var1);
      }
   }

   public void m$e(int var1, int var2, int var3) {
      this.r = var1;
      this.a = var2;
      this.D = true;
      int var4 = this.l != 0 ? 506 : 503;
      this.k(var4, var1, var2, WebHelper.m$0(var3, this.l), 0, 0);
   }

   public void m$d() {
      if (this.D && this.l == 0) {
         this.D = false;
         this.k(505, this.r, this.a, 0, 0, 0);
      }
   }

   public boolean m$8() {
      return this.l != 0;
   }

   public void m$c(int var1, int var2, int var3, boolean var4, int var5) {
      byte var7 = switch (var3) {
         case 0 -> 1;
         case 1 -> 3;
         case 2 -> 2;
         default -> 0;
      };
      if (var7 == 0) {
         if (var4 && var3 == 3) {
            this.m$0();
         } else if (var4 && var3 == 4) {
            this.m$7();
         }
      } else {
         short var8 = switch (var7) {
            case 1 -> 1024;
            case 2 -> 2048;
            default -> 4096;
         };
         this.r = var1;
         this.a = var2;
         if (var4) {
            long var9 = System.currentTimeMillis();
            boolean var11 = var7 == this.X
               && var9 - this.o < 450L
               && Math.abs(var1 - this.C) <= 4
               && Math.abs(var2 - this.b) <= 4;
            this.B = var11 ? Math.min(3, this.B + 1) : 1;
            this.X = var7;
            this.o = var9;
            this.C = var1;
            this.b = var2;
            this.l |= var8;
            this.k(501, var1, var2, WebHelper.m$0(var5, this.l), this.B, var7);
            if (true) {
               return;
            }
         }

         if ((this.l & var8) != 0) {
            this.l &= ~var8;
            this.k(502, var1, var2, WebHelper.m$0(var5, this.l), Math.max(1, this.B), var7);
         }
      }
   }

   public void m$f(int var1, int var2, double var3, int var5) {
      this.V += var3 * 100.0;
      int var6 = (int)this.V;
      if (var6 != 0) {
         this.V -= var6;
         this.x
            .wheel(
               new MouseWheelEvent(
                  this.x.getUIComponent(),
                  507,
                  System.currentTimeMillis(),
                  WebHelper.m$0(var5, this.l),
                  var1,
                  var2,
                  var1,
                  var2,
                  0,
                  false,
                  1,
                  1,
                  var6
               )
            );
      }
   }

   public void key(int var1, int var2, int var3, boolean var4) {
      if (var2 <= 0) {
         var2 = Math.max(0, GLFW.glfwGetKeyScancode(var1));
      }

      int var6 = WebHelper.m$0(var3, 0);
      char var7 = '\uffff';
      String var8 = GLFW.glfwGetKeyName(var1, var2);
      if (var8 != null && var8.length() == 1) {
         var7 = var8.charAt(0);
      }

      this.x.key(new Windows.NestedLI(var4 ? 401 : 402, var6, WebHelper.m$1(var1), var7, var2 & 0xFF));
      if (var4) {
         int var9 = switch (var1) {
            case 257, 335 -> Q ? 13 : 10;
            case 258 -> 9;
            case 259 -> 8;
            default -> 0;
         };
         if (var9 != 0) {
            this.x.key(new Windows.NestedLI(400, var6, 0, (char)var9, 0L));
         }
      }
   }

   public void m$p(int var1, int var2) {
      for (char var7 : Character.toChars(var1)) {
         this.x.key(new Windows.NestedLI(400, WebHelper.m$0(var2, 0), 0, var7, 0L));
         if (false) {
            break;
         }
      }
   }

   private void k(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.x
         .mouse(
            new MouseEvent(
               this.x.getUIComponent(),
               var1,
               System.currentTimeMillis(),
               var4,
               var2,
               var3,
               var2,
               var3,
               var5,
               false,
               var6
            )
         );
   }

   @Override
   public Rectangle viewRect() {
      return this.k;
   }

   @Override
   public double scaleFactor() {
      return this.t;
   }

   @Override
   public void paint(boolean var1, Rectangle[] var2, ByteBuffer var3, int var4, int var5) {
      if (!this.I) {
         k("paint", () -> (var1 ? this.q : this.z).paint(var2, var3, var4, var5));
      }
   }

   @Override
   public void popupShow(boolean var1) {
      this.m = var1;
      if (!var1) {
         this.R = null;
      }
   }

   @Override
   public void popupSize(Rectangle var1) {
      this.R = new Rectangle(var1);
   }

   @Override
   public void cursor(int var1) {
      this.i = var1;
   }

   static void m$9(CefClient var0) {
      var0.addDisplayHandler(new CefDisplayHandlerAdapter() {
         @Override
         public void onAddressChange(CefBrowser var1, CefFrame var2, String var3) {
            Windows.k("address", () -> {
               Windows var3x = Windows.m$g(var1);
               if (var3x != null && var3 != null && (var2 == null || var2.isMain())) {
                  var3x.L = var3;
               }
            });
         }

         @Override
         public void onTitleChange(CefBrowser var1, String var2) {
            Windows var3 = Windows.m$g(var1);
            if (var3 != null) {
               var3.A = var2 == null ? "" : var2;
            }
         }

         @Override
         public void onStatusMessage(CefBrowser var1, String var2) {
            Windows var3 = Windows.m$g(var1);
            if (var3 != null) {
               var3.h = var2 == null ? "" : var2;
            }
         }
      });
      var0.addLoadHandler(new CefLoadHandlerAdapter() {
         @Override
         public void onLoadingStateChange(CefBrowser var1, boolean var2, boolean var3, boolean var4) {
            Windows var5 = Windows.m$g(var1);
            if (var5 != null) {
               var5.S = var2;
               var5.F = var3;
               var5.Z = var4;
            }
         }
      });
      var0.addLifeSpanHandler(new CefLifeSpanHandlerAdapter() {
         @Override
         public boolean onBeforePopup(CefBrowser var1, CefFrame var2, String var3, String var4) {
            Windows var5 = Windows.m$g(var1);
            if (var5 != null && var3 != null && !var3.isBlank() && !var3.startsWith("about:")) {
               MinecraftClient.getInstance().execute(() -> var5.m$a(var3));
            }

            return true;
         }
      });
      var0.addContextMenuHandler(new CefContextMenuHandlerAdapter() {
         @Override
         public void onBeforeContextMenu(CefBrowser var1, CefFrame var2, CefContextMenuParams var3, CefMenuModel var4) {
            Windows.k("context menu", var4::clear);
         }
      });
      var0.addJSDialogHandler(
         new CefJSDialogHandlerAdapter() {
            @Override
            public boolean onJSDialog(
               CefBrowser var1,
               String var2,
               JSDialogType var3,
               String var4,
               String var5,
               CefJSDialogCallback var6,
               BoolRef var7
            ) {
               if (var3 != JSDialogType.JSDIALOGTYPE_ALERT) {
                  return false;
               } else {
                  String var8 = Windows.host(var2);
                  String var9 = var4 == null ? "" : var4.strip();
                  String var10 = var9.length() > 140 ? var9.substring(0, 139) + "…" : var9;
                  MinecraftClient.getInstance().execute(() -> CookieFlushFailed.alert(var8, var10));
                  Windows.k("alert", () -> var6.Continue(true, ""));
                  return true;
               }
            }
         }
      );
      var0.addRequestHandler(new CefRequestHandlerAdapter() {
         @Override
         public void onRenderProcessTerminated(CefBrowser var1, TerminationStatus var2, int var3, String var4) {
            Windows var5 = Windows.m$g(var1);
            if (var5 != null) {
               var5.w = true;
            }
         }
      });
   }

   private static void k(String var0, Runnable var1) {
      try {
         var1.run();
      } catch (Throwable var3) {
         OffscreenCefBrowser.lastError = new IllegalStateException(var0, var3);
      }
   }

   private static final class NestedLA {
      private final String B;
      private @Nullable ByteBuffer k;
      private int b;
      private int r;
      private int O = Integer.MAX_VALUE;
      private int q = Integer.MAX_VALUE;
      private int h;
      private int a;
      private @Nullable GpuTexture l;
      private @Nullable GpuTextureView X;
      volatile @Nullable TextureSetup setup;

      NestedLA(String var1) {
         this.B = var1;
      }

      synchronized void paint(Rectangle[] var1, ByteBuffer var2, int var3, int var4) {
         long var6 = MemoryUtil.memAddress(var2);
         if (this.k != null && this.b == var3 && this.r == var4) {
            long var8 = MemoryUtil.memAddress(this.k);

            for (Rectangle var13 : var1) {
               int var14 = Math.max(0, var13.x);
               int var15 = Math.max(0, var13.y);
               int var16 = Math.min(var3, var13.x + var13.width);
               int var17 = Math.min(var4, var13.y + var13.height);
               if (var14 < var16 && var15 < var17) {
                  label54: {
                     if (var14 == 0 && var16 == var3) {
                        long var18 = (long)var15 * var3 * 4L;
                        MemoryUtil.memCopy(var6 + var18, var8 + var18, (long)(var17 - var15) * var3 * 4L);
                        if (true) {
                           break label54;
                        }
                     }

                     long var23 = (var16 - var14) * 4L;
                     int var20 = var15;

                     while (var20 < var17) {
                        long var21 = ((long)var20 * var3 + var14) * 4L;
                        MemoryUtil.memCopy(var6 + var21, var8 + var21, var23);
                        var20++;
                        if (false) {
                           break;
                        }
                     }
                  }

                  this.k(var14, var15, var16, var17);
               }
            }
         } else {
            if (this.k != null) {
               MemoryUtil.memFree(this.k);
            }

            this.k = MemoryUtil.memAlloc(var3 * var4 * 4);
            this.b = var3;
            this.r = var4;
            MemoryUtil.memCopy(var6, MemoryUtil.memAddress(this.k), (long)var3 * var4 * 4L);
            this.k(0, 0, var3, var4);
         }
      }

      private void k(int var1, int var2, int var3, int var4) {
         this.O = Math.min(this.O, var1);
         this.q = Math.min(this.q, var2);
         this.h = Math.max(this.h, var3);
         this.a = Math.max(this.a, var4);
      }

      synchronized void m$1() {
         if (this.k != null) {
            if (this.l == null || this.l.getWidth(0) != this.b || this.l.getHeight(0) != this.r) {
               this.k();
               GpuDevice var1 = RenderSystem.getDevice();
               this.l = var1.createTexture(this.B, 5, TextureFormat.RGBA8, this.b, this.r, 1, 1);
               this.X = var1.createTextureView(this.l);
               this.k(0, 0, this.b, this.r);
            }

            if (this.O < this.h && this.q < this.a) {
               GlStateManager._bindTexture(((GlTexture)this.l).getGlId());
               GlStateManager._pixelStore(3314, this.b);
               GlStateManager._pixelStore(3316, this.O);
               GlStateManager._pixelStore(3315, this.q);
               GlStateManager._pixelStore(3317, 4);
               GlStateManager._texSubImage2D(
                  3553, 0, this.O, this.q, this.h - this.O, this.a - this.q, 32993, 5121, MemoryUtil.memAddress(this.k)
               );
               GlStateManager._pixelStore(3314, 0);
               GlStateManager._pixelStore(3316, 0);
               GlStateManager._pixelStore(3315, 0);
               this.O = Integer.MAX_VALUE;
               this.q = Integer.MAX_VALUE;
               this.h = 0;
               this.a = 0;
               if (this.setup == null) {
                  this.setup = TextureSetup.of(this.X, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
               }
            }
         }
      }

      private void k() {
         this.setup = null;
         if (this.X != null) {
            this.X.close();
            this.X = null;
         }

         if (this.l != null) {
            this.l.close();
            this.l = null;
         }
      }

      synchronized void m$0() {
         this.k();
         if (this.k != null) {
            MemoryUtil.memFree(this.k);
            this.k = null;
         }
      }
   }

   private final class NestedLI extends KeyEvent {
      private final long k;

      NestedLI(int var2, int var3, int var4, char var5, long var6) {
         super(Windows.this.x.getUIComponent(), var2, System.currentTimeMillis(), var3, var4, var5);
         this.k = var6;
      }
   }
}
