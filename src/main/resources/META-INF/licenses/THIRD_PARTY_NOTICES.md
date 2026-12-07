# Third-party references

The gameplay modules under `src/main/java/com/sixtyseven/legacy` were imported
from the previous 67client source supplied with this task. Source attribution
comments have been retained.

## Meteor Client

The supplied previous client's notice records that behavior for the
**Anti-Cheat Off** category was researched using Meteor Client:

- Source: https://github.com/MeteorDevelopment/meteor-client
- Revision consulted: `8fec12d0dab6befaf5741e771faa10f2c55daccf`
- License: GNU General Public License v3.0

According to that source notice, the implementation was written independently
against Minecraft/Fabric APIs; Meteor source files and anti-cheat-specific
bypass and packet-evasion logic were not copied.

## Alert sounds

The anticheat alert's sounds (`assets/sixtyseven/sounds/alert/`) come from Freesound and
are released under Creative Commons 0, so no attribution is required; listed for reference:

- `alarm.ogg`: "Alarm/Alert" by Rickplayer, https://freesound.org/people/Rickplayer/sounds/531488/
- `klaxon.ogg`: "16 bit Klaxon / Alarm Synth Loop" by Andygun11, cut to three pulses,
  https://freesound.org/people/Andygun11/sounds/808538/
- `chime.ogg`: "Short Success Sound Glockenspiel Treasure Video Game" by FunWithSound, made
  louder, https://freesound.org/people/FunWithSound/sounds/456965/

## Anubis

These features follow the behaviour of the Anubis client (decompiled release
`Anubis Client 1.0`, mod id `anubisplus`, author 4ldenz):

- Source: https://github.com/4ldenz/Anubis-client
- License: GNU General Public License v3.0 only
- Additional gameplay ports: Sword PvP Bot, Crystal Aura, Anchor Aura, Crystal
  Macro, Auto Trap, Fake Lag, Knockback Delay, Boat No Clip, Storage ESP Bypass,
  Tunnel Base Finder, Media Base Finder, Sus Chunk Finder V2, Block Entity Debug
  and Anti Vanish, plus their supporting detectors, planners and event code,
  under `src/main/java/com/sixtyseven/anubis/`. Minecraft names were translated
  to Mojang mappings. Native adapters provide settings/configuration, friends,
  real camera turns, HUD/chat and world rendering; ImGui is not included.
- The supplied full Anubis license is retained in `LICENSE` and in the release
  jar at `META-INF/licenses/Anubis-GPL-3.0.txt`.
- Region Map data and layout (`donut/Goliaths`, `donut/GoliathMap`,
  `hud/elements/RegionMap`), Goliath RTP (`module/modules/GoliathRtpModule`,
  `ui/goliath/GoliathPickerScreen`), Staff Live (`live/LiveChannels`,
  `module/modules/StaffLiveModule`, `hud/elements/LivePanel`), Anti Ghost Block
  (`module/modules/AntiGhostBlockModule`, `mixin/AntiGhostBlock*`), Elytra Autopilot
  (`module/modules/ElytraAutopilotModule`, `automation/`), the auction-house code
  (`donut/ah/`), Easy Place (`module/modules/EasyPlaceModule`, `build/`) and Schematic
  Builder (`module/modules/SchematicBuilderModule`, `build/builder/`), plus the mixins
  they use (`mixin/Ah*`, `mixin/Aim*`, `mixin/Autopilot*`, `mixin/EasyPlace*`,
  `mixin/SchematicBuilder*`). The classes carry a "Behaviour after Anubis" line in
  their Javadoc.

They were rewritten for this client's module, HUD and UI code, but they are based
on GPL-3.0 code, so they count as a derived work: **anyone who distributes a build
containing them has to offer the corresponding source under GPL-3.0.** Keep that in
mind for obfuscated or closed releases.

## Cave Analyzer


The Cave Analyzer module follows the behaviour of the Meteor addon "Cave Analyzer" 1.0.0
(mod id `cave-analyzer`, authors Horus and 4ldenz):

- License: GNU General Public License v3.0
- Code: `src/main/java/com/sixtyseven/cave/`, `module/modules/CaveAnalyzerModule`,
  `render/world/fx/CaveBeamRenderer`. The classes carry a "Behaviour after Cave Analyzer" line
  in their Javadoc. The rating thresholds are taken over as they are. The addon's search for
  player-dug 3 x 3 tunnels was rewritten (`cave/TunnelFinder`) to find them in any direction.

It was rewritten for this client, but the same rule as for Anubis applies: a distributed build
containing it has to offer the corresponding source under GPL-3.0.

## Johnny Sins face reference

