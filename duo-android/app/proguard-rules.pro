# Room: database class, generated impl, entities, DAOs, and models are
# reached reflectively and by generated code.
-keep class com.openlingo.app.data.local.OpenLingoDatabase { *; }
-keep class com.openlingo.app.data.local.OpenLingoDatabase_Impl { *; }
-keep class com.openlingo.app.data.local.entities.** { *; }
-keep class com.openlingo.app.data.local.dao.** { *; }
-keep class com.openlingo.app.data.local.models.** { *; }

# Kotlinx Serialization backup models (reflective serializer lookup).
-keepattributes Signature, InnerClasses, EnclosingMethod
-keepclassmembers class * {
    kotlinx.serialization.KSerializer serializer(...);
}
-keepclassmembers @kotlinx.serialization.Serializable class ** {
    *** Companion;
    *** serializer(...);
}

# Media3/ExoPlayer ships its own consumer rules for its entry points.
