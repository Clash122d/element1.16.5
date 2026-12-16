// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.UShort;
import kotlin.UByte;
import kotlin.ULong;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlin.UInt;
import kotlinx.serialization.json.JsonElementKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.descriptors.SerialDescriptor;
import java.util.Set;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0014\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005\"\u0018\u0010\u0006\u001a\u00020\u0004*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0005¨\u0006\u0007" }, d2 = { "unsignedNumberDescriptors", "", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "isUnsignedNumber", "", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z", "isUnquotedLiteral", "kotlinx-serialization-json" })
public final class StreamingJsonEncoderKt
{
    @NotNull
    private static final Set<SerialDescriptor> unsignedNumberDescriptors;
    
    public static final boolean isUnsignedNumber(@NotNull final SerialDescriptor $this$isUnsignedNumber) {
        Intrinsics.checkNotNullParameter($this$isUnsignedNumber, "<this>");
        return $this$isUnsignedNumber.isInline() && StreamingJsonEncoderKt.unsignedNumberDescriptors.contains($this$isUnsignedNumber);
    }
    
    public static final boolean isUnquotedLiteral(@NotNull final SerialDescriptor $this$isUnquotedLiteral) {
        Intrinsics.checkNotNullParameter($this$isUnquotedLiteral, "<this>");
        return $this$isUnquotedLiteral.isInline() && Intrinsics.areEqual($this$isUnquotedLiteral, JsonElementKt.getJsonUnquotedLiteralDescriptor());
    }
    
    static {
        unsignedNumberDescriptors = SetsKt__SetsKt.setOf(new SerialDescriptor[] { BuiltinSerializersKt.serializer(UInt.Companion).getDescriptor(), BuiltinSerializersKt.serializer(ULong.Companion).getDescriptor(), BuiltinSerializersKt.serializer(UByte.Companion).getDescriptor(), BuiltinSerializersKt.serializer(UShort.Companion).getDescriptor() });
    }
}
