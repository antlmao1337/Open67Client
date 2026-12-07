# 67Client V3.0.0 — Clean Fabric 1.21.11 Source Reconstruction

A clean, deobfuscated, and compilable Java 21 / Fabric `1.21.11` source reconstruction of **67Client V3.0.0** fully done by Gemini 4 Neon on xhigh, 0 Human work involved :) (`sixtyseven_loader`, `1.0.0-pilot.1`), rebuilt with Gradle `9.7.1`, Fabric Loom `1.18.4`, and Yarn `1.21.11+build.6` mappings.

---

## Project Summary

| Property | Value |
| :--- | :--- |
| **Mod ID / Version** | `sixtyseven_loader` (`1.0.0-pilot.1`, built artifact `67client-3.0.0.jar`) |
| **Target Minecraft** | `1.21.11` (Fabric Loader `>=0.17.3`, verified on `0.19.5`) |
| **Mappings** | Yarn `1.21.11+build.6` (`intermediary` in remapped output JAR) |
| **Java Target** | Java 21 (`--release 21`) |
| **Source Tree** | `777` `.java` files (`660` main sources + `116` compiled module kernels + `OfflineKernelRegistry`) |
| **Compiled Output** | `1,151` `.class` files, `101` Mixins across `3` Mixin configs, `232` SHA-256-verified resources, `3` nested JiJ libraries |
| **Dependencies** | Fabric API `0.141.7+1.21.11`; nested local Maven JiJ artifacts (`jcef-api`, `jcefmaven`, `jlayer`) |
| **Supplied Artifact Gap** | `4` IDs listed in `67client-trust.json` (`zoom`, `clock`, `cps`, `custom-glint`) had no bundled payload in the source JAR and are left unfabricated |

---

## Reconstruction & Verification Pipeline

| Phase | Summary of Work | Key Outputs / Tools | Verified Result |
| :--- | :--- | :--- | :--- |
| **1. Structural Artifact Audit** | Inspected the input JAR (`1,623` ZIP entries) to catalog all class packages, Mixin configurations, resources, nested libraries, and build metadata while keeping the original input untouched. | `input/67client.jar` | Mapped `1,034` Java 21 `.class` files across `73` packages, `116` bundled module payloads, `232` assets/configs/licenses, `3` JiJ JARs, and `101` Mixins. |
| **2. Fabric 1.21.11 Toolchain Setup** | Configured a standalone Gradle `9.7.1` + Fabric Loom `1.18.4` workspace targeting Minecraft `1.21.11`, Yarn `1.21.11+build.6`, and Fabric API `0.141.7+1.21.11`, capturing the full `113`-JAR compile classpath. | `project/build.gradle`, `project/gradle.properties`, `project/settings.gradle` | Reproducible offline Gradle cache and full compile classpath ready for static tooling and compilation. |
| **3. Static Bytecode Cleanup & Kernel Unpacking** | Applied a pure-static ASM transformation pass to restore obfuscated string literals, remove dead exception handlers, fold constant-zero control-flow fields, and unpack all `116` bundled module payloads into standalone classes under `com.sixtyseven.features.kernels.*`. | `tools/ZkmDeobfuscator.java` | `425/425` string-obfuscated classes cleaned (`7,105` strings restored, `7,350` loads inlined, `11` dynamic `String[]` tables preserved), `3,810` bogus `catch -> athrow` blocks removed, `87` constant-zero fields folded (`1,446` reads), `116/116` payloads unpacked. |
| **4. Yarn Remapping & Symbol Normalization** | Remapped Minecraft references from `intermediary` to Yarn `1.21.11+build.6` via TinyRemapper (`MixinExtension`), normalized all `73` packages and `1,034` classes to eliminate Windows case-folding collisions, disambiguated JVM return-type-only overloads, and updated `fabric.mod.json` and all `3` `*.mixins.json` in lockstep. | `tools/RunTinyRemapper.java`, `tools/SymbolRenamer.java`, `work/class_rename_map.txt` | `0` leftover intermediary `class_`/`method_` references, `0` Windows case-folding collisions, `123` return-type-only overloads cleanly disambiguated. |
| **5. Resource Restoration & Hash Verification** | Extracted all shipped assets, licenses, and `67client-trust.json` into `src/main/resources` and checked every file digest against the original archive. | `tools/extract_resources.py`, `src/main/resources/` | `232/232` resource files verified SHA-256 identical to the source JAR (`0` missing, `0` mismatched). |
| **6. Decompilation & Direct Kernel Wiring** | Decompiled all main classes and all `116` module kernels with Vineflower `1.11.2` against the full classpath, reconstructed the `2` remaining decompiler-failed methods (`RolesHelper2.<clinit>`, `CaveHelper7.m$1()`) directly from bytecode, and wired `Offline.serve()` directly to compiled classes via `OfflineKernelRegistry`. | `tools/run_vineflower.py`, `tools/assemble_project.py`, `Offline.java`, `OfflineKernelRegistry.java` | `777` `.java` files assembled with `0` decompiler failure markers and `0` filename case collisions. |
| **7. Clean Java 21 Compilation** | Resolved decompiler typing and syntax artifacts across structured passes (switch fall-throughs, Yarn `1.21.11` API/field mappings, generic collection typing, overload/null disambiguation, constructor ordering, static-initializer array ordering, and Mixin `(Object)this instanceof` casts). | `tools/fix_batch1.py`, `tools/fix_batch2.py`, `tools/fix_batch3.py`, `tools/fix_clinit_order.py`, `tools/run_javac.py` | `javac --release 21` compiles all `777` files cleanly with `0` errors (exit code `0`). |
| **8. Fabric Loom Packaging & JiJ Bundling** | Placed the `3` nested libraries (`me.friwi:jcef-api`, `me.friwi:jcefmaven`, `javazoom:jlayer`) into a self-contained local Maven repository (`libs-repo/`) so Fabric Loom's `:processIncludeJars` and `:remapJar` bundle and remap the entire mod offline. | `tools/setup_libs_repo.py`, `project/libs-repo/`, `build/libs/67client-3.0.0.jar` | `gradle clean build --offline --no-daemon` exits `0`, producing a `41.4 MB` remapped Fabric JAR with `1,151` `.class` files, `3` nested JiJ JARs, and `101/101` Mixins remapped to `intermediary`. |
| **9. Static Bytecode & Isolated Runtime Audits** | Verified compiled bytecode parity against the original remapped bytecode across all classes and Mixins, and executed a zero-network JVM check instantiating every bundled kernel via `Offline.serve()`. | `tools/AuditOverloadTargets.java`, `tools/AuditClinitOrder.java`, `tools/AuditMixinCasts.java`, `tools/verify_deliverable.py`, `work/VerifyOfflineKernels.java` | `0` self-recursion or overload mismatches (`1,054` classes), `0` `<clinit>` read-before-write or missing static writes (`1,151` classes), `0` extra Mixin `CHECKCAST`s (`104` Mixin classes), `116/116` kernels instantiated and contract-verified offline. |
| **10. Live In-Game Verification** | Deployed the rebuilt JAR alongside `fabric-api-0.141.7+1.21.11.jar` into a fresh Minecraft `1.21.11` Prism Launcher instance (`Fabric Loader 0.19.5`, `LWJGL 3.3.3`). | `tools/create_prism_instance.py`, Prism instance `67Client 3.0.0 (1.21.11)` | Boots cleanly to Minecraft `1.21.11`, joins multiplayer servers, opens the ClickGUI, and executes modules in-game cleanly. |

