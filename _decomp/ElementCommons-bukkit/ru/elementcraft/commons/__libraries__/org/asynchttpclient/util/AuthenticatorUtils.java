// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.util;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.spnego.SpnegoEngineException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.spnego.SpnegoEngine;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Dsl;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ntlm.NtlmEngine;
import io.netty.handler.codec.http.HttpHeaderNames;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import java.util.Base64;
import java.nio.charset.Charset;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Realm;
import java.util.Iterator;
import java.util.List;

public final class AuthenticatorUtils
{
    public static final String NEGOTIATE = "Negotiate";
    
    public static String getHeaderWithPrefix(final List<String> authenticateHeaders, final String prefix) {
        if (authenticateHeaders != null) {
            for (final String authenticateHeader : authenticateHeaders) {
                if (authenticateHeader.regionMatches(true, 0, prefix, 0, prefix.length())) {
                    return authenticateHeader;
                }
            }
        }
        return null;
    }
    
    private static String computeBasicAuthentication(final Realm realm) {
        return (realm != null) ? computeBasicAuthentication(realm.getPrincipal(), realm.getPassword(), realm.getCharset()) : null;
    }
    
    private static String computeBasicAuthentication(final String principal, final String password, final Charset charset) {
        final String s = principal + ":" + password;
        return "Basic " + Base64.getEncoder().encodeToString(s.getBytes(charset));
    }
    
    public static String computeRealmURI(final Uri uri, final boolean useAbsoluteURI, final boolean omitQuery) {
        if (useAbsoluteURI) {
            return (omitQuery && MiscUtils.isNonEmpty(uri.getQuery())) ? uri.withNewQuery(null).toUrl() : uri.toUrl();
        }
        final String path = uri.getNonEmptyPath();
        return (omitQuery || !MiscUtils.isNonEmpty(uri.getQuery())) ? path : (path + "?" + uri.getQuery());
    }
    
    private static String computeDigestAuthentication(final Realm realm) {
        final String realmUri = computeRealmURI(realm.getUri(), realm.isUseAbsoluteURI(), realm.isOmitQuery());
        final StringBuilder builder = new StringBuilder().append("Digest ");
        append(builder, "username", realm.getPrincipal(), true);
        append(builder, "realm", realm.getRealmName(), true);
        append(builder, "nonce", realm.getNonce(), true);
        append(builder, "uri", realmUri, true);
        if (MiscUtils.isNonEmpty(realm.getAlgorithm())) {
            append(builder, "algorithm", realm.getAlgorithm(), false);
        }
        append(builder, "response", realm.getResponse(), true);
        if (realm.getOpaque() != null) {
            append(builder, "opaque", realm.getOpaque(), true);
        }
        if (realm.getQop() != null) {
            append(builder, "qop", realm.getQop(), false);
            append(builder, "nc", realm.getNc(), false);
            append(builder, "cnonce", realm.getCnonce(), true);
        }
        builder.setLength();
        return new String(StringUtils.charSequence2Bytes(builder, StandardCharsets.ISO_8859_1));
    }
    
    private static void append(final StringBuilder builder, final String name, final String value, final boolean quoted) {
        builder.append(name).append('=');
        if (quoted) {
            builder.append('\"').append(value).append('\"');
        }
        else {
            builder.append(value);
        }
        builder.append(", ");
    }
    
    public static String perConnectionProxyAuthorizationHeader(final Request request, final Realm proxyRealm) {
        String proxyAuthorization = null;
        if (proxyRealm != null && proxyRealm.isUsePreemptiveAuth()) {
            switch (proxyRealm.getScheme()) {
                case NTLM:
                case KERBEROS:
                case SPNEGO: {
                    final List<String> auth = request.getHeaders().getAll((CharSequence)HttpHeaderNames.PROXY_AUTHORIZATION);
                    if (getHeaderWithPrefix(auth, "NTLM") == null) {
                        final String msg = NtlmEngine.INSTANCE.generateType1Msg();
                        proxyAuthorization = "NTLM " + msg;
                        break;
                    }
                    break;
                }
            }
        }
        return proxyAuthorization;
    }
    
    public static String perRequestProxyAuthorizationHeader(final Request request, Realm proxyRealm) {
        String proxyAuthorization = null;
        if (proxyRealm != null && proxyRealm.isUsePreemptiveAuth()) {
            switch (proxyRealm.getScheme()) {
                case BASIC: {
                    proxyAuthorization = computeBasicAuthentication(proxyRealm);
                    break;
                }
                case DIGEST: {
                    if (MiscUtils.isNonEmpty(proxyRealm.getNonce())) {
                        proxyRealm = Dsl.realm(proxyRealm).setUri(request.getUri()).setMethodName(request.getMethod()).build();
                        proxyAuthorization = computeDigestAuthentication(proxyRealm);
                        break;
                    }
                    break;
                }
                case NTLM:
                case KERBEROS:
                case SPNEGO: {
                    break;
                }
                default: {
                    throw new IllegalStateException("Invalid Authentication scheme " + proxyRealm.getScheme());
                }
            }
        }
        return proxyAuthorization;
    }
    
    public static String perConnectionAuthorizationHeader(final Request request, final ProxyServer proxyServer, final Realm realm) {
        String authorizationHeader = null;
        if (realm != null && realm.isUsePreemptiveAuth()) {
            switch (realm.getScheme()) {
                case NTLM: {
                    final String msg = NtlmEngine.INSTANCE.generateType1Msg();
                    authorizationHeader = "NTLM " + msg;
                    break;
                }
                case KERBEROS:
                case SPNEGO: {
                    String host;
                    if (proxyServer != null) {
                        host = proxyServer.getHost();
                    }
                    else if (request.getVirtualHost() != null) {
                        host = request.getVirtualHost();
                    }
                    else {
                        host = request.getUri().getHost();
                    }
                    try {
                        authorizationHeader = "Negotiate " + SpnegoEngine.instance(realm.getPrincipal(), realm.getPassword(), realm.getServicePrincipalName(), realm.getRealmName(), realm.isUseCanonicalHostname(), realm.getCustomLoginConfig(), realm.getLoginContextName()).generateToken(host);
                    }
                    catch (final SpnegoEngineException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                }
            }
        }
        return authorizationHeader;
    }
    
    public static String perRequestAuthorizationHeader(final Request request, Realm realm) {
        String authorizationHeader = null;
        if (realm != null && realm.isUsePreemptiveAuth()) {
            switch (realm.getScheme()) {
                case BASIC: {
                    authorizationHeader = computeBasicAuthentication(realm);
                    break;
                }
                case DIGEST: {
                    if (MiscUtils.isNonEmpty(realm.getNonce())) {
                        realm = Dsl.realm(realm).setUri(request.getUri()).setMethodName(request.getMethod()).build();
                        authorizationHeader = computeDigestAuthentication(realm);
                        break;
                    }
                    break;
                }
                case NTLM:
                case KERBEROS:
                case SPNEGO: {
                    break;
                }
                default: {
                    throw new IllegalStateException("Invalid Authentication " + realm);
                }
            }
        }
        return authorizationHeader;
    }
}
