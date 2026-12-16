// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json;

import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.SerializationStrategy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.ExperimentalSerializationApi;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b" }, d2 = { "Lkotlinx/serialization/json/JsonEncoder;", "Lkotlinx/serialization/encoding/Encoder;", "Lkotlinx/serialization/encoding/CompositeEncoder;", "json", "Lkotlinx/serialization/json/Json;", "getJson", "()Lkotlinx/serialization/json/Json;", "encodeJsonElement", "", "element", "Lkotlinx/serialization/json/JsonElement;", "kotlinx-serialization-json" })
public interface JsonEncoder extends Encoder, CompositeEncoder
{
    @NotNull
    Json getJson();
    
    void encodeJsonElement(@NotNull final JsonElement p0);
    
    @Metadata(mv = { 2, 0, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
        @ExperimentalSerializationApi
        public static void encodeNotNullMark(@NotNull final JsonEncoder $this) {
            Encoder.DefaultImpls.encodeNotNullMark($this);
        }
        
        @NotNull
        public static CompositeEncoder beginCollection(@NotNull final JsonEncoder $this, @NotNull final SerialDescriptor descriptor, final int collectionSize) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return Encoder.DefaultImpls.beginCollection($this, descriptor, collectionSize);
        }
        
        public static <T> void encodeSerializableValue(@NotNull final JsonEncoder $this, @NotNull final SerializationStrategy<? super T> serializer, final T value) {
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            Encoder.DefaultImpls.encodeSerializableValue($this, serializer, value);
        }
        
        @ExperimentalSerializationApi
        public static <T> void encodeNullableSerializableValue(@NotNull final JsonEncoder $this, @NotNull final SerializationStrategy<? super T> serializer, @Nullable final T value) {
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            Encoder.DefaultImpls.encodeNullableSerializableValue($this, serializer, value);
        }
        
        @ExperimentalSerializationApi
        public static boolean shouldEncodeElementDefault(@NotNull final JsonEncoder $this, @NotNull final SerialDescriptor descriptor, final int index) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return CompositeEncoder.DefaultImpls.shouldEncodeElementDefault($this, descriptor, index);
        }
    }
}
