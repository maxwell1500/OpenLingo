# Room: entities, DAOs and the generated database implementation are
# reached reflectively and by generated code.
-keep class com.openlingo.app.data.local.** { *; }

# Kotlinx Serialization backup models (reflective serializer lookup).
-keepattributes Signature, InnerClasses, EnclosingMethod
-keepclassmembers class * {
    kotlinx.serialization.KSerializer serializer(...);
}
-keepclassmembers class com.openlingo.app.data.local.models.** {
    *** Companion;
    *** serializer(...);
}

# Media3/ExoPlayer ships its own consumer rules for its entry points.
