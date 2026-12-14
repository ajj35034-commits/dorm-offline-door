# Dorm entry (Android, Kotlin)

Works with no signal at the residence entrance and syncs decision results to your server whenever a connection appears.

```
1. aar files -> app/libs/
2. face.license=... in local.properties
3. open in Android Studio, run on an arm64 phone
```

Identify a photo with airplane mode on, then turn it off and watch the queue drain.

Built on the on-device FaceOnLive SDK ([Android SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness SDK](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)). Nothing is uploaded for the check itself.
This app only does the face. For a full ID verification flow, take a look at https://github.com/faceonlive/idv-agent.

MIT.