`assets/sixtyseven/textures/skins/johnny_sins_reference.jpg` is the unchanged 426x600 portrait
served at https://artistsimages.b-cdn.net/johnny-sins/johnny-sins-1.jpg and linked by
https://starclinch.com/johnny-sins. Its face is projected onto the custom Johnny Sins model.
No photographer or open license was identified on the source page. Original rights remain
with their respective holders. On 19 November 2026 the project owner confirmed separate permission
to distribute this portrait in the 67client wardrobe. The code licence applies only to the code.
Appearance references and model limitations are recorded in
`tools/skinpreview/references/johnny-sins/README.md`.

## 3D skin models

The `.s67` models in `assets/sixtyseven/models/skins/` were converted from models published on
Sketchfab under the Creative Commons Attribution 4.0 licence
(https://creativecommons.org/licenses/by/4.0/). Changes to all of them: converted to this client's
own mesh format, textures merged into one atlas and resized, given a skeleton or re-posed where
needed, animated. The conversion recipes are in `tools/skinpreview/specs/`. The licence covers each
author's model; the characters themselves remain the property of their respective owners.

- `spongebob.s67`: "The SpongeBob Squarepants" by Pixel (https://sketchfab.com/stefan.lengyel1),
  https://sketchfab.com/3d-models/the-spongebob-squarepants-74e87e0af5b2495792d8068d561fd816
- `six_seven.s67`: "67 / steal a brainrot" by mimomo (https://sketchfab.com/mimomoabdulhamidov),
  https://sketchfab.com/3d-models/67-steal-a-brainrot-a7497f5f945646968e6e0584ad29f27b
- `verity.s67`: "Verity Monster™" by GranDussek (https://sketchfab.com/GranDussek),
  https://sketchfab.com/3d-models/verity-monstertm-3ec67a929c054883bc7a6b6fc7ac8382
- `charlie_kirk.s67`: "Charlie kirk (FREEDOM Shirt)" by 1PlayerChryyzz (https://sketchfab.com/Chryyzz),
  https://sketchfab.com/3d-models/charlie-kirk-freedom-shirt-5221d24464ae48a3b6e1ce24c416d608
- `bonnie.s67`: "Абеме фнаф дум" by Feddy-ruskiy (https://sketchfab.com/Feddy-ruskiy),
  https://sketchfab.com/3d-models/ff4b6a0ba0ee40d3b61d77a66d51303a
- `ghost_azrael.s67`: "Ghost (Azrael)" by Xeniophases (GH0ST CAMERAMAN) (https://sketchfab.com/Im_Xeniophages),
  https://sketchfab.com/3d-models/ghost-azrael-e4b82f14e38e4aa4b74d0822d6b441de
- `six_seven_kid.s67`: "67 kid" by elquintopino508 (https://sketchfab.com/elquintopino508),
  https://sketchfab.com/3d-models/67-kid-b8fbbf3164e74d3ca2ad71e36a922e1d
- `skibidi_toilet.s67`: "First Skibidi Toilet" by Toilet (https://sketchfab.com/ToiletFax),
  https://sketchfab.com/3d-models/first-skibidi-toilet-f9d05116be26460ca12d0e0ecfa315ee
- `tung_tung_sahur.s67`: "Tung Tung Tung Sahur" by Eks.Art (https://sketchfab.com/Eks.Art),
  https://sketchfab.com/3d-models/tung-tung-tung-sahur-91ddd9079bd84019ba4a12e01d93a0d6
- `batman.s67`: "Arkham City Batman" by LKFisto1707 (https://sketchfab.com/LKFisto1707),
  https://sketchfab.com/3d-models/arkham-city-batman-648984b9b606483383260c25099d81b9
- `juri_han.s67`: "Streer Fighter Juri Han T pose" by lawlietrecluze (https://sketchfab.com/lawlietrecluze),
  https://sketchfab.com/3d-models/streer-fighter-juri-han-t-pose-3b7fc93f59c04a668c108961168cf967
- `rico.s67`: "Rico" by gaddiellartey2010 (https://sketchfab.com/gaddiellartey2010),
  https://sketchfab.com/3d-models/rico-9c1522ddd44d410d8bd367963c7c929c
- `dancing_banana.s67`: "Banana Dancing Fortnite" by Jesús Dorado (https://sketchfab.com/chuchodorado416),
  https://sketchfab.com/3d-models/banana-dancing-fortnite-c1db1b10f9b14717ba731d7f49d25443
- `breckie_hill.s67`: "Breckie Hill Fortnite" by SYMXY_ (https://sketchfab.com/SYMXY_),
  https://sketchfab.com/3d-models/breckie-hill-fortnite-e4da387ec68b4e75b2b7f7abe1db18d9

`charizard.s67` comes from a model file "Charzard Flying" supplied by the project owner; its author
and licence are not recorded in the file. On 19 November 2026 the project owner confirmed permission
to distribute this model in the 67client wardrobe.
