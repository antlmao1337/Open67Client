package com.sixtyseven.social;

import com.mojang.authlib.GameProfile;

public final class SocialHelper2 {
   public String name = "";
   public String uuid;
   public SocialHelper2.EnumLA kind = SocialHelper2.EnumLA.MINECRAFT;
   public long added = System.currentTimeMillis();
   public boolean synced;
   public long lastSeen;
   public String lastPlace = "";
   public transient boolean online;
   public transient float distance = -1.0F;
   public transient SocialHelper2.EnumLC lookup = SocialHelper2.EnumLC.NONE;
   public transient GameProfile profile;

   public SocialHelper2() {
   }

   public SocialHelper2(String var1, SocialHelper2.EnumLA var2) {
      this.name = var1;
      this.kind = var2;
   }

   public boolean account() {
      return this.kind == SocialHelper2.EnumLA.ACCOUNT;
   }

   public static enum EnumLA {
      MINECRAFT,
      ACCOUNT;
   }

   public static enum EnumLC {
      NONE,
      PENDING,
      FOUND,
      NOT_FOUND;
   }
}
