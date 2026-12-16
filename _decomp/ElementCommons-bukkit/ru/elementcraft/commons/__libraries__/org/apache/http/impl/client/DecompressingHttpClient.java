// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.client;

import ru.elementcraft.commons.__libraries__.org.apache.http.HttpEntity;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.ResponseHandler;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpException;
import ru.elementcraft.commons.__libraries__.org.apache.http.util.EntityUtils;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpEntityEnclosingRequest;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.BasicHttpContext;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.utils.URIUtils;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpHost;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.ClientProtocolException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpRequest;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.methods.HttpUriRequest;
import ru.elementcraft.commons.__libraries__.org.apache.http.conn.ClientConnectionManager;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.HttpParams;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.protocol.ResponseContentEncoding;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.protocol.RequestAcceptEncoding;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponseInterceptor;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpRequestInterceptor;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.HttpClient;

@Deprecated
public class DecompressingHttpClient implements HttpClient
{
    private final HttpClient backend;
    private final HttpRequestInterceptor acceptEncodingInterceptor;
    private final HttpResponseInterceptor contentEncodingInterceptor;
    
    public DecompressingHttpClient() {
        this(new DefaultHttpClient());
    }
    
    public DecompressingHttpClient(final HttpClient backend) {
        this(backend, new RequestAcceptEncoding(), new ResponseContentEncoding());
    }
    
    DecompressingHttpClient(final HttpClient backend, final HttpRequestInterceptor requestInterceptor, final HttpResponseInterceptor responseInterceptor) {
        this.backend = backend;
        this.acceptEncodingInterceptor = requestInterceptor;
        this.contentEncodingInterceptor = responseInterceptor;
    }
    
    @Override
    public HttpParams getParams() {
        return this.backend.getParams();
    }
    
    @Override
    public ClientConnectionManager getConnectionManager() {
        return this.backend.getConnectionManager();
    }
    
    @Override
    public HttpResponse execute(final HttpUriRequest request) throws IOException, ClientProtocolException {
        return this.execute(this.getHttpHost(request), request, (HttpContext)null);
    }
    
    public HttpClient getHttpClient() {
        return this.backend;
    }
    
    HttpHost getHttpHost(final HttpUriRequest request) {
        final URI uri = request.getURI();
        return URIUtils.extractHost(uri);
    }
    
    @Override
    public HttpResponse execute(final HttpUriRequest request, final HttpContext context) throws IOException, ClientProtocolException {
        return this.execute(this.getHttpHost(request), request, context);
    }
    
    @Override
    public HttpResponse execute(final HttpHost target, final HttpRequest request) throws IOException, ClientProtocolException {
        return this.execute(target, request, (HttpContext)null);
    }
    
    @Override
    public HttpResponse execute(final HttpHost target, final HttpRequest request, final HttpContext context) throws IOException, ClientProtocolException {
        try {
            final HttpContext localContext = (context != null) ? context : new BasicHttpContext();
            HttpRequest wrapped;
            if (request instanceof HttpEntityEnclosingRequest) {
                wrapped = new EntityEnclosingRequestWrapper((HttpEntityEnclosingRequest)request);
            }
            else {
                wrapped = new RequestWrapper(request);
            }
            this.acceptEncodingInterceptor.process(wrapped, localContext);
            final HttpResponse response = this.backend.execute(target, wrapped, localContext);
            try {
                this.contentEncodingInterceptor.process(response, localContext);
                if (Boolean.TRUE.equals(localContext.getAttribute("http.client.response.uncompressed"))) {
                    response.removeHeaders("Content-Length");
                    response.removeHeaders("Content-Encoding");
                    response.removeHeaders("Content-MD5");
                }
                return response;
            }
            catch (final HttpException ex) {
                EntityUtils.consume(response.getEntity());
                throw ex;
            }
            catch (final IOException ex2) {
                EntityUtils.consume(response.getEntity());
                throw ex2;
            }
            catch (final RuntimeException ex3) {
                EntityUtils.consume(response.getEntity());
                throw ex3;
            }
        }
        catch (final HttpException e) {
            throw new ClientProtocolException(e);
        }
    }
    
    @Override
    public <T> T execute(final HttpUriRequest request, final ResponseHandler<? extends T> responseHandler) throws IOException, ClientProtocolException {
        return this.execute(this.getHttpHost(request), (HttpRequest)request, responseHandler);
    }
    
    @Override
    public <T> T execute(final HttpUriRequest request, final ResponseHandler<? extends T> responseHandler, final HttpContext context) throws IOException, ClientProtocolException {
        return this.execute(this.getHttpHost(request), (HttpRequest)request, responseHandler, context);
    }
    
    @Override
    public <T> T execute(final HttpHost target, final HttpRequest request, final ResponseHandler<? extends T> responseHandler) throws IOException, ClientProtocolException {
        return this.execute(target, request, responseHandler, (HttpContext)null);
    }
    
    @Override
    public <T> T execute(final HttpHost target, final HttpRequest request, final ResponseHandler<? extends T> responseHandler, final HttpContext context) throws IOException, ClientProtocolException {
        final HttpResponse response = this.execute(target, request, context);
        try {
            return (T)responseHandler.handleResponse(response);
        }
        finally {
            final HttpEntity entity = response.getEntity();
            if (entity != null) {
                EntityUtils.consume(entity);
            }
        }
    }
}
