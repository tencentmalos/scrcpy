# scrcpy, branch `codex/fang`

This branch is an official release of [scrcpy](https://github.com/Genymobile/scrcpy) plus as little as possible.

## What differs from the release

| File | Change |
|---|---|
| `server/.../control/ControlInterceptor.java` | New. Lets a class that is compiled in from outside handle control messages |
| `server/.../control/Controller.java` | About 10 lines that ask it. Without such a class nothing changes |
| `server/.../video/CaptureProvider.java` | New. Lets a class from outside provide the video of a session |
| `server/.../Server.java` | About 5 lines that ask it. Without such a class nothing changes |
| `AGENTS.md`, `CLAUDE.md` | New |

`git diff --stat <release tag>` must not show more than that. Code for one kind of device belongs outside of this repository.

## Rules

- This repository is **public**. No internal source code, addresses, tickets, serial numbers or local paths. Look at the whole diff before a push.
- `upstream` is the official repository and is only read. Merge its release tags, never its development branch, and never rewrite what is pushed.
- Prefer an existing option of the client. Prefer a new file over a change to an official one.

## Checks

```sh
meson setup build-dev --buildtype=debug -Dcompile_server=false && ninja -C build-dev && meson test -C build-dev
./gradlew -p server assembleRelease testDebugUnitTest checkstyle
```
