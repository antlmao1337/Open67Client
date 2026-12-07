package com.sixtyseven.loader;

import com.sixtyseven.loader.contracts.AimAssistContract;
import com.sixtyseven.loader.contracts.AirJumpContract;
import com.sixtyseven.loader.contracts.AnchorAuraContract;
import com.sixtyseven.loader.contracts.AnchorMacroContract;
import com.sixtyseven.loader.contracts.AnimationsContract;
import com.sixtyseven.loader.contracts.AntiGhostBlockContract;
import com.sixtyseven.loader.contracts.AntiInstantBreakContract;
import com.sixtyseven.loader.contracts.AntiVanishContract;
import com.sixtyseven.loader.contracts.ArmorStatusContract;
import com.sixtyseven.loader.contracts.ArmorTrimHiderContract;
import com.sixtyseven.loader.contracts.AuroraContract;
import com.sixtyseven.loader.contracts.AutoClickerContract;
import com.sixtyseven.loader.contracts.AutoToolContract;
import com.sixtyseven.loader.contracts.AutoTotemContract;
import com.sixtyseven.loader.contracts.AutoTpaContract;
import com.sixtyseven.loader.contracts.AutoWalkContract;
import com.sixtyseven.loader.contracts.BlockEntityEspContract;
import com.sixtyseven.loader.contracts.BlockEspContract;
import com.sixtyseven.loader.contracts.BlockOutlineContract;
import com.sixtyseven.loader.contracts.BoatFlyContract;
import com.sixtyseven.loader.contracts.CaveAnalyzerContract;
import com.sixtyseven.loader.contracts.ChatMacroContract;
import com.sixtyseven.loader.contracts.ChunkFinderContract;
import com.sixtyseven.loader.contracts.ClockContract;
import com.sixtyseven.loader.contracts.CoordSnapperContract;
import com.sixtyseven.loader.contracts.CreamyKeysContract;
import com.sixtyseven.loader.contracts.CrosshairContract;
import com.sixtyseven.loader.contracts.CrystalPulseContract;
import com.sixtyseven.loader.contracts.CustomFovContract;
import com.sixtyseven.loader.contracts.CustomGlintContract;
import com.sixtyseven.loader.contracts.DirectionContract;
import com.sixtyseven.loader.contracts.DiscordPresenceContract;
import com.sixtyseven.loader.contracts.DoubleAnchorContract;
import com.sixtyseven.loader.contracts.EasyPlaceContract;
import com.sixtyseven.loader.contracts.ElytraAutopilotContract;
import com.sixtyseven.loader.contracts.FakeLagContract;
import com.sixtyseven.loader.contracts.FakeLootDropContract;
import com.sixtyseven.loader.contracts.FakePayContract;
import com.sixtyseven.loader.contracts.FakeStatsContract;
import com.sixtyseven.loader.contracts.FreecamContract;
import com.sixtyseven.loader.contracts.FreelookContract;
import com.sixtyseven.loader.contracts.FullbrightContract;
import com.sixtyseven.loader.contracts.GambleRiggerContract;
import com.sixtyseven.loader.contracts.GoliathRtpContract;
import com.sixtyseven.loader.contracts.HitParticlesContract;
import com.sixtyseven.loader.contracts.HitboxContract;
import com.sixtyseven.loader.contracts.HoleEspContract;
import com.sixtyseven.loader.contracts.InventoryContract;
import com.sixtyseven.loader.contracts.ItemOutlinerContract;
import com.sixtyseven.loader.contracts.JumpCirclesContract;
import com.sixtyseven.loader.contracts.KeystrokesContract;
import com.sixtyseven.loader.contracts.KnockbackDelayContract;
import com.sixtyseven.loader.contracts.LumaContract;
import com.sixtyseven.loader.contracts.MediaBaseFinderContract;
import com.sixtyseven.loader.contracts.MobEspContract;
import com.sixtyseven.loader.contracts.ModuleListContract;
import com.sixtyseven.loader.contracts.MotionBlurContract;
import com.sixtyseven.loader.contracts.NameProtectContract;
import com.sixtyseven.loader.contracts.NametagsContract;
import com.sixtyseven.loader.contracts.PanicOrderContract;
import com.sixtyseven.loader.contracts.PearlNameTagsContract;
import com.sixtyseven.loader.contracts.PhaseContract;
import com.sixtyseven.loader.contracts.PlayerEspContract;
import com.sixtyseven.loader.contracts.PotionEffectsContract;
import com.sixtyseven.loader.contracts.RadarContract;
import com.sixtyseven.loader.contracts.RadioContract;
import com.sixtyseven.loader.contracts.RegionMapContract;
import com.sixtyseven.loader.contracts.RelogMethodContract;
import com.sixtyseven.loader.contracts.RolesContract;
import com.sixtyseven.loader.contracts.ServerInfoContract;
import com.sixtyseven.loader.contracts.SkinProtectContract;
import com.sixtyseven.loader.contracts.SkyContract;
import com.sixtyseven.loader.contracts.SpawnerBeamContract;
import com.sixtyseven.loader.contracts.SpawnerNametagsContract;
import com.sixtyseven.loader.contracts.SpotifyContract;
import com.sixtyseven.loader.contracts.StaffLiveContract;
import com.sixtyseven.loader.contracts.StaffPanelContract;
import com.sixtyseven.loader.contracts.StafflistContract;
import com.sixtyseven.loader.contracts.StepContract;
import com.sixtyseven.loader.contracts.StorageEspBypassContract;
import com.sixtyseven.loader.contracts.StorageEspContract;
import com.sixtyseven.loader.contracts.TargetEspContract;
import com.sixtyseven.loader.contracts.ToggleSprintContract;
import com.sixtyseven.loader.contracts.TriggerbotContract;
import com.sixtyseven.loader.contracts.TunnelBaseFinderContract;
import com.sixtyseven.loader.contracts.WatermarkContract;
import com.sixtyseven.loader.contracts.WeatherNotifierContract;
import com.sixtyseven.loader.contracts.ZoomContract;

