// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.HttpMethod;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import kotlin.jvm.JvmOverloads;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import java.util.List;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001*BA\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0016\u0010\n\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\u0010\rJ\u000f\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\b\u001bJ\r\u0010\u000f\u001a\u00020\u0010H\u0007¢\u0006\u0002\b\u001cJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020\u0005J\r\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\u001fJ\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050 2\u0006\u0010\u001e\u001a\u00020\u0005J\r\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\b!J\u0006\u0010\"\u001a\u00020#J\b\u0010$\u001a\u0004\u0018\u00010\u0001J#\u0010$\u001a\u0004\u0018\u0001H%\"\u0004\b\u0000\u0010%2\u000e\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u0002H%0\f¢\u0006\u0002\u0010'J\b\u0010(\u001a\u00020\u0005H\u0016J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b)R\u0015\u0010\b\u001a\u0004\u0018\u00010\t8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011R\u0013\u0010\u0006\u001a\u00020\u00078\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u00020\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0017R$\u0010\n\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f\u0012\u0004\u0012\u00020\u00010\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u001a¨\u0006+" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "", "url", "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;", "method", "", "headers", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "body", "Lru/elementcraft/commons/__libraries__/okhttp3/RequestBody;", "tags", "", "Ljava/lang/Class;", "(Lokhttp3/HttpUrl;Ljava/lang/String;Lokhttp3/Headers;Lokhttp3/RequestBody;Ljava/util/Map;)V", "()Lokhttp3/RequestBody;", "cacheControl", "Lru/elementcraft/commons/__libraries__/okhttp3/CacheControl;", "()Lokhttp3/CacheControl;", "()Lokhttp3/Headers;", "isHttps", "", "()Z", "lazyCacheControl", "()Ljava/lang/String;", "getTags$okhttp", "()Ljava/util/Map;", "()Lokhttp3/HttpUrl;", "-deprecated_body", "-deprecated_cacheControl", "header", "name", "-deprecated_headers", "", "-deprecated_method", "newBuilder", "Lru/elementcraft/commons/__libraries__/okhttp3/Request$Builder;", "tag", "T", "type", "(Ljava/lang/Class;)Ljava/lang/Object;", "toString", "-deprecated_url", "Builder", "okhttp" })
@SourceDebugExtension({ "SMAP\nRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Request.kt\nokhttp3/Request\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,298:1\n1864#2,3:299\n*S KotlinDebug\n*F\n+ 1 Request.kt\nokhttp3/Request\n*L\n119#1:299,3\n*E\n" })
public final class Request
{
    @NotNull
    private final HttpUrl url;
    @NotNull
    private final String method;
    @NotNull
    private final Headers headers;
    @Nullable
    private final RequestBody body;
    @NotNull
    private final Map<Class<?>, Object> tags;
    @Nullable
    private CacheControl lazyCacheControl;
    
