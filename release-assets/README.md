# Release game data

Put the TSoURDt3rd game data files that you are authorized to redistribute in this directory before creating a release tag beginning with `TSOURDT3RDV`.

Required files:

- `characters.pk3`
- `zones.pk3`
- `tsourdt3rd.pk3`

Optional files are included automatically when present, for example:

- `patch.pk3`
- `music.pk3`
- `tsourdt3rd_music.pk3`
- `jukebox.pk3`
- `models.dat` and the `models/` directory

**Do not add `srb2.pk3`.** It is the vanilla SRB2 2.2.15 game data and is deliberately excluded from release archives. Players must obtain the matching vanilla 2.2.15 data separately.

The release workflow builds Windows (32-bit and 64-bit), Linux x86_64, and macOS packages, includes these project-specific files, and publishes a GitHub Release when a matching tag is pushed.

Only add files that you are authorized to redistribute.
