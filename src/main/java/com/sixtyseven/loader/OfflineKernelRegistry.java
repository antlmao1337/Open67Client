package com.sixtyseven.loader;

import com.sixtyseven.features.kernels.*;

/**
 * Direct source-level registry for all 116 feature kernels originally shipped as
 * AES-256-GCM encrypted offline blobs under /offline/*.enc.
 */
public final class OfflineKernelRegistry {
    private OfflineKernelRegistry() {
    }

    public static Object create(String moduleId) {
        return switch (moduleId) {
            case "aim-assist" -> new AimAssistKernel();
            case "air-jump" -> new AirJumpKernel();
            case "anchor-aura" -> new AnchorAuraKernel();
            case "anchor-macro" -> new AnchorMacroKernel();
            case "animations" -> new AnimationsKernel();
            case "anti-ghost-block" -> new AntiGhostBlockKernel();
            case "anti-instant-break" -> new AntiInstantBreakKernel();
            case "anti-vanish" -> new AntiVanishKernel();
            case "armor-status" -> new ArmorStatusKernel();
            case "armor-trim-hider" -> new ArmorTrimHiderKernel();
            case "aurora" -> new AuroraKernel();
            case "auto-clicker" -> new AutoClickerKernel();
            case "auto-crystal" -> new AutoCrystalKernel();
            case "auto-tool" -> new AutoToolKernel();
            case "auto-totem" -> new AutoTotemKernel();
            case "auto-tpa" -> new AutoTpaKernel();
            case "auto-trap" -> new AutoTrapKernel();
            case "auto-walk" -> new AutoWalkKernel();
            case "block-entity-debug" -> new BlockEntityDebugKernel();
            case "block-entity-esp" -> new BlockEntityEspKernel();
            case "block-esp" -> new BlockEspKernel();
            case "block-outline" -> new BlockOutlineKernel();
            case "boat-fly" -> new BoatFlyKernel();
            case "cave-analyzer" -> new CaveAnalyzerKernel();
            case "chat-macro" -> new ChatMacroKernel();
            case "chunk-finder" -> new ChunkFinderKernel();
            case "cluster-esp" -> new ClusterEspKernel();
            case "coord-snapper" -> new CoordSnapperKernel();
            case "coordinates" -> new CoordinatesKernel();
            case "creamy-keys" -> new CreamyKeysKernel();
            case "crosshair" -> new CrosshairKernel();
            case "crystal-aura" -> new CrystalAuraKernel();
            case "crystal-macro" -> new CrystalMacroKernel();
            case "crystal-pulse" -> new CrystalPulseKernel();
            case "custom-fov" -> new CustomFovKernel();
            case "direction" -> new DirectionKernel();
            case "discord-presence" -> new DiscordPresenceKernel();
            case "double-anchor" -> new DoubleAnchorKernel();
            case "easy-place" -> new EasyPlaceKernel();
            case "elytra-autopilot" -> new ElytraAutopilotKernel();
            case "elytra-fly" -> new ElytraFlyKernel();
            case "fake-lag" -> new FakeLagKernel();
            case "fake-loot-drop" -> new FakeLootDropKernel();
            case "fake-pay" -> new FakePayKernel();
            case "fake-stats" -> new FakeStatsKernel();
            case "fast-climb" -> new FastClimbKernel();
            case "fast-eat" -> new FastEatKernel();
            case "fast-use" -> new FastUseKernel();
            case "flight" -> new FlightKernel();
            case "fps" -> new FpsKernel();
            case "freecam" -> new FreecamKernel();
            case "freelook" -> new FreelookKernel();
            case "fullbright" -> new FullbrightKernel();
            case "gamble-rigger" -> new GambleRiggerKernel();
            case "goliath-rtp" -> new GoliathRtpKernel();
            case "high-jump" -> new HighJumpKernel();
            case "hit-particles" -> new HitParticlesKernel();
            case "hitbox" -> new HitboxKernel();
            case "hole-esp" -> new HoleEspKernel();
            case "instant-break" -> new InstantBreakKernel();
            case "inv-totem" -> new InvTotemKernel();
            case "inventory" -> new InventoryKernel();
            case "item-outliner" -> new ItemOutlinerKernel();
            case "jesus" -> new JesusKernel();
            case "jump-circles" -> new JumpCirclesKernel();
            case "keystrokes" -> new KeystrokesKernel();
            case "knockback-delay" -> new KnockbackDelayKernel();
            case "long-jump" -> new LongJumpKernel();
            case "luma" -> new LumaKernel();
            case "media-base-finder" -> new MediaBaseFinderKernel();
            case "mob-esp" -> new MobEspKernel();
            case "module-list" -> new ModuleListKernel();
            case "motion-blur" -> new MotionBlurKernel();
            case "movement-speed" -> new MovementSpeedKernel();
            case "name-protect" -> new NameProtectKernel();
            case "nametags" -> new NametagsKernel();
            case "no-fall" -> new NoFallKernel();
            case "panic-order" -> new PanicOrderKernel();
            case "pearl-name-tags" -> new PearlNameTagsKernel();
            case "phase" -> new PhaseKernel();
            case "ping" -> new PingKernel();
            case "player-esp" -> new PlayerEspKernel();
            case "potion-effects" -> new PotionEffectsKernel();
            case "radar" -> new RadarKernel();
            case "radio" -> new RadioKernel();
            case "region-map" -> new RegionMapKernel();
            case "relog-method" -> new RelogMethodKernel();
            case "roles" -> new RolesKernel();
            case "schematic-builder" -> new SchematicBuilderKernel();
            case "server-info" -> new ServerInfoKernel();
            case "skin-protect" -> new SkinProtectKernel();
            case "sky" -> new SkyKernel();
            case "spawner-beam" -> new SpawnerBeamKernel();
            case "spawner-nametags" -> new SpawnerNametagsKernel();
            case "spawner-protect" -> new SpawnerProtectKernel();
            case "speed" -> new SpeedKernel();
            case "speed-mine" -> new SpeedMineKernel();
            case "spider" -> new SpiderKernel();
            case "spotify" -> new SpotifyKernel();
            case "staff-live" -> new StaffLiveKernel();
            case "staff-panel" -> new StaffPanelKernel();
            case "stafflist" -> new StafflistKernel();
            case "step" -> new StepKernel();
            case "storage-esp" -> new StorageEspKernel();
            case "storage-esp-bypass" -> new StorageEspBypassKernel();
            case "sus-chunk-finder" -> new SusChunkFinderKernel();
            case "sus-chunk-finder-v2" -> new SusChunkFinderV2Kernel();
            case "sword-pvp-bot" -> new SwordPvpBotKernel();
            case "target-esp" -> new TargetEspKernel();
            case "toggle-sprint" -> new ToggleSprintKernel();
            case "tps" -> new TpsKernel();
            case "triggerbot" -> new TriggerbotKernel();
            case "tunnel-base-finder" -> new TunnelBaseFinderKernel();
            case "water-speed" -> new WaterSpeedKernel();
            case "watermark" -> new WatermarkKernel();
            case "weather-notifier" -> new WeatherNotifierKernel();
            default -> throw new IllegalArgumentException("Unknown offline module kernel: " + moduleId);
        };
    }
}
