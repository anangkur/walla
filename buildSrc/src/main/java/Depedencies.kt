import org.gradle.api.JavaVersion

object Config {
    const val minSdk = 24
    const val compileSdk = 37
    const val targetSdk = 37
    val javaVersion = JavaVersion.VERSION_17
    const val versionCode = 100
    const val versionName = "1.0.0"
}

object Versions {
    const val kotlinVersion = "2.4.21"
    const val kspVersion = "2.3.14"
    const val gradleAndroid = "9.5.2"

    const val androidxFragmentVersion = "1.9.1"

    const val appCompatVersion = "1.8.0"
    const val materialVersion = "1.14.0"
    const val constraintLayoutVersion = "2.2.2"
    const val recyclerViewVersion = "1.4.0"
    const val swipeRefreshVersion = "1.2.0"
    const val cardViewVersion = "1.0.0"

    const val roomVersion = "2.8.5"
    const val lifecycleVersion = "2.11.1"

    const val glideVersion = "5.0.10"

    const val retrofitVersion = "3.0.0"
    const val okhttp3Version = "5.5.1"

    const val materialLoadingButtonVersion = "0.0.1"

    const val junitVersion = "4.13.2"
}

object Deps {

    // androidx
    const val androidxConstraintLayout = "androidx.constraintlayout:constraintlayout:${Versions.constraintLayoutVersion}"
    const val androidxRecyclerView = "androidx.recyclerview:recyclerview:${Versions.recyclerViewVersion}"
    const val androidxAppCompat = "androidx.appcompat:appcompat:${Versions.appCompatVersion}"
    const val androidxSwipeRefresh = "androidx.swiperefreshlayout:swiperefreshlayout:${Versions.swipeRefreshVersion}"
    const val androidxCardView = "androidx.cardview:cardview:${Versions.cardViewVersion}"
    const val androidxFragment = "androidx.fragment:fragment:${Versions.androidxFragmentVersion}"

    // lifecycle
    const val androidxLifecycleRuntime = "androidx.lifecycle:lifecycle-runtime-ktx:${Versions.lifecycleVersion}"
    const val androidxViewModel = "androidx.lifecycle:lifecycle-viewmodel-ktx:${Versions.lifecycleVersion}"
    const val androidxLivedata = "androidx.lifecycle:lifecycle-livedata-ktx:${Versions.lifecycleVersion}"

    // room
    const val androidxRoom = "androidx.room:room-ktx:${Versions.roomVersion}"
    const val androidxRoomCompiler = "androidx.room:room-compiler:${Versions.roomVersion}"

    // google material
    const val googleMaterial = "com.google.android.material:material:${Versions.materialVersion}"

    // glide
    const val glide = "com.github.bumptech.glide:glide:${Versions.glideVersion}"

    // retrofit
    const val retrofitConverterGson = "com.squareup.retrofit2:converter-gson:${Versions.retrofitVersion}"
    const val retrofit = "com.squareup.retrofit2:retrofit:${Versions.retrofitVersion}"
    const val okhttp = "com.squareup.okhttp3:okhttp:${Versions.okhttp3Version}"
    const val okhttpLoggingInterceptor = "com.squareup.okhttp3:logging-interceptor:${Versions.okhttp3Version}"

    // others
    const val materialLoadingButton = "com.github.anangkur:Material-Loading-Button:${Versions.materialLoadingButtonVersion}"

    // testing
    const val junit = "junit:junit:${Versions.junitVersion}"

    // tools
    const val toolsGradleAndroid = "com.android.tools.build:gradle:${Versions.gradleAndroid}"
    const val toolsKotlin = "org.jetbrains.kotlin:kotlin-gradle-plugin:${Versions.kotlinVersion}"
    const val toolsKsp = "com.google.devtools.ksp:symbol-processing-gradle-plugin:${Versions.kspVersion}"
}
