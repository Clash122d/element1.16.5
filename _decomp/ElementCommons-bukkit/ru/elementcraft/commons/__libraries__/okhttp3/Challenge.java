// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import java.nio.charset.StandardCharsets;
import java.nio.charset.Charset;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmName;
import java.util.Iterator;
import java.util.Collections;
import java.util.Locale;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\u0010\bJ\u001b\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00030\u0007H\u0007¢\u0006\u0002\b\u000eJ\r\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\b\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u000f\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b\u0015J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bR!\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00030\u00078G¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00038G¢\u0006\u0006\u001a\u0004\b\u0004\u0010\rR\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\r¨\u0006\u0019" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Challenge;", "", "scheme", "", "realm", "(Ljava/lang/String;Ljava/lang/String;)V", "authParams", "", "(Ljava/lang/String;Ljava/util/Map;)V", "()Ljava/util/Map;", "charset", "Ljava/nio/charset/Charset;", "()Ljava/nio/charset/Charset;", "()Ljava/lang/String;", "-deprecated_authParams", "-deprecated_charset", "equals", "", "other", "hashCode", "", "-deprecated_realm", "-deprecated_scheme", "toString", "withCharset", "okhttp" })
public final class Challenge
{
    @NotNull
    private final String scheme;
    @NotNull
    private final Map<String, String> authParams;
    
    public Challenge(@NotNull final String scheme, @NotNull final Map<String, String> authParams) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(authParams, "authParams");
        this.scheme = scheme;
        final Map newAuthParams = new LinkedHashMap();
        for (final Map.Entry entry : authParams.entrySet()) {
            final String key = (String)entry.getKey();
            final String value = (String)entry.getValue();
            final String s = key;
            String lowerCase;
            if (s != null) {
                final String s2 = s;
                final Locale us = Locale.US;
                Intrinsics.checkNotNullExpressionValue(us, "US");
                Intrinsics.checkNotNullExpressionValue(lowerCase = s2.toLowerCase(us), "this as java.lang.String).toLowerCase(locale)");
            }
            else {
                lowerCase = null;
            }
            final String newKey = lowerCase;
            newAuthParams.put(newKey, value);
        }
        final Map<String, String> unmodifiableMap = Collections.unmodifiableMap((Map<? extends String, ? extends String>)newAuthParams);
        Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.authParams = unmodifiableMap;
    }
    
    @JvmName(name = "scheme")
    @NotNull
    public final String scheme() {
        return this.scheme;
    }
    
    @JvmName(name = "authParams")
    @NotNull
    public final Map<String, String> authParams() {
        return this.authParams;
    }
    
    @JvmName(name = "realm")
    @Nullable
    public final String realm() {
        return this.authParams.get("realm");
    }
    
    @JvmName(name = "charset")
    @NotNull
    public final Charset charset() {
        final String charset = this.authParams.get("charset");
        if (charset != null) {
            try {
                final Charset forName = Charset.forName(charset);
                Intrinsics.checkNotNullExpressionValue(forName, "forName(charset)");
                return forName;
            }
            catch (final Exception ex) {}
        }
        final Charset iso_8859_1 = StandardCharsets.ISO_8859_1;
        Intrinsics.checkNotNullExpressionValue(iso_8859_1, "ISO_8859_1");
        return iso_8859_1;
    }
    
    public Challenge(@NotNull final String scheme, @NotNull final String realm) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(realm, "realm");
        final Map<String, String> singletonMap = Collections.singletonMap("realm", realm);
        Intrinsics.checkNotNullExpressionValue(singletonMap, "singletonMap(\"realm\", realm)");
        this(scheme, singletonMap);
    }
    
    @NotNull
    public final Challenge withCharset(@NotNull final Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        final Map<String, String> mutableMap;
        final Map authParams = mutableMap = MapsKt__MapsKt.toMutableMap((Map<? extends String, ? extends String>)this.authParams);
        final String s = "charset";
        final String name = charset.name();
        Intrinsics.checkNotNullExpressionValue(name, "charset.name()");
        mutableMap.put(s, name);
        return new Challenge(this.scheme, authParams);
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "scheme", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_scheme")
    @NotNull
    @java.lang.Deprecated
    public final String -deprecated_scheme() {
        return this.scheme;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "authParams", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_authParams")
    @NotNull
    @java.lang.Deprecated
    public final Map<String, String> -deprecated_authParams() {
        return this.authParams;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "realm", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_realm")
    @Nullable
    @java.lang.Deprecated
    public final String -deprecated_realm() {
        return this.realm();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "charset", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_charset")
    @NotNull
    @java.lang.Deprecated
    public final Charset -deprecated_charset() {
        return this.charset();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof Challenge && Intrinsics.areEqual(((Challenge)other).scheme, this.scheme) && Intrinsics.areEqual(((Challenge)other).authParams, this.authParams);
    }
    
    @Override
    public int hashCode() {
        int result = 29;
        result = 31 * result + this.scheme.hashCode();
        result = 31 * result + this.authParams.hashCode();
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.scheme + " authParams=" + this.authParams;
    }
}
