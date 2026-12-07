#  Edu Café · Reglas R8 / ProGuard (Fase 5.1)

-keepattributes Signature, InnerClasses, EnclosingMethod
-keepattributes RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations, AnnotationDefault
-keepattributes *Annotation*, Exceptions

-keepattributes SourceFile, LineNumberTable
-renamesourcefileattribute SourceFile


-keep @kotlinx.serialization.Serializable class com.example.educafe.Modelo.** { *; }
-keepclassmembers class com.example.educafe.Modelo.** {
    *** Companion;
    kotlinx.serialization.KSerializer serializer(...);
}
-keepclassmembers class com.example.educafe.Modelo.**$$serializer { *; }


-keep interface com.example.educafe.interfaceApi.ApiService { *; }
-keep,allowobfuscation,allowshrinking interface retrofit2.Call
-keep,allowobfuscation,allowshrinking class retrofit2.Response
-keep,allowobfuscation,allowshrinking class kotlin.coroutines.Continuation


-dontwarn okhttp3.internal.platform.**
-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**


-keep public class * implements com.bumptech.glide.module.GlideModule
-keep class * extends com.bumptech.glide.module.AppGlideModule { <init>(...); }
-dontwarn com.bumptech.glide.**