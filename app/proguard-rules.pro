
-dontusemixedcaseclassnames
-verbose

-keepattributes SourceFile,LineNumberTable,Signature,InnerClasses,EnclosingMethod,*Annotation*
-renamesourcefileattribute SourceFile

-keep public class * extends android.app.Activity
-keep public class * extends android.app.Service
-keep public class * extends android.content.BroadcastReceiver
-keep public class * extends android.content.ContentProvider

-keep class androidx.room.** { *; }
-keepclasseswithmembernames class androidx.room.** { *; }
-dontwarn androidx.room.paging.**

-keep class app.huda.data.local.entity.** { *; }
-keep class app.huda.data.local.** { *; }
-keep class app.huda.domain.model.** { *; }
-keep class app.huda.data.remote.** { *; }
-keep class app.huda.service.** { *; }
-keepclassmembers class app.huda.service.** { *; }

-keep class com.google.gson.** { *; }
-keepclassmembers class com.google.gson.** { *; }
-keep class * extends com.google.gson.reflect.TypeToken
-keepclassmembers class * extends com.google.gson.reflect.TypeToken { *; }
-keepclassmembers class * {
    @com.google.gson.annotations.SerializedName <fields>;
    @com.google.gson.annotations.Expose <fields>;
}
-dontwarn retrofit2.**
-keep class retrofit2.** { *; }
-keepclassmembers class retrofit2.** { *; }

-keep class app.huda.util.** { *; }
-keepclassmembers class app.huda.util.** { *; }

-keep class androidx.media3.** { *; }
-keepclasseswithmembernames class androidx.media3.** { *; }
-dontwarn androidx.media3.**

-keep class * extends dagger.hilt.internal.GeneratedComponentManager { *; }
-keep class * extends androidx.lifecycle.ViewModel { *; }
-keep class androidx.hilt.work.** { *; }
-dontwarn dagger.hilt.**

-keep class * extends androidx.work.Worker { *; }
-keep class * extends androidx.work.ListenableWorker { *; }

-keep class app.huda.ui.navigation.** { *; }
-keepclassmembers class app.huda.ui.navigation.** { *; }
-keep @kotlinx.serialization.Serializable class * { *; }
-keepclassmembers class * {
    @kotlinx.serialization.Serializable <fields>;
}
-keepclassmembers class * {
    @kotlinx.serialization.SerialName <fields>;
}
-keepclasseswithmembers class * {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep class * implements kotlinx.serialization.KSerializer { *; }
-keepclassmembers class **$$serializer {
    *;
}
-keepclassmembers class * {
    *** Companion;
}
-dontnote kotlinx.serialization.SerializationKt

-dontwarn kotlinx.coroutines.**

-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

