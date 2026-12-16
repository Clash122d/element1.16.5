// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import java.util.Collection;
import kotlin.jvm.JvmOverloads;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;
import java.nio.charset.Charset;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okio.BufferedSink;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlin.jvm.JvmName;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB#\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bJ\r\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\b\u0012J\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bJ\u001a\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\t¨\u0006\u001d" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/FormBody;", "Lru/elementcraft/commons/__libraries__/okhttp3/RequestBody;", "encodedNames", "", "", "encodedValues", "(Ljava/util/List;Ljava/util/List;)V", "size", "", "()I", "contentLength", "", "contentType", "Lru/elementcraft/commons/__libraries__/okhttp3/MediaType;", "encodedName", "index", "encodedValue", "name", "-deprecated_size", "value", "writeOrCountBytes", "sink", "Lru/elementcraft/commons/__libraries__/okio/BufferedSink;", "countBytes", "", "writeTo", "", "Builder", "Companion", "okhttp" })
public final class FormBody extends RequestBody
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final List<String> encodedNames;
    @NotNull
    private final List<String> encodedValues;
    @NotNull
    private static final MediaType CONTENT_TYPE;
    
    public FormBody(@NotNull final List<String> encodedNames, @NotNull final List<String> encodedValues) {
        Intrinsics.checkNotNullParameter(encodedNames, "encodedNames");
        Intrinsics.checkNotNullParameter(encodedValues, "encodedValues");
        this.encodedNames = Util.toImmutableList((List<? extends String>)encodedNames);
        this.encodedValues = Util.toImmutableList((List<? extends String>)encodedValues);
    }
    
    @JvmName(name = "size")
    public final int size() {
        return this.encodedNames.size();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_size")
    @java.lang.Deprecated
    public final int -deprecated_size() {
        return this.size();
    }
    
    @NotNull
    public final String encodedName(final int index) {
        return this.encodedNames.get(index);
    }
    
    @NotNull
    public final String name(final int index) {
        return HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, this.encodedName(index), 0, 0, true, 3, null);
    }
    
    @NotNull
    public final String encodedValue(final int index) {
        return this.encodedValues.get(index);
    }
    
    @NotNull
    public final String value(final int index) {
        return HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, this.encodedValue(index), 0, 0, true, 3, null);
    }
    
    @NotNull
    @Override
    public MediaType contentType() {
        return FormBody.CONTENT_TYPE;
    }
    
    @Override
    public long contentLength() {
        return this.writeOrCountBytes(null, true);
    }
    
    @Override
    public void writeTo(@NotNull final BufferedSink sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.writeOrCountBytes(sink, false);
    }
    
    private final long writeOrCountBytes(final BufferedSink sink, final boolean countBytes) {
        long byteCount = 0L;
        Buffer buffer2;
        if (countBytes) {
            buffer2 = new Buffer();
        }
        else {
            Intrinsics.checkNotNull(sink);
            buffer2 = sink.getBuffer();
        }
        final Buffer buffer = buffer2;
        for (int i = 0; i < this.encodedNames.size(); ++i) {
            if (i > 0) {
                buffer.writeByte(38);
            }
            buffer.writeUtf8((String)this.encodedNames.get(i));
            buffer.writeByte(61);
            buffer.writeUtf8((String)this.encodedValues.get(i));
        }
        if (countBytes) {
            byteCount = buffer.size();
            buffer.clear();
        }
        return byteCount;
    }
    
    static {
        Companion = new Companion(null);
        CONTENT_TYPE = MediaType.Companion.get("application/x-www-form-urlencoded");
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007J\u0016\u0010\f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u000eR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/FormBody$Builder;", "", "charset", "Ljava/nio/charset/Charset;", "(Ljava/nio/charset/Charset;)V", "names", "", "", "values", "add", "name", "value", "addEncoded", "build", "Lru/elementcraft/commons/__libraries__/okhttp3/FormBody;", "okhttp" })
    public static final class Builder
    {
        @Nullable
        private final Charset charset;
        @NotNull
        private final List<String> names;
        @NotNull
        private final List<String> values;
        
        @JvmOverloads
        public Builder(@Nullable final Charset charset) {
            this.charset = charset;
            this.names = new ArrayList<String>();
            this.values = new ArrayList<String>();
        }
        
        @NotNull
        public final Builder add(@NotNull final String name, @NotNull final String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            final Builder $this$add_u24lambda_u240 = this;
            final int n = 0;
            $this$add_u24lambda_u240.names.add(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, $this$add_u24lambda_u240.charset, 91, null));
            $this$add_u24lambda_u240.values.add(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, value, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, $this$add_u24lambda_u240.charset, 91, null));
            return this;
        }
        
        @NotNull
        public final Builder addEncoded(@NotNull final String name, @NotNull final String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            final Builder $this$addEncoded_u24lambda_u241 = this;
            final int n = 0;
            $this$addEncoded_u24lambda_u241.names.add(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, $this$addEncoded_u24lambda_u241.charset, 83, null));
            $this$addEncoded_u24lambda_u241.values.add(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, value, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, $this$addEncoded_u24lambda_u241.charset, 83, null));
            return this;
        }
        
        @NotNull
        public final FormBody build() {
            return new FormBody(this.names, this.values);
        }
        
        @JvmOverloads
        public Builder() {
            this(null, 1, null);
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/FormBody$Companion;", "", "()V", "CONTENT_TYPE", "Lru/elementcraft/commons/__libraries__/okhttp3/MediaType;", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
