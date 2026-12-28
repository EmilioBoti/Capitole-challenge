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
