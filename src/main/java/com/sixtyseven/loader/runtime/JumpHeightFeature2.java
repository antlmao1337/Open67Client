package com.sixtyseven.loader.runtime;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sixtyseven.cloud.SharedConfig;
import com.sixtyseven.hud.Background;
import com.sixtyseven.hud.Fps;
import com.sixtyseven.hud.widgets.ArmorStatusWidget;
import com.sixtyseven.hud.widgets.DirectionWidget;
import com.sixtyseven.hud.widgets.InventoryWidget;
import com.sixtyseven.hud.widgets.KeystrokesWidget;
import com.sixtyseven.hud.widgets.ModuleListWidget;
import com.sixtyseven.hud.widgets.PotionEffectsWidget;
import com.sixtyseven.hud.widgets.RadarWidget;
import com.sixtyseven.hud.widgets.RegionMapWidget;
import com.sixtyseven.hud.widgets.ServerInfoWidget;
import com.sixtyseven.hud.widgets.ShowIconWidget;
import com.sixtyseven.hud.widgets.SpotifyWidget;
import com.sixtyseven.hud.widgets.WatermarkWidget;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.AnimationsContract;
import com.sixtyseven.loader.contracts.AntiGhostBlockContract;
import com.sixtyseven.loader.contracts.ArmorStatusContract;
import com.sixtyseven.loader.contracts.ArmorTrimHiderContract;
import com.sixtyseven.loader.contracts.AuroraContract;
import com.sixtyseven.loader.contracts.AutoWalkContract;
import com.sixtyseven.loader.contracts.BlockOutlineContract;
import com.sixtyseven.loader.contracts.CaveAnalyzerContract;
import com.sixtyseven.loader.contracts.ChatMacroContract;
import com.sixtyseven.loader.contracts.CoordSnapperContract;
import com.sixtyseven.loader.contracts.CreamyKeysContract;
import com.sixtyseven.loader.contracts.CrosshairContract;
import com.sixtyseven.loader.contracts.CrystalPulseContract;
import com.sixtyseven.loader.contracts.CustomGlintContract;
import com.sixtyseven.loader.contracts.DirectionContract;
import com.sixtyseven.loader.contracts.DiscordPresenceContract;
import com.sixtyseven.loader.contracts.FreelookContract;
import com.sixtyseven.loader.contracts.FullbrightContract;
import com.sixtyseven.loader.contracts.HitParticlesContract;
import com.sixtyseven.loader.contracts.InventoryContract;
import com.sixtyseven.loader.contracts.ItemOutlinerContract;
import com.sixtyseven.loader.contracts.JumpCirclesContract;
import com.sixtyseven.loader.contracts.KeystrokesContract;
import com.sixtyseven.loader.contracts.LumaContract;
import com.sixtyseven.loader.contracts.ModuleListContract;
import com.sixtyseven.loader.contracts.MotionBlurContract;
import com.sixtyseven.loader.contracts.NameProtectContract;
import com.sixtyseven.loader.contracts.NametagsContract;
import com.sixtyseven.loader.contracts.PearlNameTagsContract;
import com.sixtyseven.loader.contracts.PotionEffectsContract;
import com.sixtyseven.loader.contracts.RadarContract;
import com.sixtyseven.loader.contracts.RadioContract;
import com.sixtyseven.loader.contracts.RegionMapContract;
import com.sixtyseven.loader.contracts.RolesContract;
import com.sixtyseven.loader.contracts.ServerInfoContract;
import com.sixtyseven.loader.contracts.SkinProtectContract;
import com.sixtyseven.loader.contracts.SkyContract;
import com.sixtyseven.loader.contracts.SpotifyContract;
import com.sixtyseven.loader.contracts.StaffLiveContract;
import com.sixtyseven.loader.contracts.TargetEspContract;
import com.sixtyseven.loader.contracts.ToggleSprintContract;
import com.sixtyseven.loader.contracts.WatermarkContract;
import com.sixtyseven.loader.contracts.WeatherNotifierContract;
import com.sixtyseven.module.CustomFov;
import com.sixtyseven.module.Keybind;
import com.sixtyseven.module.ModuleCategory;
import com.sixtyseven.module.impl.AnimationsModule;
import com.sixtyseven.module.impl.AntiGhostBlockModule;
import com.sixtyseven.module.impl.ArmorTrimHiderModule;
import com.sixtyseven.module.impl.AuroraModule;
import com.sixtyseven.module.impl.AutoWalkModule;
import com.sixtyseven.module.impl.BlockOutlineModule;
import com.sixtyseven.module.impl.CaveAnalyzerModule;
import com.sixtyseven.module.impl.ChatMacroModule;
import com.sixtyseven.module.impl.CoordSnapperModule;
import com.sixtyseven.module.impl.CreamyKeysModule;
import com.sixtyseven.module.impl.CrosshairModule;
import com.sixtyseven.module.impl.CrystalPulseModule;
import com.sixtyseven.module.impl.CustomGlintModule;
import com.sixtyseven.module.impl.DiscordPresenceModule;
import com.sixtyseven.module.impl.FreelookModule;
import com.sixtyseven.module.impl.FullbrightModule;
import com.sixtyseven.module.impl.HitParticlesModule;
import com.sixtyseven.module.impl.ItemOutlinerModule;
import com.sixtyseven.module.impl.JumpCirclesModule;
import com.sixtyseven.module.impl.LumaModule;
import com.sixtyseven.module.impl.MotionBlurModule;
import com.sixtyseven.module.impl.NameProtectModule;
import com.sixtyseven.module.impl.NametagsModule;
import com.sixtyseven.module.impl.PearlNameTagsModule;
import com.sixtyseven.module.impl.RadioModule;
import com.sixtyseven.module.impl.RolesModule;
import com.sixtyseven.module.impl.SkinProtectModule;
import com.sixtyseven.module.impl.SkyModule;
import com.sixtyseven.module.impl.StaffLiveModule;
import com.sixtyseven.module.impl.TargetEspModule;
import com.sixtyseven.module.impl.ToggleSprintModule;
import com.sixtyseven.module.impl.WeatherNotifierModule;
import com.sixtyseven.module.setting.SettingHelper3;
import com.sixtyseven.radio.RadioListenerFailed;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.entity.player.PlayerEntity;

