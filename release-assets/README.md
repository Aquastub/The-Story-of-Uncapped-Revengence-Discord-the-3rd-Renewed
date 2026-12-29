# Release game data

Place the four required runtime data files in this directory before creating a release tag:

- `srb2.pk3`
- `characters.pk3`
- `zones.pk3`
- `tsourdt3rd.pk3`

The release workflow copies these files into every platform package and refuses to publish a release if any are missing.

Optional files such as `patch.pk3`, `music.pk3`, `tsourdt3rd_music.pk3`, and `jukebox.pk3` are included automatically when present.

Only add files that you are authorized to redistribute. The repository currently does not contain the required PK3 files.
