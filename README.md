# Capitole Challenge


A three app screens to browse products from [FakeStore API](https://fakestoreapi.com/products), load a list products, save and remove as favorites that persists and
show user profile screen to show user favorites items counts.

## How to build and run

**Requirements**

| Tools   | Version                                                                                                                          |
|---------|----------------------------------------------------------------------------------------------------------------------------------|
| Android | A recent Android STudio version that support **AGP** 9.5 (the project use 9.5.3)                                                 |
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

**Tests**

```sh
./gradlew testDebugUnitTest          # unit tests (JUnit, MockK, Turbine, MockWebServer)
./gradlew connectedDebugAndroidTest  # UI tests, need a running emulator or device
```
```
NOTE: if the app does not launch, check it get install and open it.
```

## Architecture

The app follows **MVVM** with layers that only depend on the layer below:

Presentation → ViewModel → Domain (use cases) → Repository → Service (LocalDatasource and RemoteDataSource)

![Architecture](docs/images/high_level_architecture.png)


-   **Presentation**: renders state and forwards user events. No data access, so it is tested
    by passing props.
-   **ViewModel**: owns screen state (search, currentFilter, favorites filter) and combines queries
    into one UI state object per screen.
-   **Domain**: Business rule.
-   **Repository**: the single source of truth for a feature. Picks the data source, maps DTOs into app models.
-   **Data**: raw access to the API (Retrofit) or the local database (Room). Returns DTOs.


## Key decisions and trade-offs

**No HTTP error mapping**: The viewModel maps any exception error to UI error. Why: the app display one type of error message. 
so mapping between error types would add complexity with no visual benefit. The trade-off is that users can't tell a connection problem from a server error. 

**The products screen state is built from flows**: GetProductsWithFavorites are combined, then retry flatMapLatest. Why: older requests are cancelled when perform multiplay times, so there’s no avoid repeated API calls.

## What I would improve

- **Paginated product loading**: The app currently fetches and renders all products at once. This wouldn't scale to a large catalog of products, so I would load products in pages and fetch the next one as the user scrolls.