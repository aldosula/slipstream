## What and why

<!-- What this changes and the problem it solves. Link the issue: Fixes #... -->

## How it was checked

- [ ] `dotnet test windows/Slipstream.sln -c Release` passes
- [ ] `./gradlew testDebugUnitTest lintDebug` passes in `android/`
- [ ] `python3 tools/gen_test_vectors.py` leaves `docs/test-vectors.json` unchanged, or the protocol change is made in the script first and both sides pass again
- [ ] For a release: a new dated record in `docs/TESTING.md`, including what was not tested

## Not covered

<!-- What was not tested, and anything the reviewer should look at first. -->
