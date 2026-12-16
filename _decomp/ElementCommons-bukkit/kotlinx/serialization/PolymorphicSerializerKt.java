// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization;

import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.encoding.Encoder;
import kotlin.KotlinNothingValueException;
import kotlin.reflect.KClass;
import kotlinx.serialization.internal.AbstractPolymorphicSerializerKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.encoding.CompositeDecoder;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a4\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007\u001a7\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\t\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u0002H\u0002H\u0007¢\u0006\u0002\u0010\r¨\u0006\u000e" }, d2 = { "findPolymorphicSerializer", "Lkotlinx/serialization/DeserializationStrategy;", "T", "", "Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;", "decoder", "Lkotlinx/serialization/encoding/CompositeDecoder;", "klassName", "", "Lkotlinx/serialization/SerializationStrategy;", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "(Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)Lkotlinx/serialization/SerializationStrategy;", "kotlinx-serialization-core" })
public final class PolymorphicSerializerKt
{
    @InternalSerializationApi
    @NotNull
    public static final <T> DeserializationStrategy<T> findPolymorphicSerializer(@NotNull final AbstractPolymorphicSerializer<T> $this$findPolymorphicSerializer, @NotNull final CompositeDecoder decoder, @Nullable final String klassName) {
        Intrinsics.checkNotNullParameter($this$findPolymorphicSerializer, "<this>");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        final DeserializationStrategy<T> polymorphicSerializerOrNull = $this$findPolymorphicSerializer.findPolymorphicSerializerOrNull(decoder, klassName);
        if (polymorphicSerializerOrNull == null) {
            AbstractPolymorphicSerializerKt.throwSubtypeNotRegistered(klassName, $this$findPolymorphicSerializer.getBaseClass());
            throw new KotlinNothingValueException();
        }
        return polymorphicSerializerOrNull;
    }
    
    @InternalSerializationApi
    @NotNull
    public static final <T> SerializationStrategy<T> findPolymorphicSerializer(@NotNull final AbstractPolymorphicSerializer<T> $this$findPolymorphicSerializer, @NotNull final Encoder encoder, @NotNull final T value) {
        Intrinsics.checkNotNullParameter($this$findPolymorphicSerializer, "<this>");
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        final SerializationStrategy<T> polymorphicSerializerOrNull = $this$findPolymorphicSerializer.findPolymorphicSerializerOrNull(encoder, value);
        if (polymorphicSerializerOrNull == null) {
            AbstractPolymorphicSerializerKt.throwSubtypeNotRegistered(Reflection.getOrCreateKotlinClass(value.getClass()), $this$findPolymorphicSerializer.getBaseClass());
            throw new KotlinNothingValueException();
        }
        return polymorphicSerializerOrNull;
    }
}
