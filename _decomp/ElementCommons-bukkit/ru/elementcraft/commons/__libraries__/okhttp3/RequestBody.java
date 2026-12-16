// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.nio.charset.Charset;
import kotlin.text.Charsets;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import java.io.File;
import kotlin.jvm.JvmOverloads;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import ru.elementcraft.commons.__libraries__.okio.BufferedSink;
import java.io.IOException;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/RequestBody;", "", "()V", "contentLength", "", "contentType", "Lru/elementcraft/commons/__libraries__/okhttp3/MediaType;", "isDuplex", "", "isOneShot", "writeTo", "", "sink", "Lru/elementcraft/commons/__libraries__/okio/BufferedSink;", "Companion", "okhttp" })
public abstract class RequestBody
{
    @NotNull
    public static final Companion Companion;
    
    @Nullable
    public abstract MediaType contentType();
    
    public long contentLength() throws IOException {
        return -1L;
    }
    
    public abstract void writeTo(@NotNull final BufferedSink p0) throws IOException;
    
    public boolean isDuplex() {
        return false;
    }
    
    public boolean isOneShot() {
        return false;
    }
    
    @JvmStatic
    @JvmName(name = "create")
    @NotNull
    public static final RequestBody create(@NotNull final String $this$create, @Nullable final MediaType contentType) {
        return RequestBody.Companion.create($this$create, contentType);
    }
    
    @JvmStatic
    @JvmName(name = "create")
    @NotNull
    public static final RequestBody create(@NotNull final ByteString $this$create, @Nullable final MediaType contentType) {
        return RequestBody.Companion.create($this$create, contentType);
    }
    
    @JvmStatic
    @JvmOverloads
    @JvmName(name = "create")
    @NotNull
    public static final RequestBody create(@NotNull final byte[] $this$create, @Nullable final MediaType contentType, final int offset, final int byteCount) {
        return RequestBody.Companion.create($this$create, contentType, offset, byteCount);
    }
    
    @JvmStatic
    @JvmName(name = "create")
    @NotNull
    public static final RequestBody create(@NotNull final File $this$create, @Nullable final MediaType contentType) {
        return RequestBody.Companion.create($this$create, contentType);
    }
    
