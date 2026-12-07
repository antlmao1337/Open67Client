package com.sixtyseven.chat;

import org.jspecify.annotations.Nullable;

public final class ChatHelper {
   public final String id;
   public final String sender;
   public final @Nullable String role;
   public final String text;
   public final long time;
   public final @Nullable ChatInterface2 attachment;
   public final boolean mine;
   public ChatHelper.EnumLA state;

   public ChatHelper(
      String var1,
      String var2,
      @Nullable String var3,
      String var4,
      long var5,
      @Nullable ChatInterface2 var7,
      boolean var8,
      ChatHelper.EnumLA var9
   ) {
      this.id = var1;
      this.sender = var2;
      this.role = var3;
      this.text = var4;
      this.time = var5;
      this.attachment = var7;
      this.mine = var8;
      this.state = var9;
   }

   public static enum EnumLA {
      SENT,
      SENDING,
      LOCAL,
      FAILED;
   }
}
