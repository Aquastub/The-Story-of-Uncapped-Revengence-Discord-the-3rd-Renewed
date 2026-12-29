# TSoURDt3rd release game data

Place the project's own game data in this directory before creating a release tag beginning with `TSOURDT3RDV`.

Required project file:

- `tsourdt3rd.pk3`

Optional project-specific files are included automatically when present, for example:

- `tsourdt3rd_music.pk3`
- `jukebox.pk3`
- other custom PK3/WAD files and custom model/resource folders

**Do not put vanilla SRB2 2.2.15 files here.** The release workflow deliberately excludes the vanilla files `srb2.pk3`, `characters.pk3`, `zones.pk3`, `patch.pk3`, `music.pk3`, and `models.dat`. Players must obtain the matching vanilla 2.2.15 game data separately.

The workflow builds Windows (32-bit and 64-bit), Linux x86_64, and macOS packages, includes the project-specific files from this directory, and publishes a GitHub Release when a matching tag is pushed.

Only add files that you are authorized to redistribute.
