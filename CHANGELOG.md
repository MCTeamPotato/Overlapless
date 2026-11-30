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
# 1.5.0
- The structure index is now a per-dimension sparse grid over 8x8 chunk cells instead of one entry per covered chunk. Reserving a structure costs a few cell lookups regardless of how large it is, so big structures and structure-heavy modpacks no longer drag chunk generation down as the world grows.
- The feature check is lock-free now: cell buckets are immutable arrays replaced on write, so feature placement never waits for structure generation and vice versa. "Check and reserve" still happens inside one short critical section, so two structures still cannot be accepted into the same space.
- Config entries are resolved and validated once instead of on every structure start and every feature placement, and the feature check no longer looks up the registry each time.
- Fixed the index being wiped on every world save. It is now dropped per dimension when the level unloads, so structures still avoid each other after an autosave.
- PrintStructureSkipEventInLog and PrintFeatureSkipEventInLog now default to false. Leaving them on in a structure-dense world was costing more than the checks themselves.
- Added Fabric 1.20.1 and 1.21.1. Fabric reads its settings from `config/overlapless.json`; Forge and NeoForge keep `overlapless-common.toml`.
- Added Forge 1.16.5.
- One source tree now builds 1.16.5/1.18.2/1.20.1 Forge, 1.20.1/1.21.1 Fabric and 1.21.1/1.21.4/1.21.6/1.21.8/1.21.11 NeoForge.
- Internal: the structure model moved to a Minecraft-free `core` package, all Minecraft access sits in `platform` and the mixins, and the loader specific entry points, config backends and unload hooks are split per loader.
- Internal: MixinExtras is no longer bundled; the hooks are plain `@Inject`/`@Redirect`.
- Internal: the feature hook redirects the actual `Feature#place` call instead of reading a shadowed field, which also fixed a missing refmap entry on old Forge.