---

## Project Layout

```text
project/
├── build.gradle                # Fabric Loom 1.18.4 / Java 21 / local Maven JiJ config
├── gradle.properties           # Minecraft 1.21.11, Yarn 1.21.11+build.6, Fabric API versions
├── settings.gradle             # Gradle plugin management
├── libs-repo/                  # Local Maven repo for jcef-api, jcefmaven, and jlayer
├── src/
│   └── main/
│       ├── java/com/sixtyseven/
│       │   ├── features/kernels/   # 116 unpacked, deobfuscated module kernels
│       │   ├── loader/             # Offline.java, OfflineKernelRegistry.java, contracts, runtime
│       │   ├── mixin/              # Gameplay & rendering Mixins
│       │   ├── module/             # Module implementations & settings
│       │   ├── render/             # Shaders, fonts, 2D/3D rendering helpers
│       │   ├── ui/                 # ClickGUI, HUD widgets, accounts & pickers
│       │   └── ...                 # Audio, cave, chat, config, emotes, media, skins, social
│       └── resources/
│           ├── assets/             # Verified textures, fonts, shaders, sounds, models
│           ├── fabric.mod.json     # Entrypoints, dependencies, Mixin configs
│           ├── 67client-*.mixins.json
│           ├── 67client-trust.json
│           └── LICENSE
└── build/libs/
    └── 67client-3.0.0.jar      # Final remapped Fabric 1.21.11 mod JAR
```

---

## Building from Source

Requires **JDK 21+** (tested with Temurin JDK 25 compiling with `--release 21`) and Gradle `9.7.1`.

```powershell
Set-Location 'C:\Users\USER\67Client-V3\project'
$env:JAVA_HOME = 'C:\Program Files\Eclipse Adoptium\jdk-25.0.5.10002-hotspot'
$env:GRADLE_USER_HOME = 'C:\Users\USER\67Client-V3\.gradle-home'
& 'C:\Users\USER\67Client-V3\tools\gradle-9.7.1\bin\gradle.bat' clean build --offline --no-daemon
```

The remapped output JAR is written to `build/libs/67client-3.0.0.jar`.

---

## Running in Minecraft 1.21.11

1. Create a Minecraft `1.21.11` Fabric profile (`Fabric Loader >=0.17.3`, Java `21+`).
2. Place `build/libs/67client-3.0.0.jar` and `fabric-api-0.141.7+1.21.11.jar` in the profile's `mods/` folder.
3. Launch Minecraft and press **Right Shift** (`key.sixtyseven_loader.menu`) to open the menu.

## Credits
Fully recovered by Gemini 4 Neon, Jar supplied and Auth stripped by [Dexter on Trillium Solutions](https://trillium.solutions/p/67-client-3)
