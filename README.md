# ReWheel

Android app that turns bike rides into points you can exchange for coupons from
local businesses. It works with the ReWheel API, in the `apiservice` repository.

![ReWheel](docs/cover.jpg)

It started as a university team project and was later finished as a personal
portfolio project. See [CONTRIBUTORS.md](CONTRIBUTORS.md).

## Features

- Records rides with GPS on a map, also with the screen off
- Points for each ride, calculated by the server
- Coupon store with categories and redeemed coupons
- Group rides with route and participants
- Friends, requests and leaderboard
- Subscription plans that double the points
- Light and dark theme

| Ride | Route | Coupon | Event |
|---|---|---|---|
| ![](docs/screenshots/ride.jpg) | ![](docs/screenshots/route.jpg) | ![](docs/screenshots/coupon.jpg) | ![](docs/screenshots/event.jpg) |

| Friends | Leaderboard | Plans | Dark theme |
|---|---|---|---|
| ![](docs/screenshots/friends.jpg) | ![](docs/screenshots/leaderboard.jpg) | ![](docs/screenshots/plans.jpg) | ![](docs/screenshots/dark.jpg) |

## Stack

Kotlin, Jetpack Compose (Material 3), Voyager, Ktor, Coil, osmdroid with
OpenStreetMap, and Google Play Services Location.

## Run it

1. Start the API with Docker, following its README.
2. Open this project in Android Studio and run `composeApp` on an emulator.
3. Log in with `demo@rewheel.app` / `Demo1234`.

The app looks for the API on the computer that runs the emulator. For a real
phone, use the address of your computer:

```sh
./gradlew installDebug -PapiUrl=http://192.168.1.10:8080/api/v1/
```

Docker Compose publishes the API only on `127.0.0.1`, so change that port in
`docker-compose.yml` to reach it from the phone.

## Structure

```
data/        HTTP client, session and one repository per resource
state/       loading, error and success states shared by the screens
tracking/    foreground service that records the ride
screens/     one screen with its screen model per file
components/  reusable pieces of the interface
```

## Known limits

- Businesses, coupons and subscriptions are sample data, no payment is taken.
- Login with Google, Facebook and X is not available yet.
- A ride is lost if Android closes the app before it is saved.
- The debug setup uses HTTP. A public release needs an HTTPS API.