    @JvmStatic
    @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.RequestBody.Companion.toRequestBody" }), level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final RequestBody create(@Nullable final MediaType contentType, @NotNull final String content) {
        return RequestBody.Companion.create(contentType, content);
    }
    
    @JvmStatic
    @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.RequestBody.Companion.toRequestBody" }), level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final RequestBody create(@Nullable final MediaType contentType, @NotNull final ByteString content) {
        return RequestBody.Companion.create(contentType, content);
    }
    
    @JvmStatic
    @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.RequestBody.Companion.toRequestBody" }), level = DeprecationLevel.WARNING)
    @JvmOverloads
    @NotNull
    @java.lang.Deprecated
    public static final RequestBody create(@Nullable final MediaType contentType, @NotNull final byte[] content, final int offset, final int byteCount) {
        return RequestBody.Companion.create(contentType, content, offset, byteCount);
    }
    
    @JvmStatic
    @Deprecated(message = "Moved to extension function. Put the 'file' argument first to fix Java", replaceWith = @ReplaceWith(expression = "file.asRequestBody(contentType)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.RequestBody.Companion.asRequestBody" }), level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final RequestBody create(@Nullable final MediaType contentType, @NotNull final File file) {
        return RequestBody.Companion.create(contentType, file);
    }
    
    @JvmStatic
    @JvmOverloads
    @JvmName(name = "create")
    @NotNull
    public static final RequestBody create(@NotNull final byte[] $this$create, @Nullable final MediaType contentType, final int offset) {
        return RequestBody.Companion.create($this$create, contentType, offset);
    }
    
    @JvmStatic
    @JvmOverloads
    @JvmName(name = "create")
    @NotNull
    public static final RequestBody create(@NotNull final byte[] $this$create, @Nullable final MediaType contentType) {
        return RequestBody.Companion.create($this$create, contentType);
    }
    
    @JvmStatic
    @JvmOverloads
    @JvmName(name = "create")
    @NotNull
    public static final RequestBody create(@NotNull final byte[] $this$create) {
        return RequestBody.Companion.create($this$create);
    }
    
    @JvmStatic
    @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.RequestBody.Companion.toRequestBody" }), level = DeprecationLevel.WARNING)
    @JvmOverloads
    @NotNull
    @java.lang.Deprecated
    public static final RequestBody create(@Nullable final MediaType contentType, @NotNull final byte[] content, final int offset) {
        return RequestBody.Companion.create(contentType, content, offset);
    }
    
    @JvmStatic
    @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.RequestBody.Companion.toRequestBody" }), level = DeprecationLevel.WARNING)
    @JvmOverloads
    @NotNull
    @java.lang.Deprecated
    public static final RequestBody create(@Nullable final MediaType contentType, @NotNull final byte[] content) {
        return RequestBody.Companion.create(contentType, content);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J.\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u000eH\u0007J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u000fH\u0007J\u001d\u0010\u0010\u001a\u00020\u0004*\u00020\b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\b\u0003J1\u0010\u0011\u001a\u00020\u0004*\u00020\n2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0002\b\u0003J\u001d\u0010\u0011\u001a\u00020\u0004*\u00020\u000e2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\b\u0003J\u001d\u0010\u0011\u001a\u00020\u0004*\u00020\u000f2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\b\u0003¨\u0006\u0012" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/RequestBody$Companion;", "", "()V", "create", "Lru/elementcraft/commons/__libraries__/okhttp3/RequestBody;", "contentType", "Lru/elementcraft/commons/__libraries__/okhttp3/MediaType;", "file", "Ljava/io/File;", "content", "", "offset", "", "byteCount", "", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "asRequestBody", "toRequestBody", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @JvmName(name = "create")
        @NotNull
        public final RequestBody create(@NotNull final String $this$toRequestBody, @Nullable final MediaType contentType) {
            Intrinsics.checkNotNullParameter($this$toRequestBody, "<this>");
            Charset charset = Charsets.UTF_8;
            MediaType finalContentType = contentType;
            if (contentType != null) {
                final Charset resolvedCharset = MediaType.charset$default(contentType, null, 1, null);
                if (resolvedCharset == null) {
                    charset = Charsets.UTF_8;
                    finalContentType = MediaType.Companion.parse(contentType + "; charset=utf-8");
                }
                else {
                    charset = resolvedCharset;
                }
            }
            final byte[] bytes2 = $this$toRequestBody.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            final byte[] bytes = bytes2;
            return this.create(bytes, finalContentType, 0, bytes.length);
        }
        
        @JvmStatic
        @JvmName(name = "create")
        @NotNull
        public final RequestBody create(@NotNull final ByteString $this$toRequestBody, @Nullable final MediaType contentType) {
            Intrinsics.checkNotNullParameter($this$toRequestBody, "<this>");
            return (RequestBody)new RequestBody$Companion$toRequestBody.RequestBody$Companion$toRequestBody$1(contentType, $this$toRequestBody);
        }
        
        @JvmStatic
        @JvmOverloads
        @JvmName(name = "create")
        @NotNull
        public final RequestBody create(@NotNull final byte[] $this$toRequestBody, @Nullable final MediaType contentType, final int offset, final int byteCount) {
            Intrinsics.checkNotNullParameter($this$toRequestBody, "<this>");
            Util.checkOffsetAndCount($this$toRequestBody.length, offset, byteCount);
            return (RequestBody)new RequestBody$Companion$toRequestBody.RequestBody$Companion$toRequestBody$2(contentType, byteCount, $this$toRequestBody, offset);
        }
        
        public static /* synthetic */ RequestBody create$default(final Companion companion, final byte[] $this$toRequestBody, MediaType contentType, int offset, int length, final int n, final Object o) {
            if ((n & 0x1) != 0x0) {
                contentType = null;
            }
            if ((n & 0x2) != 0x0) {
                offset = 0;
            }
            if ((n & 0x4) != 0x0) {
                length = $this$toRequestBody.length;
            }
            return companion.create($this$toRequestBody, contentType, offset, length);
        }
        
        @JvmStatic
        @JvmName(name = "create")
        @NotNull
        public final RequestBody create(@NotNull final File $this$asRequestBody, @Nullable final MediaType contentType) {
            Intrinsics.checkNotNullParameter($this$asRequestBody, "<this>");
            return (RequestBody)new RequestBody$Companion$asRequestBody.RequestBody$Companion$asRequestBody$1(contentType, $this$asRequestBody);
        }
        
        @JvmStatic
        @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.RequestBody.Companion.toRequestBody" }), level = DeprecationLevel.WARNING)
        @NotNull
        @java.lang.Deprecated
        public final RequestBody create(@Nullable final MediaType contentType, @NotNull final String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return this.create(content, contentType);
        }
        
        @JvmStatic
        @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.RequestBody.Companion.toRequestBody" }), level = DeprecationLevel.WARNING)
        @NotNull
        @java.lang.Deprecated
        public final RequestBody create(@Nullable final MediaType contentType, @NotNull final ByteString content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return this.create(content, contentType);
        }
        
        @JvmStatic
        @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.RequestBody.Companion.toRequestBody" }), level = DeprecationLevel.WARNING)
        @JvmOverloads
        @NotNull
        @java.lang.Deprecated
        public final RequestBody create(@Nullable final MediaType contentType, @NotNull final byte[] content, final int offset, final int byteCount) {
            Intrinsics.checkNotNullParameter(content, "content");
            return this.create(content, contentType, offset, byteCount);
        }
        
        @java.lang.Deprecated
        public static /* synthetic */ RequestBody create$default(final Companion companion, final MediaType contentType, final byte[] content, int offset, int length, final int n, final Object o) {
            if ((n & 0x4) != 0x0) {
                offset = 0;
            }
            if ((n & 0x8) != 0x0) {
                length = content.length;
            }
            return companion.create(contentType, content, offset, length);
        }
        
        @JvmStatic
        @Deprecated(message = "Moved to extension function. Put the 'file' argument first to fix Java", replaceWith = @ReplaceWith(expression = "file.asRequestBody(contentType)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.RequestBody.Companion.asRequestBody" }), level = DeprecationLevel.WARNING)
        @NotNull
        @java.lang.Deprecated
        public final RequestBody create(@Nullable final MediaType contentType, @NotNull final File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            return this.create(file, contentType);
        }
        
        @JvmStatic
        @JvmOverloads
        @JvmName(name = "create")
        @NotNull
        public final RequestBody create(@NotNull final byte[] $this$toRequestBody, @Nullable final MediaType contentType, final int offset) {
            Intrinsics.checkNotNullParameter($this$toRequestBody, "<this>");
            return create$default(this, $this$toRequestBody, contentType, offset, 0, 4, null);
        }
        
        @JvmStatic
        @JvmOverloads
        @JvmName(name = "create")
        @NotNull
        public final RequestBody create(@NotNull final byte[] $this$toRequestBody, @Nullable final MediaType contentType) {
            Intrinsics.checkNotNullParameter($this$toRequestBody, "<this>");
            return create$default(this, $this$toRequestBody, contentType, 0, 0, 6, null);
        }
        
        @JvmStatic
        @JvmOverloads
        @JvmName(name = "create")
        @NotNull
        public final RequestBody create(@NotNull final byte[] $this$toRequestBody) {
            Intrinsics.checkNotNullParameter($this$toRequestBody, "<this>");
            return create$default(this, $this$toRequestBody, null, 0, 0, 7, null);
        }
        
        @JvmStatic
        @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.RequestBody.Companion.toRequestBody" }), level = DeprecationLevel.WARNING)
        @JvmOverloads
        @NotNull
        @java.lang.Deprecated
        public final RequestBody create(@Nullable final MediaType contentType, @NotNull final byte[] content, final int offset) {
            Intrinsics.checkNotNullParameter(content, "content");
            return create$default(this, contentType, content, offset, 0, 8, null);
        }
        
        @JvmStatic
        @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.RequestBody.Companion.toRequestBody" }), level = DeprecationLevel.WARNING)
        @JvmOverloads
        @NotNull
        @java.lang.Deprecated
        public final RequestBody create(@Nullable final MediaType contentType, @NotNull final byte[] content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return create$default(this, contentType, content, 0, 0, 12, null);
        }
    }
}
