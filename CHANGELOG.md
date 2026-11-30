# 1.0.0
- Initial release
# 1.0.1
- No longer requires Duplicationless as dep.
# 1.0.2
- Introduce config option "UnskippableStructures": These will always generate even if there are existing structures that occupy the chunk sections.
# 1.0.3
- Resolve a concurrent issue during existing structures' iteration
# 1.0.4
- Resolve https://github.com/MCTeamPotato/Overlapless/issues/1
# 1.0.5
- Minor compatibility improvement for custom WorldGenLevel in other mods
# 1.0.6
- Code refactor. No actual changes for players.
- Port to 1.16.5 and 1.18.2, as well as many subversions 1.21.x
# 1.1.0
- Introduce SkippableFeatures config option. You can write down the features' registry names here so they will not get overlapped with existing structures.
- Introduce PrintStructureSkipEventInLog and PrintFeatureSkipEventInLog config option
# 1.1.1
- Resolve https://github.com/MCTeamPotato/Overlapless/issues/2
# 1.2.0
- Port to fabric 1.21.1 and 1.20.1
- Fix Feature skipping logic
# 1.3.0
- Rework the existing structure index into a per-dimension sparse spatial grid, so chunk generation no longer scales with the bounding box area of the structures being generated.
- The feature check is now lock-free, and the structure check only holds a short critical section, so structure generation and feature placement no longer block each other on a global lock.
- Config entries are parsed and validated once instead of on every call, and the feature check no longer queries the registry per placement.
- Fix the index being wiped on every world save. It is now dropped per dimension on level unload.
- PrintStructureSkipEventInLog and PrintFeatureSkipEventInLog now default to false.
- Internal: the structure model moved to a Minecraft-free `core` package; all Minecraft access is now isolated in `platform` and the mixins, which keeps future multi-version work localized.
- Build: the project now uses a single Stonecutter workspace that builds 1.18.2 through 1.21.11 for Forge and NeoForge, instead of one branch per version.
# 1.4.0
- Port to Fabric 1.20.1 and 1.21.1. Fabric reads its settings from `config/overlapless.json` (Forge and NeoForge keep `overlapless-common.toml`); the index is dropped when the server stops.
- Backport to Forge 1.16.5.
- Internal: the loader specific entry points, config backends and unload hooks are split per loader, so `core` and the mixins stay shared between Forge, NeoForge and Fabric.
- Internal: MixinExtras is no longer bundled; the structure and feature hooks now use plain Mixin injectors.
- Internal: the feature hook now redirects the actual `Feature#place` call instead of reading a shadowed field, which also maps correctly on old Forge versions.