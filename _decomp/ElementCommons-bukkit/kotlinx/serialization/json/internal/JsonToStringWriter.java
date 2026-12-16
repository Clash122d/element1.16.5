// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0011H\u0002J\b\u0010\u0017\u001a\u00020\tH\u0016J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0007H\u0002J\u0018\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e" }, d2 = { "Lkotlinx/serialization/json/internal/JsonToStringWriter;", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "<init>", "()V", "array", "", "size", "", "writeLong", "", "value", "", "writeChar", "char", "", "write", "text", "", "writeQuoted", "appendStringSlowPath", "firstEscapedChar", "currentSize", "string", "release", "toString", "ensureAdditionalCapacity", "expected", "ensureTotalCapacity", "oldSize", "additional", "kotlinx-serialization-json" })
public final class JsonToStringWriter implements InternalJsonWriter
{
    @NotNull
    private char[] array;
    private int size;
    
    public JsonToStringWriter() {
        this.array = CharArrayPool.INSTANCE.take();
    }
    
    @Override
    public void writeLong(final long value) {
        this.write(String.valueOf(value));
    }
    
    @Override
    public void writeChar(final char char) {
        this.ensureAdditionalCapacity(1);
        this.array[this.size++] = char;
    }
    
    @Override
    public void write(@NotNull final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        final int length = text.length();
        if (length == 0) {
            return;
        }
        this.ensureAdditionalCapacity(length);
        text.getChars(0, text.length(), this.array, this.size);
        this.size += length;
    }
    
    @Override
    public void writeQuoted(@NotNull final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.ensureAdditionalCapacity(text.length() + 2);
        final char[] arr = this.array;
        int sz = this.size;
        arr[sz++] = '\"';
        final int length = text.length();
        text.getChars(0, length, arr, sz);
        for (int i = sz; i < sz + length; ++i) {
            final int ch = arr[i];
            if (ch < StringOpsKt.getESCAPE_MARKERS().length && StringOpsKt.getESCAPE_MARKERS()[ch] != 0) {
                this.appendStringSlowPath(i - sz, i, text);
                return;
            }
        }
        sz += length;
        arr[sz++] = '\"';
        this.size = sz;
    }
    
    private final void appendStringSlowPath(final int firstEscapedChar, final int currentSize, final String string) {
        int sz = currentSize;
        for (int i = firstEscapedChar; i < string.length(); ++i) {
            sz = this.ensureTotalCapacity(sz, 2);
            final int ch = string.charAt(i);
            if (ch < StringOpsKt.getESCAPE_MARKERS().length) {
                final byte marker = StringOpsKt.getESCAPE_MARKERS()[ch];
                if (marker == 0) {
                    this.array[sz++] = (char)ch;
                }
                else if (marker == 1) {
                    final String object = StringOpsKt.getESCAPE_STRINGS()[ch];
                    Intrinsics.checkNotNull(object);
                    final String escapedString = object;
                    sz = this.ensureTotalCapacity(sz, escapedString.length());
                    escapedString.getChars(0, escapedString.length(), this.array, sz);
                    sz += escapedString.length();
                    this.size = sz;
                }
                else {
                    this.array[sz] = '\\';
                    this.array[sz + 1] = (char)marker;
                    sz += 2;
                    this.size = sz;
                }
            }
            else {
                this.array[sz++] = (char)ch;
            }
        }
        sz = this.ensureTotalCapacity(sz, 1);
        this.array[sz++] = '\"';
        this.size = sz;
    }
    
    @Override
    public void release() {
        CharArrayPool.INSTANCE.release(this.array);
    }
    
    @NotNull
    @Override
    public String toString() {
        return new String(this.array, 0, this.size);
    }
    
    private final void ensureAdditionalCapacity(final int expected) {
        this.ensureTotalCapacity(this.size, expected);
    }
    
    private final int ensureTotalCapacity(final int oldSize, final int additional) {
        final int newSize = oldSize + additional;
        if (this.array.length <= newSize) {
            final char[] copy = Arrays.copyOf(this.array, RangesKt___RangesKt.coerceAtLeast(newSize, oldSize * 2));
            Intrinsics.checkNotNullExpressionValue(copy, "copyOf(...)");
            this.array = copy;
        }
        return oldSize;
    }
}
