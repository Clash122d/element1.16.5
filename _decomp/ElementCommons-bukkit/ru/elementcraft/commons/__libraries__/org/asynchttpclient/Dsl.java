// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.HttpConstants;

public final class Dsl
{
    private Dsl() {
    }
    
    public static AsyncHttpClient asyncHttpClient() {
        return new DefaultAsyncHttpClient();
    }
    
    public static AsyncHttpClient asyncHttpClient(final DefaultAsyncHttpClientConfig.Builder configBuilder) {
        return new DefaultAsyncHttpClient(configBuilder.build());
    }
    
    public static AsyncHttpClient asyncHttpClient(final AsyncHttpClientConfig config) {
        return new DefaultAsyncHttpClient(config);
    }
    
    public static RequestBuilder get(final String url) {
        return request(HttpConstants.Methods.GET, url);
    }
    
    public static RequestBuilder put(final String url) {
        return request(HttpConstants.Methods.PUT, url);
    }
    
    public static RequestBuilder post(final String url) {
        return request(HttpConstants.Methods.POST, url);
    }
    
    public static RequestBuilder delete(final String url) {
        return request(HttpConstants.Methods.DELETE, url);
    }
    
    public static RequestBuilder head(final String url) {
        return request(HttpConstants.Methods.HEAD, url);
    }
    
    public static RequestBuilder options(final String url) {
        return request(HttpConstants.Methods.OPTIONS, url);
    }
    
    public static RequestBuilder patch(final String url) {
        return request(HttpConstants.Methods.PATCH, url);
    }
    
    public static RequestBuilder trace(final String url) {
        return request(HttpConstants.Methods.TRACE, url);
    }
    
    public static RequestBuilder request(final String method, final String url) {
        return new RequestBuilder(method).setUrl(url);
    }
    
    public static ProxyServer.Builder proxyServer(final String host, final int port) {
        return new ProxyServer.Builder(host, port);
    }
    
    public static DefaultAsyncHttpClientConfig.Builder config() {
        return new DefaultAsyncHttpClientConfig.Builder();
    }
    
    public static Realm.Builder realm(final Realm prototype) {
        return new Realm.Builder(prototype.getPrincipal(), prototype.getPassword()).setRealmName(prototype.getRealmName()).setAlgorithm(prototype.getAlgorithm()).setNc(prototype.getNc()).setNonce(prototype.getNonce()).setCharset(prototype.getCharset()).setOpaque(prototype.getOpaque()).setQop(prototype.getQop()).setScheme(prototype.getScheme()).setUri(prototype.getUri()).setUsePreemptiveAuth(prototype.isUsePreemptiveAuth()).setNtlmDomain(prototype.getNtlmDomain()).setNtlmHost(prototype.getNtlmHost()).setUseAbsoluteURI(prototype.isUseAbsoluteURI()).setOmitQuery(prototype.isOmitQuery()).setServicePrincipalName(prototype.getServicePrincipalName()).setUseCanonicalHostname(prototype.isUseCanonicalHostname()).setCustomLoginConfig(prototype.getCustomLoginConfig()).setLoginContextName(prototype.getLoginContextName());
    }
    
    public static Realm.Builder realm(final Realm.AuthScheme scheme, final String principal, final String password) {
        return new Realm.Builder(principal, password).setScheme(scheme);
    }
    
    public static Realm.Builder basicAuthRealm(final String principal, final String password) {
        return realm(Realm.AuthScheme.BASIC, principal, password);
    }
    
    public static Realm.Builder digestAuthRealm(final String principal, final String password) {
        return realm(Realm.AuthScheme.DIGEST, principal, password);
    }
    
    public static Realm.Builder ntlmAuthRealm(final String principal, final String password) {
        return realm(Realm.AuthScheme.NTLM, principal, password);
    }
}
