package org.cef.browser;

import java.awt.Component;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.image.BufferedImage;
import java.nio.ByteBuffer;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import org.cef.CefBrowserSettings;
import org.cef.CefClient;
import org.cef.callback.CefDragData;
import org.cef.handler.CefRenderHandler;
import org.cef.handler.CefScreenInfo;

public final class OffscreenCefBrowser extends CefBrowser_N implements CefRenderHandler {
   public static volatile Throwable lastError;
   private final OffscreenCefBrowser.CallbackLC k;
   private final ThreadLocal<Boolean> l = new ThreadLocal<>();
   private final Component b = new Component() {
      @Override
      public int getWidth() {
         return OffscreenCefBrowser.this.k.viewRect().width;
      }

      @Override
      public int getHeight() {
         return OffscreenCefBrowser.this.k.viewRect().height;
      }
   };

   public OffscreenCefBrowser(CefClient var1, String var2, CefBrowserSettings var3, OffscreenCefBrowser.CallbackLC var4) {
      super(var1, var2, null, null, null, var3);
      this.k = var4;
   }

   @Override
   public void createImmediately() {
      this.createBrowser(this.getClient(), 0L, this.getUrl(), true, false, null, this.getRequestContext());
   }

   @Override
   public void setFocus(boolean var1) {
      Boolean var3 = this.l.get();
      if (var3 == null || var3 != var1) {
         this.l.set(var1);

         try {
            super.setFocus(var1);
         } finally {
            if (var3 == null) {
               this.l.remove();
            } else {
               this.l.set(var3);
            }
         }
      }
   }

   public void resized(int var1, int var2) {
      this.wasResized(var1, var2);
   }

   public void key(KeyEvent var1) {
      this.sendKeyEvent(var1);
   }

   public void mouse(MouseEvent var1) {
      this.sendMouseEvent(var1);
   }

   public void wheel(MouseWheelEvent var1) {
      this.sendMouseWheelEvent(var1);
   }

   @Override
   public Component getUIComponent() {
      return this.b;
   }

   @Override
   public CefRenderHandler getRenderHandler() {
      return this;
   }

   @Override
   protected CefBrowser_N createDevToolsBrowser(
      CefClient var1, String var2, CefRequestContext var3, CefBrowser_N var4, Point var5
   ) {
      return null;
   }

   @Override
   public Rectangle getViewRect(CefBrowser var1) {
      try {
         return this.k.viewRect();
      } catch (Throwable var3) {
         lastError = var3;
         return new Rectangle(0, 0, 1, 1);
      }
   }

   @Override
   public boolean getScreenInfo(CefBrowser var1, CefScreenInfo var2) {
      try {
         Rectangle var3 = this.k.viewRect();
         var2.Set(this.k.scaleFactor(), 32, 8, false, var3, var3);
         return true;
      } catch (Throwable var4) {
         lastError = var4;
         return false;
      }
   }

   @Override
   public Point getScreenPoint(CefBrowser var1, Point var2) {
      return new Point(var2);
   }

   @Override
   public void onPopupShow(CefBrowser var1, boolean var2) {
      this.k.popupShow(var2);
   }

   @Override
   public void onPopupSize(CefBrowser var1, Rectangle var2) {
      this.k.popupSize(var2);
   }

   @Override
   public void onPaint(CefBrowser var1, boolean var2, Rectangle[] var3, ByteBuffer var4, int var5, int var6) {
      try {
         this.k.paint(var2, var3, var4, var5, var6);
      } catch (Throwable var8) {
         lastError = var8;
      }
   }

   @Override
   public void addOnPaintListener(Consumer<CefPaintEvent> var1) {
   }

   @Override
   public void setOnPaintListener(Consumer<CefPaintEvent> var1) {
   }

   @Override
   public void removeOnPaintListener(Consumer<CefPaintEvent> var1) {
   }

   @Override
   public boolean onCursorChange(CefBrowser var1, int var2) {
      this.k.cursor(var2);
      return true;
   }

   @Override
   public boolean startDragging(CefBrowser var1, CefDragData var2, int var3, int var4, int var5) {
      return false;
   }

   @Override
   public void updateDragCursor(CefBrowser var1, int var2) {
   }

   @Override
   public CompletableFuture<BufferedImage> createScreenshot(boolean var1) {
      return CompletableFuture.failedFuture(new UnsupportedOperationException("not available off-screen"));
   }

   public interface CallbackLC {
      Rectangle viewRect();

      double scaleFactor();

      void paint(boolean var1, Rectangle[] var2, ByteBuffer var3, int var4, int var5);

      void popupShow(boolean var1);

      void popupSize(Rectangle var1);

      void cursor(int var1);
   }
}
