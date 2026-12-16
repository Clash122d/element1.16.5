// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.PublishedApi;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0010¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013J\r\u0010\u0014\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\u0015R\u000e\u0010\u0006\u001a\u00020\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@RX\u0090\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016" }, d2 = { "Lkotlinx/serialization/internal/BooleanArrayBuilder;", "Lkotlinx/serialization/internal/PrimitiveArrayBuilder;", "", "bufferWithData", "<init>", "([Z)V", "buffer", "value", "", "position", "getPosition$kotlinx_serialization_core", "()I", "ensureCapacity", "", "requiredCapacity", "ensureCapacity$kotlinx_serialization_core", "append", "c", "", "append$kotlinx_serialization_core", "build", "build$kotlinx_serialization_core", "kotlinx-serialization-core" })
@PublishedApi
public final class BooleanArrayBuilder extends PrimitiveArrayBuilder<boolean[]>
{
    @NotNull
    private boolean[] buffer;
    private int position;
    
    public BooleanArrayBuilder(@NotNull final boolean[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.buffer = bufferWithData;
        this.position = bufferWithData.length;
        this.ensureCapacity$kotlinx_serialization_core(10);
    }
    
    @Override
    public int getPosition$kotlinx_serialization_core() {
        return this.position;
    }
    
    @Override
    public void ensureCapacity$kotlinx_serialization_core(final int requiredCapacity) {
        if (this.buffer.length < requiredCapacity) {
            final boolean[] copy = Arrays.copyOf(this.buffer, RangesKt___RangesKt.coerceAtLeast(requiredCapacity, this.buffer.length * 2));
            Intrinsics.checkNotNullExpressionValue(copy, "copyOf(...)");
            this.buffer = copy;
        }
    }
    
    public final void append$kotlinx_serialization_core(final boolean c) {
        PrimitiveArrayBuilder.ensureCapacity$kotlinx_serialization_core$default((PrimitiveArrayBuilder<Object>)this, 0, 1, null);
        final boolean[] buffer = this.buffer;
        final int position$kotlinx_serialization_core = this.getPosition$kotlinx_serialization_core();
        this.position = position$kotlinx_serialization_core + 1;
        buffer[position$kotlinx_serialization_core] = c;
    }
    
    @NotNull
    @Override
    public boolean[] build$kotlinx_serialization_core() {
        final boolean[] copy = Arrays.copyOf(this.buffer, this.getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(copy, "copyOf(...)");
        return copy;
    }
}
