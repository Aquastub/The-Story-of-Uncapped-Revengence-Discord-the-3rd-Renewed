# Release game assets

The release workflow downloads the game assets automatically from:

https://git.do.srb2.org/StarManiaKG/tsourdt3rd-assets

No manual upload to this folder is required.

For each tag beginning with `TSOURDT3RDV`, the workflow clones the GitLab project's `main` branch, copies its PK3 and WAD files into each platform package, and excludes the vanilla SRB2 2.2.15 data files (`srb2.pk3`, `characters.pk3`, `zones.pk3`, `patch.pk3`, `music.pk3`, and `models.dat`).

Players must obtain the matching vanilla SRB2 2.2.15 files separately.
