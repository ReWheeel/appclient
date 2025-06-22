<p align="center">
  <img src="docs/logo.png" alt="ReWheel" width="300">
</p>

# ReWheel

![Android 7+](https://img.shields.io/badge/Android_7+-34A853?style=flat-square&logo=android&logoColor=white) ![Kotlin 2.1](https://img.shields.io/badge/Kotlin_2.1-7F52FF?style=flat-square&logo=kotlin&logoColor=white) ![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white) ![Material 3](https://img.shields.io/badge/Material_3-757575?style=flat-square&logo=materialdesign&logoColor=white)
![Ktor](https://img.shields.io/badge/Ktor-087CFA?style=flat-square&logo=ktor&logoColor=white) ![Coroutines](https://img.shields.io/badge/Coroutines-7F52FF?style=flat-square&logo=kotlin&logoColor=white) ![Voyager](https://img.shields.io/badge/Voyager-FF7A29?style=flat-square) ![Coil](https://img.shields.io/badge/Coil-2B7DE9?style=flat-square)
![OpenStreetMap](https://img.shields.io/badge/OpenStreetMap-7EBC6F?style=flat-square&logo=openstreetmap&logoColor=white) ![Google Location](https://img.shields.io/badge/Google_Location-4285F4?style=flat-square&logo=googlemaps&logoColor=white) ![Gradle](https://img.shields.io/badge/Gradle-02303A?style=flat-square&logo=gradle&logoColor=white) ![Mermaid](https://img.shields.io/badge/Mermaid-FF3670?style=flat-square&logo=mermaid&logoColor=white) ![License MIT](https://img.shields.io/badge/license-MIT-green?style=flat-square)

Android app that turns bike rides into points you can exchange for coupons from
local businesses. It works with the ReWheel API, in
[apiservice](https://github.com/ReWheeel/apiservice).

![ReWheel](docs/cover.jpg)

> **University project.** Built by a team of four during the first half of 2025.
> I finished it later on my own for my portfolio: ride recording in the
> background, code structure, dark theme and documentation. Who did what is in
> [CONTRIBUTORS.md](CONTRIBUTORS.md).

## Features

- Records rides with GPS on a map, also with the screen off
- Points for each ride, calculated by the server
- Coupon store with categories and redeemed coupons
- Group rides with route and participants
- Friends, requests and leaderboard
- Subscription plans that double the points
- Light and dark theme

| Login | Home | Store | Events |
|---|---|---|---|
| ![](docs/screenshots/login.jpg) | ![](docs/screenshots/home.jpg) | ![](docs/screenshots/store.jpg) | ![](docs/screenshots/events.jpg) |

| Ride | Route | Coupon | Event |
|---|---|---|---|
| ![](docs/screenshots/ride.jpg) | ![](docs/screenshots/route.jpg) | ![](docs/screenshots/coupon.jpg) | ![](docs/screenshots/event.jpg) |

| Friends | Leaderboard | Plans | Dark theme |
|---|---|---|---|
| ![](docs/screenshots/friends.jpg) | ![](docs/screenshots/leaderboard.jpg) | ![](docs/screenshots/plans.jpg) | ![](docs/screenshots/dark.jpg) |

## Architecture

```mermaid
flowchart LR
    subgraph app["Android app"]
        screens["Screens<br/>Compose"] --> models["Screen models<br/>loading, error, success"]
        models --> repositories["Repositories"] --> client["ApiClient<br/>Ktor"]
        session[("Session<br/>token, theme")] --> client
        service["TrackingService<br/>foreground service"] --> tracker["RideTracker<br/>GPS points, time"]
        tracker --> models
    end
    gps["Location Services"] --> service
    api["ReWheel API"]
    osm["OpenStreetMap"]

    client -- "JSON + token" --> api
    osm -- "map tiles" --> screens
```

### Recording a ride

```mermaid
stateDiagram-v2
    state "No permission" as NoPermission
    state "Getting location" as Locating
    [*] --> NoPermission
    NoPermission --> Locating : location allowed
    Locating --> Ready : position found
    Ready --> Recording : start
    Recording --> Recording : new GPS point, also with the screen off
    Recording --> Ready : too short
    Recording --> Saving : finish
    Saving --> Saved : the API returns the points
    Saving --> Failed : no connection
    Failed --> Saving : retry
    Failed --> Ready : discard
    Saved --> [*]
```

## Requirements

- Android Studio with the Android SDK 35
- An emulator or a phone with Android 7 or later, with Google Play Services
- Docker, to run the API

## Run it

1. Start the API following the README of the `apiservice` repository.
2. In Android Studio choose **File > Open** and select this folder. The first
   Gradle sync downloads the dependencies.
3. Pick an emulator in the device list, choose the `composeApp` configuration and
   press **Run**.
4. Log in with `demo@rewheel.app` / `Demo1234`, or create an account.

The emulator reaches the API of your computer at `10.0.2.2:8080`, which is the
default address.

### Record a ride on the emulator

Allow the location permission when the app asks for it. Then open the emulator's
**Extended controls (...) > Location > Routes**, choose two places and press
**Play route** while the ride is recording. Rides under 100 meters earn no points.

### Use a real phone

The phone and the computer must be on the same network.

1. In `docker-compose.yml` of the API, change `127.0.0.1:8080:8080` to `8080:8080`
   and run `docker compose up -d` again.
2. Install the app with the address of your computer:

   ```sh
   ./gradlew installDebug -PapiUrl=http://192.168.1.10:8080/api/v1/
   ```

### Build the APK

```sh
./gradlew assembleDebug
```

The file is saved in `composeApp/build/outputs/apk/debug/`.

## Structure

```
data/        HTTP client, session and one repository per resource
state/       loading, error and success states shared by the screens
tracking/    foreground service that records the ride
screens/     one screen with its screen model per file
components/  reusable pieces of the interface
```

## Scope

What the project covers:

- The full flow, from recording a ride to redeeming a coupon with the points.
- Android only. It started as Kotlin Multiplatform and the other targets were
  removed because they were never finished.
- Interface in Spanish, with light and dark theme.

What it leaves out:

- Businesses, coupons, events and plans are sample data served by the API, no payment
  is taken.
- Changing the profile photo needs a Supabase project configured in the API.
- Login with Google, Facebook and X is not available.
- A ride is lost if Android closes the app before it is saved.
- The debug setup uses HTTP. A public release needs an HTTPS API.

## Future work

- Save rides on the phone and send them when there is a connection.
- Notifications for friend requests and upcoming events.
- Statistics by week and month.
- A QR code for each redeemed coupon.
- Social login and password recovery.
- English translation.
- Bring back iOS with Kotlin Multiplatform.
- Publish it on Google Play.

## License

[MIT](LICENSE)
