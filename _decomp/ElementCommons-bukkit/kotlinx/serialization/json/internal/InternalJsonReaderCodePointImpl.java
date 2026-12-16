// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@JsonFriendModuleApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u001e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u0010" }, d2 = { "Lkotlinx/serialization/json/internal/InternalJsonReaderCodePointImpl;", "Lkotlinx/serialization/json/internal/InternalJsonReader;", "<init>", "()V", "exhausted", "", "nextCodePoint", "", "bufferedChar", "", "Ljava/lang/Character;", "read", "buffer", "", "bufferOffset", "count", "kotlinx-serialization-json" })
public abstract class InternalJsonReaderCodePointImpl implements InternalJsonReader
{
    @Nullable
    private Character bufferedChar;
    
    public abstract boolean exhausted();
    
    public abstract int nextCodePoint();
    
    @Override
    public final int read(@NotNull final char[] buffer, final int bufferOffset, final int count) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i = 0;
        if (this.bufferedChar != null) {
            final int n = bufferOffset + i;
            final Character bufferedChar = this.bufferedChar;
            Intrinsics.checkNotNull(bufferedChar);
            buffer[n] = bufferedChar;
            ++i;
            this.bufferedChar = null;
        }
        while (i < count && !this.exhausted()) {
            final int codePoint = this.nextCodePoint();
            if (codePoint <= 65535) {
                buffer[bufferOffset + i] = (char)codePoint;
                ++i;
            }
            else {
                final char upChar = (char)((codePoint >>> 10) + 55232);
                final char lowChar = (char)((codePoint & 0x3FF) + 56320);
                buffer[bufferOffset + i] = upChar;
                if (++i < count) {
                    buffer[bufferOffset + i] = lowChar;
                    ++i;
                }
                else {
                    this.bufferedChar = lowChar;
                }
            }
        }
        return (i > 0) ? i : -1;
    }
}
