// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json;

import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0007\u001a\u00020\bH&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t" }, d2 = { "Lkotlinx/serialization/json/JsonDecoder;", "Lkotlinx/serialization/encoding/Decoder;", "Lkotlinx/serialization/encoding/CompositeDecoder;", "json", "Lkotlinx/serialization/json/Json;", "getJson", "()Lkotlinx/serialization/json/Json;", "decodeJsonElement", "Lkotlinx/serialization/json/JsonElement;", "kotlinx-serialization-json" })
public interface JsonDecoder extends Decoder, CompositeDecoder
{
    @NotNull
    Json getJson();
    
    @NotNull
    JsonElement decodeJsonElement();
    
    @Metadata(mv = { 2, 0, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
        public static <T> T decodeSerializableValue(@NotNull final JsonDecoder $this, @NotNull final DeserializationStrategy<? extends T> deserializer) {
            Intrinsics.checkNotNullParameter(deserializer, "deserializer");
            return Decoder.DefaultImpls.decodeSerializableValue((Decoder)$this, deserializer);
        }
        
        @ExperimentalSerializationApi
        @Nullable
        public static <T> T decodeNullableSerializableValue(@NotNull final JsonDecoder $this, @NotNull final DeserializationStrategy<? extends T> deserializer) {
            Intrinsics.checkNotNullParameter(deserializer, "deserializer");
            return Decoder.DefaultImpls.decodeNullableSerializableValue((Decoder)$this, deserializer);
        }
        
        @ExperimentalSerializationApi
        public static boolean decodeSequentially(@NotNull final JsonDecoder $this) {
            return CompositeDecoder.DefaultImpls.decodeSequentially($this);
        }
        
        public static int decodeCollectionSize(@NotNull final JsonDecoder $this, @NotNull final SerialDescriptor descriptor) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return CompositeDecoder.DefaultImpls.decodeCollectionSize($this, descriptor);
        }
    }
}
