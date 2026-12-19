# 0.11.0

This version comes with some new ice themed particles, various new particle effects, as well as a couple fixes and new resourcepack features!

## New Block Particles
- Ice Shards: applies to all ice particles, including the new ice brick block set introduced in 26.4
- Kelp: applies to kelp
- Underwater grass blade: applies to seagrass and tall seagrass

## New Particles
- Added a puff of nectar particles when a bee collects nectar
- Added new trail particles to spectral arrows which look similar to sparks
- Added ambient particles to spectral arrows that have landed which look similar to ember particles

## Other additions & Changes
- Updated the mod icon for the new Deep Freeze drop
- The new snow brick block set now have snowflake particles when breaking them, placing them, etc
- Added a new entry to the vanilla particles registry: `eg_particle_interactions:custom`. This allows you to spawn any particle interactions particle using the vanilla particle command
  - There is an option to disable this in the config called "Preserve network compatibility with vanilla clients", enabling this option will remove the `eg_particle_interactions:custom` particle after a game restart which should help if people get connection issues trying to join your world.
- Improved the spawning of block rustling particles
  - They now spawn more frequently (every 2 - 5 ticks, instead of every 3 - 10)
  - They now have a higher upwards velocity overall
- Fully removed the particle render distance config options
- Soul sand and soul soil now have a change to spawn soul particles when interacted with
- Grass blade particles are now a bit floaty in water

## Fixes
- Fixed floating point precision issue when rendering particles far away from the world origin
- Fixed lava bubble pop particle emissiveness
- The particles that spawn from blocks that can fall and that use the dust particle override now fall much further down. These also no longer have a random velocity when they first spawn which could sometimes send them flying too far to one side
- Block rustling particles no longer spawn when a player is invisible
- Fixed block rustling particles sometimes falling through the floor

## Resourcepack changes
- Added new fields to particle appearances that allow you to specify mask textures for a particle: `mask_texture_config` and `mask_uv`
  - Masks let you change the shape of the base texture by copying the alpha channel from the mask to the base texture. This is used for the new ice and glass particles
  - Masks do not render with Iris or OptiFine shaderpacks enabled, this isn't feasible to fix unfortunately
- All `age_based_x` event actions have two new optional fields: `remap_min` and `remap_max`. These let you configure what value the action interpolates to and from, instead of being hardcoded to interpolate from the initial value to 0
- Added a new event action: `set_facing_camera_mode`
- Added a new optional field to the `spin_config` in particle appearances: `spin_while_on_ground`. When set to `true` the particle can spin while it is on the floor, the default is `false`
- The scale of particles that use the spark model has been adjusted to more closely match the scale of standard sprite particles
- Added particle tweakers, these let you disable some vanilla particles. They are loaded from the `assets/<namespace>/eg_particle_interactions/particle_tweakers/<id>.json` directory of a resourcepack
  - Currently the only particle tweaker is `minecraft:spectral_arrow_effect`
- Added a new debug screen
  - Can be opened with `F3` + `5` (after enabling the keybind in the config)
  - All debug options from the config have been moved into here
  - Added a new debug option "reload_custom_assets" which reloads all particle interactions things added by resourcepacks. Note that this does not reload textures or anything else outside the `assets/<namespace>/eg_particle_interactions/` folder
- The `layer` and `fallback_layer` field has been removed from all texture config types. This has been replaced by a new `render_config` field in particle appearances
  - This new field is an object with two optional fields
  - `alpha_handling` (defaults to `cutout`): can be `cutout` or `translucent`, controls whether the particle can render as translucent or not
  - `backface_culling` (defaults to `true`): controls whether the back face of the particle is rendered or not
- Full documentation here (v0.11 docs coming soon): https://particle-interactions.enchanted.games/rp/introduction.html
