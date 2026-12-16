// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.http;

import ru.elementcraft.commons.__libraries__.okhttp3.MediaType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.okio.BufferedSource;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.okhttp3.ResponseBody;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0004\u001a\u00020\u0005H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/RealResponseBody;", "Lru/elementcraft/commons/__libraries__/okhttp3/ResponseBody;", "contentTypeString", "", "contentLength", "", "source", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "(Ljava/lang/String;JLokio/BufferedSource;)V", "contentType", "Lru/elementcraft/commons/__libraries__/okhttp3/MediaType;", "okhttp" })
public final class RealResponseBody extends ResponseBody
{
    @Nullable
    private final String contentTypeString;
    private final long contentLength;
    @NotNull
    private final BufferedSource source;
    
    public RealResponseBody(@Nullable final String contentTypeString, final long contentLength, @NotNull final BufferedSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.contentTypeString = contentTypeString;
        this.contentLength = contentLength;
        this.source = source;
    }
    
    @Override
    public long contentLength() {
        return this.contentLength;
    }
    
    @Nullable
    @Override
    public MediaType contentType() {
        final String contentTypeString = this.contentTypeString;
        return (contentTypeString != null) ? MediaType.Companion.parse(contentTypeString) : null;
    }
    
    @NotNull
    @Override
    public BufferedSource source() {
        return this.source;
    }
}
