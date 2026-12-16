// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.http;

import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import ru.elementcraft.commons.__libraries__.okhttp3.Cookie;
import ru.elementcraft.commons.__libraries__.okhttp3.HttpUrl;
import ru.elementcraft.commons.__libraries__.okhttp3.CookieJar;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.io.EOFException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.Platform;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okhttp3.Challenge;
import java.util.List;
import ru.elementcraft.commons.__libraries__.okhttp3.Headers;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 2, xi = 48, d1 = { "\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0000\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u001a\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b*\u00020\n2\u0006\u0010\u000b\u001a\u00020\f\u001a\n\u0010\r\u001a\u00020\u0004*\u00020\u0006\u001a\u001a\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0012H\u0002\u001a\u000e\u0010\u0013\u001a\u0004\u0018\u00010\f*\u00020\u0010H\u0002\u001a\u000e\u0010\u0014\u001a\u0004\u0018\u00010\f*\u00020\u0010H\u0002\u001a\u001a\u0010\u0015\u001a\u00020\u000f*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\n\u001a\f\u0010\u001a\u001a\u00020\u0004*\u00020\u0010H\u0002\u001a\u0014\u0010\u001b\u001a\u00020\u0004*\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001dH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e" }, d2 = { "QUOTED_STRING_DELIMITERS", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "TOKEN_DELIMITERS", "hasBody", "", "response", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "parseChallenges", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Challenge;", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "headerName", "", "promisesBody", "readChallengeHeader", "", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "result", "", "readQuotedString", "readToken", "receiveHeaders", "Lru/elementcraft/commons/__libraries__/okhttp3/CookieJar;", "url", "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;", "headers", "skipCommasAndWhitespace", "startsWith", "prefix", "", "okhttp" })
@JvmName(name = "HttpHeaders")
public final class HttpHeaders
{
    @NotNull
    private static final ByteString QUOTED_STRING_DELIMITERS;
    @NotNull
    private static final ByteString TOKEN_DELIMITERS;
    
    @NotNull
    public static final List<Challenge> parseChallenges(@NotNull final Headers $this$parseChallenges, @NotNull final String headerName) {
        Intrinsics.checkNotNullParameter($this$parseChallenges, "<this>");
        Intrinsics.checkNotNullParameter(headerName, "headerName");
        final List result = new ArrayList();
        for (int h = 0; h < $this$parseChallenges.size(); ++h) {
            if (StringsKt__StringsJVMKt.equals(headerName, $this$parseChallenges.name(h), true)) {
                final Buffer header = new Buffer().writeUtf8($this$parseChallenges.value(h));
                try {
                    readChallengeHeader(header, result);
                }
                catch (final EOFException e) {
                    Platform.Companion.get().log("Unable to parse challenge", 5, e);
                }
            }
        }
        return result;
    }
    
    private static final void readChallengeHeader(final Buffer $this$readChallengeHeader, final List<Challenge> result) throws EOFException {
        String peek = null;
    Label_0002:
        while (true) {
            if (peek == null) {
                skipCommasAndWhitespace($this$readChallengeHeader);
                peek = readToken($this$readChallengeHeader);
                if (peek == null) {
                    return;
                }
            }
            final String schemeName = peek;
            final boolean commaPrefixed = skipCommasAndWhitespace($this$readChallengeHeader);
            peek = readToken($this$readChallengeHeader);
            if (peek == null) {
                if (!$this$readChallengeHeader.exhausted()) {
                    return;
                }
                result.add(new Challenge(schemeName, MapsKt__MapsKt.emptyMap()));
            }
            else {
                int eqCount = Util.skipAll($this$readChallengeHeader, (byte)61);
                final boolean commaSuffixed = skipCommasAndWhitespace($this$readChallengeHeader);
                if (commaPrefixed || (!commaSuffixed && !$this$readChallengeHeader.exhausted())) {
                    final Map parameters = new LinkedHashMap();
                    eqCount += Util.skipAll($this$readChallengeHeader, (byte)61);
                    do {
                        Label_0289: {
                            if (peek == null) {
                                peek = readToken($this$readChallengeHeader);
                                if (skipCommasAndWhitespace($this$readChallengeHeader)) {
                                    break Label_0289;
                                }
                                eqCount = Util.skipAll($this$readChallengeHeader, (byte)61);
                            }
                            if (eqCount != 0) {
                                if (eqCount > 1) {
                                    return;
                                }
                                if (skipCommasAndWhitespace($this$readChallengeHeader)) {
                                    return;
                                }
                                final String s = startsWith($this$readChallengeHeader, (byte)34) ? readQuotedString($this$readChallengeHeader) : readToken($this$readChallengeHeader);
                                if (s == null) {
                                    return;
                                }
                                final String parameterValue = s;
                                final String replaced = parameters.put(peek, parameterValue);
                                peek = null;
                                if (replaced != null) {
                                    return;
                                }
                                continue;
                            }
                        }
                        result.add(new Challenge(schemeName, parameters));
                        continue Label_0002;
                    } while (skipCommasAndWhitespace($this$readChallengeHeader) || $this$readChallengeHeader.exhausted());
                    return;
                }
                final String scheme = schemeName;
                final Map<__Null, String> singletonMap = Collections.singletonMap(null, peek + StringsKt__StringsJVMKt.repeat("=", eqCount));
                Intrinsics.checkNotNullExpressionValue(singletonMap, "singletonMap<String, Str\u2026ek + \"=\".repeat(eqCount))");
                result.add(new Challenge(scheme, (Map<String, String>)singletonMap));
                peek = null;
            }
        }
    }
    
    private static final boolean skipCommasAndWhitespace(final Buffer $this$skipCommasAndWhitespace) {
        boolean commaFound = false;
        while (!$this$skipCommasAndWhitespace.exhausted()) {
            final byte byte1 = $this$skipCommasAndWhitespace.getByte(0L);
            if (byte1 == 44) {
                $this$skipCommasAndWhitespace.readByte();
                commaFound = true;
            }
            else {
                if (byte1 != 32 && byte1 != 9) {
                    break;
                }
                $this$skipCommasAndWhitespace.readByte();
            }
        }
        return commaFound;
    }
    
    private static final boolean startsWith(final Buffer $this$startsWith, final byte prefix) {
        return !$this$startsWith.exhausted() && $this$startsWith.getByte(0L) == prefix;
    }
    
    private static final String readQuotedString(final Buffer $this$readQuotedString) throws EOFException {
        if ($this$readQuotedString.readByte() != 34) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        final Buffer result = new Buffer();
        while (true) {
            final long i = $this$readQuotedString.indexOfElement(HttpHeaders.QUOTED_STRING_DELIMITERS);
            if (i == -1L) {
                return null;
            }
            if ($this$readQuotedString.getByte(i) == 34) {
                result.write($this$readQuotedString, i);
                $this$readQuotedString.readByte();
                return result.readUtf8();
            }
            if ($this$readQuotedString.size() == i + 1L) {
                return null;
            }
            result.write($this$readQuotedString, i);
            $this$readQuotedString.readByte();
            result.write($this$readQuotedString, 1L);
        }
    }
    
    private static final String readToken(final Buffer $this$readToken) {
        long tokenSize = $this$readToken.indexOfElement(HttpHeaders.TOKEN_DELIMITERS);
        if (tokenSize == -1L) {
            tokenSize = $this$readToken.size();
        }
        return (tokenSize != 0L) ? $this$readToken.readUtf8(tokenSize) : null;
    }
    
    public static final void receiveHeaders(@NotNull final CookieJar $this$receiveHeaders, @NotNull final HttpUrl url, @NotNull final Headers headers) {
        Intrinsics.checkNotNullParameter($this$receiveHeaders, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if ($this$receiveHeaders == CookieJar.NO_COOKIES) {
            return;
        }
        final List cookies = Cookie.Companion.parseAll(url, headers);
        if (cookies.isEmpty()) {
            return;
        }
        $this$receiveHeaders.saveFromResponse(url, cookies);
    }
    
    public static final boolean promisesBody(@NotNull final Response $this$promisesBody) {
        Intrinsics.checkNotNullParameter($this$promisesBody, "<this>");
        if (Intrinsics.areEqual($this$promisesBody.request().method(), "HEAD")) {
            return false;
        }
        final int responseCode = $this$promisesBody.code();
        return ((responseCode < 100 || responseCode >= 200) && responseCode != 204 && responseCode != 304) || (Util.headersContentLength($this$promisesBody) != -1L || StringsKt__StringsJVMKt.equals("chunked", Response.header$default($this$promisesBody, "Transfer-Encoding", null, 2, null), true));
    }
    
    @Deprecated(message = "No longer supported", replaceWith = @ReplaceWith(expression = "response.promisesBody()", imports = {}), level = DeprecationLevel.ERROR)
    @java.lang.Deprecated
    public static final boolean hasBody(@NotNull final Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return promisesBody(response);
    }
    
    static {
        QUOTED_STRING_DELIMITERS = ByteString.Companion.encodeUtf8("\"\\");
        TOKEN_DELIMITERS = ByteString.Companion.encodeUtf8("\t ,=");
    }
}
