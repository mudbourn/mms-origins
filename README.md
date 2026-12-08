# mms-origins

A Fabric mod for Minecraft 26.3 that adds MMS origin content for Origins:
Legacy. It is almost entirely a datapack; the Java layer covers only the few
behaviours no Apoli power factory can express.

## Building

```bash
./gradlew build
```

## Credits

The Elytrian custom wing textures and menu icons (Feathered, Golden, Rainbow,
Paper, Magic, Flandre, Ikaros, Nymph, Astraea, Chaos, Hiyori, and Melan wings)
are from LocusAzzurro's Icarus Wings
(https://github.com/LocusAzzurro/IcarusWings) by LocusAzzurro, used under the
GNU General Public License v3.0. Those files remain under the GPL-3.0; the full
license and a list of the exact files and changes are in `src/main/resources/licenses/`. The rest
of mms-origins is under the GNU Lesser General Public License v3.0 only (see
`LICENSE`, which builds on the GPL-3.0 text in `COPYING`).

The Grovekeeper's jungle textures (`grovekeeper.png` and `grovekeeper_layer.png`
under `assets/mms_origins/textures/entity/`) are the jungle creaking textures from
DialingSpoon527's Grafted Creaking (https://github.com/19Phin/Grafted-Creaking),
used unmodified under the MIT License; see `src/main/resources/licenses/NOTICE-GraftedCreaking.txt`.

The Water Resistance effect, its potions and their texture are ported from
Alliegaytor's Water Resistance Potion
(https://codeberg.org/Alliegaytor/water-resistance-potion), used under the GNU
Lesser General Public License v3.0 only, the same license as mms-origins. The
files and changes are listed in `src/main/resources/licenses/NOTICE-WaterResistancePotion.txt`.

The diet hunger bar icons under `assets/mms_origins/textures/gui/sprites/hud/hunger/`
and `assets/mms_origins/textures/gui/appleskin/` come from these resource packs,
used unmodified:

- Raw meat (carnivores): Raw Meat Hunger Bar by thatenbypan
  (https://modrinth.com/resourcepack/raw-meat-hunger-bar). All Rights Reserved;
  these files remain the property of their creator and are not covered by
  mms-origins' LGPL-3.0 license.
- Melon (Verdant Diet): Melon Hunger Bar by Teni.
- Carrot (Vegetarian): Carrot Hunger Bar by Xpoxy.
- Fuel (Blazeborn): the "energy" hunger bar pack, author unknown.
- Paws (Saprophyte): Pawsome pack 2.0, author unknown.
