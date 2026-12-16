// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler.intercept;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.spnego.SpnegoEngine;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ntlm.NtlmEngine;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.List;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.handler.codec.http.HttpUtil;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.RequestBuilder;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.spnego.SpnegoEngineException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Dsl;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.AuthenticatorUtils;
import io.netty.handler.codec.http.DefaultHttpHeaders;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelState;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpRequest;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Realm;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import io.netty.handler.codec.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelManager;
import org.slf4j.Logger;

public class Unauthorized401Interceptor
{
    private static final Logger LOGGER;
    private final ChannelManager channelManager;
    private final NettyRequestSender requestSender;
    
    Unauthorized401Interceptor(final ChannelManager channelManager, final NettyRequestSender requestSender) {
        this.channelManager = channelManager;
        this.requestSender = requestSender;
    }
    
    public boolean exitAfterHandling401(final Channel channel, final NettyResponseFuture<?> future, final HttpResponse response, final Request request, final Realm realm, final HttpRequest httpRequest) {
        if (realm == null) {
            Unauthorized401Interceptor.LOGGER.debug("Can't handle 401 as there's no realm");
            return false;
        }
        if (future.isAndSetInAuth(true)) {
            Unauthorized401Interceptor.LOGGER.info("Can't handle 401 as auth was already performed");
            return false;
        }
        final List<String> wwwAuthHeaders = response.headers().getAll((CharSequence)HttpHeaderNames.WWW_AUTHENTICATE);
        if (wwwAuthHeaders.isEmpty()) {
            Unauthorized401Interceptor.LOGGER.info("Can't handle 401 as response doesn't contain WWW-Authenticate headers");
            return false;
        }
        future.setChannelState(ChannelState.NEW);
        final HttpHeaders requestHeaders = new DefaultHttpHeaders().add(request.getHeaders());
        switch (realm.getScheme()) {
            case BASIC: {
                if (AuthenticatorUtils.getHeaderWithPrefix(wwwAuthHeaders, "Basic") == null) {
                    Unauthorized401Interceptor.LOGGER.info("Can't handle 401 with Basic realm as WWW-Authenticate headers don't match");
                    return false;
                }
                if (realm.isUsePreemptiveAuth()) {
                    Unauthorized401Interceptor.LOGGER.info("Can't handle 401 with Basic realm as auth was preemptive and already performed");
                    return false;
                }
                final Realm newBasicRealm = Dsl.realm(realm).setUsePreemptiveAuth(true).build();
                future.setRealm(newBasicRealm);
                break;
            }
            case DIGEST: {
                final String digestHeader = AuthenticatorUtils.getHeaderWithPrefix(wwwAuthHeaders, "Digest");
                if (digestHeader == null) {
                    Unauthorized401Interceptor.LOGGER.info("Can't handle 401 with Digest realm as WWW-Authenticate headers don't match");
                    return false;
                }
                final Realm newDigestRealm = Dsl.realm(realm).setUri(request.getUri()).setMethodName(request.getMethod()).setUsePreemptiveAuth(true).parseWWWAuthenticateHeader(digestHeader).build();
                future.setRealm(newDigestRealm);
                break;
            }
            case NTLM: {
                final String ntlmHeader = AuthenticatorUtils.getHeaderWithPrefix(wwwAuthHeaders, "NTLM");
                if (ntlmHeader == null) {
                    Unauthorized401Interceptor.LOGGER.info("Can't handle 401 with NTLM realm as WWW-Authenticate headers don't match");
                    return false;
                }
                this.ntlmChallenge(ntlmHeader, requestHeaders, realm, future);
                final Realm newNtlmRealm = Dsl.realm(realm).setUsePreemptiveAuth(true).build();
                future.setRealm(newNtlmRealm);
                break;
            }
            case KERBEROS:
            case SPNEGO: {
                if (AuthenticatorUtils.getHeaderWithPrefix(wwwAuthHeaders, "Negotiate") == null) {
                    Unauthorized401Interceptor.LOGGER.info("Can't handle 401 with Kerberos or Spnego realm as WWW-Authenticate headers don't match");
                    return false;
                }
                try {
                    this.kerberosChallenge(realm, request, requestHeaders);
                }
                catch (final SpnegoEngineException e) {
                    final String ntlmHeader2 = AuthenticatorUtils.getHeaderWithPrefix(wwwAuthHeaders, "NTLM");
                    if (ntlmHeader2 == null) {
                        this.requestSender.abort(channel, future, e);
                        return false;
                    }
                    Unauthorized401Interceptor.LOGGER.warn("Kerberos/Spnego auth failed, proceeding with NTLM");
                    this.ntlmChallenge(ntlmHeader2, requestHeaders, realm, future);
                    final Realm newNtlmRealm2 = Dsl.realm(realm).setScheme(Realm.AuthScheme.NTLM).setUsePreemptiveAuth(true).build();
                    future.setRealm(newNtlmRealm2);
                }
                break;
            }
            default: {
                throw new IllegalStateException("Invalid Authentication scheme " + realm.getScheme());
            }
        }
        final Request nextRequest = future.getCurrentRequest().toBuilder().setHeaders(requestHeaders).build();
        Unauthorized401Interceptor.LOGGER.debug("Sending authentication to {}", (Object)request.getUri());
        if (future.isKeepAlive() && !HttpUtil.isTransferEncodingChunked((HttpMessage)httpRequest) && !HttpUtil.isTransferEncodingChunked((HttpMessage)response)) {
            future.setReuseChannel(true);
            this.requestSender.drainChannelAndExecuteNextRequest(channel, future, nextRequest);
        }
        else {
            this.channelManager.closeChannel(channel);
            this.requestSender.sendNextRequest(nextRequest, future);
        }
        return true;
    }
    
    private void ntlmChallenge(final String authenticateHeader, final HttpHeaders requestHeaders, final Realm realm, final NettyResponseFuture<?> future) {
        if (authenticateHeader.equals("NTLM")) {
            final String challengeHeader = NtlmEngine.INSTANCE.generateType1Msg();
            requestHeaders.set((CharSequence)HttpHeaderNames.AUTHORIZATION, (Object)("NTLM " + challengeHeader));
            future.setInAuth(false);
        }
        else {
            final String serverChallenge = authenticateHeader.substring("NTLM ".length()).trim();
            final String challengeHeader2 = NtlmEngine.INSTANCE.generateType3Msg(realm.getPrincipal(), realm.getPassword(), realm.getNtlmDomain(), realm.getNtlmHost(), serverChallenge);
            requestHeaders.set((CharSequence)HttpHeaderNames.AUTHORIZATION, (Object)("NTLM " + challengeHeader2));
        }
    }
    
    private void kerberosChallenge(final Realm realm, final Request request, final HttpHeaders headers) throws SpnegoEngineException {
        final Uri uri = request.getUri();
        final String host = MiscUtils.withDefault(request.getVirtualHost(), uri.getHost());
        final String challengeHeader = SpnegoEngine.instance(realm.getPrincipal(), realm.getPassword(), realm.getServicePrincipalName(), realm.getRealmName(), realm.isUseCanonicalHostname(), realm.getCustomLoginConfig(), realm.getLoginContextName()).generateToken(host);
        headers.set((CharSequence)HttpHeaderNames.AUTHORIZATION, (Object)("Negotiate " + challengeHeader));
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)Unauthorized401Interceptor.class);
    }
}