public enum ModuleKey {
   ZOOM("zoom", "Zoom", ZoomContract.class),
   CLOCK("clock", "Clock", ClockContract.class),
   FPS("fps", "FPS", ClockContract.class),
   CPS("cps", "CPS", ClockContract.class),
   COORDINATES("coordinates", "Coordinates", ClockContract.class),
   PING("ping", "Ping", ClockContract.class),
   SPEED("speed", "Speed", ClockContract.class),
   TPS("tps", "TPS", ClockContract.class),
   CUSTOM_FOV("custom-fov", "Custom FOV", CustomFovContract.class),
   DIRECTION("direction", "Direction", DirectionContract.class),
   KEYSTROKES("keystrokes", "Keystrokes", KeystrokesContract.class),
   ARMOR_STATUS("armor-status", "Armor Status", ArmorStatusContract.class),
   POTION_EFFECTS("potion-effects", "Potion Effects", PotionEffectsContract.class),
   CROSSHAIR("crosshair", "Crosshair", CrosshairContract.class),
   WATERMARK("watermark", "Watermark", WatermarkContract.class),
   INVENTORY("inventory", "Inventory", InventoryContract.class),
   MODULE_LIST("module-list", "Module List", ModuleListContract.class),
   SERVER_INFO("server-info", "Server Info", ServerInfoContract.class),
   REGION_MAP("region-map", "Region Map", RegionMapContract.class),
   CUSTOM_GLINT("custom-glint", "Custom Glint", CustomGlintContract.class),
   ANIMATIONS("animations", "Animations", AnimationsContract.class),
   COORD_SNAPPER("coord-snapper", "Coord Snapper", CoordSnapperContract.class),
   ARMOR_TRIM_HIDER("armor-trim-hider", "Armor Trim Hider", ArmorTrimHiderContract.class),
   SKIN_PROTECT("skin-protect", "Skin Protect", SkinProtectContract.class),
   WEATHER_NOTIFIER("weather-notifier", "Weather Notifier", WeatherNotifierContract.class),
   MOTION_BLUR("motion-blur", "Motion Blur", MotionBlurContract.class),
   NAME_PROTECT("name-protect", "Name Protect", NameProtectContract.class),
   TOGGLE_SPRINT("toggle-sprint", "Toggle Sprint", ToggleSprintContract.class),
   AUTO_WALK("auto-walk", "Auto Walk", AutoWalkContract.class),
   CREAMY_KEYS("creamy-keys", "Creamy Keys", CreamyKeysContract.class),
   SPOTIFY("spotify", "Spotify", SpotifyContract.class),
   AURORA("aurora", "Aurora", AuroraContract.class),
   CRYSTAL_PULSE("crystal-pulse", "Crystal Pulse", CrystalPulseContract.class),
   LUMA("luma", "Luma", LumaContract.class),
   JUMP_CIRCLES("jump-circles", "Jump Circles", JumpCirclesContract.class),
   HIT_PARTICLES("hit-particles", "Hit Particles", HitParticlesContract.class),
   BLOCK_OUTLINE("block-outline", "Block Outline", BlockOutlineContract.class),
   SKY("sky", "Sky", SkyContract.class),
   FREELOOK("freelook", "Freelook", FreelookContract.class),
   NAMETAGS("nametags", "Nametags", NametagsContract.class),
   RADAR("radar", "Radar", RadarContract.class),
   TARGET_ESP("target-esp", "Target ESP", TargetEspContract.class),
   CHAT_MACRO("chat-macro", "Chat Macro", ChatMacroContract.class),
   DISCORD_PRESENCE("discord-presence", "Discord Presence", DiscordPresenceContract.class),
   ROLES("roles", "Roles", RolesContract.class),
   FULLBRIGHT("fullbright", "Fullbright", FullbrightContract.class),
   RADIO("radio", "Radio", RadioContract.class),
   ANTI_GHOST_BLOCK("anti-ghost-block", "Anti Ghost Block", AntiGhostBlockContract.class),
   GOLIATH_RTP("goliath-rtp", "Goliath RTP", GoliathRtpContract.class),
   STAFF_LIVE("staff-live", "Staff Live", StaffLiveContract.class),
   ELYTRA_AUTOPILOT("elytra-autopilot", "Elytra Autopilot", ElytraAutopilotContract.class),
   EASY_PLACE("easy-place", "Easy Place", EasyPlaceContract.class),
   SCHEMATIC_BUILDER("schematic-builder", "Schematic Builder", EasyPlaceContract.class),
   AUTO_TOOL("auto-tool", "Auto Tool", AutoToolContract.class),
   STAFFLIST("stafflist", "StaffList", StafflistContract.class),
   STAFF_PANEL("staff-panel", "Staff Panel", StaffPanelContract.class),
   AUTO_TOTEM("auto-totem", "Auto Totem", AutoTotemContract.class),
   INV_TOTEM("inv-totem", "Inv Totem", AutoTotemContract.class),
   FAKE_LOOT_DROP("fake-loot-drop", "Fake Loot Drop", FakeLootDropContract.class),
   ANTI_INSTANT_BREAK("anti-instant-break", "Anti Instant Break", AntiInstantBreakContract.class),
   FAKE_PAY("fake-pay", "FakePay", FakePayContract.class),
   FAKE_STATS("fake-stats", "FakeStats", FakeStatsContract.class),
   AUTO_CLICKER("auto-clicker", "AutoClicker", AutoClickerContract.class),
   PANIC_ORDER("panic-order", "Panic Order", PanicOrderContract.class),
   RELOG_METHOD("relog-method", "Relog Method", RelogMethodContract.class),
   GAMBLE_RIGGER("gamble-rigger", "Gamble Rigger", GambleRiggerContract.class),
   ANCHOR_MACRO("anchor-macro", "Anchor Macro", AnchorMacroContract.class),
   ITEM_OUTLINER("item-outliner", "Item Outliner", ItemOutlinerContract.class),
   CAVE_ANALYZER("cave-analyzer", "Cave Analyzer", CaveAnalyzerContract.class),
   PEARL_NAME_TAGS("pearl-name-tags", "Pearl Name Tags", PearlNameTagsContract.class),
   PLAYER_ESP("player-esp", "PlayerESP", PlayerEspContract.class),
   MOB_ESP("mob-esp", "MobESP", MobEspContract.class),
   HOLE_ESP("hole-esp", "HoleESP", HoleEspContract.class),
   BLOCK_ESP("block-esp", "BlockESP", BlockEspContract.class),
   STORAGE_ESP("storage-esp", "StorageESP", StorageEspContract.class),
   SPAWNER_BEAM("spawner-beam", "SpawnerBeam", SpawnerBeamContract.class),
   SPAWNER_NAMETAGS("spawner-nametags", "SpawnerNametags", SpawnerNametagsContract.class),
   FREECAM("freecam", "Freecam", FreecamContract.class),
   AIR_JUMP("air-jump", "Air Jump", AirJumpContract.class),
   HIGH_JUMP("high-jump", "High Jump", AirJumpContract.class),
   LONG_JUMP("long-jump", "Long Jump", AirJumpContract.class),
   ELYTRA_FLY("elytra-fly", "Elytra Fly", AirJumpContract.class),
   FAST_CLIMB("fast-climb", "Fast Climb", AirJumpContract.class),
   SPIDER("spider", "Spider", AirJumpContract.class),
   WATER_SPEED("water-speed", "Water Speed", AirJumpContract.class),
   MOVEMENT_SPEED("movement-speed", "Movement Speed", AirJumpContract.class),
   JESUS("jesus", "Jesus", AirJumpContract.class),
   FLIGHT("flight", "Flight", AirJumpContract.class),
   CHUNK_FINDER("chunk-finder", "Chunk Finder", ChunkFinderContract.class),
   STEP("step", "Step", StepContract.class),
   SPEED_MINE("speed-mine", "Speed Mine", StepContract.class),
   INSTANT_BREAK("instant-break", "Instant Break", StepContract.class),
   NO_FALL("no-fall", "No Fall", StepContract.class),
   FAST_EAT("fast-eat", "Fast Eat", StepContract.class),
   FAST_USE("fast-use", "Fast Use", StepContract.class),
   TRIGGERBOT("triggerbot", "Triggerbot", TriggerbotContract.class),
   AUTO_TPA("auto-tpa", "AutoTPA", AutoTpaContract.class),
   HITBOX("hitbox", "HitBox", HitboxContract.class),
   BLOCK_ENTITY_ESP("block-entity-esp", "BlockEntityESP", BlockEntityEspContract.class),
   BLOCK_ENTITY_DEBUG("block-entity-debug", "Block Entity Debug", BlockEntityEspContract.class),
   CLUSTER_ESP("cluster-esp", "Cluster ESP", BlockEntityEspContract.class),
   SPAWNER_PROTECT("spawner-protect", "SpawnerProtect", BlockEntityEspContract.class),
   AIM_ASSIST("aim-assist", "AimAssist", AimAssistContract.class),
   SWORD_PVP_BOT("sword-pvp-bot", "Sword PvP Bot", AimAssistContract.class),
   BOAT_FLY("boat-fly", "BoatFly", BoatFlyContract.class),
   ANCHOR_AURA("anchor-aura", "Anchor Aura", AnchorAuraContract.class),
   AUTO_CRYSTAL("auto-crystal", "Auto Crystal", AnchorAuraContract.class),
   AUTO_TRAP("auto-trap", "Auto Trap", AnchorAuraContract.class),
   CRYSTAL_AURA("crystal-aura", "Crystal Aura", AnchorAuraContract.class),
   CRYSTAL_MACRO("crystal-macro", "Crystal Macro", AnchorAuraContract.class),
   MEDIA_BASE_FINDER("media-base-finder", "Media Base Finder", MediaBaseFinderContract.class),
   PHASE("phase", "Phase", PhaseContract.class),
   STORAGE_ESP_BYPASS("storage-esp-bypass", "Storage ESP Bypass", StorageEspBypassContract.class),
   SUS_CHUNK_FINDER("sus-chunk-finder", "SusChunkFinder", StorageEspBypassContract.class),
   SUS_CHUNK_FINDER_V2("sus-chunk-finder-v2", "Sus Chunk Finder V2", StorageEspBypassContract.class),
   FAKE_LAG("fake-lag", "Fake Lag", FakeLagContract.class),
   KNOCKBACK_DELAY("knockback-delay", "Knockback Delay", KnockbackDelayContract.class),
   TUNNEL_BASE_FINDER("tunnel-base-finder", "Tunnel Base Finder", TunnelBaseFinderContract.class),
   ANTI_VANISH("anti-vanish", "Anti Vanish", AntiVanishContract.class),
   DOUBLE_ANCHOR("double-anchor", "Double Anchor", DoubleAnchorContract.class);

   public final String id;
   public final String label;
   final Class<?> contract;

   public boolean defaultEnabled() {
      return this == TOGGLE_SPRINT
         || this == BLOCK_OUTLINE
         || this == FREELOOK
         || this == SPOTIFY
         || this == RADAR
         || this == WATERMARK
         || this == MODULE_LIST
         || this == ZOOM
         || this == FPS
         || this == CPS
         || this == COORDINATES
         || this == KEYSTROKES
         || this == ARMOR_STATUS;
   }

   private ModuleKey(String var3, String var4, Class<?> var5) {
      this.id = var3;
      this.label = var4;
      this.contract = var5;
   }

   public boolean isReadout() {
      return this.contract == ClockContract.class;
   }

   static ModuleKey requested(String var0) {
      for (ModuleKey var5 : values()) {
         if (var5.id.equals(var0)) {
            return var5;
         }
      }

      return null;
   }
}
