# lobby-selfcheckin — kiosk mode for guests

A full-screen kiosk for the lobby tablet that resets itself after every guest and has an operator fallback.

- [Setup](#setup)
- [Questions](#questions)
- [Files](#files)

## Setup

- **SDK:** `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- **Licence:** You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
- **Build:** Sync Gradle in Android Studio (JDK 17).
- **Device:** Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
- **Try it:** Tap the screen to start a check. Long-press anywhere to open the operator PIN prompt.

## Questions

### Is the guest photo kept after checkout?

That is a policy choice, not a code one. The gallery has delete and deleteAll, so purge at checkout if your rules say so.

### Can it run unattended?

Yes, but plan for a remote way to restart it. A kiosk that wedges at 2am is worse than none.

### Does it need internet?

Not for the face check. Recognition and liveness run on the phone through the FaceOnLive SDK. Nothing in this project makes a network call.

### Is this production ready?

Sample-quality code written against the SDK's Kotlin reference. Pin the aar build you use.

## Files

- `App.kt`
- `FaceSdk.kt`
- `KioskController.kt`
- `MainActivity.kt`
- `Policy.kt`
- `Ui.kt`

Need the document step as well? See [idv-agent](https://github.com/faceonlive/idv-agent), an identity-verification agent from FaceOnLive that runs document, liveness and face match as one flow.
