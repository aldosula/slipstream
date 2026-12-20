# Contributing to Slipstream

## Requirements

- .NET SDK 8 (the Windows hub)
- JDK 17 and the Android SDK with compileSdk 35 (the Android app)
- Python 3 (the protocol test vectors)

## Run it

```sh
cd windows
dotnet build Slipstream.sln -c Release
dotnet test Slipstream.sln -c Release --no-build

cd ../android
./gradlew testDebugUnitTest lintDebug assembleDebug
```

## Branches and pull requests

- `main` is always in a working state.
- Work happens on a branch named for what it does: `fix/...`, `feat/...`, `docs/...`, `chore/...`. Branches opened by the daily maintenance run start with `agent/`.
- Every change reaches `main` through a pull request, with its checks passing. Pull requests are squash merged.

## Before opening a pull request

- `dotnet test windows/Slipstream.sln -c Release` passes
- `./gradlew testDebugUnitTest lintDebug` passes in `android/`
- `python3 tools/gen_test_vectors.py` leaves `docs/test-vectors.json` unchanged, or the protocol change is made in the script first and both sides pass again
- For a release: a new dated record in `docs/TESTING.md`, including what was not tested

## Commits

- A subject line in the imperative, under 72 characters: "Keep the gear when a packet is lost", not "Fixed gear bug".
- A short body when the reason is not obvious: what changed and why.
- Commits carry the author's name only. No co-author or tool attribution lines.

## Writing

Issues, pull requests, commit messages and documents are written plainly: short sentences, specific facts, real numbers and dates, no filler, no emoji, no em or en dashes. Say what was checked and what was not.
