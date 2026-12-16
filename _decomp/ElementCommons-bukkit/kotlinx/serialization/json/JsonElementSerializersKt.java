// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\u0005H\u0000\u001a\f\u0010\b\u001a\u00020\t*\u00020\u0003H\u0000\u001a\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0002¨\u0006\u000e" }, d2 = { "verify", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "asJsonDecoder", "Lkotlinx/serialization/json/JsonDecoder;", "asJsonEncoder", "Lkotlinx/serialization/json/JsonEncoder;", "defer", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "deferred", "Lkotlin/Function0;", "kotlinx-serialization-json" })
public final class JsonElementSerializersKt
{
    private static final void verify(final Encoder encoder) {
        asJsonEncoder(encoder);
    }
    
    private static final void verify(final Decoder decoder) {
        asJsonDecoder(decoder);
    }
    
    @NotNull
    public static final JsonDecoder asJsonDecoder(@NotNull final Decoder $this$asJsonDecoder) {
        Intrinsics.checkNotNullParameter($this$asJsonDecoder, "<this>");
        final JsonDecoder jsonDecoder = ($this$asJsonDecoder instanceof JsonDecoder) ? ((JsonDecoder)$this$asJsonDecoder) : null;
        if (jsonDecoder == null) {
            throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + Reflection.getOrCreateKotlinClass($this$asJsonDecoder.getClass()));
        }
        return jsonDecoder;
    }
    
    @NotNull
    public static final JsonEncoder asJsonEncoder(@NotNull final Encoder $this$asJsonEncoder) {
        Intrinsics.checkNotNullParameter($this$asJsonEncoder, "<this>");
        final JsonEncoder jsonEncoder = ($this$asJsonEncoder instanceof JsonEncoder) ? ((JsonEncoder)$this$asJsonEncoder) : null;
        if (jsonEncoder == null) {
            throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + Reflection.getOrCreateKotlinClass($this$asJsonEncoder.getClass()));
        }
        return jsonEncoder;
    }
    
    private static final SerialDescriptor defer(final Function0<? extends SerialDescriptor> deferred) {
        return (SerialDescriptor)new JsonElementSerializersKt$defer.JsonElementSerializersKt$defer$1((Function0)deferred);
    }
}
