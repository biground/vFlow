# Build And Install Workflow

1. Read `rules/android-build.md` and `rules/git-workflow.md`.
2. Confirm the source branch:
   - "主分支" means local `ai/master` by default.
   - Final packages should come from the merged upstream sync/integration branch.
   - Feature-branch artifacts are allowed only when the user explicitly requests that branch.
3. Run Gradle commands with:

```bash
JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=$HOME/Library/Android/sdk ./gradlew <task>
```

4. If a build fails, treat it as a bug/debugging task: capture the first relevant failure, inspect cause, and do not guess from the final summary alone.
5. If installing, verify the APK path and target device/install method before claiming success.
6. Finish with `workflows/task-closure.md` unless this was a quick read-only build status check.
