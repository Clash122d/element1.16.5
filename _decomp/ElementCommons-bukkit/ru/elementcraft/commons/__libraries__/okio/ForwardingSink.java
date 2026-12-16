// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import java.io.IOException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\r\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0002\b\u0007J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0013\u0010\u0002\u001a\u00020\u00018\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0012" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/ForwardingSink;", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "delegate", "(Lokio/Sink;)V", "()Lokio/Sink;", "close", "", "-deprecated_delegate", "flush", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "toString", "", "write", "source", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "", "ru.elementcraft.commons.__libraries__.okio" })
public abstract class ForwardingSink implements Sink
{
    @NotNull
    private final Sink delegate;
    
    public ForwardingSink(@NotNull final Sink delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }
    
    @JvmName(name = "delegate")
    @NotNull
    public final Sink delegate() {
        return this.delegate;
    }
    
    @Override
    public void write(@NotNull final Buffer source, final long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        this.delegate.write(source, byteCount);
    }
    
    @Override
    public void flush() throws IOException {
        this.delegate.flush();
    }
    
    @NotNull
    @Override
    public Timeout timeout() {
        return this.delegate.timeout();
    }
    
    @Override
    public void close() throws IOException {
        this.delegate.close();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + '(' + this.delegate + ')';
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "delegate", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_delegate")
    @NotNull
    @java.lang.Deprecated
    public final Sink -deprecated_delegate() {
        return this.delegate;
    }
}
