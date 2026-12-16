// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c0\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005¨\u0006\t" }, d2 = { "Lkotlinx/serialization/json/internal/ByteArrayPool8k;", "Lkotlinx/serialization/json/internal/ByteArrayPoolBase;", "<init>", "()V", "take", "", "release", "", "array", "kotlinx-serialization-json" })
public final class ByteArrayPool8k extends ByteArrayPoolBase
{
    @NotNull
    public static final ByteArrayPool8k INSTANCE;
    
    private ByteArrayPool8k() {
    }
    
    @NotNull
    public final byte[] take() {
        return super.take(8196);
    }
    
    public final void release(@NotNull final byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.releaseImpl(array);
    }
    
    static {
        INSTANCE = new ByteArrayPool8k();
    }
}
