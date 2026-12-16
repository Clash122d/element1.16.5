// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.util.Collection;
import java.util.UUID;
import kotlin.jvm.JvmOverloads;
import java.util.ArrayList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okio.BufferedSink;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.JvmField;
import java.util.List;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0003\"#$B%\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\r\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\b\u0015J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\u000e\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0012J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\b\u0018J\r\u0010\u0011\u001a\u00020\u0012H\u0007¢\u0006\u0002\b\u0019J\r\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\b\u001aJ\u001a\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u0013\u0010\u0004\u001a\u00020\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0014¨\u0006%" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/MultipartBody;", "Lru/elementcraft/commons/__libraries__/okhttp3/RequestBody;", "boundaryByteString", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "type", "Lru/elementcraft/commons/__libraries__/okhttp3/MediaType;", "parts", "", "Lru/elementcraft/commons/__libraries__/okhttp3/MultipartBody$Part;", "(Lokio/ByteString;Lokhttp3/MediaType;Ljava/util/List;)V", "boundary", "", "()Ljava/lang/String;", "contentLength", "", "contentType", "()Ljava/util/List;", "size", "", "()I", "()Lokhttp3/MediaType;", "-deprecated_boundary", "part", "index", "-deprecated_parts", "-deprecated_size", "-deprecated_type", "writeOrCountBytes", "sink", "Lru/elementcraft/commons/__libraries__/okio/BufferedSink;", "countBytes", "", "writeTo", "", "Builder", "Companion", "Part", "okhttp" })
public final class MultipartBody extends RequestBody
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final ByteString boundaryByteString;
    @NotNull
    private final MediaType type;
    @NotNull
    private final List<Part> parts;
    @NotNull
    private final MediaType contentType;
    private long contentLength;
    @JvmField
    @NotNull
    public static final MediaType MIXED;
    @JvmField
    @NotNull
    public static final MediaType ALTERNATIVE;
    @JvmField
    @NotNull
    public static final MediaType DIGEST;
    @JvmField
    @NotNull
    public static final MediaType PARALLEL;
    @JvmField
    @NotNull
    public static final MediaType FORM;
    @NotNull
    private static final byte[] COLONSPACE;
    @NotNull
    private static final byte[] CRLF;
    @NotNull
    private static final byte[] DASHDASH;
    
    public MultipartBody(@NotNull final ByteString boundaryByteString, @NotNull final MediaType type, @NotNull final List<Part> parts) {
        Intrinsics.checkNotNullParameter(boundaryByteString, "boundaryByteString");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(parts, "parts");
        this.boundaryByteString = boundaryByteString;
        this.type = type;
        this.parts = parts;
        this.contentType = MediaType.Companion.get(this.type + "; boundary=" + this.boundary());
        this.contentLength = -1L;
    }
    
    @JvmName(name = "type")
    @NotNull
    public final MediaType type() {
        return this.type;
    }
    
    @JvmName(name = "parts")
    @NotNull
    public final List<Part> parts() {
        return this.parts;
    }
    
    @JvmName(name = "boundary")
    @NotNull
    public final String boundary() {
        return this.boundaryByteString.utf8();
    }
    
    @JvmName(name = "size")
    public final int size() {
        return this.parts.size();
    }
    
    @NotNull
    public final Part part(final int index) {
        return this.parts.get(index);
    }
    
    @NotNull
    @Override
    public MediaType contentType() {
        return this.contentType;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "type", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_type")
    @NotNull
    @java.lang.Deprecated
    public final MediaType -deprecated_type() {
        return this.type;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "boundary", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_boundary")
    @NotNull
    @java.lang.Deprecated
    public final String -deprecated_boundary() {
        return this.boundary();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_size")
    @java.lang.Deprecated
    public final int -deprecated_size() {
        return this.size();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "parts", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_parts")
    @NotNull
    @java.lang.Deprecated
    public final List<Part> -deprecated_parts() {
        return this.parts;
    }
    
    @Override
    public long contentLength() throws IOException {
        long result = this.contentLength;
        if (result == -1L) {
            result = this.writeOrCountBytes(null, true);
            this.contentLength = result;
        }
        return result;
    }
    
    @Override
    public void writeTo(@NotNull final BufferedSink sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.writeOrCountBytes(sink, false);
    }
    
    private final long writeOrCountBytes(final BufferedSink sink, final boolean countBytes) throws IOException {
        BufferedSink sink2 = sink;
        long byteCount = 0L;
        Buffer byteCountBuffer = null;
        if (countBytes) {
            byteCountBuffer = new Buffer();
            sink2 = byteCountBuffer;
        }
        for (int p = 0; p < this.parts.size(); ++p) {
            final Part part = this.parts.get(p);
            final Headers headers = part.headers();
            final RequestBody body = part.body();
            final BufferedSink object = sink2;
            Intrinsics.checkNotNull(object);
            object.write(MultipartBody.DASHDASH);
            sink2.write(this.boundaryByteString);
            sink2.write(MultipartBody.CRLF);
            if (headers != null) {
                for (int h = 0; h < headers.size(); ++h) {
                    sink2.writeUtf8(headers.name(h)).write(MultipartBody.COLONSPACE).writeUtf8(headers.value(h)).write(MultipartBody.CRLF);
                }
            }
            final MediaType contentType = body.contentType();
            if (contentType != null) {
                sink2.writeUtf8("Content-Type: ").writeUtf8(contentType.toString()).write(MultipartBody.CRLF);
            }
            final long contentLength = body.contentLength();
            if (contentLength != -1L) {
                sink2.writeUtf8("Content-Length: ").writeDecimalLong(contentLength).write(MultipartBody.CRLF);
            }
            else if (countBytes) {
                final Buffer object2 = byteCountBuffer;
                Intrinsics.checkNotNull(object2);
                object2.clear();
                return -1L;
            }
            sink2.write(MultipartBody.CRLF);
            if (countBytes) {
                byteCount += contentLength;
            }
            else {
                body.writeTo(sink2);
            }
            sink2.write(MultipartBody.CRLF);
        }
        final BufferedSink object3 = sink2;
        Intrinsics.checkNotNull(object3);
        object3.write(MultipartBody.DASHDASH);
        sink2.write(this.boundaryByteString);
        sink2.write(MultipartBody.DASHDASH);
        sink2.write(MultipartBody.CRLF);
        if (countBytes) {
            final long n = byteCount;
            final Buffer object4 = byteCountBuffer;
            Intrinsics.checkNotNull(object4);
            byteCount = n + object4.size();
            byteCountBuffer.clear();
        }
        return byteCount;
    }
    
    static {
        Companion = new Companion(null);
        MIXED = MediaType.Companion.get("multipart/mixed");
        ALTERNATIVE = MediaType.Companion.get("multipart/alternative");
        DIGEST = MediaType.Companion.get("multipart/digest");
        PARALLEL = MediaType.Companion.get("multipart/parallel");
        FORM = MediaType.Companion.get("multipart/form-data");
        COLONSPACE = new byte[] { 58, 32 };
        CRLF = new byte[] { 13, 10 };
        DASHDASH = new byte[] { 45, 45 };
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0019\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\r\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\b\tJ\u000f\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b\nR\u0013\u0010\u0004\u001a\u00020\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\b¨\u0006\f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/MultipartBody$Part;", "", "headers", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "body", "Lru/elementcraft/commons/__libraries__/okhttp3/RequestBody;", "(Lokhttp3/Headers;Lokhttp3/RequestBody;)V", "()Lokhttp3/RequestBody;", "()Lokhttp3/Headers;", "-deprecated_body", "-deprecated_headers", "Companion", "okhttp" })
    public static final class Part
    {
        @NotNull
        public static final Companion Companion;
        @Nullable
        private final Headers headers;
        @NotNull
        private final RequestBody body;
        
        private Part(final Headers headers, final RequestBody body) {
            this.headers = headers;
            this.body = body;
        }
        
        @JvmName(name = "headers")
        @Nullable
        public final Headers headers() {
            return this.headers;
        }
        
        @JvmName(name = "body")
        @NotNull
        public final RequestBody body() {
            return this.body;
        }
        
        @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "headers", imports = {}), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_headers")
        @Nullable
        @java.lang.Deprecated
        public final Headers -deprecated_headers() {
            return this.headers;
        }
        
        @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "body", imports = {}), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_body")
        @NotNull
        @java.lang.Deprecated
        public final RequestBody -deprecated_body() {
            return this.body;
        }
        
        @JvmStatic
        @NotNull
        public static final Part create(@NotNull final RequestBody body) {
            return Part.Companion.create(body);
        }
        
        @JvmStatic
        @NotNull
        public static final Part create(@Nullable final Headers headers, @NotNull final RequestBody body) {
            return Part.Companion.create(headers, body);
        }
        
        @JvmStatic
        @NotNull
        public static final Part createFormData(@NotNull final String name, @NotNull final String value) {
            return Part.Companion.createFormData(name, value);
        }
        
        @JvmStatic
        @NotNull
        public static final Part createFormData(@NotNull final String name, @Nullable final String filename, @NotNull final RequestBody body) {
            return Part.Companion.createFormData(name, filename, body);
        }
        
        static {
            Companion = new Companion(null);
        }
        
        @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0007J\"\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\u000e" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/MultipartBody$Part$Companion;", "", "()V", "create", "Lru/elementcraft/commons/__libraries__/okhttp3/MultipartBody$Part;", "headers", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "body", "Lru/elementcraft/commons/__libraries__/okhttp3/RequestBody;", "createFormData", "name", "", "value", "filename", "okhttp" })
        @SourceDebugExtension({ "SMAP\nMultipartBody.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipartBody.kt\nokhttp3/MultipartBody$Part$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1#2:346\n*E\n" })
        public static final class Companion
        {
            private Companion() {
            }
            
            @JvmStatic
            @NotNull
            public final Part create(@NotNull final RequestBody body) {
                Intrinsics.checkNotNullParameter(body, "body");
                return this.create(null, body);
            }
            
            @JvmStatic
            @NotNull
            public final Part create(@Nullable final Headers headers, @NotNull final RequestBody body) {
                Intrinsics.checkNotNullParameter(body, "body");
                if (((headers != null) ? headers.get("Content-Type") : null) != null) {
                    final int n = 0;
                    throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
                }
                if (((headers != null) ? headers.get("Content-Length") : null) != null) {
                    final int n2 = 0;
                    throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
                }
                return new Part(headers, body, null);
            }
            
            @JvmStatic
            @NotNull
            public final Part createFormData(@NotNull final String name, @NotNull final String value) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(value, "value");
                return this.createFormData(name, null, RequestBody.Companion.create$default(RequestBody.Companion, value, null, 1, null));
            }
            
            @JvmStatic
            @NotNull
            public final Part createFormData(@NotNull final String name, @Nullable final String filename, @NotNull final RequestBody body) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(body, "body");
                final StringBuilder $this$createFormData_u24lambda_u242;
                final StringBuilder sb = $this$createFormData_u24lambda_u242 = new StringBuilder();
                final int n = 0;
                $this$createFormData_u24lambda_u242.append("form-data; name=");
                MultipartBody.Companion.appendQuotedString$okhttp($this$createFormData_u24lambda_u242, name);
                if (filename != null) {
                    $this$createFormData_u24lambda_u242.append("; filename=");
                    MultipartBody.Companion.appendQuotedString$okhttp($this$createFormData_u24lambda_u242, filename);
                }
                final String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                final String disposition = string;
                final Headers headers = new Headers.Builder().addUnsafeNonAscii("Content-Disposition", disposition).build();
                return this.create(headers, body);
            }
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003J \u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/MultipartBody$Builder;", "", "boundary", "", "(Ljava/lang/String;)V", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "parts", "", "Lru/elementcraft/commons/__libraries__/okhttp3/MultipartBody$Part;", "type", "Lru/elementcraft/commons/__libraries__/okhttp3/MediaType;", "addFormDataPart", "name", "value", "filename", "body", "Lru/elementcraft/commons/__libraries__/okhttp3/RequestBody;", "addPart", "headers", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "part", "build", "Lru/elementcraft/commons/__libraries__/okhttp3/MultipartBody;", "setType", "okhttp" })
    @SourceDebugExtension({ "SMAP\nMultipartBody.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipartBody.kt\nokhttp3/MultipartBody$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1#2:346\n*E\n" })
    public static final class Builder
    {
        @NotNull
        private final ByteString boundary;
        @NotNull
        private MediaType type;
        @NotNull
        private final List<Part> parts;
        
        @JvmOverloads
        public Builder(@NotNull final String boundary) {
            Intrinsics.checkNotNullParameter(boundary, "boundary");
            this.boundary = ByteString.Companion.encodeUtf8(boundary);
            this.type = MultipartBody.MIXED;
            this.parts = new ArrayList<Part>();
        }
        
        @NotNull
        public final Builder setType(@NotNull final MediaType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            final Builder $this$setType_u24lambda_u241 = this;
            final int n = 0;
            if (!Intrinsics.areEqual(type.type(), "multipart")) {
                final int n2 = 0;
                throw new IllegalArgumentException(("multipart != " + type).toString());
            }
            $this$setType_u24lambda_u241.type = type;
            return this;
        }
        
        @NotNull
        public final Builder addPart(@NotNull final RequestBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            final Builder $this$addPart_u24lambda_u242 = this;
            final int n = 0;
            $this$addPart_u24lambda_u242.addPart(Part.Companion.create(body));
            return this;
        }
        
        @NotNull
        public final Builder addPart(@Nullable final Headers headers, @NotNull final RequestBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            final Builder $this$addPart_u24lambda_u243 = this;
            final int n = 0;
            $this$addPart_u24lambda_u243.addPart(Part.Companion.create(headers, body));
            return this;
        }
        
        @NotNull
        public final Builder addFormDataPart(@NotNull final String name, @NotNull final String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            final Builder $this$addFormDataPart_u24lambda_u244 = this;
            final int n = 0;
            $this$addFormDataPart_u24lambda_u244.addPart(Part.Companion.createFormData(name, value));
            return this;
        }
        
        @NotNull
        public final Builder addFormDataPart(@NotNull final String name, @Nullable final String filename, @NotNull final RequestBody body) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(body, "body");
            final Builder $this$addFormDataPart_u24lambda_u245 = this;
            final int n = 0;
            $this$addFormDataPart_u24lambda_u245.addPart(Part.Companion.createFormData(name, filename, body));
            return this;
        }
        
        @NotNull
        public final Builder addPart(@NotNull final Part part) {
            Intrinsics.checkNotNullParameter(part, "part");
            final Builder $this$addPart_u24lambda_u246 = this;
            final int n = 0;
            $this$addPart_u24lambda_u246.parts.add(part);
            return this;
        }
        
        @NotNull
        public final MultipartBody build() {
            if (this.parts.isEmpty()) {
                final int n = 0;
                throw new IllegalStateException("Multipart body must have at least one part.".toString());
            }
            return new MultipartBody(this.boundary, this.type, Util.toImmutableList((List<? extends Part>)this.parts));
        }
        
        @JvmOverloads
        public Builder() {
            this(null, 1, null);
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\r\u001a\u00020\u000e*\u00060\u000fj\u0002`\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/MultipartBody$Companion;", "", "()V", "ALTERNATIVE", "Lru/elementcraft/commons/__libraries__/okhttp3/MediaType;", "COLONSPACE", "", "CRLF", "DASHDASH", "DIGEST", "FORM", "MIXED", "PARALLEL", "appendQuotedString", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "key", "", "appendQuotedString$okhttp", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        public final void appendQuotedString$okhttp(@NotNull final StringBuilder $this$appendQuotedString, @NotNull final String key) {
            Intrinsics.checkNotNullParameter($this$appendQuotedString, "<this>");
            Intrinsics.checkNotNullParameter(key, "key");
            $this$appendQuotedString.append('\"');
            for (int i = 0; i < key.length(); ++i) {
                final char ch = key.charAt(i);
                if (ch == '\n') {
                    $this$appendQuotedString.append("%0A");
                }
                else if (ch == '\r') {
                    $this$appendQuotedString.append("%0D");
                }
                else if (ch == '\"') {
                    $this$appendQuotedString.append("%22");
                }
                else {
                    $this$appendQuotedString.append(ch);
                }
            }
            $this$appendQuotedString.append('\"');
        }
    }
}
