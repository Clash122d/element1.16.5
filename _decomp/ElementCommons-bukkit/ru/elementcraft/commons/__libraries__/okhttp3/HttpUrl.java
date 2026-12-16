// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import kotlin.internal.ProgressionUtilKt;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.HostnamesKt;
import java.nio.charset.Charset;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.ranges.IntProgression;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.net.URISyntaxException;
import kotlin.text.Regex;
import java.net.URI;
import java.net.MalformedURLException;
import java.net.URL;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 J2\u00020\u0001:\u0002IJBa\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b!J\r\u0010\u0011\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\"J\r\u0010\u0012\u001a\u00020\u0003H\u0007¢\u0006\u0002\b#J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0007¢\u0006\u0002\b$J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b%J\r\u0010\u0016\u001a\u00020\u0003H\u0007¢\u0006\u0002\b&J\u0013\u0010'\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u000f\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b)J\b\u0010*\u001a\u00020\bH\u0016J\r\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0002\b+J\u0006\u0010,\u001a\u00020-J\u0010\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020\u0003J\r\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0002\b/J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0007¢\u0006\u0002\b0J\r\u0010\u001a\u001a\u00020\bH\u0007¢\u0006\u0002\b1J\r\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\b2J\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b3J\u0010\u00104\u001a\u0004\u0018\u00010\u00032\u0006\u00105\u001a\u00020\u0003J\u000e\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\bJ\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u0007¢\u0006\u0002\b8J\u0010\u00109\u001a\u0004\u0018\u00010\u00032\u0006\u00107\u001a\u00020\bJ\u0016\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\n2\u0006\u00105\u001a\u00020\u0003J\r\u0010 \u001a\u00020\bH\u0007¢\u0006\u0002\b;J\u0006\u0010<\u001a\u00020\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u00002\u0006\u0010.\u001a\u00020\u0003J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b>J\b\u0010?\u001a\u00020\u0003H\u0016J\r\u0010@\u001a\u00020AH\u0007¢\u0006\u0002\bBJ\r\u0010C\u001a\u00020DH\u0007¢\u0006\u0002\b\rJ\b\u0010E\u001a\u0004\u0018\u00010\u0003J\r\u0010B\u001a\u00020AH\u0007¢\u0006\u0002\bFJ\r\u0010\r\u001a\u00020DH\u0007¢\u0006\u0002\bGJ\r\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\bHR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00038G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\n8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00038G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0016\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010R\u0015\u0010\f\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0010R\u0013\u0010\u0006\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0019R\u0013\u0010\u0005\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0010R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014R\u0011\u0010\u001a\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u00020\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00038G¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010R\u0018\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001fR\u0011\u0010 \u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b \u0010\u001bR\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010¨\u0006K" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;", "", "scheme", "", "username", "password", "host", "port", "", "pathSegments", "", "queryNamesAndValues", "fragment", "url", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "encodedFragment", "()Ljava/lang/String;", "encodedPassword", "encodedPath", "encodedPathSegments", "()Ljava/util/List;", "encodedQuery", "encodedUsername", "isHttps", "", "()Z", "pathSize", "()I", "query", "queryParameterNames", "", "()Ljava/util/Set;", "querySize", "-deprecated_encodedFragment", "-deprecated_encodedPassword", "-deprecated_encodedPath", "-deprecated_encodedPathSegments", "-deprecated_encodedQuery", "-deprecated_encodedUsername", "equals", "other", "-deprecated_fragment", "hashCode", "-deprecated_host", "newBuilder", "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Builder;", "link", "-deprecated_password", "-deprecated_pathSegments", "-deprecated_pathSize", "-deprecated_port", "-deprecated_query", "queryParameter", "name", "queryParameterName", "index", "-deprecated_queryParameterNames", "queryParameterValue", "queryParameterValues", "-deprecated_querySize", "redact", "resolve", "-deprecated_scheme", "toString", "toUri", "Ljava/net/URI;", "uri", "toUrl", "Ljava/net/URL;", "topPrivateDomain", "-deprecated_uri", "-deprecated_url", "-deprecated_username", "Builder", "Companion", "okhttp" })
public final class HttpUrl
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String scheme;
    @NotNull
    private final String username;
    @NotNull
    private final String password;
    @NotNull
    private final String host;
    private final int port;
    @NotNull
    private final List<String> pathSegments;
    @Nullable
    private final List<String> queryNamesAndValues;
    @Nullable
    private final String fragment;
    @NotNull
    private final String url;
    private final boolean isHttps;
    @NotNull
    private static final char[] HEX_DIGITS;
    @NotNull
    public static final String USERNAME_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    @NotNull
    public static final String PASSWORD_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    @NotNull
    public static final String PATH_SEGMENT_ENCODE_SET = " \"<>^`{}|/\\?#";
    @NotNull
    public static final String PATH_SEGMENT_ENCODE_SET_URI = "[]";
    @NotNull
    public static final String QUERY_ENCODE_SET = " \"'<>#";
    @NotNull
    public static final String QUERY_COMPONENT_REENCODE_SET = " \"'<>#&=";
    @NotNull
    public static final String QUERY_COMPONENT_ENCODE_SET = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";
    @NotNull
    public static final String QUERY_COMPONENT_ENCODE_SET_URI = "\\^`{|}";
    @NotNull
    public static final String FORM_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#&!$(),~";
    @NotNull
    public static final String FRAGMENT_ENCODE_SET = "";
    @NotNull
    public static final String FRAGMENT_ENCODE_SET_URI = " \"#<>\\^`{|}";
    
    public HttpUrl(@NotNull final String scheme, @NotNull final String username, @NotNull final String password, @NotNull final String host, final int port, @NotNull final List<String> pathSegments, @Nullable final List<String> queryNamesAndValues, @Nullable final String fragment, @NotNull final String url) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        Intrinsics.checkNotNullParameter(url, "url");
        this.scheme = scheme;
        this.username = username;
        this.password = password;
        this.host = host;
        this.port = port;
        this.pathSegments = pathSegments;
        this.queryNamesAndValues = queryNamesAndValues;
        this.fragment = fragment;
        this.url = url;
        this.isHttps = Intrinsics.areEqual(this.scheme, "https");
    }
    
    @JvmName(name = "scheme")
    @NotNull
    public final String scheme() {
        return this.scheme;
    }
    
    @JvmName(name = "username")
    @NotNull
    public final String username() {
        return this.username;
    }
    
    @JvmName(name = "password")
    @NotNull
    public final String password() {
        return this.password;
    }
    
    @JvmName(name = "host")
    @NotNull
    public final String host() {
        return this.host;
    }
    
    @JvmName(name = "port")
    public final int port() {
        return this.port;
    }
    
    @JvmName(name = "pathSegments")
    @NotNull
    public final List<String> pathSegments() {
        return this.pathSegments;
    }
    
    @JvmName(name = "fragment")
    @Nullable
    public final String fragment() {
        return this.fragment;
    }
    
    public final boolean isHttps() {
        return this.isHttps;
    }
    
    @JvmName(name = "url")
    @NotNull
    public final URL url() {
        try {
            return new URL(this.url);
        }
        catch (final MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }
    
    @JvmName(name = "uri")
    @NotNull
    public final URI uri() {
        final String uri = this.newBuilder().reencodeForUri$okhttp().toString();
        URI uri2;
        try {
            uri2 = new URI(uri);
        }
        catch (final URISyntaxException e) {
            URI create;
            try {
                final String stripped = new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(uri, "");
                create = URI.create(stripped);
            }
            catch (final Exception e2) {
                throw new RuntimeException(e);
            }
            final URI value = create;
            Intrinsics.checkNotNullExpressionValue(value, "{\n      // Unlikely edge\u2026Unexpected!\n      }\n    }");
            uri2 = value;
        }
        return uri2;
    }
    
    @JvmName(name = "encodedUsername")
    @NotNull
    public final String encodedUsername() {
        if (this.username.length() == 0) {
            return "";
        }
        final int usernameStart = this.scheme.length() + 3;
        final int usernameEnd = Util.delimiterOffset(this.url, ":@", usernameStart, this.url.length());
        final String substring = this.url.substring(usernameStart, usernameEnd);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
        return substring;
    }
    
    @JvmName(name = "encodedPassword")
    @NotNull
    public final String encodedPassword() {
        if (this.password.length() == 0) {
            return "";
        }
        final int passwordStart = StringsKt__StringsKt.indexOf$default(this.url, ':', this.scheme.length() + 3, false, 4, null) + 1;
        final int passwordEnd = StringsKt__StringsKt.indexOf$default(this.url, '@', 0, false, 6, null);
        final String substring = this.url.substring(passwordStart, passwordEnd);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
        return substring;
    }
    
    @JvmName(name = "pathSize")
    public final int pathSize() {
        return this.pathSegments.size();
    }
    
    @JvmName(name = "encodedPath")
    @NotNull
    public final String encodedPath() {
        final int pathStart = StringsKt__StringsKt.indexOf$default(this.url, '/', this.scheme.length() + 3, false, 4, null);
        final int pathEnd = Util.delimiterOffset(this.url, "?#", pathStart, this.url.length());
        final String substring = this.url.substring(pathStart, pathEnd);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
        return substring;
    }
    
    @JvmName(name = "encodedPathSegments")
    @NotNull
    public final List<String> encodedPathSegments() {
        final int pathStart = StringsKt__StringsKt.indexOf$default(this.url, '/', this.scheme.length() + 3, false, 4, null);
        final int pathEnd = Util.delimiterOffset(this.url, "?#", pathStart, this.url.length());
        final List result = new ArrayList();
        int segmentEnd;
        for (int i = pathStart; i < pathEnd; i = segmentEnd) {
            ++i;
            segmentEnd = Util.delimiterOffset(this.url, '/', i, pathEnd);
            final List list = result;
            final String substring = this.url.substring(i, segmentEnd);
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            list.add(substring);
        }
        return result;
    }
    
    @JvmName(name = "encodedQuery")
    @Nullable
    public final String encodedQuery() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        final int queryStart = StringsKt__StringsKt.indexOf$default(this.url, '?', 0, false, 6, null) + 1;
        final int queryEnd = Util.delimiterOffset(this.url, '#', queryStart, this.url.length());
        final String substring = this.url.substring(queryStart, queryEnd);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
        return substring;
    }
    
    @JvmName(name = "query")
    @Nullable
    public final String query() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        final StringBuilder result = new StringBuilder();
        HttpUrl.Companion.toQueryString$okhttp(this.queryNamesAndValues, result);
        return result.toString();
    }
    
    @JvmName(name = "querySize")
    public final int querySize() {
        return (this.queryNamesAndValues != null) ? (this.queryNamesAndValues.size() / 2) : 0;
    }
    
    @Nullable
    public final String queryParameter(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.queryNamesAndValues == null) {
            return null;
        }
        final IntProgression step = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, this.queryNamesAndValues.size()), 2);
        int i = step.getFirst();
        final int last = step.getLast();
        final int step2 = step.getStep();
        if ((step2 > 0 && i <= last) || (step2 < 0 && last <= i)) {
            while (!Intrinsics.areEqual(name, this.queryNamesAndValues.get(i))) {
                if (i == last) {
                    return null;
                }
                i += step2;
            }
            return this.queryNamesAndValues.get(i + 1);
        }
        return null;
    }
    
    @JvmName(name = "queryParameterNames")
    @NotNull
    public final Set<String> queryParameterNames() {
        if (this.queryNamesAndValues == null) {
            return SetsKt__SetsKt.emptySet();
        }
        final LinkedHashSet result = new LinkedHashSet();
        final IntProgression step = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, this.queryNamesAndValues.size()), 2);
        int i = step.getFirst();
        final int last = step.getLast();
        final int step2 = step.getStep();
        if ((step2 > 0 && i <= last) || (step2 < 0 && last <= i)) {
            while (true) {
                final LinkedHashSet set = result;
                final String value = this.queryNamesAndValues.get(i);
                Intrinsics.checkNotNull(value);
                set.add(value);
                if (i == last) {
                    break;
                }
                i += step2;
            }
        }
        final Set<Object> unmodifiableSet = (Set<Object>)Collections.unmodifiableSet((Set<? extends String>)result);
        Intrinsics.checkNotNullExpressionValue(unmodifiableSet, "unmodifiableSet(result)");
        return (Set<String>)unmodifiableSet;
    }
    
    @NotNull
    public final List<String> queryParameterValues(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.queryNamesAndValues == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        final List result = new ArrayList();
        final IntProgression step = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, this.queryNamesAndValues.size()), 2);
        int i = step.getFirst();
        final int last = step.getLast();
        final int step2 = step.getStep();
        if ((step2 > 0 && i <= last) || (step2 < 0 && last <= i)) {
            while (true) {
                if (Intrinsics.areEqual(name, this.queryNamesAndValues.get(i))) {
                    result.add(this.queryNamesAndValues.get(i + 1));
                }
                if (i == last) {
                    break;
                }
                i += step2;
            }
        }
        final List<Object> unmodifiableList = (List<Object>)Collections.unmodifiableList((List<? extends String>)result);
        Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(result)");
        return (List<String>)unmodifiableList;
    }
    
    @NotNull
    public final String queryParameterName(final int index) {
        if (this.queryNamesAndValues == null) {
            throw new IndexOutOfBoundsException();
        }
        final String value = this.queryNamesAndValues.get(index * 2);
        Intrinsics.checkNotNull(value);
        return value;
    }
    
    @Nullable
    public final String queryParameterValue(final int index) {
        if (this.queryNamesAndValues == null) {
            throw new IndexOutOfBoundsException();
        }
        return this.queryNamesAndValues.get(index * 2 + 1);
    }
    
    @JvmName(name = "encodedFragment")
    @Nullable
    public final String encodedFragment() {
        if (this.fragment == null) {
            return null;
        }
        final int fragmentStart = StringsKt__StringsKt.indexOf$default(this.url, '#', 0, false, 6, null) + 1;
        final String substring = this.url.substring(fragmentStart);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
        return substring;
    }
    
    @NotNull
    public final String redact() {
        final Builder builder = this.newBuilder("/...");
        Intrinsics.checkNotNull(builder);
        return builder.username("").password("").build().toString();
    }
    
    @Nullable
    public final HttpUrl resolve(@NotNull final String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        final Builder builder = this.newBuilder(link);
        return (builder != null) ? builder.build() : null;
    }
    
    @NotNull
    public final Builder newBuilder() {
        final Builder result = new Builder();
        result.setScheme$okhttp(this.scheme);
        result.setEncodedUsername$okhttp(this.encodedUsername());
        result.setEncodedPassword$okhttp(this.encodedPassword());
        result.setHost$okhttp(this.host);
        result.setPort$okhttp((this.port != HttpUrl.Companion.defaultPort(this.scheme)) ? this.port : -1);
        result.getEncodedPathSegments$okhttp().clear();
        result.getEncodedPathSegments$okhttp().addAll(this.encodedPathSegments());
        result.encodedQuery(this.encodedQuery());
        result.setEncodedFragment$okhttp(this.encodedFragment());
        return result;
    }
    
    @Nullable
    public final Builder newBuilder(@NotNull final String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        Builder parse$okhttp;
        try {
            parse$okhttp = new Builder().parse$okhttp(this, link);
        }
        catch (final IllegalArgumentException _) {
            parse$okhttp = null;
        }
        return parse$okhttp;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof HttpUrl && Intrinsics.areEqual(((HttpUrl)other).url, this.url);
    }
    
    @Override
    public int hashCode() {
        return this.url.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.url;
    }
    
    @Nullable
    public final String topPrivateDomain() {
        return Util.canParseAsIpAddress(this.host) ? null : PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(this.host);
    }
    
    @Deprecated(message = "moved to toUrl()", replaceWith = @ReplaceWith(expression = "toUrl()", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_url")
    @NotNull
    @java.lang.Deprecated
    public final URL -deprecated_url() {
        return this.url();
    }
    
    @Deprecated(message = "moved to toUri()", replaceWith = @ReplaceWith(expression = "toUri()", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_uri")
    @NotNull
    @java.lang.Deprecated
    public final URI -deprecated_uri() {
        return this.uri();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "scheme", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_scheme")
    @NotNull
    @java.lang.Deprecated
    public final String -deprecated_scheme() {
        return this.scheme;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedUsername", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_encodedUsername")
    @NotNull
    @java.lang.Deprecated
    public final String -deprecated_encodedUsername() {
        return this.encodedUsername();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "username", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_username")
    @NotNull
    @java.lang.Deprecated
    public final String -deprecated_username() {
        return this.username;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedPassword", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_encodedPassword")
    @NotNull
    @java.lang.Deprecated
    public final String -deprecated_encodedPassword() {
        return this.encodedPassword();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "password", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_password")
    @NotNull
    @java.lang.Deprecated
    public final String -deprecated_password() {
        return this.password;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "host", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_host")
    @NotNull
    @java.lang.Deprecated
    public final String -deprecated_host() {
        return this.host;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "port", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_port")
    @java.lang.Deprecated
    public final int -deprecated_port() {
        return this.port;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "pathSize", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_pathSize")
    @java.lang.Deprecated
    public final int -deprecated_pathSize() {
        return this.pathSize();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedPath", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_encodedPath")
    @NotNull
    @java.lang.Deprecated
    public final String -deprecated_encodedPath() {
        return this.encodedPath();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedPathSegments", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_encodedPathSegments")
    @NotNull
    @java.lang.Deprecated
    public final List<String> -deprecated_encodedPathSegments() {
        return this.encodedPathSegments();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "pathSegments", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_pathSegments")
    @NotNull
    @java.lang.Deprecated
    public final List<String> -deprecated_pathSegments() {
        return this.pathSegments;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedQuery", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_encodedQuery")
    @Nullable
    @java.lang.Deprecated
    public final String -deprecated_encodedQuery() {
        return this.encodedQuery();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "query", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_query")
    @Nullable
    @java.lang.Deprecated
    public final String -deprecated_query() {
        return this.query();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "querySize", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_querySize")
    @java.lang.Deprecated
    public final int -deprecated_querySize() {
        return this.querySize();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "queryParameterNames", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_queryParameterNames")
    @NotNull
    @java.lang.Deprecated
    public final Set<String> -deprecated_queryParameterNames() {
        return this.queryParameterNames();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedFragment", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_encodedFragment")
    @Nullable
    @java.lang.Deprecated
    public final String -deprecated_encodedFragment() {
        return this.encodedFragment();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "fragment", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_fragment")
    @Nullable
    @java.lang.Deprecated
    public final String -deprecated_fragment() {
        return this.fragment;
    }
    
    @JvmStatic
    public static final int defaultPort(@NotNull final String scheme) {
        return HttpUrl.Companion.defaultPort(scheme);
    }
    
    @JvmStatic
    @JvmName(name = "get")
    @NotNull
    public static final HttpUrl get(@NotNull final String $this$get) {
        return HttpUrl.Companion.get($this$get);
    }
    
    @JvmStatic
    @JvmName(name = "parse")
    @Nullable
    public static final HttpUrl parse(@NotNull final String $this$parse) {
        return HttpUrl.Companion.parse($this$parse);
    }
    
    @JvmStatic
    @JvmName(name = "get")
    @Nullable
    public static final HttpUrl get(@NotNull final URL $this$get) {
        return HttpUrl.Companion.get($this$get);
    }
    
    @JvmStatic
    @JvmName(name = "get")
    @Nullable
    public static final HttpUrl get(@NotNull final URI $this$get) {
        return HttpUrl.Companion.get($this$get);
    }
    
    public static final /* synthetic */ char[] access$getHEX_DIGITS$cp() {
        return HttpUrl.HEX_DIGITS;
    }
    
    static {
        Companion = new Companion(null);
        HEX_DIGITS = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F' };
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0017\u0018\u0000 V2\u00020\u0001:\u0001VB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u0004J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0004J\u0018\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0004J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0004J\u000e\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0004J\u0018\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020.H\u0002J\u0018\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u00042\b\u00101\u001a\u0004\u0018\u00010\u0004J\u0006\u00102\u001a\u000203J\b\u00104\u001a\u00020\u001bH\u0002J\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004J\u000e\u00105\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u0004J\u0010\u00106\u001a\u00020\u00002\b\u00106\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0004J\u0010\u00107\u001a\u00020\u00002\b\u00107\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0004J\u0010\u00108\u001a\u00020.2\u0006\u00109\u001a\u00020\u0004H\u0002J\u0010\u0010:\u001a\u00020.2\u0006\u00109\u001a\u00020\u0004H\u0002J\u001f\u0010;\u001a\u00020\u00002\b\u0010<\u001a\u0004\u0018\u0001032\u0006\u00109\u001a\u00020\u0004H\u0000¢\u0006\u0002\b=J\u000e\u0010>\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u0004J\b\u0010?\u001a\u00020@H\u0002J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001bJ0\u0010A\u001a\u00020@2\u0006\u00109\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020.2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u0010E\u001a\u00020\u00002\b\u0010E\u001a\u0004\u0018\u00010\u0004J\r\u0010F\u001a\u00020\u0000H\u0000¢\u0006\u0002\bGJ\u0010\u0010H\u001a\u00020@2\u0006\u0010I\u001a\u00020\u0004H\u0002J\u000e\u0010J\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0004J\u000e\u0010K\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u0004J\u000e\u0010L\u001a\u00020\u00002\u0006\u0010M\u001a\u00020\u001bJ \u0010N\u001a\u00020@2\u0006\u00109\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u001bH\u0002J\u000e\u0010 \u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0004J\u0016\u0010P\u001a\u00020\u00002\u0006\u0010M\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u0004J\u0018\u0010Q\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0004J\u0016\u0010R\u001a\u00020\u00002\u0006\u0010M\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u0004J\u0018\u0010S\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u00042\b\u00101\u001a\u0004\u0018\u00010\u0004J\b\u0010T\u001a\u00020\u0004H\u0016J\u000e\u0010U\u001a\u00020\u00002\u0006\u0010U\u001a\u00020\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000f\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0016\u0010\bR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\bR\u001a\u0010\u001a\u001a\u00020\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0006\"\u0004\b\"\u0010\b¨\u0006W" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Builder;", "", "()V", "encodedFragment", "", "getEncodedFragment$okhttp", "()Ljava/lang/String;", "setEncodedFragment$okhttp", "(Ljava/lang/String;)V", "encodedPassword", "getEncodedPassword$okhttp", "setEncodedPassword$okhttp", "encodedPathSegments", "", "getEncodedPathSegments$okhttp", "()Ljava/util/List;", "encodedQueryNamesAndValues", "getEncodedQueryNamesAndValues$okhttp", "setEncodedQueryNamesAndValues$okhttp", "(Ljava/util/List;)V", "encodedUsername", "getEncodedUsername$okhttp", "setEncodedUsername$okhttp", "host", "getHost$okhttp", "setHost$okhttp", "port", "", "getPort$okhttp", "()I", "setPort$okhttp", "(I)V", "scheme", "getScheme$okhttp", "setScheme$okhttp", "addEncodedPathSegment", "encodedPathSegment", "addEncodedPathSegments", "addEncodedQueryParameter", "encodedName", "encodedValue", "addPathSegment", "pathSegment", "addPathSegments", "pathSegments", "alreadyEncoded", "", "addQueryParameter", "name", "value", "build", "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;", "effectivePort", "encodedPath", "encodedQuery", "fragment", "isDot", "input", "isDotDot", "parse", "base", "parse$okhttp", "password", "pop", "", "push", "pos", "limit", "addTrailingSlash", "query", "reencodeForUri", "reencodeForUri$okhttp", "removeAllCanonicalQueryParameters", "canonicalName", "removeAllEncodedQueryParameters", "removeAllQueryParameters", "removePathSegment", "index", "resolvePath", "startPos", "setEncodedPathSegment", "setEncodedQueryParameter", "setPathSegment", "setQueryParameter", "toString", "username", "Companion", "okhttp" })
    @SourceDebugExtension({ "SMAP\nHttpUrl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpUrl.kt\nokhttp3/HttpUrl$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1869:1\n1#2:1870\n1549#3:1871\n1620#3,3:1872\n1549#3:1875\n1620#3,3:1876\n*S KotlinDebug\n*F\n+ 1 HttpUrl.kt\nokhttp3/HttpUrl$Builder\n*L\n1180#1:1871\n1180#1:1872,3\n1181#1:1875\n1181#1:1876,3\n*E\n" })
    public static final class Builder
    {
        @NotNull
        public static final Companion Companion;
        @Nullable
        private String scheme;
        @NotNull
        private String encodedUsername;
        @NotNull
        private String encodedPassword;
        @Nullable
        private String host;
        private int port;
        @NotNull
        private final List<String> encodedPathSegments;
        @Nullable
        private List<String> encodedQueryNamesAndValues;
        @Nullable
        private String encodedFragment;
        @NotNull
        public static final String INVALID_HOST = "Invalid URL host";
        
        public Builder() {
            this.encodedUsername = "";
            this.encodedPassword = "";
            this.port = -1;
            (this.encodedPathSegments = new ArrayList<String>()).add("");
        }
        
        @Nullable
        public final String getScheme$okhttp() {
            return this.scheme;
        }
        
        public final void setScheme$okhttp(@Nullable final String <set-?>) {
            this.scheme = <set-?>;
        }
        
        @NotNull
        public final String getEncodedUsername$okhttp() {
            return this.encodedUsername;
        }
        
        public final void setEncodedUsername$okhttp(@NotNull final String <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.encodedUsername = <set-?>;
        }
        
        @NotNull
        public final String getEncodedPassword$okhttp() {
            return this.encodedPassword;
        }
        
        public final void setEncodedPassword$okhttp(@NotNull final String <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.encodedPassword = <set-?>;
        }
        
        @Nullable
        public final String getHost$okhttp() {
            return this.host;
        }
        
        public final void setHost$okhttp(@Nullable final String <set-?>) {
            this.host = <set-?>;
        }
        
        public final int getPort$okhttp() {
            return this.port;
        }
        
        public final void setPort$okhttp(final int <set-?>) {
            this.port = <set-?>;
        }
        
        @NotNull
        public final List<String> getEncodedPathSegments$okhttp() {
            return this.encodedPathSegments;
        }
        
        @Nullable
        public final List<String> getEncodedQueryNamesAndValues$okhttp() {
            return this.encodedQueryNamesAndValues;
        }
        
        public final void setEncodedQueryNamesAndValues$okhttp(@Nullable final List<String> <set-?>) {
            this.encodedQueryNamesAndValues = <set-?>;
        }
        
        @Nullable
        public final String getEncodedFragment$okhttp() {
            return this.encodedFragment;
        }
        
        public final void setEncodedFragment$okhttp(@Nullable final String <set-?>) {
            this.encodedFragment = <set-?>;
        }
        
        @NotNull
        public final Builder scheme(@NotNull final String scheme) {
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            final Builder $this$scheme_u24lambda_u240 = this;
            final int n = 0;
            if (StringsKt__StringsJVMKt.equals(scheme, "http", true)) {
                $this$scheme_u24lambda_u240.scheme = "http";
            }
            else {
                if (!StringsKt__StringsJVMKt.equals(scheme, "https", true)) {
                    throw new IllegalArgumentException("unexpected scheme: " + scheme);
                }
                $this$scheme_u24lambda_u240.scheme = "https";
            }
            return this;
        }
        
        @NotNull
        public final Builder username(@NotNull final String username) {
            Intrinsics.checkNotNullParameter(username, "username");
            final Builder $this$username_u24lambda_u241 = this;
            final int n = 0;
            $this$username_u24lambda_u241.encodedUsername = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, username, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }
        
        @NotNull
        public final Builder encodedUsername(@NotNull final String encodedUsername) {
            Intrinsics.checkNotNullParameter(encodedUsername, "encodedUsername");
            final Builder $this$encodedUsername_u24lambda_u242 = this;
            final int n = 0;
            $this$encodedUsername_u24lambda_u242.encodedUsername = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, encodedUsername, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null);
            return this;
        }
        
        @NotNull
        public final Builder password(@NotNull final String password) {
            Intrinsics.checkNotNullParameter(password, "password");
            final Builder $this$password_u24lambda_u243 = this;
            final int n = 0;
            $this$password_u24lambda_u243.encodedPassword = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, password, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }
        
        @NotNull
        public final Builder encodedPassword(@NotNull final String encodedPassword) {
            Intrinsics.checkNotNullParameter(encodedPassword, "encodedPassword");
            final Builder $this$encodedPassword_u24lambda_u244 = this;
            final int n = 0;
            $this$encodedPassword_u24lambda_u244.encodedPassword = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, encodedPassword, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null);
            return this;
        }
        
        @NotNull
        public final Builder host(@NotNull final String host) {
            Intrinsics.checkNotNullParameter(host, "host");
            final Builder $this$host_u24lambda_u245 = this;
            final int n = 0;
            final String canonicalHost = HostnamesKt.toCanonicalHost(HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, host, 0, 0, false, 7, null));
            if (canonicalHost == null) {
                throw new IllegalArgumentException("unexpected host: " + host);
            }
            final String encoded = canonicalHost;
            $this$host_u24lambda_u245.host = encoded;
            return this;
        }
        
        @NotNull
        public final Builder port(final int port) {
            final Builder $this$port_u24lambda_u247 = this;
            final int n = 0;
            if (1 > port || port >= 65536) {
                final int n2 = 0;
                throw new IllegalArgumentException(("unexpected port: " + port).toString());
            }
            $this$port_u24lambda_u247.port = port;
            return this;
        }
        
        private final int effectivePort() {
            int n;
            if (this.port != -1) {
                n = this.port;
            }
            else {
                final HttpUrl.Companion companion = HttpUrl.Companion;
                final String scheme = this.scheme;
                Intrinsics.checkNotNull(scheme);
                n = companion.defaultPort(scheme);
            }
            return n;
        }
        
        @NotNull
        public final Builder addPathSegment(@NotNull final String pathSegment) {
            Intrinsics.checkNotNullParameter(pathSegment, "pathSegment");
            final Builder $this$addPathSegment_u24lambda_u248 = this;
            final int n = 0;
            $this$addPathSegment_u24lambda_u248.push(pathSegment, 0, pathSegment.length(), false, false);
            return this;
        }
        
        @NotNull
        public final Builder addPathSegments(@NotNull final String pathSegments) {
            Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
            return this.addPathSegments(pathSegments, false);
        }
        
        @NotNull
        public final Builder addEncodedPathSegment(@NotNull final String encodedPathSegment) {
            Intrinsics.checkNotNullParameter(encodedPathSegment, "encodedPathSegment");
            final Builder $this$addEncodedPathSegment_u24lambda_u249 = this;
            final int n = 0;
            $this$addEncodedPathSegment_u24lambda_u249.push(encodedPathSegment, 0, encodedPathSegment.length(), false, true);
            return this;
        }
        
        @NotNull
        public final Builder addEncodedPathSegments(@NotNull final String encodedPathSegments) {
            Intrinsics.checkNotNullParameter(encodedPathSegments, "encodedPathSegments");
            return this.addPathSegments(encodedPathSegments, true);
        }
        
        private final Builder addPathSegments(final String pathSegments, final boolean alreadyEncoded) {
            final Builder $this$addPathSegments_u24lambda_u2410 = this;
            final int n = 0;
            int offset = 0;
            do {
                final int segmentEnd = Util.delimiterOffset(pathSegments, "/\\", offset, pathSegments.length());
                final boolean addTrailingSlash = segmentEnd < pathSegments.length();
                $this$addPathSegments_u24lambda_u2410.push(pathSegments, offset, segmentEnd, addTrailingSlash, alreadyEncoded);
                offset = segmentEnd + 1;
            } while (offset <= pathSegments.length());
            return this;
        }
        
        @NotNull
        public final Builder setPathSegment(final int index, @NotNull final String pathSegment) {
            Intrinsics.checkNotNullParameter(pathSegment, "pathSegment");
            final Builder $this$setPathSegment_u24lambda_u2412 = this;
            final int n = 0;
            final String canonicalPathSegment = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, pathSegment, 0, 0, " \"<>^`{}|/\\?#", false, false, false, false, null, 251, null);
            if ($this$setPathSegment_u24lambda_u2412.isDot(canonicalPathSegment) || $this$setPathSegment_u24lambda_u2412.isDotDot(canonicalPathSegment)) {
                final int n2 = 0;
                throw new IllegalArgumentException(("unexpected path segment: " + pathSegment).toString());
            }
            $this$setPathSegment_u24lambda_u2412.encodedPathSegments.set(index, canonicalPathSegment);
            return this;
        }
        
        @NotNull
        public final Builder setEncodedPathSegment(final int index, @NotNull final String encodedPathSegment) {
            Intrinsics.checkNotNullParameter(encodedPathSegment, "encodedPathSegment");
            final Builder $this$setEncodedPathSegment_u24lambda_u2414 = this;
            final int n = 0;
            final String canonicalPathSegment = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, encodedPathSegment, 0, 0, " \"<>^`{}|/\\?#", true, false, false, false, null, 243, null);
            $this$setEncodedPathSegment_u24lambda_u2414.encodedPathSegments.set(index, canonicalPathSegment);
            if ($this$setEncodedPathSegment_u24lambda_u2414.isDot(canonicalPathSegment) || $this$setEncodedPathSegment_u24lambda_u2414.isDotDot(canonicalPathSegment)) {
                final int n2 = 0;
                throw new IllegalArgumentException(("unexpected path segment: " + encodedPathSegment).toString());
            }
            return this;
        }
        
        @NotNull
        public final Builder removePathSegment(final int index) {
            final Builder $this$removePathSegment_u24lambda_u2415 = this;
            final int n = 0;
            $this$removePathSegment_u24lambda_u2415.encodedPathSegments.remove(index);
            if ($this$removePathSegment_u24lambda_u2415.encodedPathSegments.isEmpty()) {
                $this$removePathSegment_u24lambda_u2415.encodedPathSegments.add("");
            }
            return this;
        }
        
        @NotNull
        public final Builder encodedPath(@NotNull final String encodedPath) {
            Intrinsics.checkNotNullParameter(encodedPath, "encodedPath");
            final Builder $this$encodedPath_u24lambda_u2417 = this;
            final int n = 0;
            if (!StringsKt__StringsJVMKt.startsWith$default(encodedPath, "/", false, 2, null)) {
                final int n2 = 0;
                throw new IllegalArgumentException(("unexpected encodedPath: " + encodedPath).toString());
            }
            $this$encodedPath_u24lambda_u2417.resolvePath(encodedPath, 0, encodedPath.length());
            return this;
        }
        
        @NotNull
        public final Builder query(@Nullable final String query) {
            final Builder $this$query_u24lambda_u2418 = this;
            final int n = 0;
            final Builder builder = $this$query_u24lambda_u2418;
            List<String> queryNamesAndValues$okhttp = null;
            Label_0055: {
                if (query != null) {
                    final String canonicalize$okhttp$default = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, query, 0, 0, " \"'<>#", false, false, true, false, null, 219, null);
                    if (canonicalize$okhttp$default != null) {
                        queryNamesAndValues$okhttp = HttpUrl.Companion.toQueryNamesAndValues$okhttp(canonicalize$okhttp$default);
                        break Label_0055;
                    }
                }
                queryNamesAndValues$okhttp = null;
            }
            builder.encodedQueryNamesAndValues = queryNamesAndValues$okhttp;
            return this;
        }
        
        @NotNull
        public final Builder encodedQuery(@Nullable final String encodedQuery) {
            final Builder $this$encodedQuery_u24lambda_u2419 = this;
            final int n = 0;
            final Builder builder = $this$encodedQuery_u24lambda_u2419;
            List<String> queryNamesAndValues$okhttp = null;
            Label_0055: {
                if (encodedQuery != null) {
                    final String canonicalize$okhttp$default = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, encodedQuery, 0, 0, " \"'<>#", true, false, true, false, null, 211, null);
                    if (canonicalize$okhttp$default != null) {
                        queryNamesAndValues$okhttp = HttpUrl.Companion.toQueryNamesAndValues$okhttp(canonicalize$okhttp$default);
                        break Label_0055;
                    }
                }
                queryNamesAndValues$okhttp = null;
            }
            builder.encodedQueryNamesAndValues = queryNamesAndValues$okhttp;
            return this;
        }
        
        @NotNull
        public final Builder addQueryParameter(@NotNull final String name, @Nullable final String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            final Builder $this$addQueryParameter_u24lambda_u2420 = this;
            final int n = 0;
            if ($this$addQueryParameter_u24lambda_u2420.encodedQueryNamesAndValues == null) {
                $this$addQueryParameter_u24lambda_u2420.encodedQueryNamesAndValues = new ArrayList<String>();
            }
            final List<String> encodedQueryNamesAndValues = $this$addQueryParameter_u24lambda_u2420.encodedQueryNamesAndValues;
            Intrinsics.checkNotNull(encodedQueryNamesAndValues);
            encodedQueryNamesAndValues.add(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null));
            final List<String> encodedQueryNamesAndValues2 = $this$addQueryParameter_u24lambda_u2420.encodedQueryNamesAndValues;
            Intrinsics.checkNotNull(encodedQueryNamesAndValues2);
            encodedQueryNamesAndValues2.add((value != null) ? HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, value, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null) : null);
            return this;
        }
        
        @NotNull
        public final Builder addEncodedQueryParameter(@NotNull final String encodedName, @Nullable final String encodedValue) {
            Intrinsics.checkNotNullParameter(encodedName, "encodedName");
            final Builder $this$addEncodedQueryParameter_u24lambda_u2421 = this;
            final int n = 0;
            if ($this$addEncodedQueryParameter_u24lambda_u2421.encodedQueryNamesAndValues == null) {
                $this$addEncodedQueryParameter_u24lambda_u2421.encodedQueryNamesAndValues = new ArrayList<String>();
            }
            final List<String> encodedQueryNamesAndValues = $this$addEncodedQueryParameter_u24lambda_u2421.encodedQueryNamesAndValues;
            Intrinsics.checkNotNull(encodedQueryNamesAndValues);
            encodedQueryNamesAndValues.add(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, encodedName, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            final List<String> encodedQueryNamesAndValues2 = $this$addEncodedQueryParameter_u24lambda_u2421.encodedQueryNamesAndValues;
            Intrinsics.checkNotNull(encodedQueryNamesAndValues2);
            encodedQueryNamesAndValues2.add((encodedValue != null) ? HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, encodedValue, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null) : null);
            return this;
        }
        
        @NotNull
        public final Builder setQueryParameter(@NotNull final String name, @Nullable final String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            final Builder $this$setQueryParameter_u24lambda_u2422 = this;
            final int n = 0;
            $this$setQueryParameter_u24lambda_u2422.removeAllQueryParameters(name);
            $this$setQueryParameter_u24lambda_u2422.addQueryParameter(name, value);
            return this;
        }
        
        @NotNull
        public final Builder setEncodedQueryParameter(@NotNull final String encodedName, @Nullable final String encodedValue) {
            Intrinsics.checkNotNullParameter(encodedName, "encodedName");
            final Builder $this$setEncodedQueryParameter_u24lambda_u2423 = this;
            final int n = 0;
            $this$setEncodedQueryParameter_u24lambda_u2423.removeAllEncodedQueryParameters(encodedName);
            $this$setEncodedQueryParameter_u24lambda_u2423.addEncodedQueryParameter(encodedName, encodedValue);
            return this;
        }
        
        @NotNull
        public final Builder removeAllQueryParameters(@NotNull final String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            final Builder $this$removeAllQueryParameters_u24lambda_u2424 = this;
            final int n = 0;
            if ($this$removeAllQueryParameters_u24lambda_u2424.encodedQueryNamesAndValues == null) {
                return $this$removeAllQueryParameters_u24lambda_u2424;
            }
            final String nameToRemove = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null);
            $this$removeAllQueryParameters_u24lambda_u2424.removeAllCanonicalQueryParameters(nameToRemove);
            return this;
        }
        
        @NotNull
        public final Builder removeAllEncodedQueryParameters(@NotNull final String encodedName) {
            Intrinsics.checkNotNullParameter(encodedName, "encodedName");
            final Builder $this$removeAllEncodedQueryParameters_u24lambda_u2425 = this;
            final int n = 0;
            if ($this$removeAllEncodedQueryParameters_u24lambda_u2425.encodedQueryNamesAndValues == null) {
                return $this$removeAllEncodedQueryParameters_u24lambda_u2425;
            }
            $this$removeAllEncodedQueryParameters_u24lambda_u2425.removeAllCanonicalQueryParameters(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, encodedName, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            return this;
        }
        
        private final void removeAllCanonicalQueryParameters(final String canonicalName) {
            final List<String> encodedQueryNamesAndValues = this.encodedQueryNamesAndValues;
            Intrinsics.checkNotNull(encodedQueryNamesAndValues);
            int i;
            final int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(i = encodedQueryNamesAndValues.size() - 2, 0, -2);
            if (progressionLastElement <= i) {
                while (true) {
                    final List<String> encodedQueryNamesAndValues2 = this.encodedQueryNamesAndValues;
                    Intrinsics.checkNotNull(encodedQueryNamesAndValues2);
                    if (Intrinsics.areEqual(canonicalName, encodedQueryNamesAndValues2.get(i))) {
                        final List<String> encodedQueryNamesAndValues3 = this.encodedQueryNamesAndValues;
                        Intrinsics.checkNotNull(encodedQueryNamesAndValues3);
                        encodedQueryNamesAndValues3.remove(i + 1);
                        final List<String> encodedQueryNamesAndValues4 = this.encodedQueryNamesAndValues;
                        Intrinsics.checkNotNull(encodedQueryNamesAndValues4);
                        encodedQueryNamesAndValues4.remove(i);
                        final List<String> encodedQueryNamesAndValues5 = this.encodedQueryNamesAndValues;
                        Intrinsics.checkNotNull(encodedQueryNamesAndValues5);
                        if (encodedQueryNamesAndValues5.isEmpty()) {
                            this.encodedQueryNamesAndValues = null;
                            return;
                        }
                    }
                    if (i == progressionLastElement) {
                        break;
                    }
                    i -= 2;
                }
            }
        }
        
        @NotNull
        public final Builder fragment(@Nullable final String fragment) {
            final Builder $this$fragment_u24lambda_u2426 = this;
            final int n = 0;
            $this$fragment_u24lambda_u2426.encodedFragment = ((fragment != null) ? HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, fragment, 0, 0, "", false, false, false, true, null, 187, null) : null);
            return this;
        }
        
        @NotNull
        public final Builder encodedFragment(@Nullable final String encodedFragment) {
            final Builder $this$encodedFragment_u24lambda_u2427 = this;
            final int n = 0;
            $this$encodedFragment_u24lambda_u2427.encodedFragment = ((encodedFragment != null) ? HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, encodedFragment, 0, 0, "", true, false, false, true, null, 179, null) : null);
            return this;
        }
        
        @NotNull
        public final Builder reencodeForUri$okhttp() {
            final Builder $this$reencodeForUri_u24lambda_u2428 = this;
            final int n = 0;
            final Builder builder = $this$reencodeForUri_u24lambda_u2428;
            final String host = $this$reencodeForUri_u24lambda_u2428.host;
            builder.host = ((host != null) ? new Regex("[\"<>^`{|}]").replace(host, "") : null);
            for (int i = 0; i < $this$reencodeForUri_u24lambda_u2428.encodedPathSegments.size(); ++i) {
                $this$reencodeForUri_u24lambda_u2428.encodedPathSegments.set(i, HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, $this$reencodeForUri_u24lambda_u2428.encodedPathSegments.get(i), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            final List encodedQueryNamesAndValues = $this$reencodeForUri_u24lambda_u2428.encodedQueryNamesAndValues;
            if (encodedQueryNamesAndValues != null) {
                for (int j = 0; j < encodedQueryNamesAndValues.size(); ++j) {
                    final List list = encodedQueryNamesAndValues;
                    final int n2 = j;
                    final String s = encodedQueryNamesAndValues.get(j);
                    list.set(n2, (s != null) ? HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, s, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            final Builder builder2 = $this$reencodeForUri_u24lambda_u2428;
            final String encodedFragment = $this$reencodeForUri_u24lambda_u2428.encodedFragment;
            builder2.encodedFragment = ((encodedFragment != null) ? HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, encodedFragment, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null) : null);
            return this;
        }
        
        @NotNull
        public final HttpUrl build() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Builder.scheme:Ljava/lang/String;
            //     4: dup            
            //     5: ifnonnull       20
            //     8: pop            
            //     9: new             Ljava/lang/IllegalStateException;
            //    12: dup            
            //    13: ldc_w           "scheme == null"
            //    16: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
            //    19: athrow         
            //    20: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion;
            //    23: aload_0         /* this */
            //    24: getfield        ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Builder.encodedUsername:Ljava/lang/String;
            //    27: iconst_0       
            //    28: iconst_0       
            //    29: iconst_0       
            //    30: bipush          7
            //    32: aconst_null    
            //    33: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion.percentDecode$okhttp$default:(Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion;Ljava/lang/String;IIZILjava/lang/Object;)Ljava/lang/String;
            //    36: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion;
            //    39: aload_0         /* this */
            //    40: getfield        ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Builder.encodedPassword:Ljava/lang/String;
            //    43: iconst_0       
            //    44: iconst_0       
            //    45: iconst_0       
            //    46: bipush          7
            //    48: aconst_null    
            //    49: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion.percentDecode$okhttp$default:(Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion;Ljava/lang/String;IIZILjava/lang/Object;)Ljava/lang/String;
            //    52: aload_0         /* this */
            //    53: getfield        ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Builder.host:Ljava/lang/String;
            //    56: dup            
            //    57: ifnonnull       72
            //    60: pop            
            //    61: new             Ljava/lang/IllegalStateException;
            //    64: dup            
            //    65: ldc_w           "host == null"
            //    68: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
            //    71: athrow         
            //    72: aload_0         /* this */
            //    73: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Builder.effectivePort:()I
            //    76: aload_0         /* this */
            //    77: getfield        ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Builder.encodedPathSegments:Ljava/util/List;
            //    80: checkcast       Ljava/lang/Iterable;
            //    83: astore_1       
            //    84: istore          15
            //    86: astore          14
            //    88: astore          13
            //    90: astore          12
            //    92: astore          11
            //    94: iconst_0       
            //    95: istore_2        /* $i$f$map */
            //    96: aload_1         /* $this$map$iv */
            //    97: astore_3       
            //    98: new             Ljava/util/ArrayList;
            //   101: dup            
            //   102: aload_1         /* $this$map$iv */
            //   103: bipush          10
            //   105: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   108: invokespecial   java/util/ArrayList.<init>:(I)V
            //   111: checkcast       Ljava/util/Collection;
            //   114: astore          destination$iv$iv
            //   116: iconst_0       
            //   117: istore          $i$f$mapTo
            //   119: aload_3         /* $this$mapTo$iv$iv */
            //   120: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   125: astore          6
            //   127: aload           6
            //   129: invokeinterface java/util/Iterator.hasNext:()Z
            //   134: ifeq            186
            //   137: aload           6
            //   139: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   144: astore          item$iv$iv
            //   146: aload           destination$iv$iv
            //   148: aload           item$iv$iv
            //   150: checkcast       Ljava/lang/String;
            //   153: astore          8
            //   155: astore          16
            //   157: iconst_0       
            //   158: istore          $i$a$-map-HttpUrl$Builder$build$1
            //   160: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion;
            //   163: aload           it
            //   165: iconst_0       
            //   166: iconst_0       
            //   167: iconst_0       
            //   168: bipush          7
            //   170: aconst_null    
            //   171: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion.percentDecode$okhttp$default:(Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion;Ljava/lang/String;IIZILjava/lang/Object;)Ljava/lang/String;
            //   174: aload           16
            //   176: swap           
            //   177: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   182: pop            
            //   183: goto            127
            //   186: aload           destination$iv$iv
            //   188: checkcast       Ljava/util/List;
            //   191: nop            
            //   192: astore          16
            //   194: aload           11
            //   196: aload           12
            //   198: aload           13
            //   200: aload           14
            //   202: iload           15
            //   204: aload           16
            //   206: aload_0         /* this */
            //   207: getfield        ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Builder.encodedQueryNamesAndValues:Ljava/util/List;
            //   210: dup            
            //   211: ifnull          358
            //   214: checkcast       Ljava/lang/Iterable;
            //   217: astore_2       
            //   218: astore          16
            //   220: istore          15
            //   222: astore          14
            //   224: astore          13
            //   226: astore          12
            //   228: astore          11
            //   230: iconst_0       
            //   231: istore_3        /* $i$f$map */
            //   232: aload_2         /* $this$map$iv */
            //   233: astore          4
            //   235: new             Ljava/util/ArrayList;
            //   238: dup            
            //   239: aload_2         /* $this$map$iv */
            //   240: bipush          10
            //   242: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   245: invokespecial   java/util/ArrayList.<init>:(I)V
            //   248: checkcast       Ljava/util/Collection;
            //   251: astore          destination$iv$iv
            //   253: iconst_0       
            //   254: istore          $i$f$mapTo
            //   256: aload           $this$mapTo$iv$iv
            //   258: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   263: astore          7
            //   265: aload           7
            //   267: invokeinterface java/util/Iterator.hasNext:()Z
            //   272: ifeq            333
            //   275: aload           7
            //   277: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   282: astore          item$iv$iv
            //   284: aload           destination$iv$iv
            //   286: aload           item$iv$iv
            //   288: checkcast       Ljava/lang/String;
            //   291: astore          9
            //   293: astore          17
            //   295: iconst_0       
            //   296: istore          $i$a$-map-HttpUrl$Builder$build$2
            //   298: aload           it
            //   300: dup            
            //   301: ifnull          319
            //   304: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion;
            //   307: swap           
            //   308: iconst_0       
            //   309: iconst_0       
            //   310: iconst_1       
            //   311: iconst_3       
            //   312: aconst_null    
            //   313: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion.percentDecode$okhttp$default:(Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion;Ljava/lang/String;IIZILjava/lang/Object;)Ljava/lang/String;
            //   316: goto            321
            //   319: pop            
            //   320: aconst_null    
            //   321: aload           17
            //   323: swap           
            //   324: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   329: pop            
            //   330: goto            265
            //   333: aload           destination$iv$iv
            //   335: checkcast       Ljava/util/List;
            //   338: nop            
            //   339: astore          17
            //   341: aload           11
            //   343: aload           12
            //   345: aload           13
            //   347: aload           14
            //   349: iload           15
            //   351: aload           16
            //   353: aload           17
            //   355: goto            360
            //   358: pop            
            //   359: aconst_null    
            //   360: aload_0         /* this */
            //   361: getfield        ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Builder.encodedFragment:Ljava/lang/String;
            //   364: dup            
            //   365: ifnull          384
            //   368: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion;
            //   371: swap           
            //   372: iconst_0       
            //   373: iconst_0       
            //   374: iconst_0       
            //   375: bipush          7
            //   377: aconst_null    
            //   378: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion.percentDecode$okhttp$default:(Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion;Ljava/lang/String;IIZILjava/lang/Object;)Ljava/lang/String;
            //   381: goto            386
            //   384: pop            
            //   385: aconst_null    
            //   386: aload_0         /* this */
            //   387: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Builder.toString:()Ljava/lang/String;
            //   390: astore          18
            //   392: astore          19
            //   394: astore          20
            //   396: astore          21
            //   398: istore          22
            //   400: astore          23
            //   402: astore          24
            //   404: astore          25
            //   406: astore          26
            //   408: new             Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;
            //   411: dup            
            //   412: aload           26
            //   414: aload           25
            //   416: aload           24
            //   418: aload           23
            //   420: iload           22
            //   422: aload           21
            //   424: aload           20
            //   426: aload           19
            //   428: aload           18
            //   430: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/HttpUrl.<init>:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V
            //   433: areturn        
            //    StackMapTable: 00 0C 54 07 00 E4 FF 00 33 00 01 07 00 02 00 04 07 00 E4 07 00 E4 07 00 E4 07 00 E4 FF 00 36 00 10 07 00 02 07 01 A3 01 07 01 A3 07 01 AD 01 07 01 B3 00 00 00 00 07 00 E4 07 00 E4 07 00 E4 07 00 E4 01 00 00 3A FF 00 4E 00 11 07 00 02 07 01 A3 07 01 A3 01 07 01 A3 07 01 AD 01 07 01 B3 00 00 00 07 00 E4 07 00 E4 07 00 E4 07 00 E4 01 07 00 8A 00 00 FF 00 35 00 12 07 00 02 07 01 A3 07 01 A3 01 07 01 A3 07 01 AD 01 07 01 B3 07 00 04 07 00 E4 01 07 00 E4 07 00 E4 07 00 E4 07 00 E4 01 07 00 8A 07 01 AD 00 01 07 00 E4 41 07 00 E4 FF 00 0B 00 11 07 00 02 07 01 A3 07 01 A3 01 07 01 A3 07 01 AD 01 07 01 B3 00 00 00 07 00 E4 07 00 E4 07 00 E4 07 00 E4 01 07 00 8A 00 00 FF 00 18 00 11 07 00 02 07 01 A3 01 07 01 A3 07 01 AD 01 07 01 B3 00 00 00 00 07 00 E4 07 00 E4 07 00 E4 07 00 E4 01 07 00 8A 00 07 07 00 E4 07 00 E4 07 00 E4 07 00 E4 01 07 00 8A 07 00 8A FF 00 01 00 11 07 00 02 07 01 A3 00 00 07 00 04 00 00 00 00 00 00 07 00 E4 07 00 E4 07 00 E4 07 00 E4 01 07 00 8A 00 07 07 00 E4 07 00 E4 07 00 E4 07 00 E4 01 07 00 8A 07 00 8A FF 00 17 00 11 07 00 02 07 01 A3 00 00 07 00 04 00 00 00 00 00 00 07 00 E4 07 00 E4 07 00 E4 07 00 E4 01 07 00 8A 00 08 07 00 E4 07 00 E4 07 00 E4 07 00 E4 01 07 00 8A 07 00 8A 07 00 E4 FF 00 01 00 11 07 00 02 07 01 A3 00 00 07 00 04 00 00 00 00 00 00 07 00 E4 07 00 E4 07 00 E4 07 00 E4 01 07 00 8A 00 08 07 00 E4 07 00 E4 07 00 E4 07 00 E4 01 07 00 8A 07 00 8A 07 00 E4
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @NotNull
        @Override
        public String toString() {
            final StringBuilder $this$toString_u24lambda_u2431;
            final StringBuilder sb = $this$toString_u24lambda_u2431 = new StringBuilder();
            final int n = 0;
            if (this.scheme != null) {
                $this$toString_u24lambda_u2431.append(this.scheme);
                $this$toString_u24lambda_u2431.append("://");
            }
            else {
                $this$toString_u24lambda_u2431.append("//");
            }
            if (this.encodedUsername.length() > 0 || this.encodedPassword.length() > 0) {
                $this$toString_u24lambda_u2431.append(this.encodedUsername);
                if (this.encodedPassword.length() > 0) {
                    $this$toString_u24lambda_u2431.append(':');
                    $this$toString_u24lambda_u2431.append(this.encodedPassword);
                }
                $this$toString_u24lambda_u2431.append('@');
            }
            if (this.host != null) {
                final String host = this.host;
                Intrinsics.checkNotNull(host);
                if (StringsKt__StringsKt.contains$default(host, ':', false, 2, null)) {
                    $this$toString_u24lambda_u2431.append('[');
                    $this$toString_u24lambda_u2431.append(this.host);
                    $this$toString_u24lambda_u2431.append(']');
                }
                else {
                    $this$toString_u24lambda_u2431.append(this.host);
                }
            }
            Label_0273: {
                if (this.port != -1 || this.scheme != null) {
                    final int effectivePort = this.effectivePort();
                    if (this.scheme != null) {
                        final int n2 = effectivePort;
                        final HttpUrl.Companion companion = HttpUrl.Companion;
                        final String scheme = this.scheme;
                        Intrinsics.checkNotNull(scheme);
                        if (n2 == companion.defaultPort(scheme)) {
                            break Label_0273;
                        }
                    }
                    $this$toString_u24lambda_u2431.append(':');
                    $this$toString_u24lambda_u2431.append(effectivePort);
                }
            }
            HttpUrl.Companion.toPathString$okhttp(this.encodedPathSegments, $this$toString_u24lambda_u2431);
            if (this.encodedQueryNamesAndValues != null) {
                $this$toString_u24lambda_u2431.append('?');
                final HttpUrl.Companion companion2 = HttpUrl.Companion;
                final List<String> encodedQueryNamesAndValues = this.encodedQueryNamesAndValues;
                Intrinsics.checkNotNull(encodedQueryNamesAndValues);
                companion2.toQueryString$okhttp(encodedQueryNamesAndValues, $this$toString_u24lambda_u2431);
            }
            if (this.encodedFragment != null) {
                $this$toString_u24lambda_u2431.append('#');
                $this$toString_u24lambda_u2431.append(this.encodedFragment);
            }
            final String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }
        
        @NotNull
        public final Builder parse$okhttp(@Nullable final HttpUrl base, @NotNull final String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            int pos = 0;
            pos = Util.indexOfFirstNonAsciiWhitespace$default(input, 0, 0, 3, null);
            final int limit = Util.indexOfLastNonAsciiWhitespace$default(input, pos, 0, 2, null);
            final int schemeDelimiterOffset = Builder.Companion.schemeDelimiterOffset(input, pos, limit);
            if (schemeDelimiterOffset != -1) {
                if (StringsKt__StringsJVMKt.startsWith(input, "https:", pos, true)) {
                    this.scheme = "https";
                    pos += 6;
                }
                else {
                    if (!StringsKt__StringsJVMKt.startsWith(input, "http:", pos, true)) {
                        final StringBuilder append = new StringBuilder().append("Expected URL scheme 'http' or 'https' but was '");
                        final String substring = input.substring(0, schemeDelimiterOffset);
                        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
                        throw new IllegalArgumentException(append.append(substring).append('\'').toString());
                    }
                    this.scheme = "http";
                    pos += 5;
                }
            }
            else {
                if (base == null) {
                    final String truncated = (input.length() > 6) ? (StringsKt___StringsKt.take(input, 6) + "...") : input;
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no scheme was found for " + truncated);
                }
                this.scheme = base.scheme();
            }
            boolean hasUsername = false;
            boolean hasPassword = false;
            final int slashCount = Builder.Companion.slashCount(input, pos, limit);
            if (slashCount >= 2 || base == null || !Intrinsics.areEqual(base.scheme(), this.scheme)) {
                pos += slashCount;
                int componentDelimiterOffset = 0;
            Label_0552:
                while (true) {
                    componentDelimiterOffset = Util.delimiterOffset(input, "@/\\?#", pos, limit);
                    final int c = (componentDelimiterOffset != limit) ? input.charAt(componentDelimiterOffset) : -1;
                    switch (c) {
                        case 64: {
                            if (!hasPassword) {
                                final int passwordColonOffset = Util.delimiterOffset(input, ':', pos, componentDelimiterOffset);
                                final String canonicalUsername = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, input, pos, passwordColonOffset, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                this.encodedUsername = (hasUsername ? (this.encodedUsername + "%40" + canonicalUsername) : canonicalUsername);
                                if (passwordColonOffset != componentDelimiterOffset) {
                                    hasPassword = true;
                                    this.encodedPassword = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, input, passwordColonOffset + 1, componentDelimiterOffset, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                }
                                hasUsername = true;
                            }
                            else {
                                this.encodedPassword = this.encodedPassword + "%40" + HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, input, pos, componentDelimiterOffset, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            }
                            pos = componentDelimiterOffset + 1;
                            continue;
                        }
                        case -1:
                        case 35:
                        case 47:
                        case 63:
                        case 92: {
                            break Label_0552;
                        }
                        default: {
                            continue;
                        }
                    }
                }
                final int portColonOffset = Builder.Companion.portColonOffset(input, pos, componentDelimiterOffset);
                if (portColonOffset + 1 < componentDelimiterOffset) {
                    this.host = HostnamesKt.toCanonicalHost(HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, input, pos, portColonOffset, false, 4, null));
                    this.port = Builder.Companion.parsePort(input, portColonOffset + 1, componentDelimiterOffset);
                    if (this.port == -1) {
                        final int n = 0;
                        final StringBuilder append2 = new StringBuilder().append("Invalid URL port: \"");
                        final String substring2 = input.substring(portColonOffset + 1, componentDelimiterOffset);
                        Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String\u2026ing(startIndex, endIndex)");
                        throw new IllegalArgumentException(append2.append(substring2).append('\"').toString().toString());
                    }
                }
                else {
                    this.host = HostnamesKt.toCanonicalHost(HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, input, pos, portColonOffset, false, 4, null));
                    final HttpUrl.Companion companion = HttpUrl.Companion;
                    final String scheme = this.scheme;
                    Intrinsics.checkNotNull(scheme);
                    this.port = companion.defaultPort(scheme);
                }
                if (this.host == null) {
                    final int n2 = 0;
                    final StringBuilder append3 = new StringBuilder().append("Invalid URL host: \"");
                    final String substring3 = input.substring(pos, portColonOffset);
                    Intrinsics.checkNotNullExpressionValue(substring3, "this as java.lang.String\u2026ing(startIndex, endIndex)");
                    throw new IllegalArgumentException(append3.append(substring3).append('\"').toString().toString());
                }
                pos = componentDelimiterOffset;
            }
            else {
                this.encodedUsername = base.encodedUsername();
                this.encodedPassword = base.encodedPassword();
                this.host = base.host();
                this.port = base.port();
                this.encodedPathSegments.clear();
                this.encodedPathSegments.addAll(base.encodedPathSegments());
                if (pos == limit || input.charAt(pos) == '#') {
                    this.encodedQuery(base.encodedQuery());
                }
            }
            final int pathDelimiterOffset = Util.delimiterOffset(input, "?#", pos, limit);
            this.resolvePath(input, pos, pathDelimiterOffset);
            pos = pathDelimiterOffset;
            if (pos < limit && input.charAt(pos) == '?') {
                final int queryDelimiterOffset = Util.delimiterOffset(input, '#', pos, limit);
                this.encodedQueryNamesAndValues = HttpUrl.Companion.toQueryNamesAndValues$okhttp(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, input, pos + 1, queryDelimiterOffset, " \"'<>#", true, false, true, false, null, 208, null));
                pos = queryDelimiterOffset;
            }
            if (pos < limit && input.charAt(pos) == '#') {
                this.encodedFragment = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, input, pos + 1, limit, "", true, false, false, true, null, 176, null);
            }
            return this;
        }
        
        private final void resolvePath(final String input, final int startPos, final int limit) {
            int pos = startPos;
            if (pos == limit) {
                return;
            }
            final char c = input.charAt(pos);
            if (c == '/' || c == '\\') {
                this.encodedPathSegments.clear();
                this.encodedPathSegments.add("");
                ++pos;
            }
            else {
                this.encodedPathSegments.set(this.encodedPathSegments.size() - 1, "");
            }
            for (int i = pos; i < limit; ++i) {
                final int pathSegmentDelimiterOffset = Util.delimiterOffset(input, "/\\", i, limit);
                final boolean segmentHasTrailingSlash = pathSegmentDelimiterOffset < limit;
                this.push(input, i, pathSegmentDelimiterOffset, segmentHasTrailingSlash, true);
                i = pathSegmentDelimiterOffset;
                if (segmentHasTrailingSlash) {}
            }
        }
        
        private final void push(final String input, final int pos, final int limit, final boolean addTrailingSlash, final boolean alreadyEncoded) {
            final String segment = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, input, pos, limit, " \"<>^`{}|/\\?#", alreadyEncoded, false, false, false, null, 240, null);
            if (this.isDot(segment)) {
                return;
            }
            if (this.isDotDot(segment)) {
                this.pop();
                return;
            }
            if (this.encodedPathSegments.get(this.encodedPathSegments.size() - 1).length() == 0) {
                this.encodedPathSegments.set(this.encodedPathSegments.size() - 1, segment);
            }
            else {
                this.encodedPathSegments.add(segment);
            }
            if (addTrailingSlash) {
                this.encodedPathSegments.add("");
            }
        }
        
        private final boolean isDot(final String input) {
            return Intrinsics.areEqual(input, ".") || StringsKt__StringsJVMKt.equals(input, "%2e", true);
        }
        
        private final boolean isDotDot(final String input) {
            return Intrinsics.areEqual(input, "..") || StringsKt__StringsJVMKt.equals(input, "%2e.", true) || StringsKt__StringsJVMKt.equals(input, ".%2e", true) || StringsKt__StringsJVMKt.equals(input, "%2e%2e", true);
        }
        
        private final void pop() {
            final String removed = this.encodedPathSegments.remove(this.encodedPathSegments.size() - 1);
            if (removed.length() == 0 && !this.encodedPathSegments.isEmpty()) {
                this.encodedPathSegments.set(this.encodedPathSegments.size() - 1, "");
            }
            else {
                this.encodedPathSegments.add("");
            }
        }
        
        static {
            Companion = new Companion(null);
        }
        
        @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J \u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J \u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u001c\u0010\f\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Builder$Companion;", "", "()V", "INVALID_HOST", "", "parsePort", "", "input", "pos", "limit", "portColonOffset", "schemeDelimiterOffset", "slashCount", "okhttp" })
        public static final class Companion
        {
            private Companion() {
            }
            
            private final int schemeDelimiterOffset(final String input, final int pos, final int limit) {
                if (limit - pos < 2) {
                    return -1;
                }
                final char c0 = input.charAt(pos);
                if ((Intrinsics.compare(c0, 97) < 0 || Intrinsics.compare(c0, 122) > 0) && (Intrinsics.compare(c0, 65) < 0 || Intrinsics.compare(c0, 90) > 0)) {
                    return -1;
                }
                for (int i = pos + 1; i < limit; ++i) {
                    final char char1 = input.charAt(i);
                    if (('a' > char1 || char1 >= '{') && ('A' > char1 || char1 >= '[') && ('0' > char1 || char1 >= ':') && char1 != '+' && char1 != '-' && char1 != '.') {
                        return (char1 == ':') ? i : -1;
                    }
                }
                return -1;
            }
            
            private final int slashCount(final String $this$slashCount, final int pos, final int limit) {
                int slashCount = 0;
                for (int i = pos; i < limit; ++i) {
                    final char c = $this$slashCount.charAt(i);
                    if (c != '\\' && c != '/') {
                        break;
                    }
                    ++slashCount;
                }
                return slashCount;
            }
            
            private final int portColonOffset(final String input, final int pos, final int limit) {
                for (int i = pos; i < limit; ++i) {
                    final char char1 = input.charAt(i);
                    if (char1 == '[') {
                        while (++i < limit) {
                            if (input.charAt(i) == ']') {
                                break;
                            }
                        }
                    }
                    else if (char1 == ':') {
                        return i;
                    }
                }
                return limit;
            }
            
            private final int parsePort(final String input, final int pos, final int limit) {
                int n;
                try {
                    final String portString = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, input, pos, limit, "", false, false, false, false, null, 248, null);
                    final int i = Integer.parseInt(portString);
                    n = ((1 <= i && i < 65536) ? i : -1);
                }
                catch (final NumberFormatException _) {
                    n = -1;
                }
                return n;
            }
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0004H\u0007J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007¢\u0006\u0002\b\u0018J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0007¢\u0006\u0002\b\u0018J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0002\b\u0018J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0002\b\u001cJa\u0010\u001d\u001a\u00020\u0004*\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020\"2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'H\u0000¢\u0006\u0002\b(J\u001c\u0010)\u001a\u00020\"*\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0012H\u0002J/\u0010*\u001a\u00020\u0004*\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u00122\b\b\u0002\u0010$\u001a\u00020\"H\u0000¢\u0006\u0002\b+J\u0011\u0010,\u001a\u00020\u0015*\u00020\u0004H\u0007¢\u0006\u0002\b\u0014J\u0013\u0010-\u001a\u0004\u0018\u00010\u0015*\u00020\u0017H\u0007¢\u0006\u0002\b\u0014J\u0013\u0010-\u001a\u0004\u0018\u00010\u0015*\u00020\u001aH\u0007¢\u0006\u0002\b\u0014J\u0013\u0010-\u001a\u0004\u0018\u00010\u0015*\u00020\u0004H\u0007¢\u0006\u0002\b\u001bJ#\u0010.\u001a\u00020/*\b\u0012\u0004\u0012\u00020\u0004002\n\u00101\u001a\u000602j\u0002`3H\u0000¢\u0006\u0002\b4J\u0019\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000406*\u00020\u0004H\u0000¢\u0006\u0002\b7J%\u00108\u001a\u00020/*\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004002\n\u00101\u001a\u000602j\u0002`3H\u0000¢\u0006\u0002\b9JV\u0010:\u001a\u00020/*\u00020;2\u0006\u0010<\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J,\u0010=\u001a\u00020/*\u00020;2\u0006\u0010>\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\"H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006?" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl$Companion;", "", "()V", "FORM_ENCODE_SET", "", "FRAGMENT_ENCODE_SET", "FRAGMENT_ENCODE_SET_URI", "HEX_DIGITS", "", "PASSWORD_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET_URI", "QUERY_COMPONENT_ENCODE_SET", "QUERY_COMPONENT_ENCODE_SET_URI", "QUERY_COMPONENT_REENCODE_SET", "QUERY_ENCODE_SET", "USERNAME_ENCODE_SET", "defaultPort", "", "scheme", "get", "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;", "uri", "Ljava/net/URI;", "-deprecated_get", "url", "Ljava/net/URL;", "parse", "-deprecated_parse", "canonicalize", "pos", "limit", "encodeSet", "alreadyEncoded", "", "strict", "plusIsSpace", "unicodeAllowed", "charset", "Ljava/nio/charset/Charset;", "canonicalize$okhttp", "isPercentEncoded", "percentDecode", "percentDecode$okhttp", "toHttpUrl", "toHttpUrlOrNull", "toPathString", "", "", "out", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "toPathString$okhttp", "toQueryNamesAndValues", "", "toQueryNamesAndValues$okhttp", "toQueryString", "toQueryString$okhttp", "writeCanonicalized", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "input", "writePercentDecoded", "encoded", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        public final int defaultPort(@NotNull final String scheme) {
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            return Intrinsics.areEqual(scheme, "http") ? 80 : (Intrinsics.areEqual(scheme, "https") ? 443 : -1);
        }
        
        public final void toPathString$okhttp(@NotNull final List<String> $this$toPathString, @NotNull final StringBuilder out) {
            Intrinsics.checkNotNullParameter($this$toPathString, "<this>");
            Intrinsics.checkNotNullParameter(out, "out");
            for (int i = 0; i < $this$toPathString.size(); ++i) {
                out.append('/');
                out.append($this$toPathString.get(i));
            }
        }
        
        public final void toQueryString$okhttp(@NotNull final List<String> $this$toQueryString, @NotNull final StringBuilder out) {
            Intrinsics.checkNotNullParameter($this$toQueryString, "<this>");
            Intrinsics.checkNotNullParameter(out, "out");
            final IntProgression step = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, $this$toQueryString.size()), 2);
            int i = step.getFirst();
            final int last = step.getLast();
            final int step2 = step.getStep();
            if ((step2 > 0 && i <= last) || (step2 < 0 && last <= i)) {
                while (true) {
                    final String name = (String)$this$toQueryString.get(i);
                    final String value = (String)$this$toQueryString.get(i + 1);
                    if (i > 0) {
                        out.append('&');
                    }
                    out.append(name);
                    if (value != null) {
                        out.append('=');
                        out.append(value);
                    }
                    if (i == last) {
                        break;
                    }
                    i += step2;
                }
            }
        }
        
        @NotNull
        public final List<String> toQueryNamesAndValues$okhttp(@NotNull final String $this$toQueryNamesAndValues) {
            Intrinsics.checkNotNullParameter($this$toQueryNamesAndValues, "<this>");
            final List result = new ArrayList();
            int ampersandOffset;
            for (int pos = 0; pos <= $this$toQueryNamesAndValues.length(); pos = ampersandOffset + 1) {
                ampersandOffset = StringsKt__StringsKt.indexOf$default($this$toQueryNamesAndValues, '&', pos, false, 4, null);
                if (ampersandOffset == -1) {
                    ampersandOffset = $this$toQueryNamesAndValues.length();
                }
                final int equalsOffset = StringsKt__StringsKt.indexOf$default($this$toQueryNamesAndValues, '=', pos, false, 4, null);
                if (equalsOffset == -1 || equalsOffset > ampersandOffset) {
                    final List list = result;
                    final String substring = $this$toQueryNamesAndValues.substring(pos, ampersandOffset);
                    Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
                    list.add(substring);
                    result.add(null);
                }
                else {
                    final List list2 = result;
                    final String substring2 = $this$toQueryNamesAndValues.substring(pos, equalsOffset);
                    Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String\u2026ing(startIndex, endIndex)");
                    list2.add(substring2);
                    final List list3 = result;
                    final String substring3 = $this$toQueryNamesAndValues.substring(equalsOffset + 1, ampersandOffset);
                    Intrinsics.checkNotNullExpressionValue(substring3, "this as java.lang.String\u2026ing(startIndex, endIndex)");
                    list3.add(substring3);
                }
            }
            return result;
        }
        
        @JvmStatic
        @JvmName(name = "get")
        @NotNull
        public final HttpUrl get(@NotNull final String $this$toHttpUrl) {
            Intrinsics.checkNotNullParameter($this$toHttpUrl, "<this>");
            return new Builder().parse$okhttp(null, $this$toHttpUrl).build();
        }
        
        @JvmStatic
        @JvmName(name = "parse")
        @Nullable
        public final HttpUrl parse(@NotNull final String $this$toHttpUrlOrNull) {
            Intrinsics.checkNotNullParameter($this$toHttpUrlOrNull, "<this>");
            HttpUrl value;
            try {
                value = this.get($this$toHttpUrlOrNull);
            }
            catch (final IllegalArgumentException _) {
                value = null;
            }
            return value;
        }
        
        @JvmStatic
        @JvmName(name = "get")
        @Nullable
        public final HttpUrl get(@NotNull final URL $this$toHttpUrlOrNull) {
            Intrinsics.checkNotNullParameter($this$toHttpUrlOrNull, "<this>");
            final String string = $this$toHttpUrlOrNull.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString()");
            return this.parse(string);
        }
        
        @JvmStatic
        @JvmName(name = "get")
        @Nullable
        public final HttpUrl get(@NotNull final URI $this$toHttpUrlOrNull) {
            Intrinsics.checkNotNullParameter($this$toHttpUrlOrNull, "<this>");
            final String string = $this$toHttpUrlOrNull.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString()");
            return this.parse(string);
        }
        
        @Deprecated(message = "moved to extension function", replaceWith = @ReplaceWith(expression = "url.toHttpUrl()", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.HttpUrl.Companion.toHttpUrl" }), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_get")
        @NotNull
        @java.lang.Deprecated
        public final HttpUrl -deprecated_get(@NotNull final String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return this.get(url);
        }
        
        @Deprecated(message = "moved to extension function", replaceWith = @ReplaceWith(expression = "url.toHttpUrlOrNull()", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.HttpUrl.Companion.toHttpUrlOrNull" }), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_parse")
        @Nullable
        @java.lang.Deprecated
        public final HttpUrl -deprecated_parse(@NotNull final String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return this.parse(url);
        }
        
        @Deprecated(message = "moved to extension function", replaceWith = @ReplaceWith(expression = "url.toHttpUrlOrNull()", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.HttpUrl.Companion.toHttpUrlOrNull" }), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_get")
        @Nullable
        @java.lang.Deprecated
        public final HttpUrl -deprecated_get(@NotNull final URL url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return this.get(url);
        }
        
        @Deprecated(message = "moved to extension function", replaceWith = @ReplaceWith(expression = "uri.toHttpUrlOrNull()", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.HttpUrl.Companion.toHttpUrlOrNull" }), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_get")
        @Nullable
        @java.lang.Deprecated
        public final HttpUrl -deprecated_get(@NotNull final URI uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return this.get(uri);
        }
        
        @NotNull
        public final String percentDecode$okhttp(@NotNull final String $this$percentDecode, final int pos, final int limit, final boolean plusIsSpace) {
            Intrinsics.checkNotNullParameter($this$percentDecode, "<this>");
            for (int i = pos; i < limit; ++i) {
                final char c = $this$percentDecode.charAt(i);
                if (c == '%' || (c == '+' && plusIsSpace)) {
                    final Buffer out = new Buffer();
                    out.writeUtf8($this$percentDecode, pos, i);
                    this.writePercentDecoded(out, $this$percentDecode, i, limit, plusIsSpace);
                    return out.readUtf8();
                }
            }
            final String substring = $this$percentDecode.substring(pos, limit);
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            return substring;
        }
        
        public static /* synthetic */ String percentDecode$okhttp$default(final Companion companion, final String $this$percentDecode, int pos, int length, boolean plusIsSpace, final int n, final Object o) {
            if ((n & 0x1) != 0x0) {
                pos = 0;
            }
            if ((n & 0x2) != 0x0) {
                length = $this$percentDecode.length();
            }
            if ((n & 0x4) != 0x0) {
                plusIsSpace = false;
            }
            return companion.percentDecode$okhttp($this$percentDecode, pos, length, plusIsSpace);
        }
        
        private final void writePercentDecoded(final Buffer $this$writePercentDecoded, final String encoded, final int pos, final int limit, final boolean plusIsSpace) {
            int codePoint = 0;
            int i = pos;
            while (i < limit) {
                codePoint = encoded.codePointAt(i);
                if (codePoint == 37 && i + 2 < limit) {
                    final int d1 = Util.parseHexDigit(encoded.charAt(i + 1));
                    final int d2 = Util.parseHexDigit(encoded.charAt(i + 2));
                    if (d1 != -1 && d2 != -1) {
                        $this$writePercentDecoded.writeByte((d1 << 4) + d2);
                        i += 2;
                        i += Character.charCount(codePoint);
                        continue;
                    }
                }
                else if (codePoint == 43 && plusIsSpace) {
                    $this$writePercentDecoded.writeByte(32);
                    ++i;
                    continue;
                }
                $this$writePercentDecoded.writeUtf8CodePoint(codePoint);
                i += Character.charCount(codePoint);
            }
        }
        
        private final boolean isPercentEncoded(final String $this$isPercentEncoded, final int pos, final int limit) {
            return pos + 2 < limit && $this$isPercentEncoded.charAt(pos) == '%' && Util.parseHexDigit($this$isPercentEncoded.charAt(pos + 1)) != -1 && Util.parseHexDigit($this$isPercentEncoded.charAt(pos + 2)) != -1;
        }
        
        @NotNull
        public final String canonicalize$okhttp(@NotNull final String $this$canonicalize, final int pos, final int limit, @NotNull final String encodeSet, final boolean alreadyEncoded, final boolean strict, final boolean plusIsSpace, final boolean unicodeAllowed, @Nullable final Charset charset) {
            Intrinsics.checkNotNullParameter($this$canonicalize, "<this>");
            Intrinsics.checkNotNullParameter(encodeSet, "encodeSet");
            for (int codePoint = 0, i = pos; i < limit; i += Character.charCount(codePoint)) {
                codePoint = $this$canonicalize.codePointAt(i);
                if (codePoint < 32 || codePoint == 127 || (codePoint >= 128 && !unicodeAllowed) || StringsKt__StringsKt.contains$default(encodeSet, (char)codePoint, false, 2, null) || (codePoint == 37 && (!alreadyEncoded || (strict && !this.isPercentEncoded($this$canonicalize, i, limit)))) || (codePoint == 43 && plusIsSpace)) {
                    final Buffer out = new Buffer();
                    out.writeUtf8($this$canonicalize, pos, i);
                    this.writeCanonicalized(out, $this$canonicalize, i, limit, encodeSet, alreadyEncoded, strict, plusIsSpace, unicodeAllowed, charset);
                    return out.readUtf8();
                }
            }
            final String substring = $this$canonicalize.substring(pos, limit);
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            return substring;
        }
        
        public static /* synthetic */ String canonicalize$okhttp$default(final Companion companion, final String $this$canonicalize, int pos, int length, final String encodeSet, boolean alreadyEncoded, boolean strict, boolean plusIsSpace, boolean unicodeAllowed, Charset charset, final int n, final Object o) {
            if ((n & 0x1) != 0x0) {
                pos = 0;
            }
            if ((n & 0x2) != 0x0) {
                length = $this$canonicalize.length();
            }
            if ((n & 0x8) != 0x0) {
                alreadyEncoded = false;
            }
            if ((n & 0x10) != 0x0) {
                strict = false;
            }
            if ((n & 0x20) != 0x0) {
                plusIsSpace = false;
            }
            if ((n & 0x40) != 0x0) {
                unicodeAllowed = false;
            }
            if ((n & 0x80) != 0x0) {
                charset = null;
            }
            return companion.canonicalize$okhttp($this$canonicalize, pos, length, encodeSet, alreadyEncoded, strict, plusIsSpace, unicodeAllowed, charset);
        }
        
        private final void writeCanonicalized(final Buffer $this$writeCanonicalized, final String input, final int pos, final int limit, final String encodeSet, final boolean alreadyEncoded, final boolean strict, final boolean plusIsSpace, final boolean unicodeAllowed, final Charset charset) {
            Buffer encodedCharBuffer = null;
            for (int codePoint = 0, i = pos; i < limit; i += Character.charCount(codePoint)) {
                codePoint = input.codePointAt(i);
                if (alreadyEncoded) {
                    if (codePoint == 9 || codePoint == 10 || codePoint == 12) {
                        continue;
                    }
                    if (codePoint == 13) {
                        continue;
                    }
                }
                if (codePoint == 43 && plusIsSpace) {
                    $this$writeCanonicalized.writeUtf8(alreadyEncoded ? "+" : "%2B");
                }
                else if (codePoint < 32 || codePoint == 127 || (codePoint >= 128 && !unicodeAllowed) || StringsKt__StringsKt.contains$default(encodeSet, (char)codePoint, false, 2, null) || (codePoint == 37 && (!alreadyEncoded || (strict && !this.isPercentEncoded(input, i, limit))))) {
                    if (encodedCharBuffer == null) {
                        encodedCharBuffer = new Buffer();
                    }
                    if (charset == null || Intrinsics.areEqual(charset, StandardCharsets.UTF_8)) {
                        encodedCharBuffer.writeUtf8CodePoint(codePoint);
                    }
                    else {
                        encodedCharBuffer.writeString(input, i, i + Character.charCount(codePoint), charset);
                    }
                    while (!encodedCharBuffer.exhausted()) {
                        final int b = encodedCharBuffer.readByte() & 0xFF;
                        $this$writeCanonicalized.writeByte(37);
                        $this$writeCanonicalized.writeByte((int)HttpUrl.access$getHEX_DIGITS$cp()[b >> 4 & 0xF]);
                        $this$writeCanonicalized.writeByte((int)HttpUrl.access$getHEX_DIGITS$cp()[b & 0xF]);
                    }
                }
                else {
                    $this$writeCanonicalized.writeUtf8CodePoint(codePoint);
                }
            }
        }
    }
}
