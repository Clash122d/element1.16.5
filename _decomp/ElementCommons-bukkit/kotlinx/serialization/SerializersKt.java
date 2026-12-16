// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization;

import kotlin.PublishedApi;
import kotlin.reflect.KClassifier;
import kotlin.jvm.functions.Function0;
import java.util.List;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 4, xi = 48, d1 = { "kotlinx/serialization/SerializersKt__SerializersJvmKt", "kotlinx/serialization/SerializersKt__SerializersKt" })
public final class SerializersKt
{
    @NotNull
    public static final KSerializer<Object> serializer(@NotNull final Type type) {
        return SerializersKt__SerializersJvmKt.serializer(type);
    }
    
    @Nullable
    public static final KSerializer<Object> serializerOrNull(@NotNull final Type type) {
        return SerializersKt__SerializersJvmKt.serializerOrNull(type);
    }
    
    @NotNull
    public static final KSerializer<Object> serializer(@NotNull final SerializersModule $this$serializer, @NotNull final Type type) {
        return SerializersKt__SerializersJvmKt.serializer($this$serializer, type);
    }
    
    @Nullable
    public static final KSerializer<Object> serializerOrNull(@NotNull final SerializersModule $this$serializerOrNull, @NotNull final Type type) {
        return SerializersKt__SerializersJvmKt.serializerOrNull($this$serializerOrNull, type);
    }
    
    @NotNull
    public static final KSerializer<Object> serializer(@NotNull final KType type) {
        return SerializersKt__SerializersKt.serializer(type);
    }
    
    @ExperimentalSerializationApi
    @NotNull
    public static final KSerializer<Object> serializer(@NotNull final KClass<?> kClass, @NotNull final List<? extends KSerializer<?>> typeArgumentsSerializers, final boolean isNullable) {
        return SerializersKt__SerializersKt.serializer(kClass, typeArgumentsSerializers, isNullable);
    }
    
    @Nullable
    public static final KSerializer<Object> serializerOrNull(@NotNull final KType type) {
        return SerializersKt__SerializersKt.serializerOrNull(type);
    }
    
    @NotNull
    public static final KSerializer<Object> serializer(@NotNull final SerializersModule $this$serializer, @NotNull final KType type) {
        return SerializersKt__SerializersKt.serializer($this$serializer, type);
    }
    
    @ExperimentalSerializationApi
    @NotNull
    public static final KSerializer<Object> serializer(@NotNull final SerializersModule $this$serializer, @NotNull final KClass<?> kClass, @NotNull final List<? extends KSerializer<?>> typeArgumentsSerializers, final boolean isNullable) {
        return SerializersKt__SerializersKt.serializer($this$serializer, kClass, typeArgumentsSerializers, isNullable);
    }
    
    @Nullable
    public static final KSerializer<Object> serializerOrNull(@NotNull final SerializersModule $this$serializerOrNull, @NotNull final KType type) {
        return SerializersKt__SerializersKt.serializerOrNull($this$serializerOrNull, type);
    }
    
    @Nullable
    public static final List<KSerializer<Object>> serializersForParameters(@NotNull final SerializersModule $this$serializersForParameters, @NotNull final List<? extends KType> typeArguments, final boolean failOnMissingTypeArgSerializer) {
        return SerializersKt__SerializersKt.serializersForParameters($this$serializersForParameters, typeArguments, failOnMissingTypeArgSerializer);
    }
    
    @InternalSerializationApi
    @NotNull
    public static final <T> KSerializer<T> serializer(@NotNull final KClass<T> $this$serializer) {
        return SerializersKt__SerializersKt.serializer($this$serializer);
    }
    
    @InternalSerializationApi
    @Nullable
    public static final <T> KSerializer<T> serializerOrNull(@NotNull final KClass<T> $this$serializerOrNull) {
        return SerializersKt__SerializersKt.serializerOrNull($this$serializerOrNull);
    }
    
    @Nullable
    public static final KSerializer<?> parametrizedSerializerOrNull(@NotNull final KClass<Object> $this$parametrizedSerializerOrNull, @NotNull final List<? extends KSerializer<Object>> serializers, @NotNull final Function0<? extends KClassifier> elementClassifierIfArray) {
        return SerializersKt__SerializersKt.parametrizedSerializerOrNull($this$parametrizedSerializerOrNull, serializers, elementClassifierIfArray);
    }
    
    @PublishedApi
    @NotNull
    public static final KSerializer<?> noCompiledSerializer(@NotNull final String forClass) {
        return SerializersKt__SerializersKt.noCompiledSerializer(forClass);
    }
    
    @PublishedApi
    @NotNull
    public static final KSerializer<?> noCompiledSerializer(@NotNull final SerializersModule module, @NotNull final KClass<?> kClass) {
        return SerializersKt__SerializersKt.noCompiledSerializer(module, kClass);
    }
    
    @PublishedApi
    @NotNull
    public static final KSerializer<?> noCompiledSerializer(@NotNull final SerializersModule module, @NotNull final KClass<?> kClass, @NotNull final KSerializer<?>[] argSerializers) {
        return SerializersKt__SerializersKt.noCompiledSerializer(module, kClass, argSerializers);
    }
    
    @PublishedApi
    @NotNull
    public static final KSerializer<?> moduleThenPolymorphic(@NotNull final SerializersModule module, @NotNull final KClass<?> kClass) {
        return SerializersKt__SerializersKt.moduleThenPolymorphic(module, kClass);
    }
    
    @PublishedApi
    @NotNull
    public static final KSerializer<?> moduleThenPolymorphic(@NotNull final SerializersModule module, @NotNull final KClass<?> kClass, @NotNull final KSerializer<?>[] argSerializers) {
        return SerializersKt__SerializersKt.moduleThenPolymorphic(module, kClass, argSerializers);
    }
}
