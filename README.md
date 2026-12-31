# Capitole Challenge


An Android app with three screens to browse the products of [FakeStore API](https://fakestoreapi.com), save favorites
that persist on the device, and see a user profile with the number of favorite items.

## Screenshot

![Architecture](docs/images/products_screen.png) ![Architecture](docs/images/favorite_screen.png) ![Architecture](docs/images/profile_screen.png)

## Features

| Screen    | What it does                                                              | States                                    |
|-----------|---------------------------------------------------------------------------|-------------------------------------------|
| Products  | Lists the products from `/products`. The heart adds or removes a favorite | Loading, error with retry, empty, content |
| Favorites | Lists the saved products, also without connection                         | Loading, error, empty, content            |
| Profile   | Shows the number of favorites and the contact details from `/users/8`     | Loading, error with retry, content        |

A bottom bar gives access to the three screens. A message confirms each time a favorite is added or removed.

## How to build and run

**Requirements**

| Tools   | Version                                                                                                                          |
|---------|----------------------------------------------------------------------------------------------------------------------------------|
| Android | A recent Android Studio version that supports **AGP** 9.5 (the project uses 9.5.3)                                               |
| JDK     | **JDK 17 or newer** to run Gradle. The project is set up with Android Studio's bundled JBR 25; code compiles to Java 11 bytecode |
| Device  | Emulator or physical device running **Android 8.0 (API 26)** or newer                                                            |

**From Android Studio**

1. Clone the repo and open the project folder in Android Studio (**File → Open**).
2. If prompted, set the Gradle JDK to the bundled JBR (**Settings → Build, Execution, Deployment → Build Tools → Gradle
   → Gradle JDK**).
3. Let Gradle sync finish. Install SDK Platform 37 from the SDK Manager if Android Studio asks for it.
4. Select the `app` run configuration and an emulator or device, then press **Run**.

**From the command line**

Make sure `ANDROID_HOME` points to your Android SDK (or that `local.properties` contains `sdk.dir`), then:

```sh
./gradlew assembleDebug              # build the debug APK
./gradlew installDebug               # install it on the connected device/emulator
```

`installDebug` does not open the app: launch **Capitole** from the device.

## Architecture

The app follows **MVVM** with layers that only depend on the layer below:

Presentation → ViewModel → Domain (use cases) → Repository → Data sources (`LocalDatasource` and `RemoteDataSource`)

A ViewModel calls a repository directly when there is no business rule to apply, as the profile does.

![Architecture](docs/images/high_level_architecture.png)

- **Presentation**: Compose screens that render state and forward user events. Each screen has a stateless `Content`
  composable that receives its state and callbacks, so it can be previewed without a ViewModel.
- **ViewModel**: owns the screen state and exposes it as a `StateFlow` of a sealed UI state. One-time messages go through
  a `SharedFlow`.
- **Domain**: business rules. `GetProductsWithFavorites` marks which products are favorites, and `ToggleFavorite` adds or
  removes one.
- **Repository**: the access point to the data of a feature. Calls the data source and maps DTOs and entities to app
  models.
- **Data sources**: raw access to the API (Retrofit), which returns DTOs, and to the database (Room), which returns
  entities.

### Project structure

```
com.embot.capitole
├── core            # shared code: data sources, models, navigation, common components
├── di              # Hilt modules
├── features
│   ├── main        # activity
│   ├── home        # bottom bar and selected tab
│   ├── products    # data, domain, presentation
│   ├── favorites   # data, domain, presentation
│   └── profile     # data, presentation
└── ui/theme        # colors, typography, dimensions
```

## Tests

```sh
./gradlew testDebugUnitTest          # unit tests
./gradlew connectedDebugAndroidTest  # instrumented tests, need a running emulator or device
```

- **Unit tests**: both use cases and `ProductsViewModel` (success, error, retry and favorite messages). They use fake
  repositories instead of mocks, so they check results and not which calls were made.
- **Instrumented tests**: `ProductDao` against an in-memory Room database, and `ProductsRepositoryImpl` against
  MockWebServer, with Hilt replacing the production modules.

## Key decisions and trade-offs

**Favorites store the whole product, not only its id.** Why: the favorites screen works without connection and without
calling the API again. The trade-off is that a saved product keeps the price and title it had when it was saved.

**Room is the source of truth for favorites.** The three screens observe the database, so a change in one of them updates
the others without passing state between screens.

**The products state is built from flows.** The product list is combined with the favorite ids, so toggling a favorite
updates the list without another request. Retry goes through `flatMapLatest`, which cancels the previous request if the
user taps several times. Retry also keeps the loading state visible for at least 500 ms, so the user can see that the app
is trying again.

**Errors are not split by type.** The ViewModel maps any exception to one error state. Why: the app shows a single error
message, so mapping each type would add complexity with no visual benefit. The trade-off is that users can't tell a
connection problem from a server error.

**The profile shows the favorites count even if the request fails.** The count comes from Room and the user details from
the API, so they are two separate states.

**Prices are shown in euros.** The API does not return a currency, so this is an assumption.

## What I would improve

- **Modularization**: the code is packaged by feature inside a single `:app` module. The next step would be to move `core`
  and each feature into their own Gradle modules.
- **More tests**: `FavoriteViewModel` and `ProfileViewModel` unit tests, and Compose UI tests for the main flow.
- **Product cache**: products are only kept in memory, so the list needs a connection each time the app starts. I would
  store them in Room too.
- **Paginated product loading**: the app fetches all the products at once. This would not scale to a large catalog, so I
  would load them in pages as the user scrolls.
