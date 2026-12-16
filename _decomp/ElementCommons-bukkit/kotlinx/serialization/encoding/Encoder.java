// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.encoding;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.ExperimentalSerializationApi;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.modules.SerializersModule;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H\u0017J\b\u0010\b\u001a\u00020\u0007H'J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0019H&J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u001bH&J\u0018\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0013H&J\u0010\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u001eH&J\u0010\u0010\"\u001a\u00020#2\u0006\u0010!\u001a\u00020\u001eH&J\u0018\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u0013H\u0016J/\u0010&\u001a\u00020\u0007\"\n\b\u0000\u0010'*\u0004\u0018\u00010\u00012\f\u0010(\u001a\b\u0012\u0004\u0012\u0002H'0)2\u0006\u0010\n\u001a\u0002H'H\u0016¢\u0006\u0002\u0010*J/\u0010+\u001a\u00020\u0007\"\b\b\u0000\u0010'*\u00020\u00012\f\u0010(\u001a\b\u0012\u0004\u0012\u0002H'0)2\b\u0010\n\u001a\u0004\u0018\u0001H'H\u0017¢\u0006\u0002\u0010*R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006," }, d2 = { "Lkotlinx/serialization/encoding/Encoder;", "", "serializersModule", "Lkotlinx/serialization/modules/SerializersModule;", "getSerializersModule", "()Lkotlinx/serialization/modules/SerializersModule;", "encodeNotNullMark", "", "encodeNull", "encodeBoolean", "value", "", "encodeByte", "", "encodeShort", "", "encodeChar", "", "encodeInt", "", "encodeLong", "", "encodeFloat", "", "encodeDouble", "", "encodeString", "", "encodeEnum", "enumDescriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "index", "encodeInline", "descriptor", "beginStructure", "Lkotlinx/serialization/encoding/CompositeEncoder;", "beginCollection", "collectionSize", "encodeSerializableValue", "T", "serializer", "Lkotlinx/serialization/SerializationStrategy;", "(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "encodeNullableSerializableValue", "kotlinx-serialization-core" })
public interface Encoder
{
    @NotNull
    SerializersModule getSerializersModule();
    
    @ExperimentalSerializationApi
    void encodeNotNullMark();
    
    @ExperimentalSerializationApi
    void encodeNull();
    
    void encodeBoolean(final boolean p0);
    
    void encodeByte(final byte p0);
    
    void encodeShort(final short p0);
    
    void encodeChar(final char p0);
    
    void encodeInt(final int p0);
    
    void encodeLong(final long p0);
    
    void encodeFloat(final float p0);
    
    void encodeDouble(final double p0);
    
    void encodeString(@NotNull final String p0);
    
    void encodeEnum(@NotNull final SerialDescriptor p0, final int p1);
    
    @NotNull
    Encoder encodeInline(@NotNull final SerialDescriptor p0);
    
    @NotNull
    CompositeEncoder beginStructure(@NotNull final SerialDescriptor p0);
    
    @NotNull
    CompositeEncoder beginCollection(@NotNull final SerialDescriptor p0, final int p1);
    
     <T> void encodeSerializableValue(@NotNull final SerializationStrategy<? super T> p0, final T p1);
    
    @ExperimentalSerializationApi
     <T> void encodeNullableSerializableValue(@NotNull final SerializationStrategy<? super T> p0, @Nullable final T p1);
    
    @Metadata(mv = { 2, 0, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
        @ExperimentalSerializationApi
        public static void encodeNotNullMark(@NotNull final Encoder $this) {
        }
        
        @NotNull
        public static CompositeEncoder beginCollection(@NotNull final Encoder $this, @NotNull final SerialDescriptor descriptor, final int collectionSize) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return $this.beginStructure(descriptor);
        }
        
        public static <T> void encodeSerializableValue(@NotNull final Encoder $this, @NotNull final SerializationStrategy<? super T> serializer, final T value) {
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            serializer.serialize($this, value);
        }
        
        @ExperimentalSerializationApi
        public static <T> void encodeNullableSerializableValue(@NotNull final Encoder $this, @NotNull final SerializationStrategy<? super T> serializer, @Nullable final T value) {
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            final boolean isNullabilitySupported = serializer.getDescriptor().isNullable();
            if (isNullabilitySupported) {
                $this.encodeSerializableValue(serializer, value);
                return;
            }
            if (value == null) {
                $this.encodeNull();
            }
            else {
                $this.encodeNotNullMark();
                $this.encodeSerializableValue(serializer, value);
            }
        }
    }
}