    public Request(@NotNull final HttpUrl url, @NotNull final String method, @NotNull final Headers headers, @Nullable final RequestBody body, @NotNull final Map<Class<?>, ?> tags) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.url = url;
        this.method = method;
        this.headers = headers;
        this.body = body;
        this.tags = (Map<Class<?>, Object>)tags;
    }
    
    @JvmName(name = "url")
    @NotNull
    public final HttpUrl url() {
        return this.url;
    }
    
    @JvmName(name = "method")
    @NotNull
    public final String method() {
        return this.method;
    }
    
    @JvmName(name = "headers")
    @NotNull
    public final Headers headers() {
        return this.headers;
    }
    
    @JvmName(name = "body")
    @Nullable
    public final RequestBody body() {
        return this.body;
    }
    
    @NotNull
    public final Map<Class<?>, Object> getTags$okhttp() {
        return this.tags;
    }
    
    public final boolean isHttps() {
        return this.url.isHttps();
    }
    
    @Nullable
    public final String header(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.headers.get(name);
    }
    
    @NotNull
    public final List<String> headers(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.headers.values(name);
    }
    
    @Nullable
    public final Object tag() {
        return this.tag((Class<?>)Object.class);
    }
    
    @Nullable
    public final <T> T tag(@NotNull final Class<? extends T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (T)type.cast(this.tags.get(type));
    }
    
    @NotNull
    public final Builder newBuilder() {
        return new Builder(this);
    }
    
    @JvmName(name = "cacheControl")
    @NotNull
    public final CacheControl cacheControl() {
        CacheControl result = this.lazyCacheControl;
        if (result == null) {
            result = CacheControl.Companion.parse(this.headers);
            this.lazyCacheControl = result;
        }
        return result;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "url", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_url")
    @NotNull
    @java.lang.Deprecated
    public final HttpUrl -deprecated_url() {
        return this.url;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "method", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_method")
    @NotNull
    @java.lang.Deprecated
    public final String -deprecated_method() {
        return this.method;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "headers", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_headers")
    @NotNull
    @java.lang.Deprecated
    public final Headers -deprecated_headers() {
        return this.headers;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "body", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_body")
    @Nullable
    @java.lang.Deprecated
    public final RequestBody -deprecated_body() {
        return this.body;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "cacheControl", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_cacheControl")
    @NotNull
    @java.lang.Deprecated
    public final CacheControl -deprecated_cacheControl() {
        return this.cacheControl();
    }
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder $this$toString_u24lambda_u241;
        final StringBuilder sb = $this$toString_u24lambda_u241 = new StringBuilder();
        final int n = 0;
        $this$toString_u24lambda_u241.append("Request{method=");
        $this$toString_u24lambda_u241.append(this.method);
        $this$toString_u24lambda_u241.append(", url=");
        $this$toString_u24lambda_u241.append(this.url);
        if (this.headers.size() != 0) {
            $this$toString_u24lambda_u241.append(", headers=[");
            final Iterable $this$forEachIndexed$iv = this.headers;
            final int $i$f$forEachIndexed = 0;
            int index$iv = 0;
            for (final Object item$iv : $this$forEachIndexed$iv) {
                final int n2 = index$iv++;
                if (n2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final int n3 = n2;
                final Pair pair = (Pair)item$iv;
                final int index = n3;
                final int n4 = 0;
                final String name = (String)pair.component1();
                final String value = (String)pair.component2();
                if (index > 0) {
                    $this$toString_u24lambda_u241.append(", ");
                }
                $this$toString_u24lambda_u241.append(name);
                $this$toString_u24lambda_u241.append(':');
                $this$toString_u24lambda_u241.append(value);
            }
            $this$toString_u24lambda_u241.append(']');
        }
        if (!this.tags.isEmpty()) {
            $this$toString_u24lambda_u241.append(", tags=");
            $this$toString_u24lambda_u241.append(this.tags);
        }
        $this$toString_u24lambda_u241.append('}');
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013H\u0016J\b\u0010(\u001a\u00020\u0004H\u0016J\u0010\u0010)\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*H\u0016J\u0014\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0017J\b\u0010,\u001a\u00020\u0000H\u0016J\b\u0010-\u001a\u00020\u0000H\u0016J\u0018\u0010.\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013H\u0016J\u0010\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020/H\u0016J\u001a\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u00100\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u00101\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u00102\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u00103\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0013H\u0016J-\u00104\u001a\u00020\u0000\"\u0004\b\u0000\u001052\u000e\u00106\u001a\n\u0012\u0006\b\u0000\u0012\u0002H50\u001a2\b\u00104\u001a\u0004\u0018\u0001H5H\u0016¢\u0006\u0002\u00107J\u0012\u00104\u001a\u00020\u00002\b\u00104\u001a\u0004\u0018\u00010\u0001H\u0016J\u0010\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u000208H\u0016J\u0010\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0013H\u0016J\u0010\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0018\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a\u0012\u0004\u0012\u00020\u00010\u0019X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00069" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Request$Builder;", "", "()V", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "(Lokhttp3/Request;)V", "body", "Lru/elementcraft/commons/__libraries__/okhttp3/RequestBody;", "getBody$okhttp", "()Lokhttp3/RequestBody;", "setBody$okhttp", "(Lokhttp3/RequestBody;)V", "headers", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers$Builder;", "getHeaders$okhttp", "()Lokhttp3/Headers$Builder;", "setHeaders$okhttp", "(Lokhttp3/Headers$Builder;)V", "method", "", "getMethod$okhttp", "()Ljava/lang/String;", "setMethod$okhttp", "(Ljava/lang/String;)V", "tags", "", "Ljava/lang/Class;", "getTags$okhttp", "()Ljava/util/Map;", "setTags$okhttp", "(Ljava/util/Map;)V", "url", "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;", "getUrl$okhttp", "()Lokhttp3/HttpUrl;", "setUrl$okhttp", "(Lokhttp3/HttpUrl;)V", "addHeader", "name", "value", "build", "cacheControl", "Lru/elementcraft/commons/__libraries__/okhttp3/CacheControl;", "delete", "get", "head", "header", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "patch", "post", "put", "removeHeader", "tag", "T", "type", "(Ljava/lang/Class;Ljava/lang/Object;)Lokhttp3/Request$Builder;", "Ljava/net/URL;", "okhttp" })
    @SourceDebugExtension({ "SMAP\nRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Request.kt\nokhttp3/Request$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,298:1\n1#2:299\n*E\n" })
    public static class Builder
    {
        @Nullable
        private HttpUrl url;
        @NotNull
        private String method;
        @NotNull
        private Headers.Builder headers;
        @Nullable
        private RequestBody body;
        @NotNull
        private Map<Class<?>, Object> tags;
        
        @Nullable
        public final HttpUrl getUrl$okhttp() {
            return this.url;
        }
        
        public final void setUrl$okhttp(@Nullable final HttpUrl <set-?>) {
            this.url = <set-?>;
        }
        
        @NotNull
        public final String getMethod$okhttp() {
            return this.method;
        }
        
        public final void setMethod$okhttp(@NotNull final String <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.method = <set-?>;
        }
        
        @NotNull
        public final Headers.Builder getHeaders$okhttp() {
            return this.headers;
        }
        
        public final void setHeaders$okhttp(@NotNull final Headers.Builder <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.headers = <set-?>;
        }
        
        @Nullable
        public final RequestBody getBody$okhttp() {
            return this.body;
        }
        
        public final void setBody$okhttp(@Nullable final RequestBody <set-?>) {
            this.body = <set-?>;
        }
        
        @NotNull
        public final Map<Class<?>, Object> getTags$okhttp() {
            return this.tags;
        }
        
        public final void setTags$okhttp(@NotNull final Map<Class<?>, Object> <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.tags = <set-?>;
        }
        
        public Builder() {
            this.tags = new LinkedHashMap<Class<?>, Object>();
            this.method = "GET";
            this.headers = new Headers.Builder();
        }
        
        public Builder(@NotNull final Request request) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.tags = new LinkedHashMap<Class<?>, Object>();
            this.url = request.url();
            this.method = request.method();
            this.body = request.body();
            this.tags = (request.getTags$okhttp().isEmpty() ? new LinkedHashMap<Class<?>, Object>() : MapsKt__MapsKt.toMutableMap((Map<? extends Class<?>, ?>)request.getTags$okhttp()));
            this.headers = request.headers().newBuilder();
        }
        
        @NotNull
        public Builder url(@NotNull final HttpUrl url) {
            Intrinsics.checkNotNullParameter(url, "url");
            final Builder $this$url_u24lambda_u240 = this;
            final int n = 0;
            $this$url_u24lambda_u240.url = url;
            return this;
        }
        
        @NotNull
        public Builder url(@NotNull final String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            String s;
            if (StringsKt__StringsJVMKt.startsWith(url, "ws:", true)) {
                final StringBuilder append = new StringBuilder().append("http:");
                final String substring = url.substring(3);
                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                s = append.append(substring).toString();
            }
            else if (StringsKt__StringsJVMKt.startsWith(url, "wss:", true)) {
                final StringBuilder append2 = new StringBuilder().append("https:");
                final String substring2 = url.substring(4);
                Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String).substring(startIndex)");
                s = append2.append(substring2).toString();
            }
            else {
                s = url;
            }
            final String finalUrl = s;
            return this.url(HttpUrl.Companion.get(finalUrl));
        }
        
        @NotNull
        public Builder url(@NotNull final URL url) {
            Intrinsics.checkNotNullParameter(url, "url");
            final HttpUrl.Companion companion = HttpUrl.Companion;
            final String string = url.toString();
            Intrinsics.checkNotNullExpressionValue(string, "url.toString()");
            return this.url(companion.get(string));
        }
        
        @NotNull
        public Builder header(@NotNull final String name, @NotNull final String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            final Builder $this$header_u24lambda_u241 = this;
            final int n = 0;
            $this$header_u24lambda_u241.headers.set(name, value);
            return this;
        }
        
        @NotNull
        public Builder addHeader(@NotNull final String name, @NotNull final String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            final Builder $this$addHeader_u24lambda_u242 = this;
            final int n = 0;
            $this$addHeader_u24lambda_u242.headers.add(name, value);
            return this;
        }
        
        @NotNull
        public Builder removeHeader(@NotNull final String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            final Builder $this$removeHeader_u24lambda_u243 = this;
            final int n = 0;
            $this$removeHeader_u24lambda_u243.headers.removeAll(name);
            return this;
        }
        
        @NotNull
        public Builder headers(@NotNull final Headers headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            final Builder $this$headers_u24lambda_u244 = this;
            final int n = 0;
            $this$headers_u24lambda_u244.headers = headers.newBuilder();
            return this;
        }
        
        @NotNull
        public Builder cacheControl(@NotNull final CacheControl cacheControl) {
            Intrinsics.checkNotNullParameter(cacheControl, "cacheControl");
            final String value = cacheControl.toString();
            return (value.length() == 0) ? this.removeHeader("Cache-Control") : this.header("Cache-Control", value);
        }
        
        @NotNull
        public Builder get() {
            return this.method("GET", null);
        }
        
        @NotNull
        public Builder head() {
            return this.method("HEAD", null);
        }
        
        @NotNull
        public Builder post(@NotNull final RequestBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            return this.method("POST", body);
        }
        
        @JvmOverloads
        @NotNull
        public Builder delete(@Nullable final RequestBody body) {
            return this.method("DELETE", body);
        }
        
        public static /* synthetic */ Builder delete$default(final Builder builder, RequestBody empty_REQUEST, final int n, final Object o) {
            if (o != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
            }
            if ((n & 0x1) != 0x0) {
                empty_REQUEST = Util.EMPTY_REQUEST;
            }
            return builder.delete(empty_REQUEST);
        }
        
        @NotNull
        public Builder put(@NotNull final RequestBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            return this.method("PUT", body);
        }
        
        @NotNull
        public Builder patch(@NotNull final RequestBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            return this.method("PATCH", body);
        }
        
        @NotNull
        public Builder method(@NotNull final String method, @Nullable final RequestBody body) {
            Intrinsics.checkNotNullParameter(method, "method");
            final Builder $this$method_u24lambda_u248 = this;
            final int n = 0;
            if (method.length() <= 0) {
                final int n2 = 0;
                throw new IllegalArgumentException("method.isEmpty() == true".toString());
            }
            if (body == null) {
                if (HttpMethod.requiresRequestBody(method)) {
                    final int n3 = 0;
                    throw new IllegalArgumentException(("method " + method + " must have a request body.").toString());
                }
            }
            else if (!HttpMethod.permitsRequestBody(method)) {
                final int n4 = 0;
                throw new IllegalArgumentException(("method " + method + " must not have a request body.").toString());
            }
            $this$method_u24lambda_u248.method = method;
            $this$method_u24lambda_u248.body = body;
            return this;
        }
        
        @NotNull
        public Builder tag(@Nullable final Object tag) {
            return this.tag(Object.class, tag);
        }
        
        @NotNull
        public <T> Builder tag(@NotNull final Class<? super T> type, @Nullable final T tag) {
            Intrinsics.checkNotNullParameter(type, "type");
            final Builder $this$tag_u24lambda_u249 = this;
            final int n = 0;
            if (tag == null) {
                $this$tag_u24lambda_u249.tags.remove(type);
            }
            else {
                if ($this$tag_u24lambda_u249.tags.isEmpty()) {
                    $this$tag_u24lambda_u249.tags = new LinkedHashMap<Class<?>, Object>();
                }
                final Map<Class<?>, Object> tags = $this$tag_u24lambda_u249.tags;
                final T cast = type.cast(tag);
                Intrinsics.checkNotNull(cast);
                tags.put(type, cast);
            }
            return this;
        }
        
        @NotNull
        public Request build() {
            final HttpUrl url = this.url;
            if (url == null) {
                final int n = 0;
                throw new IllegalStateException("url == null".toString());
            }
            return new Request(url, this.method, this.headers.build(), this.body, Util.toImmutableMap((Map<Class<?>, ?>)this.tags));
        }
        
        @JvmOverloads
        @NotNull
        public final Builder delete() {
            return delete$default(this, null, 1, null);
        }
    }
}
