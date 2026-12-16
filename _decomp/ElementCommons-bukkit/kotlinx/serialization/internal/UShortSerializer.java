// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlinx.serialization.encoding.Decoder;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.PublishedApi;
import kotlin.Metadata;
import kotlin.UShort;
import kotlinx.serialization.KSerializer;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c1\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015" }, d2 = { "Lkotlinx/serialization/internal/UShortSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlin/UShort;", "<init>", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "serialize-i8woANY", "(Lkotlinx/serialization/encoding/Encoder;S)V", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "deserialize-BwKQO78", "(Lkotlinx/serialization/encoding/Decoder;)S", "kotlinx-serialization-core" })
@PublishedApi
public final class UShortSerializer implements KSerializer<UShort>
{
    @NotNull
    public static final UShortSerializer INSTANCE;
    @NotNull
    private static final SerialDescriptor descriptor;
    
    private UShortSerializer() {
    }
    
    @NotNull
    @Override
    public SerialDescriptor getDescriptor() {
        return UShortSerializer.descriptor;
    }
    
    public void serialize-i8woANY(@NotNull final Encoder encoder, final short value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.encodeInline(this.getDescriptor()).encodeShort(value);
    }
    
    public short deserialize-BwKQO78(@NotNull final Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return UShort.constructor-impl(decoder.decodeInline(this.getDescriptor()).decodeShort());
    }
    
    static {
        INSTANCE = new UShortSerializer();
        descriptor = InlineClassDescriptorKt.InlinePrimitiveDescriptor("kotlin.UShort", BuiltinSerializersKt.serializer(ShortCompanionObject.INSTANCE));
    }
}
