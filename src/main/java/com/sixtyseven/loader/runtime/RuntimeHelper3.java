package com.sixtyseven.loader.runtime;

import com.sixtyseven.hud.Fps;
import com.sixtyseven.legacy.module.impl.BlockESPModule;
import com.sixtyseven.legacy.module.impl.ChunkFinderModule;
import com.sixtyseven.legacy.module.impl.HoleESPModule;
import com.sixtyseven.legacy.module.impl.MobESPModule;
import com.sixtyseven.legacy.module.impl.PlayerESPModule;
import com.sixtyseven.legacy.module.impl.SpawnerBeamModule;
import com.sixtyseven.legacy.module.impl.SpawnerNametagsModule;
import com.sixtyseven.legacy.module.impl.StorageESPModule;
import com.sixtyseven.legacy.render.Beacon;
import com.sixtyseven.legacy.render.Full;
import com.sixtyseven.legacy.render.Full2;
import com.sixtyseven.legacy.render.Full3;
import com.sixtyseven.legacy.render.Glow;
import com.sixtyseven.legacy.render.RenderHelper;
import com.sixtyseven.legacy.render.RenderHelper10;
import com.sixtyseven.legacy.render.RenderHelper4;
import com.sixtyseven.legacy.render.RenderHelper7;
import com.sixtyseven.legacy.render.util.UtilHelper;
import com.sixtyseven.loader.ModuleKey;
import com.sixtyseven.loader.contracts.BlockEspContract;
import com.sixtyseven.loader.contracts.ChunkFinderContract;
import com.sixtyseven.loader.contracts.HoleEspContract;
import com.sixtyseven.loader.contracts.MobEspContract;
import com.sixtyseven.loader.contracts.PlayerEspContract;
import com.sixtyseven.loader.contracts.SpawnerBeamContract;
import com.sixtyseven.loader.contracts.SpawnerNametagsContract;
import com.sixtyseven.loader.contracts.StorageEspContract;
import com.sixtyseven.render.shader.ShaderHelper2;
import net.minecraft.client.MinecraftClient;

final class RuntimeHelper3 {
   private static SpawnerNametagsModule k;

   private RuntimeHelper3() {
   }

   static void m$8() {
      ShaderHelper2.m$1((var0, var1, var2, var3) -> RenderHelper10.m$1());
      ShaderHelper2.m$0(RenderHelper10::m$1);
      Fps.m$g(
         (var0, var1, var2) -> {
            MinecraftClient var3 = MinecraftClient.getInstance();
            if (RenderHelper10.m$3(var3)) {
               RenderHelper10.render(new UtilHelper(var0), var3, var1, var2);
            }
         },
         (var0, var1, var2) -> {
            if (k != null
               && SixtySevenClientMod.effect(ModuleKey.SPAWNER_NAMETAGS) instanceof SpawnerNametagsContract var3) {
               RenderHelper7.m$0(var0, var1, var2, k, var3);
            }
         }
      );
   }

   static SpawnerNametagsModule m$6() {
      SpawnerNametagsModule var0 = new SpawnerNametagsModule();
      var0.m$f();
      k = var0;
      ShaderHelper2.m$1((var1, var2, var3, var4) -> {
         if (var0.isEnabled()) {
            RenderHelper.m$0(var1, var2, var3, var0);
         }
      });
      ShaderHelper2.m$0(var0.scan::clear);
      return var0;
   }

   static ChunkFinderModule m$1() {
      ChunkFinderModule var0 = new ChunkFinderModule() {
         @Override
         protected int m$3n(long var1, int var3) {
            return SixtySevenClientMod.effect(ModuleKey.CHUNK_FINDER) instanceof ChunkFinderContract var4
               ? var4.midpoint(var1, var3)
               : super.m$3n(var1, var3);
         }
      };
      var0.m$f();
      ShaderHelper2.m$1((var1, var2, var3, var4) -> {
         if (var0.isEnabled()) {
            RenderHelper4.render(var1, var2, var3, var0);
         }
      });
      ShaderHelper2.m$0(var0::clear);
      return var0;
   }

   static PlayerESPModule m$4() {
      PlayerESPModule var0 = new PlayerESPModule();
      var0.m$f();
      ShaderHelper2.m$1((var1, var2, var3, var4) -> {
         if (SixtySevenClientMod.effect(ModuleKey.PLAYER_ESP) instanceof PlayerEspContract var5) {
            Glow.m$1(var1, var2, var3, var0, var5);
         }
      });
      return var0;
   }

   static MobESPModule m$3() {
      MobESPModule var0 = new MobESPModule();
      var0.m$f();
      ShaderHelper2.m$1((var1, var2, var3, var4) -> {
         if (SixtySevenClientMod.effect(ModuleKey.MOB_ESP) instanceof MobEspContract var5) {
            Glow.m$0(var1, var2, var3, var0, var5);
         }
      });
      return var0;
   }

   static HoleESPModule m$2() {
      HoleESPModule var0 = new HoleESPModule();
      var0.m$f();
      ShaderHelper2.m$1((var1, var2, var3, var4) -> {
         if (SixtySevenClientMod.effect(ModuleKey.HOLE_ESP) instanceof HoleEspContract var5) {
            Full.render(var1, var2, var3, var0, var5);
         }
      });
      ShaderHelper2.m$0(Full::clear);
      return var0;
   }

   static BlockESPModule m$0() {
      BlockESPModule var0 = new BlockESPModule();
      var0.m$f();
      ShaderHelper2.m$1((var1, var2, var3, var4) -> {
         if (SixtySevenClientMod.effect(ModuleKey.BLOCK_ESP) instanceof BlockEspContract var5) {
            Full2.render(var1, var2, var3, var0, var5);
         }
      });
      ShaderHelper2.m$0(Full2::clear);
      return var0;
   }

   static StorageESPModule m$7() {
      StorageESPModule var0 = new StorageESPModule();
      var0.m$f();
      ShaderHelper2.m$1((var1, var2, var3, var4) -> {
         if (SixtySevenClientMod.effect(ModuleKey.STORAGE_ESP) instanceof StorageEspContract var5) {
            Full3.render(var1, var2, var3, var0, var5);
         }
      });
      ShaderHelper2.m$0(var0::m$14);
      return var0;
   }

   static SpawnerBeamModule m$5() {
      SpawnerBeamModule var0 = new SpawnerBeamModule();
      var0.m$f();
      ShaderHelper2.m$1((var1, var2, var3, var4) -> {
         if (SixtySevenClientMod.effect(ModuleKey.SPAWNER_BEAM) instanceof SpawnerBeamContract var5) {
            Beacon.render(var1, var2, var3, var0, var5);
         }
      });
      ShaderHelper2.m$0(var0::clear);
      return var0;
   }
}
