// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler.intercept;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ntlm.NtlmEngine;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.spnego.SpnegoEngine;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.List;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.handler.codec.http.HttpUtil;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.HttpConstants;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.RequestBuilder;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.spnego.SpnegoEngineException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Realm;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Dsl;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.AuthenticatorUtils;
import io.netty.handler.codec.http.DefaultHttpHeaders;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelState;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpRequest;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import io.netty.handler.codec.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelManager;
import org.slf4j.Logger;

public class ProxyUnauthorized407Interceptor
{
    private static final Logger LOGGER;
    private final ChannelManager channelManager;
    private final NettyRequestSender requestSender;
    
    ProxyUnauthorized407Interceptor(final ChannelManager channelManager, final NettyRequestSender requestSender) {
        this.channelManager = channelManager;
        this.requestSender = requestSender;
    }
    
    public boolean exitAfterHandling407(final Channel channel, final NettyResponseFuture<?> future, final HttpResponse response, final Request request, final ProxyServer proxyServer, final HttpRequest httpRequest) {
        if (future.isAndSetInProxyAuth(true)) {
            ProxyUnauthorized407Interceptor.LOGGER.info("Can't handle 407 as auth was already performed");
            return false;
        }
        final Realm proxyRealm = future.getProxyRealm();
        if (proxyRealm == null) {
            ProxyUnauthorized407Interceptor.LOGGER.debug("Can't handle 407 as there's no proxyRealm");
            return false;
        }
        final List<String> proxyAuthHeaders = response.headers().getAll((CharSequence)HttpHeaderNames.PROXY_AUTHENTICATE);
        if (proxyAuthHeaders.isEmpty()) {
            ProxyUnauthorized407Interceptor.LOGGER.info("Can't handle 407 as response doesn't contain Proxy-Authenticate headers");
            return false;
        }
        future.setChannelState(ChannelState.NEW);
        final HttpHeaders requestHeaders = new DefaultHttpHeaders().add(request.getHeaders());
        switch (proxyRealm.getScheme()) {
            case BASIC: {
                if (AuthenticatorUtils.getHeaderWithPrefix(proxyAuthHeaders, "Basic") == null) {
                    ProxyUnauthorized407Interceptor.LOGGER.info("Can't handle 407 with Basic realm as Proxy-Authenticate headers don't match");
                    return false;
                }
                if (proxyRealm.isUsePreemptiveAuth()) {
                    ProxyUnauthorized407Interceptor.LOGGER.info("Can't handle 407 with Basic realm as auth was preemptive and already performed");
                    return false;
                }
                final Realm newBasicRealm = Dsl.realm(proxyRealm).setUsePreemptiveAuth(true).build();
                future.setProxyRealm(newBasicRealm);
                break;
            }
            case DIGEST: {
                final String digestHeader = AuthenticatorUtils.getHeaderWithPrefix(proxyAuthHeaders, "Digest");
                if (digestHeader == null) {
                    ProxyUnauthorized407Interceptor.LOGGER.info("Can't handle 407 with Digest realm as Proxy-Authenticate headers don't match");
                    return false;
                }
                final Realm newDigestRealm = Dsl.realm(proxyRealm).setUri(request.getUri()).setMethodName(request.getMethod()).setUsePreemptiveAuth(true).parseProxyAuthenticateHeader(digestHeader).build();
                future.setProxyRealm(newDigestRealm);
                break;
            }
            case NTLM: {
                final String ntlmHeader = AuthenticatorUtils.getHeaderWithPrefix(proxyAuthHeaders, "NTLM");
                if (ntlmHeader == null) {
                    ProxyUnauthorized407Interceptor.LOGGER.info("Can't handle 407 with NTLM realm as Proxy-Authenticate headers don't match");
                    return false;
                }
                this.ntlmProxyChallenge(ntlmHeader, requestHeaders, proxyRealm, future);
                final Realm newNtlmRealm = Dsl.realm(proxyRealm).setUsePreemptiveAuth(true).build();
                future.setProxyRealm(newNtlmRealm);
                break;
            }
            case KERBEROS:
            case SPNEGO: {
                if (AuthenticatorUtils.getHeaderWithPrefix(proxyAuthHeaders, "Negotiate") == null) {
                    ProxyUnauthorized407Interceptor.LOGGER.info("Can't handle 407 with Kerberos or Spnego realm as Proxy-Authenticate headers don't match");
                    return false;
                }
                try {
                    this.kerberosProxyChallenge(proxyRealm, proxyServer, requestHeaders);
                }
                catch (final SpnegoEngineException e) {
                    final String ntlmHeader2 = AuthenticatorUtils.getHeaderWithPrefix(proxyAuthHeaders, "NTLM");
                    if (ntlmHeader2 == null) {
                        this.requestSender.abort(channel, future, e);
                        return false;
                    }
                    ProxyUnauthorized407Interceptor.LOGGER.warn("Kerberos/Spnego proxy auth failed, proceeding with NTLM");
                    this.ntlmProxyChallenge(ntlmHeader2, requestHeaders, proxyRealm, future);
                    final Realm newNtlmRealm2 = Dsl.realm(proxyRealm).setScheme(Realm.AuthScheme.NTLM).setUsePreemptiveAuth(true).build();
                    future.setProxyRealm(newNtlmRealm2);
                }
                break;
            }
            default: {
                throw new IllegalStateException("Invalid Authentication scheme " + proxyRealm.getScheme());
            }
        }
        final RequestBuilder nextRequestBuilder = future.getCurrentRequest().toBuilder().setHeaders(requestHeaders);
        if (future.getCurrentRequest().getUri().isSecured()) {
            nextRequestBuilder.setMethod(HttpConstants.Methods.CONNECT);
        }
        final Request nextRequest = nextRequestBuilder.build();
        ProxyUnauthorized407Interceptor.LOGGER.debug("Sending proxy authentication to {}", (Object)request.getUri());
        if (future.isKeepAlive() && !HttpUtil.isTransferEncodingChunked((HttpMessage)httpRequest) && !HttpUtil.isTransferEncodingChunked((HttpMessage)response)) {
            future.setConnectAllowed(true);
            future.setReuseChannel(true);
            this.requestSender.drainChannelAndExecuteNextRequest(channel, future, nextRequest);
        }
        else {
            this.channelManager.closeChannel(channel);
            this.requestSender.sendNextRequest(nextRequest, future);
        }
        return true;
    }
    
