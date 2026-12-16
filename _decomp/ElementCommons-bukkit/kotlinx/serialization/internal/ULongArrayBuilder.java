// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.PublishedApi;
import kotlin.Metadata;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlin.ULongArray;

@ExperimentalSerializationApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tH\u0010¢\u0006\u0002\b\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0006\u001a\u00020\u0002X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@RX\u0090\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019" }, d2 = { "Lkotlinx/serialization/internal/ULongArrayBuilder;", "Lkotlinx/serialization/internal/PrimitiveArrayBuilder;", "Lkotlin/ULongArray;", "bufferWithData", "<init>", "([JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "buffer", "[J", "value", "", "position", "getPosition$kotlinx_serialization_core", "()I", "ensureCapacity", "", "requiredCapacity", "ensureCapacity$kotlinx_serialization_core", "append", "c", "Lkotlin/ULong;", "append-VKZWuLQ$kotlinx_serialization_core", "(J)V", "build", "build-Y2RjT0g$kotlinx_serialization_core", "()[J", "kotlinx-serialization-core" })
@PublishedApi
@ExperimentalUnsignedTypes
public final class ULongArrayBuilder extends PrimitiveArrayBuilder<ULongArray>
{
    @NotNull
    private long[] buffer;
    private int position;
    
    private ULongArrayBuilder(final long[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.buffer = bufferWithData;
        this.position = ULongArray.getSize-impl(bufferWithData);
        this.ensureCapacity$kotlinx_serialization_core(10);
    }
    
    @Override
    public int getPosition$kotlinx_serialization_core() {
        return this.position;
    }
    
    @Override
    public void ensureCapacity$kotlinx_serialization_core(final int requiredCapacity) {
        if (ULongArray.getSize-impl(this.buffer) < requiredCapacity) {
            final long[] copy = Arrays.copyOf(this.buffer, RangesKt___RangesKt.coerceAtLeast(requiredCapacity, ULongArray.getSize-impl(this.buffer) * 2));
            Intrinsics.checkNotNullExpressionValue(copy, "copyOf(...)");
            this.buffer = ULongArray.constructor-impl(copy);
        }
    }
    
    public final void append-VKZWuLQ$kotlinx_serialization_core(final long c) {
        PrimitiveArrayBuilder.ensureCapacity$kotlinx_serialization_core$default((PrimitiveArrayBuilder<Object>)this, 0, 1, null);
        final long[] buffer = this.buffer;
        final int position$kotlinx_serialization_core = this.getPosition$kotlinx_serialization_core();
        this.position = position$kotlinx_serialization_core + 1;
        ULongArray.set-k8EXiF4(buffer, position$kotlinx_serialization_core, c);
    }
    
    @NotNull
    public long[] build-Y2RjT0g$kotlinx_serialization_core() {
        final long[] copy = Arrays.copyOf(this.buffer, this.getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(copy, "copyOf(...)");
        return ULongArray.constructor-impl(copy);
    }
}
