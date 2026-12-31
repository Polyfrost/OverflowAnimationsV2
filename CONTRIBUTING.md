# Contributing

## What belongs in the mod

OverflowAnimations makes a part of the game match how vanilla Minecraft did it in another version, older or newer. A feature is in only if all four answers are yes. Any "no" or "not sure" means it is out.

1. Can you name a full vanilla release (1.0 or later) that did this? Indev, snapshots, clients and OptiFine do not count.
2. Did another vanilla release do it differently?
3. Does it copy that release exactly, with no sliders, offsets, colors or speeds to tune?
4. Does its label or dropdown name that version?

Bug fixes follow the same test: they are in if they restore another version's behavior, and out if they only fix vanilla.

Presets, on/off, config migration, mod compatibility and `Auto` item positions are always allowed, because they are not features.

## Commit messages

Commits follow [Conventional Commits 1.0.0](https://www.conventionalcommits.org/en/v1.0.0/):

```
<type>(<scope>): <description>
```

- `type` is one of `feat`, `fix`, `refactor`, `perf`, `docs`, `test`, `style`, `build`, `ci`, `chore` or `revert`.
- `scope` is optional. Use the module or area the change touches, or `deps` for dependency bumps.
- Write the description in the imperative, starting lowercase, with no full stop at the end.
- Mark a breaking change with `!` before the colon.
- Keep the subject under about 72 characters. Only add a body to reference an issue, such as `Fixes #12`.
- Put one change in each commit. Unrelated fixes go in separate commits.

Examples:

```
fix: keep the menu open after resizing the window
chore(deps): bump Gradle to 9.2
feat!: rename the config file
```