    private void kerberosProxyChallenge(final Realm proxyRealm, final ProxyServer proxyServer, final HttpHeaders headers) throws SpnegoEngineException {
        final String challengeHeader = SpnegoEngine.instance(proxyRealm.getPrincipal(), proxyRealm.getPassword(), proxyRealm.getServicePrincipalName(), proxyRealm.getRealmName(), proxyRealm.isUseCanonicalHostname(), proxyRealm.getCustomLoginConfig(), proxyRealm.getLoginContextName()).generateToken(proxyServer.getHost());
        headers.set((CharSequence)HttpHeaderNames.PROXY_AUTHORIZATION, (Object)("Negotiate " + challengeHeader));
    }
    
    private void ntlmProxyChallenge(final String authenticateHeader, final HttpHeaders requestHeaders, final Realm proxyRealm, final NettyResponseFuture<?> future) {
        if (authenticateHeader.equals("NTLM")) {
            final String challengeHeader = NtlmEngine.INSTANCE.generateType1Msg();
            requestHeaders.set((CharSequence)HttpHeaderNames.PROXY_AUTHORIZATION, (Object)("NTLM " + challengeHeader));
            future.setInProxyAuth(false);
        }
        else {
            final String serverChallenge = authenticateHeader.substring("NTLM ".length()).trim();
            final String challengeHeader2 = NtlmEngine.INSTANCE.generateType3Msg(proxyRealm.getPrincipal(), proxyRealm.getPassword(), proxyRealm.getNtlmDomain(), proxyRealm.getNtlmHost(), serverChallenge);
            requestHeaders.set((CharSequence)HttpHeaderNames.PROXY_AUTHORIZATION, (Object)("NTLM " + challengeHeader2));
        }
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)ProxyUnauthorized407Interceptor.class);
    }
}
