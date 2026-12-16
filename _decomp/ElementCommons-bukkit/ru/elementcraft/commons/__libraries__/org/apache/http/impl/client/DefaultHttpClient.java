// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.client;

import ru.elementcraft.commons.__libraries__.org.apache.http.client.protocol.RequestProxyAuthentication;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.protocol.RequestTargetAuthentication;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.protocol.RequestAuthCache;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponseInterceptor;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.protocol.ResponseProcessCookies;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.protocol.RequestAddCookies;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.RequestExpectContinue;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.RequestUserAgent;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.protocol.RequestClientConnControl;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.RequestTargetHost;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.RequestContent;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpRequestInterceptor;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.protocol.RequestDefaultHeaders;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.BasicHttpProcessor;
import ru.elementcraft.commons.__libraries__.org.apache.http.util.VersionInfo;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.HttpConnectionParams;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HTTP;
import ru.elementcraft.commons.__libraries__.org.apache.http.ProtocolVersion;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.HttpProtocolParams;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpVersion;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.SyncBasicHttpParams;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.HttpParams;
import ru.elementcraft.commons.__libraries__.org.apache.http.conn.ClientConnectionManager;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.ThreadingBehavior;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.Contract;

@Deprecated
@Contract(threading = ThreadingBehavior.SAFE_CONDITIONAL)
public class DefaultHttpClient extends AbstractHttpClient
{
    public DefaultHttpClient(final ClientConnectionManager conman, final HttpParams params) {
        super(conman, params);
    }
    
    public DefaultHttpClient(final ClientConnectionManager conman) {
        super(conman, null);
    }
    
    public DefaultHttpClient(final HttpParams params) {
        super(null, params);
    }
    
    public DefaultHttpClient() {
        super(null, null);
    }
    
    @Override
    protected HttpParams createHttpParams() {
        final HttpParams params = new SyncBasicHttpParams();
        setDefaultHttpParams(params);
        return params;
    }
    
    public static void setDefaultHttpParams(final HttpParams params) {
        HttpProtocolParams.setVersion(params, HttpVersion.HTTP_1_1);
        HttpProtocolParams.setContentCharset(params, HTTP.DEF_CONTENT_CHARSET.name());
        HttpConnectionParams.setTcpNoDelay(params, true);
        HttpConnectionParams.setSocketBufferSize(params, 8192);
        HttpProtocolParams.setUserAgent(params, VersionInfo.getUserAgent("Apache-HttpClient", "ru.elementcraft.commons.__libraries__.org.apache.http.client", DefaultHttpClient.class));
    }
    
    @Override
    protected BasicHttpProcessor createHttpProcessor() {
        final BasicHttpProcessor httpproc = new BasicHttpProcessor();
        httpproc.addInterceptor(new RequestDefaultHeaders());
        httpproc.addInterceptor(new RequestContent());
        httpproc.addInterceptor(new RequestTargetHost());
        httpproc.addInterceptor(new RequestClientConnControl());
        httpproc.addInterceptor(new RequestUserAgent());
        httpproc.addInterceptor(new RequestExpectContinue());
        httpproc.addInterceptor(new RequestAddCookies());
        httpproc.addInterceptor(new ResponseProcessCookies());
        httpproc.addInterceptor(new RequestAuthCache());
        httpproc.addInterceptor(new RequestTargetAuthentication());
        httpproc.addInterceptor(new RequestProxyAuthentication());
        return httpproc;
    }
}
