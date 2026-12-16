// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0096\u0002J\u0018\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0016J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\tJ\b\u0010\u0019\u001a\u00020\u0015H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u001a" }, d2 = { "Lkotlinx/serialization/json/internal/ArrayAsSequence;", "", "buffer", "", "<init>", "([C)V", "getBuffer$kotlinx_serialization_json", "()[C", "length", "", "getLength", "()I", "setLength", "(I)V", "get", "", "index", "subSequence", "startIndex", "endIndex", "substring", "", "trim", "", "newSize", "toString", "kotlinx-serialization-json" })
public final class ArrayAsSequence implements CharSequence
{
    @NotNull
    private final char[] buffer;
    private int length;
    
    public ArrayAsSequence(@NotNull final char[] buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.buffer = buffer;
        this.length = this.buffer.length;
    }
    
    @NotNull
    public final char[] getBuffer$kotlinx_serialization_json() {
        return this.buffer;
    }
    
    public int getLength() {
        return this.length;
    }
    
    public void setLength(final int <set-?>) {
        this.length = <set-?>;
    }
    
    public char get(final int index) {
        return this.buffer[index];
    }
    
    @NotNull
    @Override
    public CharSequence subSequence(final int startIndex, final int endIndex) {
        return StringsKt__StringsJVMKt.concatToString(this.buffer, startIndex, Math.min(endIndex, this.length()));
    }
    
    @NotNull
    public final String substring(final int startIndex, final int endIndex) {
        return StringsKt__StringsJVMKt.concatToString(this.buffer, startIndex, Math.min(endIndex, this.length()));
    }
    
    public final void trim(final int newSize) {
        this.setLength(Math.min(this.buffer.length, newSize));
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.substring(0, this.length());
    }
    
    @Override
    public final /* bridge */ int length() {
        return this.getLength();
    }
    
    @Override
    public final /* bridge */ char charAt(final int index) {
        return this.get(index);
    }
}