final class JumpHeightFeature2 {
   final ModuleKey id;
   final Keybind module;
   private final JsonObject k;
   JsonObject saved;

   JumpHeightFeature2(final ModuleKey var1, JsonObject var2) {
      this.id = var1;
      if (var1 == ModuleKey.ZOOM) {
         this.module = new Keybind(
            var1.label, ModuleCategory.VISUAL, k(var1), var1.defaultEnabled(), Type.KEYSYM.createFromCode(67)
         ) {
            {
               this.number("Zoom factor", 4.0, 1.5, 10.0, 0.5, "x");
               this.m$o("Hold", true);
               this.m$o("Smooth zoom", true);
               this.m$o("Scroll to adjust", true);
               this.m$o("Cinematic camera", false);
            }

            @Override
            public boolean m$2w() {
               return true;
            }

            @Override
            public boolean isEnabled() {
               return SixtySevenClientMod.active(var1);
            }

            @Override
            public void m$6j() {
               SixtySevenClientMod.toggle(var1);
            }

            @Override
            public void m$5w(boolean var1x) {
               SixtySevenClientMod.setWanted(var1, var1x);
            }

            @Override
            public String m$31() {
               return SixtySevenClientMod.state(var1);
            }
         };
      } else if (var1 == ModuleKey.CUSTOM_FOV) {
         this.module = new CustomFov() {
            @Override
            public boolean isEnabled() {
               return SixtySevenClientMod.active(var1);
            }

            @Override
            public void m$6j() {
               SixtySevenClientMod.toggle(var1);
            }

            @Override
            public void m$5w(boolean var1x) {
               SixtySevenClientMod.setWanted(var1, var1x);
            }

            @Override
            public String m$31() {
               return SixtySevenClientMod.state(var1);
            }
         };
      } else {
         label189: {
            if (var1 == ModuleKey.DIRECTION) {
               DirectionWidget var4 = new DirectionWidget() {
                  @Override
                  protected DirectionContract m$19() {
                     return SixtySevenClientMod.direction();
                  }

                  @Override
                  public boolean isEnabled() {
                     return SixtySevenClientMod.active(var1);
                  }

                  @Override
                  public void m$6j() {
                     SixtySevenClientMod.toggle(var1);
                  }

                  @Override
                  public void m$5w(boolean var1x) {
                     SixtySevenClientMod.setWanted(var1, var1x);
                  }

                  @Override
                  public String m$31() {
                     return SixtySevenClientMod.state(var1);
                  }
               };
               Fps.m$1(var4);
               this.module = var4;
               if (true) {
                  break label189;
               }
            }

            if (var1 == ModuleKey.KEYSTROKES) {
               KeystrokesWidget var8 = new KeystrokesWidget() {
                  @Override
                  protected KeystrokesContract m$4p() {
                     return SixtySevenClientMod.keystrokes();
                  }

                  @Override
                  public boolean isEnabled() {
                     return SixtySevenClientMod.active(var1);
                  }

                  @Override
                  public void m$6j() {
                     SixtySevenClientMod.toggle(var1);
                  }

                  @Override
                  public void m$5w(boolean var1x) {
                     SixtySevenClientMod.setWanted(var1, var1x);
                  }

                  @Override
                  public String m$31() {
                     return SixtySevenClientMod.state(var1);
                  }
               };
               Fps.m$1(var8);
               this.module = var8;
               if (true) {
                  break label189;
               }
            }

            if (var1 == ModuleKey.ARMOR_STATUS) {
               ArmorStatusWidget var9 = new ArmorStatusWidget() {
                  @Override
                  protected ArmorStatusContract m$1s() {
                     return (ArmorStatusContract)SixtySevenClientMod.effect(var1);
                  }

                  @Override
                  public boolean isEnabled() {
                     return SixtySevenClientMod.active(var1);
                  }

                  @Override
                  public void m$6j() {
                     SixtySevenClientMod.toggle(var1);
                  }

                  @Override
                  public void m$5w(boolean var1x) {
                     SixtySevenClientMod.setWanted(var1, var1x);
                  }

                  @Override
                  public String m$31() {
                     return SixtySevenClientMod.state(var1);
                  }
               };
               Fps.m$1(var9);
               this.module = var9;
               if (true) {
                  break label189;
               }
            }

            if (var1 == ModuleKey.POTION_EFFECTS) {
               PotionEffectsWidget var10 = new PotionEffectsWidget() {
                  @Override
                  protected PotionEffectsContract m$1s() {
                     return (PotionEffectsContract)SixtySevenClientMod.effect(var1);
                  }

                  @Override
                  public boolean isEnabled() {
                     return SixtySevenClientMod.active(var1);
                  }

                  @Override
                  public void m$6j() {
                     SixtySevenClientMod.toggle(var1);
                  }

                  @Override
                  public void m$5w(boolean var1x) {
                     SixtySevenClientMod.setWanted(var1, var1x);
                  }

                  @Override
                  public String m$31() {
                     return SixtySevenClientMod.state(var1);
                  }
               };
               Fps.m$1(var10);
               this.module = var10;
               if (true) {
                  break label189;
               }
            }

            if (var1 == ModuleKey.CROSSHAIR) {
               CrosshairModule var11 = new CrosshairModule(ModuleCategory.COMBAT) {
                  @Override
                  protected CrosshairContract m$5y() {
                     return (CrosshairContract)SixtySevenClientMod.effect(var1);
                  }

                  @Override
                  public boolean isEnabled() {
                     return SixtySevenClientMod.active(var1);
                  }

                  @Override
                  public void m$6j() {
                     SixtySevenClientMod.toggle(var1);
                  }

                  @Override
                  public void m$5w(boolean var1x) {
                     SixtySevenClientMod.setWanted(var1, var1x);
                  }

                  @Override
                  public String m$31() {
                     return SixtySevenClientMod.state(var1);
                  }
               };
               this.module = var11;
               if (true) {
                  break label189;
               }
            }

            if (!var1.isReadout()) {
               this.module = (Keybind)(switch (var1) {
                  case WATERMARK -> new WatermarkWidget() {
                     @Override
                     protected WatermarkContract m$1s() {
                        return (WatermarkContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case INVENTORY -> new InventoryWidget() {
                     @Override
                     protected InventoryContract m$1s() {
                        return (InventoryContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case MODULE_LIST -> new ModuleListWidget() {
                     @Override
                     protected ModuleListContract m$1s() {
                        return (ModuleListContract)SixtySevenClientMod.effect(var1);
                     }

                     @Override
                     protected List<Keybind> modules() {
                        return SixtySevenClientMod.menuModules();
                     }
                  };
                  case SERVER_INFO -> new ServerInfoWidget() {
                     @Override
                     protected ServerInfoContract m$1s() {
                        return (ServerInfoContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case REGION_MAP -> new RegionMapWidget() {
                     @Override
                     protected RegionMapContract m$1s() {
                        return (RegionMapContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case CUSTOM_GLINT -> new CustomGlintModule() {
                     @Override
                     public CustomGlintContract m$3k() {
                        return (CustomGlintContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case ANIMATIONS -> new AnimationsModule() {
                     @Override
                     protected AnimationsContract m$1s() {
                        return (AnimationsContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case COORD_SNAPPER -> new CoordSnapperModule() {
                     @Override
                     protected CoordSnapperContract m$1s() {
                        return (CoordSnapperContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case ARMOR_TRIM_HIDER -> new ArmorTrimHiderModule() {
                     @Override
                     protected ArmorTrimHiderContract m$1s() {
                        return (ArmorTrimHiderContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case SKIN_PROTECT -> new SkinProtectModule() {
                     @Override
                     protected SkinProtectContract m$1s() {
                        return (SkinProtectContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case WEATHER_NOTIFIER -> new WeatherNotifierModule() {
                     @Override
                     protected WeatherNotifierContract m$1s() {
                        return (WeatherNotifierContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case MOTION_BLUR -> new MotionBlurModule() {
                     @Override
                     protected MotionBlurContract m$1s() {
                        return (MotionBlurContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case NAME_PROTECT -> new NameProtectModule() {
                     @Override
                     protected NameProtectContract m$1s() {
                        return (NameProtectContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case TOGGLE_SPRINT -> new ToggleSprintModule() {
                     @Override
                     protected ToggleSprintContract m$1s() {
                        return (ToggleSprintContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case AUTO_WALK -> new AutoWalkModule() {
                     @Override
                     protected AutoWalkContract m$1s() {
                        return (AutoWalkContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case CREAMY_KEYS -> new CreamyKeysModule() {
                     @Override
                     protected CreamyKeysContract m$1s() {
                        return (CreamyKeysContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case SPOTIFY -> new SpotifyWidget() {
                     @Override
                     protected SpotifyContract m$1s() {
                        return (SpotifyContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case AURORA -> new AuroraModule() {
                     @Override
                     public AuroraContract m$1s() {
                        return (AuroraContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case CRYSTAL_PULSE -> new CrystalPulseModule() {
                     @Override
                     public CrystalPulseContract m$1s() {
                        return (CrystalPulseContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case LUMA -> new LumaModule() {
                     @Override
                     public LumaContract m$1s() {
                        return (LumaContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case JUMP_CIRCLES -> new JumpCirclesModule() {
                     @Override
                     public JumpCirclesContract m$1s() {
                        return (JumpCirclesContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case HIT_PARTICLES -> new HitParticlesModule() {
                     @Override
                     public HitParticlesContract m$1s() {
                        return (HitParticlesContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case BLOCK_OUTLINE -> new BlockOutlineModule() {
                     @Override
                     public BlockOutlineContract m$1s() {
                        return (BlockOutlineContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case SKY -> new SkyModule() {
                     @Override
                     public SkyContract m$1s() {
                        return (SkyContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case FREELOOK -> new FreelookModule() {
                     @Override
                     protected FreelookContract m$1s() {
                        return (FreelookContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case NAMETAGS -> new NametagsModule() {
                     @Override
                     protected NametagsContract m$1s() {
                        return (NametagsContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case RADAR -> new RadarWidget() {
                     @Override
                     protected boolean m$6z(MinecraftClient var1x, PlayerEntity var2) {
                        return !var2.isSpectator() && var1x.player.canSee(var2);
                     }

                     @Override
                     protected RadarContract m$1s() {
                        return (RadarContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case TARGET_ESP -> new TargetEspModule() {
                     {
                        this.settings.remove(this.throughWalls);
                        this.settings.remove(this.invisiblePlayers);
                     }

                     @Override
                     protected TargetEspContract m$1s() {
                        return (TargetEspContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case CHAT_MACRO -> new ChatMacroModule() {
                     @Override
                     protected ChatMacroContract m$1s() {
                        return (ChatMacroContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case DISCORD_PRESENCE -> new DiscordPresenceModule() {
                     @Override
                     protected DiscordPresenceContract m$1s() {
                        return (DiscordPresenceContract)SixtySevenClientMod.effect(var1);
                     }

                     @Override
                     protected String m$1c() {
                        return SharedConfig.m$0();
                     }
                  };
                  case ROLES -> new RolesModule() {
                     @Override
                     public RolesContract m$1s() {
                        return (RolesContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case FULLBRIGHT -> new FullbrightModule() {
                     @Override
                     protected FullbrightContract m$1s() {
                        return (FullbrightContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case RADIO -> new RadioModule() {
                     @Override
                     protected RadioContract m$1s() {
                        return (RadioContract)SixtySevenClientMod.effect(var1);
                     }

                     @Override
                     protected void m$1z() {
                        SixtySevenClientMod.setWanted(var1, RadioListenerFailed.on());
                     }
                  };
                  case ANTI_GHOST_BLOCK -> new AntiGhostBlockModule() {
                     @Override
                     protected AntiGhostBlockContract m$1s() {
                        return (AntiGhostBlockContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case GOLIATH_RTP -> new GoliathRtpFeature();
                  case STAFF_LIVE -> new StaffLiveModule() {
                     @Override
                     protected StaffLiveContract m$1s() {
                        return (StaffLiveContract)SixtySevenClientMod.effect(var1);
                     }
                  };
                  case ELYTRA_AUTOPILOT -> new ElytraAutopilotFeature();
                  case EASY_PLACE -> new PlacementFeature(var1);
                  case SCHEMATIC_BUILDER -> new PlacementFeature(var1);
                  case AUTO_TOTEM, INV_TOTEM -> new DelayFeature(var1);
                  case AUTO_TOOL -> new AutoToolFeature();
                  case STAFFLIST -> new StaffListFeature();
                  case STAFF_PANEL -> new RuntimeHelper6();
                  case FAKE_LOOT_DROP -> new FakeLootDropFeature();
                  case ANTI_INSTANT_BREAK -> new AntiInstantBreakFeature();
                  case FAKE_PAY -> new FakePayFeature();
                  case FAKE_STATS -> new FakeStatsFeature();
                  case AUTO_CLICKER -> new AutoClickerFeature();
                  case PANIC_ORDER -> new PanicOrderFeature();
                  case ANCHOR_MACRO -> new AnchorMacroFeature();
                  case ITEM_OUTLINER -> new ItemOutlinerModule(
                     () -> (ItemOutlinerContract)SixtySevenClientMod.effect(var1)
                  );
                  case CAVE_ANALYZER -> new CaveAnalyzerModule(
                     () -> (CaveAnalyzerContract)SixtySevenClientMod.effect(var1)
                  );
                  case PEARL_NAME_TAGS -> new PearlNameTagsModule(
                     () -> (PearlNameTagsContract)SixtySevenClientMod.effect(var1)
                  );
                  case PLAYER_ESP -> RuntimeHelper3.m$4();
                  case MOB_ESP -> RuntimeHelper3.m$3();
                  case HOLE_ESP -> RuntimeHelper3.m$2();
                  case BLOCK_ESP -> RuntimeHelper3.m$0();
                  case STORAGE_ESP -> RuntimeHelper3.m$7();
                  case SPAWNER_BEAM -> RuntimeHelper3.m$5();
                  case SPAWNER_NAMETAGS -> RuntimeHelper3.m$6();
                  case FREECAM -> RuntimeHelper5.m$1e();
                  case AIR_JUMP -> new JumpHeightFeature(var1, "Jump Height", 0.55, 0.2, 1.5);
                  case HIGH_JUMP -> new JumpHeightFeature(var1, "Jump Height", 0.85, 0.42, 2.5);
                  case LONG_JUMP -> new JumpHeightFeature(var1, "Horizontal Boost", 1.25, 0.3, 4.0);
                  case ELYTRA_FLY -> new JumpHeightFeature(var1, "Horizontal Speed", 1.2, 0.2, 4.0);
                  case FAST_CLIMB -> new JumpHeightFeature(var1, "Climb Speed", 0.45, 0.1, 1.5);
                  case SPIDER -> new JumpHeightFeature(var1, "Climb Speed", 0.28, 0.05, 1.0);
                  case WATER_SPEED -> new JumpHeightFeature(var1, "Water Speed", 0.5, 0.1, 1.5);
                  case MOVEMENT_SPEED -> new JumpHeightFeature(var1, "Speed", 0.42, 0.1, 1.5);
                  case JESUS -> new JumpHeightFeature(var1, "Surface Speed", 0.38, 0.1, 1.5);
                  case FLIGHT -> new JumpHeightFeature(var1, "Horizontal Speed", 0.55, 0.1, 2.0);
                  case CHUNK_FINDER -> RuntimeHelper3.m$1();
                  case STEP -> new StepHeightFeature(var1);
                  case SPEED_MINE -> new StepHeightFeature(var1);
                  case INSTANT_BREAK -> new StepHeightFeature(var1);
                  case NO_FALL -> new StepHeightFeature(var1);
                  case FAST_EAT -> new StepHeightFeature(var1);
                  case FAST_USE -> new StepHeightFeature(var1);
                  case TRIGGERBOT -> RuntimeHelper.m$4();
                  case AUTO_TPA -> new AutoTPAFeature();
                  case HITBOX -> RuntimeHelper.hitbox();
                  case BLOCK_ENTITY_ESP -> new RangeFeature2(var1);
                  case BLOCK_ENTITY_DEBUG -> new RangeFeature2(var1);
                  case CLUSTER_ESP -> new RangeFeature2(var1);
                  case SPAWNER_PROTECT -> new SpawnerProtectFeature();
                  case AIM_ASSIST -> RuntimeHelper.m$0();
                  case SWORD_PVP_BOT -> new FightRangeFeature();
                  case BOAT_FLY -> new BoatFlyFeature();
                  case ANCHOR_AURA -> new PlaceDelayFeature(var1);
                  case AUTO_CRYSTAL -> new PlaceDelayFeature(var1);
                  case AUTO_TRAP -> new PlaceDelayFeature(var1);
                  case CRYSTAL_AURA -> new PlaceDelayFeature(var1);
                  case CRYSTAL_MACRO -> new PlaceDelayFeature(var1);
                  case MEDIA_BASE_FINDER -> new MediaBaseFinderFeature();
                  case PHASE -> new PhaseFeature();
                  case STORAGE_ESP_BYPASS -> new RangeFeature(var1);
                  case SUS_CHUNK_FINDER -> new RangeFeature(var1);
                  case SUS_CHUNK_FINDER_V2 -> new SimulationDistanceFeature();
                  case FAKE_LAG -> new FakeLagFeature();
                  case KNOCKBACK_DELAY -> new KnockbackDelayFeature();
                  case TUNNEL_BASE_FINDER -> new TunnelBaseFinderFeature();
                  case ANTI_VANISH -> new AntiVanishFeature();
                  case DOUBLE_ANCHOR -> new DoubleAnchorFeature();
                  case GAMBLE_RIGGER -> new RuntimeHelper2();
                  case RELOG_METHOD -> new RelogMethodFeature();
                  default -> throw new IllegalArgumentException("Missing visual module " + var1);
               });
               this.module
                  .m$j(
                     () -> SixtySevenClientMod.active(var1),
                     var1x -> SixtySevenClientMod.setWanted(var1, var1x),
                     () -> SixtySevenClientMod.toggle(var1)
                  );
               if (this.module instanceof Background var12) {
                  Fps.m$1(var12);
               }
            } else {
               char var13 = switch (var1) {
                  case CLOCK -> '\ue087';
                  case CPS -> '\ue120';
                  case COORDINATES -> '\ue111';
                  case PING -> '\ue1ae';
                  case TPS -> '\ue038';
                  default -> '\ue1bf';
               };

               short var14 = switch (var1) {
                  case CLOCK -> 69;
                  case CPS -> 96;
                  default -> 16;
                  case PING -> 200;
                  case TPS -> 376;
                  case SPEED -> 288;
               };

               byte var6 = switch (var1) {
                  case CLOCK -> 16;
                  case COORDINATES -> 76;
                  default -> 46;
               };
               ShowIconWidget var7 = new ShowIconWidget(
                  var1.label,
                  var13,
                  k(var1),
                  var1.defaultEnabled(),
                  0,
                  0,
                  var14,
                  var6,
                  () -> SixtySevenClientMod.readoutText(var1, true),
                  () -> SixtySevenClientMod.readoutText(var1, false)
               ) {
                  @Override
                  public boolean isEnabled() {
                     return SixtySevenClientMod.active(var1);
                  }

                  @Override
                  public void m$6j() {
                     SixtySevenClientMod.toggle(var1);
                  }

                  @Override
                  public void m$5w(boolean var1x) {
                     SixtySevenClientMod.setWanted(var1, var1x);
                  }

                  @Override
                  public String m$31() {
                     return SixtySevenClientMod.state(var1);
                  }
               };
               Fps.m$1(var7);
               this.module = var7;
            }
         }
      }

      this.k = this.m$1();
      this.m$0(var2);
   }

   void m$0(JsonObject var1) {
      this.k(this.k);
      this.k(var1);
      this.saved = this.m$1();
   }

   private void k(JsonObject var1) {
      if (this.module instanceof Background var3 && var1.has("layout") && var1.get("layout").isJsonObject()) {
         var3.m$57(var1.getAsJsonObject("layout"));
      }

      this.module.keybind.m$c(var1.get("key"));
      if (var1.has("list") && var1.get("list").isJsonPrimitive()) {
         this.module.showInList.m$c(var1.get("list"));
      }

      JsonElement var8 = var1.get("settings");
      if (var8 != null && var8.isJsonObject()) {
         for (SettingHelper3 var5 : this.module.settings) {
            try {
               if (!var5.m$f()) {
                  var5.m$c(var8.getAsJsonObject().get(var5.name));
               }
            } catch (RuntimeException var7) {
            }
         }
      }
   }

   JsonObject m$1() {
      JsonObject var2 = new JsonObject();

      for (SettingHelper3 var4 : this.module.settings) {
         if (!var4.m$f()) {
            var2.add(var4.name, var4.m$n());
         }
      }

      JsonObject var6 = new JsonObject();
      var6.add("key", this.module.keybind.m$n());
      var6.add("list", this.module.showInList.m$n());
      var6.add("settings", var2);
      if (this.module instanceof Background var7) {
         var6.add("layout", var7.m$3g());
      }

      return var6;
   }

   private static String k(ModuleKey var0) {
      return switch (var0) {
         case CLOCK -> "Your local time.";
         case CPS -> "Left mouse clicks in the past second.";
         case COORDINATES -> "Your position and facing direction.";
         case PING -> "Latency to the server.";
         case TPS -> "Server tick rate estimated from time updates.";
         case SPEED -> "Horizontal speed in blocks per second.";
         case ZOOM -> "Zoom the camera. Use the scroll wheel to adjust magnification.";
         case FPS -> "Frames per second.";
         case CUSTOM_FOV -> "Adjust the camera's field of view.";
         case DIRECTION -> "A compass band with your heading.";
         case KEYSTROKES -> "Shows your movement keys and clicks.";
         case ARMOR_STATUS -> "Your armour and held items with their durability.";
         case POTION_EFFECTS -> "Your active effects and how long they last.";
         case CROSSHAIR -> "Customise the shape and colour of the crosshair.";
         default -> var0.label;
      };
   }
}
